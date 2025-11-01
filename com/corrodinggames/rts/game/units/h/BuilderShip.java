package com.corrodinggames.rts.game.units.h;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitPathPoints;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.PlaceBuildingAction;
import com.corrodinggames.rts.game.units.a.ReclaimTargetAction;
import com.corrodinggames.rts.game.units.e.BuilderUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.h.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/h/b.class */
public class BuilderShip extends WaterUnit implements UnitPathPoints {
    PointF[] f;
    PointF[] g;
    Rect h;
    static Texture a = null;
    static Texture b = null;
    static Texture c = null;
    static Texture d = null;
    static Texture[] e = new Texture[10];
    static AbstractUnitAction i = new ReclaimTargetAction(false);

    @Override // com.corrodinggames.rts.game.units.h.WaterUnit, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return BuilderUnit.builderIconTexture_teamColors[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.builderShip;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: b */
    public PointF[] getTargetPriority() {
        return this.f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: e_ */
    public PointF[] isUnitHidden() {
        return this.g;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 6000.0f;
    }

    public static void t_() {
        GameEngine gameEngine = GameEngine.getInstance();
        b = gameEngine.graphicsEngine2.a(R.drawable.builder_ship);
        a = gameEngine.graphicsEngine2.a(R.drawable.builder_ship_dead);
        c = gameEngine.graphicsEngine2.a(R.drawable.builder_ship_turret);
        e = PlayerTeam.getUnitCountByType(b);
        d = attackUnit(b, b.m(), b.l());
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return a;
        }
        return e[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i2) {
        return c;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return d;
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
        this.baseTexture = a;
        S(0);
        this.isAttacking = false;
        return true;
    }

    public BuilderShip(boolean z) {
        super(z);
        this.f = new PointF[6];
        this.g = new PointF[this.f.length];
        this.h = new Rect();
        b(b);
        this.speed = 13.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 500.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = b;
        for (int i2 = 0; i2 < this.f.length; i2++) {
            this.f[i2] = new PointF();
            this.g[i2] = new PointF();
        }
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
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 1.9f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 0.12f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i2) {
        return 3.5f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: w */
    public float getTurretTurnSpeed(int i2) {
        return 0.25f;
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

    @Override // com.corrodinggames.rts.game.units.h.WaterUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!this.isDestroyed) {
            BuilderUnit.updateTargetPriorityPoints(f, this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f, boolean z) {
        super.isValidAttackTarget(f, z);
        if (!this.isDestroyed) {
            BuilderUnit.drawTargetPriorityPoints(f, this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        if (!super.drawUnit(f)) {
            return false;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        y.a((UnitEntity) this);
        if (!this.isDestroyed) {
            float muzzlePoint = this.movementLevels[0].speed / getMuzzlePoint(0);
            if (muzzlePoint != 0.0f) {
                PointF pointFE = mo191E(0);
                gameEngine.graphicsEngine2.i();
                gameEngine.graphicsEngine2.b(pointFE.a - gameEngine.mapHeight, (pointFE.b - gameEngine.worldWidth) - this.posZ);
                gameEngine.graphicsEngine2.a(muzzlePoint, muzzlePoint);
                if (Y()) {
                    gameEngine.graphicsEngine2.a(BuilderUnit.builderDechargeTexture, 0.0f, 0.0f, (Paint) null);
                } else {
                    gameEngine.graphicsEngine2.a(BuilderUnit.builderChargeTexture, 0.0f, 0.0f, (Paint) null);
                }
                gameEngine.graphicsEngine2.j();
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i2) {
        return 11.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bl */
    public int getTechLevel() {
        return 1;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public PointF canTransportUnitType(int i2) {
        tempPointF3.a(this.posX + (Utility.fastCos(this.rotationSpeed) * 8.0f), this.posY + (Utility.fastSin(this.rotationSpeed) * 8.0f));
        return tempPointF3;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i2) {
        return 120 - (i2 * 28);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i2) {
        return 30.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float f(int i2) {
        return 1.3f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public boolean isBuildingBlocked(BaseUnit baseUnit) {
        if (!baseUnit.q() && baseUnit.isBuildingLocked()) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void performUnitAction(AbstractUnitAction abstractUnitAction, boolean z) {
    }

    public static void a(ArrayList arrayList, int i2) {
        arrayList.add(i);
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.extractor, 1, 1));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.turret, 1, 2));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.antiAirTurret, 1, 3));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.landFactory, 1, 4));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.airFactory, 1, 5));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.seaFactory, 1, 6));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.fabricator, 1, 7));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.laserDefence, 1, 8));
        arrayList.add(new PlaceBuildingAction(UnitTypeEnum.repairbay, 1, 9));
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return r().getUnitsByCount(getUnitMovementType());
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i2) {
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: y */
    public int getRepairRange() {
        return 145;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: g */
    public boolean canRepairUnit(BaseUnit baseUnit, boolean z) {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public float f(UnitType unitType) {
        int repairRange = getRepairRange();
        int unitProperty = unitType.getUnitProperty(this);
        if (unitProperty == 0 && unitType.isLocked()) {
            unitProperty = 110;
        }
        return repairRange + unitProperty;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: u */
    public int setHeight(BaseUnit baseUnit) {
        return (int) f(baseUnit.r());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public int v(BaseUnit baseUnit) {
        return (int) f(baseUnit.r());
    }
}
