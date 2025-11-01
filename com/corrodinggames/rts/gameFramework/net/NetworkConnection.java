package com.corrodinggames.rts.gameFramework.net;

import com.corrodinggames.rts.gameFramework.net.AcknowledgmentPacket;
import com.corrodinggames.rts.gameFramework.net.DataPacket;
import com.corrodinggames.rts.gameFramework.net.FinalizationPacket;
import com.corrodinggames.rts.gameFramework.net.KeepAlivePacket;
import com.corrodinggames.rts.gameFramework.net.NetworkPacket;
import com.corrodinggames.rts.gameFramework.net.ResetPacket;
import com.corrodinggames.rts.gameFramework.net.SelectiveAcknowledgmentPacket;
import com.corrodinggames.rts.gameFramework.net.SynchronizationPacket;
import com.corrodinggames.rts.gameFramework.utility.CustomTimerTask;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

/* renamed from: a.a.h */
/* loaded from: game-lib.jar:a/a/h.class */
public class NetworkConnection extends Socket {

    /* renamed from: c */
    protected DatagramSocket datagramSocket;

    /* renamed from: d */
    protected SocketAddress peerAddress;

    /* renamed from: e */
    protected ConnectionInputStream inputStream;

    /* renamed from: f */
    protected ConnectionOutputStream outputStream;

    /* renamed from: a */
    private byte[] receiveBuffer;

    /* renamed from: b */
    private boolean closed;

    /* renamed from: i */
    private boolean connected;

    /* renamed from: j */
    private boolean outputFlowControlEnabled;

    /* renamed from: k */
    private boolean keepAliveEnabled;

    /* renamed from: l */
    private int connectionState;

    /* renamed from: m */
    private int soTimeoutMs;

    /* renamed from: n */
    private boolean inputShutdown;

    /* renamed from: o */
    private boolean outputShutdown;

    /* renamed from: p */
    private int previousState;

    /* renamed from: q */
    private Object closeLock;

    /* renamed from: r */
    private Object sendLock;

    /* renamed from: s */
    private ArrayList sentPacketsLog;

    /* renamed from: t */
    private ArrayList receivedPacketsLog;

    /* renamed from: g */
    protected ReliableSocketProfile socketProfile;

    /* renamed from: u */
    private ArrayList unacknowledgedPackets;

    /* renamed from: v */
    private ArrayList outOfOrderPackets;

    /* renamed from: w */
    private ArrayList acknowledgmentHistory;

    /* renamed from: x */
    private Object inputLock;

    /* renamed from: y */
    private ConnectionStats connectionStats;

    /* renamed from: z */
    private Thread packetReaderThread;

    /* renamed from: A */
    private int sendWindow;

    /* renamed from: B */
    private int receiveWindow;

    /* renamed from: C */
    private int sendBufferSize;

    /* renamed from: D */
    private int receiveBufferSize;

    /* renamed from: h */
    public boolean isCongestionControlEnabled;

    /* renamed from: E */
    private CustomTimerTask nullSegmentTimer;

    /* renamed from: F */
    private CustomTimerTask retransmissionTimer;

    /* renamed from: G */
    private CustomTimerTask cumulativeAckTimer;

    /* renamed from: H */
    private CustomTimerTask keepAliveTimer;

    /* renamed from: I */
    private static final boolean DEBUG = Boolean.getBoolean("net.rudp.debug");

    public NetworkConnection() {
        this(new ReliableSocketProfile());
    }

    public NetworkConnection(ReliableSocketProfile reliableSocketProfile) {
        this(new DatagramSocket(), reliableSocketProfile);
    }

    protected NetworkConnection(DatagramSocket datagramSocket) {
        this(datagramSocket, new ReliableSocketProfile());
    }

    protected NetworkConnection(DatagramSocket datagramSocket, ReliableSocketProfile reliableSocketProfile) {
        this.closed = false;
        this.connected = false;
        this.outputFlowControlEnabled = false;
        this.keepAliveEnabled = true;
        this.connectionState = 0;
        this.soTimeoutMs = 0;
        this.inputShutdown = false;
        this.outputShutdown = false;
        this.previousState = -1;
        this.closeLock = new Object();
        this.sendLock = new Object();
        this.sentPacketsLog = new ArrayList();
        this.receivedPacketsLog = new ArrayList();
        this.socketProfile = ReliableSocketProfile.DEFAULT_PROFILE;
        this.unacknowledgedPackets = new ArrayList();
        this.outOfOrderPackets = new ArrayList();
        this.acknowledgmentHistory = new ArrayList();
        this.inputLock = new Object();
        this.connectionStats = new ConnectionStats();
        this.sendWindow = 32;
        this.receiveWindow = 32;
        this.isCongestionControlEnabled = false;
        this.nullSegmentTimer = new CustomTimerTask("rudp-NullSegmentTimer", new Connection$CloseIfEmptyRunnable(this));
        this.retransmissionTimer = new CustomTimerTask("rudp-RetransmissionTimer", new Connection$PacketRetransmissionRunnable(this));
        this.cumulativeAckTimer = new CustomTimerTask("rudp-CumulativeAckTimer", new Connection$HandleNullPacketRunnable(this));
        this.keepAliveTimer = new CustomTimerTask("rudp-KeepAliveTimer", new Connection$HandleExtAckPacketRunnable(this));
        if (datagramSocket == null) {
            throw new NullPointerException("sock");
        }
        initConnection(datagramSocket, reliableSocketProfile);
    }

