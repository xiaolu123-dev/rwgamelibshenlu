package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.a.d */
/* loaded from: game-lib.jar:a/a/a/d.class */
public class FinalizationPacket extends NetworkPacket {
    protected FinalizationPacket() {
    }

    public FinalizationPacket(int i) {
        setHeaderFields(2, i, 6);
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    public String getPacketType() {
        return "FIN";
    }
}
