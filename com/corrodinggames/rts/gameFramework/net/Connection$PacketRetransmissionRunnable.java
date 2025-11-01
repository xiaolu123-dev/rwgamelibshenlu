package com.corrodinggames.rts.gameFramework.net;

import com.corrodinggames.rts.gameFramework.net.NetworkPacket;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: a.a.n */
/* loaded from: game-lib.jar:a/a/n.class */
class Connection$PacketRetransmissionRunnable implements Runnable {
    final /* synthetic */ NetworkConnection a;

    private Connection$PacketRetransmissionRunnable(NetworkConnection networkConnection) {
        this.a = networkConnection;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.a.unacknowledgedPackets) {
            Iterator it = this.a.unacknowledgedPackets.iterator();
            while (it.hasNext()) {
                try {
                    this.a.startPacketTimers((NetworkPacket) it.next());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
