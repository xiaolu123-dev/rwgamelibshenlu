package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.af;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/i.class */
public class i extends CustomAction {

    /* renamed from: a */
    VariableScope.MemoryWriter sendMessageWithData;

    /* renamed from: b */
    LogicBoolean sendMessageTo;

    /* renamed from: c */
    AnimationSet sendMessageWithTags;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        LogicBoolean logicBooleanB = iniFile.b(customUnitConfig, str, str2 + "sendMessageTo", null);
        VariableScope.MemoryWriter memoryWriterCreateGenericKeyValueWriter = null;
        String string = iniFile.getString(str, str2 + "sendMessageWithData", (String) null);
        if (string != null) {
            memoryWriterCreateGenericKeyValueWriter = VariableScope.createGenericKeyValueWriter(string, customUnitConfig, str, str2 + "sendMessageWithData");
        }
        AnimationSet animationSet = iniFile.getAnimationSet(customUnitConfig, str, str2 + "sendMessageWithTags", (AnimationSet) null);
        if (logicBooleanB != null) {
            i iVar = new i();
            iVar.sendMessageTo = logicBooleanB;
            iVar.sendMessageWithData = memoryWriterCreateGenericKeyValueWriter;
            iVar.sendMessageWithTags = animationSet;
            customActionConfig.ac.add(iVar);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        BaseUnit unit;
        if (this.sendMessageTo != null && (unit = this.sendMessageTo.readUnit(customUnit)) != null) {
            VariableScope variableScope = null;
            if (this.sendMessageWithData != null) {
                variableScope = new VariableScope();
                this.sendMessageWithData.writeToMemory(variableScope, customUnit);
            }
            unit.a(af.newMessage, customUnit, this.sendMessageWithTags, variableScope);
            return true;
        }
        return true;
    }
}
