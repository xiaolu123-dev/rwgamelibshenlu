package com.corrodinggames.rts.game.units.custom;

/* renamed from: com.corrodinggames.rts.game.units.custom.w */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/w.class */
public class CustomUnitTypeReference extends UnitTypeReference {
    @Override // com.corrodinggames.rts.game.units.custom.UnitTypeReference
    public void a() throws bo {
        if (!this.e) {
            this.unitType = CustomUnitConfig.n(this.unitTypeName);
            if (this.unitType == null) {
                throw new bo("Could not find customUnit target:" + d() + " used on:" + this.configKey + " in section:" + this.sectionName);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.UnitTypeReference
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public CustomUnitConfig c() {
        return (CustomUnitConfig) this.unitType;
    }
}
