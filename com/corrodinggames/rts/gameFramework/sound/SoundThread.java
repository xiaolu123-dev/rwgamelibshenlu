package com.corrodinggames.rts.gameFramework.sound;

import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.gameFramework.a.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/a/d.class */
public class SoundThread extends Thread {

    /* renamed from: a */
    final /* synthetic */ AndroidSoundFactory soundFactory;

    public SoundThread(AndroidSoundFactory androidSoundFactory) {
        this.soundFactory = androidSoundFactory;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        GameEngine.clearTempDirectory();
        while (true) {
            try {
                SoundRequest soundRequest = (SoundRequest) this.soundFactory.soundRequestQueue.take();
                soundRequest.process();
                this.soundFactory.soundPlaybackList.release(soundRequest);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
