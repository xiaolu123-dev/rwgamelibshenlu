package com.corrodinggames.rts.game.units.custom.b;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.ba;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.y;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/b/h.class */
public class h extends a {
    public static final a a = new h();
    static final Rect b = new Rect();
    static final RectF c = new RectF();
    static final Paint d = new Paint();

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void b(CustomUnit customUnit, float f) {
        Effect effectCreateMuzzleFlash;
        CustomUnitConfig customUnitConfig = customUnit.unitConfig;
        i[] iVarArr = customUnit.legInstances;
        if (iVarArr == null) {
            return;
        }
        if (f != 0.0f && customUnit.frameAnimationDelay > 0.3d) {
            return;
        }
        n nVarDn = customUnit.dn();
        if (nVarDn != null && nVarDn.t) {
            return;
        }
        if (customUnit.unitTransportTarget != null && nVarDn == null) {
            for (i iVar : iVarArr) {
                iVar.m = true;
            }
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        float f2 = customUnit.rotationSpeed;
        if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogic) {
            f2 = customUnit.movementLevels[customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].targetX;
        }
        float f3 = customUnit.posX - customUnit.dP;
        float f4 = customUnit.posY - customUnit.dQ;
        float f5 = customUnit.posZ - customUnit.dR;
        float f6 = f2 - customUnit.dS;
        boolean z = (f3 == 0.0f && f4 == 0.0f && f6 == 0.0f) ? false : true;
        customUnit.dP = customUnit.posX;
        customUnit.dQ = customUnit.posY;
        customUnit.dR = customUnit.posZ;
        customUnit.dS = f2;
        PointF pointFN = customUnit.n(15.0f);
        float fFastCos = pointFN.a;
        float fFastSin = pointFN.b;
        if (fFastCos != 0.0f || fFastSin != 0.0f) {
            float fDistanceSq = Utility.distanceSq(0.0f, 0.0f, fFastCos, fFastSin);
            float angleBetweenPoints = Utility.getAngleBetweenPoints(0.0f, 0.0f, fFastCos, fFastSin);
            float f7 = fDistanceSq * 240.0f;
            if (f7 > 15.0f) {
                f7 = 15.0f;
            }
            fFastCos = Utility.fastCos(angleBetweenPoints) * f7;
            fFastSin = Utility.fastSin(angleBetweenPoints) * f7;
        }
        int i = 0;
        float f8 = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < iVarArr.length; i3++) {
            i iVar2 = iVarArr[i3];
            ba baVar = customUnitConfig.energyDisplayName[i3];
            boolean z2 = false;
            boolean z3 = false;
            if (iVar2.m) {
                z2 = true;
                iVar2.m = false;
                iVar2.o = true;
                if (iVar2.n) {
                    z3 = true;
                }
                iVar2.n = false;
            }
            if (!baVar.h) {
                iVar2.d -= f5;
            }
            if (!baVar.l) {
                if (z) {
                    iVar2.b -= f3;
                    iVar2.c -= f4;
                    iVar2.o = true;
                }
            } else if (z && f6 != 0.0f) {
                Utility.c.a(iVar2.b, iVar2.c);
                Utility.rotatePoint(0.0f, 0.0f, f6, Utility.c);
                iVar2.b = Utility.c.a;
                iVar2.c = Utility.c.b;
                iVar2.i += f6;
                iVar2.o = true;
            }
            if (!baVar.p) {
                if (baVar.T != 0.0f) {
                    iVar2.r += baVar.T * f;
                    iVar2.r %= 360.0f;
                }
                if (iVar2.o) {
                    float fFastCos2 = Utility.fastCos(f2);
                    float fFastSin2 = Utility.fastSin(f2);
                    float f9 = baVar.d + iVar2.p;
                    float f10 = baVar.e + iVar2.q;
                    iVar2.f = (fFastCos2 * f10) - (fFastSin2 * f9);
                    iVar2.g = (fFastSin2 * f10) + (fFastCos2 * f9);
                    if (z2) {
                        iVar2.b = iVar2.f;
                        iVar2.c = iVar2.g;
                        iVar2.i = f2 + baVar.i;
                        iVar2.o = true;
                        if (z3) {
                            iVar2.b *= 0.6f;
                            iVar2.c *= 0.6f;
                            iVar2.d = -3.0f;
                        }
                    }
                    if (!baVar.l) {
                        iVar2.f += fFastCos * baVar.m;
                        iVar2.g += fFastSin * baVar.m;
                    }
                    iVar2.h = Utility.distanceSq(iVar2.b, iVar2.c, iVar2.f, iVar2.g);
                    if (iVar2.h > f8) {
                        i2 = i3;
                        f8 = iVar2.h;
                    }
                    if (iVar2.k && !baVar.l) {
                        i++;
                    }
                }
            }
        }
        for (int i4 = 0; i4 < iVarArr.length; i4++) {
            i iVar3 = iVarArr[i4];
            ba baVar2 = customUnitConfig.energyDisplayName[i4];
            if (!baVar2.p) {
                float f11 = baVar2.g;
                if (!baVar2.h) {
                    f11 -= customUnit.posZ;
                }
                float f12 = f11 + baVar2.f;
                if (iVar3.h > 90000.0f) {
                    iVar3.b = baVar2.d;
                    iVar3.c = baVar2.e;
                } else if (iVar3.h > baVar2.O * baVar2.O) {
                    float angleBetweenPoints2 = Utility.getAngleBetweenPoints(iVar3.f, iVar3.g, iVar3.b, iVar3.c);
                    iVar3.b = iVar3.f + (Utility.fastCos(angleBetweenPoints2) * baVar2.O);
                    iVar3.c = iVar3.g + (Utility.fastSin(angleBetweenPoints2) * baVar2.O);
                    iVar3.k = true;
                }
                if (!iVar3.k && iVar3.d <= f11 + 0.1f && i < baVar2.L && (i4 == i2 || !baVar2.M)) {
                    boolean z4 = false;
                    if (baVar2.n) {
                        for (int i5 = 0; i5 < baVar2.S.length; i5++) {
                            if (iVarArr[baVar2.S[i5]].k) {
                                z4 = true;
                            }
                        }
                    }
                    float f13 = baVar2.K;
                    if (z4) {
                        f13 = baVar2.N;
                    }
                    if (iVar3.h > f13 * f13) {
                        iVar3.k = true;
                        i++;
                    }
                }
                if (baVar2.l) {
                    iVar3.k = true;
                }
                if (!iVar3.k) {
                    iVar3.e = 0.0f;
                    if (iVar3.d > f11) {
                        iVar3.d -= f * baVar2.v;
                        if (iVar3.d <= f11) {
                            iVar3.d = f11;
                            float f14 = customUnit.posX + iVar3.b;
                            float f15 = customUnit.posY + iVar3.c;
                            iVar3.l = y.c(f14, f15);
                            if (baVar2.I && !iVar3.j) {
                                iVar3.j = true;
                                if (iVar3.l) {
                                    if (gameEngine.mouseScreenY && customUnit.el) {
                                        gameEngine.effectManager.createRedLaserEffect(f14, f15, iVar3.d, 0, 0.0f, 0.0f);
                                    }
                                } else if (gameEngine.mouseScreenX && customUnit.el && (effectCreateMuzzleFlash = gameEngine.effectManager.createMuzzleFlash(f14, f15, iVar3.d, iVar3.i, 0)) != null) {
                                    effectCreateMuzzleFlash.P = 0.0f;
                                    effectCreateMuzzleFlash.Q = 0.0f;
                                    effectCreateMuzzleFlash.G = 1.6f;
                                    effectCreateMuzzleFlash.F = 2.8f;
                                }
                            }
                        }
                    } else if (iVar3.l && iVar3.d > (-3.0f) + f11) {
                        iVar3.d -= f * 0.3f;
                    }
                } else if (iVar3.d > f12 || baVar2.l) {
                    float f16 = f * baVar2.s;
                    if (iVar3.h <= f16 * f16) {
                        iVar3.b = iVar3.f;
                        iVar3.c = iVar3.g;
                        iVar3.o = true;
                        iVar3.k = false;
                    } else {
                        float angleBetweenPoints3 = Utility.getAngleBetweenPoints(iVar3.b, iVar3.c, iVar3.f, iVar3.g);
                        iVar3.b += Utility.fastCos(angleBetweenPoints3) * f16;
                        iVar3.c += Utility.fastSin(angleBetweenPoints3) * f16;
                        iVar3.o = true;
                    }
                    if (baVar2.l && iVar3.d > f11) {
                        iVar3.d -= f * baVar2.v;
                        if (iVar3.d <= f11) {
                            iVar3.d = f11;
                        }
                    }
                    iVar3.i += Utility.endsWith(iVar3.i, f2 + baVar2.i, baVar2.u * f);
                    iVar3.j = false;
                } else if (iVar3.e < baVar2.t) {
                    iVar3.e += f;
                } else {
                    iVar3.d += f * baVar2.v;
                }
            }
        }
    }

    public static void a(CustomUnit customUnit, float f, boolean z, boolean z2) {
        i[] iVarArr = customUnit.legInstances;
        if (iVarArr == null) {
            return;
        }
        CustomUnitConfig customUnitConfig = customUnit.unitConfig;
        float f2 = customUnit.rotationSpeed;
        if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogic) {
            f2 = customUnit.movementLevels[customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].targetX;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if (customUnit.isUnitInvulnerable || customUnit.isUnitParalyzed) {
            for (int i = 0; i < customUnitConfig.energyDisplayName.length; i++) {
                iVarArr[i].m = true;
            }
            customUnit.dv();
        }
        float maxHealth = customUnit.getMaxHealth();
        Paint unitPaint = null;
        boolean z3 = gameEngine.mousePressed || customUnit.isUnitParalyzed;
        for (int i2 = 0; i2 < iVarArr.length; i2++) {
            ba baVar = customUnitConfig.energyDisplayName[i2];
            if ((baVar.P == z || baVar.D != null) && baVar.Q == z2 && !baVar.p && (baVar.q == null || !baVar.q.read(customUnit))) {
                i iVar = iVarArr[i2];
                if (iVar.s > 0.0f) {
                    float f3 = customUnit.posZ + iVar.d;
                    if (unitPaint == null) {
                        unitPaint = customUnit.getUnitPaint();
                    }
                    Paint paint = unitPaint;
                    float fL = 1.0f;
                    if (f3 < -0.3f) {
                        fL = customUnit.l(f3) * 0.003921569f;
                    }
                    if (iVar.s < 1.0f) {
                        fL *= iVar.s;
                    }
                    if (fL < 1.0f) {
                        int i3 = (int) (255.0f * fL);
                        if (paint.f() != i3) {
                            d.a(paint);
                            int iF = d.f();
                            if (iF < i3) {
                                i3 = iF;
                            }
                            d.c(i3);
                            paint = d;
                        }
                    }
                    float f4 = (customUnit.posX + iVar.b) - gameEngine.mapHeight;
                    float f5 = (((customUnit.posY + iVar.c) - gameEngine.worldWidth) - iVar.d) - customUnit.posZ;
                    GraphicsEngine graphicsEngine = gameEngine.graphicsEngine2;
                    if (maxHealth != 1.0f) {
                        graphicsEngine.k();
                        graphicsEngine.a(maxHealth, maxHealth, f4, f5);
                    }
                    if (baVar.D != null && !z && gameEngine.mouseWorldY && iVar.d + customUnit.posZ > 0.0f) {
                        graphicsEngine.a(baVar.D, f4, f5 + iVar.d + customUnit.posZ, iVar.i + iVar.r + baVar.R, customUnit.getSelectionPaint());
                    }
                    if (baVar.P == z) {
                        Texture texture = baVar.B;
                        if (baVar.C != null) {
                            texture = baVar.C[customUnit.team.getTeamColorIndex()];
                        }
                        if (!baVar.H && ((z3 || baVar.G) && texture != null)) {
                            graphicsEngine.a(texture, f4, f5, iVar.i + iVar.r + baVar.R, paint);
                        }
                        Texture texture2 = baVar.x;
                        if (baVar.y != null) {
                            texture2 = baVar.y[customUnit.team.getTeamColorIndex()];
                        }
                        if (texture2 != null && (z3 || baVar.F)) {
                            float f6 = texture2.u;
                            float fSqrt = f6;
                            float fFastCos = Utility.fastCos(f2);
                            float fFastSin = Utility.fastSin(f2);
                            float f7 = (fFastCos * baVar.k) - (fFastSin * baVar.j);
                            float f8 = (fFastSin * baVar.k) + (fFastCos * baVar.j);
                            float angleBetweenPoints = Utility.getAngleBetweenPoints(iVar.b, iVar.c, f7, f8);
                            float fDistanceSq = Utility.distanceSq(iVar.b, iVar.c, f7, f8);
                            if (fDistanceSq < (f6 - 2.0f) * (f6 - 2.0f)) {
                                fSqrt = Utility.sqrt((int) fDistanceSq);
                            }
                            graphicsEngine.k();
                            graphicsEngine.a(angleBetweenPoints + 90.0f, f4, f5);
                            b.a(0, (int) (f6 - fSqrt), texture2.p, (int) (f6 + fSqrt));
                            c.a(f4 - texture2.r, f5 - fSqrt, f4 + texture2.r, f5 + fSqrt);
                            graphicsEngine.a(texture2, b, c, paint);
                            graphicsEngine.l();
                        }
                        if (baVar.H && ((z3 || baVar.G) && texture != null)) {
                            graphicsEngine.a(texture, f4, f5, iVar.i + iVar.r + baVar.R, paint);
                        }
                    }
                    if (maxHealth != 1.0f) {
                        graphicsEngine.l();
                    }
                }
            }
        }
    }
}
