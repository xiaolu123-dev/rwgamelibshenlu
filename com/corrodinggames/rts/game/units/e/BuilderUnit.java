package com.corrodinggames.rts.game.units.e;

import android.graphics.Paint;
import android.graphics.PointF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitPathPoints;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.PlaceBuildingAction;
import com.corrodinggames.rts.game.units.a.ReclaimTargetAction;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.Vector3D;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.e.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/b.class */
public class BuilderUnit extends LandUnit implements UnitPathPoints {

    /* renamed from: i */
    PointF[] targetPriorityPoints;

    /* renamed from: j */
    PointF[] unitRenderPoints;

    /* renamed from: k */
    static Paint linePaint;

    /* renamed from: l */
    static Paint linePaintOver;

    /* renamed from: m */
    static Paint chargePaint;

    /* renamed from: a */
    static Texture builderTexture = null;

    /* renamed from: b */
    public static Texture builderTexture_dead = null;

    /* renamed from: c */
    static Texture builderShadowTexture = null;

    /* renamed from: d */
    public static Texture[] builderTexture_teamColors = new Texture[10];

    /* renamed from: e */
    public static Texture builderChargeTexture = null;

    /* renamed from: f */
    public static Texture builderDechargeTexture = null;

    /* renamed from: g */
    static Texture builderIconTexture = null;

    /* renamed from: h */
    public static Texture[] builderIconTexture_teamColors = new Texture[10];

