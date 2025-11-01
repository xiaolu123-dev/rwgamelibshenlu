package com.corrodinggames.rts.game.units.d;

import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitPathPoints;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.ReclaimTargetAction;
import com.corrodinggames.rts.game.units.a.RepairTargetAction;
import com.corrodinggames.rts.game.units.e.BuilderUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.r */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/r.class */
public class RepairBay extends BaseBuilding implements UnitPathPoints {

    /* renamed from: d */
    float repairTimer;

    /* renamed from: f */
    Rect drawRect;

    /* renamed from: g */
    Rect tempRect;

    /* renamed from: i */
    PointF[] targetPriorityPoints;

    /* renamed from: j */
    PointF[] hiddenPoints;

    /* renamed from: a */
    static Texture baseTexture = null;

    /* renamed from: b */
    static Texture[] teamTextures = new Texture[10];

    /* renamed from: c */
    static Texture deadTexture = null;
    public static AutoRepairCallback e = new AutoRepairCallback(true);

    /* renamed from: h */
    static ArrayList availableActions = new ArrayList();

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.repairbay;
    }

    static {
        availableActions.add(new ReclaimTargetAction(true));
        availableActions.add(new RepairTargetAction());
    }

    /* renamed from: M */
    public static void initializeTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        baseTexture = gameEngine.graphicsEngine2.a(R.drawable.repair_bay);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.repair_bay_dead);
        teamTextures = PlayerTeam.getUnitCountByType(baseTexture);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        this.baseTexture = deadTexture;
        S(0);
        this.isAttacking = false;
        a(UnitSize.normal);
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadTexture;
        }
        if (this.team == null) {
            return teamTextures[teamTextures.length - 1];
        }
        return teamTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
    }

    public RepairBay(boolean z) {
        super(z);
        this.drawRect = new Rect();
        this.tempRect = new Rect();
        this.targetPriorityPoints = new PointF[6];
        this.hiddenPoints = new PointF[this.targetPriorityPoints.length];
        this.baseTexture = baseTexture;
        b(baseTexture);
        this.speed = 30.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 1000.0f;
        this.currentHealth = this.maxHealth;
        this.buildingTargetRect.a(-1, -1, 1, 1);
        this.buildingVelocityRect.a(-1, -1, 1, 1);
        for (int i = 0; i < this.targetPriorityPoints.length; i++) {
            this.targetPriorityPoints[i] = new PointF();
            this.hiddenPoints[i] = new PointF();
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: y */
    public int getRepairRange() {
        return SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: c */
    public float getUnitDistanceToTarget(BaseUnit baseUnit) {
        return 0.2f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public boolean isBuildingBlocked(BaseUnit baseUnit) {
        if (baseUnit.q()) {
            return false;
        }
        return true;
    }

    public static UnitCommand a(UnitEntity unitEntity, float f, float f2, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        e.configure(unitEntity.getRepairRange() + f2, z);
        gameEngine.unitSpatialIndex.a(unitEntity.posX, unitEntity.posY, unitEntity.getRepairRange() + f2, unitEntity, f, e);
        BaseUnit baseUnit = e.bestTarget;
        if (baseUnit != null) {
            UnitCommand unitCommandAo = unitEntity.ao();
            unitCommandAo.setRepairCommand(baseUnit);
            if (unitCommandAo != null) {
                unitCommandAo.attackMoveRange = f2;
                unitCommandAo.isRepeating = true;
                return unitCommandAo;
            }
            return null;
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!isAlive() || this.isDestroyed) {
            return;
        }
        this.repairTimer += f;
        if (aq() && this.repairTimer > 40.0f) {
            this.repairTimer = 0.0f;
            a((UnitEntity) this, f, 0.0f, false);
        }
        if (!this.isDestroyed) {
            BuilderUnit.updateTargetPriorityPoints(f, this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        return super.drawUnit(f);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f, boolean z) {
        super.isValidAttackTarget(f, z);
        if (!this.isDestroyed) {
            BuilderUnit.drawTargetPriorityPoints(f, this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        throw new RuntimeException("Unit cannot shoot");
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public PointF mo191E(int i) {
        PointF pointFG = canTransportUnitType(i);
        tempPointF2.a(pointFG.a + 0.0f, pointFG.b - 33.0f);
        return tempPointF2;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return availableActions;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: b */
    public PointF[] getTargetPriority() {
        return this.targetPriorityPoints;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: e_ */
    public PointF[] isUnitHidden() {
        return this.hiddenPoints;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return getRepairRange();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
        y.a(this, getRepairRange());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: g */
    public boolean canRepairUnit(BaseUnit baseUnit, boolean z) {
        return true;
    }
}
