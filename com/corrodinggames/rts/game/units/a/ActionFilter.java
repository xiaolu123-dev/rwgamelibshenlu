package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.BaseUnit;

/* renamed from: com.corrodinggames.rts.game.units.a.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/b.class */
public class ActionFilter {
    public static final ActionFilter emptyActionFilter = new ActionFilter();

    public boolean isAvailable(AbstractUnitAction abstractUnitAction, BaseUnit baseUnit) {
        return true;
    }
}
