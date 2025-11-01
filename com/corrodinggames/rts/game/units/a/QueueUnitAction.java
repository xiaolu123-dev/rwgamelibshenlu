package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.gameFramework.f.GameInterfaceRenderer;

/* renamed from: com.corrodinggames.rts.game.units.a.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/l.class */
public class QueueUnitAction extends PopupQueueAction {
    UnitType a;

    public QueueUnitAction(UnitType unitType) {
        this(unitType, -999.0f);
    }

    public QueueUnitAction(UnitType unitType, float f) {
        super("u_" + unitType.getUnitTypeDescriptionString());
        UnitType unitTypeC = CustomUnitConfig.c(unitType);
        if (unitTypeC != null) {
            unitType = unitTypeC;
            canAfford("u_" + unitType.getUnitTypeDescriptionString());
        }
        this.sortOrder = f;
        this.a = unitType;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        return this.a.getUnitDescription() + "\n\n" + GameInterfaceRenderer.a(BaseUnit.canAttack(this.a), false, false, true);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        return this.a.getUnitName();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: c */
    public int isConfirmed() {
        return getDisplayText().a();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: B */
    public com.corrodinggames.rts.game.units.custom.d.b getDisplayText() {
        com.corrodinggames.rts.game.units.custom.d.b bVarA = this.unitAction.a();
        if (bVarA != null) {
            return bVarA;
        }
        return this.a.getUnitTypeIcon();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: r_ */
    public com.corrodinggames.rts.game.units.custom.d.b getAdditionalCost() {
        com.corrodinggames.rts.game.units.custom.d.b bVarB = this.unitAction.b();
        if (bVarB != null) {
            return bVarB;
        }
        return this.a.loadResources();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: i */
    public UnitType getUnitType() {
        return this.a;
    }

    @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
    /* renamed from: K */
    public float getUpgradeProgress() {
        return this.a.D();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: f */
    public ActionDisplayType isAlsoSelected() {
        return ActionDisplayType.queueUnit;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: n_ */
    public boolean isQueuable() {
        return !this.a.C();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isNotAvailable(BaseUnit baseUnit) {
        if (getUnitType().isGlobalUnit()) {
            return true;
        }
        return super.isNotAvailable(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isHighPriority() {
        return true;
    }
}
