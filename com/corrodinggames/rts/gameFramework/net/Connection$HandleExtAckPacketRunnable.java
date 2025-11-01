package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.k */
/* loaded from: game-lib.jar:a/a/k.class */
class Connection$HandleExtAckPacketRunnable implements Runnable {
    final /* synthetic */ NetworkConnection a;

    private Connection$HandleExtAckPacketRunnable(NetworkConnection networkConnection) {
        this.a = networkConnection;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.retransmitPending();
    }
}
