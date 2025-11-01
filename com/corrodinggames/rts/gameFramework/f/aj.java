package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;
import android.graphics.Rect;
import com.corrodinggames.rts.gameFramework.GameEngine;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/aj.class */
public class aj {
    com.corrodinggames.rts.gameFramework.utility.m a;
    Rect b;
    Paint c;
    Paint d;

    public void a(float f, float f2) {
        GameEngine gameEngine = GameEngine.getInstance();
        int i = 0;
        int lineHeight = C0005d.getLineHeight(this.c);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ak akVar = (ak) it.next();
            int iA = 0;
            af afVar = null;
            Iterator it2 = akVar.a.iterator();
            while (it2.hasNext()) {
                af afVar2 = (af) it2.next();
                if (afVar != null) {
                    iA += afVar.a(this.c);
                }
                int iD = ((int) ((f + iA) + this.b.d())) - (akVar.b / 2);
                int i2 = (int) (f2 + this.b.b + (lineHeight / 2) + (i * lineHeight));
                if (!(afVar2 instanceof TextRenderer)) {
                    if (afVar2 instanceof ah) {
                        ah ahVar = (ah) afVar2;
                        gameEngine.graphicsEngine2.a(ahVar.a, iD, i2 - (r0.q * ahVar.b), ae.c, 0.0f, ahVar.b);
                    }
                    afVar = afVar2;
                } else {
                    TextRenderer textRenderer = (TextRenderer) afVar2;
                    gameEngine.graphicsEngine2.a(textRenderer.d, iD, i2, textRenderer.b(this.c));
                    afVar = afVar2;
                }
            }
            i++;
        }
    }
}
