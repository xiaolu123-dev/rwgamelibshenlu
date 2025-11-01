package com.corrodinggames.rts.game.units.d;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.a.ActionId;

/* renamed from: com.corrodinggames.rts.game.units.d.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/l.class */
public interface FactoryQueueInterface {
    boolean dA();

    void b(Projectile projectile);

    /* renamed from: a */
    void onUpgrade(Projectile projectile);

    int h(UnitType unitType);

    int f(boolean z);

    int a(ActionId actionId, boolean z);

    boolean dy();

    void a(PointF pointF);

    void dz();

    Projectile dw();

    com.corrodinggames.rts.gameFramework.utility.m dx();

    boolean c(Projectile projectile);
}
