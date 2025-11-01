package com.corrodinggames.rts.gameFramework.j;

import java.io.BufferedReader;

/* renamed from: com.corrodinggames.rts.gameFramework.j.s */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/s.class */
abstract class ServerResponseHandler {

    /* renamed from: d */
    String errorOrResponseText;

    /* renamed from: e */
    boolean parsedSuccessfully;

    /* renamed from: f */
    int pendingRequests;

    /* renamed from: a */
    abstract void handleServerListResponse(BufferedReader bufferedReader, int i, String str);

    /* renamed from: a */
    abstract void onComplete();

    ServerResponseHandler() {
    }
}
