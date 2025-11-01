package com.corrodinggames.rts.gameFramework.net;

import java.io.InputStream;
import java.net.SocketException;

/* renamed from: a.a.o */
/* loaded from: game-lib.jar:a/a/o.class */
class ConnectionInputStream extends InputStream {

    /* renamed from: a */
    protected NetworkConnection connection;

    /* renamed from: b */
    protected byte[] readBuffer;

    /* renamed from: c */
    protected int readOffset;

    /* renamed from: d */
    protected int bufferedBytes;

    public ConnectionInputStream(NetworkConnection networkConnection) {
        if (networkConnection == null) {
            throw new NullPointerException("sock");
        }
        this.connection = networkConnection;
        this.readBuffer = new byte[this.connection.getReceiveBufferSize()];
        this.bufferedBytes = 0;
        this.readOffset = 0;
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        if (fillReceiveBuffer() < 0) {
            return -1;
        }
        byte[] bArr = this.readBuffer;
        int i = this.readOffset;
        this.readOffset = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException();
        }
        if (i < 0 || i2 < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        if (fillReceiveBuffer() < 0) {
            return -1;
        }
        int iMin = Math.min(available(), i2);
        System.arraycopy(this.readBuffer, this.readOffset, bArr, i, iMin);
        this.readOffset += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.bufferedBytes - this.readOffset;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws SocketException {
        this.connection.shutdownInput();
    }

    /* renamed from: a */
    private int fillReceiveBuffer() {
        if (available() == 0) {
            this.bufferedBytes = this.connection.receiveDatagramBytes(this.readBuffer, 0, this.readBuffer.length);
            this.readOffset = 0;
        }
        return this.bufferedBytes;
    }
}
