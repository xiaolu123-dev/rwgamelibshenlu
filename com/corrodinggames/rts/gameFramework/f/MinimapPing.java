package com.corrodinggames.rts.gameFramework.f;

/* renamed from: com.corrodinggames.rts.gameFramework.f.q */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/q.class */
class MinimapPing {

    /* renamed from: a */
    public boolean isEnemy;

    /* renamed from: b */
    public int x;

    /* renamed from: c */
    public int y;

    /* renamed from: d */
    public float radius;
    public float e;

    /* renamed from: f */
    final /* synthetic */ Minimap minimap;

    MinimapPing(Minimap minimap, float f, int i, int i2, boolean z) {
        this.minimap = minimap;
        this.radius = f;
        this.x = i;
        this.y = i2;
        this.isEnemy = z;
    }
}
