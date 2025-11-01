package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bj.class */
public class bj extends com.corrodinggames.rts.game.units.f.i {
    Projectile a;
    bk b;
    BaseUnit c;
    Projectile d;
    BaseUnit e;

    @Override // com.corrodinggames.rts.game.units.f.i
    public void setup(UnitEntity unitEntity, float f) {
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public int excludeTeam(UnitEntity unitEntity) {
        return -2;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public PlayerTeam onlyEnemiesOfTeam(UnitEntity unitEntity) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public PlayerTeam onlyTeam(UnitEntity unitEntity) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.f.j
    public void callback(UnitEntity unitEntity, float f, BaseUnit baseUnit) {
    }
}
