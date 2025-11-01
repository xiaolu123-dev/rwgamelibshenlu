package com.corrodinggames.rts.gameFramework.k;

import android.graphics.Paint;
import android.graphics.Rect;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.map.MapLayer;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.corrodinggames.rts.gameFramework.k.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/k/l.class */
public final class PathEngine {
    static final boolean a = false;
    static boolean b;
    static boolean c;
    static boolean d;
    public static f e;
    static boolean f;
    static boolean g;
    static boolean h;
    static int i;
    static boolean j;
    static ArrayList k;
    static boolean l;
    public static final boolean m;
    TileMap q;
    int r;
    short s;
    short t;
    public i x;
    public i y;
    public i z;
    public i A;
    public i B;
    public i C;
    public i D;
    public i E;
    public boolean n = true;
    o o = new o(this);
    boolean p = true;
    ArrayList u = new ArrayList();
    i[] v = new i[0];
    public Paint w = new Paint();
    Paint F = new Paint();
    Object G = new Object();
    LinkedList I = new LinkedList();
    LinkedList J = new LinkedList();
    Object K = new Object();
    ArrayList H = new ArrayList();

    static {
        b = !GameEngine.isGameBetaStatic;
        c = false;
        d = false;
        f = false;
        g = false;
        h = false;
        i = 20;
        j = false;
        k = new ArrayList();
        l = false;
        m = false;
    }

    public i a(UnitMovementType unitMovementType) {
        for (i iVar : this.v) {
            if (iVar.a == unitMovementType) {
                return iVar;
            }
        }
        return null;
    }

    public boolean a(UnitMovementType unitMovementType, int i2, int i3) {
        return a(a(unitMovementType), i2, i3);
    }

    public boolean b(UnitMovementType unitMovementType, int i2, int i3) {
        return a(a(unitMovementType), i2, i3, true);
    }

    public boolean a(i iVar, int i2, int i3) {
        return a(iVar, i2, i3, false);
    }

    public boolean a(i iVar, int i2, int i3, boolean z) {
        if (!this.q.isInBounds(i2, i3)) {
            return true;
        }
        if (iVar.a == UnitMovementType.AIR) {
            return false;
        }
        int i4 = (i2 * this.t) + i3;
        if ((!z && iVar.e[i4] == -1) || iVar.d[i4] == -1 || iVar.f[i4] == -1) {
            return true;
        }
        return false;
    }

    public final int b(i iVar, int i2, int i3) {
        if (!this.q.isInBounds(i2, i3)) {
            return -1;
        }
        if (iVar.a == UnitMovementType.AIR) {
            return 0;
        }
        int i4 = (i2 * this.t) + i3;
        if (iVar.d[i4] == -1 || iVar.e[i4] == -1 || iVar.f[i4] == -1) {
            return -1;
        }
        return iVar.d[i4] + iVar.e[i4] + (iVar.f[i4] * 10);
    }

    public final int c(i iVar, int i2, int i3) {
        if (!this.q.isInBounds(i2, i3)) {
            return -1;
        }
        if (iVar.a == UnitMovementType.AIR) {
            return 4;
        }
        if (iVar.j == null) {
            return -1;
        }
        return iVar.j[(i2 * this.t) + i3];
    }

    public boolean a(int i2, int i3) {
        if (!this.q.isInBounds(i2, i3)) {
            return true;
        }
        int i4 = (i2 * this.t) + i3;
        if (this.D.d[i4] != -1 || this.A.d[i4] == -1) {
            return false;
        }
        return true;
    }

    public boolean b(int i2, int i3) {
        if (!this.q.isInBounds(i2, i3)) {
            return true;
        }
        int i4 = (i2 * this.t) + i3;
        if (this.C.d[i4] != -1 || this.E.d[i4] == -1) {
            return false;
        }
        return true;
    }

