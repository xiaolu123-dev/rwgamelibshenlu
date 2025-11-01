package com.corrodinggames.rts.gameFramework.k;

import android.graphics.Point;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.PositionData;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/k/h.class */
public class h extends c {
    f a;
    PositionData b = new PositionData();
    static Point c = new Point();

    public h(f fVar) {
        this.a = fVar;
    }

    @Override // com.corrodinggames.rts.gameFramework.k.c
    public PositionData a(BaseUnit baseUnit) {
        PositionData positionDataA = a(baseUnit.posX, baseUnit.posY);
        if (positionDataA == null) {
            return null;
        }
        PositionData positionDataA2 = a(positionDataA.posX, positionDataA.posY);
        if (positionDataA2 == null) {
            return positionDataA;
        }
        PositionData positionDataA3 = a(positionDataA2.posX, positionDataA2.posY);
        if (positionDataA3 == null) {
            return positionDataA2;
        }
        return positionDataA3;
    }

    @Override // com.corrodinggames.rts.gameFramework.k.c
    public void d(BaseUnit baseUnit) {
        if (this.a != null) {
            this.a.d();
        }
        GameEngine gameEngine = GameEngine.getInstance();
        float f = gameEngine.mapHeight;
        float f2 = gameEngine.worldWidth;
        PositionData positionDataE = e(baseUnit);
        if (positionDataE != null) {
            float f3 = positionDataE.posX;
            float f4 = positionDataE.posY;
            f.c.b(-16776961);
            gameEngine.graphicsEngine2.a(baseUnit.posX - f, baseUnit.posY - f2, f3 - f, f4 - f2, f.c);
            PositionData positionDataB = b(baseUnit);
            if (positionDataB != null) {
                f.c.b(-7829368);
                gameEngine.graphicsEngine2.a(f3 - f, f4 - f2, positionDataB.posX - f, positionDataB.posY - f2, f.c);
            }
        }
        PositionData positionDataA = a(baseUnit);
        if (positionDataA != null) {
            float f5 = positionDataA.posX;
            float f6 = positionDataA.posY;
            f.c.b(-256);
            gameEngine.graphicsEngine2.a(baseUnit.posX - f, baseUnit.posY - f2, f5 - f, f6 - f2, f.c);
        }
    }

    public PositionData e(BaseUnit baseUnit) {
        return a(baseUnit.posX, baseUnit.posY);
    }

    @Override // com.corrodinggames.rts.gameFramework.k.c
    public PositionData b(BaseUnit baseUnit) {
        PositionData positionDataA = a(baseUnit.posX, baseUnit.posY);
        if (positionDataA == null) {
            return null;
        }
        return a(positionDataA.posX, positionDataA.posY);
    }

    @Override // com.corrodinggames.rts.gameFramework.k.c
    public void c(BaseUnit baseUnit) {
    }

    public PositionData a(float f, float f2) {
        byte bA;
        if (this.a.b == null) {
            return null;
        }
        TileMap tileMap = GameEngine.getInstance().tileMap;
        int i = (int) (f * tileMap.tileScaleX);
        int i2 = (int) (f2 * tileMap.tileScaleY);
        if (!tileMap.isInBounds(i, i2) || (bA = this.a.a(i, i2)) == 0) {
            return null;
        }
        f.a(bA, c);
        int i3 = i - c.worldX;
        int i4 = i2 - c.worldY;
        this.b.posX = (i3 * tileMap.tileWorldSizeX) + tileMap.halfTileWorldSizeX;
        this.b.posY = (i4 * tileMap.tileWorldSizeY) + tileMap.halfTileWorldSizeY;
        return this.b;
    }
}
