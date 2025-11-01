package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;

/* renamed from: com.corrodinggames.rts.game.units.custom.k */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/k.class */
public class CustomUnitEventData {

    /* renamed from: a */
    public CustomEventInfo eventInfo;

    /* renamed from: b */
    public CustomUnit customUnit;

    /* renamed from: c */
    public BaseUnit unit;

    /* renamed from: d */
    public AnimationSet animationSet;

    /* renamed from: e */
    public VariableScope variableScope;

    public void a() {
        this.eventInfo = null;
        this.customUnit = null;
        this.unit = null;
        this.animationSet = null;
        this.variableScope = null;
    }
}
