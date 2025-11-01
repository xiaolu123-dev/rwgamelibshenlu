package com.corrodinggames.rts.gameFramework.f;

import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.gameFramework.local.Locale;

/* renamed from: com.corrodinggames.rts.gameFramework.f.at */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/at.class */
class UnitUpgradedLogEntry extends UnitCreatedLogEntry {
    public UnitUpgradedLogEntry(float f, float f2, UnitType unitType) {
        super(f, f2, unitType);
    }

    @Override // com.corrodinggames.rts.gameFramework.f.UnitCreatedLogEntry, com.corrodinggames.rts.gameFramework.f.WarLogEntry
    public String a() {
        if (this.g == null) {
            this.g = String.format(Locale.get("gui.log.upgradeCompleted", new Object[0]), this.a.getUnitName(), Integer.valueOf(this.b));
        }
        return this.g;
    }
}
