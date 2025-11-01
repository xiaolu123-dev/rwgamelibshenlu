package com.corrodinggames.rts.game.units.custom.e;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.gameFramework.utility.m;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/e/c.class */
public class c {
    public final m a = new m();

    public void a(a aVar) {
        if (!this.a.contains(aVar)) {
            this.a.add(aVar);
        }
    }

    public void a(f fVar, BaseUnit baseUnit, double d) {
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a.a(baseUnit) < eVar.b * d) {
                a(eVar.a);
            }
        }
    }

    public void a(com.corrodinggames.rts.game.units.custom.d.b bVar, BaseUnit baseUnit, double d) {
        if (!bVar.k.c()) {
            a(bVar.k, baseUnit, d);
        }
        if (bVar.b > 0 && baseUnit.team.credits < bVar.b * d) {
            a(com.corrodinggames.rts.game.units.custom.e.a.a.D);
        }
    }

    public boolean a(f fVar) {
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            if (this.a.contains(((e) objArrA[i2]).a)) {
                return true;
            }
        }
        return false;
    }

    public boolean a(com.corrodinggames.rts.game.units.custom.d.b bVar) {
        if (bVar.b > 0 && this.a.contains(com.corrodinggames.rts.game.units.custom.e.a.a.D)) {
            return true;
        }
        if (!bVar.k.c() && a(bVar.k)) {
            return true;
        }
        return false;
    }

    public void a() {
        this.a.clear();
    }
}
