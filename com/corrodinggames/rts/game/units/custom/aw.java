package com.corrodinggames.rts.game.units.custom;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/aw.class */
public abstract class aw extends CustomUnitDataField {
    public abstract double a(as asVar);

    public abstract void a(as asVar, double d);

    public aw(int i, String str) {
        super(i, str);
    }

    @Override // com.corrodinggames.rts.game.units.custom.CustomUnitDataField
    public double a(CustomUnit customUnit, as asVar) {
        return a(asVar);
    }

    @Override // com.corrodinggames.rts.game.units.custom.CustomUnitDataField
    public void a(CustomUnit customUnit, double d) {
        customUnit.dJ();
        a(customUnit.y, d);
    }

    @Override // com.corrodinggames.rts.game.units.custom.CustomUnitDataField
    public boolean b() {
        return false;
    }
}
