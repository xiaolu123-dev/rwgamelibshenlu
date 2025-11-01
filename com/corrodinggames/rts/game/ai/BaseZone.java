package com.corrodinggames.rts.game.ai;

import android.graphics.PointF;
import com.corrodinggames.rts.game.map.MapTile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.FireUnit;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitCommandType;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.d.b;
import com.corrodinggames.rts.game.units.d.BaseBuilding;
import com.corrodinggames.rts.game.units.d.CommandCenter;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;
import com.corrodinggames.rts.game.units.f.f;
import com.corrodinggames.rts.gameFramework.Command;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.UnitList;
import com.corrodinggames.rts.gameFramework.utility.m;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.a.i */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/i.class */
public class BaseZone extends AIStrategyNode {

    /* renamed from: a */
    float resourceScore;

    /* renamed from: b */
    BaseZoneStage stage;

    /* renamed from: c */
    BaseZoneType zoneType;

    /* renamed from: d */
    float reclaimScore;

    /* renamed from: e */
    float defensiveScore;

    /* renamed from: f */
    float lastFoundBuildingPriority;

    /* renamed from: g */
    float updateTimer;

    /* renamed from: h */
    int lastAttackedTimer;

    /* renamed from: i */
    float landUnitsScore;

    /* renamed from: j */
    float airUnitsScore;

    /* renamed from: k */
    float waterUnitsScore;

    /* renamed from: l */
    float extractorScore;

    /* renamed from: m */
    float lastTimeAttackedByEnemy;

    /* renamed from: n */
    boolean hasResources;

    /* renamed from: o */
    boolean hasLandAccess;

    /* renamed from: p */
    m unitTypesInZone;

    /* renamed from: q */
    UnitList unitsInZone;

    /* renamed from: r */
    UnitList buildingsInZone;

    /* renamed from: s */
    boolean isUnderAttack;

    /* renamed from: t */
    boolean isContested;

    /* renamed from: u */
    float lastTimeScouted;

    /* renamed from: v */
    float lastTimeReclaimed;

    /* renamed from: w */
    PointF tempPoint1;

    /* renamed from: x */
    PointF tempPoint2;

    /* renamed from: y */
    int lastTimeBuilt;

    /* renamed from: z */
    UnitType lastBuiltUnitType;

    /* renamed from: A */
    b lastBuiltCustomUnit;

    /* renamed from: B */
    b lastBuiltCustomUnit2;

    /* renamed from: C */
    int numberOfLandUnits;

    /* renamed from: D */
    int numberOfAirUnits;

    /* renamed from: E */
    String debugText;

    /* renamed from: F */
    int numberOfWaterUnits;

    /* renamed from: G */
    int numberOfBuildings;

    /* renamed from: H */
    boolean isInitialized;

    /* renamed from: I */
    int numberOfExtractors;

    /* renamed from: J */
    int numberOfFactories;

    /* renamed from: K */
    int numberOfCombatUnits;

    /* renamed from: L */
    int numberOfIdleCombatUnits;

    /* renamed from: M */
    boolean isPrimary;

    /* renamed from: N */
    ArrayList rallyPoints;

    /* renamed from: O */
    UnitType lastBuiltFactoryType;

    /* renamed from: P */
    b lastBuiltFactoryCustomUnit;

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeEnumOrdinalOrMinusOne(this.stage);
        gameOutputStream.writeEnumOrdinalOrMinusOne(this.zoneType);
        gameOutputStream.writeFloat(this.reclaimScore);
        gameOutputStream.writeFloat(this.defensiveScore);
        gameOutputStream.writeFloat(this.lastFoundBuildingPriority);
        gameOutputStream.writeFloat(this.updateTimer);
        gameOutputStream.writeFloat(this.landUnitsScore);
        gameOutputStream.writeFloat(this.airUnitsScore);
        gameOutputStream.writeFloat(this.waterUnitsScore);
        gameOutputStream.writeFloat(this.extractorScore);
        gameOutputStream.writeByte(4);
        gameOutputStream.writeFloat(this.lastTimeReclaimed);
        gameOutputStream.writeFloat(this.lastTimeAttackedByEnemy);
        gameOutputStream.writeBoolean(this.hasResources);
        gameOutputStream.writeBoolean(this.hasLandAccess);
        gameOutputStream.writeInt(this.lastAttackedTimer);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode
    /* renamed from: a */
    public void readFromInputStream(GameInputStream gameInputStream) {
        this.stage = (BaseZoneStage) gameInputStream.readEnumOrdinalOrNull(BaseZoneStage.class);
        this.zoneType = (BaseZoneType) gameInputStream.readEnumOrdinalOrNull(BaseZoneType.class);
        this.reclaimScore = gameInputStream.readFloat();
        this.defensiveScore = gameInputStream.readFloat();
        this.lastFoundBuildingPriority = gameInputStream.readFloat();
        this.updateTimer = gameInputStream.readFloat();
        this.landUnitsScore = gameInputStream.readFloat();
        this.airUnitsScore = gameInputStream.readFloat();
        this.waterUnitsScore = gameInputStream.readFloat();
        this.extractorScore = gameInputStream.readFloat();
        byte b = gameInputStream.readByte();
        if (b >= 1) {
            this.lastTimeReclaimed = gameInputStream.readFloat();
        }
        if (b >= 2) {
            this.lastTimeAttackedByEnemy = gameInputStream.readFloat();
        }
        if (b >= 3) {
            this.hasResources = gameInputStream.readBoolean();
            this.hasLandAccess = gameInputStream.readBoolean();
        }
        if (b >= 4) {
            this.lastAttackedTimer = gameInputStream.readInt();
        }
        super.readFromInputStream(gameInputStream);
    }

    public BaseZone(AIController aIController, float f, float f2) {
        super(aIController, f, f2);
        this.reclaimScore = -1.0f;
        this.updateTimer = 100.0f;
        this.landUnitsScore = 50.0f;
        this.airUnitsScore = 50.0f;
        this.unitTypesInZone = new m();
        this.unitsInZone = new UnitList();
        this.buildingsInZone = new UnitList();
        this.lastTimeReclaimed = 0.0f;
        this.tempPoint1 = new PointF();
        this.tempPoint2 = new PointF();
        this.isInitialized = false;
        this.rallyPoints = new ArrayList();
    }

