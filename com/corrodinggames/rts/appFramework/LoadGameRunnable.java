package com.corrodinggames.rts.appFramework;

import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.appFramework.h */
/* loaded from: game-lib.jar:com/corrodinggames/rts/appFramework/h.class */
class LoadGameRunnable implements Runnable {

    /* renamed from: a */
    public String saveName;
    final /* synthetic */ InGameActivity b;

    LoadGameRunnable(InGameActivity inGameActivity) {
        this.b = inGameActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.stopGameThread();
        gameEngine.gameSaver.b(this.saveName, false);
        gameEngine.startGameThread();
        if (this.b.progressDialog != null && this.b.progressDialog.isShowing()) {
            this.b.b(0);
        }
    }
}
