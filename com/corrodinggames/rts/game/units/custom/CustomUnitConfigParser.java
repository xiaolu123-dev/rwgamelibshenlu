package com.corrodinggames.rts.game.units.custom;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitBehaviorType;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.a.PlaceBuildingAction;
import com.corrodinggames.rts.game.units.a.QueueUnitAction;
import com.corrodinggames.rts.game.units.a.ReclaimTargetAction;
import com.corrodinggames.rts.game.units.a.RepairTargetAction;
import com.corrodinggames.rts.game.units.a.SetRallyAction;
import com.corrodinggames.rts.game.units.b.AirUnit;
import com.corrodinggames.rts.game.units.custom.a.ActionWithCost;
import com.corrodinggames.rts.game.units.custom.a.BuildType;
import com.corrodinggames.rts.game.units.custom.a.C0004g;
import com.corrodinggames.rts.game.units.custom.a.ConfigurableCustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.BaseBuilding;
import com.corrodinggames.rts.game.units.e.BuilderUnit;
import com.corrodinggames.rts.game.units.e.ExperimentalHoverTank;
import com.corrodinggames.rts.game.units.e.LandUnit;
import com.corrodinggames.rts.game.units.h.WaterUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.PerformanceProfiler;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.Sound;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.f.GameUI;
import com.corrodinggames.rts.gameFramework.i.ModInfo;
import com.corrodinggames.rts.gameFramework.m.TeamColorTexture;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.corrodinggames.rts.game.units.custom.ag */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/ag.class */
public class CustomUnitConfigParser {
    static int b;
    static int c;
    public static int d;
    static ModInfo e;
    static boolean f;
    static int i;
    static int j;
    static boolean k;
    static int l;
    static boolean a = false;
    public static HashMap g = new HashMap();
    public static HashMap h = new HashMap();
    public static com.corrodinggames.rts.gameFramework.utility.m m = new com.corrodinggames.rts.gameFramework.utility.m();
    static HashMap n = new HashMap();
    static final Object o = new Object();
    public static float p = 50.0f;
    public static float q = 50.0f;
    static ModInfo r = null;
    static String s = null;

    /* renamed from: a */
    public static void parse(int i2) {
        if (e != null) {
            e.totalImageMemory += i2;
        }
    }

    /* renamed from: a */
    public static void init() {
        i();
        j();
    }

    /* renamed from: a */
    public static void a_texture(Texture texture) {
        if (texture != null && !texture.v) {
            if (GameEngine.isGameBeta() && (texture instanceof TeamColorTexture)) {
                return;
            }
            texture.v = true;
            parse(texture.u());
        }
    }

    /* renamed from: a */
    public static void a_texture_array(Texture[] textureArr) {
        if (textureArr != null) {
            Texture texture = null;
            for (Texture texture2 : textureArr) {
                if (texture2 != texture) {
                    a_texture(texture2);
                }
                if (texture == null) {
                    texture = texture2;
                }
            }
        }
    }

    /* renamed from: a */
    public static void a_sound(Sound sound) {
        if (!sound.g) {
            sound.g = true;
            if (e != null) {
                e.totalSoundMemory += sound.getSoundId();
            }
        }
    }

