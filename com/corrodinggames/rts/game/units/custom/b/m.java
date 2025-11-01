package com.corrodinggames.rts.game.units.custom.b;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.WrapperUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.UnitSpawner;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.f.an;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/b/m.class */
public final class m extends a {
    public static final m a = new m();

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile) {
        com.corrodinggames.rts.gameFramework.utility.m mVarE = iniFile.e("attachment_");
        if (mVarE.size() > 0) {
            customUnitConfig.a(a);
            short s = 0;
            Iterator it = mVarE.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String strSubstring = str.substring("attachment_".length());
                n nVar = new n();
                a(nVar, customUnitConfig, iniFile, str, strSubstring);
                nVar.b = strSubstring;
                nVar.a = s;
                s = (short) (s + 1);
                customUnitConfig.energyCanTransferToOtherUnits.add(nVar);
            }
        }
    }

    public static void a(n nVar, CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2) throws bo {
        nVar.c = iniFile.i(str, "x");
        nVar.d = iniFile.i(str, "y");
        nVar.e = iniFile.getFloat(str, "height", Float.valueOf(nVar.e)).floatValue();
        nVar.i = iniFile.getBoolean(str, "lockDir", Boolean.valueOf(nVar.i)).booleanValue();
        nVar.j = iniFile.getBoolean(str, "redirectDamageToParent", Boolean.valueOf(nVar.j)).booleanValue();
        nVar.k = iniFile.getBoolean(str, "redirectDamageToParent_shieldOnly", Boolean.valueOf(nVar.k)).booleanValue();
        if (!nVar.j && nVar.k) {
            throw new bo("[" + str + "] redirectDamageToParent_shieldOnly requires redirectDamageToParent");
        }
        nVar.l = iniFile.getBoolean(str, "canBeAttackedAndDamaged", Boolean.valueOf(nVar.l)).booleanValue();
        nVar.m = iniFile.getBoolean(str, "isUnselectable", Boolean.valueOf(nVar.m)).booleanValue();
        nVar.n = iniFile.getBoolean(str, "isUnselectableAsTarget", Boolean.valueOf(nVar.m)).booleanValue();
        nVar.o = iniFile.getBoolean(str, "isVisible", Boolean.valueOf(nVar.o)).booleanValue();
        nVar.p = iniFile.getBoolean(str, "showMiniHp", Boolean.valueOf(nVar.p)).booleanValue();
        nVar.q = iniFile.getBoolean(str, "hideHp", Boolean.valueOf(nVar.q)).booleanValue();
        nVar.N = iniFile.getLogicBoolean(customUnitConfig, str, "showAllActionsFrom", (LogicBoolean) null);
        if (LogicBoolean.isStaticFalse(nVar.N)) {
            nVar.N = null;
        }
        Float f = iniFile.getFloat(str, "idleDir", (Float) null);
        Float f2 = iniFile.getFloat(str, "idleDirReversing", (Float) null);
        if (f != null) {
            nVar.f = f.floatValue();
            nVar.g = f.floatValue();
        }
        if (f2 != null) {
            nVar.g = f2.floatValue();
        } else {
            nVar.g = nVar.f;
        }
        nVar.h = iniFile.getBoolean(str, "resetRotationWhenNotAttacking", (Boolean) false).booleanValue();
        nVar.r = iniFile.getBoolean(str, "rotateWithParent", Boolean.valueOf(nVar.r)).booleanValue();
        nVar.s = iniFile.getBoolean(str, "lockLegMovement", Boolean.valueOf(nVar.s)).booleanValue();
        nVar.t = iniFile.getBoolean(str, "freezeLegMovement", Boolean.valueOf(nVar.t)).booleanValue();
        nVar.u = iniFile.getBoolean(str, "lockRotation", Boolean.valueOf(nVar.u)).booleanValue();
        if (nVar.u && nVar.h) {
            throw new bo("[" + str + "] Cannot use lockRotation and resetRotationWhenIdle at same time");
        }
        nVar.v = iniFile.getBoolean(str, "keepAliveWhenParentDies", Boolean.valueOf(nVar.v)).booleanValue();
        nVar.w = UnitSpawner.b(customUnitConfig, iniFile, str, "onCreateSpawnUnitOf");
        if (nVar.w.b()) {
            nVar.w = null;
        }
        nVar.x = iniFile.getBoolean(str, "createIncompleteIfParentIs", Boolean.valueOf(nVar.x)).booleanValue();
        nVar.y = iniFile.getBoolean(str, "onConvertKeepExistingUnitInSameSlot", Boolean.valueOf(nVar.y)).booleanValue();
        nVar.z = iniFile.getBoolean(str, "onParentTeamChangeKeepCurrentTeam", Boolean.valueOf(nVar.z)).booleanValue();
        nVar.B = iniFile.getBoolean(str, "setDrawLayerOnBottom", Boolean.valueOf(nVar.B)).booleanValue();
        if (nVar.B) {
            nVar.A = false;
        }
        nVar.A = iniFile.getBoolean(str, "setDrawLayerOnTop", Boolean.valueOf(nVar.A)).booleanValue();
        if (nVar.A && nVar.B) {
            throw new bo("[" + str + "] Cannot use setDrawLayerOnTop and setDrawLayerOnBottom at same time");
        }
        nVar.D = iniFile.getBoolean(str, "addTransportedUnits", Boolean.valueOf(nVar.D)).booleanValue();
        nVar.E = iniFile.getBoolean(str, "unloadInCurrentPosition", Boolean.valueOf(nVar.E)).booleanValue();
        nVar.F = iniFile.getBoolean(str, "smoothlyBlendPositionWhenExistingUnitAdded", Boolean.valueOf(nVar.F)).booleanValue();
        if (nVar.F) {
            nVar.G = 500.0f;
        } else {
            nVar.G = 0.0f;
        }
        nVar.H = iniFile.getBoolean(str, "deattachIfWantingToMove", Boolean.valueOf(nVar.H)).booleanValue();
        nVar.I = iniFile.getBoolean(str, "hidden", Boolean.valueOf(nVar.I)).booleanValue();
        nVar.J = iniFile.getBoolean(str, "prioritizeParentsMainTarget", Boolean.valueOf(nVar.J)).booleanValue();
        nVar.K = iniFile.getBoolean(str, "onlyAttackParentsMainTarget", Boolean.valueOf(nVar.K)).booleanValue();
        nVar.L = iniFile.getBoolean(str, "alwaysAllowedToAttackParentsMainTarget", Boolean.valueOf(nVar.L)).booleanValue();
        nVar.M = iniFile.getBoolean(str, "canAttack", Boolean.valueOf(nVar.M)).booleanValue();
        nVar.O = iniFile.getBoolean(str, "keepWaypointsNeedingMovement", Boolean.valueOf(nVar.O)).booleanValue();
        if (nVar.D) {
            customUnitConfig.maxTransportingUnits = true;
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void a(CustomUnit customUnit, float f) {
        b(customUnit, f);
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void b(CustomUnit customUnit, float f) {
        float f2;
        GameEngine gameEngine = GameEngine.getInstance();
        CustomUnitConfig customUnitConfig = customUnit.unitConfig;
        com.corrodinggames.rts.gameFramework.utility.m mVar = customUnitConfig.energyCanTransferToOtherUnits;
        if (mVar.a == 0) {
            return;
        }
        if (customUnitConfig.maxTransportingUnits) {
            Object[] objArrA = mVar.a();
            for (int i = 0; i < mVar.a; i++) {
                n nVar = (n) objArrA[i];
                if (nVar.D && customUnit.transportedUnits.a > 0 && a(customUnit, nVar) == null) {
                    Iterator it = customUnit.transportedUnits.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            BaseUnit baseUnit = (BaseUnit) it.next();
                            if ((baseUnit instanceof UnitEntity) && baseUnit.parentEntity == null && customUnit.a((UnitEntity) baseUnit, nVar)) {
                                baseUnit.unitTransportTarget = null;
                                break;
                            }
                        }
                    }
                }
            }
        }
        com.corrodinggames.rts.gameFramework.utility.m mVar2 = customUnit.C;
        if (mVar2 == null) {
            return;
        }
        float f3 = customUnit.rotationSpeed - customUnit.D;
        customUnit.D = customUnit.rotationSpeed;
        Object[] objArrA2 = mVar2.a();
        for (int i2 = mVar2.a - 1; i2 >= 0; i2--) {
            UnitEntity unitEntity = (UnitEntity) objArrA2[i2];
            if (unitEntity != null) {
                if (unitEntity.isDestroyed) {
                    unitEntity.bx();
                    objArrA2[i2] = null;
                } else {
                    if (customUnit.unitTransportTarget != null) {
                        if (unitEntity.unitTransportTarget == null) {
                            unitEntity.unitTransportTarget = customUnit.unitTransportTarget;
                            gameEngine.gameUI.deselectUnit(unitEntity);
                        }
                    } else if (unitEntity.unitTransportTarget != null && unitEntity.unitTransportTarget != customUnit) {
                        unitEntity.unitTransportTarget = null;
                    }
                    n nVar2 = (n) mVar.get(i2);
                    float fFastCos = Utility.fastCos(customUnit.rotationSpeed);
                    float fFastSin = Utility.fastSin(customUnit.rotationSpeed);
                    float f4 = (fFastCos * nVar2.d) - (fFastSin * nVar2.c);
                    float f5 = (fFastSin * nVar2.d) + (fFastCos * nVar2.c);
                    float f6 = f4 + customUnit.posX;
                    float f7 = f5 + customUnit.posY;
                    float f8 = customUnit.posZ + nVar2.e;
                    if (y.b(unitEntity.unitTransportCapacity, (int) nVar2.G)) {
                        unitEntity.posX += (f6 - unitEntity.posX) * 0.05f;
                        unitEntity.posY += (f7 - unitEntity.posY) * 0.05f;
                        unitEntity.posZ += (f8 - unitEntity.posZ) * 0.05f;
                    } else {
                        unitEntity.posX = f6;
                        unitEntity.posY = f7;
                        unitEntity.posZ = f8;
                    }
                    if (unitEntity.deceleration < 1.0f && nVar2.x) {
                        unitEntity.r(customUnit.deceleration);
                        unitEntity.movementAngle = customUnit.deceleration;
                    }
                    if (nVar2.A) {
                        if (unitEntity.em <= customUnit.em) {
                            int i3 = 0;
                            if (unitEntity instanceof CustomUnit) {
                                i3 = ((CustomUnit) unitEntity).unitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic;
                            }
                            unitEntity.em = customUnit.em;
                            unitEntity.en = customUnit.en + 1 + i3;
                        }
                    } else if (nVar2.B && unitEntity.em >= customUnit.em) {
                        unitEntity.em = customUnit.em;
                        unitEntity.en = customUnit.en - 1;
                    }
                    if (customUnit.isRotating) {
                        f2 = customUnit.rotationSpeed + nVar2.g;
                    } else {
                        f2 = customUnit.rotationSpeed + nVar2.f;
                    }
                    if (!unitEntity.isBuildingLocked()) {
                        if (nVar2.u) {
                            unitEntity.h(f2);
                        } else {
                            if (f3 != 0.0f && nVar2.r) {
                                unitEntity.i(f3);
                            }
                            if (nVar2.h && unitEntity.attackTarget == null) {
                                unitEntity.c(f, f2);
                            }
                        }
                    }
                    if (nVar2.K) {
                        unitEntity.attackTarget = customUnit.attackTarget;
                        unitEntity.turretRotation = 5.0f;
                    }
                    if (nVar2.L && unitEntity.attackTarget == null) {
                        unitEntity.attackTarget = customUnit.attackTarget;
                    }
                    if (nVar2.J && customUnit.attackTarget != null && unitEntity.attackTarget != customUnit.attackTarget) {
                        boolean z = false;
                        if (nVar2.L) {
                            z = true;
                        }
                        if (unitEntity.a(customUnit.attackTarget, z)) {
                            unitEntity.attackTarget = customUnit.attackTarget;
                            unitEntity.turretRotation = 5.0f;
                        }
                    }
                    if (unitEntity instanceof CustomUnit) {
                        CustomUnit customUnit2 = (CustomUnit) unitEntity;
                        if (nVar2.s) {
                            customUnit2.dP = customUnit2.posX;
                            customUnit2.dP = customUnit2.posY;
                            customUnit2.dR = customUnit2.posZ;
                        }
                    }
                }
            }
        }
    }

    public void a(CustomUnit customUnit, boolean z) {
        com.corrodinggames.rts.gameFramework.utility.m mVar = customUnit.C;
        if (mVar == null) {
            return;
        }
        com.corrodinggames.rts.gameFramework.utility.m mVar2 = customUnit.unitConfig.energyCanTransferToOtherUnits;
        Object[] objArrA = mVar.a();
        for (int i = mVar.a - 1; i >= 0; i--) {
            UnitEntity unitEntity = (UnitEntity) objArrA[i];
            if (unitEntity != null) {
                n nVar = (n) mVar2.get(i);
                unitEntity.bx();
                objArrA[i] = null;
                if (z && !nVar.v) {
                    unitEntity.getUnitAICondition();
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void b(CustomUnit customUnit) {
        a(customUnit, true);
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void c(CustomUnit customUnit) {
        a(customUnit, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bf  */
    @Override // com.corrodinggames.rts.game.units.custom.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.corrodinggames.rts.game.units.custom.CustomUnit r7) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.units.custom.b.m.a(com.corrodinggames.rts.game.units.custom.j):void");
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void a(CustomUnit customUnit, CustomUnitConfig customUnitConfig) {
        com.corrodinggames.rts.gameFramework.utility.m mVar = customUnit.C;
        com.corrodinggames.rts.gameFramework.utility.m mVar2 = customUnit.unitConfig.energyCanTransferToOtherUnits;
        if (mVar2.size() == 0) {
            customUnit.C = null;
            return;
        }
        if (mVar == null) {
            return;
        }
        for (int size = mVar.size() - 1; size >= 0; size--) {
            UnitEntity unitEntity = (UnitEntity) mVar.get(size);
            if (unitEntity != null && size >= mVar2.size()) {
                unitEntity.getUnitAICondition();
                mVar.remove(size);
            }
        }
        for (int size2 = mVar.size() - 1; size2 >= 0; size2--) {
            UnitEntity unitEntity2 = (UnitEntity) mVar.get(size2);
            if (unitEntity2 != null) {
                unitEntity2.attachmentData = (n) mVar2.get(size2);
            }
        }
    }

    public static n a(CustomUnit customUnit, short s) {
        com.corrodinggames.rts.gameFramework.utility.m mVar = customUnit.unitConfig.energyCanTransferToOtherUnits;
        if (mVar.a <= s) {
            return null;
        }
        return (n) mVar.get(s);
    }

    public static UnitEntity a(CustomUnit customUnit, n nVar) {
        short s;
        com.corrodinggames.rts.gameFramework.utility.m mVar = customUnit.C;
        if (mVar == null || mVar.a <= (s = nVar.a)) {
            return null;
        }
        return (UnitEntity) mVar.get(s);
    }

    public static boolean a(CustomUnit customUnit, n nVar, UnitEntity unitEntity) {
        CustomUnitConfig customUnitConfig = customUnit.unitConfig;
        short s = nVar.a;
        if (customUnitConfig.energyCanTransferToOtherUnits.a <= s && unitEntity != null) {
            GameEngine.getScaledValue("setAttachedUnitLookup: slot:" + ((int) s) + " larger than max slot size:" + customUnitConfig.energyCanTransferToOtherUnits.a);
            return false;
        }
        if (customUnit.C == null) {
            customUnit.C = new com.corrodinggames.rts.gameFramework.utility.m();
        }
        com.corrodinggames.rts.gameFramework.utility.m mVar = customUnit.C;
        if (mVar.size() == 0) {
            customUnit.D = customUnit.rotationSpeed;
        }
        if (unitEntity == null && s >= mVar.size()) {
            return true;
        }
        while (mVar.size() <= s) {
            mVar.add(null);
        }
        mVar.set(s, unitEntity);
        return true;
    }

    public static void a(CustomUnit customUnit, com.corrodinggames.rts.gameFramework.utility.m mVar, boolean z) {
        n nVarDn;
        boolean zA;
        com.corrodinggames.rts.gameFramework.utility.m mVar2 = customUnit.C;
        if (mVar2 != null) {
            Iterator it = mVar2.iterator();
            while (it.hasNext()) {
                BaseUnit baseUnit = (BaseUnit) it.next();
                if (baseUnit != null && (baseUnit instanceof UnitEntity) && (nVarDn = baseUnit.dn()) != null && nVarDn.N != null) {
                    Iterator it2 = baseUnit.getAvailableActions().iterator();
                    while (it2.hasNext()) {
                        AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it2.next();
                        if (z) {
                            zA = an.a(nVarDn.N, customUnit);
                        } else {
                            zA = nVarDn.N.read(customUnit);
                        }
                        if (zA) {
                            mVar.add(new WrapperUnitAction(abstractUnitAction, (UnitEntity) baseUnit, abstractUnitAction.getActionId()));
                        }
                    }
                }
            }
        }
    }
}