    public synchronized void a(TileMap tileMap, boolean z) {
        d();
        GameEngine.logInfo("PathEngine: Setting up map costs");
        boolean z2 = false;
        if (z && this.q != null && this.q == tileMap && this.s == tileMap.groundLayer.widthTiles && this.t == tileMap.groundLayer.heightTiles) {
            if (this.r == i.a(tileMap)) {
                GameEngine.logInfo("PathEngine: Keeping existing map costs");
                z2 = true;
            } else {
                GameEngine.logInfo("PathEngine: Error: Map checksum does not match!!!");
            }
        }
        if (z2) {
        }
        this.q = tileMap;
        this.r = i.a(tileMap);
        this.s = (short) tileMap.groundLayer.widthTiles;
        this.t = (short) tileMap.groundLayer.heightTiles;
        e = null;
        this.u.clear();
        this.v = new i[0];
        this.x = new i(this, UnitMovementType.NONE, this.s, this.t);
        this.y = new i(this, UnitMovementType.LAND, this.s, this.t);
        this.y.b();
        this.y.a((UnitEntity) null);
        this.z = new i(this, UnitMovementType.BUILDING, this.s, this.t);
        this.A = new i(this, UnitMovementType.WATER, this.s, this.t);
        this.A.b();
        this.A.a((UnitEntity) null);
        this.B = new i(this, UnitMovementType.AIR, this.s, this.t);
        this.C = new i(this, UnitMovementType.HOVER, this.s, this.t);
        this.C.b();
        this.C.a((UnitEntity) null);
        this.D = new i(this, UnitMovementType.OVER_CLIFF, this.s, this.t);
        this.D.b();
        this.D.a((UnitEntity) null);
        this.E = new i(this, UnitMovementType.OVER_CLIFF_WATER, this.s, this.t);
        this.E.b();
        this.E.a((UnitEntity) null);
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((o) it.next()).a(tileMap);
        }
        this.o.a(tileMap);
        GameEngine.logInfo("PathEngine: Ready");
    }

    public void a() {
        int i2;
        int i3;
        int i4;
        GameEngine gameEngine = GameEngine.getInstance();
        i iVar = this.y;
        Rect rect = new Rect();
        float f2 = gameEngine.mapHeight;
        float f3 = gameEngine.worldWidth;
        float f4 = gameEngine.screenHeight;
        float f5 = gameEngine.uiScale;
        MapLayer mapLayer = gameEngine.tileMap.groundLayer;
        int i5 = (int) ((f2 * this.q.tileScaleX) - 1.0f);
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = (int) ((f3 * this.q.tileScaleY) - 1.0f);
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = (int) (((f2 + f4) * this.q.tileScaleX) + 1.0f);
        if (i7 > this.s - 1) {
            i7 = this.s - 1;
        }
        int i8 = (int) (((f3 + f5) * this.q.tileScaleY) + 1.0f);
        if (i8 > this.t - 1) {
            i8 = this.t - 1;
        }
        for (int i9 = i5; i9 < i7 + 1; i9++) {
            for (int i10 = i6; i10 < i8 + 1; i10++) {
                if (mapLayer.getTileAt(i9, i10) != null) {
                    int i11 = i9 * this.q.tileWorldSizeX;
                    int i12 = i10 * this.q.tileWorldSizeY;
                    rect.a(i11, i12, i11 + this.q.tileWorldSizeX, i12 + this.q.tileWorldSizeY);
                    rect.a((int) (-f2), (int) (-f3));
                    boolean zB = rect.b((int) (gameEngine.gameUI.selectionBoxStartX / gameEngine.cameraDragStartY), (int) (gameEngine.gameUI.selectionBoxStartY / gameEngine.cameraDragStartY));
                    if (!g || zB) {
                        byte b2 = iVar.d[(i9 * this.t) + i10];
                        byte b3 = iVar.e[(i9 * this.t) + i10];
                        int i13 = iVar.f[(i9 * this.t) + i10];
                        if (b2 == -1) {
                            i2 = 255;
                        } else {
                            i2 = b2 * 2;
                        }
                        if (b3 == -1) {
                            i3 = 255;
                        } else {
                            i3 = b3 * 2;
                        }
                        if (i13 == -1) {
                            i4 = 255;
                        } else {
                            if (i13 != 0) {
                                i13 += 30;
                            }
                            i4 = i13 * 2;
                        }
                        this.F.a(128, i2, i3, i4);
                        gameEngine.graphicsEngine2.b(rect, this.F);
                        if (zB && iVar.f != null) {
                            gameEngine.graphicsEngine2.a("o:" + ((int) iVar.f[(i9 * this.t) + i10]), rect.d(), rect.e(), gameEngine.touchStartTime);
                        }
                    }
                }
            }
        }
    }

    public void a(UnitEntity unitEntity) {
        if (unitEntity != null) {
            PlayerTeam.b(unitEntity);
        }
        for (i iVar : this.v) {
            iVar.c(unitEntity);
        }
        this.y.a(unitEntity);
        this.C.a(unitEntity);
        this.D.a(unitEntity);
        this.E.a(unitEntity);
    }

    public void b() {
        for (i iVar : this.v) {
            iVar.e();
        }
    }

    public PathEngine() {
        this.H.add(new o(this));
        int iDoubleToString = Utility.doubleToString();
        if (iDoubleToString > 1) {
            GameEngine.setKeyState("PathEngine", "We have " + iDoubleToString + " cores, creating extra solvers");
            this.H.add(new o(this));
        } else {
            GameEngine.setKeyState("PathEngine", "We only have one core, using single solver");
        }
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            ((o) it.next()).c();
        }
    }

    public void c() {
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            ((k) it.next()).w = true;
        }
        this.I.clear();
        h();
    }

    public void d() {
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            a((k) it.next());
        }
        this.I.clear();
        h();
    }

    public void a(i iVar, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!z) {
            if (iVar.k + 50 < gameEngine.currentTick) {
                iVar.k = gameEngine.currentTick - 40;
                iVar.e();
            }
            iVar.a(z);
            return;
        }
        if (iVar.k + 30 < gameEngine.currentTick) {
            iVar.k = gameEngine.currentTick;
            iVar.e();
        }
        iVar.a(z);
    }

    public k a(boolean z) {
        k kVar;
        if (UnitEntity.L) {
            kVar = new f(this, z);
        } else {
            kVar = new k(this, z);
        }
        return kVar;
    }

    public void a(k kVar, boolean z) {
        a(kVar, z, false);
    }

    public void a(k kVar, boolean z, boolean z2) {
        if (!this.p) {
            GameEngine.setKeyState("PathEngine", "Cannot start new path, not running");
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        a(a(kVar.o), z);
        kVar.e();
        kVar.t = 300.0f;
        int iAbs = Utility.abs(kVar.h - kVar.l);
        int iAbs2 = Utility.abs(kVar.i - kVar.m);
        if (iAbs < 15 && iAbs2 < 15) {
            kVar.t = 12.0f;
        } else if (iAbs < 50 && iAbs2 < 50) {
            kVar.t = 16.0f;
        } else if (iAbs < 200 && iAbs2 < 200) {
            kVar.t = 24.0f;
        } else if (iAbs < 400 && iAbs2 < 400) {
            kVar.t = 50.0f;
        } else if (iAbs < 1000 && iAbs2 < 1000) {
            kVar.t = 100.0f;
        } else if (iAbs < 2000 && iAbs2 < 2000) {
            kVar.t = 200.0f;
        }
        if (!gameEngine.networkEngine.B && !gameEngine.replayEngine.i()) {
            if (iAbs < 1000 && iAbs2 < 1000) {
                kVar.t = 180.0f;
            } else {
                kVar.t = 360.0f;
            }
        }
        if (kVar.r) {
            kVar.t *= 2.0f;
            kVar.t += 50.0f;
        }
        kVar.s = kVar.t;
        if (!this.n || z2) {
            this.o.a(kVar);
            this.o.b();
            this.I.add(kVar);
        } else {
            b(kVar);
            this.I.add(kVar);
        }
    }

    public void a(float f2) {
        i();
    }

    public void b(float f2) {
        for (i iVar : this.v) {
            iVar.p = 0;
            if (iVar.o) {
                iVar.o = false;
                iVar.c(null);
            }
        }
        i();
        d(f2);
    }

    public void c(float f2) {
        if (j) {
            Iterator it = k.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                kVar.h();
                kVar.g();
            }
        }
        if (d) {
            boolean z = true;
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine.gameUI.selectedUnitsList.b > 0) {
                BaseUnit baseUnitA = gameEngine.gameUI.selectedUnitsList.get(0);
                if (baseUnitA instanceof UnitEntity) {
                    UnitEntity unitEntity = (UnitEntity) baseUnitA;
                    if (unitEntity.au != null) {
                        unitEntity.au.d(unitEntity);
                        z = false;
                    }
                }
            }
            if (z) {
            }
        }
        if (f) {
            a();
        }
        if (h) {
        }
    }

    public boolean e() {
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (kVar.t <= 0.0f && !kVar.c()) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        Iterator it = this.I.iterator();
        String str = null;
        int i2 = 0;
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (kVar.t <= 0.0f && !kVar.c()) {
                if (str == null) {
                    str = "[distance:" + Utility.distance(kVar.h, kVar.i, kVar.l, kVar.m) + ", allowedDelay:" + kVar.s + " lowPriority:" + kVar.r + "]";
                }
                i2++;
            }
        }
        String str2 = "(total:" + i2 + ") ";
        if (str != null) {
            str2 = str2 + str;
        }
        return str2;
    }

    private void d(float f2) {
        Iterator it = this.I.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            if (kVar.t <= 0.0f) {
                kVar.t = 0.0f;
                kVar.u = true;
                if (j) {
                    k.add(kVar);
                    if (k.size() > 10) {
                        k.remove(0);
                    }
                }
                if (!kVar.c()) {
                    if (GameEngine.getInstance().isSandboxMode()) {
                        GameEngine.setKeyState("PathEngine", "updateUnfinishedPaths: path wasn't solved, isGoingToBlockThisFrame did not protect");
                    }
                    a(kVar);
                }
                if (kVar.c()) {
                    it.remove();
                }
            } else {
                kVar.t -= f2;
            }
        }
    }

    private k g() {
        k kVar = null;
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            if (kVar == null || kVar.t > kVar2.t) {
                kVar = kVar2;
            }
        }
        if (kVar == null) {
            throw new RuntimeException("Failed to find any paths");
        }
        if (!this.J.remove(kVar)) {
            throw new RuntimeException("Failed remove found path");
        }
        return kVar;
    }

    private void b(k kVar) {
        synchronized (this.K) {
            this.J.add(kVar);
        }
    }

    private void h() {
        synchronized (this.K) {
            this.J.clear();
        }
    }

    private void i() {
        o oVarJ;
        LinkedList linkedList = this.J;
        if (linkedList.size() > 0) {
            synchronized (this.K) {
                while (linkedList.size() > 0 && (oVarJ = j()) != null) {
                    k kVarG = g();
                    if (!kVarG.v) {
                        a(oVarJ, kVarG);
                    }
                }
            }
        }
    }

    private o j() {
        Iterator it = this.H.iterator();
        while (it.hasNext()) {
            o oVar = (o) it.next();
            if (oVar.s) {
                return oVar;
            }
        }
        return null;
    }

    public void a(k kVar) {
        o oVarJ;
        if (!kVar.v) {
            while (true) {
                synchronized (this.G) {
                    oVarJ = j();
                    if (oVarJ != null) {
                        break;
                    } else {
                        try {
                            this.G.wait(2000L);
                        } catch (InterruptedException e2) {
                        }
                    }
                }
            }
            a(oVarJ, kVar);
        }
        boolean z = false;
        long currentTimeMillis = GameEngine.getCurrentTimeMillis();
        while (true) {
            synchronized (this.G) {
                if (kVar.c()) {
                    break;
                }
                z = true;
                i();
                try {
                    this.G.wait(2000L);
                } catch (InterruptedException e3) {
                }
            }
            if (!z && b) {
                GameEngine.setKeyState("PathEngine", "We were blocked path(" + kVar.e + ") for:" + (GameEngine.getCurrentTimeMillis() - currentTimeMillis));
                return;
            }
        }
        if (!z) {
        }
    }

    private void a(o oVar, k kVar) {
        synchronized (kVar) {
            if (!kVar.v) {
                oVar.a(kVar);
                oVar.a();
            }
        }
    }
}
