package com.corrodinggames.rts.game.units.custom;

import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.custom.o */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/o.class */
public class CustomUnitAnimationReference {

    /* renamed from: a */
    String animationName;

    /* renamed from: b */
    AnimationConfig animationConfig;

    /* renamed from: c */
    final /* synthetic */ CustomUnitConfig customUnitConfig;

    public CustomUnitAnimationReference(CustomUnitConfig customUnitConfig) {
        this.customUnitConfig = customUnitConfig;
    }

    public void a() {
        if (this.animationName != null && b() == null) {
            throw new RuntimeException("Failed to find animation:" + this.animationName);
        }
    }

    public AnimationConfig b() {
        if (this.animationName == null) {
            return null;
        }
        if (this.animationConfig != null) {
            return this.animationConfig;
        }
        Iterator it = this.customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTags.iterator();
        while (it.hasNext()) {
            AnimationConfig animationConfig = (AnimationConfig) it.next();
            if (animationConfig.animationName.equalsIgnoreCase(this.animationName)) {
                this.animationConfig = animationConfig;
                return animationConfig;
            }
        }
        return null;
    }
}
