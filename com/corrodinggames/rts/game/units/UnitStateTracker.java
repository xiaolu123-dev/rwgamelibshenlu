package com.corrodinggames.rts.game.units;

/* renamed from: com.corrodinggames.rts.game.units.ad */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/ad.class */
final class UnitStateTracker {

    /* renamed from: a */
    public boolean stateFlag1;

    /* renamed from: b */
    public boolean stateFlag2;

    /* renamed from: c */
    public boolean stateFlag3;

    /* renamed from: d */
    boolean isReset;

    /* renamed from: e */
    public float stateValue1;

    /* renamed from: f */
    public float stateValue2;

    UnitStateTracker() {
    }

    public void a() {
        this.stateFlag1 = false;
        this.stateFlag2 = false;
        this.stateFlag3 = false;
        this.stateValue1 = 0.0f;
        this.stateValue2 = 0.0f;
        this.isReset = true;
    }
}
