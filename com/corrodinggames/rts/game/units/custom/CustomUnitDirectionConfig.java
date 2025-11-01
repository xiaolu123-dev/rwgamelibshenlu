package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* renamed from: com.corrodinggames.rts.game.units.custom.m */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/m.class */
public class CustomUnitDirectionConfig {

    /* renamed from: a */
    public boolean useMainTurret;

    /* renamed from: b */
    public float directionUnits;

    /* renamed from: c */
    public int strideX;

    /* renamed from: d */
    public int strideY;

    /* renamed from: e */
    public float startingDirection;

    public static CustomUnitDirectionConfig a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, boolean z) {
        CustomUnitDirectionConfig customUnitDirectionConfig = new CustomUnitDirectionConfig();
        customUnitDirectionConfig.useMainTurret = iniFile.getBoolean(str, str2 + "direction_useMainTurret", (Boolean) false).booleanValue();
        customUnitDirectionConfig.directionUnits = iniFile.getFloat(str, str2 + "direction_units", Float.valueOf(0.0f)).floatValue();
        customUnitDirectionConfig.strideX = iniFile.b(str, str2 + "direction_strideX", (Integer) (-1)).intValue();
        customUnitDirectionConfig.strideY = iniFile.b(str, str2 + "direction_strideY", (Integer) (-1)).intValue();
        customUnitDirectionConfig.startingDirection = iniFile.getFloat(str, str2 + "direction_starting", Float.valueOf(0.0f)).floatValue();
        if (customUnitDirectionConfig.directionUnits == 0.0f) {
            return null;
        }
        return customUnitDirectionConfig;
    }
}
