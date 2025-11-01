package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.gameFramework.f.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/l.class */
public class LeaderboardRow {

    /* renamed from: a */
    Paint labelPaint;

    /* renamed from: b */
    String label;

    /* renamed from: d */
    float labelWidth;

    /* renamed from: e */
    Paint valuePaint;

    /* renamed from: f */
    String value;

    /* renamed from: h */
    float valueWidth;

    /* renamed from: c */
    int teamId = -1;

    /* renamed from: g */
    int color = -1;

    public LeaderboardRow(String str, Paint paint, String str2, Paint paint2) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.labelPaint = paint;
        this.label = str;
        this.labelWidth = gameEngine.graphicsEngine2.b(str, paint);
        this.valuePaint = paint2;
        this.value = str2;
        this.valueWidth = gameEngine.graphicsEngine2.b(str2, paint2);
    }
}
