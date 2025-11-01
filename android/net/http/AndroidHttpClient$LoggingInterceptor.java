package android.net.http;

import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* renamed from: android.net.http.a */
/* loaded from: game-lib.jar:android/net/http/a.class */
class AndroidHttpClient$LoggingInterceptor implements HttpRequestInterceptor {

    /* renamed from: a */
    final /* synthetic */ AndroidHttpClient this$0;

    private AndroidHttpClient$LoggingInterceptor(AndroidHttpClient androidHttpClient) {
        this.this$0 = androidHttpClient;
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) {
        AndroidHttpClient$LoggingConfiguration androidHttpClient$LoggingConfiguration = this.this$0.f;
        if (androidHttpClient$LoggingConfiguration != null && androidHttpClient$LoggingConfiguration.isLoggable() && (httpRequest instanceof HttpUriRequest)) {
            androidHttpClient$LoggingConfiguration.println(AndroidHttpClient.b((HttpUriRequest) httpRequest, false));
        }
    }
}
