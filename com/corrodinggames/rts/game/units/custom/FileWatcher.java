package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.game.units.custom.aa */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/aa.class */
class FileWatcher {
    public long a = a(true);
    public String b;

    public FileWatcher(String str) {
        this.b = str;
    }

    public long a(boolean z) {
        if (GameEngine.isAndroidVersion()) {
            return 0L;
        }
        long jA = com.corrodinggames.rts.gameFramework.j.a(this.b, z);
        if (z && jA == 0) {
            GameEngine.logInfo("Failed to watch: " + this.b);
        }
        return jA;
    }
}
