package com.corrodinggames.rts.gameFramework;

import android.graphics.PointF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.AttackMode;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitCommandType;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitSpawner;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.PingMapAction;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/e.class */
public class Command {

    /* renamed from: a */
    public boolean isReplayCommand;

    /* renamed from: b */
    public String debugStackTrace;

    /* renamed from: c */
    public int scheduledTick;

    /* renamed from: d */
    public int createdTick;

    /* renamed from: i */
    public PlayerTeam team;

    /* renamed from: j */
    public UnitCommand unitCommand;

    /* renamed from: l */
    public PointF targetPoint;

    /* renamed from: m */
    public BaseUnit targetUnit;

    /* renamed from: n */
    public AttackMode attackMode;
    private PointF z;

    /* renamed from: p */
    public PlayerTeam sourceTeam;

    /* renamed from: q */
    public short commandFlags;

    /* renamed from: r */
    public boolean isSystemAction;

    /* renamed from: s */
    public float gameSpeedChange;

    /* renamed from: t */
    public float systemFloat;

    /* renamed from: u */
    public int systemActionType;

    /* renamed from: y */
    final /* synthetic */ CommandController commandController;

    /* renamed from: e */
    public boolean isQueued = false;

    /* renamed from: f */
    public boolean isInstantCommand = false;

    /* renamed from: g */
    public boolean stopCurrentAction = false;

    /* renamed from: h */
    public boolean isHighPriority = false;

    /* renamed from: k */
    public ActionId actionId = AbstractUnitAction.NONE_ACTION_ID;

    /* renamed from: o */
    public boolean isSystemCommand = false;
    private com.corrodinggames.rts.gameFramework.utility.m A = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: v */
    com.corrodinggames.rts.gameFramework.utility.m selectedUnits = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: w */
    com.corrodinggames.rts.gameFramework.utility.m commandTargets = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: x */
    public boolean hasProcessedTargets = false;

    public Command(CommandController commandController) {
        this.commandController = commandController;
    }

