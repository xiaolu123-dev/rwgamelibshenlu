package com.corrodinggames.rts.gameFramework.e;

import android.content.Context;
import android.os.Build;
import com.corrodinggames.rts.appFramework.AppFrameworkUtils;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.corrodinggames.rts.gameFramework.e.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/e/a.class */
public class FileHelper {

    /* renamed from: a */
    public static final FileLoader defaultFileLoader = new FileLoader();

    /* renamed from: b */
    public static FileLoader activeFileLoader = defaultFileLoader;

    /* renamed from: c */
    public static Boolean useStorageApi;

    /* renamed from: d */
    public static String overriddenExternalPath;

    /* renamed from: e */
    public static String loadError;

    /* renamed from: a */
    protected static String getInternalPath() {
        File fileB = AppFrameworkUtils.getContext().b(null);
        if (fileB != null) {
            return fileB.getAbsolutePath();
        }
        GameEngine.getScaledValue("Failed to get an internal path.");
        return null;
    }

    /* renamed from: b */
    public static void initialize() {
        loadError = null;
        if (GameEngine.isDesktopVersion()) {
            if (Build.VERSION.SDK_INT < 19) {
                loadError = "Android version too old for new file system support";
                GameEngine.logInfo("FileLoader: SDK too old, not changing FileLoader");
                return;
            }
            int i = GameEngine.getInstance().settingsEngine.storageType;
            GameEngine.logInfo("FileLoader: storageBehaviour:" + i);
            FileLoader fileLoaderCreateFileLoader = createFileLoader(i);
            GameEngine.logInfo("Using file loader: " + fileLoaderCreateFileLoader.getName());
            activeFileLoader = fileLoaderCreateFileLoader;
        }
    }

    /* renamed from: a */
    public static boolean isManagedPath(String str) {
        return activeFileLoader.isSaf(str);
    }

