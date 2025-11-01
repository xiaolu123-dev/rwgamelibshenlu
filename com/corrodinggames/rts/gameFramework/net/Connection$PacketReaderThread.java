package com.corrodinggames.rts.gameFramework.net;

import com.corrodinggames.rts.gameFramework.net.AcknowledgmentPacket;
import com.corrodinggames.rts.gameFramework.net.NetworkPacket;
import com.corrodinggames.rts.gameFramework.net.SelectiveAcknowledgmentPacket;
import com.corrodinggames.rts.gameFramework.net.SynchronizationPacket;
import java.io.IOException;

/* renamed from: a.a.m */
/* loaded from: game-lib.jar:a/a/m.class */
class Connection$PacketReaderThread extends Thread {
    final /* synthetic */ NetworkConnection a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Connection$PacketReaderThread(NetworkConnection networkConnection) {
        super("ReliableSocket");
        this.a = networkConnection;
        setDaemon(true);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            try {
                NetworkPacket networkPacketDequeueIncomingPacketAndLog = this.a.dequeueIncomingPacketAndLog();
                if (networkPacketDequeueIncomingPacketAndLog != null) {
                    if (networkPacketDequeueIncomingPacketAndLog instanceof SynchronizationPacket) {
                        this.a.handlePacket((SynchronizationPacket) networkPacketDequeueIncomingPacketAndLog);
                    } else if (networkPacketDequeueIncomingPacketAndLog instanceof SelectiveAcknowledgmentPacket) {
                        this.a.log((SelectiveAcknowledgmentPacket) networkPacketDequeueIncomingPacketAndLog);
                    } else if (!(networkPacketDequeueIncomingPacketAndLog instanceof AcknowledgmentPacket)) {
                        this.a.stopPacketTimers(networkPacketDequeueIncomingPacketAndLog);
                    }
                    this.a.processPacket(networkPacketDequeueIncomingPacketAndLog);
                } else {
                    return;
                }
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
    }
}
