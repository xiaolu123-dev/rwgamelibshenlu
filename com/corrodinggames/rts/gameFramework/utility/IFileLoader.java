package com.corrodinggames.rts.gameFramework.utility;

import java.io.OutputStream;

/* renamed from: com.corrodinggames.rts.gameFramework.utility.af */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/af.class */
public abstract class IFileLoader {
    /* renamed from: a */
    public abstract boolean exists(String str);

    /* renamed from: b */
    public abstract String[] listDir(String str);

    /* renamed from: a */
    public abstract long getSize(String str, boolean z);

    /* renamed from: b */
    public abstract AssetInputStream openAssetInputStream(String str, boolean z);

    /* renamed from: c */
    public abstract OutputStream openOutputStream(String str, boolean z);

    /* renamed from: a */
    public abstract boolean getRWFile(String str, String str2);

    /* renamed from: c */
    public abstract boolean delete(String str);

    /* renamed from: d */
    public abstract boolean move(String str);

    /* renamed from: e */
    public abstract boolean createDirectory(String str);

    /* renamed from: a */
    public abstract void isDirect();

    /* renamed from: f */
    public abstract String getLastModified(String str);

    /* renamed from: g */
    public abstract long getFullPath(String str);
}
