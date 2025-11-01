package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.a.a */
/* loaded from: game-lib.jar:a/a/a/a.class */
public class AcknowledgmentPacket extends NetworkPacket {
    protected AcknowledgmentPacket() {
    }

    public AcknowledgmentPacket(int i, int i2) {
        setHeaderFields(64, i, 6);
        setAcknowledgmentNumber(i2);
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    public String getPacketType() {
        return "ACK";
    }
}
