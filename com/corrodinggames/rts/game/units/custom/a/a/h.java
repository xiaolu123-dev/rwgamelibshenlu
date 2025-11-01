package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/h.class */
public class h extends CustomAction {

    /* renamed from: a */
    VariableScope.CachedWriter setUnitMemory;

    /* renamed from: b */
    boolean swapCustomTarget1And2;

    /* renamed from: c */
    LogicBoolean setCustomTarget1;

    /* renamed from: d */
    LogicBoolean setCustomTarget2;

    /* renamed from: e */
    VariableScope.MemoryNames shrinkArrays;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        boolean zBooleanValue = iniFile.getBoolean(str, str2 + "swapCustomTarget1And2", (Boolean) false).booleanValue();
        LogicBoolean logicBooleanB = iniFile.b(customUnitConfig, str, str2 + "setCustomTarget1", null);
        LogicBoolean logicBooleanB2 = iniFile.b(customUnitConfig, str, str2 + "setCustomTarget2", null);
        VariableScope.MemoryWriter memoryWriterCreateMemoryWriter = null;
        String string = iniFile.getString(str, str2 + "setUnitMemory", (String) null);
        if (string != null) {
            memoryWriterCreateMemoryWriter = VariableScope.createMemoryWriter(string, customUnitConfig, str, str2 + "setUnitMemory");
        }
        String string2 = iniFile.getString(str, str2 + "shrinkArrays", (String) null);
        VariableScope.MemoryNames memoryNamesCreateMemoryNameList = null;
        if (string2 != null) {
            memoryNamesCreateMemoryNameList = VariableScope.createMemoryNameList(string2, customUnitConfig, null, str, str2 + "shrinkArrays");
            Iterator it = memoryNamesCreateMemoryNameList.names.iterator();
            while (it.hasNext()) {
                VariableScope.VariableName variableName = (VariableScope.VariableName) it.next();
                VariableScope.VariableDefinition variableDefinition = customUnitConfig.r.get(variableName);
                if (variableDefinition == null) {
                    throw new bo("Failed to find defined memory: " + variableName, str, str2 + "shrinkArrays");
                }
                if (!LogicBoolean.ReturnType.isArrayType(variableDefinition.type)) {
                    throw new bo("Memory: " + variableName + " is type: " + variableDefinition.type + " expected an array type", str, str2 + "shrinkArrays");
                }
                if (variableDefinition.type != LogicBoolean.ReturnType.numberArray && variableDefinition.type != LogicBoolean.ReturnType.unitArray) {
                    throw new bo("Memory: " + variableName + " is type: " + variableDefinition.type + " only number and unit arrays are supported by shrinkArrays", str, str2 + "shrinkArrays");
                }
            }
        }
        if (zBooleanValue || logicBooleanB != null || logicBooleanB2 != null || memoryWriterCreateMemoryWriter != null || memoryNamesCreateMemoryNameList != null) {
            h hVar = new h();
            hVar.setUnitMemory = memoryWriterCreateMemoryWriter;
            hVar.swapCustomTarget1And2 = zBooleanValue;
            hVar.setCustomTarget1 = logicBooleanB;
            hVar.setCustomTarget2 = logicBooleanB2;
            hVar.shrinkArrays = memoryNamesCreateMemoryNameList;
            customActionConfig.ac.add(hVar);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        if (this.setUnitMemory != null) {
            this.setUnitMemory.writeToUnit(customUnit);
        }
        if (this.swapCustomTarget1And2) {
            BaseUnit baseUnit2 = customUnit.unitTarget2;
            customUnit.unitTarget2 = customUnit.unitTarget3;
            customUnit.unitTarget3 = baseUnit2;
        }
        if (this.setCustomTarget1 != null) {
            customUnit.unitTarget2 = VariableScope.getSafeUnitReferenceForStorage(this.setCustomTarget1.readUnit(customUnit));
        }
        if (this.setCustomTarget2 != null) {
            customUnit.unitTarget3 = VariableScope.getSafeUnitReferenceForStorage(this.setCustomTarget2.readUnit(customUnit));
        }
        if (this.shrinkArrays != null) {
            a(customUnit, this.shrinkArrays);
            return true;
        }
        return true;
    }

    public static void a(CustomUnit customUnit, VariableScope.MemoryNames memoryNames) {
        if (customUnit.unitVariables == null) {
            return;
        }
        Iterator it = memoryNames.names.iterator();
        while (it.hasNext()) {
            VariableScope.VariableData dataObjectRaw = customUnit.unitVariables.getDataObjectRaw((VariableScope.VariableName) it.next());
            if (dataObjectRaw != null && (dataObjectRaw instanceof VariableScope.VariableDataArray)) {
                ((VariableScope.VariableDataArray) dataObjectRaw).shrink();
            }
        }
    }
}
