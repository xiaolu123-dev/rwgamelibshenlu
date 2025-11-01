package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.appFramework.ServerListActivity;
import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.corrodinggames.rts.gameFramework.j.p */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/p.class */
class GetOwnInfoRunnable implements Runnable {
    GetOwnInfoRunnable() {
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        GameEngine.clearTempDirectory();
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.setKeyState("GetOwnInfoRunnable", "Starting getOwnInfoFromMasterServer");
        try {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new BasicNameValuePair("action", "self_info"));
            MasterServerClient.addParam(arrayList, "port", Integer.toString(gameEngine.networkEngine.m));
            MasterServerClient.addParam(arrayList, "id", gameEngine.networkEngine.aS);
            MasterServerAuth.instance.addTokenHashParam(gameEngine.networkEngine.aS, arrayList);
            MasterServerAuth.instance.addOptionalTokenHashParam(gameEngine.networkEngine.aS, arrayList);
            BufferedReader bufferedReaderRequestMasterServerResponse = MasterServerClient.requestMasterServerResponse(arrayList);
            String line = bufferedReaderRequestMasterServerResponse.readLine();
            if (line == null || !line.contains("CORRODINGGAMES")) {
                GameEngine.setKeyState("GetOwnInfoRunnable", "Error bad header returned from the master server: " + line);
                return;
            }
            while (true) {
                String line2 = bufferedReaderRequestMasterServerResponse.readLine();
                if (line2 != null) {
                    String[] strArrSplit = line2.split(",");
                    if (strArrSplit.length <= 1) {
                        GameEngine.setKeyState("GetOwnInfoRunnable", "columns.length too short at:" + strArrSplit.length);
                    } else {
                        String str = strArrSplit[0];
                        String str2 = strArrSplit[1];
                        try {
                            GameEngine.setKeyState("GetOwnInfoRunnable", "got info");
                            gameEngine.networkEngine.a(true, str, Boolean.valueOf(Boolean.parseBoolean(str2)));
                        } catch (NumberFormatException e) {
                            GameEngine.setKeyState("GetOwnInfoRunnable", "failed to load server");
                            e.printStackTrace();
                        }
                    }
                } else {
                    ServerListActivity.refreshUI();
                    GameEngine.setKeyState("GetOwnInfoRunnable", "Completed load from master server without error");
                    return;
                }
            }
        } catch (ClientProtocolException e2) {
            gameEngine.networkEngine.a(false, (String) null, (Boolean) null);
            e2.printStackTrace();
        } catch (IOException e3) {
            gameEngine.networkEngine.a(false, (String) null, (Boolean) null);
            e3.printStackTrace();
        } catch (Exception e4) {
            gameEngine.networkEngine.a(false, (String) null, (Boolean) null);
            GameEngine.setPaintColor("GetOwnInfoRunnable Failed", e4);
        }
    }
}
