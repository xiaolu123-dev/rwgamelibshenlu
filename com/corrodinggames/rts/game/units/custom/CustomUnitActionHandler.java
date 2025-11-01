package com.corrodinggames.rts.game.units.custom;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.custom.u */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/u.class */
public class CustomUnitActionHandler {

    /* renamed from: a */
    com.corrodinggames.rts.gameFramework.utility.m actionNames = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: b */
    com.corrodinggames.rts.gameFramework.utility.m actions;

    /* renamed from: c */
    String actionName;

    /* renamed from: d */
    String actionDescription;

    public void a(CustomUnitConfig customUnitConfig) {
    }

    public void b(CustomUnitConfig customUnitConfig) {
        com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
        Iterator it = this.actionNames.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            AbstractUnitAction abstractUnitActionH = customUnitConfig.h(str);
            if (abstractUnitActionH == null) {
                throw new bo("[" + this.actionDescription + "]" + this.actionName + " Could not find action:" + str + " on unit: " + customUnitConfig.b());
            }
            if (abstractUnitActionH instanceof PopupQueueAction) {
                mVar.add((PopupQueueAction) abstractUnitActionH);
            } else {
                throw new bo("[" + this.actionDescription + "]" + this.actionName + " Action:" + str + " on unit: " + customUnitConfig.b() + " doesn't have the right type");
            }
        }
        this.actions = mVar;
    }

    public void a(CustomUnit customUnit, PointF pointF, BaseUnit baseUnit, int i, int i2) {
        if (this.actions == null) {
            NetworkEngine.g("Action on " + customUnit.r().getUnitTypeDescriptionShort() + " has not been linked");
            return;
        }
        Iterator it = this.actions.iterator();
        while (it.hasNext()) {
            customUnit.a((AbstractUnitAction) it.next(), pointF, baseUnit, i, i2);
        }
    }

    public com.corrodinggames.rts.gameFramework.utility.m a() {
        if (this.actions == null) {
            NetworkEngine.g("Action on [" + this.actionDescription + "]" + this.actionName + " has not been linked");
            return new com.corrodinggames.rts.gameFramework.utility.m();
        }
        return this.actions;
    }

    public void a(CustomUnit customUnit, PointF pointF, BaseUnit baseUnit) {
        if (this.actions == null) {
            NetworkEngine.g("Action on " + customUnit.r().getUnitTypeDescriptionShort() + " has not been linked");
            return;
        }
        Iterator it = this.actions.iterator();
        while (it.hasNext()) {
            customUnit.unitEffectManager.a((PopupQueueAction) ((AbstractUnitAction) it.next()), false, pointF, baseUnit);
        }
    }
}
