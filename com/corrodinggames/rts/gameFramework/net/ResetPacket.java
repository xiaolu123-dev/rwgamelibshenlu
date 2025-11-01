package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.a.f */
/* loaded from: game-lib.jar:a/a/a/f.class */
public class ResetPacket extends NetworkPacket {
    protected ResetPacket() {
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    public String getPacketType() {
        return "RST";
    }
}
