package com.corrodinggames.rts.game.units.d.a;

import android.graphics.Color;
import android.graphics.PointF;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;

/* renamed from: com.corrodinggames.rts.game.units.d.a.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/a/d.class */
class ArtilleryTurret extends TurretImplementation {

    /* renamed from: b */
    final /* synthetic */ TurretFactory turretFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ArtilleryTurret(TurretFactory turretFactory) {
        super(turretFactory);
        this.turretFactory = turretFactory;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: c */
    public String getTurretType() {
        return TurretFactory.ARTILLERY_TURRET_TYPE;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: d */
    public int getBuildCost() {
        return UnitTypeEnum.turret.canBeBuilt() + TurretFactory.upgradeToArtilleryAction.isConfirmed();
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: d */
    public Texture getTurretTopTexture(int i) {
        return TurretFactory.turretTopArtilleryTexture;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    float getAttackRange() {
        return 350.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    public float getAttackDelay(int i) {
        return 220.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: b */
    public float getAttackDamage(int i) {
        return 100.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFC = getTurretType(i);
        Projectile projectileA = Projectile.a(this.turretFactory, pointFC.a, pointFC.b);
        PointF pointFK = this.turretFactory.getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.h = 150.0f;
        projectileA.t = 4.0f;
        projectileA.aQ = true;
        projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3, 80);
        projectileA.R = (short) 2;
        projectileA.P = (short) 0;
        projectileA.x = 0.9f;
        PointF pointFA = baseUnit.a(pointFC.a, pointFC.b, projectileA.t, projectileA.h, getAttackRange());
        projectileA.aC = true;
        projectileA.m = true;
        projectileA.n = pointFA.a;
        projectileA.o = pointFA.b;
        projectileA.Y = getAttackDamage(i);
        projectileA.Z = 55.0f;
        projectileA.aa = true;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.soundEngine.playSound(SoundEngine.cannonFiringSound, 0.3f, pointFC.a, pointFC.b);
        gameEngine.effectManager.createFlameEffect(pointFC.a, pointFC.b, this.turretFactory.posZ, this.turretFactory.movementLevels[i].targetX);
        gameEngine.effectManager.createLightEffect(projectileA, -1118482);
        Effect effectCreateLightEffect = gameEngine.effectManager.createLightEffect(pointFC.a, pointFC.b, this.turretFactory.posZ, -1118482);
        if (effectCreateLightEffect != null) {
            effectCreateLightEffect.V = 15.0f;
            effectCreateLightEffect.W = effectCreateLightEffect.V;
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: b */
    public int getTechLevel() {
        return 2;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: a */
    public void copyFrom(TurretImplementation turretImplementation) {
        this.turretFactory.maxHealth += 300.0f;
        this.turretFactory.currentHealth += 300.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: e */
    public float getTurretRestingRotationSpeed(int i) {
        return 2.5f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: f */
    public float getTurretTurnSpeed(int i) {
        return 0.2f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretImplementation
    /* renamed from: h */
    public float getTurretOffset(int i) {
        return -2.0f;
    }
}
