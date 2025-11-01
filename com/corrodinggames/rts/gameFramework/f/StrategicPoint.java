package com.corrodinggames.rts.gameFramework.f;

/* renamed from: com.corrodinggames.rts.gameFramework.f.t */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/t.class */
class StrategicPoint {

    /* renamed from: a */
    public int gridX;

    /* renamed from: b */
    public int gridY;

    /* renamed from: c */
    public int screenX;

    /* renamed from: d */
    public int screenY;

    /* renamed from: e */
    public boolean isVisible;

    /* renamed from: f */
    final /* synthetic */ Minimap minimap;

    public StrategicPoint(Minimap minimap, int i, int i2) {
        this.minimap = minimap;
        this.gridX = i;
        this.gridY = i2;
    }
}
