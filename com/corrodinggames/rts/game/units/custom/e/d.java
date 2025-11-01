package com.corrodinggames.rts.game.units.custom.e;

import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.LocaleString;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/e/d.class */
public class d {
    public String a;
    public a b;
    public float c;
    public Integer d;
    public boolean e;
    public boolean f;
    LocaleString g;
    LocaleString h;
    boolean i;
    boolean j;
    public boolean k;
    public boolean l;
    public float m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public b r = b.none;
    public int s;
    public LocaleString t;
    public LocaleString u;
    public String v;
    public a w;
    public boolean x;
    public boolean y;
    public String z;
    public a A;
    public Texture B;
    public boolean C;

    public d(boolean z) {
        this.f = z;
    }

    public void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2) {
        this.a = str2;
        this.g = CustomUnitConfigParser.a(iniFile, str, "displayName", (String) null);
        this.h = CustomUnitConfigParser.a(iniFile, str, "displayNameShort", (String) null);
        if (this.h == null) {
            this.h = this.g;
        }
        this.i = iniFile.getBoolean(str, "displayNameHideWhenIconShownInHUD", (Boolean) false).booleanValue();
        this.j = iniFile.getBoolean(str, "displayNameHideWhenIconShownInText", (Boolean) false).booleanValue();
        this.l = iniFile.getBoolean(str, "hidden", (Boolean) false).booleanValue();
        float f = 1.0f;
        boolean zBooleanValue = iniFile.getBoolean(str, "includeInStats", (Boolean) true).booleanValue();
        if (!zBooleanValue) {
            f = 0.0f;
        }
        if (this.l || !this.f) {
            f = 0.0f;
        }
        this.m = iniFile.getFloat(str, "valueInStats", Float.valueOf(f)).floatValue();
        if (!zBooleanValue && this.m != 0.0f) {
            throw new bo("[" + str + "]includeInStats==false expects valueInStats==0");
        }
        if (this.m < 0.0f) {
            throw new bo("[" + str + "]valueInStats cannot be < 0 (is:" + this.m + ")");
        }
        this.k = iniFile.getBoolean(str, "stackHorizontal", (Boolean) false).booleanValue();
        this.c = iniFile.getFloat(str, "priority", Float.valueOf(0.0f)).floatValue();
        this.d = iniFile.getInt(str, "displayColor", (Integer) null);
        this.e = iniFile.getBoolean(str, "displayColorUseInText", (Boolean) true).booleanValue();
        this.n = iniFile.getBoolean(str, "displayWithRounding", (Boolean) true).booleanValue();
        this.o = iniFile.getBoolean(str, "displayRoundedDown", (Boolean) false).booleanValue();
        this.p = iniFile.getBoolean(str, "displayWhenZero", (Boolean) false).booleanValue();
        this.q = iniFile.getBoolean(str, "displayInHud", Boolean.valueOf(!this.l && this.f)).booleanValue();
        if (this.q && !this.f) {
            throw new bo("[" + str + "]displayInHud:true currently only supported on global resources");
        }
        if (this.q && this.l) {
            throw new bo("[" + str + "]displayInHud:true only supported non-hidden resources");
        }
        this.s = iniFile.b(str, "displayPos", (Integer) 0).intValue();
        this.r = (b) iniFile.getEnum(str, "displayDigitGrouping", b.none, b.class);
        this.t = CustomUnitConfigParser.a(iniFile, str, "displayTextPrefix", (String) null);
        this.u = CustomUnitConfigParser.a(iniFile, str, "displayTextPostfix", (String) null);
        LocaleString localeStringA = CustomUnitConfigParser.a(iniFile, str, "displayPrefixInHUD", (String) null);
        if (localeStringA != null) {
            if (this.t != null) {
                throw new bo("[" + str + "]displayPrefixInHUD and displayTextPrefix are aliases, don't use both");
            }
            this.t = localeStringA;
        }
        LocaleString localeStringA2 = CustomUnitConfigParser.a(iniFile, str, "displayPostfixInHUD", (String) null);
        if (localeStringA2 != null) {
            if (this.u != null) {
                throw new bo("[" + str + "]displayPostfixInHUD and displayTextPostfix are aliases, don't use both");
            }
            this.u = localeStringA2;
        }
        this.v = iniFile.getString(str, "displayTextAppendResource", (String) null);
        String string = iniFile.getString(str, "appendResourceInHUD", (String) null);
        if (string != null) {
            if (this.v != null) {
                throw new bo("[" + str + "]displayTextAppendResource and appendResourceInHUD are aliases, don't use both");
            }
            this.v = string;
        }
        this.x = iniFile.getBoolean(str, "displayTextAppendResourceWithGap", (Boolean) false).booleanValue();
        this.y = iniFile.getBoolean(str, "appendResourceInHUD_whenThisZero", (Boolean) true).booleanValue();
        this.B = customUnitConfig.a(iniFile, str, "iconImage", true);
        if (this.B != null && (this.B.m() > 100 || this.B.l() > 100)) {
            throw new bo("[" + str + "]iconImage: Image is too big, keep under 100x100");
        }
        this.C = iniFile.getBoolean(str, "iconImageUseInText", (Boolean) true).booleanValue();
        if (this.i && this.B == null) {
            throw new bo("[" + str + "]displayNameHideWhenIconShownInHUD: Cannot use without iconImage");
        }
        if (this.j && this.B == null) {
            throw new bo("[" + str + "]displayNameHideWhenIconShownInText: Cannot use without iconImage");
        }
        String str3 = (this.f ? "g_" : "l_") + this.a;
        this.b = a.a(str3, false, this.f);
        if (this.b.u) {
            throw new RuntimeException("Cannot define resource with a built-in name: " + str3);
        }
        if (!this.f) {
            this.z = iniFile.getString(str, "equivalentGlobalResourceForAI", (String) null);
        }
    }

    public void a(CustomUnitConfig customUnitConfig) {
        if (this.z != null) {
            this.A = customUnitConfig.k(this.z);
            if (this.A == null) {
                throw new bo("[resource]equivalentGlobalResourceForAI: Failed to find resource: " + this.z);
            }
            if (!this.A.t) {
                throw new bo("[resource]equivalentGlobalResourceForAI: Expected global resource for: " + this.z);
            }
        }
        if (this.v != null) {
            this.w = customUnitConfig.k(this.v);
            if (this.w == null) {
                throw new bo("[resource]displayTextAppendResource: Failed to find resource: " + this.v);
            }
        }
    }
}
