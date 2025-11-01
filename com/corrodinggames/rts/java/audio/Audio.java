package com.corrodinggames.rts.java.audio;

import com.corrodinggames.rts.java.audio.a.AudioFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/java/audio/Audio.class */
public interface Audio {
    AudioDevice newAudioDevice(int i, boolean z);

    AudioRecorder newAudioRecorder(int i, boolean z);

    Sound newSound(AudioFile audioFile);

    Music newMusic(AudioFile audioFile);
}
