package com.corrodinggames.rts.gameFramework.b;

import android.graphics.Bitmap;

/* renamed from: com.corrodinggames.rts.gameFramework.b.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/b/e.class */
public class BitmapTexture extends DynamicTexture {
    protected Bitmap l;

    public BitmapTexture(Bitmap bitmap) {
        this(bitmap, false);
    }

    public BitmapTexture(Bitmap bitmap, boolean z) {
        super(z);
        this.l = bitmap;
        this.m = k();
        a(this.m.b() + 0, this.m.c() + 0);
    }

    @Override // com.corrodinggames.rts.gameFramework.b.DynamicTexture
    protected void a(Bitmap bitmap) {
    }

    @Override // com.corrodinggames.rts.gameFramework.b.DynamicTexture
    protected Bitmap k() {
        return this.l;
    }
}
