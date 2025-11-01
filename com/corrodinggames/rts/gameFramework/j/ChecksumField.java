package com.corrodinggames.rts.gameFramework.j;

/* renamed from: com.corrodinggames.rts.gameFramework.j.al */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/al.class */
public class ChecksumField {
    public String a;
    public long b;
    boolean c;
    final /* synthetic */ GameStateChecksum d;

    public ChecksumField(GameStateChecksum gameStateChecksum, String str) {
        this(gameStateChecksum, str, true);
    }

    public ChecksumField(GameStateChecksum gameStateChecksum, String str, boolean z) {
        this.d = gameStateChecksum;
        this.a = str;
        this.c = z;
        gameStateChecksum.b.add(this);
    }
}
