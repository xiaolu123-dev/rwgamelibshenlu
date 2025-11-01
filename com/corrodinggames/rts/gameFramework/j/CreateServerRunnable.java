package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.gameFramework.j.y */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/y.class */
class CreateServerRunnable implements Runnable {
    CreateServerRunnable() {
    }

    @Override // java.lang.Runnable
    public void run() {
        GameEngine.clearTempDirectory();
        long currentTimeMillis = GameEngine.getCurrentTimeMillis();
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.setKeyState("StartCreateOnMasterServer", "Starting create");
        try {
            try {
                ArrayList arrayList = new ArrayList(2);
                MasterServerClient.addParam(arrayList, "action", "add");
                String str = "u_" + Utility.toString();
                MasterServerClient.addParam(arrayList, "user_id", str);
                MasterServerAuth.instance.addAuthParams(str, arrayList);
                MasterServerClient.addParam(arrayList, "game_name", "Unnamed");
                MasterServerClient.addParam(arrayList, "game_version", Integer.toString(gameEngine.isPositionValid(true)));
                if (gameEngine.networkEngine.v) {
                    MasterServerClient.addParam(arrayList, "game_version_string", "ANY");
                } else {
                    MasterServerClient.addParam(arrayList, "game_version_string", gameEngine.getTeamColorPlayerWithAlpha9());
                }
                MasterServerClient.addParam(arrayList, "game_version_beta", Utility.padString(gameEngine.getTeamColorPlayerWithAlpha()));
                String strAu = gameEngine.networkEngine.au();
                if (strAu != null) {
                    MasterServerClient.addParam(arrayList, "game_mods", strAu);
                }
                MasterServerClient.addParam(arrayList, "private_token", gameEngine.networkEngine.sessionToken);
                MasterServerClient.addParam(arrayList, "private_token_2", Utility.getParentDir(Utility.getParentDir(gameEngine.networkEngine.sessionToken)));
                MasterServerClient.addParam(arrayList, "confirm", Utility.getParentDir("a" + Utility.getParentDir(gameEngine.networkEngine.sessionToken)));
                MasterServerClient.addServerStatusParams(arrayList);
                BufferedReader bufferedReaderRequestMasterServerResponseWithTimeout = MasterServerClient.requestMasterServerResponseWithTimeout(arrayList, 15);
                String line = bufferedReaderRequestMasterServerResponseWithTimeout.readLine();
                if (line == null || !line.contains("CORRODINGGAMES")) {
                    GameEngine.setKeyState("StartCreateOnMasterServer", "Error bad header returned from the master server: " + line);
                    GameEngine.setKeyState("StartCreateOnMasterServer", "create took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
                    return;
                }
                String[] strArrSplit = bufferedReaderRequestMasterServerResponseWithTimeout.readLine().split(",");
                if (strArrSplit.length < 1) {
                    GameEngine.setKeyState("StartCreateOnMasterServer", "columns.length too short at:" + strArrSplit.length);
                }
                String str2 = strArrSplit[0];
                try {
                    GameEngine.setKeyState("StartCreateOnMasterServer", "Created server is:" + str2);
                    gameEngine.networkEngine.aS = str2;
                } catch (NumberFormatException e) {
                    GameEngine.setKeyState("StartCreateOnMasterServer", "failed to load server");
                    e.printStackTrace();
                }
                if (strArrSplit.length >= 2) {
                    try {
                        MasterServerAuth.authTokenLength = Integer.parseInt(strArrSplit[1]);
                    } catch (NumberFormatException e2) {
                        MasterServerAuth.authTokenLength = -1;
                    }
                }
                GameEngine.setKeyState("StartCreateOnMasterServer", "Completed create from master server without error");
                GameEngine.setKeyState("StartCreateOnMasterServer", "create took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
            } catch (IOException e3) {
                e3.printStackTrace();
                GameEngine.setKeyState("StartCreateOnMasterServer", "create took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
            }
        } catch (Throwable th) {
            GameEngine.setKeyState("StartCreateOnMasterServer", "create took: " + ((GameEngine.getCurrentTimeMillis() - currentTimeMillis) / 1000000.0f) + " seconds");
            throw th;
        }
    }
}
