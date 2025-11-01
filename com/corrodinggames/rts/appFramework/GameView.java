package com.corrodinggames.rts.appFramework;

import com.corrodinggames.rts.gameFramework.m.AudioRenderer;
import com.corrodinggames.rts.gameFramework.m.GraphicsInterface;

/* renamed from: com.corrodinggames.rts.appFramework.f */
/* loaded from: game-lib.jar:com/corrodinggames/rts/appFramework/f.class */
public interface GameView {
    /* renamed from: a */
    void pause();

    /* renamed from: a */
    void resume(boolean z);

    /* renamed from: b */
    boolean isPaused();

    /* renamed from: c */
    boolean isSurfaceViewReady();

    /* renamed from: d */
    AudioRenderer getAudioRenderer();

    /* renamed from: e */
    boolean isContinuousRendering();

    /* renamed from: f */
    boolean isRendering();

    /* renamed from: g */
    Object getHolder();

    /* renamed from: h */
    void onPause();

    /* renamed from: i */
    InGameActivity getSurfaceHolder();

    /* renamed from: j */
    void onResume();

    /* renamed from: k */
    MultiTouchPointerState getSettings();

    /* renamed from: a */
    void onDraw(float f, int i);

    /* renamed from: b */
    void onUpdate(float f, int i);

    /* renamed from: l */
    void onSizeChanged();

    /* renamed from: b */
    GraphicsInterface lockCanvas(boolean z);

    /* renamed from: a */
    void unlockCanvasAndPost(GraphicsInterface graphicsInterface, boolean z);

    /* renamed from: m */
    void stopRender();

    /* renamed from: n */
    boolean hasBeenStarted();
}
