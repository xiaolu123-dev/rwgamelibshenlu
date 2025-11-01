package com.corrodinggames.rts.gameFramework.f;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.f.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/c.class */
class UnitActionTimer {

    /* renamed from: a */
    BaseUnit unit;

    /* renamed from: b */
    AbstractUnitAction action;

    /* renamed from: c */
    float timer;

    /* renamed from: d */
    boolean isNegative;

    /* renamed from: e */
    boolean field_e;

    /* renamed from: f */
    static com.corrodinggames.rts.gameFramework.utility.m timers = new com.corrodinggames.rts.gameFramework.utility.m();

    UnitActionTimer() {
    }

    /* renamed from: a */
    public static void startTimer(BaseUnit baseUnit, AbstractUnitAction abstractUnitAction, boolean z, boolean z2) {
        UnitActionTimer unitActionTimerFindTimer = findTimer(baseUnit, abstractUnitAction, z2);
        if (unitActionTimerFindTimer == null) {
            unitActionTimerFindTimer = new UnitActionTimer();
            timers.add(unitActionTimerFindTimer);
        }
        unitActionTimerFindTimer.unit = baseUnit;
        unitActionTimerFindTimer.action = abstractUnitAction;
        unitActionTimerFindTimer.timer = 10.0f;
        unitActionTimerFindTimer.isNegative = z;
        unitActionTimerFindTimer.field_e = z2;
    }

    /* renamed from: a */
    public static UnitActionTimer findTimer(BaseUnit baseUnit, AbstractUnitAction abstractUnitAction, boolean z) {
        Iterator it = timers.iterator();
        while (it.hasNext()) {
            UnitActionTimer unitActionTimer = (UnitActionTimer) it.next();
            if (unitActionTimer.unit == baseUnit && unitActionTimer.action == abstractUnitAction && unitActionTimer.field_e == z) {
                return unitActionTimer;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static float getTimerValue(BaseUnit baseUnit, AbstractUnitAction abstractUnitAction, boolean z) {
        UnitActionTimer unitActionTimerFindTimer = findTimer(baseUnit, abstractUnitAction, z);
        if (unitActionTimerFindTimer != null) {
            float f = unitActionTimerFindTimer.timer / 10.0f;
            if (unitActionTimerFindTimer.isNegative) {
                f = -f;
            }
            return f;
        }
        return 0.0f;
    }

    /* renamed from: a */
    public static void updateTimers(float f) {
        for (int size = timers.size() - 1; size >= 0; size--) {
            UnitActionTimer unitActionTimer = (UnitActionTimer) timers.get(size);
            unitActionTimer.timer -= f;
            if (unitActionTimer.timer <= 0.0f) {
                timers.remove(size);
            }
        }
    }
}
