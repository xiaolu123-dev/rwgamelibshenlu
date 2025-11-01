package com.corrodinggames.rts.game.units;

/* renamed from: com.corrodinggames.rts.game.units.w */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/w.class */
public abstract class MovableUnit extends UnitEntity {
    public MovableUnit(boolean z) {
        super(z);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: I */
    public boolean isBuildingTransportFull() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: i */
    public boolean isBuildingSelectable() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: Q */
    public boolean hasBuildingAttackRange() {
        return false;
    }
}
