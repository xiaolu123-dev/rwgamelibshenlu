package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/a.class */
public class a extends CustomAction {

    /* renamed from: a */
    com.corrodinggames.rts.game.units.custom.e.a resourceAmount;

    /* renamed from: c */
    com.corrodinggames.rts.game.units.custom.e.a addResourceAmount;

    /* renamed from: e */
    com.corrodinggames.rts.game.units.custom.d.c addResourcesWithLogic;

    /* renamed from: f */
    com.corrodinggames.rts.game.units.custom.d.c setResourcesWithLogic;

    /* renamed from: b */
    double resourceSetValue = -1.7976931348623157E308d;

    /* renamed from: d */
    float resourceMultiplyBy = 1.0f;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        com.corrodinggames.rts.game.units.custom.e.a attachmentData = iniFile.getAttachmentData(customUnitConfig, str, str2 + "resourceAmount", (com.corrodinggames.rts.game.units.custom.e.a) null, true);
        if (attachmentData != null) {
            a aVar = new a();
            aVar.resourceAmount = attachmentData;
            aVar.resourceSetValue = iniFile.getDouble(str, str2 + "resourceAmount_setValue", -1.7976931348623157E308d);
            aVar.addResourceAmount = iniFile.getAttachmentData(customUnitConfig, str, str2 + "resourceAmount_addOtherResource", (com.corrodinggames.rts.game.units.custom.e.a) null, true);
            aVar.resourceMultiplyBy = iniFile.getFloat(str, str2 + "resourceAmount_multiplyBy", Float.valueOf(1.0f)).floatValue();
            customActionConfig.ac.add(aVar);
        }
        com.corrodinggames.rts.game.units.custom.d.c cVarA = com.corrodinggames.rts.game.units.custom.d.c.a(customUnitConfig, iniFile, str, str2 + "addResourcesWithLogic", null);
        com.corrodinggames.rts.game.units.custom.d.c cVarA2 = com.corrodinggames.rts.game.units.custom.d.c.a(customUnitConfig, iniFile, str, str2 + "setResourcesWithLogic", null);
        if (cVarA != null || cVarA2 != null) {
            a aVar2 = new a();
            aVar2.setResourcesWithLogic = cVarA2;
            aVar2.addResourcesWithLogic = cVarA;
            customActionConfig.ac.add(aVar2);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        double dA;
        if (this.resourceAmount != null) {
            if (this.resourceSetValue != -1.7976931348623157E308d) {
                dA = this.resourceSetValue;
            } else {
                dA = this.resourceAmount.a(customUnit);
            }
            if (this.addResourceAmount != null) {
                dA += this.addResourceAmount.a(customUnit);
            }
            this.resourceAmount.a(customUnit, dA * this.resourceMultiplyBy);
        }
        if (this.setResourcesWithLogic != null) {
            this.setResourcesWithLogic.d(customUnit);
        }
        if (this.addResourcesWithLogic != null) {
            this.addResourcesWithLogic.e(customUnit);
            return true;
        }
        return true;
    }
}
