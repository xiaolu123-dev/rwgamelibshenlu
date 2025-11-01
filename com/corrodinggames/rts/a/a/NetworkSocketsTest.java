package com.corrodinggames.rts.a.a;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.corrodinggames.rts.a.a.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/a/a/b.class */
public class NetworkSocketsTest extends Test {
    /* renamed from: a */
    public void test() {
        testSocketLoop();
    }

    /* renamed from: b */
    public void testSocketLoop() throws IllegalAccessException, InterruptedException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        GameEngine.logInfo("networkSocks");
        GameEngine gameEngine = GameEngine.getInstance();
        for (int i = 0; i < 10000; i++) {
            gameEngine.networkEngine.b(false);
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            gameEngine.networkEngine.b("test");
        }
        GameEngine.logInfo("done");
        try {
            Thread.sleep(100000L);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
    }
}
