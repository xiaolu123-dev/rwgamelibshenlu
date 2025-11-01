package com.corrodinggames.rts.gameFramework.g;

import com.corrodinggames.rts.game.PlayerTeam;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.g.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/g/b.class */
public class TeamObjectComparator extends GameObjectComparator {

    /* renamed from: a */
    private final String name;

    /* renamed from: b */
    private final int teamColorId;

    /* renamed from: c */
    private final ArrayList teams;

    public TeamObjectComparator(int i, ArrayList arrayList) {
        this.teamColorId = i;
        this.teams = arrayList;
        this.name = "Team " + PlayerTeam.updateFogOfWar(i);
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: a */
    public boolean isGroup() {
        return true;
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: b */
    public String getName() {
        return this.name;
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: c */
    public int getUnitCount() {
        return PlayerTeam.i(this.teamColorId);
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: d */
    public int getIncome() {
        return PlayerTeam.i(this.teamColorId);
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: a */
    public int getStat(StatType statType) {
        int iCalculate = 0;
        Iterator it = this.teams.iterator();
        while (it.hasNext()) {
            iCalculate += statType.calculate((PlayerTeam) it.next());
        }
        return iCalculate;
    }
}
