package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/ao.class */
public class ao extends aq {
    ao(LogicBoolean logicBoolean) {
        super(logicBoolean);
    }

    @Override // com.corrodinggames.rts.game.units.custom.ak
    String a(UnitEntity unitEntity) {
        return this.logicBoolean.readString(unitEntity);
    }
}
