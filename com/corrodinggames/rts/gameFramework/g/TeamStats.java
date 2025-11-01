package com.corrodinggames.rts.gameFramework.g;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.g.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/g/a.class */
public class TeamStats {

    /* renamed from: a */
    private final StatType statType;

    /* renamed from: b */
    private final StatGroup statGroup;

    /* renamed from: c */
    private final ArrayList comparators;

    public TeamStats() {
        this(StatType.none, StatGroup.player);
    }

    public TeamStats(StatType statType, StatGroup statGroup) {
        this.comparators = new ArrayList();
        this.statType = statType;
        this.statGroup = statGroup;
    }

    /* renamed from: a */
    public void rebuild() {
        if (this.statType == StatType.none) {
            return;
        }
        ArrayList arrayListIsEnemyToTeam = PlayerTeam.isEnemyToTeam(false);
        if (this.statGroup == StatGroup.player) {
            Iterator it = arrayListIsEnemyToTeam.iterator();
            while (it.hasNext()) {
                this.comparators.add(new TeamComparator((PlayerTeam) it.next()));
            }
        } else if (this.statGroup == StatGroup.allyGroup) {
            Iterator it2 = PlayerTeam.getAllTeams().iterator();
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                ArrayList arrayList = new ArrayList();
                Iterator it3 = arrayListIsEnemyToTeam.iterator();
                while (it3.hasNext()) {
                    PlayerTeam playerTeam = (PlayerTeam) it3.next();
                    if (playerTeam.teamColorId == num.intValue()) {
                        arrayList.add(playerTeam);
                    }
                }
                this.comparators.add(new TeamObjectComparator(num.intValue(), arrayList));
            }
        } else if (this.statGroup == StatGroup.combinedPlayerAndGroup) {
            int size = 0;
            ArrayList allTeams = PlayerTeam.getAllTeams();
            Iterator it4 = allTeams.iterator();
            while (it4.hasNext()) {
                Integer num2 = (Integer) it4.next();
                ArrayList arrayList2 = new ArrayList();
                Iterator it5 = arrayListIsEnemyToTeam.iterator();
                while (it5.hasNext()) {
                    PlayerTeam playerTeam2 = (PlayerTeam) it5.next();
                    if (playerTeam2.teamColorId == num2.intValue()) {
                        arrayList2.add(playerTeam2);
                    }
                }
                if (size < arrayList2.size()) {
                    size = arrayList2.size();
                }
            }
            if (size <= 1) {
                Iterator it6 = arrayListIsEnemyToTeam.iterator();
                while (it6.hasNext()) {
                    this.comparators.add(new TeamComparator((PlayerTeam) it6.next()));
                }
            } else {
                Iterator it7 = allTeams.iterator();
                while (it7.hasNext()) {
                    Integer num3 = (Integer) it7.next();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it8 = arrayListIsEnemyToTeam.iterator();
                    while (it8.hasNext()) {
                        PlayerTeam playerTeam3 = (PlayerTeam) it8.next();
                        if (playerTeam3.teamColorId == num3.intValue()) {
                            arrayList3.add(playerTeam3);
                        }
                    }
                    this.comparators.add(new TeamObjectComparator(num3.intValue(), arrayList3));
                    Iterator it9 = arrayList3.iterator();
                    while (it9.hasNext()) {
                        this.comparators.add(new TeamComparator((PlayerTeam) it9.next()));
                    }
                }
            }
        }
        update();
    }

    /* renamed from: b */
    public void update() {
        Iterator it = this.comparators.iterator();
        while (it.hasNext()) {
            ((GameObjectComparator) it.next()).getName(this.statType);
        }
    }

    /* renamed from: c */
    public void nextSort() {
        int iOrdinal = this.statType.ordinal() + 1;
        if (iOrdinal >= StatType.values().length) {
            iOrdinal = 0;
        }
        GameEngine.getInstance().setupTeamStats(StatType.values()[iOrdinal], StatGroup.combinedPlayerAndGroup);
    }

    /* renamed from: a */
    public String getFormattedValue(GameObjectComparator gameObjectComparator) {
        return (this.statGroup == StatGroup.combinedPlayerAndGroup && (gameObjectComparator instanceof TeamComparator)) ? "   " + formatValue(this.statType, gameObjectComparator.cachedStat) : formatValue(this.statType, gameObjectComparator.cachedStat);
    }

    /* renamed from: a */
    public static String formatValue(StatType statType, int i) {
        switch (statType) {
            case none:
                return VariableScope.nullOrMissingString + i;
            case income:
                return "+" + com.corrodinggames.rts.game.units.custom.e.a.c.D.a(i, true);
            default:
                return com.corrodinggames.rts.game.units.custom.e.a.c.D.a(i, true);
        }
    }

    /* renamed from: d */
    public ArrayList getComparators() {
        return this.comparators;
    }

    /* renamed from: e */
    public StatType getStatType() {
        return this.statType;
    }

    /* renamed from: f */
    public StatGroup getStatGroup() {
        return this.statGroup;
    }
}
