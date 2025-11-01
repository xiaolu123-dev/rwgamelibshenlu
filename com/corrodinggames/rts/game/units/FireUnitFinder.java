package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.PlayerTeam;

/* renamed from: com.corrodinggames.rts.game.units.aj */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/aj.class */
public class FireUnitFinder extends com.corrodinggames.rts.game.units.f.i {
    float a;
    float b;
    public FireUnit c;

    FireUnitFinder() {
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
    public void setup(UnitEntity unitEntity, float f) {
        this.c = null;
    }

    public void a(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // com.corrodinggames.rts.game.units.f.j
    public void callback(UnitEntity unitEntity, float f, BaseUnit baseUnit) {
        if ((baseUnit instanceof FireUnit) && !baseUnit.isDestroyed && baseUnit.checkAttackCooldown(this.a, this.b, 0.0f)) {
            this.c = (FireUnit) baseUnit;
        }
    }
}
