package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;
import android.graphics.Rect;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/ae.class */
public class ae {
    static Paint h;
    static com.corrodinggames.rts.gameFramework.m.ag a = new com.corrodinggames.rts.gameFramework.m.ag();
    static com.corrodinggames.rts.gameFramework.m.ag b = new com.corrodinggames.rts.gameFramework.m.ag();
    static com.corrodinggames.rts.gameFramework.m.ag c = new com.corrodinggames.rts.gameFramework.m.ag();
    static Paint f = new Paint();
    public Paint d = a;
    public Paint e = a;
    public Paint g = this.d;
    com.corrodinggames.rts.gameFramework.utility.m i = new com.corrodinggames.rts.gameFramework.utility.m();

    static {
        c.a(true);
        h = new Paint();
        h.b(-65536);
        h.a(Paint.Style.STROKE);
    }

    public void a(Paint paint) {
        if (paint == null) {
            this.g = this.d;
        } else {
            this.g = paint;
        }
    }

    public void a(boolean z) {
        if (z) {
            this.g = this.e;
        } else {
            this.g = this.d;
        }
    }

    public String a() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            af afVar = (af) it.next();
            if (afVar instanceof TextRenderer) {
                sb.append(((TextRenderer) afVar).d);
            }
        }
        return sb.toString();
    }

    public void a(String str) {
        if (this.i.size() > 0) {
            int size = this.i.size() - 1;
            af afVar = (af) this.i.get(size);
            if (afVar instanceof TextRenderer) {
                TextRenderer textRenderer = (TextRenderer) afVar;
                String strBooleanToString = Utility.booleanToString(textRenderer.d, str);
                if (!textRenderer.d.equals(strBooleanToString)) {
                    this.i.set(size, textRenderer.b(strBooleanToString));
                }
            }
        }
    }

    public void b() {
        this.i.clear();
    }

    public void a(af afVar) {
        this.i.add(afVar);
    }

    public void b(String str) {
        if (this.g != null && this.g != this.d) {
            a(str, this.g);
        } else {
            a(new TextRenderer(this, str));
        }
    }

    public void a(String str, Paint paint) {
        a(new ag(this, str, paint));
    }

    public void a(String str, int i) {
        if (this.g != null && this.g != this.d) {
            a(new ag(this, str, this.g, i));
        } else {
            a(new ag(this, str, null, i));
        }
    }

    public void a(String str, int i, boolean z) {
        Paint paint = this.d;
        if (z) {
            paint = this.e;
        }
        a(new ag(this, str, paint, i));
    }

    public void a(Texture texture, int i, int i2) {
        ah ahVar = new ah(this);
        ahVar.a = texture;
        float scale = C0005d.getScale(texture, i, i2);
        ahVar.c = (int) (texture.p * scale);
        ahVar.d = (int) (texture.q * scale);
        ahVar.b = scale;
        this.i.add(ahVar);
    }

    public int c() {
        return GameEngine.getInstance().graphicsEngine2.a("A", this.g);
    }

    public aj a(int i, boolean z) {
        int iLastIndexOf;
        GameEngine.getInstance();
        Rect rect = new Rect((-i) / 2, 0, i / 2, 10);
        com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
        ak akVar = new ak();
        Paint paint = this.d;
        int i2 = i - 5;
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            af afVar = (af) it.next();
            if (akVar.b >= i2 - 5) {
                if (akVar.a.size() > 0) {
                    mVar.add(akVar);
                }
                akVar = new ak();
            }
            if (!(afVar instanceof TextRenderer)) {
                akVar.a(afVar);
                akVar.b += afVar.a(this.d);
            } else {
                TextRenderer textRenderer = (TextRenderer) afVar;
                String str = textRenderer.d;
                int i3 = 0;
                while (i3 < str.length()) {
                    if (str.charAt(i3) == '\n') {
                        i3++;
                        mVar.add(akVar);
                        akVar = new ak();
                    } else {
                        int iA = paint.a((CharSequence) str, i3, str.length(), true, i2 - akVar.b, (float[]) null);
                        if (iA == 0) {
                            break;
                        }
                        boolean z2 = true;
                        int iIndexOf = str.indexOf("\n", i3 + 1);
                        if (iIndexOf != -1 && iIndexOf < i3 + iA) {
                            iA = iIndexOf - i3;
                        } else {
                            if (i3 + iA < str.length() && (iLastIndexOf = str.substring(i3, i3 + iA).lastIndexOf(" ")) != -1 && iLastIndexOf != 0) {
                                iA = iLastIndexOf;
                            }
                            if (i3 + iA == str.length()) {
                                z2 = false;
                            }
                        }
                        String strSubstring = str.substring(i3, i3 + iA);
                        if (Utility.getRandomBoolean(strSubstring, "\\n")) {
                            strSubstring = strSubstring.replaceAll("(\\n)", VariableScope.nullOrMissingString);
                        }
                        TextRenderer textRendererB = textRenderer.b(strSubstring);
                        akVar.a(textRendererB);
                        akVar.b += textRendererB.a(this.d);
                        i3 += iA;
                        if (i3 < str.length() && str.charAt(i3) == '\n') {
                            i3++;
                        }
                        if (z2 || akVar.b >= i2 - 5) {
                            if (akVar.a.size() > 0) {
                                mVar.add(akVar);
                            }
                            akVar = new ak();
                        }
                    }
                }
            }
        }
        if (akVar.a.size() > 0) {
            mVar.add(akVar);
        }
        if (mVar.size() > 0 && ((ak) mVar.get(mVar.size() - 1)).a.size() == 0) {
            mVar.remove(mVar.size() - 1);
        }
        rect.d = rect.b + (mVar.size() * C0005d.getLineHeight(paint));
        if (z) {
            float fD = rect.d();
            float f2 = 0.0f;
            Iterator it2 = mVar.iterator();
            while (it2.hasNext()) {
                ak akVar2 = (ak) it2.next();
                if (akVar2.b > f2) {
                    f2 = akVar2.b;
                }
            }
            float f3 = f2;
            if (f3 < rect.b()) {
                rect.a = (int) (fD - (f3 / 2.0f));
                rect.c = (int) (fD + (f3 / 2.0f));
            }
        }
        aj ajVar = new aj();
        ajVar.a = mVar;
        ajVar.b = rect;
        ajVar.c = this.d;
        ajVar.d = this.e;
        return ajVar;
    }
}
