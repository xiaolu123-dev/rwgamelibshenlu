package com.corrodinggames.rts.gameFramework.e;

import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import com.corrodinggames.rts.gameFramework.utility.ag;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: com.corrodinggames.rts.gameFramework.e.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/e/g.class */
public class CacheManager {

    /* renamed from: a */
    public static boolean DEBUG = true;

    /* renamed from: a */
    public static final String getCharAsString(char c) {
        return String.valueOf((int) c);
    }

    /* renamed from: a */
    public static String encodeChar(String str, char c) {
        if (Utility.endsWithChar(str, c)) {
            str = Utility.readStreamToString(str, String.valueOf(c), "%" + getCharAsString(c));
        }
        return str;
    }

    /* renamed from: a */
    public static String encodeFileName(String str) {
        if (str == null) {
            return "null";
        }
        String strEncodeChar = encodeChar(encodeChar(encodeChar(encodeChar(encodeChar(encodeChar(encodeChar(encodeChar(encodeChar(encodeChar(encodeChar(Utility.readStreamToString(str, "%", "%%"), '/'), '\\'), ':'), '\"'), '\''), '|'), '?'), '*'), '<'), '>'), (char) 0);
        if (strEncodeChar.contains("/")) {
            throw new IllegalArgumentException();
        }
        if (strEncodeChar.contains("\\")) {
            throw new IllegalArgumentException();
        }
        return strEncodeChar;
    }

    /* renamed from: a */
    public static String getCachePath(String str, String str2, boolean z) {
        String str3 = FileHelper.getWorkingDirectory() + encodeFileName(str) + ".cachedata";
        if (z) {
            File file = new File(str3);
            if (!file.isDirectory() && !file.mkdirs()) {
                GameEngine.logInfo("Failed to create folder for:" + file.getAbsolutePath());
            }
        }
        return str3 + "/" + encodeFileName(str2);
    }

