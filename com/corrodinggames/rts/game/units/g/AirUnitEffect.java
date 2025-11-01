package com.corrodinggames.rts.game.units.g;

import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.units.g.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/g/a.class */
public abstract class AirUnitEffect {

    /* renamed from: a */
    int effectId;

    public abstract AirUnitEffectType b();

    public AirUnitEffect() {
    }

    public AirUnitEffect(int i) {
        this.effectId = i;
    }

    /* renamed from: a */
    public int getEffectId() {
        return this.effectId;
    }

    public void a(UnitEntity unitEntity, float f) {
    }

    public void a(UnitEntity unitEntity, GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeInt(this.effectId);
    }

    public void a(UnitEntity unitEntity, GameInputStream gameInputStream) {
        this.effectId = gameInputStream.readInt();
    }
}
