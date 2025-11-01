package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.EditorOrBuilder;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.f.GameInterfaceRenderer;
import com.corrodinggames.rts.gameFramework.j.C0006f;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.units.a.y */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/y.class */
public class UnitInfoAction extends AbstractUnitAction {
    public boolean a;

    public UnitInfoAction(boolean z) {
        super("c_5");
        this.sortOrder = -9990.0f;
        this.a = z;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public int isActive(BaseUnit baseUnit, boolean z) {
        return -1;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: c */
    public int isConfirmed() {
        return 0;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: i */
    public UnitType getUnitType() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public ActionType e() {
        return ActionType.infoOnly;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: f */
    public ActionDisplayType isAlsoSelected() {
        return ActionDisplayType.infoOnly;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isHighPriority() {
        return false;
    }

    public UnitEntity K() {
        GameEngine gameEngine = GameEngine.getInstance();
        BaseUnit[] baseUnitArrA = gameEngine.gameUI.selectedUnitsList.a();
        int size = gameEngine.gameUI.selectedUnitsList.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected) {
                    return unitEntity;
                }
            }
        }
        return null;
    }

    public boolean L() {
        GameEngine gameEngine = GameEngine.getInstance();
        UnitEntity unitEntityK = K();
        if (unitEntityK != null) {
            return (unitEntityK instanceof EditorOrBuilder) || gameEngine.playerTeam == unitEntityK.team;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public String d() {
        String strA = "UnitInfo";
        GameEngine gameEngine = GameEngine.getInstance();
        UnitEntity unitEntityK = K();
        if (unitEntityK != null) {
            if (unitEntityK instanceof EditorOrBuilder) {
                return "Editor";
            }
            if (!this.a) {
                strA = gameEngine.gameUI.interfaceRenderer.a((BaseUnit) unitEntityK, false);
            } else {
                strA = gameEngine.gameUI.interfaceRenderer.a(unitEntityK.team);
            }
        }
        return strA;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: h_ */
    public boolean shouldShowDisplayText() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        return "UnitInfo";
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: d */
    public String isVisible(BaseUnit baseUnit) {
        if (this.a) {
            return VariableScope.nullOrMissingString;
        }
        if (baseUnit != null) {
            return baseUnit.r().getUnitName();
        }
        return "UnitInfo";
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: s */
    public boolean isWaitingForTarget() {
        if (!this.a || !L()) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: u */
    public boolean isGuiBlinking() {
        if (this.a) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: C */
    public boolean getCost() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        UnitEntity unitEntityK;
        if (!this.a && (unitEntityK = K()) != null) {
            String strA = GameInterfaceRenderer.a(unitEntityK, false, true, false);
            if (0 != 0) {
                C0006f c0006f = new C0006f();
                try {
                    unitEntityK.writeToOutputStream(c0006f);
                } catch (IOException e) {
                    e.printStackTrace();
                }
                strA = strA + "\n" + c0006f.a;
            }
            return strA;
        }
        return VariableScope.nullOrMissingString;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: G */
    public boolean isBuildOption() {
        return true;
    }
}
