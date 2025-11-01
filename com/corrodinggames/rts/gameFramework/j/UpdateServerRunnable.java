package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.gameFramework.j.aa */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/aa.class */
class UpdateServerRunnable implements Runnable {
    UpdateServerRunnable() {
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        GameEngine.clearTempDirectory();
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            ArrayList arrayList = new ArrayList(2);
            MasterServerClient.addParam(arrayList, "action", "update");
            String str = gameEngine.networkEngine.aS;
            if (str == null) {
                GameEngine.setKeyState("startUpdateOnMasterServer", "No game id");
                return;
            }
            MasterServerClient.addParam(arrayList, "id", str);
            MasterServerClient.addParam(arrayList, "private_token", gameEngine.networkEngine.sessionToken);
            if (GameEngine.isDebugVersion()) {
                MasterServerClient.addParam(arrayList, "check_port", "false");
            }
            MasterServerClient.addServerStatusParams(arrayList);
            BufferedReader bufferedReaderRequestMasterServerResponse = MasterServerClient.requestMasterServerResponse(arrayList);
            String line = bufferedReaderRequestMasterServerResponse.readLine();
            if (line == null || !line.contains("CORRODINGGAMES")) {
                GameEngine.setKeyState("startUpdateOnMasterServer", "Error bad header returned from the master server: " + line);
                return;
            }
            String line2 = bufferedReaderRequestMasterServerResponse.readLine();
            if (!"GAME UPDATED".equals(line2)) {
                GameEngine.setKeyState("startUpdateOnMasterServer", "Update server response was:" + line2);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
