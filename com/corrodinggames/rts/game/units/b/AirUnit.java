package com.corrodinggames.rts.game.units.b;

import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.MovableUnit;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.units.b.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/b/b.class */
public abstract class AirUnit extends MovableUnit {
    float h;
    boolean i;
    float j;
    Boolean k;
    Boolean l;
    public static Texture m = null;
    public static Texture[] n = new Texture[10];

    public AirUnit(boolean z) {
        super(z);
        this.i = false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeFloat(this.h);
        gameOutputStream.writeBoolean(this.i);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.h = gameInputStream.readFloat();
        this.i = gameInputStream.readBoolean();
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return n[this.team.getTeamColorIndex()];
    }

    /* renamed from: K */
    public static void loadAirUnitTextures() {
        m = GameEngine.getInstance().graphicsEngine2.a(R.drawable.unit_icon_air);
        n = PlayerTeam.getUnitCountByType(m);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: h */
    public UnitMovementType getAirUnitMovementType() {
        return UnitMovementType.AIR;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        Effect effectCreateSmokeEffect;
        super.updateAirUnitPhysics(f);
        if (this.isDestroyed) {
            if (this.posZ > 0.0f) {
                this.h += 0.06f * f;
                this.posZ -= this.h * f;
                return;
            }
            if (this.k == null) {
                this.k = Boolean.valueOf(isMoving());
            }
            if (this.l == null) {
                this.l = Boolean.valueOf(remove());
            }
            if (!this.i) {
                this.i = true;
                if (this.k.booleanValue()) {
                    a(UnitSize.verysmall);
                    if (this.l.booleanValue()) {
                        GameEngine.getInstance().effectManager.createDirectedExplosion(this.posX, this.posY, 0.0f, 0, 0.0f, 0.0f, this.rotationSpeed);
                    }
                } else {
                    a(UnitSize.small);
                }
                this.h = 0.0f;
                return;
            }
            if (!this.k.booleanValue()) {
                this.posZ = 0.0f;
                return;
            }
            if (this.posZ > -10.0f) {
                this.h += 8.0E-4f * f;
                this.posZ -= this.h * f;
                if (this.l.booleanValue()) {
                    this.j += f;
                    if (this.j > 30.0f) {
                        this.j = 0.0f;
                        if (isBuilding() && (effectCreateSmokeEffect = GameEngine.getInstance().effectManager.createSmokeEffect(this.posX, this.posY, this.posZ, this.rotationSpeed)) != null) {
                            effectCreateSmokeEffect.P = 0.0f;
                            effectCreateSmokeEffect.Q = -0.1f;
                        }
                    }
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.posZ > -1.0f) {
            for (int i = 0; i < 3; i++) {
                gameEngine.effectManager.createBloodEffect2(this.posX, this.posY, this.posZ);
            }
        }
        return super.destroyAirUnit();
    }
}
