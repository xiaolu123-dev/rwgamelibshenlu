package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.gameFramework.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/d.class */
public class CommandTarget {
    public com.corrodinggames.rts.gameFramework.k.k a;
    public long b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public UnitMovementType h;

    public void a(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeLong(this.b);
        gameOutputStream.writeFloat(this.c);
        gameOutputStream.writeFloat(this.d);
        gameOutputStream.writeFloat(this.e);
        gameOutputStream.writeFloat(this.f);
        gameOutputStream.writeInt(this.g);
        gameOutputStream.writeEnumOrdinalOrMinusOne(this.h);
        gameOutputStream.writeBoolean(this.a != null);
        if (this.a != null) {
            this.a.a(gameOutputStream);
        }
    }

    public void a(GameInputStream gameInputStream) throws IOException {
        this.b = gameInputStream.readLong();
        this.c = gameInputStream.readFloat();
        this.d = gameInputStream.readFloat();
        this.e = gameInputStream.readFloat();
        this.f = gameInputStream.readFloat();
        this.g = gameInputStream.readInt();
        this.h = (UnitMovementType) gameInputStream.readEnumOrdinalOrNull(UnitMovementType.class);
        if (gameInputStream.readBoolean()) {
            this.a = new com.corrodinggames.rts.gameFramework.k.k(null, false);
            this.a.a(gameInputStream);
        }
    }
}
