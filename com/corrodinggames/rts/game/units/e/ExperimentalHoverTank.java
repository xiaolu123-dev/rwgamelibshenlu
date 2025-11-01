package com.corrodinggames.rts.game.units.e;

import android.graphics.Paint;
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
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.units.e.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/c.class */
public class ExperimentalHoverTank extends h {
    static Texture a = null;
    static Texture b = null;
    static Texture c = null;
    public static Texture d = null;
    public static Texture e = null;
    static Texture[] f = new Texture[10];
    int g;
    float h;
    Projectile i;
    Rect j;
    Paint k;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.experimentalHoverTank;
    }

    public static void f() {
        GameEngine gameEngine = GameEngine.getInstance();
        Texture textureA = gameEngine.graphicsEngine2.a(R.drawable.experimental_hovertank);
        f = PlayerTeam.getUnitCountByType(textureA);
        a = gameEngine.graphicsEngine2.a(R.drawable.experimental_hovertank_dead);
        b = gameEngine.graphicsEngine2.a(R.drawable.experimental_hovertank_turret);
        c = attackUnit(textureA, textureA.m() / 1, textureA.l());
        d = gameEngine.graphicsEngine2.a(R.drawable.experimental_hovertank_shield);
        e = gameEngine.graphicsEngine2.a(R.drawable.shield_mid);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        if (this.i != null && this.i.ej) {
            this.i = null;
        }
        gameOutputStream.writeObjectIdOrMinusOne(this.i);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.i = (Projectile) gameInputStream.readBaseUnitWithStatus(Projectile.class);
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return a;
        }
        return f[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return c;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && this.posZ > -2.0f;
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
        return b;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: T */
    public Texture getTransportUnloadPosition() {
        return d;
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

    public ExperimentalHoverTank(boolean z) {
        super(z);
        this.h = 0.0f;
        this.j = new Rect();
        this.k = y.a();
        a(f[7], 1);
        this.speed = 30.0f;
        this.maxSpeed = this.speed + 1.0f;
        this.maxHealth = 3500.0f;
        this.currentHealth = this.maxHealth;
        this.unitEnergyMax = 5000.0f;
        this.shield = this.unitEnergyMax;
        this.baseTexture = f[7];
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bW */
    public float getUnitTeamData() {
        if (this.unitEnergyMax > 0.0f && this.shield < this.unitEnergyMax) {
            return this.shield / this.unitEnergyMax;
        }
        return super.getUnitTeamData();
    }

    @Override // com.corrodinggames.rts.game.units.e.h, com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f2) {
        super.updateAirUnitPhysics(f2);
        if (this.isDestroyed || !isAlive()) {
            return;
        }
        if (!this.isDestroyed) {
            if (this.acceleration != 0.0f) {
                S(2);
            } else {
                S(4);
            }
        }
        if (this.isRepairing) {
        }
        this.h += 1.0f * f2;
        if (this.h > 360.0f) {
            this.h -= 360.0f;
        }
        this.posZ = Utility.distanceSq(this.posZ, 4.0f + (Utility.fastSin(this.h) * 2.0f), 0.1f * f2);
        this.shield = Utility.distanceSq(this.shield, this.unitEnergyMax, 0.25f * f2);
        this.unitShieldMax = Utility.distanceSq(this.unitShieldMax, 0.0f, 4.0f * f2);
        if (this.unitShieldMax > 50.0f) {
            this.unitShieldMax = 50.0f;
        }
        if (this.i != null) {
            PointF pointFE = mo191E(0);
            this.i.posX = pointFE.a;
            this.i.posY = pointFE.b;
            this.i.posZ = this.posZ;
            if (this.i.ej) {
                this.i = null;
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 80000.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: L */
    public float getUnitMass(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: K */
    public PointF getShadowTexture(int i) {
        PointF pointFK = super.getShadowTexture(i);
        if (this.i != null) {
            pointFK.a += this.i.K;
            pointFK.b += this.i.L;
        }
        return pointFK;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        GameEngine.getInstance();
        PointF pointFE = mo191E(i);
        if (this.i != null) {
            boolean z = false;
            if (this.i.ej) {
                z = true;
            }
            if (this.i.l != baseUnit) {
                z = true;
            }
            if (z) {
                this.i = null;
            }
        }
        float heavyTankAttackDamage = getHeavyTankAttackDamage(i) + getMuzzlePoint(i) + 5.0f;
        if (this.i != null) {
            this.i.h = heavyTankAttackDamage;
            return;
        }
        Projectile projectileA = Projectile.a(this, pointFE.a, pointFE.b);
        projectileA.U = 380.0f;
        projectileA.l = baseUnit;
        projectileA.h = heavyTankAttackDamage;
        projectileA.B = true;
        projectileA.A = true;
        projectileA.aQ = true;
        projectileA.E = true;
        projectileA.J = 70.0f;
        projectileA.F = 230.0f;
        projectileA.ak = 0.75f;
        projectileA.em = this.em;
        this.i = projectileA;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 180.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 8.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        return 8.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 0.6f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bc */
    public float getHeavyTankAnimationSpeed() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 1.1f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.03f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 1.5f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.02f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.02f;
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
        int i = 0 + (this.g * this.es);
        this.j.a(i, 0, i + this.es, 0 + this.et);
        return this.j;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f2) {
        Texture transportUnloadPosition;
        if (!super.drawUnit(f2)) {
            return false;
        }
        y.a((UnitEntity) this);
        if (!this.isDestroyed) {
            float fClamp = 0.0f;
            if (this.i != null) {
                fClamp = Utility.clamp(this.i.e(), 0.25f) * 3.0f;
            }
            y.a(this, MammothTank.e, fClamp, 0);
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if (!this.isDestroyed && this.shield > 0.0f && this.energy == 0.0f && (transportUnloadPosition = getTransportUnloadPosition()) != null) {
            this.k.a((int) ((0.09f + ((this.shield / this.unitEnergyMax) * 0.4f) + ((Utility.clamp(this.unitShieldMax, 50.0f) / 50.0f) * 0.5f)) * 255.0f), 255, 255, 255);
            gameEngine.graphicsEngine2.a(transportUnloadPosition, this.posX - gameEngine.mapHeight, (this.posY - gameEngine.worldWidth) - this.posZ, getUnitArmorRating(false) - 90.0f, this.k);
            return true;
        }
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
        return 8.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public PointF canTransportUnitType(int i) {
        tempPointF3.a(this.posX, this.posY);
        return tempPointF3;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bl */
    public int getTechLevel() {
        return 1;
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

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f2) {
        super.damageHeavyTank(f2);
        y.a(this, getHeavyTankMovementSpeed());
    }
}
