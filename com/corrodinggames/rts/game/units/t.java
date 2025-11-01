package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.PlayerTeam;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/t.class */
public class t extends x {
    public static t a(PlayerTeam playerTeam) {
        t tVar = new t(true);
        tVar.setUnitTeam(playerTeam);
        tVar.isDestroyed = true;
        return tVar;
    }

    t(boolean z) {
        super(z);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public UnitType r() {
        return UnitTypeEnum.dummyNonUnitWithTeam;
    }

    public static void b() {
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: c */
    public String getUnitShortName() {
        String str = r().getUnitTypeDescriptionShort() + "(pos:" + ((int) this.posX) + "," + ((int) this.posY);
        if (this.team != null) {
            str = str + " t:" + this.team.teamId;
        }
        return str + ")";
    }
}
