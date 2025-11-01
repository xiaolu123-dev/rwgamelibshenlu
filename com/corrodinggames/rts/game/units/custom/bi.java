package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bi.class */
public class bi {
    com.corrodinggames.rts.gameFramework.utility.m a;
    public static final bj b = new bj();

    public static bi a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, bi biVar) {
        String string = iniFile.getString(str, str2, (String) null);
        if (string == null) {
            return biVar;
        }
        return a(customUnitConfig, string, str, str2, false);
    }

    public static bi a(CustomUnitConfig customUnitConfig, String str, String str2, String str3, boolean z) {
        if (customUnitConfig == null) {
            throw new RuntimeException("meta==null");
        }
        return b(customUnitConfig, str, str2, str3, z);
    }

    public static bi b(CustomUnitConfig customUnitConfig, String str, String str2, String str3, boolean z) throws bo, NumberFormatException {
        int iA;
        bi biVar = new bi();
        if (str == null || VariableScope.nullOrMissingString.equals(str) || "NONE".equalsIgnoreCase(str)) {
            return biVar;
        }
        if (customUnitConfig == null) {
            throw new bo("meta required");
        }
        Iterator it = com.corrodinggames.rts.gameFramework.utility.al.a(str, ",", false).iterator();
        while (it.hasNext()) {
            String strTrim = ((String) it.next()).trim();
            if (!VariableScope.nullOrMissingString.equals(strTrim)) {
                String strTrim2 = null;
                if (strTrim.contains("(") && strTrim.contains(")")) {
                    String[] strArrSplit = strTrim.split("\\(");
                    if (strArrSplit.length != 2) {
                        throw new bo("[" + str2 + "]" + str3 + " UnitList: Unexpected format for '" + strTrim + "' of " + str);
                    }
                    strTrim = strArrSplit[0];
                    strTrim2 = strArrSplit[1].trim();
                }
                String[] strArrSplit2 = strTrim.split("\\*");
                String str4 = strArrSplit2[0];
                int i = 1;
                if (strArrSplit2.length >= 2) {
                    i = Integer.parseInt(strArrSplit2[1]);
                }
                bk bkVar = new bk(customUnitConfig.b(str4, str3, str2));
                if (biVar.a == null) {
                    biVar.a = new com.corrodinggames.rts.gameFramework.utility.m();
                }
                bkVar.b = i;
                if (strTrim2 != null) {
                    if (!strTrim2.endsWith(")")) {
                        throw new bo("[" + str2 + "]" + str3 + " UnitList: Expected ')' in '" + strTrim + "' of " + str);
                    }
                    for (String str5 : strTrim2.substring(0, strTrim2.length() - 1).split("\\,")) {
                        if (!str5.trim().equals(VariableScope.nullOrMissingString)) {
                            String[] strArrSplit3 = str5.split("\\=");
                            if (strArrSplit3.length != 2) {
                                throw new RuntimeException("[" + str2 + "]" + str3 + " UnitList: Unexpected key format for '" + strTrim + "' of " + str);
                            }
                            String strTrim3 = strArrSplit3[0].trim();
                            String strTrim4 = strArrSplit3[1].trim();
                            if (strTrim3.equalsIgnoreCase("spawnChance")) {
                                bkVar.c = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("maxSpawnLimit")) {
                                bkVar.d = IniFile.i(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("recursionLimit")) {
                                bkVar.n = IniFile.i(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetX") || strTrim3.equalsIgnoreCase("xOffsetAbsolute")) {
                                bkVar.e = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetY") || strTrim3.equalsIgnoreCase("yOffsetAbsolute")) {
                                bkVar.f = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("xOffsetRelative")) {
                                bkVar.i = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("yOffsetRelative")) {
                                bkVar.j = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetRandomXY")) {
                                float fH = IniFile.h(str2, str3, strTrim4);
                                bkVar.k = fH;
                                bkVar.l = fH;
                            } else if (strTrim3.equalsIgnoreCase("offsetRandomX")) {
                                bkVar.k = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetRandomY")) {
                                bkVar.l = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetHeight")) {
                                bkVar.g = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetRandomDir")) {
                                bkVar.m = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetDir")) {
                                bkVar.h = IniFile.h(str2, str3, strTrim4);
                            } else {
                                throw new bo("[" + str2 + "]" + str3 + " ProjectileList: Unknown parameter '" + strTrim3 + "' for '" + strTrim + "' of " + str);
                            }
                        }
                    }
                }
                biVar.a.add(bkVar);
            }
        }
        if (z && (iA = biVar.a()) > 1) {
            throw new bo("[" + str2 + "]" + str3 + " Too many units: " + iA + ", only single unit is allowed here");
        }
        return biVar;
    }

    public int a() {
        if (this.a == null || this.a.size() == 0) {
            return 0;
        }
        int i = 0;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            i += ((bk) it.next()).b;
        }
        return i;
    }

    public void a(float f, float f2, float f3, float f4, BaseUnit baseUnit, com.corrodinggames.rts.gameFramework.utility.m mVar, boolean z, int i, Projectile projectile, BaseUnit baseUnit2) {
        if (this.a == null || this.a.size() == 0) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        if (baseUnit == null) {
            GameEngine.logInfo("projectile spawn At: Skipping, source unit required");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            bk bkVar = (bk) it.next();
            bh bhVarF = bkVar.a.f();
            if (bhVarF == null) {
                GameEngine.logInfo("projectile spawn At: Skipping, projectileType==null");
            } else {
                for (int i4 = 0; i4 < bkVar.b; i4++) {
                    i3++;
                    if ((bkVar.c >= 1.0f || Utility.copyStream(baseUnit, 0.0f, 1.0f, i3) <= bkVar.c) && i2 < bkVar.d && i <= bkVar.n) {
                        float fCopyStream = f + bkVar.e;
                        float fCopyStream2 = f2 + bkVar.f;
                        float f5 = f3 + bkVar.g;
                        float fCopyStream3 = f4 + bkVar.h;
                        if (bkVar.m != 0.0f) {
                            fCopyStream3 += Utility.copyStream(baseUnit, -bkVar.m, bkVar.m, (i3 * 4) + 3);
                        }
                        if (bkVar.k != 0.0f) {
                            fCopyStream += Utility.copyStream(baseUnit, -bkVar.k, bkVar.k, (i3 * 2) + 1);
                        }
                        if (bkVar.l != 0.0f) {
                            fCopyStream2 += Utility.copyStream(baseUnit, -bkVar.l, bkVar.l, (i3 * 3) + 2);
                        }
                        if (bkVar.i != 0.0f || bkVar.j != 0.0f) {
                            float fFastCos = Utility.fastCos(f4);
                            float fFastSin = Utility.fastSin(f4);
                            float f6 = bkVar.i;
                            float f7 = bkVar.j;
                            fCopyStream += (fFastCos * f7) - (fFastSin * f6);
                            fCopyStream2 += (fFastSin * f7) + (fFastCos * f6);
                        }
                        Projectile projectileA = CustomUnit.a(baseUnit, -1, bhVarF, fCopyStream, fCopyStream2, f5, fCopyStream3);
                        projectileA.aD = i;
                        if (projectile != null && baseUnit != null) {
                            bhVarF.a(baseUnit, projectileA, projectile.l, projectile.n, projectile.o, -1.0f);
                        }
                        a(projectileA, bkVar, baseUnit, projectile, baseUnit2);
                        i2++;
                        if (mVar != null) {
                            mVar.add(projectileA);
                        }
                    }
                }
            }
        }
    }

    public void a(Projectile projectile, bk bkVar, BaseUnit baseUnit, Projectile projectile2, BaseUnit baseUnit2) {
        GameEngine gameEngine = GameEngine.getInstance();
        b.a = projectile;
        b.b = bkVar;
        b.c = baseUnit;
        b.d = projectile2;
        b.e = baseUnit2;
        gameEngine.unitSpatialIndex.a(projectile.posX, projectile.posY, 100.0f, null, 0.0f, b);
    }
}
