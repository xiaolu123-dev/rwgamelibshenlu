package com.corrodinggames.rts.gameFramework;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import com.corrodinggames.rts.appFramework.AppFrameworkUtils;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.i.ModManager;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/SettingsEngine.class */
public class SettingsEngine {
    public boolean enableSounds;
    public boolean enableMouseCapture;
    public boolean androidNoSoundPrioritiesDebug;
    public boolean disableDigitGrouping;
    public String slick2dResolution;
    public int settingsGameVersion;
    public int settingsGameVersionFirst;
    public String slick2dFullScreenResolution;
    public boolean upgradedToNoPublicStorage;
    public boolean upgradedToNoPublicStorageWarningShown;
    public boolean slick2dFullScreen;
    public boolean slick2dBorderless;
    public boolean autosaving;
    public float masterVolume;
    public float gameVolume;
    public float interfaceVolume;
    public float musicVolume;
    public float scrollSpeed;
    public float edgeScrollSpeed;

    /* renamed from: hasPlayedGameOrSeenHelp */
    public boolean hasPlayedOrSeenHelp;

    /* renamed from: onscreenControls */
    public boolean onScreenControls;
    public boolean trackpad;
    public boolean dpad;

    /* renamed from: batterySaving */
    public boolean isBatterySavingEnabled;

    /* renamed from: highRefreshRate */
    public boolean isHighRefreshRateEnabled;

    /* renamed from: renderBackground */
    public boolean shouldRenderBackground;

    /* renamed from: renderExtraLayers */
    public boolean shouldRenderExtraLayers;

    /* renamed from: immersiveFullScreen */
    public boolean isImmersiveFullScreenEnabled;

    /* renamed from: displayOverCutout */
    public boolean shouldDisplayOverCutout;

    /* renamed from: unlockedScreenRotation */
    public boolean isScreenRotationUnlocked;

    /* renamed from: renderDoubleScale */
    public boolean isRenderDoubleScaleEnabled;
    public float uiRenderScale;

    /* renamed from: renderClouds */
    public boolean shouldRenderClouds;

    /* renamed from: renderWithLineWidth */
    public boolean shouldRenderWithLineWidth;

    /* renamed from: softFogFading */
    public boolean isSoftFogFadingEnabled;

    /* renamed from: showUnitGroups */
    public boolean shouldShowUnitGroups;

    /* renamed from: allowGameRecording */
    public boolean isGameRecordingAllowed;

    /* renamed from: renderControls */
    public boolean shouldRenderControls;

    /* renamed from: showHp */
    public boolean shouldShowHp;

    /* renamed from: showHpChanges */
    public boolean shouldShowHpChanges;

    /* renamed from: showUnitIcons */
    public boolean shouldShowUnitIcons;

    /* renamed from: gestureZoom */
    public boolean isGestureZoomEnabled;

    /* renamed from: useCircleSelect */
    public boolean shouldUseCircleSelect;

    /* renamed from: showZoomButton */
    public boolean shouldShowZoomButton;

    /* renamed from: showFps */
    public boolean shouldShowFps;

    /* renamed from: newRender */
    public boolean isNewRenderEnabled;

    /* renamed from: shaderEffects */
    public boolean isShaderEffectsEnabled;

    /* renamed from: teamShaders */
    public boolean areTeamShadersEnabled;

    /* renamed from: showUnitWaypoints */
    public boolean shouldShowUnitWaypoints;

    /* renamed from: useMinimapAllyColors */
    public boolean shouldUseMinimapAllyColors;

    /* renamed from: showWarLogOnScreen */
    public boolean shouldShowWarLogOnScreen;

    /* renamed from: classicInterface */
    public boolean isClassicInterfaceEnabled;

    /* renamed from: quickRally */
    public boolean isQuickRallyEnabled;

    /* renamed from: doubleClickToAttackMove */
    public boolean isDoubleClickToAttackMoveEnabled;

    /* renamed from: showMapPingsOnBattlefield */
    public boolean shouldShowMapPingsOnBattlefield;

    /* renamed from: showMapPingsOnMinimap */
    public boolean shouldShowMapPingsOnMinimap;

    /* renamed from: showPlayerChatInGame */
    public boolean shouldShowPlayerChatInGame;

    /* renamed from: sendReports */
    public boolean shouldSendReports;

    /* renamed from: shownAudioWarning */
    public boolean hasShownAudioWarning;

    /* renamed from: mouseSupport */
    public boolean isMouseSupportEnabled;

    /* renamed from: keyboardSupport */
    public boolean isKeyboardSupportEnabled;

