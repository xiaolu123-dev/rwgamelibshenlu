package com.corrodinggames.rts.gameFramework.f;

/* renamed from: com.corrodinggames.rts.gameFramework.f.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/b.class */
abstract class BackgroundTask {

    /* renamed from: a */
    String taskName;

    /* renamed from: b */
    abstract void run();

    BackgroundTask(String str) {
        this.taskName = str;
    }

    /* renamed from: a */
    String getTaskName() {
        return this.taskName;
    }
}
