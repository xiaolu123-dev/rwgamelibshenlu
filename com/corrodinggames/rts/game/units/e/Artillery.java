package com.corrodinggames.rts.game.units.e;

import android.graphics.Color;
import android.graphics.PointF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;

/* renamed from: com.corrodinggames.rts.game.units.e.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/a.class */
public class Artillery extends LandUnit {
    static Texture a = null;
    static Texture b = null;
    static Texture c = null;
    static Texture[] d = new Texture[10];

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.artillery;
    }

    public static void f() {
        GameEngine gameEngine = GameEngine.getInstance();
        a = gameEngine.graphicsEngine2.a(R.drawable.artillery2);
        b = gameEngine.graphicsEngine2.a(R.drawable.artillery1_dead);
        d = PlayerTeam.getUnitCountByType(a);
        c = getUnitTextureSize(a);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return b;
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
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine.getInstance();
        this.baseTexture = b;
        S(0);
        this.isAttacking = false;
        a(UnitSize.normal);
        return true;
    }

    public Artillery(boolean z) {
        super(z);
        T(28);
        U(50);
        this.speed = 18.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 140.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = a;
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFE = mo191E(i);
        Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b);
        PointF pointFK = getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.h = 150.0f;
        projectileA.t = 4.0f;
        projectileA.aQ = true;
        projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3, 80);
        projectileA.R = (short) 2;
        projectileA.P = (short) 1;
        projectileA.x = 0.9f;
        PointF pointFA = baseUnit.a(pointFE.a, pointFE.b, projectileA.t, projectileA.h, getHeavyTankMovementSpeed());
        projectileA.aC = true;
        projectileA.m = true;
        projectileA.n = pointFA.a;
        projectileA.o = pointFA.b;
        projectileA.Y = 80.0f;
        projectileA.Z = 45.0f;
        projectileA.aa = true;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.soundEngine.playSound(SoundEngine.cannonFiringSound, 0.3f, pointFE.a, pointFE.b);
        gameEngine.effectManager.createFlameEffect(pointFE.a, pointFE.b, this.posZ, this.movementLevels[i].targetX);
        Effect effectCreateLightEffect = gameEngine.effectManager.createLightEffect(pointFE.a, pointFE.b, this.posZ, -1118482);
        if (effectCreateLightEffect != null) {
            effectCreateLightEffect.V = 15.0f;
            effectCreateLightEffect.W = effectCreateLightEffect.V;
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bW */
    public float getUnitTeamData() {
        if (this.movementLevels[0].rotation > 0.0f) {
            return 1.0f - (this.movementLevels[0].rotation / getHeavyTankAttackDamage(0));
        }
        return super.getUnitTeamData();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 290.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 240.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 0.9f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 1.7f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.05f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 99.0f;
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
    /* renamed from: E */
    public boolean spawnUnitFromTransport() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 20.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.05f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.12f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
        y.a(this, getHeavyTankMovementSpeed());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 14000.0f;
    }
}
