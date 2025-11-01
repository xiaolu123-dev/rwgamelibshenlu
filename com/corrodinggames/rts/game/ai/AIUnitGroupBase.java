package com.corrodinggames.rts.game.ai;

import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.GameEngine;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.a.h */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/h.class */
public abstract class AIUnitGroupBase extends AIStrategyNode {
    ArrayList F;
    ArrayList G;

    public abstract void c(float f);

    public int l() {
        return this.F.size();
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public AIUnitGroupBase(AIController aIController) {
        super(aIController);
        this.F = new ArrayList();
        this.G = new ArrayList();
    }

    public boolean m() {
        Iterator it = this.aiController.strategyNodes.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if ((aIStrategyNode instanceof TransporterGroup) && ((TransporterGroup) aIStrategyNode).m == this) {
                return true;
            }
        }
        return false;
    }

    public void n() {
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (unitEntity == null || unitEntity.isDestroyed) {
                if (unitEntity != null && unitEntity.aB == this) {
                    unitEntity.aB = null;
                }
                if (unitEntity != null) {
                    this.G.remove(unitEntity);
                }
                it.remove();
            }
        }
    }

    public void o() {
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (unitEntity == null || unitEntity.isDestroyed || unitEntity.unitTransportTarget != null || unitEntity.parentEntity != null) {
                it.remove();
            }
        }
    }

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode
    /* renamed from: p */
    public void destroy() {
        q();
        this.G.clear();
        super.destroy();
    }

    protected void a(UnitEntity unitEntity) {
        if (unitEntity.aB != null) {
            unitEntity.aB.b(unitEntity);
        }
        if (unitEntity.team != null && unitEntity.team != this.aiController) {
            GameEngine.getGameContext("unit.team:" + unitEntity.team.teamId + ", ai:" + this.aiController.teamId);
        }
        this.F.add(unitEntity);
        unitEntity.aB = this;
    }

    public void b(UnitEntity unitEntity) {
        this.F.remove(unitEntity);
        this.G.remove(unitEntity);
        if (unitEntity.aB == this) {
            unitEntity.aB = null;
        }
    }

    public void q() {
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (unitEntity != null && unitEntity.aB == this) {
                unitEntity.aB = null;
            }
        }
        this.F.clear();
    }

    public void b(float f) {
    }
}
