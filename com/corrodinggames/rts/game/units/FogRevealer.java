package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.units.u */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/u.class */
public class FogRevealer extends x {

    /* renamed from: a */
    public int sightRange;

    /* renamed from: b */
    public float lifeTimer;

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeByte(0);
        gameOutputStream.writeInt(this.sightRange);
        gameOutputStream.writeFloat(this.lifeTimer);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        gameInputStream.readByte();
        this.sightRange = gameInputStream.readInt();
        this.lifeTimer = gameInputStream.readFloat();
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.fogRevealer;
    }

    public static void f() {
        GameEngine.getInstance();
    }

    public FogRevealer(boolean z) {
        super(z);
        this.sightRange = 14;
        this.lifeTimer = 60.0f;
    }

    @Override // com.corrodinggames.rts.game.units.x, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        this.lifeTimer -= f;
        if (this.lifeTimer < 0.0f) {
            getUnitAICondition();
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: s */
    public int getSightRange() {
        return this.sightRange;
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
}
