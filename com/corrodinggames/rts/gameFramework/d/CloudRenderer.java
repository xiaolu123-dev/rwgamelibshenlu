package com.corrodinggames.rts.gameFramework.d;

import android.graphics.Paint;
import android.graphics.RectF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.m.ag;

/* renamed from: com.corrodinggames.rts.gameFramework.d.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/d/b.class */
public class CloudRenderer {

    /* renamed from: a */
    boolean isInitialized = false;

    /* renamed from: b */
    Texture noiseTexture = null;

    /* renamed from: c */
    Paint paint = new ag();

    /* renamed from: d */
    RectF drawRect = new RectF();

    /* renamed from: e */
    float scrollX = 0.0f;

    /* renamed from: f */
    float scrollY = 0.0f;

    /* renamed from: a */
    public boolean shouldRender() {
        return GameEngine.getInstance().settingsEngine.shouldRenderClouds;
    }

    /* renamed from: b */
    public void initialize() {
        this.noiseTexture = GameEngine.getInstance().graphicsEngine2.a(R.drawable.noise, false);
        this.isInitialized = true;
    }

    /* renamed from: a */
    public void update(float f) {
        if (!shouldRender()) {
            return;
        }
        if (!this.isInitialized) {
            initialize();
        }
        this.scrollX += 0.2f * f;
        this.scrollY += 0.07f * f;
        this.scrollX %= this.noiseTexture.m();
        this.scrollY %= this.noiseTexture.l();
    }

    /* renamed from: b */
    public void draw(float f) {
        if (!shouldRender()) {
            return;
        }
        if (!this.isInitialized) {
            initialize();
        }
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.graphicsEngine2.i();
        gameEngine.graphicsEngine2.a(3.0f, 3.0f);
        float fMax = (int) Utility.max((-gameEngine.mapHeight) / 3.0f, 0.0f);
        float fMax2 = (int) Utility.max((-gameEngine.worldWidth) / 3.0f, 0.0f);
        this.drawRect.a(fMax, fMax2, ((int) (gameEngine.screenHeight / 3.0f)) + 1, ((int) (gameEngine.uiScale / 3.0f)) + 1);
        this.paint.b(-16777216);
        this.paint.c(40);
        gameEngine.graphicsEngine2.a(this.noiseTexture, this.drawRect, this.paint, (gameEngine.mapHeight / 3.0f) + fMax + this.scrollX, (gameEngine.worldWidth / 3.0f) + fMax2 + this.scrollY, 0, 0);
        gameEngine.graphicsEngine2.j();
    }
}
