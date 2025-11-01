package com.corrodinggames.rts.gameFramework.j;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.TimerTask;

/* renamed from: com.corrodinggames.rts.gameFramework.j.av */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/av.class */
class KeepAliveTimer extends TimerTask {
    private final NetworkEngine c;
    public boolean a = true;
    public long b = 0;

    KeepAliveTimer(NetworkEngine networkEngine) {
        this.c = networkEngine;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.c.au != 0 && (jCurrentTimeMillis > this.c.au + 5 || jCurrentTimeMillis < this.c.au)) {
                this.c.au = 0L;
                this.c.Q();
            }
            if (jCurrentTimeMillis > this.b + 1000 || jCurrentTimeMillis < this.b) {
                this.b = jCurrentTimeMillis;
                if (this.a) {
                    GameOutputStream gameOutputStream = new GameOutputStream();
                    gameOutputStream.writeLong(System.currentTimeMillis());
                    gameOutputStream.writeByte(0);
                    this.c.g(gameOutputStream.buildPacketData(108));
                } else {
                    this.c.P();
                }
                this.a = !this.a;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
