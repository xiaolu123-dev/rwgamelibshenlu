package com.corrodinggames.rts.game.units.custom.e.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.LocaleString;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/e/a/f.class */
public class f extends a {
    public f() {
        this.u = true;
        this.t = true;
        this.b = "shield";
        this.c = LocaleString.a("shield");
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public double a(BaseUnit baseUnit) {
        return baseUnit.shield;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void a(BaseUnit baseUnit, double d) {
        baseUnit.shield = (float) d;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void b(BaseUnit baseUnit, double d) {
        baseUnit.shield = (float) (baseUnit.shield + d);
    }
}
