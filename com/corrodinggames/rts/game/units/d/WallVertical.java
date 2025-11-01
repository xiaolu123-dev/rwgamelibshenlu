package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;

/* renamed from: com.corrodinggames.rts.game.units.d.w */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/w.class */
public class WallVertical extends FactoryWithQueue {

    /* renamed from: a */
    static Texture baseTexture = null;

    /* renamed from: b */
    static Texture[] teamTextures = new Texture[10];

    /* renamed from: c */
    static Texture deadTexture = null;

    public static void b() {
        GameEngine gameEngine = GameEngine.getInstance();
        baseTexture = gameEngine.graphicsEngine2.a(R.drawable.wall_v);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.wall_v);
        teamTextures = PlayerTeam.getUnitCountByType(baseTexture);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadTexture;
        }
        if (this.team == null) {
            return teamTextures[teamTextures.length - 1];
        }
        return teamTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
    }

    public WallVertical(boolean z) {
        super(z);
        b(baseTexture);
        this.speed = 15.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 700.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = baseTexture;
        this.buildingTargetRect.a(0, 0, 1, 0);
        this.buildingVelocityRect.a(0, 0, 1, 0);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.wall_v;
    }
}