    /* renamed from: a */
    public static boolean loadUnitFromFile(com.corrodinggames.rts.gameFramework.utility.m mVar) throws bo, InterruptedException, IOException {
        GameEngine gameEngine = GameEngine.getInstance();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        ArrayList arrayList = new ArrayList(CustomUnitConfig.c);
        ArrayList arrayList2 = new ArrayList(CustomUnitConfig.d);
        com.corrodinggames.rts.gameFramework.utility.m mVar2 = new com.corrodinggames.rts.gameFramework.utility.m();
        String str = null;
        Iterator it = mVar.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) it.next();
            CustomUnitConfig customUnitConfigA = a(customUnitConfig);
            if (customUnitConfigA == null) {
                GameEngine.logInfo("Failed to apply changes to unit type: " + customUnitConfig.onNewMapSpawn);
                z = true;
                if (str == null && s != null) {
                    str = s;
                }
            } else {
                GameEngine.logInfo("Changes applied to unit type: " + customUnitConfig.onNewMapSpawn);
                z2 = true;
                mVar2.add(customUnitConfigA);
            }
        }
        if (str != null && GameEngine.isDesktopVersion()) {
            gameEngine.showDialog("Unit errors", str);
        }
        if (z2 && !c(false)) {
            z = true;
        }
        if (z2 && !z) {
            CustomUnitConfig.e = null;
            e();
            s = null;
            PlayerTeam.updateTeamDefeatStatus();
            GameUI.notifySelectionChanged();
            z3 = true;
            if (!z) {
                Iterator it2 = mVar2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    CustomUnitConfig customUnitConfig2 = (CustomUnitConfig) it2.next();
                    if (customUnitConfig2.f91gt.size() > 0) {
                        gameEngine.runOnMainThread(customUnitConfig2.f91gt.size() + " Warning(s) loading: " + customUnitConfig2.b() + " \n" + ((String) customUnitConfig2.f91gt.get(0)), 1);
                        customUnitConfig2.f91gt.clear();
                        z3 = false;
                        break;
                    }
                }
            }
        }
        if (z) {
            GameEngine.logInfo("Failed to load some units, keeping old config");
            synchronized (CustomUnitConfig.c) {
                CustomUnitConfig.c.clear();
                CustomUnitConfig.c.addAll(arrayList);
            }
            CustomUnitConfig.d = arrayList2;
        }
        return z3;
    }

    public static void b() {
        com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
        b = 0;
        c = 0;
        d = 0;
        Iterator it = BaseUnit.getGlobalUnitList().iterator();
        while (it.hasNext()) {
            UnitType unitTypeR = ((BaseUnit) it.next()).r();
            if ((unitTypeR instanceof CustomUnitConfig) && !mVar.contains(unitTypeR)) {
                mVar.add((CustomUnitConfig) unitTypeR);
            }
        }
        if (mVar.size() > 0) {
            loadUnitFromFile(mVar);
        }
    }

    public static void c() throws bo, InterruptedException, IOException {
        boolean z = false;
        com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
        Iterator it = CustomUnitConfig.c.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) it.next();
            boolean z2 = false;
            Iterator it2 = customUnitConfig.k.iterator();
            while (it2.hasNext()) {
                FileWatcher fileWatcher = (FileWatcher) it2.next();
                long jA = fileWatcher.a(false);
                if (jA != fileWatcher.a) {
                    z2 = true;
                    fileWatcher.a = jA;
                }
            }
            if (z2) {
                if (!z) {
                    GameEngine.logInfo("Detected unit changes");
                    z = true;
                }
                mVar.add(customUnitConfig);
            }
        }
        if (mVar.size() > 0) {
            loadUnitFromFile(mVar);
        }
    }

    public static void d() {
        if (CustomUnitConfig.e != null) {
            GameEngine.logInfo("applyPendingNetworkUnits: Applying new network units from server (" + CustomUnitConfig.e.size() + " units)");
            CustomUnitConfig.d = CustomUnitConfig.e;
            CustomUnitConfig.e = null;
            e();
            return;
        }
        GameEngine.logInfo("applyPendingNetworkUnits: no server units list found");
    }

    /* renamed from: a */
    public static ArrayList loadUnitFromStream(boolean z) {
        ArrayList arrayList = new ArrayList();
        synchronized (CustomUnitConfig.c) {
            Iterator it = CustomUnitConfig.c.iterator();
            while (it.hasNext()) {
                CustomUnitConfig customUnitConfig = (CustomUnitConfig) it.next();
                if (customUnitConfig.modInfo == null || (customUnitConfig.modInfo.isEnabled() && z)) {
                    arrayList.add(customUnitConfig);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static IniFile getEditableCustomUnits(String str) {
        synchronized (n) {
            IniFile iniFile = (IniFile) n.get(str);
            if (iniFile != null) {
                return iniFile;
            }
            AssetInputStream assetInputStreamB = b(str);
            if (assetInputStreamB == null) {
                return null;
            }
            try {
                IniFile iniFile2 = new IniFile(new BufferedInputStream(assetInputStreamB), str);
                iniFile2.enableStrict();
                iniFile2.path = assetInputStreamB.getPath();
                n.put(str, iniFile2);
                return iniFile2;
            } catch (IOException e2) {
                e2.printStackTrace();
                throw new bo("Load of '" + str + "' failed: " + e2.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static void applyUnitChanges(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, boolean z) throws bo {
        IniFile editableCustomUnits = getEditableCustomUnits(str);
        if (editableCustomUnits == null) {
            if (z) {
            } else {
                throw new bo("[" + str2 + "] Could not find conf target:" + str);
            }
        } else {
            customUnitConfig.o(editableCustomUnits.path);
            iniFile.merge(editableCustomUnits);
            a(customUnitConfig, iniFile, editableCustomUnits, str, 1);
        }
    }

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, IniFile iniFile2, String str, int i2) throws bo {
        String strA;
        String str2;
        if (i2 > 10) {
            throw new bo("copyFrom can only be 10 levels deep, maybe you have a loop?");
        }
        String string = iniFile2.getString("core", "copyFrom", (String) null);
        if (string != null) {
            String[] strArrSplit = string.split(",");
            Collections.reverse(Arrays.asList(strArrSplit));
            for (String str3 : strArrSplit) {
                String strTrim = str3.trim();
                if (!strTrim.equals(VariableScope.nullOrMissingString)) {
                    if (strTrim.contains("..")) {
                        throw new bo("'..' not supported in copyFrom");
                    }
                    if (strTrim.startsWith("ROOT:")) {
                        String strSubstring = strTrim.substring("ROOT:".length());
                        if (customUnitConfig.modInfo == null) {
                            str2 = "units/common.ini";
                        } else {
                            str2 = customUnitConfig.modInfo.sourceFolder + "/common.ini";
                        }
                        strA = a(Utility.getRealPath(str2), strSubstring);
                    } else if (strTrim.startsWith("CORE:")) {
                        strA = a(Utility.getRealPath("units/common.ini"), strTrim.substring("CORE:".length()));
                    } else {
                        strA = a(Utility.getRealPath(str), strTrim);
                    }
                    IniFile editableCustomUnits = getEditableCustomUnits(strA);
                    if (editableCustomUnits == null) {
                        String str4 = "Could not find copyFrom target:" + strA;
                        if (i2 != 0) {
                            str4 = str4 + " (while loading: " + str + ")";
                        }
                        throw new bo(str4);
                    }
                    customUnitConfig.o(editableCustomUnits.path);
                    iniFile.merge(editableCustomUnits);
                    a(customUnitConfig, iniFile, editableCustomUnits, strA, i2 + 1);
                }
            }
        }
    }

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, int i2) throws bo {
        if (i2 > 10) {
            throw new bo("@copyFromSection can only be 10 levels deep, maybe you have a loop?");
        }
        String string = iniFile.getString(str2, "@copyFromSection", (String) null);
        if (string == null || string.equals(VariableScope.nullOrMissingString)) {
            return;
        }
        String[] strArrSplit = string.split(",");
        Collections.reverse(Arrays.asList(strArrSplit));
        for (String str3 : strArrSplit) {
            String strTrim = str3.trim();
            if (!strTrim.equals(VariableScope.nullOrMissingString)) {
                com.corrodinggames.rts.gameFramework.utility.m mVarK = iniFile.k(strTrim, VariableScope.nullOrMissingString);
                if (mVarK.size() == 0) {
                    throw new bo("[" + str2 + "]@copyFromSection: Could not find keys in target section: " + strTrim);
                }
                Iterator it = mVarK.iterator();
                while (it.hasNext()) {
                    String str4 = (String) it.next();
                    String value = iniFile.getValue(strTrim, str4);
                    if (value != null) {
                        iniFile.d(str, str4, value);
                    }
                }
                a(customUnitConfig, iniFile, str, strTrim, i2 + 1);
            }
        }
    }

    public static LocaleString a(IniFile iniFile, String str, String str2, String str3) {
        return iniFile.getLocaleString(str, str2, str3, false);
    }

    public static aj a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, String str3) {
        return iniFile.getUnitReference(customUnitConfig, str, str2, str3);
    }

    public static CustomUnitConfig a(CustomUnitConfig customUnitConfig) throws bo, InterruptedException, IOException {
        String str = customUnitConfig.configPath;
        GameEngine gameEngine = GameEngine.getInstance();
        CustomUnitConfig customUnitConfigA = null;
        String str2 = null;
        if (customUnitConfig.modInfo != null) {
            str2 = customUnitConfig.modInfo.firstError;
        }
        synchronized (n) {
            n.clear();
        }
        s = null;
        try {
            customUnitConfigA = a(str, customUnitConfig.modInfo, customUnitConfig.onNewMapSpawn_ifUnitIsMissing, customUnitConfig.onNewMapSpawn_ifUnitIsPresent);
        } catch (RuntimeException e2) {
            e2.printStackTrace();
            if (s == null) {
                gameEngine.runOnMainThread("Error loading unit:" + a(customUnitConfig.modInfo, str, true) + "\n" + e2.getMessage(), 1);
            }
        }
        if (customUnitConfigA == null && customUnitConfig.modInfo != null) {
            customUnitConfig.modInfo.firstError = str2;
        }
        if (customUnitConfigA != null) {
            synchronized (CustomUnitConfig.c) {
                CustomUnitConfig.c.remove(customUnitConfig);
            }
            a((UnitType) customUnitConfig, customUnitConfigA, true);
            if (CustomUnitConfig.d.remove(customUnitConfig)) {
                CustomUnitConfig.d.add(customUnitConfigA);
                if (customUnitConfig.generation_unit != customUnitConfigA.generation_unit) {
                    d++;
                }
            } else {
                GameEngine.logInfo("Changed unit was not enabled (original not found in customUnitTypes)");
            }
            PlayerTeam.updateTeamDefeatStatus();
            GameUI.notifySelectionChanged();
        }
        return customUnitConfigA;
    }

    public static void a(UnitType unitType, CustomUnitConfig customUnitConfig, boolean z) {
        Iterator it = BaseUnit.getGlobalUnitList().iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof CustomUnit) {
                CustomUnit customUnit = (CustomUnit) baseUnit;
                if (customUnit.unitConfig == unitType) {
                    PlayerTeam.b((BaseUnit) customUnit);
                    customUnit.a(customUnitConfig, false, z);
                    customUnit.updateTextures();
                    if (customUnit.getUnitCombatCooldown() != null) {
                        customUnit.getUnitCombatCooldown().a(customUnitConfig);
                    }
                    PlayerTeam.c(customUnit);
                }
                if (customUnit.customUnitCOnfig == unitType) {
                    customUnit.customUnitCOnfig = customUnitConfig;
                }
            }
        }
    }

    public static String a(ArrayList arrayList) {
        int iValueOf;
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ModInfo modInfo = ((CustomUnitConfig) it.next()).modInfo;
            if (modInfo != null) {
                Integer num = (Integer) map.get(modInfo);
                if (num == null) {
                    iValueOf = 1;
                } else {
                    iValueOf = Integer.valueOf(num.intValue() + 1);
                }
                map.put(modInfo, iValueOf);
            }
        }
        String str = VariableScope.nullOrMissingString;
        for (ModInfo modInfo2 : map.keySet()) {
            str = str + modInfo2.getDisplayTitle() + "(unitCount: " + ((Integer) map.get(modInfo2)) + (modInfo2.isEnabled() ? VariableScope.nullOrMissingString : "[disabled]") + "), ";
        }
        return str;
    }

    public static String b(boolean z) {
        ArrayList arrayListLoadUnitFromStream = loadUnitFromStream(z);
        CustomUnitConfig.e = null;
        CustomUnitConfig.d = arrayListLoadUnitFromStream;
        s = null;
        GameEngine.logInfo("enableAll: " + a(CustomUnitConfig.d));
        e();
        return s;
    }

    public static boolean c(boolean z) {
        ArrayList arrayListLoadUnitFromStream;
        ArrayList arrayList = CustomUnitConfig.d;
        if (z) {
            arrayListLoadUnitFromStream = loadUnitFromStream(true);
        } else {
            arrayListLoadUnitFromStream = CustomUnitConfig.d;
        }
        boolean z2 = true;
        s = null;
        CustomUnitConfig.d = arrayListLoadUnitFromStream;
        g();
        if (s != null) {
            z2 = false;
        }
        CustomUnitConfig.d = arrayList;
        g();
        return z2;
    }

    public static void e() {
        synchronized (o) {
            n();
        }
    }

    private static void n() {
        CustomUnitConfig customUnitConfig = null;
        ArrayList arrayList = new ArrayList();
        if (GameEngine.getInstance().isPaused()) {
            for (UnitTypeEnum unitTypeEnum : UnitTypeEnum.values()) {
                arrayList.add(unitTypeEnum);
            }
        }
        Iterator it = CustomUnitConfig.d.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig2 = (CustomUnitConfig) it.next();
            arrayList.add(customUnitConfig2);
            if (customUnitConfig2.onNewMapSpawn.equals("missing") && customUnitConfig2.modInfo == null) {
                customUnitConfig = customUnitConfig2;
            }
        }
        UnitTypeEnum.ae = arrayList;
        BaseUnit.getAttachmentCount();
        g();
        f();
        com.corrodinggames.rts.game.units.custom.e.a.e();
        if (customUnitConfig == null) {
            GameEngine.logInfo("missingPlaceHolder is not an active unit, searching for new target");
            Iterator it2 = CustomUnitConfig.d.iterator();
            while (it2.hasNext()) {
                CustomUnitConfig customUnitConfig3 = (CustomUnitConfig) it2.next();
                if (customUnitConfig3.onNewMapSpawn.equals("missing")) {
                    GameEngine.logInfo("Found a missing placeholder");
                    customUnitConfig = customUnitConfig3;
                }
            }
        }
        CustomUnitConfig.instance = customUnitConfig;
    }

    public static void f() {
        float f2 = 50.0f;
        float f3 = 50.0f;
        Iterator it = CustomUnitConfig.d.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) it.next();
            float f4 = customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic;
            if (f4 > 250.0f) {
                f4 = 250.0f;
            }
            if (f2 < f4) {
                f2 = f4;
            }
            if (customUnitConfig.isBuildingUnit && f3 < f4) {
                f3 = f4;
            }
        }
        p = f2;
        q = f3;
    }

    public static AssetInputStream b(String str) {
        return FileHelper.openFileByPath(VariableScope.nullOrMissingString + str);
    }

    public static void b(ArrayList arrayList) {
        Collections.sort(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v140, types: [com.corrodinggames.rts.game.units.a.v] */
    /* JADX WARN: Type inference failed for: r0v144, types: [com.corrodinggames.rts.game.units.a.l] */
    /* JADX WARN: Type inference failed for: r0v260, types: [com.corrodinggames.rts.game.units.a.l] */
    public static void a(UnitType unitType) throws bo, InterruptedException {
        C0004g c0004g;
        PlaceBuildingAction placeBuildingAction;
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            unitType.onUnitCreated();
            if (unitType instanceof CustomUnitConfig) {
                CustomUnitConfig customUnitConfig = (CustomUnitConfig) unitType;
                if (customUnitConfig.f54fI != null) {
                    UnitType unitTypeS = CustomUnitConfig.s(customUnitConfig.f54fI);
                    if (unitTypeS == null) {
                        throw new bo("Could not find [ai]upgradedFrom target:" + customUnitConfig.f54fI);
                    }
                    customUnitConfig.b(unitTypeS);
                }
                Iterator it = customUnitConfig.p.iterator();
                while (it.hasNext()) {
                    ((UnitTypeReference) it.next()).a();
                }
                if (customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogicAndTags) {
                    CustomUnitConfig.g.add(customUnitConfig);
                }
            }
            Iterator it2 = CustomUnitConfig.d.iterator();
            while (it2.hasNext()) {
                CustomUnitConfig customUnitConfig2 = (CustomUnitConfig) it2.next();
                if (unitType instanceof CustomUnitConfig) {
                    CustomUnitConfig customUnitConfig3 = (CustomUnitConfig) unitType;
                    if (customUnitConfig2.f54fI != null && customUnitConfig2.f54fI.equalsIgnoreCase(customUnitConfig3.getUnitTypeDescriptionShort())) {
                        customUnitConfig3.b(customUnitConfig2);
                    }
                }
                Iterator it3 = customUnitConfig2.f78gg.iterator();
                while (it3.hasNext()) {
                    CustomUnitTrigger customUnitTrigger = (CustomUnitTrigger) it3.next();
                    if (customUnitTrigger.triggerName.equalsIgnoreCase(unitType.getUnitTypeDescriptionShort())) {
                        customUnitTrigger.runOnce = true;
                        boolean z = false;
                        for (int i2 = customUnitConfig2.canBeBuiltByTurret; i2 <= 3; i2++) {
                            ArrayList unitsByCount = unitType.getUnitsByCount(i2);
                            if (customUnitConfig2.isBuildingUnit || customUnitTrigger.enabled) {
                                placeBuildingAction = new PlaceBuildingAction(customUnitConfig2);
                            } else {
                                placeBuildingAction = new QueueUnitAction(customUnitConfig2);
                            }
                            if (customUnitTrigger.delay != -999.0f) {
                                placeBuildingAction.sortOrder = customUnitTrigger.delay;
                            }
                            if (customUnitTrigger.logicCondition != null) {
                                boolean z2 = false;
                                if (!(unitType instanceof CustomUnitConfig) && !(BaseUnit.findTurretPosition(unitType) instanceof UnitEntity)) {
                                    z2 = true;
                                }
                                if (!z2) {
                                    placeBuildingAction.unitAction = ConfigurableCustomAction.a(customUnitTrigger);
                                } else if (!z) {
                                    z = true;
                                    customUnitConfig2.r("builtFrom isLocked currently cannot be used when targeting old-style unit:" + unitType.getUnitTypeDescriptionShort());
                                }
                            }
                            boolean z3 = false;
                            Iterator it4 = unitsByCount.iterator();
                            while (it4.hasNext()) {
                                if (placeBuildingAction.equals((AbstractUnitAction) it4.next())) {
                                    z3 = true;
                                }
                            }
                            if (!z3) {
                                unitsByCount.add(placeBuildingAction);
                            }
                            b(unitsByCount);
                        }
                    }
                }
            }
            if (unitType instanceof CustomUnitConfig) {
                CustomUnitConfig customUnitConfig4 = (CustomUnitConfig) unitType;
                Iterator it5 = customUnitConfig4.f79gh.iterator();
                while (it5.hasNext()) {
                    CustomActionConfig customActionConfig = (CustomActionConfig) it5.next();
                    if (customActionConfig.stringId != null && customActionConfig.stringId.equalsIgnoreCase("setRally")) {
                        for (int i3 = 1; i3 <= 3; i3++) {
                            ArrayList unitsByCount2 = unitType.getUnitsByCount(i3);
                            SetRallyAction setRallyAction = new SetRallyAction();
                            if (customActionConfig.buildTime != -999.0f) {
                                setRallyAction.sortOrder = customActionConfig.buildTime;
                            }
                            unitsByCount2.add(setRallyAction);
                            customUnitConfig4.canBeBuiltByOrTagsAndLogicAndTagsAndLogicOrTags = true;
                            b(unitsByCount2);
                        }
                    } else if (customActionConfig.stringId != null && customActionConfig.stringId.equalsIgnoreCase("reclaim")) {
                        for (int i4 = 1; i4 <= 3; i4++) {
                            ArrayList unitsByCount3 = unitType.getUnitsByCount(i4);
                            ReclaimTargetAction reclaimTargetAction = new ReclaimTargetAction(true);
                            if (customActionConfig.buildTime != -999.0f) {
                                reclaimTargetAction.sortOrder = customActionConfig.buildTime;
                            }
                            unitsByCount3.add(reclaimTargetAction);
                            b(unitsByCount3);
                        }
                    } else if (customActionConfig.stringId != null && customActionConfig.stringId.equalsIgnoreCase("repair")) {
                        for (int i5 = 1; i5 <= 3; i5++) {
                            ArrayList unitsByCount4 = unitType.getUnitsByCount(i5);
                            RepairTargetAction repairTargetAction = new RepairTargetAction();
                            if (customActionConfig.buildTime != -999.0f) {
                                repairTargetAction.sortOrder = customActionConfig.buildTime;
                            }
                            unitsByCount4.add(repairTargetAction);
                            b(unitsByCount4);
                        }
                    } else {
                        UnitType unitTypeByName = null;
                        if (customActionConfig.stringId != null) {
                            unitTypeByName = UnitTypeEnum.getUnitTypeByName(customActionConfig.stringId);
                            if (unitTypeByName == null) {
                                throw new bo("Could not find canBuild target:" + customActionConfig.stringId);
                            }
                        } else if (customActionConfig.aM != BuildType.convert) {
                            throw new bo("'Target' required for action:" + customActionConfig.a());
                        }
                        for (int i6 = 1; i6 <= 3; i6++) {
                            ArrayList unitsByCount5 = unitType.getUnitsByCount(i6);
                            if (customActionConfig.aM == BuildType.build) {
                                if (unitTypeByName.isBuilding() || customActionConfig.isCondition2) {
                                    c0004g = new PlaceBuildingAction(unitTypeByName, customActionConfig.condition12, null);
                                    c0004g.unitAction = ConfigurableCustomAction.a(customActionConfig);
                                } else {
                                    c0004g = new QueueUnitAction(unitTypeByName);
                                    c0004g.unitAction = ConfigurableCustomAction.a(customActionConfig);
                                }
                            } else if (customActionConfig.aM == BuildType.convert) {
                                c0004g = new C0004g(customActionConfig, CustomUnitConfig.a(unitTypeByName));
                            } else {
                                throw new bo("Could not find actionType:" + customActionConfig.aM);
                            }
                            if (customActionConfig.buildTime != -999.0f) {
                                c0004g.sortOrder = customActionConfig.buildTime;
                            }
                            boolean z4 = false;
                            Iterator it6 = unitsByCount5.iterator();
                            while (it6.hasNext()) {
                                if (c0004g.equals((AbstractUnitAction) it6.next())) {
                                    z4 = true;
                                }
                            }
                            if (!z4) {
                                unitsByCount5.add(c0004g);
                            }
                            b(unitsByCount5);
                        }
                    }
                }
            }
            if (unitType instanceof CustomUnitConfig) {
                CustomUnitConfig customUnitConfig5 = (CustomUnitConfig) unitType;
                customUnitConfig5.f40fu = false;
                for (int i7 = 1; i7 <= 3; i7++) {
                    Iterator it7 = unitType.getUnitsByCount(i7).iterator();
                    while (it7.hasNext()) {
                        AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it7.next();
                        if (!(abstractUnitAction instanceof C0004g) && abstractUnitAction.getUnitType() != null) {
                            customUnitConfig5.f40fu = true;
                        }
                    }
                }
                Iterator it8 = customUnitConfig5.p.iterator();
                while (it8.hasNext()) {
                    ((UnitTypeReference) it8.next()).b();
                }
            }
            boolean z5 = gameEngine.isInGameOrLobby() && gameEngine.networkEngine.roomSettings.k;
            for (int i8 = 1; i8 <= 3; i8++) {
                Iterator it9 = unitType.getUnitsByCount(i8).iterator();
                while (it9.hasNext()) {
                    AbstractUnitAction abstractUnitAction2 = (AbstractUnitAction) it9.next();
                    if (abstractUnitAction2.unitAction instanceof ActionWithCost) {
                        GameEngine.setTeamChat("=== ChainedActionConfig already on: " + unitType.getUnitTypeDescriptionShort() + " action:" + abstractUnitAction2.getCostForUnit());
                        abstractUnitAction2.unitAction = ((ActionWithCost) abstractUnitAction2.unitAction).wrappedAction;
                    }
                    if (z5) {
                        com.corrodinggames.rts.game.units.custom.d.b displayText = abstractUnitAction2.getDisplayText();
                        com.corrodinggames.rts.game.units.custom.d.b additionalCost = abstractUnitAction2.getAdditionalCost();
                        if (!displayText.c() && additionalCost == null) {
                            ActionWithCost actionWithCost = new ActionWithCost(abstractUnitAction2.unitAction);
                            abstractUnitAction2.unitAction = actionWithCost;
                            actionWithCost.buildCost = com.corrodinggames.rts.game.units.custom.d.b.a;
                            actionWithCost.resourceCost = displayText;
                        }
                    }
                }
            }
        } catch (bo e2) {
            a(unitType.getUnitTypeDescriptionShort(), e2, unitType);
        } catch (RuntimeException e3) {
            a(unitType.getUnitTypeDescriptionShort(), e3, unitType);
        }
    }

    public static void g() {
        synchronized (o) {
            o();
        }
    }

    private static void o() throws bo, InterruptedException {
        String str;
        CustomUnitConfig.g.clear();
        CustomUnitConfig.f.clear();
        Iterator it = CustomUnitConfig.d.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) it.next();
            if (customUnitConfig.modInfo != null && (str = customUnitConfig.modInfo.firstError) != null) {
                GameEngine.getScaledValue(customUnitConfig.getUnitTypeDescriptionShort() + "(mod:" + customUnitConfig.t() + "): Getting setup while mod has error: " + str);
            }
            Iterator it2 = customUnitConfig.f78gg.iterator();
            while (it2.hasNext()) {
                ((CustomUnitTrigger) it2.next()).runOnce = false;
            }
            customUnitConfig.f57fL.clear();
        }
        Iterator it3 = CustomUnitConfig.d.iterator();
        while (it3.hasNext()) {
            CustomUnitConfig customUnitConfig2 = (CustomUnitConfig) it3.next();
            try {
                if (customUnitConfig2.image_shadow != null) {
                    for (String str2 : customUnitConfig2.image_shadow.split(",")) {
                        String strTrim = str2.trim();
                        UnitType unitTypeA = CustomUnitConfig.a(strTrim, false);
                        if (unitTypeA == null) {
                            throw new bo("Could not find overrideAndReplace target:" + strTrim);
                        }
                        if (unitTypeA instanceof CustomUnitConfig) {
                            GameEngine.logInfo("Replacing:" + unitTypeA.getUnitTypeDescriptionShort() + " with " + customUnitConfig2.getUnitTypeDescriptionShort());
                        }
                        CustomUnitConfig.f.put(unitTypeA, customUnitConfig2);
                    }
                }
            } catch (bo e2) {
                a(customUnitConfig2.getUnitTypeDescriptionShort(), e2, customUnitConfig2);
            }
        }
        for (UnitTypeEnum unitTypeEnum : UnitTypeEnum.values()) {
            a(unitTypeEnum);
        }
        Iterator it4 = CustomUnitConfig.d.iterator();
        while (it4.hasNext()) {
            a((UnitType) it4.next());
        }
        Iterator it5 = CustomUnitConfig.d.iterator();
        while (it5.hasNext()) {
            CustomUnitConfig customUnitConfig3 = (CustomUnitConfig) it5.next();
            Iterator it6 = customUnitConfig3.f78gg.iterator();
            while (it6.hasNext()) {
                CustomUnitTrigger customUnitTrigger = (CustomUnitTrigger) it6.next();
                if (!customUnitTrigger.runOnce) {
                    String str3 = customUnitTrigger.condition + " failed to find target:" + customUnitTrigger.triggerName;
                    customUnitConfig3.q(str3);
                    if (customUnitConfig3.shadowOffsetX >= 1) {
                        GameEngine.logInfo("Converting warning to error (meta.strictLevel=" + customUnitConfig3.shadowOffsetX + ")");
                        customUnitConfig3.p(str3);
                    }
                }
            }
            if (customUnitConfig3.f87gp != null && customUnitConfig3.f87gp.size() > 0) {
                Iterator it7 = customUnitConfig3.f87gp.iterator();
                while (it7.hasNext()) {
                    try {
                        ((CustomUnitActionHandler) it7.next()).b(customUnitConfig3);
                    } catch (bo e3) {
                        a(customUnitConfig3.getUnitTypeDescriptionShort(), e3, customUnitConfig3);
                    }
                }
            }
        }
        Iterator it8 = CustomUnitConfig.d.iterator();
        while (it8.hasNext()) {
            ((CustomUnitConfig) it8.next()).r();
        }
        Collections.sort(CustomUnitConfig.g, new CustomUnitConfigComparator());
    }

    public static CustomUnitConfig a(String str, ModInfo modInfo, String str2, String str3) throws bo, InterruptedException, IOException {
        try {
            long jA = PerformanceProfiler.a();
            AssetInputStream assetInputStreamB = b(str);
            if (assetInputStreamB == null) {
                throw new RuntimeException("Failed to open unit config file:" + str);
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(assetInputStreamB);
            a(jA, ah.iniOpen);
            b++;
            if (modInfo != null) {
                c++;
            }
            GameEngine gameEngine = GameEngine.getInstance();
            String displayTitle = "core units";
            if (modInfo != null) {
                displayTitle = modInfo.getDisplayTitle();
            }
            gameEngine.convertWorldToScreenY("Loading units - " + b + " (" + displayTitle + ")");
            CustomUnitConfig customUnitConfig = parse(str, bufferedInputStream, assetInputStreamB.lastModified(), modInfo, assetInputStreamB, str2, str3);
            long jA2 = PerformanceProfiler.a();
            try {
                bufferedInputStream.close();
                assetInputStreamB.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            a(jA2, ah.iniClose);
            return customUnitConfig;
        } catch (RuntimeException e3) {
            a(str, e3, modInfo);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v163, types: [byte[]] */
    public static void h() {
        GameEngine gameEngine = GameEngine.getInstance();
        ArrayList arrayListLoadAllMods = gameEngine.modManager.loadAllMods();
        j = 0;
        i = 0;
        l = 0;
        k = false;
        long jA = PerformanceProfiler.a();
        for (Texture texture : g.values()) {
            texture.v = false;
            if (texture.a != null) {
                for (Texture texture2 : texture.a) {
                    texture2.v = false;
                }
            }
            if (texture.b != null) {
                for (Texture texture3 : texture.b) {
                    texture3.v = false;
                }
            }
            if (texture.c != null) {
                for (Texture texture4 : texture.c) {
                    texture4.v = false;
                }
            }
        }
        Iterator it = h.values().iterator();
        while (it.hasNext()) {
            ((Sound) it.next()).g = false;
        }
        byte[] bArr = null;
        byte[][] bArr2 = (byte[][]) null;
        ByteBuffer[] byteBufferArr = null;
        try {
            bArr = new byte[8000000];
            bArr[0] = gameEngine.gameModeDifficulty;
            gameEngine.gameModeType = bArr[1];
            bArr2 = new byte[]{new byte[3000000], new byte[3000000]};
            bArr2[0][0] = gameEngine.gameModeDifficulty;
            bArr2[1][0] = gameEngine.gameModeDifficulty;
            if (!GameEngine.isDesktopVersion()) {
                byteBufferArr = new ByteBuffer[]{ByteBuffer.allocateDirect(5000000), ByteBuffer.allocateDirect(5000000), ByteBuffer.allocateDirect(5000000), ByteBuffer.allocateDirect(5000000)};
            }
        } catch (OutOfMemoryError e2) {
            System.gc();
            GameEngine.logInfo("Failed to reserve memory pre-mod load");
        }
        synchronized (CustomUnitConfig.c) {
            CustomUnitConfig.c.clear();
        }
        CustomUnitConfig.d.clear();
        CustomUnitConfig.e = null;
        CustomUnitConfig.f.clear();
        gameEngine.modManager.clearInvalidMods();
        b = 0;
        c = 0;
        synchronized (n) {
            n.clear();
        }
        a(FileHelper.getSourcePath("units"), 1, false, (ModInfo) null, FileHelper.getSourcePath("units"), (String) null);
        if (!GameEngine.isInGameOrLobbyStatic && !gameEngine.isGamePaused) {
            String strM = m();
            if (!FileHelper.isDirectoryNonZip(strM)) {
                GameEngine.logInfo("Modded Custom '" + strM + "' directory not found");
            }
            Iterator it2 = arrayListLoadAllMods.iterator();
            while (it2.hasNext()) {
                ModInfo modInfo = (ModInfo) it2.next();
                if (!modInfo.isFromSteam && modInfo.sourceFolder != null) {
                    String sourceFolderRaw = modInfo.getSourceFolderRaw();
                    if (modInfo.isCoreMod) {
                        sourceFolderRaw = FileHelper.getSourcePath(sourceFolderRaw);
                    }
                    if (modInfo.disabled) {
                        GameEngine.logInfo("Disabled mod at:" + sourceFolderRaw + " (name:" + modInfo.getDisplayTitle() + ")");
                    } else {
                        GameEngine.logInfo("Loading mod at:" + sourceFolderRaw + " (name:" + modInfo.getDisplayTitle() + ")");
                    }
                    a(sourceFolderRaw, 2, true, modInfo, sourceFolderRaw, (String) null);
                }
            }
            Iterator it3 = arrayListLoadAllMods.iterator();
            while (it3.hasNext()) {
                ModInfo modInfo2 = (ModInfo) it3.next();
                if (modInfo2.isFromSteam && modInfo2.sourceFolder != null) {
                    String absolutePath = modInfo2.getAbsolutePath();
                    if (modInfo2.disabled) {
                        GameEngine.logInfo("Disabled workshop mod at:" + absolutePath + " (name:" + modInfo2.getDisplayTitle() + ")");
                    } else {
                        GameEngine.logInfo("Loading workshop mod at:" + absolutePath + " (name:" + modInfo2.getDisplayTitle() + ")");
                    }
                    a(absolutePath, 2, true, modInfo2, absolutePath, (String) null);
                }
            }
        }
        init();
        b(true);
        GameEngine.logInfo("Done loading custom units. image cacheHits:" + j + " image cacheMisses:" + i + " (in: " + PerformanceProfiler.a(jA) + "ms)");
        GameEngine.logInfo("========= Mods data loaded ===========");
        GameEngine.logInfo("Number of mods:" + arrayListLoadAllMods.size());
        Iterator it4 = arrayListLoadAllMods.iterator();
        while (it4.hasNext()) {
            ((ModInfo) it4.next()).logMemoryUsage();
        }
        GameEngine.logInfo("================================");
        if (byteBufferArr != null) {
            byteBufferArr[0] = null;
            byteBufferArr[1] = null;
            byteBufferArr[2] = null;
            byteBufferArr[3] = null;
        }
        if (bArr2 != null) {
            bArr2[0] = null;
            bArr2[1] = null;
        }
        if (bArr != null) {
            bArr[1] = gameEngine.gameModeDifficulty;
            gameEngine.gameModeType = bArr[1];
            System.gc();
            System.gc();
        }
    }

    public static void a(String str, int i2, boolean z, ModInfo modInfo, String str2, String str3) throws bo, InterruptedException, IOException {
        boolean z2 = z && i2 == 1;
        GameEngine gameEngine = GameEngine.getInstance();
        if (modInfo != null) {
            if (modInfo.disabled && !gameEngine.settingsEngine.shouldLoadDisabledModData) {
                modInfo.disabledOrNotLoaded = true;
                return;
            }
            modInfo.disabledOrNotLoaded = false;
        }
        if (modInfo != null && modInfo.disabled) {
            GameEngine.logInfo("Note: Loading disabled mod: " + str);
        }
        FileHelper.getReadPath();
        String[] strArrListFiles = FileHelper.listFiles(str);
        if (strArrListFiles == null) {
            String readPath = FileHelper.getReadPath();
            GameEngine.getScaledValue("readAllCustomUnitConfigs: ERROR");
            GameEngine.getScaledValue("readAllCustomUnitConfigs: Failed to load:" + str);
            if (modInfo != null) {
                if (!modInfo.hasError) {
                    if (readPath == null) {
                        modInfo.firstError = "Failed to list directory, check file permissions";
                        return;
                    } else {
                        modInfo.firstError = "Failed to list directory: " + readPath;
                        return;
                    }
                }
                modInfo.firstWarning = "Failed to list subdirectory: '" + str + "' check file permissions";
                if (readPath != null) {
                    modInfo.firstWarning += ": " + readPath;
                    return;
                }
                return;
            }
            return;
        }
        if (modInfo != null) {
            modInfo.hasError = true;
        }
        if (!z2) {
            for (String str4 : strArrListFiles) {
                if (str4.equalsIgnoreCase("all-units.template")) {
                    str3 = str;
                }
            }
        }
        for (String str5 : strArrListFiles) {
            if (!str5.equals("custom_units_here.txt") && !str5.equals("mods_here_will_be_enabled_by_default.txt") && !str5.equals("__MACOSX")) {
                boolean z3 = false;
                ModInfo modByShortName = modInfo;
                if (z && i2 == 1 && modByShortName == null) {
                    modByShortName = gameEngine.modManager.getModByShortName(str5);
                    if (modByShortName == null) {
                        GameEngine.getScaledValue("readAllCustomUnitConfigs: Could not find linked mod:" + str5);
                        modByShortName = gameEngine.modManager.modInfo;
                    }
                    z3 = true;
                }
                if (str5.toLowerCase(Locale.ENGLISH).endsWith(".ini") && !z2) {
                    String str6 = str + "/" + str5;
                    if (r != modByShortName && modByShortName != null) {
                        r = modByShortName;
                        init();
                        GameEngine.logInfo("Loading units from mod: " + modByShortName.dirName);
                    }
                    if (str5.equalsIgnoreCase("desktop.ini")) {
                        GameEngine.logInfo("Skipping possible system file: " + str6);
                    } else {
                        long jA = PerformanceProfiler.a();
                        a(str6, modByShortName, str2, str3);
                        a(jA, ah.unitParse);
                    }
                } else if (str5.toLowerCase(Locale.ENGLISH).endsWith(".tmx")) {
                    String str7 = str + "/" + str5;
                    GameEngine.logInfo("Found map: " + str7);
                    if (modByShortName != null && modByShortName.canBeDisabled) {
                        gameEngine.modManager.addInvalidMod(str7, modByShortName);
                    } else {
                        GameEngine.logInfo("Skipping map due to mod settings");
                    }
                } else {
                    String str8 = str + "/" + str5;
                    if (i2 < 10) {
                        if (FileHelper.isDirectoryNonZip(str8)) {
                            String str9 = str2;
                            if (str9 == null) {
                                str9 = str8;
                            }
                            long jA2 = -1;
                            if (z3) {
                                jA2 = PerformanceProfiler.a();
                                GameEngine.logInfo("============");
                                GameEngine.logInfo(">>> Mod '" + modByShortName.getPaddedTitle40() + "'" + (modByShortName.isEnabled() ? VariableScope.nullOrMissingString : " (disabled)"));
                            }
                            a(str8, i2 + 1, z, modByShortName, str9, str3);
                            if (z3 && modByShortName != null && modByShortName.isEnabled()) {
                                GameEngine.logInfo("Mod '" + modByShortName.getPaddedTitle40() + "' load took:" + PerformanceProfiler.a(PerformanceProfiler.a(jA2)));
                            }
                        }
                    } else {
                        GameEngine.logInfo("Too many levels:" + str8);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static CustomUnitConfig parse(String str, InputStream inputStream, long j2, ModInfo modInfo, AssetInputStream assetInputStream, String str2, String str3) throws bo, InterruptedException {
        boolean z;
        String strSubstring;
        boolean z2;
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            if (a) {
                String sourceFolderRaw = "CORE";
                if (modInfo != null) {
                    sourceFolderRaw = modInfo.getSourceFolderRaw();
                }
                GameEngine.logInfo("Loading unit config: " + str + " [" + sourceFolderRaw + "]");
            }
            gameEngine.graphicsEngine2.e();
            long jA = PerformanceProfiler.a();
            try {
                IniFile iniFile = new IniFile(inputStream, str);
                a(jA, ah.iniParse);
                CustomUnitConfig customUnitConfig = new CustomUnitConfig();
                if (iniFile.getBoolean("core", "dont_load", (Boolean) false).booleanValue()) {
                    return null;
                }
                customUnitConfig.configPath = str;
                customUnitConfig.generation_delay = assetInputStream.getPath();
                customUnitConfig.generation_free_in_sandbox = customUnitConfig.configPath;
                customUnitConfig.modInfo = modInfo;
                customUnitConfig.onNewMapSpawn_ifUnitIsMissing = str2;
                customUnitConfig.onNewMapSpawn_ifUnitIsPresent = str3;
                e = modInfo;
                f = false;
                if (customUnitConfig.modInfo != null) {
                }
                long jA2 = PerformanceProfiler.a();
                a(customUnitConfig, iniFile, iniFile, str, 0);
                if (customUnitConfig.onNewMapSpawn_ifUnitIsPresent != null) {
                    applyUnitChanges(customUnitConfig, iniFile, customUnitConfig.onNewMapSpawn_ifUnitIsPresent + "/all-units.template", "AUTO units.template", true);
                }
                iniFile.trackRead("core", "copyFrom");
                customUnitConfig.shadowOffsetX = iniFile.b("core", "strictLevel", (Integer) 0).intValue();
                if (customUnitConfig.shadowOffsetX < 0) {
                    throw new bo("[core]strictLevel cannot be < 0");
                }
                if (customUnitConfig.shadowOffsetX > 1) {
                    throw new bo("[core]strictLevel cannot yet be > 1");
                }
                customUnitConfig.f90gs = iniFile.getBoolean("core", "logIfCreditResourceUsed", (Boolean) false).booleanValue();
                iniFile.trackRead("core", "dont_load");
                iniFile.getString("core", "class", "CustomUnitMetadata");
                Iterator it = iniFile.c("@copyFrom_skipThisSection").iterator();
                while (it.hasNext()) {
                    iniFile.trackRead((String) it.next(), "@copyFrom_skipThisSection");
                }
                Iterator it2 = iniFile.c("@copyFromSection").iterator();
                while (it2.hasNext()) {
                    String str4 = (String) it2.next();
                    a(customUnitConfig, iniFile, str4, str4, 0);
                }
                com.corrodinggames.rts.game.units.custom.f.a.a(customUnitConfig, iniFile);
                String string = iniFile.getString("core", "overrideResourceLoadPath", (String) null);
                if (string != null) {
                    customUnitConfig.generation_free_in_sandbox = a(customUnitConfig, str, string);
                }
                a(jA2, ah.iniSetup);
                customUnitConfig.onNewMapSpawn = iniFile.getValueStrict("core", "name");
                customUnitConfig.generation_unit = iniFile.getHash();
                if (customUnitConfig.onNewMapSpawn.equals("self")) {
                    throw new bo("Unit name: " + customUnitConfig.onNewMapSpawn + " is reserved");
                }
                if (customUnitConfig.onNewMapSpawn.startsWith("self.")) {
                    throw new bo("Unit name cannot start with self.");
                }
                String string2 = iniFile.getString("core", "altNames", (String) null);
                if (string2 != null && !string2.equalsIgnoreCase("NONE")) {
                    for (String str5 : string2.split(",")) {
                        customUnitConfig.autoTriggerAction.add(str5.trim());
                    }
                }
                customUnitConfig.image_shield = AnimationTag.a(iniFile.getString("core", "tags", (String) null));
                if (customUnitConfig.shadowOffsetX >= 1 && customUnitConfig.image_shield != null) {
                    for (AnimationTag animationTag : customUnitConfig.image_shield.a) {
                        if (animationTag.tagName.contains(" ")) {
                            throw new bo("(strictLevel 1) [core]tags: space in tag: '" + animationTag.tagName + "'");
                        }
                    }
                }
                customUnitConfig.image_shadow = iniFile.getString("core", "overrideAndReplace", (String) null);
                if (customUnitConfig.image_shadow != null && customUnitConfig.image_shadow.equalsIgnoreCase("NONE")) {
                    customUnitConfig.image_shadow = null;
                }
                String string3 = iniFile.getString("core", "defineUnitMemory", (String) null);
                if (string3 != null) {
                    customUnitConfig.r.addDefineValue(customUnitConfig, "core", "defineUnitMemory", string3);
                    if (customUnitConfig.r.hasArrays()) {
                        customUnitConfig.a("1.15p11", 115011, "core", "Memory arrays (in defineUnitMemory)");
                    }
                }
                Iterator it3 = iniFile.k("core", "@memory ").iterator();
                while (it3.hasNext()) {
                    String str6 = (String) it3.next();
                    String strTrim = str6.substring("@memory ".length()).trim();
                    String string4 = iniFile.getString("core", str6, (String) null);
                    if (string4 != null) {
                        if (!string4.contains(",")) {
                            customUnitConfig.r.addSingleDefine(customUnitConfig, strTrim, string4, "core", str6);
                            if (customUnitConfig.r.hasArrays()) {
                                customUnitConfig.a("1.15p11", 115011, "core", "Memory arrays (in " + str6 + ")");
                            }
                        } else {
                            throw new bo("[core]" + str6 + ": Only a single variable can be defined per @memory");
                        }
                    }
                }
                customUnitConfig.teamColors = (ad) iniFile.getEnum("core", "onNewMapSpawn", (Enum) null, ad.class);
                customUnitConfig.transportUnitsHealBy = iniFile.getFloat("core", "globalScale", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.o(customUnitConfig.generation_delay);
                if (customUnitConfig.onNewMapSpawn.equals("missing")) {
                    if (modInfo == null) {
                        GameEngine.logInfo("Setting missingPlaceHolder");
                        CustomUnitConfig.instance = customUnitConfig;
                    } else {
                        GameEngine.logInfo("Not setting missingPlaceHolder, as we are in a mod");
                    }
                }
                customUnitConfig.baseClassName = iniFile.getString("core", "displayLocaleKey", (String) null);
                customUnitConfig.internalName = a(iniFile, "core", "displayText", (String) null);
                customUnitConfig.displayName = a(iniFile, "core", "displayDescription", (String) null);
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicAndTags = iniFile.getBoolean("core", "isBio", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicOrTags = iniFile.getBoolean("core", "isBug", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogicAndTags = iniFile.getBoolean("core", "isPickableStartingUnit", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogicAndTags = iniFile.getBoolean("core", "startFallingWhenStartingUnit", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogic = iniFile.getBoolean("core", "stayNeutral", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogic = iniFile.getBoolean("core", "createNeutral", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicOrTags = iniFile.getBoolean("core", "allowCaptureWhenNeutralByAI", (Boolean) false).booleanValue();
                if (iniFile.getBoolean("core", "createOnNeutralTeam", (Boolean) false).booleanValue()) {
                    customUnitConfig.canBeBuiltByAndTagsOrLogic = true;
                }
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTags = iniFile.getBoolean("core", "whileNeutralTransportAnyTeam", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicOrTags = iniFile.getBoolean("core", "whileNeutralConvertToTransportedTeam", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicAndTags = iniFile.getBoolean("core", "convertToNeutralIfNotTransporting", (Boolean) false).booleanValue();
                if (customUnitConfig.canBeBuiltByAndTagsAndLogicAndTags) {
                    customUnitConfig.canBeBuiltByAndTagsAndLogic = true;
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTags = iniFile.getBoolean("core", "createOnAggressiveTeam", (Boolean) false).booleanValue();
                customUnitConfig.transportUnitsKillOnDeath = iniFile.getBoolean("core", "showInEditor", (Boolean) true).booleanValue();
                customUnitConfig.turretSize = iniFile.b("graphics", "total_frames", (Integer) 1).intValue();
                if (customUnitConfig.turretSize < 1) {
                    throw new bo("TOTAL_FRAMES cannot be: " + customUnitConfig.turretSize + " (must be 1 or more)");
                }
                customUnitConfig.turretRotateWithBody = iniFile.b("graphics", "frame_width", (Integer) (-1)).intValue();
                customUnitConfig.X = iniFile.b("graphics", "frame_height", (Integer) (-1)).intValue();
                customUnitConfig.lockTurretWithBody = iniFile.b("graphics", "default_frame", (Integer) 0).intValue();
                customUnitConfig.maxMass = iniFile.b("graphics", "image_offsetX", (Integer) 0).intValue();
                customUnitConfig.techLevel = iniFile.b("graphics", "image_offsetY", (Integer) 0).intValue();
                customUnitConfig.armour = iniFile.getFloat("graphics", "image_offsetH", Float.valueOf(0.0f)).floatValue();
                if (customUnitConfig.maxMass != 0 || customUnitConfig.techLevel != 0 || customUnitConfig.armour != 0.0f) {
                    customUnitConfig.armourMinDamageToKeep = true;
                }
                customUnitConfig.baseDamage = com.corrodinggames.rts.game.o.pureGreen;
                if (iniFile.getBoolean("graphics", "teamColorsUseHue", (Boolean) false).booleanValue()) {
                    customUnitConfig.baseDamage = com.corrodinggames.rts.game.o.hueAdd;
                }
                String string5 = iniFile.getString("graphics", "teamColoringMode", (String) null);
                if (string5 != null) {
                    if (iniFile.getBoolean("graphics", "teamColorsUseHue", (Boolean) null) != null) {
                        throw new bo("Cannot use teamColoringMode and teamColorsUseHue at the same time");
                    }
                    if (string5.equalsIgnoreCase("pureGreen")) {
                        customUnitConfig.baseDamage = com.corrodinggames.rts.game.o.pureGreen;
                    } else if (string5.equalsIgnoreCase("hueAdd")) {
                        customUnitConfig.baseDamage = com.corrodinggames.rts.game.o.hueAdd;
                    } else if (string5.equalsIgnoreCase("hueShift")) {
                        customUnitConfig.baseDamage = com.corrodinggames.rts.game.o.hueShift;
                    } else if (string5.equalsIgnoreCase("disabled")) {
                        customUnitConfig.baseDamage = com.corrodinggames.rts.game.o.disabled;
                    } else {
                        throw new bo("Unknown teamColoringMode:" + string5);
                    }
                }
                customUnitConfig.turretMultiTargeting = iniFile.getBoolean("graphics", "imageSmoothing", (Boolean) false).booleanValue();
                customUnitConfig.alsoUseTurretImageForOtherSide = iniFile.getBoolean("graphics", "imageSmoothingWhenZoomedIn", (Boolean) false).booleanValue();
                customUnitConfig.lockTurretWithBody_ignoreBaseTurret = iniFile.getLogicBoolean(customUnitConfig, "graphics", "isVisible", (LogicBoolean) null);
                if (customUnitConfig.lockTurretWithBody_ignoreBaseTurret == LogicBoolean.trueBoolean) {
                    customUnitConfig.lockTurretWithBody_ignoreBaseTurret = null;
                }
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.m = iniFile.getBoolean("graphics", "isVisibleToEnemies", (Boolean) true).booleanValue();
                customUnitConfig.baseTexture = customUnitConfig.a(customUnitConfig.generation_free_in_sandbox, iniFile.getValueStrict("graphics", "image"), customUnitConfig.turretMultiTargeting, "graphics", "image");
                if (customUnitConfig.baseTexture == null) {
                    throw new bo("Main unit image must be set on custom unit");
                }
                customUnitConfig.hp = iniFile.getBoolean("graphics", "image_floatingPointSize", (Boolean) false).booleanValue();
                customUnitConfig.maxHp = customUnitConfig.baseTexture.m() / customUnitConfig.turretSize;
                customUnitConfig.mass = customUnitConfig.baseTexture.l();
                if (customUnitConfig.maxHp < 1) {
                    customUnitConfig.maxHp = 1;
                }
                if (customUnitConfig.turretRotateWithBody > 0) {
                    customUnitConfig.maxHp = customUnitConfig.turretRotateWithBody;
                }
                if (customUnitConfig.X > 0) {
                    customUnitConfig.mass = customUnitConfig.X;
                    if (customUnitConfig.mass < customUnitConfig.baseTexture.l()) {
                        customUnitConfig.turretTurnSpeed = customUnitConfig.baseTexture.m() / customUnitConfig.maxHp;
                        if (customUnitConfig.turretTurnSpeed < 1) {
                            customUnitConfig.turretTurnSpeed = 1;
                        }
                    }
                }
                customUnitConfig.disableCustomShields = customUnitConfig.a(iniFile, "graphics", "image_back");
                customUnitConfig.shield = iniFile.getBoolean("graphics", "image_back_always_use_full_image", (Boolean) false).booleanValue();
                customUnitConfig.maxShield = customUnitConfig.a(iniFile, "graphics", "image_wreak");
                customUnitConfig.shieldRegen = customUnitConfig.a(iniFile, "graphics", "image_turret");
                customUnitConfig.energy = LandUnit.landUnitIconTextures;
                String string6 = iniFile.getString("graphics", "image_shadow", "NONE");
                if (string6.equalsIgnoreCase("AUTO")) {
                    String str7 = "[autoShadow:" + customUnitConfig.maxHp + "," + customUnitConfig.mass + "]" + customUnitConfig.baseTexture.d + "-" + customUnitConfig.baseTexture.e;
                    Texture textureC = c(str7);
                    if (textureC != null) {
                        customUnitConfig.shieldRegenMoving = textureC;
                    } else {
                        customUnitConfig.shieldRegenMoving = BaseUnit.attackUnit(customUnitConfig.baseTexture, customUnitConfig.maxHp, customUnitConfig.mass);
                        a_texture(customUnitConfig.shieldRegenMoving);
                        if (customUnitConfig.shieldRegenMoving != null) {
                            a(str7, customUnitConfig.shieldRegenMoving);
                        }
                    }
                } else if (string6.equalsIgnoreCase("AUTO_ANIMATED")) {
                    String str8 = "[autoShadowAnimated:" + customUnitConfig.maxHp + "," + customUnitConfig.mass + "]" + customUnitConfig.baseTexture.d + "-" + customUnitConfig.baseTexture.e;
                    Texture textureC2 = c(str8);
                    if (textureC2 != null) {
                        customUnitConfig.shieldRegenMoving = textureC2;
                    } else {
                        customUnitConfig.shieldRegenMoving = BaseUnit.attackUnit(customUnitConfig.baseTexture, customUnitConfig.baseTexture.m(), customUnitConfig.baseTexture.l());
                        a_texture(customUnitConfig.shieldRegenMoving);
                        if (customUnitConfig.shieldRegenMoving != null) {
                            a(str8, customUnitConfig.shieldRegenMoving);
                        }
                    }
                    customUnitConfig.shieldDisplayOnlyDeflection = true;
                } else {
                    customUnitConfig.shieldRegenMoving = customUnitConfig.a(customUnitConfig.generation_free_in_sandbox, string6, customUnitConfig.turretMultiTargeting, "graphics", "image_shadow");
                }
                if (iniFile.getBoolean("graphics", "image_shadow_frames", (Boolean) false).booleanValue()) {
                    customUnitConfig.shieldDisplayOnlyDeflection = true;
                }
                customUnitConfig.startShieldAtZero = customUnitConfig.a(customUnitConfig.baseTexture, customUnitConfig.baseDamage);
                customUnitConfig.isBuiltFromSpawner = iniFile.getBoolean("graphics", "teamColorsOnTurret", (Boolean) false).booleanValue();
                if (customUnitConfig.isBuiltFromSpawner && customUnitConfig.shieldRegen != null) {
                    customUnitConfig.maxEnergy = customUnitConfig.a(customUnitConfig.shieldRegen, customUnitConfig.baseDamage);
                }
                float fFloatValue = iniFile.getFloat("graphics", "scaleImagesTo", Float.valueOf(-1.0f)).floatValue();
                if (fFloatValue > 0.0f) {
                    customUnitConfig.targetOwnTeam = (fFloatValue * customUnitConfig.transportUnitsHealBy) / customUnitConfig.maxHp;
                }
                float fFloatValue2 = iniFile.getFloat("graphics", "imageScale", Float.valueOf(1.0f)).floatValue();
                if (fFloatValue2 != 1.0f) {
                    customUnitConfig.targetOwnTeam *= fFloatValue2;
                }
                float fFloatValue3 = iniFile.getFloat("graphics", "scaleTurretImagesTo", Float.valueOf(-1.0f)).floatValue();
                if (fFloatValue3 > 0.0f) {
                    float f2 = fFloatValue3 * customUnitConfig.transportUnitsHealBy;
                    if (customUnitConfig.shieldRegen == null) {
                        throw new RuntimeException("scaleTurretImagesTo needs image_turret set");
                    }
                    customUnitConfig.targetNeutralTeam = f2 / customUnitConfig.shieldRegen.p;
                }
                float fFloatValue4 = iniFile.getFloat("graphics", "turretImageScale", Float.valueOf(1.0f)).floatValue();
                if (fFloatValue4 != 1.0f) {
                    customUnitConfig.targetNeutralTeam *= fFloatValue4;
                }
                customUnitConfig.energyRegen = ExperimentalHoverTank.e;
                Texture textureA = customUnitConfig.a(iniFile, "graphics", "image_shield");
                if (textureA != null) {
                    customUnitConfig.energyRegen = textureA;
                    customUnitConfig.energyRegenWhenRecharging = true;
                }
                customUnitConfig.energyNeedsToRechargeToFull = customUnitConfig.a(iniFile, "graphics", "icon_build", false);
                float fM = customUnitConfig.baseTexture.m() * customUnitConfig.targetOwnTeam;
                float fL = customUnitConfig.baseTexture.l() * customUnitConfig.targetOwnTeam;
                if (fM / 2.0f > 90.0f || fL / 2.0f > 90.0f) {
                    customUnitConfig.tech = new Rect();
                    customUnitConfig.tech.a = (int) ((-fM) / 2.0f);
                    customUnitConfig.tech.c = (int) (fM / 2.0f);
                    customUnitConfig.tech.b = (int) ((-fL) / 2.0f);
                    customUnitConfig.tech.d = (int) (fL / 2.0f);
                    customUnitConfig.isHover = true;
                }
                Iterator it4 = iniFile.m("resource_", "global_resource_").iterator();
                while (it4.hasNext()) {
                    String str9 = (String) it4.next();
                    if (str9.startsWith("resource_")) {
                        strSubstring = str9.substring("resource_".length());
                        z2 = false;
                    } else {
                        strSubstring = str9.substring("global_resource_".length());
                        z2 = true;
                    }
                    String strTrim2 = strSubstring.trim();
                    if (strTrim2.contains(" ")) {
                        throw new RuntimeException("[" + str9 + "] resource codename cannot contain a space");
                    }
                    if (strTrim2.contains("=") || strTrim2.contains("|") || strTrim2.contains(":") || strTrim2.contains(",") || strTrim2.contains("(") || strTrim2.contains(")") || strTrim2.contains("<") || strTrim2.contains(">") || strTrim2.contains("$")) {
                        throw new RuntimeException("[" + str9 + "] resource codename cannot contain the symbols: =|:,()<>$");
                    }
                    com.corrodinggames.rts.game.units.custom.e.d dVar = new com.corrodinggames.rts.game.units.custom.e.d(z2);
                    dVar.a(customUnitConfig, iniFile, str9, strTrim2);
                    if (customUnitConfig.k(dVar.a) != null) {
                        throw new RuntimeException("[" + str9 + "] resource with name:" + dVar.a + " already exists in this file");
                    }
                    customUnitConfig.j.add(dVar);
                }
                Iterator it5 = customUnitConfig.j.iterator();
                while (it5.hasNext()) {
                    ((com.corrodinggames.rts.game.units.custom.e.d) it5.next()).a(customUnitConfig);
                }
                if (gameEngine.getTeamColorPlayerWithAlpha3()) {
                    com.corrodinggames.rts.game.units.custom.b.l.a(customUnitConfig, iniFile);
                    com.corrodinggames.rts.game.units.custom.b.j.a(customUnitConfig, iniFile);
                }
                com.corrodinggames.rts.game.units.custom.b.m.a(customUnitConfig, iniFile);
                customUnitConfig.startInAggressiveTeam = iniFile.b("core", "autoTriggerCooldownTime", Float.valueOf(60.0f)).floatValue();
                if (customUnitConfig.startInAggressiveTeam < 0.0f) {
                    throw new RuntimeException("autoTriggerCooldownTime cannot be < 0");
                }
                if (customUnitConfig.startInAggressiveTeam > 120.0f) {
                    throw new RuntimeException("autoTriggerCooldownTime cannot be more than 2 seconds");
                }
                if (!iniFile.getBoolean("core", "autoTriggerCooldownTime_allowDangerousHighCPU", (Boolean) false).booleanValue() && customUnitConfig.startInAggressiveTeam < 5.0f) {
                    throw new RuntimeException("autoTriggerCooldownTime cannot be this low (without override). Note this cooldown is only applied after triggering an action not for the detection.");
                }
                customUnitConfig.startInNeutralTeam = (UpdateFrequency) iniFile.getEnum("core", "autoTriggerCheckRate", UpdateFrequency.everyFrame, UpdateFrequency.class);
                customUnitConfig.canBeBuiltByUnit = iniFile.getBoolean("core", "autoTriggerCheckWhileNotBuilt", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.b = iniFile.g("core", "mass");
                customUnitConfig.canBeBuiltByFactory = iniFile.getBoolean("core", "availableInDemo", (Boolean) true).booleanValue();
                customUnitConfig.canBeBuiltByBuilding = iniFile.getBoolean("core", "isLocked", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAir = iniFile.getBoolean("core", "isLockedIfGameModeNoNuke", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByLand = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, "core", "price", false);
                customUnitConfig.generation_resources = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, "core", "reclaimPrice", (com.corrodinggames.rts.game.units.custom.d.b) null);
                customUnitConfig.canBeBuiltByExperimental = com.corrodinggames.rts.game.units.custom.d.b.b(customUnitConfig, iniFile, "core", "streamingCost", null);
                boolean zBooleanValue = iniFile.getBoolean("core", "switchPriceWithStreamingCost", (Boolean) false).booleanValue();
                if (zBooleanValue) {
                    if (customUnitConfig.canBeBuiltByExperimental != null) {
                        throw new RuntimeException("[core]streamingCost and switchPriceWithStreamingCost=true cannot be used at the same time");
                    }
                    customUnitConfig.canBeBuiltByExperimental = com.corrodinggames.rts.game.units.custom.d.b.b(customUnitConfig, iniFile, "core", "price", null);
                    customUnitConfig.canBeBuiltByLand = com.corrodinggames.rts.game.units.custom.d.b.a;
                }
                customUnitConfig.canBeBuiltByBio = iniFile.d("core", "buildSpeed", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByTurret = iniFile.b("core", "techLevel", (Integer) 1).intValue();
                if (customUnitConfig.canBeBuiltByTurret > 3) {
                    throw new RuntimeException("techLevel cannot be greater than max tech level of:3");
                }
                if (customUnitConfig.canBeBuiltByTurret < 1) {
                    throw new RuntimeException("techLevel cannot be less than 1, it is:" + customUnitConfig.canBeBuiltByTurret);
                }
                customUnitConfig.canBeBuiltByExtractor = iniFile.getBoolean("core", "experimental", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndLogic = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, "core", "borrowResourcesWhileAlive", true);
                customUnitConfig.canBeBuiltByOrTagsAndLogic = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, "core", "borrowResourcesWhileBuilt", true);
                customUnitConfig.canBeBuiltByCommander = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, "core", "generation_resources", true);
                int iIntValue = iniFile.b("core", "generation_credits", (Integer) 0).intValue();
                if (iIntValue != 0) {
                    customUnitConfig.canBeBuiltByCommander = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig.canBeBuiltByCommander, com.corrodinggames.rts.game.units.custom.d.b.a(iIntValue));
                }
                customUnitConfig.canBeBuiltByNotTags = iniFile.b("core", "generation_delay", (Integer) 40).intValue();
                if (customUnitConfig.canBeBuiltByNotTags == 0) {
                    customUnitConfig.canBeBuiltByNotTags = 1;
                }
                if (customUnitConfig.canBeBuiltByNotTags < 0) {
                    throw new RuntimeException("[core]generation_delay cannot be < 0");
                }
                customUnitConfig.canBeBuiltByOrTags = 40.0f / customUnitConfig.canBeBuiltByNotTags;
                if (!customUnitConfig.canBeBuiltByCommander.c()) {
                    customUnitConfig.canBeBuiltByCondition = new com.corrodinggames.rts.game.units.custom.e.f();
                    customUnitConfig.canBeBuiltByCondition.a(customUnitConfig.canBeBuiltByCommander);
                    customUnitConfig.canBeBuiltByCondition.a(customUnitConfig.canBeBuiltByOrTags);
                    customUnitConfig.canBeBuiltByBuilder = true;
                }
                if (!customUnitConfig.canBeBuiltByCondition.c()) {
                    Iterator it6 = customUnitConfig.canBeBuiltByCondition.b.iterator();
                    while (it6.hasNext()) {
                        com.corrodinggames.rts.game.units.custom.e.e eVar = (com.corrodinggames.rts.game.units.custom.e.e) it6.next();
                        if (!eVar.a.c() && eVar.a.d()) {
                            if (customUnitConfig.canBeBuiltByTags == com.corrodinggames.rts.game.units.custom.e.f.a) {
                                customUnitConfig.canBeBuiltByTags = new com.corrodinggames.rts.game.units.custom.e.f();
                            }
                            customUnitConfig.canBeBuiltByTags.b(eVar.a, eVar.b);
                        }
                    }
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogic = iniFile.getLogicBoolean(customUnitConfig, "core", "generation_active", LogicBoolean.trueBoolean);
                customUnitConfig.a(customUnitConfig.canBeBuiltByCommander);
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTags = iniFile.getFloat("core", "resourceRate", Float.valueOf(0.0f)).floatValue();
                if (zBooleanValue && customUnitConfig.canBeBuiltByOrTagsOrLogicAndTags != 0.0f) {
                    throw new RuntimeException("To avoid mistakes [core]resourceRate cannot be used with switchPriceWithStreamingCost=true");
                }
                String string7 = iniFile.getString("core", "updateUnitMemory", (String) null);
                if (string7 != null) {
                    customUnitConfig.canBeBuiltByAndTags = VariableScope.createMemoryWriter(string7, customUnitConfig, "core", "updateUnitMemory");
                }
                customUnitConfig.canBeBuiltByOrLogic = iniFile.b("core", "updateUnitMemoryRate", Float.valueOf(60.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTags = iniFile.b("core", "resourceMaxConcurrentReclaimingThis", (Integer) Integer.MAX_VALUE).intValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTags = iniFile.getAnimationSet(customUnitConfig, "core", "similarResourcesHaveTag", (AnimationSet) null);
                customUnitConfig.f9do = bl.a(customUnitConfig, iniFile.getString("core", "soundOnAttackOrder", (String) null));
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTags = bl.a(customUnitConfig, iniFile.getString("core", "soundOnMoveOrder", (String) null));
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTags = bl.a(customUnitConfig, iniFile.getString("core", "soundOnNewSelection", (String) null));
                String string8 = iniFile.getString("graphics", "drawLayer", (String) null);
                if (string8 != null) {
                    if (string8.equals("experimentals")) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 4;
                    } else if (string8.equals("underwater") || string8.equals("bottom")) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 1;
                    } else if (string8.equals("ground")) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 2;
                    } else if (string8.equals("ground2")) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 3;
                    } else if (string8.equals("air")) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 5;
                    } else if (string8.equals("top")) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 10;
                    } else if (string8.equals("wreaks")) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 0;
                    } else {
                        throw new RuntimeException("unknown drawLayer:" + string8);
                    }
                }
                customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsOrLogic = iniFile.getFloat("graphics", "shadowOffsetX", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsAndLogic = iniFile.getFloat("graphics", "shadowOffsetY", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicAndTags = iniFile.getBoolean("graphics", "rotate_with_direction", (Boolean) true).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTags = iniFile.getBoolean("graphics", "lock_body_rotation_with_main_turret", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTags = iniFile.getBoolean("graphics", "lock_shadow_rotation_with_main_turret", Boolean.valueOf(customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTags)).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogic = iniFile.getBoolean("graphics", "lock_leg_rotation_with_main_turret", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogic = iniFile.getFloat("graphics", "whenBeingBuiltMakeTransparentTill", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogic = CustomUnitDirectionConfig.a(customUnitConfig, iniFile, "graphics", "animation_", false);
                Iterator it7 = iniFile.e("effect_").iterator();
                while (it7.hasNext()) {
                    String str10 = (String) it7.next();
                    ay ayVar = new ay(str10.substring("effect_".length()));
                    ayVar.a(customUnitConfig, iniFile, str10);
                    customUnitConfig.f75gd.add(ayVar);
                }
                Iterator it8 = customUnitConfig.f75gd.iterator();
                while (it8.hasNext()) {
                    ay ayVar2 = (ay) it8.next();
                    if (ayVar2.alsoEmitEffects != null) {
                        ayVar2.alsoEmitEffects.c();
                    }
                    if (ayVar2.alsoEmitEffectsOnDeath != null) {
                        ayVar2.alsoEmitEffectsOnDeath.c();
                    }
                    if (ayVar2.ifSpawnFailsEmitEffects != null) {
                        ayVar2.ifSpawnFailsEmitEffects.c();
                    }
                    if (ayVar2.trailEffect != null) {
                        ayVar2.trailEffect.c();
                    }
                }
                customUnitConfig.targetAllyTeam = iniFile.getBoolean("graphics", "splastEffect", (Boolean) false).booleanValue();
                customUnitConfig.canAttackCondition = iniFile.getBoolean("graphics", "dustEffect", (Boolean) false).booleanValue();
                customUnitConfig.targetEnemyTeam = iniFile.getBoolean("graphics", "splastEffectReverse", (Boolean) true).booleanValue();
                customUnitConfig.canAttackWhileGarrisoned = iniFile.getBoolean("graphics", "dustEffectReverse", (Boolean) true).booleanValue();
                customUnitConfig.targetGroundOnlyLast = customUnitConfig.canAttackCondition || customUnitConfig.targetAllyTeam;
                String string9 = iniFile.getString("graphics", "movementEffect", (String) null);
                if (string9 != null) {
                    customUnitConfig.canBeAttacked = customUnitConfig.a(string9, (CustomUnitSpawnList) null);
                    if (customUnitConfig.canBeAttacked != null && customUnitConfig.canBeAttacked.a()) {
                        customUnitConfig.targetGroundOnlyLast = true;
                    }
                }
                String string10 = iniFile.getString("graphics", "movementEffectReverse", (String) null);
                if (string10 != null) {
                    customUnitConfig.isSelectable = customUnitConfig.a(string10, (CustomUnitSpawnList) null);
                    if (customUnitConfig.isSelectable != null && customUnitConfig.isSelectable.a()) {
                        customUnitConfig.targetGroundOnlyLast = true;
                    }
                }
                customUnitConfig.showOnMinimapToEnemies = iniFile.getFloat("graphics", "movementEffectRate", Float.valueOf(11.0f)).floatValue();
                customUnitConfig.showOnMinimap = iniFile.getBoolean("graphics", "movementEffectReverseFlipEffects", (Boolean) false).booleanValue();
                customUnitConfig.showOnHpHover = iniFile.getFloat("graphics", "repairEffectRate", Float.valueOf(5.0f)).floatValue();
                String string11 = iniFile.getString("graphics", "repairEffect", (String) null);
                if (string11 != null) {
                    customUnitConfig.showInEditor = customUnitConfig.a(string11, (CustomUnitSpawnList) null);
                    if (customUnitConfig.showInEditor != null && customUnitConfig.showInEditor.b()) {
                        customUnitConfig.showActionsAndWaypoints = true;
                    }
                }
                String string12 = iniFile.getString("graphics", "repairEffectAtTarget", (String) null);
                if (string12 != null) {
                    customUnitConfig.stayNeutral = customUnitConfig.a(string12, (CustomUnitSpawnList) null);
                    if (customUnitConfig.stayNeutral != null && customUnitConfig.stayNeutral.b()) {
                        customUnitConfig.showActionsAndWaypoints = true;
                    }
                }
                customUnitConfig.createOnAggressiveTeam = iniFile.getFloat("graphics", "reclaimEffectRate", Float.valueOf(5.0f)).floatValue();
                String string13 = iniFile.getString("graphics", "reclaimEffect", (String) null);
                if (string13 != null) {
                    customUnitConfig.createOnNeutralTeam = customUnitConfig.a(string13, (CustomUnitSpawnList) null);
                    if (customUnitConfig.createOnNeutralTeam != null && customUnitConfig.createOnNeutralTeam.b()) {
                        customUnitConfig.createNeutral = true;
                    }
                }
                String string14 = iniFile.getString("graphics", "reclaimEffectAtTarget", (String) null);
                if (string14 != null) {
                    customUnitConfig.createOnSameTeamAsParent = customUnitConfig.a(string14, (CustomUnitSpawnList) null);
                    if (customUnitConfig.createOnSameTeamAsParent != null && customUnitConfig.createOnSameTeamAsParent.b()) {
                        customUnitConfig.createNeutral = true;
                    }
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTags.a(customUnitConfig, iniFile, "graphics", "animation_" + customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTags.animationName + "_");
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTags.a(customUnitConfig, iniFile, "graphics", "animation_" + customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTags.animationName + "_");
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTags.a(customUnitConfig, iniFile, "graphics", "animation_" + customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTags.animationName + "_");
                Iterator it9 = iniFile.e("animation_").iterator();
                while (it9.hasNext()) {
                    String str11 = (String) it9.next();
                    AnimationConfig animationConfig = new AnimationConfig(str11.substring("animation_".length()));
                    animationConfig.a(customUnitConfig, iniFile, str11, VariableScope.nullOrMissingString);
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTags.add(animationConfig);
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTags = customUnitConfig.loadData(CustomUnitAction.move, customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTags, true);
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTags = customUnitConfig.loadData(CustomUnitAction.idle, customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTags, true);
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTags = customUnitConfig.loadData(CustomUnitAction.attack, customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTags, true);
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTags = customUnitConfig.a(CustomUnitAction.underConstruction);
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTags = customUnitConfig.a(CustomUnitAction.underConstructionWithLinkedBuiltTime);
                if (customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTags != null && customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTags != null) {
                    throw new RuntimeException("Cannot use underConstruction and underConstructionWithLinkedBuiltTime animations at the same time");
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTags = customUnitConfig.a(CustomUnitAction.created);
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTags = customUnitConfig.a(CustomUnitAction.queuedUnits);
                if (customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTags != null) {
                    customUnitConfig.isFactory = true;
                }
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTags = customUnitConfig.a(CustomUnitAction.repair);
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTags = customUnitConfig.a(CustomUnitAction.reclaim);
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.c = iniFile.g("core", "maxHp");
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.g = iniFile.b("core", "maxShield", (Integer) 0).intValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogic = iniFile.getBoolean("core", "startShieldAtZero", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.h = iniFile.getFloat("core", "shieldRegen", Float.valueOf(0.25f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogic = iniFile.getBoolean("core", "shieldDisplayOnlyDeflection", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogic = iniFile.getFloat("core", "shieldDeflectionDisplayRate", Float.valueOf(4.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.l = iniFile.getFloat("core", "armour", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogic = iniFile.getFloat("core", "armourMinDamageToKeep", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.d = iniFile.getFloat("core", "energyMax", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogic = iniFile.getBoolean("core", "startEnergyAtZero", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogic = iniFile.getFloat("core", "energyRegen", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogic = iniFile.getFloat("core", "energyStartingPercentage", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogic = iniFile.getBoolean("core", "energyNeedsToRechargeToFull", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogic = iniFile.getFloat("core", "energyRegenWhenRecharging", Float.valueOf(customUnitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogic)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogic = a(iniFile, "core", "energyDisplayName", (String) null);
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic = iniFile.g("core", "radius");
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsAndLogicAndTags = iniFile.b("core", "displayRadius", Integer.valueOf(customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic)).intValue();
                float f3 = customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic;
                if (f3 < 6.0f) {
                    f3 = 6.0f;
                }
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogicOrTags = iniFile.getFloat("core", "uiTargetRadius", Float.valueOf(f3)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogicAndTags = iniFile.b("core", "shieldRenderRadius", Integer.valueOf(customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic)).intValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogicOrTags = iniFile.b("core", "buildingSelectionOffset", (Integer) 0).intValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogic = iniFile.getRect("core", "footprint", customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogic);
                customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogicOrTags = iniFile.getRect("core", "constructionFootprint", customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogicOrTags);
                customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogicAndTags.a(customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogic);
                customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogicAndTags = iniFile.getRect("core", "displayFootprint", customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogicAndTags);
                customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsOrLogicOrTags = iniFile.getFloat("core", "buildingToFootprintOffsetX", Float.valueOf(10.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsOrLogicAndTags = iniFile.getFloat("core", "buildingToFootprintOffsetY", Float.valueOf(10.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic = (int) (customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic * customUnitConfig.transportUnitsHealBy);
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsAndLogicAndTags = (int) (customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsAndLogicAndTags * customUnitConfig.transportUnitsHealBy);
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.n = iniFile.b("core", "fogOfWarSightRange", (Integer) 15).intValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogicAndTags = iniFile.b("core", "fogOfWarSightRangeWhileNotBuilt", (Integer) (-1)).intValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogicOrTags = iniFile.getFloat("core", "exit_x", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogicAndTags = iniFile.getFloat("core", "exit_y", Float.valueOf(9.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags = iniFile.getFloat("core", "exit_dirOffset", (Float) null);
                customUnitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicAndTags = iniFile.getFloat("core", "exit_heightOffset", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicOrTags = iniFile.getBoolean("core", "exitHeightIgnoreParent", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags = iniFile.getFloat("core", "exit_moveAwayAmount", Float.valueOf(70.0f));
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogicAndTags = iniFile.b("core", "softCollisionOnAll", (Integer) 0).intValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicOrTags = iniFile.getBoolean("core", "disableAllUnitCollisions", (Boolean) false).booleanValue();
                if (customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicOrTags) {
                    customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogic.a(0, 0, -1, -1);
                }
                customUnitConfig.f10eJ = iniFile.getBoolean("core", "hideScorchMark", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogicOrTags = iniFile.getBoolean("graphics", "disableLowHpFire", Boolean.valueOf(customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicAndTags)).booleanValue();
                customUnitConfig.f11eL = iniFile.getBoolean("graphics", "disableLowHpSmoke", Boolean.valueOf(customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicAndTags)).booleanValue();
                customUnitConfig.isBuildingUnit = iniFile.getBoolean("core", "isBuilding", (Boolean) false).booleanValue();
                customUnitConfig.isMobileUnit = iniFile.getBoolean("core", "ignoreInUnitCapCalculation", Boolean.valueOf(customUnitConfig.isBuildingUnit)).booleanValue();
                customUnitConfig.transportUnitsCanLoadUnitWithTags = iniFile.getBoolean("core", "placeOnlyOnResPool", (Boolean) false).booleanValue();
                customUnitConfig.transportUnitsUnloadRight = iniFile.getBoolean("core", "isUnrepairableUnit", (Boolean) false).booleanValue();
                customUnitConfig.transportUnitsUnloadLeft = iniFile.getFloat("core", "extraBuildRangeWhenBuildingThis", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.transportUnitsUnloadAndGiveOrder = iniFile.getBoolean("core", "isUnselectable", (Boolean) false).booleanValue();
                customUnitConfig.transportSlotsNeeded = iniFile.getBoolean("core", "isUnselectableAsTarget", Boolean.valueOf(customUnitConfig.transportUnitsUnloadAndGiveOrder)).booleanValue();
                customUnitConfig.f60fO = iniFile.getAnimationSet(customUnitConfig, "core", "showActionsWithMixedSelectionIfOtherUnitsHaveTag", (AnimationSet) null);
                customUnitConfig.transportSwitchToSlots = iniFile.getBoolean("core", "canNotBeDirectlyAttacked", (Boolean) false).booleanValue();
                customUnitConfig.addResources = iniFile.getBoolean("core", "canNotBeDamaged", Boolean.valueOf(customUnitConfig.transportSwitchToSlots)).booleanValue();
                customUnitConfig.f0aQ = iniFile.getBoolean("core", "showOnMinimap", (Boolean) true).booleanValue();
                customUnitConfig.f1aR = iniFile.getBoolean("core", "showOnMinimapToEnemies", Boolean.valueOf(customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.m)).booleanValue();
                customUnitConfig.f2aS = iniFile.getAnimationSet(customUnitConfig, "core", "canOnlyBeAttackedByUnitsWithTags", (AnimationSet) null);
                if (customUnitConfig.transportSwitchToSlots && customUnitConfig.f2aS != null) {
                    throw new RuntimeException("canNotBeDirectlyAttacked and canOnlyBeAttackedByUnitsWithTags cannot be used at the same time");
                }
                customUnitConfig.f3aT = iniFile.getBoolean("core", "canNotBeGivenOrdersByPlayer", (Boolean) false).booleanValue();
                customUnitConfig.f4aU = iniFile.getBoolean("core", "canRepairBuildings", (Boolean) false).booleanValue();
                customUnitConfig.f5aV = iniFile.getBoolean("core", "canRepairUnits", (Boolean) false).booleanValue();
                customUnitConfig.f6aW = iniFile.getBoolean("core", "autoRepair", (Boolean) false).booleanValue();
                if (customUnitConfig.f6aW) {
                    customUnitConfig.a(com.corrodinggames.rts.game.units.custom.b.b.a);
                }
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.o = iniFile.b("core", "nanoRange", (Integer) (-1)).intValue();
                if (customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.o != -1) {
                    customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.o = (int) (r0.o * customUnitConfig.transportUnitsHealBy);
                }
                customUnitConfig.f8aY = iniFile.getBoolean("core", "nanoRangeForRepairIsMelee", (Boolean) false).booleanValue();
                if (customUnitConfig.f8aY) {
                    customUnitConfig.f7aX = 5;
                }
                int iIntValue2 = iniFile.b("core", "nanoRangeForRepair", (Integer) (-1)).intValue();
                if (iIntValue2 != -1) {
                    customUnitConfig.f7aX = iIntValue2;
                    customUnitConfig.f7aX = (int) (customUnitConfig.f7aX * customUnitConfig.transportUnitsHealBy);
                }
                customUnitConfig.isBuilding = iniFile.getBoolean("core", "nanoRangeForReclaimIsMelee", (Boolean) false).booleanValue();
                if (customUnitConfig.isBuilding) {
                    customUnitConfig.isExperimental = 5;
                }
                int iIntValue3 = iniFile.b("core", "nanoRangeForReclaim", (Integer) (-1)).intValue();
                if (iIntValue3 != -1) {
                    customUnitConfig.isExperimental = iIntValue3;
                    customUnitConfig.isExperimental = (int) (customUnitConfig.isExperimental * customUnitConfig.transportUnitsHealBy);
                }
                customUnitConfig.fogOfWarSightRange = iniFile.getFloat("core", "nanoRepairSpeed", Float.valueOf(0.2f)).floatValue();
                customUnitConfig.fogOfWarSightRangeWhileNotBuilt = iniFile.getFloat("core", "nanoReclaimSpeed", Float.valueOf(customUnitConfig.fogOfWarSightRange * 5.1f)).floatValue();
                customUnitConfig.useBuildingSmoke = iniFile.getFloat("core", "resourceReclaimMultiplier", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.buildingToFootprintOffsetX = iniFile.getFloat("core", "nanoUnbuildSpeed", Float.valueOf(1.0f)).floatValue() * 0.001f * 5.1f;
                customUnitConfig.buildingToFootprintOffsetY = iniFile.getFloat("core", "nanoBuildSpeed", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.r = iniFile.getFloat("core", "nanoFactorySpeed", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.p = iniFile.getFloat("core", "selfRegenRate", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.isExtractor = iniFile.d("core", "selfBuildRate", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.isTurret = iniFile.getBoolean("core", "dieOnConstruct", (Boolean) false).booleanValue();
                customUnitConfig.canNotBeGivenOrdersByPlayer = iniFile.getBoolean("core", "dieOnZeroEnergy", (Boolean) false).booleanValue();
                int i2 = 4;
                if (customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.b > 30000.0f) {
                    i2 = 8;
                }
                if (customUnitConfig.isBuildingUnit) {
                    i2 = 7;
                }
                customUnitConfig.pylonRequiresPower = iniFile.b("core", "numBitsOnDeath", Integer.valueOf(i2)).intValue();
                customUnitConfig.displayFootprint = iniFile.getBoolean("core", "nukeOnDeath", (Boolean) false).booleanValue();
                customUnitConfig.constructionPylon = iniFile.getFloat("core", "nukeOnDeathRange", Float.valueOf(250.0f)).floatValue();
                customUnitConfig.pylonRadius = iniFile.getFloat("core", "nukeOnDeathDamage", Float.valueOf(5400.0f)).floatValue();
                customUnitConfig.pylonBuildWith = iniFile.getBoolean("core", "nukeOnDeathDisableWhenNoNuke", (Boolean) false).booleanValue();
                customUnitConfig.footprint = iniFile.b("core", "fireOnDeath", (Integer) 0).intValue();
                customUnitConfig.unitSize = (UnitSize) iniFile.getEnum("core", "explodeTypeOnDeath", (Enum) null, UnitSize.class);
                customUnitConfig.softRadius = iniFile.getBoolean("core", "explodeOnDeath", (Boolean) true).booleanValue();
                customUnitConfig.pylonBuildWithOr = iniFile.getBoolean("core", "disableDeathOnZeroHp", (Boolean) false).booleanValue();
                customUnitConfig.canRepair = iniFile.getBoolean("core", "explodeOnDeathGroundCollision", Boolean.valueOf(iniFile.getBoolean("core", "explodeOnDeathGroundCollosion", (Boolean) true).booleanValue())).booleanValue();
                customUnitConfig.canAttack = customUnitConfig.a(iniFile.getString("core", "effectOnDeath", (String) null), (CustomUnitSpawnList) null);
                customUnitConfig.canPatrol = customUnitConfig.a(iniFile.getString("core", "effectOnDeathIfUnbuilt", (String) null), (CustomUnitSpawnList) null);
                customUnitConfig.canAttackFlying = bl.a(customUnitConfig, iniFile.getString("core", "soundOnDeath", (String) null));
                customUnitConfig.canGuard = customUnitConfig.a(iniFile.getString("core", "effectOnDeathGroundCollision", iniFile.getString("core", "effectOnDeathGroundCollosion", (String) null)), (CustomUnitSpawnList) null);
                customUnitConfig.canAttackNotTouchingWater = UnitSpawner.a(customUnitConfig, iniFile, "core", "unitsSpawnedOnDeath");
                customUnitConfig.targetGround = iniFile.getBoolean("core", "unitsSpawnedOnDeath_setToTeamOfLastAttacker", (Boolean) false).booleanValue();
                customUnitConfig.f30fk = iniFile.getBoolean("core", "canReclaimResources", (Boolean) false).booleanValue();
                customUnitConfig.f31fl = iniFile.getAnimationSet(customUnitConfig, "core", "canReclaimResourcesOnlyWithTags", (AnimationSet) null);
                customUnitConfig.f32fm = iniFile.b("core", "canReclaimResourcesNextSearchRange", (Integer) 500).intValue();
                customUnitConfig.f33fn = iniFile.getAnimationSet(customUnitConfig, "core", "canReclaimUnitsOnlyWithTags", (AnimationSet) null);
                customUnitConfig.f34fo = iniFile.getAnimationSet(customUnitConfig, "core", "canRepairUnitsOnlyWithTags", (AnimationSet) null);
                if (customUnitConfig.f33fn != null && !customUnitConfig.f5aV && !customUnitConfig.f4aU) {
                    throw new RuntimeException("canReclaimUnitsOnlyWithTags requires canRepairUnits:true or canRepairBuildings:true");
                }
                if (customUnitConfig.f34fo != null && !customUnitConfig.f5aV && !customUnitConfig.f4aU) {
                    throw new RuntimeException("canRepairUnitsOnlyWithTags requires canRepairUnits:true or canRepairBuildings:true");
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags = iniFile.b("core", "maxTransportingUnits", (Integer) 0).intValue();
                if (customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags < 0) {
                    throw new RuntimeException("maxTransportingUnits cannot be < 0");
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicAndTags = iniFile.b("core", "transportUnitsUnloadDelayBetweenEachUnit", Float.valueOf(30.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicAndTags = AnimationTag.a(iniFile.getString("core", "transportUnitsRequireTag", (String) null));
                String string15 = iniFile.getString("core", "transportUnitsRequireMovementType", (String) null);
                if (string15 != null) {
                    for (String str12 : string15.split(",")) {
                        customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogicOrTags.add(UnitMovementType.a(str12.trim(), "transportUnitsRequireMovementType"));
                    }
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicOrTags = iniFile.getBoolean("core", "transportUnitsEachUnitAlwaysUsesSingleSlot", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogicAndTags = iniFile.getBoolean("core", "transportUnitsBlockAirAndWaterUnits", Boolean.valueOf(customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogicOrTags.size() == 0)).booleanValue();
                customUnitConfig.f12eS = iniFile.getBoolean("core", "transportUnitsBlockOtherTransports", (Boolean) true).booleanValue();
                customUnitConfig.f14eU = iniFile.getLogicBoolean(customUnitConfig, "core", "transportUnitsKeepBuiltUnits", LogicBoolean.falseBoolean);
                customUnitConfig.f15eV = iniFile.getLogicBoolean(customUnitConfig, "core", "transportUnitsKillOnDeath", LogicBoolean.trueBoolean);
                customUnitConfig.f16eW = iniFile.getLogicBoolean(customUnitConfig, "core", "transportUnitsKeepWaypoints", LogicBoolean.falseBoolean);
                customUnitConfig.f18eY = iniFile.getFloat("core", "transportUnitsHealBy", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.f22fc = iniFile.getLogicBoolean(customUnitConfig, "core", "transportUnitsCanUnloadUnits", (LogicBoolean) null);
                if (customUnitConfig.f22fc != null) {
                    customUnitConfig.f23fd = customUnitConfig.f22fc;
                } else {
                    customUnitConfig.f22fc = CustomUnitConfig.f20fa;
                    customUnitConfig.f23fd = CustomUnitConfig.f21fb;
                }
                customUnitConfig.f13eT = iniFile.getBoolean("core", "transportUnitsAddUnloadOption", Boolean.valueOf(customUnitConfig.f22fc != LogicBoolean.falseBoolean)).booleanValue();
                customUnitConfig.f17eX = iniFile.getBoolean("core", "transportUnitsOnTeamChangeKeepCurrentTeam", Boolean.valueOf(customUnitConfig.f17eX)).booleanValue();
                customUnitConfig.f19eZ = iniFile.b("core", "transportSlotsNeeded", (Integer) 1).intValue();
                for (int i3 = -1; i3 <= 29; i3++) {
                    String str13 = "builtFrom_" + i3 + "_";
                    if (i3 == -1) {
                        str13 = "builtFrom_";
                    }
                    String str14 = str13 + "name";
                    String string16 = iniFile.getString("core", str14, (String) null);
                    if (string16 != null) {
                        for (String str15 : string16.split(",")) {
                            String strTrim3 = str15.trim();
                            if (!strTrim3.equals(VariableScope.nullOrMissingString)) {
                                CustomUnitTrigger customUnitTrigger = new CustomUnitTrigger();
                                customUnitTrigger.triggerName = strTrim3;
                                customUnitTrigger.delay = iniFile.getFloat("core", str13 + "pos", Float.valueOf(999.0f)).floatValue();
                                customUnitTrigger.enabled = iniFile.getBoolean("core", str13 + "forceNano", (Boolean) false).booleanValue();
                                customUnitTrigger.condition = "[core]" + str14;
                                customUnitTrigger.logicCondition = iniFile.getLogicBoolean(customUnitConfig, "core", str13 + "isLocked", (LogicBoolean) null);
                                customUnitTrigger.action = a(iniFile, "core", str13 + "isLockedMessage", (String) null);
                                if (customUnitTrigger.logicCondition == LogicBoolean.falseBoolean) {
                                    customUnitTrigger.logicCondition = null;
                                }
                                if (!"NONE".equalsIgnoreCase(strTrim3)) {
                                    customUnitConfig.f78gg.add(customUnitTrigger);
                                }
                            }
                        }
                    }
                }
                for (int i4 = 0; i4 <= 50; i4++) {
                    if (iniFile.getString("core", "canBuild_" + i4 + "_name", (String) null) != null) {
                        b(customUnitConfig, iniFile, "core", "canBuild_" + i4 + "_", false);
                    }
                }
                Iterator it10 = iniFile.e("canBuild_").iterator();
                while (it10.hasNext()) {
                    b(customUnitConfig, iniFile, (String) it10.next(), VariableScope.nullOrMissingString, true);
                }
                customUnitConfig.f25ff = be.a(customUnitConfig, iniFile);
                customUnitConfig.f26fg = UnitMovementType.a(iniFile.getValueStrict("movement", "movementType"), "movementType");
                if (!customUnitConfig.isBuildingUnit) {
                    customUnitConfig.f27fh = customUnitConfig.f26fg;
                } else {
                    customUnitConfig.f27fh = UnitMovementType.NONE;
                }
                Boolean bool = iniFile.getBoolean("ai", "useAsBuilder", (Boolean) null);
                customUnitConfig.f38fs = iniFile.getBoolean("ai", "useAsAttacker", (Boolean) true).booleanValue();
                Boolean bool2 = iniFile.getBoolean("core", "isBuilder", (Boolean) null);
                if (bool2 == null) {
                    bool2 = bool == null ? false : bool;
                } else if (bool == null) {
                    bool = bool2;
                }
                if (bool == null) {
                    bool = false;
                }
                customUnitConfig.f35fp = bool2.booleanValue();
                customUnitConfig.f36fq = bool.booleanValue();
                if (!customUnitConfig.f35fp && customUnitConfig.f36fq) {
                    throw new RuntimeException("Cannot tell AI to use a non-builder as builder [ai]useAsBuilder:" + customUnitConfig.f36fq + " [core]isBuilder:" + customUnitConfig.f35fp);
                }
                if (customUnitConfig.f30fk) {
                    customUnitConfig.f37fr = true;
                }
                Boolean bool3 = iniFile.getBoolean("ai", "useAsHarvester", (Boolean) null);
                if (bool3 != null) {
                    customUnitConfig.f37fr = bool3.booleanValue();
                }
                Boolean boolValueOf = iniFile.getBoolean("ai", "useAsTransport", (Boolean) null);
                if (boolValueOf == null) {
                    boolValueOf = Boolean.valueOf((customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags <= 0 || customUnitConfig.f36fq || customUnitConfig.isBuildingUnit) ? false : true);
                    if (!customUnitConfig.f13eT) {
                        boolValueOf = false;
                    }
                }
                customUnitConfig.f39ft = boolValueOf.booleanValue();
                if (customUnitConfig.isBuildingUnit) {
                    customUnitConfig.energy = BaseBuilding.teamColoredIconTextures;
                } else if (customUnitConfig.f26fg == UnitMovementType.AIR) {
                    customUnitConfig.energy = AirUnit.n;
                } else if (customUnitConfig.f26fg == UnitMovementType.WATER) {
                    customUnitConfig.energy = WaterUnit.waterUnitIconTextures;
                } else if (customUnitConfig.f26fg == UnitMovementType.HOVER) {
                    if (customUnitConfig.canBeBuiltByExtractor) {
                        customUnitConfig.energy = LandUnit.landUnitIconTexturesExp;
                    } else if (customUnitConfig.isFlying()) {
                        customUnitConfig.energy = BuilderUnit.builderIconTexture_teamColors;
                    } else {
                        customUnitConfig.energy = com.corrodinggames.rts.game.units.e.h.n;
                    }
                } else if (customUnitConfig.canBeBuiltByExtractor) {
                    customUnitConfig.energy = LandUnit.landUnitIconTexturesExp;
                } else if (customUnitConfig.isFlying()) {
                    customUnitConfig.energy = BuilderUnit.builderIconTexture_teamColors;
                } else {
                    customUnitConfig.energy = LandUnit.landUnitIconTextures;
                }
                Texture textureA2 = customUnitConfig.a(iniFile, "graphics", "icon_zoomed_out", false);
                if (textureA2 != null) {
                    customUnitConfig.energy = customUnitConfig.a(textureA2, customUnitConfig.baseDamage);
                }
                if (iniFile.getBoolean("graphics", "icon_zoomed_out_neverShow", (Boolean) false).booleanValue()) {
                    customUnitConfig.energy = null;
                }
                customUnitConfig.isBio = iniFile.getBoolean("graphics", "showHealthBar", (Boolean) true).booleanValue();
                customUnitConfig.isBug = iniFile.getBoolean("graphics", "showHealthBarChanges", (Boolean) true).booleanValue();
                customUnitConfig.isBuilder = iniFile.getBoolean("graphics", "showEnergyBar", (Boolean) true).booleanValue();
                customUnitConfig.isBuilderNonAssist = iniFile.getBoolean("graphics", "showShotDelayBar", (Boolean) true).booleanValue();
                customUnitConfig.canBuildOnWater = iniFile.getBoolean("graphics", "showTransportBar", (Boolean) true).booleanValue();
                customUnitConfig.canBuildOnGround = iniFile.getBoolean("graphics", "showShieldBar", (Boolean) true).booleanValue();
                customUnitConfig.isAir = iniFile.getBoolean("graphics", "showQueueBar", (Boolean) true).booleanValue();
                customUnitConfig.isLand = iniFile.getBoolean("graphics", "showSelectionIndicator", (Boolean) true).booleanValue();
                customUnitConfig.f28fi = iniFile.getBoolean("movement", "slowDeathFall", (Boolean) false).booleanValue();
                customUnitConfig.f29fj = iniFile.getBoolean("movement", "slowDeathFallSmoke", (Boolean) true).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.j = iniFile.getFloat("movement", "moveSpeed", Float.valueOf(1.0f)).floatValue() * customUnitConfig.transportUnitsHealBy;
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogic = iniFile.getFloat("movement", "moveAccelerationSpeed", Float.valueOf(1.0f)).floatValue() * customUnitConfig.transportUnitsHealBy;
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogic = iniFile.getFloat("movement", "moveDecelerationSpeed", Float.valueOf(1.0f)).floatValue() * customUnitConfig.transportUnitsHealBy;
                Boolean bool4 = iniFile.getBoolean("movement", "ignoreMoveOrders", (Boolean) null);
                if (customUnitConfig.isBuildingUnit) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogic = true;
                }
                if (bool4 != null) {
                    if (bool4.booleanValue()) {
                        customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogic = true;
                        if (customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.j > 0.0f) {
                            throw new RuntimeException("[movement]ignoreMoveOrders expects moveSpeed=0");
                        }
                    } else if (customUnitConfig.isBuildingUnit) {
                        throw new RuntimeException("[movement]ignoreMoveOrders=false not yet supported on buildings");
                    }
                }
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTagsOrLogic = iniFile.getFloat("movement", "moveYAxisScaling", Float.valueOf(1.0f)).floatValue();
                if (customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTagsOrLogic <= 0.0f) {
                    throw new RuntimeException("[movement]moveYAxisScaling must be > 0");
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogicOrTags = 1.0f / customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTagsOrLogic;
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogicAndTags = iniFile.getFloat("movement", "reverseSpeedPercentage", Float.valueOf(0.6f)).floatValue();
                String string17 = iniFile.getString("movement", "landOnGround", "false");
                if (string17.equalsIgnoreCase("false")) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogic = false;
                } else if (string17.equalsIgnoreCase("onlyIdle")) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogic = true;
                    customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogic = true;
                } else if (string17.equalsIgnoreCase("true")) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogic = true;
                } else {
                    throw new RuntimeException("landOnGround expected:true, false, onlyIdle, not:" + string17);
                }
                float f4 = 0.0f;
                float f5 = 0.0f;
                if (customUnitConfig.f26fg == UnitMovementType.AIR) {
                    f4 = 35.0f;
                    f5 = 1.5f;
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogic = iniFile.getFloat("movement", "startingHeightOffset", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.q = iniFile.getFloat("movement", "targetHeight", Float.valueOf(f4)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic = iniFile.getFloat("movement", "targetHeightDrift", Float.valueOf(f5)).floatValue();
                if (customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.q > 80.0f) {
                    customUnitConfig.isHover = true;
                }
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic = iniFile.getFloat("movement", "heightChangeRate", Float.valueOf(customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsOrLogic = iniFile.getFloat("movement", "fallingAcceleration", Float.valueOf(customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsOrLogic)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTagsAndLogic = iniFile.getFloat("movement", "fallingAccelerationDead", Float.valueOf(customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTagsAndLogic)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.k = iniFile.getFloat("movement", "maxTurnSpeed", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicOrTags = iniFile.getFloat("movement", "turnAcceleration", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTagsOrLogic = iniFile.getBoolean("movement", "moveSlidingMode", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTagsAndLogic = iniFile.getBoolean("movement", "moveIgnoringBody", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTagsOrLogic = iniFile.b("movement", "moveSlidingDir", (Integer) (-1)).intValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTagsAndLogic = iniFile.getBoolean("movement", "joinsGroupFormations", (Boolean) true).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTagsAndLogic = iniFile.getFloat("attack", "turretSize", Float.valueOf(1.0f)).floatValue() * customUnitConfig.transportUnitsHealBy;
                customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTagsOrLogic = iniFile.getFloat("attack", "turretTurnSpeed", Float.valueOf(8.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogic = iniFile.getBoolean("attack", "turretRotateWithBody", (Boolean) true).booleanValue();
                String string18 = iniFile.getString("attack", "attackMovement", "normal");
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsAndLogic = UnitBehaviorType.normal;
                if (string18.equalsIgnoreCase("normal")) {
                    customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsAndLogic = UnitBehaviorType.normal;
                }
                if (string18.equalsIgnoreCase("strafing")) {
                    customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsAndLogic = UnitBehaviorType.strafing;
                }
                if (string18.equalsIgnoreCase("bomber")) {
                    customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsAndLogic = UnitBehaviorType.bomber;
                }
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicAndTagsOrLogic = iniFile.getBoolean("attack", "disablePassiveTargeting", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTagsAndLogic = iniFile.getBoolean("attack", "stopTargetingAfterFiring", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTagsOrLogic = iniFile.getBoolean("attack", "turretMultiTargeting", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsOrLogic = iniFile.getFloat("attack", "attackMovementSpeed", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicAndTagsAndLogic = iniFile.getFloat("attack", "attackMovementSpread", Float.valueOf(1.0f)).floatValue();
                Float f6 = iniFile.getFloat("attack", "maxAttackRange", (Float) null);
                if (f6 != null) {
                    z = true;
                    customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.i = f6.floatValue() * customUnitConfig.transportUnitsHealBy;
                } else {
                    z = false;
                    customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.i = 100.0f * customUnitConfig.transportUnitsHealBy;
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogicAndTags = iniFile.getFloat("attack", "aimOffsetSpread", Float.valueOf(0.6f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogic = iniFile.b("attack", "shootDelay", Float.valueOf(50.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.e = iniFile.getFloat("attack", "shootDelayMultiplier", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.f = iniFile.getFloat("attack", "shootDamageMultiplier", Float.valueOf(1.0f)).floatValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogic = iniFile.getBoolean("attack", "showRangeUIGuide", (Boolean) null);
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicAndTags = iniFile.getBoolean("attack", "isMelee", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogicOrTags = 0.0f;
                Float f7 = iniFile.getFloat("attack", "meleeEngangementDistance", (Float) null);
                if (customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicAndTags) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogicOrTags = 250.0f;
                    if (f7 != null) {
                        customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogicOrTags = f7.floatValue();
                    }
                } else if (f7 != null) {
                    throw new RuntimeException("[attack]meleeEngangementDistance can only be used with isMelee:true");
                }
                a(jA, ah.unitParsePartA);
                Iterator it11 = iniFile.e("projectile_").iterator();
                while (it11.hasNext()) {
                    String str16 = (String) it11.next();
                    String strSubstring2 = str16.substring("projectile_".length());
                    if (customUnitConfig.f(strSubstring2) != null) {
                        throw new RuntimeException("Two projectiles found with the same name:" + strSubstring2);
                    }
                    bh bhVar = new bh();
                    bhVar.projectileName = strSubstring2;
                    bhVar.customUnitConfig = customUnitConfig;
                    bh.a(bhVar, customUnitConfig, iniFile, str16);
                }
                int size = customUnitConfig.f65fT.size();
                if (size < 1) {
                    size = 1;
                }
                customUnitConfig.f63fR = new bh[size];
                for (int i5 = 0; i5 < customUnitConfig.f65fT.size(); i5++) {
                    bh bhVar2 = (bh) customUnitConfig.f65fT.get(i5);
                    bhVar2.projectileId = i5;
                    customUnitConfig.f63fR[i5] = bhVar2;
                }
                for (int i6 = 0; i6 < customUnitConfig.f63fR.length; i6++) {
                    bh bhVar3 = customUnitConfig.f63fR[i6];
                    if (bhVar3 != null) {
                        bhVar3.w *= customUnitConfig.transportUnitsHealBy;
                        bhVar3.au *= customUnitConfig.transportUnitsHealBy;
                        bhVar3.aF *= customUnitConfig.transportUnitsHealBy;
                    }
                }
                if (customUnitConfig.f63fR[0] == null) {
                    bh bhVar4 = new bh();
                    bhVar4.projectileId = 0;
                    bhVar4.projectileName = "1";
                    bhVar4.b = 10;
                    customUnitConfig.f65fT.add(bhVar4);
                    customUnitConfig.f63fR[0] = bhVar4;
                }
                ArrayList arrayList = customUnitConfig.f64fS;
                Iterator it12 = iniFile.e("turret_").iterator();
                while (it12.hasNext()) {
                    String str17 = (String) it12.next();
                    String strSubstring3 = str17.substring("turret_".length());
                    if (customUnitConfig.e(strSubstring3) != null) {
                        throw new RuntimeException("Two turrets found with the same name:" + strSubstring3);
                    }
                    bn bnVar = new bn();
                    bnVar.name = strSubstring3;
                    bnVar.copyFrom = str17;
                    arrayList.add(bnVar);
                }
                Iterator it13 = arrayList.iterator();
                while (it13.hasNext()) {
                    bn bnVar2 = (bn) it13.next();
                    bn.a(bnVar2, customUnitConfig, iniFile, bnVar2.copyFrom);
                }
                if (arrayList.size() == 0) {
                    bn bnVar3 = new bn();
                    bnVar3.range = 0.0f;
                    bnVar3.minRange = 0.0f;
                    bnVar3.name = "1";
                    bnVar3.m = customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogic;
                    arrayList.add(bnVar3);
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    if (arrayList.get(size2) != null) {
                        ((bn) arrayList.get(size2)).rotationSpeed = size2;
                    }
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    if (arrayList.get(size3) != null) {
                        bn bnVar4 = (bn) arrayList.get(size3);
                        if (bnVar4.parentTurret != null) {
                            bnVar4.w = bnVar4.parentTurret.rotationSpeed;
                            if (bnVar4.parentTurret.parentTurret != null) {
                                throw new RuntimeException(bnVar4.name + ": Turret can not be attached to turret that is also attached to a turret");
                            }
                        }
                        if (bnVar4.childTurret != null) {
                            bnVar4.x = bnVar4.childTurret.rotationSpeed;
                        }
                        if (bnVar4.W < 0.0f) {
                            bnVar4.W = bnVar4.V;
                        }
                    }
                }
                if (arrayList.size() > 31) {
                    throw new RuntimeException("Turret max count per unit is: 31");
                }
                customUnitConfig.f62fQ = (bn[]) arrayList.toArray(new bn[0]);
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogic = customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.i;
                float f8 = -1.0f;
                boolean z3 = true;
                boolean z4 = false;
                Iterator it14 = arrayList.iterator();
                while (it14.hasNext()) {
                    bn bnVar5 = (bn) it14.next();
                    bnVar5.shootSpeed2 *= customUnitConfig.transportUnitsHealBy;
                    bnVar5.range *= customUnitConfig.transportUnitsHealBy;
                    bnVar5.minRange *= customUnitConfig.transportUnitsHealBy;
                    bnVar5.shootAccuracy2 *= customUnitConfig.transportUnitsHealBy;
                    bnVar5.Z *= customUnitConfig.transportUnitsHealBy;
                    boolean zBooleanValue2 = false;
                    if (bnVar5.B) {
                        if (bnVar5.ab >= 99999.0f) {
                            z3 = false;
                        } else {
                            z4 = true;
                            if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogic > bnVar5.ab) {
                                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogic = bnVar5.ab;
                            }
                            if (f8 < bnVar5.ab) {
                                f8 = bnVar5.ab;
                            }
                            if (Utility.abs(bnVar5.ab - customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.i) > 5.0f) {
                                boolean z5 = false;
                                Iterator it15 = customUnitConfig.o.iterator();
                                while (it15.hasNext()) {
                                    if (Utility.abs(bnVar5.ab - ((CustomUnitFloatValue) it15.next()).value) < 5.0f) {
                                        z5 = true;
                                    }
                                }
                                if (!z5) {
                                    zBooleanValue2 = true;
                                }
                            }
                        }
                    }
                    if (bnVar5.canTargetAir2 != null) {
                        zBooleanValue2 = bnVar5.canTargetAir2.booleanValue();
                    }
                    if (zBooleanValue2) {
                        CustomUnitFloatValue customUnitFloatValue = new CustomUnitFloatValue();
                        customUnitFloatValue.value = bnVar5.ab;
                        customUnitConfig.o.add(customUnitFloatValue);
                    }
                }
                if (z4 && z3) {
                    if (!z) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.i = f8;
                    } else if (f8 < customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.i) {
                        throw new RuntimeException("limitingRange as been applied to all turrets but is less than maxAttackRange (hint: unset maxAttackRange or a limitingRange, or make values match)");
                    }
                }
                String string19 = iniFile.getString("attack", "setMainTurretAs", (String) null);
                if (string19 != null) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogic = customUnitConfig.e(string19);
                    if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogic == null) {
                        throw new RuntimeException("[attack] Could not find setMainTurretAs with name: " + string19);
                    }
                } else {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogic = customUnitConfig.e("1");
                    if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogic == null) {
                        customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogic = customUnitConfig.f62fQ[0];
                    }
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic = customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogic.rotationSpeed;
                a(jA, ah.unitParsePartB);
                long jA3 = PerformanceProfiler.a();
                if (iniFile.l("core", "action_")) {
                    for (int i7 = 0; i7 <= 50; i7++) {
                        a(customUnitConfig, iniFile, "core", "action_" + i7 + "_", VariableScope.nullOrMissingString + i7, false, false);
                    }
                }
                Iterator it16 = iniFile.e("action_").iterator();
                while (it16.hasNext()) {
                    String str18 = (String) it16.next();
                    String strSubstring4 = str18.substring("action_".length());
                    if (customUnitConfig.g(strSubstring4) != null) {
                        throw new RuntimeException("Two actions found with the same name:" + strSubstring4);
                    }
                    a(customUnitConfig, iniFile, str18, VariableScope.nullOrMissingString, strSubstring4, true, false);
                }
                Iterator it17 = iniFile.e("hiddenAction_").iterator();
                while (it17.hasNext()) {
                    String str19 = (String) it17.next();
                    String strSubstring5 = str19.substring("hiddenAction_".length());
                    if (customUnitConfig.g(strSubstring5) != null) {
                        throw new RuntimeException("Two actions found with the same name:" + strSubstring5);
                    }
                    a(customUnitConfig, iniFile, str19, VariableScope.nullOrMissingString, strSubstring5, true, true);
                }
                a(jA3, ah.actionParse);
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i8 = 0;
                while (i8 <= 1) {
                    boolean z6 = i8 == 0;
                    ArrayList arrayList4 = z6 ? arrayList2 : arrayList3;
                    for (int i9 = 1; i9 < 21; i9++) {
                        String str20 = z6 ? "leg_" + i9 : "arm_" + i9;
                        if (iniFile.g(str20)) {
                            ba baVar = new ba();
                            ba.a(baVar, customUnitConfig, iniFile, str20, z6, arrayList4);
                            arrayList4.add(baVar);
                        } else {
                            arrayList4.add(null);
                        }
                    }
                    i8++;
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it18 = arrayList2.iterator();
                while (it18.hasNext()) {
                    ba baVar2 = (ba) it18.next();
                    if (baVar2 != null) {
                        arrayList5.add(baVar2);
                    }
                }
                Iterator it19 = arrayList3.iterator();
                while (it19.hasNext()) {
                    ba baVar3 = (ba) it19.next();
                    if (baVar3 != null) {
                        arrayList5.add(baVar3);
                    }
                }
                for (int size4 = arrayList5.size() - 1; size4 >= 0; size4--) {
                    ((ba) arrayList5.get(size4)).a = size4;
                }
                customUnitConfig.energyDisplayName = (ba[]) arrayList5.toArray(new ba[0]);
                if (customUnitConfig.energyDisplayName.length > 0) {
                    customUnitConfig.a(com.corrodinggames.rts.game.units.custom.b.h.a);
                }
                Iterator it20 = customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTags.iterator();
                while (it20.hasNext()) {
                    ((AnimationConfig) it20.next()).a(customUnitConfig);
                }
                b(customUnitConfig);
                String string20 = iniFile.getString("core", "fireTurretXAtSelfOnDeath", (String) null);
                if (string20 != null && !"NONE".equalsIgnoreCase(string20)) {
                    bn bnVarE = customUnitConfig.e(string20);
                    if (bnVarE == null) {
                        throw new RuntimeException("Cannot find turret:" + string20 + " for [core]fireTurretXAtSelfOnDeath");
                    }
                    customUnitConfig.canAttackUnderwater = bnVarE.rotationSpeed;
                }
                com.corrodinggames.rts.game.units.custom.b.c.a(customUnitConfig, iniFile);
                customUnitConfig.isConstructionBox = iniFile.getBoolean("attack", "dieOnAttack", (Boolean) false).booleanValue();
                customUnitConfig.canNotBeDirectlyAttacked = iniFile.getBoolean("attack", "removeOnAttack", (Boolean) false).booleanValue();
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicAndTags = iniFile.getBooleanStrict("attack", "canAttack");
                if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicAndTags) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogicOrTags = iniFile.getLogicBoolean(customUnitConfig, "attack", "canAttackFlyingUnits");
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogicAndTags = iniFile.getLogicBoolean(customUnitConfig, "attack", "canAttackLandUnits");
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicOrTags = iniFile.getLogicBoolean(customUnitConfig, "attack", "canAttackUnderwaterUnits");
                } else {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogicOrTags = iniFile.getLogicBoolean(customUnitConfig, "attack", "canAttackFlyingUnits", LogicBoolean.falseBoolean);
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogicAndTags = iniFile.getLogicBoolean(customUnitConfig, "attack", "canAttackLandUnits", LogicBoolean.falseBoolean);
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicOrTags = iniFile.getLogicBoolean(customUnitConfig, "attack", "canAttackUnderwaterUnits", LogicBoolean.falseBoolean);
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicAndTags = iniFile.getLogicBoolean(customUnitConfig, "attack", "canAttackNotTouchingWaterUnits", (LogicBoolean) null);
                if (LogicBoolean.isStaticTrue(customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicAndTags)) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicAndTags = null;
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicAndTags = iniFile.getAnimationSet(customUnitConfig, "attack", "canOnlyAttackUnitsWithTags", (AnimationSet) null);
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicOrTags = iniFile.getAnimationSet(customUnitConfig, "attack", "canOnlyAttackUnitsWithoutTags", (AnimationSet) null);
                if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicAndTags != null || customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicOrTags != null) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicOrTags = true;
                }
                boolean z7 = false;
                boolean z8 = false;
                Iterator it21 = arrayList.iterator();
                while (it21.hasNext()) {
                    bn bnVar6 = (bn) it21.next();
                    if (bnVar6.animationSet != null && bnVar6.animationSet.a(customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicAndTags)) {
                        bnVar6.animationSet = null;
                    }
                    if (bnVar6.animationSet2 != null && bnVar6.animationSet2.a(customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicOrTags)) {
                        bnVar6.animationSet2 = null;
                    }
                    if (bnVar6.B) {
                        if (bnVar6.animationSet != null || bnVar6.animationSet2 != null) {
                            z7 = true;
                        } else {
                            z8 = true;
                        }
                    }
                }
                if (z7 && !z8) {
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicAndTags = true;
                    customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicOrTags = true;
                }
                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogicOrTags = iniFile.getBoolean("attack", "isFixedFiring", (Boolean) false).booleanValue();
                customUnitConfig.f58fM = iniFile.getBoolean("ai", "lowPriorityTargetForOtherUnits", (Boolean) false).booleanValue();
                customUnitConfig.f59fN = iniFile.getBoolean("ai", "notPassivelyTargetedByOtherUnits", (Boolean) false).booleanValue();
                if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicAndTags && customUnitConfig.f59fN) {
                    throw new RuntimeException("[ai]notPassivelyTargetedByOtherUnits is cannot currently supported on units that can attack");
                }
                customUnitConfig.f41fv = iniFile.getAnimationSet(customUnitConfig, "ai", "aiTags", (AnimationSet) null);
                customUnitConfig.f42fw = iniFile.getBoolean("ai", "disableUse", (Boolean) false).booleanValue();
                customUnitConfig.f45fz = iniFile.getFloat("ai", "buildPriority", Float.valueOf(0.05f)).floatValue();
                customUnitConfig.f46fA = iniFile.b("ai", "recommendedInEachBaseNum", (Integer) 0).intValue();
                customUnitConfig.f47fB = iniFile.getFloat("ai", "recommendedInEachBasePriorityIfUnmet", Float.valueOf(0.5f)).floatValue();
                customUnitConfig.f44fy = iniFile.b("ai", "maxEachBase", Integer.valueOf(Utility.max(2, customUnitConfig.f46fA))).intValue();
                customUnitConfig.f43fx = iniFile.b("ai", "maxGlobal", (Integer) (-1)).intValue();
                if (customUnitConfig.f44fy < customUnitConfig.f46fA) {
                    throw new RuntimeException("[ai]recommendedInEachBaseNum is smaller than maxEachBase");
                }
                if (!customUnitConfig.isBuildingUnit) {
                    if (iniFile.n("ai", "recommendedInEachBaseNum")) {
                        throw new RuntimeException("[ai]recommendedInEachBaseNum currently only applies to buildings");
                    }
                    if (iniFile.n("ai", "recommendedInEachBasePriorityIfUnmet")) {
                        throw new RuntimeException("[ai]recommendedInEachBasePriorityIfUnmet currently only applies to buildings");
                    }
                }
                customUnitConfig.f50fE = iniFile.b("ai", "whenUsingAsHarvester_recommendedInEachBase", (Integer) (-1)).intValue();
                customUnitConfig.f51fF = iniFile.b("ai", "whenUsingAsHarvester_recommendedGlobal", (Integer) (-1)).intValue();
                customUnitConfig.f52fG = iniFile.getBoolean("ai", "whenUsingAsHarvester_includeOtherHarvesterCounts", (Boolean) false).booleanValue();
                customUnitConfig.f53fH = iniFile.getAnimationSet(customUnitConfig, "ai", "onlyUseAsHarvester_ifBaseHasUnitTagged", (AnimationSet) null);
                customUnitConfig.f48fC = iniFile.getFloat("ai", "nonInBaseExtraPriority", Float.valueOf(0.04f)).floatValue();
                customUnitConfig.f48fC = iniFile.getFloat("ai", "noneInBaseExtraPriority", Float.valueOf(customUnitConfig.f48fC)).floatValue();
                customUnitConfig.f49fD = iniFile.getFloat("ai", "nonGlobalExtraPriority", Float.valueOf(0.0f)).floatValue();
                customUnitConfig.f49fD = iniFile.getFloat("ai", "noneGlobalExtraPriority", Float.valueOf(customUnitConfig.f49fD)).floatValue();
                customUnitConfig.f54fI = iniFile.getString("ai", "upgradedFrom", (String) null);
                Float f9 = iniFile.getFloat("ai", "ai_upgradePriority", (Float) null);
                if (f9 != null && f9.floatValue() != -1.0f) {
                    if (f9.floatValue() >= 0.0f && f9.floatValue() <= 1.0f) {
                        customUnitConfig.f56fK = f9.floatValue() * 100.0f;
                    } else {
                        throw new RuntimeException("[ai]ai_upgradePriority: " + customUnitConfig.f56fK + " must be between 0-1 or -1 for default");
                    }
                }
                if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicAndTags) {
                    for (int i10 = 0; i10 < customUnitConfig.f62fQ.length; i10++) {
                        bn bnVar7 = customUnitConfig.f62fQ[i10];
                        if (bnVar7.B && bnVar7.linkedTurret == null && customUnitConfig.isBuilderNonAssist) {
                            if (bnVar7.m > 140.0f && (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicOrTags == -1 || customUnitConfig.f62fQ[customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicOrTags].m < bnVar7.m)) {
                                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicOrTags = i10;
                            }
                            if (bnVar7.n > 80.0f) {
                                customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicAndTags = i10;
                            }
                        }
                    }
                }
                if (customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic == -2) {
                    if (customUnitConfig.f26fg == UnitMovementType.AIR) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 5;
                    } else if (customUnitConfig.isBuilding()) {
                        if (customUnitConfig.disableCustomShields != null) {
                            customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 3;
                        } else {
                            customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 2;
                        }
                    } else if (customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.q < -2.0f) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 1;
                    } else if (customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags > 0) {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 3;
                    } else {
                        customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic = 2;
                    }
                }
                if (customUnitConfig.f68fW.size() > 0) {
                    customUnitConfig.f69fX = true;
                    com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
                    com.corrodinggames.rts.gameFramework.utility.m mVar2 = new com.corrodinggames.rts.gameFramework.utility.m();
                    com.corrodinggames.rts.gameFramework.utility.m mVar3 = new com.corrodinggames.rts.gameFramework.utility.m();
                    Iterator it22 = customUnitConfig.f68fW.iterator();
                    while (it22.hasNext()) {
                        CustomUnitCondition customUnitCondition = (CustomUnitCondition) it22.next();
                        if (customUnitCondition.triggerType == UpdateFrequency.everyFrame) {
                            mVar.add(customUnitCondition);
                        } else if (customUnitCondition.triggerType == UpdateFrequency.every4Frames) {
                            mVar2.add(customUnitCondition);
                        } else if (customUnitCondition.triggerType == UpdateFrequency.every8Frames) {
                            mVar3.add(customUnitCondition);
                        } else {
                            throw new RuntimeException("Unknown check rate:" + customUnitCondition.triggerType);
                        }
                    }
                    customUnitConfig.f70fY = (CustomUnitCondition[]) mVar.toArray(new CustomUnitCondition[0]);
                    customUnitConfig.f71fZ = (CustomUnitCondition[]) mVar2.toArray(new CustomUnitCondition[0]);
                    customUnitConfig.f72ga = (CustomUnitCondition[]) mVar3.toArray(new CustomUnitCondition[0]);
                }
                if (customUnitConfig.f87gp != null && customUnitConfig.f87gp.size() > 0) {
                    Iterator it23 = customUnitConfig.f87gp.iterator();
                    while (it23.hasNext()) {
                        ((CustomUnitActionHandler) it23.next()).a(customUnitConfig);
                    }
                }
                if (customUnitConfig.f73gb.a > 0) {
                    Iterator it24 = customUnitConfig.f73gb.iterator();
                    while (it24.hasNext()) {
                        ((CustomUnitConfigProcessor) it24.next()).a(customUnitConfig);
                    }
                    customUnitConfig.f73gb.clear();
                }
                a(jA, ah.unitParsePartC);
                iniFile.checkForUnusedKeys();
                Iterator it25 = iniFile.duplicateKeys.iterator();
                while (it25.hasNext()) {
                    com.corrodinggames.rts.gameFramework.utility.ac acVar = (com.corrodinggames.rts.gameFramework.utility.ac) it25.next();
                    if (acVar.a() != null && (acVar.a().startsWith("hiddenAction_") || acVar.a().startsWith("canBuild_"))) {
                        throw new RuntimeException("Error [" + acVar.a() + "]" + acVar.b() + " has been repeated");
                    }
                    String str21 = "Repeated key " + acVar;
                    customUnitConfig.r(str21);
                    if (customUnitConfig.shadowOffsetX >= 1) {
                        GameEngine.logInfo("Converting warning to error (meta.strictLevel=" + customUnitConfig.shadowOffsetX + ")");
                        throw new bo(str21);
                    }
                }
                Iterator it26 = iniFile.errors.iterator();
                while (it26.hasNext()) {
                    String str22 = "Skipping line, unexpected format: '" + ((String) it26.next()) + "'";
                    customUnitConfig.r(str22);
                    if (customUnitConfig.shadowOffsetX >= 1) {
                        GameEngine.logInfo("Converting warning to error (meta.strictLevel=" + customUnitConfig.shadowOffsetX + ")");
                        throw new bo(str22);
                    }
                }
                if (modInfo != null) {
                    modInfo.imageMemory++;
                }
                synchronized (CustomUnitConfig.c) {
                    CustomUnitConfig.c.add(customUnitConfig);
                }
                a(jA, ah.unitParsePartD);
                return customUnitConfig;
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } catch (bo e3) {
            a(str, e3, modInfo);
            return null;
        } catch (OutOfMemoryError e4) {
            l++;
            a(str, new RuntimeException(e4), modInfo);
            return null;
        } catch (RuntimeException e5) {
            a(str, e5, modInfo);
            return null;
        }
    }

    public static void a(String str, Exception exc, UnitType unitType) throws InterruptedException {
        ModInfo modInfo = null;
        if (unitType instanceof CustomUnitConfig) {
            modInfo = ((CustomUnitConfig) unitType).modInfo;
        }
        a(str, exc, modInfo);
    }

    public static String a(ModInfo modInfo, String str, boolean z) {
        if (modInfo != null) {
            String strMapPath = FileHelper.mapPath(modInfo.sourceFolder);
            str = FileHelper.mapPath(str);
            if (str.startsWith(strMapPath)) {
                str = str.substring(strMapPath.length());
                if (str.startsWith("/")) {
                    str = str.substring(1);
                }
                if (str.startsWith("\\")) {
                    str = str.substring(1);
                }
            }
            if (z) {
                str = str + " (in mod " + modInfo.getDisplayTitle() + ")";
            }
        }
        return str;
    }

    public static void a(String str, Exception exc, ModInfo modInfo) throws InterruptedException {
        String strIsGreaterThan;
        String str2;
        GameEngine.getScaledValue("Error while loading unit:" + str);
        GameEngine.printStackTrace(exc);
        if (str == null) {
            str = "<null>";
        }
        if (exc instanceof bo) {
            strIsGreaterThan = exc.getMessage();
        } else {
            strIsGreaterThan = Utility.isGreaterThan(exc);
        }
        if (strIsGreaterThan == null) {
            strIsGreaterThan = "<No error cause>";
        }
        if (!strIsGreaterThan.contains("unit config file")) {
            strIsGreaterThan = strIsGreaterThan.replace(str + ": ", VariableScope.nullOrMissingString).replace(str, VariableScope.nullOrMissingString);
        }
        String strA = a(modInfo, str, true);
        if (modInfo != null) {
            str2 = "Error loading unit: " + strA + ": \n" + strIsGreaterThan;
        } else if (strIsGreaterThan.contains("Error loading core unit")) {
            str2 = strIsGreaterThan;
        } else {
            str2 = "Error loading core unit: " + strA + ": \n" + strIsGreaterThan + " (This might be from placing a mod in 'assets/', they should go under 'mods/')";
        }
        if (exc instanceof bo) {
            bo boVar = (bo) exc;
            if (boVar.filePath != null || boVar.errorContext != null) {
                str2 = str2 + " (section:" + boVar.filePath + ", key:" + boVar.errorContext + ")";
            }
        }
        boolean z = false;
        if (modInfo != null) {
            z = modInfo.disabled;
        }
        if (!z) {
        }
        if (s != null) {
            s = str2;
        }
        if (modInfo != null) {
            modInfo.addError(str2);
        } else {
            try {
                Thread.sleep(2L);
            } catch (InterruptedException e2) {
            }
            throw new RuntimeException(str2, exc);
        }
    }

    public static void b(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, boolean z) throws bo {
        String string = iniFile.getString(str, str2 + "name", (String) null);
        if (string == null) {
            return;
        }
        for (String str3 : string.split(",")) {
            String strTrim = str3.trim();
            CustomActionConfig customActionConfig = new CustomActionConfig();
            customActionConfig.stringId = strTrim;
            customActionConfig.isBuildAction = iniFile.getBoolean(str, str2 + "extraLagHidingInUI", (Boolean) false).booleanValue();
            customActionConfig.buildTime = iniFile.getFloat(str, str2 + "pos", Float.valueOf(999.0f)).floatValue();
            customActionConfig.condition12 = iniFile.b(str, str2 + "tech", (Integer) 1).intValue();
            customActionConfig.isCondition2 = iniFile.getBoolean(str, str2 + "forceNano", (Boolean) false).booleanValue();
            customActionConfig.condition13 = iniFile.getString(str, str2 + "type", (String) null);
            customActionConfig.buildCost = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str2 + "price", (com.corrodinggames.rts.game.units.custom.d.b) null);
            customActionConfig.condition10 = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isGuiBlinking", (LogicBoolean) null);
            customActionConfig.enabledCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isVisible", (LogicBoolean) null);
            customActionConfig.highlightCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isLocked", (LogicBoolean) null);
            customActionConfig.highlightText = a(customUnitConfig, iniFile, str, str2 + "isLockedMessage", (String) null);
            if (customActionConfig.highlightCondition != null) {
                customActionConfig.hideInBuildMenu = true;
            }
            if (customActionConfig.highlightCondition == LogicBoolean.falseBoolean) {
                customActionConfig.highlightCondition = null;
            }
            customActionConfig.highlightColorCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isLockedAlt", (LogicBoolean) null);
            customActionConfig.highlightColor = a(customUnitConfig, iniFile, str, str2 + "isLockedAltMessage", (String) null);
            if (customActionConfig.highlightColorCondition != null) {
                customActionConfig.hideInBuildMenu = true;
            }
            if (customActionConfig.highlightColorCondition == LogicBoolean.falseBoolean) {
                customActionConfig.highlightColorCondition = null;
            }
            customActionConfig.iconCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isLockedAlt2", (LogicBoolean) null);
            customActionConfig.icon = a(customUnitConfig, iniFile, str, str2 + "isLockedAlt2Message", (String) null);
            if (customActionConfig.iconCondition != null) {
                customActionConfig.hideInBuildMenu = true;
            }
            if (customActionConfig.iconCondition == LogicBoolean.falseBoolean) {
                customActionConfig.iconCondition = null;
            }
            com.corrodinggames.rts.game.units.custom.d.b bVarA = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str2 + "addResources", true);
            if (bVarA != null && bVarA.d()) {
                customActionConfig.energyCost = bVarA;
            }
            customActionConfig.aM = BuildType.build;
            if (!"NONE".equalsIgnoreCase(strTrim)) {
                customUnitConfig.f79gh.add(customActionConfig);
            }
        }
    }

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, String str3, boolean z, boolean z2) throws bo {
        ArrayList arrayListA;
        CustomActionConfig customActionConfig = new CustomActionConfig();
        String string = iniFile.getString(str, str2 + "convertTo", (String) null);
        String string2 = iniFile.getString(str, str2 + "whenBuilding_temporarilyConvertTo", (String) null);
        CustomUnitDataField[] customUnitDataFieldArrA = as.a(iniFile, str, str2 + "whenBuilding_temporarilyConvertTo_keepFields", (CustomUnitDataField[]) null);
        Float f2 = iniFile.getFloat(str, str2 + "addEnergy", (Float) null);
        com.corrodinggames.rts.game.units.custom.d.b bVarA = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str2 + "addResources", true);
        customUnitConfig.a(bVarA);
        com.corrodinggames.rts.game.units.custom.d.b bVarA2 = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str2 + "addResourcesScaledByAIHandicaps", true);
        customUnitConfig.a(bVarA2);
        String string3 = iniFile.getString(str, str2 + "fireTurretXAtGround", (String) null);
        LogicBoolean logicBooleanB = iniFile.b(customUnitConfig, str, str2 + "alsoTriggerOrQueueActionWithTarget", null);
        LogicBoolean logicBoolean = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "alsoTriggerOrQueueActionConditional", (LogicBoolean) null);
        String string4 = iniFile.getString(str, str2 + "alsoTriggerAction", (String) null);
        LogicBoolean logicBooleanC = iniFile.c(customUnitConfig, str, str2 + "alsoTriggerActionRepeat", null);
        String string5 = iniFile.getString(str, str2 + "alsoQueueAction", (String) null);
        String string6 = iniFile.getString(str, str2 + "spawnEffects", (String) null);
        String string7 = iniFile.getString(str, str2 + "spawnEffectsOnQueue", (String) null);
        String string8 = iniFile.getString(str, str2 + "playSoundAtUnit", (String) null);
        String string9 = iniFile.getString(str, str2 + "playSoundGlobally", (String) null);
        String string10 = iniFile.getString(str, str2 + "playSoundToPlayer", (String) null);
        String string11 = iniFile.getString(str, str2 + "playSoundToPlayerOnQueue", (String) null);
        com.corrodinggames.rts.game.units.custom.a.a.o.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.e.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.h.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.a.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.k.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.b.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.d.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.l.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.g.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.m.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.f.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.j.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        com.corrodinggames.rts.game.units.custom.a.a.i.a(customUnitConfig, iniFile, str, str2, customActionConfig, str3, z);
        LogicBoolean logicBoolean2 = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "resetCustomTimer", (LogicBoolean) null);
        boolean z3 = false;
        if (z) {
            z3 = true;
        } else {
            if (string != null || string2 != null || f2 != null || string3 != null) {
                z3 = true;
            }
            if (bVarA.d() || bVarA2.d()) {
                z3 = true;
            }
            if (string4 != null || string5 != null || string6 != null || 0 != 0) {
                z3 = true;
            }
            if (string8 != null || string9 != null || string10 != null || string11 != null) {
                z3 = true;
            }
            if (customActionConfig.ac.size() > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if ("NONE".equalsIgnoreCase(string)) {
                string = null;
            }
            if ("NONE".equalsIgnoreCase(string2)) {
                string2 = null;
            }
            if (string3 != null && string3.equalsIgnoreCase("NONE")) {
                string3 = null;
            }
            customActionConfig.id = customUnitConfig.f79gh.size();
            String string12 = iniFile.getString(str, str2 + "id", (String) null);
            if (string12 != null) {
                customActionConfig.name = "c" + string12;
                if (customActionConfig.name.contains(" ")) {
                    throw new RuntimeException("[" + str + "]id cannot contain space");
                }
                if (customActionConfig.name.contains(",")) {
                    throw new RuntimeException("[" + str + "]id cannot contain ,");
                }
                if (customActionConfig.name.contains(":")) {
                    throw new RuntimeException("[" + str + "]id cannot contain :");
                }
                if (customActionConfig.name.contains("(")) {
                    throw new RuntimeException("[" + str + "]id cannot contain (");
                }
                if (customActionConfig.name.contains("��")) {
                    throw new RuntimeException("[" + str + "]id cannot contain null");
                }
                if (customActionConfig.name.length() > 15) {
                    throw new RuntimeException("[" + str + "]id cannot be longer than 15 characters");
                }
                Iterator it = customUnitConfig.f79gh.iterator();
                while (it.hasNext()) {
                    if (customActionConfig.name.equalsIgnoreCase(((CustomActionConfig) it.next()).name)) {
                        throw new RuntimeException("[" + str + "]id more than one action exists with id: " + string12);
                    }
                }
            }
            customActionConfig.displayName = str3;
            customActionConfig.isBuildAction = iniFile.getBoolean(str, str2 + "extraLagHidingInUI", (Boolean) false).booleanValue();
            customActionConfig.animationSet = AnimationTag.a(iniFile.getString(str, str2 + "tags", (String) null));
            customActionConfig.buildTime = iniFile.getFloat(str, str2 + "pos", Float.valueOf(999.0f)).floatValue();
            customActionConfig.buildCost = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str2 + "price", true);
            customActionConfig.resourceCost = com.corrodinggames.rts.game.units.custom.d.b.b(customUnitConfig, iniFile, str, str2 + "streamingCost", null);
            if (iniFile.getBoolean(str, str2 + "switchPriceWithStreamingCost", (Boolean) false).booleanValue()) {
                if (customActionConfig.resourceCost != null) {
                    throw new RuntimeException("[" + str + "]streamingCost and switchPriceWithStreamingCost=true cannot be used at the same time");
                }
                customActionConfig.resourceCost = com.corrodinggames.rts.game.units.custom.d.b.b(customUnitConfig, iniFile, str, str2 + "price", null);
                customActionConfig.buildCost = com.corrodinggames.rts.game.units.custom.d.b.a;
            }
            customUnitConfig.a(customActionConfig.buildCost);
            if (customActionConfig.resourceCost != null) {
                customUnitConfig.a(customActionConfig.resourceCost);
            }
            customActionConfig.isDefaultAction = iniFile.getBoolean(str, str2 + "highPriorityQueue", (Boolean) false).booleanValue();
            customActionConfig.isDefaultBuildCommand = iniFile.getBoolean(str, str2 + "onlyOneUnitAtATime", (Boolean) false).booleanValue();
            customActionConfig.isDefaultBuildCommand2 = iniFile.getBoolean(str, str2 + "canPlayerCancel", (Boolean) true).booleanValue();
            customActionConfig.isDefaultBuildCommand3 = iniFile.getBoolean(str, str2 + "alwaysSinglePress", (Boolean) false).booleanValue();
            customActionConfig.isQueueUnitCommand = iniFile.getBoolean(str, str2 + "allowMultipleInQueue", (Boolean) true).booleanValue();
            if (!customActionConfig.isDefaultBuildCommand2 && !customActionConfig.isQueueUnitCommand && customActionConfig.isDefaultBuildCommand3) {
                customActionConfig.isDefaultBuildCommand4 = true;
            }
            if (!customActionConfig.isDefaultBuildCommand2) {
                customActionConfig.queueType = ActionType.none;
            } else {
                customActionConfig.queueType = ActionType.popupQueue;
            }
            customActionConfig.displayCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "requireConditional", (LogicBoolean) null);
            customActionConfig.availableCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isActive", (LogicBoolean) null);
            customActionConfig.enabledCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isVisible", (LogicBoolean) null);
            customActionConfig.disableInBuildMenu = iniFile.getBoolean(str, str2 + "isAlsoViewableByEnemies", (Boolean) false).booleanValue();
            customActionConfig.showInBuildMenu = iniFile.getBoolean(str, str2 + "isAlsoViewableByAllies", Boolean.valueOf(customActionConfig.disableInBuildMenu)).booleanValue();
            if (z2) {
                if (customActionConfig.enabledCondition != null && !LogicBoolean.isStaticFalse(customActionConfig.enabledCondition)) {
                    throw new RuntimeException("[" + str + "]isVisible doesn't make sense to use in hidden actions");
                }
                customActionConfig.enabledCondition = LogicBoolean.falseBoolean;
            }
            customActionConfig.highlightCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isLocked", (LogicBoolean) null);
            customActionConfig.highlightText = a(customUnitConfig, iniFile, str, str2 + "isLockedMessage", (String) null);
            if (customActionConfig.highlightCondition != null) {
                customActionConfig.hideInBuildMenu = true;
            }
            if (customActionConfig.highlightCondition == LogicBoolean.falseBoolean) {
                customActionConfig.highlightCondition = null;
            }
            customActionConfig.highlightColorCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isLockedAlt", (LogicBoolean) null);
            customActionConfig.highlightColor = a(customUnitConfig, iniFile, str, str2 + "isLockedAltMessage", (String) null);
            if (customActionConfig.highlightColorCondition != null) {
                customActionConfig.hideInBuildMenu = true;
            }
            if (customActionConfig.highlightColorCondition == LogicBoolean.falseBoolean) {
                customActionConfig.highlightColorCondition = null;
            }
            customActionConfig.iconCondition = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isLockedAlt2", (LogicBoolean) null);
            customActionConfig.icon = a(customUnitConfig, iniFile, str, str2 + "isLockedAlt2Message", (String) null);
            if (customActionConfig.iconCondition != null) {
                customActionConfig.hideInBuildMenu = true;
            }
            if (customActionConfig.iconCondition == LogicBoolean.falseBoolean) {
                customActionConfig.iconCondition = null;
            }
            customActionConfig.iconColorCondition = LogicBoolean.create(customUnitConfig, iniFile.getString(str, str2 + "ai_isHighPriority", (String) null), null);
            if (customActionConfig.iconColorCondition == LogicBoolean.falseBoolean) {
                customActionConfig.iconColorCondition = null;
            }
            if (customActionConfig.iconColorCondition != null) {
                customUnitConfig.f55fJ = true;
            }
            customActionConfig.iconColor = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "ai_isDisabled", LogicBoolean.falseBoolean);
            customActionConfig.aN = (com.corrodinggames.rts.game.units.custom.a.ActionType) iniFile.getEnum(str, str2 + "aiUse", customActionConfig.aN, com.corrodinggames.rts.game.units.custom.a.ActionType.class);
            customActionConfig.iconUnitType3 = customUnitConfig.a(iniFile.getString(str, str2 + "guiBuildUnit", (String) null), str2 + "guiBuildUnit", str);
            if (customActionConfig.iconUnitType3 != null) {
                customActionConfig.queueType = ActionType.placeBuilding;
                if (string != null) {
                    throw new RuntimeException("[" + str + "]guiBuildUnit and convertTo cannot currently be used the same action");
                }
            }
            customActionConfig.iconUnitType2 = customUnitConfig.a(iniFile.getString(str, str2 + "ai_considerSameAsBuilding", (String) null), str2 + "ai_considerSameAsBuilding", str);
            customActionConfig.condition10 = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "isGuiBlinking", (LogicBoolean) null);
            customActionConfig.texture = a(customUnitConfig.generation_free_in_sandbox, iniFile.getString(str, str2 + "iconImage", "NONE"), customUnitConfig.turretMultiTargeting, customUnitConfig, str, str2 + "iconImage");
            customActionConfig.condition9 = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "iconExtraIsVisible", (LogicBoolean) null);
            if (customActionConfig.condition9 == LogicBoolean.trueBoolean) {
                customActionConfig.condition9 = null;
            }
            customActionConfig.texture2 = customUnitConfig.a(iniFile, str, str2 + "iconExtraImage");
            customActionConfig.texture3 = iniFile.getInt(str, str2 + "iconExtraColor", Integer.valueOf(Color.a(100, 255, 255, 255))).intValue();
            customActionConfig.unitType = UnitReference.parseUnitTypeOrReferenceFromConf(customUnitConfig, iniFile, str, str2 + "unitShownInUI", null);
            if (customActionConfig.unitType != null && customActionConfig.texture != null) {
                throw new RuntimeException("[" + str + "]unitShownInUI and iconImage: doesn't make sense to use both at the same time");
            }
            customActionConfig.isUnitType = iniFile.getBoolean(str, str2 + "unitShownInUIWithHpBar", (Boolean) true).booleanValue();
            customActionConfig.isUnitType2 = iniFile.getBoolean(str, str2 + "unitShownInUIWithProgressBar", (Boolean) true).booleanValue();
            customActionConfig.aG = (ActionDisplayType) iniFile.getEnum(str, str2 + "displayType", customActionConfig.aG, ActionDisplayType.class);
            customActionConfig.isCondition = iniFile.getBoolean(str, str2 + "displayRemainingStockpile", (Boolean) false).booleanValue();
            customActionConfig.description = a(customUnitConfig, iniFile, str, str2 + "text", VariableScope.nullOrMissingString);
            customActionConfig.targetUnitType = UnitReference.parseUnitTypeOrReferenceFromConf(customUnitConfig, iniFile, str, str2 + "textAddUnitName", null);
            customActionConfig.message = a(iniFile, str, str2 + "textPostFix", (String) null);
            customActionConfig.sourceUnitType = UnitReference.parseUnitTypeOrReferenceFromConf(customUnitConfig, iniFile, str, str2 + "descriptionAddFromUnit", null);
            customActionConfig.relatedUnitType = UnitReference.parseUnitTypeOrReferenceFromConf(customUnitConfig, iniFile, str, str2 + "descriptionAddUnitStats", null);
            customActionConfig.requiredUnitType = a(customUnitConfig, iniFile, str, str2 + "description", VariableScope.nullOrMissingString);
            customActionConfig.cooldownTime = iniFile.d(str, str2 + "buildSpeed", Float.valueOf(customActionConfig.cooldownTime)).floatValue();
            if (customActionConfig.cooldownTime == 0.0f) {
                customActionConfig.cooldownTime = 50.0f;
            }
            customActionConfig.autoRepeat = iniFile.getBoolean(str, str2 + "buildSpeed_ignoreFactorySpeedModifiers", Boolean.valueOf(customActionConfig.autoRepeat)).booleanValue();
            boolean z4 = false;
            customActionConfig.autoRepeat2 = iniFile.getBoolean(str, str2 + "whenBuilding_cannotMove", Boolean.valueOf(customActionConfig.autoRepeat2)).booleanValue();
            customActionConfig.animationReference = customUnitConfig.loadCore(iniFile.getString(str, str2 + "whenBuilding_playAnimation", (String) null), customActionConfig.animationReference);
            customActionConfig.animationSpeed = iniFile.getFloat(str, str2 + "whenBuilding_rotateTo", customActionConfig.animationSpeed);
            customActionConfig.isAnimation = iniFile.getBoolean(str, str2 + "whenBuilding_rotateTo_orBackwards", Boolean.valueOf(customActionConfig.isAnimation)).booleanValue();
            customActionConfig.isAnimation2 = iniFile.getBoolean(str, str2 + "whenBuilding_rotateTo_waitTillRotated", Boolean.valueOf(customActionConfig.isAnimation2)).booleanValue();
            customActionConfig.isAnimation3 = iniFile.getBoolean(str, str2 + "whenBuilding_rotateTo_aimAtActionTarget", Boolean.valueOf(customActionConfig.isAnimation3)).booleanValue();
            String string13 = iniFile.getString(str, str2 + "whenBuilding_rotateTo_rotateTurretX", (String) null);
            if (string13 != null) {
                customActionConfig.animation = customUnitConfig.e(string13);
                if (customActionConfig.animation == null) {
                    throw new RuntimeException("Cannot find turret:" + string13 + " for [" + str + "]" + str2 + "whenBuilding_rotateTo_rotateTurretX");
                }
                if (customActionConfig.isAnimation) {
                    throw new RuntimeException("whenBuilding_rotateTo_orBackwards:true not supported with [" + str + "]" + str2 + "whenBuilding_rotateTo_rotateTurretX");
                }
            }
            if (customActionConfig.isAnimation3 && customActionConfig.animationSpeed == null) {
                customActionConfig.animationSpeed = Float.valueOf(0.0f);
            }
            customActionConfig.actionHandler = iniFile.getCustomUnitAction(customUnitConfig, str, str2 + "whenBuilding_triggerAction", (CustomUnitActionHandler) null);
            customActionConfig.isDefaultBuildCommand5 = iniFile.getBoolean(str, str2 + "convertTo_keepCurrentTags", Boolean.valueOf(customActionConfig.isDefaultBuildCommand5)).booleanValue();
            customActionConfig.setUnitData2 = as.a(iniFile, str, str2 + "convertTo_keepCurrentFields", (CustomUnitDataField[]) null);
            if (string2 != null && !"NONE".equalsIgnoreCase(string2)) {
                customActionConfig.spawnUnitType = customUnitConfig.a(string2, str2 + "whenBuilding_temporarilyConvertTo", str);
                customActionConfig.setUnitData = customUnitDataFieldArrA;
                z4 = true;
            }
            if (customActionConfig.autoRepeat2 || customActionConfig.animationReference != null || customActionConfig.animationSpeed != null || customActionConfig.spawnUnitType != null || customActionConfig.actionHandler != null) {
                customUnitConfig.isFactory = true;
            }
            customActionConfig.aM = BuildType.convert;
            if (string != null && !"NONE".equalsIgnoreCase(string)) {
                customActionConfig.iconUnitType = customUnitConfig.a(string, str2 + "convertTo", str);
                customActionConfig.stringId = string;
                customActionConfig.isQueueUnitCommand = false;
                z4 = true;
            }
            if (f2 != null) {
                customActionConfig.delay = f2;
                z4 = true;
            }
            if (bVarA != null && bVarA.d()) {
                customActionConfig.energyCost = bVarA;
                z4 = true;
            }
            if (bVarA2 != null && bVarA2.d()) {
                customActionConfig.energyCost2 = bVarA2;
                z4 = true;
            }
            customActionConfig.offset = iniFile.getPointF(str, str2 + "fireTurretXAtGround_withOffset", (PointF) null);
            customActionConfig.condition = iniFile.b(customUnitConfig, str, str2 + "fireTurretXAtGround_withTarget", null);
            customActionConfig.condition3 = iniFile.b(str, str2 + "fireTurretXAtGround_count", (Integer) 1).intValue();
            customActionConfig.condition5 = com.corrodinggames.rts.game.units.custom.b.c.a(customUnitConfig, iniFile.getString(str, "fireTurretXAtGround_showGuideDecals", (String) null));
            if (customActionConfig.condition != null && customActionConfig.offset == null) {
                customActionConfig.offset = new PointF(0.0f, 0.0f);
            }
            String string14 = iniFile.getString(str, str2 + "fireTurretXAtGround_withProjectile", (String) null);
            if (string14 != null) {
                customActionConfig.condition2 = customUnitConfig.f(string14);
                if (customActionConfig.condition2 == null) {
                    throw new RuntimeException("Cannot find projectile:" + string14 + " for [" + str + "]" + str2 + "fireTurretXAtGround_withProjectile");
                }
            }
            String string15 = iniFile.getString(str, str2 + "fireTurretXAtGround_onlyOverPassableTileOf", (String) null);
            if (string15 != null) {
                customActionConfig.condition4 = UnitMovementType.a(string15, str2 + "fireTurretXAtGround_overPassableTileOf");
            }
            if (string3 != null) {
                bn bnVarE = customUnitConfig.e(string3);
                if (bnVarE == null) {
                    throw new RuntimeException("Cannot find turret:" + string3 + " for [" + str + "]" + str2 + "fireTurretXAtGround");
                }
                customActionConfig.energyCost3 = Integer.valueOf(bnVarE.rotationSpeed);
                if (customActionConfig.offset == null) {
                    customActionConfig.queueType = ActionType.targetGround;
                    if (customActionConfig.iconUnitType3 != null) {
                        throw new RuntimeException("[" + str + "]guiBuildUnit and fireTurretXAtGround (without withOffset) cannot be used in the same action");
                    }
                }
                z4 = true;
            }
            customActionConfig.condition6 = logicBooleanB;
            customActionConfig.condition7 = logicBoolean;
            if (string4 != null && !"NONE".equalsIgnoreCase(string4)) {
                customActionConfig.actionHandler2 = customUnitConfig.c(string4, "alsoTriggerAction", str);
                if (logicBooleanC != null) {
                    if (LogicBoolean.isStaticNumber(logicBooleanC)) {
                        float knownStaticNumber = LogicBoolean.getKnownStaticNumber(logicBooleanC);
                        if (knownStaticNumber == 0.0f) {
                            customActionConfig.actionHandler2 = null;
                        } else if (knownStaticNumber != 1.0f) {
                            customActionConfig.condition8 = logicBooleanC;
                        }
                    } else {
                        customActionConfig.condition8 = logicBooleanC;
                    }
                }
                z4 = true;
            }
            if (string5 != null && !"NONE".equalsIgnoreCase(string5)) {
                customActionConfig.actionHandler3 = customUnitConfig.c(string5, "alsoQueueAction", str);
                z4 = true;
            }
            if (string6 != null) {
                customActionConfig.spawnList = customUnitConfig.a(string6, (CustomUnitSpawnList) null);
                z4 = true;
            }
            if (string7 != null) {
                customActionConfig.spawnList2 = customUnitConfig.a(string7, (CustomUnitSpawnList) null);
                z4 = true;
            }
            if (string8 != null) {
                customActionConfig.spawnList3 = bl.a(customUnitConfig, string8);
                z4 = true;
            }
            if (string9 != null) {
                customActionConfig.spawnList4 = bl.a(customUnitConfig, string9);
                z4 = true;
            }
            if (string10 != null) {
                customActionConfig.spawnList5 = bl.a(customUnitConfig, string10);
                z4 = true;
            }
            if (string11 != null) {
                customActionConfig.spawnList6 = bl.a(customUnitConfig, string11);
                z4 = true;
            }
            if (logicBoolean2 != null) {
                customActionConfig.condition11 = logicBoolean2;
                z4 = true;
            }
            if (customActionConfig.ac.size() > 0) {
                z4 = true;
            }
            ArrayList arrayList = null;
            String string16 = iniFile.getString(str, str2 + "autoTriggerOnEvent", (String) null);
            Integer numB = iniFile.b(str, str2 + "autoTriggerOnEventRecursionLimit", (Integer) null);
            if (numB != null) {
                if (numB.intValue() < 0) {
                    throw new bo("[" + str + "]" + str2 + "autoTriggerOnEventRecursionLimit: Cannot be < 0");
                }
                if (numB.intValue() > 50) {
                    throw new bo("[" + str + "]" + str2 + "autoTriggerOnEventRecursionLimit: Cannot be > 100");
                }
            }
            if (string16 != null && (arrayListA = a(str, str2 + "autoTriggerOnEvent", string16)) != null) {
                if (arrayListA.size() < 1) {
                    throw new bo("[" + str + "]" + str2 + "autoTriggerOnEvent: Expected 1 or more options, got:" + arrayListA.size());
                }
                Iterator it2 = arrayListA.iterator();
                while (it2.hasNext()) {
                    CustomUnitAI customUnitAI = (CustomUnitAI) it2.next();
                    try {
                        af afVar = (af) IniFile.parseEnum(customUnitAI.a, (Enum) null, af.class);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        CustomEventInfo customEventInfo = new CustomEventInfo();
                        customEventInfo.a = afVar;
                        if (numB != null) {
                            customEventInfo.e = numB.intValue();
                        } else if (customEventInfo.a == af.newMessage) {
                            customEventInfo.e = 4;
                        }
                        if (customUnitAI.b != null) {
                            for (String str4 : customUnitAI.b.keySet()) {
                                String str5 = (String) customUnitAI.b.get(str4);
                                boolean z5 = false;
                                if (str4.equalsIgnoreCase("withtag")) {
                                    if (customEventInfo.a != af.tookDamage && customEventInfo.a != af.newMessage) {
                                        throw new bo("[" + str + "]" + str2 + "autoTriggerOnEvent: " + customEventInfo.a.name() + " doesn't support parameter: " + str4);
                                    }
                                    z5 = true;
                                }
                                if (str4.equalsIgnoreCase("withprojectiletag")) {
                                    if (customEventInfo.a != af.tookDamage) {
                                        throw new bo("[" + str + "]" + str2 + "autoTriggerOnEvent: " + customEventInfo.a.name() + " doesn't support parameter: " + str4);
                                    }
                                    z5 = true;
                                }
                                if (str4.equalsIgnoreCase("withactiontag")) {
                                    if (customEventInfo.a != af.queueItemAdded && customEventInfo.a != af.queueItemCancelled) {
                                        throw new bo("[" + str + "]" + str2 + "autoTriggerOnEvent: " + customEventInfo.a.name() + " doesn't support parameter: " + str4);
                                    }
                                    z5 = true;
                                }
                                if (z5) {
                                    String strSplit = Utility.split(str5);
                                    if (strSplit == null) {
                                        throw new bo("[" + str + "]" + str2 + "autoTriggerOnEvent: " + customEventInfo.a.name() + " expected quoted string, got: " + str5);
                                    }
                                    if (customEventInfo.d != null) {
                                        throw new bo("[" + str + "]" + str2 + "autoTriggerOnEvent: " + customEventInfo.a.name() + " tag was set twice");
                                    }
                                    customEventInfo.d = IniFile.j(str, str2 + "autoTriggerOnEvent", strSplit);
                                } else {
                                    throw new bo("[" + str + "]" + str2 + "autoTriggerOnEvent: Unknown parameter: " + str4);
                                }
                            }
                        }
                        arrayList.add(customEventInfo);
                    } catch (bo e2) {
                        throw new bo("[" + str + "]" + str2 + "autoTriggerOnEvent: " + e2.getMessage(), e2);
                    }
                }
            }
            LogicBoolean logicBoolean3 = iniFile.getLogicBoolean(customUnitConfig, str, str2 + "autoTrigger", (LogicBoolean) null);
            String string17 = iniFile.getString(str, str2 + "autoTrigger", (String) null);
            UpdateFrequency updateFrequency = (UpdateFrequency) iniFile.getEnum(str, str2 + "autoTriggerCheckRate", customUnitConfig.startInNeutralTeam, UpdateFrequency.class);
            customActionConfig.addToBuildQueue = z4;
            if (z4 || customActionConfig.enabledCondition != null) {
                if (logicBoolean3 != null && z4) {
                    CustomUnitCondition customUnitCondition = new CustomUnitCondition();
                    customUnitCondition.logicBoolean = logicBoolean3;
                    customUnitCondition.conditionName = string17;
                    customUnitCondition.triggerType = updateFrequency;
                    customUnitCondition.action = new C0004g(customActionConfig, customUnitConfig.a(customActionConfig.stringId, "[" + str + "]" + str2, str));
                    customUnitConfig.f68fW.add(customUnitCondition);
                }
                if (arrayList != null && z4) {
                    C0004g c0004g = new C0004g(customActionConfig, customUnitConfig.a(customActionConfig.stringId, "[" + str + "]" + str2, str));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        CustomEventInfo customEventInfo2 = (CustomEventInfo) it3.next();
                        customEventInfo2.b = c0004g;
                        customEventInfo2.c = customUnitConfig;
                        customUnitConfig.f88gq.add(customEventInfo2);
                    }
                }
                if (customActionConfig.stringId != null && customActionConfig.buildCost != null && customActionConfig.buildCost.b > 0) {
                    customUnitConfig.f80gi = true;
                }
                customUnitConfig.f79gh.add(customActionConfig);
            }
        }
    }

    public static String a(CustomUnitConfig customUnitConfig, String str, String str2) {
        if (str2.startsWith("SHARED:")) {
            str2 = str2.substring("SHARED:".length());
            str = "units/shared/common.ini";
        }
        if (str2.startsWith("CORE:")) {
            str2 = str2.substring("CORE:".length());
            str = "units/common.ini";
        }
        if (str2.startsWith("ROOT:")) {
            str2 = str2.substring("ROOT:".length());
            if (customUnitConfig.modInfo == null) {
                str = "units/common.ini";
            } else {
                str = customUnitConfig.modInfo.sourceFolder + "/common.ini";
            }
        }
        String str3 = Utility.getRealPath(str) + "/";
        while (true) {
            if (str2.startsWith("/") || str2.startsWith("\\")) {
                str2 = str2.substring(1);
            } else {
                return str3 + str2;
            }
        }
    }

    public static void a(long j2, ah ahVar) {
        ahVar.o += PerformanceProfiler.a(j2);
    }

    public static void i() {
        GameEngine.logInfo("==Timing==");
        for (ah ahVar : ah.values()) {
            GameEngine.logInfo(ahVar.name() + ": " + PerformanceProfiler.a(ahVar.o));
        }
    }

    public static void j() {
        for (ah ahVar : ah.values()) {
            ahVar.o = 0.0d;
        }
    }

    public static Texture a(String str, String str2, boolean z, CustomUnitConfig customUnitConfig, String str3, String str4) {
        try {
            return a(str, str2, z, customUnitConfig);
        } catch (RuntimeException e2) {
            e2.printStackTrace();
            throw new RuntimeException("[" + str3 + "]" + str4 + ": " + e2.getMessage(), e2);
        }
    }

    public static Texture a(String str, String str2, boolean z, CustomUnitConfig customUnitConfig) throws IOException {
        long jA = PerformanceProfiler.a();
        Texture textureB = b(str, str2, z, customUnitConfig);
        a(jA, ah.imageLoadOrGet);
        return textureB;
    }

    public static Texture b(String str, String str2, boolean z, CustomUnitConfig customUnitConfig) throws IOException {
        Texture textureA;
        if (str2 == null || str2.equalsIgnoreCase("NONE") || str2.equals(VariableScope.nullOrMissingString)) {
            return null;
        }
        boolean z2 = false;
        if (str2.startsWith("SHADOW:")) {
            str2 = str2.substring("SHADOW:".length());
            z2 = true;
        }
        if (str2.startsWith("SHARED:")) {
            str2 = str2.substring("SHARED:".length());
            str = "units/shared/common.ini";
        }
        if (str2.startsWith("CORE:")) {
            str2 = str2.substring("CORE:".length());
            str = "units/common.ini";
        }
        if (str2.startsWith("ROOT:")) {
            str2 = str2.substring("ROOT:".length());
            if (customUnitConfig.modInfo == null) {
                str = "units/common.ini";
            } else {
                str = customUnitConfig.modInfo.sourceFolder + "/common.ini";
            }
        }
        if (str2.startsWith("SHADOW:")) {
            str2 = str2.substring("SHADOW:".length());
            z2 = true;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        String str3 = Utility.getRealPath(str) + "/";
        String str4 = "[" + z + "," + z2 + "]" + str3 + str2;
        Texture textureC = c(str4);
        if (textureC != null) {
            return textureC;
        }
        AssetInputStream assetInputStreamC = c(str3, str2, customUnitConfig);
        int i2 = 0;
        if (e != null) {
            i2 = e.imageCount;
        }
        if (i2 > 5) {
            GameEngine.logInfo("Fast failing to oom image for this mod");
            textureA = gameEngine.graphicsEngine2.r();
        } else {
            long jA = PerformanceProfiler.a();
            try {
                textureA = gameEngine.graphicsEngine2.a((InputStream) assetInputStreamC, true);
                a(jA, ah.imageLoad);
                if (textureA.A()) {
                    GameEngine.logInfo("oomErrors:" + l);
                    l++;
                    if (e != null) {
                        e.imageCount++;
                        e.soundCount++;
                    }
                } else if (e != null && !e.isBuiltIn && GameEngine.isDebugVersionStatic2) {
                    textureA.z();
                }
            } catch (RuntimeException e2) {
                GameEngine.logInfo("imageStream:" + assetInputStreamC);
                throw new RuntimeException("Error decode image from: " + FileHelper.getFileName(str3 + str2), e2);
            }
        }
        try {
            assetInputStreamC.close();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        if (textureA == null) {
            throw new RuntimeException("Failed to decode image: " + FileHelper.convertAbstractPath(str3 + str2));
        }
        textureA.a(z);
        if (z2) {
            textureA = BaseUnit.attackUnit(textureA, textureA.p, textureA.q);
        }
        a_texture(textureA);
        a(str4, textureA);
        return textureA;
    }

    public static void a(String str, Texture texture) {
        g.put(str, texture);
    }

    public static Texture c(String str) {
        Texture texture = (Texture) g.get(str);
        if (texture != null) {
            j++;
            a_texture(texture);
            texture.t();
            return texture;
        }
        if (k) {
            GameEngine.logInfo("loadImageInConf: cache miss: " + str);
        }
        i++;
        return null;
    }

    public static Sound a(String str, String str2, CustomUnitConfig customUnitConfig) {
        long jA = PerformanceProfiler.a();
        Sound soundB = b(str, str2, customUnitConfig);
        a(jA, ah.soundLoadOrGet);
        return soundB;
    }

    public static Sound b(String str, String str2, CustomUnitConfig customUnitConfig) {
        if (str2 == null || str2.equalsIgnoreCase("NONE")) {
            return null;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if (!str2.contains(".")) {
            return gameEngine.soundEngine.getSound(str2);
        }
        if (str2.startsWith("ROOT:")) {
            str2 = str2.substring("ROOT:".length());
            if (customUnitConfig.modInfo == null) {
                str = "units/common.ini";
            } else {
                str = customUnitConfig.modInfo.sourceFolder + "/common.ini";
            }
        }
        if (str2.startsWith("CORE:")) {
            str2 = str2.substring("CORE:".length());
            str = "units/common.ini";
        }
        if (str2.startsWith("SHARED:")) {
            str2 = str2.substring("SHARED:".length());
            str = "units/shared/common.ini";
        }
        String str3 = Utility.getRealPath(str) + "/";
        String str4 = str3 + str2;
        Sound sound = (Sound) h.get(str4);
        if (sound != null) {
            a_sound(sound);
            return sound;
        }
        if (!str2.toLowerCase(Locale.ROOT).endsWith(".ogg") && !str2.toLowerCase(Locale.ROOT).endsWith(".wav")) {
            throw new RuntimeException("Failed to open sound: " + str3 + VariableScope.nullOrMissingString + str2 + " only the ogg & wav sound formats are supported.");
        }
        AssetInputStream assetInputStreamC = c(str3, str2, customUnitConfig);
        long jA = PerformanceProfiler.a();
        Sound soundLoadSound = gameEngine.soundEngine.loadSound(str2, assetInputStreamC, false);
        try {
            assetInputStreamC.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a(jA, ah.soundLoad);
        if (soundLoadSound == null) {
            String str5 = "Sound file found but failed to load: " + str4;
            if (str2.toLowerCase(Locale.ROOT).endsWith(".ogg")) {
                str5 = str5 + " - Check if this file is truly a ogg";
            }
            customUnitConfig.r(str5);
            return gameEngine.soundEngine.getNullSound("Failed to load");
        }
        a_sound(soundLoadSound);
        h.put(str4, soundLoadSound);
        return soundLoadSound;
    }

    public static boolean a(String str, String str2, String str3, ModInfo modInfo) throws IOException {
        if (str2 == null || !str2.contains("..") || GameEngine.isDesktopVersion()) {
            return true;
        }
        String canonicalPath = new File(FileHelper.convertAbstractPath(str3)).getCanonicalPath();
        if (canonicalPath.startsWith(new File(FileHelper.convertAbstractPath("units")).getCanonicalPath())) {
            return true;
        }
        String canonicalPath2 = modInfo.getCanonicalPath();
        boolean zStartsWith = canonicalPath.startsWith(canonicalPath2);
        if (!zStartsWith) {
            GameEngine.getScaledValue("File: '" + canonicalPath + "' is not within mod: '" + canonicalPath2 + "'");
        }
        return zStartsWith;
    }

    public static String a(String str, String str2) {
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        while (true) {
            if (str2.startsWith("/") || str2.startsWith("\\")) {
                str2 = str2.substring(1);
            } else {
                return str + str2;
            }
        }
    }

    public static AssetInputStream c(String str, String str2, CustomUnitConfig customUnitConfig) {
        String strA = a(str, str2);
        ModInfo modInfo = null;
        if (customUnitConfig != null) {
            modInfo = customUnitConfig.modInfo;
        } else {
            GameEngine.getGameContext("findAssetSteam meta==null");
        }
        if (modInfo != null) {
            try {
                if (!a(str, str2, strA, modInfo)) {
                    throw new RuntimeException("File is outside mod: " + strA);
                }
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        }
        AssetInputStream assetInputStreamOpenFileByPath = FileHelper.openFileByPath(strA);
        if (assetInputStreamOpenFileByPath == null) {
            GameEngine.logInfo("Orginal path: " + strA);
            throw new RuntimeException("IO Error: Failed to open: " + a(modInfo, strA, true));
        }
        return assetInputStreamOpenFileByPath;
    }

    public static void b(CustomUnitConfig customUnitConfig) {
        ba[] baVarArr = customUnitConfig.energyDisplayName;
        for (ba baVar : baVarArr) {
            float f2 = -1.0f;
            ba baVar2 = null;
            float f3 = 1.0f;
            if (baVar.o) {
                f3 = 0.1f;
            }
            for (ba baVar3 : baVarArr) {
                if (baVar != baVar3 && !baVar3.l) {
                    float fDistanceSq = Utility.distanceSq(baVar.d * f3, baVar.e, baVar3.d * f3, baVar3.e);
                    if (baVar2 == null || fDistanceSq < f2) {
                        f2 = fDistanceSq;
                        baVar2 = baVar3;
                    }
                }
            }
            float fSortRect = Utility.sortRect(f2) + 2.0f;
            float f4 = fSortRect * fSortRect;
            ArrayList arrayList = new ArrayList();
            for (ba baVar4 : baVarArr) {
                if (baVar != baVar4 && !baVar4.l && Utility.distanceSq(baVar.d * f3, baVar.e, baVar4.d * f3, baVar4.e) <= f4) {
                    arrayList.add(Integer.valueOf(baVar4.a));
                }
            }
            baVar.S = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                baVar.S[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
        }
    }

    public static String k() {
        return "builtin_mods";
    }

    public static String l() {
        return "builtin_mods_enabled";
    }

    public static String m() {
        String str;
        if (GameEngine.isPausedStatic2) {
            str = "/SD/mods/units";
        } else {
            str = "/SD/rustedWarfare/units";
        }
        return str;
    }

    public static ArrayList a(String str, String str2, String str3) throws bo {
        if (str3 == null || VariableScope.nullOrMissingString.equals(str3) || "NONE".equalsIgnoreCase(str3)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = com.corrodinggames.rts.gameFramework.utility.al.a(str3, ",", false).iterator();
        while (it.hasNext()) {
            String strTrim = ((String) it.next()).trim();
            if (!VariableScope.nullOrMissingString.equals(strTrim)) {
                String strTrim2 = null;
                if (strTrim.contains("(") && strTrim.contains(")")) {
                    String[] strArrB = com.corrodinggames.rts.gameFramework.utility.al.b(strTrim, "(");
                    if (strArrB == null) {
                        throw new bo("[" + str + "]" + str2 + ": Unexpected format for '" + strTrim + "' of " + str3);
                    }
                    strTrim = strArrB[0];
                    strTrim2 = strArrB[1].trim();
                }
                CustomUnitAI customUnitAI = new CustomUnitAI();
                customUnitAI.a = strTrim;
                if (strTrim2 != null) {
                    if (!strTrim2.endsWith(")")) {
                        throw new bo("[" + str + "]" + str2 + ": Expected ')' in '" + strTrim + "' of " + str3);
                    }
                    Iterator it2 = com.corrodinggames.rts.gameFramework.utility.al.a(strTrim2.substring(0, strTrim2.length() - 1), ",", false, false).iterator();
                    while (it2.hasNext()) {
                        String str4 = (String) it2.next();
                        if (!str4.trim().equals(VariableScope.nullOrMissingString)) {
                            String[] strArrB2 = com.corrodinggames.rts.gameFramework.utility.al.b(str4, "=");
                            if (strArrB2 == null) {
                                throw new RuntimeException("[" + str + "]" + str2 + ": Unexpected key format for '" + strTrim + "' of " + str3);
                            }
                            String strTrim3 = strArrB2[0].trim();
                            String strTrim4 = strArrB2[1].trim();
                            if (customUnitAI.b == null) {
                                customUnitAI.b = new HashMap();
                            }
                            customUnitAI.b.put(strTrim3, strTrim4);
                        }
                    }
                }
                arrayList.add(customUnitAI);
            }
        }
        return arrayList;
    }
}
