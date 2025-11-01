package com.corrodinggames.rts.game.units.d.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.gameFramework.m.Texture;

/* renamed from: com.corrodinggames.rts.game.units.d.a.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/a/c.class */
abstract class TurretImplementation {
    final /* synthetic */ TurretFactory a;

    /* renamed from: a */
    abstract float getAttackRange();

    /* renamed from: a */
    public abstract float getAttackDelay(int i);

    /* renamed from: b */
    public abstract float getAttackDamage(int i);

    /* renamed from: a */
    public abstract void fireProjectile(BaseUnit baseUnit, int i);

    /* renamed from: d */
    public abstract Texture getTurretTopTexture(int i);

    /* renamed from: b */
    public abstract int getTechLevel();

    /* renamed from: c */
    public abstract String getTurretType();

    /* renamed from: a */
    public abstract void copyFrom(TurretImplementation turretImplementation);

    /* renamed from: d */
    public abstract int getBuildCost();

    TurretImplementation(TurretFactory turretFactory) {
        this.a = turretFactory;
    }

    /* renamed from: c */
    public PointF getTurretType(int i) {
        return super/*com.corrodinggames.rts.game.units.d.i*/.mo191E(i);
    }

    /* renamed from: a */
    public boolean isSameType(String str) {
        return getTurretType().equals(str);
    }

    /* renamed from: a */
    public void update(float f) {
    }

    /* renamed from: e */
    public float getTurretRestingRotationSpeed(int i) {
        return 5.0f;
    }

    /* renamed from: f */
    public float getTurretTurnSpeed(int i) {
        return 0.5f;
    }

    /* renamed from: g */
    public float getTurretHeight(int i) {
        return 23.0f;
    }

    /* renamed from: h */
    public float getTurretOffset(int i) {
        return -1.0f;
    }
}
