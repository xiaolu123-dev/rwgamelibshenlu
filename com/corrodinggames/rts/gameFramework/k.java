package com.corrodinggames.rts.gameFramework;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/k.class */
class k extends Thread {
    boolean a = true;

    k() {
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws InterruptedException {
        while (this.a) {
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
            }
            j.b();
        }
    }
}
