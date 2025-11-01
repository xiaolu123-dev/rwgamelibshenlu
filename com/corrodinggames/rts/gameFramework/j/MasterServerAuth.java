package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import java.util.List;

/* renamed from: com.corrodinggames.rts.gameFramework.j.aq */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/aq.class */
public class MasterServerAuth {

    /* renamed from: a */
    public static MasterServerAuth instance = new MasterServerAuth();

    /* renamed from: b */
    public static int saltA = 2;

    /* renamed from: c */
    static int saltB = 3;

    /* renamed from: d */
    static int saltC = 2;

    /* renamed from: e */
    static int saltD = 3;

    /* renamed from: f */
    public static int authTokenLength = 4;

    /* renamed from: g */
    static String secretA = "tx";

    /* renamed from: h */
    static String secretB = "_";

    /* renamed from: i */
    public static int minClientVersion = 55;

    /* renamed from: j */
    public static int minServerVersion = 66;

    /* renamed from: k */
    public static int handshakeTimeoutSec = 100;

    /* renamed from: l */
    public static boolean debugEnabled = true;

    /* renamed from: a */
    public static float lerp(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    /* renamed from: a */
    public void addAuthParams(String str, List list) {
        long currentTimeMillis = GameEngine.getCurrentTimeMillis();
        MasterServerClient.addParam(list, secretB + "1", VariableScope.nullOrMissingString + currentTimeMillis);
        MasterServerClient.addParam(list, secretA + "2", Utility.abs("_" + str + (saltA + saltB)));
        MasterServerClient.addParam(list, secretA + "3", Utility.abs("_" + str + (saltA + saltB + currentTimeMillis)));
    }

    /* renamed from: b */
    public void addTokenHashParam(String str, List list) {
        MasterServerClient.addParam(list, secretA + "3", Utility.abs("-" + str + (saltC + saltD) + authTokenLength));
    }

    /* renamed from: c */
    public void addOptionalTokenHashParam(String str, List list) {
        if (authTokenLength > 1000) {
            MasterServerClient.addParam(list, secretA + "4", Utility.abs("+" + str + (saltC + saltD) + authTokenLength));
        }
    }

    /* renamed from: a */
    public static void applyHandshakeTimeoutFlag(NetworkConnection networkConnection) {
        if (networkConnection.N) {
            GameEngine.getCurrentTimeMillis();
            if (GameEngine.getInstance().currentTick > -5) {
                networkConnection.O = Utility.distanceSq(0.0f, 0.0f, (float) handshakeTimeoutSec, 0.0f) > 10.0f;
            }
        }
    }
}
