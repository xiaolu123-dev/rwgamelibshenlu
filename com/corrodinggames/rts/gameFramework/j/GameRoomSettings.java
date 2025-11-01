package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ah */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ah.class */
public class GameRoomSettings implements Cloneable {
    public boolean l;
    public int q;
    public GameModeType a = GameModeType.skirmishMap;
    public String b = "[z;p10]Crossing Large (10p).tmx";
    public int c = 0;
    public int d = 2;
    public boolean e = true;
    public int f = 1;
    public int g = 1;
    public float h = 1.0f;
    public boolean i = false;
    public boolean j = false;
    public boolean k = false;
    public boolean m = false;
    public boolean n = false;
    public boolean o = true;
    public boolean p = false;

    public void a() {
        this.a = GameModeType.skirmishMap;
        this.b = "[z;p10]Crossing Large (10p).tmx";
    }

    public String b() {
        return ((((((((((VariableScope.nullOrMissingString + "startingCredits: " + this.c + "\n") + "fogMode: " + this.d + "\n") + "revealedMap: " + this.e + "\n") + "aiDifficulty: " + this.f + "\n") + "startingUnits: " + this.g + "\n") + "incomeMultiplier: " + this.h + "\n") + "noNukes: " + this.i + "\n") + "sharedControl: " + this.l + "\n") + "allowSpectators: " + this.o + "\n") + "lockedRoom: " + this.p + "\n") + "randomSeed: " + this.q + "\n";
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public GameRoomSettings clone() {
        try {
            return (GameRoomSettings) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public void a(GameOutputStream gameOutputStream) {
        gameOutputStream.writeByte(4);
        gameOutputStream.writeInt(this.d);
        gameOutputStream.writeInt(this.c);
        gameOutputStream.writeBoolean(this.e);
        gameOutputStream.writeInt(this.f);
        gameOutputStream.writeInt(this.g);
        gameOutputStream.writeFloat(this.h);
        gameOutputStream.writeBoolean(this.i);
        gameOutputStream.writeBoolean(this.j);
        gameOutputStream.writeBoolean(this.l);
        gameOutputStream.writeBoolean(this.m);
        gameOutputStream.writeBoolean(this.n);
        gameOutputStream.writeBoolean(this.o);
        gameOutputStream.writeBoolean(this.p);
        gameOutputStream.writeInt(this.q);
    }

    public void a(GameInputStream gameInputStream) {
        byte b = gameInputStream.readByte();
        this.d = gameInputStream.readInt();
        this.c = gameInputStream.readInt();
        this.e = gameInputStream.readBoolean();
        this.f = gameInputStream.readInt();
        this.g = gameInputStream.readInt();
        this.h = gameInputStream.readFloat();
        this.i = gameInputStream.readBoolean();
        this.j = gameInputStream.readBoolean();
        this.l = gameInputStream.readBoolean();
        if (b >= 1) {
            this.m = gameInputStream.readBoolean();
        }
        if (b >= 2) {
            this.n = gameInputStream.readBoolean();
        }
        if (b >= 3) {
            this.o = gameInputStream.readBoolean();
            this.p = gameInputStream.readBoolean();
        }
        if (b >= 4) {
            this.q = gameInputStream.readInt();
        }
    }
}
