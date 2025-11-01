package com.corrodinggames.rts.game.units.custom;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/ax.class */
public abstract class ax extends CustomUnitDataField {
    public abstract double a(CustomUnit customUnit);

    public abstract void b(CustomUnit customUnit, double d);

    public ax(int i, String str) {
        super(i, str);
    }

    @Override // com.corrodinggames.rts.game.units.custom.CustomUnitDataField
    public double a(CustomUnit customUnit, as asVar) {
        return a(customUnit);
    }

    @Override // com.corrodinggames.rts.game.units.custom.CustomUnitDataField
    public void a(CustomUnit customUnit, double d) {
        customUnit.dJ();
        b(customUnit, d);
    }

    @Override // com.corrodinggames.rts.game.units.custom.CustomUnitDataField
    public boolean b() {
        return true;
    }
}
