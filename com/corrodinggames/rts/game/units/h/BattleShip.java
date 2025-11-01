package com.corrodinggames.rts.game.units.h;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectManager;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;

/* renamed from: com.corrodinggames.rts.game.units.h.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/h/a.class */
public class BattleShip extends WaterUnit {

    /* renamed from: a */
    static Texture battleShipTexture = null;

    /* renamed from: b */
    static Texture battleShipTexture_alive = null;

    /* renamed from: c */
    static Texture battleShipTurretTexture = null;

    /* renamed from: d */
    static Texture battleShipShadowTexture = null;

    /* renamed from: e */
    static Texture[] battleShipTextures_teamColors = new Texture[10];

    /* renamed from: f */
    Rect boundingRect;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.battleShip;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 9000.0f;
    }

    /* renamed from: f */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        battleShipTexture_alive = gameEngine.graphicsEngine2.a(R.drawable.battle_ship_t2);
        battleShipTexture = gameEngine.graphicsEngine2.a(R.drawable.battle_ship_t2_dead);
        battleShipTurretTexture = gameEngine.graphicsEngine2.a(R.drawable.battle_ship_t2_turret);
        battleShipTextures_teamColors = PlayerTeam.getUnitCountByType(battleShipTexture_alive);
        battleShipShadowTexture = attackUnit(battleShipTexture_alive, battleShipTexture_alive.m(), battleShipTexture_alive.l());
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return battleShipTexture;
        }
        return battleShipTextures_teamColors[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return battleShipTurretTexture;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return battleShipShadowTexture;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && this.posZ > -2.0f;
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

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine.getInstance().effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
        this.baseTexture = battleShipTexture;
        S(0);
        this.isAttacking = false;
        return true;
    }

    public BattleShip(boolean z) {
        super(z);
        this.boundingRect = new Rect();
        b(battleShipTexture_alive);
        this.speed = 20.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 1200.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = battleShipTexture_alive;
    }

    @Override // com.corrodinggames.rts.game.units.h.WaterUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        return 65.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFE = mo191E(i);
        Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b, this.posZ, i);
        PointF pointFK = getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.U = getHeavyTankProjectileSpeed(i);
        projectileA.l = baseUnit;
        projectileA.h = 80.0f;
        projectileA.x = 2.0f;
        projectileA.t = 4.0f;
        projectileA.S = true;
        projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 0);
        projectileA.aQ = true;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.soundEngine.playSound(SoundEngine.cannonFiringSound, 0.2f, pointFE.a, pointFE.b);
        gameEngine.effectManager.createLightEffect(projectileA, -1118720);
        Effect effectCreateFlameEffect = gameEngine.effectManager.createFlameEffect(pointFE.a, pointFE.b, this.posZ, this.movementLevels[i].targetX);
        if (effectCreateFlameEffect != null) {
            EffectManager.attachEffectToGameObject(effectCreateFlameEffect, this);
        }
        gameEngine.effectManager.createLightEffect(pointFE.a, pointFE.b, this.posZ, -1118720);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 240.0f;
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
    /* renamed from: C */
    public float getUnitWidth(int i) {
        if (this.isRotating && getHeavyTankAnimationSpeed() > 0.95d) {
            if (i == 0) {
                return this.rotationSpeed + 140.0f;
            }
            return this.rotationSpeed - 140.0f;
        }
        return this.rotationSpeed;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 1.8f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.08f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 2.5f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: w */
    public float getTurretTurnSpeed(int i) {
        return 0.08f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.03f;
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
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 15.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bl */
    public int getTechLevel() {
        return 2;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public PointF canTransportUnitType(int i) {
        float f;
        PointF pointFG = super.canTransportUnitType(i);
        float f2 = pointFG.a;
        float f3 = pointFG.b;
        if (i == 0) {
            f = 22.0f;
        } else {
            f = 4.0f;
        }
        tempPointF3.a(f2 + (Utility.fastCos(this.rotationSpeed) * f), f3 + (Utility.fastSin(this.rotationSpeed) * f));
        return tempPointF3;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 120 - (i * 28);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        return i * 30;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
        y.a(this, getHeavyTankMovementSpeed());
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
}
