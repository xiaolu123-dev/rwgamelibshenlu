package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import java.io.BufferedReader;
import java.net.UnknownHostException;
import java.util.List;

/* renamed from: com.corrodinggames.rts.gameFramework.j.u */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/u.class */
class MasterServerRequestTask implements Runnable {

    /* renamed from: a */
    int requestIndex;

    /* renamed from: b */
    List params;

    /* renamed from: c */
    ServerResponseHandler responseHandler;

    /* renamed from: d */
    String baseUrl;

    /* renamed from: e */
    boolean usePost;

    public MasterServerRequestTask(List list, ServerResponseHandler serverResponseHandler, String str, boolean z, int i) {
        this.requestIndex = i;
        this.params = list;
        this.responseHandler = serverResponseHandler;
        this.baseUrl = str;
        this.usePost = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            if (MasterServerClient.ENABLE_STATUS_LOGGING) {
                GameEngine.setKeyState("LoadFromMasterServer", this.requestIndex + ": Started doSingleRequest");
            }
            BufferedReader bufferedReader = MasterServerClient.doSingleRequest(this.params, this.baseUrl, this.usePost).bufferedReader;
            if (MasterServerClient.ENABLE_STATUS_LOGGING) {
                GameEngine.setKeyState("LoadFromMasterServer", this.requestIndex + ": Ended doSingleRequest");
            }
            this.responseHandler.handleServerListResponse(bufferedReader, this.requestIndex, this.baseUrl);
        } catch (Exception e) {
            e.printStackTrace();
            String strAreEqual = Utility.areEqual(e, true);
            if (e instanceof UnknownHostException) {
                strAreEqual = "DNS lookup failed, check your internet connection";
            }
            if (strAreEqual != null && strAreEqual.contains("Cleartext HTTP traffic")) {
                strAreEqual = strAreEqual + " ( Broken apk file? - " + gameEngine.getTeamColorEnemy() + ")";
            }
            this.responseHandler.errorOrResponseText = "#" + this.requestIndex + ": " + strAreEqual;
            GameEngine.logInfo("Error getting game list from server #" + this.requestIndex);
            if (gameEngine.getTeamColorPlayerWithAlpha3()) {
                gameEngine.runOnMainThread("Error getting game list from server #" + this.requestIndex, 1);
            }
        }
        synchronized (this.responseHandler) {
            this.responseHandler.pendingRequests--;
            if (this.responseHandler.pendingRequests == 0) {
                this.responseHandler.onComplete();
            }
        }
    }
}
