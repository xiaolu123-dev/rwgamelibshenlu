package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.game.GameLogic;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ar */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ar.class */
public class PlatformHelper {
    public static int a(int i) {
        return i + 5;
    }

    public static String a() {
        if (!GameEngine.isDesktopVersion()) {
            return null;
        }
        return ((GameLogic) GameEngine.getInstance()).getSomeString();
    }
}
