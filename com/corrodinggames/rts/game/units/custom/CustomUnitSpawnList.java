package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.d.Effect;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.custom.z */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/z.class */
public class CustomUnitSpawnList {

    /* renamed from: a */
    public String rawSpawnListString;

    /* renamed from: b */
    public ay[] spawnItems;

    /* renamed from: c */
    final /* synthetic */ CustomUnitConfig customUnitConfig;

    public boolean a() {
        return (this.spawnItems == null || this.spawnItems.length == 0) ? false : true;
    }

    public boolean b() {
        return this.spawnItems != null && (this.spawnItems.length != 0 || this.spawnItems == CustomUnitConfig.f77gf);
    }

    private CustomUnitSpawnList(CustomUnitConfig customUnitConfig, String str) {
        this.customUnitConfig = customUnitConfig;
        this.rawSpawnListString = str;
        customUnitConfig.f74gc.add(this);
    }

    public void c() {
        if (this.rawSpawnListString == null || this.rawSpawnListString.equals(VariableScope.nullOrMissingString)) {
            this.spawnItems = CustomUnitConfig.f76ge;
            return;
        }
        if (this.rawSpawnListString.equalsIgnoreCase("NONE")) {
            this.spawnItems = CustomUnitConfig.f77gf;
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.rawSpawnListString.split(",")) {
            String[] strArrSplit = str.trim().split("\\*");
            String str2 = strArrSplit[0];
            int i = 1;
            if (strArrSplit.length >= 2) {
                i = Integer.parseInt(strArrSplit[1]);
            }
            ay ayVarD = this.customUnitConfig.d(str2);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(ayVarD);
            }
        }
        this.spawnItems = (ay[]) arrayList.toArray(CustomUnitConfig.f76ge);
    }

    public Effect a(float f, float f2, float f3, float f4, GameObject gameObject) {
        return a(f, f2, f3, f4, gameObject, 0, (short) 0);
    }

    public Effect a(float f, float f2, float f3, float f4, GameObject gameObject, int i, short s) {
        Effect effect = null;
        for (ay ayVar : this.spawnItems) {
            Effect effectA = ayVar.a(f, f2, f3, f4, gameObject, i, s);
            if (effectA != null && effect == null) {
                effect = effectA;
            }
        }
        return effect;
    }
}
