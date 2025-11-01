package com.corrodinggames.rts.gameFramework.net;

import com.corrodinggames.rts.gameFramework.net.NetworkPacket;
import java.net.DatagramSocket;
import java.net.SocketAddress;
import java.util.ArrayList;

/* renamed from: a.a.e */
/* loaded from: game-lib.jar:a/a/e.class */
class ReliableSocketConnection extends NetworkConnection {

    /* renamed from: a */
    boolean isInitialized;

    /* renamed from: i */
    private ArrayList incomingPacketQueue;

    /* renamed from: b */
    final /* synthetic */ ReliableServerSocket serverSocket;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReliableSocketConnection(ReliableServerSocket reliableServerSocket, DatagramSocket datagramSocket, SocketAddress socketAddress) {
        super(datagramSocket);
        this.serverSocket = reliableServerSocket;
        this.peerAddress = socketAddress;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkConnection
    /* renamed from: a */
    protected void initConnection(DatagramSocket datagramSocket, ReliableSocketProfile reliableSocketProfile) {
        this.incomingPacketQueue = new ArrayList();
        this.datagramSocket = datagramSocket;
        this.socketProfile = reliableSocketProfile;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkConnection
    /* renamed from: a */
    protected NetworkPacket dequeueIncomingPacket() {
        NetworkPacket networkPacket;
        synchronized (this.incomingPacketQueue) {
            while (this.incomingPacketQueue.isEmpty()) {
                try {
                    this.incomingPacketQueue.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            networkPacket = (NetworkPacket) this.incomingPacketQueue.remove(0);
        }
        return networkPacket;
    }

    /* renamed from: a */
    protected void enqueueIncomingPacket(NetworkPacket networkPacket) {
        synchronized (this.incomingPacketQueue) {
            if (!this.isInitialized) {
                this.isInitialized = true;
                super.initConnection(this.datagramSocket, this.socketProfile);
            }
            this.incomingPacketQueue.add(networkPacket);
            this.incomingPacketQueue.notify();
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkConnection
    /* renamed from: b */
    protected void clearIncomingPacketQueue() {
        synchronized (this.incomingPacketQueue) {
            this.incomingPacketQueue.clear();
            this.incomingPacketQueue.add(null);
            this.incomingPacketQueue.notify();
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkConnection
    /* renamed from: a */
    protected void logPortPrefixed(String str) {
        System.out.println(getPort() + ": " + str);
    }
}
