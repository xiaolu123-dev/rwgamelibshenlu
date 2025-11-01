package com.corrodinggames.rts.gameFramework.g;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.gameFramework.g.TeamStats;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.g.f */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/g/f.class */
public enum StatType {
    none,
    income,
    armyValue,
    buildingValue,
    totalValue,
    credits;

    /* renamed from: a */
    public int calculate(PlayerTeam playerTeam) {
        switch (TeamStats.AnonymousClass1.a[ordinal()]) {
            case 1:
            default:
                return 0;
            case 2:
                int energyScaledByCredits = playerTeam.getEnergyScaledByCredits();
                Iterator it = com.corrodinggames.rts.game.units.custom.e.a.f().iterator();
                while (it.hasNext()) {
                    com.corrodinggames.rts.game.units.custom.e.a aVar = (com.corrodinggames.rts.game.units.custom.e.a) it.next();
                    if (aVar.d()) {
                        float fB = aVar.b();
                        if (fB != 0.0f) {
                            energyScaledByCredits = (int) (energyScaledByCredits + (fB * playerTeam.b(aVar)));
                        }
                    }
                }
                return energyScaledByCredits;
            case 3:
                return playerTeam.teamStatistics.n;
            case 4:
                return playerTeam.teamStatistics.o;
            case 5:
                return playerTeam.teamStatistics.n + playerTeam.teamStatistics.o;
            case 6:
                return (int) playerTeam.credits;
        }
    }
}
