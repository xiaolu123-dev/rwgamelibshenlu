package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.UnitEntity;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/ar.class */
public class ar extends ak {

    /* renamed from: a */
    String content;

    ar(String str) {
        this.content = str;
    }

    @Override // com.corrodinggames.rts.game.units.custom.ak
    String a(UnitEntity unitEntity) {
        return this.content;
    }
}
