package com.corrodinggames.rts.gameFramework.m;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.corrodinggames.rts.gameFramework.GameEngine;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/m/f.class */
public class f {
    public Texture a;
    public GraphicsEngine b;
    public Paint c;
    boolean e;
    int f;
    int d = 0;
    boolean g = false;
    int h = 0;
    int i = 0;
    int j = 0;
    int k = 1;
    HashMap l = new HashMap();
    ArrayList m = new ArrayList();

    public f(int i, int i2) {
        a(i, i2);
    }

    public void a(int i, int i2) {
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.logInfo("Creating BitmapOrTextureAlias: " + i + "x" + i2);
        this.a = gameEngine.graphicsEngine2.a(i, i2, true);
        this.b = gameEngine.graphicsEngine2.b(this.a);
        this.c = new ag();
        this.c.a(new TeamColorFilter(BlendMode.copy));
    }

    public void a(Texture texture, int i, int i2) {
        this.b.b(texture, i, i2, this.c);
        this.b.p();
    }

    public void a() {
        this.b.a(0, PorterDuff.Mode.CLEAR);
    }

    public void b() {
        this.d = 0;
        this.e = false;
        this.f = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.l.clear();
        a();
    }

    public void c() {
        this.f++;
        if (this.e && this.f > 600) {
            this.g = true;
            this.m.clear();
        }
    }

    public void d() {
        if (this.g) {
            this.g = false;
            b();
            Iterator it = this.m.iterator();
            while (it.hasNext()) {
                a((Texture) it.next());
            }
            this.m.clear();
        }
    }

    public g a(Texture texture) {
        g gVar = (g) this.l.get(texture);
        if (gVar != null) {
            if (this.g) {
                this.m.add(texture);
            }
            if (gVar.f != texture.e) {
                GameEngine.logInfo("BitmapOrTextureAlias: Image was updated: " + texture.a());
                this.l.remove(texture);
            } else {
                return gVar;
            }
        }
        g gVarB = b(texture);
        if (gVarB != null) {
            return gVarB;
        }
        return null;
    }

    public g b(Texture texture) {
        int iM = texture.m();
        int iL = texture.l();
        int iM2 = this.a.m();
        int iL2 = this.a.l();
        if (this.h + iM > iM2) {
            this.h = 0;
            this.i += this.j + this.k;
            this.j = 0;
        }
        if (this.i + iL > iL2) {
            if (!this.e) {
                this.e = true;
                return null;
            }
            return null;
        }
        g gVar = new g();
        gVar.a = this.a;
        int i = this.h;
        int i2 = this.i;
        this.h += iM + this.k;
        if (this.j < iL) {
            this.j = iL;
        }
        a(texture, i, i2);
        gVar.b = i;
        gVar.c = i2;
        gVar.d = iM;
        gVar.e = iL;
        gVar.f = texture.e;
        this.d++;
        this.l.put(texture, gVar);
        return gVar;
    }
}
