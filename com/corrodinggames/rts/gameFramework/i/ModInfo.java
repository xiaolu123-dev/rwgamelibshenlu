package com.corrodinggames.rts.gameFramework.i;

import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.e.CacheManager;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.i.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/i/b.class */
public class ModInfo implements Comparable {

    /* renamed from: a */
    public int id;

    /* renamed from: c */
    public String dirName;

    /* renamed from: d */
    public String shortName;

    /* renamed from: e */
    public String uuid;

    /* renamed from: f */
    public boolean disabled;

    /* renamed from: g */
    public boolean wasDisabled;

    /* renamed from: h */
    public boolean selectionChanged;

    /* renamed from: i */
    public boolean foundInSettings;

    /* renamed from: j */
    public boolean isArchive;

    /* renamed from: k */
    public long steamId;

    /* renamed from: l */
    boolean found;

    /* renamed from: m */
    public boolean isCoreMod;

    /* renamed from: n */
    public String slowExternalPath;

    /* renamed from: o */
    public String storageDescription;

    /* renamed from: p */
    public String path;

    /* renamed from: q */
    public String sourceFolder;

    /* renamed from: r */
    public boolean dataRefreshed;

    /* renamed from: s */
    public String title;

    /* renamed from: t */
    public String name;

    /* renamed from: u */
    public String description;

    /* renamed from: v */
    public String minVersion;

    /* renamed from: w */
    public int customUnitCount;

    /* renamed from: x */
    public int modIndex;

    /* renamed from: y */
    public boolean isFromSteam;

    /* renamed from: z */
    public boolean isBuiltIn;

    /* renamed from: A */
    public boolean isEnabledAndNotHidden = false;

    /* renamed from: B */
    public boolean canBeDisabled = true;

    /* renamed from: C */
    public boolean disabledOrNotLoaded;

    /* renamed from: D */
    public boolean hasError;

    /* renamed from: E */
    public int imageMemory;

    /* renamed from: F */
    public int soundMemory;

    /* renamed from: G */
    public long totalImageMemory;

    /* renamed from: H */
    public long totalSoundMemory;

    /* renamed from: I */
    public int imageCount;

    /* renamed from: J */
    public int soundCount;

    /* renamed from: L */
    public int mapsCount;

    /* renamed from: M */
    public String musicFolder;

    /* renamed from: N */
    public boolean playMusicExclusively;

    /* renamed from: O */
    public boolean addToNormalPlaylist;

    /* renamed from: P */
    public int hasImages;

    /* renamed from: Q */
    ArrayList unitBlueprints;

    /* renamed from: R */
    public String firstError;

    /* renamed from: S */
    public String firstWarning;

    /* renamed from: T */
    public String otherErrors;

    /* renamed from: U */
    public ArrayList warnings;

    /* renamed from: V */
    public ArrayList errors;

    /* renamed from: b */
    public static int nextId = 1;

    /* renamed from: K */
    public static int musicCount = 1;

    public ModInfo() {
        int i = musicCount;
        musicCount = i + 1;
        this.mapsCount = i;
        this.unitBlueprints = new ArrayList();
        this.warnings = new ArrayList();
        this.errors = new ArrayList();
        this.id = nextId;
        nextId++;
    }

    /* renamed from: a */
    public String getDisplayTitle() {
        if (this.title != null) {
            return this.title;
        }
        if (this.name != null) {
            return this.name;
        }
        return this.dirName;
    }

    /* renamed from: b */
    public String getPaddedTitle() {
        return Utility.padLeft(getDisplayTitle(), 25);
    }

    /* renamed from: c */
    public String getPaddedTitle40() {
        return Utility.padLeft(getDisplayTitle(), 40);
    }

    /* renamed from: d */
    public int getMapCount() {
        return this.mapsCount;
    }

    /* renamed from: e */
    public String getDescription() {
        return getFullDescription();
    }

    /* renamed from: f */
    public String getFullDescription() {
        String str = VariableScope.nullOrMissingString;
        if (this.description != null) {
            str = str + this.description;
        }
        String str2 = "RAM:" + getMemoryUsageString();
        if (this.slowExternalPath != null) {
            str2 = str2 + " Storage: slow external unpacked";
        }
        if (GameEngine.isDesktopVersion() && this.sourceFolder != null && FileHelper.isManagedPath(this.sourceFolder) && !this.isArchive) {
            str2 = str2 + " Warning: slow external storage";
        }
        return str + "\n (" + str2 + ")";
    }

