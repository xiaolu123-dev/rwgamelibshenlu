package com.corrodinggames.rts.game.units.d;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.RectF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.QueueUnitAction;
import com.corrodinggames.rts.game.units.a.SetRallyAction;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectEmitter;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/e.class */
public class CommandCenter extends FactoryWithQueue {

    /* renamed from: a */
    static Texture baseTexture = null;

    /* renamed from: b */
    static Texture[] teamTextures = new Texture[10];

    /* renamed from: c */
    static Texture deadTexture = null;

    /* renamed from: d */
    static Texture backgroundTexture = null;

    /* renamed from: e */
    float resourceGenerationTimer;

    /* renamed from: f */
    public float animationTimer1;

    /* renamed from: g */
    public float animationTimer2;

    /* renamed from: h */
    public int animationCounter;

    /* renamed from: i */
    public float animationTimer3;

    /* renamed from: j */
    public float animationTimer4;

    /* renamed from: k */
    float frameTimer;

    /* renamed from: l */
    int frameIndex;

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeFloat(this.resourceGenerationTimer);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.resourceGenerationTimer = gameInputStream.readFloat();
        super.readFromStream(gameInputStream);
    }

    /* renamed from: b */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        baseTexture = gameEngine.graphicsEngine2.a(R.drawable.base);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.base_dead);
        backgroundTexture = gameEngine.graphicsEngine2.a(R.drawable.base_back);
        teamTextures = PlayerTeam.getUnitCountByType(baseTexture);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.commandCenter;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.baseTexture = deadTexture;
        this.overlayTexture = null;
        S(0);
        this.isAttacking = false;
        a(UnitSize.large);
        float f = this.posX;
        float f2 = this.posY;
        gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
        Effect effectCreateLightEffect = gameEngine.effectManager.createLightEffect(f, f2, this.posZ, Color.a(255, 255, 255, 255));
        if (effectCreateLightEffect != null) {
            effectCreateLightEffect.G = 8.0f;
            effectCreateLightEffect.F = 5.0f;
            effectCreateLightEffect.E = 0.9f;
            effectCreateLightEffect.V = 20.0f;
            effectCreateLightEffect.W = effectCreateLightEffect.V;
            effectCreateLightEffect.r = true;
        }
        gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
        Effect effectCreateSmallExplosion = gameEngine.effectManager.createSmallExplosion(f, f2, 0.0f, -1127220);
        if (effectCreateSmallExplosion != null) {
            effectCreateSmallExplosion.G = 0.2f;
            effectCreateSmallExplosion.F = 2.0f;
            effectCreateSmallExplosion.ar = (short) 2;
            effectCreateSmallExplosion.V = 45.0f;
            effectCreateSmallExplosion.W = effectCreateSmallExplosion.V;
            effectCreateSmallExplosion.U = 0.0f;
        }
        gameEngine.effectManager.createExplosionWithVelocity(this.posX, this.posY, this.posZ, 40.0f, 70.0f);
        EffectEmitter.a(this.posX, this.posY);
        EffectEmitter.b(this.posX, this.posY).a = 800.0f;
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: S */
    public void updateTextures() {
        super.updateTextures();
        if (this.isDestroyed) {
            this.overlayTexture = null;
        } else {
            this.overlayTexture = backgroundTexture;
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadTexture;
        }
        return teamTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    public CommandCenter(boolean z) {
        super(z);
        this.frameTimer = 20.0f;
        this.frameIndex = 0;
        this.baseTexture = baseTexture;
        this.overlayTexture = backgroundTexture;
        T(53);
        U(68);
        this.speed = 30.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 4000.0f;
        this.currentHealth = this.maxHealth;
        S(3);
        this.buildingTargetRect.a(-1, -1, 1, 1);
        this.buildingVelocityRect.a(-1, -1, 1, 2);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cF */
    public RectF getUnitBounds() {
        RectF rectFCF = super.getUnitBounds();
        rectFCF.a(6.0f, 0.0f);
        return rectFCF;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        GameEngine.getInstance();
        super.updateAirUnitPhysics(f);
        if (!isAlive() || this.isDestroyed) {
            return;
        }
        this.frameTimer = Utility.trim(this.frameTimer, f);
        if (this.frameTimer == 0.0f) {
            this.frameTimer = 5.0f;
            this.frameIndex++;
            if (this.frameIndex > 6) {
                this.frameIndex = 0;
                this.frameTimer = 70.0f;
            }
            if (this.frameIndex <= 3) {
                this.currentAnimationFrame = this.frameIndex;
            } else {
                this.currentAnimationFrame = 6 - this.frameIndex;
            }
        }
        this.animationTimer1 += f;
        this.animationCounter++;
        this.animationTimer3 += 10.0f;
        if (this.animationTimer4 > f) {
            this.animationTimer4 = f;
        }
        this.animationTimer2 += f;
        this.resourceGenerationTimer += f;
        if (this.resourceGenerationTimer > PlayerTeam.teamColorGreen - 0.1f) {
            this.resourceGenerationTimer -= PlayerTeam.teamColorGreen;
            this.team.b(getResourceGenerationRate() * (PlayerTeam.teamColorGreen / PlayerTeam.teamColorRed));
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cy */
    public float getResourceGenerationRate() {
        return 18.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        return 70.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        Projectile projectileA = Projectile.a(this, this.posX, this.posY);
        PointF pointFK = getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 50);
        projectileA.U = getHeavyTankProjectileSpeed(i);
        projectileA.l = baseUnit;
        projectileA.h = 180.0f;
        projectileA.t = 2.0f;
        projectileA.r = 5.0f;
        projectileA.aH = true;
        projectileA.aM = true;
        projectileA.aQ = true;
        projectileA.aG = true;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createLightEffect(projectileA, -1118720);
        gameEngine.soundEngine.playSound(SoundEngine.missileFireSound, 0.8f, this.posX, this.posY);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 280.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 70.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 999.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public boolean isTurret(int i, float f) {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return true;
    }

    /* renamed from: a */
    public static void addAvailableActions(ArrayList arrayList, int i) {
        arrayList.add(new SetRallyAction());
        arrayList.add(new QueueUnitAction(UnitTypeEnum.builder, 1.0f));
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return r().getUnitsByCount(getUnitMovementType());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public float setTarget(BaseUnit baseUnit, float f, Projectile projectile) {
        if (f > 2500.0f) {
            f = 2500.0f;
        }
        return super.setTarget(baseUnit, f, projectile);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bJ */
    public boolean isSelectable() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
        y.a(this, getHeavyTankMovementSpeed());
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: s */
    public int getSightRange() {
        return 20;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bp */
    public int getUnitUpgradeLevel() {
        return 35;
    }
}
