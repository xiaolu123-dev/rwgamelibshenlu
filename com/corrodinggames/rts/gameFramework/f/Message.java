package com.corrodinggames.rts.gameFramework.f;

import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.gameFramework.f.n */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/n.class */
public class Message {

    /* renamed from: a */
    String author;

    /* renamed from: b */
    String text;

    /* renamed from: c */
    long timestamp;

    /* renamed from: d */
    String formattedTimestamp;

    /* renamed from: e */
    public int field_e = -1;

    /* renamed from: f */
    public int field_f = -1;

    /* renamed from: a */
    public int getTimeDifference() {
        return (int) (System.currentTimeMillis() - this.timestamp);
    }

    /* renamed from: b */
    public boolean shouldDisplay() {
        if (GameEngine.getInstance().createInstance() || this.timestamp + 14000 > System.currentTimeMillis()) {
            return true;
        }
        return false;
    }
}
