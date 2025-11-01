package com.corrodinggames.rts.gameFramework.j;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* renamed from: com.corrodinggames.rts.gameFramework.j.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/l.class */
public class BlockInput {

    /* renamed from: a */
    public String blockName;

    /* renamed from: b */
    public ByteArrayInputStream byteInputStream;

    /* renamed from: c */
    public DataInputStream dataInputStream;

    public BlockInput(byte[] bArr, boolean z, boolean z2) {
        InputStream bufferedInputStream;
        this.byteInputStream = new ByteArrayInputStream(bArr);
        if (z) {
            bufferedInputStream = new BufferedInputStream(new GZIPInputStream(this.byteInputStream));
        } else {
            bufferedInputStream = this.byteInputStream;
        }
        this.dataInputStream = new DataInputStream(bufferedInputStream);
    }
}
