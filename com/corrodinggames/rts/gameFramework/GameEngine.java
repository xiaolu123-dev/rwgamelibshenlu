package com.corrodinggames.rts.gameFramework;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.Toast;
import com.corrodinggames.rts.appFramework.AppFrameworkUtils;
import com.corrodinggames.rts.appFramework.GameView;
import com.corrodinggames.rts.appFramework.LevelSelectActivity;
import com.corrodinggames.rts.game.GameLogic;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.LocaleString;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.f.UnitSpatialIndex;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.EffectManager;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.f.GameUI;
import com.corrodinggames.rts.gameFramework.f.Minimap;
import com.corrodinggames.rts.gameFramework.g.StatGroup;
import com.corrodinggames.rts.gameFramework.g.StatType;
import com.corrodinggames.rts.gameFramework.g.TeamStats;
import com.corrodinggames.rts.gameFramework.i.ModManager;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameModeType;
import com.corrodinggames.rts.gameFramework.j.MasterServerClient;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.k.PathEngine;
import com.corrodinggames.rts.gameFramework.l.PlatformExtension;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.n.MissionEngine;
import com.corrodinggames.rts.gameFramework.utility.AssetIndex;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.corrodinggames.rts.gameFramework.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/l.class */
public abstract class GameEngine {

    /* renamed from: an */
    public Context context;

    /* renamed from: ao */
    public GameView activity;

    /* renamed from: ap */
    public GameView activity2;

    /* renamed from: aq */
    public boolean gameStarted;

    /* renamed from: av */
    public static Throwable lastThrowable;

    /* renamed from: ay */
    public static boolean isAndroidVersionStatic;

    /* renamed from: az */
    public static boolean isDesktopVersionStatic;

    /* renamed from: aA */
    public static boolean isPausedStatic;

    /* renamed from: aB */
    public static boolean isNetworkServerStatic;

    /* renamed from: aC */
    public static boolean isDemoVersionStatic;

    /* renamed from: aD */
    public static boolean isGameStartedStatic;

    /* renamed from: aE */
    public static boolean isGamePausedStatic;

    /* renamed from: aF */
    public static boolean isGameMinimizedStatic;

    /* renamed from: aG */
    public static boolean isGamePausedOrMinimizedStatic;

    /* renamed from: aJ */
    public static boolean isInGameOrLobbyStatic;

    /* renamed from: aR */
    public static boolean isNetworkConnectedStatic2;

    /* renamed from: aS */
    public boolean isInGameOrLobby;

    /* renamed from: bg */
    public static Class gameEngineClass;

    /* renamed from: bh */
    public static GraphicsEngine graphicsEngine;

    /* renamed from: bj */
    public boolean isGameMinimized;

    /* renamed from: bp */
    public boolean isShowingDialog;

    /* renamed from: bs */
    public PlayerTeam playerTeam;

    /* renamed from: bv */
    public boolean isGameStarted;

    /* renamed from: bw */
    public boolean isGameThreadRunning;

    /* renamed from: by */
    public int lastTick;

    /* renamed from: bz */
    public int tickDelta;

    /* renamed from: bA */
    public int lastTickTime;

    /* renamed from: bB */
    public int currentTimeMillis;

    /* renamed from: bC */
    public int lastTimeMillis;

    /* renamed from: bD */
    public boolean isGamePausedOrMinimized2;

    /* renamed from: bJ */
    public int unitLimit;

    /* renamed from: bK */
    public AssetIndex assetIndex;

    /* renamed from: bL */
    public TileMap tileMap;

    /* renamed from: bM */
    public SoundEngine soundEngine;

    /* renamed from: bN */
    public MusicManager musicManager;

    /* renamed from: bO */
    public GraphicsEngine graphicsEngine2;

    /* renamed from: bP */
    public a gameRenderer;

    /* renamed from: bQ */
    public SettingsEngine settingsEngine;

    /* renamed from: bR */
    public EffectManager effectManager;

    /* renamed from: bS */
    public GameUI gameUI;

    /* renamed from: bT */
    public ac aiController;

    /* renamed from: bU */
    public PathEngine pathfindingEngine;

    /* renamed from: bV */
    public aa effectEngine;

    /* renamed from: bW */
    public Minimap minimap;

    /* renamed from: bX */
    public NetworkEngine networkEngine;

    /* renamed from: bY */
    public GameStatistics gameStatistics;

    /* renamed from: bZ */
    public ModManager modManager;

    /* renamed from: ca */
    public GameSaver gameSaver;

    /* renamed from: cb */
    public ReplayEngine replayEngine;

    /* renamed from: cc */
    public UnitSpatialIndex unitSpatialIndex;

    /* renamed from: cd */
    public PerformanceProfiler performanceProfiler;

    /* renamed from: ce */
    public MissionEngine missionEngine;

    /* renamed from: cf */
    public CommandController commandController;

    /* renamed from: ci */
    public float cameraX;

    /* renamed from: cj */
    public float cameraY;

    /* renamed from: ck */
    public static Point screenSize;

    /* renamed from: cl */
    public float cameraZoom;

    /* renamed from: cm */
    public float targetCameraZoom;

    /* renamed from: co */
    public float cameraVelocityX;

    /* renamed from: cp */
    public float cameraVelocityY;

    /* renamed from: cq */
    public float cameraZoomVelocity;

    /* renamed from: cr */
    public float cameraBoundsMinX;

    /* renamed from: cs */
    public float cameraBoundsMinY;

    /* renamed from: ct */
    public boolean cameraBoundsMaxX;

    /* renamed from: cu */
    public int cameraBoundsMaxY;

    /* renamed from: cv */
    public int mapWidth;

    /* renamed from: cw */
    public float mapHeight;

    /* renamed from: cx */
    public float worldWidth;

    /* renamed from: cy */
    public float worldHeight;

    /* renamed from: cz */
    public float screenWidth;

    /* renamed from: cA */
    public float screenHeight;

    /* renamed from: cB */
    public float uiScale;

    /* renamed from: cC */
    public float zoomLevel;

    /* renamed from: cD */
    public float maxZoomLevel;

    /* renamed from: cE */
    public float minZoomLevel;

    /* renamed from: cF */
    public float cameraShakeX;

    /* renamed from: cG */
    public float cameraShakeY;

    /* renamed from: cH */
    public float cameraShakeIntensity;

    /* renamed from: cI */
    public float cameraShakeDecay;

    /* renamed from: cJ */
    public float cameraShakeTime;

    /* renamed from: cR */
    public boolean cameraMinZoom;

    /* renamed from: cS */
    public boolean cameraMaxZoom;

    /* renamed from: cT */
    public float cameraZoomSpeed;

    /* renamed from: cU */
    public boolean cameraEdgeScrollSpeed;

    /* renamed from: cZ */
    public boolean cameraLastDragTime;

    /* renamed from: da */
    public float mouseX;

    /* renamed from: db */
    public float mouseY;

    /* renamed from: dl */
    public String mouseDoubleClickTime;

    /* renamed from: dm */
    public GameInputStream touchPoints;

    /* renamed from: dn */
    public Paint touchCount;

