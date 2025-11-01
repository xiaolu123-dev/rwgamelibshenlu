package com.corrodinggames.rts.game;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Debug;
import android.util.DisplayMetrics;
import android.util.Log;
import com.corrodinggames.rts.appFramework.GameView;
import com.corrodinggames.rts.appFramework.InGameActivity;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.map.MapLoadException;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.Tree;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.f.UnitSpatialIndex;
import com.corrodinggames.rts.gameFramework.CommandController;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameMode;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.GameSaver;
import com.corrodinggames.rts.gameFramework.GameStateData;
import com.corrodinggames.rts.gameFramework.GameStateManager;
import com.corrodinggames.rts.gameFramework.GameStatistics;
import com.corrodinggames.rts.gameFramework.MusicManager;
import com.corrodinggames.rts.gameFramework.PerformanceProfiler;
import com.corrodinggames.rts.gameFramework.ProfilerSection;
import com.corrodinggames.rts.gameFramework.ReplayEngine;
import com.corrodinggames.rts.gameFramework.SettingsEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.aa;
import com.corrodinggames.rts.gameFramework.ac;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.BuildPreview;
import com.corrodinggames.rts.gameFramework.d.CloudRenderer;
import com.corrodinggames.rts.gameFramework.d.EffectEmitter;
import com.corrodinggames.rts.gameFramework.d.EffectManager;
import com.corrodinggames.rts.gameFramework.debug.DebugServer;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.f.GameUI;
import com.corrodinggames.rts.gameFramework.f.Minimap;
import com.corrodinggames.rts.gameFramework.g.StatGroup;
import com.corrodinggames.rts.gameFramework.g.StatType;
import com.corrodinggames.rts.gameFramework.i.ModManager;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.k.PathEngine;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.GraphicsInterface;
import com.corrodinggames.rts.gameFramework.m.NullGraphicsInterface;
import com.corrodinggames.rts.gameFramework.m.SoftwareGraphicsInterface;
import com.corrodinggames.rts.gameFramework.m.TeamColorTexture;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.AssetIndex;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.xml.parsers.ParserConfigurationException;

/* renamed from: com.corrodinggames.rts.game.i */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/i.class */
public class GameLogic extends GameEngine {

    /* renamed from: a */
    public static String gameVersionName;

    /* renamed from: b */
    public static boolean isCheatingEnabled;

    /* renamed from: c */
    public static boolean isSandboxEnabled;

    /* renamed from: d */
    int someCounter;

    /* renamed from: e */
    public float densityScaleMultiplier;

    /* renamed from: f */
    public static String safeModeReason = null;

    /* renamed from: g */
    JpegFrameWriterTask[] someKArray;

    /* renamed from: h */
    String someString;

    /* renamed from: i */
    public boolean someBoolean;

    /* renamed from: j */
    public int someInteger;

    /* renamed from: k */
    public ConcurrentLinkedQueue concurrentLinkedQueue;

    /* renamed from: l */
    Paint paintL;

    /* renamed from: m */
    Paint paintM;

    /* renamed from: n */
    Paint paintN;

    /* renamed from: o */
    Paint paintO;

    /* renamed from: p */
    Paint paintP;

    /* renamed from: q */
    int intQ;

    /* renamed from: r */
    int intR;

    /* renamed from: s */
    int intS;

    /* renamed from: t */
    float floatT;

    /* renamed from: u */
    public String stringU;

    /* renamed from: v */
    Rect rectV;

    /* renamed from: w */
    public ArrayList arrayListW;

    /* renamed from: x */
    Paint paintX;

    /* renamed from: y */
    Paint paintY;

    /* renamed from: z */
    Paint paintZ;

    /* renamed from: A */
    public Paint paintA;

    /* renamed from: B */
    public GameStateData gameStateData;

    /* renamed from: C */
    public GameStateManager gameStateManager;

    /* renamed from: D */
    public CloudRenderer cloudRenderer;

    /* renamed from: E */
    GameObject gameObjectE;

    /* renamed from: F */
    boolean booleanF;

    /* renamed from: G */
    float floatG;

    /* renamed from: H */
    public float floatH;

    /* renamed from: I */
    public float floatI;

    /* renamed from: J */
    public float floatJ;

    /* renamed from: K */
    FrameBufferHelper jK;

    /* renamed from: L */
    FrameBufferHelper jL;

    /* renamed from: M */
    boolean booleanM;

    /* renamed from: N */
    GraphicsEngine graphicsEngine;

    /* renamed from: O */
    Texture textureO;

    /* renamed from: P */
    Texture textureP;

    /* renamed from: Q */
    Texture textureQ;

    /* renamed from: R */
    float floatR;

    /* renamed from: S */
    Rect rectS;

    /* renamed from: T */
    RectF rectFT;

    /* renamed from: U */
    public Texture textureU;

    /* renamed from: V */
    public Texture textureV;

    /* renamed from: W */
    com.corrodinggames.rts.gameFramework.utility.s sW;

    /* renamed from: X */
    com.corrodinggames.rts.gameFramework.utility.s sX;

    /* renamed from: Y */
    Matrix matrixY;

    /* renamed from: Z */
    public ArrayList arrayListZ;

    /* renamed from: aa */
    public ArrayList arrayListAA;

    /* renamed from: ab */
    Timer timerAB;

    /* renamed from: ac */
    boolean booleanAC;

    /* renamed from: ad */
    Object objectAD;

    /* renamed from: ae */
    int intAE;

    /* renamed from: af */
    BaseUnit baseUnitAF;

    /* renamed from: ag */
    BaseUnit baseUnitAG;

    /* renamed from: ah */
    float floatAH;

    /* renamed from: ai */
    boolean booleanAI;

