package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.appFramework.AppFrameworkUtils;
import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.corrodinggames.rts.gameFramework.utility.j */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/j.class */
public class AssetInputStream extends InputStream {

    /* renamed from: a */
    InputStream inputStream;

    /* renamed from: b */
    String path;

    /* renamed from: c */
    String assetPath;

    /* renamed from: d */
    boolean closed;

    /* renamed from: e */
    String buildVersion;

    /* renamed from: a */
    public boolean isDirect() {
        if (this.inputStream instanceof FileInputStream) {
            return true;
        }
        if (!GameEngine.isPCVersion() && this.assetPath != null) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public FileDescriptor getFileDescriptor() {
        if (this.inputStream instanceof FileInputStream) {
            return ((FileInputStream) this.inputStream).getFD();
        }
        if (!GameEngine.isPCVersion() && this.assetPath != null) {
            return AppFrameworkUtils.getContext().d().b(this.assetPath).getFileDescriptor();
        }
        throw new RuntimeException("AssetInputStream: unexpected stream for: " + this.path);
    }

    private AssetInputStream() {
    }

    public AssetInputStream(InputStream inputStream, String str, String str2) throws FileNotFoundException {
        if (inputStream == null) {
            throw new FileNotFoundException();
        }
        this.inputStream = inputStream;
        this.path = str;
        this.assetPath = str2;
        this.buildVersion = GameEngine.getBuildVersion();
    }

    public AssetInputStream(FileInputStream fileInputStream, String str) throws FileNotFoundException {
        if (fileInputStream == null) {
            throw new FileNotFoundException();
        }
        this.inputStream = fileInputStream;
        this.path = str;
        this.buildVersion = GameEngine.getBuildVersion();
    }

    public AssetInputStream(InputStream inputStream, String str) throws FileNotFoundException {
        if (inputStream == null) {
            throw new FileNotFoundException();
        }
        this.inputStream = inputStream;
        this.path = str;
        this.buildVersion = GameEngine.getBuildVersion();
    }

    /* renamed from: c */
    public long lastModified() {
        if (!GameEngine.isPCVersion()) {
            return -1L;
        }
        if (this.path == null) {
            return -2L;
        }
        return new File(this.path).lastModified();
    }

    /* renamed from: d */
    public String getPath() {
        return this.path;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.closed = true;
        this.inputStream.close();
    }

    protected void finalize() {
        if (!this.closed) {
            GameEngine.getScaledValue("AssetInputStream was finalized with being closed");
            GameEngine.getScaledValue(this.buildVersion);
        }
    }

    public boolean equals(Object obj) {
        return this.inputStream.equals(obj);
    }

    public int hashCode() {
        return this.inputStream.hashCode();
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.inputStream.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.inputStream.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        return this.inputStream.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return this.inputStream.read(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.inputStream.read(bArr);
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.inputStream.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        return this.inputStream.skip(j);
    }

    public String toString() {
        return this.inputStream.toString();
    }
}