    /* renamed from: do, reason: not valid java name */
    public Paint f92do;

    /* renamed from: dp */
    public Paint touchStartTime;

    /* renamed from: dw */
    public int lastPinchDistance;

    /* renamed from: dA */
    float keyState;

    /* renamed from: dE */
    public String gameMode;

    /* renamed from: dF */
    public String gameModeString;

    /* renamed from: dG */
    public String gameModeDescription;

    /* renamed from: dK */
    String gameModeVersion;

    /* renamed from: dL */
    String gameModeAuthor;

    /* renamed from: e */
    private int gameEngineFlags;

    /* renamed from: dP */
    static byte[] gameModeFlags;

    /* renamed from: dS */
    static com.corrodinggames.rts.gameFramework.utility.d gameModeUtilities;

    /* renamed from: dV */
    static boolean gameModeNetwork;

    /* renamed from: dX */
    static boolean gameModeMultiplayer;

    /* renamed from: dY */
    static boolean gameModeSinglePlayer;

    /* renamed from: ee */
    public boolean isGameModeActive;

    /* renamed from: ef */
    public boolean isGameModeLocked;

    /* renamed from: eg */
    public String gameModeName;

    /* renamed from: eh */
    public boolean isCustomGameMode;

    /* renamed from: ei */
    public boolean isGameModeExperimental;

    /* renamed from: ej */
    static int gameModeCounter;

    /* renamed from: al */
    protected static GameEngine instance = null;

    /* renamed from: as */
    public static boolean isGameBetaStatic = true;

    /* renamed from: at */
    public static boolean isSandboxModeStatic = false;

    /* renamed from: au */
    public static boolean isDebugVersionStatic = false;

    /* renamed from: aw */
    public static boolean isIOSVersionStatic = false;

    /* renamed from: ax */
    public static boolean isPCVersionStatic = false;

    /* renamed from: aH */
    public static boolean isNetworkGameActiveStatic = false;

    /* renamed from: aI */
    public static boolean isNetworkConnectedStatic = false;

    /* renamed from: aK */
    public static String buildVersion = null;

    /* renamed from: aL */
    public static boolean isGameThreadRunningStatic = false;

    /* renamed from: aM */
    public static boolean isGamePausedStatic2 = false;

    /* renamed from: aN */
    public static boolean isGameMinimizedStatic2 = false;

    /* renamed from: aO */
    public static boolean isGamePausedOrMinimizedStatic2 = false;

    /* renamed from: aP */
    public static boolean isNetworkGameActiveStatic2 = false;

    /* renamed from: aQ */
    public static String platformName = null;

    /* renamed from: aT */
    public static boolean isNetworkServerStatic2 = false;

    /* renamed from: aU */
    public static boolean isPausedStatic2 = false;

    /* renamed from: aV */
    public static boolean isDesktopVersionStatic2 = false;

    /* renamed from: aW */
    public static boolean isAndroidVersionStatic2 = false;

    /* renamed from: aX */
    public static boolean isIOSVersionStatic2 = false;

    /* renamed from: aY */
    public static boolean isPCVersionStatic2 = false;

    /* renamed from: aZ */
    public static boolean isDebugVersionStatic2 = false;

    /* renamed from: ba */
    public static String androidVersion = null;

    /* renamed from: bb */
    public static boolean isSandboxModeStatic2 = false;

    /* renamed from: bc */
    public static boolean isGameBetaStatic2 = true;

    /* renamed from: bd */
    public static boolean isDemoVersionStatic2 = true;

    /* renamed from: be */
    public static boolean isGameStartedStatic2 = false;

    /* renamed from: bf */
    public static boolean isGamePausedStatic3 = false;

    /* renamed from: dy */
    public static GameEngineFactory gameEngineUtilities = new GameLogicFactory();

    /* renamed from: dz */
    public static String gameEngineVersion = Build.VERSION.RELEASE;

    /* renamed from: dO */
    public static boolean isGameModeSandbox = false;

    /* renamed from: dQ */
    static byte[] gameModeRules = new byte[1000];

    /* renamed from: dR */
    static byte[] gameModeSettings = new byte[1000];

    /* renamed from: dT */
    static boolean isGameModeBeta = false;

    /* renamed from: dU */
    static int gameModeDebug = 0;

    /* renamed from: dW */
    static AssetType gameModeAI = null;

    /* renamed from: aj */
    public final Object gameLoopLock = new Object();

    /* renamed from: ak */
    public final Object gameLoopLock2 = new Object();

    /* renamed from: am */
    public Context saveGameName = null;

    /* renamed from: ar */
    public boolean isGamePaused = false;

    /* renamed from: bi */
    public boolean isGameModePaused = false;

    /* renamed from: bk */
    public boolean isGamePausedOrMinimized = false;

    /* renamed from: bl */
    public boolean isNetworkGameActive = false;

    /* renamed from: bm */
    public boolean isNetworkConnected = false;

    /* renamed from: bn */
    public boolean isNetworkServer = false;

    /* renamed from: bo */
    public boolean isServer = false;

    /* renamed from: bq */
    public boolean isLoading = false;

    /* renamed from: br */
    public boolean isSaving = false;

    /* renamed from: bt */
    public float gameSpeed = 1.0f;

    /* renamed from: bu */
    public float gameSpeedMultiplier = -1.0f;

    /* renamed from: bx */
    public int currentTick = 0;

    /* renamed from: bE */
    public boolean isBenchmarking = false;

    /* renamed from: bF */
    public volatile boolean exitGameThread = false;

    /* renamed from: bG */
    public volatile boolean loadNewGame = false;

    /* renamed from: bH */
    public volatile boolean reloadMap = false;

    /* renamed from: bI */
    public volatile boolean fullReload = false;

    /* renamed from: cg */
    public TeamStats teamStats = new TeamStats();

    /* renamed from: ch */
    public boolean isGameEngineReady = false;

    /* renamed from: cn */
    public float gameTimer = 1.0f;

    /* renamed from: cK */
    public final Rect cameraBoundsEnabled = new Rect();

    /* renamed from: cL */
    public final Rect cameraBoundsBuffer = new Rect();

    /* renamed from: cM */
    public final RectF cameraFollowMode = new RectF();

    /* renamed from: cN */
    public final Rect cameraFollowTarget = new Rect();

    /* renamed from: cO */
    public final RectF cameraFollowSpeed = new RectF();

    /* renamed from: cP */
    public final RectF cameraFollowZoom = new RectF();

    /* renamed from: cQ */
    public final Rect cameraSmoothing = new Rect();

    /* renamed from: cV */
    public float cameraEdgeScrollZone = 1.0f;

    /* renamed from: cW */
    public boolean cameraDragStartX = false;

    /* renamed from: cX */
    public float cameraDragStartY = 1.0f;

    /* renamed from: cY */
    public float cameraIsDragging = 1.0f;

    /* renamed from: dc */
    public boolean mouseScreenX = true;

    /* renamed from: dd */
    public boolean mouseScreenY = true;

    /* renamed from: de */
    public boolean mouseWorldX = true;

    /* renamed from: df */
    public boolean mouseWorldY = true;

