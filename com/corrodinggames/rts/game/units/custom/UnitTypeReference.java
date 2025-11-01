package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.game.units.custom.v */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/v.class */
public class UnitTypeReference {

    /* renamed from: a */
    String configKey;

    /* renamed from: b */
    String sectionName;

    /* renamed from: c */
    String unitTypeName;

    /* renamed from: d */
    UnitType unitType;
    boolean e;
    public boolean f;

    public void a() throws bo {
        if (!this.e) {
            this.unitType = CustomUnitConfig.s(this.unitTypeName);
            if (this.unitType == null) {
                GameEngine.logInfo("AllUnitTypes: " + CustomUnitConfig.E());
                if (this.f) {
                    throw new bo("Could not find unit type:" + this.unitTypeName + " used on:" + this.configKey + " in section:" + this.sectionName + " (Note: Prefix with 'unitref' if not using a unit type here)");
                }
                throw new bo("Could not find unit type:" + this.unitTypeName + " used on:" + this.configKey + " in section:" + this.sectionName);
            }
        }
    }

    public void b() {
    }

    public UnitType c() {
        return this.unitType;
    }

    public String d() {
        if (this.e) {
            if (this.unitType != null) {
                return this.unitType.getUnitTypeDescriptionShort();
            }
            return "(Error: known type is null)";
        }
        return this.unitTypeName;
    }
}
