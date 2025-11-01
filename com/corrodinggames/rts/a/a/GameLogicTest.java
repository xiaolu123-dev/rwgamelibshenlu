package com.corrodinggames.rts.a.a;

import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.utility.y;

/* renamed from: com.corrodinggames.rts.a.a.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/a/a/a.class */
public class GameLogicTest extends Test {
    /* renamed from: a */
    public void testTiming() {
        GameEngine.logInfo("== Testing GameLogic ==");
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.lastTick = 1000;
        Assert.assertTrue(y.b(1000, 5));
        Assert.assertTrue(y.b(1000, 1100));
        Assert.assertTrue(y.b(900, 200));
        Assert.assertFalse(y.b(-9999, 200));
        Assert.assertFalse(y.b(1100, 200));
        Assert.assertFalse(y.b(700, 200));
        gameEngine.lastTick = 1000;
        Assert.assertTrue(y.a(500, 300));
        Assert.assertFalse(y.a(900, 300));
    }
}
