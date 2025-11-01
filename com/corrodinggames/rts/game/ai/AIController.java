package com.corrodinggames.rts.game.ai;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.ai.a.AIBehavior;
import com.corrodinggames.rts.game.ai.a.AIBehaviorType;
import com.corrodinggames.rts.game.units.AttackMode;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.DamageZone;
import com.corrodinggames.rts.game.units.FireUnit;
import com.corrodinggames.rts.game.units.PathfindingUtils;
import com.corrodinggames.rts.game.units.UnitBehaviorType;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitCommandType;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.game.units.b.AmphibiousJet;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.d.b;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.AirFactory;
import com.corrodinggames.rts.game.units.d.CommandCenter;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;
import com.corrodinggames.rts.game.units.d.LandFactory;
import com.corrodinggames.rts.game.units.d.SeaFactory;
import com.corrodinggames.rts.game.units.h.AttackSubmarine;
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
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: com.corrodinggames.rts.game.a.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/a.class */
public final class AIController extends PlayerTeam {

    /* renamed from: as */
    public static boolean unitCountsUpdated;

    /* renamed from: at */
    final int PATHFINDING_OVERLOAD_THRESHOLD = 3000;

    /* renamed from: au */
    int mapWidth;

    /* renamed from: av */
    int mapHeight;

    /* renamed from: aw */
    int mapSeed;

    /* renamed from: ax */
    int baseCount;

    /* renamed from: ay */
    int advancedBaseCount;

    /* renamed from: az */
    int attackGroupCount;

    /* renamed from: aA */
    int landAttackGroupCount;

    /* renamed from: aB */
    int airAttackGroupCount;

    /* renamed from: aC */
    int builderGroupCount;

    /* renamed from: aD */
    int waterBuilderGroupCount;

    /* renamed from: aE */
    int totalBuilderUnits;

    /* renamed from: aF */
    int transporterGroupCount;

    /* renamed from: aG */
    int activeTransporterGroupCount;

    /* renamed from: aH */
    int constructingBaseCount;

    /* renamed from: aI */
    public int nextStrategyId;

    /* renamed from: aJ */
    int aiFlags;

    /* renamed from: aK */
    boolean aiEnabled;

    /* renamed from: aL */
    float attackTimerEasy;

    /* renamed from: aM */
    float attackTimerNormal;

    /* renamed from: aN */
    float attackTimerHard;

    /* renamed from: aO */
    float attackTimerInsane;

    /* renamed from: aP */
    float resourceMultiplierEasy;

    /* renamed from: aQ */
    float resourceMultiplierNormal;

    /* renamed from: aR */
    float resourceMultiplierHard;

    /* renamed from: aS */
    float resourceMultiplierInsane;

    /* renamed from: aT */
    float globalTimer;

    /* renamed from: aU */
    float attackTimersUpdateCounter;

    /* renamed from: aV */
    int pathfindingUpdateTimer;

    /* renamed from: aW */
    float attackRangeMultiplier;

    /* renamed from: aX */
    public boolean canBuild;

    /* renamed from: aY */
    public boolean isAggressive;

    /* renamed from: aZ */
    public boolean enableScouting;

    /* renamed from: ba */
    int unitProductionTimer;

    /* renamed from: bb */
    int unitCount;

    /* renamed from: bc */
    int buildingCount;

    /* renamed from: bd */
    boolean enableNaval;

    /* renamed from: be */
    boolean enableAirForce;

    /* renamed from: bf */
    boolean enableExperimentalUnits;

    /* renamed from: bg */
    DamageZone avoidDamageZone;

    /* renamed from: bh */
    boolean isReadyForAttack;

    /* renamed from: bi */
    boolean hasSufficientUnitsForAttack;

    /* renamed from: bj */
    boolean isWaitingForBetterAttackTiming;

    /* renamed from: bk */
    boolean isAttackAllowed;

    /* renamed from: bl */
    int attackCooldownTimer;

    /* renamed from: bm */
    ConcurrentLinkedQueue strategyNodes;

    /* renamed from: bn */
    ArrayList activeStrategies;

    /* renamed from: bo */
    PointF debugPoint;

    /* renamed from: bp */
    Paint debugPaint;

    /* renamed from: bq */
    ArrayList debugMessages;

    /* renamed from: br */
    UnitBuildStrategy builderUnitBuildStrategy;

    /* renamed from: bs */
    UnitBuildStrategy landUnitBuildStrategy;

    /* renamed from: bt */
    UnitBuildStrategy airUnitBuildStrategy;

    /* renamed from: bu */
    UnitBuildStrategy seaUnitBuildStrategy;

    /* renamed from: bv */
    UnitBuildStrategy experimentalUnitBuildStrategy;

    /* renamed from: bw */
    UnitBuildStrategy antiNukeUnitBuildStrategy;

    /* renamed from: bx */
    UnitBuildStrategy baseDefenseUnitBuildStrategy;

    /* renamed from: by */
    UnitBuildStrategy scoutUnitBuildStrategy;

    /* renamed from: bz */
    UnitBuildStrategy fabricatorUnitBuildStrategy;

    /* renamed from: bA */
    UnitBuildStrategy extractorUnitBuildStrategy;

    /* renamed from: bB */
    UnitBuildStrategy landFactoryUnitBuildStrategy;

    /* renamed from: bC */
    UnitBuildStrategy airFactoryUnitBuildStrategy;

    /* renamed from: bD */
    UnitBuildStrategy seaFactoryUnitBuildStrategy;

    /* renamed from: bE */
    public BuildPreferenceCache buildPreferenceCache;

    /* renamed from: bF */
    int difficultyLevel;

    /* renamed from: bG */
    public float aiUnitManagementTimer;

    /* renamed from: bH */
    ArrayList unitsToProcess;

    /* renamed from: bK */
    private static ArrayList tempUnitList = new ArrayList();
    public static final UnitList bI = new UnitList();

    /* renamed from: bJ */
    public final m aiBehaviors;

    /* renamed from: ac */
    public boolean isInsaneDifficulty() {
        return getAIDifficulty() == 3 || getAIDifficulty() > 300;
    }

    /* renamed from: ad */
    public boolean isHardOrAboveDifficulty() {
        return getAIDifficulty() >= 2;
    }

    /* renamed from: ae */
    public boolean isAggressiveFlagEnabled() {
        return (1 & this.aiFlags) == 1;
    }

    /* renamed from: af */
    public boolean isAggressiveMode() {
        return isAggressiveFlagEnabled();
    }

    /* renamed from: ag */
    public int getAIDifficulty() {
        return this.difficultyLevel;
    }

    /* renamed from: ah */
    public boolean isPathfindingOverloaded() {
        if (GameEngine.getInstance().pathfindingEngine.A.i > 3000) {
            return true;
        }
        return false;
    }

    /* renamed from: ai */
    public boolean isAttackBlockedByConditions() {
        if (isPathfindingOverloaded() || !this.isReadyForAttack || !this.hasSufficientUnitsForAttack || !this.isWaitingForBetterAttackTiming || !this.isAttackAllowed) {
            return true;
        }
        return false;
    }

