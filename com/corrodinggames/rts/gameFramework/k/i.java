package com.corrodinggames.rts.gameFramework.k;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import com.corrodinggames.rts.game.map.MapLayer;
import com.corrodinggames.rts.game.map.MapTile;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.Tree;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.PerformanceProfiler;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.ak;
import java.util.HashMap;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/k/i.class */
public final class i {
    private final PathEngine q;
    UnitMovementType a;
    public final int b;
    public final int c;
    public byte[] d;
    public byte[] e;
    public byte[] f;
    public short[] g;
    public HashMap h;
    public int i;
    public byte[] j;
    public boolean m;
    public boolean o;
    public int p;
    public int k = -99;
    public int l = 0;
    Point n = new Point();

    i(PathEngine pathEngine, UnitMovementType unitMovementType, int i, int i2) {
        this.b = i;
        this.c = i2;
        this.q = pathEngine;
        this.a = unitMovementType;
        this.d = new byte[i * i2];
        this.q.u.add(this);
        this.q.v = (i[]) this.q.u.toArray(new i[0]);
        a();
    }

    void a() {
        d();
        c(null);
        e();
    }

    void a(UnitEntity unitEntity) {
        if (unitEntity != null) {
            this.l++;
            if (this.l > 50) {
                if (!this.m) {
                    GameEngine.logInfo("buildAndReplaceClearanceCost being skipped");
                }
                this.m = true;
                return;
            }
        }
        if (unitEntity != null) {
            b(unitEntity);
            return;
        }
        long jA = 0;
        if (unitEntity == null) {
            jA = PerformanceProfiler.a();
        }
        TileMap tileMap = this.q.q;
        byte[] bArr = this.j;
        if (this.j == null) {
            unitEntity = null;
        }
        this.j = new byte[this.b * this.c];
        short s = 0;
        short s2 = 0;
        short s3 = this.q.s;
        short s4 = this.q.t;
        if (unitEntity != null) {
            if (bArr != null) {
                Utility.compareByteArrays(bArr, this.j);
            }
            tileMap.setCursorTileIndexFromWorldPoint(unitEntity.posX, unitEntity.posY);
            Rect rectCc = unitEntity.getBuildingTargetRect();
            short s5 = (short) tileMap.cursorTileX;
            short s6 = (short) tileMap.cursorTileY;
            s = (short) ((s5 - 5) + rectCc.a);
            s2 = (short) ((s6 - 5) + rectCc.b);
            s3 = (short) (s5 + 5 + rectCc.c);
            s4 = (short) (s6 + 5 + rectCc.d);
        }
        if (s < 0) {
            s = 0;
        }
        if (s2 < 0) {
            s2 = 0;
        }
        if (s3 > this.q.s) {
            s3 = this.q.s;
        }
        if (s4 > this.q.t) {
            s4 = this.q.t;
        }
        short s7 = s;
        while (true) {
            short s8 = s7;
            if (s8 >= s3) {
                break;
            }
            short s9 = s2;
            while (true) {
                short s10 = s9;
                if (s10 < s4) {
                    boolean z = false;
                    if (this.d[(s8 * this.c) + s10] == -1) {
                        z = true;
                    }
                    if (this.e[(s8 * this.c) + s10] == -1) {
                        z = true;
                    }
                    if (z) {
                        this.j[(s8 * this.c) + s10] = 0;
                    } else {
                        this.j[(s8 * this.c) + s10] = 4;
                    }
                    s9 = (short) (s10 + 1);
                }
            }
            s7 = (short) (s8 + 1);
        }
        short s11 = s;
        while (true) {
            short s12 = s11;
            if (s12 >= s3) {
                break;
            }
            short s13 = s2;
            while (true) {
                short s14 = s13;
                if (s14 < s4) {
                    if (this.j[(s12 * this.c) + s14] == 0) {
                        a(tileMap, s12, s14, this.j);
                    }
                    s13 = (short) (s14 + 1);
                }
            }
            s11 = (short) (s12 + 1);
        }
        short s15 = s;
        while (true) {
            short s16 = s15;
            if (s16 >= s3) {
                break;
            }
            a(tileMap, s16, (short) -1, this.j);
            a(tileMap, s16, (short) (this.q.t + 1), this.j);
            s15 = (short) (s16 + 1);
        }
        short s17 = s2;
        while (true) {
            short s18 = s17;
            if (s18 >= s4) {
                break;
            }
            a(tileMap, (short) -1, s18, this.j);
            a(tileMap, (short) (this.q.s + 1), s18, this.j);
            s17 = (short) (s18 + 1);
        }
        if (unitEntity == null) {
            double dA = PerformanceProfiler.a(jA);
            if (dA > 30.0d) {
                GameEngine.logInfo("buildAndReplaceClearanceCostNew took:" + PerformanceProfiler.a(dA) + " for:" + this.a);
            }
        }
    }