    /* renamed from: n */
    static AbstractUnitAction reclaimAction = new ReclaimTargetAction(false);

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.builder;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: b */
    public PointF[] getTargetPriority() {
        return this.targetPriorityPoints;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: e_ */
    public PointF[] isUnitHidden() {
        return this.unitRenderPoints;
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return builderIconTexture_teamColors[this.team.getTeamColorIndex()];
    }

    /* renamed from: K */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        builderTexture = gameEngine.graphicsEngine2.a(R.drawable.builder);
        builderTexture_dead = gameEngine.graphicsEngine2.a(R.drawable.builder_dead);
        builderShadowTexture = attackUnit(builderTexture, builderTexture.m(), builderTexture.l());
        builderTexture_teamColors = PlayerTeam.getUnitCountByType(builderTexture);
        builderChargeTexture = gameEngine.graphicsEngine2.a(R.drawable.builder_charge);
        builderDechargeTexture = gameEngine.graphicsEngine2.a(R.drawable.builder_decharge);
        builderIconTexture = gameEngine.graphicsEngine2.a(R.drawable.unit_icon_builder);
        builderIconTexture_teamColors = PlayerTeam.getUnitCountByType(builderIconTexture);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public boolean isBuildingBlocked(BaseUnit baseUnit) {
        if (!baseUnit.q() && baseUnit.isBuildingLocked()) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return builderTexture_dead;
        }
        return builderTexture_teamColors[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return builderShadowTexture;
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
        this.baseTexture = builderTexture_dead;
        S(0);
        this.isAttacking = false;
        a(UnitSize.small);
        return true;
    }

    public BuilderUnit(boolean z) {
        super(z);
        this.targetPriorityPoints = new PointF[6];
        this.unitRenderPoints = new PointF[this.targetPriorityPoints.length];
        linePaint = new Paint();
        linePaint.a(40, 0, 255, 0);
        linePaint.a(true);
        linePaint.a(2.0f);
        linePaint.a(Paint.Cap.ROUND);
        linePaintOver = new Paint();
        linePaintOver.a(linePaint);
        linePaintOver.a(55, 255, 60, 60);
        chargePaint = new Paint();
        chargePaint.a(60, 255, 255, 255);
        T(20);
        U(20);
        this.speed = 10.0f;
        this.maxSpeed = this.speed + 2.0f;
        this.maxHealth = 170.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = builderTexture;
        for (int i = 0; i < this.targetPriorityPoints.length; i++) {
            this.targetPriorityPoints[i] = new PointF();
            this.unitRenderPoints[i] = new PointF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void updateTargetPriorityPoints(float f, UnitPathPoints unitPathPoints) {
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
            pointF3.a = Utility.distanceSq(pointF3.a, pointF4.a, 0.1f * f);
            pointF3.b = Utility.distanceSq(pointF3.b, pointF4.b, 0.1f * f);
            pointF3.a += (pointF4.a - pointF3.a) * 0.04f * f;
            pointF3.b += (pointF4.b - pointF3.b) * 0.04f * f;
            float f2 = baseUnitX.speed * 0.75f;
            if (Utility.abs(pointF3.a - pointF4.a) < 1.0f) {
                pointF4.a = Utility.m286d(-f2, f2);
            }
            if (Utility.abs(pointF3.b - pointF4.b) < 1.0f) {
                pointF4.b = Utility.m286d(-f2, f2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void drawTargetPriorityPoints(float f, UnitPathPoints unitPathPoints) {
        UnitEntity unitEntity = (UnitEntity) unitPathPoints;
        BaseUnit baseUnitX = unitEntity.X();
        if (baseUnitX != null) {
            boolean zY = unitEntity.Y();
            if (!zY && unitEntity.aO) {
                return;
            }
            GameEngine gameEngine = GameEngine.getInstance();
            PointF[] targetPriority = unitPathPoints.getTargetPriority();
            Paint paint = linePaint;
            if (zY) {
                paint = linePaintOver;
            }
            Vector3D vector3DBn = unitEntity.bn();
            for (PointF pointF : targetPriority) {
                float f2 = (baseUnitX.posX + pointF.a) - gameEngine.mapHeight;
                float f3 = ((baseUnitX.posY - baseUnitX.posZ) + pointF.b) - gameEngine.worldWidth;
                gameEngine.graphicsEngine2.a((vector3DBn.a + (pointF.a * 0.15f)) - gameEngine.mapHeight, (((vector3DBn.b - vector3DBn.c) + (pointF.b * 0.15f)) - gameEngine.worldWidth) - unitEntity.posZ, f2, f3, paint);
                gameEngine.graphicsEngine2.k();
                gameEngine.graphicsEngine2.b(f2, f3);
                gameEngine.graphicsEngine2.a(0.5f, 0.5f);
                if (zY) {
                    gameEngine.graphicsEngine2.a(builderDechargeTexture, 0.0f, 0.0f, chargePaint);
                } else {
                    gameEngine.graphicsEngine2.a(builderChargeTexture, 0.0f, 0.0f, chargePaint);
                }
                gameEngine.graphicsEngine2.l();
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!this.isDestroyed) {
            updateTargetPriorityPoints(f, this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f, boolean z) {
        super.isValidAttackTarget(f, z);
        if (!this.isDestroyed) {
            drawTargetPriorityPoints(f, this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        return 30.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float f(int i) {
        return 1.3f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        if (!super.drawUnit(f)) {
            return false;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if (!this.isDestroyed) {
            float muzzlePoint = this.movementLevels[0].speed / getMuzzlePoint(0);
            if (muzzlePoint != 0.0f) {
                Vector3D vector3DBn = bn();
                gameEngine.graphicsEngine2.i();
                gameEngine.graphicsEngine2.b(vector3DBn.a - gameEngine.mapHeight, (vector3DBn.b - vector3DBn.c) - gameEngine.worldWidth);
                gameEngine.graphicsEngine2.a(muzzlePoint, muzzlePoint);
                if (Y()) {
                    gameEngine.graphicsEngine2.a(builderDechargeTexture, 0.0f, 0.0f, (Paint) null);
                } else {
                    gameEngine.graphicsEngine2.a(builderChargeTexture, 0.0f, 0.0f, (Paint) null);
                }
                gameEngine.graphicsEngine2.j();
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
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
        if (isMoving()) {
            return 0.6f;
        }
        return 0.8f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        if (isMoving()) {
            return 1.7f;
        }
        return 3.8f;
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

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void performUnitAction(AbstractUnitAction abstractUnitAction, boolean z) {
    }

    /* renamed from: a */
    public static void addAvailableActions(ArrayList arrayList, int i) {
        arrayList.add(reclaimAction);
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.extractor, 1, 1));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.turret, 1, 2));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.antiAirTurret, 1, 3));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.landFactory, 1, 4));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.airFactory, 1, 5));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.seaFactory, 1, 6));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.laserDefence, 1, 7));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.repairbay, 1, 8));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.fabricator, 1, 9));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.experimentalLandFactory, 1, 10));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.NukeLaucher, 1, 14));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.AntiNukeLaucher, 1, 15));
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return r().getUnitsByCount(getUnitMovementType());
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
    /* renamed from: g */
    public boolean canRepairUnit(BaseUnit baseUnit, boolean z) {
        return true;
    }
}
