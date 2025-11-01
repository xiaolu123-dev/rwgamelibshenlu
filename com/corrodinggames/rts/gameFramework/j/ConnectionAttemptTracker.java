package com.corrodinggames.rts.gameFramework.j;

import java.net.InetAddress;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ap */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ap.class */
class ConnectionAttemptTracker {
    InetAddress a;
    int b = 1;
    boolean c;
    boolean d;
    final /* synthetic */ ConnectionAcceptor e;

    ConnectionAttemptTracker(ConnectionAcceptor connectionAcceptor) {
        this.e = connectionAcceptor;
    }
}