    /* renamed from: dg */
    public boolean mousePressed = true;

    /* renamed from: dh */
    public float mouseRightPressed = 0.0f;

    /* renamed from: di */
    public float mouseMiddlePressed = 0.0f;

    /* renamed from: dj */
    public boolean mouseLastClickTime = false;

    /* renamed from: dk */
    protected GameThread gameThread = null;

    /* renamed from: dq */
    public boolean isTouchDown = false;

    /* renamed from: dr */
    public boolean isTouchMoving = false;

    /* renamed from: ds */
    public float touchStartX = 0.0f;

    /* renamed from: dt */
    public boolean touchStartY = false;

    /* renamed from: du */
    public boolean isPinching = false;

    /* renamed from: dv */
    public boolean pinchDistance = false;

    /* renamed from: dx */
    public float pinchStartZoom = 0.0f;

    /* renamed from: dB */
    boolean keyPressed = false;

    /* renamed from: dC */
    ArrayList keyEvents = new ArrayList();

    /* renamed from: dD */
    final Handler keyHandler = new Handler(Looper.b());

    /* renamed from: a */
    private Runnable showToastRunnable = new Runnable() { // from class: com.corrodinggames.rts.gameFramework.l.1
        @Override // java.lang.Runnable
        public void run() {
            String str = GameEngine.this.gameMode;
            try {
                if (str == null) {
                    GameEngine.getScaledValue("Cannot show toast, no message");
                } else {
                    Toast.makeText(GameEngine.this.saveGameName, str, 1).show();
                }
            } catch (Exception e) {
                GameEngine.getScaledValue("Error showing toast: " + ((Object) str));
                e.printStackTrace();
            }
        }
    };

