package com.corrodinggames.rts.game.units.custom.e.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.LocaleString;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/e/a/d.class */
public class d extends a {
    public d() {
        this.u = true;
        this.t = true;
        this.b = "energy";
        this.c = LocaleString.a("energy");
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public double a(BaseUnit baseUnit) {
        return baseUnit.cB;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void a(BaseUnit baseUnit, double d) {
        baseUnit.cB = (float) d;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void b(BaseUnit baseUnit, double d) {
        baseUnit.cB = (float) (baseUnit.cB + d);
    }
}
