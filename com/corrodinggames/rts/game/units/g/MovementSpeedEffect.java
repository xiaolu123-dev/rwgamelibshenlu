package com.corrodinggames.rts.game.units.g;

import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.units.g.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/g/d.class */
public class MovementSpeedEffect extends AirUnitEffect {

    /* renamed from: b */
    float speedMultiplier;

    @Override // com.corrodinggames.rts.game.units.g.AirUnitEffect
    public AirUnitEffectType b() {
        return AirUnitEffectType.movementSpeed;
    }

    @Override // com.corrodinggames.rts.game.units.g.AirUnitEffect
    public void a(UnitEntity unitEntity, GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeFloat(this.speedMultiplier);
        super.a(unitEntity, gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.g.AirUnitEffect
    public void a(UnitEntity unitEntity, GameInputStream gameInputStream) {
        this.speedMultiplier = gameInputStream.readFloat();
        super.a(unitEntity, gameInputStream);
    }
}
