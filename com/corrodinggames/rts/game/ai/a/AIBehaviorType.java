package com.corrodinggames.rts.game.ai.a;

/* renamed from: com.corrodinggames.rts.game.a.a.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/a/b.class */
public enum AIBehaviorType {
    unknown { // from class: com.corrodinggames.rts.game.a.a.b.1
        @Override // com.corrodinggames.rts.game.ai.a.AIBehaviorType
        /* renamed from: a */
        public AIBehavior getA() {
            return null;
        }
    },
    nuking { // from class: com.corrodinggames.rts.game.a.a.b.2
        @Override // com.corrodinggames.rts.game.ai.a.AIBehaviorType
        /* renamed from: a */
        public AIBehavior getA() {
            return new NukeBehavior();
        }
    };

    /* renamed from: a */
    public abstract AIBehavior getA();
}
