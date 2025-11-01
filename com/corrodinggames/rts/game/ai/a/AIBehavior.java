package com.corrodinggames.rts.game.ai.a;

import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;

/* renamed from: com.corrodinggames.rts.game.a.a.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/a/a.class */
public abstract class AIBehavior {
    public abstract AIBehaviorType a();

    public void a(float f, AIController aIController) {
    }

    public void b(float f, AIController aIController) {
    }

    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
    }

    /* renamed from: a */
    public void writeToStream(GameOutputStream gameOutputStream) {
    }

    /* renamed from: a */
    public void onUnitAdded(AIController aIController, UnitEntity unitEntity) {
    }

    /* renamed from: b */
    public void onUnitRemoved(AIController aIController, UnitEntity unitEntity) {
    }
}
