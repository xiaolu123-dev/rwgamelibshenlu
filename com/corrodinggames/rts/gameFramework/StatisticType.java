package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.gameFramework.g.StatType;

/* renamed from: com.corrodinggames.rts.gameFramework.bj */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/bj.class */
public enum StatisticType {
    income(StatType.income),
    armyValue(StatType.armyValue),
    buildingValue(StatType.buildingValue),
    totalValue(StatType.totalValue);

    final StatType e;

    StatisticType(StatType statType) {
        this.e = statType;
    }

    public StatType a() {
        return this.e;
    }
}
