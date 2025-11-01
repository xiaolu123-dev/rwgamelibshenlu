package com.corrodinggames.rts.game.map;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.m.ag;

/* renamed from: com.corrodinggames.rts.game.b.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/b/d.class */
public class LayerBufferCell {

    /* renamed from: a */
    public GraphicsEngine cellGraphicsCopy;

    /* renamed from: b */
    int gridLinearIndex;

    /* renamed from: c */
    int redrawVersion;

    /* renamed from: d */
    public Texture cellLayerTexture;

    /* renamed from: e */
    public Texture fadeOutTexture;

    /* renamed from: f */
    public GraphicsEngine fadeOutGraphics;

    /* renamed from: g */
    public float fadeProgressRatio;

    /* renamed from: i */
    public int gridX;

    /* renamed from: j */
    public int gridY;

    /* renamed from: s */
    final /* synthetic */ LayerBufferManager manager;

    /* renamed from: h */
    public Paint fadeBlendPaint = new ag();

    /* renamed from: k */
    public boolean needsRedraw = true;

    /* renamed from: l */
    public boolean enableSmoothFade = true;

    /* renamed from: m */
    public int fadeFrameCount = 0;

    /* renamed from: n */
    public boolean preRendered = false;

    /* renamed from: o */
    public final Rect tileSrcRect = new Rect();

    /* renamed from: p */
    public final Rect screenDstRect = new Rect();

    /* renamed from: q */
    public final RectF screenDstRectF = new RectF();

    /* renamed from: r */
    public final Rect worldBoundsRect = new Rect();

    /* renamed from: a */
    public void initFadeBufferTexture() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.fadeOutTexture = gameEngine.graphicsEngine2.a(this.cellLayerTexture.p, this.cellLayerTexture.q, true);
        if (this.fadeOutTexture != null && !this.fadeOutTexture.A()) {
            this.fadeOutTexture.a("fadeOutBitmap");
        }
        if (this.fadeOutTexture == null || this.fadeOutTexture.A()) {
            throw new OutOfMemoryError("Failed to create fade out bitmap");
        }
        this.fadeOutTexture.b(true);
        this.fadeOutGraphics = gameEngine.graphicsEngine2.b(this.fadeOutTexture);
    }

    /* renamed from: b */
    public Rect getWorldBoundsRect() {
        this.worldBoundsRect.a(getWorldLeft(), getWorldTop(), getWorldLeft() + this.manager.cellWorldExtent, getWorldTop() + this.manager.cellWorldExtent);
        return this.worldBoundsRect;
    }

    public LayerBufferCell(LayerBufferManager layerBufferManager, int i, int i2) {
        this.manager = layerBufferManager;
        this.gridX = i;
        this.gridY = i2;
    }

    /* renamed from: c */
    public int getWorldLeft() {
        return this.manager.gridOriginWorldX + (this.gridX * this.manager.cellWorldStepSize);
    }

    /* renamed from: d */
    public int getWorldTop() {
        return this.manager.gridOriginWorldY + (this.gridY * this.manager.cellWorldStepSize);
    }
}