    /* renamed from: g */
    public String getSourceFolder() {
        if (this.isFromSteam) {
            return this.sourceFolder;
        }
        return FileHelper.convertAbstractPath(this.sourceFolder);
    }

    /* renamed from: h */
    public String getPath() {
        if (this.isFromSteam) {
            return this.path;
        }
        return FileHelper.convertAbstractPath(this.path);
    }

    /* renamed from: i */
    public String getAbsolutePath() {
        return new File(getSourceFolder()).getAbsolutePath();
    }

    /* renamed from: j */
    public String getSourceFolderRaw() {
        return this.sourceFolder;
    }

    /* renamed from: k */
    public String getCanonicalPath() {
        return new File(getSourceFolder()).getCanonicalPath();
    }

    /* renamed from: l */
    public String getErrorsAndWarnings() {
        String str = this.firstWarning;
        if (this.otherErrors != null) {
            if (str == null) {
                str = VariableScope.nullOrMissingString;
            }
            str = str + this.otherErrors;
        }
        if (str == null && this.warnings.size() > 0) {
            str = VariableScope.nullOrMissingString;
            int i = 0;
            int i2 = 0;
            Iterator it = this.warnings.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (i2 <= 2) {
                    if (str == null) {
                        str = str2;
                    } else {
                        str = str + "\n" + str2;
                    }
                } else {
                    i++;
                }
                i2++;
            }
            if (i > 0) {
                str = str + "\n" + i + " more warnings...";
            }
        }
        if ((!this.disabledOrNotLoaded || str != null) && !this.hasError && str == null) {
            if (str == null) {
                str = VariableScope.nullOrMissingString;
            }
            str = str + "Not yet loaded, reload needed";
        }
        return str;
    }

    /* renamed from: m */
    public boolean isEnabled() {
        return !this.disabled && this.firstError == null;
    }

    /* renamed from: a */
    public void addError(String str) {
        GameEngine.getScaledValue("Adding error for mod: " + getPaddedTitle() + (isEnabled() ? VariableScope.nullOrMissingString : "(disabled)") + ": " + str);
        if (this.firstError == null) {
            if (!this.disabled) {
                GameEngine gameEngine = GameEngine.getInstance();
                String str2 = str;
                if (str2 != null && (!str2.contains(getDisplayTitle()) || str2.contains(getPaddedTitle()))) {
                    str2 = "Error loading mod '" + getPaddedTitle() + "': " + str2;
                }
                int modCountByPaddedTitle = gameEngine.modManager.getModCountByPaddedTitle(getPaddedTitle());
                if (modCountByPaddedTitle > 1) {
                    str2 = str2 + " (NOTE: You have " + modCountByPaddedTitle + " mods with the same title: '" + getPaddedTitle() + "' this might make debugging tricky)";
                }
                gameEngine.getTeamColorShared(str2);
            }
            GameEngine.logInfo("Disabling mod due to error: " + getPaddedTitle() + " path:" + getAbsolutePath());
            this.firstError = str;
        }
        this.errors.add(str);
    }

    /* renamed from: b */
    public void addWarning(String str) {
        if (this.warnings.contains(str)) {
            return;
        }
        this.warnings.add(str);
    }

    /* renamed from: a */
    public String findModInfoFile(String str, int i) {
        String[] strArrListFiles;
        String strFindModInfoFile;
        if (i > 4 || (strArrListFiles = FileHelper.listFiles(str)) == null) {
            return null;
        }
        for (String str2 : strArrListFiles) {
            if (str2.equalsIgnoreCase("mod-info.txt")) {
                return str + "/mod-info.txt";
            }
        }
        if (strArrListFiles.length > 5) {
            return null;
        }
        for (String str3 : strArrListFiles) {
            String str4 = str + "/" + str3;
            if (FileHelper.isDirectoryNonZip(str4) && (strFindModInfoFile = findModInfoFile(str4, i + 1)) != null) {
                return strFindModInfoFile;
            }
        }
        return null;
    }

    /* renamed from: n */
    public void fixSourceFolder() {
        if (GameEngine.getInstance().isSomethingEnabled()) {
            GameEngine.logInfo("SAFE MODE: skipping setSourceFolder");
            return;
        }
        if (!CacheManager.existsInCache("mods-info", this.sourceFolder + "/mod-info.txt")) {
            String str = this.sourceFolder;
            if (str == null) {
                GameEngine.logInfo("setSourceFolder: sourceFolder==null");
                return;
            }
            String[] strArrListDirCached = CacheManager.listDirCached("mods-dir-search", str);
            if (strArrListDirCached != null && strArrListDirCached.length == 1) {
                String str2 = str + "/" + strArrListDirCached[0];
                String str3 = str2 + "/mod-info.txt";
                if (FileHelper.isDirectoryNonZip(str2) && FileHelper.fileExists(str3)) {
                    GameEngine.logInfo("Changing mod sourceFolder to:" + str2);
                    this.sourceFolder = str2;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v61, types: [java.io.InputStream] */
    /* renamed from: o */
    public IniFile getModInfoFile() {
        AssetInputStream assetInputStreamOpenFileByPath;
        String strFindModInfoFile;
        if (this.sourceFolder == null) {
            GameEngine.logInfo("No source yet for mod: " + this.dirName);
            return null;
        }
        String str = this.sourceFolder + "/mod-info.txt";
        try {
            if (this.isArchive) {
                assetInputStreamOpenFileByPath = CacheManager.openAssetCached("mods-info", str);
            } else {
                assetInputStreamOpenFileByPath = FileHelper.openFileByPath(str);
            }
            if (assetInputStreamOpenFileByPath == null && (strFindModInfoFile = findModInfoFile(this.sourceFolder, 1)) != null) {
                AssetInputStream assetInputStreamOpenFileByPath2 = FileHelper.openFileByPath(str);
                if (assetInputStreamOpenFileByPath2 != null) {
                    GameEngine.setTeamChat("mod-info.txt cache seems to be invalid for: " + str);
                    CacheManager.deleteFromCache("mods-info", str);
                    assetInputStreamOpenFileByPath = assetInputStreamOpenFileByPath2;
                } else {
                    addError("No mod info at " + FileHelper.getFileName(str) + " but found one nested at: " + FileHelper.getFileName(strFindModInfoFile) + " (Hint: This mod might have been extracted with an extra folder)");
                }
            }
            if (assetInputStreamOpenFileByPath == null) {
                GameEngine.logInfo("No mod info for: " + this.dirName + " at " + str);
                return null;
            }
            try {
                return new IniFile(assetInputStreamOpenFileByPath, str);
            } catch (IOException e) {
                GameEngine.logInfo("Error loading mod info for: " + this.dirName + " at " + str);
                e.printStackTrace();
                addWarning("Error loading mod-info.txt: " + e.getMessage());
                return null;
            }
        } catch (Exception e2) {
            GameEngine.logInfo("Error loading mod info for: " + this.dirName + " at " + str);
            e2.printStackTrace();
            addWarning("Error loading mod-info.txt: " + e2.getMessage());
            return null;
        }
    }

    /* renamed from: p */
    public String getThumbnail() {
        String modInfoValue = getModInfoValue("thumbnail");
        if (modInfoValue != null) {
            return getAbsolutePath() + "/" + modInfoValue;
        }
        return null;
    }

    /* renamed from: q */
    public ArrayList getUnitBlueprints() {
        return this.unitBlueprints;
    }

    /* renamed from: c */
    public String getModInfoValue(String str) {
        IniFile modInfoFile = getModInfoFile();
        if (modInfoFile == null) {
            return null;
        }
        return modInfoFile.getString("mod", str, (String) null);
    }

    /* renamed from: r */
    public void refreshData() {
        if (GameEngine.getInstance().isSomethingEnabled()) {
            GameEngine.logInfo("SAFE MODE: refreshData: Skipping mod read");
            this.description = "<< SAFE MODE ACTIVE: MOD DATA SKIPPED. RESTART IN NORMAL MODE. >>";
            return;
        }
        IniFile modInfoFile = getModInfoFile();
        if (modInfoFile != null) {
            this.title = modInfoFile.getString("mod", "title", (String) null);
            this.description = modInfoFile.getString("mod", "description", (String) null);
            if (this.description != null && this.description.contains("\\n")) {
                this.description = this.description.replace("\\n", "\n");
            }
            this.minVersion = modInfoFile.getString("mod", "minVersion", (String) null);
            if (this.minVersion != null && !this.minVersion.trim().equals(VariableScope.nullOrMissingString)) {
                try {
                    ModManager.checkMinVersion(this.minVersion);
                } catch (bo e) {
                    addError(e.getMessage());
                }
            }
            this.musicFolder = modInfoFile.getString("music", "sourceFolder", (String) null);
            this.playMusicExclusively = modInfoFile.getBoolean("music", "whenUsingUnitsFromThisMod_playExclusively", (Boolean) false).booleanValue();
            this.addToNormalPlaylist = modInfoFile.getBoolean("music", "addToNormalPlaylist", (Boolean) false).booleanValue();
            if (this.musicFolder != null && isEnabled()) {
                GameEngine.logInfo("Loading music for: " + getDisplayTitle());
                String randomUUID = Utility.getRandomUUID(this.sourceFolder, this.musicFolder);
                String[] strArrListDirCached = CacheManager.listDirCached("mods-dir-music", randomUUID);
                if (strArrListDirCached == null) {
                    addWarning("Could not read target music folder: " + FileHelper.convertAbstractPath(randomUUID));
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (String str : strArrListDirCached) {
                        if (str.toLowerCase().endsWith(".ogg")) {
                            String randomUUID2 = Utility.getRandomUUID(randomUUID, str);
                            if (!this.unitBlueprints.contains(randomUUID2)) {
                                GameEngine.logInfo("Found music track: " + str);
                            }
                            arrayList.add(randomUUID2);
                        }
                    }
                    this.unitBlueprints = arrayList;
                    if (this.unitBlueprints.size() == 0) {
                        addWarning("Could not find any .ogg files in music folder: " + FileHelper.convertAbstractPath(randomUUID));
                    }
                }
            }
            this.dataRefreshed = true;
        }
        String steamDatPath = getSteamDatPath();
        File file = new File(steamDatPath);
        if (file.exists() && !file.isDirectory()) {
            IniFile iniFile = null;
            try {
                iniFile = new IniFile(steamDatPath);
            } catch (IOException e2) {
                e2.printStackTrace();
                addWarning("IO error reading: " + FileHelper.convertAbstractPath(steamDatPath));
            }
            if (iniFile != null) {
                this.steamId = iniFile.getLong("steam", "id", 0L);
            }
        }
    }

    /* renamed from: w */
    private String getSteamDatPath() {
        return getSourceFolder() + "/steam.dat";
    }

    /* renamed from: a */
    public boolean setSteamId(long j) {
        this.steamId = j;
        String steamDatPath = getSteamDatPath();
        try {
            PrintWriter printWriter = new PrintWriter(steamDatPath);
            printWriter.println("[steam]");
            printWriter.println("id: " + j);
            printWriter.close();
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            GameEngine.getInstance().getTeamColorShared("IO error: Failed to save workshop id for mod at: " + steamDatPath);
            return false;
        }
    }

    /* renamed from: s */
    public String getMemoryUsageString() {
        return VariableScope.nullOrMissingString + String.format("%.2f", Float.valueOf((float) (((this.totalImageMemory + this.totalSoundMemory) / 1000.0d) / 1000.0d))) + " mb" + (this.disabledOrNotLoaded ? " - disabled" : VariableScope.nullOrMissingString);
    }

    /* renamed from: t */
    public void logMemoryUsage() {
        GameEngine.logInfo("Mod: '" + getDisplayTitle() + "' - Memory use:" + getMemoryUsageString() + " " + (isEnabled() ? VariableScope.nullOrMissingString : " (disabled)"));
    }

    /* renamed from: u */
    public boolean delete() {
        GameEngine.logInfo("Trying to delete mod: '" + getDisplayTitle() + "'");
        String path = getPath();
        GameEngine.logInfo("sourceFolder: '" + path + "'");
        if (!canBeDeleted()) {
            GameEngine.logInfo("Mod: '" + getDisplayTitle() + "' - Cannot be deleted");
            return false;
        }
        File file = new File(path);
        if (!FileHelper.fileExists(file.getAbsolutePath())) {
            GameEngine.logInfo("Mod: '" + getDisplayTitle() + "' - cannot delete: Not a file");
            return false;
        }
        boolean zDeleteDirectory = FileHelper.deleteDirectory(file);
        GameEngine.logInfo("Delete result: " + zDeleteDirectory);
        return zDeleteDirectory;
    }

    /* renamed from: v */
    public boolean canBeDeleted() {
        if (this.isBuiltIn) {
            return false;
        }
        if (GameEngine.isDebugVersionStatic2 && this.isArchive) {
            return true;
        }
        if (GameEngine.isDesktopVersion() && this.isArchive) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(ModInfo modInfo) {
        if (modInfo == null) {
            return 0;
        }
        int i = this.modIndex;
        int i2 = modInfo.modIndex;
        if (i != i2) {
            return i - i2;
        }
        String displayTitle = getDisplayTitle();
        String displayTitle2 = modInfo.getDisplayTitle();
        if (displayTitle == null) {
            displayTitle = VariableScope.nullOrMissingString;
        }
        if (displayTitle2 == null) {
            displayTitle2 = VariableScope.nullOrMissingString;
        }
        return displayTitle.compareTo(displayTitle2);
    }
}
