package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/ag.class */
public class ag extends IFileLoader {
    static HashMap a = new HashMap();

    public static void h(String str) {
        GameEngine.logInfo("Zip: " + str);
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: a */
    public boolean exists(String str) {
        if (str.endsWith(".rwmod") || str.endsWith(".rwmod/") || str.endsWith(".rwmod\\")) {
            return true;
        }
        ah ahVarD = d(str, true);
        if (ahVarD == null) {
            return false;
        }
        return ahVarD.c(l(str));
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: f */
    public String getLastModified(String str) {
        return str;
    }

    public static boolean i(String str) {
        if (str.contains(".rwmod/") || str.contains(".rwmod\\") || str.endsWith(".rwmod")) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: d */
    public boolean move(String str) {
        if (str.endsWith(".rwmod") || str.endsWith(".rwmod/") || str.endsWith(".rwmod\\")) {
            return true;
        }
        ah ahVarD = d(str, true);
        if (ahVarD == null) {
            return false;
        }
        return ahVarD.d(l(str));
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: e */
    public boolean createDirectory(String str) {
        h("createDirectory not supported in zip files: " + str);
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: b */
    public String[] listDir(String str) {
        ah ahVarD = d(str, true);
        if (ahVarD == null) {
            return null;
        }
        return ahVarD.e(l(str));
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: a */
    public long getSize(String str, boolean z) {
        ah ahVarD = d(str, z);
        if (ahVarD == null) {
            return -1L;
        }
        return ahVarD.h(l(str));
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: b */
    public AssetInputStream openAssetInputStream(String str, boolean z) {
        ah ahVarD = d(str, z);
        if (ahVarD == null) {
            return null;
        }
        return ahVarD.i(l(str));
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: g */
    public long getFullPath(String str) {
        String strJ = j(str);
        IFileLoader zipFileLoaderForPath = FileLoaderFactory.getZipFileLoaderForPath(strJ);
        if (zipFileLoaderForPath != null) {
            return zipFileLoaderForPath.getFullPath(strJ);
        }
        return new File(strJ).lastModified();
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: c */
    public OutputStream openOutputStream(String str, boolean z) {
        h("writableOutputSteam not supported in zip files: " + str);
        return null;
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: a */
    public boolean getRWFile(String str, String str2) {
        h("Rename not supported in zip files: " + str + " to " + str2);
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: c */
    public boolean delete(String str) {
        h("Delete not supported in zip files: " + str);
        return false;
    }

    public static String j(String str) {
        int iIndexOf = str.indexOf(".rwmod/");
        int iIndexOf2 = str.indexOf(".rwmod\\");
        if (iIndexOf2 != -1 && (iIndexOf2 < iIndexOf || iIndexOf == -1)) {
            iIndexOf = iIndexOf2;
        }
        if (iIndexOf == -1 && str.endsWith(".rwmod")) {
            iIndexOf = str.length() - ".rwmod".length();
        }
        if (iIndexOf == -1) {
            throw new RuntimeException("Could not find .rwmod in path: " + str);
        }
        return str.substring(0, iIndexOf + ".rwmod".length());
    }

    public static ah d(String str, boolean z) {
        ah ahVar;
        String strConvertAbstractPath;
        String strJ = j(str);
        synchronized (a) {
            ah ahVar2 = (ah) a.get(strJ);
            if (ahVar2 == null) {
                if (z) {
                    strConvertAbstractPath = strJ;
                } else {
                    strConvertAbstractPath = FileHelper.convertAbstractPath(strJ);
                }
                try {
                    try {
                        ahVar2 = new ah(strJ, strConvertAbstractPath);
                        a.put(strJ, ahVar2);
                    } catch (IOException e) {
                        h("Failed to open source zip: '" + strConvertAbstractPath + "'");
                        e.printStackTrace();
                        String str2 = "Failed to open zip, " + e.getMessage();
                        if (FileHelper.isDirectory(strJ)) {
                            h("isDirectory: " + strJ);
                            str2 = "Failed to open .rwmod file (Appears to be a directory!). Please remove .rwmod from any folder names.";
                        }
                        FileHelper.setWritePath(str2 + VariableScope.nullOrMissingString);
                        return null;
                    }
                } catch (IllegalArgumentException e2) {
                    h("Failed to open source zip: '" + strConvertAbstractPath + "'");
                    e2.printStackTrace();
                    FileHelper.setWritePath("Failed to open zip, " + e2.getMessage());
                    return null;
                }
            }
            ahVar = ahVar2;
        }
        return ahVar;
    }

    public static void e(String str, boolean z) {
        final String strJ = j(str);
        synchronized (a) {
            final ah ahVar = (ah) a.remove(strJ);
            if (ahVar != null) {
                GameEngine.logInfo("Closing zip file: " + strJ);
                new Thread(new Runnable() { // from class: com.corrodinggames.rts.gameFramework.utility.ag.1
                    @Override // java.lang.Runnable
                    public void run() throws InterruptedException, IOException {
                        try {
                            Thread.sleep(1500L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        GameEngine.logInfo("Running delayed close of zip: " + strJ);
                        ahVar.a();
                    }
                }).start();
            }
        }
    }

    public void k(String str) {
        e(str, false);
    }

    @Override // com.corrodinggames.rts.gameFramework.utility.IFileLoader
    /* renamed from: a */
    public void isDirect() {
    }

    public static String l(String str) {
        String strSubstring = str.substring(j(str).length());
        if (strSubstring.startsWith("/") || strSubstring.startsWith("\\")) {
            strSubstring = strSubstring.substring(1);
        }
        if (strSubstring.startsWith("/") || strSubstring.startsWith("\\")) {
            strSubstring = strSubstring.substring(1);
        }
        if (strSubstring.contains("\\")) {
            strSubstring = strSubstring.replace("\\", "/");
        }
        if (strSubstring.contains("..")) {
            String[] strArrSplitByChar = Utility.splitByChar(strSubstring, '/');
            ArrayList arrayList = new ArrayList(strArrSplitByChar.length);
            int i = 0;
            for (int length = strArrSplitByChar.length - 1; length >= 0; length--) {
                if (strArrSplitByChar[length].equals("..")) {
                    i++;
                } else if (i > 0) {
                    i--;
                } else {
                    arrayList.add(0, strArrSplitByChar[length]);
                }
            }
            if (i != 0) {
                h("getPathInZip: Backtracking attempt out of zip: " + strSubstring);
            }
            strSubstring = Utility.formatDate("/", arrayList);
        }
        return strSubstring;
    }
}
