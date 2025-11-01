package com.corrodinggames.rts.gameFramework.e;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.corrodinggames.rts.gameFramework.e.h */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/e/h.class */
class CachedInputStream {

    /* renamed from: a */
    public InputStream inputStream;

    public CachedInputStream(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    /* renamed from: a */
    public void close() throws IOException {
        try {
            if (this.inputStream != null) {
                this.inputStream.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
