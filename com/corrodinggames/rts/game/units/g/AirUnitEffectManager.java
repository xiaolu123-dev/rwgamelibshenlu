package com.corrodinggames.rts.game.units.g;

import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.units.g.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/g/c.class */
public final class AirUnitEffectManager {
    public static void a(UnitEntity unitEntity, float f) {
        m mVar = unitEntity.bp;
        if (mVar == null) {
            return;
        }
        int i = GameEngine.getInstance().lastTick;
        Object[] objArrA = mVar.a();
        for (int i2 = mVar.a - 1; i2 >= 0; i2--) {
            AirUnitEffect airUnitEffect = (AirUnitEffect) objArrA[i2];
            if (airUnitEffect.effectId <= i) {
                mVar.remove(i2);
            } else {
                airUnitEffect.a(unitEntity, f);
            }
        }
    }

    public static void a(UnitEntity unitEntity, AirUnitEffect airUnitEffect) {
        if (unitEntity.bp == null) {
            unitEntity.bp = new m();
        }
        if (unitEntity.bp.size() > 1000) {
            unitEntity.a("status effect limit reached");
        } else {
            unitEntity.bp.add(airUnitEffect);
        }
    }

    public static void a(UnitEntity unitEntity, GameOutputStream gameOutputStream) {
        int size;
        m mVar = unitEntity.bp;
        if (mVar == null) {
            size = 0;
        } else {
            size = mVar.size();
        }
        gameOutputStream.writeShort((short) size);
        if (size == 0) {
            return;
        }
        gameOutputStream.startBlock("s");
        Object[] objArrA = mVar.a();
        for (int i = 0; i < mVar.a; i++) {
            AirUnitEffect airUnitEffect = (AirUnitEffect) objArrA[i];
            gameOutputStream.writeEnumOrdinalOrMinusOne(airUnitEffect.b());
            airUnitEffect.a(unitEntity, gameOutputStream);
        }
        gameOutputStream.endBlock("s");
    }

    public static void a(UnitEntity unitEntity, GameInputStream gameInputStream) {
        int shortValue = gameInputStream.readShortValue();
        if (shortValue <= 0) {
            unitEntity.bp = null;
            return;
        }
        if (unitEntity.bp == null) {
            unitEntity.bp = new m();
        } else {
            unitEntity.bp.clear();
        }
        m mVar = unitEntity.bp;
        gameInputStream.startBlockNamed("s");
        for (int i = 0; i < shortValue; i++) {
            AirUnitEffectType airUnitEffectType = (AirUnitEffectType) gameInputStream.readEnumOrdinalOrNull(AirUnitEffectType.class);
            if (airUnitEffectType == null) {
                throw new IOException("Unknown status effect type");
            }
            AirUnitEffect airUnitEffectA = airUnitEffectType.a();
            airUnitEffectA.a(unitEntity, gameInputStream);
            mVar.add(airUnitEffectA);
        }
        gameInputStream.d("s");
    }
}
