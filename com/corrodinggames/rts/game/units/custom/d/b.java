package com.corrodinggames.rts.game.units.custom.d;

import android.graphics.Color;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.e.e;
import com.corrodinggames.rts.game.units.custom.e.f;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.f.ae;
import com.corrodinggames.rts.gameFramework.f.an;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.io.IOException;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/d/b.class */
public class b extends a implements Comparable {
    public int b;
    public float c;
    public float d;
    public float e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public f k = m;
    private static final f m = new f().a();
    public static final b a = a(0);
    static final int l = Color.a(255, 0, 100, 0);

    public int a() {
        return this.b;
    }

    public int b() {
        if (this.k == m) {
            return this.b;
        }
        int i = this.b;
        int i2 = this.k.b.a;
        Object[] objArrA = this.k.b.a();
        for (int i3 = 0; i3 < i2; i3++) {
            e eVar = (e) objArrA[i3];
            if (eVar.b > 0.0d) {
                float fB = eVar.a.b();
                if (fB != 0.0f) {
                    i += (int) (fB * eVar.b);
                }
            }
        }
        return i;
    }

    public static b a(b bVar, b bVar2) {
        b bVar3 = new b();
        bVar3.b = bVar.b + bVar2.b;
        bVar3.c = bVar.c + bVar2.c;
        bVar3.d = bVar.d + bVar2.d;
        bVar3.e = bVar.e + bVar2.e;
        bVar3.f = bVar.f + bVar2.f;
        if (!bVar.k.c() || !bVar2.k.c()) {
            bVar3.k = f.a(bVar.k, bVar2.k);
        }
        return bVar3;
    }

    public static b a(b bVar, float f) {
        b bVar2 = new b();
        bVar2.b = (int) (bVar.b * f);
        bVar2.c = bVar.c * f;
        bVar2.d = bVar.d * f;
        bVar2.e = bVar.e * f;
        bVar2.f = (int) (bVar.f * f);
        if (!bVar.k.c()) {
            bVar2.k = f.b(bVar.k, f);
        }
        return bVar2;
    }

    public static b a(int i) {
        b bVar = new b();
        bVar.b = i;
        return bVar;
    }

