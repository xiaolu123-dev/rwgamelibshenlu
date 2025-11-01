package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;

/* renamed from: com.corrodinggames.rts.game.units.au */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/au.class */
public final class UnitCommand {

    /* renamed from: a */
    UnitCommandType commandType;

    /* renamed from: b */
    UnitType buildUnitType;

    /* renamed from: c */
    ActionId actionId;

    /* renamed from: d */
    int buildQueueSize;

    /* renamed from: h */
    BaseUnit targetUnit;

    /* renamed from: i */
    public com.corrodinggames.rts.gameFramework.ab transportTarget;

    /* renamed from: j */
    public boolean isQueued;

    /* renamed from: m */
    public boolean isRepeating;

    /* renamed from: n */
    public boolean isForceMove;

    /* renamed from: e */
    float targetX = 1.0f;

    /* renamed from: f */
    float targetY = 1.0f;

    /* renamed from: g */
    long targetUnitId = -1;

    /* renamed from: k */
    public float attackMoveRange = -1.0f;

    /* renamed from: l */
    public float patrolRange = -1.0f;

    /* renamed from: a */
    public boolean isApproximatelySameTarget(UnitCommand unitCommand) {
        if (Utility.abs(this.targetX - unitCommand.targetX) > 3.0f || Utility.abs(this.targetY - unitCommand.targetY) > 3.0f) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public boolean isSameCommand(UnitCommand unitCommand) {
        if (unitCommand == null || this.commandType != unitCommand.commandType || this.buildUnitType != unitCommand.buildUnitType || Utility.abs(this.targetX - unitCommand.targetX) > 1.0f || Utility.abs(this.targetY - unitCommand.targetY) > 1.0f || this.buildQueueSize != unitCommand.buildQueueSize || this.targetUnit != unitCommand.targetUnit) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public UnitType getBuildUnitType() {
        return this.buildUnitType;
    }

    /* renamed from: b */
    public int getBuildQueueSize() {
        return this.buildQueueSize;
    }

    /* renamed from: a */
    public void serialize(GameOutputStream gameOutputStream) {
        gameOutputStream.writeEnumOrdinalOrMinusOne(this.commandType);
        gameOutputStream.writeUnitTypeId(this.buildUnitType);
        gameOutputStream.writeFloat(this.targetX);
        gameOutputStream.writeFloat(this.targetY);
        if (this.targetUnitId != -1) {
            gameOutputStream.writeLong(this.targetUnitId);
        } else {
            gameOutputStream.writeUnitIdOrNullBaseUnit(this.targetUnit);
        }
        gameOutputStream.writeByte(this.buildQueueSize);
        gameOutputStream.writeFloat(this.attackMoveRange);
        gameOutputStream.writeFloat(this.patrolRange);
        gameOutputStream.writeBoolean(this.isRepeating);
        gameOutputStream.writeBoolean(this.isQueued);
        gameOutputStream.writeBoolean(this.isForceMove);
        ActionId.serialize(gameOutputStream, this.actionId);
    }

    /* renamed from: a */
    public void deserialize(GameInputStream gameInputStream) {
        this.commandType = (UnitCommandType) gameInputStream.readEnumOrdinalOrNull(UnitCommandType.class);
        this.buildUnitType = gameInputStream.q();
        this.targetX = gameInputStream.readFloat();
        this.targetY = gameInputStream.readFloat();
        this.targetUnitId = gameInputStream.readLongOptional();
        this.targetUnit = null;
        if (gameInputStream.getProtocolVersion() >= 40) {
            this.buildQueueSize = gameInputStream.readByte();
        }
        if (gameInputStream.getProtocolVersion() >= 46) {
            this.attackMoveRange = gameInputStream.readFloat();
            this.patrolRange = gameInputStream.readFloat();
        }
        if (gameInputStream.getProtocolVersion() >= 58) {
            this.isRepeating = gameInputStream.readBoolean();
        }
        if (gameInputStream.getProtocolVersion() >= 65) {
            this.isQueued = gameInputStream.readBoolean();
        }
        if (gameInputStream.getProtocolVersion() >= 79) {
            this.isForceMove = gameInputStream.readBoolean();
        }
        if (gameInputStream.getProtocolVersion() >= 82) {
            this.actionId = ActionId.deserialize(gameInputStream);
        }
    }

    /* renamed from: c */
    public void resolveTargetUnitFromId() {
        if (this.targetUnitId != -1) {
            this.targetUnit = GameObject.a(this.targetUnitId, true);
            if (this.targetUnit == null) {
                GameEngine.getScaledValue("convertUnitIds failed");
                if (this.commandType != null) {
                    GameEngine.getScaledValue("convertUnitIds: type:" + this.commandType.toString());
                }
                if (this.buildUnitType != null) {
                    GameEngine.getScaledValue("convertUnitIds: build:" + this.buildUnitType.toString());
                }
                GameEngine.getScaledValue("convertUnitIds: x:" + this.targetX + ", y:" + this.targetY);
            }
            this.targetUnitId = -1L;
        }
    }

    /* renamed from: d */
    public UnitCommandType getCommandType() {
        return this.commandType;
    }

    /* renamed from: e */
    public void resetCommand() {
        this.commandType = UnitCommandType.move;
        this.buildUnitType = null;
        this.buildQueueSize = 1;
        this.targetX = 2.0f;
        this.targetY = 2.0f;
        this.targetUnitId = -1L;
        this.targetUnit = null;
        this.transportTarget = null;
        this.attackMoveRange = -1.0f;
        this.patrolRange = -1.0f;
        this.isRepeating = false;
        this.isQueued = false;
        this.isForceMove = false;
        this.actionId = null;
    }

    /* renamed from: f */
    public boolean isUnitTargetCommand() {
        return this.commandType == UnitCommandType.attack || this.commandType == UnitCommandType.repair || this.commandType == UnitCommandType.reclaim || this.commandType == UnitCommandType.loadInto || this.commandType == UnitCommandType.loadUp || this.commandType == UnitCommandType.guard || this.commandType == UnitCommandType.touchTarget || this.commandType == UnitCommandType.follow;
    }

    /* renamed from: g */
    public float getTargetX() {
        if (isUnitTargetCommand() && this.targetUnit != null) {
            return this.targetUnit.posX;
        }
        return this.targetX;
    }

    /* renamed from: h */
    public float getTargetY() {
        if (isUnitTargetCommand() && this.targetUnit != null) {
            return this.targetUnit.posY;
        }
        return this.targetY;
    }

    /* renamed from: i */
    public BaseUnit getTargetUnit() {
        return this.targetUnit;
    }

    /* renamed from: a */
    public void setMoveTarget(float f, float f2) {
        resetCommand();
        this.commandType = UnitCommandType.move;
        this.targetX = f;
        this.targetY = f2;
    }

    /* renamed from: b */
    public void setAttackMoveTarget(float f, float f2) {
        resetCommand();
        this.commandType = UnitCommandType.attackMove;
        this.targetX = f;
        this.targetY = f2;
    }

    /* renamed from: a */
    public void setAttackTarget(BaseUnit baseUnit) {
        resetCommand();
        this.commandType = UnitCommandType.attack;
        this.targetUnit = baseUnit;
    }

    /* renamed from: a */
    public void setBuildCommand(float f, float f2, UnitType unitType, int i) {
        resetCommand();
        this.commandType = UnitCommandType.build;
        this.targetX = f;
        this.targetY = f2;
        this.buildUnitType = unitType;
        this.buildQueueSize = (byte) i;
    }

    /* renamed from: b */
    public void setRepairCommand(BaseUnit baseUnit) {
        resetCommand();
        this.commandType = UnitCommandType.repair;
        this.targetUnit = baseUnit;
    }

    /* renamed from: c */
    public void setGuardCommand(BaseUnit baseUnit) {
        resetCommand();
        this.commandType = UnitCommandType.guard;
        this.targetUnit = baseUnit;
    }

    /* renamed from: d */
    public void setTouchTargetUnit(BaseUnit baseUnit) {
        resetCommand();
        this.commandType = UnitCommandType.touchTarget;
        this.targetUnit = baseUnit;
    }

    /* renamed from: e */
    public void setFollowTargetUnit(BaseUnit baseUnit) {
        resetCommand();
        this.commandType = UnitCommandType.follow;
        this.targetUnit = baseUnit;
    }

    /* renamed from: c */
    public void setPatrolPoint(float f, float f2) {
        resetCommand();
        this.commandType = UnitCommandType.patrol;
        this.targetX = f;
        this.targetY = f2;
    }

    /* renamed from: f */
    public void setReclaimTargetUnit(BaseUnit baseUnit) {
        resetCommand();
        this.commandType = UnitCommandType.reclaim;
        this.targetUnit = baseUnit;
    }

    /* renamed from: g */
    public void setLoadIntoTargetUnit(BaseUnit baseUnit) {
        resetCommand();
        this.commandType = UnitCommandType.loadInto;
        this.targetUnit = baseUnit;
    }

    /* renamed from: h */
    public void setLoadUpTargetUnit(BaseUnit baseUnit) {
        resetCommand();
        this.commandType = UnitCommandType.loadUp;
        this.targetUnit = baseUnit;
    }

    /* renamed from: c */
    public void copyFrom(UnitCommand unitCommand) {
        resetCommand();
        this.commandType = unitCommand.commandType;
        this.buildUnitType = unitCommand.buildUnitType;
        this.targetX = unitCommand.targetX;
        this.targetY = unitCommand.targetY;
        this.targetUnit = unitCommand.targetUnit;
        this.transportTarget = unitCommand.transportTarget;
        this.buildQueueSize = unitCommand.buildQueueSize;
        this.isQueued = unitCommand.isQueued;
        this.actionId = unitCommand.actionId;
    }

    /* renamed from: j */
    public long getCommandTypeOrdinal() {
        long jOrdinal = 0;
        if (this.commandType != null) {
            jOrdinal = 0 + this.commandType.ordinal();
        }
        return jOrdinal;
    }

    /* renamed from: k */
    public void updateTargetUnitIdFromUnit() {
        if (this.targetUnit != null) {
            this.targetUnitId = this.targetUnit.objectId;
            this.targetUnit = null;
        }
        this.transportTarget = null;
    }

    /* renamed from: l */
    public BaseUnit getResolvedTargetEntity() {
        if (isUnitTargetCommand()) {
            return getTargetUnit();
        }
        UnitEntity unitEntity = PlayerTeam.TEAM_ALL.teamPrimaryUnit;
        unitEntity.rotationSpeed = 0.0f;
        unitEntity.posX = this.targetX;
        unitEntity.posY = this.targetY;
        unitEntity.posZ = 0.0f;
        return unitEntity;
    }
}
