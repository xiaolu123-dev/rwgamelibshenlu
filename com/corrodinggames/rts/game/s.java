package com.corrodinggames.rts.game;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;
import com.corrodinggames.rts.game.units.d.Projectile;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/s.class */
public final class s {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean m;
    public int n;
    public int o;
    public int a = 5;
    public com.corrodinggames.rts.game.units.custom.e.f h = new com.corrodinggames.rts.game.units.custom.e.f();
    public com.corrodinggames.rts.game.units.custom.e.f i = new com.corrodinggames.rts.game.units.custom.e.f();
    public com.corrodinggames.rts.game.units.custom.e.f j = new com.corrodinggames.rts.game.units.custom.e.f();
    public com.corrodinggames.rts.game.units.custom.e.f k = new com.corrodinggames.rts.game.units.custom.e.f();
    public com.corrodinggames.rts.game.units.custom.e.f l = new com.corrodinggames.rts.game.units.custom.e.f();
    public AnimationTagList p = new AnimationTagList();
    public AnimationTagList q = new AnimationTagList();

    /* JADX WARN: Multi-variable type inference failed */
    public void a(BaseUnit baseUnit) {
        this.d++;
        if (baseUnit.deceleration < 1.0f) {
            this.f++;
        } else {
            this.c++;
        }
        UnitType unitTypeR = baseUnit.r();
        if (!unitTypeR.isMobile()) {
            this.b++;
        }
        if (!this.m && !baseUnit.isStealth() && baseUnit.r().isExperimental()) {
            this.m = true;
        }
        com.corrodinggames.rts.game.units.custom.d.b bVarDq = baseUnit.dq();
        if (bVarDq != null) {
            this.k.a(bVarDq, 0.0d, Double.MAX_VALUE);
            this.l.a(bVarDq, -1.7976931348623157E308d, 0.0d);
        }
        if (baseUnit instanceof FactoryQueueInterface) {
            FactoryQueueInterface factoryQueueInterface = (FactoryQueueInterface) baseUnit;
            int iF = factoryQueueInterface.f(false);
            this.b += iF;
            this.e += iF;
            if (iF != 0) {
                a(factoryQueueInterface);
            }
        }
        c(baseUnit);
        float resourceGenerationRate = baseUnit.getResourceGenerationRate();
        if (resourceGenerationRate != 0.0f && baseUnit.deceleration >= 1.0f) {
            this.g = (int) (this.g + resourceGenerationRate);
        }
        com.corrodinggames.rts.game.units.custom.e.f unitRotationData = baseUnit.getUnitRotationData();
        if (!unitRotationData.c() && baseUnit.deceleration >= 1.0f) {
            this.h.b(unitRotationData);
            this.i.a(unitRotationData, 0.0d, Double.MAX_VALUE);
            this.j.a(unitRotationData, -1.7976931348623157E308d, 0.0d);
        }
        if (baseUnit.getUnitFlags()) {
            int iB = baseUnit.getUnitDescription().b();
            com.corrodinggames.rts.game.units.custom.d.b bVarLoadResources = unitTypeR.loadResources();
            if (bVarLoadResources != null) {
                iB += bVarLoadResources.b();
            }
            if (unitTypeR.isBuilding()) {
                this.o += iB;
            } else {
                this.n += iB;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(BaseUnit baseUnit) {
        this.d--;
        if (baseUnit.deceleration < 1.0f) {
            this.f--;
        } else {
            this.c--;
        }
        UnitType unitTypeR = baseUnit.r();
        if (!unitTypeR.isMobile()) {
            this.b--;
        }
        com.corrodinggames.rts.game.units.custom.d.b bVarDq = baseUnit.dq();
        if (bVarDq != null) {
            this.k.b(bVarDq, 0.0d, Double.MAX_VALUE);
            this.l.b(bVarDq, -1.7976931348623157E308d, 0.0d);
        }
        if (baseUnit instanceof FactoryQueueInterface) {
            FactoryQueueInterface factoryQueueInterface = (FactoryQueueInterface) baseUnit;
            int iF = factoryQueueInterface.f(false);
            this.b -= iF;
            this.e -= iF;
            if (iF != 0) {
                b(factoryQueueInterface);
            }
        }
        d(baseUnit);
        float resourceGenerationRate = baseUnit.getResourceGenerationRate();
        if (resourceGenerationRate != 0.0f && baseUnit.deceleration >= 1.0f) {
            this.g = (int) (this.g - resourceGenerationRate);
        }
        com.corrodinggames.rts.game.units.custom.e.f unitRotationData = baseUnit.getUnitRotationData();
        if (!unitRotationData.c() && baseUnit.deceleration >= 1.0f) {
            this.h.c(unitRotationData);
            this.i.b(unitRotationData, 0.0d, Double.MAX_VALUE);
            this.j.b(unitRotationData, -1.7976931348623157E308d, 0.0d);
        }
        if (baseUnit.getUnitFlags()) {
            int iB = baseUnit.getUnitDescription().b();
            com.corrodinggames.rts.game.units.custom.d.b bVarLoadResources = unitTypeR.loadResources();
            if (bVarLoadResources != null) {
                iB += bVarLoadResources.b();
            }
            if (unitTypeR.isBuilding()) {
                this.o -= iB;
            } else {
                this.n -= iB;
            }
        }
    }

    private final void c(BaseUnit baseUnit) {
        AnimationSet unitCombatAnimation = baseUnit.getUnitCombatAnimation();
        if (unitCombatAnimation != null) {
            for (AnimationTag animationTag : unitCombatAnimation.a) {
                AnimationTagEntry animationTagEntryA = a(animationTag);
                if (baseUnit.deceleration < 1.0f) {
                    animationTagEntryA.c++;
                } else {
                    animationTagEntryA.b++;
                }
            }
        }
    }

    private final void d(BaseUnit baseUnit) {
        AnimationSet unitCombatAnimation = baseUnit.getUnitCombatAnimation();
        if (unitCombatAnimation != null) {
            for (AnimationTag animationTag : unitCombatAnimation.a) {
                AnimationTagEntry animationTagEntryA = a(animationTag);
                if (baseUnit.deceleration < 1.0f) {
                    animationTagEntryA.c--;
                } else {
                    animationTagEntryA.b--;
                }
            }
        }
    }

    private final void a(FactoryQueueInterface factoryQueueInterface) {
        UnitType unitType;
        AnimationSet unitCustomData;
        com.corrodinggames.rts.gameFramework.utility.m mVarDx = factoryQueueInterface.dx();
        if (mVarDx.a != 0) {
            Iterator it = mVarDx.iterator();
            while (it.hasNext()) {
                Projectile projectile = (Projectile) it.next();
                if (projectile.f && (unitType = projectile.g) != null && (unitCustomData = unitType.getUnitCustomData()) != null) {
                    for (AnimationTag animationTag : unitCustomData.a) {
                        a(animationTag).d += projectile.a;
                    }
                }
            }
        }
    }

    private final void b(FactoryQueueInterface factoryQueueInterface) {
        UnitType unitType;
        AnimationSet unitCustomData;
        com.corrodinggames.rts.gameFramework.utility.m mVarDx = factoryQueueInterface.dx();
        if (mVarDx.a != 0) {
            Iterator it = mVarDx.iterator();
            while (it.hasNext()) {
                Projectile projectile = (Projectile) it.next();
                if (projectile.f && (unitType = projectile.g) != null && (unitCustomData = unitType.getUnitCustomData()) != null) {
                    for (AnimationTag animationTag : unitCustomData.a) {
                        a(animationTag).d -= projectile.a;
                    }
                }
            }
        }
    }

    public final AnimationTagEntry a(AnimationTag animationTag) {
        AnimationTagEntry[] animationTagEntryArr = this.q.b;
        int i = this.q.c;
        for (int i2 = 0; i2 < i; i2++) {
            AnimationTagEntry animationTagEntry = animationTagEntryArr[i2];
            if (animationTagEntry.a == animationTag) {
                return animationTagEntry;
            }
            if (animationTagEntry.a == null) {
                animationTagEntry.a = animationTag;
                return animationTagEntry;
            }
        }
        AnimationTagEntry animationTagEntry2 = new AnimationTagEntry();
        animationTagEntry2.a = animationTag;
        this.q.a(animationTagEntry2);
        return animationTagEntry2;
    }
}
