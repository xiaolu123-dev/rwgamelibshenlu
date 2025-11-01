package com.corrodinggames.rts.gameFramework.net;

import com.corrodinggames.rts.gameFramework.net.KeepAlivePacket;
import java.io.IOException;

/* renamed from: a.a.l */
/* loaded from: game-lib.jar:a/a/l.class */
class Connection$CloseIfEmptyRunnable implements Runnable {
    final /* synthetic */ NetworkConnection a;

    private Connection$CloseIfEmptyRunnable(NetworkConnection networkConnection) {
        this.a = networkConnection;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.a.unacknowledgedPackets) {
            if (this.a.unacknowledgedPackets.isEmpty()) {
                try {
                    this.a.closeImpl(new KeepAlivePacket(this.a.connectionStats.nextSequenceToSendAndIncrement()));
                } catch (IOException e) {
                    if (NetworkConnection.DEBUG) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