    final void a(TileMap tileMap, short s, short s2, byte[] bArr) {
        int iCountChars;
        int i = s - 3;
        int i2 = s2 - 3;
        int i3 = s + 3;
        int i4 = s2 + 3;
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if (i3 > tileMap.tileCountX - 1) {
            i3 = tileMap.tileCountX - 1;
        }
        if (i4 > tileMap.tileCountY - 1) {
            i4 = tileMap.tileCountY - 1;
        }
        for (int i5 = i; i5 <= i3; i5++) {
            for (int i6 = i2; i6 <= i4; i6++) {
                byte b = bArr[(i5 * this.c) + i6];
                if (b != 0 && (iCountChars = Utility.countChars((int) s, (int) s2, i5, i6)) < b) {
                    bArr[(i5 * this.c) + i6] = (byte) iCountChars;
                }
            }
        }
    }

    void b(UnitEntity unitEntity) {
        long jA = 0;
        if (unitEntity == null) {
            jA = PerformanceProfiler.a();
        }
        TileMap tileMap = this.q.q;
        byte[] bArr = this.j;
        if (this.j == null) {
            unitEntity = null;
        }
        this.j = new byte[this.b * this.c];
        short s = 0;
        short s2 = 0;
        short s3 = this.q.s;
        short s4 = this.q.t;
        if (unitEntity != null) {
            if (bArr != null) {
                Utility.compareByteArrays(bArr, this.j);
            }
            tileMap.setCursorTileIndexFromWorldPoint(unitEntity.posX, unitEntity.posY);
            Rect rectCc = unitEntity.getBuildingTargetRect();
            short s5 = (short) tileMap.cursorTileX;
            short s6 = (short) tileMap.cursorTileY;
            s = (short) ((s5 - 5) + rectCc.a);
            s2 = (short) ((s6 - 5) + rectCc.b);
            s3 = (short) (s5 + 5 + rectCc.c);
            s4 = (short) (s6 + 5 + rectCc.d);
        }
        if (s < 0) {
            s = 0;
        }
        if (s2 < 0) {
            s2 = 0;
        }
        if (s3 > this.q.s) {
            s3 = this.q.s;
        }
        if (s4 > this.q.t) {
            s4 = this.q.t;
        }
        short s7 = s;
        while (true) {
            short s8 = s7;
            if (s8 >= s3) {
                break;
            }
            short s9 = s2;
            while (true) {
                short s10 = s9;
                if (s10 < s4) {
                    this.j[(s8 * this.c) + s10] = a(tileMap, s8, s10);
                    s9 = (short) (s10 + 1);
                }
            }
            s7 = (short) (s8 + 1);
        }
        if (unitEntity == null) {
            GameEngine.logInfo("buildAndReplaceClearanceCost took:" + PerformanceProfiler.a(PerformanceProfiler.a(jA)) + " for:" + this.a);
        }
    }

