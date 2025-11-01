package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.Utility;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bf.class */
public class bf extends com.corrodinggames.rts.game.units.f.i {
    public float a;
    public float b;
    public bg c;
    public int d;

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
        if (unitEntity == baseUnit) {
            return;
        }
        AnimationSet unitCombatAnimation = baseUnit.getUnitCombatAnimation();
        AnimationSet animationSet = this.c.c;
        if ((animationSet == null || (unitCombatAnimation != null && AnimationTag.a(animationSet, unitCombatAnimation))) && Utility.distanceSq(this.a, this.b, baseUnit.posX, baseUnit.posY) < this.c.f) {
            if (baseUnit.deceleration < 1.0f && this.c.i) {
                return;
            }
            if (this.c.j && !baseUnit.isBuildingLocked()) {
                return;
            }
            if (this.c.d != null && !unitEntity.team.a(this.c.d, baseUnit.team)) {
                return;
            }
            this.d++;
        }
    }
}