    /* renamed from: a */
    public boolean validateTargets() {
        Iterator it = this.commandTargets.iterator();
        while (it.hasNext()) {
            if (((CommandTarget) it.next()).a.a() == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public void processCommandTargets() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.hasProcessedTargets = true;
        ab abVarC = gameEngine.effectEngine.c();
        Iterator it = this.selectedUnits.iterator();
        while (it.hasNext()) {
            abVarC.a.add((UnitEntity) it.next());
        }
        if (this.unitCommand != null) {
            float targetX = this.unitCommand.getTargetX();
            float targetY = this.unitCommand.getTargetY();
            if (this.unitCommand.getCommandType() != UnitCommandType.move && this.unitCommand.getCommandType() != UnitCommandType.attackMove && this.unitCommand.getCommandType() != UnitCommandType.attack) {
                return;
            }
            Iterator it2 = abVarC.a(targetX, targetY, this.unitCommand.isQueued).iterator();
            while (it2.hasNext()) {
                UnitEntity unitEntity = (UnitEntity) it2.next();
                if (!unitEntity.aK() && unitEntity.isBuildingTransportFull() && (!this.isQueued || unitEntity.ar() == null)) {
                    int iQ = 0;
                    if (this.unitCommand.getCommandType() == UnitCommandType.attack) {
                        iQ = unitEntity.q(this.unitCommand.getTargetUnit());
                    }
                    CommandTarget commandTarget = new CommandTarget();
                    commandTarget.b = unitEntity.objectId;
                    commandTarget.c = unitEntity.posX;
                    commandTarget.d = unitEntity.posY;
                    commandTarget.e = targetX;
                    commandTarget.f = targetY;
                    commandTarget.g = gameEngine.currentTick;
                    commandTarget.h = unitEntity.getAirUnitMovementType();
                    commandTarget.a = unitEntity.a(targetX, targetY, iQ, true, false, false);
                    commandTarget.a.t = 120.0f;
                    commandTarget.a.s = commandTarget.a.t;
                    commandTarget.a.u = true;
                    this.commandTargets.add(commandTarget);
                }
            }
        }
    }

    /* renamed from: c */
    public PlayerTeam getTeam() {
        return this.team;
    }

    /* renamed from: d */
    public int getActionId() {
        return this.A.size() + this.selectedUnits.size();
    }

    /* renamed from: e */
    public boolean isSystemCommand() {
        if (!AbstractUnitAction.isMove(this.actionId) && getActionId() == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public synchronized Command cloneCommand() {
        try {
            GameOutputStream gameOutputStream = new GameOutputStream();
            serializeCommand(gameOutputStream);
            GameInputStream gameInputStream = new GameInputStream(gameOutputStream.toByteArray());
            Command command = new Command(this.commandController);
            command.scheduledTick = this.scheduledTick;
            command.setUnitCommand(gameInputStream);
            return command;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: g */
    public void executeSystemCommand() {
        if (this.unitCommand != null) {
            Iterator it = this.selectedUnits.iterator();
            while (it.hasNext()) {
                this.A.add(Long.valueOf(((UnitEntity) it.next()).objectId));
            }
            this.selectedUnits.clear();
            this.unitCommand.updateTargetUnitIdFromUnit();
        }
    }

    /* renamed from: a */
    public synchronized void serializeCommand(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.startBlock("c");
        gameOutputStream.writeByte(this.team.teamId);
        gameOutputStream.writeBoolean(this.unitCommand != null);
        if (this.unitCommand != null) {
            this.unitCommand.serialize(gameOutputStream);
        }
        gameOutputStream.writeBoolean(this.isQueued);
        gameOutputStream.writeBoolean(this.stopCurrentAction);
        gameOutputStream.writeInt(-1);
        gameOutputStream.writeEnumOrdinalOrMinusOne(this.attackMode);
        gameOutputStream.writeBoolean(this.z != null);
        if (this.z != null) {
            gameOutputStream.writeFloat(this.z.a);
            gameOutputStream.writeFloat(this.z.b);
        }
        gameOutputStream.writeBoolean(this.isSystemCommand);
        gameOutputStream.writeInt(this.selectedUnits.size() + this.A.size());
        Iterator it = this.selectedUnits.iterator();
        while (it.hasNext()) {
            gameOutputStream.writeLong(((UnitEntity) it.next()).objectId);
        }
        Iterator it2 = this.A.iterator();
        while (it2.hasNext()) {
            gameOutputStream.writeLong(((Long) it2.next()).longValue());
        }
        gameOutputStream.writeBoolean(this.sourceTeam != null);
        if (this.sourceTeam != null) {
            gameOutputStream.writeTeamIdByte(this.sourceTeam);
        }
        gameOutputStream.writeBoolean(this.targetPoint != null);
        if (this.targetPoint != null) {
            gameOutputStream.writeFloat(this.targetPoint.a);
            gameOutputStream.writeFloat(this.targetPoint.b);
        }
        gameOutputStream.writeUnitIdOrNullBaseUnit(this.targetUnit);
        gameOutputStream.writeStringUTF(this.actionId.getId());
        gameOutputStream.writeBoolean(this.isInstantCommand);
        gameOutputStream.writeShort(this.commandFlags);
        gameOutputStream.writeBoolean(this.isSystemAction);
        if (this.isSystemAction) {
            gameOutputStream.writeByte(0);
            gameOutputStream.writeFloat(this.gameSpeedChange);
            gameOutputStream.writeFloat(this.systemFloat);
            gameOutputStream.writeInt(this.systemActionType);
        }
        gameOutputStream.writeInt(this.commandTargets.size());
        for (int i = 0; i < this.commandTargets.size(); i++) {
            ((CommandTarget) this.commandTargets.get(i)).a(gameOutputStream);
        }
        gameOutputStream.writeBoolean(this.isHighPriority);
        gameOutputStream.endBlock("c");
    }

    /* renamed from: a */
    public void setUnitCommand(GameInputStream gameInputStream) {
        gameInputStream.startBlockNamed("c");
        this.team = PlayerTeam.k(gameInputStream.readByte());
        if (this.team == null) {
            throw new IOException("team==null");
        }
        if (gameInputStream.readBoolean()) {
            this.unitCommand = new UnitCommand();
            this.unitCommand.deserialize(gameInputStream);
        }
        this.isQueued = gameInputStream.readBoolean();
        this.stopCurrentAction = gameInputStream.readBoolean();
        this.actionId = ActionId.isSameInstance(String.valueOf(gameInputStream.readInt()));
        this.attackMode = (AttackMode) gameInputStream.readEnumOrdinalOrNull(AttackMode.class);
        if (gameInputStream.readBoolean()) {
            this.z = new PointF();
            this.z.a = gameInputStream.readFloat();
            this.z.b = gameInputStream.readFloat();
        }
        this.isSystemCommand = gameInputStream.readBoolean();
        int i = gameInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.A.add(Long.valueOf(gameInputStream.readLongOptional()));
        }
        if (gameInputStream.getProtocolVersion() >= 16) {
            this.sourceTeam = null;
            if (gameInputStream.readBoolean()) {
                this.sourceTeam = gameInputStream.readOptionalPlayerTeam();
            }
        }
        if (gameInputStream.getProtocolVersion() >= 29) {
            if (gameInputStream.readBoolean()) {
                this.targetPoint = new PointF();
                this.targetPoint.a = gameInputStream.readFloat();
                this.targetPoint.b = gameInputStream.readFloat();
            }
            this.targetUnit = gameInputStream.readBaseUnit();
        }
        if (gameInputStream.getProtocolVersion() >= 33) {
            this.actionId = ActionId.isSameInstance(gameInputStream.readUTF());
        }
        if (gameInputStream.getProtocolVersion() >= 37) {
            this.isInstantCommand = gameInputStream.readBoolean();
        }
        if (gameInputStream.getProtocolVersion() >= 52) {
            this.commandFlags = gameInputStream.readShortValue();
        }
        if (gameInputStream.getProtocolVersion() >= 53) {
            this.isSystemAction = gameInputStream.readBoolean();
            if (this.isSystemAction) {
                gameInputStream.readByte();
                this.gameSpeedChange = gameInputStream.readFloat();
                this.systemFloat = gameInputStream.readFloat();
                this.systemActionType = gameInputStream.readInt();
            }
            int i3 = gameInputStream.readInt();
            this.commandTargets.clear();
            for (int i4 = 0; i4 < i3; i4++) {
                CommandTarget commandTarget = new CommandTarget();
                commandTarget.a(gameInputStream);
                this.commandTargets.add(commandTarget);
            }
        }
        if (gameInputStream.getProtocolVersion() >= 80) {
            this.isHighPriority = gameInputStream.readBoolean();
        }
        gameInputStream.d("c");
    }

    /* renamed from: a */
    public void addUnitsToCommand(AbstractList abstractList) {
        Iterator it = abstractList.iterator();
        while (it.hasNext()) {
            setTargetUnit((UnitEntity) it.next());
        }
    }

    /* renamed from: a */
    public void setTargetUnit(UnitEntity unitEntity) {
        if (unitEntity == null) {
            throw new RuntimeException("unit cannot be null");
        }
        if (unitEntity.team != this.team) {
        }
        if (this.team.isTeamSpectator) {
            if (unitEntity.team != this.team && GameEngine.getInstance().playerTeam != this.team) {
                GameEngine.setKeyState("CommandController", "Warning AI: " + this.team.teamId + " gave an order to unit with team:" + unitEntity.team.teamId + " type:" + unitEntity.r().getUnitTypeDescriptionShort());
                GameEngine.getGameContext(VariableScope.nullOrMissingString);
            }
            if (unitEntity.getUnitStatus()) {
                GameEngine.setKeyState("CommandController", "Warning AI: " + this.team.teamId + " gave an order to unit with canNotBeGivenOrdersByPlayer: " + unitEntity.r().getUnitTypeDescriptionShort());
            }
        }
        this.selectedUnits.add(unitEntity);
    }

    /* renamed from: h */
    public void executeUnitCommand() {
        this.isSystemCommand = true;
    }

    /* renamed from: a */
    public void setTargetPosition(float f, float f2) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setMoveTarget(f, f2);
    }

    /* renamed from: b */
    public void setAttackPosition(float f, float f2) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setAttackMoveTarget(f, f2);
    }

    /* renamed from: a */
    public void setAttackMode(BaseUnit baseUnit) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setAttackTarget(baseUnit);
    }

    /* renamed from: a */
    public void setAttackMoveTarget(float f, float f2, boolean z) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setAttackMoveTarget(f, f2);
        this.unitCommand.isQueued = z;
    }

    /* renamed from: a */
    public void setAttackTarget(BaseUnit baseUnit, boolean z) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setAttackTarget(baseUnit);
        this.unitCommand.isQueued = z;
    }