    /* renamed from: a */
    public PointF findClosestResource() {
        MapTile pathingOverrideTileAt;
        GameEngine gameEngine = GameEngine.getInstance();
        PointF pointF = null;
        int i = (int) (this.radius * gameEngine.tileMap.tileScaleX);
        gameEngine.tileMap.setCursorTileIndexFromWorldPoint(this.posX, this.posY);
        int i2 = gameEngine.tileMap.cursorTileX;
        int i3 = gameEngine.tileMap.cursorTileY;
        for (int i4 = i2 - i; i4 <= i2 + i; i4++) {
            for (int i5 = i3 - i; i5 <= i3 + i; i5++) {
                if (gameEngine.tileMap.isInBounds(i4, i5) && (pathingOverrideTileAt = gameEngine.tileMap.getPathingOverrideTileAt(i4, i5)) != null && pathingOverrideTileAt.isResourcePool) {
                    BaseUnit baseUnitB = BaseBuilding.b(i4, i5);
                    boolean z = false;
                    if (baseUnitB == null) {
                        z = true;
                    }
                    if (baseUnitB != null && (baseUnitB instanceof UnitEntity) && !((UnitEntity) baseUnitB).r().isLocked()) {
                        z = true;
                    }
                    if (z) {
                        gameEngine.tileMap.setCursorTileIndexFromTileIndex(i4, i5);
                        if (pointF == null || Utility.getRandomIntInRange(0, 100) < 50) {
                            this.tempPoint1.a(gameEngine.tileMap.cursorTileX + gameEngine.tileMap.halfTileWorldSizeX, gameEngine.tileMap.cursorTileY + gameEngine.tileMap.halfTileWorldSizeY);
                            pointF = this.tempPoint1;
                        }
                    }
                }
            }
        }
        return pointF;
    }

    /* renamed from: a */
    public void removeUnit(UnitEntity unitEntity) {
        this.unitsInZone.remove(unitEntity);
    }

