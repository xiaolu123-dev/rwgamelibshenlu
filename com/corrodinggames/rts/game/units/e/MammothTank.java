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
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;

/* renamed from: com.corrodinggames.rts.game.units.e.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/l.class */
public class MammothTank extends LandUnit {
    static Texture a = null;
    static Texture b = null;
    static Texture[] c = new Texture[10];
    static Texture d = null;
    public static Texture e = null;
    int f;
    float g;
    Rect h;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.mammothTank;
    }

    public static void f() {
        GameEngine gameEngine = GameEngine.getInstance();
        Texture textureA = gameEngine.graphicsEngine2.a(R.drawable.mammoth_tank);
        c = PlayerTeam.getUnitCountByType(textureA);
        a = gameEngine.graphicsEngine2.a(R.drawable.mammoth_tank_dead);
        b = gameEngine.graphicsEngine2.a(R.drawable.mammoth_tank_turret);
        e = gameEngine.graphicsEngine2.a(R.drawable.lighting_charge);
        d = attackUnit(textureA, textureA.m() / 2, textureA.l());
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
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && this.posZ > -2.0f && !this.isDestroyed;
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
        GameEngine.getInstance();
        this.baseTexture = a;
        S(0);
        this.isAttacking = false;
        a(UnitSize.largeUnit);
        return true;
    }

    public MammothTank(boolean z) {
        super(z);
        this.h = new Rect();
        a(c[7], 2);
        this.speed = 21.0f;
        this.maxSpeed = this.speed + 1.0f;
        this.maxHealth = 2900.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = c[7];
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (this.isRepairing) {
            this.g += f;
            if (this.g > 3.0f) {
                this.g = 0.0f;
                this.f = 1 - this.f;
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 14000.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFE = mo191E(i);
        Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b);
        projectileA.ar = Color.a(255, 247, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_EISU, 129);
        projectileA.U = 260.0f;
        projectileA.l = baseUnit;
        projectileA.h = 20.0f;
        projectileA.t = 4.0f;
        projectileA.x = 2.0f;
        projectileA.aQ = true;
        projectileA.A = true;
        projectileA.M = true;
        projectileA.ai = 0.5f;
        projectileA.ak = 1.0f;
        projectileA.al = 0.0f;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createLightEffect(pointFE.a, pointFE.b, this.posZ, -1118482);
        gameEngine.soundEngine.playSound(SoundEngine.lightingBurstSound, 0.2f, this.posX, this.posY);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 210.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 140.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 0.5f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bc */
    public float getHeavyTankAnimationSpeed() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.5f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: w */
    public float getTurretTurnSpeed(int i) {
        return 0.08f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 2.5f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.04f;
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
        return super.a(z, this.f);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        if (!super.drawUnit(f)) {
            return false;
        }
        y.a((UnitEntity) this);
        y.a(this, e, this.movementLevels[0].speed / getMuzzlePoint(0), 0);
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
        return 22.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        return 60.0f;
    }
}
