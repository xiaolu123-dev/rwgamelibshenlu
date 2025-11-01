package com.corrodinggames.librocket;

import com.LibRocket;
import com.corrodinggames.rts.game.units.UnitType;

/* renamed from: com.corrodinggames.librocket.c */
/* loaded from: game-lib.jar:com/corrodinggames/librocket/c.class */
public abstract class UITextureHolder extends LibRocket.TextureHolder {

    /* renamed from: a */
    public String texturePath;

    /* renamed from: b */
    public boolean lazyLoad;

    /* renamed from: c */
    public boolean isThumbnail;

    /* renamed from: d */
    public boolean noColor;

    /* renamed from: e */
    public float alpha;

    /* renamed from: f */
    public UnitType unitType;

    /* renamed from: g */
    final /* synthetic */ LibRocketManager libRocketManager;

    /* renamed from: a */
    public abstract boolean loadTexture();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UITextureHolder(LibRocketManager libRocketManager) {
        super();
        this.libRocketManager = libRocketManager;
        this.alpha = 1.0f;
    }
}
