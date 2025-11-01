package com.corrodinggames.rts.game.units.custom.d;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBooleanLoader;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import com.corrodinggames.rts.gameFramework.utility.al;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/d/c.class */
public class c extends a {
    public final m a = new m();
    boolean b;
    public int c;
    public int d;
    public int e;
    public int f;

    public static c a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, c cVar) throws bo {
        String string = iniFile.getString(str, str2, (String) null);
        if (string == null) {
            return cVar;
        }
        try {
            return a(customUnitConfig, string);
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw new bo("[" + str + "]" + str2 + ": " + e.getMessage());
        }
    }

    public static c a(CustomUnitConfig customUnitConfig, String str) {
        return a(customUnitConfig, str, false);
    }

    public static c a(CustomUnitConfig customUnitConfig, String str, boolean z) throws bo {
        String strTrim;
        String strSubstring;
        c cVar = new c();
        Iterator it = al.a(str, ",", "|", false).iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            int iA = al.a(str2, "=", ":");
            if (iA == -1) {
                if (!z) {
                    throw new bo("Unknown price format:" + str);
                }
                strTrim = "credits";
                strSubstring = str2;
            } else {
                strTrim = str2.substring(0, iA).trim();
                strSubstring = str2.substring(iA + 1);
            }
            if (strTrim.equals("hasFlag")) {
                cVar.e = b.a(cVar.e, strSubstring);
            } else if (strTrim.equals("hasMissingFlag")) {
                cVar.f = b.a(cVar.f, strSubstring);
            } else if (strTrim.equals("setFlag")) {
                cVar.c = b.a(cVar.c, strSubstring);
            } else if (strTrim.equals("unsetFlag")) {
                cVar.d = b.a(cVar.d, strSubstring);
            } else {
                com.corrodinggames.rts.game.units.custom.e.a aVarJ = customUnitConfig.j(strTrim);
                if (aVarJ == null) {
                    throw new bo("Could not find resource type:" + strTrim + " from [" + str + "]");
                }
                LogicBoolean numberBlock = LogicBooleanLoader.parseNumberBlock(customUnitConfig, strSubstring);
                if (numberBlock == null) {
                    throw new bo("Value missing for:" + strTrim + " from [" + str + "]");
                }
                if (!(numberBlock instanceof LogicBoolean.StaticValueBoolean)) {
                    cVar.b = true;
                }
                cVar.a.add(new d(aVarJ, numberBlock));
            }
        }
        return cVar;
    }

    @Override // com.corrodinggames.rts.game.units.custom.d.a
    public boolean b(BaseUnit baseUnit) {
        return b(baseUnit, 1.0d);
    }

    @Override // com.corrodinggames.rts.game.units.custom.d.a
    public boolean b(BaseUnit baseUnit, double d) {
        double number;
        if (!(baseUnit instanceof UnitEntity)) {
            return false;
        }
        UnitEntity unitEntity = (UnitEntity) baseUnit;
        int i = this.a.a;
        Object[] objArrA = this.a.a();
        for (int i2 = 0; i2 < i; i2++) {
            d dVar = (d) objArrA[i2];
            if (dVar.c != null) {
                number = dVar.c.readNumber(unitEntity) * d;
            } else {
                number = dVar.b * d;
            }
            if (number > 0.0d && dVar.a.a(unitEntity) < number) {
                return false;
            }
        }
        if (!g(unitEntity)) {
            return false;
        }
        return true;
    }

    public void d(BaseUnit baseUnit) {
        double number;
        if (!(baseUnit instanceof UnitEntity)) {
            GameEngine.n("DynamicResourcePrice doesn't work on: " + baseUnit.getUnitShortName());
            return;
        }
        UnitEntity unitEntity = (UnitEntity) baseUnit;
        int i = this.a.a;
        Object[] objArrA = this.a.a();
        for (int i2 = 0; i2 < i; i2++) {
            d dVar = (d) objArrA[i2];
            if (dVar.c != null) {
                number = dVar.c.readNumber(unitEntity);
            } else {
                number = dVar.b;
            }
            dVar.a.a(unitEntity, number);
        }
        f(unitEntity);
        b.d(unitEntity);
    }

    @Override // com.corrodinggames.rts.game.units.custom.d.a
    public void a(BaseUnit baseUnit) {
        a(baseUnit, 1.0d);
    }

    @Override // com.corrodinggames.rts.game.units.custom.d.a
    public void a(BaseUnit baseUnit, double d) {
        double number;
        if (!(baseUnit instanceof UnitEntity)) {
            GameEngine.n("DynamicResourcePrice doesn't work on: " + baseUnit.getUnitShortName());
            return;
        }
        UnitEntity unitEntity = (UnitEntity) baseUnit;
        int i = this.a.a;
        Object[] objArrA = this.a.a();
        for (int i2 = 0; i2 < i; i2++) {
            d dVar = (d) objArrA[i2];
            if (dVar.c != null) {
                number = dVar.c.readNumber(unitEntity);
            } else {
                number = dVar.b;
            }
            dVar.a.b(unitEntity, (-number) * d);
        }
        f(unitEntity);
        b.d(unitEntity);
    }

    public void e(BaseUnit baseUnit) {
        double number;
        if (!(baseUnit instanceof UnitEntity)) {
            GameEngine.n("DynamicResourcePrice doesn't work on: " + baseUnit.getUnitShortName());
            return;
        }
        UnitEntity unitEntity = (UnitEntity) baseUnit;
        int i = this.a.a;
        Object[] objArrA = this.a.a();
        for (int i2 = 0; i2 < i; i2++) {
            d dVar = (d) objArrA[i2];
            if (dVar.c != null) {
                number = dVar.c.readNumber(unitEntity);
            } else {
                number = dVar.b;
            }
            dVar.a.b(unitEntity, number);
        }
        f(unitEntity);
        b.d(unitEntity);
    }

    public void f(BaseUnit baseUnit) {
        if (this.d != 0) {
            baseUnit.unitExperience &= this.d ^ (-1);
        }
        if (this.c != 0) {
            baseUnit.unitExperience |= this.c;
        }
    }

    public boolean g(BaseUnit baseUnit) {
        if (this.e != 0 && !a(baseUnit.unitExperience, this.e)) {
            return false;
        }
        if (this.f != 0 && b(baseUnit.unitExperience, this.f)) {
            return false;
        }
        return true;
    }

    public static boolean a(int i, int i2) {
        return (i2 & i) == i2;
    }

    public static boolean b(int i, int i2) {
        return (i2 & i) != 0;
    }
}