    final byte a(TileMap tileMap, short s, short s2) {
        int iCountChars;
        if (this.d[(s * this.c) + s2] == -1) {
            return (byte) 0;
        }
        int i = s2 - 3;
        int i2 = s + 3;
        int i3 = s2 + 3;
        int i4 = 4;
        for (int i5 = s - 3; i5 <= i2; i5++) {
            for (int i6 = i; i6 <= i3; i6++) {
                boolean z = false;
                if (tileMap.isInBounds(i5, i6)) {
                    if (this.d[(i5 * this.c) + i6] == -1) {
                        z = true;
                    }
                    if (this.e[(i5 * this.c) + i6] == -1) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                if (z && (iCountChars = Utility.countChars((int) s, (int) s2, i5, i6)) < i4) {
                    i4 = iCountChars;
                }
            }
        }
        return (byte) i4;
    }

    void b() {
        int i = this.b;
        int i2 = this.c;
        this.g = new short[i * i2];
        this.h = new HashMap();
        short s = 1;
        short s2 = 0;
        while (true) {
            short s3 = s2;
            if (s3 < i) {
                short s4 = 0;
                while (true) {
                    short s5 = s4;
                    if (s5 < i2) {
                        if (this.g[(s3 * i2) + s5] == 0) {
                            if (s <= 0) {
                                Log.d("RustedWarfare", "warning buildIsolatedGroups looped, ending");
                                return;
                            }
                            int iA = a(s3, s5, s);
                            if (iA > 0) {
                                this.h.put(Short.valueOf(s), Integer.valueOf(iA));
                                if (this.i < iA) {
                                    this.i = iA;
                                }
                                s = (short) (s + 1);
                            }
                        }
                        s4 = (short) (s5 + 1);
                    }
                }
            } else {
                return;
            }
            s2 = (short) (s3 + 1);
        }
    }

    int a(short s, short s2, short s3) {
        int i = this.c;
        TileMap tileMap = this.q.q;
        short[] sArr = this.g;
        byte[] bArr = this.d;
        if (bArr[(s * i) + s2] == -1) {
            sArr[(s * i) + s2] = -1;
            return 0;
        }
        if (s3 == 0) {
            throw new RuntimeException("id cannot be 0 is will cause can endless loop");
        }
        int i2 = 0;
        com.corrodinggames.rts.gameFramework.utility.g gVar = new com.corrodinggames.rts.gameFramework.utility.g();
        gVar.add(new ak(s, s2));
        while (!gVar.isEmpty()) {
            ak akVar = (ak) gVar.a();
            short s4 = akVar.a;
            short s5 = akVar.b;
            if (tileMap.isInBounds((int) s4, (int) s5)) {
                int i3 = (s4 * i) + s5;
                if (sArr[i3] == 0 && bArr[i3] != -1) {
                    sArr[i3] = s3;
                    i2++;
                    gVar.add(new ak((short) (s4 - 1), s5));
                    gVar.add(new ak((short) (s4 + 1), s5));
                    gVar.add(new ak(s4, (short) (s5 - 1)));
                    gVar.add(new ak(s4, (short) (s5 + 1)));
                }
            }
        }
        return i2;
    }

    boolean c() {
        return (this.a.equals(UnitMovementType.AIR) || this.a.equals(UnitMovementType.NONE)) ? false : true;
    }

    public static int a(TileMap tileMap) {
        MapLayer mapLayer = tileMap.groundLayer;
        int i = 0;
        for (int i2 = 0; i2 < mapLayer.widthTiles; i2++) {
            for (int i3 = 0; i3 < mapLayer.heightTiles; i3++) {
                MapTile tileAt = mapLayer.getTileAt(i2, i3);
                if (tileAt != null) {
                    i += (0 + (tileAt.isWater ? 1 : 0) + (tileAt.isCliff ? 2 : 0) + (tileAt.hasLargeObject ? 4 : 0) + (tileAt.isLava ? 8 : 0) + (tileAt.isWaterBridge ? 16 : 0)) * (i2 + i3);
                }
            }
        }
        return i;
    }

    void d() {
        TileMap tileMap = this.q.q;
        byte[] bArr = this.d;
        short[] tileIds = tileMap.groundLayer.getTileIds();
        MapTile[] mapTileArr = tileMap.uniqueTiles;
        UnitMovementType unitMovementType = this.a;
        int i = this.b;
        int i2 = this.c;
        if (!c()) {
            return;
        }
        boolean z = unitMovementType.equals(UnitMovementType.WATER) || unitMovementType.equals(UnitMovementType.HOVER) || unitMovementType.equals(UnitMovementType.OVER_CLIFF_WATER);
        boolean z2 = unitMovementType.equals(UnitMovementType.HOVER) || unitMovementType.equals(UnitMovementType.OVER_CLIFF) || unitMovementType.equals(UnitMovementType.OVER_CLIFF_WATER);
        boolean z3 = unitMovementType.equals(UnitMovementType.OVER_CLIFF) || unitMovementType.equals(UnitMovementType.OVER_CLIFF_WATER);
        for (int i3 = 0; i3 < i; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = (i3 * i2) + i4;
                bArr[i5] = 0;
                MapTile mapTile = mapTileArr[tileIds[i5]];
                if (mapTile != null) {
                    if (mapTile.isWater && !z) {
                        bArr[i5] = -1;
                    }
                    if (mapTile.isCliff && !z2) {
                        bArr[i5] = -1;
                    }
                    if (mapTile.hasLargeObject && !z3) {
                        bArr[i5] = -1;
                    }
                    if (mapTile.isLava && 0 == 0) {
                        bArr[i5] = -1;
                    }
                    if (unitMovementType == UnitMovementType.WATER && !mapTile.isWater && !mapTile.isWaterBridge) {
                        bArr[i5] = -1;
                    }
                }
                MapTile pathingOverrideTileAt = tileMap.getPathingOverrideTileAt(i3, i4);
                if (pathingOverrideTileAt != null) {
                    if (unitMovementType == UnitMovementType.LAND && pathingOverrideTileAt.isResourcePool) {
                        bArr[i5] = -1;
                    }
                    if (pathingOverrideTileAt.hasLargeObject && !z3) {
                        bArr[i5] = -1;
                    }
                    if (bArr[i5] == 0) {
                        bArr[i5] = pathingOverrideTileAt.movementBlockLevel;
                    }
                }
                if (mapTile != null && bArr[i5] == 0) {
                    bArr[i5] = mapTile.movementBlockLevel;
                }
            }
        }
        if (tileMap.groundOverlayLayer != null) {
            for (int i6 = 0; i6 < i; i6++) {
                for (int i7 = 0; i7 < i2; i7++) {
                    MapTile tileAt = tileMap.groundOverlayLayer.getTileAt(i6, i7);
                    if (tileAt != null) {
                        bArr[(i6 * i2) + i7] = 0;
                        if (tileAt.isWater && !z) {
                            bArr[(i6 * i2) + i7] = -1;
                        }
                        if (tileAt.isCliff && !z2) {
                            bArr[(i6 * i2) + i7] = -1;
                        }
                        if (tileAt.hasLargeObject && !z3) {
                            bArr[(i6 * i2) + i7] = -1;
                        }
                        if (tileAt.isLava && 0 == 0) {
                            bArr[(i6 * i2) + i7] = -1;
                        }
                        if (bArr[(i6 * i2) + i7] == 0) {
                            bArr[(i6 * i2) + i7] = tileAt.movementBlockLevel;
                        }
                        if (unitMovementType == UnitMovementType.WATER && !tileAt.isWater && !tileAt.isWaterBridge) {
                            bArr[(i6 * i2) + i7] = -1;
                        }
                    }
                }
            }
        }
    }

