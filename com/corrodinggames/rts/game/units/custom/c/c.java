package com.corrodinggames.rts.game.units.custom.c;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.ConnectionStatus;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.m.ag;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/c/c.class */
public class c {
    m d = new m();
    public static f f;
    static final Rect a = new Rect();
    static final RectF b = new RectF();
    static final Paint c = new Paint();
    static Paint e = new Paint();

    static {
        e.a(255, 0, 0, 200);
        f = new f();
    }

    public void a(CustomUnitConfig customUnitConfig) {
        Object[] objArrA = this.d.a();
        for (int i = this.d.a - 1; i >= 0; i--) {
            e eVar = (e) objArrA[i];
            a aVarA = customUnitConfig.a(eVar.a.g);
            if (aVarA != null) {
                eVar.a = aVarA;
                while (eVar.b.size() > eVar.a.d) {
                    eVar.b.remove(eVar.b.size() - 1);
                }
            } else {
                this.d.remove(i);
            }
        }
    }

    public e a(a aVar, boolean z) {
        int i = this.d.a;
        Object[] objArrA = this.d.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            if (eVar.a == aVar) {
                return eVar;
            }
        }
        if (z) {
            e eVar2 = new e(aVar);
            this.d.add(eVar2);
            return eVar2;
        }
        return null;
    }

    public int a(a aVar) {
        e eVarA = a(aVar, false);
        if (eVarA == null) {
            return 0;
        }
        return eVarA.b.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v71, types: [android.graphics.Paint] */
    public void a(float f2, BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        int i = this.d.a;
        if (i == 0) {
            return;
        }
        Object[] objArrA = this.d.a();
        for (int i2 = 0; i2 < i; i2++) {
            e eVar = (e) objArrA[i2];
            a aVar = eVar.a;
            int i3 = eVar.b.a;
            Object[] objArrA2 = eVar.b.a();
            for (int i4 = i3 - 1; i4 >= 0; i4--) {
                d dVar = (d) objArrA2[i4];
                if (dVar.c) {
                    BaseUnit baseUnit2 = dVar.a;
                    if (aVar.e != null) {
                        Texture texture = aVar.e;
                        float f3 = baseUnit.posX - GameEngine.getInstance().mapHeight;
                        float f4 = ((baseUnit.posY - GameEngine.getInstance().worldWidth) - baseUnit.posZ) - 10.0f;
                        float fSqrt = texture.u;
                        float angleBetweenPoints = Utility.getAngleBetweenPoints(baseUnit.posX, baseUnit.posY - baseUnit.posZ, baseUnit2.posX, baseUnit2.posY - baseUnit2.posZ);
                        float fDistanceSq = Utility.distanceSq(baseUnit.posX, baseUnit.posY - baseUnit.posZ, baseUnit2.posX, baseUnit2.posY - baseUnit2.posZ);
                        if (fDistanceSq < (texture.q - 2) * (texture.q - 2)) {
                            fSqrt = Utility.sqrt((int) fDistanceSq);
                        }
                        gameEngine.graphicsEngine2.k();
                        gameEngine.graphicsEngine2.a(angleBetweenPoints + 90.0f, f3, f4);
                        a.a(0, (int) (texture.q - fSqrt), texture.p, texture.q);
                        b.a(f3 - texture.r, f4 - fSqrt, f3 + texture.r, f4);
                        ag agVar = ag.r;
                        if (dVar.d != 0.0f) {
                            agVar = c;
                            int iAbs = (int) Math.abs(dVar.d * 5.0f);
                            if (iAbs > 250) {
                                iAbs = 250;
                            }
                            agVar.a(255, 255, 255 - iAbs, 255 - iAbs);
                        }
                        gameEngine.graphicsEngine2.a(texture, a, b, agVar);
                        gameEngine.graphicsEngine2.l();
                    }
                    if (aVar.f != null) {
                        gameEngine.graphicsEngine2.a(baseUnit.posX - gameEngine.mapHeight, (baseUnit.posY - gameEngine.worldWidth) - baseUnit.posZ, baseUnit2.posX - gameEngine.mapHeight, (baseUnit2.posY - gameEngine.worldWidth) - baseUnit2.posZ, aVar.f);
                    }
                }
            }
        }
    }

    public void a(GameOutputStream gameOutputStream) {
        if (this.d.a == 0) {
            gameOutputStream.writeByte(-1);
            return;
        }
        gameOutputStream.writeByte(0);
        short size = (short) this.d.size();
        gameOutputStream.writeShort(size);
        Object[] objArrA = this.d.a();
        for (int i = 0; i < size; i++) {
            e eVar = (e) objArrA[i];
            gameOutputStream.writeAnimationTag(eVar.a.g);
            gameOutputStream.writeShort((short) eVar.b.size());
            Iterator it = eVar.b.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                gameOutputStream.writeUnitIdOrNullBaseUnit(dVar.a);
                gameOutputStream.writeBoolean(dVar.b);
                gameOutputStream.writeBoolean(dVar.c);
            }
        }
    }

    public void a(BaseUnit baseUnit, GameInputStream gameInputStream) {
        if (gameInputStream.readByte() == -1) {
            return;
        }
        int shortValue = gameInputStream.readShortValue();
        this.d.clear();
        for (int i = 0; i < shortValue; i++) {
            AnimationTag animationTag = gameInputStream.readAnimationTag();
            a aVarA = null;
            if (baseUnit instanceof CustomUnit) {
                aVarA = ((CustomUnit) baseUnit).unitConfig.a(animationTag);
            }
            e eVar = null;
            if (aVarA != null) {
                eVar = new e(aVarA);
                this.d.add(eVar);
            }
            int shortValue2 = gameInputStream.readShortValue();
            for (int i2 = 0; i2 < shortValue2; i2++) {
                d dVar = new d();
                dVar.a = gameInputStream.startBlockNamed(ConnectionStatus.expected);
                dVar.b = gameInputStream.readBoolean();
                dVar.c = gameInputStream.readBoolean();
                if (dVar.a != null && eVar != null) {
                    eVar.b.add(dVar);
                }
            }
        }
    }
}
