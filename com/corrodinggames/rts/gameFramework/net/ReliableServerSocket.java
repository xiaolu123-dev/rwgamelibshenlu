package com.corrodinggames.rts.gameFramework.net;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: a.a.b */
/* loaded from: game-lib.jar:a/a/b.class */
public class ReliableServerSocket extends ServerSocket {

    /* renamed from: a */
    SocketAcceptancePolicy acceptancePolicy;

    /* renamed from: d */
    private DatagramSocket datagramSocket;

    /* renamed from: e */
    private int acceptTimeoutMs;

    /* renamed from: f */
    private int acceptQueueSize;

    /* renamed from: g */
    private boolean closed;

    /* renamed from: h */
    private ArrayList acceptedConnections;

    /* renamed from: i */
    private HashMap activeConnectionsMap;

    /* renamed from: j */
    private HashMap pendingConnectionsMap;

    /* renamed from: k */
    private HashMap datagramReceiverMap;

    /* renamed from: b */
    long lastLogTimeMs;

    /* renamed from: c */
    int logCounter;

    /* renamed from: l */
    private ConnectionEventListener eventListener;

    public ReliableServerSocket() {
        this(new DatagramSocket((SocketAddress) null), 0);
    }

    public ReliableServerSocket(int i, int i2, InetAddress inetAddress, boolean z) throws SocketException {
        DatagramSocket datagramSocket = new DatagramSocket((SocketAddress) null);
        datagramSocket.setReuseAddress(z);
        datagramSocket.bind(new InetSocketAddress(inetAddress, i));
        initializeServer(datagramSocket, i2);
    }

    public ReliableServerSocket(DatagramSocket datagramSocket, int i) {
        initializeServer(datagramSocket, i);
    }

    /* renamed from: a */
    public void initializeServer(DatagramSocket datagramSocket, int i) {
        if (datagramSocket == null) {
            throw new NullPointerException("sock");
        }
        this.datagramSocket = datagramSocket;
        this.acceptQueueSize = i <= 0 ? 50 : i;
        this.acceptedConnections = new ArrayList(this.acceptQueueSize);
        this.activeConnectionsMap = new HashMap();
        this.pendingConnectionsMap = new HashMap();
        this.datagramReceiverMap = new HashMap();
        this.eventListener = new ServerConnectionEventHandler(this);
        this.acceptTimeoutMs = 0;
        this.closed = false;
        new ReliableServerSocketThread(this).start();
    }

    /* renamed from: a */
    public void setAcceptancePolicy(SocketAcceptancePolicy socketAcceptancePolicy) {
        this.acceptancePolicy = socketAcceptancePolicy;
    }

    @Override // java.net.ServerSocket
    public Socket accept() throws SocketException {
        Socket socket;
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        synchronized (this.acceptedConnections) {
            do {
                if (this.acceptedConnections.isEmpty()) {
                    try {
                        if (this.acceptTimeoutMs == 0) {
                            this.acceptedConnections.wait();
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.acceptedConnections.wait(this.acceptTimeoutMs);
                            if (System.currentTimeMillis() - jCurrentTimeMillis >= this.acceptTimeoutMs) {
                                throw new SocketTimeoutException();
                            }
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    socket = (Socket) this.acceptedConnections.remove(0);
                }
            } while (!isClosed());
            throw new SocketException("Socket is closed");
        }
        return socket;
    }

    @Override // java.net.ServerSocket
    public synchronized void bind(SocketAddress socketAddress) throws SocketException {
        bind(socketAddress, 0);
    }

    @Override // java.net.ServerSocket
    public synchronized void bind(SocketAddress socketAddress, int i) throws SocketException {
        if (isClosed()) {
            throw new SocketException("Socket is closed");
        }
        this.datagramSocket.setReuseAddress(true);
        this.datagramSocket.bind(socketAddress);
    }

    @Override // java.net.ServerSocket, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (isClosed()) {
            return;
        }
        this.closed = true;
        synchronized (this.acceptedConnections) {
            this.acceptedConnections.clear();
            this.acceptedConnections.notify();
        }
        synchronized (this.activeConnectionsMap) {
            if (this.activeConnectionsMap.isEmpty()) {
                this.datagramSocket.close();
            }
        }
    }

    @Override // java.net.ServerSocket
    public InetAddress getInetAddress() {
        return this.datagramSocket.getInetAddress();
    }

    @Override // java.net.ServerSocket
    public int getLocalPort() {
        return this.datagramSocket.getLocalPort();
    }

    @Override // java.net.ServerSocket
    public SocketAddress getLocalSocketAddress() {
        return this.datagramSocket.getLocalSocketAddress();
    }

    @Override // java.net.ServerSocket
    public boolean isBound() {
        return this.datagramSocket.isBound();
    }

    @Override // java.net.ServerSocket
    public boolean isClosed() {
        return this.closed;
    }

    @Override // java.net.ServerSocket
    public void setSoTimeout(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        this.acceptTimeoutMs = i;
    }

    @Override // java.net.ServerSocket
    public int getSoTimeout() {
        return this.acceptTimeoutMs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void registerActiveConnection(SocketAddress socketAddress, ReliableSocketConnection reliableSocketConnection) {
        synchronized (this.activeConnectionsMap) {
            reliableSocketConnection.sendPacket(this.eventListener);
            this.activeConnectionsMap.put(socketAddress, reliableSocketConnection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ReliableSocketConnection unregisterActiveConnection(SocketAddress socketAddress) {
        ReliableSocketConnection reliableSocketConnection;
        synchronized (this.activeConnectionsMap) {
            reliableSocketConnection = (ReliableSocketConnection) this.activeConnectionsMap.remove(socketAddress);
            if (this.activeConnectionsMap.isEmpty() && isClosed()) {
                this.datagramSocket.close();
            }
        }
        return reliableSocketConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void logServerMessage(String str) {
        if (this.lastLogTimeMs + 5000 < System.currentTimeMillis()) {
            this.lastLogTimeMs = System.currentTimeMillis();
            this.logCounter = 0;
        }
        if (this.logCounter > 20) {
            return;
        }
        this.logCounter++;
        System.out.println(str);
    }
}
