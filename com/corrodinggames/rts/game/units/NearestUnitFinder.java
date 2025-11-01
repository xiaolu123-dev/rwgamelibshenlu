package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.gameFramework.Utility;

/* renamed from: com.corrodinggames.rts.game.units.ac */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/ac.class */
public class NearestUnitFinder extends com.corrodinggames.rts.game.units.f.i {

    /* renamed from: a */
    public float searchPosX;

    /* renamed from: b */
    public float searchPosY;

    /* renamed from: c */
    public AnimationSet animationSetFilter;

    /* renamed from: d */
    public float closestDistanceSq;

    /* renamed from: e */
    public BaseUnit nearestUnit;

    /* renamed from: f */
    public boolean checkLineOfSight;

    /* renamed from: g */
    public boolean includeNonGroundUnits = false;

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
        if (this.checkLineOfSight && baseUnit.getUnitHealthPercent() <= 0.0f) {
            return;
        }
        float fDistanceSq = Utility.distanceSq(this.searchPosX, this.searchPosY, baseUnit.posX, baseUnit.posY);
        if (fDistanceSq < this.closestDistanceSq) {
            if (baseUnit.deceleration < 1.0f && !this.includeNonGroundUnits) {
                return;
            }
            if (this.animationSetFilter != null && !AnimationTag.a(this.animationSetFilter, baseUnit.getUnitCombatAnimation())) {
                return;
            }
            if ((this.checkLineOfSight && !unitEntity.canRepairUnit(baseUnit, true)) || baseUnit.unitTransportTarget != null) {
                return;
            }
            this.nearestUnit = baseUnit;
            this.closestDistanceSq = fDistanceSq;
        }
    }
}
