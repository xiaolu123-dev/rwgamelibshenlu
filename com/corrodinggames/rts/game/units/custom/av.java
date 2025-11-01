package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/av.class */
public class av extends VariableScope.CachedWriter.WriterElement {
    public CustomUnitDataField a;
    public LogicBoolean b;
    public VariableScope.CachedWriter.Operator c;

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope.CachedWriter.WriterElement
    public void writeToUnit(UnitEntity unitEntity) {
        if (!(unitEntity instanceof CustomUnit)) {
            GameEngine.n("Cannot change data on non custom unit:" + BaseUnit.serialize(unitEntity));
        } else {
            this.a.a((CustomUnit) unitEntity, this.b, this.c);
        }
    }
}