    /* renamed from: forceEnglish */
    public boolean isEnglishForced;
    public String overrideLanguageCode;

    /* renamed from: saveMultiplayerReplays */
    public boolean shouldSaveMultiplayerReplays;

    /* renamed from: replaysShowRecordedChat */
    public boolean shouldReplaysShowRecordedChat;
    public int nextBackgroundMap;
    public String lastNetworkPlayerName;
    public String lastNetworkIP;
    public String lastDebugOption;
    public boolean landscapeOrientation;
    public int aiDifficulty;
    public int locationAction;
    public int locationDpad;
    public int keyAction;
    public int keyJump;
    public int keyLeft;
    public int keyRight;
    public int keyDown;
    public String uuid;
    public String networkClientId;
    public String networkClientIdMachineKey;
    public String networkServerId;
    public int numIncompleteLoadAttempts;
    public int numLoadsSinceRunningGameOrNormalExit;
    public int lastSeenMessageId;
    public String lastSeenMessageIds;
    public int networkPort;

    /* renamed from: udpInMultiplayer */
    public boolean isUdpInMultiplayerEnabled;
    public int banTimeInSecondsAfterKick;
    public int numberOfWins;
    public boolean rateGameShown;
    public int mouseOrders;
    public int mousePlacement;

    /* renamed from: liveReloading */
    public boolean isLiveReloadingEnabled;

    /* renamed from: renderVsync */
    public boolean isRenderVsyncEnabled;

    /* renamed from: renderSmoothDelta */
    public boolean isRenderSmoothDeltaEnabled;
    public int teamUnitCapSinglePlayer;
    public int teamUnitCapHostedGame;

    /* renamed from: showChatAndPingShortcuts */
    public boolean shouldShowChatAndPingShortcuts;
    public String modSettings;
    public int modSettingsVersion;
    public int storageType;
    public boolean hasSelectedAStorageType;
    public boolean hadStoragePermissionInPast;

    /* renamed from: loadDisabledModData */
    public boolean shouldLoadDisabledModData;
    public int lastModCount;
    public String modSAFlinks;
    public boolean externalSAFWorking;
    public String externalSAFLink;
    public String externalSAFPathShown;
    public String externalSAFPathExtra;

    /* renamed from: smartSelection_v2 */
    public boolean isSmartSelectionV2Enabled;

    /* renamed from: replayTracing */
    public boolean isReplayTracingEnabled;
    SharedPreferences prefs;
    static SettingsEngine settingsEngine = null;

    /* renamed from: resizeFontWithUIScale */
    public boolean shouldResizeFontWithUIScale = true;
    public float renderDensity = 1.0f;

    /* renamed from: renderExtraShadows */
    public boolean shouldRenderExtraShadows = true;

    /* renamed from: renderFancyWater */
    public boolean shouldRenderFancyWater = false;

    /* renamed from: showActionInfoHoverNearMouse */
    public boolean shouldShowActionInfoHoverNearMouse = true;

    /* renamed from: disableModLazyLoad */
    public boolean isModLazyLoadDisabled = false;

    /* renamed from: renderAntiAlias */
    public boolean isRenderAntiAliasEnabled = true;

    /* renamed from: showSelectedUnitsList */
    public boolean shouldShowSelectedUnitsList = true;
    public String teamColors = "#00ff00,#d02013,#0463f3,#ffff40,#00ffff,#d0f8f7,#000000,#ff00ea,#ff7f18,#9368c4";
    public String teamColorsNames = "GREEN,RED,BLUE,YELLOW,CYAN,WHITE,BLACK,PINK,ORANGE,PURPLE";

    /* renamed from: highGraphics */
    public boolean isHighGraphicsEnabled = true;
    HashMap settingFields = new HashMap();

    public static SettingsEngine getInstance(Context context) {
        if (settingsEngine == null) {
            settingsEngine = new SettingsEngine(context);
        }
        return settingsEngine;
    }

    public boolean getBooleanPref(String str, boolean z) {
        if (GameEngine.isPausedStatic2) {
            return z;
        }
        return this.prefs.getBoolean(str, z);
    }

    public int getIntPref(String str, int i) {
        if (GameEngine.isPausedStatic2) {
            return i;
        }
        return this.prefs.getInt(str, i);
    }

    public float getFloatPref(String str, float f) {
        if (GameEngine.isPausedStatic2) {
            return f;
        }
        return this.prefs.getFloat(str, f);
    }

    public String getStringPref(String str, String str2) {
        if (GameEngine.isPausedStatic2) {
            return str2;
        }
        return this.prefs.getString(str, str2);
    }

