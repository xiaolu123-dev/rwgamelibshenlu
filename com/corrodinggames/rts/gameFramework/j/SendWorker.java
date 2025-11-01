package com.corrodinggames.rts.gameFramework.j;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;

/* renamed from: com.corrodinggames.rts.gameFramework.j.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/e.class */
final class SendWorker implements Runnable {

    /* renamed from: b */
    OutputStream outputStream;

    /* renamed from: c */
    BufferedOutputStream bufferedOutputStream;

    /* renamed from: d */
    DataOutputStream dataOutputStream;

    /* renamed from: f */
    final /* synthetic */ NetworkConnection networkConnection;

    /* renamed from: a */
    Boolean running = true;

    /* renamed from: e */
    com.corrodinggames.rts.gameFramework.utility.w scratchBuffer = new com.corrodinggames.rts.gameFramework.utility.w();

    /* renamed from: a */
    public synchronized void enqueueOutgoingPacket(PacketData packetData) {
        if (this.networkConnection.disconnecting) {
            return;
        }
        this.networkConnection.outgoingPackets.add(packetData);
        notifyAll();
    }

    /* renamed from: a */
    public synchronized void notifySendLoop() {
        notifyAll();
    }

    /* renamed from: b */
    public synchronized void waitForPackets() throws InterruptedException {
        try {
            if (this.networkConnection.outgoingPackets.isEmpty() && !this.networkConnection.disconnecting && !this.networkConnection.localDisconnectRequested) {
                wait(10000L);
            }
        } catch (InterruptedException e) {
        }
    }

    SendWorker(NetworkConnection networkConnection) {
        this.networkConnection = networkConnection;
        this.outputStream = networkConnection.socket.getOutputStream();
        this.bufferedOutputStream = new BufferedOutputStream(this.outputStream);
        this.dataOutputStream = new DataOutputStream(this.bufferedOutputStream);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x01e7, code lost:
    
        r6.networkConnection.disconnecting = true;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.j.SendWorker.run():void");
    }
}
