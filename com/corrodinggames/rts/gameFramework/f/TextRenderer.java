package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.gameFramework.f.ai */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/ai.class */
public class TextRenderer extends af {
    String d;
    final /* synthetic */ ae e;

    @Override // com.corrodinggames.rts.gameFramework.f.af
    public int a(Paint paint) {
        GameEngine gameEngine = GameEngine.getInstance();
        int iB = gameEngine.graphicsEngine2.b(this.d, b(paint));
        if (GameEngine.isDesktopVersion()) {
        }
        return iB;
    }

    public Paint b(Paint paint) {
        return paint;
    }

    TextRenderer(ae aeVar, String str) {
        this.e = aeVar;
        this.d = str;
    }

    public TextRenderer b(String str) {
        return new TextRenderer(this.e, str);
    }
}
