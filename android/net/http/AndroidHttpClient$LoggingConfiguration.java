package android.net.http;

import android.util.Log;

/* renamed from: android.net.http.b */
/* loaded from: game-lib.jar:android/net/http/b.class */
class AndroidHttpClient$LoggingConfiguration {

    /* renamed from: a */
    private final String tag;

    /* renamed from: b */
    private final int level;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean isLoggable() {
        return Log.isLoggable(this.tag, this.level);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void println(String str) {
        Log.a(this.level, this.tag, str);
    }
}
