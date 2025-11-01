package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.a.e */
/* loaded from: game-lib.jar:a/a/a/e.class */
public class KeepAlivePacket extends NetworkPacket {
    protected KeepAlivePacket() {
    }

    public KeepAlivePacket(int i) {
        setHeaderFields(8, i, 6);
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    public String getPacketType() {
        return "NUL";
    }
}
