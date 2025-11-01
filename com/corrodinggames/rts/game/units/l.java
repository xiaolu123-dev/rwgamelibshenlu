package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.a.NoneAction;
import com.corrodinggames.rts.gameFramework.f.GameUI;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/l.class */
class l extends NoneAction {
    boolean a;
    boolean b;

    public l(boolean z, boolean z2) {
        super("changeTypeFilter" + z + "d:" + z2);
        this.a = z;
        this.b = z2;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public boolean canUpgrade(BaseUnit baseUnit) {
        EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
        return editorOrBuilderL == null || editorOrBuilderL.G == n.types;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        if (this.b) {
            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
            if (editorOrBuilderL != null) {
                if (editorOrBuilderL.F != null) {
                    return editorOrBuilderL.F.a();
                }
                return "All types";
            }
            return "Type Filter";
        }
        if (this.a) {
            return "<- Set type";
        }
        return "Set type ->";
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public String d() {
        if (!this.b) {
            if (this.a) {
                return "<-";
            }
            return "->";
        }
        EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
        if (editorOrBuilderL == null) {
            return "NA";
        }
        if (editorOrBuilderL.F == null) {
            return "All mods";
        }
        return editorOrBuilderL.F.a();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        return "Change filtered type";
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: l */
    public float getBuildSpeed() {
        if (!GameUI.bP) {
            return 0.8f;
        }
        return 0.5f;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: m */
    public int getKeyBinding() {
        if (this.b) {
            return 2;
        }
        return 4;
    }

    @Override // com.corrodinggames.rts.game.units.a.NoneAction, com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: f */
    public ActionDisplayType isAlsoSelected() {
        if (this.b) {
            return ActionDisplayType.infoOnly;
        }
        return super.isAlsoSelected();
    }

    @Override // com.corrodinggames.rts.game.units.a.NoneAction, com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public ActionType e() {
        if (this.b) {
            return ActionType.infoOnly;
        }
        return super.e();
    }
}
