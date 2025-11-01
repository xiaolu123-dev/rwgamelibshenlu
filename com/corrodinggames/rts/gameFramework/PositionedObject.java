package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.gameFramework.az */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/az.class */
public abstract class PositionedObject extends GameObject {
    public int ex;

    protected PositionedObject(boolean z) {
        super(z);
        this.ex = 0;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.debugPlaceholder("xy is:");
        gameOutputStream.writeFloat(this.posX);
        gameOutputStream.writeFloat(this.posY);
        gameOutputStream.writeFloat(this.posZ);
        gameOutputStream.writeInt(this.ex);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.posX = gameInputStream.readFloat();
        this.posY = gameInputStream.readFloat();
        this.posZ = gameInputStream.readFloat();
        this.ex = gameInputStream.readInt();
        super.readFromStream(gameInputStream);
    }
}
