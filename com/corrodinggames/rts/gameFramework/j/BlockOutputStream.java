package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ax */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ax.class */
public class BlockOutputStream {

    /* renamed from: a */
    public BufferedOutputStream bufferedStream;

    /* renamed from: b */
    public String blockName;

    /* renamed from: d */
    public PrintStream printStream;

    /* renamed from: e */
    public boolean deferClose = false;

    /* renamed from: c */
    public ByteArrayOutputStream buffer = new ByteArrayOutputStream();

    public void a() throws IOException {
        this.printStream.flush();
        if (this.bufferedStream != null) {
            this.bufferedStream.flush();
        }
    }

    public void b() {
        if (!this.deferClose) {
            this.printStream.close();
        } else {
            GameEngine.getGameContext("TODO: Cannot yet close wrapped stream");
        }
    }

    public BlockOutputStream(boolean z) {
        OutputStream outputStream;
        if (z) {
            this.bufferedStream = new BufferedOutputStream(this.buffer);
            outputStream = this.bufferedStream;
        } else {
            outputStream = this.buffer;
        }
        this.printStream = new PrintStream(outputStream);
    }
}
