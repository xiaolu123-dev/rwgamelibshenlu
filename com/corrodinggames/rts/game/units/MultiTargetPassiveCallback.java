package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.gameFramework.Utility;

/* renamed from: com.corrodinggames.rts.game.units.ah */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/ah.class */
public class MultiTargetPassiveCallback extends com.corrodinggames.rts.game.units.f.i {
    public int a;
    public float[] b = new float[31];
    public boolean[] c = new boolean[31];
    int d;
    public boolean e;
    public boolean f;

    MultiTargetPassiveCallback(boolean z) {
        this.e = z;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public int excludeTeam(UnitEntity unitEntity) {
        return -2;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public PlayerTeam onlyEnemiesOfTeam(UnitEntity unitEntity) {
        return unitEntity.team;
    }

    public void a(UnitEntity unitEntity) {
        float fB = unitEntity.b(false);
        this.d = unitEntity.getTechLevel();
        for (int i = 0; i < this.d; i++) {
            float fZ = unitEntity.z(i);
            if (fZ > fB) {
                fZ = fB;
            }
            this.b[i] = (fZ * fZ) + 1.0f;
            this.c[i] = false;
            if (unitEntity.getTurretIndex(i) == -1 && unitEntity.movementLevels[i].targetUnit == null) {
                this.c[i] = true;
            }
        }
        this.f = true;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public void setup(UnitEntity unitEntity, float f) {
        this.a = 0;
        if (!this.f) {
            throw new RuntimeException("PassiveTargetCallback not ready");
        }
        this.f = false;
    }

    @Override // com.corrodinggames.rts.game.units.f.j
    public void callback(UnitEntity unitEntity, float f, BaseUnit baseUnit) {
        if (unitEntity.b(baseUnit, true)) {
            this.a++;
            if (this.e) {
                if (!(baseUnit instanceof UnitEntity)) {
                    return;
                }
                UnitEntity unitEntity2 = (UnitEntity) baseUnit;
                if (!unitEntity2.canAttack() || !unitEntity2.k(unitEntity)) {
                    return;
                }
            }
            float fDistanceSq = Utility.distanceSq(unitEntity.posX, unitEntity.posY, baseUnit.posX, baseUnit.posY);
            for (int i = 0; i < this.d; i++) {
                if (this.c[i] && unitEntity.a(i, baseUnit, true, false) && fDistanceSq < this.b[i] && fDistanceSq > unitEntity.updateCustomUnit(i)) {
                    this.b[i] = fDistanceSq;
                    unitEntity.movementLevels[i].targetUnit = baseUnit;
                }
            }
        }
    }
}
