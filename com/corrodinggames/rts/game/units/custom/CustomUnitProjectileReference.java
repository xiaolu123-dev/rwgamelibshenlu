package com.corrodinggames.rts.game.units.custom;

/* renamed from: com.corrodinggames.rts.game.units.custom.x */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/x.class */
public class CustomUnitProjectileReference extends CustomUnitTypeReference {

    /* renamed from: g */
    String projectileName;

    /* renamed from: h */
    bh projectile;

    @Override // com.corrodinggames.rts.game.units.custom.CustomUnitTypeReference, com.corrodinggames.rts.game.units.custom.UnitTypeReference
    public void a() {
    }

    @Override // com.corrodinggames.rts.game.units.custom.UnitTypeReference
    public void b() throws bo {
        super.a();
        this.projectile = c().f(this.projectileName);
        if (this.projectile == null) {
            throw new bo("Could not find projectile:" + this.projectileName + " on unit target:" + d() + " used on:" + this.configKey + " in section:" + this.sectionName);
        }
    }

    public bh f() {
        return this.projectile;
    }
}
