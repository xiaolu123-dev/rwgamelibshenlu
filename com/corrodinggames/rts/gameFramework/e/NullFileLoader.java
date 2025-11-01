package com.corrodinggames.rts.gameFramework.e;

/* renamed from: com.corrodinggames.rts.gameFramework.e.f */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/e/f.class */
public class NullFileLoader extends FileLoader {
    @Override // com.corrodinggames.rts.gameFramework.e.FileLoader
    /* renamed from: b */
    public String getPath() {
        return "/[NONE]/";
    }

    @Override // com.corrodinggames.rts.gameFramework.e.FileLoader
    /* renamed from: b */
    public String[] listDir(String str, boolean z) {
        return null;
    }

    @Override // com.corrodinggames.rts.gameFramework.e.FileLoader
    /* renamed from: e */
    public boolean isZip() {
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.e.FileLoader
    /* renamed from: d */
    public String getName() {
        return null;
    }
}
