package com.corrodinggames.rts.gameFramework;

/* renamed from: com.corrodinggames.rts.gameFramework.aq */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/aq.class */
public abstract class MusicFactory {

    /* renamed from: e */
    protected MusicManager musicManager;

    /* renamed from: a */
    public abstract Music createMusic(String str);

    /* renamed from: a */
    public abstract MusicTrack createMusicTrack();

    /* renamed from: a */
    public abstract void init(MusicManager musicManager);

    /* renamed from: b */
    public abstract void release();

    /* renamed from: a */
    public void createMusic(int i) {
    }

    /* renamed from: a */
    public void createMusicTrack(float f) {
    }

    /* renamed from: c */
    public boolean isMusicPlaying() {
        return false;
    }

    /* renamed from: d */
    public boolean isThreaded() {
        return true;
    }

    /* renamed from: e */
    public int isMusicSupported() {
        return 0;
    }
}
