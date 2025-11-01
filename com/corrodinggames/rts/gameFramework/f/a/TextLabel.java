package com.corrodinggames.rts.gameFramework.f.a;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.f.C0005d;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.ag;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.f.a.j */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/a/j.class */
public class TextLabel extends UIElement {
    String a;
    Paint b = new ag();
    UIStyle c = UIStyle.l;
    ArrayList d;

    public TextLabel() {
        this.b.a(Paint.Align.CENTER);
        this.b.b(-16777216);
        a(18.0f);
    }

    public void a(float f) {
        GameEngine.getInstance().getScaledValue(this.b, f);
        e();
    }

    public void a(int i) {
        this.b.b(i);
    }

    @Override // com.corrodinggames.rts.gameFramework.f.a.UIElement
    public String a() {
        return super.a() + " (text:" + this.a + ")";
    }

    @Override // com.corrodinggames.rts.gameFramework.f.a.UIElement
    public void a(float f, float f2) {
        super.a(f, f2);
        GraphicsEngine graphicsEngineD = d();
        RectF rectFA = a(new RectF(), f, f2);
        this.c.a(graphicsEngineD, rectFA);
        if (this.a == null) {
            return;
        }
        if (this.d == null) {
            graphicsEngineD.a(this.a, rectFA.d(), rectFA.d - this.l, this.b);
            return;
        }
        int i = 0;
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Paint paint = this.b;
            graphicsEngineD.a(str, rectFA.d(), rectFA.b + this.k + C0005d.getLineHeight(paint) + (i * r0), paint);
            i++;
        }
    }

    public void a(String str) {
        this.a = str;
        e();
    }

    public Rect c() {
        RectF rectFA = a(new RectF(), 0.0f, 0.0f);
        Rect rect = new Rect();
        rect.d = (int) rectFA.d;
        rect.b = (int) rectFA.b;
        rect.a = (int) rectFA.a;
        rect.c = (int) rectFA.c;
        rect.c = 10000;
        return rect;
    }

    @Override // com.corrodinggames.rts.gameFramework.f.a.UIElement
    public void b() {
        super.b();
        d();
        this.d = new ArrayList(C0005d.wrapText(this.a, c(), this.b, this.b, true));
        this.i = r0.b();
        this.j = r0.c();
        this.i += this.m + this.n;
        this.j += this.k + this.l;
    }
}
