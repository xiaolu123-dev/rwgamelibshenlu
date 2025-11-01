package com.corrodinggames.rts.gameFramework.j;

import java.util.TimerTask;

/* renamed from: com.corrodinggames.rts.gameFramework.j.o */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/o.class */
class ServerTimeoutTask extends TimerTask {

    /* renamed from: a */
    int timeoutSeconds;

    ServerTimeoutTask(int i) {
        this.timeoutSeconds = i;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        MasterServerClient.removeStaleServers(this.timeoutSeconds, -1);
    }
}
