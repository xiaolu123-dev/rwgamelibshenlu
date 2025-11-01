package com.corrodinggames.rts.game.units;

import android.graphics.Paint;
import android.graphics.PointF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.map.MapLoadException;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.e.BuilderUnit;
import com.corrodinggames.rts.game.units.e.LandUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;

/* renamed from: com.corrodinggames.rts.game.units.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/g.class */
public class UnitSpawner extends LandUnit implements UnitPathPoints {
    public boolean a;
    PointF[] b;
    PointF[] c;
    static Paint d;
    static Paint e;
    static Paint f;
    int g;
    float h;
    float i;
    int j;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.builder;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: b */
    public PointF[] getTargetPriority() {
        return this.b;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: e_ */
    public PointF[] isUnitHidden() {
        return this.c;
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return landUnitIconTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public boolean isBuildingBlocked(BaseUnit baseUnit) {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return BuilderUnit.builderTexture_dead;
        }
        return BuilderUnit.builderTexture_teamColors[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
        this.baseTexture = BuilderUnit.builderTexture_dead;
        S(0);
        this.isAttacking = false;
        gameEngine.soundEngine.playSound(SoundEngine.unitExplodeSound, 0.8f, this.posX, this.posY);
        resetUnitState();
        return true;
    }

    public UnitSpawner(boolean z) {
        super(z);
        this.b = new PointF[6];
        this.c = new PointF[this.b.length];
        d = new Paint();
        d.a(40, 0, 255, 0);
        d.a(true);
        d.a(2.0f);
        d.a(Paint.Cap.ROUND);
        e = new Paint();
        e.a(d);
        e.a(55, 255, 60, 60);
        f = new Paint();
        f.a(60, 255, 255, 255);
        T(20);
        U(20);
        this.speed = 10.0f;
        this.posX = -1000.0f;
        this.posY = -1000.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 170000.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = BuilderUnit.builderTexture_dead;
        for (int i = 0; i < this.b.length; i++) {
            this.b[i] = new PointF();
            this.c[i] = new PointF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(float f2, UnitPathPoints unitPathPoints) {
        UnitEntity unitEntity = (UnitEntity) unitPathPoints;
        PointF[] targetPriority = unitPathPoints.getTargetPriority();
        PointF[] pointFArrIsUnitHidden = unitPathPoints.isUnitHidden();
        BaseUnit baseUnitX = unitEntity.X();
        unitEntity.aN = baseUnitX != null;
        if (baseUnitX == null) {
            if (targetPriority[0].a != 0.0f || targetPriority[0].b != 0.0f) {
                for (int i = 0; i < targetPriority.length; i++) {
                    PointF pointF = targetPriority[i];
                    PointF pointF2 = pointFArrIsUnitHidden[i];
                    pointF.a = 0.0f;
                    pointF.b = 0.0f;
                    pointF2.a = 0.0f;
                    pointF2.b = 0.0f;
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < targetPriority.length; i2++) {
            PointF pointF3 = targetPriority[i2];
            PointF pointF4 = pointFArrIsUnitHidden[i2];
            pointF3.a = Utility.distanceSq(pointF3.a, pointF4.a, 0.1f * f2);
            pointF3.b = Utility.distanceSq(pointF3.b, pointF4.b, 0.1f * f2);
            pointF3.a += (pointF4.a - pointF3.a) * 0.04f * f2;
            pointF3.b += (pointF4.b - pointF3.b) * 0.04f * f2;
            float f3 = baseUnitX.speed * 0.75f;
            if (Utility.abs(pointF3.a - pointF4.a) < 1.0f) {
                pointF4.a = Utility.m286d(-f3, f3);
            }
            if (Utility.abs(pointF3.b - pointF4.b) < 1.0f) {
                pointF4.b = Utility.m286d(-f3, f3);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f2) {
        super.updateAirUnitPhysics(f2);
        if (!this.isDestroyed) {
            a(f2, this);
        }
        this.currentHealth = this.maxHealth;
        this.g++;
        this.h += f2;
        this.i += f2;
        GameEngine.getInstance();
        if (!this.a) {
            if (this.i > 3.0f) {
                this.i = 0.0f;
                w();
                return;
            }
            return;
        }
        GameEngine.logInfo("Stress test active");
        for (int i = 0; i < 6000; i++) {
            w();
        }
        getUnitAICondition();
    }

    public void w() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.j++;
        UnitType unitType = (UnitType) UnitTypeEnum.ae.get(Utility.getDeterministicRandomInt((GameObject) this, 0, UnitTypeEnum.ae.size() - 1, 1 + this.j));
        boolean z = true;
        if (CustomUnitConfig.instance == unitType) {
            z = false;
        }
        if (unitType == UnitTypeEnum.spreadingFire) {
            z = false;
        }
        if (z) {
            BaseUnit baseUnitCreateUnitInstance = unitType.createUnitInstance();
            baseUnitCreateUnitInstance.posX = Utility.getDeterministicRandomInt((GameObject) this, 200, ((int) gameEngine.tileMap.getWorldWidth()) - 200, 2 + this.g + this.j);
            baseUnitCreateUnitInstance.posY = Utility.getDeterministicRandomInt((GameObject) this, 200, ((int) gameEngine.tileMap.getWorldHeight()) - 200, 3 + this.g + this.j + (this.j * 9));
            try {
                baseUnitCreateUnitInstance.setTeam(Utility.getDeterministicRandomInt((GameObject) this, 0, 3, 4 + this.g + this.j + (this.j * 9)));
                PlayerTeam.c(baseUnitCreateUnitInstance);
                if (baseUnitCreateUnitInstance.isStealth()) {
                    baseUnitCreateUnitInstance.renderUnit();
                }
                if (baseUnitCreateUnitInstance.isUnitStunned()) {
                    baseUnitCreateUnitInstance.renderUnit();
                }
            } catch (MapLoadException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f2, boolean z) {
        if (!this.isDestroyed) {
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float f(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f2) {
        if (!super.drawUnit(f2)) {
            return false;
        }
        GameEngine.getInstance();
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b_ */
    public boolean isBuildingConstructionComplete() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: y */
    public int getRepairRange() {
        return 850000;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b */
    public float getDistanceToTarget(BaseUnit baseUnit) {
        return 1.0E7f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: c */
    public float getUnitDistanceToTarget(BaseUnit baseUnit) {
        return 1.0E7f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 30.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 100.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        if (isMoving()) {
            return 4.7f;
        }
        return 4.8f;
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

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.04f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.1f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public boolean spawnUnitFromTransport() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 10.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && !this.isDestroyed;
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

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: u */
    public boolean isStealth() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.MovableUnit, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: I */
    public boolean isBuildingTransportFull() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean d(BaseUnit baseUnit) {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: J */
    public boolean mo192J() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public float setTarget(BaseUnit baseUnit, float f2, Projectile projectile) {
        return super.setTarget(baseUnit, 0.0f, projectile);
    }
}
