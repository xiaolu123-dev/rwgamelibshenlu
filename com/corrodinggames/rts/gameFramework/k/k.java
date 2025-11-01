package com.corrodinggames.rts.gameFramework.k;

import android.graphics.Paint;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.io.IOException;
import java.util.LinkedList;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/k/k.class */
public class k {
    private PathEngine a;
    protected int e;
    protected static int f;
    public int g;
    protected short h;
    protected short i;
    protected Float j;
    protected boolean k;
    protected short l;
    protected short m;
    protected short n;
    protected UnitMovementType o;
    public boolean p;
    public int q;
    public boolean r;
    public float s;
    public float t;
    public boolean u;
    protected boolean v;
    protected boolean w;
    protected LinkedList x;
    public byte[] y;
    public byte[] z;
    public byte[] A;
    public short[] B;
    public byte[] C;

    public k(PathEngine pathEngine, boolean z) {
        this.a = pathEngine;
        if (z) {
            int i = f;
            f = i + 1;
            this.e = i;
        }
        this.g = GameEngine.getInstance().currentTick;
    }

    public void a(GameOutputStream gameOutputStream) throws IOException {
        int i;
        if (this.x == null) {
            gameOutputStream.writeBoolean(false);
            return;
        }
        gameOutputStream.writeBoolean(true);
        gameOutputStream.beginBlockInternal("p", true);
        gameOutputStream.writeInt(this.x.size());
        if (this.x.size() != 0) {
            p pVar = (p) this.x.get(0);
            gameOutputStream.writeShort(pVar.a);
            gameOutputStream.writeShort(pVar.b);
            for (int i2 = 1; i2 < this.x.size(); i2++) {
                p pVar2 = (p) this.x.get(i2);
                int i3 = pVar2.a - pVar.a;
                int i4 = pVar2.b - pVar.b;
                boolean z = Utility.abs(i3) > 1 || Utility.abs(i4) > 1;
                if (z) {
                    GameEngine.logInfo("writeOutCompressedPath: out of range:" + i3 + "," + i4);
                    i = 128;
                } else {
                    i = i3 + 1 + ((i4 + 1) << 2);
                }
                gameOutputStream.writeByte(i);
                if (z) {
                    gameOutputStream.writeShort(pVar2.a);
                    gameOutputStream.writeShort(pVar2.b);
                }
                pVar = pVar2;
            }
        }
        gameOutputStream.endBlock("p");
    }

    public void a(GameInputStream gameInputStream) throws IOException {
        if (!gameInputStream.readBoolean()) {
            this.x = null;
            return;
        }
        gameInputStream.a("p", true);
        int i = gameInputStream.readInt();
        if (i > 160000 || i < 0) {
            GameEngine.logInfo("readInCompressedPath: Path too big at:" + i);
            i = -1;
        }
        if (i != -1) {
            this.u = true;
            if (this.x == null) {
                this.x = new LinkedList();
            }
            this.x.clear();
        }
        if (i > 0) {
            short shortValue = gameInputStream.readShortValue();
            short shortValue2 = gameInputStream.readShortValue();
            this.x.add(new p(shortValue, shortValue2));
            for (int i2 = 1; i2 < i; i2++) {
                byte b = gameInputStream.readByte();
                if (b < 128) {
                    int i3 = (b & 3) - 1;
                    int i4 = ((b & 12) >> 2) - 1;
                    if (Utility.abs(i3) > 1 || Utility.abs(i4) > 1) {
                        GameEngine.logInfo("readInCompressedPath: out of range but shouldn't be:" + i3 + "," + i4 + " for: " + ((int) b));
                    }
                    shortValue = (short) (shortValue + i3);
                    shortValue2 = (short) (shortValue2 + i4);
                    this.x.add(new p(shortValue, shortValue2));
                } else {
                    GameEngine.logInfo("readInCompressedPath: out of range unpack:" + ((int) shortValue) + "," + ((int) shortValue2));
                    shortValue = gameInputStream.readShortValue();
                    shortValue2 = gameInputStream.readShortValue();
                    this.x.add(new p(shortValue, shortValue2));
                }
            }
        }
        gameInputStream.d("p");
    }

    public void e() {
        i iVarA = this.a.a(this.o);
        if (iVarA == null) {
            throw new RuntimeException("Could not get costs for:" + this.o.toString());
        }
        this.y = iVarA.d;
        this.z = iVarA.e;
        this.A = iVarA.f;
        this.B = iVarA.g;
        this.C = iVarA.j;
    }

