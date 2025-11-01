package com.corrodinggames.rts.gameFramework.j;

/* renamed from: com.corrodinggames.rts.gameFramework.j.w */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/w.class */
public class ConnectionResult {

    /* renamed from: a */
    public String resolvedAddress;

    /* renamed from: b */
    public String errorMessage;

    /* renamed from: c */
    public ConnectionErrorType errorType;

    /* renamed from: a */
    public void setResolvedAddress(String str) {
        this.resolvedAddress = str;
    }

    /* renamed from: a */
    public void setError(String str, ConnectionErrorType connectionErrorType, Exception exc) {
        this.errorMessage = str;
        this.errorType = connectionErrorType;
    }
}
