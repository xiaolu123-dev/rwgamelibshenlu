package com.corrodinggames.rts.game.units.custom.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitAction;

/* renamed from: com.corrodinggames.rts.game.units.custom.a.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/b.class */
public class ActionWithCost extends UnitAction {

    /* renamed from: b */
    public UnitAction wrappedAction;

    /* renamed from: c */
    public com.corrodinggames.rts.game.units.custom.d.b buildCost;

    /* renamed from: d */
    public com.corrodinggames.rts.game.units.custom.d.b resourceCost;

    public ActionWithCost(UnitAction unitAction) {
        this.wrappedAction = unitAction;
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public boolean b(BaseUnit baseUnit) {
        return this.wrappedAction.b(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public String c(BaseUnit baseUnit) {
        return this.wrappedAction.c(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public boolean a(BaseUnit baseUnit, boolean z) {
        return this.wrappedAction.a(baseUnit, z);
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public boolean d(BaseUnit baseUnit) {
        return this.wrappedAction.d(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public com.corrodinggames.rts.game.units.custom.d.b a() {
        if (this.buildCost != null) {
            return this.buildCost;
        }
        return this.wrappedAction.a();
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public com.corrodinggames.rts.game.units.custom.d.b b() {
        if (this.resourceCost != null) {
            return this.resourceCost;
        }
        return this.wrappedAction.b();
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public void a(BaseUnit baseUnit, BaseUnit baseUnit2) {
        this.wrappedAction.a(baseUnit, baseUnit2);
    }
}
