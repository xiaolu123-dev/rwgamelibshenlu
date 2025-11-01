package com.corrodinggames.rts.gameFramework.f;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/x.class */
public class x extends com.corrodinggames.rts.game.units.x {
    com.corrodinggames.rts.game.units.custom.e.f a;

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.fogRevealer;
    }

    public x() {
        super(true);
        this.a = new com.corrodinggames.rts.game.units.custom.e.f();
        this.team = PlayerTeam.TEAM_ALL;
    }

    @Override // com.corrodinggames.rts.game.units.x, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        GameEngine.setTeamChat("PlaceholderUnit was updated");
        getUnitAICondition();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: t */
    public boolean isRevealer() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.x, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: u */
    public boolean isStealth() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: df */
    public com.corrodinggames.rts.game.units.custom.e.f getUnitAICombatRange() {
        return this.a;
    }

    public void a(com.corrodinggames.rts.game.units.custom.e.f fVar) {
        this.a = fVar;
    }
}
