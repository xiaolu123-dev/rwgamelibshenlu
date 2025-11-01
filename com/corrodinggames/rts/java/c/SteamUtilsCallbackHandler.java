package com.corrodinggames.rts.java.c;

import com.codedisaster.steamworks.SteamUtilsCallback;

/* renamed from: com.corrodinggames.rts.java.c.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/java/c/c.class */
public class SteamUtilsCallbackHandler implements SteamUtilsCallback {
    final /* synthetic */ JavaSteamEngine a;

    public SteamUtilsCallbackHandler(JavaSteamEngine javaSteamEngine) {
        this.a = javaSteamEngine;
    }

    @Override // com.codedisaster.steamworks.SteamUtilsCallback
    public void onSteamShutdown() {
    }
}