    /* renamed from: aj */
    public boolean shouldLaunchAttack() {
        if (this.isAttackAllowed && isAttackBlockedByConditions() && this.hasSufficientUnitsForAttack) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean canUnitReachNode(float f, float f2, AIStrategyNode aIStrategyNode, UnitMovementType unitMovementType) {
        if (isPathPossibleBetweenPoints(f, f2, aIStrategyNode.posX, aIStrategyNode.posY, unitMovementType)) {
            return true;
        }
        float f3 = -180.0f;
        while (true) {
            float f4 = f3;
            if (f4 < 180.0f) {
                if (!isPathPossibleBetweenPoints(f, f2, aIStrategyNode.posX + (Utility.fastCos(f4) * aIStrategyNode.radius * 0.4f), aIStrategyNode.posY + (Utility.fastSin(f4) * aIStrategyNode.radius * 0.4f), unitMovementType)) {
                    f3 = f4 + 90.0f;
                } else {
                    return true;
                }
            } else {
                return false;
            }
        }
    }

    /* renamed from: a */
    public boolean isPathPossibleBetweenPoints(float f, float f2, float f3, float f4, UnitMovementType unitMovementType) {
        if (unitMovementType == UnitMovementType.AIR || unitMovementType == UnitMovementType.NONE) {
            return true;
        }
        short sB = y.b(f, f2, unitMovementType);
        short sB2 = y.b(f3, f4, unitMovementType);
        if (sB == -3 || sB2 == -3) {
            String strName = "null";
            if (unitMovementType != null) {
                strName = unitMovementType.name();
            }
            setDebugKeyState("pathPossible: no isolatedGroups found! (" + strName + ")");
            GameEngine.printStackTrace();
        }
        if (sB != -1 && sB2 != -1 && sB != -2 && sB2 != -2 && sB == sB2) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean isPathPossibleForUnit(BaseUnit baseUnit, float f, float f2) {
        return isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY, f, f2, baseUnit.getAirUnitMovementType());
    }

    /* renamed from: b */
    public boolean pathCheckOffsets(BaseUnit baseUnit, float f, float f2) {
        UnitMovementType airUnitMovementType = baseUnit.getAirUnitMovementType();
        return isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY, f, f2, airUnitMovementType) || isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY, f + 60.0f, f2, airUnitMovementType) || isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY, f - 60.0f, f2, airUnitMovementType) || isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY, f, f2 + 60.0f, airUnitMovementType) || isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY, f, f2 - 60.0f, airUnitMovementType);
    }

    /* renamed from: a */
    public boolean canUnitReachUnit(BaseUnit baseUnit, BaseUnit baseUnit2) {
        return pathCheckOffsets(baseUnit, baseUnit2.posX, baseUnit2.posY);
    }

    @Override // com.corrodinggames.rts.game.PlayerTeam, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        int i;
        gameOutputStream.writeBoolean(this.aiEnabled);
        gameOutputStream.writeFloat(this.attackTimerEasy);
        gameOutputStream.writeFloat(this.attackTimerNormal);
        gameOutputStream.writeFloat(this.attackTimerHard);
        gameOutputStream.writeFloat(this.attackTimerInsane);
        gameOutputStream.writeFloat(this.globalTimer);
        gameOutputStream.writeInt(this.pathfindingUpdateTimer);
        gameOutputStream.writeFloat(this.attackRangeMultiplier);
        gameOutputStream.writeBoolean(this.canBuild);
        gameOutputStream.writeInt(this.unitProductionTimer);
        gameOutputStream.writeInt(this.strategyNodes.size());
        Iterator it = this.strategyNodes.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                i = 1;
            } else if (aIStrategyNode instanceof UnitGroup) {
                i = 2;
            } else if (aIStrategyNode instanceof TransporterGroup) {
                i = 3;
            } else if (aIStrategyNode instanceof PlainZone) {
                i = 4;
            } else if (aIStrategyNode instanceof RallyGroup) {
                i = 5;
            } else {
                throw new RuntimeException("zone not instance not supported:" + aIStrategyNode.getClass().getName());
            }
            gameOutputStream.writeByte(i);
            gameOutputStream.writeInt(aIStrategyNode.strategyId);
        }
        Iterator it2 = this.strategyNodes.iterator();
        while (it2.hasNext()) {
            AIStrategyNode aIStrategyNode2 = (AIStrategyNode) it2.next();
            gameOutputStream.writeInt(aIStrategyNode2.strategyId);
            aIStrategyNode2.writeToOutputStream(gameOutputStream);
        }
        gameOutputStream.writeByte(9);
        gameOutputStream.writeInt(this.nextStrategyId);
        gameOutputStream.writeBoolean(this.enableNaval);
        gameOutputStream.writeBoolean(this.isReadyForAttack);
        gameOutputStream.writeBoolean(this.hasSufficientUnitsForAttack);
        gameOutputStream.writeBoolean(this.isWaitingForBetterAttackTiming);
        gameOutputStream.writeBoolean(this.isAttackAllowed);
        gameOutputStream.writeFloat(this.attackTimersUpdateCounter);
        gameOutputStream.writeInt(this.attackCooldownTimer);
        gameOutputStream.writeInt(this.mapWidth);
        gameOutputStream.writeInt(this.mapHeight);
        gameOutputStream.writeInt(this.mapSeed);
        gameOutputStream.writeBoolean(this.isAggressive);
        gameOutputStream.writeInt(this.aiFlags);
        gameOutputStream.writeMagicShort();
        gameOutputStream.writeInt(this.aiBehaviors.a);
        for (int i2 = 0; i2 < this.aiBehaviors.a; i2++) {
            AIBehavior aIBehavior = (AIBehavior) this.aiBehaviors.get(i2);
            gameOutputStream.writeEnumOrdinalOrMinusOne(aIBehavior.a());
            aIBehavior.writeToStream(gameOutputStream);
        }
        gameOutputStream.writeMagicShort();
        super.writeToOutputStream(gameOutputStream);
    }

    /* renamed from: l */
    public AIStrategyNode createZoneByTypeId(int i) {
        if (i == 1) {
            return new BaseZone(this, -1.0f, -1.0f);
        }
        if (i == 2) {
            return new UnitGroup(this);
        }
        if (i == 3) {
            return new TransporterGroup(this);
        }
        if (i == 4) {
            return new PlainZone(this);
        }
        if (i == 5) {
            return new RallyGroup(this);
        }
        if (i == 0) {
            GameEngine.getScaledValue("Found zone type 0, loading PlainZone instead");
            return new PlainZone(this);
        }
        throw new RuntimeException("Unknown zone type:" + i);
    }

    @Override // com.corrodinggames.rts.game.PlayerTeam
    /* renamed from: c */
    public void getActiveTeams(GameInputStream gameInputStream) {
        AIStrategyNode aIStrategyNodeFindNodeById;
        this.aiEnabled = gameInputStream.readBoolean();
        this.attackTimerEasy = gameInputStream.readFloat();
        this.attackTimerNormal = gameInputStream.readFloat();
        this.attackTimerHard = gameInputStream.readFloat();
        this.attackTimerInsane = gameInputStream.readFloat();
        this.globalTimer = gameInputStream.readFloat();
        this.pathfindingUpdateTimer = gameInputStream.readInt();
        this.attackRangeMultiplier = gameInputStream.readFloat();
        this.canBuild = gameInputStream.readBoolean();
        this.unitProductionTimer = gameInputStream.readInt();
        int i = gameInputStream.readInt();
        this.strategyNodes.clear();
        boolean z = false;
        if (gameInputStream.getProtocolVersion() >= 20) {
            z = true;
            for (int i2 = 0; i2 < i; i2++) {
                createZoneByTypeId((int) gameInputStream.readByte()).strategyId = gameInputStream.readInt();
            }
        }
        for (int i3 = 0; i3 < i; i3++) {
            if (!z) {
                aIStrategyNodeFindNodeById = createZoneByTypeId((int) gameInputStream.readByte());
            } else {
                aIStrategyNodeFindNodeById = findNodeById(gameInputStream.readInt());
            }
            aIStrategyNodeFindNodeById.readFromInputStream(gameInputStream);
        }
        byte b = gameInputStream.readByte();
        if (b >= 1) {
            this.nextStrategyId = gameInputStream.readInt();
        }
        this.activeStrategies.clear();
        this.activeStrategies.addAll(this.strategyNodes);
        if (b >= 2) {
            this.enableNaval = gameInputStream.readBoolean();
            this.isReadyForAttack = gameInputStream.readBoolean();
            this.hasSufficientUnitsForAttack = gameInputStream.readBoolean();
        }
        if (b >= 3) {
            this.isWaitingForBetterAttackTiming = gameInputStream.readBoolean();
            this.isAttackAllowed = gameInputStream.readBoolean();
        }
        if (b >= 4) {
            this.attackTimersUpdateCounter = gameInputStream.readFloat();
        }
        if (b >= 5) {
            this.attackCooldownTimer = gameInputStream.readInt();
        }
        if (b >= 6) {
            this.mapWidth = gameInputStream.readInt();
            this.mapHeight = gameInputStream.readInt();
            this.mapSeed = gameInputStream.readInt();
        }
        if (b >= 7) {
            this.isAggressive = gameInputStream.readBoolean();
        }
        if (b >= 8) {
            this.aiFlags = gameInputStream.readInt();
        }
        if (b >= 9) {
            gameInputStream.a("ai-c s");
            this.aiBehaviors.clear();
            int i4 = gameInputStream.readInt();
            for (int i5 = 0; i5 < i4; i5++) {
                AIBehavior a = ((AIBehaviorType) gameInputStream.readEnumOrdinalOrNull(AIBehaviorType.class)).getA();
                a.readFromStream(gameInputStream);
                addAIBehavior(a);
            }
            gameInputStream.a("ai-c e");
        }
        super.getActiveTeams(gameInputStream);
        updateUnitCounts();
    }

    /* renamed from: m */
    public AIStrategyNode findNodeById(int i) {
        Iterator it = this.strategyNodes.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode.strategyId == i) {
                return aIStrategyNode;
            }
        }
        return null;
    }

    /* renamed from: a */
    public int filterUnitAndCommand(AIStrategyNode aIStrategyNode) {
        if (aIStrategyNode == null) {
            return -1;
        }
        return aIStrategyNode.strategyId;
    }

    /* renamed from: ak */
    void updateUnitCounts() {
        this.attackGroupCount = 0;
        this.builderGroupCount = 0;
        this.waterBuilderGroupCount = 0;
        this.totalBuilderUnits = 0;
        this.landAttackGroupCount = 0;
        this.airAttackGroupCount = 0;
        this.transporterGroupCount = 0;
        this.activeTransporterGroupCount = 0;
        this.baseCount = 0;
        this.advancedBaseCount = 0;
        this.constructingBaseCount = 0;
        Iterator it = this.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                BaseZone baseZone = (BaseZone) aIStrategyNode;
                this.baseCount++;
                if (baseZone.u() >= 2) {
                    this.advancedBaseCount++;
                }
                if (baseZone.hasResources) {
                    this.constructingBaseCount++;
                }
            }
            if (aIStrategyNode instanceof UnitGroup) {
                UnitGroup unitGroup = (UnitGroup) aIStrategyNode;
                if (!unitGroup.a) {
                    if (unitGroup.h) {
                        this.attackGroupCount++;
                        if (!unitGroup.v && !unitGroup.d()) {
                            if (!unitGroup.B) {
                                this.landAttackGroupCount++;
                            } else {
                                this.airAttackGroupCount++;
                            }
                        }
                    } else {
                        this.builderGroupCount++;
                        if (unitGroup.d()) {
                            this.waterBuilderGroupCount++;
                        }
                        this.totalBuilderUnits += unitGroup.l();
                    }
                }
            }
            if (aIStrategyNode instanceof TransporterGroup) {
                this.transporterGroupCount++;
                if (((AIUnitGroupBase) aIStrategyNode).l() > 0) {
                    this.activeTransporterGroupCount++;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean shouldIssueActionForUnitType(UnitType unitType) {
        BaseUnit baseUnitFindAttackDamageSource = BaseUnit.findAttackDamageSource(unitType);
        if (!baseUnitFindAttackDamageSource.isBuildingLocked() && (baseUnitFindAttackDamageSource instanceof UnitEntity) && !isNonCombatCustomUnit(baseUnitFindAttackDamageSource) && !baseUnitFindAttackDamageSource.canUnitAttack() && ((UnitEntity) baseUnitFindAttackDamageSource).canAttack()) {
            if (unitType instanceof CustomUnitConfig) {
                CustomUnitConfig customUnitConfig = (CustomUnitConfig) unitType;
                if (customUnitConfig.f42fw || !customUnitConfig.f38fs) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public AIController(int i) {
        this(i, true);
    }

    public AIController(int i, boolean z) {
        super(i, z);
        this.PATHFINDING_OVERLOAD_THRESHOLD = 3000;
        this.aiFlags = 0;
        this.resourceMultiplierHard = 0.0f;
        this.resourceMultiplierInsane = 0.0f;
        this.enableNaval = true;
        this.enableAirForce = true;
        this.enableExperimentalUnits = false;
        this.strategyNodes = new ConcurrentLinkedQueue();
        this.activeStrategies = new ArrayList();
        this.debugPoint = new PointF();
        this.debugMessages = new ArrayList();
        this.builderUnitBuildStrategy = new UnitBuildStrategy("attackingUnitsLand") { // from class: com.corrodinggames.rts.game.a.a.1
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                return AIController.this.shouldIssueActionForUnitType(unitType) && a(unitType, UnitMovementType.LAND);
            }
        };
        this.landUnitBuildStrategy = new UnitBuildStrategy("attackingUnitsHover") { // from class: com.corrodinggames.rts.game.a.a.6
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                return AIController.this.shouldIssueActionForUnitType(unitType) && a(unitType, UnitMovementType.HOVER);
            }
        };
        this.airUnitBuildStrategy = new UnitBuildStrategy("attackingUnitsAir") { // from class: com.corrodinggames.rts.game.a.a.7
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                return AIController.this.shouldIssueActionForUnitType(unitType) && a(unitType, UnitMovementType.AIR);
            }
        };
        this.seaUnitBuildStrategy = new UnitBuildStrategy("attackingUnitsWater") { // from class: com.corrodinggames.rts.game.a.a.8
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                return AIController.this.shouldIssueActionForUnitType(unitType) && a(unitType, UnitMovementType.WATER);
            }
        };
        this.experimentalUnitBuildStrategy = new UnitBuildStrategy("buildingUnits") { // from class: com.corrodinggames.rts.game.a.a.9
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                if (BaseUnit.findAttackDamageSource(unitType).isBuildingLocked()) {
                    if ((unitType instanceof CustomUnitConfig) && ((CustomUnitConfig) unitType).f42fw) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
        };
        this.antiNukeUnitBuildStrategy = new UnitBuildStrategy("transportUnits") { // from class: com.corrodinggames.rts.game.a.a.10
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                if (AIController.this.isNonCombatCustomUnit(BaseUnit.findAttackDamageSource(unitType))) {
                    if ((unitType instanceof CustomUnitConfig) && ((CustomUnitConfig) unitType).f42fw) {
                        return false;
                    }
                    if (unitType.getUnitMovementType() == UnitMovementType.AIR || unitType.getUnitMovementType() == UnitMovementType.HOVER || unitType.getUnitMovementType() == UnitMovementType.OVER_CLIFF_WATER) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.baseDefenseUnitBuildStrategy = new UnitBuildStrategy("transportUnitsFlying") { // from class: com.corrodinggames.rts.game.a.a.11
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                if (AIController.this.antiNukeUnitBuildStrategy.a(unitType) && unitType.getUnitMovementType() == UnitMovementType.AIR) {
                    return true;
                }
                return false;
            }
        };
        this.scoutUnitBuildStrategy = new UnitBuildStrategy("transportUnitsNonFlying") { // from class: com.corrodinggames.rts.game.a.a.12
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                if (AIController.this.antiNukeUnitBuildStrategy.a(unitType) && unitType.getUnitMovementType() != UnitMovementType.AIR) {
                    return true;
                }
                return false;
            }
        };
        this.fabricatorUnitBuildStrategy = new UnitBuildStrategy("builderUnits") { // from class: com.corrodinggames.rts.game.a.a.13
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                if (unitType.hasTransport()) {
                    if ((!(unitType instanceof CustomUnitConfig) || !((CustomUnitConfig) unitType).f42fw) && unitType.getUnitMovementType() != UnitMovementType.WATER) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.extractorUnitBuildStrategy = new UnitBuildStrategy("harvesterUnits") { // from class: com.corrodinggames.rts.game.a.a.2
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                BaseUnit.findAttackDamageSource(unitType);
                if (unitType.isUnselectable()) {
                    if ((!(unitType instanceof CustomUnitConfig) || !((CustomUnitConfig) unitType).f42fw) && unitType.getUnitMovementType() != UnitMovementType.WATER) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.landFactoryUnitBuildStrategy = new UnitBuildStrategy("extractorUnits") { // from class: com.corrodinggames.rts.game.a.a.3
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                if (BaseUnit.findAttackDamageSource(unitType).isBuildingLocked() && unitType.isLocked()) {
                    if ((unitType instanceof CustomUnitConfig) && ((CustomUnitConfig) unitType).f42fw) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
        };
        this.airFactoryUnitBuildStrategy = new UnitBuildStrategy("buildingFactories") { // from class: com.corrodinggames.rts.game.a.a.4
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                UnitType unitTypeI;
                BaseUnit baseUnitFindAttackDamageSource = BaseUnit.findAttackDamageSource(unitType);
                if (baseUnitFindAttackDamageSource.isBuildingLocked()) {
                    if ((unitType instanceof CustomUnitConfig) && ((CustomUnitConfig) unitType).f42fw) {
                        return false;
                    }
                    boolean z2 = false;
                    Iterator it = baseUnitFindAttackDamageSource.getAvailableActions().iterator();
                    while (it.hasNext()) {
                        AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
                        if (abstractUnitAction != null && (abstractUnitAction instanceof PopupQueueAction)) {
                            PopupQueueAction popupQueueAction = (PopupQueueAction) abstractUnitAction;
                            if (!popupQueueAction.getDisplayType() && (unitTypeI = popupQueueAction.getUnitType()) != null && !unitTypeI.isBuilding()) {
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.seaFactoryUnitBuildStrategy = new UnitBuildStrategy("buildingFactoriesForBuilders") { // from class: com.corrodinggames.rts.game.a.a.5
            @Override // com.corrodinggames.rts.game.ai.UnitBuildStrategy
            public boolean a(UnitType unitType) {
                UnitType unitTypeI;
                BaseUnit baseUnitFindAttackDamageSource = BaseUnit.findAttackDamageSource(unitType);
                if (baseUnitFindAttackDamageSource.isBuildingLocked()) {
                    if ((unitType instanceof CustomUnitConfig) && ((CustomUnitConfig) unitType).f42fw) {
                        return false;
                    }
                    boolean z2 = false;
                    Iterator it = baseUnitFindAttackDamageSource.getAvailableActions().iterator();
                    while (it.hasNext()) {
                        AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
                        if (abstractUnitAction != null && (abstractUnitAction instanceof PopupQueueAction)) {
                            PopupQueueAction popupQueueAction = (PopupQueueAction) abstractUnitAction;
                            if (!popupQueueAction.getDisplayType() && (unitTypeI = popupQueueAction.getUnitType()) != null && !unitTypeI.isBuilding() && unitTypeI.hasTransport()) {
                                z2 = true;
                            }
                        }
                    }
                    if (z2) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
        this.buildPreferenceCache = new BuildPreferenceCache();
        this.aiUnitManagementTimer = 0.0f;
        this.unitsToProcess = new ArrayList();
        this.aiBehaviors = new m();
        initializeController();
    }

    /* renamed from: av */
    private void initializeController() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.attackTimerEasy = 100 + (this.teamId * 9);
        this.attackTimerHard = SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_15 + (this.teamId * 19);
        this.resourceMultiplierEasy = 50 + (this.teamId * 2);
        this.attackRangeMultiplier = 4200 + (this.teamId * 5);
        this.globalTimer = 3500 + (this.teamId * 5);
        this.attackTimersUpdateCounter = 7500 + (this.teamId * 5);
        this.debugPaint = new Paint();
        this.debugPaint.b(Color.a(0, 255, 0));
        this.debugPaint.a(Paint.Style.STROKE);
        this.debugPaint.a(true);
        gameEngine.getScaledValue(this.debugPaint, 14.0f);
        initializeBuildStrategies();
    }

    /* renamed from: al */
    public void initializeBuildStrategies() {
        Iterator it = this.debugMessages.iterator();
        while (it.hasNext()) {
            ((UnitBuildStrategy) it.next()).b();
        }
    }

    /* renamed from: d */
    public void setDebugKeyState(String str) {
        GameEngine.setKeyState("ai_debug(" + this.teamId + ")", str);
    }

    /* renamed from: am */
    public PointF getRandomTilePosition() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.tileMap.setCursorTileIndexFromTileIndex(Utility.getRandomIntInRange(0, gameEngine.tileMap.tileCountX), Utility.getRandomIntInRange(0, gameEngine.tileMap.tileCountY));
        this.debugPoint.a(gameEngine.tileMap.cursorTileX, gameEngine.tileMap.cursorTileY);
        return this.debugPoint;
    }

    /* renamed from: an */
    public PointF getRandomUnitTilePosition() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.tileMap.unitObjects.size() == 0) {
            return null;
        }
        Point point = (Point) gameEngine.tileMap.unitObjects.get(Utility.getRandomInt(gameEngine.tileMap.unitObjects.size()));
        gameEngine.tileMap.setCursorTileIndexFromTileIndex(point.worldX, point.worldY);
        this.debugPoint.a(gameEngine.tileMap.cursorTileX, gameEngine.tileMap.cursorTileY);
        return this.debugPoint;
    }

    /* renamed from: a */
    public PointF getNearestTileToPosition(float f, float f2) {
        GameEngine gameEngine = GameEngine.getInstance();
        float f3 = -1.0f;
        PointF pointF = new PointF();
        for (int i = 0; i < gameEngine.tileMap.unitObjects.size(); i++) {
            Point point = (Point) gameEngine.tileMap.unitObjects.get(i);
            gameEngine.tileMap.setCursorTileIndexFromTileIndex(point.worldX, point.worldY);
            this.debugPoint.a(gameEngine.tileMap.cursorTileX, gameEngine.tileMap.cursorTileY);
            PointF pointF2 = this.debugPoint;
            float fDistanceSq = Utility.distanceSq(pointF2.a, pointF2.b, f, f2);
            if (fDistanceSq < f3 || f3 == -1.0f) {
                f3 = fDistanceSq;
                pointF.a(pointF2);
            }
        }
        if (f3 == -1.0f) {
            return null;
        }
        return pointF;
    }

    /* renamed from: e */
    BaseZone findZoneForUnit(BaseUnit baseUnit) {
        Iterator it = this.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                BaseZone baseZone = (BaseZone) aIStrategyNode;
                if (baseZone.isUnitInside(baseUnit)) {
                    return baseZone;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    BaseZone findZoneContainingPoint(float f, float f2) {
        Iterator it = this.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                BaseZone baseZone = (BaseZone) aIStrategyNode;
                if (baseZone.isPointInside(f, f2)) {
                    return baseZone;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    BaseZone findNearestZoneForUnit(BaseUnit baseUnit) {
        return findNearestZone(baseUnit.posX, baseUnit.posY);
    }

    /* renamed from: c */
    BaseZone findNearestZone(float f, float f2) {
        float f3 = -1.0f;
        BaseZone baseZone = null;
        Iterator it = this.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                BaseZone baseZone2 = (BaseZone) aIStrategyNode;
                float fD = baseZone2.getDistanceSqToPoint(f, f2);
                if (baseZone == null || fD < f3) {
                    f3 = fD;
                    baseZone = baseZone2;
                }
            }
        }
        return baseZone;
    }

    /* renamed from: a */
    BaseZone checkUnitVariableCondition(UnitMovementType unitMovementType, float f, float f2, boolean z) {
        float f3 = -1.0f;
        BaseZone baseZone = null;
        Iterator it = this.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                BaseZone baseZone2 = (BaseZone) aIStrategyNode;
                float fD = baseZone2.getDistanceSqToPoint(f, f2);
                if (canUnitReachNode(f, f2, baseZone2, unitMovementType) && (!z || !baseZone2.isContested)) {
                    if (baseZone == null || fD < f3) {
                        f3 = fD;
                        baseZone = baseZone2;
                    }
                }
            }
        }
        return baseZone;
    }

    /* renamed from: a */
    public static boolean isPathPossibleForUnit(BaseUnit baseUnit, float f, float f2, float f3) {
        if (Utility.distanceSq(baseUnit.posX, baseUnit.posY, f, f2) < f3 * f3) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private boolean assignTaskToUnitType(PointF pointF) {
        if (canExecuteCustomUnitAction(this, pointF.a, pointF.b, 290.0f) != null) {
            return false;
        }
        BaseZone baseZoneFindNearestZone = findNearestZone(pointF.a, pointF.b);
        if (baseZoneFindNearestZone != null && baseZoneFindNearestZone.getDistanceSqToPoint(pointF.a, pointF.b) < 490000.0f) {
            return false;
        }
        PointF nearestTileToPosition = getNearestTileToPosition(pointF.a, pointF.b);
        if ((nearestTileToPosition != null && Utility.distanceSq(pointF.a, pointF.b, nearestTileToPosition.a, nearestTileToPosition.b) < 160000.0f) || y.d(pointF.a, pointF.b) || y.d(pointF.a + 60.0f, pointF.b) || y.d(pointF.a, pointF.b + 60.0f) || y.d(pointF.a - 60.0f, pointF.b) || y.d(pointF.a, pointF.b + 60.0f)) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    private boolean isSafePointForOutpost(PointF pointF) {
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit.team != this && (baseUnit instanceof CommandCenter)) {
                if (baseUnit.team.c(this) && isPathPossibleForUnit(baseUnit, pointF.a, pointF.b, 300.0f)) {
                    return false;
                }
                if (baseUnit.team.d(this) && isPathPossibleForUnit(baseUnit, pointF.a, pointF.b, 320.0f)) {
                    return false;
                }
            }
        }
        if (pathCheckOffsets(this, pointF.a, pointF.b, 360.0f) >= 4 || canExecuteCustomUnitActionWithBoolean((PlayerTeam) this, pointF.a, pointF.b, 360.0f, true) >= 2) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public int shouldWriteForUnitType(UnitBuildStrategy unitBuildStrategy, b bVar) {
        int iAssignTaskToUnitTypeOnCommand = 0;
        Iterator it = unitBuildStrategy.c.iterator();
        while (it.hasNext()) {
            iAssignTaskToUnitTypeOnCommand += assignTaskToUnitTypeOnCommand(((e) it.next()).a, bVar);
        }
        return iAssignTaskToUnitTypeOnCommand;
    }

    /* renamed from: a */
    public int assignTaskToUnitTypeOnCommand(UnitType unitType, b bVar) {
        return applyAIBuilder(unitType, true, bVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public int applyAIBuilder(UnitType unitType, boolean z, b bVar) {
        boolean zIsBuilding = unitType.isBuilding();
        Integer numA = this.buildPreferenceCache.a(zIsBuilding, unitType, z);
        if (numA != null) {
            return numA.intValue();
        }
        int iH = 0;
        if (zIsBuilding) {
            z = false;
        }
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            FireUnit fireUnit = baseUnitArrA[i];
            if (fireUnit.team == this && (bVar == b.include || !fireUnit.isActive)) {
                if (fireUnit.unitType == unitType) {
                    iH++;
                }
                if (z && (fireUnit instanceof FactoryQueueInterface)) {
                    iH += ((FactoryQueueInterface) fireUnit).h(unitType);
                }
            }
        }
        this.buildPreferenceCache.a(zIsBuilding, unitType, z, Integer.valueOf(iH));
        return iH;
    }

    /* renamed from: ao */
    public int countUnitsInGroups() {
        int size = 0;
        Iterator it = this.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof UnitGroup) {
                size += ((UnitGroup) aIStrategyNode).G.size();
            }
        }
        return size;
    }

    /* renamed from: g */
    public boolean isNonCombatCustomUnit(BaseUnit baseUnit) {
        if (baseUnit instanceof UnitEntity) {
            UnitEntity unitEntity = (UnitEntity) baseUnit;
            if (unitEntity.getUnitAIPathfindCost()) {
                UnitType unitTypeR = unitEntity.r();
                if ((unitTypeR instanceof CustomUnitConfig) && !((CustomUnitConfig) unitTypeR).f39ft) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: h */
    public boolean isCombatCustomUnit(BaseUnit baseUnit) {
        if (baseUnit instanceof UnitEntity) {
            UnitEntity unitEntity = (UnitEntity) baseUnit;
            if (!unitEntity.isBuildingLocked() && unitEntity.canAttack() && !isNonCombatCustomUnit(unitEntity) && !unitEntity.canUnitAttack()) {
                UnitType unitTypeR = unitEntity.r();
                if ((unitTypeR instanceof CustomUnitConfig) && !((CustomUnitConfig) unitTypeR).f38fs) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: b */
    public boolean canUnitEngageTarget(BaseUnit baseUnit, BaseUnit baseUnit2) {
        if (this.isTeamObserver) {
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.aq() && PathfindingUtils.a(unitEntity, baseUnit2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (isCombatCustomUnit(baseUnit) && (baseUnit instanceof UnitEntity) && PathfindingUtils.a((UnitEntity) baseUnit, baseUnit2)) {
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public void renderDebugOverlay(float f) {
        if (!unitCountsUpdated || !GameEngine.getInstance().isNetworkGameActive || this.enableScouting || this.canBuild) {
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == this && gameEngine.cameraFollowTarget.b((int) (baseUnit.posX - 200.0f), (int) (baseUnit.posY - 200.0f), (int) (baseUnit.posX + 200.0f), (int) (baseUnit.posY + 200.0f))) {
                if (baseUnit instanceof UnitEntity) {
                }
                String str = VariableScope.nullOrMissingString;
                float f2 = (baseUnit.posY - gameEngine.worldWidth) - 60.0f;
                this.debugPaint.b(Color.a(0, 255, 0));
                if (baseUnit instanceof CommandCenter) {
                    f2 -= 80.0f;
                    str = ((((((str + "Base ( Team:" + this.teamId + " )") + "\nuseTransportsOnThisMap: " + isAttackBlockedByConditions()) + "\nuseHoverTransportsOnThisMap: " + shouldLaunchAttack()) + "\nattackingCount: " + this.unitProductionTimer) + "\ndefendingCount: " + this.unitCount) + "\nnumOfUnitsNeedingTransport: " + countUnitsInGroups()) + "\ntransport: " + this.activeTransporterGroupCount;
                    if (isAggressiveFlagEnabled()) {
                        str = str + "\nTurtling: true";
                    }
                    this.debugPaint.b(Color.a(255, 255, 255));
                }
                if (str.length() != 0) {
                    for (String str2 : str.split("\n")) {
                        float f3 = baseUnit.posX - gameEngine.mapHeight;
                        float f4 = f2;
                        float fM = (-this.debugPaint.l()) + this.debugPaint.m();
                        gameEngine.graphicsEngine2.k();
                        if (gameEngine.cameraDragStartY > 1.0f) {
                            gameEngine.restoreZoomTransform();
                            f3 *= gameEngine.cameraDragStartY;
                            f4 *= gameEngine.cameraDragStartY;
                            fM /= gameEngine.cameraDragStartY;
                        }
                        gameEngine.graphicsEngine2.a(str2, f3, f4, this.debugPaint);
                        gameEngine.graphicsEngine2.l();
                        f2 += fM;
                    }
                }
            }
        }
        Iterator it = this.strategyNodes.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (gameEngine.cameraFollowTarget.b((int) (aIStrategyNode.posX - aIStrategyNode.radius), (int) (aIStrategyNode.posY - aIStrategyNode.radius), (int) (aIStrategyNode.posX + aIStrategyNode.radius), (int) (aIStrategyNode.posY + aIStrategyNode.radius))) {
                this.debugPaint.b(getTeamUnitCount());
                gameEngine.graphicsEngine2.a(aIStrategyNode.posX - gameEngine.mapHeight, aIStrategyNode.posY - gameEngine.worldWidth, aIStrategyNode.radius + 2.0f, this.debugPaint);
                int iA = Color.a(0, 255, 0);
                String str3 = VariableScope.nullOrMissingString + "\n" + aIStrategyNode.getClass().getSimpleName() + " ( Team:" + this.teamId + " )";
                float f5 = aIStrategyNode.posY - gameEngine.worldWidth;
                if (aIStrategyNode instanceof BaseZone) {
                    f5 -= 50.0f;
                    BaseZone baseZone = (BaseZone) aIStrategyNode;
                    String str4 = (((str3 + "\nState: " + baseZone.stage.name() + "(id:" + baseZone.strategyId + ")") + "\nunsafe: " + baseZone.hasEnemyUnits() + " (" + baseZone.isUnderAttack + ")") + "\nunsafeBaseTimer: " + baseZone.lastTimeReclaimed) + "\nallowedUnits: " + baseZone.reclaimScore;
                    if (baseZone.lastBuiltUnitType != null) {
                        str4 = str4 + "\nlastAttemptedBuilding: " + baseZone.lastBuiltUnitType.getUnitTypeDescriptionShort();
                    }
                    if (baseZone.lastBuiltCustomUnit != null) {
                        str4 = str4 + "\nlastAttemptedBuilding-cannotAffordPrice: " + baseZone.lastBuiltCustomUnit.a(false, true, 4, true);
                    }
                    if (baseZone.lastBuiltCustomUnit2 != null) {
                        str4 = str4 + "\nlastAttemptedBuilding-cannotAffordBy: " + baseZone.lastBuiltCustomUnit2.a(false, true, 4, true);
                    }
                    String str5 = ((((str4 + "\nlastAttemptedBuildingCount: " + baseZone.numberOfLandUnits) + "\nlastAttemptedBuildingFailed: " + baseZone.numberOfAirUnits) + "\nlastUnitAttempt: " + baseZone.debugText + " (" + baseZone.numberOfWaterUnits + " - " + baseZone.numberOfBuildings + ")") + "\nbuildBuildingDelay: " + baseZone.defensiveScore) + "\ncredits: " + Utility.md5(this.credits) + " (x" + Utility.min(getSpectatorEnergyFactor()) + ")";
                    if (baseZone.stage == BaseZoneStage.Pre) {
                        str5 = str5 + "\nclaimedBaseTimer: " + baseZone.extractorScore;
                    }
                    if (baseZone.waterUnitsScore > 100.0f) {
                        str5 = str5 + "\nabandonedTimer: " + baseZone.waterUnitsScore;
                    }
                    if (baseZone.updateTimer > 0.0f) {
                        str5 = str5 + "\nrequestedBuildersDelay: " + baseZone.updateTimer + " (" + baseZone.lastAttackedTimer + ")";
                    }
                    str3 = (str5 + "\nBuilders: " + baseZone.numberOfFactories) + "\nIdle Builders: " + baseZone.numberOfCombatUnits;
                }
                if (aIStrategyNode instanceof UnitGroup) {
                    UnitGroup unitGroup = (UnitGroup) aIStrategyNode;
                    if (unitGroup.c) {
                        str3 = str3 + "\nVIP Mode";
                    }
                    String str6 = (((str3 + "\n" + (unitGroup.b() ? "Defensive Type" : "Attack Type")) + "\nUnits: " + unitGroup.F.size() + " / " + unitGroup.A) + "\nStagingForAttack: " + unitGroup.q) + "\nAttackDelay: " + unitGroup.l;
                    if (unitGroup.u != 0.0f) {
                        str6 = str6 + "\nStagingTimer: " + unitGroup.u;
                    }
                    String str7 = str6 + "\nStagingTargetFound: " + unitGroup.r;
                    if (unitGroup.o != 0.0f) {
                        str7 = str7 + "\nattackingFor: " + unitGroup.o;
                    }
                    str3 = str7 + "\ncommonMovement: " + unitGroup.i().name();
                    if (unitGroup.B) {
                        str3 = str3 + " (seaGroup)";
                    }
                    if (unitGroup.G.size() > 0) {
                        str3 = str3 + "\nunitsNeedingTransport:" + unitGroup.G.size();
                    }
                    if (unitGroup.b != null) {
                        str3 = str3 + "\nlast action:" + unitGroup.b;
                    }
                    if (!unitGroup.v && !unitGroup.q) {
                        str3 = str3 + "\nnext move:" + ((int) secondsToMinutes(unitGroup.n)) + "s";
                    }
                }
                if (aIStrategyNode instanceof TransporterGroup) {
                    TransporterGroup transporterGroup = (TransporterGroup) aIStrategyNode;
                    str3 = ((str3 + "\nUnitsWanted: " + transporterGroup.l) + "\nunits: " + transporterGroup.F.size()) + "\nreadyToMoveOut: " + transporterGroup.q;
                    if (transporterGroup.m != null) {
                        str3 = str3 + "\nCurrentlyHelping: " + transporterGroup.m.strategyId;
                    }
                }
                if (aIStrategyNode instanceof RallyGroup) {
                    str3 = str3 + "\nneedsTransportGroup: " + ((RallyGroup) aIStrategyNode).a;
                }
                this.debugPaint.b(getTeamUnitCount());
                for (String str8 : str3.split("\n")) {
                    if (!str8.trim().equals(VariableScope.nullOrMissingString)) {
                        float f6 = aIStrategyNode.posX - gameEngine.mapHeight;
                        float f7 = f5;
                        float fM2 = (-this.debugPaint.l()) + this.debugPaint.m();
                        gameEngine.graphicsEngine2.k();
                        if (gameEngine.cameraDragStartY > 1.0f) {
                            gameEngine.restoreZoomTransform();
                            f6 *= gameEngine.cameraDragStartY;
                            f7 *= gameEngine.cameraDragStartY;
                            fM2 /= gameEngine.cameraDragStartY;
                        }
                        gameEngine.graphicsEngine2.a(str8, f6, f7, this.debugPaint);
                        gameEngine.graphicsEngine2.l();
                        f5 += fM2;
                        this.debugPaint.b(iA);
                    }
                }
            }
        }
    }

    /* renamed from: e */
    public BaseUnit getAnySelectableUnitForTeam(PlayerTeam playerTeam) {
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit.team == playerTeam && ((baseUnit instanceof CommandCenter) || baseUnit.isTargetable)) {
                return baseUnit;
            }
        }
        Iterator it2 = BaseUnit.bE.iterator();
        while (it2.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it2.next();
            if (baseUnit2.team == playerTeam && baseUnit2.isSelectable) {
                return baseUnit2;
            }
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.PlayerTeam
    /* renamed from: a */
    public void update(float f) {
        BaseUnit anySelectableUnitForTeam;
        super.update(f);
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.canBuild || this.enableScouting) {
            return;
        }
        if (!gameEngine.networkEngine.B || (gameEngine.networkEngine.isServer && !gameEngine.replayEngine.j())) {
            if (this.aiUnitManagementTimer > 0.0f) {
                this.aiUnitManagementTimer -= f;
                return;
            }
            this.difficultyLevel = getTeamColorId();
            if (this.enableAirForce && gameEngine.lastTick > 3000) {
                this.enableAirForce = false;
                BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
                int i = 0;
                int size = BaseUnit.bE.size();
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    BaseUnit baseUnit = baseUnitArrA[i];
                    if (!(baseUnit instanceof DamageZone)) {
                        i++;
                    } else {
                        setDebugKeyState("firstRunDelayed: Found damagingBorder");
                        this.avoidDamageZone = (DamageZone) baseUnit;
                        break;
                    }
                }
            }
            if (this.enableNaval) {
                this.enableNaval = false;
                this.isReadyForAttack = true;
                this.hasSufficientUnitsForAttack = true;
                this.isWaitingForBetterAttackTiming = true;
                this.isAttackAllowed = true;
                BaseUnit anySelectableUnitForTeam2 = getAnySelectableUnitForTeam(this);
                if (anySelectableUnitForTeam2 == null) {
                    setDebugKeyState("firstRun: no command center found");
                }
                if (anySelectableUnitForTeam2 != null) {
                    for (int i2 = 0; i2 < PlayerTeam.TEAM_NEUTRAL; i2++) {
                        PlayerTeam playerTeamK = PlayerTeam.k(i2);
                        if (playerTeamK != null && playerTeamK != this && (anySelectableUnitForTeam = getAnySelectableUnitForTeam(playerTeamK)) != null) {
                            if (!isPathPossibleBetweenPoints(anySelectableUnitForTeam2.posX, anySelectableUnitForTeam2.posY, anySelectableUnitForTeam.posX, anySelectableUnitForTeam.posY, UnitMovementType.LAND)) {
                                this.isReadyForAttack = false;
                            }
                            if (!isPathPossibleBetweenPoints(anySelectableUnitForTeam2.posX, anySelectableUnitForTeam2.posY, anySelectableUnitForTeam.posX, anySelectableUnitForTeam.posY, UnitMovementType.HOVER)) {
                                this.hasSufficientUnitsForAttack = false;
                            }
                        }
                    }
                    Iterator it = gameEngine.tileMap.unitObjects.iterator();
                    while (it.hasNext()) {
                        PointF pointFOpenAssetStreamFromSuffixSegments = gameEngine.tileMap.openAssetStreamFromSuffixSegments((Point) it.next());
                        if (!isPathPossibleBetweenPoints(anySelectableUnitForTeam2.posX, anySelectableUnitForTeam2.posY, pointFOpenAssetStreamFromSuffixSegments.a, pointFOpenAssetStreamFromSuffixSegments.b + gameEngine.tileMap.tileWorldSizeY, UnitMovementType.LAND)) {
                            this.isWaitingForBetterAttackTiming = false;
                        }
                        if (!isPathPossibleBetweenPoints(anySelectableUnitForTeam2.posX, anySelectableUnitForTeam2.posY, pointFOpenAssetStreamFromSuffixSegments.a, pointFOpenAssetStreamFromSuffixSegments.b + gameEngine.tileMap.tileWorldSizeY, UnitMovementType.HOVER)) {
                            this.isAttackAllowed = false;
                        }
                    }
                }
            }
            this.resourceMultiplierEasy += f;
            this.resourceMultiplierNormal += f;
            if (this.resourceMultiplierEasy > 25.0f) {
                this.resourceMultiplierEasy -= 25.0f;
                if (this.resourceMultiplierEasy > 25.0f) {
                    this.resourceMultiplierEasy = 25.0f;
                }
                if (this.resourceMultiplierEasy < -1.0f) {
                    this.resourceMultiplierEasy = -1.0f;
                }
                Iterator it2 = this.strategyNodes.iterator();
                while (it2.hasNext()) {
                    AIStrategyNode aIStrategyNode = (AIStrategyNode) it2.next();
                    if (aIStrategyNode instanceof BaseZone) {
                        ((BaseZone) aIStrategyNode).resourceScore += this.resourceMultiplierNormal;
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    BaseZone baseZone = null;
                    Iterator it3 = this.strategyNodes.iterator();
                    while (it3.hasNext()) {
                        AIStrategyNode aIStrategyNode2 = (AIStrategyNode) it3.next();
                        if (aIStrategyNode2 instanceof BaseZone) {
                            BaseZone baseZone2 = (BaseZone) aIStrategyNode2;
                            if (baseZone == null || baseZone.resourceScore < baseZone2.resourceScore) {
                                baseZone = baseZone2;
                            }
                        }
                    }
                    if (baseZone == null || baseZone.resourceScore < 50.0f) {
                        break;
                    }
                    BaseZone baseZone3 = baseZone;
                    baseZone3.b(baseZone3.resourceScore);
                    baseZone3.d(baseZone3.resourceScore);
                    baseZone3.resourceScore = 0.0f;
                }
                this.resourceMultiplierNormal = 0.0f;
            }
            this.attackTimerEasy += f;
            this.attackTimerNormal += f;
            if (this.attackTimerEasy > 80.0f) {
                updateAILogic(this.attackTimerNormal);
                this.attackTimerEasy -= 80.0f;
                if (this.attackTimerEasy > 80.0f) {
                    this.attackTimerEasy = 80.0f;
                }
                if (this.attackTimerEasy < -1.0f) {
                    this.attackTimerEasy = -1.0f;
                }
                this.attackTimerNormal = 0.0f;
            }
            this.attackTimerHard += f;
            this.attackTimerInsane += f;
            if (this.attackTimerHard > 250.0f) {
                updateCoreLogic(this.attackTimerInsane);
                this.attackTimerHard -= 250.0f;
                if (this.attackTimerHard > 250.0f) {
                    this.attackTimerHard = 250.0f;
                }
                if (this.attackTimerHard < -1.0f) {
                    this.attackTimerHard = -1.0f;
                }
                this.attackTimerInsane = 0.0f;
            }
        }
    }

    /* renamed from: j */
    public float secondsToMilliseconds(float f) {
        return (f / 60.0f) * 1000.0f;
    }

    /* renamed from: k */
    public float secondsToMinutes(float f) {
        return f / 60.0f;
    }

    /* renamed from: a */
    public void getNodeId(UnitEntity unitEntity, ActionId actionId) {
        Command commandA = GameEngine.getInstance().commandController.a(this);
        commandA.setTargetUnit(unitEntity);
        commandA.setActionId(actionId);
    }

    /* renamed from: l */
    public void updateSpecialUnits(float f) {
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit.team == this && (baseUnit instanceof UnitEntity) && isEligibleUnitForRandomSelection(baseUnit)) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity instanceof AttackSubmarine) {
                    boolean z = false;
                    BaseUnit baseUnitAb = unitEntity.ab();
                    if (baseUnitAb != null && unitEntity.h(baseUnitAb)) {
                        z = !baseUnitAb.checkTransportSlots();
                    }
                    boolean z2 = !unitEntity.hasBuildingAttackRange();
                    if (z && z != z2) {
                        getNodeId(unitEntity, AttackSubmarine.j.getActionId());
                    }
                    if (!z && z != z2) {
                        getNodeId(unitEntity, AttackSubmarine.k.getActionId());
                    }
                }
                if (unitEntity instanceof AmphibiousJet) {
                    boolean z3 = true;
                    BaseUnit baseUnitAb2 = unitEntity.ab();
                    if (baseUnitAb2 != null && unitEntity.h(baseUnitAb2)) {
                        z3 = !baseUnitAb2.hasBuildingAttackRange();
                    }
                    boolean z4 = !unitEntity.hasBuildingAttackRange();
                    if (z3 && z3 != z4) {
                        getNodeId(unitEntity, AmphibiousJet.y.getActionId());
                    }
                    if (!z3 && z3 != z4) {
                        getNodeId(unitEntity, AmphibiousJet.z.getActionId());
                    }
                }
                if (unitEntity.getUnitBehaviorType() == UnitBehaviorType.bomber && unitEntity.aq() && unitEntity.ab() != null) {
                    Command commandA = GameEngine.getInstance().commandController.a(this);
                    commandA.setTargetUnit(unitEntity);
                    commandA.setAttackMode(unitEntity.ab());
                }
            }
        }
    }

    /* renamed from: c */
    public AttackMode getAttackModeForUnit(UnitEntity unitEntity) {
        if (unitEntity.isUnitVisible()) {
            boolean z = true;
            if (unitEntity.canUnitAttack()) {
                z = false;
            }
            if (isNonCombatCustomUnit(unitEntity)) {
                z = false;
            }
            if (z) {
                if (this.isAggressive) {
                    return AttackMode.aggressive;
                }
                return AttackMode.outOfRange;
            }
        }
        return AttackMode.onlyInRange;
    }

    /* renamed from: ap */
    public ArrayList getReusableList() {
        tempUnitList.clear();
        return tempUnitList;
    }

    /* renamed from: d */
    public void onUnitPreUpdate(UnitEntity unitEntity) {
        Iterator it = this.aiBehaviors.iterator();
        while (it.hasNext()) {
            ((AIBehavior) it.next()).onUnitAdded(this, unitEntity);
        }
    }

    /* renamed from: e */
    public void onUnitPostUpdate(UnitEntity unitEntity) {
        Iterator it = this.aiBehaviors.iterator();
        while (it.hasNext()) {
            ((AIBehavior) it.next()).onUnitRemoved(this, unitEntity);
        }
    }

    /* renamed from: m */
    public void updateCoreLogic(float f) {
        boolean z;
        BaseUnit randomIdleUnit;
        GameEngine gameEngine = GameEngine.getInstance();
        this.buildPreferenceCache.b();
        Iterator it = this.aiBehaviors.iterator();
        while (it.hasNext()) {
            ((AIBehavior) it.next()).b(secondsToMilliseconds(f), this);
        }
        int i = 0;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit.team == this && !baseUnit.isStealth()) {
                i++;
                if (baseUnit instanceof UnitEntity) {
                    UnitEntity unitEntity = (UnitEntity) baseUnit;
                    if (!unitEntity.isVisible) {
                        unitEntity.isVisible = true;
                        onUnitPreUpdate(unitEntity);
                    }
                    if (baseUnit.unitTransportTarget == null) {
                        BaseZone baseZone = unitEntity.aC;
                        unitEntity.aC = findNearestZoneForUnit(unitEntity);
                        if (unitEntity.aC != null && baseZone != unitEntity.aC) {
                            if (unitEntity.isBuildingLocked()) {
                                unitEntity.aD = isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY, unitEntity.aC.posX, unitEntity.aC.posY, UnitMovementType.LAND);
                                if (!unitEntity.aD && unitEntity.r().isLocked()) {
                                    unitEntity.aD = isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY + 15.0f, unitEntity.aC.posX, unitEntity.aC.posY, UnitMovementType.LAND);
                                }
                            } else {
                                unitEntity.aD = isPathPossibleBetweenPoints(baseUnit.posX, baseUnit.posY, unitEntity.aC.posX, unitEntity.aC.posY, UnitMovementType.LAND);
                            }
                        }
                    }
                }
            }
        }
        updateSpecialUnits(f);
        Iterator it2 = BaseUnit.bE.iterator();
        while (it2.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it2.next();
            if (baseUnit2.team == this && (baseUnit2 instanceof UnitEntity)) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnit2;
                AttackMode attackModeForUnit = getAttackModeForUnit(unitEntity2);
                if (unitEntity2.attackMode != attackModeForUnit && isEligibleUnitForRandomSelection(unitEntity2)) {
                    Command commandA = gameEngine.commandController.a(this);
                    commandA.setTargetUnit(unitEntity2);
                    commandA.setTargetMode(attackModeForUnit);
                }
                if (unitEntity2.canUnitAttack() && unitEntity2.getUnitAICombatTarget() && unitEntity2.aB == null && isEligibleUnitForRandomSelection(unitEntity2)) {
                    UnitGroup.a(this, unitEntity2);
                }
            }
        }
        if (i == 0 && !this.isTeamObserver) {
            this.enableScouting = true;
        }
        this.attackTimersUpdateCounter = Utility.trim(this.attackTimersUpdateCounter, f);
        this.globalTimer = Utility.trim(this.globalTimer, f);
        if (isInsaneDifficulty()) {
            this.globalTimer = Utility.trim(this.globalTimer, 4.0f * f);
        }
        if (this.globalTimer == 0.0f) {
            int i3 = 0;
            Iterator it3 = this.activeStrategies.iterator();
            while (it3.hasNext()) {
                AIStrategyNode aIStrategyNode = (AIStrategyNode) it3.next();
                if ((aIStrategyNode instanceof BaseZone) && ((BaseZone) aIStrategyNode).stage == BaseZoneStage.Pre) {
                    i3++;
                }
            }
            boolean z2 = false;
            if (i3 > 2) {
                z2 = true;
            }
            if (z2) {
                this.globalTimer = 300.0f;
            } else {
                PointF randomUnitTilePosition = getRandomUnitTilePosition();
                if (randomUnitTilePosition != null) {
                    randomUnitTilePosition.b += gameEngine.tileMap.tileWorldSizeY;
                    if (findZoneContainingPoint(randomUnitTilePosition.a, randomUnitTilePosition.b) == null && isSafePointForOutpost(randomUnitTilePosition)) {
                        this.globalTimer = 2000.0f;
                        BaseZone baseZone2 = new BaseZone(this, randomUnitTilePosition.a, randomUnitTilePosition.b);
                        baseZone2.radius = 360.0f;
                        baseZone2.stage = BaseZoneStage.Pre;
                        baseZone2.zoneType = BaseZoneType.ResourceOutpost;
                        this.mapSeed++;
                    }
                }
            }
        }
        if (this.attackTimersUpdateCounter == 0.0f) {
            this.attackTimersUpdateCounter = 100.0f;
            int i4 = 0;
            Iterator it4 = this.activeStrategies.iterator();
            while (it4.hasNext()) {
                AIStrategyNode aIStrategyNode2 = (AIStrategyNode) it4.next();
                if ((aIStrategyNode2 instanceof BaseZone) && ((BaseZone) aIStrategyNode2).zoneType == BaseZoneType.ForwardOutpost) {
                    i4++;
                }
            }
            if (i4 < 3 && (randomIdleUnit = getRandomIdleUnit()) != null) {
                PointF pointF = new PointF();
                pointF.a = randomIdleUnit.posX;
                pointF.b = randomIdleUnit.posY;
                if (pointF != null && findZoneContainingPoint(pointF.a, pointF.b) == null && assignTaskToUnitType(pointF)) {
                    this.attackTimersUpdateCounter = 5000.0f;
                    BaseZone baseZone3 = new BaseZone(this, pointF.a, pointF.b);
                    baseZone3.radius = 310.0f;
                    baseZone3.stage = BaseZoneStage.Pre;
                    baseZone3.zoneType = BaseZoneType.ForwardOutpost;
                    this.mapSeed++;
                }
            }
        }
        this.buildingCount = 0;
        this.unitProductionTimer = 0;
        this.unitCount = 0;
        BaseUnit[] baseUnitArrA2 = BaseUnit.bE.a();
        int size2 = BaseUnit.bE.size();
        for (int i5 = 0; i5 < size2; i5++) {
            BaseUnit baseUnit3 = baseUnitArrA2[i5];
            if (baseUnit3.team == this && (baseUnit3 instanceof UnitEntity)) {
                UnitEntity unitEntity3 = (UnitEntity) baseUnit3;
                if (!baseUnit3.isBuildingLocked()) {
                    if (unitEntity3.aB != null && unitEntity3.aB.b()) {
                        this.unitCount++;
                    } else if (isCombatCustomUnit(unitEntity3) && !unitEntity3.isActive) {
                        if (unitEntity3.getAirUnitMovementType() == UnitMovementType.WATER) {
                            this.buildingCount++;
                        } else {
                            this.unitProductionTimer++;
                        }
                    }
                }
            }
        }
        this.resourceMultiplierHard = Utility.trim(this.resourceMultiplierHard, f);
        this.resourceMultiplierInsane += f;
        if (this.resourceMultiplierHard == 0.0f) {
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            Iterator it5 = BaseUnit.bE.iterator();
            while (it5.hasNext()) {
                BaseUnit baseUnit4 = (BaseUnit) it5.next();
                if (baseUnit4.team == this && baseUnit4.isAlive()) {
                    if (((baseUnit4 instanceof LandFactory) || (baseUnit4 instanceof AirFactory) || (baseUnit4 instanceof SeaFactory)) && (baseUnit4 instanceof AirFactory)) {
                        i7++;
                        if (((AirFactory) baseUnit4).getUnitMovementType() > 1) {
                            i6++;
                        }
                    }
                    if (baseUnit4.r().isLocked()) {
                        i8++;
                        if (AbstractUnitAction.isMove(baseUnit4.getUpgradeAction())) {
                            i9++;
                        }
                    }
                }
            }
            if (getTeamColorName(4100.0d) || this.resourceMultiplierInsane > 2400.0f || this.constructingBaseCount == 0) {
                Iterator it6 = BaseUnit.bE.iterator();
                while (it6.hasNext()) {
                    BaseUnit baseUnit5 = (BaseUnit) it6.next();
                    if (baseUnit5.team == this && (baseUnit5 instanceof UnitEntity)) {
                        UnitEntity unitEntity4 = (UnitEntity) baseUnit5;
                        if (unitEntity4.isUnitBuilding()) {
                            ArrayList arrayListN = unitEntity4.getAvailableActions();
                            ArrayList reusableList = getReusableList();
                            Iterator it7 = arrayListN.iterator();
                            while (it7.hasNext()) {
                                AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it7.next();
                                if (abstractUnitAction.isSecondary(unitEntity4)) {
                                    reusableList.add(abstractUnitAction);
                                }
                            }
                            if (reusableList.size() > 0) {
                                issueUnitAction(unitEntity4, (AbstractUnitAction) f.a(reusableList));
                            }
                        }
                    }
                }
                boolean z3 = false;
                if (getTeamColorName(30000.0d)) {
                    z3 = true;
                }
                Iterator it8 = BaseUnit.bE.iterator();
                while (it8.hasNext()) {
                    BaseUnit baseUnit6 = (BaseUnit) it8.next();
                    if (baseUnit6.team == this && (baseUnit6 instanceof UnitEntity)) {
                        UnitEntity unitEntity5 = (UnitEntity) baseUnit6;
                        ActionId actionIdCm = unitEntity5.getUpgradeAction();
                        if (AbstractUnitAction.isMove(actionIdCm)) {
                            float fCn = unitEntity5.getUnitAIPathfindState();
                            if (fCn < 0.0f) {
                                fCn = 6.0f;
                                z = false;
                            } else {
                                z = true;
                            }
                            if (fCn == 0.0f) {
                                continue;
                            } else {
                                int randomInt = Utility.getRandomInt(100);
                                float f2 = 100.0f - fCn;
                                if (z3) {
                                    f2 -= 4.0f;
                                }
                                if (!z) {
                                    if (baseUnit6.r().isLocked() && i9 > 0) {
                                        f2 = 50.0f;
                                    }
                                    if (i7 > 0 && i6 == 0) {
                                        f2 = 99.0f;
                                        if (baseUnit6 instanceof AirFactory) {
                                            f2 = 40.0f;
                                        }
                                    }
                                }
                                if (f2 < 10.0f) {
                                    f2 = 10.0f;
                                }
                                if (((float) randomInt) > f2) {
                                    if (unitEntity5.getUnitAIPathfindTarget()) {
                                    }
                                    if (Utility.getRandomInt(100) > 50) {
                                        unitEntity5.clearAndAddAction(this.unitsToProcess);
                                        if (this.unitsToProcess.size() != 0) {
                                            actionIdCm = (ActionId) this.unitsToProcess.get(new Random().nextInt(this.unitsToProcess.size()));
                                        }
                                    }
                                    boolean z4 = false;
                                    AbstractUnitAction abstractUnitActionA = unitEntity5.validateActionId(actionIdCm);
                                    if (abstractUnitActionA != null) {
                                        if (abstractUnitActionA.getEnergyCost(unitEntity5)) {
                                            z4 = true;
                                        }
                                        if (abstractUnitActionA.e() == ActionType.targetGround) {
                                            z4 = true;
                                        }
                                        if (!abstractUnitActionA.canUpgrade(unitEntity5)) {
                                            z4 = true;
                                        }
                                        if (!abstractUnitActionA.drawTooltip((BaseUnit) unitEntity5, false)) {
                                            z4 = true;
                                        }
                                    } else {
                                        z4 = true;
                                    }
                                    if (!z4) {
                                        getNodeId(unitEntity5, actionIdCm);
                                        processAIVariable(unitEntity5, abstractUnitActionA.getDisplayText(), true);
                                        this.resourceMultiplierHard = 900.0f;
                                        this.resourceMultiplierInsane = 0.0f;
                                        if (!z3) {
                                            break;
                                        }
                                        if (getTeamColorName(40000.0d)) {
                                            if (Utility.getRandomInt(100) > 95) {
                                                break;
                                            }
                                        } else if (Utility.getRandomInt(100) > 80) {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        Iterator it9 = this.strategyNodes.iterator();
        while (it9.hasNext()) {
            AIStrategyNode aIStrategyNode3 = (AIStrategyNode) it9.next();
            if (aIStrategyNode3 instanceof AIUnitGroupBase) {
                ((AIUnitGroupBase) aIStrategyNode3).b(f);
            }
        }
    }

    /* renamed from: a */
    public boolean issueUnitAction(UnitEntity unitEntity, AbstractUnitAction abstractUnitAction) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (abstractUnitAction.canUpgrade(unitEntity) && abstractUnitAction.drawTooltip((BaseUnit) unitEntity, false)) {
            Command commandA = gameEngine.commandController.a(this);
            commandA.setTargetUnit(unitEntity);
            commandA.setActionId(abstractUnitAction.getQueueId());
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean pathCheck(UnitEntity unitEntity, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (abstractUnitAction.canUpgrade(unitEntity) && abstractUnitAction.drawTooltip((BaseUnit) unitEntity, false)) {
            Command commandA = gameEngine.commandController.a(this);
            commandA.setTargetUnit(unitEntity);
            commandA.a(abstractUnitAction.getQueueId(), pointF, baseUnit);
            return true;
        }
        return false;
    }

    /* renamed from: aq */
    public void checkZoneIntegrity() {
        Iterator it = this.strategyNodes.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                ((BaseZone) aIStrategyNode).t();
            }
        }
        Iterator it2 = this.strategyNodes.iterator();
        while (it2.hasNext()) {
            AIStrategyNode aIStrategyNode2 = (AIStrategyNode) it2.next();
            Iterator it3 = this.strategyNodes.iterator();
            while (it3.hasNext()) {
                AIStrategyNode aIStrategyNode3 = (AIStrategyNode) it3.next();
                if (aIStrategyNode2 != aIStrategyNode3 && aIStrategyNode2.strategyId == aIStrategyNode3.strategyId) {
                    GameEngine.setTeamChat("Id overlap on:" + aIStrategyNode2.strategyId);
                    GameEngine.setTeamChat("zone x:" + aIStrategyNode2.posX);
                    GameEngine.setTeamChat("zone y:" + aIStrategyNode2.posY);
                    GameEngine.setTeamChat("zone radius:" + aIStrategyNode2.radius);
                    GameEngine.setTeamChat("zone type:" + aIStrategyNode2.getClass().getName());
                }
            }
        }
        int i = 0;
        Iterator it4 = this.strategyNodes.iterator();
        while (it4.hasNext()) {
            if (((AIStrategyNode) it4.next()) instanceof BaseZone) {
                i++;
            }
        }
        int i2 = 0;
        Iterator it5 = this.strategyNodes.iterator();
        while (it5.hasNext()) {
            AIStrategyNode aIStrategyNode4 = (AIStrategyNode) it5.next();
            if (aIStrategyNode4 instanceof BaseZone) {
                Iterator it6 = this.strategyNodes.iterator();
                while (it6.hasNext()) {
                    AIStrategyNode aIStrategyNode5 = (AIStrategyNode) it6.next();
                    if ((aIStrategyNode5 instanceof BaseZone) && aIStrategyNode4 != aIStrategyNode5 && Utility.distanceSq(aIStrategyNode4.posX, aIStrategyNode4.posY, aIStrategyNode5.posX, aIStrategyNode5.posY) < 400.0f) {
                        i2++;
                    }
                }
            }
        }
        if (i2 > 0) {
            setDebugKeyState("baseOverlapCount:" + i2);
        }
    }

    @Override // com.corrodinggames.rts.game.PlayerTeam
    /* renamed from: a */
    public void executeCustomUnitAction(UnitEntity unitEntity) {
        if (unitEntity.team == this) {
            this.buildPreferenceCache.a(unitEntity);
        }
    }

    /* renamed from: n */
    public void updateAILogic(float f) {
        int i;
        UnitCommand unitCommandAr;
        BaseZone baseZoneFindNearestZoneForUnit;
        GameEngine gameEngine = GameEngine.getInstance();
        this.buildPreferenceCache.a();
        Iterator it = this.aiBehaviors.iterator();
        while (it.hasNext()) {
            ((AIBehavior) it.next()).a(secondsToMilliseconds(f), this);
        }
        Iterator it2 = this.strategyNodes.iterator();
        while (it2.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it2.next();
            if (aIStrategyNode instanceof AIUnitGroupBase) {
                ((AIUnitGroupBase) aIStrategyNode).c(f);
            }
        }
        if (this.avoidDamageZone != null) {
            Iterator it3 = this.strategyNodes.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                AIStrategyNode aIStrategyNode2 = (AIStrategyNode) it3.next();
                if (this.avoidDamageZone.a(aIStrategyNode2.posX, aIStrategyNode2.posY)) {
                    if (aIStrategyNode2 instanceof BaseZone) {
                        aIStrategyNode2.destroy();
                        break;
                    } else if (aIStrategyNode2 instanceof UnitGroup) {
                        PointF pointFA = this.avoidDamageZone.a(aIStrategyNode2.posX, aIStrategyNode2.posY, aIStrategyNode2.radius + 20.0f);
                        aIStrategyNode2.posX = pointFA.a;
                        aIStrategyNode2.posY = pointFA.b;
                    }
                }
            }
        }
        this.attackRangeMultiplier = Utility.trim(this.attackRangeMultiplier, f);
        int i2 = 0;
        Iterator it4 = this.activeStrategies.iterator();
        while (it4.hasNext()) {
            if (((AIStrategyNode) it4.next()) instanceof BaseZone) {
                i2++;
            }
        }
        if (i2 < 1) {
            Iterator it5 = BaseUnit.bE.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                BaseUnit baseUnit = (BaseUnit) it5.next();
                if (baseUnit.team == this && (baseUnit instanceof CommandCenter)) {
                    BaseZone baseZone = new BaseZone(this, baseUnit.posX, baseUnit.posY);
                    baseZone.radius = 420.0f;
                    baseZone.stage = BaseZoneStage.Active;
                    baseZone.zoneType = BaseZoneType.Main;
                    i2++;
                    break;
                }
            }
            if (i2 < 1) {
                Iterator it6 = BaseUnit.bE.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    BaseUnit baseUnit2 = (BaseUnit) it6.next();
                    if (baseUnit2.team == this && this.fabricatorUnitBuildStrategy.b(baseUnit2.r())) {
                        BaseZone baseZone2 = new BaseZone(this, baseUnit2.posX, baseUnit2.posY);
                        baseZone2.radius = 420.0f;
                        baseZone2.stage = BaseZoneStage.Active;
                        baseZone2.zoneType = BaseZoneType.Main;
                        i2++;
                        break;
                    }
                }
            }
            if (i2 < 1) {
                Iterator it7 = BaseUnit.bE.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        break;
                    }
                    BaseUnit baseUnit3 = (BaseUnit) it7.next();
                    if (baseUnit3.team == this && (baseUnit3 instanceof UnitEntity)) {
                        UnitEntity unitEntity = (UnitEntity) baseUnit3;
                        boolean z = false;
                        Iterator it8 = this.fabricatorUnitBuildStrategy.c.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                if (unitEntity.b(((e) it8.next()).a, true)) {
                                    z = true;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (z) {
                            BaseZone baseZone3 = new BaseZone(this, baseUnit3.posX, baseUnit3.posY);
                            baseZone3.radius = 420.0f;
                            baseZone3.stage = BaseZoneStage.Active;
                            baseZone3.zoneType = BaseZoneType.Main;
                            i2++;
                            break;
                        }
                    }
                }
            }
            if (i2 < 1) {
                Iterator it9 = BaseUnit.bE.iterator();
                while (true) {
                    if (!it9.hasNext()) {
                        break;
                    }
                    BaseUnit baseUnit4 = (BaseUnit) it9.next();
                    if (baseUnit4.team == this && (baseUnit4 instanceof UnitEntity) && ((UnitEntity) baseUnit4).ai()) {
                        BaseZone baseZone4 = new BaseZone(this, baseUnit4.posX, baseUnit4.posY);
                        baseZone4.radius = 420.0f;
                        baseZone4.stage = BaseZoneStage.Active;
                        baseZone4.zoneType = BaseZoneType.Main;
                        int i3 = i2 + 1;
                        break;
                    }
                }
            }
            if (!this.enableExperimentalUnits) {
                this.enableExperimentalUnits = true;
                if (shouldWriteForUnitType(this.landFactoryUnitBuildStrategy, b.include) >= 1) {
                    for (int i4 = 0; i4 < gameEngine.tileMap.unitObjects.size(); i4++) {
                        Point point = (Point) gameEngine.tileMap.unitObjects.get(i4);
                        gameEngine.tileMap.setCursorTileIndexFromTileIndex(point.worldX, point.worldY);
                        this.debugPoint.a(gameEngine.tileMap.cursorTileX, gameEngine.tileMap.cursorTileY);
                        PointF pointF = this.debugPoint;
                        pointF.b += gameEngine.tileMap.tileWorldSizeY;
                        if (findZoneContainingPoint(pointF.a, pointF.b) == null && addAITask(this.landFactoryUnitBuildStrategy, pointF.a, pointF.b, 200) >= 1 && isSafePointForOutpost(pointF)) {
                            BaseZone baseZone5 = new BaseZone(this, pointF.a, pointF.b);
                            baseZone5.radius = 360.0f;
                            baseZone5.stage = BaseZoneStage.Pre;
                            baseZone5.zoneType = BaseZoneType.ResourceOutpost;
                        }
                    }
                }
            }
        }
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i5 = 0; i5 < size; i5++) {
            BaseUnit baseUnit5 = baseUnitArrA[i5];
            if (baseUnit5.team == this && baseUnit5.unitTransportTarget == null && (baseUnit5 instanceof UnitEntity) && baseUnit5.canUnitAttack() && isEligibleUnitForRandomSelection(baseUnit5)) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnit5;
                if (findZoneForUnit((BaseUnit) unitEntity2) != null) {
                    if (unitEntity2.aq()) {
                    }
                } else if (unitEntity2.aq() && (baseZoneFindNearestZoneForUnit = findNearestZoneForUnit(unitEntity2)) != null) {
                    PointF pointFW = baseZoneFindNearestZoneForUnit.getRandomPointInside();
                    Command commandA = gameEngine.commandController.a(this);
                    commandA.setTargetUnit(unitEntity2);
                    commandA.setTargetPosition(pointFW.a, pointFW.b);
                }
            }
        }
        int size2 = BaseUnit.bE.size();
        for (int i6 = 0; i6 < size2; i6++) {
            BaseUnit baseUnit6 = baseUnitArrA[i6];
            if (baseUnit6.team == this && (baseUnit6 instanceof UnitEntity)) {
                UnitEntity unitEntity3 = (UnitEntity) baseUnit6;
                if (unitEntity3.drawHeight > 2400.0f && isEligibleUnitForRandomSelection(unitEntity3)) {
                    if (!unitEntity3.aN || unitEntity3.drawHeight >= 24000.0f) {
                        Command commandA2 = gameEngine.commandController.a(this);
                        commandA2.setTargetUnit(unitEntity3);
                        commandA2.executeUnitCommand();
                        if (!unitEntity3.canUnitAttack()) {
                        }
                    }
                } else if (!unitEntity3.canUnitAttack() && isEligibleUnitForRandomSelection(unitEntity3) && (unitCommandAr = unitEntity3.ar()) != null && unitCommandAr.getCommandType() == UnitCommandType.build && unitEntity3.drawHeight > 700.0f) {
                    Command commandA3 = gameEngine.commandController.a(this);
                    commandA3.setTargetUnit(unitEntity3);
                    commandA3.executeUnitCommand();
                }
            }
        }
        if (!this.isTeamObserver) {
            updateUnitCounts();
            int i7 = 1;
            boolean z2 = true;
            if (isAggressiveMode()) {
                i7 = 1 + 1;
                z2 = false;
            }
            if (this.advancedBaseCount > 6) {
                i7 = 2;
            }
            if (this.advancedBaseCount > 11) {
                i7 = 3;
            }
            if (this.builderGroupCount < i7) {
                UnitGroup unitGroup = new UnitGroup(this, false);
                unitGroup.A = 8;
                if (isInsaneDifficulty()) {
                    unitGroup.A = 10;
                }
                unitGroup.k();
                this.mapHeight++;
            }
            if ((this.waterBuilderGroupCount >= i7 || this.totalBuilderUnits > 6) && this.landAttackGroupCount < 1 && z2) {
                UnitGroup unitGroup2 = new UnitGroup(this, true);
                if (this.mapWidth < 2) {
                    unitGroup2.A = 3;
                } else if (this.mapWidth < 5) {
                    unitGroup2.A = 5;
                } else {
                    unitGroup2.A = 7;
                    if (isInsaneDifficulty()) {
                        if (this.mapWidth < 25) {
                            unitGroup2.A = 14;
                        } else {
                            unitGroup2.A = 18;
                        }
                    }
                }
                unitGroup2.k();
                this.mapWidth++;
            }
            if (isPathfindingOverloaded() && this.airAttackGroupCount < 1 && z2) {
                UnitGroup unitGroup3 = new UnitGroup(this, true);
                unitGroup3.B = true;
                unitGroup3.A = 5;
                if (isInsaneDifficulty()) {
                    unitGroup3.A = 10;
                }
                unitGroup3.k();
            }
            if (isAttackBlockedByConditions() && this.transporterGroupCount < 3) {
                TransporterGroup transporterGroup = new TransporterGroup(this);
                transporterGroup.l = 1;
                transporterGroup.f();
            }
        }
        if (this.isTeamObserver) {
            if (this.attackRangeMultiplier > 30.0f) {
                this.attackRangeMultiplier = 30.0f;
            }
            if (this.attackRangeMultiplier == 0.0f) {
                this.pathfindingUpdateTimer++;
                if (this.pathfindingUpdateTimer == 1) {
                    this.attackRangeMultiplier = 1000.0f;
                    return;
                }
                if (this.pathfindingUpdateTimer == 2) {
                    this.attackRangeMultiplier = 3000.0f;
                    BaseUnit randomEnemyUnit = getRandomEnemyUnit();
                    if (randomEnemyUnit != null) {
                        if (this.isTeamObserver) {
                            i = 0;
                        } else {
                            i = 2;
                            if (this.unitProductionTimer < 4) {
                                i = 5;
                            }
                        }
                        Command commandA4 = gameEngine.commandController.a(this);
                        int size3 = BaseUnit.bE.size();
                        for (int i8 = 0; i8 < size3; i8++) {
                            BaseUnit baseUnit7 = baseUnitArrA[i8];
                            if (baseUnit7.team == this && (baseUnit7 instanceof UnitEntity)) {
                                UnitEntity unitEntity4 = (UnitEntity) baseUnit7;
                                if (!unitEntity4.isActive && canUnitEngageTarget(unitEntity4, randomEnemyUnit)) {
                                    if (i <= 0) {
                                        commandA4.setTargetUnit(unitEntity4);
                                    } else {
                                        i--;
                                    }
                                }
                            }
                        }
                        commandA4.setAttackPosition(randomEnemyUnit.posX, randomEnemyUnit.posY);
                        return;
                    }
                    return;
                }
                this.pathfindingUpdateTimer = 0;
            }
        }
    }

    /* renamed from: i */
    public boolean isEligibleUnitForRandomSelection(BaseUnit baseUnit) {
        if (baseUnit.isStealth() || baseUnit.isRevealer() || baseUnit.getUnitStatus() || baseUnit.isAIUnit) {
            return false;
        }
        return true;
    }

    /* renamed from: ar */
    public BaseUnit getRandomIdleUnit() {
        BaseUnit baseUnit = null;
        int i = 0;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit2 = baseUnitArrA[i2];
            if (!baseUnit2.isDestroyed && baseUnit2.unitTransportTarget == null && this == baseUnit2.team && isCombatCustomUnit(baseUnit2)) {
                i++;
            }
        }
        int iRandom = (int) (Math.random() * i);
        int i3 = 0;
        Iterator it = BaseUnit.bE.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseUnit baseUnit3 = (BaseUnit) it.next();
            if (!baseUnit3.isDestroyed && baseUnit3.unitTransportTarget == null && this == baseUnit3.team && isCombatCustomUnit(baseUnit3)) {
                if (i3 == iRandom) {
                    baseUnit = baseUnit3;
                    break;
                }
                i3++;
            }
        }
        return baseUnit;
    }

    /* renamed from: as */
    public BaseUnit getRandomEnemyUnit() {
        BaseUnit baseUnit = null;
        int i = 0;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit2 = baseUnitArrA[i2];
            if (!baseUnit2.isDestroyed && baseUnit2.unitTransportTarget == null && !baseUnit2.isStealth() && c(baseUnit2.team) && isUnitAllowedForSelection(baseUnit2)) {
                i++;
            }
        }
        int iRandom = (int) (Math.random() * i);
        int i3 = 0;
        Iterator it = BaseUnit.bE.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseUnit baseUnit3 = (BaseUnit) it.next();
            if (!baseUnit3.isDestroyed && baseUnit3.unitTransportTarget == null && !baseUnit3.isStealth() && c(baseUnit3.team) && isUnitAllowedForSelection(baseUnit3)) {
                if (i3 == iRandom) {
                    baseUnit = baseUnit3;
                    break;
                }
                i3++;
            }
        }
        return baseUnit;
    }

    /* renamed from: at */
    public PointF getRandomEligibleUnitPosition() {
        BaseUnit baseUnit = null;
        int i = 0;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit2 = baseUnitArrA[i2];
            if (!baseUnit2.isDestroyed && baseUnit2.unitTransportTarget == null && !baseUnit2.isStealth() && c(baseUnit2.team) && isUnitAllowedForSelection(baseUnit2)) {
                i++;
            }
        }
        int iRandom = (int) (Math.random() * i);
        int i3 = 0;
        Iterator it = BaseUnit.bE.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseUnit baseUnit3 = (BaseUnit) it.next();
            if (!baseUnit3.isDestroyed && baseUnit3.unitTransportTarget == null && !baseUnit3.isStealth() && c(baseUnit3.team) && isUnitAllowedForSelection(baseUnit3)) {
                if (i3 == iRandom) {
                    baseUnit = baseUnit3;
                    break;
                }
                i3++;
            }
        }
        if (baseUnit != null) {
            return new PointF(baseUnit.posX, baseUnit.posY);
        }
        return null;
    }

    /* renamed from: a */
    public static BaseUnit canExecuteCustomUnitAction(PlayerTeam playerTeam, float f, float f2, float f3) {
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.posX + f3 > f && baseUnit.posX - f3 < f && baseUnit.posY + f3 > f2 && baseUnit.posY - f3 < f2 && baseUnit.team != playerTeam && isPathPossibleForUnit(baseUnit, f, f2, f3) && baseUnit.team.c(playerTeam)) {
                return baseUnit;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static int canExecuteCustomUnitActionWithBoolean(PlayerTeam playerTeam, float f, float f2, float f3, boolean z) {
        int i = 0;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit.posX + f3 > f && baseUnit.posX - f3 < f && baseUnit.posY + f3 > f2 && baseUnit.posY - f3 < f2 && baseUnit.team != playerTeam && isPathPossibleForUnit(baseUnit, f, f2, f3) && baseUnit.team.d(playerTeam) && (!z || baseUnit.isBuildingLocked())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static int pathCheckOffsets(PlayerTeam playerTeam, float f, float f2, float f3) {
        int i = 0;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit.posX + f3 > f && baseUnit.posX - f3 < f && baseUnit.posY + f3 > f2 && baseUnit.posY - f3 < f2 && baseUnit.team != playerTeam && isPathPossibleForUnit(baseUnit, f, f2, f3) && baseUnit.team.c(playerTeam)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    public int addAITask(UnitBuildStrategy unitBuildStrategy, float f, float f2, int i) {
        int iShouldIssueActionForUnitType = 0;
        Iterator it = unitBuildStrategy.c.iterator();
        while (it.hasNext()) {
            iShouldIssueActionForUnitType += shouldIssueActionForUnitType(((e) it.next()).a, f, f2, i);
        }
        return iShouldIssueActionForUnitType;
    }

    /* renamed from: a */
    public int shouldIssueActionForUnitType(UnitType unitType, float f, float f2, int i) {
        int i2 = 0;
        GameEngine gameEngine = GameEngine.getInstance();
        bI.clear();
        gameEngine.unitSpatialIndex.a(this, f, f2, i, bI);
        BaseUnit[] baseUnitArrA = bI.a();
        int size = bI.size();
        for (int i3 = 0; i3 < size; i3++) {
            BaseUnit baseUnit = baseUnitArrA[i3];
            if (baseUnit.team == this && baseUnit.unitType == unitType && isPathPossibleForUnit(baseUnit, f, f2, i)) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: au */
    public int countAllUnits() {
        int i = 0;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            i++;
        }
        return i;
    }

    @Override // com.corrodinggames.rts.game.PlayerTeam
    /* renamed from: T */
    public void updateTeamColor() {
        if (this.enableScouting && countAllUnits() != 0) {
            GameEngine.logInfo("waking up AI");
            this.enableScouting = false;
        }
    }

    @Override // com.corrodinggames.rts.game.PlayerTeam
    /* renamed from: d */
    public void onUnitDestroyed(BaseUnit baseUnit) {
        if (!(baseUnit instanceof UnitEntity)) {
            return;
        }
        UnitEntity unitEntity = (UnitEntity) baseUnit;
        unitEntity.isVisible = false;
        if (unitEntity.aC != null) {
            unitEntity.aC.removeUnit(unitEntity);
            unitEntity.aC = null;
        }
        if (unitEntity.aB != null) {
            unitEntity.aB.b(unitEntity);
            unitEntity.aB = null;
        }
        onUnitPostUpdate(unitEntity);
    }

    /* renamed from: a */
    public void processAIVariable(UnitEntity unitEntity, b bVar, boolean z) {
        if (unitEntity.aC != null) {
            unitEntity.aC.a(unitEntity, bVar, z);
        }
    }

    /* renamed from: j */
    public boolean isUnitAllowedForSelection(BaseUnit baseUnit) {
        if (!baseUnit.getUnitAIPriority() && c(baseUnit.team)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public boolean isPathPossibleBetweenPoints(b bVar, BaseUnit baseUnit) {
        return canUnitReachPoint(bVar, baseUnit, false);
    }

    /* renamed from: a */
    public boolean canUnitReachPoint(b bVar, BaseUnit baseUnit, boolean z) {
        return bVar.b(baseUnit);
    }

    /* renamed from: a */
    public void addAIBehavior(AIBehavior aIBehavior) {
        if (!this.aiBehaviors.contains(aIBehavior)) {
            this.aiBehaviors.add(aIBehavior);
        } else {
            c("Skipping add of component: " + aIBehavior.a().name());
        }
    }
}
