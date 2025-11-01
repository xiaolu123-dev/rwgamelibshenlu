package com.corrodinggames.rts.game.units.custom.c;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.f.i;
import com.corrodinggames.rts.gameFramework.Utility;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/c/f.class */
public class f extends i {
    public c a;
    public a b;
    public BaseUnit c;
    public float d;

    @Override // com.corrodinggames.rts.game.units.f.i
    public void setup(UnitEntity unitEntity, float f) {
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public int excludeTeam(UnitEntity unitEntity) {
        return -3;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public PlayerTeam onlyEnemiesOfTeam(UnitEntity unitEntity) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.f.i
    public PlayerTeam onlyTeam(UnitEntity unitEntity) {
        return unitEntity.team;
    }

    @Override // com.corrodinggames.rts.game.units.f.j
    public void callback(UnitEntity unitEntity, float f, BaseUnit baseUnit) {
        AnimationSet unitAICombatTimer;
        if (unitEntity != baseUnit && (unitAICombatTimer = baseUnit.getUnitAICombatTimer()) != null && AnimationTag.a(this.b.a, unitAICombatTimer)) {
            if (unitEntity.team != baseUnit.team) {
                if (unitEntity.team.d(baseUnit.team)) {
                    if (!this.b.b) {
                        return;
                    }
                } else if (!unitEntity.team.c(baseUnit.team) || !this.b.c) {
                    return;
                }
            }
            float fDistanceSq = Utility.distanceSq(unitEntity.posX, unitEntity.posY, baseUnit.posX, baseUnit.posY);
            if (fDistanceSq < this.d) {
                e eVarA = this.a.a(this.b, false);
                if (eVarA == null || eVarA.a(baseUnit) == null) {
                    this.c = baseUnit;
                    this.d = fDistanceSq;
                }
            }
        }
    }
}
