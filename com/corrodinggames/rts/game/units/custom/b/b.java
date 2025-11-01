package com.corrodinggames.rts.game.units.custom.b;

import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.d.RepairBay;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/b/b.class */
public class b extends a {
    public static final a a = new b();

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void b(CustomUnit customUnit, float f) {
        customUnit.u += f;
        if (customUnit.u > 40.0f && customUnit.aq()) {
            customUnit.u = 0.0f;
            RepairBay.a((UnitEntity) customUnit, f, 0.0f, false);
        }
    }
}
