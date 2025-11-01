package com.corrodinggames.rts.game.units.custom.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitAction;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.CustomUnitTrigger;
import com.corrodinggames.rts.game.units.custom.aj;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.f.an;

/* renamed from: com.corrodinggames.rts.game.units.custom.a.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/c.class */
public class ConfigurableCustomAction extends UnitAction {

    /* renamed from: b */
    public LogicBoolean availableCondition;

    /* renamed from: c */
    public LogicBoolean condition1;

    /* renamed from: d */
    public aj action1;

    /* renamed from: e */
    public LogicBoolean condition2;

    /* renamed from: f */
    public aj action2;

    /* renamed from: g */
    public LogicBoolean condition3;

    /* renamed from: h */
    public aj action3;

    /* renamed from: i */
    public boolean alwaysShow;

    /* renamed from: j */
    public LogicBoolean guiBlinkingCondition;

    /* renamed from: k */
    public com.corrodinggames.rts.game.units.custom.d.b buildCost;

    /* renamed from: l */
    public com.corrodinggames.rts.game.units.custom.d.b resourceCost;

    /* renamed from: m */
    public com.corrodinggames.rts.game.units.custom.d.b upgradeCost;

    public static UnitAction a(CustomActionConfig customActionConfig) {
        boolean z = false;
        if (customActionConfig.highlightCondition != null && customActionConfig.highlightCondition != LogicBoolean.falseBoolean) {
            z = true;
        }
        if (customActionConfig.highlightColorCondition != null && customActionConfig.highlightColorCondition != LogicBoolean.falseBoolean) {
            z = true;
        }
        if (customActionConfig.iconCondition != null && customActionConfig.iconCondition != LogicBoolean.falseBoolean) {
            z = true;
        }
        if (customActionConfig.enabledCondition != null && customActionConfig.enabledCondition != LogicBoolean.trueBoolean) {
            z = true;
        }
        if (customActionConfig.condition10 != null && customActionConfig.condition10 != LogicBoolean.falseBoolean) {
            z = true;
        }
        if (customActionConfig.energyCost != null) {
            z = true;
        }
        if (customActionConfig.buildCost != null) {
            z = true;
        }
        if (!z) {
            return UnitAction.a;
        }
        ConfigurableCustomAction configurableCustomAction = new ConfigurableCustomAction();
        configurableCustomAction.condition1 = customActionConfig.highlightCondition;
        configurableCustomAction.action1 = customActionConfig.highlightText;
        configurableCustomAction.condition2 = customActionConfig.highlightColorCondition;
        configurableCustomAction.action2 = customActionConfig.highlightColor;
        configurableCustomAction.condition3 = customActionConfig.iconCondition;
        configurableCustomAction.action3 = customActionConfig.icon;
        configurableCustomAction.availableCondition = customActionConfig.enabledCondition;
        configurableCustomAction.guiBlinkingCondition = customActionConfig.condition10;
        configurableCustomAction.resourceCost = customActionConfig.energyCost;
        configurableCustomAction.buildCost = customActionConfig.buildCost;
        configurableCustomAction.upgradeCost = customActionConfig.resourceCost;
        configurableCustomAction.alwaysShow = customActionConfig.hideInBuildMenu;
        return configurableCustomAction;
    }

    public static UnitAction a(CustomUnitTrigger customUnitTrigger) {
        boolean z = false;
        if (customUnitTrigger.logicCondition != null && customUnitTrigger.logicCondition != LogicBoolean.falseBoolean) {
            z = true;
        }
        if (!z) {
            return UnitAction.a;
        }
        ConfigurableCustomAction configurableCustomAction = new ConfigurableCustomAction();
        configurableCustomAction.condition1 = customUnitTrigger.logicCondition;
        configurableCustomAction.action1 = aj.a(customUnitTrigger.action);
        return configurableCustomAction;
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public boolean a(BaseUnit baseUnit) {
        return this.alwaysShow;
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public boolean b(BaseUnit baseUnit) {
        return a(baseUnit, -1);
    }

    public boolean a(BaseUnit baseUnit, int i) {
        if (this.condition1 != null && (i == -1 || i == 1)) {
            if (!(baseUnit instanceof UnitEntity)) {
                GameEngine.n("CustomActionConfig lockedInGame:" + baseUnit.r().getUnitTypeDescriptionShort() + " is not a OrderableUnit unit");
                return false;
            }
            if (this.condition1.read((UnitEntity) baseUnit)) {
                return true;
            }
        }
        if (this.condition2 != null && (i == -1 || i == 2)) {
            if (!(baseUnit instanceof UnitEntity)) {
                GameEngine.n("CustomActionConfig lockedInGame:" + baseUnit.r().getUnitTypeDescriptionShort() + " is not a OrderableUnit unit");
                return false;
            }
            if (this.condition2.read((UnitEntity) baseUnit)) {
                return true;
            }
        }
        if (this.condition3 == null) {
            return false;
        }
        if (i == -1 || i == 3) {
            if (!(baseUnit instanceof UnitEntity)) {
                GameEngine.n("CustomActionConfig lockedInGame:" + baseUnit.r().getUnitTypeDescriptionShort() + " is not a OrderableUnit unit");
                return false;
            }
            if (this.condition3.read((UnitEntity) baseUnit)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public String c(BaseUnit baseUnit) {
        if (a(baseUnit, 1) && this.action1 != null) {
            return this.action1.b(baseUnit);
        }
        if (a(baseUnit, 2) && this.action2 != null) {
            return this.action2.b(baseUnit);
        }
        if (a(baseUnit, 3) && this.action3 != null) {
            return this.action3.b(baseUnit);
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public boolean a(BaseUnit baseUnit, boolean z) {
        if (this.availableCondition != null) {
            if (!(baseUnit instanceof UnitEntity)) {
                GameEngine.n("CustomActionConfig isAvailable:" + baseUnit.r().getUnitTypeDescriptionShort() + " is not a OrderableUnit unit");
                return true;
            }
            if (z) {
                return an.a(this.availableCondition, (UnitEntity) baseUnit);
            }
            return this.availableCondition.read((UnitEntity) baseUnit);
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public boolean d(BaseUnit baseUnit) {
        if (this.guiBlinkingCondition != null) {
            if (!(baseUnit instanceof UnitEntity)) {
                GameEngine.n("CustomActionConfig isGuiBlinking:" + baseUnit.r().getUnitTypeDescriptionShort() + " is not a OrderableUnit unit");
                return true;
            }
            return this.guiBlinkingCondition.read((UnitEntity) baseUnit);
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public void a(BaseUnit baseUnit, BaseUnit baseUnit2) {
        if (this.resourceCost != null) {
            this.resourceCost.h(baseUnit);
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public com.corrodinggames.rts.game.units.custom.d.b a() {
        return this.buildCost;
    }

    @Override // com.corrodinggames.rts.game.units.UnitAction
    public com.corrodinggames.rts.game.units.custom.d.b b() {
        return this.upgradeCost;
    }
}
