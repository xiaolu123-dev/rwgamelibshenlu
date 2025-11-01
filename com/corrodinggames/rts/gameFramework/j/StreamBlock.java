package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.corrodinggames.rts.gameFramework.j.at */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/at.class */
public class StreamBlock {

    /* renamed from: a */
    public GZIPOutputStream gzipStream;

    /* renamed from: b */
    public BufferedOutputStream bufferedStream;

    /* renamed from: c */
    public String blockName;

    /* renamed from: e */
    public DataOutputStream dataOut;

    /* renamed from: f */
    public boolean deferClose = false;

    /* renamed from: d */
    public ByteArrayOutputStream buffer = new ByteArrayOutputStream();

    /* renamed from: a */
    public void flush() {
        this.dataOut.flush();
        if (this.bufferedStream != null) {
            this.bufferedStream.flush();
        }
        if (this.gzipStream != null) {
            this.gzipStream.finish();
        }
    }

    /* renamed from: b */
    public void close() {
        if (!this.deferClose) {
            this.dataOut.close();
        } else {
            GameEngine.getGameContext("TODO: Cannot yet close wrapped stream");
        }
    }

    public StreamBlock(boolean z) {
        OutputStream outputStream;
        if (z) {
            this.gzipStream = new GZIPOutputStream(this.buffer);
            this.bufferedStream = new BufferedOutputStream(this.gzipStream);
            outputStream = this.bufferedStream;
        } else {
            outputStream = this.buffer;
        }
        this.dataOut = new DataOutputStream(outputStream);
    }
}
