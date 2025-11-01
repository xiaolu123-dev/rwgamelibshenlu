package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.f.GameInterfaceRenderer;

/* renamed from: com.corrodinggames.rts.game.units.a.v */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/v.class */
public class PlaceBuildingAction extends AbstractUnitAction {
    UnitType a;
    int b;

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        PlaceBuildingAction placeBuildingAction = (PlaceBuildingAction) obj;
        if (this.b != placeBuildingAction.b || this.a != placeBuildingAction.a) {
            return false;
        }
        return super.equals(obj);
    }

    public PlaceBuildingAction(UnitType unitType) {
        this(unitType, 1, null);
    }

    public PlaceBuildingAction(UnitType unitType, int i, Integer num) {
        super("b_" + unitType.getUnitTypeDescriptionString());
        this.b = 1;
        UnitType unitTypeC = CustomUnitConfig.c(unitType);
        if (unitTypeC != null) {
            unitType = unitTypeC;
            canAfford("b_" + unitType.getUnitTypeDescriptionString());
        }
        if (i != 1) {
            canAfford(getActionId() + "_" + i);
        }
        this.a = unitType;
        this.b = i;
        if (num != null) {
            this.sortOrder = num.intValue();
        }
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: i */
    public UnitType getUnitType() {
        return this.a;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: y */
    public UnitType getAttachedUnitType() {
        return this.a;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: t */
    public int getQueueSize() {
        return this.b;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        String unitDescription = getUnitType().getUnitDescription();
        BaseUnit baseUnitCanAttack = BaseUnit.canAttack(getUnitType());
        if (this.b != 1 && (baseUnitCanAttack instanceof UnitEntity)) {
            ((UnitEntity) baseUnitCanAttack).setFactoryLevel(this.b);
        }
        String str = unitDescription + "\n\n" + GameInterfaceRenderer.a(baseUnitCanAttack, false, false, true);
        if (this.b != 1 && (baseUnitCanAttack instanceof UnitEntity)) {
            ((UnitEntity) baseUnitCanAttack).setFactoryLevel(1);
        }
        return str;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        UnitType unitType = getUnitType();
        String unitName = getUnitType().getUnitName();
        if (!(unitType instanceof CustomUnitConfig)) {
            if (getQueueSize() == 2) {
                unitName = unitName + " T-2";
            }
            if (getQueueSize() == 3) {
                unitName = unitName + " T-3";
            }
        }
        return unitName;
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
        return getUnitType().getUnitTypeDescription(getQueueSize());
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: r_ */
    public com.corrodinggames.rts.game.units.custom.d.b getAdditionalCost() {
        com.corrodinggames.rts.game.units.custom.d.b bVarB = this.unitAction.b();
        if (bVarB != null) {
            return bVarB;
        }
        return getUnitType().loadResources();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public int isActive(BaseUnit baseUnit, boolean z) {
        return -1;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public ActionType e() {
        return ActionType.placeBuilding;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: f */
    public ActionDisplayType isAlsoSelected() {
        return ActionDisplayType.building;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: n_ */
    public boolean isQueuable() {
        return !getUnitType().C();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isNotAvailable(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (((getUnitType() == UnitTypeEnum.AntiNukeLaucher || getUnitType() == UnitTypeEnum.NukeLaucher) && gameEngine.isInGameOrLobby() && gameEngine.networkEngine.roomSettings.i) || getUnitType().isGlobalUnit()) {
            return true;
        }
        return super.isNotAvailable(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isHighPriority() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: u */
    public boolean isGuiBlinking() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: D */
    public boolean getDisplayTextForUnit() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: p */
    public float getProgress(BaseUnit baseUnit) {
        BaseUnit baseUnitX;
        if ((baseUnit instanceof UnitEntity) && (baseUnitX = ((UnitEntity) baseUnit).X()) != null && baseUnitX.deceleration < 1.0f && baseUnitX.r() == getUnitType()) {
            return baseUnitX.deceleration;
        }
        return -1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: r */
    public boolean isAvailable(BaseUnit baseUnit) {
        return this.unitAction.a(baseUnit, true);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public boolean canUpgrade(BaseUnit baseUnit) {
        return this.unitAction.a(baseUnit, false);
    }
}
