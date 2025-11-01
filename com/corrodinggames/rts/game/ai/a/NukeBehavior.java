package com.corrodinggames.rts.game.ai.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.ai.f;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.a.ActionType;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;

/* renamed from: com.corrodinggames.rts.game.a.a.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/a/d.class */
public class NukeBehavior extends UnitAIBehavior {
    public final boolean b = true;
    static final AnimationTag c = AnimationTag.c("nukeLauncher");

    @Override // com.corrodinggames.rts.game.ai.a.AIBehavior
    public AIBehaviorType a() {
        return AIBehaviorType.nuking;
    }

    @Override // com.corrodinggames.rts.game.ai.a.UnitAIBehavior
    /* renamed from: c */
    public boolean isApplicableToUnit(AIController aIController, UnitEntity unitEntity) {
        return a(unitEntity);
    }

    public PointF d(AIController aIController, UnitEntity unitEntity) {
        return aIController.getRandomEligibleUnitPosition();
    }

    public void e(AIController aIController, UnitEntity unitEntity) {
        AbstractUnitAction abstractUnitActionA = f.a(aIController, unitEntity, ActionType.launch);
        if (abstractUnitActionA != null) {
            if (abstractUnitActionA.canUpgrade(unitEntity) && abstractUnitActionA.drawTooltip((BaseUnit) unitEntity, false)) {
                PointF pointFD = d(aIController, unitEntity);
                if (pointFD != null) {
                    aIController.c("nuke: launching at:" + pointFD.a + ", " + pointFD.b);
                    aIController.pathCheck(unitEntity, abstractUnitActionA, pointFD, (BaseUnit) null);
                    return;
                } else {
                    aIController.c("nuke: no target");
                    return;
                }
            }
            aIController.c("nuke: not ready");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void f(AIController aIController, UnitEntity unitEntity) {
        AbstractUnitAction abstractUnitActionA;
        if ((unitEntity instanceof FactoryQueueInterface) && ((FactoryQueueInterface) unitEntity).dy() && (abstractUnitActionA = f.a(aIController, unitEntity, ActionType.launchAmmo)) != null && aIController.isPathPossibleBetweenPoints(abstractUnitActionA.getDisplayText(), unitEntity)) {
            aIController.c("ai nuke building");
            aIController.issueUnitAction(unitEntity, abstractUnitActionA);
        }
    }

    public boolean a(UnitEntity unitEntity) {
        if (f.a(unitEntity, c)) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.ai.a.AIBehavior
    public void b(float f, AIController aIController) {
        BaseUnit[] baseUnitArrA = this.managedUnits.a();
        int size = this.managedUnits.size();
        for (int i = 0; i < size; i++) {
            UnitEntity unitEntity = (UnitEntity) baseUnitArrA[i];
            f(aIController, unitEntity);
            e(aIController, unitEntity);
        }
    }
}
