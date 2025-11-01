package com.corrodinggames.rts.gameFramework;

import android.graphics.Paint;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/m.class */
class m {
    float a;
    Paint b;
    final /* synthetic */ GameEngine c;

    m(GameEngine gameEngine) {
        this.c = gameEngine;
    }

    void a() {
        float fConvertToScreenY = this.c.convertToScreenY(this.a);
        if (this.b.k() != fConvertToScreenY) {
            if (this.b instanceof com.corrodinggames.rts.gameFramework.m.ag) {
                ((com.corrodinggames.rts.gameFramework.m.ag) this.b).c(fConvertToScreenY);
            } else {
                this.b.b(fConvertToScreenY);
            }
        }
    }
}