    public GameLogic(Context context) {
        super(context);
        this.densityScaleMultiplier = 1.0f;
        this.someKArray = new JpegFrameWriterTask[6];
        this.someBoolean = false;
        this.someInteger = 0;
        this.concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.intQ = 0;
        this.intR = 0;
        this.intS = 0;
        this.floatT = 16.0f;
        this.stringU = "0fps";
        this.rectV = new Rect();
        this.arrayListW = new ArrayList();
        this.paintA = new Paint();
        this.cloudRenderer = new CloudRenderer();
        this.floatG = 0.0f;
        this.floatH = 1.0f;
        this.floatR = 0.0f;
        this.rectS = new Rect();
        this.rectFT = new RectF();
        this.textureU = null;
        this.textureV = null;
        this.sW = new com.corrodinggames.rts.gameFramework.utility.s("allOnScreenObjects");
        this.sX = new com.corrodinggames.rts.gameFramework.utility.s("allOnScreenObjectsDirty");
        this.matrixY = new Matrix();
        this.arrayListZ = new ArrayList();
        this.arrayListAA = new ArrayList();
        this.objectAD = new Object();
        this.intAE = 0;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: a */
    public boolean createInstance() {
        if (this.gameUI.isDraggingSelection) {
            return true;
        }
        if (this.missionEngine2 != null && this.missionEngine2.b()) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: a */
    public boolean logErrorWithException(boolean z) {
        if (!z || this.replayEngine.j()) {
            if (this.gameUI.isDraggingSelection || this.isShowingDialog) {
                return true;
            }
            if (this.gameStarted && !this.reloadMap) {
                return true;
            }
            if (this.exitGameThread && this.missionEngine2 != null && this.missionEngine2.b()) {
                return true;
            }
        }
        if ((z && !this.networkEngine.gameHasBeenStarted) || this.networkEngine.I()) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: b */
    public int isDemo() {
        return this.intS;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: c */
    public boolean isCustomGameMode() {
        return this.isCustomGameMode;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: d */
    public boolean isSomethingEnabled() {
        return this.isGameModeExperimental;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: a */
    public synchronized void logError(Context context) throws ParserConfigurationException, IOException, NumberFormatException {
        Log.d("RustedWarfare", "--- ----------------- ----");
        Log.d("RustedWarfare", "--- GameEngine:init() ----");
        Log.d("RustedWarfare", "--- ----------------- ----");
        if (this.isGameModePaused) {
            Log.d("RustedWarfare", "GameEngine init has already been called");
            return;
        }
        GameEngine.logInfo("Version:" + getTeamColorPlayerWithAlpha5());
        if (logInfo() && getClass().equals(GameLogic.class)) {
            throw new RuntimeException("inSpace but class is:" + getClass());
        }
        System.gc();
        convertWorldToScreenY("Asset Index");
        this.assetIndex = new AssetIndex(context);
        long jA = PerformanceProfiler.a();
        this.performanceProfiler = new PerformanceProfiler(this);
        this.performanceProfiler.a(ProfilerSection.init_total);
        if (isPausedStatic2) {
            this.cameraX = 1.0f;
        } else {
            DisplayMetrics displayMetrics = context.e().getDisplayMetrics();
            this.cameraX = context.e().getDisplayMetrics().density;
            GameEngine.logInfo("densityScaleRaw: " + this.cameraX);
            setScreenSize(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        this.cameraX *= this.densityScaleMultiplier;
        GameEngine.logInfo("densityScaleRaw*densityScaleMultiplier: " + this.cameraX);
        if (GameEngine.centerCameraOnPosition(context)) {
            this.isGamePaused = true;
        }
        this.gameObjectE = new Unit();
        this.isServer = false;
        convertWorldToScreenY("InputController");
        this.aiController = new ac();
        this.aiController.a();
        convertWorldToScreenY("SettingsEngine");
        this.settingsEngine = SettingsEngine.getInstance(context);
        this.settingsEngine.loadMainExternalFolder(true);
        FileHelper.initialize();
        int i = 3;
        if (isDebugVersionStatic2) {
            i = 1;
        }
        if (this.settingsEngine.numIncompleteLoadAttempts > 1 || this.settingsEngine.numLoadsSinceRunningGameOrNormalExit > i) {
            this.isGameModeActive = true;
            if (this.settingsEngine.numIncompleteLoadAttempts > 2 || this.settingsEngine.numLoadsSinceRunningGameOrNormalExit > 4) {
                this.settingsEngine.isEnglishForced = true;
                this.isGameModeLocked = true;
            }
            if (this.settingsEngine.numIncompleteLoadAttempts > 3) {
                this.settingsEngine.isNewRenderEnabled = false;
            }
            if (this.settingsEngine.numIncompleteLoadAttempts > 4 || this.settingsEngine.numLoadsSinceRunningGameOrNormalExit > 5) {
                GameEngine.logInfo("Extra safe mode");
                this.isCustomGameMode = true;
            }
            if (this.settingsEngine.numIncompleteLoadAttempts > 5) {
                GameEngine.logInfo("Extra safe mode x2");
                this.isGameModeExperimental = true;
            }
            if (this.settingsEngine.numIncompleteLoadAttempts > 6) {
                GameEngine.logInfo("Extra safe mode x3");
                this.settingsEngine.isNewRenderEnabled = false;
                this.settingsEngine.isShaderEffectsEnabled = false;
                this.settingsEngine.areTeamShadersEnabled = false;
            }
            if (this.settingsEngine.isNewRenderEnabled && this.settingsEngine.numLoadsSinceRunningGameOrNormalExit > 15) {
                GameEngine.logInfo("Disabling opengl mode");
                this.settingsEngine.isNewRenderEnabled = false;
            }
            GameEngine.logInfo("starting game in safe mode, numIncompleteLoadAttempts:" + this.settingsEngine.numIncompleteLoadAttempts + " numLoadsSinceRunningGameOrNormalExit:" + this.settingsEngine.numLoadsSinceRunningGameOrNormalExit);
        }
        if (isGamePausedOrMinimizedStatic2) {
            this.isGameModeActive = true;
            this.gameModeName = "<forced by command line>";
        }
        if (isNetworkGameActiveStatic2) {
            this.isGameModeActive = true;
            this.isCustomGameMode = true;
            this.isGameModeExperimental = true;
            this.gameModeName = "<forced by command line>";
        }
        this.settingsEngine.numLoadsSinceRunningGameOrNormalExit++;
        this.settingsEngine.numIncompleteLoadAttempts++;
        if (!this.settingsEngine.save() && isDebugVersionStatic2) {
            GameEngine.logInfo("starting game in safe mode, failed to save settings");
            this.gameModeName = "failing to write preferences data";
            this.isGameModeActive = true;
        }
        DebugServer.a();
        this.cameraY = getGameSpeed();
        GameEngine.logInfo("densityScale(): " + this.cameraY);
        long jA2 = PerformanceProfiler.a();
        Locale.initialize();
        PerformanceProfiler.a("Locale.init took:", jA2);
        PlayerTeam.updateAllTeamData();
        this.paintL = new Paint();
        this.paintM = new Paint();
        this.paintM.a(255, 255, 255, 255);
        this.paintM.a(true);
        drawUnitOnMap(this.paintM, 16.0f);
        this.paintN = new Paint();
        this.paintN.a(255, 255, 255, 255);
        this.paintN.a(true);
        drawUnitOnMap(this.paintN, 16.0f);
        this.paintO = new Paint();
        this.paintO.a(100, 255, 0, 0);
        drawUnitOnMap(this.paintO, 16.0f);
        this.paintP = new Paint();
        this.paintP.a(100, 0, 255, 0);
        drawUnitOnMap(this.paintP, 16.0f);
        this.touchCount = new Paint();
        this.f92do = new Paint();
        this.f92do.a(Paint.Align.CENTER);
        this.f92do.a(true);
        this.f92do.a(Typeface.a(Typeface.c, 0));
        drawUnitOnMap(this.f92do, 16.0f);
        this.touchStartTime = new Paint();
        this.touchStartTime.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE);
        this.touchStartTime.a(true);
        this.touchStartTime.a(Paint.Align.CENTER);
        drawUnitOnMap(this.touchStartTime, 18.0f);
        this.paintX = new Paint();
        this.paintX.b(-1);
        this.paintX.c(100);
        this.paintY = new Paint();
        this.paintY.b(-7829368);
        this.paintY.c(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE);
        this.paintY.a(Paint.Style.STROKE);
        this.paintY.a(1.0f);
        long jA3 = PerformanceProfiler.a();
        convertWorldToScreenY("AudioEngine");
        SoundEngine.noop();
        this.soundEngine = new SoundEngine();
        this.soundEngine.loadSounds(context);
        PerformanceProfiler.a("AudioEngine took:", jA3);
        convertWorldToScreenY("MusicController");
        this.musicManager = new MusicManager();
        this.musicManager.init(context);
        if (graphicsEngine != null) {
            logInfo("init(): using Graphics instance");
            this.graphicsEngine2 = graphicsEngine;
        } else if (gameEngineClass != null) {
            logInfo("init(): using GraphicsSlick2d");
            try {
                this.graphicsEngine2 = (GraphicsEngine) gameEngineClass.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException(e2);
            }
        } else if (isPausedStatic2) {
            this.graphicsEngine2 = new NullGraphicsInterface();
        } else {
            this.graphicsEngine2 = new SoftwareGraphicsInterface();
        }
        convertWorldToScreenY("graphics.init");
        this.graphicsEngine2.a(context);
        this.graphicsEngine2.b();
        com.corrodinggames.rts.gameFramework.j.a();
        convertWorldToScreenY("Fonts");
        setupNewGame();
        convertWorldToScreenY("effects.init");
        this.effectManager = new EffectManager();
        this.effectManager.loadContent(context);
        convertWorldToScreenY("minimapHandler");
        this.minimap = new Minimap();
        this.minimap.init(context);
        if (screenSize != null) {
            GameEngine.logInfo("We have an initial screen size, can do early setup of image buffers");
            convertWorldToScreenY("Map Buffers");
            logWarning(screenSize.worldX, screenSize.worldY);
            updateCameraSystem();
            TileMap.initSoftFogFading();
            TileMap.updateLayerBuffers();
            this.minimap.createImageBuffers();
            if (GameEngine.isDemoVersion()) {
                convertWorldToScreenY("Setting up postprocessing");
                if (!isSomethingElseEnabled()) {
                    GameEngine.logInfo("Failed to setup postprocessing");
                }
            }
        }
        convertWorldToScreenY("PathEngine");
        this.pathfindingEngine = new PathEngine();
        convertWorldToScreenY("GroupController");
        this.effectEngine = new aa();
        convertWorldToScreenY("CollisionEngine");
        this.gameRenderer = new com.corrodinggames.rts.gameFramework.a();
        convertWorldToScreenY("InterfaceEngine");
        this.gameUI = new GameUI();
        this.gameUI.initializeUIResources(context);
        this.gameStateManager = GameStateManager.c(context);
        convertWorldToScreenY("NetworkEngine");
        this.networkEngine = new NetworkEngine();
        this.networkEngine.updateAIDifficulty();
        convertWorldToScreenY("StatsHandler");
        this.gameStatistics = new GameStatistics();
        convertWorldToScreenY("ModEngine");
        this.modManager = new ModManager();
        this.modManager.loadAndApply();
        if (this.isGameModeActive) {
            this.modManager.disableAllMods();
        }
        convertWorldToScreenY("CommandController");
        this.commandController = new CommandController();
        convertWorldToScreenY("GameSaver");
        this.gameSaver = new GameSaver();
        convertWorldToScreenY("ReplayEngine");
        this.replayEngine = new ReplayEngine();
        this.replayEngine.a(context);
        convertWorldToScreenY("UnitGeoIndex");
        this.unitSpatialIndex = new UnitSpatialIndex();
        convertWorldToScreenY("Precalculating map fog");
        TileMap.buildFogSmoothAtlas();
        convertWorldToScreenY("ScorchMark.load");
        ScorchMark.b();
        convertWorldToScreenY("Projectile.load");
        Projectile.c();
        convertWorldToScreenY("Emitter.load");
        EffectEmitter.b();
        convertWorldToScreenY("Unit.loadAllUnits");
        long jA4 = PerformanceProfiler.a();
        BaseUnit.loadAllUnits();
        PerformanceProfiler.a("loadAllUnits took:", jA4);
        convertWorldToScreenY("Loading custom unit data");
        long jA5 = PerformanceProfiler.a();
        CustomUnitConfigParser.h();
        convertWorldToScreenY("getAllUnitsChecksum");
        PerformanceProfiler.a("CustomUnits took:", jA5);
        long jA6 = PerformanceProfiler.a();
        this.someCounter = BaseUnit.bM();
        PerformanceProfiler.a("allUnitsChecksum took:", jA6);
        this.paintZ = new Paint();
        this.paintZ.a(50, 255, 255, 255);
        logMessageWithTime();
        System.gc();
        this.isGameModePaused = true;
        GameEngine.logInfo("Init completed");
        PerformanceProfiler.a("Loading took:", jA);
        this.performanceProfiler.b(ProfilerSection.init_total);
        this.performanceProfiler.a(true, true);
        long jA7 = PerformanceProfiler.a();
        convertWorldToScreenY("Loading map data");
        if (!GameEngine.isAndroidVersionStatic) {
            getTeamColorPlayerWithAlpha11();
        }
        PerformanceProfiler.a("loadAMenuMap took:", jA7);
        convertWorldToScreenY("Last setup");
        clearSaveDirectory();
        this.networkEngine.m();
        convertWorldToScreenY("init complete");
        if (isGamePausedStatic) {
            UnitTypeEnum.loadUnitTypeImages();
            System.exit(0);
        }
        if (isGameMinimizedStatic) {
            UnitTypeEnum.loadAllUnitTypes();
            System.exit(0);
        }
        this.isGameMinimized = true;
    }

    /* renamed from: a */
    public void setScreenSize(int i, int i2) {
        float fDistance = Utility.distance(0.0f, 0.0f, i, i2) / 1131.0f;
        GameEngine.logInfo("defaultViewpointZoomDensity: " + fDistance);
        if (fDistance < 0.5f) {
            fDistance = 0.5f;
        }
        if (fDistance > 3.0f) {
            fDistance = 3.0f;
        }
        GameEngine.logInfo("defaultViewpointZoomDensity after limit: " + fDistance);
        this.cameraIsDragging = 1.0f;
        if (Utility.abs(fDistance - 1.0f) > 0.1d) {
            this.cameraIsDragging = fDistance;
            if (this.cameraIsDragging > 2.0f) {
                this.cameraIsDragging = 2.0f;
            }
            if (this.cameraIsDragging < 0.5f) {
                this.cameraIsDragging = 0.5f;
            }
            this.cameraDragStartY = this.cameraEdgeScrollZone * this.cameraIsDragging;
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: e */
    public void convertScreenToWorldX() {
        getTeamColorNeutral();
        doSomething();
    }

    /* renamed from: f */
    public void doSomething() {
        setSomeStatus(false);
        this.loadNewGame = false;
        this.reloadMap = false;
        this.exitGameThread = false;
        this.isShowingDialog = false;
        this.gameUI.isDraggingSelection = false;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: a */
    public synchronized void logErrorWithThrowable(boolean z, GameMode gameMode) throws ParserConfigurationException, IOException, NumberFormatException {
        getTeamColorNeutral();
        logErrorMessage(z, false, gameMode);
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: a */
    public void logErrorMessage(boolean z, boolean z2, GameMode gameMode) throws ParserConfigurationException, IOException, NumberFormatException {
        InGameActivity surfaceHolder;
        this.lastTimeMillis = this.settingsEngine.teamUnitCapSinglePlayer;
        if (this.lastTimeMillis < 1) {
            this.lastTimeMillis = 1;
        }
        this.currentTimeMillis = this.lastTimeMillis;
        setSomeStatus(z2);
        PlayerTeam.staticUpdateAllTeamColors();
        this.isServer = false;
        System.gc();
        this.fullReload = true;
        this.loadNewGame = false;
        this.isShowingDialog = false;
        this.exitGameThread = false;
        this.lastTick = 0;
        this.isGameEngineReady = false;
        this.networkEngine.a(1L);
        this.currentTick = 0;
        this.unitLimit = 0;
        Utility.resetSharedRandomSeed();
        this.networkEngine.t();
        if (!z2) {
            this.isTouchDown = false;
            this.isTouchMoving = false;
            this.touchStartX = 0.0f;
            this.isPinching = false;
            this.touchStartY = false;
        }
        this.someInteger = 0;
        if (!z2) {
            this.cameraEdgeScrollZone = 1.0f;
        }
        this.pinchStartZoom = 0.0f;
        if (!this.replayEngine.j()) {
            if (!this.networkEngine.B) {
                CustomUnitConfigParser.b(true);
            } else {
                CustomUnitConfigParser.d();
            }
        }
        if (!this.networkEngine.B) {
            if (!this.replayEngine.j() && z) {
                this.playerTeam = new e(0);
                this.playerTeam.teamName = "Player";
                for (int i = 1; i < 8; i++) {
                    new AIController(i);
                }
                this.networkEngine.aq();
            }
        } else {
            this.playerTeam = this.networkEngine.localPlayerTeam;
            if (this.playerTeam == null) {
                throw new RuntimeException("cannot find player's team");
            }
            if (this.playerTeam != PlayerTeam.k(this.playerTeam.teamId)) {
                GameEngine.getGameContext("Stale playerTeam");
            }
        }
        this.missionEngine = null;
        this.tileMap = new TileMap();
        try {
            if (this.touchPoints != null) {
                InputStream activeInputStream = this.touchPoints.getActiveInputStream();
                try {
                    activeInputStream.reset();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                this.tileMap.isWorldPointVisibleForTeam(activeInputStream, z2);
            } else {
                this.tileMap.clampWorldX(getMapName(), z2);
            }
            if (!this.tileMap.isCursorActive) {
                logInfo("map did not load, returning");
                this.fullReload = false;
                return;
            }
            this.tileMap.fogRenderActive = false;
            PlayerTeam.getTeamStatistics();
            for (int i2 = 0; i2 < PlayerTeam.TEAM_NEUTRAL; i2++) {
                PlayerTeam playerTeamK = PlayerTeam.k(i2);
                if (playerTeamK != null) {
                    playerTeamK.updateTeamConnectionStatus();
                }
            }
            if (!z2) {
                CustomUnitConfig.F();
            }
            if (!this.networkEngine.B && !this.replayEngine.j()) {
                this.networkEngine.roomSettings.h = 1.0f;
                this.networkEngine.roomSettings.q = Utility.getRandomIntInRange(1, 1000000000);
            }
            this.unitLimit = this.networkEngine.roomSettings.q;
            logInfo("global Seed: " + this.unitLimit);
            if (this.networkEngine.B || this.replayEngine.j()) {
                if (!this.networkEngine.F) {
                    this.currentTimeMillis = this.networkEngine.aw;
                    this.lastTimeMillis = this.networkEngine.ax;
                }
                GameEngine.logInfo("Unit cap is now: " + this.lastTimeMillis);
                if (this.networkEngine.roomSettings.d == 0) {
                    this.tileMap.fogEnabled = false;
                    this.tileMap.fogPeriodicMaintenanceEnabled = false;
                } else if (this.networkEngine.roomSettings.d == 1) {
                    this.tileMap.fogEnabled = true;
                    this.tileMap.fogPeriodicMaintenanceEnabled = false;
                } else if (this.networkEngine.roomSettings.d == 2) {
                    this.tileMap.fogEnabled = true;
                    this.tileMap.fogPeriodicMaintenanceEnabled = true;
                }
                this.tileMap.fogRenderActive = this.networkEngine.roomSettings.e;
                byte b = 10;
                if (this.networkEngine.roomSettings.e) {
                    b = 10;
                }
                for (int i3 = 0; i3 < PlayerTeam.TEAM_NEUTRAL; i3++) {
                    PlayerTeam playerTeamK2 = PlayerTeam.k(i3);
                    if (playerTeamK2 != null) {
                        if (playerTeamK2.fogOfWarData == null) {
                            GameEngine.logInfo("Fog null for team: " + playerTeamK2.teamId);
                        } else {
                            for (int i4 = 0; i4 < this.tileMap.tileCountX; i4++) {
                                for (int i5 = 0; i5 < this.tileMap.tileCountY; i5++) {
                                    playerTeamK2.fogOfWarData[i4][i5] = b;
                                }
                            }
                        }
                    }
                }
                int iK = this.networkEngine.k();
                for (int i6 = 0; i6 < PlayerTeam.TEAM_NEUTRAL; i6++) {
                    PlayerTeam playerTeamK3 = PlayerTeam.k(i6);
                    if (playerTeamK3 != null) {
                        playerTeamK3.credits = iK;
                        if (playerTeamK3.isTeamSpectator) {
                            if (!playerTeamK3.isTeamLocked) {
                                if (playerTeamK3.teamAIDifficultyOverride != null) {
                                    playerTeamK3.teamPingTime = playerTeamK3.teamAIDifficultyOverride.intValue();
                                } else {
                                    playerTeamK3.teamPingTime = this.networkEngine.roomSettings.f;
                                }
                            } else {
                                playerTeamK3.c("aiDifficulty is locked");
                            }
                        }
                        playerTeamK3.isTeamConnectionActive = this.networkEngine.roomSettings.l;
                        boolean z3 = false;
                        boolean z4 = false;
                        int iIntValue = this.networkEngine.roomSettings.g;
                        if (playerTeamK3.teamAIBehaviourOverride != null) {
                            iIntValue = playerTeamK3.teamAIBehaviourOverride.intValue();
                        }
                        if (iIntValue != 1) {
                            boolean z5 = true;
                            boolean z6 = true;
                            Float fValueOf = null;
                            Float fValueOf2 = null;
                            Float fValueOf3 = null;
                            Float fValueOf4 = null;
                            if (iIntValue == 5 || iIntValue == 4 || iIntValue > 10) {
                                z6 = false;
                            }
                            if (iIntValue == 5 || iIntValue == 4 || iIntValue == 3 || iIntValue > 10) {
                                z5 = false;
                            }
                            if (iIntValue == 9) {
                                z6 = false;
                                z5 = false;
                            }
                            Iterator it = BaseUnit.getGlobalUnitList().iterator();
                            while (it.hasNext()) {
                                BaseUnit baseUnit = (BaseUnit) it.next();
                                if ((baseUnit instanceof BaseUnit) && !baseUnit.isDestroyed && baseUnit.team == playerTeamK3) {
                                    if (baseUnit.isSelectable && !z3) {
                                        z3 = true;
                                        fValueOf = Float.valueOf(baseUnit.posX);
                                        fValueOf2 = Float.valueOf(baseUnit.posY);
                                        if (!z5) {
                                            baseUnit.getUnitAICondition();
                                        }
                                    }
                                    if (baseUnit.isTargetable && !z4) {
                                        z4 = true;
                                        fValueOf3 = Float.valueOf(baseUnit.posX);
                                        fValueOf4 = Float.valueOf(baseUnit.posY);
                                        if (!z6) {
                                            baseUnit.getUnitAICondition();
                                        }
                                    }
                                }
                            }
                            if (fValueOf == null) {
                                fValueOf = fValueOf3;
                                fValueOf2 = fValueOf4;
                            }
                            if (fValueOf == null) {
                                GameEngine.logInfo("placementLocation==null for team:" + playerTeamK3.teamId);
                            } else {
                                float fFloatValue = fValueOf.floatValue();
                                float fFloatValue2 = fValueOf2.floatValue();
                                if (iIntValue == 2) {
                                    for (int i7 = 0; i7 <= 2; i7++) {
                                        if (i7 != 1) {
                                            BaseUnit baseUnitCreateUnitInstance = UnitTypeEnum.builder.createUnitInstance();
                                            baseUnitCreateUnitInstance.setUnitTeam(playerTeamK3);
                                            baseUnitCreateUnitInstance.posX = (fFloatValue - 50.0f) + (i7 * 50);
                                            baseUnitCreateUnitInstance.posY = fFloatValue2;
                                            PlayerTeam.c(baseUnitCreateUnitInstance);
                                        }
                                    }
                                    for (int i8 = 0; i8 <= 2; i8++) {
                                        BaseUnit baseUnitCreateUnitInstance2 = UnitTypeEnum.heavyTank.createUnitInstance();
                                        baseUnitCreateUnitInstance2.setUnitTeam(playerTeamK3);
                                        baseUnitCreateUnitInstance2.posX = (fFloatValue - 50.0f) + (i8 * 50);
                                        baseUnitCreateUnitInstance2.posY = fFloatValue2 + 50.0f;
                                        PlayerTeam.c(baseUnitCreateUnitInstance2);
                                    }
                                } else if (iIntValue == 3 || iIntValue == 4) {
                                    for (int i9 = 0; i9 <= 2; i9++) {
                                        UnitType unitTypeByName = UnitTypeEnum.getUnitTypeByName("combatEngineer");
                                        if (unitTypeByName == null) {
                                            NetworkEngine.g("Could not find: combatEngineer on network.setup.startingUnits==3");
                                        } else {
                                            BaseUnit baseUnitCreateUnitInstance3 = unitTypeByName.createUnitInstance();
                                            baseUnitCreateUnitInstance3.setUnitTeam(playerTeamK3);
                                            baseUnitCreateUnitInstance3.posX = (fFloatValue - 50.0f) + (i9 * 50);
                                            baseUnitCreateUnitInstance3.posY = fFloatValue2 + 50.0f;
                                            PlayerTeam.c(baseUnitCreateUnitInstance3);
                                        }
                                    }
                                } else if (iIntValue == 5) {
                                    UnitType unitTypeByName2 = UnitTypeEnum.getUnitTypeByName("experimentalSpider");
                                    if (unitTypeByName2 == null) {
                                        NetworkEngine.g("Could not find: experimentalSpider on network.setup.startingUnits==5");
                                    } else {
                                        BaseUnit baseUnitCreateUnitInstance4 = unitTypeByName2.createUnitInstance();
                                        baseUnitCreateUnitInstance4.setUnitTeam(playerTeamK3);
                                        baseUnitCreateUnitInstance4.posX = fFloatValue;
                                        baseUnitCreateUnitInstance4.posY = fFloatValue2;
                                        baseUnitCreateUnitInstance4.rotationSpeed = 90.0f;
                                        baseUnitCreateUnitInstance4.posZ = 2.0f;
                                        baseUnitCreateUnitInstance4.getUnitAICombatState();
                                        PlayerTeam.c(baseUnitCreateUnitInstance4);
                                    }
                                } else if (iIntValue != 9 && iIntValue > 10) {
                                    CustomUnitConfig customUnitConfigC = CustomUnitConfig.c(iIntValue);
                                    if (customUnitConfigC == null) {
                                        NetworkEngine.g("Could not find starting unit on startingUnits==" + iIntValue);
                                    } else {
                                        BaseUnit baseUnitCreateUnitInstance5 = customUnitConfigC.createUnitInstance();
                                        baseUnitCreateUnitInstance5.setUnitTeam(playerTeamK3);
                                        baseUnitCreateUnitInstance5.posX = fFloatValue;
                                        baseUnitCreateUnitInstance5.posY = fFloatValue2;
                                        if (!baseUnitCreateUnitInstance5.isBuildingLocked()) {
                                            baseUnitCreateUnitInstance5.rotationSpeed = 90.0f;
                                        }
                                        if (customUnitConfigC.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogicAndTags) {
                                            baseUnitCreateUnitInstance5.getUnitAICombatState();
                                            if (baseUnitCreateUnitInstance5 instanceof CustomUnit) {
                                                ((CustomUnit) baseUnitCreateUnitInstance5).dB();
                                            }
                                        }
                                        PlayerTeam.c(baseUnitCreateUnitInstance5);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (!z2 && (this.missionEngine == null || !this.missionEngine.q)) {
                getKeyCode(0.0f, 0.0f);
                int i10 = 0;
                int i11 = 0;
                boolean z7 = false;
                Iterator it2 = BaseUnit.bE.iterator();
                while (it2.hasNext()) {
                    BaseUnit baseUnit2 = (BaseUnit) it2.next();
                    if (baseUnit2 instanceof Tree) {
                        i11++;
                    } else {
                        i10++;
                    }
                    if (baseUnit2.team == this.playerTeam && baseUnit2.isTargetable) {
                        setPaintTeamColor(baseUnit2.posX, baseUnit2.posY);
                        z7 = true;
                    }
                }
                if (!z7) {
                    Iterator it3 = BaseUnit.bE.iterator();
                    while (it3.hasNext()) {
                        BaseUnit baseUnit3 = (BaseUnit) it3.next();
                        if (baseUnit3.team == this.playerTeam && !baseUnit3.isRevealer() && !baseUnit3.isStealth()) {
                            setPaintTeamColor(baseUnit3.posX, baseUnit3.posY);
                        }
                    }
                }
                logInfo("there are " + i10 + " units on this map and " + i11 + " trees");
            }
            this.gameStateData = GameStateManager.c(this.saveGameName).b(getMapName());
            this.pathfindingEngine.a(this.tileMap, z2);
            this.minimap.reset(this.tileMap, z2);
            this.commandController.clearAllCommands();
            this.effectEngine.a();
            if (!z2) {
                BuildPreview.clearAll();
            }
            this.gameSaver.a(z2);
            this.gameUI.toggleGameAndUIState(z2);
            if (!z2) {
                this.gameUI.clearSelection();
                aG();
                if (this.isGameStarted) {
                    this.gameUI.clearSelection();
                }
            } else {
                this.gameUI.clearSelection();
            }
            this.unitSpatialIndex.a(this.tileMap);
            if (!z2) {
                this.musicManager.onNewGame();
            }
            this.gameStatistics.a();
            Iterator it4 = BaseUnit.bE.iterator();
            while (it4.hasNext()) {
                BaseUnit baseUnit4 = (BaseUnit) it4.next();
                if (baseUnit4 instanceof UnitEntity) {
                    ((UnitEntity) baseUnit4).c(false);
                }
            }
            this.gameStateData.e = true;
            this.gameStateManager.a(this.saveGameName);
            this.loadNewGame = true;
            this.reloadMap = false;
            this.fullReload = false;
            if (gameMode != GameMode.menu && !this.settingsEngine.hasPlayedOrSeenHelp) {
                this.settingsEngine.hasPlayedOrSeenHelp = true;
                this.settingsEngine.save();
            }
            for (int i12 = 0; i12 < 5; i12++) {
                System.gc();
            }
            if (!GameEngine.isPausedStatic2) {
                Log.a("RustedWarfare", "getNativeHeapSize" + String.valueOf(Debug.getNativeHeapSize()));
                Log.a("RustedWarfare", "getNativeHeapAllocatedSize" + String.valueOf(Debug.getNativeHeapAllocatedSize()));
                Log.a("RustedWarfare", "getNativeHeapFreeSize" + String.valueOf(Debug.getNativeHeapFreeSize()));
                Log.a("RustedWarfare", "Runtime.getRuntime().maxMemory()" + String.valueOf(Runtime.getRuntime().maxMemory()));
            }
            if (this.gameThread != null) {
                this.gameThread.a();
            }
            this.floatG = 0.0f;
            if (this.networkEngine.F && this.networkEngine.B) {
                GameEngine.logInfo("Disabling network for singleplayer");
                this.networkEngine.B = false;
            }
            if (!isDebugVersion()) {
                if (gameMode == GameMode.normalSave) {
                    GameEngine.logInfo("Not starting replay recording as we are loading a save");
                } else {
                    this.replayEngine.a(z2);
                }
            }
            if (PathEngine.m) {
            }
        } catch (MapLoadException e2) {
            e2.printStackTrace();
            runOnMainThread("Error loading map: " + e2.getMessage(), 1);
            if (isNetworkServerStatic2) {
                GameEngine.logInfo("Crashing on allowed map error because automated testing is active");
                throw new RuntimeException(e2);
            }
            if (!this.networkEngine.B && this.activity != null && (surfaceHolder = this.activity.getSurfaceHolder()) != null) {
                surfaceHolder.m();
            }
            e("Map Load Warning", handleException(e2));
            this.fullReload = false;
        }
    }

    private void aG() {
        this.gameUI.clearSelection();
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit.team == this.playerTeam && (baseUnit instanceof UnitEntity) && baseUnit.canMove() && baseUnit.isBuilding() && baseUnit.isAlive() && !baseUnit.isStealth() && !baseUnit.isRevealer()) {
                GameEngine.logInfo("selectAnyOnScreenBuilder: found builder");
                this.gameUI.selectUnit(baseUnit);
                return;
            }
        }
        GameEngine.logInfo("selectAnyOnScreenBuilder: no builder found");
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: g */
    public void convertWorldToScreenX() {
        com.corrodinggames.rts.gameFramework.utility.o oVarDK = GameObject.dK();
        Iterator it = oVarDK.iterator();
        while (it.hasNext()) {
            ((GameObject) it.next()).renderUnit();
        }
        BaseUnit.getGlobalUnitList();
        GameObject.dK();
        int size = oVarDK.size();
        if (size != 0) {
            GameEngine.setTeamChat("SHOULD_NOT_HAPPEN: we still had " + size + " objects in gameObjectListForLogic after removeAll");
            Iterator it2 = oVarDK.iterator();
            while (it2.hasNext()) {
                GameObject gameObject = (GameObject) it2.next();
                String unitShortName = "Object: " + gameObject.objectId;
                if (gameObject instanceof BaseUnit) {
                    unitShortName = ((BaseUnit) gameObject).getUnitShortName();
                }
                GameEngine.setTeamChat("Remaining object: " + unitShortName);
            }
            if (GameEngine.getInstance().isGamePausedOrMinimized()) {
                throw new RuntimeException("We still had " + size + " objects in gameObjectListForLogic after removeAll");
            }
        }
        BaseUnit.getGlobalUnitList().clear();
        GameObject.dK().clear();
        CustomUnit.dD();
        this.sW.clear();
    }

    /* renamed from: b */
    public void setSomeStatus(boolean z) {
        synchronized (this.gameLoopLock) {
            if (this.activity != null) {
                this.activity.onSizeChanged();
            }
            this.isLoading = false;
            if (!z) {
                this.replayEngine.g();
            }
            this.pathfindingEngine.c();
            convertWorldToScreenX();
            if (!isPCVersion()) {
                this.musicManager.pause();
            }
            this.effectManager.setBitmapQuality(z);
            if (this.tileMap != null) {
                this.tileMap.clearAllMapData();
                this.tileMap = null;
            }
            if (this.missionEngine != null) {
                this.missionEngine = null;
            }
            if (this.unitSpatialIndex != null) {
                this.unitSpatialIndex.b();
            }
            this.baseUnitAF = null;
            this.baseUnitAG = null;
            this.someInteger = 0;
            PlayerTeam.staticUpdateTeamColors();
            setupTeamStats(StatType.none, StatGroup.player);
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: a */
    public void areTimesEqual(float f, int i) {
        synchronized (this.gameLoopLock) {
            processEvent(f, i);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0948 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void processEvent(float r7, int r8) throws java.lang.InterruptedException, javax.xml.parsers.ParserConfigurationException, java.io.IOException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2965
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.GameLogic.processEvent(float, int):void");
    }

    /* renamed from: com.corrodinggames.rts.game.i$a */
    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/i$a.class */
    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            GameLogic.this.networkEngine.b("gotoNextLevel");
        }
    }

    /* renamed from: h */
    public void doSomething2() {
        InGameActivity surfaceHolder = this.activity.getSurfaceHolder();
        if (surfaceHolder != null) {
            if (!surfaceHolder.c()) {
                surfaceHolder.finish();
                return;
            } else {
                GameEngine.getScaledValue("stopAndClose: inGameActivity is isFinishing");
                return;
            }
        }
        GameEngine.getScaledValue("stopAndClose: Error getInGameActivity==null");
    }

    /* renamed from: a */
    public void update(float deltaSpeed) throws IOException {
        if (isSandboxMode() && deltaSpeed < 0.1f) {
            NetworkEngine.g("updateAllGame1: deltaSpeed:" + deltaSpeed + " frame:" + this.currentTick + " network.currentStepRate:" + this.networkEngine.getDifficultyString());
        }
        if (this.gameSpeed != 1.0f && !this.networkEngine.B && !this.replayEngine.i()) {
            deltaSpeed *= this.gameSpeed;
        }
        float f = deltaSpeed * this.floatH;
        this.floatI = f + 2.0f;
        this.floatJ = f;
        this.networkEngine.update(f);
        this.lastTick = (int) (this.lastTick + (f * 16.666666f));
        this.commandController.executeAllCommands();
        this.replayEngine.update(f);
        this.currentTick++;
        PlayerTeam.g(f);
        if (this.tileMap != null) {
            this.tileMap.updateFogLogicFrame(f);
        }
        if (isSandboxMode() && f < 0.1f) {
            NetworkEngine.g("updateAllGame2: deltaSpeed:" + f + " frame:" + this.currentTick);
        }
        BaseUnit.getGlobalUnitList();
        com.corrodinggames.rts.gameFramework.utility.o oVarDK = GameObject.dK();
        Object[] objArrB = oVarDK.b();
        int size = oVarDK.size();
        boolean zAy = isSandboxMode();
        for (int i = 0; i < size; i++) {
            GameObject gameObject = (GameObject) objArrB[i];
            if (zAy && f != this.floatJ) {
                NetworkEngine.h("JIT bug detected, attempting to correct. before object:" + gameObject.objectId + " frame:" + this.currentTick + " deltaSpeed:" + f);
                f = this.floatJ;
            }
            gameObject.updateAirUnitPhysics(f);
        }
        if (isSandboxMode() && f < 0.1f) {
            NetworkEngine.g("updateAllGame3: deltaSpeed:" + f + " frame:" + this.currentTick);
        }
        int size2 = oVarDK.a.size();
        for (int i2 = 0; i2 < size2; i2++) {
            com.corrodinggames.rts.gameFramework.utility.r rVar = (com.corrodinggames.rts.gameFramework.utility.r) oVarDK.a.get(i2);
            if (rVar.a == com.corrodinggames.rts.gameFramework.utility.q.add) {
                GameObject gameObject2 = (GameObject) rVar.b;
                if (!gameObject2.ej) {
                    gameObject2.updateAirUnitPhysics(f);
                }
            }
        }
        this.performanceProfiler.a(ProfilerSection.update_geo_indexes);
        this.unitSpatialIndex.a();
        this.performanceProfiler.b(ProfilerSection.update_geo_indexes);
        UnitEntity.g(f);
        CustomUnit.s(f);
        CustomUnit.a(f, 0);
        this.someInteger++;
        if (this.someInteger >= 1000) {
            this.someInteger = 0;
            int i3 = 0;
            Iterator it = BaseUnit.getGlobalUnitList().iterator();
            while (it.hasNext()) {
                BaseUnit baseUnit = (BaseUnit) it.next();
                if (baseUnit.isDestroyed && !(baseUnit instanceof Tree)) {
                    i3++;
                }
            }
            if (i3 > 70) {
                Iterator it2 = BaseUnit.getGlobalUnitList().iterator();
                while (it2.hasNext()) {
                    BaseUnit baseUnit2 = (BaseUnit) it2.next();
                    if ((baseUnit2 instanceof BaseUnit) && baseUnit2.isDestroyed && !(baseUnit2 instanceof Tree) && baseUnit2.unitCreationTime < this.lastTick - 30000 && i3 > 70) {
                        baseUnit2.renderUnit();
                        i3--;
                    }
                }
            }
        }
        this.performanceProfiler.a(ProfilerSection.update_all_team_and_ai);
        PlayerTeam.update2(f);
        this.performanceProfiler.b(ProfilerSection.update_all_team_and_ai);
        BuildPreview.updateAll(f);
        this.effectManager.update(f);
        this.cloudRenderer.update(f);
        y.a(f);
        if (this.missionEngine != null) {
            this.missionEngine.c(f);
        }
        this.performanceProfiler.a(ProfilerSection.update_groupcontroller);
        this.effectEngine.a(f);
        this.performanceProfiler.b(ProfilerSection.update_groupcontroller);
        this.performanceProfiler.a(ProfilerSection.update_minimap);
        this.minimap.update(f);
        this.performanceProfiler.b(ProfilerSection.update_minimap);
        this.pathfindingEngine.b(f);
        if (this.teamStats != null) {
            this.teamStats.update();
        }
        this.gameStatistics.b();
    }

    /* renamed from: a */
    public void draw(GraphicsInterface graphicsInterface, float f) {
        synchronized (this.gameLoopLock2) {
            drawWithLayer(graphicsInterface, f);
        }
    }

    /* renamed from: i */
    public boolean isSomethingElseEnabled() {
        if (this.jK == null) {
            this.jK = new FrameBufferHelper("assets/shaders/post_base.frag");
        }
        if (this.jL == null) {
            this.jL = new FrameBufferHelper("assets/shaders/post_displacement.frag");
        }
        this.jK.a(this.graphicsEngine2);
        this.jL.a(this.graphicsEngine2);
        if (this.jK.g || this.jL.g) {
            if (!this.booleanM) {
                this.booleanM = true;
                GameEngine.logInfo("setupPostprocessing: failed");
                return false;
            }
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public void removeGameObject(FrameBufferHelper frameBufferHelper) {
        if (this.graphicsEngine != null) {
            throw new RuntimeException("Layer already enabled");
        }
        this.graphicsEngine = this.graphicsEngine2;
        this.graphicsEngine2 = frameBufferHelper.b;
        this.graphicsEngine2.i();
        this.graphicsEngine2.a(new Rect(0, 0, this.graphicsEngine2.m(), this.graphicsEngine2.n()));
        this.graphicsEngine2.b(frameBufferHelper.f, frameBufferHelper.e);
    }

    /* renamed from: b */
    public void addGameObject(FrameBufferHelper frameBufferHelper) {
        if (this.graphicsEngine == null) {
            throw new RuntimeException("Layer not enabled");
        }
        this.graphicsEngine2.j();
        this.graphicsEngine2.p();
        this.graphicsEngine2 = this.graphicsEngine;
        this.graphicsEngine = null;
        this.graphicsEngine2.b(frameBufferHelper.f, frameBufferHelper.e);
    }

    /* renamed from: b */
    public void drawWithLayer(GraphicsInterface graphicsInterface, float f) {
        if (graphicsInterface == null) {
            setKeyState("drawAll", "canvas is null, not may not be available yet");
            return;
        }
        if (isNetworkServerStatic) {
            return;
        }
        this.graphicsEngine2.a(graphicsInterface);
        this.graphicsEngine2.a(this.activity.getAudioRenderer());
        this.graphicsEngine2.g();
        this.tickDelta++;
        TeamColorTexture.G = 0.0f;
        if (this.isPinching) {
            this.graphicsEngine2.b(Color.a(0, 0, 0));
            this.graphicsEngine2.a("Loading..", this.cameraVelocityX, this.cameraVelocityY, this.touchStartTime);
            return;
        }
        float f2 = this.gameTimer;
        if (f2 != 1.0f) {
            this.graphicsEngine2.i();
            this.graphicsEngine2.a(f2, f2);
        }
        boolean zIsDemoVersion = GameEngine.isDemoVersion();
        if (zIsDemoVersion && m331h(113) && m331h(44)) {
            zIsDemoVersion = false;
        }
        if (zIsDemoVersion && !isSomethingElseEnabled()) {
            zIsDemoVersion = false;
        }
        if (zIsDemoVersion) {
            removeGameObject(this.jK);
            try {
                this.graphicsEngine2.b(Color.a(0, 0, 0));
                this.performanceProfiler.a(ProfilerSection.draw_game);
                drawWithLayer2((GraphicsInterface) null, f);
                this.performanceProfiler.b(ProfilerSection.draw_game);
                addGameObject(this.jK);
                this.jK.b();
                if (!this.jL.a()) {
                    removeGameObject(this.jL);
                    try {
                        this.graphicsEngine2.b(Color.a(128, 128, 255));
                        applyZoomTransform();
                        int iDrawEffect = this.effectManager.drawEffect(f, 3);
                        this.effectManager.texture = null;
                        addGameObject(this.jL);
                        if (iDrawEffect > 0) {
                            float fS = this.graphicsEngine2.s();
                            this.jL.d.a("screenBase", this.jK.a);
                            this.jL.d.b("screenBaseSize", this.jK.a);
                            this.jL.d.a("u_resolution", this.cameraZoom, this.targetCameraZoom);
                            this.jL.d.a("u_offsetBy", 0.2f * this.cameraDragStartY);
                            this.jL.d.a("u_uiScaling", fS);
                            this.jL.b();
                        }
                    } catch (Throwable th) {
                        addGameObject(this.jL);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                addGameObject(this.jK);
                throw th2;
            }
        } else {
            this.performanceProfiler.a(ProfilerSection.draw_game);
            drawWithLayer2(graphicsInterface, f);
            this.performanceProfiler.b(ProfilerSection.draw_game);
        }
        if (!isGamePaused()) {
            this.performanceProfiler.a(ProfilerSection.draw_gui);
            drawWithLayer3(graphicsInterface, f);
            this.performanceProfiler.b(ProfilerSection.draw_gui);
        }
        if (this.settingsEngine.shouldShowFps && this.cameraZoomSpeed == 0.0f && !this.cameraEdgeScrollSpeed && !this.cameraMaxZoom) {
            this.graphicsEngine2.a(this.stringU, 100.0f, 35.0f, this.paintM);
        }
        if (safeModeReason != null) {
            this.graphicsEngine2.a(safeModeReason, 100.0f, 85.0f, this.paintM);
        }
        if (!this.gameStarted && (this.graphicsEngine2.d() != null || GameEngine.isAndroidVersionStatic2)) {
            this.gameUI.handleTouchGestures(f);
        }
        if (!isGamePaused()) {
            this.effectManager.drawEffect(f, 4);
        }
        CustomUnit.dE();
        this.graphicsEngine2.h();
        if (f2 != 1.0f) {
            graphicsInterface.a();
        }
    }

    /* renamed from: j */
    public boolean isAnotherThingEnabled() {
        if (!this.settingsEngine.shouldShowUnitIcons) {
            return false;
        }
        if (this.cameraDragStartY >= 0.7d || this.minZoomLevel < this.tileMap.getWorldWidth() - 5.0f || this.uiScale < this.tileMap.getWorldHeight() - 5.0f) {
            return logInfo() ? ((double) this.cameraDragStartY) < 0.1d : isPCVersion() ? ((double) this.cameraDragStartY) < 0.27d : ((double) this.cameraDragStartY) < 0.4d;
        }
        return true;
    }

    /* renamed from: b */
    public void processFloat(float f) {
        boolean z = false;
        if (this.cameraSmoothing.a < 0 || this.cameraSmoothing.b < 0 || this.cameraSmoothing.c > this.tileMap.getWorldWidth() || this.cameraSmoothing.d > this.tileMap.getWorldHeight()) {
            z = true;
        }
        if (z) {
            this.graphicsEngine2.b(Color.a(0, 0, 0));
        }
    }

    /* renamed from: c */
    public void handleFloat(float f) {
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x044a  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void drawWithLayer2(com.corrodinggames.rts.gameFramework.m.GraphicsInterface r10, float r11) {
        /*
            Method dump skipped, instructions count: 1372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.GameLogic.drawWithLayer2(com.corrodinggames.rts.gameFramework.m.l, float):void");
    }

    /* renamed from: d */
    public void drawWithLayer3(GraphicsInterface graphicsInterface, float f) {
        this.gameUI.processTouchInput(f);
        if (this.missionEngine != null) {
            this.missionEngine.b(f);
        }
        this.minimap.draw(f);
        if (this.settingsEngine.shouldShowFps && this.cameraZoomSpeed == 0.0f) {
            this.performanceProfiler.c();
        }
        if (this.isGameEngineReady) {
            this.graphicsEngine2.a("Look Mode", this.cameraVelocityX, this.cameraVelocityY, this.touchStartTime);
        }
        if (this.isNetworkConnected) {
            int i = 20;
            for (int i2 = 0; i2 < PlayerTeam.TEAM_NEUTRAL; i2++) {
                PlayerTeam playerTeamK = PlayerTeam.k(i2);
                if (playerTeamK != null && (playerTeamK instanceof AIController)) {
                    AIController aIController = (AIController) playerTeamK;
                    this.graphicsEngine2.a(aIController.teamId + "| c:" + aIController.credits, 20.0f, i, this.touchCount);
                    i += 20;
                }
            }
        }
    }

    /* renamed from: k */
    public void updateCameraSystem() {
        this.cameraY = getGameSpeed();
        updateGameSpeed();
        this.cameraVelocityX = this.cameraZoom / 2.0f;
        this.cameraVelocityY = this.targetCameraZoom / 2.0f;
        this.cameraZoomVelocity = (int) (this.targetCameraZoom / 3.0f);
        if (isPCVersion()) {
            this.cameraZoomVelocity = (int) (this.targetCameraZoom / 2.5f);
        }
        float f = (int) (this.cameraZoom / 3.0f);
        if (this.cameraZoomVelocity > f) {
            this.cameraZoomVelocity = f;
        }
        this.cameraZoomVelocity = Utility.clampTo255(this.cameraZoomVelocity, 60.0f, (int) (250.0f * this.cameraY));
        float f2 = this.worldHeight + this.cameraShakeDecay;
        float f3 = this.screenWidth + this.cameraShakeTime;
        if (this.cameraMaxZoom) {
            this.cameraShakeX = this.cameraZoom;
            this.cameraShakeY = this.cameraZoom;
        } else {
            this.cameraShakeY = (this.cameraZoom - this.cameraZoomVelocity) + 1.0f;
            if (GameUI.bO) {
                this.cameraShakeX = this.cameraZoom;
            } else {
                this.cameraShakeX = this.cameraShakeY;
            }
        }
        if (this.cameraShakeX < 1.0f) {
            this.cameraShakeX = 1.0f;
        }
        if (this.cameraShakeY < 1.0f) {
            this.cameraShakeY = 1.0f;
        }
        if (this.cameraMinZoom != this.cameraMaxZoom) {
            if (!this.cameraMaxZoom) {
                f2 -= (this.cameraZoomVelocity / 2.0f) / this.cameraDragStartY;
            } else {
                f2 += (this.cameraZoomVelocity / 2.0f) / this.cameraDragStartY;
            }
        }
        this.cameraMinZoom = this.cameraMaxZoom;
        this.cameraShakeIntensity = this.targetCameraZoom;
        this.screenHeight = this.cameraShakeX / this.cameraDragStartY;
        this.uiScale = this.cameraShakeIntensity / this.cameraDragStartY;
        this.minZoomLevel = this.cameraShakeY / this.cameraDragStartY;
        this.cameraShakeDecay = this.screenHeight / 2.0f;
        this.cameraShakeTime = this.uiScale / 2.0f;
        this.cameraBoundsEnabled.a(0, 0, (int) this.cameraShakeX, (int) this.cameraShakeIntensity);
        this.cameraBoundsBuffer.a(0, 0, ((int) this.screenHeight) + 1, ((int) this.uiScale) + 1);
        this.cameraFollowMode.a(0.0f, 0.0f, this.screenHeight + 1.0f, this.uiScale + 1.0f);
        getKeyCode(f2 - this.cameraShakeDecay, f3 - this.cameraShakeTime);
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: b */
    public void logWarning(int i, int i2) {
        updateCameraPosition(i, i2, 1.0f);
    }

    /* renamed from: a */
    public void updateCameraPosition(int i, int i2, float f) {
        this.cameraZoom = i;
        this.targetCameraZoom = i2;
        this.gameTimer = f;
        updateCameraSystem();
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: l */
    public String getTeamColorEnemy() {
        if (GameEngine.isIOSVersionStatic2) {
            return "com.corrodinggames.rts.java";
        }
        if (GameEngine.isPCVersionStatic2) {
            return "com.corrodinggames.rts.gdx";
        }
        if (isPausedStatic2) {
            return "com.corrodinggames.rts.server";
        }
        if (this.saveGameName == null) {
            return "<null context>";
        }
        return this.saveGameName.h();
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: m */
    public String getTeamColorPlayer() {
        if (GameEngine.isIOSVersionStatic2) {
            return "java";
        }
        if (GameEngine.isPCVersionStatic2) {
            return "java-gdx";
        }
        if (isPausedStatic2) {
            return "dedicatedServer";
        }
        if (this.saveGameName == null) {
            return "<null context>";
        }
        try {
            return this.saveGameName.f().getInstallerPackageName(getTeamColorEnemy());
        } catch (IllegalArgumentException e) {
            return "IllegalArgumentException: " + e.getMessage();
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: n */
    public boolean getTeamColorPlayerWithAlpha() {
        if (getTeamColorPlayerWithAlpha9().contains("p")) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: c */
    public int isPositionValid(boolean z) {
        if (isPausedStatic2 || z) {
            return 176;
        }
        try {
            return this.saveGameName.f().getPackageInfo(this.saveGameName.h(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: o */
    public String getSomeString() {
        if (!isDesktopVersion()) {
            return null;
        }
        try {
            Signature[] signatureArr = this.saveGameName.f().getPackageInfo(this.saveGameName.h(), 64).signatures;
            if (0 < signatureArr.length) {
                return Utility.formatDouble(signatureArr[0].toByteArray());
            }
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: p */
    public boolean getTeamColorPlayerWithAlpha3() {
        if (!GameEngine.isDebugVersionStatic2) {
            if (isSomethingTrue() || isDesktopVersionStatic2) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: q */
    public boolean isSomethingTrue() {
        if (UnitEntity.class.getSimpleName().equals("OrderableUnit")) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: r */
    public String getTeamColorPlayerWithAlpha5() {
        String teamColorPlayerWithAlpha7 = getTeamColorPlayerWithAlpha7();
        if (VariableScope.nullOrMissingString != 0 && !VariableScope.nullOrMissingString.equals(VariableScope.nullOrMissingString)) {
            teamColorPlayerWithAlpha7 = teamColorPlayerWithAlpha7 + "-";
        }
        return teamColorPlayerWithAlpha7;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: s */
    public void getTeamColorPlayerWithAlpha6() {
        gameVersionName = null;
        getTeamColorPlayerWithAlpha7();
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: t */
    public String getTeamColorPlayerWithAlpha7() {
        if (gameVersionName != null) {
            return gameVersionName;
        }
        String str = "v" + getTeamColorPlayerWithAlpha8();
        if (!GameEngine.isGameBetaStatic || isDesktopVersionStatic2) {
            str = "DEBUG BUILD - " + str;
        } else if (GameEngine.isSandboxModeStatic) {
            str = "TESTING BUILD - " + str;
        } else if (str.contains("p")) {
            str = "BETA VERSION - " + str;
        }
        if (!GameEngine.isDebugVersionStatic2 && isSomethingTrue()) {
            str = "RAW - " + str;
        }
        gameVersionName = str;
        return gameVersionName;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: u */
    public String getTeamColorPlayerWithAlpha8() {
        return "1.15";
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: v */
    public String getTeamColorPlayerWithAlpha9() {
        return "1.15";
    }

    /* renamed from: w */
    public synchronized void synchronizedMethod() {
        this.booleanAC = false;
        if (this.timerAB != null) {
            this.timerAB.cancel();
            this.timerAB = null;
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: a */
    public synchronized void colorizeLogMessage(Activity activity, GameView gameView, boolean z) {
        synchronized (this.objectAD) {
            if (!isPausedStatic2) {
                gameView.pause();
            }
            this.context = activity;
            this.gameStarted = z;
            this.cameraMaxZoom = this.gameStarted;
            if (z && !this.loadNewGame && !this.fullReload && !GameEngine.isAndroidVersionStatic && !this.networkEngine.B) {
                getTeamColorPlayerWithAlpha11();
            }
            GameView gameView2 = this.activity2;
            if (this.activity == null) {
                this.activity = gameView;
            }
            this.activity2 = gameView;
            if (gameView2 != null && gameView2 != gameView) {
                gameView2.onResume();
            }
            if (gameView != null) {
                gameView.stopRender();
            }
            if (this.gameUI != null) {
                this.gameUI.initializeLocalizedStrings();
            }
            synchronizedMethod();
            startGameThread();
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: x */
    public synchronized void getTeamColorPlayerWithAlpha11() throws ParserConfigurationException, IOException, NumberFormatException {
        if (this.intAE > 20) {
            return;
        }
        int i = this.settingsEngine.nextBackgroundMap;
        this.settingsEngine.nextBackgroundMap++;
        if (this.settingsEngine.nextBackgroundMap > 3) {
            this.settingsEngine.nextBackgroundMap = 1;
        }
        this.settingsEngine.save();
        int iDistance = Utility.distance(i, 1, 3);
        this.touchPoints = null;
        this.mouseDoubleClickTime = "maps/menu_background/menu" + iDistance + ".tmx";
        try {
            PlayerTeam.getResourceCost(10, true);
            for (int i2 = 0; i2 < PlayerTeam.TEAM_NEUTRAL; i2++) {
                AIController aIController = new AIController(i2);
                if (i2 == 0) {
                    this.playerTeam = aIController;
                }
            }
            logErrorWithThrowable(false, GameMode.menu);
            this.reloadMap = true;
            this.gameUI.clearSelection();
            if (!this.loadNewGame) {
                GameEngine.getGameContext("Menu load failed");
                this.intAE++;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: d */
    void processFloat2(float f) {
        if (this.gameStarted && !this.reloadMap) {
            if (this.baseUnitAG == null) {
                this.baseUnitAG = getBaseUnitY();
                if (this.baseUnitAF == this.baseUnitAG) {
                    this.baseUnitAG = null;
                }
            }
            if (this.baseUnitAF == null) {
                this.baseUnitAF = this.baseUnitAG;
                this.baseUnitAG = null;
            }
            if (this.floatAH != 0.0f && this.baseUnitAG != null) {
                isAreaVisible(f, this.baseUnitAG.posX, this.baseUnitAG.posY, this.floatAH * 0.5f);
            }
            if (this.baseUnitAF != null) {
                boolean zIsAreaVisible = isAreaVisible(f, this.baseUnitAF.posX, this.baseUnitAF.posY, (1.0f - this.floatAH) * 0.5f);
                if (Utility.distanceSq(this.worldHeight + this.cameraShakeDecay, this.screenWidth + this.cameraShakeTime, this.baseUnitAF.posX, this.baseUnitAF.posY) < 6400.0f) {
                    zIsAreaVisible = true;
                }
                if (zIsAreaVisible) {
                    this.booleanAI = true;
                }
            }
            if (this.booleanAI) {
                this.floatAH += 0.01f * f;
                if (this.floatAH >= 1.0f) {
                    this.floatAH = 0.0f;
                    this.baseUnitAF = null;
                    this.booleanAI = false;
                }
            }
        }
    }

    /* renamed from: a */
    BaseUnit findUnit(PlayerTeam playerTeam) {
        int i = 0;
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (!baseUnit.isStealth() && (baseUnit.team == playerTeam || playerTeam == null)) {
                i++;
            }
        }
        if (i > 0) {
            int randomIntInRange = Utility.getRandomIntInRange(0, i - 1);
            int i2 = 0;
            Iterator it2 = BaseUnit.bE.iterator();
            while (it2.hasNext()) {
                BaseUnit baseUnit2 = (BaseUnit) it2.next();
                if (!baseUnit2.isStealth() && (baseUnit2.team == playerTeam || playerTeam == null)) {
                    if (i2 == randomIntInRange) {
                        return baseUnit2;
                    }
                    i2++;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: y */
    BaseUnit getBaseUnitY() {
        BaseUnit baseUnitFindUnit = findUnit(this.playerTeam);
        if (baseUnitFindUnit != null) {
            return baseUnitFindUnit;
        }
        return findUnit((PlayerTeam) null);
    }

    /* renamed from: a */
    public boolean isAreaVisible(float f, float f2, float f3, float f4) {
        float angleBetweenPoints = Utility.getAngleBetweenPoints(this.worldHeight + this.cameraShakeDecay, this.screenWidth + this.cameraShakeTime, f2, f3);
        float fDistanceSq = Utility.distanceSq(this.worldHeight + this.cameraShakeDecay, this.screenWidth + this.cameraShakeTime, f2, f3);
        float f5 = f4 * f;
        float f6 = 15.0f;
        if (15.0f < f5 + 1.0f) {
            f6 = f5 + 1.0f;
        }
        if (fDistanceSq < f6 * f6 || this.cameraBoundsMaxX) {
            return true;
        }
        this.zoomLevel += Utility.fastCos(angleBetweenPoints) * f5;
        this.maxZoomLevel += Utility.fastSin(angleBetweenPoints) * f5;
        if (Utility.abs(this.zoomLevel) >= 1.0f || Utility.abs(this.maxZoomLevel) >= 1.0f) {
            this.worldHeight += this.zoomLevel;
            this.screenWidth += this.maxZoomLevel;
            this.zoomLevel = 0.0f;
            this.maxZoomLevel = 0.0f;
            getKeyCode(this.worldHeight, this.screenWidth);
            return false;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameEngine
    /* renamed from: z */
    public int getTeamColorPlayerWithAlpha13() {
        return this.someCounter;
    }
}
