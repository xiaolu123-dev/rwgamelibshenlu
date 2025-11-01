package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.gameFramework.local.Locale;

/* renamed from: com.corrodinggames.rts.game.units.d.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/b.class */
class AirFactoryUpgradeT2 extends PopupQueueAction {
    public AirFactoryUpgradeT2() {
        super(AirFactory.upgradeActionId.getId());
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isHighPriority() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        return "-Allows factory to build Tech 2 units";
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        return Locale.get("gui.actions.upgradeT2", new Object[0]);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: c */
    public int isConfirmed() {
        return UnitTypeEnum.airFactory.getUpgradeCost(2);
    }

    @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
    /* renamed from: K */
    public float getUpgradeProgress() {
        return 4.0E-4f;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
        AirFactory airFactory = (AirFactory) baseUnit;
        if (airFactory.factoryLevel != 1 || airFactory.a(getActionId(), z) > 0) {
            return false;
        }
        return super.drawTooltip(baseUnit, z);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum getUnitType() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: f */
    public ActionDisplayType isAlsoSelected() {
        return ActionDisplayType.upgrade;
    }
}
