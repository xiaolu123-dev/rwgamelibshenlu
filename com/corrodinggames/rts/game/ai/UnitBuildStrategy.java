package com.corrodinggames.rts.game.ai;

import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.a.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/d.class */
public abstract class UnitBuildStrategy {
    String b;
    public ArrayList c = new ArrayList();
    private ArrayList a = new ArrayList();
    final /* synthetic */ AIController d;

    public abstract boolean a(UnitType unitType);

    public UnitBuildStrategy(AIController aIController, String str) {
        this.d = aIController;
        this.b = str;
        aIController.debugMessages.add(this);
    }

    public boolean b(UnitType unitType) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            if (((e) it.next()).a == unitType) {
                return true;
            }
        }
        return false;
    }

    public float c(UnitType unitType) {
        return 10.0f;
    }

    public ArrayList a() {
        Collections.shuffle(this.a);
        return this.a;
    }

    public void b() {
        this.c = new ArrayList();
        float f = 0.0f;
        Iterator it = UnitTypeEnum.ae.iterator();
        while (it.hasNext()) {
            UnitType unitType = (UnitType) it.next();
            if (a(unitType)) {
                float fC = c(unitType);
                f += fC;
                this.c.add(new e(this, unitType, fC));
            }
        }
        this.a = new ArrayList(this.c);
        if (this.c.size() == 0) {
            GameEngine.logInfo("AI: rebuildUnitMix: no units in unitMix:" + this.b);
        }
    }

    public UnitType c() {
        return a((UnitMovementType) null, -1);
    }

    public UnitType a(UnitMovementType unitMovementType) {
        return a(unitMovementType, -1);
    }

    public boolean a(UnitType unitType, UnitMovementType unitMovementType) {
        if (unitMovementType == null) {
            return true;
        }
        UnitMovementType unitMovementType2 = unitType.getUnitMovementType();
        if (unitMovementType2 == UnitMovementType.OVER_CLIFF) {
            unitMovementType2 = UnitMovementType.LAND;
        }
        if (unitMovementType2 == UnitMovementType.OVER_CLIFF_WATER) {
            unitMovementType2 = UnitMovementType.HOVER;
        }
        if (unitMovementType2 == unitMovementType) {
            return true;
        }
        return false;
    }

    public UnitType a(UnitMovementType unitMovementType, int i) {
        if (this.c.size() == 0) {
            GameEngine.logInfo("AI: getRandomUnitType: no units in unitMix:" + this.b);
            return null;
        }
        float f = 0.0f;
        int i2 = 0;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (a(eVar.a, unitMovementType) && (i == -1 || eVar.a.canBeBuilt() <= i)) {
                f += eVar.b;
                i2++;
            }
        }
        if (i2 == 0) {
            return null;
        }
        float fRandomFloatInRange = Utility.randomFloatInRange(0.0f, f);
        float f2 = 0.0f;
        Iterator it2 = this.c.iterator();
        while (it2.hasNext()) {
            e eVar2 = (e) it2.next();
            if (a(eVar2.a, unitMovementType) && (i == -1 || eVar2.a.canBeBuilt() <= i)) {
                f2 += eVar2.b;
                if (f2 > fRandomFloatInRange) {
                    return eVar2.a;
                }
            }
        }
        GameEngine.logInfo("Did not find getRandomUnit, this should only happen very rarely, name:" + this.b + " unitMix.size:" + this.c.size() + " minPrice:" + i + " movementType:" + unitMovementType + " totalUnits:" + i2);
        return ((e) this.c.get(this.c.size() - 1)).a;
    }
}
