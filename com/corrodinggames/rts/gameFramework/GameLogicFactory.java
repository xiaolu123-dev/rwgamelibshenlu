package com.corrodinggames.rts.gameFramework;

import android.content.Context;
import com.corrodinggames.rts.game.GameLogic;

/* renamed from: com.corrodinggames.rts.gameFramework.v */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/v.class */
public class GameLogicFactory extends GameEngineFactory {
    @Override // com.corrodinggames.rts.gameFramework.GameEngineFactory
    public GameEngine a(Context context) {
        return new GameLogic(context);
    }
}
