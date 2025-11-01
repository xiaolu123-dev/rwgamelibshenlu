package com.corrodinggames.rts.game.units.e;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;

/* renamed from: com.corrodinggames.rts.game.units.e.f */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/f.class */
public class HeavyTankUnit extends LandUnit {
    static Texture a = null;
    static Texture b = null;
    static Texture[] c = new Texture[10];
    static Texture d = null;

    /* renamed from: e */
    int turretFrameIndex;

    /* renamed from: f */
    float turretAnimationTimer;

    /* renamed from: g */
    float smokeTimer;

    /* renamed from: h */
    Rect turretBounds;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.heavyTank;
    }

    /* renamed from: f */
    public static void loadHeavyTankTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        Texture textureA = gameEngine.graphicsEngine2.a(R.drawable.heavy_tank);
        c = PlayerTeam.getUnitCountByType(textureA);
        a = gameEngine.graphicsEngine2.a(R.drawable.heavy_tank_dead);
        b = gameEngine.graphicsEngine2.a(R.drawable.heavy_tank_turret);
        d = attackUnit(textureA, textureA.m() / 3, textureA.l());
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return a;
        }
        return c[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return d;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return b;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && !this.isDestroyed && this.deceleration >= 1.0f && !this.isUnitInvulnerable;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public float getHeavyTankHealthBarSize() {
        return 2.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: H */
    public float getHeavyTankTurretSize() {
        return 2.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        this.baseTexture = a;
        S(0);
        this.isAttacking = false;
        a(UnitSize.normal);
        return true;
    }

    public HeavyTankUnit(boolean z) {
        super(z);
        this.turretBounds = new Rect();
        a(c[7], 3);
        this.speed = 15.0f;
        this.maxSpeed = this.speed + 1.0f;
        this.maxHealth = 600.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = c[7];
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!this.isDestroyed && this.rotation != 0.0f) {
            this.turretAnimationTimer += f;
            if (this.turretAnimationTimer > 1.4d) {
                this.turretAnimationTimer = 0.0f;
                this.turretFrameIndex++;
                if (this.turretFrameIndex > 2) {
                    this.turretFrameIndex = 0;
                }
            }
            if (this.el) {
                this.smokeTimer += f;
                if (this.smokeTimer > 9.0f) {
                    this.smokeTimer = 0.0f;
                    spawnHeavyTankSmoke();
                }
            }
        }
    }

    /* renamed from: K */
    public void spawnHeavyTankSmoke() {
        GameEngine gameEngine = GameEngine.getInstance();
        float f = this.rotationSpeed;
        if (this.rotation < 0.0f) {
            f += 180.0f;
        }
        int i = 0;
        while (i <= 1) {
            float f2 = i == 0 ? -20 : 20;
            gameEngine.effectManager.createMuzzleFlash(this.posX + (Utility.fastCos(f + 180.0f + f2) * this.speed), this.posY + (Utility.fastSin(f + 180.0f + f2) * this.speed), this.posZ, f + 180.0f, 0);
            i++;
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 7000.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        return 50.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!baseUnit.isBuildingSelectable()) {
            PointF pointFE = mo191E(i);
            Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b);
            PointF pointFK = getShadowTexture(i);
            projectileA.K = pointFK.a;
            projectileA.L = pointFK.b;
            projectileA.ar = Color.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, 150, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 40);
            projectileA.U = getHeavyTankProjectileSpeed(i);
            projectileA.l = baseUnit;
            projectileA.h = 60.0f;
            projectileA.t = 4.0f;
            projectileA.x = 2.0f;
            projectileA.aQ = true;
            projectileA.z = true;
            gameEngine.effectManager.createLightEffect(projectileA, -16716288);
            gameEngine.effectManager.createLightEffect(pointFE.a, pointFE.b, this.posZ, -1127220);
            gameEngine.effectManager.createFlameEffect(pointFE.a, pointFE.b, this.posZ, this.movementLevels[i].targetX);
            gameEngine.soundEngine.playSound(SoundEngine.gunFire4Sound, 0.3f, this.posX, this.posY);
            return;
        }
        PointF pointFE2 = mo191E(i);
        pointFE2.a(this.posX, this.posY);
        Projectile projectileA2 = Projectile.a(this, this.posX, this.posY);
        projectileA2.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 50);
        projectileA2.U = getHeavyTankProjectileSpeed(i);
        projectileA2.l = baseUnit;
        projectileA2.h = 190.0f;
        projectileA2.t = 0.5f;
        projectileA2.r = 5.0f;
        projectileA2.aH = true;
        projectileA2.aI = 10.0f;
        projectileA2.aJ = 15.0f;
        projectileA2.aM = true;
        projectileA2.aQ = true;
        projectileA2.aG = true;
        gameEngine.soundEngine.playSound(SoundEngine.missileFireSound, 0.2f, this.posX, this.posY);
        gameEngine.effectManager.createLightEffect(projectileA2, -1118720);
        gameEngine.effectManager.createLightEffect(pointFE2.a, pointFE2.b, this.posZ, -1127220);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 160.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 70.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 0.8f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bc */
    public float getHeavyTankAnimationSpeed() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 1.9f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.2f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: w */
    public float getTurretTurnSpeed(int i) {
        return 0.12f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 3.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.05f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.1f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        if (!super.drawUnit(f)) {
            return false;
        }
        y.a((UnitEntity) this);
        return true;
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
        return 21.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a_ */
    public Rect getHeavyTankBounds(boolean z) {
        if (z) {
            return super.getHeavyTankBounds(z);
        }
        if (this.isDestroyed) {
            return super.getHeavyTankBounds(z);
        }
        return super.a(z, this.turretFrameIndex);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: H */
    public float getTurretHeight(int i) {
        return -2.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: I */
    public float getHeavyTankTurretOffsetY(int i) {
        return 4.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: J */
    public float getHeavyTankTransportSlots(int i) {
        return 12.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
        y.a(this, getHeavyTankMovementSpeed());
    }
}
