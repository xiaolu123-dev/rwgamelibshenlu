package com.corrodinggames.rts.gameFramework.net;

import com.corrodinggames.rts.gameFramework.net.AcknowledgmentPacket;
import com.corrodinggames.rts.gameFramework.net.NetworkPacket;
import com.corrodinggames.rts.gameFramework.net.SynchronizationPacket;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.SocketAddress;
import java.util.Iterator;
import java.util.Map;

/* renamed from: a.a.d */
/* loaded from: game-lib.jar:a/a/d.class */
class ReliableServerSocketThread extends Thread {

    /* renamed from: a */
    final /* synthetic */ ReliableServerSocket serverSocket;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReliableServerSocketThread(ReliableServerSocket reliableServerSocket) {
        super("ReliableServerSocket");
        this.serverSocket = reliableServerSocket;
        setDaemon(true);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IOException {
        ReliableSocketConnection reliableSocketConnection;
        PendingConnection pendingConnection;
        SocketAcceptancePolicy socketAcceptancePolicy;
        byte[] bArr = new byte[65535];
        while (true) {
            DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length);
            SocketAddress socketAddress = null;
            try {
                try {
                    this.serverSocket.datagramSocket.receive(datagramPacket);
                    socketAddress = datagramPacket.getSocketAddress();
                    synchronized (this.serverSocket.activeConnectionsMap) {
                        DatagramBytesReceiver datagramBytesReceiver = (DatagramBytesReceiver) this.serverSocket.datagramReceiverMap.get(socketAddress);
                        if (datagramBytesReceiver == null) {
                            synchronized (this.serverSocket.activeConnectionsMap) {
                                reliableSocketConnection = (ReliableSocketConnection) this.serverSocket.activeConnectionsMap.get(socketAddress);
                            }
                            if (reliableSocketConnection != null || (socketAcceptancePolicy = this.serverSocket.acceptancePolicy) == null || socketAcceptancePolicy.shouldAcceptPeer(socketAddress)) {
                                NetworkPacket networkPacketDecodeHeader = NetworkPacket.decodeHeader(datagramPacket.getData(), 0, datagramPacket.getLength());
                                if (!this.serverSocket.isClosed() && reliableSocketConnection == null) {
                                    if (networkPacketDecodeHeader instanceof SynchronizationPacket) {
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        if (this.serverSocket.pendingConnectionsMap.size() > 0) {
                                            int i = 10000;
                                            if (this.serverSocket.pendingConnectionsMap.size() > 20) {
                                                i = 5000;
                                            }
                                            if (this.serverSocket.pendingConnectionsMap.size() > 200) {
                                                i = 3000;
                                            }
                                            Iterator it = this.serverSocket.pendingConnectionsMap.entrySet().iterator();
                                            while (it.hasNext()) {
                                                if (((PendingConnection) ((Map.Entry) it.next()).getValue()).createdAtMs + i < jCurrentTimeMillis) {
                                                    it.remove();
                                                }
                                            }
                                        }
                                        PendingConnection pendingConnection2 = (PendingConnection) this.serverSocket.pendingConnectionsMap.get(socketAddress);
                                        if (pendingConnection2 != null) {
                                            pendingConnection2.reliableSocketConnection.handlePacket((SynchronizationPacket) networkPacketDecodeHeader);
                                        } else {
                                            PendingConnection pendingConnection3 = new PendingConnection();
                                            pendingConnection3.createdAtMs = jCurrentTimeMillis;
                                            pendingConnection3.reliableSocketConnection = new ReliableSocketConnection(this.serverSocket, this.serverSocket.datagramSocket, socketAddress);
                                            pendingConnection3.reliableSocketConnection.handlePacket((SynchronizationPacket) networkPacketDecodeHeader);
                                            this.serverSocket.pendingConnectionsMap.put(socketAddress, pendingConnection3);
                                        }
                                    }
                                    if ((networkPacketDecodeHeader instanceof AcknowledgmentPacket) && (pendingConnection = (PendingConnection) this.serverSocket.pendingConnectionsMap.get(socketAddress)) != null) {
                                        ReliableSocketConnection reliableSocketConnection2 = pendingConnection.reliableSocketConnection;
                                        if (!reliableSocketConnection2.isValidAcknowledgment(networkPacketDecodeHeader)) {
                                            this.serverSocket.logServerMessage("lightweight ack failed ack:" + networkPacketDecodeHeader.getAcknowledgmentNumber());
                                        } else {
                                            this.serverSocket.registerActiveConnection(socketAddress, reliableSocketConnection2);
                                            reliableSocketConnection = reliableSocketConnection2;
                                            this.serverSocket.pendingConnectionsMap.remove(socketAddress);
                                        }
                                    }
                                }
                                if (reliableSocketConnection != null) {
                                    reliableSocketConnection.enqueueIncomingPacket(networkPacketDecodeHeader);
                                }
                            }
                        } else {
                            datagramBytesReceiver.onBytesReceived(datagramPacket.getData(), datagramPacket.getLength());
                        }
                    }
                } catch (IOException e) {
                    this.serverSocket.logServerMessage("IOException receiving packet:" + e.getMessage() + " isConnected:" + this.serverSocket.datagramSocket.isConnected());
                    if (!this.serverSocket.datagramSocket.isConnected()) {
                        this.serverSocket.close();
                    }
                    throw new IOException(e);
                }
            } catch (IOException e2) {
                if (!this.serverSocket.isClosed()) {
                    this.serverSocket.logServerMessage("IOException client " + socketAddress + " - " + e2.getMessage());
                } else {
                    return;
                }
            } catch (IllegalArgumentException e3) {
                if (!this.serverSocket.isClosed()) {
                    this.serverSocket.logServerMessage("IllegalArgumentException " + socketAddress + " - " + e3.getMessage());
                } else {
                    return;
                }
            }
        }
    }
}