    /* renamed from: b */
    private Runnable showDialogRunnable = new Runnable() { // from class: com.corrodinggames.rts.gameFramework.l.2
        @Override // java.lang.Runnable
        public void run() {
            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.corrodinggames.rts.gameFramework.l.2.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    GameEngine.this.isShowingDialog = false;
                }
            };
            DialogInterface.OnCancelListener onCancelListener = new DialogInterface.OnCancelListener() { // from class: com.corrodinggames.rts.gameFramework.l.2.2
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    GameEngine.this.isShowingDialog = false;
                }
            };
            GameEngine.logInfo("showMessageBoxRunnable context:" + GameEngine.this.saveGameName.getClass().getName());
            try {
                new AlertDialog.Builder(GameEngine.this.saveGameName).setIcon(R.drawable.ic_dialog_alert).setTitle(GameEngine.this.gameModeString).setMessage(GameEngine.this.gameModeDescription).setOnCancelListener(onCancelListener).setPositiveButton("Ok", onClickListener).show();
            } catch (WindowManager.BadTokenException e) {
                GameEngine.getScaledValue("Failed to show message: " + GameEngine.this.gameModeDescription);
                e.printStackTrace();
            }
        }
    };

    /* renamed from: dH */
    public MissionEngine missionEngine2 = null;

    /* renamed from: dI */
    transient String gameModeConfig = null;

    /* renamed from: dJ */
    Object gameModeData = new Object();

    /* renamed from: dM */
    public boolean[] gameModeEnabled = new boolean[10];

    /* renamed from: dN */
    protected ConcurrentLinkedQueue taskQueue = new ConcurrentLinkedQueue();

    /* renamed from: c */
    private boolean[] graphicsSettings = new boolean[KeyEvent.a() + 1];

    /* renamed from: d */
    private boolean[] uiSettings = new boolean[KeyEvent.a() + 1];

    /* renamed from: dZ */
    public byte gameModeDifficulty = 42;

    /* renamed from: ea */
    public byte gameModeType = 42;

    /* renamed from: eb */
    public final TaskQueue taskQueue1 = new TaskQueue();

    /* renamed from: ec */
    public final TaskQueue gameModeTimer2 = new TaskQueue();

    /* renamed from: ed */
    public final TaskQueue gameModeTimer3 = new TaskQueue();

    /* renamed from: a */
    public abstract void logError(Context context);

    /* renamed from: a */
    public abstract boolean createInstance();

    /* renamed from: a */
    public abstract boolean logErrorWithException(boolean z);

    /* renamed from: a */
    public abstract void colorizeLogMessage(Activity activity, GameView gameView, boolean z);

    /* renamed from: b */
    public abstract void logWarning(int i, int i2);

    /* renamed from: c */
    public abstract int isPositionValid(boolean z);

    /* renamed from: n */
    public abstract boolean getTeamColorPlayerWithAlpha();

    /* renamed from: p */
    public abstract boolean getTeamColorPlayerWithAlpha3();

    /* renamed from: l */
    public abstract String getTeamColorEnemy();

    /* renamed from: m */
    public abstract String getTeamColorPlayer();

    /* renamed from: r */
    public abstract String getTeamColorPlayerWithAlpha5();

    /* renamed from: t */
    public abstract String getTeamColorPlayerWithAlpha7();

    /* renamed from: u */
    public abstract String getTeamColorPlayerWithAlpha8();

    /* renamed from: s */
    public abstract void getTeamColorPlayerWithAlpha6();

    /* renamed from: v */
    public abstract String getTeamColorPlayerWithAlpha9();

    /* renamed from: a */
    public abstract void logErrorMessage(boolean z, boolean z2, GameMode gameMode);

    /* renamed from: a */
    public abstract void logErrorWithThrowable(boolean z, GameMode gameMode);

    /* renamed from: e */
    public abstract void convertScreenToWorldX();

    /* renamed from: g */
    public abstract void convertWorldToScreenX();

    /* renamed from: x */
    public abstract void getTeamColorPlayerWithAlpha11();

    /* renamed from: a */
    public abstract void areTimesEqual(float f, int i);

    /* renamed from: z */
    public abstract int getTeamColorPlayerWithAlpha13();

    /* renamed from: b */
    public abstract int isDemo();

    /* renamed from: c */
    public abstract boolean isCustomGameMode();

    /* renamed from: d */
    public abstract boolean isSomethingEnabled();

    /* renamed from: b */
    public static boolean centerCameraOnPosition(Context context) {
        String strH;
        if (isPausedStatic2) {
            strH = "dedicatedServer";
        } else {
            strH = context.g().h();
        }
        Log.d("RustedWarfare", "packageName:" + strH);
        if (strH.contains("rtsdemo")) {
            return true;
        }
        return false;
    }

    /* renamed from: A */
    public boolean isGamePaused() {
        return this.cameraMaxZoom || this.cameraZoomSpeed > 0.0f || this.cameraEdgeScrollSpeed;
    }

    /* renamed from: B */
    public static final GameEngine getInstance() {
        return instance;
    }

    /* renamed from: C */
    public static final boolean logInfo() {
        return isGameStartedStatic2;
    }

    /* renamed from: D */
    public static final boolean logDebug() {
        return isGamePausedStatic3;
    }

    /* renamed from: c */
    public void getScaledValueInt(Context context) {
        AppFrameworkUtils.setup(context);
        this.saveGameName = context;
    }

    /* renamed from: a */
    public static synchronized GameEngine setCameraPosition(Context context, MissionEngine missionEngine) {
        if (instance != null) {
            if (missionEngine != null) {
                instance.missionEngine2 = missionEngine;
            }
            instance.getScaledValueInt(context);
            return instance;
        }
        instance = gameEngineUtilities.a(context);
        logInfo("Created new gameEngine of:" + instance.getClass().getName());
        if (missionEngine != null) {
            instance.missionEngine2 = missionEngine;
        }
        instance.logError(context);
        return instance;
    }

    public GameEngine(Context context) {
        Log.d("RustedWarfare", "GameEngine:GameEngine()");
        if (instance != null) {
            throw new RuntimeException("gameEngine already created");
        }
        getScaledValueInt(context);
        instance = this;
    }

    protected void finalize() throws Throwable {
        Log.d("RustedWarfare", "GameEngine:finalize()");
        super.finalize();
    }

    /* renamed from: E */
    public boolean logMessage() {
        return true;
    }

    /* renamed from: F */
    public void logMessageWithTime() {
    }

    /* renamed from: G */
    public String getPlatformName() {
        if (isPCVersion()) {
            return "PC";
        }
        if (isDebugVersionStatic2) {
            String strA = PlatformExtension.a();
            if (strA != null) {
                return "IOS - " + strA;
            }
            return "IOS";
        }
        if (isPausedStatic2) {
            return "SERVER";
        }
        return Build.MODEL;
    }

    /* renamed from: H */
    public String getAndroidVersion() {
        return gameEngineVersion;
    }

    /* renamed from: I */
    public boolean isGameThreadRunning() {
        if (this.reloadMap) {
            return true;
        }
        return false;
    }

    /* renamed from: J */
    public synchronized void startGameThread() {
        logInfo("--- setRunning ---");
        if (!isPCVersion() && !isDebugVersionStatic2) {
            this.musicManager.resume();
        }
        if (!isAndroidVersionStatic2 && !isSandboxModeStatic2 && this.gameThread == null) {
            this.gameThread = new GameThread();
            this.gameThread.a(true);
            this.gameThread.start();
        }
    }

    /* renamed from: K */
    public synchronized void getTeamColorNeutral() {
        logInfo("--- setStoppedIfNotInGameThread ---");
        if (Thread.currentThread() != this.gameThread) {
            stopGameThread();
        }
    }

    /* renamed from: L */
    public synchronized void stopGameThread() {
        logInfo("--- setStopped ---");
        if (this.gameThread == null) {
            Log.d("RustedWarfare", "gameThread already null");
            return;
        }
        if (!isPCVersion()) {
            this.musicManager.pause();
        }
        this.gameThread.a(false);
        if (Thread.currentThread() != this.gameThread) {
            boolean z = true;
            while (z) {
                try {
                    this.gameThread.join();
                    z = false;
                } catch (InterruptedException e) {
                }
            }
            Log.d("RustedWarfare", "thread stop");
        } else {
            getGameContext("currentThread is game thread");
        }
        this.gameThread = null;
        if (this.activity != null) {
            this.activity.onSizeChanged();
        }
        if (this.isBenchmarking) {
            Debug.stopMethodTracing();
        }
    }

    /* renamed from: M */
    public boolean isNetworkGameActive() {
        if (this.networkEngine == null || !this.networkEngine.B || this.networkEngine.F || this.replayEngine.j()) {
            return false;
        }
        return true;
    }

    /* renamed from: N */
    public boolean isNetworkConnected() {
        if (this.networkEngine == null) {
            return false;
        }
        return this.networkEngine.B;
    }

    /* renamed from: O */
    public boolean isInGameOrLobby() {
        if (this.networkEngine == null) {
            return false;
        }
        return this.networkEngine.F || this.networkEngine.B || this.replayEngine.j();
    }

    /* renamed from: P */
    public boolean canStartNewGame() {
        if (this.networkEngine == null || this.networkEngine.F) {
            return true;
        }
        return (this.networkEngine.B || this.replayEngine.j()) ? false : true;
    }

    /* renamed from: Q */
    public void clampCameraPosition() {
        this.cameraBoundsMaxX = false;
        if (this.worldHeight < 0.0f) {
            this.worldHeight = 0.0f;
            this.cameraBoundsMaxX = true;
        }
        if (this.screenWidth < 0.0f) {
            this.screenWidth = 0.0f;
            this.cameraBoundsMaxX = true;
        }
        if (this.tileMap != null) {
            if (this.worldHeight > this.tileMap.getWorldWidth() - this.minZoomLevel) {
                this.worldHeight = this.tileMap.getWorldWidth() - this.minZoomLevel;
                this.cameraBoundsMaxX = true;
            }
            if (this.screenWidth > this.tileMap.getWorldHeight() - this.uiScale) {
                this.screenWidth = this.tileMap.getWorldHeight() - this.uiScale;
                this.cameraBoundsMaxX = true;
            }
            if (this.minZoomLevel > this.tileMap.getWorldWidth()) {
                this.worldHeight = (this.tileMap.getWorldWidth() / 2.0f) - (this.minZoomLevel / 2.0f);
                this.cameraBoundsMaxX = true;
            }
            if (this.uiScale > this.tileMap.getWorldHeight()) {
                this.screenWidth = (this.tileMap.getWorldHeight() / 2.0f) - (this.uiScale / 2.0f);
                this.cameraBoundsMaxX = true;
            }
        }
        getKeyCode(this.worldHeight, this.screenWidth);
    }

    /* renamed from: a */
    public void getKeyCode(float f, float f2) {
        this.worldHeight = f;
        this.screenWidth = f2;
        this.cameraBoundsMaxY = (int) this.worldHeight;
        this.mapWidth = (int) this.screenWidth;
        this.mapHeight = ((int) (this.worldHeight * this.cameraDragStartY)) / this.cameraDragStartY;
        this.worldWidth = ((int) (this.screenWidth * this.cameraDragStartY)) / this.cameraDragStartY;
        int i = 90;
        if (logInfo()) {
            i = 210;
        }
        this.cameraFollowTarget.a((int) (this.worldHeight - i), (int) (this.screenWidth - i), (int) (this.worldHeight + this.screenHeight + i), (int) (this.screenWidth + this.uiScale + i));
        this.cameraFollowSpeed.a(this.cameraFollowTarget);
        this.cameraSmoothing.a((int) this.worldHeight, (int) this.screenWidth, (int) (this.worldHeight + this.screenHeight), (int) (this.screenWidth + this.uiScale));
        this.cameraFollowZoom.a((int) (this.worldHeight - 300), (int) (this.screenWidth - 300), (int) (this.worldHeight + this.screenHeight + 300), (int) (this.screenWidth + this.uiScale + 300));
    }

    /* renamed from: b */
    public void setPaintTeamColor(float f, float f2) {
        getKeyCode(f - (this.minZoomLevel / 2.0f), f2 - (this.uiScale / 2.0f));
    }

    /* renamed from: d */
    public static boolean getTeamColor(Context context) {
        if (isPausedStatic2) {
            return false;
        }
        if (Build.MODEL.equals("GT-I9100") || Build.MODEL.equals("GT-I9300")) {
            try {
                WifiInfo connectionInfo = ((WifiManager) context.c("wifi")).getConnectionInfo();
                if (connectionInfo != null) {
                    if ("BlueStacks".equals(connectionInfo.getSSID())) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
        return false;
    }

    /* renamed from: R */
    public void applyZoomTransform() {
        if (this.cameraDragStartY != 1.0f) {
            this.graphicsEngine2.a(this.cameraDragStartY, this.cameraDragStartY);
        }
    }

    /* renamed from: S */
    public void restoreZoomTransform() {
        if (this.cameraDragStartY != 1.0f) {
            this.graphicsEngine2.a(1.0f / this.cameraDragStartY, 1.0f / this.cameraDragStartY);
        }
    }

    /* renamed from: a */
    public static void setPaintColor(String str, Exception exc) {
        logInfo(str);
        exc.printStackTrace();
    }

    /* renamed from: a */
    public static String setPaintAlpha(String str, String str2) {
        if (isPCVersionStatic && !str.contains("\u001b[0m")) {
            str = str2 + str + "\u001b[0m";
        }
        return str;
    }

    /* renamed from: a */
    public static void setTeamChat(String str) {
        logInfo(setPaintAlpha("--- ERROR: " + str, "\u001b[31m"));
    }

    /* renamed from: b */
    public static void getScaledValue(String str) {
        logInfo(setPaintAlpha(str, "\u001b[33m"));
    }

    /* renamed from: a */
    public static void setTeamChatColor(String str, Throwable th) {
        getScaledValue(str);
        logInfo(VariableScope.nullOrMissingString + th.toString());
        logInfo("cause:" + th.getCause());
        th.printStackTrace();
    }

    /* renamed from: c */
    public static void logError(String str) {
        if (isIOSVersionStatic2) {
            Log.b("RustedWarfare", str);
        } else {
            Log.b("RustedWarfare", str);
        }
    }

    /* renamed from: d */
    public static void logWarning(String str) {
        logError(str);
    }

    /* renamed from: e */
    public static void logInfo(String str) {
        logError(str);
    }

    /* renamed from: b */
    public static void setKeyState(String str, String str2) {
        logError(str + ":" + str2);
    }

    /* renamed from: f */
    public static synchronized void convertScreenToWorldY(String str) {
        logError(str + " (at " + System.nanoTime() + ")");
    }

    /* renamed from: T */
    public static void printStackTrace() {
        for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
            logInfo(stackTraceElement.toString());
        }
    }

    /* renamed from: U */
    public static String getBuildVersion() {
        String str = VariableScope.nullOrMissingString;
        for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
            str = str + stackTraceElement.toString() + "\n";
        }
        return str;
    }

    /* renamed from: g */
    public static void getGameContext(String str) {
        getScaledValue(str);
        printStackTrace();
    }

    /* renamed from: V */
    public static long getCurrentTimeMillis() {
        return System.currentTimeMillis();
    }

    /* renamed from: a */
    public static final boolean sendMessageToUnit(long j, long j2) {
        long currentTimeMillis = getCurrentTimeMillis();
        if (j + j2 < currentTimeMillis || currentTimeMillis < j - 1000) {
            return true;
        }
        return false;
    }

    /* renamed from: W */
    public float getGameSpeed() {
        float f = this.cameraX;
        if (this.settingsEngine != null) {
            f = f * this.settingsEngine.renderDensity * this.settingsEngine.uiRenderScale;
            if (this.settingsEngine.isRenderDoubleScaleEnabled) {
                return f / 2.0f;
            }
        }
        return f;
    }

    /* renamed from: e */
    public int convertToScreenY(float f) {
        return (int) ((f * this.cameraY) + 0.5f);
    }

    /* renamed from: a */
    public int isKeyPressed(int i) {
        return (int) ((i * this.cameraY) + 0.5f);
    }

    /* renamed from: X */
    public void updateGameSpeed() {
        if (this.keyState != this.cameraY) {
            logInfo("Density size changed now: " + this.cameraY + ", refreshing fonts");
            synchronized (this.keyEvents) {
                Iterator it = this.keyEvents.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).a();
                }
            }
            this.keyState = this.cameraY;
            if (this.graphicsEngine2 != null) {
            }
        }
    }

    /* renamed from: Y */
    protected void setupNewGame() {
        Iterator it = this.keyEvents.iterator();
        while (it.hasNext()) {
            this.graphicsEngine2.a(((m) it.next()).b);
        }
        this.keyPressed = true;
    }

    /* renamed from: a */
    public void getStackTraceString(Paint paint) {
        drawUnitOnMap(paint, 16.0f);
    }

    /* renamed from: a */
    public void drawUnitOnMap(Paint paint, float f) {
        m mVar = new m(this);
        mVar.a = f;
        mVar.b = paint;
        mVar.a();
        synchronized (this.keyEvents) {
            this.keyEvents.add(mVar);
        }
        if (this.keyPressed) {
            this.graphicsEngine2.a(mVar.b);
        }
    }

    /* renamed from: b */
    public void getScaledValue(Paint paint, float f) {
        float fConvertToScreenY = convertToScreenY(f);
        if (paint.k() != fConvertToScreenY) {
            paint.b(fConvertToScreenY);
        }
    }

    /* renamed from: h */
    public void convertWorldToScreenY(String str) {
        handleNetworkCallback(str, true);
    }

    /* renamed from: a */
    public void handleNetworkCallback(String str, boolean z) {
        this.gameModeConfig = str;
        if (this.missionEngine2 != null) {
            this.missionEngine2.a(str, z);
        }
    }

    /* renamed from: Z */
    public void loadGameSettings() {
        this.gameModeConfig = null;
    }

    /* renamed from: i */
    public void getTeamColorShared(String str) {
        runOnMainThread(str, 1);
    }

    /* renamed from: a */
    public void runOnMainThread(String str, int i) {
        if (isPausedStatic2) {
            logInfo("alert:" + str);
        } else if (str == null) {
            getGameContext("Cannot show alert, no message text");
        } else {
            this.gameMode = str;
            this.keyHandler.a(this.showToastRunnable);
        }
        if (this.missionEngine2 != null) {
            this.missionEngine2.a(str, i);
        }
    }

    /* renamed from: aa */
    public boolean isGamePausedOrMinimized() {
        if (this.missionEngine2 != null) {
            return this.missionEngine2.c();
        }
        return false;
    }

    /* renamed from: a */
    public void isPointInScreenBounds(String str, LocaleString localeString) {
        String strB = null;
        if (localeString != null) {
            strB = localeString.b();
        }
        showDialog(str, strB);
    }

    /* renamed from: c */
    public void showDialog(String str, String str2) {
        if (this.missionEngine2 != null) {
            this.missionEngine2.a(str, str2);
        }
        if (isPausedStatic2) {
            if (this.missionEngine2 == null) {
                getScaledValue("showMessageBox: not showing due to non-android:" + str2);
            }
        } else {
            this.isShowingDialog = true;
            this.gameModeString = str;
            this.gameModeDescription = str2;
            this.keyHandler.a(this.showDialogRunnable);
        }
    }

    /* renamed from: ab */
    public void isGameMinimized() {
        synchronized (this.gameModeData) {
            if (this.gameModeVersion != null) {
                showDialog(this.gameModeAuthor, this.gameModeVersion);
                this.gameModeVersion = null;
                this.gameModeAuthor = null;
            }
        }
    }

    /* renamed from: d */
    public void setGameModeInfo(String str, String str2) {
        this.gameModeAuthor = str;
        this.gameModeVersion = str2;
        if (isAndroidVersionStatic2) {
            isGameMinimized();
        } else {
            new Thread() { // from class: com.corrodinggames.rts.gameFramework.l.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        sleep(3000L);
                    } catch (InterruptedException e) {
                    }
                    GameEngine.this.isGameMinimized();
                }
            }.start();
        }
    }

    /* renamed from: ac */
    public boolean clearGameCaches() {
        if (this.gameStarted || this.activity.getSettings() == null) {
            return false;
        }
        return this.activity.getSettings().wasDown();
    }

    /* renamed from: ad */
    public void getContext() {
        if (this.activity.getSettings() == null) {
            return;
        }
        this.activity.getSettings().updateState();
    }

    /* renamed from: ae */
    public int pauseGame() {
        if (this.gameStarted) {
            return 0;
        }
        return this.activity.getSettings().getLastNumPointers();
    }

    /* renamed from: af */
    public float resumeGame() {
        return drawTextWithShadow(0);
    }

    /* renamed from: ag */
    public float getBuildingCount() {
        return getScaledValue(0);
    }

    /* renamed from: b */
    public float drawTextWithShadow(int i) {
        if (this.activity == null) {
            return 0.0f;
        }
        if (this.settingsEngine.isRenderDoubleScaleEnabled) {
            return this.activity.getSettings().getX()[i] / 2.0f;
        }
        return this.activity.getSettings().getX()[i];
    }

    /* renamed from: c */
    public float getScaledValue(int i) {
        if (this.activity == null) {
            return 0.0f;
        }
        if (this.settingsEngine.isRenderDoubleScaleEnabled) {
            return this.activity.getSettings().getY()[i] / 2.0f;
        }
        return this.activity.getSettings().getY()[i];
    }

    public int d(int i) {
        return this.activity.getSettings().getPointerIndices()[i];
    }

    public boolean e(int i) {
        if (i != 1 && i != 2 && i != 3) {
            throw new RuntimeException("Unknown mouseButton:" + i);
        }
        if (logDebug(i) != -1) {
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public int logDebug(int i) {
        if (i == 0) {
            throw new RuntimeException("finding state of 0 doesn't make sense");
        }
        int[] pointerIndices = this.activity.getSettings().getPointerIndices();
        for (int i2 = 0; i2 < pointerIndices.length; i2++) {
            if (pointerIndices[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: g */
    public boolean disableUISetting(int i) {
        if (i < this.graphicsSettings.length && i >= 0 && this.graphicsSettings[i] && this.uiSettings[i]) {
            this.uiSettings[i] = false;
            return true;
        }
        return false;
    }

    /* renamed from: h, reason: collision with other method in class */
    public boolean m331h(int i) {
        if (i >= this.graphicsSettings.length || i < 0) {
            return false;
        }
        return this.graphicsSettings[i];
    }

    /* renamed from: a */
    public boolean handleInputEvent(int i, boolean z) {
        boolean z2 = true;
        boolean z3 = true;
        int unitLimit = getUnitLimit();
        if ((i & 2) != 0) {
            if ((unitLimit & 2) == 0) {
                z2 = false;
            }
        } else if ((unitLimit & 2) != 0) {
            z3 = false;
        }
        if ((i & 1) != 0) {
            if ((unitLimit & 1) == 0) {
                z2 = false;
            }
        } else if ((unitLimit & 1) != 0) {
            z3 = false;
        }
        if ((i & 4) != 0) {
            if ((unitLimit & 4) == 0) {
                z2 = false;
            }
        } else if ((unitLimit & 4) != 0) {
            z3 = false;
        }
        if (z) {
            return z2;
        }
        return z2 && z3;
    }

    /* renamed from: i */
    public boolean isKeyReleased(int i) {
        if (i == 59 || i == 60 || i == 113 || i == 114 || i == 57 || i == 58) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public static String getTeamColorAlly(int i) {
        String str = VariableScope.nullOrMissingString;
        if ((i & 2) != 0) {
            str = str + "shift+";
        }
        if ((i & 1) != 0) {
            str = str + "ctrl+";
        }
        if ((i & 4) != 0) {
            str = str + "alt+";
        }
        return str;
    }

    /* renamed from: ah */
    public int getUnitLimit() {
        int i = 0;
        if (m331h(59) || m331h(60)) {
            i = 0 + 2;
        }
        if (m331h(113) || m331h(114)) {
            i++;
        }
        if (m331h(57) || m331h(58)) {
            i += 4;
        }
        return i;
    }

    /* renamed from: c */
    public boolean isAnyGraphicsSettingEnabled(int i, int i2) {
        boolean z = false;
        boolean z2 = false;
        if (i >= 0 && i < this.graphicsSettings.length) {
            z = this.graphicsSettings[i];
        }
        if (i2 >= 0 && i2 < this.graphicsSettings.length) {
            z2 = this.graphicsSettings[i2];
        }
        return z || z2;
    }

    /* renamed from: b */
    public void getScaledFloat(int i, boolean z) {
        if (i >= 0 && i < this.graphicsSettings.length) {
            this.graphicsSettings[i] = z;
            if (z) {
                this.uiSettings[i] = z;
                return;
            }
            return;
        }
        logInfo("setKeyState: Key out of range:" + i);
    }

    public void k(int i) {
        this.taskQueue.add(new IndexedTimestampTracker(this, i));
    }

    /* renamed from: ai */
    public int getBuildingLimit() {
        return this.gameEngineFlags;
    }

    /* renamed from: aj */
    protected void initializeGameEngine() {
        this.gameEngineFlags = 0;
        while (true) {
            TimestampTracker timestampTracker = (TimestampTracker) this.taskQueue.poll();
            if (timestampTracker != null) {
                if (timestampTracker instanceof ExtendedTimestampTracker) {
                    ExtendedTimestampTracker extendedTimestampTracker = (ExtendedTimestampTracker) timestampTracker;
                    if (extendedTimestampTracker.c >= this.graphicsSettings.length || extendedTimestampTracker.c < 0) {
                        setKeyState("updateKeyState", "keyCode (" + extendedTimestampTracker.c + ") is out of range");
                    } else {
                        this.graphicsSettings[extendedTimestampTracker.c] = !extendedTimestampTracker.d;
                        this.uiSettings[extendedTimestampTracker.c] = !extendedTimestampTracker.d;
                    }
                } else if (timestampTracker instanceof IndexedTimestampTracker) {
                    this.gameEngineFlags += ((IndexedTimestampTracker) timestampTracker).c;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: j */
    public static String getDirectoryFromFilePath(String str) {
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            iLastIndexOf = str.length();
        }
        return str.substring(0, iLastIndexOf);
    }

    public static String k(String str) {
        int i;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            i = 0;
        } else {
            i = iLastIndexOf + 1;
        }
        return str.substring(i);
    }

    public static Integer l(String str) {
        String strK = k(str);
        logInfo("getMapLevel for :" + str + " file:" + strK);
        Matcher matcher = Pattern.compile("^l(\\d*);.*").matcher(strK);
        if (matcher.matches()) {
            logInfo("getMapLevel:" + str + ":" + Integer.parseInt(matcher.group(1)));
            return Integer.valueOf(Integer.parseInt(matcher.group(1)));
        }
        return null;
    }

    public static String m(String str) {
        GameEngine gameEngine = getInstance();
        Integer numL = l(str);
        if (numL == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            iLastIndexOf = str.length();
        }
        String strSubstring = str.substring(0, iLastIndexOf);
        String[] strArrListFilesRecursive = FileHelper.listFilesRecursive(strSubstring, true);
        if (strArrListFilesRecursive == null) {
            return null;
        }
        for (String str2 : strArrListFilesRecursive) {
            Integer numL2 = l(str2);
            if (numL2 != null && numL2.intValue() > numL.intValue() && (!gameEngine.isGamePaused || LevelSelectActivity.isDemoMap(str2, strSubstring + "/" + str2))) {
                return strSubstring + "/" + str2;
            }
        }
        return null;
    }

    /* renamed from: ak */
    public String getMapName() {
        return this.mouseDoubleClickTime;
    }

    /* renamed from: al */
    public String getGameModeName() {
        String strL = this.mouseDoubleClickTime;
        if ((this.mouseDoubleClickTime == null || VariableScope.nullOrMissingString.equals(this.mouseDoubleClickTime)) && isNetworkConnected()) {
            strL = this.networkEngine.l();
        }
        return LevelSelectActivity.getMapName(LevelSelectActivity.getMapNameFromPath(strL));
    }

    /* renamed from: am */
    public String getSaveGameName() {
        return LevelSelectActivity.getMapNameFromPath(this.mouseDoubleClickTime);
    }

    /* renamed from: an */
    public GameModeType getGameMode() {
        if (LevelSelectActivity.isFromSdCard(this.mouseDoubleClickTime)) {
            return GameModeType.customMap;
        }
        return GameModeType.skirmishMap;
    }

    /* renamed from: a */
    public static String handleException(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        String string = stringWriter.toString();
        printWriter.close();
        return string;
    }

    /* renamed from: b */
    public static String setGameSetting(Throwable th) {
        String strReplace;
        Throwable th2;
        String message = th.getMessage();
        if (message == null) {
            strReplace = th.getClass().getName();
        } else {
            strReplace = message.replace("java.lang.RuntimeException: ", VariableScope.nullOrMissingString).replace("java.lang.RuntimeException: ", VariableScope.nullOrMissingString);
        }
        Throwable th3 = th;
        while (true) {
            th2 = th3;
            if (th2 == null) {
                break;
            }
            Throwable cause = th2.getCause();
            if (cause == null || cause == th || cause == th2) {
                break;
            }
            th3 = cause;
        }
        if (th2 != null && th2 != th) {
            String message2 = th2.getMessage();
            if (message2 == null) {
                message2 = th2.getClass().getName();
            }
            if (!message2.equals(strReplace)) {
                strReplace = strReplace + " caused by (" + message2 + ")";
            }
        }
        return strReplace;
    }

    /* renamed from: ao */
    public static File getSaveDirectory() {
        FileHelper.getExternalStoragePath();
        String str = "/SD/rustedWarfare/crashes.txt";
        if (isDesktopVersion()) {
            str = "/SD/rustedWarfare/crashes.txt";
        }
        return new File(FileHelper.convertAbstractPath(str));
    }

    public static void e(String str, String str2) {
        try {
            PrintWriter printWriter = new PrintWriter(FileHelper.openOutputStream(getSaveDirectory(), true));
            printWriter.write("\r\n" + str + " (at " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date()) + " - 1.15" + VariableScope.nullOrMissingString + ")\n");
            printWriter.write(str2 + "\r\n");
            printWriter.close();
        } catch (Throwable th) {
            logInfo("Exception in writeCrashToFile");
            th.printStackTrace();
        }
    }

    /* renamed from: ap */
    public static void clearSaveDirectory() {
        if (!isSandboxModeStatic || isPausedStatic2) {
            return;
        }
        if (gameModeUtilities != null) {
            getScaledValue("setupANRWatchDog: activeANRWatchDog!=null");
            return;
        }
        gameModeUtilities = new com.corrodinggames.rts.gameFramework.utility.d(4000);
        gameModeUtilities.a(new com.corrodinggames.rts.gameFramework.utility.e() { // from class: com.corrodinggames.rts.gameFramework.l.4
            @Override // com.corrodinggames.rts.gameFramework.utility.e
            public void a(com.corrodinggames.rts.gameFramework.utility.a aVar) throws InterruptedException, IOException {
                if (GameEngine.isGameModeBeta) {
                    GameEngine.getScaledValue("activeANRWatchDog: ANR already detected");
                }
                GameEngine.isGameModeBeta = true;
                GameEngine.getScaledValue("activeANRWatchDog: ANR detected");
                String strHandleException = GameEngine.handleException(aVar);
                MasterServerClient.sendErrorReportAsync("detectedANR", strHandleException);
                try {
                    Thread.sleep(400L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(GameSaver.a("lastFreeze", VariableScope.nullOrMissingString, true));
                    PrintStream printStream = new PrintStream(fileOutputStream);
                    printStream.print(strHandleException);
                    printStream.close();
                    fileOutputStream.close();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        });
        gameModeUtilities.start();
        getScaledValue("setupANRWatchDog: running");
    }

    /* renamed from: aq */
    public static void clearTempDirectory() {
        if (gameModeFlags == null && isPCVersion()) {
            gameModeFlags = new byte[2500000];
            gameModeFlags[0] = 2;
            gameModeFlags[gameModeFlags.length - 1] = 5;
        }
        if (isPausedStatic) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = Thread.currentThread().getUncaughtExceptionHandler();
            if (!(uncaughtExceptionHandler instanceof i)) {
                Thread.currentThread().setUncaughtExceptionHandler(new i(uncaughtExceptionHandler));
                return;
            }
            return;
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (!(defaultUncaughtExceptionHandler instanceof i)) {
            Thread.setDefaultUncaughtExceptionHandler(new i(defaultUncaughtExceptionHandler));
        }
    }

    /* renamed from: ar */
    public boolean isNetworkServer() {
        return true;
    }

    /* renamed from: as */
    public boolean isPaused() {
        return true;
    }

    public static void n(String str) {
        GameEngine gameEngine = getInstance();
        if (gameEngine != null) {
            gameModeDebug++;
            if (gameModeDebug < 1000) {
                getScaledValue("reportProblem: " + str);
            }
            if (gameModeDebug < 10) {
                gameEngine.runOnMainThread(str, 1);
            }
        }
    }

    /* renamed from: at */
    public static boolean isDesktopVersion() {
        return !isPausedStatic2;
    }

    /* renamed from: au */
    public static boolean isAndroidVersion() {
        return !isAndroidVersionStatic2 || isDebugVersionStatic2;
    }

    /* renamed from: av */
    public static boolean isPCVersion() {
        return isAndroidVersionStatic2 && !isDebugVersionStatic2;
    }

    /* renamed from: aw */
    public static boolean isIOSVersion() {
        return isAndroidVersionStatic2 && !isDebugVersionStatic2;
    }

    /* renamed from: ax */
    public static boolean isDebugVersion() {
        return isPausedStatic2 && !isAndroidVersionStatic2;
    }

    /* renamed from: ay */
    public boolean isSandboxMode() {
        return this.networkEngine.B || this.replayEngine.j();
    }

    /* renamed from: a */
    public void updateUnitPosition(BaseUnit baseUnit, float f) {
        this.minimap.ping((int) baseUnit.posX, (int) baseUnit.posY, f, baseUnit);
        this.gameUI.warLogDisplay.c(baseUnit);
    }

    /* renamed from: az */
    public static boolean isGameBeta() {
        GameEngine gameEngine = getInstance();
        if (gameEngine != null && gameEngine.settingsEngine.areTeamShadersEnabled && (gameEngine.settingsEngine.isNewRenderEnabled || !isDesktopVersion())) {
            return true;
        }
        return isGameMinimizedStatic2;
    }

    /* renamed from: aA */
    public static boolean isDemoVersion() {
        GameEngine gameEngine = getInstance();
        if (gameEngine != null && gameEngine.settingsEngine.isShaderEffectsEnabled && (gameEngine.settingsEngine.isNewRenderEnabled || !isDesktopVersion())) {
            return true;
        }
        return isGamePausedStatic2;
    }

    /* renamed from: aB */
    public static boolean showMainMenu() {
        GameEngine gameEngine = getInstance();
        if (gameEngine != null && gameEngine.settingsEngine.isShaderEffectsEnabled && (gameEngine.settingsEngine.isNewRenderEnabled || !isDesktopVersion())) {
            return true;
        }
        return isGamePausedStatic2;
    }

    /* renamed from: aC */
    public static void isGameStarted() {
        System.out.println("Free memory (bytes): " + Runtime.getRuntime().freeMemory());
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        System.out.println("Maximum memory (bytes): " + (jMaxMemory == Long.MAX_VALUE ? "no limit" : Long.valueOf(jMaxMemory)));
        System.out.println("Total memory (bytes): " + Runtime.getRuntime().totalMemory());
    }

    /* renamed from: aD */
    public Context clearGameState() {
        return this.saveGameName;
    }

    /* renamed from: f */
    public static void addUIMessage(String str, String str2) {
        GameEngine gameEngine = getInstance();
        if (gameEngine == null) {
            return;
        }
        if (gameEngine.gameUI != null && gameEngine.gameUI.messageManager != null) {
            gameEngine.gameUI.messageManager.addMessage(str, str2);
        } else {
            getGameContext("addMessage: interfaceEngine/messageInterface==null");
        }
    }

    /* renamed from: a */
    public static void runOnGameThread(AssetType assetType, Throwable th) {
        gameModeRules = null;
        logInfo("reportCaughtOutOfMemory:" + gameModeAI);
        if (gameModeAI != null) {
            return;
        }
        gameModeAI = assetType;
        if (th != null) {
            printStackTrace(th);
        }
        isGameStarted();
    }

    /* renamed from: c */
    public static void printStackTrace(Throwable th) {
        try {
            th.printStackTrace();
        } catch (Throwable th2) {
            logInfo("Failed to print stacktrace");
        }
    }

    /* renamed from: aE */
    public void getTeamCount() {
        if (gameModeMultiplayer && !gameModeSinglePlayer) {
            gameModeSinglePlayer = true;
            String str = "Warning game has less than 5mb of free space remaining. A larger battle might cause a crash. ";
            int activeModCount = this.modManager.getActiveModCount();
            if (activeModCount > 1) {
                str = str + "This is often caused by large mods, you currently have: " + activeModCount + " mods loaded. ";
            }
            showDialog("Warning: Low memory detected", str);
        }
        if (!gameModeNetwork && gameModeAI != null) {
            logInfo("Showing out of memory message");
            gameModeNetwork = true;
            String str2 = "trying to load data";
            if (gameModeAI == AssetType.gameImage) {
                str2 = "trying to load game textures";
            } else if (gameModeAI == AssetType.gameImageCreate) {
                str2 = "trying to create a texture";
            } else if (gameModeAI == AssetType.gameImageColor) {
                str2 = "trying to colour new texture";
            } else if (gameModeAI == AssetType.gameImageFogBuffer) {
                str2 = "trying to create texture buffer for on-screen fog fading";
            } else if (gameModeAI == AssetType.gameFont) {
                str2 = "trying to create game fonts";
            } else if (gameModeAI == AssetType.gameSound) {
                str2 = "trying to load game sounds";
            } else if (gameModeAI == AssetType.uiImage) {
                str2 = "trying to load UI textures";
            }
            String str3 = "The game ran out of memory " + str2 + ". ";
            int activeModCount2 = this.modManager.getActiveModCount();
            if (activeModCount2 > 1) {
                str3 = str3 + "This is often caused by large mods, you currently have: " + activeModCount2 + " mods. ";
            }
            if (isPCVersion() && !GameLogic.isCheatingEnabled) {
                str3 = str3 + "You are also using the 32 bit version, switching to the 64 bit version might help. ";
            }
            showDialog("Warning: Out Of Memory", str3);
        }
    }

    /* renamed from: aF */
    public void getUnitCount() {
        try {
            byte[] bArr = new byte[5000000];
            bArr[0] = this.gameModeDifficulty;
            this.gameModeType = bArr[1];
        } catch (OutOfMemoryError e) {
            System.gc();
            logInfo("Low memory detected");
            e.printStackTrace();
            gameModeMultiplayer = true;
        }
    }

    /* renamed from: a */
    public void isPositionInBounds(Runnable runnable) {
        this.gameModeTimer2.a(runnable);
    }

    /* renamed from: a */
    public final boolean handleNetworkPacket(float f, float f2, float f3) {
        return this.cameraFollowMode.a < f + f3 && f - f3 < this.cameraFollowMode.c && this.cameraFollowMode.b < f2 + f3 && f2 - f3 < this.cameraFollowMode.d;
    }

    /* renamed from: o */
    public static boolean getTeamColorPlayerWithAlpha2(String str) {
        if (platformName == null) {
            return false;
        }
        return platformName.contains(str);
    }

    /* renamed from: p */
    public static void canStartNewGame(String str) {
        NetworkEngine networkEngine = getInstance().networkEngine;
        String str2 = VariableScope.nullOrMissingString + str;
        getScaledValue(str2);
        printStackTrace();
        gameModeCounter++;
        if (gameModeCounter < 10 && networkEngine != null) {
            networkEngine.m(str2);
        }
    }

    /* renamed from: a */
    public void setupTeamStats(StatType statType, StatGroup statGroup) {
        this.teamStats = new TeamStats(statType, statGroup);
        this.teamStats.rebuild();
    }
}
