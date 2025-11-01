package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.a.b */
/* loaded from: game-lib.jar:a/a/a/b.class */
public class DataPacket extends NetworkPacket {

    /* renamed from: a */
    private byte[] payload;

    protected DataPacket() {
    }

    public DataPacket(int i, int i2, byte[] bArr, int i3, int i4) {
        setHeaderFields(64, i, 6);
        setAcknowledgmentNumber(i2);
        this.payload = new byte[i4];
        System.arraycopy(bArr, i3, this.payload, 0, i4);
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: b */
    public int getLength() {
        return this.payload.length + super.getLength();
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    public String getPacketType() {
        return "DAT";
    }

    /* renamed from: c */
    public byte[] getPayloadBytes() {
        return this.payload;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: d */
    public byte[] serialize() {
        byte[] bArrSerialize = super.serialize();
        System.arraycopy(this.payload, 0, bArrSerialize, 6, this.payload.length);
        return bArrSerialize;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    public void deserializePayload(byte[] bArr, int i, int i2) {
        super.deserializePayload(bArr, i, i2);
        this.payload = new byte[i2 - 6];
        System.arraycopy(bArr, i + 6, this.payload, 0, this.payload.length);
    }
}
