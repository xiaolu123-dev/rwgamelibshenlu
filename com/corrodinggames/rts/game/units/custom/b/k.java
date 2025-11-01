package com.corrodinggames.rts.game.units.custom.b;

import android.graphics.PointF;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.bh;
import com.corrodinggames.rts.game.units.custom.bn;
import com.corrodinggames.rts.game.units.d.LaserDefense;
import com.corrodinggames.rts.gameFramework.Utility;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/b/k.class */
public class k extends a {
    public static final a a = new k();
    static final PointF b = new PointF();

    @Override // com.corrodinggames.rts.game.units.custom.b.a
    public void b(CustomUnit customUnit, float f) {
        CustomUnitConfig customUnitConfig = customUnit.unitConfig;
        int techLevel = customUnit.getTechLevel();
        for (int i = 0; i < techLevel; i++) {
            bn bnVar = customUnitConfig.f62fQ[i];
            if (bnVar.shootSpeed3 != null && customUnit.cB > 0.0f && !customUnit.v) {
                float fFloatValue = bnVar.shootSpeed3.floatValue();
                b.a(customUnit.mo191E(i));
                float heavyTankMovementSpeed = customUnit.getHeavyTankMovementSpeed();
                if (bnVar.ab < 99999.0f) {
                    heavyTankMovementSpeed = bnVar.ab;
                }
                if (LaserDefense.attackTarget(customUnit, b.a, b.b, customUnit.posZ, heavyTankMovementSpeed, fFloatValue)) {
                }
                if (customUnit.cB < 0.0f) {
                    customUnit.cB = 0.0f;
                    customUnit.v = true;
                }
            }
            if (bnVar.animationSet3 != null) {
                a(customUnit, bnVar);
            }
        }
    }

    public static void a(CustomUnit customUnit, bn bnVar) {
        if (!customUnit.a(bnVar)) {
            return;
        }
        float f = bnVar.al;
        float f2 = bnVar.am;
        float f3 = bnVar.an;
        Projectile projectile = null;
        AnimationSet animationSet = bnVar.animationSet3;
        Object[] objArrA = Projectile.a.a();
        int i = Projectile.a.a;
        for (int i2 = 0; i2 < i; i2++) {
            Projectile projectile2 = (Projectile) objArrA[i2];
            if (projectile2.aE != null && projectile2.posZ > f3 && AnimationTag.a(projectile2.aE, animationSet) && Utility.distanceSq(customUnit.posX, customUnit.posY, projectile2.posX, projectile2.posY) < f2 * f2 && ((Utility.distanceSq(customUnit.posX, customUnit.posY, projectile2.n, projectile2.o) < f * f || f < 0.0f) && ((projectile2.j == null || (!projectile2.j.team.d(customUnit.team) && projectile2.j.team != customUnit.team)) && projectile2.h > 0.0f && !a(projectile2)))) {
                projectile = projectile2;
            }
        }
        if (projectile != null) {
            customUnit.b(bnVar);
            Projectile projectileA = customUnit.a((BaseUnit) null, projectile.posX, projectile.posY, bnVar.rotationSpeed, (bh) null, 0);
            projectileA.aC = true;
            projectileA.q = projectile;
        }
    }

    public static boolean a(Projectile projectile) {
        Object[] objArrA = Projectile.a.a();
        int i = Projectile.a.a;
        for (int i2 = 0; i2 < i; i2++) {
            Projectile projectile2 = (Projectile) objArrA[i2];
            if (projectile2 != projectile && projectile2.q == projectile) {
                return true;
            }
        }
        return false;
    }
}
