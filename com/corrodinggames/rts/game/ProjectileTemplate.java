package com.corrodinggames.rts.game;

import android.graphics.Color;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.CustomUnitSpawnList;
import com.corrodinggames.rts.game.units.custom.UnitSpawner;
import com.corrodinggames.rts.game.units.custom.bh;
import com.corrodinggames.rts.game.units.custom.bi;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/g.class */
public class ProjectileTemplate {
    public static final ProjectileTemplate a = new ProjectileTemplate();
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public float u;
    public float v;
    public short y;
    public boolean A;
    public Texture B;
    public Texture C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float Q;
    public float R;
    public float S;
    public boolean T;
    public Texture Y;
    public Texture Z;
    public boolean aa;
    public Texture ab;
    public boolean ac;
    public float ad;
    public CustomUnitSpawnList ah;
    public CustomUnitSpawnList ai;
    public bi aj;
    public bi ak;
    public bi al;
    public float am;
    public boolean aq;
    public boolean az;
    public AnimationSet aD;
    public boolean aI;
    public float aK;
    public float aL;
    public float aM;
    public boolean aN;
    public boolean aO;
    public float aP;
    public float aQ;
    public float aV;
    public CustomUnitSpawnList aX;
    public CustomUnitSpawnList aY;
    public UnitSpawner aZ;
    public int ba;
    public boolean bb;
    public boolean bc;
    public AnimationSet bd;
    public int i = 35;
    public float j = -1.0f;
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;
    public float o = 1.0f;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public boolean t = false;
    public float w = 5.0f;
    public short x = -1;
    public short z = -1;
    public boolean I = false;
    public boolean J = false;
    public float K = -1.0f;
    public boolean L = false;
    public boolean M = false;
    public boolean N = false;
    public float O = -1.0f;
    public float P = -1.0f;
    public boolean U = false;
    public boolean V = false;
    public boolean W = false;
    public boolean X = false;
    public boolean ae = false;
    public boolean af = false;
    public float ag = 3.0f;
    public float an = 5.0f;
    public int ao = -1;
    public float ap = 0.5f;
    public boolean ar = false;
    public float as = -1.0f;
    public float at = -1.0f;
    public float au = -1.0f;
    public float av = 0.1f;
    public boolean aw = false;
    public float ax = 120.0f;
    public float ay = 15.0f;
    public float aA = 5.0f;
    public float aB = 120.0f;
    public float aC = 15.0f;
    public int aE = Color.a(255, 255, 255, 255);
    public float aF = 1.0f;
    public float aG = 0.0f;
    public float aH = 1.0f;
    public boolean aJ = true;
    public float aR = 1.0f;
    public float aS = 1.0f;
    public float aT = 1.0f;
    public float aU = 1.0f;
    public float aW = -1.0f;
    public com.corrodinggames.rts.gameFramework.utility.m be = null;
    public com.corrodinggames.rts.gameFramework.utility.m bf = null;
    public com.corrodinggames.rts.gameFramework.utility.m bg = null;

    public CustomUnitSpawnList a(BaseUnit baseUnit) {
        com.corrodinggames.rts.gameFramework.utility.m mVar = this.bg;
        if (mVar != null && mVar.a > 0) {
            Iterator it = mVar.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar.a(baseUnit) && hVar.g != null) {
                    return hVar.g;
                }
            }
            return null;
        }
        return null;
    }

    public float a(BaseUnit baseUnit, float f, boolean z) {
        com.corrodinggames.rts.gameFramework.utility.m mVar;
        float f2;
        if (!z) {
            mVar = this.be;
        } else {
            mVar = this.bf;
        }
        if (mVar != null && mVar.a > 0) {
            Iterator it = mVar.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar.a(baseUnit)) {
                    if (!z) {
                        if (hVar.e != null) {
                            hVar.e.h(baseUnit);
                        }
                        f2 = hVar.c;
                    } else {
                        if (hVar.f != null) {
                            hVar.f.h(baseUnit);
                        }
                        f2 = hVar.d;
                    }
                    f *= f2;
                }
            }
        }
        return f;
    }

    public static void a(ProjectileTemplate projectileTemplate, GameOutputStream gameOutputStream) {
        if (projectileTemplate == a) {
            gameOutputStream.writeByte(0);
        } else if (projectileTemplate instanceof bh) {
            gameOutputStream.writeByte(1);
            bh.a((bh) projectileTemplate, gameOutputStream);
        } else {
            GameEngine.getGameContext("writeOutLink: Unhandled projectile type");
            gameOutputStream.writeByte(0);
        }
    }

    public static ProjectileTemplate a(GameInputStream gameInputStream) throws IOException {
        byte b = gameInputStream.readByte();
        if (b == 0) {
            return a;
        }
        if (b == 1) {
            ProjectileTemplate projectileTemplateB = bh.b(gameInputStream);
            if (projectileTemplateB == null) {
                return a;
            }
            return projectileTemplateB;
        }
        throw new IOException("Unknown projectile type:" + ((int) b));
    }
}