    /* renamed from: a */
    protected void initConnection(DatagramSocket datagramSocket, ReliableSocketProfile reliableSocketProfile) {
        this.datagramSocket = datagramSocket;
        this.socketProfile = reliableSocketProfile;
        this.sendBufferSize = (this.socketProfile.getMaxSegmentSize() - 6) * 32;
        this.receiveBufferSize = (this.socketProfile.getMaxSegmentSize() - 6) * 32;
        if (this.packetReaderThread == null) {
            this.packetReaderThread = new Connection$PacketReaderThread(this);
            this.packetReaderThread.start();
        }
    }

    @Override // java.net.Socket
    public void bind(SocketAddress socketAddress) throws SocketException {
        this.datagramSocket.bind(socketAddress);
    }

    @Override // java.net.Socket
    public void connect(SocketAddress socketAddress) throws IOException {
        connect(socketAddress, 0);
    }

    @Override // java.net.Socket
    public void connect(SocketAddress socketAddress, int i) throws IOException {
        if (socketAddress == null) {
            throw new IllegalArgumentException("connect: The address can't be null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("connect: timeout can't be negative");
        }
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (isConnected()) {
            throw new SocketException("already connected");
        }
        if (!(socketAddress instanceof InetSocketAddress)) {
            throw new IllegalArgumentException("Unsupported address type");
        }
        this.peerAddress = (InetSocketAddress) socketAddress;
        startCongestionControlTimers();
        this.connectionState = 2;
        closeImpl(new SynchronizationPacket(this.connectionStats.setNextSequenceToSend(new Random(System.currentTimeMillis()).nextInt(255)), this.socketProfile.getMaxOutstandingSegments(), this.socketProfile.getMaxSegmentSize(), this.socketProfile.getRetransmissionTimeoutMs(), this.socketProfile.getCumulativeAckTimeoutMs(), this.socketProfile.getNullSegmentTimeoutMs(), this.socketProfile.getMaxRetransmissions(), this.socketProfile.getMaxCumulativeAcks(), this.socketProfile.getMaxOutOfOrder(), this.socketProfile.getMaxAutoResets()));
        boolean z = false;
        synchronized (this) {
            if (!isConnected()) {
                try {
                    if (i == 0) {
                        wait();
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        wait(i);
                        if (System.currentTimeMillis() - jCurrentTimeMillis >= i) {
                            z = true;
                        }
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        if (this.connectionState == 3) {
            return;
        }
        synchronized (this.unacknowledgedPackets) {
            this.unacknowledgedPackets.clear();
            this.unacknowledgedPackets.notifyAll();
        }
        this.connectionStats.reset();
        this.retransmissionTimer.cancel();
        switch (this.connectionState) {
            case 0:
            case 4:
                this.connectionState = 0;
                throw new SocketException("Socket closed");
            case 1:
            case 3:
            default:
                return;
            case 2:
                processConnectionRefused();
                this.connectionState = 0;
                if (z) {
                    throw new SocketTimeoutException();
                }
                throw new SocketException("Connection refused");
        }
    }

    @Override // java.net.Socket
    public SocketChannel getChannel() {
        return null;
    }

    @Override // java.net.Socket
    public InetAddress getInetAddress() {
        if (!isConnected()) {
            return null;
        }
        return ((InetSocketAddress) this.peerAddress).getAddress();
    }

    @Override // java.net.Socket
    public int getPort() {
        if (!isConnected()) {
            return 0;
        }
        return ((InetSocketAddress) this.peerAddress).getPort();
    }

    @Override // java.net.Socket
    public SocketAddress getRemoteSocketAddress() {
        if (!isConnected()) {
            return null;
        }
        return new InetSocketAddress(getInetAddress(), getPort());
    }

    /* renamed from: c */
    public SocketAddress getPeerAddress() {
        return this.peerAddress;
    }

    @Override // java.net.Socket
    public InetAddress getLocalAddress() {
        return this.datagramSocket.getLocalAddress();
    }

    @Override // java.net.Socket
    public int getLocalPort() {
        return this.datagramSocket.getLocalPort();
    }

    @Override // java.net.Socket
    public SocketAddress getLocalSocketAddress() {
        return this.datagramSocket.getLocalSocketAddress();
    }

    @Override // java.net.Socket
    public synchronized InputStream getInputStream() throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (!isConnected()) {
            throw new SocketException("Socket is not connected");
        }
        if (isInputShutdown()) {
            throw new SocketException("Socket input is shutdown");
        }
        if (this.inputStream == null) {
            this.inputStream = new ConnectionInputStream(this);
        }
        return this.inputStream;
    }

    @Override // java.net.Socket
    public synchronized OutputStream getOutputStream() throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (!isConnected()) {
            throw new SocketException("Socket is not connected");
        }
        if (isOutputShutdown()) {
            throw new SocketException("Socket output is shutdown");
        }
        if (this.outputStream == null) {
            this.outputStream = new ConnectionOutputStream(this);
        }
        return this.outputStream;
    }

    /* renamed from: d */
    public void forceClose() {
        this.closed = true;
        this.connectionState = 0;
        this.datagramSocket.close();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078 A[Catch: all -> 0x00c7, TryCatch #1 {, blocks: (B:4:0x0007, B:7:0x000f, B:9:0x0011, B:10:0x0019, B:12:0x003f, B:13:0x0040, B:14:0x0045, B:18:0x004b, B:20:0x004d, B:22:0x0051, B:23:0x006a, B:24:0x0071, B:26:0x0078, B:27:0x0080, B:28:0x0094, B:29:0x0095, B:30:0x009d, B:37:0x00a8, B:38:0x00ae, B:39:0x00af, B:40:0x00b7, B:48:0x00c3, B:44:0x00be, B:46:0x00c1, B:34:0x00a4, B:36:0x00a7), top: B:58:0x0007, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void close() {
        /*
            Method dump skipped, instructions count: 207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.net.NetworkConnection.close():void");
    }

    @Override // java.net.Socket
    public boolean isBound() {
        return this.datagramSocket.isBound();
    }

    @Override // java.net.Socket
    public boolean isConnected() {
        return this.connected;
    }

    @Override // java.net.Socket
    public boolean isClosed() {
        boolean z;
        synchronized (this.closeLock) {
            z = this.closed;
        }
        return z;
    }

    @Override // java.net.Socket
    public void setSoTimeout(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        this.soTimeoutMs = i;
    }

    @Override // java.net.Socket
    public synchronized void setSendBufferSize(int i) throws SocketException {
        if (i <= 0) {
            throw new IllegalArgumentException("negative receive size");
        }
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (isConnected()) {
            return;
        }
        this.sendBufferSize = i;
    }

    @Override // java.net.Socket
    public synchronized int getSendBufferSize() throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        return this.sendBufferSize;
    }

    @Override // java.net.Socket
    public synchronized void setReceiveBufferSize(int i) throws SocketException {
        if (i <= 0) {
            throw new IllegalArgumentException("negative send size");
        }
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (isConnected()) {
            return;
        }
        this.receiveBufferSize = i;
    }

    @Override // java.net.Socket
    public synchronized int getReceiveBufferSize() throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        return this.receiveBufferSize;
    }

    @Override // java.net.Socket
    public void setTcpNoDelay(boolean z) {
    }

    @Override // java.net.Socket
    public boolean getTcpNoDelay() {
        return false;
    }

    @Override // java.net.Socket
    public synchronized void setKeepAlive(boolean z) throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (!(this.keepAliveEnabled ^ z)) {
            return;
        }
        this.keepAliveEnabled = z;
        if (isConnected()) {
            if (this.keepAliveEnabled) {
                this.keepAliveTimer.schedule(this.socketProfile.getNullSegmentTimeoutMs() * 6, this.socketProfile.getNullSegmentTimeoutMs() * 6);
            } else {
                this.keepAliveTimer.cancel();
            }
        }
    }

    @Override // java.net.Socket
    /* renamed from: getKeepAlive */
    public synchronized boolean isKeepAliveEnabled() throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        return this.keepAliveEnabled;
    }

    @Override // java.net.Socket
    public void shutdownInput() throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (!isConnected()) {
            throw new SocketException("Socket is not connected");
        }
        if (isInputShutdown()) {
            throw new SocketException("Socket input is already shutdown");
        }
        this.inputShutdown = true;
        synchronized (this.inputLock) {
            this.inputLock.notify();
        }
    }

    @Override // java.net.Socket
    public void shutdownOutput() throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (!isConnected()) {
            throw new SocketException("Socket is not connected");
        }
        if (isOutputShutdown()) {
            throw new SocketException("Socket output is already shutdown");
        }
        this.outputShutdown = true;
        synchronized (this.unacknowledgedPackets) {
            this.unacknowledgedPackets.notifyAll();
        }
    }

    @Override // java.net.Socket
    public boolean isInputShutdown() {
        return this.inputShutdown;
    }

    @Override // java.net.Socket
    public boolean isOutputShutdown() {
        return this.outputShutdown;
    }

    /* renamed from: a */
    protected void sendDatagramBytes(byte[] bArr, int i, int i2) throws IOException {
        sendDataBytes(bArr, i, i2, false);
    }

    /* renamed from: a */
    public void sendDataBytes(byte[] bArr, int i, int i2, boolean z) throws IOException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        if (isOutputShutdown()) {
            throw new IOException("Socket output is shutdown");
        }
        if (!isConnected()) {
            throw new SocketException("Connection reset");
        }
        int i3 = 0;
        while (i3 < i2) {
            synchronized (this.sendLock) {
                while (this.outputFlowControlEnabled) {
                    try {
                        this.sendLock.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                int iMin = Math.min(this.socketProfile.getMaxSegmentSize() - 6, i2 - i3);
                DataPacket dataPacket = new DataPacket(this.connectionStats.nextSequenceToSendAndIncrement(), this.connectionStats.getLastSequenceReceived(), bArr, i + i3, iMin);
                closeImpl(dataPacket);
                if (z) {
                    sendPacket(dataPacket);
                }
                i3 += iMin;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0129, code lost:
    
        if (r10 <= 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012c, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0131, code lost:
    
        return r0;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected int receiveDatagramBytes(byte[] r7, int r8, int r9) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.net.NetworkConnection.receiveDatagramBytes(byte[], int, int):int");
    }

    /* renamed from: a */
    public void sendPacket(ConnectionEventListener connectionEventListener) {
        if (connectionEventListener == null) {
            throw new NullPointerException("stateListener");
        }
        synchronized (this.receivedPacketsLog) {
            if (!this.receivedPacketsLog.contains(connectionEventListener)) {
                this.receivedPacketsLog.add(connectionEventListener);
            }
        }
    }

    /* renamed from: a */
    private void sendPacket(NetworkPacket networkPacket) throws IOException {
        if ((networkPacket instanceof DataPacket) || (networkPacket instanceof ResetPacket) || (networkPacket instanceof FinalizationPacket) || (networkPacket instanceof KeepAlivePacket)) {
            handleRstPacket(networkPacket);
        }
        if ((networkPacket instanceof DataPacket) || (networkPacket instanceof ResetPacket) || (networkPacket instanceof FinalizationPacket)) {
            this.nullSegmentTimer.pause();
        }
        if (DEBUG) {
            logPortPrefixed("sent " + networkPacket);
        }
        handleData(networkPacket);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public NetworkPacket dequeueIncomingPacketAndLog() throws IOException {
        NetworkPacket networkPacketDequeueIncomingPacket = dequeueIncomingPacket();
        if (networkPacketDequeueIncomingPacket != null) {
            if (DEBUG) {
                logPortPrefixed("recv " + networkPacketDequeueIncomingPacket);
            }
            if ((networkPacketDequeueIncomingPacket instanceof DataPacket) || (networkPacketDequeueIncomingPacket instanceof KeepAlivePacket) || (networkPacketDequeueIncomingPacket instanceof ResetPacket) || (networkPacketDequeueIncomingPacket instanceof FinalizationPacket) || (networkPacketDequeueIncomingPacket instanceof SynchronizationPacket)) {
                this.connectionStats.incrementSentPackets();
            }
            if (this.keepAliveEnabled) {
                this.keepAliveTimer.pause();
            }
        }
        return networkPacketDequeueIncomingPacket;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void closeImpl(NetworkPacket networkPacket) throws IOException {
        synchronized (this.unacknowledgedPackets) {
            while (true) {
                if (this.unacknowledgedPackets.size() >= this.sendWindow || this.connectionStats.getDroppedPacketCount() > this.socketProfile.getMaxOutstandingSegments()) {
                    if (this.closed) {
                        throw new SocketException("Socket is closed");
                    }
                    try {
                        this.unacknowledgedPackets.wait(10000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    this.connectionStats.incrementDroppedPackets();
                    this.unacknowledgedPackets.add(networkPacket);
                }
            }
        }
        if (this.closed) {
            throw new SocketException("Socket is closed");
        }
        if (!(networkPacket instanceof SelectiveAcknowledgmentPacket) && !(networkPacket instanceof AcknowledgmentPacket)) {
            synchronized (this.retransmissionTimer) {
                if (this.retransmissionTimer.isNotScheduled()) {
                    this.retransmissionTimer.schedule(this.socketProfile.getRetransmissionTimeoutMs(), this.socketProfile.getRetransmissionTimeoutMs());
                }
            }
        }
        sendPacket(networkPacket);
        if (networkPacket instanceof DataPacket) {
            synchronized (this.sentPacketsLog) {
                Iterator it = this.sentPacketsLog.iterator();
                while (it.hasNext()) {
                    ((ConnectionListener) it.next()).onConnected();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void startPacketTimers(NetworkPacket networkPacket) throws IOException {
        if (this.socketProfile.getMaxRetransmissions() > 0) {
            networkPacket.setChannel(networkPacket.getChannel() + 1);
        }
        if (this.socketProfile.getMaxRetransmissions() != 0 && networkPacket.getChannel() > this.socketProfile.getMaxRetransmissions()) {
            retransmitPending();
            return;
        }
        sendPacket(networkPacket);
        if (networkPacket instanceof DataPacket) {
            synchronized (this.sentPacketsLog) {
                Iterator it = this.sentPacketsLog.iterator();
                while (it.hasNext()) {
                    ((ConnectionListener) it.next()).onClosed();
                }
            }
        }
    }

    /* renamed from: j */
    private void handleConnectionReset() {
        if (isConnected()) {
            this.nullSegmentTimer.cancel();
            if (this.keepAliveEnabled) {
                this.keepAliveTimer.cancel();
            }
            synchronized (this.sendLock) {
                this.outputFlowControlEnabled = false;
                this.sendLock.notify();
            }
        } else {
            synchronized (this) {
                startCongestionControlTimers();
                this.connected = true;
                this.connectionState = 3;
                notify();
            }
            synchronized (this.receivedPacketsLog) {
                Iterator it = this.receivedPacketsLog.iterator();
                while (it.hasNext()) {
                    ((ConnectionEventListener) it.next()).onConnected(this);
                }
            }
        }
        this.nullSegmentTimer.schedule(0L, this.socketProfile.getNullSegmentTimeoutMs());
        if (this.keepAliveEnabled) {
            this.keepAliveTimer.schedule(this.socketProfile.getNullSegmentTimeoutMs() * 6, this.socketProfile.getNullSegmentTimeoutMs() * 6);
        }
    }

    /* renamed from: k */
    private void processConnectionRefused() {
        synchronized (this.receivedPacketsLog) {
            Iterator it = this.receivedPacketsLog.iterator();
            while (it.hasNext()) {
                ((ConnectionEventListener) it.next()).onConnectFailed(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void cleanupSession() {
        synchronized (this.receivedPacketsLog) {
            Iterator it = this.receivedPacketsLog.iterator();
            while (it.hasNext()) {
                ((ConnectionEventListener) it.next()).onClosed(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void retransmitPending() {
        /*
            Method dump skipped, instructions count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.net.NetworkConnection.retransmitPending():void");
    }

    /* renamed from: n */
    private void notifyReceiveListeners() {
        synchronized (this.receivedPacketsLog) {
            Iterator it = this.receivedPacketsLog.iterator();
            while (it.hasNext()) {
                ((ConnectionEventListener) it.next()).onPacketReceived(this);
            }
        }
    }

    /* renamed from: a */
    protected void handlePacket(SynchronizationPacket synchronizationPacket) throws IOException {
        switch (this.connectionState) {
            case 0:
                this.connectionState = 1;
                this.socketProfile = new ReliableSocketProfile(this.sendWindow, this.receiveWindow, synchronizationPacket.getMaxSegmentSize(), synchronizationPacket.getGameVersion(), synchronizationPacket.getMaxRetransmissions(), synchronizationPacket.getMaxCumulativeAcks(), synchronizationPacket.getMaxOutOfOrderPackets(), synchronizationPacket.getMaxAutoResets(), synchronizationPacket.getNullPacketTimeoutMs(), synchronizationPacket.getRetransmissionTimeoutMs(), synchronizationPacket.getCumulativeAckTimeoutMs());
                this.connectionStats.setLastSequenceReceived(synchronizationPacket.getSequenceNumber());
                SynchronizationPacket synchronizationPacket2 = new SynchronizationPacket(this.connectionStats.setNextSequenceToSend(new Random(System.currentTimeMillis()).nextInt(255)), this.socketProfile.getMaxOutstandingSegments(), this.socketProfile.getMaxSegmentSize(), this.socketProfile.getRetransmissionTimeoutMs(), this.socketProfile.getCumulativeAckTimeoutMs(), this.socketProfile.getNullSegmentTimeoutMs(), this.socketProfile.getMaxRetransmissions(), this.socketProfile.getMaxCumulativeAcks(), this.socketProfile.getMaxOutOfOrder(), this.socketProfile.getMaxAutoResets());
                synchronizationPacket2.setAcknowledgmentNumber(synchronizationPacket.getSequenceNumber());
                closeImpl(synchronizationPacket2);
                return;
            case 1:
                synchronized (this.unacknowledgedPackets) {
                    Iterator it = this.unacknowledgedPackets.iterator();
                    while (it.hasNext()) {
                        try {
                            startPacketTimers((NetworkPacket) it.next());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
                return;
            case 2:
                this.connectionStats.setLastSequenceReceived(synchronizationPacket.getSequenceNumber());
                this.connectionState = 3;
                sendKeepAlivePacket();
                handleConnectionReset();
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void log(SelectiveAcknowledgmentPacket selectiveAcknowledgmentPacket) {
        int[] selectiveAckList = selectiveAcknowledgmentPacket.getSelectiveAckList();
        int iN = selectiveAcknowledgmentPacket.getAcknowledgmentNumber();
        int i = selectiveAckList[selectiveAckList.length - 1];
        synchronized (this.unacknowledgedPackets) {
            Iterator it = this.unacknowledgedPackets.iterator();
            while (it.hasNext()) {
                NetworkPacket networkPacket = (NetworkPacket) it.next();
                if (readPacketData(networkPacket.getSequenceNumber(), iN) <= 0) {
                    it.remove();
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= selectiveAckList.length) {
                            break;
                        }
                        if (readPacketData(networkPacket.getSequenceNumber(), selectiveAckList[i2]) != 0) {
                            i2++;
                        } else {
                            it.remove();
                            break;
                        }
                    }
                }
            }
            Iterator it2 = this.unacknowledgedPackets.iterator();
            while (it2.hasNext()) {
                NetworkPacket networkPacket2 = (NetworkPacket) it2.next();
                if (readPacketData(iN, networkPacket2.getSequenceNumber()) < 0 && readPacketData(i, networkPacket2.getSequenceNumber()) > 0) {
                    try {
                        startPacketTimers(networkPacket2);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
            this.unacknowledgedPackets.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void stopPacketTimers(NetworkPacket networkPacket) {
        if (networkPacket instanceof ResetPacket) {
            synchronized (this.sendLock) {
                this.outputFlowControlEnabled = true;
            }
            notifyReceiveListeners();
        }
        if (networkPacket instanceof FinalizationPacket) {
            switch (this.connectionState) {
                case 0:
                    break;
                case 2:
                    synchronized (this) {
                        notify();
                    }
                    break;
                default:
                    this.connectionState = 4;
                    break;
            }
        }
        boolean z = false;
        synchronized (this.inputLock) {
            if (readPacketData(networkPacket.getSequenceNumber(), this.connectionStats.getLastSequenceReceived()) > 0) {
                if (readPacketData(networkPacket.getSequenceNumber(), incrementSequenceModulo255(this.connectionStats.getLastSequenceReceived())) == 0) {
                    z = true;
                    if (this.acknowledgmentHistory.size() == 0 || this.acknowledgmentHistory.size() + this.outOfOrderPackets.size() < this.receiveWindow) {
                        this.connectionStats.setLastSequenceReceived(networkPacket.getSequenceNumber());
                        if ((networkPacket instanceof DataPacket) || (networkPacket instanceof ResetPacket) || (networkPacket instanceof FinalizationPacket)) {
                            this.acknowledgmentHistory.add(networkPacket);
                        }
                        if (networkPacket instanceof DataPacket) {
                            synchronized (this.sentPacketsLog) {
                                Iterator it = this.sentPacketsLog.iterator();
                                while (it.hasNext()) {
                                    ((ConnectionListener) it.next()).onPacketReceived();
                                }
                            }
                        }
                        processOutOfOrderPackets();
                    }
                } else if (this.acknowledgmentHistory.size() + this.outOfOrderPackets.size() < this.receiveWindow) {
                    boolean z2 = false;
                    for (int i = 0; i < this.outOfOrderPackets.size() && !z2; i++) {
                        int packetData = readPacketData(networkPacket.getSequenceNumber(), ((NetworkPacket) this.outOfOrderPackets.get(i)).getSequenceNumber());
                        if (packetData == 0) {
                            z2 = true;
                        } else if (packetData < 0) {
                            this.outOfOrderPackets.add(i, networkPacket);
                            z2 = true;
                        }
                    }
                    if (!z2) {
                        this.outOfOrderPackets.add(networkPacket);
                    }
                    this.connectionStats.incrementReceivedPackets();
                    if (networkPacket instanceof DataPacket) {
                        synchronized (this.sentPacketsLog) {
                            Iterator it2 = this.sentPacketsLog.iterator();
                            while (it2.hasNext()) {
                                ((ConnectionListener) it2.next()).onPacketSent();
                            }
                        }
                    }
                }
            }
            if (z && ((networkPacket instanceof ResetPacket) || (networkPacket instanceof KeepAlivePacket) || (networkPacket instanceof FinalizationPacket))) {
                sendKeepAlivePacket();
            } else if (this.connectionStats.getReceivedPacketCount() > 0 && (this.socketProfile.getMaxOutOfOrder() == 0 || this.connectionStats.getReceivedPacketCount() > this.socketProfile.getMaxOutOfOrder())) {
                sendSelectiveAcknowledgment();
            } else if (this.connectionStats.getSentPacketCount() > 0 && (this.socketProfile.getMaxCumulativeAcks() == 0 || this.connectionStats.getSentPacketCount() > this.socketProfile.getMaxCumulativeAcks())) {
                sendCumulativeAckIfNeeded();
            } else {
                synchronized (this.cumulativeAckTimer) {
                    if (this.cumulativeAckTimer.isNotScheduled()) {
                        this.cumulativeAckTimer.scheduleAtFixedRate(this.socketProfile.getCumulativeAckTimeoutMs());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void sendKeepAlivePacket() {
        synchronized (this.inputLock) {
            if (!this.outOfOrderPackets.isEmpty()) {
                sendSelectiveAcknowledgment();
            } else {
                sendCumulativeAckIfNeeded();
            }
        }
    }

    /* renamed from: p */
    private void sendSelectiveAcknowledgment() {
        synchronized (this.inputLock) {
            if (this.outOfOrderPackets.isEmpty()) {
                return;
            }
            this.connectionStats.drainSentPacketCount();
            this.connectionStats.drainReceivedPacketCount();
            int[] iArr = new int[this.outOfOrderPackets.size()];
            for (int i = 0; i < iArr.length; i++) {
                iArr[i] = ((NetworkPacket) this.outOfOrderPackets.get(i)).getSequenceNumber();
            }
            try {
                int lastSequenceReceived = this.connectionStats.getLastSequenceReceived();
                sendPacket((NetworkPacket) new SelectiveAcknowledgmentPacket(incrementSequenceModulo255(lastSequenceReceived), lastSequenceReceived, iArr));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: q */
    private void sendCumulativeAckIfNeeded() {
        if (this.connectionStats.drainSentPacketCount() == 0) {
            return;
        }
        try {
            int lastSequenceReceived = this.connectionStats.getLastSequenceReceived();
            sendPacket(new AcknowledgmentPacket(incrementSequenceModulo255(lastSequenceReceived), lastSequenceReceived));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: h */
    private void handleRstPacket(NetworkPacket networkPacket) {
        if (this.connectionStats.drainSentPacketCount() == 0) {
            return;
        }
        networkPacket.setAcknowledgmentNumber(this.connectionStats.getLastSequenceReceived());
    }

    /* renamed from: b */
    protected boolean isValidAcknowledgment(NetworkPacket networkPacket) {
        int acknowledgmentNumber = networkPacket.getAcknowledgmentNumber();
        if (acknowledgmentNumber < 0) {
            return false;
        }
        Iterator it = this.unacknowledgedPackets.iterator();
        while (it.hasNext()) {
            if (readPacketData(((NetworkPacket) it.next()).getSequenceNumber(), acknowledgmentNumber) <= 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    protected void processPacket(NetworkPacket networkPacket) {
        int acknowledgmentNumber = networkPacket.getAcknowledgmentNumber();
        if (acknowledgmentNumber < 0) {
            return;
        }
        this.connectionStats.drainDroppedPacketCount();
        synchronized (this.unacknowledgedPackets) {
            Iterator it = this.unacknowledgedPackets.iterator();
            while (it.hasNext()) {
                if (readPacketData(((NetworkPacket) it.next()).getSequenceNumber(), acknowledgmentNumber) <= 0) {
                    it.remove();
                }
            }
            if (this.connectionState == 1) {
                boolean z = false;
                if (!this.unacknowledgedPackets.isEmpty()) {
                    Iterator it2 = this.unacknowledgedPackets.iterator();
                    while (it2.hasNext()) {
                        if (((NetworkPacket) it2.next()) instanceof SynchronizationPacket) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    logPortPrefixed("Bad first ack: " + acknowledgmentNumber);
                    return;
                } else {
                    this.connectionState = 3;
                    handleConnectionReset();
                }
            }
            if (this.unacknowledgedPackets.isEmpty()) {
                this.retransmissionTimer.cancel();
            }
            this.unacknowledgedPackets.notifyAll();
        }
    }

    /* renamed from: r */
    private void processOutOfOrderPackets() {
        synchronized (this.inputLock) {
            Iterator it = this.outOfOrderPackets.iterator();
            while (it.hasNext()) {
                NetworkPacket networkPacket = (NetworkPacket) it.next();
                if (readPacketData(networkPacket.getSequenceNumber(), incrementSequenceModulo255(this.connectionStats.getLastSequenceReceived())) == 0) {
                    this.connectionStats.setLastSequenceReceived(networkPacket.getSequenceNumber());
                    if ((networkPacket instanceof DataPacket) || (networkPacket instanceof ResetPacket) || (networkPacket instanceof FinalizationPacket)) {
                        this.acknowledgmentHistory.add(networkPacket);
                    }
                    it.remove();
                }
            }
            this.inputLock.notify();
        }
    }

    /* renamed from: d */
    protected void handleData(NetworkPacket networkPacket) throws IOException {
        try {
            this.datagramSocket.send(new DatagramPacket(networkPacket.serialize(), networkPacket.getLength(), this.peerAddress));
        } catch (IOException e) {
            if (!isClosed()) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    protected NetworkPacket dequeueIncomingPacket() throws IOException {
        try {
            if (this.receiveBuffer == null) {
                this.receiveBuffer = new byte[65535];
            }
            DatagramPacket datagramPacket = new DatagramPacket(this.receiveBuffer, this.receiveBuffer.length);
            this.datagramSocket.receive(datagramPacket);
            return NetworkPacket.decodeHeader(datagramPacket.getData(), 0, datagramPacket.getLength());
        } catch (IOException e) {
            if (!isClosed()) {
                e.printStackTrace();
                return null;
            }
            return null;
        }
    }

    /* renamed from: b */
    protected void clearIncomingPacketQueue() {
        this.datagramSocket.close();
    }

    /* renamed from: e */
    protected void handleSynPacket() {
        this.nullSegmentTimer.cancel();
        this.keepAliveTimer.cancel();
        this.connectionState = 4;
        Thread thread = new Thread() { // from class: a.a.h.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws InterruptedException {
                NetworkConnection.this.keepAliveTimer.stop();
                NetworkConnection.this.nullSegmentTimer.stop();
                try {
                    Thread.sleep(NetworkConnection.this.socketProfile.getNullSegmentTimeoutMs() * 2);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                NetworkConnection.this.retransmissionTimer.stop();
                NetworkConnection.this.cumulativeAckTimer.stop();
                NetworkConnection.this.clearIncomingPacketQueue();
                NetworkConnection.this.cleanupSession();
            }
        };
        thread.setName("ReliableSocket-Closing");
        thread.setDaemon(true);
        thread.start();
    }

    /* renamed from: a */
    protected synchronized void logPortPrefixed(String str) {
        System.out.println(getLocalPort() + ": " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int incrementSequenceModulo255(int i) {
        return (i + 1) % 255;
    }

    /* renamed from: a */
    private int readPacketData(int i, int i2) {
        if (i == i2) {
            return 0;
        }
        if (i < i2 && i2 - i > 127) {
            return 1;
        }
        if (i > i2 && i - i2 < 127) {
            return 1;
        }
        return -1;
    }

    /* renamed from: f */
    public synchronized void startCongestionControlTimers() {
        if (!this.isCongestionControlEnabled) {
            this.isCongestionControlEnabled = true;
            this.nullSegmentTimer.start();
            this.retransmissionTimer.start();
            this.cumulativeAckTimer.start();
            this.keepAliveTimer.start();
        }
    }

    /* renamed from: g */
    public synchronized void stopCongestionControlTimers() {
        if (this.isCongestionControlEnabled) {
            this.isCongestionControlEnabled = false;
            this.retransmissionTimer.stop();
            this.cumulativeAckTimer.stop();
            this.keepAliveTimer.stop();
            this.nullSegmentTimer.stop();
        }
    }
}
