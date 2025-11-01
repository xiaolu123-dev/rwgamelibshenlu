package com.corrodinggames.rts.game.units.h;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;

/* renamed from: com.corrodinggames.rts.game.units.h.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/h/c.class */
public class GunBoat extends WaterUnit {

    /* renamed from: a */
    static Texture gunBoatTexture_dead = null;

    /* renamed from: b */
    static Texture gunBoatTexture = null;

    /* renamed from: c */
    static Texture gunBoatShadowTexture = null;

    /* renamed from: d */
    static Texture[] gunBoatTextures_teamColors = new Texture[10];
    Rect e;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.gunBoat;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 1500.0f;
    }

    public static void f() {
        GameEngine gameEngine = GameEngine.getInstance();
        gunBoatTexture = gameEngine.graphicsEngine2.a(R.drawable.gun_boat);
        gunBoatTexture_dead = gameEngine.graphicsEngine2.a(R.drawable.gun_boat_dead);
        gunBoatShadowTexture = attackUnit(gunBoatTexture, gunBoatTexture.m(), gunBoatTexture.l());
        gunBoatTextures_teamColors = PlayerTeam.getUnitCountByType(gunBoatTexture);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return gunBoatTexture_dead;
        }
        return gunBoatTextures_teamColors[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return gunBoatShadowTexture;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && this.posZ > -2.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public float getHeavyTankHealthBarSize() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: H */
    public float getHeavyTankTurretSize() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine.getInstance().effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
        this.baseTexture = gunBoatTexture_dead;
        S(0);
        this.isAttacking = false;
        return true;
    }

    public GunBoat(boolean z) {
        super(z);
        this.e = new Rect();
        T(15);
        U(27);
        this.speed = 12.0f;
        this.maxSpeed = this.speed - 2.0f;
        this.maxHealth = 170.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = gunBoatTexture;
    }

    @Override // com.corrodinggames.rts.game.units.h.WaterUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        return 12.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFE = mo191E(i);
        Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b);
        PointF pointFK = getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.posZ = this.posZ;
        projectileA.U = getHeavyTankProjectileSpeed(i);
        projectileA.l = baseUnit;
        projectileA.h = 30.0f;
        projectileA.t = 8.0f;
        projectileA.S = false;
        projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 0);
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.soundEngine.playSound(SoundEngine.gunFireSound, 0.2f, pointFE.a, pointFE.b);
        gameEngine.effectManager.createFlameEffect(pointFE.a, pointFE.b, this.posZ, this.movementLevels[i].targetX);
        gameEngine.effectManager.createLightEffect(pointFE.a, pointFE.b, this.posZ, -1118720);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 120.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 60.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 1.5f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 2.8f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.35f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 99.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.06f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.2f;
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
        return false;
    }
}
