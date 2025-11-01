package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.Utility;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/an.class */
public class an extends aq {
    an(LogicBoolean logicBoolean) {
        super(logicBoolean);
    }

    @Override // com.corrodinggames.rts.game.units.custom.ak
    String a(UnitEntity unitEntity) {
        return Utility.min(this.logicBoolean.readNumber(unitEntity));
    }
}