    public void f() {
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
    }

    public void a(UnitMovementType unitMovementType, short s, short s2, Float f2, boolean z) {
        if (unitMovementType == null) {
            throw new RuntimeException("MovementType is null");
        }
        this.o = unitMovementType;
        this.h = s;
        this.i = s2;
        this.j = f2;
        this.k = z;
        if (this.h < 0) {
            this.h = (short) 0;
        }
        if (this.i < 0) {
            this.i = (short) 0;
        }
        if (this.h > this.a.s - 1) {
            this.h = (short) (this.a.s - 1);
        }
        if (this.i > this.a.t - 1) {
            this.i = (short) (this.a.t - 1);
        }
        if (this.a.a(unitMovementType) == null) {
            throw new RuntimeException("Could not get costs for:" + unitMovementType.toString());
        }
    }

    public void a(short s, short s2, short s3) {
        if (s < 0) {
            s = 0;
        }
        if (s2 < 0) {
            s2 = 0;
        }
        if (s > this.a.s - 1) {
            s = (short) (this.a.s - 1);
        }
        if (s2 > this.a.t - 1) {
            s2 = (short) (this.a.t - 1);
        }
        this.l = s;
        this.m = s2;
        this.n = s3;
    }

    public boolean b() {
        return false;
    }

    public boolean a(k kVar) {
        return this == kVar;
    }

    public c a(BaseUnit baseUnit) {
        return null;
    }

    public LinkedList a() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.networkEngine.B || gameEngine.replayEngine.i()) {
            if (this.u) {
                return this.x;
            }
            return null;
        }
        return this.x;
    }

    protected boolean c() {
        return this.x != null;
    }

    protected void a(LinkedList linkedList) {
        this.x = linkedList;
    }

    public void g() {
        GameEngine gameEngine = GameEngine.getInstance();
        TileMap tileMap = gameEngine.tileMap;
        Paint paint = new Paint();
        paint.a(2.0f);
        paint.a(100, 0, 100, 0);
        gameEngine.graphicsEngine2.a(((this.l * tileMap.tileWorldSizeX) + tileMap.halfTileWorldSizeX) - GameEngine.getInstance().cameraBoundsMaxY, ((this.m * tileMap.tileWorldSizeY) + tileMap.halfTileWorldSizeY) - GameEngine.getInstance().mapWidth, this.n * tileMap.tileWorldSizeX, paint);
        paint.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_PAIRING, 0, 0, 255);
        gameEngine.graphicsEngine2.a(((this.h * tileMap.tileWorldSizeX) + tileMap.halfTileWorldSizeX) - GameEngine.getInstance().cameraBoundsMaxY, ((this.i * tileMap.tileWorldSizeY) + tileMap.halfTileWorldSizeY) - GameEngine.getInstance().mapWidth, ((this.l * tileMap.tileWorldSizeX) + tileMap.halfTileWorldSizeX) - GameEngine.getInstance().cameraBoundsMaxY, ((this.m * tileMap.tileWorldSizeY) + tileMap.halfTileWorldSizeY) - GameEngine.getInstance().mapWidth, paint);
    }

    public void h() {
        if (this.x != null) {
            GameEngine gameEngine = GameEngine.getInstance();
            TileMap tileMap = gameEngine.tileMap;
            if (this.x.size() >= 1) {
                for (int i = 1; i < this.x.size(); i++) {
                    p pVar = (p) this.x.get(i);
                    p pVar2 = (p) this.x.get(i - 1);
                    Paint paint = new Paint();
                    paint.a(255, 0, 255, 0);
                    paint.a(2.0f);
                    gameEngine.graphicsEngine2.a(((pVar.a * tileMap.tileWorldSizeX) + tileMap.halfTileWorldSizeX) - GameEngine.getInstance().cameraBoundsMaxY, ((pVar.b * tileMap.tileWorldSizeY) + tileMap.halfTileWorldSizeY) - GameEngine.getInstance().mapWidth, ((pVar2.a * tileMap.tileWorldSizeX) + tileMap.halfTileWorldSizeX) - GameEngine.getInstance().cameraBoundsMaxY, ((pVar2.b * tileMap.tileWorldSizeY) + tileMap.halfTileWorldSizeY) - GameEngine.getInstance().mapWidth, paint);
                }
            }
        }
    }
}