    public String getValueDynamic(String str) throws IllegalAccessException, IllegalArgumentException {
        try {
            Field field = (Field) this.settingFields.get(str);
            if (field == null) {
                throw new RuntimeException("Could not find: " + str);
            }
            Object obj = field.get(this);
            if (obj == null) {
                return null;
            }
            return obj.toString();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (IllegalArgumentException e2) {
            throw new RuntimeException(e2);
        }
    }

    public boolean setValueDynamic(String str, String str2) throws IllegalAccessException, IllegalArgumentException {
        try {
            Field field = (Field) this.settingFields.get(str);
            Object objValueOf = str2;
            if (field.getType().equals(Boolean.TYPE)) {
                if (str2 == null) {
                    throw new RuntimeException("value==null");
                }
                objValueOf = Boolean.valueOf(Boolean.parseBoolean(str2));
            }
            if (field.getType().equals(Float.TYPE)) {
                if (str2 != null && str2.contains(",")) {
                    str2 = str2.replace(",", ".");
                }
                objValueOf = Float.valueOf(Float.parseFloat(str2));
            }
            if (field.getType().equals(Integer.TYPE)) {
                objValueOf = Integer.valueOf(Integer.parseInt(str2));
            }
            field.set(this, objValueOf);
            return true;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public String getPreferencesPath() {
        return FileHelper.convertAbstractPath("/SD/rustedWarfare/preferences.ini");
    }

    public boolean saveToFileSystem() throws IllegalAccessException, IllegalArgumentException {
        GameEngine gameEngine = GameEngine.getInstance();
        File file = new File(getPreferencesPath());
        GameEngine.logInfo("Saving settings to: " + file.getAbsolutePath());
        try {
            PrintWriter printWriter = new PrintWriter(file);
            printWriter.println("[settings]");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.settingFields.keySet());
            Collections.sort(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String valueDynamic = getValueDynamic(str);
                if (valueDynamic == null) {
                    valueDynamic = VariableScope.nullOrMissingString;
                }
                printWriter.println(str + ":" + valueDynamic.replace("\\", "\\\\").replace("\n", "\\n"));
            }
            printWriter.println("[keys]");
            Iterator it2 = gameEngine.aiController.al.iterator();
            while (it2.hasNext()) {
                KeyBinding keyBinding = (KeyBinding) it2.next();
                if (keyBinding.b && !keyBinding.d()) {
                    printWriter.println((VariableScope.nullOrMissingString + keyBinding.e()) + ":" + gameEngine.aiController.a(keyBinding));
                }
            }
            printWriter.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            GameEngine.getInstance().runOnMainThread("Failed to save preferences, IO error", 1);
            return false;
        }
    }

    public void loadFromFileSystem() throws IllegalAccessException, IllegalArgumentException {
        GameEngine gameEngine = GameEngine.getInstance();
        String preferencesPath = getPreferencesPath();
        File file = new File(preferencesPath);
        if (!file.exists()) {
            GameEngine.logInfo("preferences not found, not loading (" + preferencesPath + ")");
            return;
        }
        GameEngine.logInfo("loadFromFileSystem filepath: " + file.getAbsolutePath());
        try {
            IniFile iniFile = new IniFile(preferencesPath);
            Iterator it = this.settingFields.entrySet().iterator();
            while (it.hasNext()) {
                String str = (String) ((Map.Entry) it.next()).getKey();
                String string = iniFile.getString("settings", str, (String) null);
                if (GameEngine.isDebugVersionStatic2) {
                    GameEngine.logInfo(str + "= " + string);
                }
                if (string != null && !VariableScope.nullOrMissingString.equals(string)) {
                    if (str.startsWith("key.")) {
                        String strReplace = str.replace("key.", VariableScope.nullOrMissingString);
                        GameEngine.logInfo("loading keybind:" + strReplace);
                        gameEngine.aiController.a(strReplace, string);
                    } else {
                        setValueDynamic(str, string);
                    }
                }
            }
            Iterator it2 = gameEngine.aiController.al.iterator();
            while (it2.hasNext()) {
                KeyBinding keyBinding = (KeyBinding) it2.next();
                if (keyBinding.b && !keyBinding.d()) {
                    String strE = keyBinding.e();
                    String string2 = iniFile.getString("keys", strE, (String) null);
                    if (string2 != null && !VariableScope.nullOrMissingString.equals(string2)) {
                        gameEngine.aiController.a(strE, string2);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            GameEngine.getInstance().runOnMainThread("Failed to load preferences, IO error", 1);
        }
    }

    private SettingsEngine(Context context) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        this.autosaving = true;
        this.uiRenderScale = 1.0f;
        this.shouldRenderClouds = false;
        this.isSoftFogFadingEnabled = false;
        this.isDoubleClickToAttackMoveEnabled = false;
        this.shouldShowMapPingsOnBattlefield = true;
        this.shouldShowMapPingsOnMinimap = true;
        this.shouldShowPlayerChatInGame = true;
        this.banTimeInSecondsAfterKick = 60;
        this.teamUnitCapSinglePlayer = 1000;
        this.teamUnitCapHostedGame = 250;
        this.shouldShowChatAndPingShortcuts = true;
        for (Field field : getClass().getFields()) {
            String name = field.getName();
            if (this.settingFields.get(name) != null) {
                GameEngine.logInfo("SettingsEngine: fields: " + name + " already exists");
            }
            if (GameEngine.isDebugVersionStatic2) {
                GameEngine.logInfo("SettingsEngine: field:" + name);
            }
            this.settingFields.put(name, field);
        }
        if (!GameEngine.isPausedStatic2) {
            this.prefs = context.a("rts_settings", 0);
        }
        int intPref = getIntPref("settingVersion", 1);
        this.settingsGameVersion = getIntPref("settingsGameVersion", 0);
        this.settingsGameVersionFirst = getIntPref("settingsGameVersionFirst", 0);
        if (this.settingsGameVersionFirst == 0) {
            if (this.settingsGameVersion != 0) {
                this.settingsGameVersionFirst = this.settingsGameVersion;
            } else {
                this.settingsGameVersionFirst = 176;
            }
        }
        this.upgradedToNoPublicStorage = getBooleanPref("upgradedToNoPublicStorage", this.settingsGameVersionFirst <= 160);
        this.upgradedToNoPublicStorageWarningShown = getBooleanPref("upgradedToNoPublicStorageWarningShown", false);
        this.slick2dResolution = getStringPref("slick2dResolution", "native");
        this.slick2dFullScreenResolution = getStringPref("slick2dFullScreenResolution", "native");
        this.slick2dFullScreen = getBooleanPref("slick2dFullScreen", false);
        this.hasPlayedOrSeenHelp = getBooleanPref("hasPlayedGameOrSeenHelp", false);
        this.enableSounds = getBooleanPref("enableSounds", true);
        this.enableMouseCapture = getBooleanPref("enableMouseCapture", false);
        this.androidNoSoundPrioritiesDebug = getBooleanPref("androidNoSoundPrioritiesDebug", false);
        this.disableDigitGrouping = getBooleanPref("disableDigitGrouping", false);
        this.musicVolume = getFloatPref("musicVolume", 0.25f);
        this.masterVolume = getFloatPref("masterVolume", GameEngine.isPCVersion() ? 0.5f : 1.0f);
        this.gameVolume = getFloatPref("gameVolume", 1.0f);
        this.interfaceVolume = getFloatPref("interfaceVolume", 0.8f);
        this.scrollSpeed = getFloatPref("scrollSpeed", 1.0f);
        this.edgeScrollSpeed = getFloatPref("edgeScrollSpeed", 1.0f);
        this.onScreenControls = getBooleanPref("onscreenControls", true);
        this.trackpad = getBooleanPref("trackpad", true);
        this.dpad = getBooleanPref("dpad", true);
        this.isBatterySavingEnabled = getBooleanPref("batterySaving", false);
        this.isHighRefreshRateEnabled = getBooleanPref("highRefreshRate", GameEngine.isPCVersion());
        this.isScreenRotationUnlocked = getBooleanPref("unlockedScreenRotation", false);
        this.shouldRenderBackground = getBooleanPref("renderBackground", true);
        this.shouldRenderExtraLayers = getBooleanPref("renderExtraLayers", true);
        this.shouldRenderControls = getBooleanPref("renderControls", true);
        this.isImmersiveFullScreenEnabled = getBooleanPref("immersiveFullScreen", true);
        this.shouldDisplayOverCutout = getBooleanPref("displayOverCutout", false);
        this.isRenderDoubleScaleEnabled = getBooleanPref("renderDoubleScale", false);
        this.shouldShowUnitGroups = getBooleanPref("showUnitGroups", true);
        this.shouldRenderClouds = getBooleanPref("renderClouds", GameEngine.isDebugVersionStatic2 ? true : GameEngine.isPCVersion());
        this.shouldRenderWithLineWidth = getBooleanPref("renderWithLineWidth", true);
        this.isSoftFogFadingEnabled = getBooleanPref("softFogFading", GameEngine.isDebugVersionStatic2 ? true : GameEngine.isPCVersion());
        this.shouldShowUnitWaypoints = getBooleanPref("showUnitWaypoints", true);
        this.shouldUseMinimapAllyColors = getBooleanPref("useMinimapAllyColors", true);
        this.shouldShowWarLogOnScreen = getBooleanPref("showWarLogOnScreen", GameEngine.isPCVersion());
        this.isClassicInterfaceEnabled = getBooleanPref("classicInterface", false);
        boolean z = GameEngine.isPCVersion();
        this.isQuickRallyEnabled = getBooleanPref("quickRally", z);
        if (intPref <= 1 && !GameEngine.isPCVersion()) {
            this.isQuickRallyEnabled = z;
        }
        this.isDoubleClickToAttackMoveEnabled = getBooleanPref("doubleClickToAttackMove", true);
        this.shouldShowMapPingsOnBattlefield = getBooleanPref("showMapPingsOnBattlefield", true);
        this.shouldShowMapPingsOnMinimap = getBooleanPref("showMapPingsOnMinimap", true);
        this.shouldShowPlayerChatInGame = getBooleanPref("showPlayerChatInGame", true);
        this.isGameRecordingAllowed = false;
        this.shouldShowHp = getBooleanPref("showHp", true);
        this.shouldShowHpChanges = getBooleanPref("showHpChanges", true);
        this.shouldShowUnitIcons = getBooleanPref("showUnitIcons", true);
        this.isGestureZoomEnabled = getBooleanPref("gestureZoom", true);
        this.shouldUseCircleSelect = getBooleanPref("useCircleSelect", false);
        this.shouldShowZoomButton = getBooleanPref("showZoomButton", true);
        this.shouldShowFps = getBooleanPref("showFps", false);
        this.isNewRenderEnabled = getBooleanPref("newRender", false);
        this.isShaderEffectsEnabled = getBooleanPref("shaderEffects", false);
        this.areTeamShadersEnabled = getBooleanPref("teamShaders", false);
        this.shouldSendReports = getBooleanPref("sendReports", true);
        this.hasShownAudioWarning = getBooleanPref("shownAudioWarning", false);
        this.isMouseSupportEnabled = getBooleanPref("mouseSupport", !GameEngine.getTeamColor(context));
        this.isKeyboardSupportEnabled = getBooleanPref("keyboardSupport", true);
        this.isEnglishForced = getBooleanPref("forceEnglish", GameEngine.isDebugVersionStatic2);
        boolean z2 = GameEngine.isPCVersion();
        this.shouldSaveMultiplayerReplays = getBooleanPref("saveMultiplayerReplays", z2);
        if (intPref <= 1) {
            this.shouldSaveMultiplayerReplays = z2;
        }
        this.shouldReplaysShowRecordedChat = getBooleanPref("replaysShowRecordedChat", true);
        this.lastNetworkPlayerName = getStringPref("lastNetworkPlayerName", null);
        this.lastNetworkIP = getStringPref("lastNetworkIP", null);
        this.lastDebugOption = getStringPref("lastDebugOption", null);
        this.aiDifficulty = getIntPref("aiDifficulty", 0);
        this.locationDpad = getIntPref("locationDpad", 0);
        this.locationAction = getIntPref("locationAction", 3);
        this.keyAction = getIntPref("keyAction", 23);
        this.keyJump = getIntPref("keyJump", 19);
        this.keyLeft = getIntPref("keyLeft", 21);
        this.keyRight = getIntPref("keyRight", 22);
        this.keyDown = getIntPref("keyDown", 20);
        this.landscapeOrientation = getBooleanPref("landscapeOrientation", true);
        this.networkPort = getIntPref("networkPort", 5123);
        if (this.networkPort < 1024 || this.networkPort > 65535) {
            this.networkPort = 5123;
        }
        this.isUdpInMultiplayerEnabled = getBooleanPref("udpInMultiplayer", false);
        this.banTimeInSecondsAfterKick = getIntPref("banTimeInSecondsAfterKick", 60);
        this.numIncompleteLoadAttempts = getIntPref("numIncompleteLoadAttempts", 0);
        this.numLoadsSinceRunningGameOrNormalExit = getIntPref("numLoadsSinceRunningGameOrNormalExit", 0);
        this.numberOfWins = getIntPref("numberOfWins", 0);
        this.rateGameShown = getBooleanPref("rateGameShown", false);
        this.uuid = getStringPref("uuid", null);
        this.networkClientId = getStringPref("networkClientId", null);
        this.networkServerId = getStringPref("networkServerId", null);
        this.lastSeenMessageId = getIntPref("lastSeenMessageId", -1);
        this.lastSeenMessageIds = getStringPref("lastSeenMessageIds", VariableScope.nullOrMissingString);
        this.nextBackgroundMap = getIntPref("nextBackgroundMap", 1);
        this.shouldShowChatAndPingShortcuts = getBooleanPref("showChatAndPingShortcuts", true);
        this.teamUnitCapSinglePlayer = getIntPref("teamUnitCapSinglePlayer", 1000);
        this.teamUnitCapHostedGame = getIntPref("teamUnitCapHostedGame", 250);
        this.modSettings = getStringPref("modSettings", VariableScope.nullOrMissingString);
        this.modSettingsVersion = getIntPref("modSettingsVersion", 0);
        boolean z3 = false;
        if (GameEngine.isDesktopVersion() && AppFrameworkUtils.hasStoragePermission(AppFrameworkUtils.getContext())) {
            z3 = true;
        }
        this.storageType = getIntPref("storageType", z3 ? 2 : 0);
        this.hadStoragePermissionInPast = getBooleanPref("hadStoragePermissionInPast", false);
        if (z3) {
            this.hadStoragePermissionInPast = true;
        }
        this.hasSelectedAStorageType = getBooleanPref("hasSelectedAStorageType", false);
        this.shouldLoadDisabledModData = getBooleanPref("loadDisabledModData", false);
        this.lastModCount = getIntPref("lastModCount", -1);
        this.modSAFlinks = getStringPref("modSAFlinks", null);
        this.externalSAFWorking = getBooleanPref("externalSAFWorking", false);
        this.externalSAFLink = getStringPref("externalSAFLink", null);
        this.externalSAFPathShown = getStringPref("externalSAFPathShown", null);
        this.externalSAFPathExtra = getStringPref("externalSAFPathExtra", null);
        this.isSmartSelectionV2Enabled = getBooleanPref("smartSelection_v2", true);
        this.mouseOrders = getIntPref("mouseOrders", 1);
        this.mousePlacement = getIntPref("mousePlacement", 1);
        this.autosaving = getBooleanPref("autosaving", true);
        if (GameEngine.isAndroidVersionStatic2) {
            loadFromFileSystem();
        }
        if (this.settingsGameVersion < 174) {
            this.uiRenderScale = 1.0f;
        }
    }

    public synchronized boolean save() {
        this.settingsGameVersion = 176;
        if (GameEngine.isPausedStatic2) {
            if (GameEngine.isAndroidVersionStatic2) {
                return saveToFileSystem();
            }
            return true;
        }
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putInt("settingVersion", 2);
        editorEdit.putInt("settingsGameVersion", this.settingsGameVersion);
        editorEdit.putInt("settingsGameVersionFirst", this.settingsGameVersionFirst);
        editorEdit.putBoolean("upgradedToNoPublicStorage", this.upgradedToNoPublicStorage);
        editorEdit.putBoolean("upgradedToNoPublicStorageWarningShown", this.upgradedToNoPublicStorageWarningShown);
        editorEdit.putBoolean("hasPlayedGameOrSeenHelp", this.hasPlayedOrSeenHelp);
        editorEdit.putString("slick2dResolution", this.slick2dResolution);
        editorEdit.putString("slick2dFullScreenResolution", this.slick2dFullScreenResolution);
        editorEdit.putBoolean("slick2dFullScreen", this.slick2dFullScreen);
        editorEdit.putBoolean("enableSounds", this.enableSounds);
        editorEdit.putBoolean("enableMouseCapture", this.enableMouseCapture);
        editorEdit.putBoolean("androidNoSoundPrioritiesDebug", this.androidNoSoundPrioritiesDebug);
        editorEdit.putBoolean("disableDigitGrouping", this.disableDigitGrouping);
        Log.d("RustedWarfare", "put mv:" + this.musicVolume);
        editorEdit.putFloat("musicVolume", this.musicVolume);
        editorEdit.putFloat("masterVolume", this.masterVolume);
        editorEdit.putFloat("gameVolume", this.gameVolume);
        editorEdit.putFloat("interfaceVolume", this.interfaceVolume);
        editorEdit.putFloat("scrollSpeed", this.scrollSpeed);
        editorEdit.putFloat("edgeScrollSpeed", this.edgeScrollSpeed);
        editorEdit.putBoolean("onscreenControls", this.onScreenControls);
        editorEdit.putBoolean("trackpad", this.trackpad);
        editorEdit.putBoolean("dpad", this.dpad);
        editorEdit.putBoolean("batterySaving", this.isBatterySavingEnabled);
        editorEdit.putBoolean("highRefreshRate", this.isHighRefreshRateEnabled);
        editorEdit.putBoolean("unlockedScreenRotation", this.isScreenRotationUnlocked);
        editorEdit.putBoolean("renderBackground", this.shouldRenderBackground);
        editorEdit.putBoolean("renderExtraLayers", this.shouldRenderExtraLayers);
        editorEdit.putBoolean("renderControls", this.shouldRenderControls);
        editorEdit.putBoolean("immersiveFullScreen", this.isImmersiveFullScreenEnabled);
        editorEdit.putBoolean("displayOverCutout", this.shouldDisplayOverCutout);
        editorEdit.putBoolean("renderDoubleScale", this.isRenderDoubleScaleEnabled);
        editorEdit.putBoolean("showUnitGroups", this.shouldShowUnitGroups);
        editorEdit.putBoolean("renderWithLineWidth", this.shouldRenderWithLineWidth);
        editorEdit.putBoolean("renderClouds", this.shouldRenderClouds);
        editorEdit.putBoolean("softFogFading", this.isSoftFogFadingEnabled);
        editorEdit.putBoolean("showUnitWaypoints", this.shouldShowUnitWaypoints);
        editorEdit.putBoolean("useMinimapAllyColors", this.shouldUseMinimapAllyColors);
        editorEdit.putBoolean("showWarLogOnScreen", this.shouldShowWarLogOnScreen);
        editorEdit.putBoolean("classicInterface", this.isClassicInterfaceEnabled);
        editorEdit.putBoolean("quickRally", this.isQuickRallyEnabled);
        editorEdit.putBoolean("doubleClickToAttackMove", this.isDoubleClickToAttackMoveEnabled);
        editorEdit.putBoolean("showMapPingsOnBattlefield", this.shouldShowMapPingsOnBattlefield);
        editorEdit.putBoolean("showMapPingsOnMinimap", this.shouldShowMapPingsOnMinimap);
        editorEdit.putBoolean("showPlayerChatInGame", this.shouldShowPlayerChatInGame);
        editorEdit.putBoolean("allowGameRecording", this.isGameRecordingAllowed);
        editorEdit.putBoolean("showHp", this.shouldShowHp);
        editorEdit.putBoolean("showHpChanges", this.shouldShowHpChanges);
        editorEdit.putBoolean("showUnitIcons", this.shouldShowUnitIcons);
        editorEdit.putBoolean("gestureZoom", this.isGestureZoomEnabled);
        editorEdit.putBoolean("useCircleSelect", this.shouldUseCircleSelect);
        editorEdit.putBoolean("showZoomButton", this.shouldShowZoomButton);
        editorEdit.putBoolean("showFps", this.shouldShowFps);
        editorEdit.putBoolean("newRender", this.isNewRenderEnabled);
        editorEdit.putBoolean("shaderEffects", this.isShaderEffectsEnabled);
        editorEdit.putBoolean("teamShaders", this.areTeamShadersEnabled);
        editorEdit.putBoolean("sendReports", this.shouldSendReports);
        editorEdit.putBoolean("shownAudioWarning", this.hasShownAudioWarning);
        editorEdit.putBoolean("mouseSupport", this.isMouseSupportEnabled);
        editorEdit.putBoolean("keyboardSupport", this.isKeyboardSupportEnabled);
        editorEdit.putBoolean("forceEnglish", this.isEnglishForced);
        editorEdit.putBoolean("saveMultiplayerReplays", this.shouldSaveMultiplayerReplays);
        editorEdit.putBoolean("replaysShowRecordedChat", this.shouldReplaysShowRecordedChat);
        editorEdit.putString("lastNetworkPlayerName", this.lastNetworkPlayerName);
        editorEdit.putString("lastNetworkIP", this.lastNetworkIP);
        editorEdit.putString("lastDebugOption", this.lastDebugOption);
        editorEdit.putInt("aiDifficulty", this.aiDifficulty);
        editorEdit.putInt("locationDpad", this.locationDpad);
        editorEdit.putInt("locationAction", this.locationAction);
        editorEdit.putInt("keyAction", this.keyAction);
        editorEdit.putInt("keyJump", this.keyJump);
        editorEdit.putInt("keyLeft", this.keyLeft);
        editorEdit.putInt("keyRight", this.keyRight);
        editorEdit.putInt("keyDown", this.keyDown);
        editorEdit.putBoolean("landscapeOrientation", this.landscapeOrientation);
        editorEdit.putInt("networkPort", this.networkPort);
        editorEdit.putBoolean("udpInMultiplayer", this.isUdpInMultiplayerEnabled);
        editorEdit.putInt("banTimeInSecondsAfterKick", this.banTimeInSecondsAfterKick);
        editorEdit.putInt("numIncompleteLoadAttempts", this.numIncompleteLoadAttempts);
        editorEdit.putInt("numLoadsSinceRunningGameOrNormalExit", this.numLoadsSinceRunningGameOrNormalExit);
        editorEdit.putInt("numberOfWins", this.numberOfWins);
        editorEdit.putBoolean("rateGameShown", this.rateGameShown);
        editorEdit.putString("uuid", this.uuid);
        editorEdit.putString("networkClientId", this.networkClientId);
        editorEdit.putString("networkServerId", this.networkServerId);
        editorEdit.putInt("lastSeenMessageId", this.lastSeenMessageId);
        editorEdit.putString("lastSeenMessageIds", this.lastSeenMessageIds);
        editorEdit.putInt("nextBackgroundMap", this.nextBackgroundMap);
        editorEdit.putBoolean("showChatAndPingShortcuts", this.shouldShowChatAndPingShortcuts);
        editorEdit.putString("modSettings", this.modSettings);
        editorEdit.putInt("modSettingsVersion", this.modSettingsVersion);
        editorEdit.putInt("storageType", this.storageType);
        editorEdit.putBoolean("hasSelectedAStorageType", this.hasSelectedAStorageType);
        editorEdit.putBoolean("hadStoragePermissionInPast", this.hadStoragePermissionInPast);
        editorEdit.putInt("teamUnitCapSinglePlayer", this.teamUnitCapSinglePlayer);
        editorEdit.putInt("teamUnitCapHostedGame", this.teamUnitCapHostedGame);
        editorEdit.putBoolean("loadDisabledModData", this.shouldLoadDisabledModData);
        editorEdit.putInt("lastModCount", this.lastModCount);
        editorEdit.putString("modSAFlinks", this.modSAFlinks);
        editorEdit.putBoolean("externalSAFWorking", this.externalSAFWorking);
        editorEdit.putString("externalSAFLink", this.externalSAFLink);
        editorEdit.putString("externalSAFPathShown", this.externalSAFPathShown);
        editorEdit.putString("externalSAFPathExtra", this.externalSAFPathExtra);
        editorEdit.putBoolean("smartSelection_v2", this.isSmartSelectionV2Enabled);
        editorEdit.putInt("mouseOrders", this.mouseOrders);
        editorEdit.putInt("mousePlacement", this.mousePlacement);
        editorEdit.putBoolean("autosaving", this.autosaving);
        editorEdit.commit();
        return true;
    }

    public boolean loadMainExternalFolder(boolean z) {
        if (!GameEngine.isDesktopVersion()) {
            return false;
        }
        GameEngine.logInfo("loadMainExternalFolder..");
        GameEngine gameEngine = GameEngine.getInstance();
        if (z && gameEngine.isCustomGameMode()) {
            GameEngine.logInfo("Not loading due to extra safe mode");
            return false;
        }
        String str = gameEngine.settingsEngine.externalSAFLink;
        String str2 = gameEngine.settingsEngine.externalSAFPathShown;
        String str3 = gameEngine.settingsEngine.externalSAFPathExtra;
        if (str == null) {
            GameEngine.logInfo("No external folder set");
            return false;
        }
        GameEngine.logInfo("External saf link: " + str);
        GameEngine.logInfo("External saf shown path: " + str2);
        GameEngine.logInfo("External saf extra: " + str3);
        try {
            Uri uri = Uri.parse(str);
            boolean z2 = false;
            String str4 = null;
            String strA = com.corrodinggames.rts.gameFramework.utility.a.a.a(uri, true);
            GameEngine.logInfo("safVirualPathBase: " + strA);
            if (strA == null) {
                GameEngine.logInfo("createSAFLink failed for uri: " + uri);
                z2 = true;
            } else {
                str4 = strA + str3;
                GameEngine.logInfo("safVirualPath: " + str4);
                if (!FileHelper.isDirectoryNonZip(str4)) {
                    GameEngine.logInfo("isDirectory failed for: " + str4);
                    z2 = true;
                }
            }
            if (z2) {
                GameEngine.logInfo("error for uri: " + uri);
                gameEngine.settingsEngine.externalSAFWorking = false;
                String str5 = "Failed to read: " + str2 + " - Folder might have moved or permission expired. Please setup again under in-game settings.";
                if (ModManager.minVersion == null) {
                    ModManager.minVersion = VariableScope.nullOrMissingString;
                }
                ModManager.minVersion += str5;
                ModManager.latestVersion = str5;
                return false;
            }
            GameEngine.logInfo("Using external path");
            gameEngine.settingsEngine.externalSAFWorking = true;
            FileHelper.overriddenExternalPath = str4;
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
