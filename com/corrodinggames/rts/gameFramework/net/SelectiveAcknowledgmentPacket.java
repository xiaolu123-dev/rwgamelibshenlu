package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.a.c */
/* loaded from: game-lib.jar:a/a/a/c.class */
public class SelectiveAcknowledgmentPacket extends AcknowledgmentPacket {

    /* renamed from: a */
    private int[] selectiveAckSequenceList;

    protected SelectiveAcknowledgmentPacket() {
    }

    public SelectiveAcknowledgmentPacket(int i, int i2, int[] iArr) {
        setHeaderFields(32, i, 6 + iArr.length);
        setAcknowledgmentNumber(i2);
        this.selectiveAckSequenceList = iArr;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.AcknowledgmentPacket, com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    public String getPacketType() {
        return "EAK";
    }

    /* renamed from: c */
    public int[] getSelectiveAckList() {
        return this.selectiveAckSequenceList;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: d */
    public byte[] serialize() {
        byte[] bArrD = super.serialize();
        for (int i = 0; i < this.selectiveAckSequenceList.length; i++) {
            bArrD[4 + i] = (byte) (this.selectiveAckSequenceList[i] & 255);
        }
        return bArrD;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    protected void deserializePayload(byte[] bArr, int i, int i2) {
        super.deserializePayload(bArr, i, i2);
        this.selectiveAckSequenceList = new int[i2 - 6];
        for (int i3 = 0; i3 < this.selectiveAckSequenceList.length; i3++) {
            this.selectiveAckSequenceList[i3] = bArr[i + 4 + i3] & 255;
        }
    }
}