    /* renamed from: b */
    public void updateUnitsInZone() {
        this.unitTypesInZone.clear();
        this.unitsInZone.clear();
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == this.aiController && !baseUnit.isDestroyed && !baseUnit.isStealth() && countUnitsForStrategy(baseUnit)) {
                this.unitsInZone.add(baseUnit);
                UnitType unitType = baseUnit.unitType;
                if (!this.unitTypesInZone.contains(unitType)) {
                    this.unitTypesInZone.add(unitType);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean hasBuilderFor(UnitType unitType) {
        if (a(unitType, false, true) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public boolean canBuild(UnitType unitType) {
        if ((GameEngine.getInstance().isGamePaused && !unitType.C()) || unitType.isGlobalUnit()) {
            return false;
        }
        Object[] objArrA = this.unitTypesInZone.a();
        int size = this.unitTypesInZone.size();
        for (int i = 0; i < size; i++) {
            UnitType unitType2 = (UnitType) objArrA[i];
            BaseUnit[] baseUnitArrA = this.unitsInZone.a();
            int i2 = 0;
            int size2 = this.unitsInZone.size();
            while (true) {
                if (i2 < size2) {
                    BaseUnit baseUnit = baseUnitArrA[i2];
                    if (baseUnit.r() != unitType2 || !(baseUnit instanceof UnitEntity)) {
                        i2++;
                    } else if (((UnitEntity) baseUnit).b(unitType, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public UnitType getBestBuildingToBuild() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.aiController.isAggressive) {
            return null;
        }
        int iCountEnemyUnitsInRange = countEnemyUnitsInRange(this.aiController.airFactoryUnitBuildStrategy);
        UnitType unitType = null;
        float f = -1.0f;
        Iterator it = UnitTypeEnum.ae.iterator();
        while (it.hasNext()) {
            UnitType unitType2 = (UnitType) it.next();
            if (unitType2.isBuilding() && canBuild(unitType2)) {
                int iAssignTaskToUnitTypeOnCommand = this.aiController.assignTaskToUnitTypeOnCommand(unitType2, b.include);
                int iCountUnitsOfType = countUnitsOfType(unitType2);
                boolean z = false;
                if (unitType2 instanceof CustomUnitConfig) {
                    z = true;
                    CustomUnitConfig customUnitConfig = (CustomUnitConfig) unitType2;
                    if (customUnitConfig.f57fL.size() != 0) {
                        Iterator it2 = customUnitConfig.f57fL.iterator();
                        while (it2.hasNext()) {
                            UnitType unitType3 = (UnitType) it2.next();
                            iAssignTaskToUnitTypeOnCommand += this.aiController.assignTaskToUnitTypeOnCommand(unitType3, b.include);
                            iCountUnitsOfType += countUnitsOfType(unitType3);
                        }
                    }
                }
                float f2 = -2.0f;
                if (unitType2.isLocked() && !z) {
                    int i = iCountUnitsOfType;
                    if (findClosestResource() != null && Utility.getRandomIntInRange(0, 100) < 90) {
                        if (i == 0) {
                            if (this.aiController.credits < 5000.0d) {
                                f2 = 0.98f;
                            } else {
                                f2 = 0.58f;
                            }
                        }
                        if (i == 1) {
                            f2 = 0.55f;
                        }
                        if (i == 2) {
                            f2 = 0.4f;
                        }
                        if (i >= 3) {
                            f2 = 0.25f / i;
                        }
                        if (iAssignTaskToUnitTypeOnCommand >= 3) {
                            f2 = (float) (f2 * 0.6d);
                        }
                    }
                }
                if (unitType2 == UnitTypeEnum.landFactory && (iAssignTaskToUnitTypeOnCommand < 5 || iCountEnemyUnitsInRange == 0)) {
                    if (iAssignTaskToUnitTypeOnCommand == 0) {
                        f2 = 0.8f;
                    } else if (iCountUnitsOfType < 2) {
                        f2 = 0.46f / (iAssignTaskToUnitTypeOnCommand + (iCountUnitsOfType * 2));
                    }
                }
                if (unitType2 == UnitTypeEnum.seaFactory && this.aiController.isPathfindingOverloaded() && (iAssignTaskToUnitTypeOnCommand < 5 || iCountEnemyUnitsInRange == 0)) {
                    if (iAssignTaskToUnitTypeOnCommand == 0) {
                        f2 = 0.3f;
                    } else if (iCountUnitsOfType < 1) {
                        f2 = 0.1f / (iAssignTaskToUnitTypeOnCommand + (iCountUnitsOfType * 2));
                    }
                }
                if (unitType2 == UnitTypeEnum.airFactory && (iAssignTaskToUnitTypeOnCommand < 5 || iCountEnemyUnitsInRange == 0)) {
                    if (iAssignTaskToUnitTypeOnCommand == 0) {
                        f2 = 0.48f;
                    } else if (iCountUnitsOfType < 2) {
                        f2 = 0.29f / (iAssignTaskToUnitTypeOnCommand + iCountUnitsOfType);
                    }
                }
                if (unitType2 == UnitTypeEnum.turret) {
                    if (iCountUnitsOfType == 0) {
                        f2 = 0.47f;
                    } else if (iCountUnitsOfType < 3) {
                        f2 = 0.35f / iCountUnitsOfType;
                    } else if (iCountUnitsOfType < 4) {
                        f2 = 0.025f / iCountUnitsOfType;
                    }
                }
                if (unitType2 == UnitTypeEnum.laserDefence && iCountUnitsOfType == 0) {
                    f2 = 0.018f;
                }
                if (unitType2 == UnitTypeEnum.repairbay && iCountUnitsOfType == 0) {
                    f2 = 0.02f;
                }
                if (unitType2 == UnitTypeEnum.antiAirTurret) {
                    if (iCountUnitsOfType == 0) {
                        f2 = 0.42f;
                    } else if (this.aiController.isInsaneDifficulty()) {
                        if (iCountUnitsOfType < 4) {
                            f2 = 0.3f / iCountUnitsOfType;
                        }
                    } else if (iCountUnitsOfType < 3) {
                        f2 = 0.3f / iCountUnitsOfType;
                    } else if (iCountUnitsOfType < 4) {
                        f2 = 0.02f / iCountUnitsOfType;
                    }
                }
                if (unitType2 == UnitTypeEnum.fabricator && this.aiController.credits > 2000.0d && iCountUnitsOfType < 5) {
                    if (iAssignTaskToUnitTypeOnCommand == 0) {
                        f2 = 0.11f;
                    } else {
                        f2 = 0.07f / ((0.2f * iAssignTaskToUnitTypeOnCommand) + iCountUnitsOfType);
                    }
                }
                if (unitType2 == UnitTypeEnum.AntiNukeLaucher && ((!gameEngine.isInGameOrLobby() || !gameEngine.networkEngine.roomSettings.i) && this.aiController.credits > 2200.0d && iAssignTaskToUnitTypeOnCommand < 4)) {
                    if (iAssignTaskToUnitTypeOnCommand == 0) {
                        f2 = 0.06f;
                    } else if (iCountUnitsOfType < 1) {
                        f2 = 0.05f / (iAssignTaskToUnitTypeOnCommand + (iCountUnitsOfType * 2));
                    }
                }
                if (z) {
                    CustomUnitConfig customUnitConfig2 = (CustomUnitConfig) unitType2;
                    if (!customUnitConfig2.f42fw && ((iAssignTaskToUnitTypeOnCommand < customUnitConfig2.f43fx || customUnitConfig2.f43fx == -1) && (iCountUnitsOfType < customUnitConfig2.f44fy || customUnitConfig2.f44fy == -1))) {
                        f2 = customUnitConfig2.f45fz;
                        if (iCountUnitsOfType < customUnitConfig2.f46fA) {
                            f2 = customUnitConfig2.f47fB;
                        }
                        if (iCountUnitsOfType == 0) {
                            f2 += customUnitConfig2.f48fC;
                        }
                        if (iAssignTaskToUnitTypeOnCommand == 0) {
                            f2 += customUnitConfig2.f49fD;
                        }
                        if (unitType2.isLocked() && findClosestResource() == null) {
                            f2 = -2.0f;
                        }
                    }
                }
                if (this.aiController.isHardOrAboveDifficulty() && unitType2 == UnitTypeEnum.experimentalLandFactory && this.aiController.credits > 15000.0d) {
                    if (iAssignTaskToUnitTypeOnCommand == 0) {
                        f2 = 0.04f;
                    }
                    if (this.aiController.credits > 55000.0d && iAssignTaskToUnitTypeOnCommand == 1) {
                        f2 = 0.03f;
                    }
                }
                if (f2 >= 0.0f && (f2 > f || Utility.randomFloatInRange(0.0f, 1.0f) < 0.01d)) {
                    f = f2;
                    unitType = unitType2;
                }
            }
        }
        this.lastFoundBuildingPriority = f;
        return unitType;
    }

    /* renamed from: a */
    public int countEnemyUnitsInRange(UnitBuildStrategy unitBuildStrategy) {
        int iCountUnitsOfType = 0;
        Iterator it = unitBuildStrategy.c.iterator();
        while (it.hasNext()) {
            iCountUnitsOfType += countUnitsOfType(((e) it.next()).a);
        }
        return iCountUnitsOfType;
    }

    /* renamed from: c */
    public int countUnitsOfType(UnitType unitType) {
        int i = 0;
        UnitList unitList = this.unitsInZone;
        BaseUnit[] baseUnitArrA = unitList.a();
        int size = unitList.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit.team == this.aiController && baseUnit.unitType == unitType && countUnitsForStrategy(baseUnit)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: d */
    public int countIdleCombatUnits() {
        int i = 0;
        UnitList unitList = this.unitsInZone;
        BaseUnit[] baseUnitArrA = unitList.a();
        int size = unitList.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit.team == this.aiController && (baseUnit instanceof UnitEntity)) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (a(unitEntity, false) && !unitEntity.isActive && unitEntity.aB == null && this.aiController.isCombatCustomUnit(unitEntity) && this.aiController.isEligibleUnitForRandomSelection(unitEntity)) {
                    i++;
                }
            }
        }
        return i;
    }

    /* renamed from: e */
    public int getNumberOfCombatUnits() {
        return this.numberOfCombatUnits;
    }

    /* renamed from: f */
    public boolean hasEnemyUnits() {
        return countEnemyUnits() != 0;
    }

    /* renamed from: g */
    public BaseUnit getClosestEnemyUnit() {
        float f = this.radius + 120.0f;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.posX + f > this.posX && baseUnit.posX - f < this.posX && baseUnit.posY + f > this.posY && baseUnit.posY - f < this.posY && baseUnit.team != this.aiController && isUnitInRange(baseUnit, 120.0f) && baseUnit.team.c(this.aiController) && this.aiController.isUnitAllowedForSelection(baseUnit)) {
                return baseUnit;
            }
        }
        return null;
    }

    /* renamed from: h */
    public int countEnemyUnits() {
        return countEnemyUnitsInRange(60.0f);
    }

    /* renamed from: a */
    public int countEnemyUnitsInRange(float f) {
        int i = 0;
        float f2 = this.radius + f;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit.posX + f2 > this.posX && baseUnit.posX - f2 < this.posX && baseUnit.posY + f2 > this.posY && baseUnit.posY - f2 < this.posY && baseUnit.team != this.aiController && isUnitInRange(baseUnit, f) && baseUnit.team.c(this.aiController) && baseUnit.canAttack() && this.aiController.isUnitAllowedForSelection(baseUnit)) {
                i++;
            }
        }
        return i;
    }

    public void i() {
        GameEngine gameEngine = GameEngine.getInstance();
        BaseUnit closestEnemyUnit = getClosestEnemyUnit();
        if (closestEnemyUnit != null) {
            Command commandA = gameEngine.commandController.a(this.aiController);
            BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
            int size = BaseUnit.bE.size();
            for (int i = 0; i < size; i++) {
                BaseUnit baseUnit = baseUnitArrA[i];
                if (baseUnit instanceof UnitEntity) {
                    UnitEntity unitEntity = (UnitEntity) baseUnit;
                    if (baseUnit.team == this.aiController && this.aiController.canUnitEngageTarget(baseUnit, closestEnemyUnit) && this.aiController.isEligibleUnitForRandomSelection(unitEntity) && unitEntity.aq()) {
                        if (!baseUnit.isActive) {
                            if (AIController.isPathPossibleForUnit(baseUnit, this.posX, this.posY, 800.0f)) {
                                commandA.setTargetUnit(unitEntity);
                            }
                        } else if (AIController.isPathPossibleForUnit(baseUnit, this.posX, this.posY, 540.0f)) {
                            commandA.setTargetUnit(unitEntity);
                        }
                    }
                }
            }
            commandA.setAttackMode(closestEnemyUnit);
        }
    }

    /* renamed from: a */
    public boolean countUnitsForStrategy(BaseUnit baseUnit) {
        return a(baseUnit, false);
    }

    public boolean a(BaseUnit baseUnit, boolean z) {
        if ((baseUnit instanceof UnitEntity) && ((UnitEntity) baseUnit).aC == this) {
            if (!z || isUnitInside(baseUnit)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean a(UnitEntity unitEntity, boolean z) {
        if (unitEntity.aC == this) {
            if (!z || isUnitInside(unitEntity)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int j() {
        int i = 0;
        Iterator it = k().iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (this.aiController != baseUnit.team && baseUnit.team.c(this.aiController) && (baseUnit instanceof UnitEntity) && isUnitInside(baseUnit)) {
                i++;
            }
        }
        return i;
    }

    public f k() {
        return GameEngine.getInstance().unitSpatialIndex.b(this.posX, this.posY, this.radius);
    }

    private UnitEntity x() {
        return a((UnitType) null, (PointF) null, true);
    }

    private UnitEntity y() {
        return hasEnemyUnits(null);
    }

    /* renamed from: f */
    private UnitEntity hasEnemyUnits(UnitType unitType) {
        return a(unitType, (PointF) null, false);
    }

    private UnitEntity a(UnitType unitType, PointF pointF, boolean z) {
        if (this.numberOfCombatUnits == 0) {
            return null;
        }
        this.lastTimeBuilt = 0;
        float f = Float.MAX_VALUE;
        UnitEntity unitEntity = null;
        GameEngine gameEngine = GameEngine.getInstance();
        if (unitType != null && ((gameEngine.isGamePaused && !unitType.C()) || unitType.isGlobalUnit())) {
            return null;
        }
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == this.aiController && countUnitsForStrategy(baseUnit) && baseUnit.unitTransportTarget == null && baseUnit.canUnitAttack() && (baseUnit instanceof UnitEntity) && this.aiController.isEligibleUnitForRandomSelection(baseUnit)) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnit;
                if (f.a(unitEntity2) && (!z || unitEntity2.isBuildingTransportFull())) {
                    this.lastTimeBuilt++;
                    if (unitType == null || unitEntity2.b(unitType, true)) {
                        boolean z2 = false;
                        float fDistanceSq = -1.0f;
                        if (pointF != null) {
                            fDistanceSq = Utility.distanceSq(pointF.a, pointF.b, baseUnit.posX, baseUnit.posY);
                        }
                        if (unitEntity == null) {
                            z2 = true;
                        } else {
                            if (pointF != null && fDistanceSq < f) {
                                z2 = true;
                            }
                            if (Utility.randomFloatInRange(0.0f, 1.0f) < 0.2d) {
                                z2 = true;
                            }
                        }
                        if (z2) {
                            unitEntity = (UnitEntity) baseUnit;
                            if (pointF != null) {
                                f = fDistanceSq;
                            }
                        }
                    }
                }
            }
        }
        return unitEntity;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.corrodinggames.rts.game.units.UnitEntity a(com.corrodinggames.rts.game.units.BaseUnit r6, android.graphics.PointF r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.ai.BaseZone.a(com.corrodinggames.rts.game.units.am, android.graphics.PointF, boolean):com.corrodinggames.rts.game.units.y");
    }

    /* renamed from: g */
    private boolean getClosestEnemyUnit(UnitType unitType) {
        PointF pointFE;
        UnitEntity unitEntityA;
        this.lastBuiltUnitType = unitType;
        this.lastBuiltCustomUnit = null;
        this.lastBuiltCustomUnit2 = null;
        GameEngine gameEngine = GameEngine.getInstance();
        if (unitType.isLocked()) {
            pointFE = findClosestResource();
        } else {
            pointFE = findBuildLocation(unitType);
        }
        if (pointFE == null || (unitEntityA = a(unitType, pointFE, false)) == null) {
            return false;
        }
        if (unitType == UnitTypeEnum.seaFactory) {
            int iC = y.c(pointFE.a, pointFE.b, UnitMovementType.WATER);
            this.aiController.getClass();
            if (iC < 3000) {
                return false;
            }
        }
        int queueSize = 1;
        AbstractUnitAction abstractUnitActionA = unitEntityA.a(unitType, true);
        if (abstractUnitActionA != null) {
            queueSize = abstractUnitActionA.getQueueSize();
        } else {
            GameEngine.getScaledValue("buildBuilding: could not find getBuildUnitAction for builder this shouldn't happen:" + unitType.getUnitTypeDescriptionShort());
        }
        if (!abstractUnitActionA.canUpgrade(unitEntityA) || !abstractUnitActionA.drawTooltip((BaseUnit) unitEntityA, false)) {
            if (!this.aiController.isPathPossibleBetweenPoints(abstractUnitActionA.getDisplayText(), unitEntityA)) {
                this.lastBuiltCustomUnit = abstractUnitActionA.getDisplayText();
                this.lastBuiltCustomUnit2 = this.lastBuiltCustomUnit.i(unitEntityA);
                return true;
            }
            return true;
        }
        if (abstractUnitActionA.getDescription()) {
            Command commandA = gameEngine.commandController.a(this.aiController);
            commandA.setTargetUnit(unitEntityA);
            commandA.a(abstractUnitActionA.getActionId(), pointFE, (BaseUnit) null);
            return true;
        }
        Command commandA2 = gameEngine.commandController.a(this.aiController);
        commandA2.setTargetUnit(unitEntityA);
        commandA2.setBuildTarget(pointFE.a, pointFE.b, unitType, queueSize);
        return true;
    }

    private boolean z() {
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == this.aiController && countUnitsForStrategy(baseUnit) && baseUnit.isAlive() && !baseUnit.isStealth() && (baseUnit instanceof UnitEntity) && ((UnitEntity) baseUnit).ai()) {
                return true;
            }
        }
        return false;
    }

    public boolean a(AnimationSet animationSet) {
        AnimationSet unitCombatAnimation;
        BaseUnit[] baseUnitArrA = this.unitsInZone.a();
        int size = this.unitsInZone.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == this.aiController && baseUnit.isAlive() && (unitCombatAnimation = baseUnit.getUnitCombatAnimation()) != null && AnimationTag.a(animationSet, unitCombatAnimation)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private UnitEntity a(UnitType unitType, boolean z, boolean z2) {
        BaseUnit[] baseUnitArrA = this.unitsInZone.a();
        int size = this.unitsInZone.size();
        for (int i = 0; i < size; i++) {
            FireUnit fireUnit = baseUnitArrA[i];
            if (fireUnit.team == this.aiController && fireUnit.isAlive() && this.aiController.isEligibleUnitForRandomSelection(fireUnit) && (fireUnit instanceof FactoryQueueInterface) && (fireUnit instanceof UnitEntity)) {
                UnitEntity unitEntity = (UnitEntity) fireUnit;
                FactoryQueueInterface factoryQueueInterface = (FactoryQueueInterface) fireUnit;
                AbstractUnitAction unitAction = fireUnit.getUnitAction(unitType);
                if (unitAction != null && ((factoryQueueInterface.dy() || !z) && !unitAction.getEnergyCost(fireUnit) && unitAction.canUpgrade(unitEntity) && unitAction.drawTooltip((BaseUnit) unitEntity, false) && ((!(fireUnit instanceof CommandCenter) || unitType.hasTransport() || u() <= 2 || this.isUnderAttack || !z) && (!z2 || unitEntity.aD)))) {
                    return unitEntity;
                }
            }
        }
        return null;
    }

    private boolean a(UnitBuildStrategy unitBuildStrategy, boolean z) {
        Iterator it = unitBuildStrategy.a().iterator();
        while (it.hasNext()) {
            if (a(((e) it.next()).a, z)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(UnitType unitType, boolean z) {
        return a(unitType, z, 1);
    }

    private boolean a(UnitType unitType, boolean z, int i) {
        if (i < 1) {
            GameEngine.setKeyState("AI", "buildUnit: quantity cannot be < 1");
            return false;
        }
        UnitEntity unitEntityA = a(unitType, true, z);
        if (unitEntityA == null) {
        }
        if (unitEntityA == null) {
            return false;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        AbstractUnitAction abstractUnitActionE = unitEntityA.getUnitAction(unitType);
        if (abstractUnitActionE == null) {
            GameEngine.setKeyState("AI", "buildUnit: action is null!");
            return false;
        }
        if (!abstractUnitActionE.canUpgrade(unitEntityA)) {
            GameEngine.setKeyState("AI", "buildUnit: isAvailable==false");
            return false;
        }
        if (!abstractUnitActionE.drawTooltip((BaseUnit) unitEntityA, false)) {
            GameEngine.setKeyState("AI", "buildUnit: isActive==false");
            return false;
        }
        if (abstractUnitActionE.isNotAvailable(unitEntityA)) {
            return false;
        }
        if (abstractUnitActionE.isQueuable() && gameEngine.isGamePaused) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            Command commandA = gameEngine.commandController.a(this.aiController);
            commandA.setTargetUnit(unitEntityA);
            commandA.setActionId(abstractUnitActionE.getQueueId());
        }
        return true;
    }

    BaseZone l() {
        BaseZone baseZone;
        float f = -1.0f;
        BaseZone baseZone2 = null;
        Iterator it = this.aiController.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if ((aIStrategyNode instanceof BaseZone) && (baseZone = (BaseZone) aIStrategyNode) != this && baseZone.getNumberOfCombatUnits() > 1) {
                float fA = baseZone.getDistanceSqToZone(this);
                if (baseZone2 == null || fA < f) {
                    f = fA;
                    baseZone2 = baseZone;
                }
            }
        }
        return baseZone2;
    }

    public void m() {
        UnitEntity unitEntityX;
        GameEngine gameEngine = GameEngine.getInstance();
        BaseZone baseZoneL = l();
        if (baseZoneL != null && baseZoneL.getNumberOfCombatUnits() > 1 && (unitEntityX = baseZoneL.x()) != null) {
            PointF pointFW = getRandomPointInside();
            if (y.a(unitEntityX, pointFW.a, pointFW.b)) {
                boolean zIsPathPossibleForUnit = this.aiController.isPathPossibleForUnit(unitEntityX, pointFW.a, pointFW.b);
                if (zIsPathPossibleForUnit || this.aiController.activeTransporterGroupCount != 0) {
                    Command commandA = gameEngine.commandController.a(this.aiController);
                    commandA.setTargetUnit(unitEntityX);
                    commandA.setTargetPosition(pointFW.a, pointFW.b);
                    this.lastAttackedTimer++;
                    this.updateTimer = Utility.getRandomIntInRange(1800, 2500);
                    if (this.lastAttackedTimer >= 2) {
                        this.updateTimer += 11000.0f;
                    }
                    baseZoneL.numberOfCombatUnits--;
                    if (!zIsPathPossibleForUnit) {
                        boolean z = true;
                        if (unitEntityX.aB != null) {
                            if (!unitEntityX.aB.a()) {
                                unitEntityX.aB.b(unitEntityX);
                            } else {
                                z = false;
                                if (!unitEntityX.aB.G.contains(unitEntityX)) {
                                    unitEntityX.aB.G.add(unitEntityX);
                                }
                            }
                        }
                        if (z) {
                            RallyGroup rallyGroup = new RallyGroup(this.aiController);
                            rallyGroup.c(unitEntityX);
                            rallyGroup.posX = pointFW.a;
                            rallyGroup.posY = pointFW.b;
                        }
                        this.updateTimer = Utility.getRandomIntInRange(12000, 14000);
                    }
                }
            }
        }
    }

    /* renamed from: A, reason: collision with other method in class */
    private BaseUnit m112A() {
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == this.aiController && a(baseUnit, true) && baseUnit.isBuildingLocked() && (baseUnit.currentHealth < baseUnit.maxHealth - 1.0f || baseUnit.deceleration < 1.0f)) {
                return baseUnit;
            }
        }
        return null;
    }

    public void n() {
        GameEngine.getInstance();
        if (this.buildingsInZone.size() == 0 || this.isUnderAttack) {
            return;
        }
        for (int i = 0; i < 8; i++) {
            UnitType unitTypeC = this.aiController.extractorUnitBuildStrategy.c();
            if (unitTypeC != null && hasBuilderFor(unitTypeC) && countIdleCombatUnits(unitTypeC)) {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean countIdleCombatUnits(com.corrodinggames.rts.game.units.UnitType r5) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.ai.BaseZone.countIdleCombatUnits(com.corrodinggames.rts.game.units.as):boolean");
    }

    public void o() {
        BaseUnit baseUnitR;
        if (this.buildingsInZone.size() != 0 && (baseUnitR = r()) != null) {
            this.tempPoint2.a(baseUnitR.posX, baseUnitR.posY);
            UnitEntity unitEntityA = a(baseUnitR, this.tempPoint2, true);
            if (unitEntityA != null) {
                a(unitEntityA, baseUnitR);
            }
        }
    }

    public void q() {
        UnitEntity unitEntity;
        UnitCommand unitCommandAr;
        BaseUnit targetUnit;
        if (this.buildingsInZone.size() != 0 && this.lastBuiltCustomUnit2 != null) {
            BaseUnit[] baseUnitArrA = this.unitsInZone.a();
            int size = this.unitsInZone.size();
            for (int i = 0; i < size; i++) {
                BaseUnit baseUnit = baseUnitArrA[i];
                if (baseUnit.team == this.aiController && countUnitsForStrategy(baseUnit) && baseUnit.unitTransportTarget == null && baseUnit.r().isUnselectable() && (baseUnit instanceof UnitEntity) && this.aiController.isEligibleUnitForRandomSelection(baseUnit) && Utility.randomFloatInRange(0.0f, 1.0f) <= 0.3d && (unitCommandAr = (unitEntity = (UnitEntity) baseUnit).ar()) != null && unitCommandAr.getCommandType() == UnitCommandType.reclaim && (targetUnit = unitCommandAr.getTargetUnit()) != null && targetUnit.getUnitHealthPercent() > 0.0f && !this.lastBuiltCustomUnit2.c(targetUnit.getUnitDescription())) {
                    a(unitEntity, r());
                    return;
                }
            }
        }
    }

    public BaseUnit r() {
        BaseUnit baseUnit = null;
        for (int i = 0; i < 20; i++) {
            baseUnit = this.buildingsInZone.get(Utility.getRandomIntInRange(0, this.buildingsInZone.size() - 1));
            if (baseUnit == null || this.lastBuiltCustomUnit2 == null || this.lastBuiltCustomUnit2.c(baseUnit.getUnitDescription())) {
                break;
            }
        }
        return baseUnit;
    }

    public void a(UnitEntity unitEntity, BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (unitEntity.canRepairUnit(baseUnit, true)) {
            Command commandA = gameEngine.commandController.a(this.aiController);
            commandA.setTargetUnit(unitEntity);
            commandA.setReclaimTarget(baseUnit);
        }
    }

    public void s() {
        GameEngine gameEngine = GameEngine.getInstance();
        BaseUnit baseUnitM112A = m112A();
        if (baseUnitM112A != null) {
            this.tempPoint2.a(baseUnitM112A.posX, baseUnitM112A.posY);
            UnitEntity unitEntityA = a((UnitType) null, this.tempPoint2, true);
            if (unitEntityA != null && unitEntityA.isBuildingBlocked(baseUnitM112A) && baseUnitM112A.e(unitEntityA) < 2) {
                Command commandA = gameEngine.commandController.a(this.aiController);
                commandA.setTargetUnit(unitEntityA);
                commandA.setRepairTarget(baseUnitM112A);
            }
        }
    }

    public void b(float f) {
        countUnitsOfType(f);
        int i = this.numberOfFactories;
        int i2 = this.numberOfExtractors;
        updateUnitsInZone();
        this.hasResources = z();
        if (this.hasResources) {
            this.hasLandAccess = true;
        }
        if (i >= 1) {
            s();
        }
        if (this.isPrimary && this.numberOfExtractors > 0) {
            n();
            q();
            o();
        }
        if (i < 2 && this.landUnitsScore == 0.0f) {
            this.landUnitsScore = 300.0f;
            int iShouldWriteForUnitType = this.aiController.shouldWriteForUnitType(this.aiController.fabricatorUnitBuildStrategy, b.include);
            if (!this.isUnderAttack || iShouldWriteForUnitType <= 2) {
                boolean z = Utility.getRandomIntInRange(0, 100) < 5;
                if (!z && a(this.aiController.fabricatorUnitBuildStrategy, true)) {
                    this.isInitialized = false;
                    this.landUnitsScore = 900.0f;
                } else {
                    if (!z) {
                        this.isInitialized = true;
                    }
                    if (!this.isUnderAttack && this.lastTimeReclaimed == 0.0f && i < 1 && this.updateTimer == 0.0f) {
                        m();
                    }
                }
            }
        }
        int iJ = j();
        if (i == 0 && i2 == 0) {
            this.waterUnitsScore += f;
            if (iJ > 2) {
                this.waterUnitsScore += 2.0f * f;
            }
            if (iJ > 5) {
                this.waterUnitsScore += 4.0f * f;
            }
        } else {
            this.waterUnitsScore = Utility.trim(this.waterUnitsScore, f);
        }
        if (this.waterUnitsScore > 11000.0f) {
            destroy();
        }
        if (this.stage == BaseZoneStage.Pre && ((i != 0 && i2 != 0) || (i2 > 5 && iJ == 0))) {
            this.extractorScore += f;
            if (this.extractorScore > 2000.0f) {
                this.stage = BaseZoneStage.Active;
            }
        }
        t();
    }

    public void t() {
        if (this.stage == null) {
            GameEngine.setTeamChat("fixOverlaps: this.state==null");
            GameEngine.setTeamChat("id:" + this.strategyId);
            GameEngine.setTeamChat("x:" + this.posX);
            GameEngine.setTeamChat("y:" + this.posY);
            GameEngine.setTeamChat("radius:" + this.radius);
            if (this.aiController != null) {
                GameEngine.setTeamChat("team:" + this.aiController.teamId);
                return;
            }
            return;
        }
        Iterator it = this.aiController.strategyNodes.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if ((aIStrategyNode instanceof BaseZone) && aIStrategyNode != this) {
                BaseZone baseZone = (BaseZone) aIStrategyNode;
                if (Utility.distanceSq(this.posX, this.posY, baseZone.posX, baseZone.posY) < 400.0f) {
                    if (baseZone.stage == null) {
                        GameEngine.setTeamChat("fixOverlaps: targetBase.state==null");
                    } else if (baseZone.stage.a() < this.stage.a()) {
                        baseZone.destroy();
                    } else {
                        destroy();
                    }
                }
            }
        }
    }

    public int u() {
        return this.numberOfExtractors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public void countUnitsOfType(float f) {
        this.numberOfExtractors = 0;
        this.numberOfFactories = 0;
        this.numberOfIdleCombatUnits = 0;
        this.numberOfCombatUnits = 0;
        this.isPrimary = false;
        this.buildingsInZone.clear();
        if (1 != 0) {
            Iterator it = k().iterator();
            while (it.hasNext()) {
                BaseUnit baseUnit = (BaseUnit) it.next();
                if (baseUnit.getUnitHealthPercent() > 0.0f && isUnitInside(baseUnit)) {
                    this.isPrimary = true;
                    this.buildingsInZone.add(baseUnit);
                }
            }
        }
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            FireUnit fireUnit = baseUnitArrA[i];
            if (fireUnit.team == this.aiController && (fireUnit instanceof UnitEntity)) {
                UnitEntity unitEntity = (UnitEntity) fireUnit;
                if (a(unitEntity, false) && fireUnit.isAlive() && this.aiController.isEligibleUnitForRandomSelection(fireUnit) && !fireUnit.isStealth()) {
                    UnitType unitTypeR = fireUnit.r();
                    if (unitTypeR.isBuilding()) {
                        this.numberOfExtractors++;
                    }
                    if (unitTypeR.hasTransport()) {
                        this.numberOfFactories++;
                        if (f.a(unitEntity)) {
                            this.numberOfCombatUnits++;
                        }
                    }
                    if (unitTypeR.isUnselectable()) {
                        this.numberOfIdleCombatUnits++;
                    }
                    if (fireUnit instanceof FactoryQueueInterface) {
                        this.numberOfFactories += ((FactoryQueueInterface) fireUnit).h(UnitTypeEnum.builder);
                    }
                }
            }
        }
    }

    public void d(float f) {
        UnitType bestBuildingToBuild;
        this.isUnderAttack = hasEnemyUnits();
        this.isContested = this.isUnderAttack;
        if (this.isUnderAttack) {
            this.lastTimeReclaimed += f;
            this.lastTimeScouted = 100.0f;
        } else {
            this.lastTimeReclaimed = 0.0f;
        }
        if (this.lastTimeReclaimed > 6000.0f) {
            this.isUnderAttack = false;
        }
        this.lastTimeAttackedByEnemy = Utility.trim(this.lastTimeAttackedByEnemy, f);
        this.defensiveScore = Utility.trim(this.defensiveScore, f);
        this.updateTimer = Utility.trim(this.updateTimer, f);
        this.landUnitsScore = Utility.trim(this.landUnitsScore, f);
        this.airUnitsScore = Utility.trim(this.airUnitsScore, f);
        if (this.isUnderAttack && this.airUnitsScore == 0.0f) {
            this.airUnitsScore = 100 + (this.strategyId % 15);
            if (!this.aiController.isAggressive) {
                i();
            }
        }
        if (this.defensiveScore <= 0.0f) {
            this.defensiveScore = 270 + (this.strategyId % 15);
            if (this.aiController.isInsaneDifficulty()) {
                this.defensiveScore = SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3 + (this.strategyId % 15);
            }
            if (this.lastFoundBuildingPriority < 0.2d) {
                this.defensiveScore += 180.0f;
            }
            if (this.lastFoundBuildingPriority < 0.08d) {
                this.defensiveScore += 180.0f;
            }
            if ((y() != null) && (bestBuildingToBuild = getBestBuildingToBuild()) != null && ((this.lastFoundBuildingPriority > 0.8d || this.aiController.getTeamColorName(1300.0d)) && ((this.lastFoundBuildingPriority > 0.4d || this.aiController.getTeamColorName(1700.0d)) && ((this.lastFoundBuildingPriority > 0.2d || this.aiController.getTeamColorName(2100.0d)) && ((this.lastFoundBuildingPriority > 0.1d || this.aiController.getTeamColorName(2800.0d)) && ((this.lastFoundBuildingPriority > 0.05d || this.aiController.getTeamColorName(3100.0d)) && (this.lastFoundBuildingPriority > 0.01d || this.aiController.getTeamColorName(4800.0d)))))))) {
                this.numberOfLandUnits++;
                if (!getClosestEnemyUnit(bestBuildingToBuild)) {
                    this.defensiveScore -= 120.0f;
                    this.numberOfAirUnits++;
                }
            }
        }
        float fU = u() / 3.0f;
        if (fU < 1.0f) {
            fU = 1.0f;
        }
        if (this.isUnderAttack) {
            this.reclaimScore = (float) (this.reclaimScore + (f * 0.015d));
        }
        if (this.lastFoundBuildingPriority < 0.6d) {
            if (this.aiController.unitCount < 2) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 7.0E-4d * fU));
            } else if (this.aiController.getTeamColorName(1200.0d)) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 1.0E-4d * fU));
            }
            if (this.aiController.getTeamColorName(1600.0d)) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 0.001d));
            }
            if (this.aiController.getTeamColorName(2200.0d)) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 0.001d));
            }
            if (this.aiController.getTeamColorName(2600.0d)) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 0.001d));
            }
            if (this.aiController.getTeamColorName(8000.0d)) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 0.005d));
            }
            if (this.aiController.getTeamColorName(9000.0d)) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 0.01d));
            }
            if (this.aiController.getTeamColorName(10100.0d)) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 0.01d));
            }
            if (this.aiController.getTeamColorName(30000.0d)) {
                this.reclaimScore = (float) (this.reclaimScore + (f * 0.05d));
            }
        }
        if (this.aiController.getTeamColorName(5000.0d)) {
            this.reclaimScore = (float) (this.reclaimScore + (f * 0.001d));
        }
        if (!this.aiController.getTeamColorName(800.0d) && !this.isUnderAttack && this.reclaimScore > 1.2f) {
            this.reclaimScore = 1.2f;
        }
        if (this.reclaimScore > 3.5f) {
            this.reclaimScore = 3.5f;
        }
        for (int i = 0; i < 12; i++) {
            v();
            if (this.reclaimScore < 3.0f) {
                return;
            }
        }
    }

    public void a(ArrayList arrayList, UnitBuildStrategy unitBuildStrategy, UnitMovementType unitMovementType, int i) {
        this.rallyPoints.clear();
        for (int i2 = 0; i2 < i; i2++) {
            UnitType unitTypeA = unitBuildStrategy.a(unitMovementType);
            if (unitTypeA != null && !this.rallyPoints.contains(unitTypeA)) {
                this.rallyPoints.add(unitTypeA);
            }
        }
        arrayList.addAll(this.rallyPoints);
    }

    public void v() {
        UnitMovementType unitMovementType;
        BaseUnit closestEnemyUnit;
        int iCountIdleCombatUnits = countIdleCombatUnits();
        int i = 12;
        int i2 = 50;
        if (this.aiController.isInsaneDifficulty()) {
            i2 = 65;
            i = 16;
        }
        boolean zA = this.aiController.getTeamColorName(25000.0d);
        ArrayList arrayList = new ArrayList();
        boolean zIsAttackBlockedByConditions = this.aiController.isAttackBlockedByConditions();
        boolean zShouldLaunchAttack = this.aiController.shouldLaunchAttack();
        float f = 0.4f;
        float f2 = 0.3f;
        if (!this.aiController.isReadyForAttack) {
            f = 0.1f;
            f2 = 0.5f;
        }
        if (!this.aiController.hasSufficientUnitsForAttack) {
            f = 0.2f;
            f2 = 0.1f;
        }
        float fRandomFloatInRange = Utility.randomFloatInRange(0.0f, 1.0f);
        if (fRandomFloatInRange < f) {
            unitMovementType = UnitMovementType.LAND;
        } else if (fRandomFloatInRange < f + f2) {
            unitMovementType = UnitMovementType.HOVER;
        } else {
            unitMovementType = UnitMovementType.AIR;
        }
        if ((this.aiController.getTeamColorName(1300.0d) && this.reclaimScore >= 1.0f) || (this.aiController.getTeamColorName(300.0d) && this.reclaimScore >= 3.0f)) {
            if (this.aiController.isPathfindingOverloaded() && this.aiController.buildingCount < i && Utility.getRandomInt(100) < 35) {
                a(arrayList, this.aiController.seaUnitBuildStrategy, null, 2);
                if (zA) {
                }
            }
            if (iCountIdleCombatUnits < 3 && this.aiController.unitProductionTimer < i2) {
                if (unitMovementType == UnitMovementType.LAND) {
                    a(arrayList, this.aiController.builderUnitBuildStrategy, null, 4);
                    if (zA) {
                    }
                } else if (unitMovementType == UnitMovementType.HOVER) {
                    a(arrayList, this.aiController.landUnitBuildStrategy, null, 4);
                    if (zA) {
                    }
                } else {
                    a(arrayList, this.aiController.airUnitBuildStrategy, null, 4);
                    if (zA) {
                    }
                }
            }
            if (this.reclaimScore >= 1.0f && zIsAttackBlockedByConditions && this.lastTimeAttackedByEnemy == 0.0f) {
                int iShouldWriteForUnitType = this.aiController.shouldWriteForUnitType(this.aiController.baseDefenseUnitBuildStrategy, b.include);
                int iShouldWriteForUnitType2 = iShouldWriteForUnitType + this.aiController.shouldWriteForUnitType(this.aiController.scoutUnitBuildStrategy, b.include);
                int iCountUnitsInGroups = this.aiController.countUnitsInGroups();
                if ((this.aiController.getTeamColorName(1700.0d) || iCountUnitsInGroups > 10 || (this.aiController.attackCooldownTimer == 0 && iCountUnitsInGroups >= 1 && iShouldWriteForUnitType == 0)) && (iShouldWriteForUnitType2 < 3 || (iCountUnitsInGroups > 20 && iShouldWriteForUnitType2 < 5))) {
                    if (zShouldLaunchAttack && iShouldWriteForUnitType2 < 2) {
                        a(arrayList, this.aiController.antiNukeUnitBuildStrategy, null, 2);
                    } else {
                        a(arrayList, this.aiController.antiNukeUnitBuildStrategy, UnitMovementType.AIR, 2);
                    }
                }
            }
        }
        if (arrayList.size() == 0) {
            this.numberOfWaterUnits++;
        }
        while (arrayList.size() != 0) {
            UnitType unitType = (UnitType) arrayList.remove(arrayList.size() - 1);
            BaseUnit baseUnitFindAttackDamageSource = BaseUnit.findAttackDamageSource(unitType);
            boolean z = true;
            if (this.isUnderAttack && Utility.getRandomInt(100) < 10 && (closestEnemyUnit = getClosestEnemyUnit()) != null && !this.aiController.canUnitEngageTarget(baseUnitFindAttackDamageSource, closestEnemyUnit)) {
                this.numberOfWaterUnits++;
                z = false;
            }
            if (z) {
                if (a(unitType, false)) {
                    this.numberOfWaterUnits++;
                    this.aiController.buildPreferenceCache.a(unitType);
                    this.reclaimScore -= 1.0f;
                    if (this.aiController.isNonCombatCustomUnit(baseUnitFindAttackDamageSource)) {
                        this.lastTimeAttackedByEnemy = 1000.0f;
                        this.aiController.attackCooldownTimer++;
                        return;
                    }
                    return;
                }
                this.numberOfBuildings++;
            }
        }
    }

    public void a(UnitEntity unitEntity, b bVar, boolean z) {
        this.lastBuiltFactoryType = unitEntity.r();
        if (z) {
            this.lastBuiltFactoryCustomUnit = null;
            this.lastBuiltCustomUnit2 = null;
        } else {
            this.lastBuiltFactoryCustomUnit = bVar;
            this.lastBuiltCustomUnit2 = bVar.i(unitEntity);
        }
    }
}
