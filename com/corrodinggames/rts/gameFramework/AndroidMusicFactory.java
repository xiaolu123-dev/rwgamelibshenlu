package com.corrodinggames.rts.gameFramework;

import android.media.MediaPlayer;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.gameFramework.an */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/an.class */
public class AndroidMusicFactory extends MusicFactory {

    /* renamed from: a */
    ArrayList mediaPlayers = new ArrayList();

    /* renamed from: b */
    ArrayList availablePlayers = new ArrayList();

    /* renamed from: c */
    ArrayList playingPlayers = new ArrayList();

    /* renamed from: d */
    boolean loaded = false;

    @Override // com.corrodinggames.rts.gameFramework.MusicFactory
    /* renamed from: a */
    public Music createMusic(String str) {
        return new AndroidMusic(str, this);
    }

    @Override // com.corrodinggames.rts.gameFramework.MusicFactory
    /* renamed from: a */
    public MusicTrack createMusicTrack() {
        return new AndroidMusicTrack(this);
    }

    @Override // com.corrodinggames.rts.gameFramework.MusicFactory
    /* renamed from: a */
    public void init(MusicManager musicManager) {
        this.musicManager = musicManager;
        if (this.loaded) {
            GameEngine.logInfo("AndroidMusicFactory already loaded");
        }
        GameEngine.logInfo("AndroidMusicFactory - load");
        this.loaded = true;
        this.mediaPlayers.add(new MediaPlayer());
        this.mediaPlayers.add(new MediaPlayer());
        this.availablePlayers.addAll(this.mediaPlayers);
    }

    @Override // com.corrodinggames.rts.gameFramework.MusicFactory
    /* renamed from: b */
    public void release() {
    }
}
