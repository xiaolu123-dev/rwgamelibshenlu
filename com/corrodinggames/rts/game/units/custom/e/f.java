package com.corrodinggames.rts.game.units.custom.e;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.f.ae;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/e/f.class */
public final class f {
    public static final f a = new f().a();
    public final m b = new m();
    boolean c;

    public f a() {
        this.c = true;
        return this;
    }

    public void b() {
        this.b.clear();
    }

    public boolean c() {
        if (this.b.a == 0) {
            return true;
        }
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            if (((e) objArrA[i2]).b != 0.0d) {
                return false;
            }
        }
        return true;
    }

    public double a(a aVar) {
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a == aVar) {
                return eVar.b;
            }
        }
        return 0.0d;
    }

    public double b(a aVar) {
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            e eVar = (e) objArrA[i3];
            if (eVar.a == aVar) {
                i2 = (int) (i2 + eVar.b);
            }
            if (eVar.a.v == aVar) {
                i2 = (int) (i2 + eVar.b);
            }
        }
        return i2;
    }

    public void a(f fVar) {
        b();
        b(fVar);
    }

    public void a(a aVar, double d) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a == aVar) {
                eVar.b = d;
                return;
            }
        }
        e eVar2 = new e(aVar);
        eVar2.b = d;
        this.b.add(eVar2);
    }

    public void a(double d) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            ((e) objArrA[i2]).b *= d;
        }
    }

    public void b(a aVar, double d) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        if (d == 0.0d) {
            return;
        }
        m mVar = this.b;
        int i = mVar.a;
        Object[] objArrA = mVar.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a == aVar) {
                eVar.b += d;
                return;
            }
        }
        e eVar2 = new e(aVar);
        eVar2.b = d;
        mVar.add(eVar2);
    }

    public void c(a aVar, double d) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        if (d == 0.0d) {
            return;
        }
        m mVar = this.b;
        int i = mVar.a;
        Object[] objArrA = mVar.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a == aVar) {
                eVar.b += d;
                return;
            }
        }
        e eVar2 = new e(aVar);
        eVar2.b = d;
        mVar.add(eVar2);
    }

    public void d(a aVar, double d) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        b(aVar, -d);
    }

    public void a(com.corrodinggames.rts.game.units.custom.d.b bVar, double d, double d2) {
        if (bVar.b >= d && bVar.b <= d2) {
            c(a.D, bVar.b);
        }
        a(bVar.k, d, d2);
    }

    public void b(com.corrodinggames.rts.game.units.custom.d.b bVar, double d, double d2) {
        if (bVar.b >= d && bVar.b <= d2) {
            c(a.D, -bVar.b);
        }
        b(bVar.k, d, d2);
    }

    public void a(com.corrodinggames.rts.game.units.custom.d.b bVar) {
        c(a.D, bVar.b);
        b(bVar.k);
    }

    public void b(f fVar) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            b(eVar.a, eVar.b);
        }
    }

    public void a(f fVar, double d, double d2) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.b >= d && eVar.b <= d2) {
                b(eVar.a, eVar.b);
            }
        }
    }

    public void a(f fVar, double d) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            b(eVar.a, eVar.b * d);
        }
    }

    public void c(f fVar) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            d(eVar.a, eVar.b);
        }
    }

    public void b(f fVar, double d, double d2) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.b >= d && eVar.b <= d2) {
                d(eVar.a, eVar.b);
            }
        }
    }

    public static f a(f fVar, f fVar2) {
        f fVar3 = new f();
        fVar3.b(fVar);
        fVar3.b(fVar2);
        return fVar3;
    }

    public static f b(f fVar, f fVar2) {
        f fVar3 = new f();
        fVar3.b(fVar);
        fVar3.c(fVar2);
        return fVar3;
    }

    public static f b(f fVar, double d) {
        f fVar2 = new f();
        fVar2.a(fVar, d);
        return fVar2;
    }

    public static f d(f fVar) {
        f fVar2 = new f();
        fVar2.b(fVar);
        return fVar2;
    }

    public static int a(f fVar, BaseUnit baseUnit) {
        double dA;
        int iMin = 9999;
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.b > 0.0d) {
                if (eVar.a.t) {
                    dA = baseUnit.team.c(eVar.a);
                } else {
                    dA = baseUnit.a(eVar.a);
                }
                iMin = Utility.min(iMin, (int) (dA / eVar.b));
            }
        }
        return iMin;
    }

    public static boolean b(f fVar, BaseUnit baseUnit) {
        double dA;
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a.t) {
                dA = baseUnit.team.c(eVar.a);
            } else {
                dA = baseUnit.a(eVar.a);
            }
            if (eVar.b > dA) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(f fVar, BaseUnit baseUnit, double d) {
        double dA;
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a.t) {
                dA = baseUnit.team.c(eVar.a);
            } else {
                dA = baseUnit.a(eVar.a);
            }
            if (eVar.b * d > dA) {
                return false;
            }
        }
        return true;
    }

    public static void c(f fVar, BaseUnit baseUnit) {
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a.t) {
                baseUnit.team.getTeamColorEffect().d(eVar.a, eVar.b);
            } else {
                baseUnit.getUnitAICombatRange().d(eVar.a, eVar.b);
            }
        }
    }

    public static void b(f fVar, BaseUnit baseUnit, double d) {
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a.t) {
                baseUnit.team.getTeamColorEffect().d(eVar.a, eVar.b * d);
            } else {
                baseUnit.getUnitAICombatRange().d(eVar.a, eVar.b * d);
            }
        }
    }

    public static void d(f fVar, BaseUnit baseUnit) {
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a.t) {
                baseUnit.team.getTeamColorEffect().b(eVar.a, eVar.b);
            } else {
                baseUnit.getUnitAICombatRange().b(eVar.a, eVar.b);
            }
        }
    }

    public static void c(f fVar, BaseUnit baseUnit, double d) {
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a.t) {
                baseUnit.team.getTeamColorEffect().b(eVar.a, eVar.b * d);
            } else {
                baseUnit.getUnitAICombatRange().b(eVar.a, eVar.b * d);
            }
        }
    }

    public static boolean a(f fVar, BaseUnit baseUnit, BaseUnit baseUnit2) {
        boolean z = false;
        int i = fVar.b.a;
        Object[] objArrA = fVar.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            a aVar = eVar.a;
            double d = eVar.b;
            if (d != 0.0d) {
                double dA = aVar.a(baseUnit);
                double dA2 = aVar.a(baseUnit2);
                if (d >= 0.0d) {
                    if (dA > 0.0d) {
                        double dMin = Utility.min(dA, d);
                        aVar.b(baseUnit, -dMin);
                        aVar.b(baseUnit2, dMin);
                        z = true;
                    }
                } else if (dA2 > 0.0d) {
                    double dMin2 = Utility.min(dA2, -d);
                    aVar.b(baseUnit2, -dMin2);
                    aVar.b(baseUnit, dMin2);
                    z = true;
                }
            }
        }
        return z;
    }

    public String a(boolean z, boolean z2, int i, boolean z3, boolean z4) {
        ae aeVar = new ae();
        a(aeVar, z, z2, i, z3, z4, null, 0);
        return aeVar.a();
    }

    public void a(ae aeVar, boolean z, boolean z2, int i, boolean z3, boolean z4, BaseUnit baseUnit, int i2) {
        String str;
        int i3 = this.b.a;
        if (i3 == 0) {
            return;
        }
        if (z) {
            str = "\n";
        } else {
            str = " | ";
        }
        int i4 = 0;
        Object[] objArrA = this.b.a();
        for (int i5 = 0; i5 < i3; i5++) {
            e eVar = (e) objArrA[i5];
            if ((eVar.b > 0.0d || z4) && i4 < i) {
                a aVar = eVar.a;
                if (z3 || !aVar.a()) {
                    boolean z5 = false;
                    if (aVar.y != null && aVar.z) {
                        z5 = true;
                        int iC = aeVar.c() - 2;
                        if (iC < 2) {
                            iC = 2;
                        }
                        aeVar.a(aVar.y, iC * 3, iC);
                    }
                    String str2 = aVar.a(eVar.b, false, z5) + str;
                    boolean z6 = false;
                    int iIntValue = 0;
                    if (aVar.m != null && aVar.n) {
                        z6 = true;
                        iIntValue = aVar.m.intValue();
                    }
                    if (baseUnit != null && aVar.a(baseUnit) < eVar.b) {
                        z6 = true;
                        iIntValue = i2;
                    }
                    if (z6) {
                        aeVar.a(str2, iIntValue);
                    } else {
                        aeVar.b(str2);
                    }
                    i4++;
                }
            }
        }
    }

    public void a(GameOutputStream gameOutputStream) {
        if (this.b.a == 0) {
            gameOutputStream.writeByte(-1);
            return;
        }
        gameOutputStream.writeByte(0);
        gameOutputStream.writeShort((short) this.b.a);
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            gameOutputStream.writeStringUTF(eVar.a.b);
            gameOutputStream.writeDouble(eVar.b);
        }
    }

    public void a(GameInputStream gameInputStream) {
        if (this.c) {
            throw new RuntimeException("StoredResources are locked");
        }
        if (gameInputStream.readByte() == -1) {
            return;
        }
        int shortValue = gameInputStream.readShortValue();
        this.b.clear();
        for (int i = 0; i < shortValue; i++) {
            a aVarB = a.b(gameInputStream.readUTF());
            double d = gameInputStream.readDouble();
            if (aVarB != null && d != 0.0d) {
                this.b.add(new e(aVarB, d));
            }
        }
    }

    public int d() {
        int i = 0;
        int i2 = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i3 = 0; i3 < i2; i3++) {
            if (((e) objArrA[i3]).b != 0.0d) {
                i++;
            }
        }
        return i;
    }

    public boolean e(f fVar) {
        if (d() != fVar.d()) {
            return false;
        }
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (!Utility.b(eVar.b, fVar.a(eVar.a))) {
                return false;
            }
        }
        return true;
    }

    public boolean f(f fVar) {
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.b > 0.0d && fVar.b(eVar.a) > 0.0d) {
                return true;
            }
        }
        return false;
    }

    public f a(BaseUnit baseUnit) {
        double dA;
        f fVar = new f();
        int i = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a.t) {
                dA = baseUnit.team.c(eVar.a);
            } else {
                dA = baseUnit.a(eVar.a);
            }
            if (dA < eVar.b) {
                fVar.b(eVar.a, eVar.b - dA);
            }
        }
        if (fVar.c()) {
            return a;
        }
        return fVar;
    }

    public String a(BaseUnit baseUnit, String str, int i, boolean z) {
        double dA;
        String str2 = null;
        int i2 = 0;
        int i3 = this.b.a;
        Object[] objArrA = this.b.a();
        for (int i4 = 0; i4 < i3; i4++) {
            e eVar = (e) objArrA[i4];
            if (z || !eVar.a.a()) {
                if (eVar.a.t) {
                    dA = baseUnit.team.c(eVar.a);
                } else {
                    dA = baseUnit.a(eVar.a);
                }
                if (dA < eVar.b) {
                    double d = eVar.b - dA;
                    String strI = eVar.a.i();
                    if (str2 == null) {
                        str2 = strI;
                    } else {
                        str2 = str2 + str + strI;
                    }
                    i2++;
                    if (i2 > i) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        return str2;
    }

    public void g(f fVar) {
        b();
        b(fVar);
    }

    public void c(a aVar) {
        m mVar = this.b;
        int i = mVar.a;
        Object[] objArrA = mVar.a();
        for (int i2 = 0; i2 < i; i2++) {
            if (((e) objArrA[i2]).a == aVar) {
                return;
            }
        }
        e eVar = new e(aVar);
        eVar.b = 0.0d;
        mVar.add(eVar);
    }

    public void e() {
        Collections.sort(this.b, new Comparator() { // from class: com.corrodinggames.rts.game.units.custom.e.f.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(e eVar, e eVar2) {
                if (eVar.a == null || eVar2.a == null) {
                    return 0;
                }
                return Float.compare(eVar.a.x, eVar2.a.x);
            }
        });
    }
}
