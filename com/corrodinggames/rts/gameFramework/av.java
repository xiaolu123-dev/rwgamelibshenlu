package com.corrodinggames.rts.gameFramework;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/av.class */
public class av extends MusicFactory {
    boolean a = false;

    @Override // com.corrodinggames.rts.gameFramework.MusicFactory
    /* renamed from: a */
    public Music createMusic(String str) {
        return new aw(str, this);
    }

    @Override // com.corrodinggames.rts.gameFramework.MusicFactory
    /* renamed from: a */
    public MusicTrack createMusicTrack() {
        return new ax(this);
    }

    @Override // com.corrodinggames.rts.gameFramework.MusicFactory
    /* renamed from: a */
    public void init(MusicManager musicManager) {
        GameEngine.logInfo("Null musicFactory - load");
        this.musicManager = musicManager;
    }

    @Override // com.corrodinggames.rts.gameFramework.MusicFactory
    /* renamed from: b */
    public void release() {
    }
}
