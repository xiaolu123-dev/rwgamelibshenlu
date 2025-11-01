package com.corrodinggames.rts.game.units.d.a;

import android.graphics.Color;
import android.graphics.PointF;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;

/* renamed from: com.corrodinggames.rts.game.units.d.a.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/a/g.class */
class GunTurretT3 extends TurretImplementation {

    /* renamed from: b */
    final /* synthetic */ TurretFactory turretFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GunTurretT3(TurretFactory turretFactory) {
        super(turretFactory);
        this.turretFactory = turretFactory;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: c */
    public String getTurretType() {
        return TurretFactory.GUN_TURRET_T3_TYPE;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: d */
    public int getBuildCost() {
        return UnitTypeEnum.turret.canBeBuilt() + TurretFactory.upgradeToT2Action.isConfirmed() + TurretFactory.upgradeToT3Action.isConfirmed();
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: d */
    public Texture getTurretTopTexture(int i) {
        return TurretFactory.turretTopL3Texture;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    float getAttackRange() {
        return 320.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    public float getAttackDelay(int i) {
        return 13.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: b */
    public float getAttackDamage(int i) {
        return 40.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: c */
    public PointF getTurretType(int i) {
        PointF pointFE = super/*com.corrodinggames.rts.game.units.d.i*/.mo191E(i);
        float f = (this.turretFactory.spawnUnitFromTransport() ? this.turretFactory.rotationSpeed : this.turretFactory.movementLevels[i].targetX) + (this.turretFactory.turretType == 1 ? -90 : 90);
        pointFE.a += Utility.fastCos(f) * 4.0f;
        pointFE.b += Utility.fastSin(f) * 4.0f;
        return pointFE;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF turretType = getTurretType(i);
        Projectile projectileA = Projectile.a(this.turretFactory, turretType.a, turretType.b);
        PointF pointFK = this.turretFactory.getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.l = baseUnit;
        projectileA.h = 60.0f;
        projectileA.t = 9.0f;
        projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 30, 30);
        projectileA.U = getAttackDamage(i);
        projectileA.P = (short) 5;
        projectileA.x = 1.0f;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createLightEffect(turretType.a, turretType.b, this.turretFactory.posZ, -1127220);
        gameEngine.effectManager.createFlameEffect(turretType.a, turretType.b, this.turretFactory.posZ, this.turretFactory.movementLevels[i].targetX);
        gameEngine.soundEngine.playSoundAt(SoundEngine.gunFire3Sound, 0.15f, 1.0f + Utility.randomFloatInRange(-0.07f, 0.07f), turretType.a, turretType.b);
        this.turretFactory.turretType = this.turretFactory.turretType == 1 ? 0 : 1;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    public void update(float f) {
        if (this.turretFactory.currentHealth < this.turretFactory.maxHealth) {
            this.turretFactory.currentHealth += 0.1f * f;
            if (this.turretFactory.currentHealth > this.turretFactory.maxHealth) {
                this.turretFactory.currentHealth = this.turretFactory.maxHealth;
            }
        }
        this.turretFactory.updateTurretRotation(f);
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: b */
    public int getTechLevel() {
        return 3;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    public void copyFrom(TurretImplementation turretImplementation) {
        if (!(turretImplementation instanceof GunTurretT2)) {
            this.turretFactory.maxHealth += 400.0f;
            this.turretFactory.currentHealth += 400.0f;
        }
        this.turretFactory.maxHealth += 2800.0f;
        this.turretFactory.currentHealth += 2800.0f;
    }
}
