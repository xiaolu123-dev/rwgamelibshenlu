package com.corrodinggames.rts.game.units.custom.c;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.gameFramework.utility.m;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/c/e.class */
public class e {
    a a;
    m b = new m();

    public e(a aVar) {
        this.a = aVar;
    }

    public d a(BaseUnit baseUnit) {
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            d dVar = (d) objArrA[i2];
            if (dVar.a == baseUnit) {
                return dVar;
            }
        }
        return null;
    }
}
