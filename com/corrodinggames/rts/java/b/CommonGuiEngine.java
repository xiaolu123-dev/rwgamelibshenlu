package com.corrodinggames.rts.java.b;

import com.corrodinggames.librocket.GameMainManager;
import com.corrodinggames.rts.java.Main;

/* renamed from: com.corrodinggames.rts.java.b.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/java/b/a.class */
public class CommonGuiEngine extends GameMainManager {
    public Main f;
    boolean g = false;

    public static synchronized CommonGuiEngine p() {
        if (instance != null) {
            throw new RuntimeException("CommonGuiEngine already exists");
        }
        CommonGuiEngine commonGuiEngine = new CommonGuiEngine();
        instance = commonGuiEngine;
        return commonGuiEngine;
    }

    @Override // com.corrodinggames.librocket.GameMainManager
    /* renamed from: g */
    public void applyResolution() {
        this.f.i();
    }

    @Override // com.corrodinggames.librocket.GameMainManager
    /* renamed from: h */
    public void postUpdate() {
        this.f.u = true;
    }

    @Override // com.corrodinggames.librocket.GameMainManager
    /* renamed from: i */
    public int getModifiers() {
        return this.f.j.e();
    }

    @Override // com.corrodinggames.librocket.GameMainManager
    /* renamed from: d */
    public void setMouseGrabbed(boolean z) throws InterruptedException {
        this.f.a(z);
    }
}
