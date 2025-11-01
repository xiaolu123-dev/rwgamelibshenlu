package com.corrodinggames.rts.gameFramework.net;

import java.io.IOException;

/* renamed from: a.a.a.g */
/* loaded from: game-lib.jar:a/a/a/g.class */
public class SynchronizationPacket extends NetworkPacket {

    /* renamed from: a */
    private int rudpVersion;

    /* renamed from: b */
    private int gameVersion;

    /* renamed from: c */
    private int optionFlags;

    /* renamed from: d */
    private int maxSegmentSize;

    /* renamed from: e */
    private int retransmissionTimeoutMs;

    /* renamed from: f */
    private int cumulativeAckTimeoutMs;

    /* renamed from: g */
    private int nullPacketTimeoutMs;

    /* renamed from: h */
    private int maxRetransmissions;

    /* renamed from: i */
    private int maxCumulativeAcks;

    /* renamed from: j */
    private int maxOutOfOrderPackets;

    /* renamed from: k */
    private int maxAutoResets;

    protected SynchronizationPacket() {
    }

    public SynchronizationPacket(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        setHeaderFields(-128, i, 22);
        this.rudpVersion = 1;
        this.gameVersion = i2;
        this.optionFlags = 1;
        this.maxSegmentSize = i3;
        this.retransmissionTimeoutMs = i4;
        this.cumulativeAckTimeoutMs = i5;
        this.nullPacketTimeoutMs = i6;
        this.maxRetransmissions = i7;
        this.maxCumulativeAcks = i8;
        this.maxOutOfOrderPackets = i9;
        this.maxAutoResets = i10;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    public String getPacketType() {
        return "SYN";
    }

    /* renamed from: c */
    public int getGameVersion() {
        return this.gameVersion;
    }

    /* renamed from: e */
    public int getMaxSegmentSize() {
        return this.maxSegmentSize;
    }

    /* renamed from: f */
    public int getRetransmissionTimeoutMs() {
        return this.retransmissionTimeoutMs;
    }

    /* renamed from: g */
    public int getCumulativeAckTimeoutMs() {
        return this.cumulativeAckTimeoutMs;
    }

    /* renamed from: h */
    public int getNullPacketTimeoutMs() {
        return this.nullPacketTimeoutMs;
    }

    /* renamed from: i */
    public int getMaxRetransmissions() {
        return this.maxRetransmissions;
    }

    /* renamed from: j */
    public int getMaxCumulativeAcks() {
        return this.maxCumulativeAcks;
    }

    /* renamed from: k */
    public int getMaxOutOfOrderPackets() {
        return this.maxOutOfOrderPackets;
    }

    /* renamed from: l */
    public int getMaxAutoResets() {
        return this.maxAutoResets;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: d */
    public byte[] serialize() {
        byte[] bArrSerialize = super.serialize();
        bArrSerialize[4] = (byte) ((this.rudpVersion << 4) & 255);
        bArrSerialize[5] = (byte) (this.gameVersion & 255);
        bArrSerialize[6] = (byte) (this.optionFlags & 255);
        bArrSerialize[7] = 0;
        bArrSerialize[8] = (byte) ((this.maxSegmentSize >>> 8) & 255);
        bArrSerialize[9] = (byte) ((this.maxSegmentSize >>> 0) & 255);
        bArrSerialize[10] = (byte) ((this.retransmissionTimeoutMs >>> 8) & 255);
        bArrSerialize[11] = (byte) ((this.retransmissionTimeoutMs >>> 0) & 255);
        bArrSerialize[12] = (byte) ((this.cumulativeAckTimeoutMs >>> 8) & 255);
        bArrSerialize[13] = (byte) ((this.cumulativeAckTimeoutMs >>> 0) & 255);
        bArrSerialize[14] = (byte) ((this.nullPacketTimeoutMs >>> 8) & 255);
        bArrSerialize[15] = (byte) ((this.nullPacketTimeoutMs >>> 0) & 255);
        bArrSerialize[16] = (byte) (this.maxRetransmissions & 255);
        bArrSerialize[17] = (byte) (this.maxCumulativeAcks & 255);
        bArrSerialize[18] = (byte) (this.maxOutOfOrderPackets & 255);
        bArrSerialize[19] = (byte) (this.maxAutoResets & 255);
        return bArrSerialize;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.NetworkPacket
    /* renamed from: a */
    protected void deserializePayload(byte[] bArr, int i, int i2) throws IOException {
        super.deserializePayload(bArr, i, i2);
        if (i2 < 22) {
            throw new IOException("Invalid SYN segment");
        }
        this.rudpVersion = (bArr[i + 4] & 255) >>> 4;
        if (this.rudpVersion != 1) {
            throw new IOException("Invalid RUDP version:" + this.rudpVersion);
        }
        this.gameVersion = bArr[i + 5] & 255;
        this.optionFlags = bArr[i + 6] & 255;
        this.maxSegmentSize = ((bArr[i + 8] & 255) << 8) | ((bArr[i + 9] & 255) << 0);
        this.retransmissionTimeoutMs = ((bArr[i + 10] & 255) << 8) | ((bArr[i + 11] & 255) << 0);
        this.cumulativeAckTimeoutMs = ((bArr[i + 12] & 255) << 8) | ((bArr[i + 13] & 255) << 0);
        this.nullPacketTimeoutMs = ((bArr[i + 14] & 255) << 8) | ((bArr[i + 15] & 255) << 0);
        this.maxRetransmissions = bArr[i + 16] & 255;
        this.maxCumulativeAcks = bArr[i + 17] & 255;
        this.maxOutOfOrderPackets = bArr[i + 18] & 255;
        this.maxAutoResets = bArr[i + 19] & 255;
    }
}
