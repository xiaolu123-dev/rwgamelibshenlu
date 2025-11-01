package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.EditorOrBuilder;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.f.GameUI;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.a.p */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/p.class */
public abstract class CustomUnitToolAction extends AbstractUnitAction {
    public CustomUnitToolAction(String str) {
        super("c__cut_" + str);
        this.sortOrder = 0.0f;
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
        UnitEntity unitEntity = null;
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof UnitEntity) {
                UnitEntity unitEntity2 = (UnitEntity) gameObject;
                if (unitEntity2.isSelected) {
                    unitEntity = unitEntity2;
                }
            }
        }
        return unitEntity;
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
        return getCostForUnit();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: h_ */
    public boolean shouldShowDisplayText() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: s */
    public boolean isWaitingForTarget() {
        if (!L()) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: G */
    public boolean isBuildOption() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: l */
    public float getBuildSpeed() {
        if (!GameUI.bP) {
            return 1.0f;
        }
        return 1.0f;
    }
}
