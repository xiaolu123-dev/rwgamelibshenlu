package com.corrodinggames.rts.game.units.e;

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
import com.corrodinggames.rts.gameFramework.utility.y;

/* renamed from: com.corrodinggames.rts.game.units.e.n */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/n.class */
public class TankUnit extends LandUnit {

    /* renamed from: a */
    static Texture tankTexture = null;

    /* renamed from: b */
    static Texture tankTexture_alive = null;

    /* renamed from: c */
    static Texture tankTurretTexture = null;

    /* renamed from: d */
    static Texture tankShadowTexture = null;

    /* renamed from: e */
    static Texture[] tankTextures_teamColors = new Texture[10];

    /* renamed from: f */
    int animationFrame;

    /* renamed from: g */
    float animationTimer;

    /* renamed from: h */
    float dustEffectTimer;

    /* renamed from: i */
    Rect boundingRect;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.tank;
    }

    /* renamed from: f */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        tankTexture_alive = gameEngine.graphicsEngine2.a(R.drawable.tank2);
        tankTexture = gameEngine.graphicsEngine2.a(R.drawable.tank2_dead);
        tankTurretTexture = gameEngine.graphicsEngine2.a(R.drawable.tank2_turret);
        tankShadowTexture = gameEngine.graphicsEngine2.a(R.drawable.tank2_shadow);
        tankTextures_teamColors = PlayerTeam.getUnitCountByType(tankTexture_alive);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return tankTexture;
        }
        return tankTextures_teamColors[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return tankShadowTexture;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && !this.isDestroyed;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public float getHeavyTankHealthBarSize() {
        return 3.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: H */
    public float getHeavyTankTurretSize() {
        return 3.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return tankTurretTexture;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        this.baseTexture = tankTexture;
        S(0);
        this.isAttacking = false;
        a(UnitSize.small);
        return true;
    }

    public TankUnit(boolean z) {
        super(z);
        this.boundingRect = new Rect();
        a(tankTexture_alive, 3);
        this.speed = 11.0f;
        this.maxSpeed = this.speed + 1.0f;
        this.maxHealth = 210.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = tankTexture_alive;
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!this.isDestroyed && this.rotation != 0.0f) {
            this.animationTimer += f;
            if (this.animationTimer > 1.0f) {
                this.animationTimer = 0.0f;
                this.animationFrame++;
                if (this.animationFrame > 2) {
                    this.animationFrame = 0;
                }
            }
            if (this.rotation > 0.0f && this.el) {
                this.dustEffectTimer += f;
                if (this.dustEffectTimer > 9.0f) {
                    this.dustEffectTimer = 0.0f;
                    createDustEffect();
                }
            }
        }
    }

    /* renamed from: K */
    public void createDustEffect() {
        GameEngine gameEngine = GameEngine.getInstance();
        int i = 0;
        while (i <= 1) {
            float f = i == 0 ? -20 : 20;
            gameEngine.effectManager.createMuzzleFlash(this.posX + (Utility.fastCos(this.rotationSpeed + 180.0f + f) * this.speed), this.posY + (Utility.fastSin(this.rotationSpeed + 180.0f + f) * this.speed), this.posZ, this.rotationSpeed + 180.0f, 0);
            i++;
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFE = mo191E(i);
        Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b);
        PointF pointFK = getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.U = 30.0f;
        projectileA.l = baseUnit;
        projectileA.h = 60.0f;
        projectileA.t = 3.0f;
        projectileA.P = (short) 1;
        projectileA.x = 1.0f;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createLightEffect(pointFE.a, pointFE.b, this.posZ, -1127220);
        gameEngine.effectManager.createFlameEffect(pointFE.a, pointFE.b, this.posZ, this.movementLevels[i].targetX);
        gameEngine.soundEngine.playSoundAt(SoundEngine.tankFiringSound, 0.3f, 1.0f + Utility.randomFloatInRange(-0.07f, 0.07f), pointFE.a, pointFE.b);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 130.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 75.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 4.1f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 4.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.25f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        if (!super.drawUnit(f)) {
            return false;
        }
        y.a((UnitEntity) this);
        if (!this.isDestroyed) {
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.07f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.17f;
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

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 20.0f;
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
        return super.a(z, this.animationFrame);
    }
}
