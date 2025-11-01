package com.corrodinggames.rts.java;

import com.corrodinggames.rts.gameFramework.Music;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.java.audio.a.AudioFile;

/* renamed from: com.corrodinggames.rts.java.m */
/* loaded from: game-lib.jar:com/corrodinggames/rts/java/m.class */
public class OpenALMusic extends Music {
    OpenALMusicFactory a;
    com.corrodinggames.rts.java.audio.Music c;

    public OpenALMusic(String str, OpenALMusicFactory openALMusicFactory) {
        super(str, openALMusicFactory);
        this.a = openALMusicFactory;
        synchronized (openALMusicFactory.f()) {
            this.a = openALMusicFactory;
            String strConvertAbstractPath = FileHelper.convertAbstractPath(str);
            if (strConvertAbstractPath.contains(".rwmod")) {
                this.c = openALMusicFactory.b.newMusic(new AudioFile(FileHelper.openFileByPath(str), strConvertAbstractPath));
            } else {
                this.c = openALMusicFactory.b.newMusic(new AudioFile(strConvertAbstractPath));
            }
        }
    }
}
