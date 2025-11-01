package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.ArrayList;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/ba.class */
public class ba {
    int a;
    String b;
    boolean c;
    public float d;
    public float e;
    public float i;
    public float j;
    public float k;
    public boolean l;
    public boolean p;
    public LogicBoolean q;
    public float w;
    public Texture x;
    public Texture[] y;
    public boolean z;
    public float A;
    public Texture B;
    public Texture[] C;
    public Texture D;
    public boolean E;
    public boolean H;
    public int[] S;
    public float T;
    public float f = 2.0f;
    public float g = 0.0f;
    public boolean h = true;
    public float m = 1.0f;
    public boolean n = true;
    public boolean o = false;
    public float r = 1.0f;
    public float s = 1.0f;
    public float t = 0.0f;
    public float u = 3.0f;
    public float v = 0.3f;
    public boolean F = true;
    public boolean G = true;
    public boolean I = true;
    public boolean J = true;
    public float K = 7.0f;
    public int L = 3;
    public boolean M = true;
    public float N = 16.0f;
    public float O = 50.0f;
    public boolean P = false;
    public boolean Q = false;
    public float R = 0.0f;

    public void a(ba baVar) {
        this.d = baVar.d;
        this.e = baVar.e;
        this.i = baVar.i;
        this.j = baVar.j;
        this.k = baVar.k;
        this.f = baVar.f;
        this.g = baVar.g;
        this.h = baVar.h;
        this.l = baVar.l;
        this.m = baVar.m;
        this.n = baVar.n;
        this.o = baVar.o;
        this.t = baVar.t;
        this.p = baVar.p;
        this.r = baVar.r;
        this.s = baVar.s;
        this.u = baVar.u;
        this.w = baVar.w;
        this.x = baVar.x;
        this.y = baVar.y;
        this.A = baVar.A;
        this.z = baVar.z;
        this.B = baVar.B;
        this.C = baVar.C;
        this.D = baVar.D;
        this.E = baVar.E;
        this.F = baVar.F;
        this.G = baVar.G;
        this.v = baVar.v;
        this.H = baVar.H;
        this.I = baVar.I;
        this.J = baVar.J;
        this.K = baVar.K;
        this.L = baVar.L;
        this.M = baVar.M;
        this.N = baVar.N;
        this.O = baVar.O;
        this.P = baVar.P;
        this.Q = baVar.Q;
        this.R = baVar.R;
        this.T = baVar.T;
    }