    /* renamed from: a */
    public static boolean saveToCache(String str, String str2, String str3) {
        try {
            return saveToCache(str, str2, new ByteArrayInputStream(str3.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static boolean saveToCache(String str, String str2, InputStream inputStream) throws IOException {
        try {
            String cachePath = getCachePath(str, str2, true);
            File file = new File(cachePath);
            File file2 = new File(cachePath + ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                Utility.copyStream(inputStream, fileOutputStream);
                fileOutputStream.close();
                if (!FileHelper.renameFile(file2, file)) {
                    GameEngine.getScaledValue("AddToCache: Failed to rename to final file: " + cachePath);
                    return false;
                }
                if (DEBUG) {
                    GameEngine.logInfo("Wrote cache file at: " + file.getAbsolutePath());
                    return true;
                }
                return true;
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static FileInputStream readFromCache(String str, String str2) {
        try {
            File file = new File(getCachePath(str, str2, false));
            if (!file.exists()) {
                return null;
            }
            file.setLastModified(System.currentTimeMillis());
            return new FileInputStream(file);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String readStringFromCache(String str, String str2) {
        FileInputStream fromCache = readFromCache(str, str2);
        if (fromCache == null) {
            return null;
        }
        return Utility.readStreamToString(fromCache);
    }

    /* renamed from: c */
    public static void deleteFromCache(String str, String str2) {
        String cachePath = getCachePath(str, str2, false);
        File file = new File(cachePath);
        if (file.exists() && !file.delete()) {
            GameEngine.getGameContext("Failed to delete: " + cachePath);
        }
    }

    /* renamed from: b */
    private static CachedInputStream openAssetCachedInternal(String str, String str2, String str3) {
        String[] strArrB;
        String str4 = str2 + ".data";
        String stringFromCache = readStringFromCache(str, str2 + ".meta");
        if (stringFromCache != null && (strArrB = al.b(stringFromCache, ":")) != null) {
            Long longOrNull = Utility.parseLongOrNull(strArrB[0]);
            long fileSize = FileHelper.getFileSize(str2);
            String str5 = strArrB[1];
            if (longOrNull == null) {
                if (DEBUG) {
                    GameEngine.logInfo("openAssetCached: Bad meta data for: " + str2);
                    return null;
                }
                return null;
            }
            if (longOrNull.longValue() != fileSize) {
                if (DEBUG) {
                    GameEngine.logInfo("openAssetCached: Stale timestamp for: " + str2 + " (" + longOrNull + "!=" + fileSize + ")");
                    return null;
                }
                return null;
            }
            if (str5.startsWith("null")) {
                if (DEBUG) {
                    GameEngine.logInfo("openAssetCached: Cache hit (null-type) for: " + str2 + " (" + longOrNull + "!=" + fileSize + ")");
                }
                return new CachedInputStream(null);
            }
            if (!str5.startsWith(str3)) {
                if (DEBUG) {
                    GameEngine.logInfo("openAssetCached: Unsupported type " + str5 + " for: " + str2 + " expected: " + str3);
                }
                return new CachedInputStream(null);
            }
            FileInputStream fromCache = readFromCache(str, str4);
            if (fromCache != null) {
                if (DEBUG) {
                    GameEngine.logInfo("openAssetCached: Cache hit for: " + str2);
                }
                return new CachedInputStream(fromCache);
            }
            if (DEBUG) {
                GameEngine.logInfo("openAssetCached: meta file but not data for: " + str2);
                return null;
            }
            return null;
        }
        return null;
    }

    /* renamed from: d */
    public static String[] listDirCached(String str, String str2) throws IOException {
        String str3;
        long fileSize;
        if (!ag.i(str2)) {
            return FileHelper.listFiles(str2);
        }
        String str4 = str2 + ".data";
        String str5 = str2 + ".meta";
        CachedInputStream cachedInputStreamOpenAssetCachedInternal = openAssetCachedInternal(str, str2, "list");
        if (cachedInputStreamOpenAssetCachedInternal != null) {
            if (cachedInputStreamOpenAssetCachedInternal.inputStream == null) {
                return null;
            }
            String streamToString = Utility.readStreamToString(cachedInputStreamOpenAssetCachedInternal.inputStream);
            cachedInputStreamOpenAssetCachedInternal.close();
            return al.e(streamToString);
        }
        String[] strArrListFiles = FileHelper.listFiles(str2);
        if (strArrListFiles != null) {
            if (DEBUG) {
                GameEngine.logInfo("listDirCached: Listing count: " + strArrListFiles.length);
            }
            str3 = "list";
            fileSize = FileHelper.getFileSize(str2);
            if (fileSize == 0) {
                if (DEBUG) {
                    GameEngine.logInfo("openAssetCached: Got 0 timestamp for: " + str2 + " cannot cache");
                }
                return strArrListFiles;
            }
            saveToCache(str, str4, al.a(strArrListFiles));
        } else {
            if (DEBUG) {
                GameEngine.logInfo("listDirCached: Null");
            }
            str3 = "null";
            fileSize = FileHelper.getFileSize(str2);
        }
        saveToCache(str, str5, fileSize + ":" + str3);
        return strArrListFiles;
    }

    /* renamed from: e */
    public static InputStream openAssetCached(String str, String str2) {
        String str3;
        long fileSize;
        String str4 = str2 + ".data";
        String str5 = str2 + ".meta";
        CachedInputStream cachedInputStreamOpenAssetCachedInternal = openAssetCachedInternal(str, str2, "data");
        if (cachedInputStreamOpenAssetCachedInternal != null) {
            return cachedInputStreamOpenAssetCachedInternal.inputStream;
        }
        if (DEBUG) {
            GameEngine.logInfo("openAssetCached: Cache miss for: " + str2);
        }
        AssetInputStream assetInputStreamOpenFileByPath = FileHelper.openFileByPath(str2);
        if (assetInputStreamOpenFileByPath != null) {
            if (DEBUG) {
                GameEngine.logInfo("openAssetCached: Reading: " + str2);
            }
            str3 = "data";
            fileSize = FileHelper.getFileSize(str2);
            if (fileSize == 0) {
                if (DEBUG) {
                    GameEngine.logInfo("openAssetCached: Got 0 timestamp for: " + str2 + " cannot cache");
                }
                return assetInputStreamOpenFileByPath;
            }
            if (!saveToCache(str, str4, assetInputStreamOpenFileByPath)) {
            }
        } else {
            if (DEBUG) {
                GameEngine.logInfo("openAssetCached: Got null for: " + str2);
            }
            str3 = "null";
            fileSize = FileHelper.getFileSize(str2);
        }
        saveToCache(str, str5, fileSize + ":" + str3);
        if (assetInputStreamOpenFileByPath == null) {
            return null;
        }
        try {
            assetInputStreamOpenFileByPath.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        FileInputStream fromCache = readFromCache(str, str4);
        if (fromCache == null) {
            GameEngine.getScaledValue("openAssetCached: Error. Failed to reopen cache: " + str2);
            return FileHelper.openFileByPath(str2);
        }
        return fromCache;
    }

    /* renamed from: f */
    public static boolean existsInCache(String str, String str2) throws IOException {
        InputStream inputStreamOpenAssetCached = openAssetCached(str, str2);
        if (inputStreamOpenAssetCached == null) {
            return false;
        }
        try {
            inputStreamOpenAssetCached.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return true;
        }
    }
}
