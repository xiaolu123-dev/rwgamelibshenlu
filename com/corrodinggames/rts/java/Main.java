package com.corrodinggames.rts.java;

import android.content.ServerContext;
import android.graphics.Point;
import android.os.Looper;
import com.corrodinggames.librocket.GameMainManager;
import com.corrodinggames.librocket.scripts.ScriptEngine;
import com.corrodinggames.rts.a.DebugSocketServer;
import com.corrodinggames.rts.appFramework.MultiplayerBattleroomActivity;
import com.corrodinggames.rts.game.GameLogic;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.MissionEngine;
import com.corrodinggames.rts.gameFramework.MusicManager;
import com.corrodinggames.rts.gameFramework.PerformanceProfiler;
import com.corrodinggames.rts.gameFramework.ac;
import com.corrodinggames.rts.gameFramework.audio.NullSound;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.av;
import com.corrodinggames.rts.gameFramework.j.MasterServerClient;
import com.corrodinggames.rts.gameFramework.j.NetworkCallbacks;
import com.corrodinggames.rts.gameFramework.j.NetworkConnection;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.j.PasswordHandler;
import com.corrodinggames.rts.gameFramework.m.SoftwareGraphicsInterface;
import com.corrodinggames.rts.gameFramework.o.DisabledSteamEngine;
import com.corrodinggames.rts.gameFramework.utility.aj;
import com.corrodinggames.rts.java.audio.lwjgl.OpenALAudio;
import com.corrodinggames.rts.java.b.CommonGuiEngine;
import com.corrodinggames.rts.java.c.JavaSteamEngine;
import com.corrodinggames.rts.java.d.SlickLibRocketManager;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.Locale;
import java.util.concurrent.Semaphore;
import org.lwjgl.Sys;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import org.newdawn.slick.Input;
import org.newdawn.slick.ScalableGame;
import org.newdawn.slick.SlickException;
import org.newdawn.slick.opengl.renderer.Renderer;
import org.newdawn.slick.opengl.renderer.VBORenderer;

/* loaded from: game-lib.jar:com/corrodinggames/rts/java/Main.class */
public class Main extends NetworkCallbacks {
    public static boolean a = false;
    public static boolean b = true;
    public static String c = "Rusted Warfare";
    public HeadlessGameView d;
    public NetworkEngine h;
    CommonGuiEngine i;
    public SlickGameHandler j;
    SlickGameContainer k;
    String[] l;
    static Main m;
    int n;
    SlickLibRocketManager p;
    Thread r;
    public boolean u;
    public int v;
    public String e = "#28";
    aj f = new aj();
    boolean g = true;
    long o = System.nanoTime();
    MissionEngine q = new JavaMissionEngine(this);
    boolean s = true;
    Object t = new Object();

