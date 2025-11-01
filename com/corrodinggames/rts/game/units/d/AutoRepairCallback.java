package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.Utility;

/* renamed from: com.corrodinggames.rts.game.units.d.s */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/s.class */
public class AutoRepairCallback extends com.corrodinggames.rts.game.units.f.i {

    /* renamed from: a */
    public float searchRangeSquared;

    /* renamed from: b */
    public boolean isEnabled;

    /* renamed from: c */
    public boolean isReady;

    /* renamed from: d */
    PlayerTeam searcherTeam;

    /* renamed from: e */
    BaseUnit bestTarget;

    /* renamed from: f */
    float bestTargetHealth;

    /* renamed from: g */
    float bestTargetDistance;

    /* renamed from: h */
    boolean prioritizeDistance;

    AutoRepairCallback(boolean z) {
        this.isEnabled = z;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public int excludeTeam(UnitEntity unitEntity) {
        return -2;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public PlayerTeam onlyEnemiesOfTeam(UnitEntity unitEntity) {
        return null;
    }

    /* renamed from: a */
    public void configure(float f, boolean z) {
        this.searchRangeSquared = f * f;
        this.prioritizeDistance = z;
        this.isReady = true;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public void setup(UnitEntity unitEntity, float f) {
        this.bestTarget = null;
        this.bestTargetHealth = -1.0f;
        this.bestTargetDistance = -1.0f;
        this.searcherTeam = unitEntity.team;
        if (!this.isReady) {
            throw new RuntimeException("AutoRepairCallback not ready");
        }
        this.isReady = false;
    }

    @Override // com.corrodinggames.rts.game.units.f.j
    public void callback(UnitEntity unitEntity, float f, BaseUnit baseUnit) {
        if (unitEntity == baseUnit) {
            return;
        }
        if ((baseUnit.currentHealth < baseUnit.maxHealth || baseUnit.deceleration < 1.0f) && !baseUnit.isDestroyed && baseUnit.unitTransportTarget == null && this.searcherTeam.d(baseUnit.team) && unitEntity.isBuildingBlocked(baseUnit)) {
            float fDistanceSq = Utility.distanceSq(unitEntity.posX, unitEntity.posY, baseUnit.posX, baseUnit.posY);
            if (fDistanceSq < this.searchRangeSquared) {
                if (baseUnit.deceleration < 1.0f && unitEntity.g(baseUnit) != null) {
                    return;
                }
                boolean z = false;
                if (this.prioritizeDistance) {
                    if (this.bestTargetDistance == -1.0f || this.bestTargetDistance > fDistanceSq) {
                        z = true;
                    }
                } else if (this.bestTargetHealth == -1.0f || this.bestTargetHealth > baseUnit.currentHealth) {
                    z = true;
                }
                if (z && baseUnit.getUnitHealthPercent() == 0.0f) {
                    this.bestTargetHealth = baseUnit.currentHealth;
                    this.bestTargetDistance = fDistanceSq;
                    this.bestTarget = baseUnit;
                }
            }
        }
    }
}
