package com.corrodinggames.rts.game.units.custom.e.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.LocaleString;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/e/a/e.class */
public class e extends a {
    public e() {
        this.u = true;
        this.t = true;
        this.b = "hp";
        this.c = LocaleString.a("hp");
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public double a(BaseUnit baseUnit) {
        return baseUnit.currentHealth;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void a(BaseUnit baseUnit, double d) {
        baseUnit.o((float) d);
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void b(BaseUnit baseUnit, double d) {
        baseUnit.o(baseUnit.currentHealth + ((float) d));
    }
}
