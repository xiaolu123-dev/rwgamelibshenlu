package com.corrodinggames.rts.gameFramework.m;

import android.graphics.Bitmap;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.f.C0005d;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/m/aa.class */
public final class aa {
    static float b;
    static float c;
    static float d;
    static ab[] f;
    static Paint g;
    static int a = -1;
    public static final Rect e = new Rect();
    static final Rect h = new Rect();
    static final Rect i = new Rect();
    static final RectF j = new RectF();

    public static final Bitmap a(Texture texture) {
        return texture.b();
    }

    public static void a(String str, float f2, float f3, Paint paint) {
        GameEngine gameEngine = GameEngine.getInstance();
        String[] strArrSplitByChar = Utility.splitByChar(str, '\n');
        float charWidth = C0005d.getCharWidth(paint);
        float length = (strArrSplitByChar.length - 1) * charWidth;
        int i2 = 0;
        for (String str2 : strArrSplitByChar) {
            gameEngine.graphicsEngine2.a(str2, f2, (f3 - (length / 2.0f)) + (i2 * charWidth) + (charWidth / 2.0f), paint);
            i2++;
        }
    }

    public static void a(GraphicsEngine graphicsEngine, float f2, float f3, float f4, Paint paint) {
        if (GameEngine.isDesktopVersion()) {
            a(graphicsEngine, f2, f3, f4, 40, paint, GameEngine.getInstance().cameraSmoothing);
        } else {
            graphicsEngine.a(f2, f3, f4, paint);
        }
    }

    public static ab a(float f2, float f3, boolean z, GraphicsEngine graphicsEngine) {
        int i2;
        int i3;
        int i4 = (int) f3;
        int i5 = 0;
        if (((int) f2) > 20) {
            i5 = 1;
            i2 = 60;
        } else {
            i2 = 30;
        }
        int i6 = 0;
        if (i4 >= 2) {
            i6 = 1;
            i3 = 2;
        } else {
            i3 = 1;
        }
        int i7 = i5 + (i6 * 2) + (z ? 0 : 2 + (2 * 2));
        if (f == null) {
            f = new ab[((2 + (2 * 2)) * 2) + 1];
        }
        if (f[i7] != null) {
            if (f[i7].b != i2) {
                GameEngine.logInfo("Mismatch on index: " + i7 + " size:" + i2);
            }
            return f[i7];
        }
        ab abVar = new ab();
        abVar.d = a(i2, i3, z, graphicsEngine);
        abVar.b = i2;
        abVar.a = i3;
        abVar.c = z;
        f[i7] = abVar;
        return abVar;
    }

    public static Texture a(int i2, int i3, boolean z, GraphicsEngine graphicsEngine) {
        Paint paint = new Paint();
        paint.b(-1);
        paint.a(z ? Paint.Style.FILL : Paint.Style.STROKE);
        paint.a(i3);
        Texture textureB = graphicsEngine.b((i2 * 2) + 4, (i2 * 2) + 4, true);
        GraphicsEngine graphicsEngineB = graphicsEngine.b(textureB);
        graphicsEngineB.b(i2 + 2, i2 + 2, i2, paint);
        graphicsEngineB.p();
        textureB.p();
        graphicsEngineB.q();
        return textureB;
    }

    public static void a(GraphicsEngine graphicsEngine, float f2, float f3, float f4, Paint paint, float f5) {
        if (g == null) {
            g = new Paint();
            g.a(true);
            g.b(true);
        }
        int iE = paint.e();
        if (GameEngine.isDesktopVersion()) {
            g.a(new LightingColorFilter(iE, 0));
        }
        g.b(iE);
        float f6 = f4 / r0.b;
        float f7 = (-f4) - (f6 * 2.0f);
        graphicsEngine.a(a(f4 * f5, paint.g(), paint.d() == Paint.Style.FILL, graphicsEngine).d, f2 + f7, f3 + f7, g, 0.0f, f6);
    }

