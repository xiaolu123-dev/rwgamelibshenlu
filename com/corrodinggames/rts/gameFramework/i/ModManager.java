package com.corrodinggames.rts.gameFramework.i;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.f.GameUI;
import com.corrodinggames.rts.gameFramework.o.DisabledSteamEngine;
import com.corrodinggames.rts.gameFramework.utility.FileLoaderFactory;
import com.corrodinggames.rts.gameFramework.utility.al;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.corrodinggames.rts.gameFramework.i.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/i/a.class */
public class ModManager {

    /* renamed from: a */
    public static String minVersion;

    /* renamed from: b */
    public static String latestVersion;

    /* renamed from: c */
    public ModInfo modInfo = new ModInfo();

    /* renamed from: d */
    Object listLock = new Object();

    /* renamed from: e */
    ArrayList mods = new ArrayList();

    /* renamed from: f */
    ArrayList invalidMods = new ArrayList();

    public ModManager() {
        try {
            checkMinVersion(GameEngine.getInstance().getTeamColorPlayerWithAlpha8());
        } catch (bo e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    private static int parseVersionPart(String str, int i) throws bo {
        String[] strArrSplitByChar = Utility.splitByChar(str, '.');
        if (strArrSplitByChar == null) {
            throw new bo("Unexpected version format (Missing " + i + ")");
        }
        if (strArrSplitByChar.length > 3) {
            throw new bo("Unexpected version format (" + str + ")");
        }
        if (strArrSplitByChar.length <= i) {
            return 0;
        }
        try {
            return Integer.valueOf(strArrSplitByChar[i]).intValue();
        } catch (NumberFormatException e) {
            throw new bo("Unexpected version format (Bad " + i + ")", e);
        }
    }

    /* renamed from: a */
    public static void checkMinVersion(String str) {
        checkVersion(str, GameEngine.getInstance().getTeamColorPlayerWithAlpha8());
    }

    /* renamed from: b */
    public static String cleanVersionString(String str) {
        return Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(Utility.readStreamToString(str, "v", VariableScope.nullOrMissingString).trim(), "a", VariableScope.nullOrMissingString), "b", VariableScope.nullOrMissingString), "c", VariableScope.nullOrMissingString), "d", VariableScope.nullOrMissingString), "e", VariableScope.nullOrMissingString), "f", VariableScope.nullOrMissingString), "g", VariableScope.nullOrMissingString), "h1", VariableScope.nullOrMissingString), "h2", VariableScope.nullOrMissingString), "h3", VariableScope.nullOrMissingString), "h4", VariableScope.nullOrMissingString);
    }

    /* renamed from: a */
    public static void checkVersion(String str, String str2) {
        String strCleanVersionString = cleanVersionString(str2);
        String strCleanVersionString2 = cleanVersionString(str);
        try {
            int iIntValue = 1000;
            int iIntValue2 = 1000;
            if (strCleanVersionString.contains("p")) {
                String[] strArrB = al.b(strCleanVersionString, "p");
                try {
                    iIntValue = Integer.valueOf(strArrB[1]).intValue();
                    strCleanVersionString = strArrB[0];
                } catch (NumberFormatException e) {
                    throw new bo("Unexpected min version:" + strCleanVersionString2 + " (Bad build number)", e);
                }
            }
            if (strCleanVersionString2.contains("p")) {
                String[] strArrB2 = al.b(strCleanVersionString2, "p");
                try {
                    iIntValue2 = Integer.valueOf(strArrB2[1]).intValue();
                    strCleanVersionString2 = strArrB2[0];
                } catch (NumberFormatException e2) {
                    throw new bo("Unexpected min version:" + strCleanVersionString2 + "(Bad build number)", e2);
                }
            }
            try {
                int versionPart = parseVersionPart(strCleanVersionString, 0);
                int versionPart2 = parseVersionPart(strCleanVersionString2, 0);
                int versionPart3 = parseVersionPart(strCleanVersionString, 1);
                int versionPart4 = parseVersionPart(strCleanVersionString2, 1);
                int versionPart5 = parseVersionPart(strCleanVersionString, 2);
                int versionPart6 = parseVersionPart(strCleanVersionString2, 2);
                if (versionPart2 < 1) {
                    throw new bo("Min version cannot be less than v1.10");
                }
                if (versionPart2 > versionPart) {
                    throw new bo("Requires version: " + strCleanVersionString2 + " or higher. (You have: " + strCleanVersionString + ")");
                }
                if (versionPart > versionPart2) {
                    return;
                }
                if (versionPart4 < 10 && versionPart2 == 1) {
                    throw new bo("Min version cannot be less than v1.10");
                }
                if (versionPart4 > versionPart3) {
                    throw new bo("Requires version: " + strCleanVersionString2 + " or higher. (You have: " + strCleanVersionString + ")");
                }
                if (versionPart3 > versionPart4) {
                    return;
                }
                if (versionPart6 > versionPart5) {
                    throw new bo("Requires version: " + strCleanVersionString2 + " or higher. (You have: " + strCleanVersionString + ")");
                }
                if (versionPart5 <= versionPart6 && iIntValue2 > iIntValue) {
                    throw new bo("Requires newer build: " + strCleanVersionString2 + " or higher. (You have: " + strCleanVersionString + ")");
                }
            } catch (bo e3) {
                throw new bo("Requires version: " + strCleanVersionString2 + " or higher. " + e3.getMessage(), e3);
            }
        } catch (RuntimeException e4) {
            throw new bo("Requires version: " + strCleanVersionString2 + " or higher." + e4.getMessage(), e4);
        }
    }

    /* renamed from: a */
    public void loadAndApply() {
        loadAllMods();
        loadModSelection();
    }

    /* renamed from: a */
    public int getEnabledModCount(boolean z) {
        int i = 0;
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (!modInfo.disabled && !modInfo.hasError && (!z || modInfo.firstError == null)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public int getEnabledModsWithLevelsCount() {
        int i = 0;
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (!modInfo.disabled && modInfo.firstError != null) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: c */
    public int getStorageModsCount() {
        int i = 0;
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            if (!((ModInfo) it.next()).isBuiltIn) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: d */
    public void backupModSelection() {
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            modInfo.wasDisabled = modInfo.disabled;
            modInfo.selectionChanged = false;
        }
    }

    /* renamed from: e */
    public void saveModSelection() {
        GameEngine gameEngine = GameEngine.getInstance();
        String str = VariableScope.nullOrMissingString;
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            String strReplace = modInfo.dirName.replace(",", " ").replace("|", " ");
            if (strReplace.length() > 15) {
                strReplace = strReplace.substring(12) + "...";
            }
            if (str.length() != 0) {
                str = str + ",";
            }
            str = str + strReplace + "|" + modInfo.uuid + "|" + (modInfo.disabled ? "disabled" : "enabled");
        }
        gameEngine.settingsEngine.modSettingsVersion = 1;
        gameEngine.settingsEngine.modSettings = str;
    }

    /* renamed from: f */
    public void loadModSelection() {
        boolean z;
        GameEngine.logInfo("Loading mod selection");
        for (String str : GameEngine.getInstance().settingsEngine.modSettings.split(",")) {
            String[] strArrSplit = str.split("\\|");
            if (strArrSplit.length != 3) {
                GameEngine.logInfo("loadSelection: wrong count (" + strArrSplit.length + "):" + str);
            } else {
                String str2 = strArrSplit[0];
                String str3 = strArrSplit[1];
                String str4 = strArrSplit[2];
                if (str4.equals("enabled")) {
                    z = false;
                } else if (str4.equals("disabled")) {
                    z = true;
                } else {
                    GameEngine.logInfo("loadSelection: Unknown option:" + str);
                }
                ModInfo modByUuid = getModByUuid(str3);
                if (modByUuid == null) {
                    GameEngine.logInfo("loadSelection: Did not find mod in settings:" + str2);
                } else {
                    modByUuid.disabled = z;
                    modByUuid.foundInSettings = true;
                }
            }
        }
    }

    /* renamed from: c */
    public ModInfo getModByUuid(String str) {
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (modInfo.uuid.equals(str)) {
                return modInfo;
            }
        }
        return null;
    }

    /* renamed from: d */
    public int getModCountByPaddedTitle(String str) {
        if (str == null) {
            return 0;
        }
        int i = 0;
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            if (str.equals(((ModInfo) it.next()).getPaddedTitle40())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    public ModInfo getModByMapsCount(int i) {
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (modInfo.mapsCount == i) {
                return modInfo;
            }
        }
        return null;
    }

    /* renamed from: g */
    public void disableAllMods() {
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ((ModInfo) it.next()).disabled = true;
        }
    }

    /* renamed from: h */
    public int getActiveModCount() {
        int i = 0;
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (!modInfo.disabled || modInfo.hasError) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: e */
    public ModInfo getModByShortName(String str) {
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (modInfo.shortName.equals(str)) {
                return modInfo;
            }
        }
        return null;
    }

    /* renamed from: f */
    public ModInfo getModByName(String str) {
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (modInfo.getDisplayTitle().equals(str)) {
                return modInfo;
            }
        }
        return null;
    }

    /* renamed from: a */
    public ModInfo addOrUpdateMod(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, int i) {
        ModInfo modByUuid = getModByUuid(str4);
        if (modByUuid == null) {
            modByUuid = new ModInfo();
            modByUuid.dirName = str;
            modByUuid.shortName = str2;
            modByUuid.uuid = str4;
            modByUuid.disabled = !z;
        }
        if (modByUuid.sourceFolder == null && str3 != null) {
            modByUuid.sourceFolder = str3;
            modByUuid.path = modByUuid.sourceFolder;
            modByUuid.fixSourceFolder();
            if (modByUuid.sourceFolder != null && modByUuid.sourceFolder.toLowerCase(Locale.ROOT).contains("rwmod")) {
                modByUuid.isArchive = true;
            }
        }
        modByUuid.modIndex = i;
        modByUuid.found = true;
        modByUuid.isFromSteam = z2;
        modByUuid.isBuiltIn = z3;
        if (!modByUuid.isBuiltIn) {
            modByUuid.storageDescription = "Storage: " + FileHelper.getFileName(modByUuid.sourceFolder);
        }
        modByUuid.refreshData();
        synchronized (this.listLock) {
            if (!this.mods.contains(modByUuid)) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.mods);
                arrayList.add(modByUuid);
                Collections.sort(arrayList);
                this.mods = arrayList;
            }
        }
        return modByUuid;
    }

    /* renamed from: a */
    public void removeMod(ModInfo modInfo) {
        synchronized (this.listLock) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.mods);
            arrayList.remove(modInfo);
            this.mods = arrayList;
        }
    }

    /* renamed from: a */
    public void loadModsFromDir(String str, boolean z, boolean z2) {
        GameEngine.logInfo("loading mod custom units at:" + str);
        String[] strArrListFiles = FileHelper.listFiles(str);
        if (strArrListFiles == null) {
            GameEngine.getScaledValue("getAllModList: ERROR");
            GameEngine.getScaledValue("getAllModList: Failed to load:" + str);
            return;
        }
        for (String str2 : strArrListFiles) {
            String str3 = str + "/" + str2;
            if (FileHelper.isDirectoryNonZip(str3) || str2.endsWith(".ini")) {
                String strTruncate = Utility.truncate(str2);
                String strSubstring = str2;
                if (strSubstring.contains("/")) {
                    strSubstring = strSubstring.substring(str2.lastIndexOf("/") + 1);
                }
                addOrUpdateMod(strSubstring, str2, str3, strTruncate, z, false, z2, 0);
            }
        }
    }

    /* renamed from: i */
    public ArrayList getAllUnitBlueprintsFromEnabledMods() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (modInfo.isEnabled()) {
                arrayList.addAll(modInfo.getUnitBlueprints());
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public ArrayList getActiveMods() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            if (modInfo.isEnabled()) {
                arrayList.add(modInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public ArrayList loadAllMods() {
        Iterator it = this.mods.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = (ModInfo) it.next();
            modInfo.found = false;
            if (modInfo.isCoreMod) {
                modInfo.found = true;
            }
        }
        DisabledSteamEngine disabledSteamEngineA = DisabledSteamEngine.a();
        if (disabledSteamEngineA != null) {
            disabledSteamEngineA.l();
        } else {
            GameEngine.logInfo("getAllModList: SteamEngine==null");
        }
        String strM = CustomUnitConfigParser.m();
        if (!FileHelper.isDirectoryNonZip(strM)) {
            GameEngine.logInfo("Modded Custom '" + strM + "' directory not found");
        } else {
            loadModsFromDir(strM, true, false);
        }
        String strK = CustomUnitConfigParser.k();
        if (!FileHelper.isDirectoryNonZip(strK)) {
            GameEngine.logInfo("Modded Custom '" + strK + "' directory not found");
        } else {
            loadModsFromDir(strK, false, true);
        }
        String strL = CustomUnitConfigParser.l();
        if (!FileHelper.isDirectoryNonZip(strL)) {
            GameEngine.logInfo("Modded Custom '" + strL + "' directory not found");
        } else {
            loadModsFromDir(strL, true, true);
        }
        Iterator it2 = this.mods.iterator();
        while (it2.hasNext()) {
            ModInfo modInfo2 = (ModInfo) it2.next();
            if (!modInfo2.found) {
                GameEngine.logInfo("Removing mod no longer found on system: " + modInfo2.getDisplayTitle());
                removeMod(modInfo2);
            }
        }
        GameEngine.logInfo("========= Mods ===========");
        GameEngine.logInfo("Number of mods:" + this.mods.size());
        Iterator it3 = this.mods.iterator();
        while (it3.hasNext()) {
            GameEngine.logInfo("Mod: '" + ((ModInfo) it3.next()).getDisplayTitle());
        }
        GameEngine.logInfo("================================");
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.settingsEngine.lastModCount == -1 || gameEngine.settingsEngine.modSettingsVersion < 1) {
            GameEngine.logInfo("Disabling all new mods for first/new load");
            Iterator it4 = this.mods.iterator();
            while (it4.hasNext()) {
                ((ModInfo) it4.next()).disabled = true;
            }
            saveModSelection();
            gameEngine.settingsEngine.save();
        } else if (this.mods.size() > gameEngine.settingsEngine.lastModCount + 4) {
            GameEngine.logInfo("Too many new mods found, not enabling new mods");
            GameEngine.logInfo("Number of mods:" + this.mods.size() + " vs " + gameEngine.settingsEngine.lastModCount);
            Iterator it5 = this.mods.iterator();
            while (it5.hasNext()) {
                ModInfo modInfo3 = (ModInfo) it5.next();
                if (!modInfo3.foundInSettings) {
                    modInfo3.disabled = true;
                }
            }
            saveModSelection();
            gameEngine.settingsEngine.save();
        }
        gameEngine.settingsEngine.lastModCount = this.mods.size();
        return this.mods;
    }

    /* renamed from: l */
    public void applyAndSaveMods() {
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            gameEngine.isSaving = true;
            gameEngine.convertScreenToWorldX();
            applyMods(false, false);
            gameEngine.getTeamColorPlayerWithAlpha11();
        } finally {
            gameEngine.isSaving = false;
        }
    }

    /* renamed from: a */
    public void applyMods(boolean z, boolean z2) throws InterruptedException, IOException {
        GameEngine.getInstance();
        FileLoaderFactory.closeAll();
        if (!z2) {
            Iterator it = this.mods.iterator();
            while (it.hasNext()) {
                ModInfo modInfo = (ModInfo) it.next();
                if (modInfo.firstError != null) {
                    GameEngine.logInfo("re-enabling mod: " + modInfo.getDisplayTitle());
                }
                modInfo.firstError = null;
                modInfo.errors.clear();
                modInfo.firstWarning = null;
                modInfo.warnings.clear();
                modInfo.disabledOrNotLoaded = false;
                modInfo.hasError = false;
                modInfo.imageMemory = 0;
                modInfo.soundMemory = 0;
                modInfo.totalImageMemory = 0L;
                modInfo.totalSoundMemory = 0L;
                modInfo.imageCount = 0;
                modInfo.soundCount = 0;
                modInfo.customUnitCount = 0;
            }
        }
        loadAllMods();
        ArrayList arrayList = new ArrayList(CustomUnitConfig.d);
        if (!z2) {
            CustomUnitConfigParser.h();
        } else {
            CustomUnitConfigParser.b();
        }
        if (z) {
            int i = 0;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CustomUnitConfig customUnitConfig = (CustomUnitConfig) it2.next();
                if (customUnitConfig.modInfo != null && !customUnitConfig.modInfo.disabled && customUnitConfig.modInfo.firstError != null && CustomUnitConfig.a(customUnitConfig) == null) {
                    GameEngine.logInfo("Was missing: " + customUnitConfig.onNewMapSpawn);
                    CustomUnitConfig.d.add(customUnitConfig);
                    i++;
                }
            }
            if (i > 0) {
                CustomUnitConfigParser.e();
            }
        }
        CustomUnitConfig.load();
        PlayerTeam.updateTeamDefeatStatus();
        GameUI.notifySelectionChanged();
    }

    /* renamed from: m */
    public void triggerStatisticsUpdate() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.missionEngine2 != null) {
            gameEngine.missionEngine2.d();
        } else {
            GameEngine.logInfo("No active callbacks");
        }
    }

    /* renamed from: a */
    public String[] addExtraMapsForPath(String[] strArr, String str) {
        String[] strArrListFilesRecursive;
        GameEngine.logInfo("addExtraMapsForPath: " + str);
        ArrayList arrayList = new ArrayList();
        if (strArr != null) {
            for (String str2 : strArr) {
                arrayList.add(str2);
            }
        }
        if (GameEngine.isDesktopVersion() && "/SD/rusted_warfare_maps".equals(str) && (strArrListFilesRecursive = FileHelper.listFilesRecursive("/SD/rustedWarfare/maps", true)) != null) {
            for (String str3 : strArrListFilesRecursive) {
                arrayList.add("NEW_PATH|maps2/" + str3);
            }
        }
        Iterator it = getLegacyDisabledModsByPath(str).iterator();
        while (it.hasNext()) {
            LegacyDisabledMod legacyDisabledMod = (LegacyDisabledMod) it.next();
            arrayList.add("MOD|" + legacyDisabledMod.modInfo.uuid + "/" + legacyDisabledMod.modPath);
        }
        if (strArr == null && arrayList.size() == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: g */
    public ArrayList getLegacyDisabledModsByPath(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.invalidMods.iterator();
        while (it.hasNext()) {
            LegacyDisabledMod legacyDisabledMod = (LegacyDisabledMod) it.next();
            boolean z = false;
            if (str.startsWith("mod/") && str.startsWith("mod/" + legacyDisabledMod.modInfo.uuid)) {
                z = true;
            }
            if (!legacyDisabledMod.modInfo.disabled && str.startsWith("/SD/rusted_warfare_maps")) {
                z = true;
            }
            if (z) {
                GameEngine.logInfo("Adding extra map:" + legacyDisabledMod.modId);
                arrayList.add(legacyDisabledMod);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public void clearInvalidMods() {
        this.invalidMods.clear();
    }

    /* renamed from: a */
    public void addInvalidMod(String str, ModInfo modInfo) {
        LegacyDisabledMod legacyDisabledMod = new LegacyDisabledMod(this);
        legacyDisabledMod.modId = str;
        legacyDisabledMod.modInfo = modInfo;
        if (modInfo.sourceFolder == null) {
            GameEngine.setTeamChat("Skipping:" + str + " as mod sourceFolder is null");
            return;
        }
        String strSubstring = str;
        String str2 = modInfo.sourceFolder;
        if (strSubstring.startsWith(str2)) {
            strSubstring = strSubstring.substring(str2.length());
        } else {
            String strMapPath = FileHelper.mapPath(strSubstring);
            if (strMapPath.startsWith(str2)) {
                strSubstring = strMapPath.substring(str2.length());
                GameEngine.logInfo("Mod path:" + modInfo.sourceFolder + " in map path without tag:" + strSubstring);
            } else {
                GameEngine.setTeamChat("Mod path:" + modInfo.sourceFolder + " not in map path:" + strSubstring);
            }
        }
        legacyDisabledMod.modPath = strSubstring;
        modInfo.isEnabledAndNotHidden = true;
        modInfo.soundMemory++;
        this.invalidMods.add(legacyDisabledMod);
    }

    /* renamed from: h */
    public ModInfo getLinkedModForFile(String str) {
        if (str.contains("MOD|")) {
            String[] strArrSplit = str.split("/");
            if (strArrSplit.length >= 2) {
                for (int length = strArrSplit.length - 2; length >= 0; length--) {
                    String str2 = strArrSplit[length];
                    if (str2.startsWith("MOD|")) {
                        String strSubstring = str2.substring("MOD|".length());
                        ModInfo modByUuid = getModByUuid(strSubstring);
                        if (modByUuid == null) {
                            GameEngine.logInfo("getLinkedModForFile: Failed to find mod with hash:" + strSubstring);
                            return null;
                        }
                        return modByUuid;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
