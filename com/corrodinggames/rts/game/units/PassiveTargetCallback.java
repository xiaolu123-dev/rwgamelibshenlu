package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.gameFramework.Utility;

/* renamed from: com.corrodinggames.rts.game.units.ae */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/ae.class */
public class PassiveTargetCallback extends com.corrodinggames.rts.game.units.f.i {

    /* renamed from: a */
    public int callbackCount;

    /* renamed from: b */
    public float closestDistanceSq;

    /* renamed from: c */
    public boolean checkLineOfSight;

    /* renamed from: d */
    public boolean isReady;

    PassiveTargetCallback(boolean z) {
        this.checkLineOfSight = z;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public int excludeTeam(UnitEntity unitEntity) {
        return -2;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public PlayerTeam onlyEnemiesOfTeam(UnitEntity unitEntity) {
        return unitEntity.team;
    }

    public void a(float f) {
        this.closestDistanceSq = (f * f) + 1.0f;
        this.isReady = true;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public void setup(UnitEntity unitEntity, float f) {
        this.callbackCount = 0;
        if (!this.isReady) {
            throw new RuntimeException("PassiveTargetCallback not ready");
        }
        this.isReady = false;
    }

    @Override // com.corrodinggames.rts.game.units.f.j
    public void callback(UnitEntity unitEntity, float f, BaseUnit baseUnit) {
        if (unitEntity.b(baseUnit, true)) {
            this.callbackCount++;
            if (this.checkLineOfSight) {
                if (!(baseUnit instanceof UnitEntity)) {
                    return;
                }
                UnitEntity unitEntity2 = (UnitEntity) baseUnit;
                if (!unitEntity2.canAttack() || !unitEntity2.k(unitEntity)) {
                    return;
                }
            }
            float fDistanceSq = Utility.distanceSq(unitEntity.posX, unitEntity.posY, baseUnit.posX, baseUnit.posY);
            if (fDistanceSq < this.closestDistanceSq) {
                this.closestDistanceSq = fDistanceSq;
                unitEntity.attackTarget = baseUnit;
            }
        }
    }
}
