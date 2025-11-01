package com.corrodinggames.rts.gameFramework.audio;

import android.content.Context;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;

/* renamed from: com.corrodinggames.rts.gameFramework.a.f */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/a/f.class */
public class NullSound extends SoundFactory {
    @Override // com.corrodinggames.rts.gameFramework.audio.SoundFactory
    /* renamed from: a */
    public void setContext(Context context) {
    }

    @Override // com.corrodinggames.rts.gameFramework.audio.SoundFactory
    /* renamed from: a */
    public Sound createSound(int i) {
        return new g(Utility.countChars(R.raw.class, i), this);
    }

    @Override // com.corrodinggames.rts.gameFramework.audio.SoundFactory
    /* renamed from: a */
    public Sound loadSound(String str, AssetInputStream assetInputStream, boolean z) {
        return new g(str, this);
    }

    public static Sound b() {
        return new g("Null (from out of memory)", null);
    }

    public static Sound a(String str) {
        return new g("Null sound - " + str, null);
    }
}
