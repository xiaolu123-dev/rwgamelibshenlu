package com.corrodinggames.rts.gameFramework.utility.a;

import android.content.Context;
import android.net.Uri;
import com.corrodinggames.rts.appFramework.AppFrameworkUtils;
import com.corrodinggames.rts.appFramework.common.SAFInterface;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/a/c.class */
class c {
    String a;
    Uri b;
    boolean c;
    HashMap d;
    HashMap e;
    boolean f;
    int g;
    final /* synthetic */ b h;

    public c(b bVar, String str, Uri uri, boolean z) {
        this.h = bVar;
        this.a = str;
        this.b = uri;
        this.c = z;
    }

    public HashMap a() {
        if (this.d == null || this.f || this.g != this.h.g) {
            synchronized (this) {
                if (this.d == null || this.f || this.g != this.h.g) {
                    a(AppFrameworkUtils.getContext());
                }
            }
        }
        return this.d;
    }

    public void a(Context context) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (this.c) {
            Iterator it = a.a.listWithDetails(context, this.b).iterator();
            while (it.hasNext()) {
                SAFInterface.FileRow fileRow = (SAFInterface.FileRow) it.next();
                Uri childUri = a.a.getChildUri(this.b, fileRow.id);
                String strReplace = fileRow.name;
                boolean z = fileRow.isDirectory;
                if (strReplace.contains("/")) {
                    a.h("Name contains symbols: " + strReplace);
                    strReplace = strReplace.replace("/", "_");
                }
                c cVar = new c(this.h, this.a + "/" + strReplace, childUri, z);
                map.put(strReplace, cVar);
                String lowerCase = strReplace.toLowerCase(Locale.ROOT);
                if (map2.get(lowerCase) == null) {
                    map2.put(lowerCase, cVar);
                }
            }
        }
        this.d = map;
        this.e = map2;
        this.f = false;
        this.g = this.h.g;
    }
}
