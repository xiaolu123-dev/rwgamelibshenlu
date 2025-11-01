package com.corrodinggames.rts.gameFramework.net;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import java.io.IOException;

/* renamed from: a.a.a.h */
/* loaded from: game-lib.jar:a/a/a/h.class */
public abstract class NetworkPacket {

    /* renamed from: a */
    private int controlFlags;

    /* renamed from: b */
    private int length;

    /* renamed from: c */
    private int sequenceNumber;

    /* renamed from: e */
    private int channel = 0;

    /* renamed from: d */
    private int acknowledgmentNumber = -1;

    /* renamed from: a */
    public abstract String getPacketType();

    protected NetworkPacket() {
    }

    /* renamed from: m */
    public int getSequenceNumber() {
        return this.sequenceNumber;
    }

    /* renamed from: b */
    public int getLength() {
        return this.length;
    }

    /* renamed from: a */
    public void setAcknowledgmentNumber(int i) {
        this.controlFlags |= 64;
        this.acknowledgmentNumber = i;
    }

    /* renamed from: n */
    public int getAcknowledgmentNumber() {
        if ((this.controlFlags & 64) == 64) {
            return this.acknowledgmentNumber;
        }
        return -1;
    }

    /* renamed from: o */
    public int getChannel() {
        return this.channel;
    }

    /* renamed from: b */
    public void setChannel(int i) {
        this.channel = i;
    }

    /* renamed from: d */
    public byte[] serialize() {
        byte[] bArr = new byte[getLength()];
        bArr[0] = (byte) (this.controlFlags & 255);
        bArr[1] = (byte) (this.length & 255);
        bArr[2] = (byte) (this.sequenceNumber & 255);
        bArr[3] = (byte) (this.acknowledgmentNumber & 255);
        return bArr;
    }

    public String toString() {
        return getPacketType() + " [ SEQ = " + getSequenceNumber() + ", ACK = " + (getAcknowledgmentNumber() >= 0 ? VariableScope.nullOrMissingString + getAcknowledgmentNumber() : "N/A") + ", LEN = " + getLength() + " ]";
    }

    /* renamed from: b */
    public static NetworkPacket decodeHeader(byte[] bArr, int i, int i2) throws IOException {
        NetworkPacket dataPacket = null;
        if (i2 < 6) {
            throw new IOException("Invalid segment:" + i2);
        }
        byte b = bArr[i];
        if ((b & (-128)) != 0) {
            dataPacket = new SynchronizationPacket();
        } else if ((b & 8) != 0) {
            dataPacket = new KeepAlivePacket();
        } else if ((b & 32) != 0) {
            dataPacket = new SelectiveAcknowledgmentPacket();
        } else if ((b & 16) != 0) {
            dataPacket = new ResetPacket();
        } else if ((b & 2) != 0) {
            dataPacket = new FinalizationPacket();
        } else if ((b & 64) != 0) {
            if (i2 == 6) {
                dataPacket = new AcknowledgmentPacket();
            } else {
                dataPacket = new DataPacket();
            }
        }
        if (dataPacket == null) {
            throw new IOException("Invalid segment");
        }
        dataPacket.deserializePayload(bArr, i, i2);
        return dataPacket;
    }

    /* renamed from: a */
    protected void setHeaderFields(int i, int i2, int i3) {
        this.controlFlags = i;
        this.sequenceNumber = i2;
        this.length = i3;
    }

    /* renamed from: a */
    protected void deserializePayload(byte[] bArr, int i, int i2) {
        this.controlFlags = bArr[i] & 255;
        this.length = bArr[i + 1] & 255;
        this.sequenceNumber = bArr[i + 2] & 255;
        this.acknowledgmentNumber = bArr[i + 3] & 255;
    }
}
