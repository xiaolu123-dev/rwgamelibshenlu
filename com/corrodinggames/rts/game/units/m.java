package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.a.NoneAction;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.f.GameUI;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/m.class */
class m extends NoneAction {
    boolean a;
    boolean b;

    public m(boolean z, boolean z2) {
        super("changeUnitTab" + z + "d:" + z2);
        this.a = z;
        this.b = z2;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        return d();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public String d() {
        EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
        if (editorOrBuilderL == null) {
            return "<NULL>";
        }
        if (this.b) {
            return editorOrBuilderL.G.a();
        }
        String str = VariableScope.nullOrMissingString;
        if (this.a) {
            str = str + "<- ";
        }
        if (!this.a) {
            str = str + " ->";
        }
        return str;
    }

    public void n() {
        EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
        if (editorOrBuilderL == null) {
            GameEngine.getScaledValue("Editor not active");
        } else {
            if (this.b) {
                return;
            }
            editorOrBuilderL.G = editorOrBuilderL.G.a(this.a);
        }
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        return "Change unit tab in editor";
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
