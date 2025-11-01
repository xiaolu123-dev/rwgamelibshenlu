package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;
import com.corrodinggames.rts.game.units.d.Projectile;

/* renamed from: com.corrodinggames.rts.game.units.a.w */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/w.class */
public abstract class PopupQueueAction extends AbstractUnitAction {
    public PopupQueueAction(int i) {
        super(i);
    }

    public PopupQueueAction(String str) {
        super(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public int isActive(BaseUnit baseUnit, boolean z) {
        if (!(baseUnit instanceof FactoryQueueInterface)) {
            return 99;
        }
        return ((FactoryQueueInterface) baseUnit).a(getActionId(), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: p */
    public float getProgress(BaseUnit baseUnit) {
        Projectile projectileDw;
        if (!(baseUnit instanceof FactoryQueueInterface) || (projectileDw = ((FactoryQueueInterface) baseUnit).dw()) == null || !isAvailableForUnit(projectileDw.j)) {
            return -1.0f;
        }
        float f = projectileDw.m;
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f > 1.0f) {
            return 1.0f;
        }
        return f;
    }

    /* renamed from: K */
    public float getUpgradeProgress() {
        return 0.01f;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: u */
    public boolean isGuiBlinking() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public ActionType e() {
        return ActionType.popupQueue;
    }
}
