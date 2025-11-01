package com.corrodinggames.rts.game.units.custom.a.a;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.y;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/c.class */
public class c extends com.corrodinggames.rts.game.units.f.i {

    /* renamed from: a */
    public boolean mapMustBeReachable;

    /* renamed from: b */
    public AnimationSet unitTags;

    /* renamed from: c */
    public float maxRange;

    /* renamed from: d */
    public boolean includeNotBuilt;

    /* renamed from: e */
    public q teamFilter;

    /* renamed from: f */
    public boolean collectMultipleUnits;

    /* renamed from: g */
    public com.corrodinggames.rts.gameFramework.utility.m collectedUnits = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: h */
    public BaseUnit foundUnit;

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
        AnimationSet unitCombatAnimation = baseUnit.getUnitCombatAnimation();
        if (this.unitTags == null || (unitCombatAnimation != null && AnimationTag.a(this.unitTags, unitCombatAnimation))) {
            float fDistanceSq = Utility.distanceSq(unitEntity.posX, unitEntity.posY, baseUnit.posX, baseUnit.posY);
            if (fDistanceSq < this.maxRange) {
                if (baseUnit.deceleration < 1.0f && !this.includeNotBuilt) {
                    return;
                }
                if (this.teamFilter != null && !unitEntity.team.a(this.teamFilter, baseUnit.team)) {
                    return;
                }
                if (this.mapMustBeReachable && !y.b(unitEntity, baseUnit.posX, baseUnit.posY)) {
                    return;
                }
                if (!this.collectMultipleUnits) {
                    this.foundUnit = baseUnit;
                    this.maxRange = fDistanceSq;
                } else {
                    this.collectedUnits.add(baseUnit);
                }
            }
        }
    }
}
