package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.s */
/* loaded from: game-lib.jar:a/a/s.class */
public interface ConnectionEventListener {
    /* renamed from: a */
    void onConnected(NetworkConnection networkConnection);

    /* renamed from: b */
    void onConnectFailed(NetworkConnection networkConnection);

    /* renamed from: c */
    void onClosed(NetworkConnection networkConnection);

    /* renamed from: d */
    void onTimeout(NetworkConnection networkConnection);

    /* renamed from: e */
    void onPacketReceived(NetworkConnection networkConnection);
}
