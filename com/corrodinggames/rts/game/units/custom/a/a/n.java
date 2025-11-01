package com.corrodinggames.rts.game.units.custom.a.a;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.gameFramework.Utility;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/n.class */
public class n extends com.corrodinggames.rts.game.units.f.i {

    /* renamed from: a */
    public AnimationSet tags;

    /* renamed from: b */
    public float rangeSq;

    /* renamed from: c */
    public boolean includeDead;

    /* renamed from: d */
    public q teamFilter;

    /* renamed from: e */
    public com.corrodinggames.rts.gameFramework.utility.m foundUnits;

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
        if ((this.tags == null || (unitCombatAnimation != null && AnimationTag.a(this.tags, unitCombatAnimation))) && Utility.distanceSq(unitEntity.posX, unitEntity.posY, baseUnit.posX, baseUnit.posY) < this.rangeSq) {
            if (baseUnit.deceleration < 1.0f && !this.includeDead) {
                return;
            }
            if (this.teamFilter != null && !unitEntity.team.a(this.teamFilter, baseUnit.team)) {
                return;
            }
            this.foundUnits.add(baseUnit);
        }
    }
}