    /* renamed from: a */
    public static FileAccessFlags getFileAccessFlags(boolean z) {
        FileAccessFlags fileAccessFlags = new FileAccessFlags();
        if (!GameEngine.isDesktopVersion()) {
            fileAccessFlags.useSaf = false;
            fileAccessFlags.useDirectAccess = true;
            return fileAccessFlags;
        }
        if (Build.VERSION.SDK_INT < 19) {
            fileAccessFlags.useSaf = false;
            fileAccessFlags.useDirectAccess = true;
            return fileAccessFlags;
        }
        fileAccessFlags.useSaf = true;
        fileAccessFlags.useOverriddenExternalPath = false;
        if (overriddenExternalPath != null) {
            fileAccessFlags.useOverriddenExternalPath = true;
        }
        if (useStorageApi != null && !useStorageApi.booleanValue()) {
            fileAccessFlags.useDirectAccess = true;
            fileAccessFlags.useSaf = false;
            fileAccessFlags.useOverriddenExternalPath = false;
        }
        if (Build.VERSION.SDK_INT <= 28 && useStorageApi == null) {
            GameEngine.getScaledValue("FileLoader using direct external access due to sdk: " + Build.VERSION.SDK_INT);
            fileAccessFlags.useDirectAccess = true;
            fileAccessFlags.useSaf = false;
            fileAccessFlags.useOverriddenExternalPath = false;
        }
        return fileAccessFlags;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [com.corrodinggames.rts.gameFramework.e.c] */
    /* renamed from: a */
    public static FileLoader createFileLoader(int i) {
        CustomPathFileLoader customPathFileLoader;
        MergedFileLoader mergedFileLoader;
        if (!GameEngine.isDesktopVersion()) {
            return new FileLoader();
        }
        if (Build.VERSION.SDK_INT >= 19) {
            String internalPath = getInternalPath();
            CustomPathFileLoader customPathFileLoader2 = null;
            if (internalPath == null) {
                loadError = "Failed to get internal app path (is it unmounted?).";
                i = 3;
            } else {
                customPathFileLoader2 = new CustomPathFileLoader(internalPath, "internal");
                customPathFileLoader2.mapPath = "Internal: ";
            }
            FileAccessFlags fileAccessFlags = getFileAccessFlags(false);
            if (!fileAccessFlags.useOverriddenExternalPath) {
                if (!fileAccessFlags.useDirectAccess) {
                    GameEngine.getScaledValue("Not using direct external backend: As direct reads will cause problems");
                    customPathFileLoader = null;
                    i = 0;
                } else {
                    GameEngine.getScaledValue("FileLoader using direct external file access! SDK:" + Build.VERSION.SDK_INT);
                    customPathFileLoader = new FileLoader();
                }
            } else {
                GameEngine.logInfo("FileLoader using overriddenExternalPath:" + overriddenExternalPath);
                customPathFileLoader = new CustomPathFileLoader(overriddenExternalPath, "external");
            }
            NullFileLoader nullFileLoader = new NullFileLoader();
            if (i != 3 && customPathFileLoader2 == null) {
                GameEngine.getScaledValue("No available file backends!!");
                return nullFileLoader;
            }
            if (i == 1) {
                mergedFileLoader = new MergedFileLoader(customPathFileLoader2, "[INTERNAL-PATH]/", customPathFileLoader, "[EXTERNAL-PATH]/");
            } else if (i == 2) {
                mergedFileLoader = new MergedFileLoader(customPathFileLoader, "[EXTERNAL-PATH]/", customPathFileLoader2, "[INTERNAL-PATH]/");
            } else if (i == 3) {
                mergedFileLoader = new MergedFileLoader(customPathFileLoader, "[EXTERNAL-PATH]/", nullFileLoader, "[NULL-PATH]/");
            } else {
                mergedFileLoader = new MergedFileLoader(customPathFileLoader2, "[INTERNAL-PATH]/", nullFileLoader, "[NULL-PATH]/");
            }
            mergedFileLoader.fileLoader2.disableAssets = true;
            return mergedFileLoader;
        }
        GameEngine.logInfo("FileLoader: SDK too old, not changing FileLoader");
        return new FileLoader();
    }

    /* renamed from: c */
    public static String getReadPath() {
        return activeFileLoader.getLastError();
    }

    /* renamed from: b */
    public static void setWritePath(String str) {
        activeFileLoader.setLastError(str);
    }

    /* renamed from: a */
    public static String findFileWithExtension(String str, String str2) {
        return activeFileLoader.findFileExtension(str, str2);
    }

    /* renamed from: c */
    public static boolean isAbstractPath(String str) {
        return activeFileLoader.isAbstractPath(str);
    }

    /* renamed from: d */
    public static String getFileName(String str) {
        return activeFileLoader.getFileName(str);
    }

    /* renamed from: e */
    public static String convertAbstractPath(String str) {
        return activeFileLoader.convertAbstractPath(str);
    }

    /* renamed from: f */
    public static boolean isDirectoryNonZip(String str) {
        return activeFileLoader.isDirectory(str, false);
    }

    /* renamed from: g */
    public static boolean isDirectory(String str) {
        return activeFileLoader.isDirectory(str, true);
    }

    /* renamed from: h */
    public static String[] listFiles(String str) {
        return activeFileLoader.listDir(str, false);
    }

    /* renamed from: a */
    public static String[] listFilesRecursive(String str, boolean z) {
        return activeFileLoader.listDir(str, z);
    }

    /* renamed from: i */
    public static boolean fileExists(String str) {
        return activeFileLoader.fileExists(str);
    }

    /* renamed from: j */
    public static AssetInputStream openAsset(String str) {
        return activeFileLoader.openAsset(str);
    }

    /* renamed from: a */
    public static AssetInputStream openFile(File file) {
        return activeFileLoader.openAssetSteam(file.getAbsolutePath());
    }

    /* renamed from: k */
    public static AssetInputStream openFileByPath(String str) {
        return activeFileLoader.openAssetSteam(str);
    }

    /* renamed from: a */
    public static OutputStream openOutputStream(File file, boolean z) {
        return activeFileLoader.openOutputStream(file.getAbsolutePath(), z);
    }

    /* renamed from: b */
    public static OutputStream openOutputStreamByPath(String str, boolean z) {
        return activeFileLoader.openOutputStream(str, z);
    }

    /* renamed from: l */
    public static boolean deleteFile(String str) {
        return activeFileLoader.createDirectory(str);
    }

    /* renamed from: d */
    public static String getExternalStoragePath() {
        return activeFileLoader.getPath();
    }

    /* renamed from: e */
    public static String getWorkingDirectory() {
        return activeFileLoader.getCachePath();
    }

    /* renamed from: m */
    public static long getFileSize(String str) {
        return activeFileLoader.getLastModified(str);
    }

    /* renamed from: a */
    public static File createTempFile(String str, String str2, boolean z) {
        return activeFileLoader.getRWFile(str, str2, z);
    }

    /* renamed from: a */
    public static boolean renameFile(File file, File file2) {
        if (GameEngine.isPCVersion() && file2.exists()) {
            file2.delete();
        }
        if (!file.renameTo(file2)) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public static boolean renameFileInternal(File file, File file2) {
        return activeFileLoader.renameFile(file, file2);
    }

    /* renamed from: b */
    public static boolean deleteDirectory(File file) {
        return activeFileLoader.deleteFile(file);
    }

    /* renamed from: n */
    public static String getAbsolutePath(String str) {
        return activeFileLoader.getStorageTypeForPath(str);
    }

    /* renamed from: f */
    public static boolean isZip() {
        return activeFileLoader.isZip();
    }

    /* renamed from: o */
    public static String mapPath(String str) {
        return activeFileLoader.fixPath(str);
    }

    /* renamed from: p */
    public static String getSourcePath(String str) {
        return activeFileLoader.addTag1Prefix(str);
    }

    /* renamed from: a */
    public static File createTempFileInContext(Context context, String str, String str2) throws IOException {
        try {
            return File.createTempFile(str, str2, context.i());
        } catch (IOException e) {
            try {
                return File.createTempFile(str, str2, context.j());
            } catch (IOException e2) {
                e.printStackTrace();
                throw e2;
            }
        }
    }

    /* renamed from: c */
    public static void scanFile(File file) {
        activeFileLoader.scanFile(file);
    }
}
