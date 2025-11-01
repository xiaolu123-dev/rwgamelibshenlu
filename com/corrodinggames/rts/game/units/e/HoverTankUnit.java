package com.corrodinggames.rts.game.units.e;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;

/* renamed from: com.corrodinggames.rts.game.units.e.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/g.class */
public class HoverTankUnit extends h {
    float a;
    static Texture b = null;
    static Texture c = null;
    static Texture d = null;
    static Texture[] e = new Texture[10];
    Rect f;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.hoverTank;
    }

    public static void f() {
        GameEngine gameEngine = GameEngine.getInstance();
        c = gameEngine.graphicsEngine2.a(R.drawable.hover_tank);
        b = gameEngine.graphicsEngine2.a(R.drawable.hover_tank_dead);
        d = gameEngine.graphicsEngine2.a(R.drawable.hover_tank_shadow);
        e = PlayerTeam.getUnitCountByType(c);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return b;
        }
        return e[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return d;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        this.baseTexture = b;
        S(0);
        this.isAttacking = false;
        a(UnitSize.small);
        return true;
    }

    public HoverTankUnit(boolean z) {
        super(z);
        this.a = 0.0f;
        this.f = new Rect();
        b(c);
        this.speed = 7.0f;
        this.maxSpeed = this.speed + 2.0f;
        this.maxHealth = 150.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = c;
        this.shadowTexture = d;
    }

    @Override // com.corrodinggames.rts.game.units.e.h, com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (this.isDestroyed || !isAlive()) {
            return;
        }
        this.a += 3.0f * f;
        if (this.a > 360.0f) {
            this.a -= 360.0f;
        }
        this.posZ = Utility.distanceSq(this.posZ, 4.0f + (Utility.fastSin(this.a) * 1.5f), 0.1f * f);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        return 23.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFE = mo191E(i);
        Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b, this.posZ, i);
        PointF pointFK = getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.ar = Color.a(255, 50, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 50);
        projectileA.U = getHeavyTankProjectileSpeed(i);
        projectileA.l = baseUnit;
        projectileA.h = 85.0f;
        projectileA.t = 2.0f;
        projectileA.r = 6.0f;
        projectileA.s = 0.2f;
        projectileA.P = (short) 6;
        projectileA.x = 1.0f;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createLightEffect(pointFE.a, pointFE.b, this.posZ, -14483678);
        gameEngine.effectManager.createLightEffect(projectileA, -16716288);
        gameEngine.soundEngine.playSoundAt(SoundEngine.plasmaFire2Sound, 0.3f, 1.3f + Utility.randomFloatInRange(-0.07f, 0.07f), pointFE.a, pointFE.b);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public boolean spawnUnitFromTransport() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 140.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 90.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 180.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public void i(float f) {
        this.rotationSpeed += f;
        if (this.rotationSpeed > 180.0f) {
            this.rotationSpeed -= 360.0f;
        }
        if (this.rotationSpeed < -180.0f) {
            this.rotationSpeed += 360.0f;
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.04f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.09f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bi */
    public boolean isUnitGenerator() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bj */
    public boolean isUnitConverter() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 4.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: w */
    public float getTurretTurnSpeed(int i) {
        return 0.2f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: d */
    public float getUnitArmorRating(boolean z) {
        return this.movementLevels[0].targetX + 90.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        return super.drawUnit(f);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: af */
    public boolean isHeavyTankAggressive() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 2.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.5f;
    }
}
