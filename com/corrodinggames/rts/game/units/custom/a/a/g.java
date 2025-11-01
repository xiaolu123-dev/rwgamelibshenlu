package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/g.class */
public class g extends CustomAction {

    /* renamed from: a */
    com.corrodinggames.rts.game.units.custom.e.a convertResourceFrom;

    /* renamed from: b */
    com.corrodinggames.rts.game.units.custom.e.a convertResourceTo;

    /* renamed from: c */
    double convertResourceMinAmount;

    /* renamed from: d */
    double convertResourceMaxAmount;

    /* renamed from: e */
    float convertResourceMultiplyAmountBy;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        com.corrodinggames.rts.game.units.custom.e.a attachmentData = iniFile.getAttachmentData(customUnitConfig, str, "convertResource_from", (com.corrodinggames.rts.game.units.custom.e.a) null, true);
        com.corrodinggames.rts.game.units.custom.e.a attachmentData2 = iniFile.getAttachmentData(customUnitConfig, str, "convertResource_to", (com.corrodinggames.rts.game.units.custom.e.a) null, true);
        if ((attachmentData != null || attachmentData2 != null) && (attachmentData == null || attachmentData2 == null)) {
            throw new bo("[" + str + "] Both convertResource_from and convertResource_to are required together");
        }
        if (attachmentData != null && attachmentData2 != null) {
            g gVar = new g();
            gVar.convertResourceFrom = attachmentData;
            gVar.convertResourceTo = attachmentData2;
            gVar.convertResourceMinAmount = iniFile.getDouble(str, "convertResource_minAmount", 0.0d);
            gVar.convertResourceMaxAmount = iniFile.j(str, "convertResource_maxAmount");
            if (gVar.convertResourceMinAmount < 0.0d) {
                throw new bo("[" + str + "] convertResource_minAmount cannot be < 0");
            }
            if (gVar.convertResourceMaxAmount < 0.0d) {
                throw new bo("[" + str + "] convertResource_maxAmount cannot be < 0");
            }
            if (gVar.convertResourceMaxAmount < gVar.convertResourceMinAmount) {
                throw new bo("[" + str + "] convertResource_maxAmount cannot be < convertResource_minAmount");
            }
            gVar.convertResourceMultiplyAmountBy = iniFile.getFloat(str, "convertResource_multiplyAmountBy", Float.valueOf(1.0f)).floatValue();
            customActionConfig.ac.add(gVar);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        double dA = this.convertResourceFrom.a(customUnit);
        if (dA > this.convertResourceMinAmount) {
            double dMin = Utility.min(dA, this.convertResourceMaxAmount);
            this.convertResourceFrom.b(customUnit, -dMin);
            this.convertResourceTo.b(customUnit, dMin * this.convertResourceMultiplyAmountBy);
            return true;
        }
        return true;
    }
}
