package com.corrodinggames.rts.gameFramework.k;

import android.graphics.Paint;
import android.os.Debug;
import android.util.Log;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/k/o.class */
public final class o implements Runnable {
    private final PathEngine C;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public short[] e;
    public byte[] f;
    private k D;
    int g;
    int h;
    int[][] l;
    byte[][] m;
    i n;
    static LinkedList t = new LinkedList();
    static int u;
    int v;
    Thread w;
    long y;
    long z;
    boolean a = true;
    int i = 5;
    int j = 0;
    int k = 0;
    final m o = new m();
    final m p = new m();
    final p q = new p();
    final p r = new p();
    volatile boolean s = true;
    Object x = new Object();
    Object A = new Object();
    Paint B = new Paint();

    public void a(k kVar) {
        if (!this.s) {
            throw new RuntimeException("setupNewPath: last path not yet finished");
        }
        this.s = false;
        a(kVar.o, kVar);
        kVar.v = true;
        this.D = kVar;
    }

    public void a() {
        if (this.w == null) {
            throw new RuntimeException("thread==null");
        }
        synchronized (this.x) {
            this.x.notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        GameEngine.clearTempDirectory();
        while (this.a) {
            synchronized (this.x) {
                if (this.D == null) {
                    try {
                        this.x.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            if (this.D != null) {
                b();
            }
        }
    }

    static {
        t.add(new p((short) -9, (short) -9));
        t.add(new p((short) -9, (short) -9));
        t.add(new p((short) -9, (short) -9));
        u = 0;
    }

    public void b() {
        LinkedList linkedListE;
        if (this.D instanceof f) {
            f();
            linkedListE = t;
        } else {
            linkedListE = e();
        }
        synchronized (this.C.G) {
            this.D.f();
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.D.a(linkedListE);
            this.D = null;
            this.s = true;
            this.C.G.notifyAll();
        }
    }

    o(PathEngine pathEngine) {
        this.C = pathEngine;
        int i = u;
        u = i + 1;
        this.v = i;
    }

    public synchronized void c() {
        if (this.w != null) {
            throw new RuntimeException("thread!=null");
        }
        this.w = new Thread(this);
        this.w.setName("PathSolver-" + this.v);
        this.w.setPriority(10);
        this.w.setDaemon(true);
        this.w.start();
    }

    public void a(TileMap tileMap) {
        this.g = tileMap.groundLayer.widthTiles;
        this.h = tileMap.groundLayer.heightTiles;
        this.l = new int[2][this.g * this.h];
        this.m = new byte[2][this.g * this.h];
        d();
    }

    public void d() {
        int i = (this.g * this.h * 42) + 1;
        this.i += i;
        if (this.i > Integer.MAX_VALUE - i || this.i < 0 || 0 != 0) {
            this.i = 5;
            for (int i2 = 0; i2 < 2; i2++) {
                for (int i3 = 0; i3 < this.g; i3++) {
                    for (int i4 = 0; i4 < this.h; i4++) {
                        this.l[i2][(i3 * this.h) + i4] = -1;
                    }
                }
            }
        }
    }

    public final int a(int i, int i2) {
        if (this.b[(i * this.h) + i2] == -1 || this.c[(i * this.h) + i2] == -1 || this.d[(i * this.h) + i2] == -1) {
            return -1;
        }
        return this.b[(i * this.h) + i2] + this.c[(i * this.h) + i2] + (this.d[(i * this.h) + i2] * 10);
    }

    public void a(UnitMovementType unitMovementType, k kVar) {
        if (unitMovementType == null) {
            throw new RuntimeException("MovementType is null");
        }
        i iVarA = this.C.a(unitMovementType);
        if (iVarA == null) {
            throw new RuntimeException("Could not get costs for:" + unitMovementType.toString());
        }
        this.n = iVarA;
        this.b = kVar.y;
        this.c = kVar.z;
        this.d = kVar.A;
        this.e = kVar.B;
        this.f = kVar.C;
        if (this.b == null) {
            throw new RuntimeException("linkToPath failed mapCosts_mapCosts is null");
        }
        if (this.c == null) {
            throw new RuntimeException("linkToPath failed mapCosts_buildingCosts is null");
        }
        if (this.d == null) {
            throw new RuntimeException("linkToPath failed mapCosts_objectCosts is null");
        }
    }

    public void a(UnitMovementType unitMovementType, short s, short s2, Float f) {
        if (PathEngine.a) {
            Log.d("RustedWarfare", "path start is:" + ((int) s) + "," + ((int) s2));
        }
        p pVar = new p(s, s2);
        pVar.a(this, (byte) 0, this.i);
        if (f == null) {
            pVar.a(this, (byte) 0, (byte) 0);
            pVar.b(this, (byte) 0, true);
        } else {
            pVar.a(this, (byte) 0, f.floatValue());
            pVar.b(this, (byte) 0, true);
        }
        pVar.a(this, (byte) 0, false);
    }

    public void a(short s, short s2, short s3) {
        if (PathEngine.a) {
            Log.d("RustedWarfare", "path end is:" + ((int) s) + "," + ((int) s2) + " size:" + ((int) s3));
        }
        p pVar = new p(s, s2);
        pVar.a(this, (byte) 1, (byte) 0);
        pVar.b(this, (byte) 1, true);
        pVar.a(this, (byte) 1, this.i);
        pVar.a(this, (byte) 1, false);
    }

    static int b(int i, int i2) {
        if (i == i2) {
            return 0;
        }
        int i3 = i - i2;
        if (i3 < 0) {
            i3 = -i3;
        }
        if (i3 > 4) {
            i3 = 8 - i3;
        }
        if (i3 == 1) {
            return 4;
        }
        return i3 == 2 ? 21 : 25;
    }

    static int c(int i, int i2) {
        if (i == i2) {
            return 0;
        }
        int iAbs = Math.abs(i - i2);
        if (iAbs > 4) {
            iAbs = 8 - iAbs;
        }
        if (iAbs == 1) {
            return 4;
        }
        if (iAbs == 2) {
            return 21;
        }
        if (iAbs == 3) {
            return 4;
        }
        return (iAbs == 4 || iAbs == 5) ? 0 : 25;
    }

    public LinkedList e() {
        byte b;
        m mVar;
        p pVarA;
        boolean zB;
        byte b2;
        byte b3;
        int iA;
        int iB;
        if (PathEngine.l && !GameEngine.getInstance().reloadMap) {
            Debug.startMethodTracing("pathTrace", 110000000);
        }
        k kVar = this.D;
        int i = kVar.p ? 7 : 1;
        int i2 = kVar.q;
        if (PathEngine.a) {
            Log.d("RustedWarfare", "starting path for:" + this.n.a.toString());
        }
        p pVar = this.r;
        p pVar2 = this.q;
        int i3 = this.h;
        int i4 = this.g;
        this.y = GameEngine.getCurrentTimeMillis();
        short s = kVar.h;
        short s2 = kVar.i;
        boolean z = kVar.k;
        d();
        a(kVar.o, kVar.h, kVar.i, kVar.j);
        short s3 = kVar.l;
        short s4 = kVar.m;
        short s5 = kVar.n;
        LinkedList linkedList = new LinkedList();
        if (s == s3 && s2 == s4) {
            if (PathEngine.a) {
                Log.d("RustedWarfare", "no point pathing when start=end");
            }
            linkedList.clear();
            linkedList.add(new p(s3, s4));
            return linkedList;
        }
        if (this.n.a.equals(UnitMovementType.NONE)) {
            if (PathEngine.a) {
                Log.d("RustedWarfare", "no point pathing for none");
            }
            linkedList.clear();
            return linkedList;
        }
        int i5 = 0;
        short s6 = s3;
        short s7 = s4;
        short s8 = s5;
        if (this.e != null) {
            short[] sArr = this.e;
            short s9 = sArr[(s * i3) + s2];
            boolean z2 = true;
            if (s9 == -1) {
                z2 = false;
            } else {
                int i6 = s3 - s5;
                while (true) {
                    short s10 = (short) i6;
                    if (s10 > s3 + s5) {
                        break;
                    }
                    int i7 = s4 - s5;
                    while (true) {
                        short s11 = (short) i7;
                        if (s11 <= s4 + s5) {
                            if (s10 >= 0 && s10 < i4 && s11 >= 0 && s11 < i3 && s9 == sArr[(s10 * i3) + s11]) {
                                z2 = false;
                            }
                            i7 = s11 + 1;
                        }
                    }
                    i6 = s10 + 1;
                }
            }
            if (z2) {
                if (PathEngine.a) {
                    Log.d("RustedWarfare", "end is blocked on isolated groups");
                }
                short s12 = s6;
                short s13 = s7;
                float f = -1.0f;
                int i8 = s3 - 25;
                while (true) {
                    short s14 = (short) i8;
                    if (s14 > s3 + 25) {
                        break;
                    }
                    int i9 = s4 - 25;
                    while (true) {
                        short s15 = (short) i9;
                        if (s15 <= s4 + 25) {
                            if (s14 >= 0 && s14 < i4 && s15 >= 0 && s15 < i3 && (s9 == sArr[(s14 * i3) + s15] || sArr[(s14 * i3) + s15] == 0)) {
                                float fDistanceSq = Utility.distanceSq(s14, s15, s3, s4);
                                if (f == -1.0f || fDistanceSq < f) {
                                    f = fDistanceSq;
                                    s12 = s14;
                                    s13 = s15;
                                    s8 = 0;
                                }
                            }
                            i9 = s15 + 1;
                        }
                    }
                    i8 = s14 + 1;
                }
                if (f == -1.0f) {
                    short s16 = 0;
                    while (true) {
                        short s17 = s16;
                        if (s17 >= i4) {
                            break;
                        }
                        short s18 = 0;
                        while (true) {
                            short s19 = s18;
                            if (s19 < i3) {
                                if (s9 == sArr[(s17 * i3) + s19] || sArr[(s17 * i3) + s19] == 0) {
                                    float fDistanceSq2 = Utility.distanceSq(s17, s19, s3, s4);
                                    if (f == -1.0f || fDistanceSq2 < f) {
                                        f = fDistanceSq2;
                                        s12 = s17;
                                        s13 = s19;
                                        s8 = 0;
                                    }
                                }
                                s18 = (short) (s19 + 1);
                            }
                        }
                        s16 = (short) (s17 + 1);
                    }
                }
                s6 = s12;
                s7 = s13;
                if (PathEngine.a) {
                    Log.d("RustedWarfare", "fakeNode search was:" + (System.currentTimeMillis() - this.y));
                }
            }
        }
        boolean z3 = true;
        int i10 = s6 - s8;
        loop6: while (true) {
            short s20 = (short) i10;
            if (s20 > s6 + s8) {
                break;
            }
            int i11 = s7 - s8;
            while (true) {
                short s21 = (short) i11;
                if (s21 <= s7 + s8) {
                    if (s20 < 0 || s20 >= i4 || s21 < 0 || s21 >= i3 || a(s20, s21) == -1) {
                        i11 = s21 + 1;
                    } else {
                        z3 = false;
                        break loop6;
                    }
                }
            }
            i10 = s20 + 1;
        }
        if (z3) {
            short s22 = s6;
            short s23 = s7;
            float f2 = -1.0f;
            if (PathEngine.a) {
                Log.d("RustedWarfare", "end is blocked on non isolated groups");
            }
            int i12 = s6 - 9;
            while (true) {
                short s24 = (short) i12;
                if (s24 > s6 + 9) {
                    break;
                }
                int i13 = s7 - 9;
                while (true) {
                    short s25 = (short) i13;
                    if (s25 <= s7 + 9) {
                        if (s24 >= 0 && s24 < i4 && s25 >= 0 && s25 < i3 && a(s24, s25) != -1) {
                            float fDistanceSq3 = Utility.distanceSq(s24, s25, s6, s7);
                            if (f2 == -1.0f || fDistanceSq3 < f2) {
                                f2 = fDistanceSq3;
                                s22 = s24;
                                s23 = s25;
                                s8 = 0;
                            }
                        }
                        i13 = s25 + 1;
                    }
                }
                i12 = s24 + 1;
            }
            if (f2 == -1.0f) {
                short s26 = 0;
                while (true) {
                    short s27 = s26;
                    if (s27 >= i4) {
                        break;
                    }
                    short s28 = 0;
                    while (true) {
                        short s29 = s28;
                        if (s29 < i3) {
                            if (a(s27, s29) != -1) {
                                float fDistanceSq4 = Utility.distanceSq(s27, s29, s6, s7);
                                if (f2 == -1.0f || fDistanceSq4 < f2) {
                                    f2 = fDistanceSq4;
                                    s22 = s27;
                                    s23 = s29;
                                    s8 = 0;
                                }
                            }
                            s28 = (short) (s29 + 1);
                        }
                    }
                    s26 = (short) (s27 + 1);
                }
            }
            s6 = s22;
            s7 = s23;
            if (PathEngine.a) {
                Log.d("RustedWarfare", "fakeNode search was:" + (System.currentTimeMillis() - this.y));
            }
        }
        if (PathEngine.a && (s6 != s3 || s7 != s4)) {
            Log.d("RustedWarfare", "Moved end to fakeEndX:" + ((int) s6) + " fakeEndY:" + ((int) s7));
        }
        this.o.a(s6, s7);
        this.o.a(0, s, s2);
        this.p.a(s, s2);
        a(s6, s7, s8);
        this.p.a(0, s6, s7);
        boolean z4 = false;
        boolean z5 = false;
        short s30 = -1;
        short s31 = -1;
        short s32 = -1;
        short s33 = -1;
        int i14 = 400;
        int i15 = 0;
        while (true) {
            if (0 != 0) {
                break;
            }
            i15++;
            if (kVar.w) {
                linkedList.clear();
                return linkedList;
            }
            i5++;
            if (i14 > 0) {
                i14--;
            } else {
                z5 = !z5;
            }
            b = 0;
            if (z5) {
                b = 1;
            }
            if (!z5) {
                mVar = this.o;
            } else {
                mVar = this.p;
            }
            n nVarC = mVar.c();
            if (nVarC == null) {
                if (!z5) {
                    if (PathEngine.a) {
                        Log.d("RustedWarfare", "listNode==null for normal side ending path");
                    }
                }
            } else {
                pVarA = pVar2.a(nVarC);
                int iA2 = pVarA.a(this, b);
                byte bC = pVarA.c(this, b);
                boolean zD = pVarA.d(this, b);
                boolean z6 = false;
                if (!z5) {
                    if (pVarA.a == s6 && pVarA.b == s7) {
                        if (PathEngine.a) {
                            Log.d("RustedWarfare", "Over goal: fakeEnd");
                        }
                        z6 = true;
                    }
                    if (Utility.abs(pVarA.a - s3) <= s5 && Utility.abs(pVarA.b - s4) <= s5) {
                        if (PathEngine.a) {
                            Log.d("RustedWarfare", "Over goal: real end");
                        }
                        z6 = true;
                    }
                }
                zB = pVarA.b(this, (byte) (1 - b));
                if (zB || z6) {
                    break;
                }
                pVarA.a(this, b, true);
                if (zD) {
                    b2 = 0;
                    b3 = 7;
                } else {
                    byte b4 = 2;
                    if (this.f != null && this.f[(pVarA.a * i3) + pVarA.b] > 1) {
                        b4 = 1;
                    }
                    b2 = (byte) (bC - b4);
                    b3 = (byte) (bC + b4);
                }
                byte b5 = b2;
                while (true) {
                    byte b6 = b5;
                    if (b6 <= b3) {
                        pVar.a(pVarA);
                        byte b7 = b6;
                        if (b7 > 7) {
                            b7 = (byte) (b7 - 8);
                        }
                        if (b7 < 0) {
                            b7 = (byte) (b7 + 8);
                        }
                        if (b7 == 0) {
                            pVar.a = (short) (pVar.a + 1);
                        }
                        if (b7 == 1) {
                            pVar.a = (short) (pVar.a + 1);
                            pVar.b = (short) (pVar.b + 1);
                        }
                        if (b7 == 2) {
                            pVar.b = (short) (pVar.b + 1);
                        }
                        if (b7 == 3) {
                            pVar.b = (short) (pVar.b + 1);
                            pVar.a = (short) (pVar.a - 1);
                        }
                        if (b7 == 4) {
                            pVar.a = (short) (pVar.a - 1);
                        }
                        if (b7 == 5) {
                            pVar.a = (short) (pVar.a - 1);
                            pVar.b = (short) (pVar.b - 1);
                        }
                        if (b7 == 6) {
                            pVar.b = (short) (pVar.b - 1);
                        }
                        if (b7 == 7) {
                            pVar.b = (short) (pVar.b - 1);
                            pVar.a = (short) (pVar.a + 1);
                        }
                        if (pVar.a >= 0 && pVar.a < i4 && pVar.b >= 0 && pVar.b < i3 && (iA = pVar.a(this)) != -1) {
                            int iA3 = pVar.a(this, b);
                            if (!pVar.b(this, b)) {
                                if (pVar.a != pVarA.a && pVar.b != pVarA.b) {
                                    if (a(pVar.a, pVarA.b) != -1 && a(pVarA.a, pVar.b) != -1) {
                                        iB = iA2 + 14 + iA + 1;
                                    }
                                } else {
                                    iB = iA2 + 10 + iA + 1;
                                }
                                if (bC != b7) {
                                    if (!zD) {
                                        iB += b(bC, b7);
                                    } else if (!z5) {
                                        if (z) {
                                            iB += c(bC, b7);
                                        } else {
                                            iB += b(bC, b7);
                                        }
                                    }
                                }
                                if (this.f != null) {
                                    iB += (4 - this.f[(pVar.a * i3) + pVar.b]) * i;
                                }
                                if (i2 > 0 && this.f != null && this.f[(pVar.a * i3) + pVar.b] <= i2) {
                                    iB += 100;
                                }
                                if (iA3 < this.i || iB < iA3) {
                                    pVar.a(this, b, b7);
                                    pVar.a(this, b, false);
                                    pVar.a(this, b, iB);
                                    mVar.a(iB - this.i, pVar.a, pVar.b);
                                }
                            }
                        }
                        b5 = (byte) (b6 + 1);
                    }
                }
            }
        }
        pVar.a(pVarA);
        if (!zB) {
            if (PathEngine.a) {
                Log.d("RustedWarfare", "Not closedOnOtherSide");
            }
            s30 = pVar2.a;
            s31 = pVar2.b;
            z4 = true;
        } else {
            p pVarF = pVar.f(this, b);
            if (pVarF == null) {
                Log.d("RustedWarfare", "findPath: otherConnection==null");
                Log.d("RustedWarfare", "currentNode:" + ((int) pVar2.a) + "," + ((int) pVar2.b));
                Log.d("RustedWarfare", "currentNode cost normal:" + pVar2.a(this, (byte) 0));
                Log.d("RustedWarfare", "currentNode cost opposite:" + pVar2.a(this, (byte) 1));
                linkedList.clear();
                return linkedList;
            }
            if (!z5) {
                if (PathEngine.a) {
                    Log.d("RustedWarfare", "closing path runFromOppositeSide=false");
                }
                s32 = pVar2.a;
                s33 = pVar2.b;
                s30 = pVarF.a;
                s31 = pVarF.b;
            } else {
                if (PathEngine.a) {
                    Log.d("RustedWarfare", "closing path runFromOppositeSide=true");
                }
                s32 = pVarF.a;
                s33 = pVarF.b;
                s30 = pVar2.a;
                s31 = pVar2.b;
            }
            z4 = true;
        }
        if (PathEngine.a) {
            Log.d("RustedWarfare", "grid path finshed in :" + i15 + " ticks");
            Log.d("RustedWarfare", "grid path done in:" + (System.currentTimeMillis() - this.y));
        }
        System.currentTimeMillis();
        if (!z4) {
            if (PathEngine.a) {
                Log.d("RustedWarfare", "could not find end node");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            float f3 = -1.0f;
            p pVar3 = new p();
            short s34 = 0;
            while (true) {
                short s35 = s34;
                if (s35 >= i4) {
                    break;
                }
                short s36 = 0;
                while (true) {
                    short s37 = s36;
                    if (s37 < i3) {
                        pVar3.a(s35, s37);
                        if (pVar3.e(this, (byte) 0)) {
                            float fDistanceSq5 = Utility.distanceSq(s35, s37, s3, s4);
                            if (f3 == -1.0f || fDistanceSq5 < f3) {
                                f3 = fDistanceSq5;
                                s30 = s35;
                                s31 = s37;
                            }
                        }
                        s36 = (short) (s37 + 1);
                    }
                }
                s34 = (short) (s35 + 1);
            }
            if (PathEngine.a) {
                Log.d("RustedWarfare", "got closest node in:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }
        linkedList.clear();
        if (s30 != -1 && s31 != -1) {
            linkedList.addAll(a(a((byte) 0, s30, s31)));
        }
        if (s32 != -1 && s33 != -1) {
            linkedList.addAll(a((byte) 1, s32, s33));
        }
        if (linkedList.size() > 1) {
            linkedList.remove(0);
        }
        this.z = GameEngine.getCurrentTimeMillis();
        if (PathEngine.a) {
            Log.d("RustedWarfare", "path(" + kVar.e + ") finished in:" + (this.z - this.y));
        }
        if (PathEngine.l && !GameEngine.getInstance().reloadMap) {
            Debug.stopMethodTracing();
            PathEngine.l = false;
        }
        return linkedList;
    }

    public LinkedList a(byte b, short s, short s2) {
        LinkedList linkedList = new LinkedList();
        p pVar = new p(s, s2);
        linkedList.add(pVar);
        while (true) {
            p pVarF = pVar.f(this, b);
            if (pVarF != null) {
                linkedList.add(pVarF);
                pVar = pVarF;
            } else {
                return linkedList;
            }
        }
    }

    public LinkedList a(LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.addFirst((p) it.next());
        }
        return linkedList2;
    }

    public void f() {
        g();
    }

    public void g() {
        byte b;
        byte b2;
        int iA;
        int iB;
        f fVar = (f) this.D;
        g gVar = new g(this.g, this.h);
        if (PathEngine.l && !GameEngine.getInstance().reloadMap) {
            Debug.startMethodTracing("pathTrace", 110000000);
        }
        if (PathEngine.a) {
            Log.d("RustedWarfare", "starting path for:" + this.n.a.toString());
        }
        p pVar = this.r;
        p pVar2 = this.q;
        int i = this.h;
        int i2 = this.g;
        this.y = GameEngine.getCurrentTimeMillis();
        short s = fVar.h;
        short s2 = fVar.i;
        boolean z = fVar.k;
        d();
        a(fVar.o, fVar.h, fVar.i, fVar.j);
        short s3 = fVar.l;
        short s4 = fVar.m;
        short s5 = fVar.n;
        new LinkedList();
        if (this.n.a.equals(UnitMovementType.NONE)) {
            if (PathEngine.a) {
                Log.d("RustedWarfare", "no point pathing for none");
                return;
            }
            return;
        }
        int i3 = 0;
        short s6 = s3;
        short s7 = s4;
        short s8 = s5;
        if (this.e != null) {
            short[] sArr = this.e;
            short s9 = sArr[(s * i) + s2];
            boolean z2 = true;
            if (s9 == -1) {
                z2 = false;
            } else {
                int i4 = s3 - s5;
                while (true) {
                    short s10 = (short) i4;
                    if (s10 > s3 + s5) {
                        break;
                    }
                    int i5 = s4 - s5;
                    while (true) {
                        short s11 = (short) i5;
                        if (s11 <= s4 + s5) {
                            if (s10 >= 0 && s10 < i2 && s11 >= 0 && s11 < i && s9 == sArr[(s10 * i) + s11]) {
                                z2 = false;
                            }
                            i5 = s11 + 1;
                        }
                    }
                    i4 = s10 + 1;
                }
            }
            if (z2) {
                if (PathEngine.a) {
                    Log.d("RustedWarfare", "end is blocked on isolated groups");
                }
                short s12 = s6;
                short s13 = s7;
                float f = -1.0f;
                int i6 = s3 - 25;
                while (true) {
                    short s14 = (short) i6;
                    if (s14 > s3 + 25) {
                        break;
                    }
                    int i7 = s4 - 25;
                    while (true) {
                        short s15 = (short) i7;
                        if (s15 <= s4 + 25) {
                            if (s14 >= 0 && s14 < i2 && s15 >= 0 && s15 < i && (s9 == sArr[(s14 * i) + s15] || sArr[(s14 * i) + s15] == 0)) {
                                float fDistanceSq = Utility.distanceSq(s14, s15, s3, s4);
                                if (f == -1.0f || fDistanceSq < f) {
                                    f = fDistanceSq;
                                    s12 = s14;
                                    s13 = s15;
                                    s8 = 0;
                                }
                            }
                            i7 = s15 + 1;
                        }
                    }
                    i6 = s14 + 1;
                }
                if (f == -1.0f) {
                    short s16 = 0;
                    while (true) {
                        short s17 = s16;
                        if (s17 >= i2) {
                            break;
                        }
                        short s18 = 0;
                        while (true) {
                            short s19 = s18;
                            if (s19 < i) {
                                if (s9 == sArr[(s17 * i) + s19] || sArr[(s17 * i) + s19] == 0) {
                                    float fDistanceSq2 = Utility.distanceSq(s17, s19, s3, s4);
                                    if (f == -1.0f || fDistanceSq2 < f) {
                                        f = fDistanceSq2;
                                        s12 = s17;
                                        s13 = s19;
                                        s8 = 0;
                                    }
                                }
                                s18 = (short) (s19 + 1);
                            }
                        }
                        s16 = (short) (s17 + 1);
                    }
                }
                s6 = s12;
                s7 = s13;
                if (PathEngine.a) {
                    Log.d("RustedWarfare", "fakeNode search was:" + (System.currentTimeMillis() - this.y));
                }
            }
        }
        boolean z3 = true;
        int i8 = s6 - s8;
        loop6: while (true) {
            short s20 = (short) i8;
            if (s20 > s6 + s8) {
                break;
            }
            int i9 = s7 - s8;
            while (true) {
                short s21 = (short) i9;
                if (s21 <= s7 + s8) {
                    if (s20 < 0 || s20 >= i2 || s21 < 0 || s21 >= i || a(s20, s21) == -1) {
                        i9 = s21 + 1;
                    } else {
                        z3 = false;
                        break loop6;
                    }
                }
            }
            i8 = s20 + 1;
        }
        if (z3) {
            short s22 = s6;
            short s23 = s7;
            float f2 = -1.0f;
            if (PathEngine.a) {
                Log.d("RustedWarfare", "end is blocked on non isolated groups");
            }
            int i10 = s6 - 9;
            while (true) {
                short s24 = (short) i10;
                if (s24 > s6 + 9) {
                    break;
                }
                int i11 = s7 - 9;
                while (true) {
                    short s25 = (short) i11;
                    if (s25 <= s7 + 9) {
                        if (s24 >= 0 && s24 < i2 && s25 >= 0 && s25 < i && a(s24, s25) != -1) {
                            float fDistanceSq3 = Utility.distanceSq(s24, s25, s6, s7);
                            if (f2 == -1.0f || fDistanceSq3 < f2) {
                                f2 = fDistanceSq3;
                                s22 = s24;
                                s23 = s25;
                                s8 = 0;
                            }
                        }
                        i11 = s25 + 1;
                    }
                }
                i10 = s24 + 1;
            }
            if (f2 == -1.0f) {
                short s26 = 0;
                while (true) {
                    short s27 = s26;
                    if (s27 >= i2) {
                        break;
                    }
                    short s28 = 0;
                    while (true) {
                        short s29 = s28;
                        if (s29 < i) {
                            if (a(s27, s29) != -1) {
                                float fDistanceSq4 = Utility.distanceSq(s27, s29, s6, s7);
                                if (f2 == -1.0f || fDistanceSq4 < f2) {
                                    f2 = fDistanceSq4;
                                    s22 = s27;
                                    s23 = s29;
                                    s8 = 0;
                                }
                            }
                            s28 = (short) (s29 + 1);
                        }
                    }
                    s26 = (short) (s27 + 1);
                }
            }
            s6 = s22;
            s7 = s23;
            if (PathEngine.a) {
                Log.d("RustedWarfare", "fakeNode search was:" + (System.currentTimeMillis() - this.y));
            }
        }
        if (PathEngine.a && (s6 != s3 || s7 != s4)) {
            Log.d("RustedWarfare", "Moved end to fakeEndX:" + ((int) s6) + " fakeEndY:" + ((int) s7));
        }
        this.o.a(s6, s7);
        this.o.a(0, s, s2);
        this.p.a(s, s2);
        a(s6, s7, s8);
        this.p.a(0, s6, s7);
        int i12 = 0;
        while (0 == 0) {
            i12++;
            if (fVar.w) {
                return;
            }
            i3++;
            m mVar = this.p;
            n nVarC = mVar.c();
            if (nVarC == null) {
                break;
            }
            p pVarA = pVar2.a(nVarC);
            int iA2 = pVarA.a(this, (byte) 1);
            byte bA = (byte) (gVar.a(pVarA) - 1);
            boolean zB = gVar.b(pVarA);
            gVar.a(pVarA, true);
            if (zB) {
                b = 0;
                b2 = 7;
            } else {
                byte b3 = 2;
                if (this.f != null && this.f[(pVarA.a * i) + pVarA.b] > 1) {
                    b3 = 1;
                }
                b = (byte) (bA - b3);
                b2 = (byte) (bA + b3);
            }
            byte b4 = b;
            while (true) {
                byte b5 = b4;
                if (b5 <= b2) {
                    pVar.a(pVarA);
                    byte b6 = b5;
                    if (b6 > 7) {
                        b6 = (byte) (b6 - 8);
                    }
                    if (b6 < 0) {
                        b6 = (byte) (b6 + 8);
                    }
                    if (b6 == 0) {
                        pVar.a = (short) (pVar.a + 1);
                    }
                    if (b6 == 1) {
                        pVar.a = (short) (pVar.a + 1);
                        pVar.b = (short) (pVar.b + 1);
                    }
                    if (b6 == 2) {
                        pVar.b = (short) (pVar.b + 1);
                    }
                    if (b6 == 3) {
                        pVar.b = (short) (pVar.b + 1);
                        pVar.a = (short) (pVar.a - 1);
                    }
                    if (b6 == 4) {
                        pVar.a = (short) (pVar.a - 1);
                    }
                    if (b6 == 5) {
                        pVar.a = (short) (pVar.a - 1);
                        pVar.b = (short) (pVar.b - 1);
                    }
                    if (b6 == 6) {
                        pVar.b = (short) (pVar.b - 1);
                    }
                    if (b6 == 7) {
                        pVar.b = (short) (pVar.b - 1);
                        pVar.a = (short) (pVar.a + 1);
                    }
                    if (pVar.a >= 0 && pVar.a < i2 && pVar.b >= 0 && pVar.b < i && (iA = pVar.a(this)) != -1) {
                        int iA3 = pVar.a(this, (byte) 1);
                        if (!gVar.c(pVar)) {
                            if (pVar.a != pVarA.a && pVar.b != pVarA.b) {
                                if (a(pVar.a, pVarA.b) != -1 && a(pVarA.a, pVar.b) != -1) {
                                    iB = iA2 + 14 + iA + 1;
                                }
                            } else {
                                iB = iA2 + 10 + iA + 1;
                            }
                            if (bA != b6 && !zB) {
                                iB += b(bA, b6);
                            }
                            if (this.f != null) {
                                iB += (4 - this.f[(pVar.a * i) + pVar.b]) * 7;
                            }
                            if (0 > 0 && this.f != null && this.f[(pVar.a * i) + pVar.b] <= 0) {
                                iB += 100;
                            }
                            if (iA3 < this.i || iB < iA3) {
                                gVar.a(pVar, (byte) (b6 + 1));
                                gVar.a(pVar, false);
                                pVar.a(this, (byte) 1, iB);
                                mVar.a(iB - this.i, pVar.a, pVar.b);
                            }
                        }
                    }
                    b4 = (byte) (b5 + 1);
                }
            }
        }
        if (PathEngine.a) {
            Log.d("RustedWarfare", "grid path finshed in :" + i12 + " ticks");
            Log.d("RustedWarfare", "grid path done in:" + (System.currentTimeMillis() - this.y));
        }
        System.currentTimeMillis();
        gVar.c = s6;
        gVar.d = s7;
        fVar.b = gVar;
        PathEngine.e = fVar;
        this.z = GameEngine.getCurrentTimeMillis();
        if (PathEngine.a) {
            Log.d("RustedWarfare", "path(" + fVar.e + ") finished in:" + (this.z - this.y));
        }
        if (PathEngine.l && !GameEngine.getInstance().reloadMap) {
            Debug.stopMethodTracing();
            PathEngine.l = false;
        }
    }
}
