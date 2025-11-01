package com.corrodinggames.rts.a.a;

import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;

/* renamed from: com.corrodinggames.rts.a.a.n */
/* loaded from: game-lib.jar:com/corrodinggames/rts/a/a/n.class */
public class Assert {
    /* renamed from: a */
    public void runUnitTests() {
        GameEngine.logInfo("Running unit tests");
        new LogicBooleanTest().runTests();
        new MathTest().runTests();
        new FastNodeQueueTest().runAllTests();
        new UtilityTests().runAllTests();
        new GameLogicTest().testTiming();
        new PerformanceTests().runPerformanceTests();
        new UnitReferenceTest().runUnitReferenceTests();
    }

    /* renamed from: a */
    public static void assertTrue(boolean z) {
        if (!z) {
            throw new RuntimeException("Asset failed");
        }
    }

    /* renamed from: b */
    public static void assertFalse(boolean z) {
        if (z) {
            throw new RuntimeException("Asset failed");
        }
    }

    /* renamed from: a */
    public static void assertEquals(int i, int i2) {
        if (i != i2) {
            throw new RuntimeException("Asset failed (int):" + i + "!=" + i2);
        }
    }

    /* renamed from: a */
    public static void assertEquals(float f, float f2) {
        if (Utility.abs(f - f2) > 0.001f) {
            throw new RuntimeException("Asset failed (float):" + f + "!=" + f2);
        }
    }

    /* renamed from: a */
    public static void assertEquals(String str, String str2) {
        if (!str.equals(str2)) {
            throw new RuntimeException("Asset failed:" + str + "!=" + str2);
        }
    }

    /* renamed from: b */
    public static void assertEqualsDebug(String str, String str2) {
        GameEngine.logInfo("assertEqualDebug:'" + str + "' vs '" + str2 + "'");
        assertEquals(str, str2);
    }

    /* renamed from: c */
    public static void assertEqualsFloat(String str, String str2) {
        assertEquals(Float.valueOf(Float.parseFloat(str)).floatValue(), Float.valueOf(Float.parseFloat(str2)).floatValue());
    }

    /* renamed from: a */
    public static void assertEquals(Object obj, Object obj2) {
        if (obj != obj2) {
            throw new RuntimeException("Asset failed:" + obj + "!=" + obj2);
        }
    }
}
