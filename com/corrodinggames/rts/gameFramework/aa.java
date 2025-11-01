package com.corrodinggames.rts.gameFramework;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/aa.class */
public class aa extends Serializable {
    int a;
    PointF b = new PointF();

    public void a() {
        this.a = 1;
    }

    @Override // com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeInt(0);
        gameOutputStream.writeInt(this.a);
    }

    public void a(GameInputStream gameInputStream) {
        gameInputStream.readInt();
        this.a = gameInputStream.readInt();
    }

    public void a(float f) {
    }

    public ab b() {
        ab abVar = new ab(this);
        abVar.e = this.a;
        this.a++;
        return abVar;
    }

    public ab c() {
        ab abVar = new ab(this);
        abVar.e = -1;
        abVar.b = true;
        return abVar;
    }

    public void a(com.corrodinggames.rts.gameFramework.utility.m mVar, UnitEntity unitEntity, com.corrodinggames.rts.gameFramework.utility.m mVar2, float f, int i) {
        int i2 = 0;
        while (!mVar2.isEmpty()) {
            UnitEntity unitEntity2 = null;
            float f2 = -1.0f;
            PointF pointF = null;
            int i3 = -1;
            Object[] objArrA = mVar2.a();
            Object[] objArrA2 = mVar.a();
            int size = mVar.size();
            for (int i4 = 0; i4 < size; i4++) {
                UnitEntity unitEntity3 = (UnitEntity) objArrA2[i4];
                if (unitEntity3.transportedBy == unitEntity && !unitEntity3.aj) {
                    float f3 = -1.0f;
                    PointF pointF2 = null;
                    int i5 = -1;
                    for (int i6 = 0; i6 < mVar2.a; i6++) {
                        PointF pointF3 = (PointF) objArrA[i6];
                        float fDistanceSq = Utility.distanceSq(unitEntity3.posX, unitEntity3.posY, unitEntity.posX + pointF3.a, unitEntity.posY + pointF3.b);
                        if (f3 == -1.0f || fDistanceSq < f3) {
                            f3 = fDistanceSq;
                            pointF2 = pointF3;
                            i5 = i6;
                        }
                    }
                    if (f3 > f2) {
                        unitEntity2 = unitEntity3;
                        f2 = f3;
                        pointF = pointF2;
                        i3 = i5;
                    }
                }
            }
            if (unitEntity2 != null) {
                i2++;
                unitEntity2.aj = true;
                unitEntity2.ak = pointF.a;
                unitEntity2.al = pointF.b;
                unitEntity2.am = f;
                unitEntity2.ao = f2;
                unitEntity2.ah = (short) (i + 1);
                mVar2.remove(i3);
            } else {
                return;
            }
        }
    }

    public void a(com.corrodinggames.rts.gameFramework.utility.m mVar, UnitEntity unitEntity) {
        while (true) {
            UnitEntity unitEntity2 = null;
            Iterator it = mVar.iterator();
            while (it.hasNext()) {
                UnitEntity unitEntity3 = (UnitEntity) it.next();
                if (unitEntity3.transportedBy == unitEntity && unitEntity3.ao > 0.0f && (unitEntity2 == null || unitEntity3.ao > unitEntity2.ao)) {
                    if (unitEntity3.aj && unitEntity3.ao > 100.0f) {
                        unitEntity2 = unitEntity3;
                    }
                }
            }
            if (unitEntity2 != null) {
                unitEntity2.aj = false;
                UnitEntity unitEntity4 = null;
                float f = 0.0f;
                UnitEntity unitEntity5 = unitEntity2;
                int iSqrt = Utility.sqrt((int) unitEntity5.ao);
                Iterator it2 = mVar.iterator();
                while (it2.hasNext()) {
                    UnitEntity unitEntity6 = (UnitEntity) it2.next();
                    if (unitEntity6.transportedBy == unitEntity && unitEntity6.ao > 0.0f && unitEntity6 != unitEntity5) {
                        float fDistanceInt = ((0 + Utility.distanceInt(unitEntity5.posX, unitEntity5.posY, unitEntity.posX + unitEntity6.ak, unitEntity.posY + unitEntity6.al)) + Utility.distanceInt(unitEntity6.posX, unitEntity6.posY, unitEntity.posX + unitEntity5.ak, unitEntity.posY + unitEntity5.al)) - (Utility.sqrt((int) unitEntity6.ao) + iSqrt);
                        if (fDistanceInt < f) {
                            f = fDistanceInt;
                            unitEntity4 = unitEntity6;
                        }
                    }
                }
                if (unitEntity4 != null) {
                    float f2 = unitEntity5.ak;
                    float f3 = unitEntity5.al;
                    unitEntity5.ak = unitEntity4.ak;
                    unitEntity5.al = unitEntity4.al;
                    unitEntity5.ao = Utility.distanceSq(unitEntity5.posX, unitEntity5.posY, unitEntity.posX + unitEntity5.ak, unitEntity.posY + unitEntity5.al);
                    unitEntity4.ak = f2;
                    unitEntity4.al = f3;
                    unitEntity4.ao = Utility.distanceSq(unitEntity4.posX, unitEntity4.posY, unitEntity.posX + unitEntity4.ak, unitEntity.posY + unitEntity4.al);
                }
            } else {
                return;
            }
        }
    }

    public com.corrodinggames.rts.gameFramework.utility.m a(int i, float f, float f2) {
        int i2;
        int i3 = 1;
        int i4 = 0;
        int i5 = 6 / 2;
        float f3 = 2.0f + (f * 2.0f * 1.5f);
        com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
        int i6 = i;
        if (i6 % 2 != 0) {
            i6++;
        }
        float fFastCos = Utility.fastCos(f2);
        float fFastSin = Utility.fastSin(f2);
        for (int i7 = 0; i7 < i6; i7++) {
            if (i3 % 2 == 0) {
                i2 = i5 + (i3 / 2);
            } else {
                i2 = i5 - ((i3 + 1) / 2);
            }
            float f4 = (i2 - i5) * f3;
            float f5 = (-i4) * f3;
            mVar.add(new PointF((f5 * fFastCos) - (f4 * fFastSin), (f4 * fFastCos) + (f5 * fFastSin)));
            i3++;
            if (i3 > 6) {
                i3 = 0;
                i4++;
            }
        }
        return mVar;
    }
}
