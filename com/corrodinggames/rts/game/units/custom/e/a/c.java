package com.corrodinggames.rts.game.units.custom.e.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.LocaleString;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/e/a/c.class */
public class c extends a {
    public c() {
        this.u = true;
        this.t = true;
        this.b = "credits";
        this.c = LocaleString.a("$");
        this.o = true;
        this.q = com.corrodinggames.rts.game.units.custom.e.b.space;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public double a(BaseUnit baseUnit) {
        return baseUnit.team.credits;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void a(BaseUnit baseUnit, double d) {
        baseUnit.team.credits = d;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public void b(BaseUnit baseUnit, double d) {
        baseUnit.team.credits += d;
    }

    @Override // com.corrodinggames.rts.game.units.custom.e.a
    public String a(boolean z) {
        return "$";
    }
}
