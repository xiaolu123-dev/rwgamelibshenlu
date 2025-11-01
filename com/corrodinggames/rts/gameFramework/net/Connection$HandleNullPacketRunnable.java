package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.j */
/* loaded from: game-lib.jar:a/a/j.class */
class Connection$HandleNullPacketRunnable implements Runnable {
    final /* synthetic */ NetworkConnection a;

    private Connection$HandleNullPacketRunnable(NetworkConnection networkConnection) {
        this.a = networkConnection;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.sendKeepAlivePacket();
    }
}
