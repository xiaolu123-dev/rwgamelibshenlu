package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.UnitSpawner;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/o.class */
public class o extends CustomAction {

    /* renamed from: a */
    public UnitSpawner addUnitsIntoTransport;

    /* renamed from: b */
    public int deleteNumUnitsFromTransport;

    /* renamed from: c */
    public AnimationSet deleteNumUnitsFromTransport_onlyWithTags;

    /* renamed from: d */
    public boolean startUnloadingTransport;

    /* renamed from: e */
    public boolean forceUnloadTransportNow;

    /* renamed from: f */
    public int forceUnloadTransportNow_onlyOnSlot = -1;

    /* renamed from: g */
    public LogicBoolean transportTargetNow;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        UnitSpawner unitSpawnerA = UnitSpawner.a(customUnitConfig, iniFile, str, str2 + "addUnitsIntoTransport");
        int iIntValue = iniFile.b(str, str2 + "deleteNumUnitsFromTransport", (Integer) 0).intValue();
        AnimationSet animationSetA = AnimationTag.a(iniFile.getString(str, "deleteNumUnitsFromTransport_onlyWithTags", (String) null), (AnimationSet) null);
        boolean zBooleanValue = iniFile.getBoolean(str, str2 + "startUnloadingTransport", (Boolean) false).booleanValue();
        boolean zBooleanValue2 = iniFile.getBoolean(str, str2 + "forceUnloadTransportNow", (Boolean) false).booleanValue();
        int iIntValue2 = iniFile.b(str, str2 + "forceUnloadTransportNow_onlyOnSlot", (Integer) (-1)).intValue();
        LogicBoolean logicBooleanB = iniFile.b(customUnitConfig, str, str2 + "transportTargetNow", null);
        if (iIntValue2 != -1 && !zBooleanValue2) {
            throw new bo("forceUnloadTransportNow_onlyOnSlot expects forceUnloadTransportNow");
        }
        if (!unitSpawnerA.b() || iIntValue > 0 || zBooleanValue || zBooleanValue2 || logicBooleanB != null) {
            o oVar = new o();
            if (!unitSpawnerA.b()) {
                oVar.addUnitsIntoTransport = unitSpawnerA;
            }
            if (iIntValue > 0) {
                oVar.deleteNumUnitsFromTransport = iIntValue;
                oVar.deleteNumUnitsFromTransport_onlyWithTags = animationSetA;
            }
            oVar.startUnloadingTransport = zBooleanValue;
            oVar.forceUnloadTransportNow = zBooleanValue2;
            oVar.forceUnloadTransportNow_onlyOnSlot = iIntValue2;
            oVar.transportTargetNow = logicBooleanB;
            customActionConfig.ac.add(oVar);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        BaseUnit unit;
        if (this.deleteNumUnitsFromTransport != 0) {
            for (int i2 = 0; i2 < this.deleteNumUnitsFromTransport; i2++) {
                if (customUnit.transportedUnits.size() > 0) {
                    for (int size = customUnit.transportedUnits.size() - 1; size >= 0; size--) {
                        BaseUnit baseUnit2 = (BaseUnit) customUnit.transportedUnits.get(size);
                        if (baseUnit2 == null) {
                            GameEngine.getScaledValue("deleteNumUnitsFromTransport unit==null");
                        } else if (this.deleteNumUnitsFromTransport_onlyWithTags == null || AnimationTag.a(this.deleteNumUnitsFromTransport_onlyWithTags, baseUnit2.getUnitCombatAnimation())) {
                            customUnit.transportedUnits.remove(size);
                            customUnit.unloadTransportedUnit(baseUnit2);
                            if (baseUnit2 != null) {
                                baseUnit2.getUnitAICondition();
                            }
                        }
                    }
                }
            }
        }
        if (this.addUnitsIntoTransport != null) {
            com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
            this.addUnitsIntoTransport.a(mVar, customUnit.team, (BaseUnit) customUnit, false);
            Iterator it = mVar.iterator();
            while (it.hasNext()) {
                BaseUnit baseUnit3 = (BaseUnit) it.next();
                baseUnit3.posX = customUnit.posX;
                baseUnit3.posY = customUnit.posY;
                baseUnit3.posZ = customUnit.posZ;
                customUnit.loadTransportedUnit(baseUnit3);
            }
        }
        if (this.startUnloadingTransport) {
            customUnit.getTransportedUnits();
        }
        if (this.forceUnloadTransportNow) {
            for (int size2 = customUnit.transportedUnits.size() - 1; size2 >= 0; size2--) {
                if (this.forceUnloadTransportNow_onlyOnSlot == -1 || this.forceUnloadTransportNow_onlyOnSlot == size2) {
                    customUnit.canAttackTargetUnit((BaseUnit) customUnit.transportedUnits.get(size2), true, customUnit.transportedUnits.size() % 2 == 0);
                }
            }
        }
        if (this.transportTargetNow != null && (unit = this.transportTargetNow.readUnit(customUnit)) != null && unit.isHighlighted && customUnit.getUnitHeight(unit, true)) {
            customUnit.loadTransportedUnit(customUnit);
            return true;
        }
        return true;
    }
}
