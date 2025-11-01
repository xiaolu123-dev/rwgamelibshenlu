package com.corrodinggames.rts.gameFramework.utility.a;

import android.content.Context;
import android.net.Uri;
import com.corrodinggames.rts.appFramework.AppFrameworkUtils;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/a/b.class */
class b {
    Uri a;
    Uri b;
    String c;
    boolean d;
    c e;
    boolean f = false;
    int g = 1;

    public b(Uri uri, boolean z) {
        this.a = uri;
        this.b = a.a.buildDocumentUriUsingTree(uri);
        this.c = a.a.getReadablePath(c(), uri);
        this.d = z;
        a.h("== new SafLink write:" + z + " ==");
        a.h("root:" + this.a);
        a.h("rootDocument:" + this.b);
        a.h("shownUrl:" + this.c);
        this.e = new c(this, VariableScope.nullOrMissingString, this.b, true);
    }

    public void a() {
        this.f = true;
        this.g++;
    }

    public void b() {
        a.h("== testRoot ==");
        a.a.listWithDetails(c(), this.b);
    }

    public Context c() {
        return AppFrameworkUtils.getContext();
    }

    public boolean a(String str) {
        boolean z = false;
        if ("mod-info.txt".equals(str)) {
            z = true;
        }
        if (z) {
            return a.a.exists(c(), f(str));
        }
        if (k(str) == null) {
            return false;
        }
        return true;
    }

    public AssetInputStream b(String str) {
        Uri uriF;
        boolean z = false;
        if ("mod-info.txt".equals(str)) {
            z = true;
        }
        if (!z) {
            c cVarK = k(str);
            if (cVarK == null) {
                return null;
            }
            uriF = cVarK.b;
        } else {
            uriF = f(str);
        }
        if (uriF == null) {
            return null;
        }
        try {
            InputStream inputStream = a.a.read(c(), uriF);
            if (inputStream == null) {
                return null;
            }
            return new AssetInputStream(inputStream, this.a + "/" + str);
        } catch (FileNotFoundException e) {
            a.j("openAssetSteam: " + e.getMessage() + " (file: " + str + ")");
            return null;
        } catch (IllegalArgumentException e2) {
            a.j("openAssetSteam: " + e2.getMessage() + " (file: " + str + ")");
            return null;
        }
    }

    public long c(String str) {
        Uri uriF = f(str);
        if (uriF == null) {
            a.h("getLastModified file missing: " + str);
            return 0L;
        }
        return a.a.getLastModified(c(), uriF);
    }

    public long d(String str) {
        Uri uriF = f(str);
        if (uriF == null) {
            a.h("getEntrySize file missing: " + str);
            return -1L;
        }
        return a.a.getFileSize(c(), uriF);
    }

    public OutputStream a(String str, boolean z) {
        a.i("writableOutputSteam:" + str);
        Uri uriF = f(str);
        if (uriF == null) {
            String name = new File(str).getName();
            Uri uriI = i(str);
            a.i("writableOutputSteam creating: " + name + " in " + uriI);
            if (uriI == null) {
                a.j("writableOutputSteam: Parent folder not found for: " + str);
                return null;
            }
            try {
                uriF = a.a.createFile(c(), uriI, VariableScope.nullOrMissingString, name);
                a.i("newFileUri: " + uriF);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                return null;
            }
        }
        String str2 = "w";
        if (z) {
            str2 = "wa";
        }
        try {
            OutputStream outputStreamWrite = a.a.write(c(), uriF, str2);
            a();
            return outputStreamWrite;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean e(String str) {
        if (!this.d) {
            a.j("deleteFile: Not open as writable");
            return false;
        }
        Uri uriF = f(str);
        if (uriF == null) {
            a.j("deleteFile: fileUri==null for:" + str);
            return false;
        }
        if (a.a.isDirectory(c(), uriF)) {
            throw new RuntimeException("Attempted to delete folder at: " + str + " url:" + uriF);
        }
        try {
            boolean zDeleteFile = a.a.deleteFile(c(), uriF);
            a();
            return zDeleteFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public boolean a(String str, String str2) {
        if (!this.d) {
            a.j("renameFile: Not open as writable");
            return false;
        }
        Uri uriF = f(str);
        if (uriF == null) {
            a.j("renameFile: fileUri==null for:" + str);
            return false;
        }
        String fileNameWithoutExtension = Utility.getFileNameWithoutExtension(str2);
        a.i("Rename: " + uriF + " to " + fileNameWithoutExtension);
        try {
            Uri uriRenameFile = a.a.renameFile(c(), uriF, fileNameWithoutExtension);
            a();
            return uriRenameFile != null;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Uri f(String str) {
        c cVarK = k(str);
        if (cVarK == null) {
            return null;
        }
        return cVarK.b;
    }

    public String[] g(String str) {
        c cVarK = k(str);
        if (cVarK == null || !cVarK.c) {
            return null;
        }
        HashMap mapA = cVarK.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = mapA.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public boolean h(String str) {
        if (str.equals("/") || str.equals(VariableScope.nullOrMissingString)) {
            return true;
        }
        c cVarK = k(str);
        if (cVarK == null) {
            return false;
        }
        return cVarK.c;
    }

    public Uri i(String str) {
        String parent = new File(str).getParent();
        if (parent == null) {
            parent = VariableScope.nullOrMissingString;
        }
        Uri uriF = f(parent);
        if (uriF == null) {
            a.j("createDirectory: Parent folder: " + parent + " not found");
        }
        return uriF;
    }

    public boolean j(String str) {
        String name = new File(str).getName();
        Uri uriI = i(str);
        if (uriI == null) {
            return false;
        }
        Uri uriCreateDirectory = a.a.createDirectory(c(), uriI, name);
        a();
        return uriCreateDirectory != null;
    }

    private c k(String str) {
        return l(str);
    }

    private c l(String str) {
        String[] strArrSplit = str.split("\\\\|\\/");
        c cVar = this.e;
        for (String str2 : strArrSplit) {
            if (!str2.trim().equals(VariableScope.nullOrMissingString)) {
                try {
                    c cVar2 = (c) cVar.a().get(str2);
                    if (cVar2 != null) {
                        cVar = cVar2;
                    } else {
                        c cVar3 = (c) cVar.e.get(str2.toLowerCase(Locale.ROOT));
                        if (cVar3 != null) {
                            cVar = cVar3;
                        } else {
                            a.i("child null for: " + str);
                            a.i("element: " + str2);
                            return null;
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        return cVar;
    }
}
