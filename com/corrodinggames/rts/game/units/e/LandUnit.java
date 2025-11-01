package com.corrodinggames.rts.game.units.e;

import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.MovableUnit;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.m.Texture;

/* renamed from: com.corrodinggames.rts.game.units.e.j */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e/j.class */
public abstract class LandUnit extends MovableUnit {

    /* renamed from: dK */
    float fallVelocity;

    /* renamed from: dL */
    public static Texture landUnitIconTexture = null;

    /* renamed from: dM */
    public static Texture landUnitIconTextureExp = null;

    /* renamed from: dN */
    public static Texture[] landUnitIconTextures = new Texture[10];

    /* renamed from: dO */
    public static Texture[] landUnitIconTexturesExp = new Texture[10];

    public LandUnit(boolean z) {
        super(z);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        if (getUnitAICombatTarget()) {
            return landUnitIconTexturesExp[this.team.getTeamColorIndex()];
        }
        return landUnitIconTextures[this.team.getTeamColorIndex()];
    }

    /* renamed from: dt */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        landUnitIconTexture = gameEngine.graphicsEngine2.a(R.drawable.unit_icon_land);
        if (landUnitIconTexture == null) {
            throw new RuntimeException("IMAGE_ICON is null");
        }
        landUnitIconTextures = PlayerTeam.getUnitCountByType(landUnitIconTexture);
        landUnitIconTextureExp = gameEngine.graphicsEngine2.a(R.drawable.unit_icon_land_exp);
        if (landUnitIconTextureExp == null) {
            throw new RuntimeException("IMAGE_ICON_EXP is null");
        }
        landUnitIconTexturesExp = PlayerTeam.getUnitCountByType(landUnitIconTextureExp);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (this.isDestroyed) {
            float f2 = 0.0f;
            if (isMoving()) {
                f2 = -10.0f;
            }
            if (this.posZ > f2) {
                if (this.posZ > 0.0f && this.fallVelocity < 0.4f) {
                    this.fallVelocity = 0.4f;
                }
                this.fallVelocity += 0.002f * f;
                this.posZ -= this.fallVelocity * f;
                if (this.posZ <= f2) {
                    this.posZ = f2;
                }
            }
        }
        if (!isAlive() || this.isDestroyed || (this instanceof h)) {
            return;
        }
        if (this.posZ < 0.0f) {
            this.posZ += 0.2f * f;
            if (this.posZ >= 0.0f) {
                this.posZ = 0.0f;
            }
        }
        if (this.posZ > 0.0f) {
            this.fallVelocity += 0.03f * f;
            if (this.posZ < 0.0f) {
                this.fallVelocity = Utility.clamp(this.fallVelocity, 0.2f);
            }
            this.posZ -= this.fallVelocity * f;
            if (this.posZ <= 0.0f) {
                if (this.posZ < 0.0f) {
                    this.posZ = 0.0f;
                }
                this.fallVelocity = 0.0f;
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: h */
    public UnitMovementType getAirUnitMovementType() {
        return UnitMovementType.LAND;
    }
}
