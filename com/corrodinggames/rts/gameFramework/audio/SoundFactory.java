package com.corrodinggames.rts.gameFramework.audio;

import android.content.Context;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import java.util.HashMap;

/* renamed from: com.corrodinggames.rts.gameFramework.a.h */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/a/h.class */
public abstract class SoundFactory {
    HashMap h = new HashMap();

    /* renamed from: a */
    public abstract Sound createSound(int i);

    /* renamed from: a */
    public abstract Sound loadSound(String str, AssetInputStream assetInputStream, boolean z);

    /* renamed from: a */
    public abstract void setContext(Context context);

    /* renamed from: a */
    public void startThread() {
    }
}
