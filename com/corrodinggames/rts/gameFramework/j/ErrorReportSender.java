package com.corrodinggames.rts.gameFramework.j;

import android.os.Build;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.o.DisabledSteamEngine;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.gameFramework.j.v */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/v.class */
class ErrorReportSender implements Runnable {

    /* renamed from: a */
    String message;

    /* renamed from: b */
    String stacktrace;

    ErrorReportSender() {
    }

    @Override // java.lang.Runnable
    public void run() {
        long currentTimeMillis = GameEngine.getCurrentTimeMillis();
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.setKeyState("SendErrorReport", "Starting");
        try {
            try {
                try {
                    ArrayList arrayList = new ArrayList(2);
                    MasterServerClient.addParam(arrayList, "action", "error_report");
                    MasterServerClient.addParam(arrayList, "game_version", Integer.toString(gameEngine.isPositionValid(false)));
                    MasterServerClient.addParam(arrayList, "game_version_internal", Integer.toString(gameEngine.isPositionValid(true)));
                    MasterServerClient.addParam(arrayList, "game_version_string", gameEngine.getTeamColorPlayerWithAlpha5());
                    MasterServerClient.addParam(arrayList, "package_name", gameEngine.getTeamColorEnemy());
                    MasterServerClient.addParam(arrayList, "installation_source", gameEngine.getTeamColorPlayer());
                    String str = VariableScope.nullOrMissingString + Build.VERSION.SDK_INT;
                    if (GameEngine.isPCVersion()) {
                        str = "s:0;";
                        if (DisabledSteamEngine.a().e()) {
                            str = "s:1;";
                        }
                    }
                    if (GameEngine.isPCVersion() || GameEngine.isDebugVersionStatic2) {
                        MasterServerClient.addParam(arrayList, "system_version", System.getProperty("os.name") + " - " + System.getProperty("os.version"));
                    }
                    MasterServerClient.addParam(arrayList, "sdk_version", str);
                    MasterServerClient.addParam(arrayList, "device_model", gameEngine.getPlatformName());
                    MasterServerClient.addParam(arrayList, "build_version", gameEngine.getAndroidVersion());
                    MasterServerClient.addParam(arrayList, "release_version", Utility.padString(GameEngine.isGameBetaStatic));
                    MasterServerClient.addParam(arrayList, "dedicated_server", Utility.padString(GameEngine.isPausedStatic2));
                    String str2 = gameEngine.networkEngine != null ? gameEngine.networkEngine.sessionToken : "NA";
                    MasterServerClient.addParam(arrayList, "private_token", str2);
                    MasterServerClient.addParam(arrayList, "private_token_2", Utility.getParentDir(Utility.getParentDir(str2)));
                    MasterServerClient.addParam(arrayList, "message", this.message);
                    MasterServerClient.addParam(arrayList, "stacktrace", this.stacktrace);
                    GameEngine.setKeyState("SendErrorReport", "making request");
                    String line = MasterServerClient.requestMasterServerResponse(arrayList).readLine();
                    if (line == null || !line.contains("CORRODINGGAMES")) {
                        GameEngine.setKeyState("StartCreateOnMasterServer", "Error bad header returned from the master server: " + line);
                        GameEngine.setKeyState("SendErrorReport", "took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
                    } else {
                        GameEngine.setKeyState("SendErrorReport", "Send trace successfully");
                        GameEngine.setKeyState("SendErrorReport", "took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    GameEngine.setKeyState("SendErrorReport", "took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                GameEngine.setKeyState("SendErrorReport", "took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
            }
        } catch (Throwable th) {
            GameEngine.setKeyState("SendErrorReport", "took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
            throw th;
        }
    }
}
