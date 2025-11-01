package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitActionHandler;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.as;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.g.SpecialActionBlockEffect;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import com.corrodinggames.rts.gameFramework.utility.Vector3D;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/j.class */
public class j extends CustomAction {

    /* renamed from: a */
    boolean deleteSelf;

    /* renamed from: b */
    boolean switchToNeutralTeam;

    /* renamed from: c */
    boolean switchToAggressiveTeam;

    /* renamed from: d */
    LogicBoolean switchToTeam;

    /* renamed from: e */
    LogicBoolean setBodyRotation;

    /* renamed from: f */
    LogicBoolean setHeight;

    /* renamed from: g */
    LogicBoolean teleportTo;

    /* renamed from: h */
    boolean clearAllActionCooldowns;

    /* renamed from: i */
    float addAllActionCooldownsTime;

    /* renamed from: j */
    float addActionCooldownTime;

    /* renamed from: k */
    CustomUnitActionHandler addActionCooldownApplyToActions;

    /* renamed from: l */
    boolean removeAllQueuedItemsWithoutRefund;

    /* renamed from: m */
    boolean refundAllQueuedItems;

    /* renamed from: n */
    float setBuilt = -1.0f;

    /* renamed from: o */
    Vector3D offsetSelfAbsolute;

    /* renamed from: p */
    boolean resetUnitStats;

