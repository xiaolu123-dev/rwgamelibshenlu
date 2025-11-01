package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitEntity;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/ab.class */
public class ab {
    com.corrodinggames.rts.gameFramework.utility.m a = new com.corrodinggames.rts.gameFramework.utility.m();
    boolean b;
    float c;
    float d;
    int e;
    boolean f;
    public com.corrodinggames.rts.gameFramework.utility.m g;
    final /* synthetic */ aa h;

    public ab(aa aaVar) {
        this.h = aaVar;
    }

    public void a(UnitEntity unitEntity, UnitCommand unitCommand) {
        unitCommand.transportTarget = this;
        this.f = unitCommand.isQueued;
    }

    public void a(UnitCommand unitCommand) {
        UnitCommand unitCommandAr;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (!unitEntity.isDestroyed && (unitCommandAr = unitEntity.ar()) != null && unitCommandAr.isSameCommand(unitCommand)) {
                unitEntity.ay();
            }
        }
    }

    public void a() {
        UnitCommand unitCommandAr;
        this.a.clear();
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isBuildingTransportFull() && (unitCommandAr = unitEntity.ar()) != null && unitCommandAr.transportTarget == this && unitEntity.isUnitExtractor()) {
                    this.a.add(unitEntity);
                    this.c = unitCommandAr.getTargetX();
                    this.d = unitCommandAr.getTargetY();
                }
            }
        }
    }

    public void a(UnitEntity unitEntity) {
        unitEntity.ac = this.e;
        UnitCommand unitCommandAr = unitEntity.ar();
        if (unitCommandAr != null) {
            unitCommandAr.transportTarget = this;
        }
    }

    public void b() {
        PerformanceProfiler.a();
        c();
    }

    public UnitEntity a(com.corrodinggames.rts.gameFramework.utility.m mVar, float f, float f2, boolean z) {
        float f3 = -1.0f;
        UnitEntity unitEntity = null;
        Iterator it = mVar.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity2 = (UnitEntity) it.next();
            if (z || (unitEntity2.transportedBy == null && !unitEntity2.ae)) {
                float fDistance = Utility.distance(f, f2, unitEntity2.posX, unitEntity2.posY);
                if (unitEntity2.af) {
                    fDistance -= 160.0f;
                }
                if (f3 == -1.0f || fDistance < f3) {
                    f3 = fDistance;
                    unitEntity = unitEntity2;
                }
            }
        }
        return unitEntity;
    }

    public com.corrodinggames.rts.gameFramework.utility.m a(float f, float f2, boolean z) {
        com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m(1);
        com.corrodinggames.rts.gameFramework.utility.m mVar2 = new com.corrodinggames.rts.gameFramework.utility.m();
        mVar2.clear();
        mVar2.addAll(this.a);
        while (true) {
            UnitEntity unitEntityA = a(mVar2, f, f2, true);
            if (unitEntityA != null) {
                mVar.add(unitEntityA);
                mVar2.remove(unitEntityA);
                mVar2.removeAll(a(mVar2, unitEntityA, true, z));
            } else {
                return mVar;
            }
        }
    }

    public com.corrodinggames.rts.gameFramework.utility.m a(com.corrodinggames.rts.gameFramework.utility.m mVar, UnitEntity unitEntity, boolean z, boolean z2) {
        com.corrodinggames.rts.gameFramework.utility.m mVar2 = new com.corrodinggames.rts.gameFramework.utility.m(1);
        mVar2.clear();
        int i = 0;
        Object[] objArrA = mVar.a();
        int size = mVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((UnitEntity) objArrA[i2]).ap = false;
        }
        for (int i3 = 0; i3 <= 2; i3++) {
            int size2 = mVar.size();
            for (int i4 = 0; i4 < size2; i4++) {
                UnitEntity unitEntity2 = (UnitEntity) objArrA[i4];
                if (!unitEntity2.ap && unitEntity2 != unitEntity && ((z || (unitEntity2.transportedBy == null && !unitEntity2.ae)) && unitEntity2.getAirUnitMovementType() == unitEntity.getAirUnitMovementType())) {
                    float fDistanceSq = Utility.distanceSq(unitEntity2.posX, unitEntity2.posY, unitEntity.posX, unitEntity.posY);
                    if ((i3 != 0 || fDistanceSq <= 3600.0f) && ((i3 != 1 || fDistanceSq <= 14400.0f) && (((z2 && fDistanceSq < 160000.0f) || (fDistanceSq < 40000.0f && i < 25)) && (z2 || Utility.abs(unitEntity2.getBuildingHealthBarSize() - unitEntity.getBuildingHealthBarSize()) < 0.4f)))) {
                        unitEntity2.ap = true;
                        mVar2.add(unitEntity2);
                        i++;
                    }
                }
            }
        }
        return mVar2;
    }

    public void c() {
        GameEngine gameEngine = GameEngine.getInstance();
        PerformanceProfiler.a();
        a();
        this.h.b.a(0.0f, 0.0f);
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            this.h.b.b(unitEntity.posX, unitEntity.posY);
        }
        this.h.b.a(this.h.b.a / this.a.size(), this.h.b.b / this.a.size());
        float angleBetweenPoints = Utility.getAngleBetweenPoints(this.h.b.a, this.h.b.b, this.c, this.d);
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            UnitEntity unitEntity2 = (UnitEntity) it2.next();
            if (unitEntity2.ah > 1) {
                unitEntity2.af = unitEntity2.ae;
            } else {
                unitEntity2.af = false;
            }
            if (unitEntity2.af && unitEntity2.ah > 7 && Utility.abs(Utility.endsWith(unitEntity2.am, angleBetweenPoints, 360.0f)) > 80.0f) {
                unitEntity2.af = false;
            }
            unitEntity2.aB();
            unitEntity2.ah = (short) 0;
            unitEntity2.an = gameEngine.lastTick;
            unitEntity2.ac = this.e;
        }
        int i = 0;
        while (true) {
            PerformanceProfiler.a();
            UnitEntity unitEntityA = a(this.a, this.c, this.d, false);
            if (unitEntityA == null) {
                return;
            }
            unitEntityA.ae = true;
            ab abVarB = null;
            if (i > 0) {
                abVarB = this.h.b();
            }
            if (abVarB != null) {
                abVarB.g = this.g;
                abVarB.a(unitEntityA);
            }
            int i2 = 0;
            float f = 0.0f;
            Iterator it3 = a(this.a, unitEntityA, false, this.f).iterator();
            while (it3.hasNext()) {
                UnitEntity unitEntity3 = (UnitEntity) it3.next();
                if (unitEntity3.speed > f) {
                    f = unitEntity3.speed;
                }
                unitEntity3.a(unitEntityA);
                if (abVarB != null) {
                    abVarB.a(unitEntity3);
                }
                i2++;
            }
            if (unitEntityA != null) {
                unitEntityA.ah = (short) (i2 + 1);
            }
            com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
            Object[] objArrA = this.a.a();
            int size = this.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                UnitEntity unitEntity4 = (UnitEntity) objArrA[i3];
                if (unitEntity4.transportedBy == unitEntityA) {
                    mVar.add(unitEntity4);
                }
            }
            com.corrodinggames.rts.gameFramework.utility.m mVarA = this.h.a(i2, f, angleBetweenPoints);
            PerformanceProfiler.a();
            this.h.a(mVar, unitEntityA, mVarA, angleBetweenPoints, i2);
            PerformanceProfiler.a();
            this.h.a(mVar, unitEntityA);
            i++;
        }
    }
}