    public static void a(ba baVar, CustomUnitConfig customUnitConfig, IniFile iniFile, String str, boolean z, ArrayList arrayList) {
        if (!z) {
            baVar.l = true;
            baVar.J = false;
        }
        int iIntValue = iniFile.b(str, "copyFrom", (Integer) 0).intValue();
        if (iIntValue != 0) {
            if (iIntValue - 1 >= arrayList.size()) {
                throw new RuntimeException("copyFrom: Leg/Arm copy target not loaded yet: " + iIntValue);
            }
            baVar.a((ba) arrayList.get(iIntValue - 1));
        }
        baVar.d = iniFile.i(str, "x");
        baVar.e = iniFile.i(str, "y");
        baVar.b = str.replace("_", VariableScope.nullOrMissingString);
        baVar.c = z;
        Float f = iniFile.getFloat(str, "attach_x", (Float) null);
        if (f != null) {
            baVar.j = f.floatValue();
        }
        Float f2 = iniFile.getFloat(str, "attach_y", (Float) null);
        if (f2 != null) {
            baVar.k = f2.floatValue();
        }
        baVar.f = iniFile.getFloat(str, "liftingHeightOffset", Float.valueOf(baVar.f)).floatValue();
        baVar.g = iniFile.getFloat(str, "targetHeight", Float.valueOf(baVar.g)).floatValue();
        baVar.h = iniFile.getBoolean(str, "targetHeightRelative", Boolean.valueOf(baVar.h)).booleanValue();
        baVar.i = iniFile.getFloat(str, "endDirOffset", Float.valueOf(0.0f)).floatValue();
        baVar.l = iniFile.getBoolean(str, "lockMovement", Boolean.valueOf(baVar.l)).booleanValue();
        baVar.m = iniFile.getFloat(str, "estimatingPositionMultiplier", Float.valueOf(baVar.m)).floatValue();
        baVar.q = iniFile.getLogicBoolean(customUnitConfig, str, "hidden", baVar.q);
        baVar.p = baVar.q == LogicBoolean.trueBoolean;
        baVar.r = iniFile.getFloat(str, "alpha", Float.valueOf(baVar.r)).floatValue();
        Float f3 = iniFile.getFloat(str, "moveSpeed", (Float) null);
        if (f3 != null) {
            baVar.s = f3.floatValue();
        }
        baVar.t = iniFile.b(str, "moveWarmUp", Float.valueOf(baVar.t)).floatValue();
        baVar.u = iniFile.getFloat(str, "rotateSpeed", Float.valueOf(baVar.u)).floatValue();
        Float f4 = iniFile.getFloat(str, "resetAngle", (Float) null);
        if (f4 != null) {
            baVar.w = f4.floatValue();
        }
        boolean zBooleanValue = iniFile.getBoolean(str, "image_end_teamColors", (Boolean) false).booleanValue();
        Texture textureA = customUnitConfig.a(iniFile, str, "image_foot");
        if (textureA != null) {
            baVar.B = textureA;
            if (zBooleanValue) {
                baVar.C = customUnitConfig.a(baVar.B, customUnitConfig.baseDamage);
            } else {
                baVar.C = null;
            }
        }
        Texture textureA2 = customUnitConfig.a(iniFile, str, "image_end");
        if (textureA2 != null) {
            baVar.B = textureA2;
            if (zBooleanValue) {
                baVar.C = customUnitConfig.a(baVar.B, customUnitConfig.baseDamage);
            } else {
                baVar.C = null;
            }
        }
        Texture textureA3 = customUnitConfig.a(iniFile, str, "image_foot_shadow");
        if (textureA3 != null) {
            baVar.D = textureA3;
        }
        Texture textureA4 = customUnitConfig.a(iniFile, str, "image_end_shadow");
        if (textureA4 != null) {
            baVar.D = textureA4;
        }
        Texture textureA5 = customUnitConfig.a(iniFile, str, "image_leg");
        if (textureA5 != null) {
            baVar.x = textureA5;
        }
        Texture textureA6 = customUnitConfig.a(iniFile, str, "image_middle");
        if (textureA6 != null) {
            baVar.x = textureA6;
        }
        boolean zBooleanValue2 = iniFile.getBoolean(str, "image_middle_teamColors", (Boolean) false).booleanValue();
        if (baVar.x != null && zBooleanValue2) {
            baVar.y = customUnitConfig.a(baVar.x, customUnitConfig.baseDamage);
        } else {
            baVar.y = null;
        }
        Float f5 = iniFile.getFloat(str, "heightSpeed", (Float) null);
        if (f5 != null) {
            baVar.v = f5.floatValue();
        }
        Boolean bool = iniFile.getBoolean(str, "draw_foot_on_top", (Boolean) null);
        if (bool != null) {
            baVar.H = bool.booleanValue();
        }
        Boolean bool2 = iniFile.getBoolean(str, "dust_effect", (Boolean) null);
        if (bool2 != null) {
            baVar.I = bool2.booleanValue();
        }
        Boolean bool3 = iniFile.getBoolean(str, "drawLegWhenZoomedOut", (Boolean) null);
        if (bool3 != null) {
            baVar.F = bool3.booleanValue();
            baVar.E = true;
        }
        Boolean bool4 = iniFile.getBoolean(str, "drawFootWhenZoomedOut", (Boolean) null);
        if (bool4 != null) {
            baVar.G = bool4.booleanValue();
            baVar.E = true;
        }
        if (!baVar.E && !baVar.l && !baVar.P) {
            if (customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic < 30) {
                baVar.F = false;
            }
            if (customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic < 20) {
                baVar.G = false;
            }
        }
        Boolean bool5 = iniFile.getBoolean(str, "explodeOnDeath", (Boolean) null);
        if (bool5 != null) {
            baVar.J = bool5.booleanValue();
        }
        Float f6 = iniFile.getFloat(str, "holdDisMin", (Float) null);
        if (f6 != null) {
            baVar.K = f6.floatValue();
        }
        baVar.L = iniFile.b(str, "holdDisMin_maxMovingLegs", Integer.valueOf(baVar.L)).intValue();
        baVar.M = iniFile.getBoolean(str, "hold_moveOnlyIfFurthest", Boolean.valueOf(baVar.M)).booleanValue();
        baVar.n = iniFile.getBoolean(str, "holdDisMin_checkNeighbours", Boolean.valueOf(baVar.n)).booleanValue();
        baVar.o = iniFile.getBoolean(str, "favourOppositeSideNeighbours", Boolean.valueOf(baVar.o)).booleanValue();
        Float f7 = iniFile.getFloat(str, "holdDisMax", (Float) null);
        if (f7 != null) {
            baVar.N = f7.floatValue();
        }
        Float f8 = iniFile.getFloat(str, "hardLimit", (Float) null);
        if (f8 != null) {
            baVar.O = f8.floatValue();
        }
        baVar.P = iniFile.getBoolean(str, "drawOverBody", Boolean.valueOf(baVar.P)).booleanValue();
        if (baVar.P) {
            customUnitConfig.energyStartPercentage = true;
        }
        baVar.Q = iniFile.getBoolean(str, "drawUnderAllUnits", Boolean.valueOf(baVar.Q)).booleanValue();
        if (baVar.Q) {
            customUnitConfig.energyCanBeRecievedFromInAnotherUnit = true;
        }
        if (baVar.Q && baVar.P) {
            throw new RuntimeException("Both drawUnderAllUnits and drawOverBody can not be set true at the same time in leg/arm");
        }
        baVar.R = iniFile.getFloat(str, "drawDirOffset", Float.valueOf(baVar.R)).floatValue();
        baVar.T = iniFile.getFloat(str, "spinRate", Float.valueOf(baVar.T)).floatValue();
    }
}