    public static void a(GraphicsEngine graphicsEngine, float f2, float f3, float f4, int i2, Paint paint, Rect rect) {
        if (a != i2) {
            a = i2;
            b = 6.283185f / i2;
            c = Utility.fastCos(b);
            d = Utility.fastSin(b);
        }
        float f5 = c;
        float f6 = d;
        int i3 = ((int) (b * f4 * 0.5f)) + 50;
        e.a = rect.a - i3;
        e.b = rect.b - i3;
        e.c = rect.c + i3;
        e.d = rect.d + i3;
        float f7 = f4;
        float f8 = 0.0f;
        int i4 = i2 + 1;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        boolean z = true;
        for (int i5 = 0; i5 < i4; i5++) {
            float f13 = f7 + f2;
            float f14 = f8 + f3;
            if (z) {
                z = false;
                f9 = f13;
                f10 = f14;
            } else if (e.b((int) f13, (int) f14) || e.b((int) f11, (int) f12)) {
                graphicsEngine.a(f13, f14, f11, f12, paint);
            }
            f11 = f13;
            f12 = f14;
            float f15 = f7;
            f7 = (f5 * f7) - (f6 * f8);
            f8 = (f6 * f15) + (f5 * f8);
        }
        if (e.b((int) f9, (int) f10) || e.b((int) f11, (int) f12)) {
            graphicsEngine.a(f9, f10, f11, f12, paint);
        }
    }

    public static final int a(int i2) {
        return i2 >>> 24;
    }

    public static final int b(int i2) {
        return (i2 >> 16) & 255;
    }

    public static final int c(int i2) {
        return (i2 >> 8) & 255;
    }

    public static final int d(int i2) {
        return i2 & 255;
    }

    public static void a(GraphicsEngine graphicsEngine, Texture texture, Rect rect, Paint paint, int i2, int i3, int i4, int i5) {
        int iM = texture.m();
        int iL = texture.l();
        if (i2 != 0) {
            i2 %= texture.m();
            if (i2 < 0) {
                i2 += texture.m();
            }
        }
        if (i3 != 0) {
            i3 %= texture.l();
            if (i3 < 0) {
                i3 += texture.l();
            }
        }
        int i6 = rect.a - i2;
        int i7 = rect.b - i3;
        int i8 = iM - i4;
        int i9 = iL - i5;
        if (i8 <= 0 || i9 <= 0) {
            return;
        }
        int i10 = 0;
        while (i6 < rect.c) {
            while (i7 < rect.d) {
                i10++;
                if (i10 > 2000) {
                    GameEngine.logInfo("tileImage hit limit");
                    return;
                }
                int i11 = rect.c - i6;
                if (i11 > iM) {
                    i11 = iM;
                }
                int i12 = rect.d - i7;
                if (i12 > iL) {
                    i12 = iL;
                }
                if (i12 > 0 && i11 > 0) {
                    h.a(0, 0, i11, i12);
                    i.a(i6, i7, i6 + i11, i7 + i12);
                    int i13 = i.a - rect.a;
                    if (i13 < 0) {
                        h.a -= i13;
                        i.a -= i13;
                    }
                    int i14 = i.b - rect.b;
                    if (i14 < 0) {
                        h.b -= i14;
                        i.b -= i14;
                    }
                    graphicsEngine.a(texture, h, i, paint);
                    i7 += i9;
                }
            }
            i6 += i8;
            i7 = rect.b - i3;
        }
    }