    public static void main(String[] strArr) throws InterruptedException {
        m = new Main();
        m.a(strArr);
        new Runnable() { // from class: com.corrodinggames.rts.java.Main.1
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                Main.m.f();
            }
        };
    }

    public static void a(String str) {
        GameEngine.logInfo(str);
    }

    public void f() throws InterruptedException {
        com.corrodinggames.rts.gameFramework.utility.l lVar = new com.corrodinggames.rts.gameFramework.utility.l(new InputStreamReader(System.in));
        while (this.g) {
            try {
                String strA = lVar.a();
                if (strA == null) {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                } else {
                    a((NetworkConnection) null, "ADMIN", strA, true);
                }
            } catch (IOException e2) {
                if (this.n < 3) {
                    GameEngine.logInfo("Error while reading stdin: " + e2.toString());
                    this.n++;
                    if (this.n == 3) {
                        GameEngine.logInfo("Too many stdin errors, ignoring");
                    }
                }
                try {
                    Thread.sleep(700L);
                } catch (InterruptedException e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public void g() throws InterruptedException {
        final Semaphore semaphore = new Semaphore(0);
        Thread thread = new Thread(new Runnable() { // from class: com.corrodinggames.rts.java.Main.2
            @Override // java.lang.Runnable
            public void run() {
                GameEngine.clearTempDirectory();
                Looper.a();
                semaphore.release(1);
                Looper.c();
            }
        });
        thread.setDaemon(true);
        thread.start();
        try {
            semaphore.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public synchronized void a(String[] strArr) throws InterruptedException {
        float height;
        float width;
        this.l = strArr;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        Integer numValueOf = null;
        Integer numValueOf2 = null;
        GameEngine.logInfo("Reading args");
        String str = null;
        String str2 = null;
        int i = 0;
        while (i < strArr.length) {
            String lowerCase = strArr[i].trim().toLowerCase(Locale.ENGLISH);
            if (str != null) {
                if (str.equals("+connect_lobby")) {
                    a("connect lobby:" + lowerCase);
                    GameEngine.buildVersion = lowerCase;
                    str = null;
                } else if (str.equals("-width")) {
                    numValueOf = Integer.valueOf(Integer.parseInt(lowerCase));
                    str = null;
                } else if (str.equals("-height")) {
                    numValueOf2 = Integer.valueOf(Integer.parseInt(lowerCase));
                    str = null;
                } else {
                    a("Unknown two_part_arg: " + str);
                    str = null;
                }
            } else if (lowerCase.equals("-debug")) {
                i++;
                if (i >= strArr.length) {
                    a("-debug requires parameters");
                    System.exit(1);
                }
                String str3 = strArr[i];
                DebugSocketServer.start(Integer.parseInt(str3.split(":")[0]), str3.split(":")[1]);
            } else if (lowerCase.equals("-debugscript")) {
                i++;
                if (i >= strArr.length) {
                    a("-debugscript requires parameters");
                    System.exit(1);
                }
                DebugSocketServer.addScriptToRun(strArr[i]);
            } else if (lowerCase.equals("-log")) {
                i++;
                if (i >= strArr.length) {
                    a("-log requires parameters");
                    System.exit(1);
                }
                String str4 = strArr[i];
                try {
                    PrintStream printStream = new PrintStream(str4);
                    System.setOut(printStream);
                    System.setErr(printStream);
                    GameEngine.logInfo("File logging started");
                } catch (FileNotFoundException e) {
                    GameEngine.setTeamChat("Cannot open log file:" + str4);
                    e.printStackTrace();
                }
            } else if (!lowerCase.equals("-nologfile")) {
                if (lowerCase.equals("-lang")) {
                    i++;
                    if (i >= strArr.length) {
                        a("-lang requires parameters");
                        System.exit(1);
                    }
                    com.corrodinggames.rts.gameFramework.local.Locale.overrideLanguageCode = strArr[i];
                } else if (lowerCase.equals("-logcolor")) {
                    GameEngine.isPCVersionStatic = true;
                } else if (lowerCase.equals("-nodisplay")) {
                    z = true;
                } else if (lowerCase.equals("-canvasgl")) {
                    GameEngine.isGameStartedStatic = true;
                } else if (lowerCase.equals("-replay_debug")) {
                    GameEngine.isIOSVersionStatic = true;
                } else if (lowerCase.equals("-nopreferipv4")) {
                    z4 = true;
                } else if (lowerCase.equals("-noresources")) {
                    GameEngine.isNetworkServerStatic = true;
                } else if (lowerCase.equals("-nosound")) {
                    z2 = true;
                } else if (lowerCase.equals("-nomusic")) {
                    z3 = true;
                } else if (lowerCase.equals("-safemode")) {
                    GameEngine.isGamePausedOrMinimizedStatic2 = true;
                } else if (lowerCase.equals("-extrasafemode")) {
                    GameEngine.isNetworkGameActiveStatic2 = true;
                } else if (lowerCase.equals("-disable_vbos")) {
                    z7 = true;
                } else if (lowerCase.equals("-disable_atlas")) {
                    GameEngine.isDemoVersionStatic = true;
                } else if (lowerCase.equals("-force_vbos")) {
                    z8 = true;
                } else if (lowerCase.equals("-allowsoftwarerender")) {
                    z5 = true;
                } else if (lowerCase.equals("-fullscreen")) {
                    z6 = true;
                } else if (lowerCase.equals("-nobackground")) {
                    GameEngine.isAndroidVersionStatic = true;
                } else if (lowerCase.equals("-nomods")) {
                    GameEngine.isInGameOrLobbyStatic = true;
                } else if (lowerCase.equals("-printunits")) {
                    GameEngine.isGamePausedStatic = true;
                } else if (lowerCase.equals("-outputunitimages")) {
                    GameEngine.isGameMinimizedStatic = true;
                } else if (lowerCase.equals("-oldreplays")) {
                    GameEngine.isGamePausedOrMinimizedStatic = true;
                } else if (lowerCase.equals("-teamshaders")) {
                    GameEngine.isGameMinimizedStatic2 = true;
                } else if (lowerCase.equals("-noteamshaders")) {
                    GameEngine.isGameMinimizedStatic2 = false;
                } else if (lowerCase.equals("-devdebug")) {
                    i++;
                    if (i >= strArr.length) {
                        a("-debugscript requires parameters");
                        System.exit(1);
                    }
                    GameEngine.platformName = strArr[i];
                } else if (lowerCase.equals("-postprocessing")) {
                    GameEngine.isGamePausedStatic2 = true;
                } else if (lowerCase.equals("-nopostprocessing")) {
                    GameEngine.isGamePausedStatic2 = false;
                } else if (lowerCase.equals("-disabletextureread")) {
                    SlickTexture.F = false;
                } else if (lowerCase.equals("-sandbox")) {
                    GameEngine.isNetworkConnectedStatic = true;
                } else if (lowerCase.equals("-steam")) {
                    GameEngine.isNetworkGameActiveStatic = true;
                } else if (lowerCase.equals("-width") || lowerCase.equals("-height")) {
                    str = lowerCase;
                } else if (lowerCase.startsWith("+")) {
                    if (lowerCase.equals("+connect_lobby")) {
                        str = lowerCase;
                    } else {
                        a("Unknown steam option: " + lowerCase);
                    }
                } else if (lowerCase.trim().length() != 0) {
                    a("Unknown option: " + lowerCase);
                    str2 = "Unknown option: " + lowerCase;
                }
            }
            i++;
        }
        GameEngine.logInfo("Game arguments:");
        for (String str5 : strArr) {
            a("arg: " + str5.trim().toLowerCase(Locale.ENGLISH));
        }
        if (str2 != null) {
            if (GameEngine.isNetworkGameActiveStatic) {
                a("Unknown options but running anyway due to being in steam");
            } else {
                a("Exiting due to unknown option: " + str2);
                System.exit(1);
            }
        }
        GameEngine.isPausedStatic2 = true;
        GameEngine.clearTempDirectory();
        String property = System.getProperty("os.name");
        GameEngine.logInfo("OS name: " + property);
        GameEngine.logInfo("OS version: " + System.getProperty("os.version"));
        GameEngine.logInfo("LWJGL version: " + Sys.getVersion());
        GameEngine.logInfo("Build Number: " + this.e);
        GameEngine.logInfo("Game Version: 1.15");
        GameEngine.logInfo("Game Code: 176");
        GameLogic.isCheatingEnabled = Sys.is64Bit();
        GameEngine.logInfo("Is 64bit: " + GameLogic.isCheatingEnabled);
        GameEngine.logInfo("JVM maxMemory:" + Runtime.getRuntime().maxMemory());
        GameEngine.logInfo("JVM totalMemory:" + Runtime.getRuntime().totalMemory());
        GameEngine.logInfo("JVM freeMemory:" + Runtime.getRuntime().freeMemory());
        if (property != null && property.toLowerCase().contains("mac os")) {
            GameLogic.isSandboxEnabled = true;
        }
        if (z4) {
            GameEngine.logInfo("Skipping preferIPv4Stack=true");
        } else {
            System.setProperty("java.net.preferIPv4Stack", "true");
        }
        if (GameEngine.isNetworkGameActiveStatic) {
            DisabledSteamEngine.a = new JavaSteamEngine();
            GameEngine.logInfo("Early steam init");
            DisabledSteamEngine.a().b();
            GameEngine.logInfo("Early steam init done.");
        } else {
            GameEngine.logInfo("steam not requested");
        }
        g();
        String str6 = c;
        if (z) {
            str6 = VariableScope.nullOrMissingString;
        }
        Input.disableControllers();
        if (a) {
            Renderer.setRenderer(2);
        }
        if (!z8 && GameLogic.isSandboxEnabled) {
            GameEngine.logInfo("Disabling vbo on mac (without force option)");
            z7 = true;
        }
        if (z7) {
            GameEngine.logInfo("disable_vbos requested");
            VBORenderer vBORenderer = Renderer.get();
            if (vBORenderer instanceof VBORenderer) {
                vBORenderer.disableVBOs();
            } else {
                GameEngine.logInfo("Failed to disable VBOs, wrong class");
            }
        }
        SlickGraphicsEngine.c();
        this.j = new SlickGameHandler(str6);
        this.j.b = this;
        this.j.i = z;
        this.j.j = z2;
        this.j.k = z3;
        if (z) {
            GameEngine.setTeamChat("Skipping display mode call");
            height = 800.0f;
            width = 600.0f;
        } else {
            try {
                DisplayMode displayMode = Display.getDisplayMode();
                height = displayMode.getHeight();
                width = displayMode.getWidth();
            } catch (Exception e2) {
                GameEngine.setTeamChat("Failed to get display mode, defaulting to min size");
                e2.printStackTrace();
                height = 800.0f;
                width = 600.0f;
            }
        }
        GameEngine.logInfo("screenHeight:" + height);
        GameEngine.logInfo("screenWidth:" + width);
        int iIntValue = 1000;
        int iIntValue2 = 733;
        if (height > 800.0f) {
            iIntValue = 1000;
            iIntValue2 = 800;
        }
        if (height > 900.0f) {
            iIntValue = 1600;
            iIntValue2 = 900;
        }
        if (z) {
            iIntValue = 10;
            iIntValue2 = 10;
        }
        if (numValueOf != null) {
            GameEngine.logInfo("Overriding width to:" + numValueOf);
            iIntValue = numValueOf.intValue();
        }
        if (numValueOf2 != null) {
            GameEngine.logInfo("Overriding height to:" + numValueOf2);
            iIntValue2 = numValueOf2.intValue();
        }
        if (z5) {
            GameEngine.logInfo("allowSoftwareOpenGL is now on");
            System.setProperty("org.lwjgl.opengl.Display.allowSoftwareOpenGL", "true");
        }
        this.j.l = false;
        boolean z9 = z6;
        try {
            if (this.j.l) {
                this.j.a(iIntValue * 2, iIntValue2 * 2);
                this.k = new SlickGameContainer(new ScalableGame(this.j, iIntValue, iIntValue2), iIntValue, iIntValue2, z9);
            } else {
                this.k = new SlickGameContainer(this.j, iIntValue, iIntValue2, z9);
            }
            this.j.c = this.k;
            Display.setResizable(true);
            this.r = new Thread(new GameStartupRunnable(this));
            this.r.setDaemon(false);
            this.r.start();
        } catch (SlickException e3) {
            throw new RuntimeException((Throwable) e3);
        }
    }

    public void b(String str) {
        this.q.a(str, true);
    }

    public synchronized void h() {
        b("displayModes");
        b("starting controllers");
        this.o = System.nanoTime();
        GameEngine.isPausedStatic2 = true;
        GameEngine.isSandboxModeStatic2 = true;
        if (!GameEngine.isNetworkServerStatic) {
            if (GameEngine.isGameStartedStatic) {
                GameEngine.isIOSVersionStatic2 = true;
                GameEngine.isAndroidVersionStatic2 = true;
                GameEngine.gameEngineClass = SoftwareGraphicsInterface.class;
            } else {
                GameEngine.isIOSVersionStatic2 = true;
                GameEngine.isAndroidVersionStatic2 = true;
                GameEngine.gameEngineClass = SlickGraphicsEngine.class;
            }
        }
        if (this.j != null && !this.j.j) {
            OpenALAudio openALAudio = new OpenALAudio(20, 9, 512);
            GameEngine.logInfo("openALAudio hasDevice:" + openALAudio.hasDevice());
            SoundEngine.soundFactory = new OpenALSoundFactory(openALAudio);
            if (this.j.k) {
                GameEngine.logInfo("Music disabled");
                MusicManager.musicFactory = new av();
            } else {
                MusicManager.musicFactory = new OpenALMusicFactory(openALAudio);
            }
        } else {
            GameEngine.getScaledValue("Disabling sound with NullSoundFactory");
            SoundEngine.soundFactory = new NullSound();
            MusicManager.musicFactory = new av();
        }
        MasterServerClient.httpClientManager = new JavaHttpClientManager();
        ac.b = new JavaInputHandler();
        long jA = PerformanceProfiler.a();
        b("loading libRocket");
        GameEngine.logInfo("start libRocket setup");
        this.d = new HeadlessGameView();
        this.i = CommonGuiEngine.p();
        this.i.f = this;
        this.p = new SlickLibRocketManager();
        this.i.init(this.p, this.d);
        this.p.debug = false;
        this.p.setup();
        b("libRocket - fonts");
        this.p.loadFont("font/Delicious-Roman.otf");
        this.p.loadFont("font/Delicious-Italic.otf");
        this.p.loadFont("font/Delicious-Bold.otf");
        this.p.loadFont("font/Delicious-BoldItalic.otf");
        this.p.loadFont("font/Roboto-Regular.ttf");
        this.p.loadFont("font/Roboto-Bold.ttf");
        GameEngine.logInfo("NotoSansCJKsc start");
        this.p.loadFont("font/NotoSansCJKsc-Regular.otf", "notoSans");
        this.p.loadFont("font/DroidSansFallback.ttf", "fallback");
        GameEngine.logInfo("NotoSansCJKsc end");
        this.i.setGamePaused2();
        GameEngine.logInfo("end libRocket setup");
        b("GuiEngine");
        PerformanceProfiler.a("libRocket setup took:", jA);
        GameEngine.gameEngineVersion = this.e;
        ServerContext serverContext = new ServerContext();
        b("GameEngine");
        GameEngine.screenSize = new Point(this.j.a.getWidth(), this.j.a.getHeight());
        GameEngine cameraPosition = GameEngine.setCameraPosition(serverContext, this.q);
        b("GameEngine ready");
        GameEngine.logInfo("version: " + cameraPosition.getTeamColorPlayerWithAlpha8() + " " + cameraPosition.isPositionValid(false) + ":" + this.e);
        this.i.showMainMenu();
        DebugSocketServer.runPendingScripts();
        this.h = cameraPosition.networkEngine;
        cameraPosition.settingsEngine.shouldShowZoomButton = false;
        cameraPosition.settingsEngine.shouldShowUnitGroups = false;
        this.j.a(this.d);
        this.j.a(1000, 800);
        long jNanoTime = System.nanoTime();
        GameEngine.logInfo("-----------------------------");
        GameEngine.logInfo("----- Game init finished in:" + ((jNanoTime - this.o) / 1000000.0d) + " ms");
        cameraPosition.networkEngine.callbacks = this;
        cameraPosition.networkEngine.playerName = "unset";
        if (!GameEngine.isAndroidVersionStatic) {
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public void b() {
        this.f.a(new Runnable() { // from class: com.corrodinggames.rts.java.Main.3
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                GameEngine gameEngine = GameEngine.getInstance();
                GameEngine.logInfo("got startGameEvent..");
                MultiplayerBattleroomActivity.setupGame();
                if (gameEngine.tileMap == null || !gameEngine.tileMap.isCursorActive) {
                    GameEngine.logInfo("Not starting multiplayer game because map failed to load");
                    gameEngine.networkEngine.af();
                    return;
                }
                gameEngine.networkEngine.bd = true;
                gameEngine.reloadMap = false;
                gameEngine.gameStarted = false;
                Main.this.i.showAbout(false);
                GameMainManager.getInstance().resumeGame();
                Main.this.p.getActiveDocument();
                if (Main.this.p.scriptEngine != null) {
                    Main.this.p.scriptEngine.getRoot().resumeNonMenu();
                } else {
                    GameEngine.logInfo("startGameEvent: scriptEngine==null");
                    GameEngine.printStackTrace();
                }
            }
        });
    }

    public void a(float f) {
        this.f.a();
    }

    public void a(boolean z) throws InterruptedException {
        this.g = false;
        GameEngine gameEngine = GameEngine.getInstance();
        if (!z) {
            gameEngine.networkEngine.u();
        } else {
            gameEngine.networkEngine.b("shutdownServer");
        }
        try {
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.exit(0);
        } catch (SecurityException e2) {
            e2.printStackTrace();
        }
    }

    Main() {
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public synchronized boolean a(NetworkConnection networkConnection, String str, String str2) {
        return true;
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public synchronized void b(NetworkConnection networkConnection, String str, String str2) {
        a(networkConnection, str, str2, false);
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public void c() {
        ScriptEngine scriptEngine;
        if (!GameEngine.getInstance().networkEngine.gameHasBeenStarted && (scriptEngine = ScriptEngine.getInstance()) != null) {
            scriptEngine.addScriptToQueueIfNotAlreadyQueued("mp.refreshUI()");
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public synchronized void a(final int i, final String str, final String str2, final NetworkConnection networkConnection) {
        if (this.p != null && this.p.scriptEngine != null) {
            this.p.scriptEngine.addRunnableToQueue(new Runnable() { // from class: com.corrodinggames.rts.java.Main.4
                @Override // java.lang.Runnable
                public void run() {
                    Main.this.p.scriptEngine.getRoot().receiveChatMessage(i, str, str2, networkConnection);
                }
            });
        } else {
            GameEngine.printStackTrace();
        }
    }

    public synchronized void a(NetworkConnection networkConnection, String str, String str2, boolean z) {
        if (!z) {
            a(str + ": " + str2);
        }
        if (this.s) {
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public String a(NetworkConnection networkConnection, String str) {
        return null;
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public synchronized void c(NetworkConnection networkConnection, String str, String str2) {
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public synchronized void b(NetworkConnection networkConnection, String str) {
    }

    public void i() {
        GameEngine.getInstance();
        this.j.g();
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public void d() {
        GameMainManager.getInstance().closeBattleroomIfOpen();
    }

    @Override // com.corrodinggames.rts.gameFramework.j.NetworkCallbacks
    public void a(PasswordHandler passwordHandler) {
        GameMainManager.getInstance().showPasswordPrompt(passwordHandler);
    }
}
