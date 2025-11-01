package com.corrodinggames.rts.game.units.custom.b;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.bn;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.m.aa;
import com.corrodinggames.rts.gameFramework.m.ag;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/b/c.class */
public class c extends a {
    com.corrodinggames.rts.gameFramework.utility.m c = new com.corrodinggames.rts.gameFramework.utility.m();
    com.corrodinggames.rts.gameFramework.utility.m d = new com.corrodinggames.rts.gameFramework.utility.m();
    com.corrodinggames.rts.gameFramework.utility.m e = new com.corrodinggames.rts.gameFramework.utility.m();
    com.corrodinggames.rts.gameFramework.utility.m f = new com.corrodinggames.rts.gameFramework.utility.m();
    com.corrodinggames.rts.gameFramework.utility.m g = new com.corrodinggames.rts.gameFramework.utility.m();
    boolean h;
    static Paint a = new Paint();
    static ag b = new ag();
    static final PointF i = new PointF();
    static final g j = new g(VariableScope.nullOrMissingString);
    static final Rect k = new Rect();
    static final RectF l = new RectF();

    /* JADX INFO: Access modifiers changed from: private */
    public static d c(CustomUnitConfig customUnitConfig, String str) {
        Iterator it = customUnitConfig.q.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (str.equalsIgnoreCase(dVar.a)) {
                return dVar;
            }
        }
        return null;
    }

    public static g a(CustomUnitConfig customUnitConfig, String str) {
        if (str == null || str.equals(VariableScope.nullOrMissingString) || str.equalsIgnoreCase("NONE")) {
            return null;
        }
        g gVar = new g(str);
        customUnitConfig.a(gVar);
        return gVar;
    }

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile) {
        String str;
        com.corrodinggames.rts.gameFramework.utility.m mVar;
        c cVar = null;
        Iterator it = iniFile.e("decal_").iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            customUnitConfig.a("1.15p9", 115009, str2, "decals");
            String strSubstring = str2.substring("decal_".length());
            d dVar = new d();
            dVar.a = strSubstring;
            if (strSubstring.contains(",")) {
                throw new bo("[" + str2 + "]Decal name: '" + strSubstring + "' cannot have ','");
            }
            if (strSubstring.contains(" ")) {
                throw new bo("[" + str2 + "]Decal name: '" + strSubstring + "' cannot have spaces");
            }
            if (strSubstring.contains("(")) {
                throw new bo("[" + str2 + "]Decal name: '" + strSubstring + "' cannot have '('");
            }
            dVar.G = (f) iniFile.getEnum(str2, "layer", f.onTop, f.class);
            dVar.H = iniFile.getFloat(str2, "order", Float.valueOf(0.0f)).floatValue();
            dVar.c = iniFile.getBoolean(str2, "onlyWhenSelectedByOwnPlayer", (Boolean) false).booleanValue();
            dVar.d = iniFile.getBoolean(str2, "onlyWhenSelectedByEnemyPlayer", (Boolean) false).booleanValue();
            dVar.e = iniFile.getBoolean(str2, "onlyWhenSelectedByAllyNotOwnPlayer", (Boolean) false).booleanValue();
            dVar.f = iniFile.getBoolean(str2, "onlyWhenSelectedByAnyPlayer", (Boolean) false).booleanValue();
            int i2 = dVar.c ? 0 + 1 : 0;
            if (dVar.d) {
                i2++;
            }
            if (dVar.e) {
                i2++;
            }
            if (dVar.f) {
                i2++;
            }
            if (i2 >= 2) {
                throw new bo("[" + str2 + "]Doesn't make sense to set more than one onlyWhenSelectedBy* to true at a time.");
            }
            if (i2 > 0) {
                dVar.b = true;
            } else {
                dVar.b = false;
            }
            dVar.g = iniFile.getBoolean(str2, "includeParentsSelection", (Boolean) false).booleanValue();
            dVar.h = (q) iniFile.getEnum(str2, "onlyTeam", q.any, q.class);
            dVar.i = iniFile.getBoolean(str2, "onlyPlayersWithUnitControl", (Boolean) false).booleanValue();
            dVar.j = iniFile.getFloat(str2, "onlyWithZoomLevelOrMore", Float.valueOf(0.0f)).floatValue();
            boolean z = false;
            if (dVar.G == f.beforeUI) {
                z = true;
            }
            dVar.k = iniFile.getBoolean(str2, "onlyWhileActive", (Boolean) false).booleanValue();
            dVar.l = iniFile.getBoolean(str2, "onlyWhileAlive", Boolean.valueOf(z)).booleanValue();
            dVar.m = iniFile.getBoolean(str2, "onlyInPreview", (Boolean) false).booleanValue();
            dVar.n = iniFile.getBoolean(str2, "onlyOnNonPreview", (Boolean) false).booleanValue();
            if (dVar.m && dVar.n) {
                throw new bo("[" + str2 + "]decal with both onlyInPreview and onlyOnNonPreview will never be visible");
            }
            if (dVar.j > 5.0f) {
                throw new bo("[" + str2 + "]decal with onlyWithZoomLevelOrMore:" + dVar.j + " will never be visible");
            }
            if (dVar.j < 0.0f) {
                throw new bo("[" + str2 + "]onlyWithZoomLevelOrMore:" + dVar.j + " cannot be less than zero");
            }
            Integer numB = iniFile.b(str2, "onlyOnBodyFrameOf", (Integer) null);
            if (numB != null) {
                dVar.o = numB.intValue();
                if (dVar.o < 0) {
                    throw new bo("[" + str2 + "]onlyOnBodyFrameOf cannot be: " + dVar.o);
                }
            }
            LogicBoolean logicBooleanC = iniFile.c(customUnitConfig, str2, "imageScale", null);
            if (logicBooleanC != null) {
                if (LogicBoolean.isStaticNumber(logicBooleanC)) {
                    dVar.p = LogicBoolean.getKnownStaticNumber(logicBooleanC);
                } else {
                    dVar.q = true;
                    dVar.r = logicBooleanC;
                }
            }
            LogicBoolean logicBooleanC2 = iniFile.c(customUnitConfig, str2, "imageScaleX", null);
            LogicBoolean logicBooleanC3 = iniFile.c(customUnitConfig, str2, "imageScaleY", null);
            if (logicBooleanC2 != null || logicBooleanC3 != null) {
                dVar.q = true;
                dVar.s = logicBooleanC2;
                dVar.t = logicBooleanC3;
            }
            Integer numB2 = iniFile.b(str2, "total_frames", (Integer) null);
            if (numB2 != null) {
                dVar.J = numB2.intValue();
                if (dVar.J < 1) {
                    throw new bo("[" + str2 + "] TOTAL_FRAMES cannot be: " + dVar.J + " (must be 1 or more)");
                }
            }
            dVar.M = iniFile.getBoolean(str2, "frame_verticalOrdering", (Boolean) false).booleanValue();
            dVar.K = iniFile.b(str2, "frame_width", (Integer) (-1)).intValue();
            dVar.L = iniFile.b(str2, "frame_height", (Integer) (-1)).intValue();
            if (dVar.K != -1 && dVar.J != -1) {
                throw new bo("[" + str2 + "]TOTAL_FRAMES and frame_width cannot be both set");
            }
            if (dVar.L != -1 && dVar.L <= 0) {
                throw new bo("[" + str2 + "]frame_height cannot be: " + dVar.L);
            }
            if (dVar.K != -1 && dVar.K <= 0) {
                throw new bo("[" + str2 + "]frame_width cannot be: " + dVar.K);
            }
            if (dVar.J != -1 && dVar.J <= 0) {
                throw new bo("[" + str2 + "]TOTAL_FRAMES cannot be: " + dVar.J);
            }
            if (dVar.L != -1 || dVar.K != -1 || dVar.J != -1) {
                dVar.I = true;
            }
            boolean zBooleanValue = iniFile.getBoolean(str2, "teamColors", (Boolean) false).booleanValue();
            Texture textureA = customUnitConfig.a(iniFile, str2, "image");
            if (textureA != null) {
                e eVar = new e();
                eVar.a = textureA;
                if (eVar.a != null && zBooleanValue) {
                    eVar.b = customUnitConfig.a(textureA, customUnitConfig.baseDamage);
                }
                eVar.a(dVar);
                dVar.v = eVar;
                dVar.u = true;
            }
            String string = iniFile.getString(str2, "imageStack", (String) null);
            if (string != null && !string.equals(VariableScope.nullOrMissingString)) {
                dVar.u = true;
                ArrayList arrayList = new ArrayList();
                for (String str3 : string.split(",")) {
                    String strTrim = str3.trim();
                    boolean zG = zBooleanValue;
                    String strTrim2 = null;
                    if (strTrim.contains("(") && strTrim.contains(")")) {
                        String[] strArrB = al.b(strTrim, "(");
                        if (strArrB == null) {
                            throw new bo("[" + str2 + "]imageStack: Unexpected format for: " + string);
                        }
                        strTrim = strArrB[0];
                        strTrim2 = strArrB[1].trim();
                    }
                    String[] strArrSplit = strTrim.split("\\*");
                    String str4 = strArrSplit[0];
                    int i3 = 1;
                    if (strArrSplit.length >= 2) {
                        i3 = Integer.parseInt(strArrSplit[1]);
                    }
                    if (strTrim2 != null) {
                        if (!strTrim2.endsWith(")")) {
                            throw new bo("[" + str2 + "]imageStack: Missing ')' in: " + string);
                        }
                        Iterator it2 = al.a(strTrim2.substring(0, strTrim2.length() - 1), ",", false, false).iterator();
                        while (it2.hasNext()) {
                            String str5 = (String) it2.next();
                            if (!str5.trim().equals(VariableScope.nullOrMissingString)) {
                                String[] strArrB2 = al.b(str5, "=");
                                if (strArrB2 == null) {
                                    throw new RuntimeException("[" + str2 + "]imageStack: Unexpected key format for: " + string);
                                }
                                String strTrim3 = strArrB2[0].trim();
                                String strTrim4 = strArrB2[1].trim();
                                if (strTrim3.equalsIgnoreCase("teamColors")) {
                                    zG = IniFile.g(str2, "imageStack", strTrim4);
                                } else if (strTrim3.equalsIgnoreCase("teamColor")) {
                                    zG = IniFile.g(str2, "imageStack", strTrim4);
                                } else {
                                    throw new RuntimeException("[" + str2 + "]imageStack: Unknown parameter: " + strTrim3);
                                }
                            }
                        }
                    }
                    e eVar2 = new e();
                    eVar2.a = customUnitConfig.a(customUnitConfig.generation_free_in_sandbox, str4, customUnitConfig.turretMultiTargeting, str2, "imageStack");
                    if (eVar2.a == null) {
                        throw new bo("[" + str2 + "]failed to load image " + str4);
                    }
                    if (zG) {
                        eVar2.b = customUnitConfig.a(eVar2.a, customUnitConfig.baseDamage);
                    }
                    eVar2.a(dVar);
                    for (int i4 = 0; i4 < i3; i4++) {
                        arrayList.add(eVar2);
                    }
                }
                if (arrayList.size() > 0) {
                    dVar.w = (e[]) arrayList.toArray(new e[0]);
                }
            }
            dVar.x = iniFile.getFloat(str2, "stack_hOffset", Float.valueOf(1.0f)).floatValue();
            dVar.y = iniFile.b(str2, "stack_frameOffset", (Integer) 0).intValue();
            dVar.A = iniFile.c(customUnitConfig, str2, "stack_indexStart", null);
            dVar.B = iniFile.c(customUnitConfig, str2, "stack_indexCount", null);
            Boolean bool = iniFile.getBoolean(str2, "stack_drawInReverseOrder", (Boolean) null);
            if ((bool != null && bool.booleanValue()) || (bool == null && dVar.x < 0.0f)) {
                dVar.z = true;
            }
            dVar.N = iniFile.getLogicBooleanWithReturnType(customUnitConfig, str2, "frame", (LogicBoolean) null, LogicBoolean.ReturnType.number);
            dVar.O = iniFile.b(str2, "addBodyFrameMultipliedBy", (Integer) 0).intValue();
            dVar.F = iniFile.getLogicBoolean(customUnitConfig, str2, "isVisible", (LogicBoolean) null);
            dVar.R = iniFile.getFloat(str2, "xOffsetRelative", Float.valueOf(0.0f)).floatValue();
            dVar.S = iniFile.getFloat(str2, "yOffsetRelative", Float.valueOf(0.0f)).floatValue();
            dVar.W = iniFile.c(customUnitConfig, str2, "xOffsetAbsolute", null);
            dVar.X = iniFile.c(customUnitConfig, str2, "yOffsetAbsolute", null);
            if (LogicBoolean.isStaticNumber(dVar.W)) {
                dVar.T = LogicBoolean.getKnownStaticNumber(dVar.W);
                dVar.W = null;
            }
            if (LogicBoolean.isStaticNumber(dVar.X)) {
                dVar.U = LogicBoolean.getKnownStaticNumber(dVar.X);
                dVar.X = null;
            }
            dVar.V = iniFile.getFloat(str2, "hOffset", Float.valueOf(0.0f)).floatValue();
            dVar.aa = iniFile.getFloat(str2, "dirOffset", Float.valueOf(0.0f)).floatValue();
            dVar.ab = iniFile.getFloat(str2, "pivotOffset", Float.valueOf(0.0f)).floatValue();
            dVar.Y = iniFile.getBooleanFromTwoKeys(str2, "alwaysStartDirAtZero", "alwayStartDirAtZero", (Boolean) false).booleanValue();
            dVar.Z = iniFile.getBoolean(str2, "alwaysStartHeightAtZero", (Boolean) false).booleanValue();
            if (dVar.R != 0.0f) {
            }
            dVar.ac = iniFile.b(customUnitConfig, str2, "basePosition", null);
            dVar.ad = iniFile.b(customUnitConfig, str2, "drawLineTo", null);
            String string2 = iniFile.getString(str2, "basePositionFromLegEnd", (String) null);
            if (string2 != null || 0 != 0) {
                if (string2 != null && 0 != 0) {
                    throw new bo("[" + str2 + "]basePositionFromLegEnd and basePositionFromLegMiddle cannot be used at the same time");
                }
                if (0 != 0) {
                    str = null;
                    dVar.af = true;
                } else {
                    str = string2;
                }
                dVar.ae = customUnitConfig.b(str);
                if (dVar.ae == -1) {
                    throw new bo("[" + str2 + "]basePositionFromLeg* failed to find: " + str);
                }
            }
            String string3 = iniFile.getString(str2, "basePositionFromTurret", (String) null);
            if (string3 != null) {
                bn bnVarE = customUnitConfig.e(string3);
                if (bnVarE == null) {
                    throw new bo("[" + str2 + "]basePositionFromTurret failed to find: " + string3);
                }
                dVar.ag = bnVarE.rotationSpeed;
            }
            if (dVar.ae != -1 && dVar.ag != -1) {
                throw new bo("[" + str2 + "]basePositionFromTurret and basePositionFromLeg cannot be used at the same time");
            }
            if ((dVar.ae != -1 || dVar.ag != -1) && dVar.ac != null) {
                throw new bo("[" + str2 + "]basePositionFromTurret/basePositionFromLeg cannot be used at the same time as basePosition");
            }
            dVar.C = customUnitConfig.a(iniFile, str2, "image_shadow");
            dVar.D = iniFile.getFloat(str2, "shadowOffsetX", Float.valueOf(1.0f)).floatValue();
            dVar.E = iniFile.getFloat(str2, "shadowOffsetY", Float.valueOf(1.0f)).floatValue();
            dVar.P = iniFile.getInt(str2, "color", (Integer) (-1)).intValue();
            dVar.Q = iniFile.getFloat(str2, "lineWidth", Float.valueOf(1.0f)).floatValue();
            float f = 1.0f;
            LogicBoolean logicBooleanC4 = iniFile.c(customUnitConfig, str2, "alpha", null);
            if (logicBooleanC4 != null) {
                if (LogicBoolean.isStaticNumber(logicBooleanC4)) {
                    float knownStaticNumber = LogicBoolean.getKnownStaticNumber(logicBooleanC4);
                    if (knownStaticNumber < 0.0f || knownStaticNumber > 1.0f) {
                        throw new bo("[" + str2 + "]alpha should be between 0-1");
                    }
                    f = knownStaticNumber;
                } else {
                    dVar.ai = logicBooleanC4;
                }
            }
            if (dVar.P != -1 || dVar.Q != 1.0f || f != 1.0f) {
                dVar.ah = new ag();
                dVar.ah.b(dVar.P);
                if (dVar.P != -1) {
                    aa.a(dVar.ah);
                }
                int iF = (int) (dVar.ah.f() * f);
                if (iF < 0) {
                    iF = 0;
                }
                if (iF > 255) {
                    iF = 255;
                }
                dVar.ah.c(iF);
                dVar.ah.a(dVar.Q);
            }
            boolean z2 = true;
            if (LogicBoolean.isStaticFalse(dVar.F)) {
                z2 = false;
            }
            if (dVar.ad == null && !dVar.u) {
                z2 = false;
            }
            if (f == 0.0f) {
                z2 = false;
            }
            customUnitConfig.q.add(dVar);
            if (z2) {
                if (cVar == null) {
                    cVar = new c();
                    customUnitConfig.b(cVar);
                }
                if (!dVar.b) {
                    cVar.h = true;
                }
                if (dVar.C != null && dVar.G != f.shadow) {
                    cVar.c.add(dVar);
                }
                if (dVar.G == f.afterBody) {
                    mVar = cVar.f;
                } else if (dVar.G == f.beforeBody) {
                    mVar = cVar.e;
                } else if (dVar.G == f.beforeUI) {
                    mVar = cVar.g;
                } else if (dVar.G == f.shadow) {
                    mVar = cVar.c;
                } else if (dVar.G == f.inactive) {
                    mVar = null;
                } else {
                    mVar = cVar.d;
                }
                if (mVar != null) {
                    mVar.add(dVar);
                    Collections.sort(mVar);
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void b(CustomUnit customUnit, float f) {
        GameEngine.getInstance();
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void a(CustomUnit customUnit) {
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void d(CustomUnit customUnit, float f) {
        a(customUnit, f, f.shadow, this.c);
        a(customUnit, f, f.beforeBody, this.e);
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void e(CustomUnit customUnit, float f) {
        a(customUnit, f, f.afterBody, this.f);
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void c(CustomUnit customUnit, float f) {
        a(customUnit, f, f.onTop, this.d);
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void f(CustomUnit customUnit, float f) {
        a(customUnit, f, f.beforeUI, this.g);
    }

    public static Rect a(d dVar, e eVar, Texture texture, int i2) {
        int i3 = eVar.c;
        int i4 = eVar.d;
        int i5 = 0;
        int i6 = 0;
        if (i2 > 0) {
            if (!dVar.M) {
                int i7 = 0;
                int i8 = i2;
                int i9 = eVar.f;
                if (i2 >= i9) {
                    i7 = 0 + (i2 / i9);
                    i8 = i2 % i9;
                }
                i5 = i8 * i3;
                i6 = i7 * i4;
            } else {
                int i10 = i2;
                int i11 = 0;
                int i12 = eVar.e;
                if (i2 >= i12) {
                    i11 = 0 + (i2 / i12);
                    i10 = i2 % i12;
                }
                i5 = i11 * i3;
                i6 = i10 * i4;
            }
        }
        Rect rect = k;
        rect.a = i5;
        rect.b = i6;
        rect.c = i5 + i3;
        rect.d = i6 + i4;
        return rect;
    }

    public static RectF a(d dVar, e eVar, Texture texture, float f, float f2) {
        int i2 = eVar.c;
        int i3 = eVar.d;
        float f3 = f - (i2 / 2);
        float f4 = f2 - (i3 / 2);
        RectF rectF = l;
        rectF.a = f3;
        rectF.c = f3 + i2;
        rectF.b = f4;
        rectF.d = f4 + i3;
        return rectF;
    }

    public final void a(CustomUnit customUnit, float f, f fVar, com.corrodinggames.rts.gameFramework.utility.m mVar) {
        a(customUnit, f, fVar, mVar, (PointF) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x096e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013c  */
    /* JADX WARN: Type inference failed for: r0v173, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r0v53, types: [com.corrodinggames.rts.game.units.am] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.corrodinggames.rts.game.units.custom.CustomUnit r7, float r8, com.corrodinggames.rts.game.units.custom.b.f r9, com.corrodinggames.rts.gameFramework.utility.m r10, android.graphics.PointF r11) {
        /*
            Method dump skipped, instructions count: 2421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.units.custom.b.c.a(com.corrodinggames.rts.game.units.custom.j, float, com.corrodinggames.rts.game.units.custom.b.f, com.corrodinggames.rts.gameFramework.utility.m, android.graphics.PointF):void");
    }
}