    public static void a(GraphicsEngine graphicsEngine, Texture texture, RectF rectF, Paint paint, float f2, float f3, int i2, int i3) {
        int iM = texture.m();
        int iL = texture.l();
        if (f2 != 0.0f) {
            f2 %= iM;
            if (f2 < 0.0f) {
                f2 += iM;
            }
        }
        if (f3 != 0.0f) {
            f3 %= iL;
            if (f3 < 0.0f) {
                f3 += iL;
            }
        }
        float f4 = rectF.a - f2;
        float f5 = rectF.b - f3;
        int i4 = 0;
        int i5 = iM - i2;
        int i6 = iL - i3;
        if (i5 <= 0 || i6 <= 0) {
            return;
        }
        while (f4 < rectF.c) {
            while (f5 < rectF.d) {
                i4++;
                if (i4 > 2000) {
                    GameEngine.logInfo("tileImage hit limit");
                    return;
                }
                float f6 = rectF.c - f4;
                if (f6 > iM) {
                    f6 = iM;
                }
                float f7 = rectF.d - f5;
                if (f7 > iL) {
                    f7 = iL;
                }
                if (f7 > 0.0f && f6 > 0.0f) {
                    h.a(0, 0, (int) f6, (int) f7);
                    j.a(f4, f5, f4 + f6, f5 + f7);
                    float f8 = j.a - rectF.a;
                    if (f8 < 0.0f) {
                        h.a = (int) (r0.a - f8);
                        j.a -= f8;
                    }
                    float f9 = j.b - rectF.b;
                    if (f9 < 0.0f) {
                        h.b = (int) (r0.b - f9);
                        j.b -= f9;
                    }
                    graphicsEngine.a(texture, h, j, paint);
                    f5 += i6;
                }
            }
            f4 += i5;
            f5 = rectF.b - f3;
        }
    }

    public static void a(GraphicsEngine graphicsEngine, Texture texture, Rect rect, Rect rect2, Paint paint, int i2, int i3, int i4, int i5, float f2) {
        int iB = rect.b();
        int iC = rect.c();
        if (i2 != 0) {
            i2 %= iB;
            if (i2 < 0) {
                i2 += iB;
            }
        }
        if (i3 != 0) {
            i3 %= iC;
            if (i3 < 0) {
                i3 += iC;
            }
        }
        int i6 = rect2.a - i2;
        int i7 = rect2.b - i3;
        int i8 = rect2.c - i6;
        int i9 = rect2.d - i7;
        int i10 = (int) ((i8 / iB) + 0.5f);
        int i11 = (int) ((i9 / iC) + 0.5f);
        if (i10 < 1) {
            i10 = 1;
        }
        if (i11 < 1) {
            i11 = 1;
        }
        float f3 = i8 / (i10 * iB);
        float f4 = i9 / (i11 * iC);
        float fFromHexString = Utility.fromHexString(1.0f, f3, f2);
        float fFromHexString2 = Utility.fromHexString(1.0f, f4, f2);
        int i12 = (int) (iB * fFromHexString);
        int i13 = (int) (iC * fFromHexString2);
        float f5 = 1.0f / fFromHexString;
        float f6 = 1.0f / fFromHexString2;
        int i14 = i12 - i4;
        int i15 = i13 - i5;
        if (i14 <= 0 || i15 <= 0) {
            return;
        }
        int i16 = 0;
        while (i6 < rect2.c) {
            while (i7 < rect2.d) {
                i16++;
                if (i16 > 2000) {
                    GameEngine.logInfo("tileImage hit limit");
                    return;
                }
                int i17 = rect2.c - i6;
                if (i17 > i12) {
                    i17 = i12;
                }
                int i18 = rect2.d - i7;
                if (i18 > i13) {
                    i18 = i13;
                }
                if (i18 > 0 && i17 > 0) {
                    h.a(0, 0, (int) (i17 * f5), (int) (i18 * f6));
                    h.a(rect.a, rect.b);
                    i.a(i6, i7, i6 + i17, i7 + i18);
                    int i19 = i.a - rect2.a;
                    if (i19 < 0) {
                        h.a -= i19;
                        i.a -= i19;
                    }
                    int i20 = i.b - rect2.b;
                    if (i20 < 0) {
                        h.b -= i20;
                        i.b -= i20;
                    }
                    graphicsEngine.a(texture, h, i, paint);
                    i7 += i15;
                }
            }
            i6 += i14;
            i7 = rect2.b - i3;
        }
    }

    public static void a(Paint paint) {
        if (GameEngine.isDesktopVersion()) {
            int iE = paint.e();
            paint.a(new LightingColorFilter(Utility.longToIntArray(255, (iE >> 16) & 255, (iE >> 8) & 255, iE & 255), 0));
        }
    }
}
