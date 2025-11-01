package com.corrodinggames.rts.gameFramework.sound;

/* renamed from: com.corrodinggames.rts.gameFramework.a.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/a/c.class */
public class SoundRequest {

    /* renamed from: a */
    AndroidSound sound;

    /* renamed from: b */
    float volume;

    /* renamed from: c */
    float pitch;

    /* renamed from: d */
    int priority;

    /* renamed from: e */
    int loop;

    /* renamed from: f */
    float rate;

    /* renamed from: a */
    public void process() {
        this.sound.playDirect(this.volume, this.pitch, this.priority, this.loop, this.rate);
    }
}
