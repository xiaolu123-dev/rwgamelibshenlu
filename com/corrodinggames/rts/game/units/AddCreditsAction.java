package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.units.a.NoneAction;

/* renamed from: com.corrodinggames.rts.game.units.i */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/i.class */
class AddCreditsAction extends NoneAction {
    public AddCreditsAction() {
        super("addCredits");
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        return "Add credits";
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        return "Add $10000 to this team";
    }

    @Override // com.corrodinggames.rts.game.units.a.NoneAction, com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: h */
    public boolean getIconForUnit() {
        return true;
    }
}
