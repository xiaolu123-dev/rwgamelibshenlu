package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.f.GameUI;
import com.corrodinggames.rts.gameFramework.local.Locale;

/* renamed from: com.corrodinggames.rts.game.units.a.m */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/m.class */
public class ReclaimTargetAction extends AbstractUnitAction {
    boolean a;

    public ReclaimTargetAction(boolean z) {
        super("c_2");
        this.a = z;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        if (!this.a) {
            return Locale.get("gui.actions.reclaimBuildingTarget.description", new Object[0]);
        }
        return Locale.get("gui.actions.reclaimTarget.description", new Object[0]);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        if (!this.a) {
            return Locale.get("gui.actions.reclaimBuildingTarget", new Object[0]);
        }
        return Locale.get("gui.actions.reclaimTarget", new Object[0]);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: c */
    public int isConfirmed() {
        return 0;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public int isActive(BaseUnit baseUnit, boolean z) {
        return -1;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum getUnitType() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public ActionType e() {
        return ActionType.reclaimTarget;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: f */
    public ActionDisplayType isAlsoSelected() {
        return ActionDisplayType.action;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isHighPriority() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: h */
    public boolean getIconForUnit() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: o */
    public boolean isAvailableAndVisible(BaseUnit baseUnit) {
        if (baseUnit != null && !this.a) {
            return baseUnit.isBuildingLocked();
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: l */
    public float getBuildSpeed() {
        if (!GameUI.bP) {
            return 0.6f;
        }
        return 1.0f;
    }
}