    public static b a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, boolean z) {
        String string = iniFile.getString(str, str2, (String) null);
        if (string == null && !z) {
            throw new RuntimeException("Could not find " + str2 + " in configuration file under:" + str);
        }
        try {
            return b(customUnitConfig, string);
        } catch (bo e) {
            throw new bo("[" + str + "]" + str2 + ": " + e.getMessage());
        }
    }

    public static b a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, b bVar) throws bo {
        String string = iniFile.getString(str, str2, (String) null);
        if (string == null) {
            return bVar;
        }
        try {
            return b(customUnitConfig, string);
        } catch (bo e) {
            throw new bo("[" + str + "]" + str2 + ": " + e.getMessage());
        }
    }

    public static b b(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, b bVar) throws bo {
        String string = iniFile.getString(str, str2, (String) null);
        if (string == null) {
            return bVar;
        }
        try {
            return a(customUnitConfig, string);
        } catch (bo e) {
            throw new bo("[" + str + "]" + str2 + ": " + e.getMessage());
        }
    }

    public static void b(int i) throws bo {
        if (i < 0 || i > 31) {
            throw new bo("Flag id must be between 0-31 (is:" + i + ")");
        }
    }

    public static int a(int i, String str) throws bo, NumberFormatException {
        if (str.contains("-")) {
            String[] strArrSplitByChar = Utility.splitByChar(str, '-');
            if (strArrSplitByChar.length != 2) {
                throw new bo("Unexpected flag id: " + str);
            }
            int i2 = Integer.parseInt(strArrSplitByChar[0]);
            int i3 = Integer.parseInt(strArrSplitByChar[1]);
            b(i2);
            b(i3);
            if (i3 < i2) {
                throw new bo("end<start in flag id: " + str);
            }
            for (int i4 = i2; i4 <= i3; i4++) {
                i |= 1 << i4;
            }
            return i;
        }
        int i5 = Integer.parseInt(str);
        b(i5);
        return i | (1 << i5);
    }

    public static b a(CustomUnitConfig customUnitConfig, String str) throws bo, NumberFormatException {
        b bVarB = b(customUnitConfig, str);
        if (bVarB != null && bVarB.f != 0) {
            throw new bo("Ammo not supported on streaming price:" + str);
        }
        return bVarB;
    }

    public static b b(CustomUnitConfig customUnitConfig, String str) throws bo, NumberFormatException {
        String strTrim;
        String strTrim2;
        if (str == null) {
            return a;
        }
        b bVar = new b();
        for (String str2 : str.split(",|\\|")) {
            String strTrim3 = str2.trim();
            if (!strTrim3.equals(VariableScope.nullOrMissingString)) {
                String[] strArrSplit = strTrim3.split("=|:");
                if (strArrSplit.length == 1) {
                    strTrim = "credits";
                    strTrim2 = strArrSplit[0];
                } else if (strArrSplit.length == 2) {
                    strTrim = strArrSplit[0].trim();
                    strTrim2 = strArrSplit[1].trim();
                } else {
                    throw new bo("Unknown price format:" + str);
                }
                try {
                    if (strTrim.equals("credits")) {
                        bVar.b = Integer.parseInt(strTrim2);
                    } else if (strTrim.equals("energy")) {
                        bVar.c = Float.parseFloat(strTrim2);
                    } else if (strTrim.equals("hp")) {
                        bVar.d = Float.parseFloat(strTrim2);
                    } else if (strTrim.equals("shield")) {
                        bVar.e = Float.parseFloat(strTrim2);
                    } else if (strTrim.equals("ammo")) {
                        bVar.f = Integer.parseInt(strTrim2);
                    } else if (strTrim.equals("hasFlag")) {
                        bVar.i = a(bVar.i, strTrim2);
                    } else if (strTrim.equals("hasMissingFlag")) {
                        bVar.j = a(bVar.j, strTrim2);
                    } else if (strTrim.equals("setFlag")) {
                        bVar.g = a(bVar.g, strTrim2);
                    } else if (strTrim.equals("unsetFlag")) {
                        bVar.h = a(bVar.h, strTrim2);
                    } else {
                        com.corrodinggames.rts.game.units.custom.e.a aVarK = customUnitConfig.k(strTrim);
                        if (aVarK != null) {
                            float f = Float.parseFloat(strTrim2);
                            if (bVar.k == m) {
                                bVar.k = new f();
                            }
                            bVar.k.a(aVarK, f);
                        } else {
                            throw new bo("Unknown price type:" + strTrim);
                        }
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    String str3 = "Bad price number:" + strTrim2 + " in " + str;
                    if (0 != 0) {
                        str3 = str3 + " (Hint: A whole number was expected)";
                    }
                    throw new bo(str3);
                }
            }
        }
        if (bVar.k != m) {
            bVar.k.a();
        }
        if (!bVar.d()) {
            return a;
        }
        return bVar;
    }

    public int a(BaseUnit baseUnit, boolean z) {
        int iMin = 9999;
        if (!z && this.b > 0) {
            iMin = Utility.min(9999, (int) (baseUnit.team.credits / this.b));
        }
        if (this.c > 0.0f) {
            iMin = Utility.min(iMin, (int) (baseUnit.cB / this.c));
        }
        if (this.d > 0.0f) {
            iMin = Utility.min(iMin, (int) (baseUnit.currentHealth / this.d));
        }
        if (this.e > 0.0f) {
            iMin = Utility.min(iMin, (int) (baseUnit.shield / this.e));
        }
        if (this.f > 0) {
            iMin = Utility.min(iMin, baseUnit.unitLevel / this.f);
        }
        if (!this.k.c()) {
            iMin = Utility.min(iMin, f.a(this.k, baseUnit));
        }
        if (!f(baseUnit)) {
            iMin = 0;
        }
        return iMin;
    }

    @Override // com.corrodinggames.rts.game.units.custom.d.a
    public boolean b(BaseUnit baseUnit, double d) {
        if (this.b > 0 && !baseUnit.team.getTeamColorName(this.b * d)) {
            return false;
        }
        if (this.c > 0.0f && baseUnit.cB < this.c * d) {
            return false;
        }
        if (this.d > 0.0f && baseUnit.currentHealth < this.d * d) {
            return false;
        }
        if (this.e > 0.0f && baseUnit.shield < this.e * d) {
            return false;
        }
        if ((this.f > 0 && baseUnit.unitLevel < this.f * d) || !f(baseUnit)) {
            return false;
        }
        if (!this.k.c() && !f.a(this.k, baseUnit, d)) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.custom.d.a
    public boolean b(BaseUnit baseUnit) {
        if (this.b > 0 && !baseUnit.team.getTeamColorName(this.b)) {
            return false;
        }
        if (this.c > 0.0f && baseUnit.cB < this.c) {
            return false;
        }
        if (this.d > 0.0f && baseUnit.currentHealth < this.d) {
            return false;
        }
        if (this.e > 0.0f && baseUnit.shield < this.e) {
            return false;
        }
        if ((this.f > 0 && baseUnit.unitLevel < this.f) || !f(baseUnit)) {
            return false;
        }
        if (!this.k.c() && !f.b(this.k, baseUnit)) {
            return false;
        }
        return true;
    }

    public boolean a(BaseUnit baseUnit, BaseUnit baseUnit2) {
        boolean z = false;
        if (!this.k.c() && f.a(this.k, baseUnit, baseUnit2)) {
            z = true;
        }
        return z;
    }

    public static void d(BaseUnit baseUnit) {
        if (baseUnit.cB < 0.0f) {
            baseUnit.cB = 0.0f;
        }
        if (baseUnit.cB > baseUnit.getUnitAnimationTime()) {
            baseUnit.cB = baseUnit.getUnitAnimationTime();
        }
        if (baseUnit.shield < 0.0f) {
            baseUnit.shield = 0.0f;
        }
        if (baseUnit.shield > baseUnit.unitEnergyMax) {
            baseUnit.shield = baseUnit.unitEnergyMax;
        }
        if (baseUnit.currentHealth > baseUnit.maxHealth) {
            baseUnit.currentHealth = baseUnit.maxHealth;
        }
        if (baseUnit.unitLevel < 0) {
            baseUnit.unitLevel = 0;
        }
    }

    public void e(BaseUnit baseUnit) {
        if (this.h != 0) {
            baseUnit.unitExperience &= this.h ^ (-1);
        }
        if (this.g != 0) {
            baseUnit.unitExperience |= this.g;
        }
    }

    public int c(int i) {
        if (this.h != 0) {
            i &= this.h ^ (-1);
        }
        if (this.g != 0) {
            i |= this.g;
        }
        return i;
    }

    public static boolean a(int i, int i2) {
        return (i & (1 << i2)) != 0;
    }

    public boolean f(BaseUnit baseUnit) {
        if (this.i != 0 && !b(baseUnit.unitExperience, this.i)) {
            return false;
        }
        if (this.j != 0 && c(baseUnit.unitExperience, this.j)) {
            return false;
        }
        return true;
    }

    public static boolean b(int i, int i2) {
        return (i2 & i) == i2;
    }

    public static boolean c(int i, int i2) {
        return (i2 & i) != 0;
    }

    @Override // com.corrodinggames.rts.game.units.custom.d.a
    public void a(BaseUnit baseUnit) {
        baseUnit.team.credits -= this.b;
        baseUnit.cB -= this.c;
        baseUnit.currentHealth -= this.d;
        baseUnit.shield -= this.e;
        baseUnit.unitLevel -= this.f;
        e(baseUnit);
        if (!this.k.c()) {
            f.c(this.k, baseUnit);
        }
        d(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.custom.d.a
    public void a(BaseUnit baseUnit, double d) {
        baseUnit.team.credits -= this.b * d;
        baseUnit.cB = (float) (baseUnit.cB - (this.c * d));
        baseUnit.currentHealth = (float) (baseUnit.currentHealth - (this.d * d));
        baseUnit.shield = (float) (baseUnit.shield - (this.e * d));
        baseUnit.unitLevel = (int) (baseUnit.unitLevel - (this.f * d));
        e(baseUnit);
        if (!this.k.c()) {
            f.b(this.k, baseUnit, d);
        }
        d(baseUnit);
    }

    public void g(BaseUnit baseUnit) {
        if (this.b > 0) {
            baseUnit.team.b(this.b);
        } else {
            baseUnit.team.credits += this.b;
        }
        baseUnit.cB += this.c;
        baseUnit.currentHealth += this.d;
        baseUnit.shield += this.e;
        baseUnit.unitLevel += this.f;
        e(baseUnit);
        if (!this.k.c()) {
            f.d(this.k, baseUnit);
        }
        d(baseUnit);
    }

    public void h(BaseUnit baseUnit) {
        baseUnit.team.credits += this.b;
        baseUnit.cB += this.c;
        baseUnit.currentHealth += this.d;
        baseUnit.shield += this.e;
        baseUnit.unitLevel += this.f;
        e(baseUnit);
        if (!this.k.c()) {
            f.d(this.k, baseUnit);
        }
        d(baseUnit);
    }

    public void a(BaseUnit baseUnit, double d, boolean z) {
        if (z) {
            baseUnit.team.credits += this.b * d;
        }
        baseUnit.cB = (float) (baseUnit.cB + (this.c * d));
        baseUnit.currentHealth = (float) (baseUnit.currentHealth + (this.d * d));
        baseUnit.shield = (float) (baseUnit.shield + (this.e * d));
        baseUnit.unitLevel = (int) (baseUnit.unitLevel + (this.f * d));
        e(baseUnit);
        if (!this.k.c()) {
            f.c(this.k, baseUnit, d);
        }
        d(baseUnit);
    }

    public boolean c() {
        if (this == a) {
            return true;
        }
        if (this.b != 0 || this.c != 0.0f || this.d != 0.0f || this.e != 0.0f || this.f != 0 || !this.k.c()) {
            return false;
        }
        return true;
    }

    public boolean d() {
        if (this == a) {
            return false;
        }
        if (this.b != 0 || this.c != 0.0f || this.d != 0.0f || this.e != 0.0f || this.f != 0 || this.g != 0 || this.h != 0 || this.i != 0 || this.j != 0 || !this.k.c()) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this == a) {
            return false;
        }
        if (this.b != 0 || this.c != 0.0f || this.d != 0.0f || this.e != 0.0f || this.f != 0 || this.g != 0 || this.h != 0) {
            return true;
        }
        return false;
    }

    public String a(boolean z, boolean z2, int i, boolean z3) {
        ae aeVar = new ae();
        a(aeVar, z, z2, i, z3);
        return aeVar.a();
    }

    public void a(ae aeVar, boolean z, boolean z2, int i, boolean z3, BaseUnit baseUnit, int i2) {
        b(aeVar, z, z2, i, z3, baseUnit, i2);
    }

    private void a(ae aeVar, boolean z, boolean z2, int i, boolean z3) {
        b(aeVar, z, z2, i, z3, null, 0);
    }

    private void b(ae aeVar, boolean z, boolean z2, int i, boolean z3, BaseUnit baseUnit, int i2) {
        String str;
        if (z) {
            str = "\n";
        } else {
            str = " | ";
        }
        int i3 = 0;
        if (this.b > 0 && 0 < i) {
            int i4 = l;
            if (baseUnit != null && baseUnit.team.credits < this.b) {
                i4 = i2;
            }
            aeVar.a("$" + this.b + str, i4);
            i3 = 0 + 1;
        }
        if (z2) {
            if (this.c > 0.0f && i3 < i) {
                aeVar.b(Utility.min(this.c) + " energy" + str);
                i3++;
            }
            if (this.d > 0.0f && i3 < i) {
                aeVar.b(Utility.min(this.d) + " hp" + str);
                i3++;
            }
            if (this.e > 0.0f && i3 < i) {
                aeVar.b(Utility.min(this.e) + " shield" + str);
                i3++;
            }
            if (this.f > 0 && i3 < i) {
                aeVar.b(Utility.min(this.f) + " ammo" + str);
                i3++;
            }
        }
        if (!this.k.c()) {
            this.k.a(aeVar, z, z2, i - i3, z3, false, baseUnit, i2);
        }
        aeVar.a(str);
    }

    public b i(BaseUnit baseUnit) {
        b bVar = new b();
        if (this.b > 0 && baseUnit.team.credits < this.b) {
            bVar.b = this.b - ((int) baseUnit.team.credits);
        }
        if (!this.k.c()) {
            bVar.k = this.k.a(baseUnit);
        }
        return bVar;
    }

    public String a(BaseUnit baseUnit, int i, boolean z) {
        String strA;
        String str = null;
        if (this.b > 0 && 0 < i && baseUnit.team.credits < this.b) {
            if (0 == 0) {
                str = VariableScope.nullOrMissingString;
            }
            str = str + "credits, ";
            int i2 = 0 + 1;
        }
        if (!this.k.c() && (strA = this.k.a(baseUnit, ", ", i, z)) != null) {
            if (str == null) {
                str = VariableScope.nullOrMissingString;
            }
            str = str + strA;
        }
        if (str != null) {
            return Utility.booleanToString(str, ", ");
        }
        return null;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(b bVar) {
        return this.b - bVar.b;
    }

    public static void a(GameOutputStream gameOutputStream, b bVar) {
        gameOutputStream.writeBoolean(bVar != null);
        if (bVar != null) {
            bVar.a(gameOutputStream);
        }
    }

    public void a(GameOutputStream gameOutputStream) throws IOException {
        boolean z = false;
        boolean z2 = false;
        if (this.c != 0.0f || this.d != 0.0f || this.e != 0.0f || this.f != 0) {
            z = true;
        }
        if (this.g != 0 || this.h != 0 || this.i != 0 || this.j != 0) {
            z = true;
        }
        if (!this.k.c()) {
            z2 = true;
        }
        byte b = 0;
        if (z) {
            b = (byte) (0 | 1);
        }
        if (z2) {
            b = (byte) (b | 2);
        }
        gameOutputStream.writeByte(b);
        gameOutputStream.writeInt(this.b);
        if (z) {
            gameOutputStream.writeFloat(this.c);
            gameOutputStream.writeFloat(this.d);
            gameOutputStream.writeFloat(this.e);
            gameOutputStream.writeInt(this.f);
            gameOutputStream.writeInt(this.g);
            gameOutputStream.writeInt(this.h);
            gameOutputStream.writeInt(this.i);
            gameOutputStream.writeInt(this.j);
        }
        if (z2) {
            this.k.a(gameOutputStream);
        }
    }

    public static b a(GameInputStream gameInputStream) {
        if (gameInputStream.readBoolean()) {
            return b(gameInputStream);
        }
        return null;
    }

    public static b b(GameInputStream gameInputStream) {
        b bVar = new b();
        byte b = gameInputStream.readByte();
        boolean zB = b(b, 1);
        boolean zB2 = b(b, 2);
        bVar.b = gameInputStream.readInt();
        if (zB) {
            bVar.c = gameInputStream.readFloat();
            bVar.d = gameInputStream.readFloat();
            bVar.e = gameInputStream.readFloat();
            bVar.f = gameInputStream.readInt();
            bVar.g = gameInputStream.readInt();
            bVar.h = gameInputStream.readInt();
            bVar.i = gameInputStream.readInt();
            bVar.j = gameInputStream.readInt();
        }
        if (zB2) {
            bVar.k = new f();
            bVar.k.a(gameInputStream);
        }
        return bVar;
    }

    public boolean b(BaseUnit baseUnit, boolean z) {
        if (c(baseUnit, z)) {
            d(baseUnit, z);
            return true;
        }
        return false;
    }

    public boolean c(BaseUnit baseUnit, boolean z) {
        if (this.b > 0 && !baseUnit.team.isTeamIndexActive(this.b)) {
            return false;
        }
        if (z) {
            return an.c(baseUnit, this);
        }
        return b(baseUnit);
    }

    public void d(BaseUnit baseUnit, boolean z) {
        baseUnit.team.energy -= this.b;
        baseUnit.team.teamUnitCount = 0;
        if (z) {
            an.a(baseUnit, this);
        }
    }

    public void e(BaseUnit baseUnit, boolean z) {
        baseUnit.team.energy += this.b;
        baseUnit.team.teamUnitCount = 0;
        if (z) {
            an.b(baseUnit, this);
        }
    }

    public static boolean b(b bVar, b bVar2) {
        if (bVar2 == bVar) {
            return true;
        }
        if (bVar2 == null || bVar == null) {
            return false;
        }
        return bVar2.b(bVar);
    }

    public boolean b(b bVar) {
        if (this.b != bVar.b || this.d != bVar.d || this.e != bVar.e || this.f != bVar.f || this.k.c() != bVar.k.c()) {
            return false;
        }
        if (!this.k.c() && !bVar.k.c() && !this.k.e(bVar.k)) {
            return false;
        }
        return true;
    }

    public boolean c(b bVar) {
        if (this.b > 0 && bVar.b > 0) {
            return true;
        }
        if (this.d > 0.0f && bVar.d > 0.0f) {
            return true;
        }
        if (this.e > 0.0f && bVar.e > 0.0f) {
            return true;
        }
        if (this.f > 0 && bVar.f > 0) {
            return true;
        }
        if (!this.k.c() && !bVar.k.c() && this.k.f(bVar.k)) {
            return true;
        }
        return false;
    }
}