    public void c(UnitEntity unitEntity) {
        Rect buildingTargetRect;
        if (unitEntity != null) {
            this.p++;
            if (this.p > 50) {
                this.o = true;
                return;
            }
        }
        GameEngine.getCurrentTimeMillis();
        this.e = new byte[this.b * this.c];
        byte[] bArr = this.e;
        if (this.a.equals(UnitMovementType.AIR)) {
            return;
        }
        TileMap tileMap = this.q.q;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.isBuildingLocked() && !baseUnit.isDestroyed) {
                Point pointA = baseUnit.a(tileMap, this.n);
                int i2 = pointA.worldX;
                int i3 = pointA.worldY;
                if (this.a.equals(UnitMovementType.BUILDING)) {
                    buildingTargetRect = baseUnit.getBuildingVelocityRect();
                } else {
                    buildingTargetRect = baseUnit.getBuildingTargetRect();
                }
                for (int i4 = i2 + buildingTargetRect.a; i4 <= i2 + buildingTargetRect.c; i4++) {
                    for (int i5 = i3 + buildingTargetRect.b; i5 <= i3 + buildingTargetRect.d; i5++) {
                        if (tileMap.isInBounds(i4, i5)) {
                            bArr[(i4 * this.c) + i5] = -1;
                        }
                    }
                }
            }
        }
    }

    public void e() {
        GameEngine.getCurrentTimeMillis();
        int i = this.c;
        this.f = new byte[this.b * i];
        if (this.a.equals(UnitMovementType.AIR)) {
            return;
        }
        TileMap tileMap = this.q.q;
        int i2 = tileMap.halfTileWorldSizeX;
        int i3 = tileMap.halfTileWorldSizeY;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i4 = 0; i4 < size; i4++) {
            BaseUnit baseUnit = baseUnitArrA[i4];
            if (baseUnit.isAttacking && !baseUnit.isBuildingLocked() && !baseUnit.isRepairing && !(baseUnit instanceof Tree) && !baseUnit.isDestroyed && !baseUnit.isBuildingSelectable() && baseUnit.unitTransportTarget == null && !baseUnit.hasBuildingAttackRange()) {
                int i5 = 2;
                tileMap.setCursorTileIndexFromWorldPoint(baseUnit.posX, baseUnit.posY);
                int i6 = tileMap.cursorTileX;
                int i7 = tileMap.cursorTileY;
                float f = baseUnit.speed + 5.0f;
                float f2 = baseUnit.speed + 10.0f;
                if (f2 < 10.0f) {
                    i5 = 0;
                } else if (f2 < 20.0f) {
                    i5 = 1;
                }
                for (int i8 = i6 - i5; i8 <= i6 + i5; i8++) {
                    for (int i9 = i7 - i5; i9 <= i7 + i5; i9++) {
                        if (tileMap.isInBounds(i8, i9)) {
                            tileMap.setCursorTileIndexFromTileIndex(i8, i9);
                            float fDistanceSq = Utility.distanceSq(tileMap.cursorTileX + i2, tileMap.cursorTileY + i3, baseUnit.posX, baseUnit.posY);
                            int i10 = (i8 * i) + i9;
                            if (fDistanceSq < f * f) {
                                byte[] bArr = this.f;
                                bArr[i10] = (byte) (bArr[i10] + 6);
                            } else if (fDistanceSq < f2 * f2) {
                                this.f[i10] = (byte) (r0[i10] + (6 * 0.333d));
                            }
                            if (this.f[i10] < -1) {
                                this.f[i10] = 127;
                            }
                        }
                    }
                }
            }
        }
    }

    public void a(boolean z) {
        if (!z) {
            return;
        }
        if (this.m) {
            this.l = 0;
            this.m = false;
            c(null);
            if (this.j != null) {
                a((UnitEntity) null);
            }
        }
        this.l = 0;
    }
}
