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

/* renamed from: com.corrodinggames.rts.game.units.e.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/d.class */
public class ExperimentalTank extends LandUnit {
    static Texture a = null;
    static Texture b = null;
    static Texture c = null;
    static Texture[] d = new Texture[10];
    int e;
    float f;
    Rect g;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.experimentalTank;
    }

    public static void f() {
        GameEngine gameEngine = GameEngine.getInstance();
        Texture textureA = gameEngine.graphicsEngine2.a(R.drawable.experimental_tank);
        d = PlayerTeam.getUnitCountByType(textureA);
        a = gameEngine.graphicsEngine2.a(R.drawable.experimental_tank_dead);
        b = gameEngine.graphicsEngine2.a(R.drawable.experimental_tank_turret);
        c = attackUnit(textureA, textureA.m() / 2, textureA.l());
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return a;
        }
        return d[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return c;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && this.posZ > -2.0f && this.deceleration >= 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public float getHeavyTankHealthBarSize() {
        return 4.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: H */
    public float getHeavyTankTurretSize() {
        return 4.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        if (R(i)) {
            return null;
        }
        return b;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine.getInstance();
        a(UnitSize.largeUnit);
        this.baseTexture = a;
        S(0);
        this.isAttacking = false;
        return true;
    }

    public ExperimentalTank(boolean z) {
        super(z);
        this.g = new Rect();
        a(d[7], 2);
        this.speed = 37.0f;
        this.maxSpeed = this.speed + 1.0f;
        this.maxHealth = 6000.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = d[7];
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!this.isDestroyed) {
            if (this.acceleration != 0.0f) {
                S(2);
            } else {
                S(4);
            }
        }
        if (this.isRepairing) {
            this.f += f;
            if (this.f > 5.0f) {
                this.f = 0.0f;
                this.e = 1 - this.e;
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 80000.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        if (!R(i)) {
            PointF pointFE = mo191E(i);
            Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b);
            PointF pointFK = getShadowTexture(i);
            projectileA.K = pointFK.a;
            projectileA.L = pointFK.b;
            projectileA.ar = Color.a(255, 247, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_EISU, 129);
            projectileA.h = 120.0f;
            projectileA.t = 5.0f;
            projectileA.l = baseUnit;
            projectileA.Y = 60.0f;
            projectileA.U = 40.0f;
            projectileA.Z = 45.0f;
            projectileA.aa = true;
            projectileA.x = 2.0f;
            projectileA.aQ = true;
            projectileA.P = (short) 9;
            projectileA.x = 1.0f;
            projectileA.em = this.em;
            GameEngine gameEngine = GameEngine.getInstance();
            gameEngine.effectManager.createLightEffect(pointFE.a, pointFE.b, this.posZ, 16745216);
            gameEngine.effectManager.createFlameEffect(pointFE.a, pointFE.b, this.posZ, this.movementLevels[i].targetX);
            gameEngine.effectManager.createLightEffect(projectileA, -1127220);
            gameEngine.soundEngine.playSound(SoundEngine.largeGunFire1Sound, 0.3f, this.posX, this.posY);
            return;
        }
        PointF pointFE2 = mo191E(i);
        pointFE2.a(this.posX, this.posY);
        Projectile projectileA2 = Projectile.a(this, this.posX, this.posY);
        projectileA2.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 50);
        projectileA2.U = 60.0f;
        projectileA2.l = baseUnit;
        projectileA2.h = 190.0f;
        projectileA2.t = 3.0f;
        projectileA2.r = 6.0f;
        projectileA2.aH = true;
        projectileA2.aI = 10.0f;
        projectileA2.aJ = 15.0f;
        projectileA2.aM = true;
        projectileA2.aQ = true;
        projectileA2.aG = true;
        projectileA2.em = this.em;
        GameEngine gameEngine2 = GameEngine.getInstance();
        gameEngine2.soundEngine.playSound(SoundEngine.missileFireSound, 0.2f, this.posX, this.posY);
        gameEngine2.effectManager.createLightEffect(projectileA2, -1118720);
        gameEngine2.effectManager.createLightEffect(pointFE2.a, pointFE2.b, this.posZ, -1127220);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean a(int i, BaseUnit baseUnit, boolean z, boolean z2) {
        if (!z && z2 && !h(baseUnit)) {
            return false;
        }
        if (R(i)) {
            if (!baseUnit.isBuildingSelectable()) {
                return false;
            }
            return true;
        }
        if (baseUnit.isBuildingSelectable()) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 310.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        if (R(i)) {
            i -= 4;
        }
        return 110 - (i * 20);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        if (R(i)) {
            i -= 4;
        }
        return i * 20;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 0.4f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bc */
    public float getHeavyTankAnimationSpeed() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public int bh() {
        return 1;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 0.8f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.04f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: w */
    public float getTurretTurnSpeed(int i) {
        if (R(i)) {
            return 1.0f;
        }
        return 0.08f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        if (R(i)) {
            return 4.5f;
        }
        return 2.5f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.03f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.08f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a_ */
    public Rect getHeavyTankBounds(boolean z) {
        if (this.isDestroyed && !z) {
            return super.getHeavyTankBounds(z);
        }
        if (z) {
            return super.getHeavyTankBounds(z);
        }
        int i = 0 + (this.e * this.es);
        this.g.a(i, 0, i + this.es, 0 + this.et);
        return this.g;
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
        return 20.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public PointF canTransportUnitType(int i) {
        PointF pointFG = super.canTransportUnitType(i);
        float fFastCos = pointFG.a;
        float fFastSin = pointFG.b;
        if (!R(i)) {
            if (i <= 1) {
                fFastCos += Utility.fastCos(this.rotationSpeed) * 5.0f;
                fFastSin += Utility.fastSin(this.rotationSpeed) * 5.0f;
            }
            float f = (-45) + (90 * i);
            fFastCos += Utility.fastCos(this.rotationSpeed + f) * 18.0f;
            fFastSin += Utility.fastSin(this.rotationSpeed + f) * 18.0f;
        }
        tempPointF3.a(fFastCos, fFastSin);
        return tempPointF3;
    }

    public boolean R(int i) {
        if (i >= 4) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bl */
    public int getTechLevel() {
        return 6;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
        y.a(this, getHeavyTankMovementSpeed());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cw */
    public int getUnitAIPathfindIterations() {
        return 5;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: dd */
    public boolean getUnitAICombatTarget() {
        return true;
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
