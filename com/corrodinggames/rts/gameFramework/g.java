package com.corrodinggames.rts.gameFramework;

import java.util.Locale;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/g.class */
public final class g {
    protected static h a;

    public static h a() {
        if (a == null) {
            String lowerCase = System.getProperty("os.name", "generic").toLowerCase(Locale.ENGLISH);
            if (lowerCase.indexOf("mac") >= 0 || lowerCase.indexOf("darwin") >= 0) {
                a = h.MacOS;
            } else if (lowerCase.indexOf("win") >= 0) {
                a = h.Windows;
            } else if (lowerCase.indexOf("nux") >= 0) {
                a = h.Linux;
            } else {
                a = h.Other;
            }
        }
        return a;
    }
}