    /* renamed from: a */
    public void setBuildTarget(float f, float f2, UnitType unitType, int i) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setBuildCommand(f, f2, unitType, i);
    }

    /* renamed from: b */
    public void setRepairTarget(BaseUnit baseUnit) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setRepairCommand(baseUnit);
    }

    /* renamed from: c */
    public void setGuardTarget(BaseUnit baseUnit) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setGuardCommand(baseUnit);
    }

    /* renamed from: c */
    public void setPatrolTarget(float f, float f2) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setPatrolPoint(f, f2);
    }

    /* renamed from: d */
    public void setReclaimTarget(BaseUnit baseUnit) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setReclaimTargetUnit(baseUnit);
    }

    /* renamed from: e */
    public void setLoadIntoTarget(BaseUnit baseUnit) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setLoadIntoTargetUnit(baseUnit);
    }

    /* renamed from: f */
    public void setLoadUpTarget(BaseUnit baseUnit) {
        this.unitCommand = new UnitCommand();
        this.unitCommand.setLoadUpTargetUnit(baseUnit);
    }

    /* renamed from: a */
    public void setActionId(ActionId actionId) {
        this.actionId = actionId;
    }

    public void a(ActionId actionId, PointF pointF, BaseUnit baseUnit) {
        this.actionId = actionId;
        this.targetPoint = pointF;
        this.targetUnit = baseUnit;
    }

    /* renamed from: a */
    public void setTargetMode(AttackMode attackMode) {
        this.attackMode = attackMode;
    }

    /* renamed from: a */
    public void setPoint(PointF pointF) {
        this.z = pointF;
    }

    /* renamed from: i */
    public synchronized void deserializeCommand() {
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntityB = GameObject.b(((Long) it.next()).longValue(), true);
            if (unitEntityB != null) {
                this.selectedUnits.add(unitEntityB);
            }
        }
        this.A.clear();
        Iterator it2 = this.selectedUnits.iterator();
        while (it2.hasNext()) {
            if (((UnitEntity) it2.next()).isDestroyed) {
                it2.remove();
            }
        }
    }

    /* renamed from: j */
    public void debugPrintCommand() {
        if (AbstractUnitAction.isMove(this.actionId)) {
            Iterator it = this.selectedUnits.iterator();
            while (it.hasNext()) {
                UnitEntity unitEntity = (UnitEntity) it.next();
                unitEntity.stopMoving(unitEntity.validateActionId(this.actionId), this.stopCurrentAction);
            }
        }
    }

    /* renamed from: k */
    public void executeCommand() {
        UnitCommand unitCommandAt;
        String str;
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.replayEngine.j() && !this.isReplayCommand) {
            return;
        }
        deserializeCommand();
        if (this.isSystemAction) {
            if (this.gameSpeedChange != 0.0f) {
                GameEngine.logInfo("issueCommand: changeStepRate:" + this.gameSpeedChange);
                gameEngine.networkEngine.applyChangedSetup(this.gameSpeedChange, "command");
                return;
            }
            if (this.systemActionType != 0) {
                GameEngine.logInfo("system action:" + this.systemActionType);
                if (this.systemActionType == 1) {
                    GameEngine.logInfo("new DebugDesyncDetector");
                    new UnitSpawner(false).setUnitTeam(PlayerTeam.TEAM_ALL);
                    return;
                }
                if (this.systemActionType == 2) {
                    GameEngine.logInfo("new DebugDesyncDetector (stress test)");
                    UnitSpawner unitSpawner = new UnitSpawner(false);
                    unitSpawner.setUnitTeam(PlayerTeam.TEAM_ALL);
                    unitSpawner.a = true;
                    return;
                }
                if (this.systemActionType == 100) {
                    GameEngine.logInfo("team surrender");
                    if (this.team == null) {
                        GameEngine.logInfo("team not found");
                        return;
                    }
                    if (gameEngine.networkEngine.isServer) {
                        gameEngine.networkEngine.j("'" + this.team.teamName + "' has surrendered");
                    }
                    this.team.isTeamVictory = true;
                    Iterator it = BaseUnit.bE.iterator();
                    while (it.hasNext()) {
                        BaseUnit baseUnit = (BaseUnit) it.next();
                        if (baseUnit.team == this.team && (baseUnit instanceof UnitEntity)) {
                            ((UnitEntity) baseUnit).c(false);
                        }
                    }
                    return;
                }
                if (this.systemActionType == 200) {
                    GameEngine.logInfo("queue quick resync");
                    gameEngine.networkEngine.N = true;
                    return;
                }
                if (this.systemActionType == 5) {
                    GameEngine.logInfo("system command spawn");
                    if (this.unitCommand == null || this.unitCommand.getCommandType() != UnitCommandType.build || this.unitCommand.getBuildUnitType() == null) {
                        GameEngine.logInfo("system command spawn - failed");
                        return;
                    }
                    int buildQueueSize = this.unitCommand.getBuildQueueSize();
                    UnitType buildUnitType = this.unitCommand.getBuildUnitType();
                    boolean z = false;
                    if (this.team != null && this.team == gameEngine.playerTeam && gameEngine.playerTeam.addUnitToTeam(false, false) == 0) {
                        z = true;
                    }
                    BaseUnit baseUnitCreateUnitInstance = buildUnitType.createUnitInstance();
                    baseUnitCreateUnitInstance.posX = this.unitCommand.getTargetX();
                    baseUnitCreateUnitInstance.posY = this.unitCommand.getTargetY();
                    if (this.team != null) {
                        baseUnitCreateUnitInstance.f(this.team);
                    } else {
                        baseUnitCreateUnitInstance.f(PlayerTeam.TEAM_ALL);
                    }
                    baseUnitCreateUnitInstance.getUnitType(null);
                    if (buildQueueSize != 1 && (baseUnitCreateUnitInstance instanceof UnitEntity)) {
                        ((UnitEntity) baseUnitCreateUnitInstance).setFactoryLevel(buildQueueSize);
                    }
                    baseUnitCreateUnitInstance.getUnitCategory();
                    if (baseUnitCreateUnitInstance instanceof UnitEntity) {
                        UnitEntity unitEntity = (UnitEntity) baseUnitCreateUnitInstance;
                        unitEntity.br();
                        if (baseUnitCreateUnitInstance.isBuildingLocked()) {
                            gameEngine.pathfindingEngine.a(unitEntity);
                        }
                    }
                    PlayerTeam.c(baseUnitCreateUnitInstance);
                    if (gameEngine.playerTeam == baseUnitCreateUnitInstance.team && baseUnitCreateUnitInstance.team != PlayerTeam.TEAM_ALL && !baseUnitCreateUnitInstance.isStealth() && z) {
                        gameEngine.setPaintTeamColor(baseUnitCreateUnitInstance.posX, baseUnitCreateUnitInstance.posY);
                        gameEngine.gameUI.selectUnit(baseUnitCreateUnitInstance);
                        return;
                    }
                    return;
                }
                GameEngine.logInfo("issueCommand: unknown system action:" + this.systemActionType);
                return;
            }
            GameEngine.logInfo("issueCommand: Null System action");
            return;
        }
        if (this.sourceTeam != null) {
            this.sourceTeam.teamLastConnectionTime = System.currentTimeMillis();
            this.sourceTeam.teamPingCount = gameEngine.lastTick;
        }
        if (this.sourceTeam != null) {
            String str2 = null;
            UnitEntity unitEntity2 = null;
            Iterator it2 = this.selectedUnits.iterator();
            while (it2.hasNext()) {
                UnitEntity unitEntity3 = (UnitEntity) it2.next();
                if (unitEntity3.team != this.sourceTeam && !a(this.sourceTeam, unitEntity3.team)) {
                    if (str2 == null) {
                        str = VariableScope.nullOrMissingString;
                    } else {
                        str = str2 + ", ";
                    }
                    if (unitEntity2 == null) {
                        unitEntity2 = unitEntity3;
                    }
                    str2 = str + unitEntity3.objectId;
                    it2.remove();
                } else if (unitEntity3.getUnitStatus()) {
                    CommandController.logWithRateLimit("Warning unit: " + unitEntity3.objectId + " has canNotBeGivenOrdersByPlayer set");
                    it2.remove();
                }
            }
            if (str2 != null) {
                NetworkEngine.a("Player(" + this.sourceTeam.teamId + ") " + this.sourceTeam.teamName + " cannot control units: " + str2, true);
                if (unitEntity2 != null) {
                    String str3 = VariableScope.nullOrMissingString;
                    if (unitEntity2.team != null) {
                        str3 = str3 + " targetUnitTeamId: " + unitEntity2.team.teamId + " targetUnitTeamName: " + unitEntity2.team.teamName;
                    }
                    CommandController.logWithRateLimit(str3);
                }
            }
        }
        if (this.isSystemCommand) {
            Iterator it3 = this.selectedUnits.iterator();
            while (it3.hasNext()) {
                UnitEntity unitEntity4 = (UnitEntity) it3.next();
                unitEntity4.az();
                unitEntity4.attackTarget = null;
            }
        }
        if (this.unitCommand != null) {
            this.unitCommand.resolveTargetUnitFromId();
            ab abVarB = gameEngine.effectEngine.b();
            abVarB.g = this.commandTargets;
            int i = 0;
            while (i <= 1) {
                boolean z2 = i == 1;
                Iterator it4 = this.selectedUnits.iterator();
                while (it4.hasNext()) {
                    UnitEntity unitEntity5 = (UnitEntity) it4.next();
                    if (unitEntity5.ae == z2) {
                        if (this.isInstantCommand) {
                            unitEntity5.aA();
                        } else if (!this.isQueued) {
                            unitEntity5.az();
                        } else if (this.isHighPriority && this.unitCommand != null && (unitCommandAt = unitEntity5.at()) != null && this.unitCommand.isApproximatelySameTarget(unitCommandAt) && (unitCommandAt.getCommandType() == UnitCommandType.attackMove || unitCommandAt.getCommandType() == UnitCommandType.move)) {
                            if (this.unitCommand.getCommandType() == UnitCommandType.attackMove || this.unitCommand.getCommandType() == UnitCommandType.move) {
                                unitEntity5.au();
                            }
                        }
                    }
                }
                i++;
            }
            Iterator it5 = this.selectedUnits.iterator();
            while (it5.hasNext()) {
                UnitEntity unitEntity6 = (UnitEntity) it5.next();
                if (!unitEntity6.a(this.unitCommand, CommandController.logRateLimitCounter < 5)) {
                    String str4 = VariableScope.nullOrMissingString;
                    if (this.sourceTeam != null) {
                        str4 = "Player(" + this.sourceTeam.teamId + ") " + this.sourceTeam.teamName + ": ";
                    }
                    CommandController.logWithRateLimit(str4 + "isValidNewWaypoint==false on: " + unitEntity6.getUnitShortName());
                } else {
                    UnitCommand unitCommandD = unitEntity6.d(this.unitCommand);
                    abVarB.a(unitEntity6, unitCommandD);
                    unitEntity6.a(unitCommandD);
                }
            }
            abVarB.b();
            return;
        }
        if (AbstractUnitAction.isMove(this.actionId)) {
            Iterator it6 = this.selectedUnits.iterator();
            while (it6.hasNext()) {
                UnitEntity unitEntity7 = (UnitEntity) it6.next();
                AbstractUnitAction abstractUnitActionA = unitEntity7.validateActionId(this.actionId);
                if (abstractUnitActionA == null) {
                    CommandController.logWithRateLimit("Could not find specialAction:" + this.actionId.getId() + " on " + unitEntity7.r().getUnitTypeDescriptionShort());
                } else if (!abstractUnitActionA.canUpgrade(unitEntity7)) {
                    CommandController.logWithRateLimit("!isAvailable specialAction:" + this.actionId.getId() + " on " + unitEntity7.r().getUnitTypeDescriptionShort() + " (action being skipped)");
                    if (CommandController.DEBUG_TRACE_ENABLED) {
                        CommandController.logWithRateLimit("Command source:" + this.debugStackTrace);
                    }
                } else {
                    unitEntity7.a(abstractUnitActionA);
                    com.corrodinggames.rts.gameFramework.f.an.a(unitEntity7, abstractUnitActionA);
                    unitEntity7.a(abstractUnitActionA, this.stopCurrentAction, this.targetPoint, this.targetUnit);
                }
            }
            PingMapAction pingMapActionA = PingMapAction.a(this.actionId);
            if (pingMapActionA != null) {
                if (gameEngine.playerTeam != null && this.team != null) {
                    if (this.team.d(gameEngine.playerTeam)) {
                        gameEngine.gameUI.sendMapPing(this.targetPoint.a, this.targetPoint.b, this.team, pingMapActionA);
                    }
                } else {
                    CommandController.logWithRateLimit("PingMapAction failed: game.playerTeam==null or this.team==null");
                }
            }
        }
        if (this.attackMode != null) {
            Iterator it7 = this.selectedUnits.iterator();
            while (it7.hasNext()) {
                ((UnitEntity) it7.next()).attackMode = this.attackMode;
            }
        }
        if (this.z != null) {
            Iterator it8 = this.selectedUnits.iterator();
            while (it8.hasNext()) {
                Object obj = (UnitEntity) it8.next();
                if (obj instanceof FactoryQueueInterface) {
                    ((FactoryQueueInterface) obj).a(this.z);
                }
            }
        }
    }

    public boolean a(PlayerTeam playerTeam, PlayerTeam playerTeam2) {
        if (playerTeam != null && playerTeam2 != null && playerTeam2.d(playerTeam) && (this.commandFlags & (1 << playerTeam2.teamId)) != 0) {
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public boolean hasValidTargets() {
        UnitType buildUnitType;
        BaseUnit baseUnitFindTurretPosition;
        this.commandFlags = (short) 0;
        for (int i = 0; i < PlayerTeam.TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeamK = PlayerTeam.k(i);
            if (playerTeamK != null && playerTeamK.isTeamNeutral()) {
                this.commandFlags = (short) (this.commandFlags | (1 << i));
            }
        }
        if (GameEngine.getInstance().isPositionValid(true) < 127 && this.unitCommand != null && this.unitCommand.getCommandType() == UnitCommandType.build && (buildUnitType = this.unitCommand.getBuildUnitType()) != null && (baseUnitFindTurretPosition = BaseUnit.findTurretPosition(buildUnitType)) != null && !(baseUnitFindTurretPosition instanceof UnitEntity)) {
            GameEngine.logInfo("Rejecting non OrderableUnit build order: " + buildUnitType.getUnitTypeDescriptionShort());
            return false;
        }
        if (this.unitCommand != null && this.unitCommand.isForceMove) {
            GameEngine.logInfo("Rejecting waypoint with addedByAction true");
            return false;
        }
        return true;
    }
}
