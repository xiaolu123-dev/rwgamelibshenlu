package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bg.class */
public final class bg {
    String a;
    AnimationTag b;
    AnimationSet c;
    com.corrodinggames.rts.game.q d;
    float e;
    float f;
    float g;
    float h;
    boolean i;
    boolean j;
    int k;
    int l;
    boolean m;
    boolean n;
    LocaleString o;
    boolean p;

    public boolean a() {
        return this.n || this.m;
    }

    public void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str) {
        this.b = iniFile.getAnimationTag(str, "anyRuleInGroup", (AnimationTag) null);
        this.c = iniFile.getAnimationSet(customUnitConfig, str, "searchTags", (AnimationSet) null);
        this.d = (com.corrodinggames.rts.game.q) iniFile.getEnum(str, "searchTeam", com.corrodinggames.rts.game.q.own, com.corrodinggames.rts.game.q.class);
        this.e = iniFile.i(str, "searchDistance");
        this.f = this.e * this.e;
        this.g = iniFile.getFloat(str, "searchOffsetX", Float.valueOf(0.0f)).floatValue();
        this.h = iniFile.getFloat(str, "searchOffsetY", Float.valueOf(0.0f)).floatValue();
        this.i = iniFile.getBoolean(str, "excludeIncompleteBuildings", (Boolean) false).booleanValue();
        this.j = iniFile.getBoolean(str, "excludeNonBuildings", (Boolean) false).booleanValue();
        this.k = iniFile.b(str, "minCount", (Integer) Integer.MIN_VALUE).intValue();
        this.l = iniFile.b(str, "maxCount", (Integer) Integer.MAX_VALUE).intValue();
        this.p = iniFile.getBoolean(str, "checkEachTile", (Boolean) true).booleanValue();
        this.m = iniFile.getBoolean(str, "aiSuggestionOnly", (Boolean) false).booleanValue();
        this.n = iniFile.getBoolean(str, "blocksPlacement", Boolean.valueOf(!this.m)).booleanValue();
        if (this.m && this.n) {
            throw new bo("[" + str + "]: Cannot use aiSuggestionOnly and blocksPlacement at the same time");
        }
        this.o = CustomUnitConfigParser.a(iniFile, str, "cannotPlaceMessage", (String) null);
    }
}
