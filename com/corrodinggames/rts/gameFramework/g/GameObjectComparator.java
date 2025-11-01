package com.corrodinggames.rts.gameFramework.g;

/* renamed from: com.corrodinggames.rts.gameFramework.g.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/g/d.class */
public abstract class GameObjectComparator implements Comparable {

    /* renamed from: a */
    private int cachedStat;

    /* renamed from: b */
    public abstract String getName();

    /* renamed from: a */
    public abstract boolean isGroup();

    /* renamed from: c */
    public abstract int getUnitCount();

    /* renamed from: d */
    public abstract int getIncome();

    /* renamed from: a */
    public abstract int getStat(StatType statType);

    /* renamed from: b */
    public void getName(StatType statType) {
        this.cachedStat = getStat(statType);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(GameObjectComparator gameObjectComparator) {
        if (this.cachedStat == gameObjectComparator.cachedStat) {
            return getName().compareTo(gameObjectComparator.getName());
        }
        return gameObjectComparator.cachedStat - this.cachedStat;
    }
}
