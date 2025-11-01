package com.corrodinggames.rts.gameFramework.m;

import android.graphics.Bitmap;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/m/ad.class */
public class ad extends Texture {
    Texture x;

    public ad(Texture texture) {
        this.x = texture;
        this.k = texture.k;
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public String a() {
        return this.x.a();
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public Bitmap b() {
        return this.x.b();
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public Texture c() {
        return this.x.c();
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void a(boolean z) {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void a(Bitmap bitmap) {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void g() {
        this.x.g();
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void a(Texture texture) {
        this.x.a(texture);
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    /* renamed from: h */
    public Texture clone() {
        return this;
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public Texture a(int i, int i2, boolean z) {
        return this;
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void i() {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void j() {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public int a(int i, int i2) {
        return this.x.a(i, i2);
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void a(int i, int i2, int i3) {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public int l() {
        return this.x.l();
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public int m() {
        return this.x.m();
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void n() {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void o() {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void p() {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void r() {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void t() {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public int u() {
        return this.x.u();
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void v() {
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void w() {
    }

    public String toString() {
        return "MutableBitmapOrTexture(" + this.x.toString() + ")";
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public ShaderProgram B() {
        return this.x.i;
    }

    @Override // com.corrodinggames.rts.gameFramework.m.Texture
    public void a(ShaderProgram shaderProgram) {
    }
}
