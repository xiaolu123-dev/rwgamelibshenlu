package com.corrodinggames.rts.game.units.custom.b;

import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigProcessor;
import com.corrodinggames.rts.game.units.custom.bo;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/b/g.class */
public class g extends CustomUnitConfigProcessor {
    String a;
    com.corrodinggames.rts.gameFramework.utility.m b = new com.corrodinggames.rts.gameFramework.utility.m();

    public g(String str) {
        this.a = str;
    }

    @Override // com.corrodinggames.rts.game.units.custom.CustomUnitConfigProcessor
    public void a(CustomUnitConfig customUnitConfig) throws bo {
        if (this.a != null) {
            for (String str : this.a.split(",")) {
                String strTrim = str.trim();
                d dVarC = c.c(customUnitConfig, strTrim);
                if (dVarC == null) {
                    throw new bo("Failed to find decal: " + strTrim);
                }
                this.b.add(dVarC);
            }
            this.a = null;
        }
    }

    public void a(CustomUnit customUnit, float f, float f2) {
        c.i.a(f, f2);
        c.a(customUnit, 0.0f, f.inactive, this.b, c.i);
    }
}
