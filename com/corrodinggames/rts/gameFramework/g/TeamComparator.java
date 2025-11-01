package com.corrodinggames.rts.gameFramework.g;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;

/* renamed from: com.corrodinggames.rts.gameFramework.g.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/g/e.class */
public class TeamComparator extends GameObjectComparator {

    /* renamed from: a */
    private final PlayerTeam team;

    public TeamComparator(PlayerTeam playerTeam) {
        this.team = playerTeam;
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: a */
    public boolean isGroup() {
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: b */
    public String getName() {
        if (this.team.teamName == null) {
            return VariableScope.nullOrMissingString;
        }
        return this.team.teamName;
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: c */
    public int getUnitCount() {
        return this.team.getTeamUnitCount();
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: d */
    public int getIncome() {
        return -1;
    }

    @Override // com.corrodinggames.rts.gameFramework.g.GameObjectComparator
    /* renamed from: a */
    public int getStat(StatType statType) {
        return statType.calculate(this.team);
    }
}
