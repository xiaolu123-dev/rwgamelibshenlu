package com.corrodinggames.rts.gameFramework.d;

/* renamed from: com.corrodinggames.rts.gameFramework.d.h */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/d/h.class */
public enum EffectQuality {
    verylow,
    low,
    high,
    veryhigh,
    critical;

    /* renamed from: a */
    public boolean isLowerThan(EffectQuality effectQuality) {
        return effectQuality == null || ordinal() < effectQuality.ordinal();
    }
}
