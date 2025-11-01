package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.i */
/* loaded from: game-lib.jar:a/a/i.class */
class ConnectionStats {

    /* renamed from: a */
    private int nextSequenceToSend;

    /* renamed from: b */
    private int lastSequenceReceived;

    /* renamed from: c */
    private int sentPacketCount;

    /* renamed from: d */
    private int receivedPacketCount;

    /* renamed from: e */
    private int droppedPacketCount;

    /* renamed from: a */
    public synchronized int nextSequenceToSendAndIncrement() {
        int iIncrementSequenceModulo255 = NetworkConnection.incrementSequenceModulo255(this.nextSequenceToSend);
        this.nextSequenceToSend = iIncrementSequenceModulo255;
        return iIncrementSequenceModulo255;
    }

    /* renamed from: a */
    public synchronized int setNextSequenceToSend(int i) {
        this.nextSequenceToSend = i;
        return this.nextSequenceToSend;
    }

    /* renamed from: b */
    public synchronized int setLastSequenceReceived(int i) {
        this.lastSequenceReceived = i;
        return this.lastSequenceReceived;
    }

    /* renamed from: b */
    public synchronized int getLastSequenceReceived() {
        return this.lastSequenceReceived;
    }

    /* renamed from: c */
    public synchronized void incrementSentPackets() {
        this.sentPacketCount++;
    }

    /* renamed from: d */
    public synchronized int getSentPacketCount() {
        return this.sentPacketCount;
    }

    /* renamed from: e */
    public synchronized int drainSentPacketCount() {
        int i = this.sentPacketCount;
        this.sentPacketCount = 0;
        return i;
    }

    /* renamed from: f */
    public synchronized void incrementReceivedPackets() {
        this.receivedPacketCount++;
    }

    /* renamed from: g */
    public synchronized int getReceivedPacketCount() {
        return this.receivedPacketCount;
    }

    /* renamed from: h */
    public synchronized int drainReceivedPacketCount() {
        int i = this.receivedPacketCount;
        this.receivedPacketCount = 0;
        return i;
    }

    /* renamed from: i */
    public synchronized void incrementDroppedPackets() {
        this.droppedPacketCount++;
    }

    /* renamed from: j */
    public synchronized int getDroppedPacketCount() {
        return this.droppedPacketCount;
    }

    /* renamed from: k */
    public synchronized int drainDroppedPacketCount() {
        int i = this.droppedPacketCount;
        this.droppedPacketCount = 0;
        return i;
    }

    /* renamed from: l */
    public synchronized void reset() {
        this.receivedPacketCount = 0;
        this.droppedPacketCount = 0;
        this.sentPacketCount = 0;
    }
}
