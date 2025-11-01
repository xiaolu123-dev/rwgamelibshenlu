package com.corrodinggames.rts.gameFramework.f;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/an.class */
public class an {
    static com.corrodinggames.rts.gameFramework.utility.m a = new com.corrodinggames.rts.gameFramework.utility.m();
    static final x b = new x();

    public static ao a(long j) {
        Object[] objArrA = a.a();
        for (int i = a.a - 1; i >= 0; i--) {
            ao aoVar = (ao) objArrA[i];
            if (aoVar.a == j) {
                return aoVar;
            }
        }
        return null;
    }

    public static ao a(BaseUnit baseUnit) {
        ao aoVarA = a(baseUnit.objectId);
        if (aoVarA == null) {
            aoVarA = new ao();
            aoVarA.a = baseUnit.objectId;
            aoVarA.b = baseUnit.unitLevel;
            aoVarA.c = baseUnit.unitExperience;
            aoVarA.d = GameEngine.getInstance().networkEngine.X;
            a.add(aoVarA);
        }
        return aoVarA;
    }

    public static void a(BaseUnit baseUnit, com.corrodinggames.rts.game.units.custom.d.b bVar) {
        if (!GameEngine.getInstance().networkEngine.B) {
            return;
        }
        ao aoVarA = a(baseUnit);
        aoVarA.b += bVar.f;
        aoVarA.c = bVar.c(aoVarA.c);
        if (!bVar.k.c()) {
            aoVarA.e = com.corrodinggames.rts.game.units.custom.e.f.b(aoVarA.e, bVar.k);
        }
    }

    public static void b(BaseUnit baseUnit, com.corrodinggames.rts.game.units.custom.d.b bVar) {
        if (!GameEngine.getInstance().networkEngine.B) {
            return;
        }
        ao aoVarA = a(baseUnit);
        aoVarA.b -= bVar.f;
        aoVarA.c = bVar.c(aoVarA.c);
        if (!bVar.k.c()) {
            aoVarA.e = com.corrodinggames.rts.game.units.custom.e.f.a(aoVarA.e, bVar.k);
        }
        if (a.a > 0) {
        }
    }

    public static boolean c(BaseUnit baseUnit, com.corrodinggames.rts.game.units.custom.d.b bVar) {
        ao aoVarA = a(baseUnit.objectId);
        if (aoVarA != null) {
            b.team = baseUnit.team;
            b.unitLevel = aoVarA.b;
            b.unitExperience = aoVarA.c;
            com.corrodinggames.rts.game.units.custom.e.f unitAICombatRange = b.getUnitAICombatRange();
            b.a(aoVarA.e);
            boolean zB = bVar.b(b);
            b.a(unitAICombatRange);
            return zB;
        }
        return bVar.b(baseUnit);
    }

    public static boolean a(LogicBoolean logicBoolean, UnitEntity unitEntity) {
        ao aoVarA = a(unitEntity.objectId);
        if (aoVarA != null) {
            int i = unitEntity.unitLevel;
            int i2 = unitEntity.unitExperience;
            unitEntity.unitLevel = aoVarA.b;
            unitEntity.unitExperience = aoVarA.c;
            boolean z = logicBoolean.read(unitEntity);
            unitEntity.unitLevel = i;
            unitEntity.unitExperience = i2;
            return z;
        }
        return logicBoolean.read(unitEntity);
    }

    public static void a() {
        if (a.a > 0) {
            GameEngine.logInfo("LagHiding: clearing: " + a.a);
        }
        a.clear();
    }

    public static void a(UnitEntity unitEntity, AbstractUnitAction abstractUnitAction) {
        if (a.size() == 0) {
            return;
        }
        int i = GameEngine.getInstance().networkEngine.X;
        for (int size = a.size() - 1; size >= 0; size--) {
            ao aoVar = (ao) a.get(size);
            if (aoVar.a == unitEntity.objectId) {
                a.remove(size);
                return;
            } else {
                if (aoVar.d < i + 80) {
                    a.remove(size);
                    return;
                }
            }
        }
    }
}
