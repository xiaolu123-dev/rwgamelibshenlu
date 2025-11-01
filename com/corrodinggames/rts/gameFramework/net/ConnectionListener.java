package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.p */
/* loaded from: game-lib.jar:a/a/p.class */
public interface ConnectionListener {
    /* renamed from: a */
    void onConnected();

    /* renamed from: b */
    void onClosed();

    /* renamed from: c */
    void onPacketReceived();

    /* renamed from: d */
    void onPacketSent();
}
