package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.TransportUnitInterface;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.UnitSpawner;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/e.class */
public class e extends CustomAction {

    /* renamed from: a */
    public UnitSpawner addNewUnits;

    /* renamed from: b */
    public ArrayList onlyOnSlots;

    /* renamed from: c */
    public int deleteNumUnits;

    /* renamed from: d */
    public boolean disconnect;

    /* renamed from: e */
    public boolean unload;

    /* renamed from: f */
    public boolean disconnectFromParent;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        UnitSpawner unitSpawnerA = UnitSpawner.a(customUnitConfig, iniFile, str, str2 + "attachments_addNewUnits");
        int iIntValue = iniFile.b(str, str2 + "attachments_deleteNumUnits", (Integer) 0).intValue();
        boolean zBooleanValue = iniFile.getBoolean(str, str2 + "attachments_disconnect", (Boolean) false).booleanValue();
        boolean zBooleanValue2 = iniFile.getBoolean(str, str2 + "attachments_unload", (Boolean) false).booleanValue();
        boolean zBooleanValue3 = iniFile.getBoolean(str, str2 + "disconnectFromParent", (Boolean) false).booleanValue();
        if (!unitSpawnerA.b() || iIntValue != 0 || zBooleanValue3 || zBooleanValue || zBooleanValue2) {
            e eVar = new e();
            eVar.addNewUnits = unitSpawnerA;
            String string = iniFile.getString(str, "attachments_onlyOnSlots", (String) null);
            if (string != null) {
                for (String str4 : string.split(",")) {
                    String strTrim = str4.trim();
                    if (!strTrim.equals(VariableScope.nullOrMissingString)) {
                        com.corrodinggames.rts.game.units.custom.b.n nVarI = customUnitConfig.i(strTrim);
                        if (eVar.onlyOnSlots == null) {
                            eVar.onlyOnSlots = new ArrayList();
                        }
                        if (nVarI == null) {
                            throw new bo("[" + str + "]attachments_onlyOnSlots: Could not find attachment slot with name: " + strTrim);
                        }
                        eVar.onlyOnSlots.add(nVarI);
                    }
                }
            }
            eVar.deleteNumUnits = iIntValue;
            eVar.disconnectFromParent = zBooleanValue3;
            eVar.disconnect = zBooleanValue;
            eVar.unload = zBooleanValue2;
            customActionConfig.ac.add(eVar);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        if ((this.disconnect || this.unload) && customUnit.C != null && customUnit.C.size() > 0) {
            int size = customUnit.C.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                BaseUnit baseUnit2 = (BaseUnit) customUnit.C.get(size);
                if (baseUnit2 != null) {
                    if (this.onlyOnSlots != null) {
                        boolean z = false;
                        Iterator it = this.onlyOnSlots.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (((com.corrodinggames.rts.game.units.custom.b.n) it.next()).a() == size) {
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            continue;
                        }
                    }
                    if (!(baseUnit2 instanceof UnitEntity)) {
                        GameEngine.logInfo("Failed to deattach unit:" + baseUnit2.r().getUnitTypeDescriptionShort() + " is not an OrderableUnit");
                    } else {
                        UnitEntity unitEntity = (UnitEntity) baseUnit2;
                        if (this.unload) {
                            customUnit.canAttackTargetUnit((BaseUnit) unitEntity, true, customUnit.transportedUnits.size() % 2 == 0);
                        } else {
                            unitEntity.bx();
                        }
                    }
                }
                size--;
            }
        }
        if (this.deleteNumUnits != 0) {
            for (int i2 = 0; i2 < this.deleteNumUnits; i2++) {
                if (customUnit.C != null && customUnit.C.size() > 0) {
                    for (int size2 = customUnit.C.size() - 1; size2 >= 0; size2--) {
                        BaseUnit baseUnit3 = (BaseUnit) customUnit.C.get(size2);
                        if (baseUnit3 != null) {
                            if (this.onlyOnSlots != null) {
                                boolean z2 = false;
                                Iterator it2 = this.onlyOnSlots.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    if (((com.corrodinggames.rts.game.units.custom.b.n) it2.next()).a() == size2) {
                                        z2 = true;
                                        break;
                                    }
                                }
                                if (!z2) {
                                }
                            }
                            baseUnit3.getUnitAICondition();
                            break;
                        }
                    }
                }
            }
        }
        if (this.addNewUnits != null) {
            com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
            this.addNewUnits.a(mVar, customUnit.team, (BaseUnit) customUnit, true);
            Iterator it3 = mVar.iterator();
            while (it3.hasNext()) {
                BaseUnit baseUnit4 = (BaseUnit) it3.next();
                boolean z3 = false;
                if (!(baseUnit4 instanceof UnitEntity)) {
                    GameEngine.logInfo("Failed to attach unit:" + baseUnit4.r().getUnitTypeDescriptionShort() + " is not an OrderableUnit");
                } else {
                    UnitEntity unitEntity2 = (UnitEntity) baseUnit4;
                    if (this.onlyOnSlots != null) {
                        Iterator it4 = this.onlyOnSlots.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            com.corrodinggames.rts.game.units.custom.b.n nVar = (com.corrodinggames.rts.game.units.custom.b.n) it4.next();
                            if (customUnit.a(nVar) == null && customUnit.a(unitEntity2, nVar)) {
                                unitEntity2.unitTransportCapacity = -9999;
                                z3 = true;
                                break;
                            }
                        }
                    } else {
                        Iterator it5 = customUnit.unitConfig.energyCanTransferToOtherUnits.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                break;
                            }
                            com.corrodinggames.rts.game.units.custom.b.n nVar2 = (com.corrodinggames.rts.game.units.custom.b.n) it5.next();
                            if (customUnit.a(nVar2) == null && customUnit.a(unitEntity2, nVar2)) {
                                unitEntity2.unitTransportCapacity = -9999;
                                z3 = true;
                                break;
                            }
                        }
                    }
                    if (!z3) {
                        unitEntity2.renderUnit();
                    }
                }
            }
        }
        if (this.disconnectFromParent) {
            if (customUnit.parentEntity != null) {
                customUnit.bx();
            }
            if (customUnit.unitTransportTarget != null) {
                if (customUnit.unitTransportTarget instanceof TransportUnitInterface) {
                    ((TransportUnitInterface) customUnit.unitTransportTarget).e(customUnit);
                    return true;
                }
                GameEngine.getGameContext("transportedBy is not a TransportInterface");
                customUnit.unitTransportTarget = null;
                return true;
            }
            return true;
        }
        return true;
    }
}
