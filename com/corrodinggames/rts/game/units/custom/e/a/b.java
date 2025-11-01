package com.corrodinggames.rts.game.units.custom.e.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.LocaleString;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/e/a/b.class */
public class b extends a {
    public b() {
        this.u = true;
        this.t = true;
        this.b = "ammo";
        this.c = LocaleString.a("ammo");
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public double a(BaseUnit baseUnit) {
        return baseUnit.unitLevel;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void a(BaseUnit baseUnit, double d) {
        baseUnit.unitLevel = (int) d;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void b(BaseUnit baseUnit, double d) {
        baseUnit.unitLevel = (int) (baseUnit.unitLevel + d);
    }
}
