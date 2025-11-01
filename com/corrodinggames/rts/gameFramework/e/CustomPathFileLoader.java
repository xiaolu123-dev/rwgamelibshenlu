package com.corrodinggames.rts.gameFramework.e;

/* renamed from: com.corrodinggames.rts.gameFramework.e.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/e/d.class */
public class CustomPathFileLoader extends FileLoader {

    /* renamed from: g */
    String dirPath;

    /* renamed from: h */
    String name;

    /* renamed from: i */
    String mapPath;

    public CustomPathFileLoader(String str, String str2) {
        this.dirPath = str;
        this.name = str2;
        if (!this.dirPath.endsWith("/") && !this.dirPath.endsWith("\\")) {
            this.dirPath += "/";
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.e.FileLoader
    /* renamed from: b */
    public String getPath() {
        return this.dirPath;
    }

    @Override // com.corrodinggames.rts.gameFramework.e.FileLoader
    /* renamed from: d */
    public String getName() {
        return this.name;
    }

    @Override // com.corrodinggames.rts.gameFramework.e.FileLoader
    /* renamed from: e */
    public boolean isZip() {
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.e.FileLoader
    /* renamed from: e */
    public String getFileName(String str) {
        String fileName = super.getFileName(str);
        if (this.mapPath != null && fileName != null && fileName.startsWith(this.dirPath)) {
            String strSubstring = fileName.substring(this.dirPath.length());
            if (strSubstring.startsWith("/") || strSubstring.startsWith("\\")) {
                strSubstring = strSubstring.substring(1);
            }
            fileName = this.mapPath + strSubstring;
        }
        return fileName;
    }
}
