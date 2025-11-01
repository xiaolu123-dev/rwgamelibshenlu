package com.corrodinggames.rts.game.units.f;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/f/i.class */
public abstract class i extends j {
    public abstract int excludeTeam(UnitEntity unitEntity);

    public abstract PlayerTeam onlyEnemiesOfTeam(UnitEntity unitEntity);

    public PlayerTeam onlyTeam(UnitEntity unitEntity) {
        return null;
    }

    public void setup(UnitEntity unitEntity, float f) {
    }

    public BaseUnit getResult() {
        return null;
    }
}
