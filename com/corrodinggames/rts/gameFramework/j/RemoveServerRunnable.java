package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.gameFramework.j.z */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/z.class */
class RemoveServerRunnable implements Runnable {
    RemoveServerRunnable() {
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        GameEngine.clearTempDirectory();
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.setKeyState("startRemoveOnMasterServer", "Starting remove");
        try {
            ArrayList arrayList = new ArrayList(2);
            MasterServerClient.addParam(arrayList, "action", "remove");
            String str = gameEngine.networkEngine.aS;
            if (str == null) {
                GameEngine.setKeyState("startRemoveOnMasterServer", "No game id");
                return;
            }
            MasterServerClient.addParam(arrayList, "id", str);
            MasterServerClient.addParam(arrayList, "private_token", gameEngine.networkEngine.sessionToken);
            BufferedReader bufferedReaderRequestMasterServerResponse = MasterServerClient.requestMasterServerResponse(arrayList);
            String line = bufferedReaderRequestMasterServerResponse.readLine();
            if (line == null || !line.contains("CORRODINGGAMES")) {
                GameEngine.setKeyState("startRemoveOnMasterServer", "Error bad header returned from the master server: " + line);
                return;
            }
            GameEngine.setKeyState("startRemoveOnMasterServer", "Remove server response was:" + bufferedReaderRequestMasterServerResponse.readLine());
            GameEngine.setKeyState("startRemoveOnMasterServer", "Completed load from master server without error");
        } catch (IOException e) {
            GameEngine.setKeyState("startRemoveOnMasterServer", "Remove failed");
            e.printStackTrace();
        }
    }
}
