package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ae */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ae.class */
public class PasswordHandler {
    public String b;
    public int c;
    public boolean d;
    public String e;
    public String f;
    public String g;

    public void a(String str) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.d) {
            try {
                GameOutputStream gameOutputStream = new GameOutputStream();
                gameOutputStream.writeByte(1);
                gameOutputStream.writeInt(this.c);
                gameOutputStream.writeStringUTF(str);
                gameEngine.networkEngine.d(gameOutputStream.buildPacketData(118));
                return;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        if (gameEngine.networkEngine.isServer) {
            GameEngine.setTeamChat("Cannot enter a password when we are a server");
        } else {
            gameEngine.networkEngine.n = str;
            gameEngine.networkEngine.X();
        }
    }

    public void a() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.networkEngine.b("exited password");
        gameEngine.networkEngine.K();
    }
}
