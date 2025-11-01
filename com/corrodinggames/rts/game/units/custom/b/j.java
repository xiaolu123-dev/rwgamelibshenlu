package com.corrodinggames.rts.game.units.custom.b;

import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/b/j.class */
public class j extends a {
    LogicBoolean a;
    float b;
    float c;
    AnimationSet d;
    boolean e;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile) {
        if (iniFile.g("movement_repelFromUnits")) {
            j jVar = new j();
            jVar.a(customUnitConfig, iniFile, "movement_repelFromUnits", "movement_repelFromUnits");
            if (!LogicBoolean.isStaticFalse(jVar.a)) {
                customUnitConfig.a(jVar);
            }
        }
    }

    public void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2) {
        this.a = iniFile.getLogicBoolean(customUnitConfig, str, "enabled");
        this.b = iniFile.i(str, "speed");
        this.c = iniFile.getFloat(str, "maxSpeed", Float.valueOf(5.0f)).floatValue();
        this.d = AnimationTag.a(iniFile.getString(str, "otherUnitHasTag", (String) null), (AnimationSet) null);
        this.e = iniFile.getBoolean(str, "onlySameTeam", (Boolean) false).booleanValue();
    }

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void b(CustomUnit customUnit, float f) {
        if (!this.a.read(customUnit)) {
        }
    }
}