    /* renamed from: q */
    VariableScope.CachedWriter setUnitStats;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        boolean zBooleanValue = iniFile.getBoolean(str, str2 + "resetUnitStats", (Boolean) false).booleanValue();
        String string = iniFile.getString(str, str2 + "setUnitStats", (String) null);
        if (zBooleanValue || string != null) {
            j jVar = new j();
            jVar.resetUnitStats = zBooleanValue;
            if (string != null) {
                jVar.setUnitStats = as.a(string, customUnitConfig, str, str2 + "setUnitStats");
            }
            customActionConfig.ac.add(jVar);
        }
        boolean zBooleanValue2 = iniFile.getBoolean(str, str2 + "deleteSelf", (Boolean) false).booleanValue();
        if (zBooleanValue2) {
            j jVar2 = new j();
            jVar2.deleteSelf = zBooleanValue2;
            customActionConfig.ac.add(jVar2);
        }
        boolean zBooleanValue3 = iniFile.getBoolean(str, str2 + "switchToNeutralTeam", (Boolean) false).booleanValue();
        boolean zBooleanValue4 = iniFile.getBoolean(str, str2 + "switchToAggressiveTeam", (Boolean) false).booleanValue();
        LogicBoolean logicBooleanWithReturnType = iniFile.getLogicBooleanWithReturnType(customUnitConfig, str, str2 + "switchToTeam", (LogicBoolean) null, LogicBoolean.ReturnType.number);
        if (zBooleanValue3 || zBooleanValue4 || logicBooleanWithReturnType != null) {
            j jVar3 = new j();
            jVar3.switchToNeutralTeam = zBooleanValue3;
            jVar3.switchToAggressiveTeam = zBooleanValue4;
            jVar3.switchToTeam = logicBooleanWithReturnType;
            customActionConfig.ac.add(jVar3);
        }
        LogicBoolean logicBooleanC = iniFile.c(customUnitConfig, str, str2 + "setBodyRotation", null);
        if (logicBooleanC != null) {
            j jVar4 = new j();
            jVar4.setBodyRotation = logicBooleanC;
            customActionConfig.ac.add(jVar4);
        }
        LogicBoolean logicBooleanC2 = iniFile.c(customUnitConfig, str, str2 + "setHeight", null);
        if (logicBooleanC2 != null) {
            j jVar5 = new j();
            jVar5.setHeight = logicBooleanC2;
            customActionConfig.ac.add(jVar5);
        }
        LogicBoolean logicBooleanB = iniFile.b(customUnitConfig, str, str2 + "teleportTo", null);
        if (logicBooleanB != null) {
            j jVar6 = new j();
            jVar6.teleportTo = logicBooleanB;
            customActionConfig.ac.add(jVar6);
        }
        float fFloatValue = iniFile.getFloat(str, str2 + "setBuilt", Float.valueOf(-1.0f)).floatValue();
        if (fFloatValue > 1.0f) {
            throw new bo("[" + str + "] setBuilt cannot be greater than 1");
        }
        boolean zBooleanValue5 = iniFile.getBoolean(str, str2 + "clearAllActionCooldowns", (Boolean) false).booleanValue();
        float fFloatValue2 = iniFile.c(str, str2 + "addAllActionCooldownsTime", Float.valueOf(0.0f)).floatValue();
        if (fFloatValue2 == 0.0f) {
            fFloatValue2 = iniFile.c(str, str2 + "addAllActionCooldownsFor", Float.valueOf(0.0f)).floatValue();
        }
        float fFloatValue3 = iniFile.c(str, str2 + "addActionCooldownTime", Float.valueOf(0.0f)).floatValue();
        if (fFloatValue3 == 0.0f) {
            fFloatValue3 = iniFile.c(str, str2 + "addActionCooldownFor", Float.valueOf(0.0f)).floatValue();
        }
        CustomUnitActionHandler customUnitAction = iniFile.getCustomUnitAction(customUnitConfig, str, str2 + "addActionCooldownApplyToActions", (CustomUnitActionHandler) null);
        Vector3D resourceOrAsset = iniFile.getResourceOrAsset(str, str2 + "offsetSelfAbsolute", (Vector3D) null);
        if (customUnitAction != null && fFloatValue3 <= 0.0f) {
            throw new bo("[" + str + "]addActionCooldownApplyToActions requires addActionCooldownTime to be set");
        }
        boolean zBooleanValue6 = iniFile.getBoolean(str, str2 + "removeAllQueuedItemsWithoutRefund", (Boolean) false).booleanValue();
        boolean zBooleanValue7 = iniFile.getBoolean(str, str2 + "refundAllQueuedItems", (Boolean) false).booleanValue();
        if (zBooleanValue6 && zBooleanValue7) {
            throw new bo("[" + str + "]Cannot set removeAllQueuedActionsWithoutRefund and refundAllQueuedActions at the same time, pick one.");
        }
        if (fFloatValue3 > 0.0f || fFloatValue2 > 0.0f || zBooleanValue5 || fFloatValue >= 0.0f || resourceOrAsset != null || zBooleanValue6 || zBooleanValue7) {
            j jVar7 = new j();
            jVar7.clearAllActionCooldowns = zBooleanValue5;
            jVar7.addAllActionCooldownsTime = fFloatValue2;
            jVar7.addActionCooldownTime = fFloatValue3;
            jVar7.addActionCooldownApplyToActions = customUnitAction;
            jVar7.setBuilt = fFloatValue;
            jVar7.offsetSelfAbsolute = resourceOrAsset;
            jVar7.removeAllQueuedItemsWithoutRefund = zBooleanValue6;
            jVar7.refundAllQueuedItems = zBooleanValue7;
            customActionConfig.ac.add(jVar7);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        BaseUnit unit;
        PlayerTeam playerTeamK;
        if (this.resetUnitStats) {
            customUnit.y = customUnit.unitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic;
            customUnit.maxHealth = customUnit.y.c;
            if (customUnit.currentHealth > customUnit.maxHealth) {
                customUnit.o(customUnit.maxHealth);
            }
            customUnit.unitEnergyMax = customUnit.y.g;
            if (customUnit.shield > customUnit.unitEnergyMax) {
                customUnit.shield = customUnit.unitEnergyMax;
            }
        }
        if (this.setUnitStats != null) {
            this.setUnitStats.writeToUnit(customUnit);
            com.corrodinggames.rts.game.units.custom.d.b.d(customUnit);
        }
        if (this.deleteSelf) {
            customUnit.getUnitAICondition();
            if (customUnit.isBuildingLocked()) {
                GameEngine.getInstance().pathfindingEngine.a(customUnit);
            }
        }
        if (this.switchToNeutralTeam) {
            customUnit.isSelectable(PlayerTeam.TEAM_ALL);
        }
        if (this.switchToAggressiveTeam) {
            customUnit.isSelectable(PlayerTeam.TEAM_UNKNOWN);
        }
        if (this.switchToTeam != null && (playerTeamK = PlayerTeam.k((int) this.switchToTeam.readNumber(customUnit))) != null) {
            customUnit.isSelectable(playerTeamK);
        }
        if (this.setBodyRotation != null) {
            customUnit.h(this.setBodyRotation.readNumber(customUnit));
        }
        if (this.setHeight != null) {
            customUnit.posZ = this.setHeight.readNumber(customUnit);
        }
        if (this.teleportTo != null && (unit = this.teleportTo.readUnit(customUnit)) != null) {
            customUnit.f(unit.posX, unit.posY);
        }
        if (this.clearAllActionCooldowns) {
            SpecialActionBlockEffect.c(customUnit, AbstractUnitAction.NONE_ACTION_ID);
        }
        if (this.removeAllQueuedItemsWithoutRefund) {
            customUnit.i(false);
        }
        if (this.refundAllQueuedItems) {
            customUnit.i(true);
        }
        if (this.addAllActionCooldownsTime > 0.0f) {
            SpecialActionBlockEffect.a(customUnit, AbstractUnitAction.NONE_ACTION_ID, (int) this.addAllActionCooldownsTime);
        }
        if (this.addActionCooldownTime > 0.0f) {
            if (this.addActionCooldownApplyToActions == null) {
                SpecialActionBlockEffect.a(customUnit, abstractUnitAction.getActionId(), (int) this.addActionCooldownTime);
            } else {
                Iterator it = this.addActionCooldownApplyToActions.a().iterator();
                while (it.hasNext()) {
                    SpecialActionBlockEffect.a(customUnit, ((AbstractUnitAction) it.next()).getActionId(), (int) this.addActionCooldownTime);
                }
            }
        }
        if (this.setBuilt >= 0.0f) {
            customUnit.r(this.setBuilt);
            customUnit.movementAngle = this.setBuilt;
        }
        if (this.offsetSelfAbsolute != null) {
            customUnit.b(customUnit.posX + this.offsetSelfAbsolute.a, customUnit.posY + this.offsetSelfAbsolute.b);
            customUnit.posZ += this.offsetSelfAbsolute.c;
            customUnit.isRepairing = true;
            return true;
        }
        return true;
    }
}
