package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;

/* renamed from: com.corrodinggames.rts.game.units.af */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/af.class */
public class PositionData {

    /* renamed from: a */
    public float posX;

    /* renamed from: b */
    public float posY;

    public void a(GameOutputStream gameOutputStream) {
        gameOutputStream.writeFloat(this.posX);
        gameOutputStream.writeFloat(this.posY);
    }

    public void a(GameInputStream gameInputStream) {
        this.posX = gameInputStream.readFloat();
        this.posY = gameInputStream.readFloat();
    }
}
