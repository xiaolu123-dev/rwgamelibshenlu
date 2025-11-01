package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;

/* renamed from: com.corrodinggames.rts.game.units.a.o */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/o.class */
public class SetRallyAction extends AbstractUnitAction {
    public SetRallyAction() {
        super("c_1");
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        return Locale.get("gui.actions.setRally.description", new Object[0]);
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        return Locale.get("gui.actions.setRally", new Object[0]);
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
        return ActionType.setRally;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: f */
    public ActionDisplayType isAlsoSelected() {
        return ActionDisplayType.rally;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isHighPriority() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: j */
    public Texture getIconColor() {
        return GameEngine.getInstance().gameUI.bj;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: h */
    public boolean getIconForUnit() {
        return true;
    }
}
