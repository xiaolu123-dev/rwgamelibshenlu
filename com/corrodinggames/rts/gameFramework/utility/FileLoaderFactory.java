package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.gameFramework.utility.ae */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/ae.class */
public class FileLoaderFactory {

    /* renamed from: a */
    static Object zipFileLoaderLock = new Object();

    /* renamed from: b */
    static ag modFileLoader = new ag();

    /* renamed from: c */
    static IFileLoader zipFileLoader;

    /* renamed from: a */
    public static boolean isZipFSEnabled() {
        if (GameEngine.isDesktopVersion()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static IFileLoader getFileLoaderForPath(String str) {
        if (ag.i(str)) {
            return modFileLoader;
        }
        if (isZipFSEnabled() && com.corrodinggames.rts.gameFramework.utility.a.a.l(str)) {
            if (zipFileLoader == null) {
                synchronized (zipFileLoaderLock) {
                    if (zipFileLoader == null) {
                        zipFileLoader = new com.corrodinggames.rts.gameFramework.utility.a.a();
                    }
                }
            }
            return zipFileLoader;
        }
        return null;
    }

    /* renamed from: b */
    public static IFileLoader getZipFileLoaderForPath(String str) {
        if (isZipFSEnabled() && com.corrodinggames.rts.gameFramework.utility.a.a.l(str)) {
            if (zipFileLoader == null) {
                synchronized (zipFileLoaderLock) {
                    if (zipFileLoader == null) {
                        zipFileLoader = new com.corrodinggames.rts.gameFramework.utility.a.a();
                    }
                }
            }
            return zipFileLoader;
        }
        return null;
    }

    /* renamed from: c */
    public static void closeModFile(String str) {
        if (modFileLoader != null && ag.i(str)) {
            modFileLoader.k(str);
        }
    }

    /* renamed from: b */
    public static void closeAll() {
        if (modFileLoader != null) {
            modFileLoader.isDirect();
        }
        if (zipFileLoader != null) {
            zipFileLoader.isDirect();
        }
    }
}
