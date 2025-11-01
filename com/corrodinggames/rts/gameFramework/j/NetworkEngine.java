package com.corrodinggames.rts.gameFramework.j;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.DhcpInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.util.Log;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.appFramework.AppFrameworkUtils;
import com.corrodinggames.rts.appFramework.BaseActivity;
import com.corrodinggames.rts.appFramework.GameView;
import com.corrodinggames.rts.appFramework.LevelSelectActivity;
import com.corrodinggames.rts.appFramework.MultiplayerBattleroomActivity;
import com.corrodinggames.rts.appFramework.ServerListActivity;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.bd;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.Command;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.PerformanceProfiler;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.f.a.MenuDialog;
import com.corrodinggames.rts.gameFramework.f.a.UIEvent;
import com.corrodinggames.rts.gameFramework.f.a.UIEventHandler;
import com.corrodinggames.rts.gameFramework.i.ModInfo;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.net.NetworkConnection;
import com.corrodinggames.rts.gameFramework.o.DisabledSteamEngine;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ad */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ad.class */
public final class NetworkEngine {
    ArrayList f;
    public boolean g;
    public boolean i;
    public float j;
    public float k;
    public int m;
    public String n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean s;
    public String u;

    /* renamed from: y */
    public String playerName;
    private boolean bG;

    /* renamed from: z */
    public PlayerTeam localPlayerTeam;
    public boolean A;

    /* renamed from: C */
    public boolean isServer;
    public boolean D;
    public String E;
    public boolean G;

    /* renamed from: H */
    public boolean isProxyController;
    public Float K;
    public String L;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public String S;
    public boolean Y;
    public float Z;
    boolean aa;
    public float ab;
    public float ac;
    public boolean ad;
    public float ae;
    public boolean af;
    public boolean ag;
    public boolean aj;
    public boolean ak;
    public boolean al;
    public boolean an;
    public int ap;
    public int aq;
    public int ar;
    public static boolean as;
    long au;
    public boolean av;
    public GameInputStream aA;
    public GameInputStream aB;
    Thread aD;
    ConnectionAcceptor aE;
    Thread aF;
    ConnectionAcceptor aG;
    Timer aH;

    /* renamed from: aI */
    KeepAliveTimer keepAliveTimer;
    Thread aJ;

    /* renamed from: aK */
    UdpDiscoveryHandler udpDiscoveryHandler;
    boolean aO;
    String aS;
    public String aT;
    public Boolean aU;
    public Boolean aV;

    /* renamed from: aW */
    public boolean gameHasBeenStarted;
    public float ba;
    public boolean bb;
    public boolean bc;
    public boolean bd;
    public boolean be;
    public boolean bf;
    public String bg;
    public com.corrodinggames.rts.game.e bj;
    public com.corrodinggames.rts.game.e bk;
    float bn;
    float bo;
    int bp;
    int bq;

    /* renamed from: bs */
    public long totalBytesSent;

    /* renamed from: bt */
    public long totalBytesReceived;
    public boolean bx;
    static ArrayList bA;
    Timer bD;

    /* renamed from: bF */
    SocketConnector socketConnector;
    public static final boolean a = false;
    public static boolean b = true;
    public static boolean c = false;
    public static boolean r = true;

    /* renamed from: bE */
    public static PasswordHandler passwordHandler = new PasswordHandler();

    /* renamed from: d */
    public NetworkCallbacks callbacks = new NetworkCallbacks();
    public int h = 25;
    public boolean l = false;

    /* renamed from: t */
    public int udpPort = 5005;
    public boolean v = false;

    /* renamed from: w */
    public long nextUnitId = 1;
    public boolean x = false;
    private boolean bH = false;
    public volatile boolean B = false;
    public boolean F = false;
    public int I = 0;

    /* renamed from: bI */
    private volatile float currentStepRate = 1.0f;
    public volatile float J = 1.0f;

    /* renamed from: M */
    public ArrayList banList = new ArrayList();
    public int T = -1;
    public int U = -1;
    public int V = -1;
    public int W = Utility.getRandomIntInRange(1, 9000000);
    public int X = 0;

    /* renamed from: ah */
    public int lastSyncedTick = -1;
    public int ai = 300;

    /* renamed from: am */
    public GameStateChecksum stateChecksum = new GameStateChecksum();
    public boolean ao = true;
    float at = 0.0f;
    public int aw = 5;
    public int ax = 5;

    /* renamed from: ay */
    public GameRoomSettings roomSettings = new GameRoomSettings();
    public String az = null;

    /* renamed from: aC */
    public ChatLog chatLog = new ChatLog();

    /* renamed from: aM */
    public ConcurrentLinkedQueue sendQueue = new ConcurrentLinkedQueue();

    /* renamed from: aN */
    ConcurrentLinkedQueue recvQueue = new ConcurrentLinkedQueue();
    volatile int aP = 1;
    Object aQ = new Object();
    public boolean aX = false;
    boolean aY = false;
    boolean aZ = false;

    /* renamed from: bh */
    public String masterServerErrorMessage = null;

    /* renamed from: bi */
    public ConcurrentLinkedQueue discoveredServerList = new ConcurrentLinkedQueue();
    public final Object bl = new Object();
    public boolean bm = false;
    boolean br = false;
    boolean bu = false;

    /* renamed from: bv */
    public Socket socket = null;

    /* renamed from: bw */
    public String serverAddress = null;
    boolean by = false;
    boolean bz = false;
    boolean bB = false;
    final Object bC = new Object();
    public int e = GameEngine.getInstance().isPositionValid(true);

    /* renamed from: aR */
    String sessionToken = Utility.getRandomAlphanumericString(40);

    /* renamed from: aL */
    NetworkConnection localConnection = new NetworkConnection(this, null);

    /*  JADX ERROR: Failed to decode insn: 0x002C: MOVE_MULTI
        java.lang.ArrayIndexOutOfBoundsException: arraycopy: source index -1 out of bounds for object array[8]
        	at java.base/java.lang.System.arraycopy(Native Method)
        	at jadx.plugins.input.java.data.code.StackState.insert(StackState.java:52)
        	at jadx.plugins.input.java.data.code.CodeDecodeState.insert(CodeDecodeState.java:137)
        	at jadx.plugins.input.java.data.code.JavaInsnsRegister.dup2x1(JavaInsnsRegister.java:313)
        	at jadx.plugins.input.java.data.code.JavaInsnData.decode(JavaInsnData.java:46)
        	at jadx.core.dex.instructions.InsnDecoder.lambda$process$0(InsnDecoder.java:50)
        	at jadx.plugins.input.java.data.code.JavaCodeReader.visitInstructions(JavaCodeReader.java:85)
        	at jadx.core.dex.instructions.InsnDecoder.process(InsnDecoder.java:46)
        	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:158)
        	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:460)
        	at jadx.core.ProcessClass.process(ProcessClass.java:69)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:109)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:403)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:391)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:341)
        */
    public long y() {
        /*
            r8 = this;
            r0 = 0
            r9 = r0
            r0 = r9
            if (r0 == 0) goto L27
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = r0
            r1.<init>()
            java.lang.String r1 = "New id set:"
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = r8
            long r1 = r1.nextUnitId
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 1
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.corrodinggames.rts.gameFramework.GameEngine.logInfo(r0)
            com.corrodinggames.rts.gameFramework.GameEngine.printStackTrace()
            r0 = r8
            r1 = r0
            long r1 = r1.nextUnitId
            // decode failed: arraycopy: source index -1 out of bounds for object array[8]
            r2 = 1
            long r1 = r1 + r2
            r0.nextUnitId = r1
            r10 = r-1
            r-1 = r10
            r0 = 0
            int r-1 = (r-1 > r0 ? 1 : (r-1 == r0 ? 0 : -1))
            if (r-1 != 0) goto L42
            java.lang.String r-1 = "getNextUnitId: id==0"
            com.corrodinggames.rts.gameFramework.GameEngine.logInfo(r-1)
            com.corrodinggames.rts.gameFramework.GameEngine.printStackTrace()
            r-1 = r10
            return r-1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.j.NetworkEngine.y():long");
    }

    /* renamed from: a */
    public BanEntry setCurrentStepRate(NetworkConnection networkConnection) {
        String ipAddress = networkConnection.getIpAddress();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (ipAddress == null) {
            networkConnection.getRecentPingMs("Is banned: No target");
            return null;
        }
        synchronized (this.banList) {
            Iterator it = this.banList.iterator();
            while (it.hasNext()) {
                BanEntry banEntry = (BanEntry) it.next();
                if (ipAddress.equals(banEntry.a) && banEntry.b > jCurrentTimeMillis) {
                    return banEntry;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public boolean writeSyncHeader(NetworkConnection networkConnection, String str, int i) {
        if (networkConnection == null) {
            GameEngine.getScaledValue("Ban failed: No connection");
            return false;
        }
        String ipAddress = networkConnection.getIpAddress();
        if (ipAddress == null) {
            networkConnection.getRecentPingMs("Ban failed: No target");
            return false;
        }
        BanEntry banEntry = new BanEntry();
        banEntry.a = networkConnection.getIpAddress();
        banEntry.b = System.currentTimeMillis() + (i * 1000);
        banEntry.c = str;
        synchronized (this.banList) {
            applyProxyControl();
            this.banList.add(banEntry);
        }
        networkConnection.logInfo("Banned " + ipAddress + " for " + i + "s");
        return true;
    }

    /* renamed from: a */
    public void readSyncHeader() {
        synchronized (this.banList) {
            this.banList.clear();
        }
    }

    /* renamed from: b */
    public void applyProxyControl() {
        synchronized (this.banList) {
            int i = 0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = this.banList.iterator();
            while (it.hasNext()) {
                i++;
                boolean z = false;
                if (((BanEntry) it.next()).b < jCurrentTimeMillis) {
                    z = true;
                }
                if (i > 1000) {
                    z = true;
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: a */
    public String applyAIDifficultyOverride(String str) {
        String strReplace = str.trim().replace(" ", "_");
        this.playerName = strReplace;
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.playerName != null && !this.playerName.equals(gameEngine.settingsEngine.lastNetworkPlayerName)) {
            gameEngine.settingsEngine.lastNetworkPlayerName = this.playerName;
            gameEngine.settingsEngine.save();
        }
        return strReplace;
    }

    /* renamed from: a */
    public void applyChangedSetup(float f, String str) {
        if (f < 0.1d) {
            a("setCurrentStepRate:" + f + " is too small, source:" + str, true);
        } else {
            this.currentStepRate = f;
        }
    }

    /* renamed from: c */
    public float getDifficultyString() {
        return this.currentStepRate;
    }

    public void d() {
        this.lastSyncedTick = GameEngine.getInstance().currentTick;
        this.stateChecksum.b();
        this.an = false;
    }

    /* renamed from: a */
    public void getFogModeString(GameOutputStream gameOutputStream) throws IOException {
        GameEngine gameEngine = GameEngine.getInstance();
        gameOutputStream.writeByte(0);
        this.roomSettings.a(gameOutputStream);
        gameOutputStream.writeInt(gameEngine.currentTimeMillis);
        gameOutputStream.writeInt(gameEngine.lastTimeMillis);
    }

    public void a(GameInputStream gameInputStream) {
        GameEngine gameEngine = GameEngine.getInstance();
        gameInputStream.readByte();
        this.roomSettings.a(gameInputStream);
        gameEngine.currentTimeMillis = gameInputStream.readInt();
        gameEngine.lastTimeMillis = gameInputStream.readInt();
    }

    public GameRoomSettings e() {
        GameRoomSettings gameRoomSettingsC;
        if (this.isServer) {
            gameRoomSettingsC = this.roomSettings;
        } else if (this.isProxyController) {
            gameRoomSettingsC = this.roomSettings.clone();
        } else {
            gameRoomSettingsC = null;
            GameEngine.setKeyState("getChangeableSetup", "Clicked but not server or proxy controller");
        }
        return gameRoomSettingsC;
    }

    public void f() {
        if (this.F) {
            GameEngine.getInstance().settingsEngine.aiDifficulty = this.roomSettings.f;
        }
        if (!this.isServer && !this.F) {
            return;
        }
        if (this.gameHasBeenStarted) {
            GameEngine.getGameContext("updateAIDifficulty with gameHasBeenStarted=true");
        } else {
            for (int i = 0; i < PlayerTeam.TEAM_NEUTRAL; i++) {
                PlayerTeam playerTeamK = PlayerTeam.k(i);
                if (playerTeamK != null) {
                    a(playerTeamK);
                }
            }
        }
        aq();
    }

    public void a(PlayerTeam playerTeam) {
        if (playerTeam.isTeamSpectator) {
            playerTeam.c("aiDifficultyOverride=" + playerTeam.teamAIDifficultyOverride);
            if (playerTeam.teamAIDifficultyOverride != null) {
                playerTeam.teamPingTime = playerTeam.teamAIDifficultyOverride.intValue();
            } else {
                playerTeam.teamPingTime = this.roomSettings.f;
            }
        }
    }

    /* renamed from: b */
    public boolean getAIDifficultyString(PlayerTeam playerTeam) {
        boolean z = false;
        if (playerTeam.isTeamSpectator) {
            String str = "AI - " + b(playerTeam.getTeamColorId());
            if (!str.equals(playerTeam.teamName)) {
                playerTeam.teamName = str;
                z = true;
            }
        }
        return z;
    }

    public void a(GameRoomSettings gameRoomSettings) {
        if (this.isServer) {
            f();
            P();
            L();
            MultiplayerBattleroomActivity.updateUI();
            return;
        }
        if (this.isProxyController) {
            b(gameRoomSettings);
        } else {
            GameEngine.logInfo("applyChangedSetup but not server or proxy controller");
        }
    }

    private void b(GameRoomSettings gameRoomSettings) {
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.logInfo("applyProxyControl");
        GameRoomSettings gameRoomSettings2 = this.roomSettings;
        if (!gameRoomSettings2.b.equals(gameRoomSettings.b)) {
            gameEngine.networkEngine.k("-map '" + FileHelper.mapPath(LevelSelectActivity.getMapName(gameRoomSettings.b)) + "'");
        }
        if (gameRoomSettings2.e != gameRoomSettings.e) {
            gameEngine.networkEngine.k("-revealedmap " + (!gameRoomSettings.e ? "true" : "false"));
        }
        if (gameRoomSettings2.d != gameRoomSettings.d) {
            gameEngine.networkEngine.k("-fog " + gameEngine.networkEngine.a(gameRoomSettings.d));
        }
        if (gameRoomSettings2.c != gameRoomSettings.c) {
            gameEngine.networkEngine.k("-credits " + gameEngine.networkEngine.e(gameRoomSettings.c));
        }
        if (!Utility.isLessThan(gameRoomSettings2.h, gameRoomSettings.h)) {
            gameEngine.networkEngine.k("-income " + Utility.padString(gameRoomSettings.h, 1));
        }
        if (gameRoomSettings2.i != gameRoomSettings.i) {
            gameEngine.networkEngine.k("-nukes " + (!gameRoomSettings.i ? "true" : "false"));
        }
        if (gameRoomSettings2.f != gameRoomSettings.f) {
            gameEngine.networkEngine.k("-ai " + gameRoomSettings.f);
        }
        if (gameRoomSettings2.g != gameRoomSettings.g) {
            gameEngine.networkEngine.k("-startingunits " + gameRoomSettings.g);
        }
        if (gameRoomSettings2.l != gameRoomSettings.l) {
            gameEngine.networkEngine.k("-sharedControl " + (gameRoomSettings.l ? "true" : "false"));
        }
    }

    public String g() {
        if (this.roomSettings.d == 0) {
            return "No fog";
        }
        if (this.roomSettings.d == 1) {
            return "Basic fog";
        }
        if (this.roomSettings.d == 2) {
            return "Line of Sight";
        }
        return "Unknown";
    }

    public String a(int i) {
        if (i == 0) {
            return "off";
        }
        if (i == 1) {
            return "basic";
        }
        if (i == 2) {
            return "los";
        }
        return "Unknown";
    }

    public String b(int i) {
        return c(i);
    }

    public String c(int i) {
        if (i == -2) {
            return "Very Easy";
        }
        if (i == -1) {
            return "Easy";
        }
        if (i == 0) {
            return "Medium";
        }
        if (i == 1) {
            return "Hard";
        }
        if (i == 2) {
            return "Very Hard";
        }
        if (i == 3) {
            return "Impossible";
        }
        return "Unknown";
    }

    public String h() {
        return d(this.roomSettings.g);
    }

    public ArrayList i() {
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 4; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        arrayList.addAll(CustomUnitConfig.s());
        return arrayList;
    }

    public String d(int i) {
        if (i == 1) {
            return "Normal (1 builder)";
        }
        if (i == 2) {
            return "Small Army";
        }
        if (i == 3) {
            return "3 Engineers";
        }
        if (i == 4) {
            return "3 Engineers (No Command Center)";
        }
        if (i == 5) {
            return "Experimental Spider";
        }
        if (i == 9) {
            return "Custom";
        }
        CustomUnitConfig customUnitConfigC = CustomUnitConfig.c(i);
        if (customUnitConfigC != null) {
            return customUnitConfigC.getUnitName();
        }
        return "Unknown";
    }

    public String j() {
        if (this.roomSettings.c == 0) {
            return "Default ($" + k() + ")";
        }
        return "$" + k();
    }

    public final int k() {
        return e(this.roomSettings.c);
    }

    public int e(int i) {
        if (i == 0) {
            return 4000;
        }
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1000;
        }
        if (i == 3) {
            return 2000;
        }
        if (i == 4) {
            return 5000;
        }
        if (i == 5) {
            return 10000;
        }
        if (i == 6) {
            return 50000;
        }
        if (i == 7) {
            return 100000;
        }
        if (i == 8) {
            return 200000;
        }
        return 999;
    }

    public String l() {
        return FileHelper.mapPath(this.az);
    }

    public void m() {
        new com.corrodinggames.rts.gameFramework.utility.m();
        Utility.clampTo255(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_CONTENTS_MENU);
        MasterServerAuth.lerp(5.0f, 6.0f, 7.0f);
        PlatformHelper.a(5);
        this.bg = PlatformHelper.a();
        this.bf = true;
    }

    public boolean n() {
        return this.gameHasBeenStarted;
    }

    public boolean o() {
        return this.callbacks.e();
    }

    public synchronized void a(boolean z, String str, Boolean bool) {
        this.aV = Boolean.valueOf(z);
        this.aT = str;
        this.aU = bool;
        MultiplayerBattleroomActivity.updateUI();
    }

    void a(ServerInfo serverInfo) {
        Iterator it = this.discoveredServerList.iterator();
        while (it.hasNext()) {
            ServerInfo serverInfo2 = (ServerInfo) it.next();
            if (serverInfo2.isLanServer && serverInfo2.publicHost.equals(serverInfo.publicHost) && serverInfo2.port == serverInfo.port) {
                serverInfo2.firstSeenTimeMs = p();
            }
        }
        serverInfo.firstSeenTimeMs = p();
        this.discoveredServerList.add(serverInfo);
        ServerListActivity.refreshUI();
    }

    public long p() {
        return System.currentTimeMillis();
    }

    public NetworkEngine() {
        this.localConnection.allowLargeIncomingPackets = true;
        this.bj = new com.corrodinggames.rts.game.e(-3, false);
        this.bj.teamName = "SPECTATOR";
        this.bk = new com.corrodinggames.rts.game.e(-1, false);
        this.bk.teamName = "ADMIN";
    }

    public void q() {
        a(false);
    }

    public void r() {
        a(true);
    }

    public void s() {
        this.bH = false;
        this.bG = false;
        this.localPlayerTeam = null;
        this.p = false;
        this.totalBytesSent = System.currentTimeMillis();
        this.X = 0;
        this.I = 0;
        this.nextUnitId = 1L;
        applyChangedSetup(1.0f, "new");
        this.Z = 10.0f;
        this.N = false;
        this.Q = 10;
        this.R = 0;
        this.Y = false;
        this.aa = false;
        this.al = false;
        this.ak = false;
        this.ab = 0.0f;
        this.ac = 0.0f;
        this.ad = false;
        this.af = false;
        this.gameHasBeenStarted = false;
        this.aY = false;
        this.aZ = false;
        this.ba = 0.0f;
        this.aX = false;
        this.bb = false;
        this.bc = false;
        this.bd = false;
        this.be = false;
        this.ag = false;
        this.lastSyncedTick = -1;
        this.stateChecksum.a = 0L;
        this.br = false;
        this.stateChecksum.a();
        this.an = false;
        this.ao = true;
        this.ap = 0;
        this.aq = 0;
        this.ar = 0;
        this.at = 0.0f;
        this.bn = 0.0f;
        this.bo = 0.0f;
        this.bp = 0;
        this.bq = -1000;
        MasterServerAuth.minClientVersion = 55;
        MasterServerAuth.minServerVersion = 66;
    }

    public void a(boolean z) {
        this.B = false;
        this.isServer = false;
        this.f = null;
        this.F = false;
        this.D = false;
        this.E = null;
        this.x = false;
        this.isProxyController = false;
        this.G = false;
        this.av = false;
        this.A = false;
        s();
        this.S = null;
        this.m = 0;
        this.i = false;
        this.j = 0.0f;
        this.k = 0.0f;
        this.bz = false;
        this.aB = null;
        this.ax = GameEngine.getInstance().settingsEngine.teamUnitCapHostedGame;
        if (this.ax < 1) {
            this.ax = 1;
        }
        this.aw = this.ax;
        this.roomSettings.g = 1;
        this.roomSettings.h = 1.0f;
        this.roomSettings.i = false;
        this.roomSettings.j = false;
        this.roomSettings.l = false;
        this.roomSettings.c = 0;
        this.roomSettings.m = false;
        this.roomSettings.n = false;
        this.roomSettings.o = true;
        this.roomSettings.p = false;
        this.roomSettings.q = 0;
        readSyncHeader();
        this.chatLog.c();
        GameEngine.getInstance().gameUI.clearMessages();
        if ("<CHAT ONLY>".equals(this.roomSettings.b)) {
            GameEngine.logInfo("Chat only map selection - restarting");
            this.roomSettings.a();
        }
        if (!z) {
            PlayerTeam.staticInitTeamData();
        }
        CustomUnitConfigParser.b(this.o);
    }

    public void t() {
    }

    public synchronized void b(String str) throws InterruptedException {
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.logInfo("Disconnect: " + str);
        if (this.isServer) {
            ar();
            MasterServerClient.removeServerAsync();
            if (this.aE != null) {
                this.aE.b();
                try {
                    if (this.aD != null) {
                        this.aD.join();
                    }
                } catch (InterruptedException e) {
                }
                this.aE = null;
                this.aD = null;
            }
            if (this.aG != null) {
                this.aG.b();
                try {
                    if (this.aF != null) {
                        this.aF.join();
                    }
                } catch (InterruptedException e2) {
                }
                this.aG = null;
                this.aF = null;
            }
            if (this.aH != null) {
                this.aH.cancel();
                this.aH = null;
                this.keepAliveTimer = null;
            }
            if (this.udpDiscoveryHandler != null) {
                this.udpDiscoveryHandler.b();
                this.udpDiscoveryHandler = null;
                this.aJ = null;
            }
        }
        q(str);
        DisabledSteamEngine.a().j();
        synchronized (this.bl) {
            this.B = false;
            this.isServer = false;
            this.F = false;
            this.f = null;
            try {
                wait(50L);
            } catch (InterruptedException e3) {
                e3.printStackTrace();
            }
            this.gameHasBeenStarted = false;
            gameEngine.replayEngine.e();
            gameEngine.convertScreenToWorldX();
            am();
            this.bm = false;
            this.bl.notifyAll();
        }
    }

    public void u() {
        synchronized (this.bl) {
            if (this.B) {
                this.bm = true;
                try {
                    this.bl.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void b(NetworkConnection networkConnection) {
        this.sendQueue.remove(networkConnection);
    }

    private synchronized void ay() {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            if (((NetworkConnection) it.next()).disconnecting) {
                it.remove();
            }
        }
    }

    void a(byte[] bArr, NetworkConnection networkConnection) throws IOException {
        if (!GameEngine.isDebugVersion()) {
            Log.d("RustedWarfare", "Ignoring incoming resync tagged as debug only");
            return;
        }
        if (networkConnection.isDirectClient) {
            Log.d("RustedWarfare", "Ignoring desync client save, as past desync was already saved");
            return;
        }
        networkConnection.isDirectClient = true;
        Log.d("RustedWarfare", "Saving client save for debugging");
        File file = new File("desyncs/" + ("desync_" + Utility.formatDate("d MMM yyyy HH.mm.ss") + "_" + networkConnection.connectionId));
        file.getParentFile().mkdirs();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void v() {
        if (this.br) {
            return;
        }
        GameEngine.logInfo("Adding quick resync command");
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommand = gameEngine.commandController.createCommand();
        commandCreateCommand.team = PlayerTeam.TEAM_ALL;
        commandCreateCommand.isSystemAction = true;
        commandCreateCommand.systemActionType = 200;
        gameEngine.networkEngine.a(commandCreateCommand);
        this.br = true;
    }

    public void w() throws IOException {
        GameEngine gameEngine = GameEngine.getInstance();
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            gameEngine.gameSaver.a(gameOutputStream);
            try {
                gameOutputStream.flushAllBuffers();
            } catch (IOException e) {
                e.printStackTrace();
            }
            byte[] byteArray = gameOutputStream.toByteArray();
            gameOutputStream.close();
            if (this.isServer) {
                Iterator it = this.sendQueue.iterator();
                while (it.hasNext()) {
                    NetworkConnection networkConnection = (NetworkConnection) it.next();
                    if (networkConnection.isForwarded) {
                        networkConnection.isForwarded = false;
                        networkConnection.isDirectServer = false;
                        a(networkConnection, byteArray, this.l, false);
                    }
                }
            }
            GameEngine.logInfo("Loading quick resync save data (bytes:" + byteArray.length + ")");
            GameInputStream gameInputStream = new GameInputStream(byteArray);
            gameEngine.handleNetworkCallback("Game resync (quick)...", true);
            int i = gameEngine.currentTick;
            int i2 = gameEngine.lastTick;
            gameEngine.gameSaver.a(gameInputStream, true, true, true);
            gameEngine.currentTick = i;
            gameEngine.lastTick = i2;
            this.X = gameEngine.currentTick + 1;
            this.ag = false;
            this.lastSyncedTick = this.X + 1;
            this.stateChecksum.a = 0L;
            Iterator it2 = this.sendQueue.iterator();
            while (it2.hasNext()) {
                ((NetworkConnection) it2.next()).isDirectServer = false;
            }
            this.br = false;
            this.ar++;
            this.bn = 0.0f;
            this.bo = 0.0f;
            if (this.bp < 1) {
                this.bp++;
            }
            this.bq = gameEngine.currentTick;
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public synchronized void x() {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.isForwarded) {
                throw new RuntimeException("Player: " + networkConnection.getPlayerDisplayName() + " has complete desync");
            }
            if (networkConnection.isDirectServer) {
                throw new RuntimeException("Player: " + networkConnection.getPlayerDisplayName() + " has minor desync");
            }
            if (networkConnection.x == 0) {
                throw new RuntimeException("Player: " + networkConnection.getPlayerDisplayName() + " has no sync matches");
            }
        }
    }

    private synchronized void e(float f) {
        GameEngine.getInstance();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        this.bn += f;
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.isForwarded) {
                z = true;
            }
            if (networkConnection.isDirectServer) {
                if (this.g) {
                    GameEngine.logInfo("desync_count:" + networkConnection.y + " lastResyncTimer:" + this.bn);
                }
                if (networkConnection.y < 4 || this.bn > 3600.0f) {
                    z3 = true;
                }
            }
        }
        if (z3) {
            this.bo += f;
            if (c && this.bo > 5.0f) {
                z2 = true;
            }
            if (this.bp == 0) {
                if (this.bo > 60.0f) {
                    z2 = true;
                }
            } else if (this.bp == 1) {
                if (this.bo > 420.0f) {
                    z2 = true;
                }
            } else if (this.bp == 2) {
                if (this.bo > 3600.0f) {
                    z2 = true;
                }
            } else if (this.bp == 3 && this.bo > 14400.0f) {
                z2 = true;
            }
        }
        if (as && z2) {
            GameEngine.logInfo("disableDesyncFixing==true, running quick resync instead");
            z2 = false;
            z = true;
        }
        if (!z2 && z) {
            if (b) {
                v();
            } else {
                z2 = true;
            }
        }
        if (z2) {
            String str = VariableScope.nullOrMissingString;
            Iterator it2 = this.sendQueue.iterator();
            while (it2.hasNext()) {
                NetworkConnection networkConnection2 = (NetworkConnection) it2.next();
                if (networkConnection2.isForwarded || networkConnection2.isDirectServer) {
                    if (!str.equals(VariableScope.nullOrMissingString)) {
                        str = str + ", ";
                    }
                    str = str + networkConnection2.getPlayerDisplayName();
                }
            }
            j("Resyncing game for " + str + "...");
            az();
            a(this.l, false, true);
        }
    }

    private void az() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.bn = 0.0f;
        this.bo = 0.0f;
        this.bp++;
        this.bq = gameEngine.currentTick;
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            networkConnection.isForwarded = false;
            networkConnection.isDirectServer = false;
            networkConnection.x = 0;
        }
    }

    public void c(String str) {
        q(str);
    }

    private void q(String str) {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            ((NetworkConnection) it.next()).handleRemoteDisconnect(str);
        }
        this.sendQueue.clear();
        this.recvQueue.clear();
        this.aP = 1;
        this.aO = false;
    }

    public long z() {
        return this.nextUnitId;
    }

    public void a(long j) {
        this.nextUnitId = j;
    }

    public boolean a(boolean z, int i) {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.allowLargeIncomingPackets && networkConnection.isConnected() && !networkConnection.isRelayServer && !networkConnection.D) {
                if (z) {
                    j("Still waiting on: " + networkConnection.getPlayerDisplayName());
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    /* renamed from: A */
    public void setPlayerName() {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            networkConnection.C = false;
            networkConnection.D = false;
        }
    }

    /* renamed from: B */
    public int updatePlayerTeamNameForAI() {
        int i = 0;
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.allowLargeIncomingPackets && networkConnection.isConnected() && !networkConnection.isRelayServer) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: C */
    public int getCurrentStepRate() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.allowLargeIncomingPackets && networkConnection.isConnected() && !networkConnection.isRelayServer) {
                com.corrodinggames.rts.game.e eVar = networkConnection.player;
                if (eVar != null) {
                    if (!arrayList.contains(eVar)) {
                        arrayList.add(eVar);
                    }
                }
                i++;
            }
        }
        return i;
    }

    /* renamed from: D */
    public int resetSyncState() {
        int i = 0;
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.allowLargeIncomingPackets && !networkConnection.isRelayServer) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: E */
    public int getChangeableRoomSettings() {
        int currentStepRate = 0 + getCurrentStepRate();
        if (!GameEngine.isDebugVersion()) {
            currentStepRate++;
        }
        return currentStepRate;
    }

    public void d(String str) {
        Log.b("RustedWarfare", "network:" + str);
    }

    public static void e(String str) {
        GameEngine.logInfo("network debug: " + str);
    }

    public void f(String str) {
        Log.d("RustedWarfare", "reportProblem:" + str);
        if (this.gameHasBeenStarted) {
            b((NetworkConnection) null, -1, (String) null, str);
        } else {
            b((NetworkConnection) null, -1, (String) null, str);
        }
    }

    public static void g(String str) {
        a(str, false);
    }

    public static void h(String str) {
        a(str, true);
    }

    public static void a(String str, boolean z) {
        String str2;
        NetworkEngine networkEngine = GameEngine.getInstance().networkEngine;
        String str3 = "desync:" + str;
        GameEngine.getScaledValue(str3);
        GameEngine.printStackTrace();
        networkEngine.ap++;
        if (networkEngine.ao) {
            if (networkEngine.ap > 2 || as) {
                z = true;
            }
            if (networkEngine.ap > 10) {
                str2 = "<suppressing desync errors>";
                networkEngine.ao = false;
                z = true;
            } else {
                str2 = str3;
            }
            if (z) {
                str2 = "-i " + str2;
            }
            networkEngine.m(str2);
        }
    }

    public static void a(String str, String str2) {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.replayEngine.a(-1, str, str2, gameEngine.currentTick);
        if (gameEngine.gameUI != null && gameEngine.gameUI.messageManager != null) {
            gameEngine.gameUI.messageManager.addMessage(str, str2);
        } else {
            GameEngine.getGameContext("interfaceEngine/messageInterface==null");
        }
    }

    /* renamed from: F */
    public void updateAIDifficulty() {
    }

    public void a(Command command) {
        GameEngine gameEngine = GameEngine.getInstance();
        command.scheduledTick = this.X;
        command.executeSystemCommand();
        gameEngine.commandController.pendingCommands.add(command);
    }

    /* renamed from: G */
    public void getFogDescription() {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (!networkConnection.allowLargeIncomingPackets || networkConnection.logDebug() == -2 || networkConnection.logDebug() > 500 || networkConnection.logDebug() < 0) {
            }
        }
    }

    public void H() {
        GameEngine gameEngine = GameEngine.getInstance();
        String str = VariableScope.nullOrMissingString;
        for (PlayerTeam playerTeam : PlayerTeam.readTeamDataFromStream(true)) {
            if (playerTeam != null) {
                String str2 = "unnamed";
                if (playerTeam.teamName != null) {
                    str2 = playerTeam.teamName;
                }
                str = str + "•" + playerTeam.getTeamName().toLowerCase() + " [Team " + playerTeam.getTeamColorName() + "] - " + str2 + (" " + playerTeam.getTeamDisplayName()) + "\n";
            }
        }
        GameEngine.logInfo("showPlayerListPopup(): Showing playlist messagebox.");
        gameEngine.showDialog("Players", str);
    }

    public void a(float f) throws InterruptedException {
        GameEngine gameEngine = GameEngine.getInstance();
        this.at += f;
        if (this.aZ) {
            if (this.ba > 0.0f) {
                this.ba -= f / 60.0f;
                GameEngine.getInstance().gameUI.showInfoMessageWithPriority("Returning to battleroom in " + ((int) this.ba) + "...", 3500);
            } else {
                GameEngine.logInfo("Sending returnToBattleroomEvent...");
                this.aZ = false;
                i((NetworkConnection) null);
            }
        }
        if (this.aY) {
            aD();
        }
        if (this.at > 60.0f) {
            getFogDescription();
            this.at = 0.0f;
        }
        if (this.gameHasBeenStarted && !this.aX) {
            this.aX = true;
            int i = 0;
            int i2 = 0;
            Iterator it = PlayerTeam.getAllTeams().iterator();
            while (it.hasNext()) {
                int iUpdateNetworkTeamData = PlayerTeam.updateNetworkTeamData(((Integer) it.next()).intValue(), false);
                if (iUpdateNetworkTeamData > i2) {
                    i2 = iUpdateNetworkTeamData;
                }
                i++;
            }
            if (i > 2 && i2 <= 1) {
                this.bb = true;
            }
        }
        if (!this.isServer && !this.bH) {
            ad();
            this.bH = true;
        }
        if (this.isServer) {
            if (!this.aa && this.gameHasBeenStarted) {
                if (a(false, 0)) {
                    this.Z = Utility.trim(this.Z, f);
                    if (this.Z == 0.0f) {
                        this.aa = true;
                        a(VariableScope.nullOrMissingString, "<All players ready>");
                        this.callbacks.a();
                    }
                } else {
                    this.ab += f;
                    this.ac += f;
                    if (this.ab > 900.0f) {
                        this.aa = true;
                        a(VariableScope.nullOrMissingString, "Starting game without all players ready!");
                    } else if (this.ac > 180.0f) {
                        this.ac = 0.0f;
                        a(true, (int) ((900.0f - this.ab) / 60.0f));
                    }
                }
            }
            if (this.aa) {
                boolean z = false;
                if (this.ak) {
                    z = true;
                }
                if (this.al) {
                    z = true;
                }
                if (gameEngine.currentTick >= this.X - this.R && !z) {
                    int i3 = this.X + this.Q;
                    this.O++;
                    boolean z2 = false;
                    for (int i4 = 0; i4 < PlayerTeam.TEAM_NEUTRAL; i4++) {
                        PlayerTeam playerTeamK = PlayerTeam.k(i4);
                        if (playerTeamK != null && playerTeamK.teamColorIndex != 0 && !playerTeamK.isTeamActiveCheck() && playerTeamK.teamColorIndex < 40) {
                            z2 = true;
                        }
                    }
                    if (gameEngine.isDemo() != 0 && gameEngine.isDemo() < 40 && !GameEngine.isDebugVersion()) {
                        z2 = true;
                    }
                    if (z2) {
                        this.P++;
                    }
                    if (this.O > 8) {
                        float fFloatValue = 1.0f;
                        if (this.P > 4) {
                            fFloatValue = 2.0f;
                        }
                        if (this.K != null) {
                            fFloatValue = this.K.floatValue();
                        }
                        if (fFloatValue != getDifficultyString()) {
                            GameEngine.logInfo("Changing step rate to " + fFloatValue);
                            Command commandCreateCommand = gameEngine.commandController.createCommand();
                            commandCreateCommand.team = PlayerTeam.TEAM_ALL;
                            commandCreateCommand.isSystemAction = true;
                            commandCreateCommand.gameSpeedChange = fFloatValue;
                            a(commandCreateCommand);
                        }
                        this.O = 0;
                        this.P = 0;
                    }
                    GameOutputStream gameOutputStream = new GameOutputStream();
                    try {
                        gameOutputStream.writeInt(i3);
                        int i5 = 0;
                        Iterator it2 = gameEngine.commandController.pendingCommands.iterator();
                        while (it2.hasNext()) {
                            if (((Command) it2.next()).scheduledTick == this.X) {
                                i5++;
                            }
                        }
                        gameOutputStream.writeInt(i5);
                        Iterator it3 = gameEngine.commandController.pendingCommands.iterator();
                        while (it3.hasNext()) {
                            Command command = (Command) it3.next();
                            if (command.scheduledTick == this.X) {
                                command.serializeCommand(gameOutputStream);
                            }
                        }
                        PacketData packetDataBuildPacketData = gameOutputStream.buildPacketData(10);
                        packetDataBuildPacketData.urgent = true;
                        d(packetDataBuildPacketData);
                        this.X = i3;
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        if (!gameEngine.commandController.queuedCommands.isEmpty()) {
            Iterator it4 = gameEngine.commandController.queuedCommands.iterator();
            while (it4.hasNext()) {
                Command command2 = (Command) it4.next();
                if (0 != 0) {
                    gameEngine.commandController.executedCommands.add(command2);
                    it4.remove();
                } else {
                    if (!command2.hasProcessedTargets) {
                        command2.processCommandTargets();
                    }
                    if (command2.validateTargets()) {
                        gameEngine.commandController.executedCommands.add(command2);
                        it4.remove();
                    }
                }
            }
        }
        if (!this.isServer) {
            if (!gameEngine.commandController.executedCommands.isEmpty()) {
                Iterator it5 = gameEngine.commandController.executedCommands.iterator();
                while (it5.hasNext()) {
                    Command command3 = (Command) it5.next();
                    if (!command3.isSystemCommand()) {
                        command3.debugPrintCommand();
                        GameOutputStream gameOutputStream2 = new GameOutputStream();
                        try {
                            command3.serializeCommand(gameOutputStream2);
                            d(gameOutputStream2.buildPacketData(20));
                        } catch (IOException e2) {
                            throw new RuntimeException(e2);
                        }
                    }
                }
                gameEngine.commandController.executedCommands.clear();
            }
        } else if (!gameEngine.commandController.executedCommands.isEmpty()) {
            Iterator it6 = gameEngine.commandController.executedCommands.iterator();
            while (it6.hasNext()) {
                Command command4 = (Command) it6.next();
                if (!command4.isSystemCommand()) {
                    if (!command4.hasValidTargets()) {
                        g("Skipped command issued from server");
                    } else {
                        command4.debugPrintCommand();
                        a(command4);
                    }
                }
            }
            gameEngine.commandController.executedCommands.clear();
        }
        while (!this.recvQueue.isEmpty()) {
            PacketData packetData = (PacketData) this.recvQueue.remove();
            try {
                a(packetData);
            } catch (IOException e3) {
                String displayIpAddress = "None";
                NetworkConnection networkConnection = packetData.networkConnection;
                if (networkConnection != null) {
                    displayIpAddress = networkConnection.getDisplayIpAddress();
                    String message = e3.getMessage();
                    if (message == null) {
                        message = "IO error";
                    }
                    networkConnection.handleRemoteDisconnect(message);
                    g("IO error on processGamePacket for " + networkConnection.getPlayerDisplayName());
                }
                GameEngine.setTeamChatColor("Error on processGamePacket ip:" + displayIpAddress, (Throwable) e3);
            }
        }
        if (this.isServer) {
            if (!this.B) {
                GameEngine.logInfo("Skipping server updates, not networked");
            } else {
                ay();
                if (!this.aj) {
                    e(f);
                }
            }
        }
        if (this.B) {
            if (this.al) {
                gameEngine.gameUI.showMessageWithPriority("Game paused.", 100);
            } else {
                gameEngine.gameUI.showInfoMessage("Game paused.");
            }
        }
        if (gameEngine.currentTick < this.X) {
            this.Y = false;
        }
        if (this.bm) {
            b("queDisconnect");
        }
    }

    public void b(float f) {
        NetworkConnection networkConnectionW;
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine != null && !this.isServer && this.B) {
            boolean z = false;
            Iterator it = this.sendQueue.iterator();
            while (it.hasNext()) {
                NetworkConnection networkConnection = (NetworkConnection) it.next();
                if (networkConnection.allowLargeIncomingPackets && !networkConnection.disconnecting) {
                    z = true;
                }
            }
            if (this.be && n()) {
                gameEngine.gameUI.showMediumPriorityMessage("Game ended by server.");
                MultiplayerBattleroomActivity.updateUI();
            } else if (!z && n()) {
                gameEngine.gameUI.showMediumPriorityMessage("Server Disconnected.");
                MultiplayerBattleroomActivity.updateUI();
            }
            if (z) {
                if ((this.Y || this.totalBytesSent + 1000 < System.currentTimeMillis()) && !this.isServer && (networkConnectionW = W()) != null && networkConnectionW.bytesReadTotalCurrentPacket > 20000) {
                    String str = "Receiving network data: " + networkConnectionW.bytesReadSoFar + "/" + networkConnectionW.bytesReadTotalCurrentPacket;
                    GameEngine.logInfo(str);
                    gameEngine.gameUI.showDebugMessage(str);
                    if (!this.gameHasBeenStarted && this.totalBytesReceived + 4000 < System.currentTimeMillis()) {
                        this.totalBytesReceived = System.currentTimeMillis();
                        o(str);
                    }
                    a(networkConnectionW, networkConnectionW.bytesReadSoFar, networkConnectionW.bytesReadTotalCurrentPacket);
                }
            }
        }
    }

    /* renamed from: c */
    public void update(float f) throws IOException {
        GameEngine gameEngine = GameEngine.getInstance();
        this.totalBytesSent = System.currentTimeMillis();
        if (this.B && (this.lastSyncedTick + this.ai < gameEngine.currentTick || this.lastSyncedTick == -1)) {
            d();
            gameEngine.replayEngine.a(this.stateChecksum);
        }
        if ((this.B || gameEngine.replayEngine.j()) && this.N) {
            this.N = false;
            w();
        }
        if (this.B && this.isServer && !this.an && this.lastSyncedTick + (this.ai / 2) < gameEngine.currentTick && this.lastSyncedTick != -1) {
            try {
                GameOutputStream gameOutputStream = new GameOutputStream();
                gameOutputStream.writeInt(this.lastSyncedTick);
                gameOutputStream.writeLong(this.stateChecksum.a);
                gameOutputStream.writeInt(this.stateChecksum.b.size());
                Iterator it = this.stateChecksum.b.iterator();
                while (it.hasNext()) {
                    gameOutputStream.writeLong(((ChecksumField) it.next()).b);
                }
                h(gameOutputStream.buildPacketData(30));
                if (this.g) {
                    GameEngine.logInfo("Sent checksum to client [" + this.lastSyncedTick + "]");
                }
                this.an = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public boolean I() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.pathfindingEngine.e()) {
            if (!this.bu) {
                GameEngine.logInfo("shouldGameBePaused: isGoingToBlockThisFrame()==true: " + gameEngine.pathfindingEngine.f());
            }
            this.bu = true;
            return true;
        }
        if (this.bu) {
            GameEngine.logInfo("shouldGameBePaused: isGoingToBlockThisFrame()==false");
        }
        this.bu = false;
        return false;
    }

    public void a(float f, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.currentTick >= this.X) {
            if (gameEngine.currentTick > this.X) {
                throw new RuntimeException("game frame:" + gameEngine.currentTick + " is greater then nest step:" + this.X);
            }
            this.Y = true;
        }
        if (z && I()) {
            this.Y = true;
        }
    }

    public void a(PacketData packetData) throws IOException {
        GameEngine gameEngine = GameEngine.getInstance();
        if (b(packetData)) {
            d("filtered packet (type:" + packetData.typeId + ")");
        }
        switch (packetData.typeId) {
            case 10:
                if (this.isServer) {
                    d("we are a server! we don't follow orders");
                    break;
                } else if (packetData.networkConnection.isRelayLinked) {
                    d("ignoring command");
                    break;
                } else {
                    GameInputStream gameInputStream = new GameInputStream(packetData);
                    int i = gameInputStream.readInt();
                    int i2 = gameInputStream.readInt();
                    for (int i3 = 0; i3 < i2; i3++) {
                        Command commandCreateCommand = gameEngine.commandController.createCommand();
                        commandCreateCommand.scheduledTick = this.X;
                        commandCreateCommand.setUnitCommand(gameInputStream);
                        a(commandCreateCommand);
                    }
                    if (i < this.X) {
                        g("New nextBlockingFrame:" + i + " is smaller than current step:" + this.X);
                    }
                    this.X = i;
                    break;
                }
            case 20:
                if (!this.isServer) {
                    d("we are not a server! skipping");
                    break;
                } else {
                    GameInputStream gameInputStream2 = new GameInputStream(packetData);
                    NetworkConnection networkConnection = packetData.networkConnection;
                    if (!networkConnection.disconnectWithMessage()) {
                        com.corrodinggames.rts.game.e eVar = networkConnection.player;
                        if (eVar == null) {
                            d("Player is null for message ADDCLIENTCOMMAND, skipping");
                            break;
                        } else {
                            Command commandCreateCommand2 = gameEngine.commandController.createCommand();
                            commandCreateCommand2.setUnitCommand(gameInputStream2);
                            commandCreateCommand2.sourceTeam = eVar;
                            if (commandCreateCommand2.isSystemAction) {
                                d("Got system action from client, ignoring (" + networkConnection.connectionId + ")");
                                commandCreateCommand2.isSystemAction = false;
                            }
                            if (commandCreateCommand2.getTeam() == null) {
                                g("Invalid command from '" + eVar.teamName + "', no team found");
                                break;
                            } else if (!commandCreateCommand2.hasValidTargets()) {
                                g("Ignored command from '" + eVar.teamName + "', check failed");
                                break;
                            } else {
                                a(commandCreateCommand2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 30:
                NetworkConnection networkConnection2 = packetData.networkConnection;
                GameInputStream gameInputStream3 = new GameInputStream(packetData);
                int i4 = gameInputStream3.readInt();
                long j = gameInputStream3.readLong();
                if (this.ag) {
                    d("PACKET_SYNCCHECKSUM: skipping frame:" + i4 + ", we were told to wait for resync");
                    break;
                } else {
                    GameOutputStream gameOutputStream = new GameOutputStream();
                    gameOutputStream.writeByte(0);
                    gameOutputStream.writeInt(i4);
                    gameOutputStream.writeInt(this.lastSyncedTick);
                    if (this.lastSyncedTick != i4 || this.stateChecksum.a == 0) {
                        gameOutputStream.writeBoolean(false);
                        Log.d("RustedWarfare", "got remoteSyncFrame for:" + i4 + " needed:" + this.lastSyncedTick + " lastSyncCheckSum:" + this.stateChecksum.a);
                    } else {
                        gameOutputStream.writeBoolean(true);
                        Log.d("RustedWarfare", "Running checksum");
                        gameOutputStream.writeLong(j);
                        gameOutputStream.writeLong(this.stateChecksum.a);
                        boolean z = false;
                        if (j != this.stateChecksum.a) {
                            g("Checksum doesn't match. Got:" + j + " expected:" + this.stateChecksum.a);
                            z = true;
                            GameEngine.logInfo("--- Desync for frame: " + i4 + " ---");
                            Iterator it = PlayerTeam.addEnergy().iterator();
                            while (it.hasNext()) {
                                ((PlayerTeam) it.next()).isTeamDefeatedCheck();
                            }
                        } else {
                            this.aq++;
                        }
                        int i5 = gameInputStream3.readInt();
                        if (i5 != this.stateChecksum.b.size()) {
                            Log.d("RustedWarfare", "checkSumSize!=syncCheckList.size()");
                        }
                        gameOutputStream.startBlock("checkList");
                        gameOutputStream.writeInt(i5);
                        gameOutputStream.writeInt(this.stateChecksum.b.size());
                        Iterator it2 = this.stateChecksum.b.iterator();
                        while (it2.hasNext()) {
                            ChecksumField checksumField = (ChecksumField) it2.next();
                            long j2 = gameInputStream3.readLong();
                            gameOutputStream.writeLong(j2);
                            gameOutputStream.writeLong(checksumField.b);
                            if (j2 != checksumField.b && checksumField.c) {
                                g("[" + i4 + "] check(" + checksumField.a + "): " + j2 + "!=" + checksumField.b);
                                z = true;
                            }
                        }
                        gameOutputStream.endBlock("checkList");
                        gameOutputStream.writeBoolean(z);
                    }
                    if (!this.isServer) {
                        a(networkConnection2, gameOutputStream.buildPacketData(31));
                        break;
                    }
                }
                break;
            case 31:
                if (!this.isServer) {
                    d("we are not a server, but got PACKET_SYNCCHECKSUM_STATUS");
                    break;
                } else {
                    NetworkConnection networkConnection3 = packetData.networkConnection;
                    GameInputStream gameInputStream4 = new GameInputStream(packetData);
                    gameInputStream4.readByte();
                    int i6 = gameInputStream4.readInt();
                    int i7 = gameInputStream4.readInt();
                    if (gameInputStream4.readBoolean()) {
                        gameInputStream4.readLong();
                        gameInputStream4.readLong();
                        gameInputStream4.startBlockNamed("checkList");
                        gameInputStream4.readInt();
                        if (gameInputStream4.readInt() != this.stateChecksum.b.size()) {
                            Log.d("RustedWarfare", "checkSumSize!=syncCheckList.size()");
                        }
                        Iterator it3 = this.stateChecksum.b.iterator();
                        while (it3.hasNext()) {
                            ChecksumField checksumField2 = (ChecksumField) it3.next();
                            long j3 = gameInputStream4.readLong();
                            long j4 = gameInputStream4.readLong();
                            if (j3 != j4) {
                                GameEngine.getScaledValue(checksumField2.a + " Checksum [" + i6 + "]. server:" + j3 + " client:" + j4);
                            }
                        }
                        gameInputStream4.d("checkList");
                        boolean z2 = gameInputStream4.readBoolean();
                        if (this.bq >= i6) {
                            d("Not marking desync, already resynced before frame: " + this.bq + "<=" + i6);
                            break;
                        } else {
                            if (!networkConnection3.isDirectServer && z2) {
                                networkConnection3.y++;
                            }
                            networkConnection3.isDirectServer = z2;
                            if (!z2) {
                                if (this.g) {
                                    GameEngine.logInfo("checksum: client checksum match [" + i6 + "]");
                                }
                                networkConnection3.x++;
                                break;
                            } else {
                                GameEngine.logInfo("client:" + networkConnection3.getPlayerDisplayName() + " desync [" + i6 + "]");
                                if (this.aj && !this.ak) {
                                    g("pauseOnDesync is active, pausing");
                                    this.ak = true;
                                    break;
                                }
                            }
                        }
                    } else if (this.g) {
                        GameEngine.logInfo("checksum for:" + networkConnection3.getPlayerDisplayName() + " frameMatch==false client:" + i7 + " server:[" + i6 + "]");
                        break;
                    }
                }
                break;
            case 35:
                GameInputStream gameInputStream5 = new GameInputStream(packetData);
                gameInputStream5.readByte();
                int i8 = gameInputStream5.readInt();
                int i9 = gameInputStream5.readInt();
                float f = gameInputStream5.readFloat();
                float f2 = gameInputStream5.readFloat();
                if (!this.isServer && f < 0.1d) {
                    a("resync packet with setCurrentStepRate:" + f + " is too small", true);
                }
                NetworkConnection networkConnection4 = packetData.networkConnection;
                if (networkConnection4.isRelayLinked) {
                    d("ignoring resync command");
                    break;
                } else {
                    boolean z3 = gameInputStream5.readBoolean();
                    if (gameInputStream5.readBoolean()) {
                        if (!this.isServer) {
                            d("we are not a server, but got a debug game save! skipping");
                            break;
                        } else {
                            a(gameInputStream5.c("gameSave"), networkConnection4);
                            break;
                        }
                    } else {
                        GameEngine.logInfo("Reloading from network save");
                        if (z3 && !this.isServer) {
                            a(false, true, false);
                        }
                        byte[] bArrC = gameInputStream5.c("gameSave");
                        GameEngine.logInfo("Save size: " + bArrC.length);
                        if (this.l) {
                            a(bArrC, networkConnection4);
                        }
                        gameEngine.replayEngine.a(bArrC, gameEngine.currentTick, i8, i9, f, f2);
                        GameInputStream gameInputStream6 = new GameInputStream(bArrC);
                        gameEngine.handleNetworkCallback("Resyncing game from server...", true);
                        gameEngine.gameSaver.a(gameInputStream6, true, true, true);
                        gameEngine.loadGameSettings();
                        this.ar++;
                        gameEngine.currentTick = i8;
                        gameEngine.lastTick = i9;
                        this.X = i8 + 1;
                        this.ag = false;
                        this.lastSyncedTick = this.X + 1;
                        this.stateChecksum.a = 0L;
                        if (f < 0.1d) {
                            a("resync setCurrentStepRate:" + f + " is too small", true);
                        }
                        applyChangedSetup(f, "rsync");
                        this.J = f2;
                        break;
                    }
                }
                break;
            default:
                d("we did not handle packet:" + packetData.typeId);
                break;
        }
    }

    public synchronized boolean b(PacketData packetData) {
        NetworkConnection networkConnection;
        if (this.isServer && (networkConnection = packetData.networkConnection) != null && !networkConnection.allowLargeIncomingPackets && packetData.typeId != 105 && packetData.typeId != 110 && packetData.typeId != 111 && packetData.typeId != 108 && packetData.typeId != 160) {
            return true;
        }
        return false;
    }

    public synchronized void c(PacketData packetData) throws IllegalAccessException, InterruptedException, InstantiationException, IOException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        int activeTeamCount;
        String nullableString;
        GameEngine gameEngine = GameEngine.getInstance();
        if (b(packetData)) {
            d("filtered packet (type:" + packetData.typeId + ")");
            return;
        }
        switch (packetData.typeId) {
            case 4:
                NetworkConnection networkConnection = packetData.networkConnection;
                GameInputStream gameInputStream = new GameInputStream(packetData);
                gameInputStream.readByte();
                gameInputStream.readInt();
                gameInputStream.readInt();
                return;
            case 105:
                d("got PACKET_GET_SERVER_INFO");
                if (!this.isServer) {
                    d("we are not a server! skipping");
                    return;
                }
                return;
            case 106:
                if (this.isServer) {
                    d("we are a server! we don't follow orders");
                    return;
                }
                GameInputStream gameInputStream2 = new GameInputStream(packetData);
                NetworkConnection networkConnection2 = packetData.networkConnection;
                gameInputStream2.readUTF();
                gameInputStream2.readInt();
                this.roomSettings.a = (GameModeType) gameInputStream2.readEnumOrdinalOrNull(GameModeType.class);
                this.roomSettings.b = gameInputStream2.readUTF();
                this.roomSettings.c = gameInputStream2.readInt();
                this.roomSettings.d = gameInputStream2.readInt();
                this.roomSettings.e = gameInputStream2.readBoolean();
                this.roomSettings.f = gameInputStream2.readInt();
                byte b2 = gameInputStream2.readByte();
                this.G = gameInputStream2.readBoolean();
                this.isProxyController = gameInputStream2.readBoolean();
                this.av = true;
                if (b2 >= 1) {
                    this.aw = gameInputStream2.readInt();
                    this.ax = gameInputStream2.readInt();
                }
                if (b2 >= 2) {
                    this.roomSettings.g = gameInputStream2.readInt();
                    this.roomSettings.h = gameInputStream2.readFloat();
                    this.roomSettings.i = gameInputStream2.readBoolean();
                    this.roomSettings.j = gameInputStream2.readBoolean();
                }
                if (b2 >= 3 && gameInputStream2.readBoolean()) {
                    try {
                        CustomUnitConfig.loadAndValidateCustomUnits(gameInputStream2);
                        this.x = true;
                    } catch (bd e) {
                        b("Missing unit:" + e.getMessage() + " d:" + e.messageDetail);
                        b("Server sync mismatch", e.getMessage());
                        if (!GameEngine.isPCVersion()) {
                            gameEngine.getTeamColorShared(e.getMessage());
                        }
                        String str = "Server sync mismatch";
                        if (e.a != null) {
                            str = e.a;
                        }
                        gameEngine.setGameModeInfo(str, e.getMessage());
                        return;
                    }
                }
                if (b2 >= 4) {
                    this.roomSettings.l = gameInputStream2.readBoolean();
                }
                if (b2 >= 5) {
                    this.roomSettings.m = gameInputStream2.readBoolean();
                }
                if (b2 >= 6) {
                    this.roomSettings.n = gameInputStream2.readBoolean();
                }
                if (b2 >= 7) {
                    this.roomSettings.o = gameInputStream2.readBoolean();
                    this.roomSettings.p = gameInputStream2.readBoolean();
                }
                if (b2 >= 8) {
                    this.roomSettings.q = gameInputStream2.readInt();
                }
                MultiplayerBattleroomActivity.updateUI();
                return;
            case 108:
                NetworkConnection networkConnection3 = packetData.networkConnection;
                GameInputStream gameInputStream3 = new GameInputStream(packetData);
                long j = gameInputStream3.readLong();
                gameInputStream3.readByte();
                GameOutputStream gameOutputStream = new GameOutputStream();
                gameOutputStream.writeLong(j);
                gameOutputStream.writeByte(1);
                int iIsDemo = gameEngine.isDemo();
                if (iIsDemo > 130) {
                    iIsDemo = 130;
                }
                gameOutputStream.writeByte(iIsDemo);
                a(networkConnection3, gameOutputStream.buildPacketData(109));
                return;
            case 109:
                if (!this.isServer) {
                    d("we are not a server! skipping");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                NetworkConnection networkConnection4 = packetData.networkConnection;
                GameInputStream gameInputStream4 = new GameInputStream(packetData);
                long j2 = gameInputStream4.readLong();
                byte b3 = 0;
                if (gameInputStream4.readByte() >= 1) {
                    b3 = gameInputStream4.readByte();
                }
                int i = (int) (jCurrentTimeMillis - j2);
                networkConnection4.A = i;
                networkConnection4.B = jCurrentTimeMillis;
                if (networkConnection4.player != null) {
                    networkConnection4.player.teamNetworkId = i;
                    networkConnection4.player.teamLastPingTime = jCurrentTimeMillis;
                    networkConnection4.player.teamColorIndex = b3;
                }
                if (networkConnection4.trackLastPacket && this.isServer && this.D && this.localPlayerTeam != null) {
                    this.localPlayerTeam.teamNetworkId = i;
                    this.localPlayerTeam.teamLastPingTime = jCurrentTimeMillis;
                }
                if (!this.gameHasBeenStarted) {
                    MultiplayerBattleroomActivity.updateUI();
                    return;
                }
                return;
            case 110:
                d("got REGISTER_CONNECTION");
                if (!this.isServer) {
                    d("we are not a server! skipping");
                    return;
                }
                GameInputStream gameInputStream5 = new GameInputStream(packetData);
                NetworkConnection networkConnection5 = packetData.networkConnection;
                gameInputStream5.readUTF();
                int i2 = gameInputStream5.readInt();
                int i3 = gameInputStream5.readInt();
                int i4 = gameInputStream5.readInt();
                String utf = gameInputStream5.readUTF();
                String nullableString2 = gameInputStream5.readNullableString();
                String utf2 = null;
                networkConnection5.E = i3;
                if (i2 >= 1) {
                    networkConnection5.L = gameInputStream5.readUTF();
                }
                if (i2 >= 2) {
                    utf2 = gameInputStream5.readUTF();
                }
                int i5 = -1;
                if (i2 >= 3) {
                    i5 = gameInputStream5.readInt();
                }
                String utf3 = "MISSING";
                if (i2 >= 4) {
                    utf3 = gameInputStream5.readUTF();
                }
                String utf4 = VariableScope.nullOrMissingString;
                if (i2 >= 5) {
                    utf4 = gameInputStream5.readUTF();
                }
                if (utf.length() > 20) {
                    a(networkConnection5, "Your username is too long");
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                String strP = p(utf);
                if (strP.length() < 2) {
                    a(networkConnection5, "Your username is too short");
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                com.corrodinggames.rts.game.e teamById = null;
                if (utf2 != null) {
                    teamById = PlayerTeam.getTeamById(utf2);
                    if (teamById != null) {
                        d("Existing player: " + teamById.teamId + " - " + teamById.teamName);
                    }
                }
                BanEntry currentStepRate = setCurrentStepRate(networkConnection5);
                if (currentStepRate != null) {
                    GameEngine.logInfo("Connection banned for " + currentStepRate.b() + " more seconds");
                    a(networkConnection5, currentStepRate.a());
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                String strA = this.callbacks.a(networkConnection5, strP, i3, i4, networkConnection5.L, teamById);
                if (strA != null) {
                    a(networkConnection5, strA);
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                if (i3 < this.e && !this.v) {
                    a(networkConnection5, "Game is out of date, please update to v" + gameEngine.getTeamColorPlayerWithAlpha8());
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                if (i3 > this.e && !this.v) {
                    a(networkConnection5, "Your client is newer then the server. Server is on: v" + gameEngine.getTeamColorPlayerWithAlpha8());
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                if (!this.v && i5 != gameEngine.getTeamColorPlayerWithAlpha13()) {
                    GameEngine.logInfo("New Player kicked: Unit checksum mismatch: clientUnitsChecksum=" + i5 + " game.getAllUnitsChecksum():" + gameEngine.getTeamColorPlayerWithAlpha13());
                    a(networkConnection5, "Your core units are different to the server's core units. Game can not be synchronized");
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                if (!this.v) {
                    String strG = g(networkConnection5.sessionRandomId);
                    if (!strG.equals(utf3)) {
                        GameEngine.logInfo("New Player kicked: Integrity Check Failed: expectedResponse=" + strG + " clientResponse=" + utf3);
                        a(networkConnection5, "Your 'Rusted Warfare' client is different to the server. Game can not be synchronized.");
                        networkConnection5.handleRemoteDisconnect("kicked");
                        return;
                    }
                }
                if (!this.gameHasBeenStarted && this.roomSettings.p) {
                    a(networkConnection5, "Room is locked. New players cannot join this server.");
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                if (this.gameHasBeenStarted && teamById == null && !this.s) {
                    a(networkConnection5, "A game has already been started on this server");
                    networkConnection5.handleRemoteDisconnect("kicked");
                    return;
                }
                if (this.n != null && teamById == null && !Utility.truncate(this.n).equals(nullableString2)) {
                    if (nullableString2 == null) {
                        GameEngine.setKeyState("processSystemPacket", "Player tried to join but needs a password");
                    } else {
                        GameEngine.setKeyState("processSystemPacket", "Player tried to join but had an incorrect password");
                    }
                    d(networkConnection5);
                    return;
                }
                if (!h(this.W).equals(utf4)) {
                    networkConnection5.logInfo("no extra");
                    networkConnection5.N = true;
                }
                if (networkConnection5.player == null) {
                    synchronized (this.bC) {
                        if (teamById == null) {
                            activeTeamCount = PlayerTeam.getActiveTeamCount();
                        } else {
                            activeTeamCount = teamById.teamId;
                        }
                        if (activeTeamCount == -1 && !this.v) {
                            a(networkConnection5, "No free slots on server");
                            networkConnection5.handleRemoteDisconnect("no free slots");
                            return;
                        }
                        String strA2 = this.callbacks.a(networkConnection5, strP);
                        if (strA2 != null) {
                            a(networkConnection5, strA2);
                            networkConnection5.handleRemoteDisconnect("kicked");
                        } else {
                            MasterServerAuth.applyHandshakeTimeoutFlag(networkConnection5);
                            if (!this.v && networkConnection5.O) {
                                a(networkConnection5, VariableScope.nullOrMissingString);
                                networkConnection5.handleRemoteDisconnect("kicked");
                                return;
                            }
                            String str2 = null;
                            if (teamById != null) {
                                networkConnection5.player = teamById;
                                String str3 = VariableScope.nullOrMissingString;
                                if (this.gameHasBeenStarted) {
                                    if (teamById.addCredits()) {
                                        str3 = " (Spectator)";
                                    } else {
                                        str3 = " (Team " + teamById.getTeamColorName() + ")";
                                    }
                                }
                                j("'" + networkConnection5.player.teamName + "' reconnected. " + str3);
                                networkConnection5.isForwarded = true;
                                str2 = teamById.teamName;
                                teamById.teamAIHint = networkConnection5.m;
                            } else {
                                if (this.v && activeTeamCount == -1) {
                                    networkConnection5.player = new com.corrodinggames.rts.game.e(-3);
                                } else {
                                    networkConnection5.player = new com.corrodinggames.rts.game.e(activeTeamCount);
                                    networkConnection5.player.teamColorId = activeTeamCount % 2;
                                }
                                if (this.gameHasBeenStarted && this.s) {
                                    networkConnection5.isForwarded = true;
                                }
                            }
                            if (teamById == null && strP != null) {
                                ArrayList arrayListAx = ax();
                                int i6 = 0;
                                while (true) {
                                    if (i6 < 10) {
                                        boolean z = false;
                                        String str4 = strP;
                                        if (i6 > 0) {
                                            str4 = str4 + "(" + i6 + ")";
                                        }
                                        Iterator it = arrayListAx.iterator();
                                        while (it.hasNext()) {
                                            if (str4.equalsIgnoreCase(((PlayerTeam) it.next()).teamName)) {
                                                z = true;
                                            }
                                        }
                                        if (z) {
                                            i6++;
                                        } else {
                                            strP = str4;
                                        }
                                    }
                                }
                            }
                            networkConnection5.player.teamName = strP;
                            networkConnection5.player.teamSharedControlType = utf2;
                            networkConnection5.player.teamAIHint = networkConnection5.m;
                            networkConnection5.E = i3;
                            GameEngine.setKeyState("processSystemPacket", "New player: " + strP + ", networkVersion:" + networkConnection5.E + " existing:" + (teamById != null));
                            networkConnection5.allowLargeIncomingPackets = true;
                            if (teamById == null) {
                                this.callbacks.a(networkConnection5.player);
                            }
                            MultiplayerBattleroomActivity.updateUI();
                            e(networkConnection5);
                            c(networkConnection5);
                            this.callbacks.c(networkConnection5, strP, str2);
                            if ((teamById != null || this.s) && this.gameHasBeenStarted) {
                                a(networkConnection5, true);
                            }
                        }
                        return;
                    }
                }
                GameEngine.setKeyState("processSystemPacket", "This connection already has a player");
                return;
            case 111:
                GameInputStream gameInputStream6 = new GameInputStream(packetData);
                NetworkConnection networkConnection6 = packetData.networkConnection;
                String utf5 = null;
                try {
                    utf5 = gameInputStream6.readUTF();
                } catch (IOException e2) {
                    GameEngine.setTeamChatColor("Error reading disconnect reason", (Throwable) e2);
                }
                d("Got a disconnect packet:" + utf5);
                if (networkConnection6 != null) {
                    networkConnection6.sendPacket(false, false, utf5);
                }
                if (!this.isServer) {
                }
                return;
            case 112:
                if (!this.isServer) {
                    d("we are not a server! skipping");
                    return;
                }
                NetworkConnection networkConnection7 = packetData.networkConnection;
                GameInputStream gameInputStream7 = new GameInputStream(packetData);
                networkConnection7.C = gameInputStream7.readBoolean();
                networkConnection7.D = gameInputStream7.readBoolean();
                return;
            case 113:
                if (this.isServer) {
                    d("we are a server! skipping: " + packetData.typeId);
                    return;
                } else {
                    a(passwordHandler);
                    return;
                }
            case 115:
                if (this.isServer) {
                    d("we are a server! we don't follow orders");
                    return;
                }
                GameInputStream gameInputStream8 = new GameInputStream(packetData);
                gameInputStream8.setMaxBlockSize(packetData.networkConnection.E);
                NetworkConnection networkConnection8 = packetData.networkConnection;
                int i7 = gameInputStream8.readInt();
                PlayerTeam playerTeam = null;
                int i8 = 8;
                boolean z2 = false;
                if (gameInputStream8.getMaxBlockSize() >= 90) {
                    boolean z3 = false;
                    if (gameInputStream8.getMaxBlockSize() >= 141) {
                        z3 = true;
                        z2 = gameInputStream8.readBoolean();
                    }
                    i8 = gameInputStream8.readInt();
                    PlayerTeam.getResourceCost(i8, false);
                    gameInputStream8.a("teams", z3);
                    if (i8 > PlayerTeam.TEAM_NEUTRAL) {
                        throw new IOException("Cannot load:" + i8 + " teams");
                    }
                } else if (this.gameHasBeenStarted) {
                    g("Warning old team system used in started game, stream version:" + gameInputStream8.getMaxBlockSize());
                }
                for (int i9 = 0; i9 < i8; i9++) {
                    PlayerTeam playerTeamK = PlayerTeam.k(i9);
                    if (!gameInputStream8.readBoolean()) {
                        if (playerTeamK != null) {
                            if (this.gameHasBeenStarted) {
                                g("Warning team:" + i9 + " removed while game is running");
                            }
                            playerTeamK.updateTeamActiveStatus();
                        }
                    } else {
                        gameInputStream8.readInt();
                        if (playerTeamK == null) {
                            if (this.gameHasBeenStarted) {
                                g("Warning team:" + i9 + " added while game is running");
                            }
                            if (!this.isServer && (playerTeamK instanceof AIController)) {
                                g("Warning we are a client with an AI team");
                            }
                            playerTeamK = new com.corrodinggames.rts.game.e(i9);
                        }
                        if (z2) {
                            playerTeamK.readFromStream(gameInputStream8);
                        } else {
                            playerTeamK.compareToTeam(gameInputStream8, this.gameHasBeenStarted);
                        }
                    }
                    if (playerTeamK != null && playerTeamK.teamId == i7) {
                        playerTeam = playerTeamK;
                    }
                }
                if (gameInputStream8.getMaxBlockSize() >= 90) {
                    gameInputStream8.d("teams");
                }
                this.localPlayerTeam = playerTeam;
                this.roomSettings.d = gameInputStream8.readInt();
                this.roomSettings.c = gameInputStream8.readInt();
                this.roomSettings.e = gameInputStream8.readBoolean();
                this.roomSettings.f = gameInputStream8.readInt();
                byte b4 = gameInputStream8.readByte();
                this.aw = gameInputStream8.readInt();
                this.ax = gameInputStream8.readInt();
                if (b4 >= 2) {
                    this.roomSettings.g = gameInputStream8.readInt();
                    this.roomSettings.h = gameInputStream8.readFloat();
                    this.roomSettings.i = gameInputStream8.readBoolean();
                    this.roomSettings.j = gameInputStream8.readBoolean();
                }
                if (b4 >= 3 && gameInputStream8.readBoolean()) {
                    try {
                        CustomUnitConfig.loadAndValidateCustomUnits(gameInputStream8);
                        this.x = true;
                    } catch (bd e3) {
                        b("Missing unit:" + e3.getMessage() + " d:" + e3.messageDetail);
                        b("Connection Failed", e3.getMessage());
                        if (!GameEngine.isPCVersion()) {
                            gameEngine.getTeamColorShared(e3.getMessage());
                        }
                        gameEngine.setGameModeInfo("Connection Failed", e3.getMessage());
                        return;
                    }
                }
                if (b4 >= 4) {
                    this.roomSettings.l = gameInputStream8.readBoolean();
                }
                if (b4 >= 5) {
                    this.al = gameInputStream8.readBoolean();
                }
                MultiplayerBattleroomActivity.updateUI();
                return;
            case 116:
                if (this.isServer) {
                    d("we are a server! we don't follow orders");
                    return;
                }
                GameInputStream gameInputStream9 = new GameInputStream(packetData);
                NetworkConnection networkConnection9 = packetData.networkConnection;
                gameInputStream9.readInt();
                boolean z4 = gameInputStream9.readBoolean();
                if (z4 && !this.be) {
                    this.be = z4;
                    return;
                }
                return;
            case 117:
                NetworkConnection networkConnection10 = packetData.networkConnection;
                if (this.isServer && !networkConnection10.trackLastPacket) {
                    d("we are a server! skipping: " + packetData.typeId);
                    return;
                }
                GameInputStream gameInputStream10 = new GameInputStream(packetData);
                gameInputStream10.readByte();
                int i10 = gameInputStream10.readInt();
                String utf6 = gameInputStream10.readUTF();
                PasswordHandler passwordHandler2 = new PasswordHandler();
                passwordHandler2.d = true;
                passwordHandler2.c = i10;
                passwordHandler2.b = utf6;
                a(passwordHandler2);
                return;
            case 118:
                return;
            case 120:
                if (this.isServer) {
                    d("error, we are a server but got: PACKET_START_GAME");
                    return;
                }
                GameInputStream gameInputStream11 = new GameInputStream(packetData);
                gameInputStream11.readByte();
                this.roomSettings.a = (GameModeType) gameInputStream11.readEnumOrdinalOrNull(GameModeType.class);
                if (this.roomSettings.a == GameModeType.savedGame) {
                    this.aA = gameInputStream11.readNestedStream();
                } else if (this.roomSettings.a == GameModeType.customMap) {
                    this.aB = gameInputStream11.readNestedStream();
                }
                this.az = gameInputStream11.readUTF();
                aB();
                return;
            case 122:
                if (this.isServer) {
                    d("error, we are a server but got: PACKET_RETURN_TO_BATTLEROOM");
                    return;
                } else {
                    aC();
                    return;
                }
            case 140:
                if (!this.isServer) {
                    d("we are not a server! skipping");
                    return;
                }
                NetworkConnection networkConnection11 = packetData.networkConnection;
                GameInputStream gameInputStream12 = new GameInputStream(packetData);
                com.corrodinggames.rts.game.e eVar = networkConnection11.player;
                if (eVar == null) {
                    if (networkConnection11.trackLastPacket) {
                        d("Allowing message from non player on forwarding connection");
                        eVar = this.bk;
                    } else {
                        d("player is null for message, skipping");
                        return;
                    }
                }
                String utf7 = gameInputStream12.readUTF();
                gameInputStream12.readByte();
                String strI = i(utf7);
                if (this.callbacks.a(networkConnection11, eVar.teamName, strI)) {
                    if (this.chatLog.a(networkConnection11, 60000) > this.h) {
                        if (Utility.getStackTrace(networkConnection11.g, System.nanoTime()) > 60000) {
                            networkConnection11.g = System.nanoTime();
                            j("Anti-spam: Too many messages from '" + networkConnection11.getPlayerDisplayName() + "'");
                        }
                        if (this.g) {
                            GameEngine.logInfo("extraDebug:" + strI);
                            return;
                        }
                        return;
                    }
                    a(networkConnection11, eVar, eVar.teamName, strI);
                    this.callbacks.b(networkConnection11, eVar.teamName, strI);
                    b(networkConnection11, eVar, eVar.teamName, strI);
                    return;
                }
                return;
            case 141:
                if (this.isServer && !packetData.networkConnection.trackLastPacket) {
                    d("error, we are a server but got: PACKET_RECEIVE_CHAT_FROM_SERVER");
                    return;
                }
                GameInputStream gameInputStream13 = new GameInputStream(packetData);
                String utf8 = gameInputStream13.readUTF();
                byte b5 = gameInputStream13.readByte();
                String nullableString3 = gameInputStream13.readNullableString();
                gameInputStream13.readInt();
                int i11 = -1;
                if (b5 >= 3) {
                    i11 = gameInputStream13.readInt();
                }
                b((NetworkConnection) null, i11, nullableString3, utf8);
                return;
            case 150:
                if (this.isServer) {
                    d("error, we are a server but got: PACKET_SEND_KICK");
                    return;
                }
                String strConvertInlineBlocks = Locale.convertInlineBlocks(new GameInputStream(packetData).readUTF());
                d("we got kicked, reason:" + strConvertInlineBlocks);
                b("I was kicked");
                b("Kicked", "Kicked: " + strConvertInlineBlocks);
                gameEngine.setGameModeInfo("Kicked", "Kicked: " + strConvertInlineBlocks);
                gameEngine.getTeamColorShared("Kicked: " + strConvertInlineBlocks);
                return;
            case 151:
                NetworkConnection networkConnection12 = packetData.networkConnection;
                if (this.isServer && !networkConnection12.trackLastPacket) {
                    d("error, we are a server but got: 151");
                    return;
                }
                long jA = PerformanceProfiler.a();
                GameInputStream gameInputStream14 = new GameInputStream(packetData);
                int i12 = gameInputStream14.readInt();
                int i13 = gameInputStream14.readInt();
                if (gameInputStream14.readBoolean()) {
                    MasterServerAuth.minClientVersion = gameInputStream14.readInt();
                }
                if (gameInputStream14.readBoolean()) {
                    MasterServerAuth.minServerVersion = gameInputStream14.readInt();
                }
                String strMd5 = VariableScope.nullOrMissingString;
                if (i13 == 0) {
                    strMd5 = VariableScope.nullOrMissingString + MasterServerAuth.minClientVersion;
                }
                if (i13 == 1) {
                    strMd5 = VariableScope.nullOrMissingString + MasterServerAuth.minServerVersion;
                }
                if (i13 == 2) {
                    strMd5 = g(MasterServerAuth.minClientVersion);
                }
                if (i13 == 3) {
                    strMd5 = Utility.md5(MasterServerAuth.minClientVersion + "|" + MasterServerAuth.minServerVersion);
                }
                if (i13 == 4) {
                    strMd5 = Utility.md5(MasterServerAuth.minClientVersion + "|" + MasterServerAuth.minServerVersion);
                }
                if (i13 == 5 || i13 == 6) {
                    String utf9 = gameInputStream14.readUTF();
                    String utf10 = gameInputStream14.readUTF();
                    int i14 = gameInputStream14.readInt();
                    if (i13 == 6) {
                        utf10 = utf10 + MasterServerAuth.minClientVersion;
                    }
                    if (i14 > 10000000) {
                        strMd5 = "max";
                    } else {
                        strMd5 = "-1";
                        int i15 = 0;
                        while (true) {
                            if (i15 <= i14) {
                                if (!Utility.md5(utf10 + i15).equals(utf9)) {
                                    i15++;
                                } else {
                                    strMd5 = VariableScope.nullOrMissingString + i15;
                                }
                            }
                        }
                    }
                }
                if (i13 == 7) {
                    String utf11 = gameInputStream14.readUTF();
                    int i16 = gameInputStream14.readInt();
                    if (i16 > 10000) {
                        strMd5 = "max";
                    } else {
                        strMd5 = VariableScope.nullOrMissingString;
                        for (int i17 = 0; i17 < i16; i17++) {
                            strMd5 = strMd5 + utf11;
                        }
                    }
                }
                float fA = PerformanceProfiler.a(jA);
                GameOutputStream gameOutputStream2 = new GameOutputStream();
                gameOutputStream2.writeInt(i12);
                gameOutputStream2.writeInt(i13);
                gameOutputStream2.writeStringUTF(strMd5);
                gameOutputStream2.writeFloat(fA);
                a(networkConnection12, gameOutputStream2.buildPacketData(152));
                return;
            case 160:
                GameInputStream gameInputStream15 = new GameInputStream(packetData);
                NetworkConnection networkConnection13 = packetData.networkConnection;
                gameInputStream15.readUTF();
                int i18 = gameInputStream15.readInt();
                gameInputStream15.readInt();
                if (i18 >= 1) {
                    gameInputStream15.readInt();
                }
                if (networkConnection13.i) {
                    GameEngine.logInfo("steam: request info packet");
                }
                if (i18 >= 2 && (nullableString = gameInputStream15.readNullableString()) != null) {
                    networkConnection13.logInfo("Using query string: " + nullableString);
                    networkConnection13.o = nullableString;
                }
                if (i18 >= 3) {
                    gameInputStream15.readUTF();
                }
                if (i18 >= 4) {
                    gameInputStream15.readUTF();
                    String utf12 = gameInputStream15.readUTF();
                    if (GameEngine.isDebugVersion()) {
                        networkConnection13.logInfo("Misc: " + utf12);
                    }
                }
                g(networkConnection13);
                return;
            case 161:
                if (this.isServer) {
                    d("we are a server! we don't PREREGISTER_INFO");
                    return;
                }
                GameInputStream gameInputStream16 = new GameInputStream(packetData);
                NetworkConnection networkConnection14 = packetData.networkConnection;
                if (networkConnection14.i) {
                    GameEngine.logInfo("steam: got info packet");
                }
                gameInputStream16.readUTF();
                int i19 = gameInputStream16.readInt();
                int i20 = gameInputStream16.readInt();
                gameInputStream16.readInt();
                gameInputStream16.readUTF();
                this.S = gameInputStream16.readUTF();
                networkConnection14.E = i20;
                if (i19 >= 1) {
                    this.T = gameInputStream16.readInt();
                }
                if (i19 >= 2) {
                    this.U = gameInputStream16.readInt();
                    this.V = gameInputStream16.readInt();
                }
                if (this.bz) {
                    d("PACKET_SEND_PREREGISTER_INFO: Register connection has already been sent (resending)");
                }
                h(networkConnection14);
                return;
            case 163:
                if (this.isServer) {
                    d("we are already a server");
                    return;
                }
                GameInputStream gameInputStream17 = new GameInputStream(packetData);
                gameInputStream17.readByte();
                int i21 = gameInputStream17.readInt();
                gameInputStream17.readInt();
                gameInputStream17.readNullableString();
                d("Relay version: " + i21);
                return;
            case 170:
                d("Got 'become server' packet");
                if (this.isServer) {
                    d("we are already a server");
                    return;
                }
                NetworkConnection networkConnection15 = packetData.networkConnection;
                GameInputStream gameInputStream18 = new GameInputStream(packetData);
                byte b6 = gameInputStream18.readByte();
                boolean z5 = gameInputStream18.readBoolean();
                boolean z6 = gameInputStream18.readBoolean();
                String nullableString4 = gameInputStream18.readNullableString();
                boolean z7 = gameInputStream18.readBoolean();
                boolean z8 = gameInputStream18.readBoolean();
                String nullableString5 = gameInputStream18.readNullableString();
                boolean z9 = false;
                if (b6 >= 1) {
                    z9 = gameInputStream18.readBoolean();
                }
                String nullableString6 = null;
                if (b6 >= 2) {
                    nullableString6 = gameInputStream18.readNullableString();
                }
                d("Multicast:" + z9);
                networkConnection15.optimizeSplitContinuation = z9;
                if (z5) {
                    networkConnection15.trackLastPacket = true;
                }
                if (z6) {
                    networkConnection15.isRelayServer = true;
                }
                this.D = true;
                this.E = nullableString5;
                gameEngine.networkEngine.n = null;
                gameEngine.networkEngine.o = z7;
                gameEngine.networkEngine.q = z8;
                c(false);
                if (nullableString6 != null) {
                    if (this.localPlayerTeam != null) {
                        this.localPlayerTeam.teamAIHint = nullableString6;
                    } else {
                        GameEngine.logInfo("Become server: No local team");
                    }
                }
                if (gameEngine.networkEngine.q) {
                }
                if (nullableString4 != null) {
                    gameEngine.settingsEngine.networkServerId = nullableString4;
                }
                if (gameEngine.currentTick > 60) {
                    this.aa = true;
                }
                if (!this.x && !this.gameHasBeenStarted) {
                    GameEngine.logInfo("enableAllCustomUnitsPossible mods:" + this.o);
                    CustomUnitConfigParser.b(this.o);
                    this.x = true;
                    return;
                }
                return;
            case 172:
                NetworkConnection networkConnection16 = packetData.networkConnection;
                if (!networkConnection16.trackLastPacket) {
                    d("forwarding not allowed on this connection");
                    return;
                }
                d("got FORWARD_CLIENT_ADD");
                GameInputStream gameInputStream19 = new GameInputStream(packetData);
                byte b7 = gameInputStream19.readByte();
                int i22 = gameInputStream19.readInt();
                String utf13 = gameInputStream19.readUTF();
                String nullableString7 = gameInputStream19.readNullableString();
                String nullableString8 = null;
                if (b7 >= 1) {
                    nullableString8 = gameInputStream19.readNullableString();
                }
                if (a(networkConnection16, i22) != null) {
                    d("Not adding client:" + i22 + " already exists");
                    return;
                }
                if (a(networkConnection16, i22, utf13, nullableString8) != null && nullableString7 != null) {
                    com.corrodinggames.rts.game.e eVarB = PlayerTeam.b(utf13);
                    if (eVarB == null) {
                        d("PACKET_FORWARD_CLIENT_ADD: Failed to find existing player with id:" + utf13);
                        Iterator it2 = PlayerTeam.addEnergy().iterator();
                        while (it2.hasNext()) {
                            PlayerTeam playerTeam2 = (PlayerTeam) it2.next();
                            if (playerTeam2 != null) {
                                d("option: " + playerTeam2.teamName + " - " + playerTeam2.teamAIHint + " - localPlayer:" + (this.localPlayerTeam == playerTeam2));
                            }
                        }
                        return;
                    }
                    eVarB.teamSharedControlType = nullableString7;
                    return;
                }
                return;
            case 173:
                NetworkConnection networkConnection17 = packetData.networkConnection;
                if (!networkConnection17.trackLastPacket) {
                    d("forwarding not allowed on this connection");
                    return;
                }
                d("got FORWARD_CLIENT_REMOVE");
                GameInputStream gameInputStream20 = new GameInputStream(packetData);
                gameInputStream20.readByte();
                NetworkConnection networkConnectionA = a(networkConnection17, gameInputStream20.readInt());
                if (networkConnectionA != null) {
                    b(networkConnectionA, (String) null);
                    return;
                }
                return;
            case 174:
                NetworkConnection networkConnection18 = packetData.networkConnection;
                if (!networkConnection18.trackLastPacket) {
                    d("forwarding not allowed on this connection");
                    return;
                }
                GameInputStream gameInputStream21 = new GameInputStream(packetData);
                int i23 = gameInputStream21.readInt();
                byte[] bytesWithLength = gameInputStream21.readBytesWithLength();
                NetworkConnection networkConnectionA2 = a(networkConnection18, i23);
                if (networkConnectionA2 == null) {
                    d("PACKET_FORWARD_CLIENT_FROM failed, cannot find client");
                    return;
                } else if (!(networkConnectionA2.socket instanceof SteamSocket)) {
                    d("PACKET_FORWARD_CLIENT_FROM failed, socket is wrong type");
                    return;
                } else {
                    ((SteamSocket) networkConnectionA2.socket).inputStream.enqueuePacket(bytesWithLength);
                    return;
                }
            case 175:
                d("got PACKET_FORWARD_CLIENT_TO");
                return;
            case 176:
                d("got PACKET_FORWARD_CLIENT_TO_REPEATED");
                return;
            case SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_INPUT /* 178 */:
                d("got PACKET_RECONNECT_TO");
                NetworkConnection networkConnection19 = packetData.networkConnection;
                if (this.isServer && !networkConnection19.trackLastPacket) {
                    d("we are a server, ");
                    return;
                }
                GameInputStream gameInputStream22 = new GameInputStream(packetData);
                gameInputStream22.readByte();
                gameInputStream22.readInt();
                boolean z10 = gameInputStream22.readBoolean();
                int i24 = gameInputStream22.readInt();
                ArrayList arrayList = new ArrayList();
                for (int i25 = 0; i25 < i24; i25++) {
                    arrayList.add(gameInputStream22.readUTF());
                }
                a(arrayList, z10);
                return;
            default:
                d("we did not handle packet:" + packetData.typeId);
                return;
        }
    }

    public static String i(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() > 250) {
            str = str.substring(0, 250);
        }
        if (str.contains("\n")) {
            str = str.replace("\n", "?");
        }
        String strReplace = str.replace("��", ".");
        boolean z = false;
        char[] charArray = strReplace.toCharArray();
        int length = charArray.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (!Character.isISOControl(charArray[i])) {
                i++;
            } else {
                z = true;
                break;
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            for (char c2 : strReplace.toCharArray()) {
                if (!Character.isISOControl(c2)) {
                    sb.append(c2);
                }
            }
            strReplace = sb.toString();
        }
        return strReplace;
    }

    public void J() {
        GameEngine.getInstance().gameUI.interfaceRenderer.m();
    }

    public void K() {
        b((String) null, (String) null);
    }

    public void b(String str, String str2) {
        GameEngine.logInfo("closeBattleroom..");
        MultiplayerBattleroomActivity.finishActivity(str, str2);
        this.callbacks.d();
    }

    public synchronized void L() {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.allowLargeIncomingPackets) {
                c(networkConnection);
            }
        }
    }

    public synchronized void c(NetworkConnection networkConnection) {
        if (!this.isServer) {
            d("sendServerInfo: we are not a server!");
            return;
        }
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            gameOutputStream.writeStringUTF("com.corrodinggames.rts");
            gameOutputStream.writeInt(this.e);
            gameOutputStream.writeEnumOrdinalOrMinusOne(this.roomSettings.a);
            if (this.v) {
                gameOutputStream.writeStringUTF("<CHAT ONLY>");
            } else {
                gameOutputStream.writeStringUTF(this.roomSettings.b == null ? "<NULL>" : FileHelper.mapPath(this.roomSettings.b));
            }
            gameOutputStream.writeInt(this.roomSettings.c);
            gameOutputStream.writeInt(this.roomSettings.d);
            gameOutputStream.writeBoolean(this.roomSettings.e);
            gameOutputStream.writeInt(this.roomSettings.f);
            gameOutputStream.writeByte(8);
            gameOutputStream.writeBoolean(this.callbacks.a(networkConnection));
            gameOutputStream.writeBoolean(this.callbacks.b(networkConnection));
            gameOutputStream.writeInt(this.aw);
            gameOutputStream.writeInt(this.ax);
            gameOutputStream.writeInt(this.roomSettings.g);
            gameOutputStream.writeFloat(this.roomSettings.h);
            gameOutputStream.writeBoolean(this.roomSettings.i);
            gameOutputStream.writeBoolean(this.roomSettings.j);
            if (this.v) {
                gameOutputStream.writeBoolean(false);
            } else {
                gameOutputStream.writeBoolean(true);
                CustomUnitConfig.a(gameOutputStream);
            }
            gameOutputStream.writeBoolean(this.roomSettings.l);
            gameOutputStream.writeBoolean(this.roomSettings.m);
            gameOutputStream.writeBoolean(this.roomSettings.n);
            gameOutputStream.writeBoolean(this.roomSettings.o);
            gameOutputStream.writeBoolean(this.roomSettings.p);
            gameOutputStream.writeInt(this.roomSettings.q);
            a(networkConnection, gameOutputStream.buildPacketData(106));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized void a(NetworkConnection networkConnection, String str) {
        if (!this.isServer) {
            d("sendKick: we are not a server!");
            return;
        }
        d("kicking client reason:" + str);
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            gameOutputStream.writeStringUTF(str);
            a(networkConnection, gameOutputStream.buildPacketData(150));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized void d(NetworkConnection networkConnection) {
        if (!this.isServer) {
            d("sendIncorrectPassword: we are not a server!");
            return;
        }
        d("sendIncorrectPassword");
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            gameOutputStream.writeInt(0);
            a(networkConnection, gameOutputStream.buildPacketData(113));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void M() {
        if (this.isServer) {
            for (int i = 0; i < PlayerTeam.TEAM_ENEMIES; i++) {
                PlayerTeam playerTeamK = PlayerTeam.k(i);
                if (playerTeamK != null) {
                    if (this.v) {
                        playerTeamK.teamSortIndex = 0;
                    } else if (playerTeamK.addCredits()) {
                        playerTeamK.teamSortIndex = 100;
                    } else {
                        playerTeamK.teamSortIndex = playerTeamK.teamColorId;
                    }
                    if (playerTeamK.addCredits()) {
                        playerTeamK.teamAIGroupOverride = -1;
                    } else {
                        int teamNetworkId = playerTeamK.getTeamNetworkId();
                        if (playerTeamK.teamAIControlOverride != null) {
                            teamNetworkId = playerTeamK.teamAIControlOverride.intValue();
                        } else if (a(teamNetworkId, (PlayerTeam) null)) {
                            teamNetworkId = -1;
                        }
                        playerTeamK.teamAIGroupOverride = teamNetworkId;
                    }
                }
            }
            for (int i2 = 0; i2 < PlayerTeam.TEAM_ENEMIES; i2++) {
                PlayerTeam playerTeamK2 = PlayerTeam.k(i2);
                if (playerTeamK2 != null && playerTeamK2.teamAIGroupOverride == -1 && !playerTeamK2.addCredits()) {
                    playerTeamK2.teamAIGroupOverride = N();
                }
            }
        }
    }

    public int N() {
        for (int i = 0; i < 10; i++) {
            if (!f(i)) {
                return i;
            }
        }
        return -1;
    }

    public boolean f(int i) {
        for (int i2 = 0; i2 < PlayerTeam.TEAM_ENEMIES; i2++) {
            PlayerTeam playerTeamK = PlayerTeam.k(i2);
            if (playerTeamK != null && playerTeamK.teamAIGroupOverride == i && !playerTeamK.addCredits()) {
                return true;
            }
        }
        return false;
    }

    public boolean a(int i, PlayerTeam playerTeam) {
        for (int i2 = 0; i2 < PlayerTeam.TEAM_ENEMIES; i2++) {
            PlayerTeam playerTeamK = PlayerTeam.k(i2);
            if (playerTeamK != null && playerTeamK != playerTeam && playerTeamK.teamAIControlOverride != null && playerTeamK.teamAIControlOverride.intValue() == i && !playerTeamK.addCredits()) {
                return true;
            }
        }
        return false;
    }

    public void O() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (this.isServer) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = GameEngine.getInstance().lastTick;
            if (this.localPlayerTeam != null && !this.D) {
                this.localPlayerTeam.teamNetworkId = -99;
                this.localPlayerTeam.teamLastPingTime = jCurrentTimeMillis;
            }
            M();
            for (int i2 = 0; i2 < PlayerTeam.TEAM_NEUTRAL; i2++) {
                PlayerTeam playerTeamK = PlayerTeam.k(i2);
                if (playerTeamK != null) {
                    playerTeamK.getResourceAmount(this.localPlayerTeam == playerTeamK);
                    if (!this.gameHasBeenStarted) {
                    }
                    if (this.gameHasBeenStarted && !this.F && !playerTeamK.isTeamSpectator) {
                        boolean z = false;
                        if (playerTeamK.isTeamActiveCheck()) {
                            z = true;
                        }
                        long j = 60000;
                        if (playerTeamK.teamPingCount > 180000) {
                            j = 160000;
                        }
                        boolean z2 = false;
                        if (this.aa) {
                            if (playerTeamK.teamLastConnectionTime == -1) {
                                playerTeamK.teamLastConnectionTime = jCurrentTimeMillis;
                                playerTeamK.teamPingCount = i;
                            }
                            if ((this.ak || this.al) && !playerTeamK.isTeamAutoStartQueued) {
                                playerTeamK.teamLastConnectionTime = jCurrentTimeMillis;
                                playerTeamK.teamPingCount = i;
                            }
                            if (playerTeamK.teamLastConnectionTime + j < jCurrentTimeMillis) {
                                z2 = true;
                            }
                        }
                        if (playerTeamK.isTeamAutoStartQueued != z2) {
                            playerTeamK.isTeamAutoStartQueued = z2;
                        }
                        if (z2) {
                            z = true;
                            if (!playerTeamK.isTeamAutoStart) {
                                if (!(playerTeamK.isTeamWipedOut || playerTeamK.isTeamDefeatedTech || playerTeamK.isTeamNetworkActive || playerTeamK.addCredits())) {
                                    playerTeamK.isTeamAutoStart = true;
                                }
                            }
                        }
                        if (playerTeamK.isTeamNetworkActive != z) {
                            if (z && !playerTeamK.isTeamWipedOut && !playerTeamK.isTeamDefeatedTech && !playerTeamK.isTeamConnectionActive && !playerTeamK.addCredits()) {
                                String str = "-t [Sharing control due to disconnect]";
                                if (z2) {
                                    str = "-t [Sharing control due to afk]";
                                }
                                GameEngine.logInfo(playerTeamK.teamName + " - " + str);
                                if (PlayerTeam.updateNetworkTeamData(playerTeamK.teamColorId, true) > 1) {
                                    a((NetworkConnection) null, playerTeamK, playerTeamK.teamName, str);
                                }
                            }
                            playerTeamK.isTeamNetworkActive = z;
                        }
                    }
                }
            }
        }
    }

    public void P() {
        if (this.au == 0) {
            this.au = System.currentTimeMillis();
        }
    }

    public void Q() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        this.au = 0L;
        e((NetworkConnection) null);
    }

    public void e(NetworkConnection networkConnection) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (!this.isServer) {
            d("sendUpdatePlayer: we are not a server!");
            return;
        }
        O();
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection2 = (NetworkConnection) it.next();
            if (networkConnection2.allowLargeIncomingPackets) {
                GameOutputStream gameOutputStream = new GameOutputStream(networkConnection2.E);
                try {
                    gameOutputStream.writeInt(networkConnection2.getPlayerTeamId());
                    int i = PlayerTeam.TEAM_NEUTRAL;
                    boolean z = false;
                    if (gameOutputStream.getMaxSize() >= 90) {
                        boolean z2 = false;
                        if (gameOutputStream.getMaxSize() >= 141) {
                            z2 = true;
                            if (this.gameHasBeenStarted && networkConnection2.Q) {
                                z = true;
                            }
                            gameOutputStream.writeBoolean(z);
                        }
                        gameOutputStream.writeInt(i);
                        gameOutputStream.beginBlockInternal("teams", z2);
                    } else {
                        i = 8;
                        if (!this.v) {
                            d("sendUpdatePlayer: warning saving with lower team count");
                        }
                    }
                    for (int i2 = 0; i2 < i; i2++) {
                        PlayerTeam playerTeamK = PlayerTeam.k(i2);
                        gameOutputStream.writeBoolean(playerTeamK != null);
                        if (playerTeamK != null) {
                            int i3 = 0;
                            if (playerTeamK instanceof AIController) {
                                i3 = 1;
                            }
                            gameOutputStream.writeInt(i3);
                            if (z) {
                                playerTeamK.updateTeam(gameOutputStream);
                            } else {
                                playerTeamK.writeToStream(gameOutputStream);
                            }
                        }
                    }
                    if (gameOutputStream.getMaxSize() >= 90) {
                        gameOutputStream.endBlock("teams");
                    }
                    gameOutputStream.writeInt(this.roomSettings.d);
                    gameOutputStream.writeInt(this.roomSettings.c);
                    gameOutputStream.writeBoolean(this.roomSettings.e);
                    gameOutputStream.writeInt(this.roomSettings.f);
                    gameOutputStream.writeByte(5);
                    gameOutputStream.writeInt(this.aw);
                    gameOutputStream.writeInt(this.ax);
                    gameOutputStream.writeInt(this.roomSettings.g);
                    gameOutputStream.writeFloat(this.roomSettings.h);
                    gameOutputStream.writeBoolean(this.roomSettings.i);
                    gameOutputStream.writeBoolean(this.roomSettings.j);
                    gameOutputStream.writeBoolean(false);
                    gameOutputStream.writeBoolean(this.roomSettings.l);
                    gameOutputStream.writeBoolean(this.al);
                    int i4 = -1;
                    if (networkConnection == networkConnection2 && networkConnection2.E <= 26) {
                        i4 = 1000;
                    }
                    networkConnection2.Q = true;
                    a(networkConnection2, gameOutputStream.writeBytesWithLength(115, i4));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public void a(NetworkConnection networkConnection, int i, int i2) {
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            gameOutputStream.writeByte(0);
            gameOutputStream.writeInt(i);
            gameOutputStream.writeInt(i2);
            a(networkConnection, gameOutputStream.buildPacketData(4));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public synchronized boolean R() {
        if (S()) {
            this.p = true;
            this.roomSettings.d = 0;
            return true;
        }
        return false;
    }

    public synchronized boolean S() throws InterruptedException {
        if (this.B) {
            b("Started singleplayer");
        }
        GameEngine gameEngine = GameEngine.getInstance();
        r();
        this.B = true;
        this.isServer = true;
        this.F = true;
        this.roomSettings.a = gameEngine.getGameMode();
        this.roomSettings.b = gameEngine.getSaveGameName();
        aa();
        this.localPlayerTeam = gameEngine.playerTeam;
        MultiplayerBattleroomActivity.updateUI();
        this.m = gameEngine.settingsEngine.networkPort;
        d("singleplayer server started");
        return true;
    }

    private void aA() {
        this.roomSettings.q = Utility.getRandomIntInRange(1, 1000000000);
    }

    public synchronized boolean b(boolean z) throws IllegalAccessException, InterruptedException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (this.B) {
            throw new RuntimeException("networking already started");
        }
        q();
        this.B = true;
        this.isServer = true;
        aa();
        aA();
        GameEngine gameEngine = GameEngine.getInstance();
        c(z);
        MultiplayerBattleroomActivity.updateUI();
        this.m = gameEngine.settingsEngine.networkPort;
        DisabledSteamEngine.a().i();
        this.aE = new ConnectionAcceptor(this);
        try {
            this.aE.a(false);
            this.aD = new Thread(this.aE);
            this.aD.setDaemon(true);
            this.aD.start();
            if (1 != 0) {
                this.aG = new ConnectionAcceptor(this);
                try {
                    this.aG.a(true);
                    this.aF = new Thread(this.aG);
                    this.aF.start();
                } catch (IOException e) {
                    e.printStackTrace();
                    gameEngine.runOnMainThread("Could not open udp port:" + this.m + ", check this port is not in use or change the port in the game settings", 1);
                    b("Could not open udp port");
                    return false;
                }
            }
            am();
            if (this.q) {
                MasterServerClient.createServerAsync();
            }
            this.aV = null;
            if (r) {
                MasterServerClient.getOwnInfoFromMasterServerAsync();
            }
            d("server started");
            return true;
        } catch (IOException e2) {
            e2.printStackTrace();
            gameEngine.runOnMainThread("Could not open tcp port:" + this.m + ", check this port is not in use or change the port in the game settings", 1);
            b("Could not open tcp port");
            return false;
        }
    }

    public void c(boolean z) {
        int activeTeamCount;
        this.isServer = true;
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.localPlayerTeam == null) {
            com.corrodinggames.rts.game.e eVar = null;
            if (!z) {
                activeTeamCount = PlayerTeam.getActiveTeamCount();
                if (activeTeamCount == -1) {
                    throw new RuntimeException("playerId is -1 for server player");
                }
            } else {
                eVar = this.bk;
                activeTeamCount = this.bk.teamId;
            }
            if (eVar == null) {
                eVar = new com.corrodinggames.rts.game.e(activeTeamCount);
                eVar.teamName = this.playerName;
                gameEngine.playerTeam = eVar;
            }
            this.localPlayerTeam = eVar;
        }
        if (this.keepAliveTimer == null) {
            GameEngine.logInfo("pingerTask starting");
            this.keepAliveTimer = new KeepAliveTimer(this);
            this.aH = new Timer();
            this.aH.schedule(this.keepAliveTimer, 100L, 100L);
        } else {
            GameEngine.logInfo("pingerTask already active");
        }
        MultiplayerBattleroomActivity.updateUI();
    }

    public boolean T() {
        return GameEngine.getInstance().settingsEngine.isUdpInMultiplayerEnabled;
    }

    public SocketConnector a(String str, boolean z, Runnable runnable) {
        SocketConnector socketConnector = new SocketConnector(str, z, runnable);
        socketConnector.b();
        return socketConnector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v104, types: [java.net.Socket] */
    public static Socket b(String str, boolean z) throws NetworkException, NumberFormatException, IOException {
        NetworkConnection networkConnection;
        String str2;
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.logInfo("Connect to server: " + str + " (force tcp:" + z + ")");
        boolean z2 = false;
        String strTrim = str.trim();
        if (strTrim.startsWith("get|")) {
            String[] strArrSplit = strTrim.split("\\|");
            try {
                String str3 = strArrSplit[0];
                String str4 = strArrSplit[1];
                int i = Integer.parseInt(strArrSplit[2]);
                boolean z3 = Boolean.parseBoolean(strArrSplit[3]);
                Integer.parseInt(strArrSplit[4]);
                if (z3) {
                    gameEngine.networkEngine.n = null;
                    final Object obj = new Object();
                    PasswordHandler passwordHandler2 = new PasswordHandler() { // from class: com.corrodinggames.rts.gameFramework.j.ad.1
                        @Override // com.corrodinggames.rts.gameFramework.j.PasswordHandler
                        public void a(String str5) {
                            GameEngine gameEngine2 = GameEngine.getInstance();
                            GameEngine.logInfo("Entered password");
                            if (gameEngine2.networkEngine.isServer) {
                                GameEngine.setTeamChat("Cannot enter a password when we are a server");
                            } else {
                                gameEngine2.networkEngine.n = str5;
                            }
                            synchronized (obj) {
                                obj.notify();
                            }
                        }

                        @Override // com.corrodinggames.rts.gameFramework.j.PasswordHandler
                        public void a() {
                            synchronized (obj) {
                                obj.notify();
                            }
                        }
                    };
                    GameEngine.logInfo("Asking for password..");
                    synchronized (obj) {
                        a(passwordHandler2);
                        try {
                            obj.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (gameEngine.networkEngine.n == null) {
                        GameEngine.getScaledValue("No password entered");
                        throw new NetworkException();
                    }
                    GameEngine.logInfo("Password has been entered");
                }
                String str5 = null;
                if (z3) {
                    str5 = gameEngine.networkEngine.n;
                    if (str5 == null) {
                        throw new IOException("This server requires a password but no password was provided");
                    }
                }
                final Object obj2 = new Object();
                ConnectionResult connectionResult = new ConnectionResult() { // from class: com.corrodinggames.rts.gameFramework.j.ad.2
                    @Override // com.corrodinggames.rts.gameFramework.j.ConnectionResult
                    /* renamed from: a */
                    public void setResolvedAddress(String str6) {
                        super.setResolvedAddress(str6);
                        synchronized (obj2) {
                            obj2.notify();
                        }
                    }

                    @Override // com.corrodinggames.rts.gameFramework.j.ConnectionResult
                    /* renamed from: a */
                    public void setError(String str6, ConnectionErrorType connectionErrorType, Exception exc) {
                        super.setError(str6, connectionErrorType, exc);
                        synchronized (obj2) {
                            obj2.notify();
                        }
                    }
                };
                synchronized (obj2) {
                    MasterServerClient.getGameServerInfoFromMasterServerAsync(connectionResult, str4, i, str5);
                    try {
                        obj2.wait(15000L);
                    } catch (InterruptedException e2) {
                    }
                }
                if (connectionResult.errorMessage != null) {
                    throw new IOException(connectionResult.errorMessage);
                }
                if (connectionResult.resolvedAddress == null) {
                    throw new IOException("Failed to get game server info.");
                }
                return b(connectionResult.resolvedAddress, z);
            } catch (NumberFormatException e3) {
                e3.printStackTrace();
                throw new IOException("Bad server connect string");
            }
        }
        if (strTrim.toLowerCase(java.util.Locale.ENGLISH).endsWith(".relay")) {
            strTrim = strTrim + ".corrodinggames.com";
        }
        if (strTrim.startsWith("[TCP]")) {
            strTrim = strTrim.substring("[TCP]".length());
            z = true;
        }
        if (strTrim.length() > 4 && !strTrim.contains(":") && !strTrim.contains(".") && !strTrim.equals("localhost") && !strTrim.contains("/") && !strTrim.contains("\\")) {
            String str6 = (VariableScope.nullOrMissingString + strTrim.charAt(0)) + ".relay.corrodinggames.com/" + strTrim;
            GameEngine.logInfo("Converting connect string to: " + str6);
            strTrim = str6;
        }
        gameEngine.networkEngine.L = null;
        if (strTrim.contains("/") || strTrim.contains("\\")) {
            int iIndexOf = strTrim.indexOf("/");
            int iIndexOf2 = strTrim.indexOf("\\");
            if (iIndexOf == -1) {
                iIndexOf = strTrim.length();
            }
            if (iIndexOf2 == -1) {
                iIndexOf2 = strTrim.length();
            }
            int iMin = Utility.min(iIndexOf, iIndexOf2);
            String strTrim2 = strTrim.substring(iMin + 1).trim();
            if (!strTrim2.equals(VariableScope.nullOrMissingString)) {
                gameEngine.networkEngine.L = strTrim2;
            }
            strTrim = strTrim.substring(0, iMin);
        }
        String str7 = strTrim;
        int i2 = 5123;
        String[] strArrSplit2 = strTrim.split(":");
        if (strArrSplit2.length > 1) {
            str7 = null;
            for (int i3 = 0; i3 < strArrSplit2.length - 1; i3++) {
                if (str7 == null) {
                    str2 = VariableScope.nullOrMissingString;
                } else {
                    str2 = str7 + ":";
                }
                str7 = str2 + strArrSplit2[i3];
            }
            String str8 = strArrSplit2[strArrSplit2.length - 1];
            try {
                i2 = Integer.parseInt(str8);
            } catch (NumberFormatException e4) {
                String str9 = "Bad port number:" + str8;
                e4.printStackTrace();
                throw new IOException(str9);
            }
        }
        if (!z && gameEngine.networkEngine.T()) {
            z2 = true;
        }
        int i4 = 7000;
        GameEngine.logInfo(VariableScope.nullOrMissingString);
        GameEngine.logInfo("===============================");
        GameEngine.logInfo("Connect to: " + strTrim);
        if (!z2) {
            networkConnection = new Socket();
            GameEngine.logInfo("connecting to Server.. (tcp)");
        } else {
            networkConnection = new NetworkConnection();
            GameEngine.logInfo("connecting to Server.. (udp)");
            i4 = 5000;
        }
        networkConnection.setTcpNoDelay(true);
        try {
            try {
                networkConnection.connect(new InetSocketAddress(InetAddress.getByName(str7), i2), i4);
                return networkConnection;
            } catch (UnknownHostException e5) {
                String str10 = "Failed to connect to host";
                if (z2) {
                    str10 = str10 + " (udp)";
                }
                GameEngine.logInfo("UnknownHostException.." + str10);
                e5.printStackTrace();
                throw new IOException(str10, e5);
            } catch (IOException e6) {
                String str11 = "Failed to connect to host";
                if (z2) {
                    str11 = str11 + " (udp)";
                }
                String str12 = str11 + " - " + e6.getMessage();
                GameEngine.logInfo("IOException.." + str12);
                e6.printStackTrace();
                throw new IOException(str12, e6);
            }
        } catch (IllegalArgumentException e7) {
            GameEngine.getScaledValue("IllegalArgumentException..Incorrect server format");
            e7.printStackTrace();
            throw new IOException("Incorrect server format", e7);
        }
    }

    public void U() {
        final GameEngine gameEngine = GameEngine.getInstance();
        final MenuDialog menuDialogA = MenuDialog.a(Locale.get("menus.ingame.multiplayerReconnect.message", new Object[0]), false);
        menuDialogA.a(Locale.get("menus.ingame.resume", new Object[0]), new UIEventHandler() { // from class: com.corrodinggames.rts.gameFramework.j.ad.3
            @Override // com.corrodinggames.rts.gameFramework.f.a.UIEventHandler
            public boolean a(UIEvent uIEvent) {
                menuDialogA.i();
                return true;
            }
        });
        menuDialogA.a(Locale.get("menus.ingame.reconnect", new Object[0]), new UIEventHandler() { // from class: com.corrodinggames.rts.gameFramework.j.ad.4
            @Override // com.corrodinggames.rts.gameFramework.f.a.UIEventHandler
            public boolean a(UIEvent uIEvent) throws InterruptedException {
                menuDialogA.i();
                NetworkEngine.this.V();
                return true;
            }
        });
        menuDialogA.a(Locale.get("menus.ingame.disconnect", new Object[0]), new UIEventHandler() { // from class: com.corrodinggames.rts.gameFramework.j.ad.5
            @Override // com.corrodinggames.rts.gameFramework.f.a.UIEventHandler
            public boolean a(UIEvent uIEvent) {
                menuDialogA.i();
                gameEngine.isPositionInBounds(new Runnable() { // from class: com.corrodinggames.rts.gameFramework.j.ad.5.1
                    @Override // java.lang.Runnable
                    public void run() throws InterruptedException {
                        NetworkEngine.this.b("already disconnected");
                        gameEngine.gameUI.interfaceRenderer.l();
                    }
                });
                return true;
            }
        });
        gameEngine.gameUI.a(menuDialogA);
        this.bx = true;
    }

    public synchronized boolean V() throws InterruptedException {
        Socket socket = this.socket;
        if (socket == null) {
            GameEngine.logInfo("reconnectToServer: lastConnectedTo==null");
            return false;
        }
        GameEngine.logInfo("reconnectToServer attempted");
        if (this.B) {
            GameEngine.logInfo("reconnectToServer: disconnecting");
            b("reconnecting");
        }
        if (socket.getInetAddress() == null) {
            GameEngine.logInfo("reconnectToServer: lastConnectedTo.getInetAddress()==null");
            return false;
        }
        String str = socket.getInetAddress().getHostAddress() + ":" + socket.getPort();
        GameEngine.logInfo("reconnectToServer: connecting to: " + str);
        try {
            return a(b(str, false));
        } catch (NetworkException e) {
            e.printStackTrace();
            return false;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public synchronized boolean a(Socket socket) throws IllegalAccessException, InterruptedException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (this.B) {
            b("starting new");
        }
        if (socket == null) {
            throw new RuntimeException("connectedSocket==null");
        }
        q();
        GameEngine.getInstance();
        this.m = socket.getPort();
        this.B = true;
        this.isServer = false;
        d("connected to Server..");
        NetworkConnection networkConnection = new NetworkConnection(this, socket);
        networkConnection.allowLargeIncomingPackets = true;
        networkConnection.startWorkers();
        this.sendQueue.add(networkConnection);
        f(networkConnection);
        am();
        this.socket = socket;
        return true;
    }

    public NetworkConnection c(PlayerTeam playerTeam) {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.player == playerTeam) {
                return networkConnection;
            }
        }
        return null;
    }

    public NetworkConnection d(PlayerTeam playerTeam) {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (!networkConnection.disconnecting && networkConnection.player == playerTeam) {
                return networkConnection;
            }
        }
        return null;
    }

    public NetworkConnection W() {
        if (this.isServer) {
            return null;
        }
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (!networkConnection.disconnecting) {
                return networkConnection;
            }
        }
        return null;
    }

    public void d(PacketData packetData) {
        if (!this.B) {
            GameEngine.logInfo("Skipping sendPacketToAll, not networked");
        } else {
            i(packetData);
        }
    }

    private void i(PacketData packetData) {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.allowLargeIncomingPackets && !networkConnection.disconnecting && !networkConnection.isRelayServer) {
                networkConnection.enqueuePacket(packetData);
            }
        }
    }

    public void e(PacketData packetData) {
        if (!this.B) {
            GameEngine.logInfo("Skipping sendPacketToAllIncludingRelay, not networked");
            return;
        }
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection = (NetworkConnection) it.next();
            if (networkConnection.allowLargeIncomingPackets && !networkConnection.disconnecting) {
                networkConnection.enqueuePacket(packetData);
            }
        }
    }

    public void f(PacketData packetData) {
        if (!this.B) {
            GameEngine.logInfo("Skipping sendPacketToServer, not networked");
        } else {
            if (this.isServer) {
                throw new RuntimeException("We are a server");
            }
            d(packetData);
        }
    }

    public void g(PacketData packetData) {
        if (!this.B) {
            GameEngine.logInfo("Skipping sendPacketToClients, not networked");
        } else {
            if (!this.isServer) {
                throw new RuntimeException("We are not a server");
            }
            e(packetData);
        }
    }

    public void h(PacketData packetData) {
        if (!this.B) {
            GameEngine.logInfo("Skipping sendPacketToClients, not networked");
        } else {
            if (!this.isServer) {
                throw new RuntimeException("We are not a server");
            }
            d(packetData);
        }
    }

    public void a(NetworkConnection networkConnection, PacketData packetData) {
        if (!this.B) {
            GameEngine.logInfo("Skipping sendPacketOnConnection, not networked");
        } else {
            networkConnection.enqueuePacket(packetData);
        }
    }

    public void X() {
        if (this.isServer) {
            d("registerConnection: We are a server");
        }
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            h((NetworkConnection) it.next());
        }
    }

    /* renamed from: Y */
    public void getNextUnitId() throws SocketException {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.settingsEngine.networkClientId = null;
        if (this.S == null) {
            GameEngine.logInfo("generateNewClientId: serverUUID==null");
            this.S = "x";
        }
        Z();
        gameEngine.settingsEngine.save();
    }

    public String Z() throws SocketException {
        GameEngine gameEngine = GameEngine.getInstance();
        boolean z = false;
        if (gameEngine.settingsEngine.networkClientId == null) {
            z = true;
        }
        if (!this.by) {
            this.by = true;
            if (GameEngine.isPCVersion()) {
                String strAk = ak();
                if (!strAk.equals(gameEngine.settingsEngine.networkClientIdMachineKey)) {
                    if (gameEngine.settingsEngine.networkClientIdMachineKey != null) {
                        GameEngine.logInfo("Machine appears to have changed: " + gameEngine.settingsEngine.networkClientIdMachineKey + " vs " + strAk);
                    }
                    gameEngine.settingsEngine.networkClientIdMachineKey = strAk;
                    z = true;
                }
            }
        }
        if (z) {
            GameEngine.logInfo("new networkClientId needed");
            gameEngine.settingsEngine.networkClientId = UUID.randomUUID().toString();
            gameEngine.settingsEngine.save();
        }
        String str = gameEngine.settingsEngine.networkClientId;
        if (this.S == null) {
            throw new RuntimeException("getOwnClientIdHashed: serverUUID==null");
        }
        return Utility.truncate(str + this.S);
    }

    public void aa() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.settingsEngine.networkServerId = UUID.randomUUID().toString();
        gameEngine.settingsEngine.save();
    }

    public String ab() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.settingsEngine.networkServerId == null) {
            aa();
        }
        return gameEngine.settingsEngine.networkServerId;
    }

    public String ac() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.isServer) {
            return gameEngine.settingsEngine.networkServerId;
        }
        return this.S;
    }

    public void f(NetworkConnection networkConnection) {
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            int i = 1;
            if (GameEngine.isPCVersion()) {
                i = 2;
            }
            if (GameEngine.isDebugVersionStatic2) {
                i = 3;
            }
            gameOutputStream.writeStringUTF("com.corrodinggames.rts");
            gameOutputStream.writeInt(4);
            gameOutputStream.writeInt(this.e);
            gameOutputStream.writeInt(i);
            gameOutputStream.writeStringNullable(this.L);
            gameOutputStream.writeStringUTF(this.playerName);
            gameOutputStream.writeStringUTF(Locale.getLanguage());
            String str = VariableScope.nullOrMissingString;
            if (GameEngine.isNetworkServerStatic2) {
                str = str + "d";
            }
            gameOutputStream.writeStringUTF(str);
            a(networkConnection, gameOutputStream.buildPacketData(160));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void g(NetworkConnection networkConnection) {
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            GameEngine gameEngine = GameEngine.getInstance();
            gameOutputStream.writeStringUTF("com.corrodinggames.rts");
            gameOutputStream.writeInt(2);
            gameOutputStream.writeInt(this.e);
            gameOutputStream.writeInt(gameEngine.isPositionValid(true));
            gameOutputStream.writeStringUTF(gameEngine.getTeamColorEnemy());
            gameOutputStream.writeStringUTF(ab());
            gameOutputStream.writeInt(networkConnection.sessionRandomId);
            gameOutputStream.writeInt(this.W);
            gameOutputStream.writeInt(0);
            a(networkConnection, gameOutputStream.buildPacketData(161));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void h(NetworkConnection networkConnection) {
        GameEngine.logInfo("sendRegisterConnection...");
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            gameOutputStream.writeStringUTF("com.corrodinggames.rts");
            gameOutputStream.writeInt(5);
            gameOutputStream.writeInt(this.e);
            GameEngine gameEngine = GameEngine.getInstance();
            gameOutputStream.writeInt(gameEngine.isPositionValid(true));
            gameOutputStream.writeStringUTF(this.playerName);
            String strTruncate = null;
            if (this.n != null) {
                strTruncate = Utility.truncate(this.n);
            }
            gameOutputStream.writeStringNullable(strTruncate);
            gameOutputStream.writeStringUTF(gameEngine.getTeamColorEnemy());
            gameOutputStream.writeStringUTF(Z());
            gameOutputStream.writeInt(gameEngine.getTeamColorPlayerWithAlpha13());
            gameOutputStream.writeStringUTF(g(this.T));
            gameOutputStream.writeStringUTF(h(this.U));
            a(networkConnection, gameOutputStream.buildPacketData(110));
            this.bz = true;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String g(int i) {
        String str = (((((((((((VariableScope.nullOrMissingString + "c:" + i) + "m:" + ((i * 87) + 24)) + "0:" + (e(0) * 11 * i)) + "1:" + ((e(1) * 12) + i)) + "2:" + (e(2) * 13 * i)) + "3:" + ((e(3) * 14) + i)) + "4:" + (e(4) * 15 * i)) + "5:" + ((e(5) * 16) + i)) + "6:" + (e(6) * 17 * i)) + "7:" + (e(7) * 18 * i)) + "8:" + (e(8) * 19 * i)) + "t1:" + (PlayerTeam.TEAM_SELF.credits * 11.0d * i);
        int i2 = 5 * i;
        if (k() != e(this.roomSettings.c)) {
            i2 = 7 * i;
        }
        return str + "d:" + i2;
    }

    public String h(int i) {
        return Utility.toHexString(i);
    }

    public void ad() {
        if (this.isServer) {
            throw new RuntimeException("We are a server");
        }
        GameEngine gameEngine = GameEngine.getInstance();
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            gameOutputStream.writeBoolean(this.bG);
            gameOutputStream.writeBoolean(gameEngine.isLoading);
            f(gameOutputStream.buildPacketData(112));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void j(String str) {
        if (!this.isServer) {
            d("cannot send sendSystemMessage:" + str + ", we are not a server");
        } else if (!this.B || this.F) {
            d("cannot send sendSystemMessage:" + str + ", not networked");
        } else {
            GameEngine.logInfo("sendSystemMessage:" + str);
            a((NetworkConnection) null, (PlayerTeam) null, (String) null, str);
        }
    }

    public void k(String str) {
        m("-qc " + str);
    }

    public void l(String str) {
        boolean z = true;
        String lowerCase = null;
        if (str != null) {
            String strTrim = str.trim();
            if ((strTrim.startsWith("-") || strTrim.startsWith(".") || strTrim.startsWith("_")) && strTrim.length() >= 2) {
                String strTrim2 = strTrim.substring(1).trim();
                int iIndexOf = strTrim2.indexOf(" ");
                if (iIndexOf == -1) {
                    iIndexOf = strTrim2.length();
                }
                lowerCase = strTrim2.substring(0, iIndexOf).toLowerCase(java.util.Locale.ENGLISH);
            }
        }
        if ("share".equals(lowerCase)) {
            z = false;
        }
        if ("t".equals(lowerCase)) {
            z = false;
        }
        if (z) {
            str = "-t " + str;
        }
        m(str);
    }

    public void m(String str) {
        if (!this.B) {
            GameEngine.logInfo("sendChatMessage: not networked:" + str);
            b((NetworkConnection) null, -1, (String) null, str);
        } else {
            if (this.isServer) {
                a((NetworkConnection) null, this.localPlayerTeam, this.playerName, str);
                b((NetworkConnection) null, this.localPlayerTeam, this.playerName, str);
                return;
            }
            try {
                GameOutputStream gameOutputStream = new GameOutputStream();
                gameOutputStream.writeStringUTF(str);
                gameOutputStream.writeByte(0);
                f(gameOutputStream.buildPacketData(140));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void a(NetworkConnection networkConnection, PlayerTeam playerTeam, String str, String str2) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        a(networkConnection, playerTeam, str, str2, null);
    }

    public void a(NetworkConnection networkConnection, PlayerTeam playerTeam, String str, String str2, NetworkConnection networkConnection2) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        com.corrodinggames.rts.game.e eVar;
        try {
            boolean z = false;
            boolean z2 = false;
            String strN = n(str2);
            if ("t".equalsIgnoreCase(strN)) {
                if (playerTeam != null) {
                    z = true;
                    str2 = "[TEAM] " + str2.substring("-t".length());
                } else {
                    GameEngine.getScaledValue("toOnlyTeams failed team==null");
                }
            }
            if (playerTeam != null && "surrender".equalsIgnoreCase(strN)) {
                z = true;
                str2 = "[TEAM] " + str2;
            }
            if (playerTeam != null && "i".equalsIgnoreCase(strN)) {
                z2 = true;
                str2 = "[INFO] " + str2.substring("-i".length());
            }
            if (playerTeam != null && "qc".equalsIgnoreCase(strN)) {
                z2 = true;
                str2 = "[COMMAND] " + str2.substring("-qc".length());
            }
            if (!z2 && playerTeam != null && playerTeam != this.bj && playerTeam != this.bk && !this.callbacks.a(networkConnection, playerTeam, str2, z)) {
                z2 = true;
            }
            GameOutputStream gameOutputStream = new GameOutputStream();
            gameOutputStream.writeStringUTF(str2);
            gameOutputStream.writeByte(3);
            gameOutputStream.writeStringNullable(str);
            gameOutputStream.writeConnectionIdInt(networkConnection);
            int i = -1;
            if (playerTeam != null) {
                i = playerTeam.teamId;
            }
            gameOutputStream.writeInt(i);
            PacketData packetDataBuildPacketData = gameOutputStream.buildPacketData(141);
            if (z) {
                Iterator it = this.sendQueue.iterator();
                while (it.hasNext()) {
                    NetworkConnection networkConnection3 = (NetworkConnection) it.next();
                    if (networkConnection3.allowLargeIncomingPackets && !networkConnection3.disconnecting && (eVar = networkConnection3.player) != null && eVar.d(playerTeam)) {
                        networkConnection3.enqueuePacket(packetDataBuildPacketData);
                    }
                }
                PlayerTeam playerTeam2 = this.localPlayerTeam;
                if (playerTeam2 != null && playerTeam2.d(playerTeam)) {
                    b(networkConnection, i, str, str2);
                }
            } else if (z2) {
                GameEngine.getScaledValue("info message:" + c(str, str2));
            } else {
                if (networkConnection2 != null) {
                    a(networkConnection2, packetDataBuildPacketData);
                } else {
                    g(packetDataBuildPacketData);
                }
                b(networkConnection, i, str, str2);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String n(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if ((strTrim.startsWith("-") || strTrim.startsWith(".") || strTrim.startsWith("_")) && strTrim.length() >= 2) {
            String strTrim2 = strTrim.substring(1).trim();
            int iIndexOf = strTrim2.indexOf(" ");
            if (iIndexOf == -1) {
                iIndexOf = strTrim2.length();
            }
            return strTrim2.substring(0, iIndexOf).toLowerCase(java.util.Locale.ENGLISH);
        }
        return null;
    }

    public static String c(String str, String str2) {
        if (str != null) {
            return str + ": " + str2;
        }
        return str2;
    }

    public void o(String str) {
        String strConvertInlineBlocks = Locale.convertInlineBlocks(str);
        this.chatLog.a(-1, null, strConvertInlineBlocks, null);
        this.callbacks.a(-1, (String) null, strConvertInlineBlocks, (NetworkConnection) null);
        boolean z = false;
        if (this.gameHasBeenStarted) {
            z = true;
        }
        if (!this.B) {
            z = true;
        }
        if (z) {
            a((String) null, strConvertInlineBlocks);
            return;
        }
        String strC = c((String) null, strConvertInlineBlocks);
        if (!GameEngine.isPausedStatic2) {
            MultiplayerBattleroomActivity.addMessageToChatLog(strC);
        }
    }

    private void b(NetworkConnection networkConnection, int i, String str, String str2) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (!this.B && str2.startsWith("-i ")) {
            return;
        }
        if (!this.B && str2.startsWith("-qc ")) {
            return;
        }
        String strConvertInlineBlocks = Locale.convertInlineBlocks(str2);
        if (str != null) {
            if (strConvertInlineBlocks != null) {
                if (strConvertInlineBlocks.equals("-surrender")) {
                }
                if (this.localPlayerTeam == null || i < 0 || this.localPlayerTeam.teamId == i) {
                }
            }
            if (1 != 0) {
                d("New Message", str + ": " + strConvertInlineBlocks);
            }
        }
        NetworkConnection networkConnection2 = null;
        if (this.isServer) {
            networkConnection2 = networkConnection;
        }
        this.chatLog.a(i, str, strConvertInlineBlocks, networkConnection2);
        this.callbacks.a(i, str, strConvertInlineBlocks, networkConnection);
        boolean z = false;
        if (this.gameHasBeenStarted) {
            z = true;
        }
        if (!this.B) {
            z = true;
        }
        if (z) {
            a(str, strConvertInlineBlocks);
            return;
        }
        String strC = c(str, strConvertInlineBlocks);
        if (!GameEngine.isPausedStatic2) {
            MultiplayerBattleroomActivity.addMessageToChatLog(strC);
        }
    }

    public void a(NetworkConnection networkConnection, byte[] bArr, boolean z, boolean z2) {
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            GameOutputStream gameOutputStream = new GameOutputStream();
            gameOutputStream.writeByte(0);
            gameOutputStream.writeInt(gameEngine.currentTick);
            gameOutputStream.writeInt(gameEngine.lastTick);
            gameOutputStream.writeFloat(getDifficultyString());
            gameOutputStream.writeFloat(1.0f);
            gameOutputStream.writeBoolean(z);
            gameOutputStream.writeBoolean(z2);
            gameOutputStream.startBlock("gameSave");
            gameOutputStream.writeBytesRaw(bArr);
            gameOutputStream.endBlock("gameSave");
            a(networkConnection, gameOutputStream.buildPacketData(35));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void a(boolean z, boolean z2, boolean z3) {
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            GameOutputStream gameOutputStream = new GameOutputStream();
            gameOutputStream.writeByte(0);
            gameOutputStream.writeInt(gameEngine.currentTick);
            gameOutputStream.writeInt(gameEngine.lastTick);
            gameOutputStream.writeFloat(getDifficultyString());
            gameOutputStream.writeFloat(1.0f);
            gameOutputStream.writeBoolean(z);
            gameOutputStream.writeBoolean(z2);
            gameOutputStream.startBlock("gameSave");
            gameEngine.gameSaver.a(gameOutputStream);
            gameOutputStream.endBlock("gameSave");
            if (z) {
            }
            PacketData packetDataBuildPacketData = gameOutputStream.buildPacketData(35);
            d(packetDataBuildPacketData);
            if (z3) {
                if (!this.isServer) {
                    throw new RuntimeException("sendResyncSave: reloadCreatedSave: We are not a server");
                }
                packetDataBuildPacketData.networkConnection = this.localConnection;
                a(packetDataBuildPacketData);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean ae() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Q();
        L();
        return a((NetworkConnection) null, false);
    }

    public boolean a(NetworkConnection networkConnection, boolean z) {
        GameEngine.logInfo("Sending start game....");
        if (!this.isServer) {
            throw new RuntimeException("We are not a server");
        }
        GameEngine gameEngine = GameEngine.getInstance();
        GameOutputStream gameOutputStream = new GameOutputStream();
        try {
            gameOutputStream.writeByte(0);
            gameOutputStream.writeEnumOrdinalOrMinusOne(this.roomSettings.a);
            if (this.roomSettings.a == GameModeType.savedGame) {
                try {
                    gameEngine.gameSaver.a(this.roomSettings.b, gameOutputStream);
                    gameOutputStream.writeStringUTF("SAVE:" + this.roomSettings.b);
                } catch (IOException e) {
                    e.printStackTrace();
                    gameEngine.showDialog("Map error starting game", "Map error: " + e.getMessage());
                    return false;
                }
            } else if (this.roomSettings.a == GameModeType.customMap) {
                GameEngine.logInfo("Starting with custom map: " + l());
                try {
                    TileMap.writeMapStreamToOutput(this.az, gameOutputStream);
                    gameOutputStream.writeStringUTF("STEAM:" + l());
                } catch (IOException e2) {
                    e2.printStackTrace();
                    gameEngine.showDialog("Map error starting game", "Map error: " + e2.getMessage());
                    return false;
                }
            } else {
                gameOutputStream.writeStringUTF(l());
            }
            gameOutputStream.writeBoolean(z);
            PacketData packetDataBuildPacketData = gameOutputStream.buildPacketData(120);
            if (networkConnection == null) {
                g(packetDataBuildPacketData);
            } else {
                a(networkConnection, packetDataBuildPacketData);
            }
            if (!this.gameHasBeenStarted) {
                aB();
                return true;
            }
            return true;
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    public void af() throws InterruptedException {
        this.bc = true;
        GameEngine.logInfo("onStartGameFailed");
        if (this.isServer) {
            this.gameHasBeenStarted = false;
            j("Map load failed.");
        } else {
            b("Map load failed");
        }
    }

    private void aB() {
        this.aY = false;
        this.gameHasBeenStarted = true;
        this.bc = false;
        this.bd = false;
        GameEngine.logInfo("Starting new network game (" + ac() + ")");
        if (this.q && this.isServer) {
            MasterServerClient.updateServerAsync();
        }
        if (!GameEngine.isPausedStatic2) {
            MultiplayerBattleroomActivity.startGame();
        }
        this.callbacks.b();
    }

    public void ag() {
        d(5.0f);
    }

    public void d(float f) {
        if (!this.isServer) {
            throw new RuntimeException("We are not a server");
        }
        if (this.aZ) {
            return;
        }
        GameEngine.logInfo("Setting up return to battleroom timer...");
        this.ba = f;
        this.aZ = true;
        j("Game ended by host. Returning to battleroom in " + ((int) f) + " seconds...");
    }

    public void i(NetworkConnection networkConnection) {
        if (!this.isServer) {
            throw new RuntimeException("We are not a server");
        }
        try {
            GameOutputStream gameOutputStream = new GameOutputStream();
            gameOutputStream.writeByte(0);
            PacketData packetDataBuildPacketData = gameOutputStream.buildPacketData(122);
            if (networkConnection == null) {
                h(packetDataBuildPacketData);
            } else {
                a(networkConnection, packetDataBuildPacketData);
            }
            aC();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void aC() {
        this.aY = true;
    }

    private void aD() {
        GameEngine.logInfo("----- returnToBattleroom -----");
        this.aY = false;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.replayEngine.e();
        PlayerTeam playerTeam = this.localPlayerTeam;
        gameEngine.convertWorldToScreenX();
        s();
        this.localPlayerTeam = playerTeam;
        gameEngine.currentTick = 0;
        gameEngine.lastTick = 0;
        setPlayerName();
        PlayerTeam.staticUpdateTeamData();
        if (this.isServer) {
            aA();
        }
        J();
        if (this.q && this.isServer) {
            MasterServerClient.updateServerAsync();
        }
        if (!GameEngine.isPausedStatic2) {
        }
    }

    public String ah() throws SocketException {
        ArrayList arrayListAj = aj();
        if (arrayListAj == null || arrayListAj.size() == 0) {
            return null;
        }
        return (String) arrayListAj.get(0);
    }

    public String ai() throws SocketException {
        ArrayList arrayListAj = aj();
        if (arrayListAj == null || arrayListAj.size() == 0) {
            return null;
        }
        String str = VariableScope.nullOrMissingString;
        boolean z = true;
        Iterator it = arrayListAj.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (z) {
                z = false;
            } else {
                str = str + ", ";
            }
            str = str + str2;
        }
        return str;
    }

    public ArrayList aj() throws SocketException {
        ArrayList arrayListD;
        if (bA != null) {
            return new ArrayList(bA);
        }
        long jA = PerformanceProfiler.a();
        ArrayList arrayListD2 = d(true);
        if (arrayListD2 != null && arrayListD2.size() > 0) {
            arrayListD = arrayListD2;
        } else {
            arrayListD = d(false);
        }
        double dA = PerformanceProfiler.a(jA);
        if (dA > 2.0d) {
            GameEngine.getScaledValue("getLocalIpAddressList was slow, taking:" + PerformanceProfiler.a(dA));
        }
        if (dA > 10.0d && arrayListD != null && arrayListD.size() > 0) {
            GameEngine.logInfo("getLocalIpAddressList: creating cache");
            bA = new ArrayList(arrayListD);
        }
        return arrayListD;
    }

    public String ak() throws SocketException {
        String str = null;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (true) {
                if (!networkInterfaces.hasMoreElements()) {
                    break;
                }
                byte[] hardwareAddress = networkInterfaces.nextElement().getHardwareAddress();
                if (hardwareAddress != null) {
                    String strTrim = new String(hardwareAddress).trim();
                    if (strTrim.length() > 2) {
                        str = strTrim;
                        break;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (str != null) {
            return Utility.md5(str);
        }
        return "[blank]";
    }

    public ArrayList d(boolean z) throws SocketException {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        String string = inetAddressNextElement.getHostAddress().toString();
                        if (!string.contains("%")) {
                            if (!z) {
                                arrayList.add(string);
                            } else if (string.contains(".")) {
                                arrayList.add(string);
                            }
                        }
                    }
                }
            }
        } catch (SocketException e) {
            Log.d("RustedWarfare", e.toString());
        }
        return arrayList;
    }

    InetAddress al() {
        try {
            DhcpInfo dhcpInfo = ((WifiManager) GameEngine.getInstance().saveGameName.c("wifi")).getDhcpInfo();
            int i = (dhcpInfo.ipAddress & dhcpInfo.netmask) | (dhcpInfo.netmask ^ (-1));
            byte[] bArr = new byte[4];
            for (int i2 = 0; i2 < 4; i2++) {
                bArr[i2] = (byte) ((i >> (i2 * 8)) & 255);
            }
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void d(String str, String str2) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (GameEngine.isPausedStatic2) {
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.F || gameEngine.replayEngine.j()) {
            return;
        }
        boolean zIsActivityOpen = MultiplayerBattleroomActivity.isActivityOpen();
        GameView gameView = gameEngine.activity;
        if (gameView != null && !gameView.isContinuousRendering()) {
            zIsActivityOpen = true;
        }
        if (zIsActivityOpen) {
            if (this.bB) {
                i(2);
                return;
            }
            return;
        }
        NotificationManager notificationManager = (NotificationManager) gameEngine.saveGameName.c("notification");
        PendingIntent activity = PendingIntent.getActivity(gameEngine.saveGameName, 0, new Intent(gameEngine.saveGameName, (Class<?>) BaseActivity.class), 2);
        if (Build.VERSION.SDK_INT >= 11) {
            Notification.Builder builder = new Notification.Builder(gameEngine.saveGameName);
            builder.setContentTitle("Rusted Warfare Multiplayer");
            builder.setContentText(str + ": " + str2);
            builder.setSmallIcon(R.drawable.icon);
            builder.setContentIntent(activity);
            builder.setOngoing(false);
            builder.setAutoCancel(true);
            a(notificationManager);
            a(builder, "multiplayerChatId");
            notificationManager.notify(2, builder.getNotification());
            this.bB = true;
        }
    }

    public void am() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.B && gameEngine != null && gameEngine.isNetworkGameActive()) {
            aE();
        } else {
            i(1);
            i(2);
        }
    }

    private void a(Notification.Builder builder, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                builder.getClass().getDeclaredMethod("setChannelId", String.class).invoke(builder, str);
            } catch (Exception e) {
                GameEngine.setTeamChatColor("setChannelId failed", (Throwable) e);
            }
        }
    }

    private void a(NotificationManager notificationManager) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        a(notificationManager, "multiplayerChatId", "Multiplayer Chat");
        a(notificationManager, "multiplayerStatusId", "Multiplayer Status");
    }

    private void a(NotificationManager notificationManager, String str, String str2) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Class<?> cls = Class.forName("android.app.NotificationChannel");
                notificationManager.getClass().getDeclaredMethod("createNotificationChannel", cls).invoke(notificationManager, cls.getDeclaredConstructor(String.class, CharSequence.class, Integer.TYPE).newInstance(str, str2, 3));
            } catch (Exception e) {
                GameEngine.setTeamChatColor("Creating notification channel failed", (Throwable) e);
            }
        }
    }

    private void aE() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        if (GameEngine.isPausedStatic2) {
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        PendingIntent activity = PendingIntent.getActivity(gameEngine.saveGameName, 0, new Intent(gameEngine.saveGameName, (Class<?>) BaseActivity.class), 2);
        NotificationManager notificationManager = (NotificationManager) gameEngine.saveGameName.c("notification");
        if (Build.VERSION.SDK_INT >= 11) {
            if (Build.VERSION.SDK_INT >= 26) {
            }
            Notification.Builder builder = new Notification.Builder(gameEngine.saveGameName);
            builder.setContentTitle("Rusted Warfare Multiplayer");
            builder.setContentText("A multiplayer game is in progress");
            builder.setSmallIcon(R.drawable.icon);
            builder.setContentIntent(activity);
            builder.setOngoing(true);
            a(notificationManager);
            a(builder, "multiplayerStatusId");
            if (Build.VERSION.SDK_INT >= 16) {
                builder.build();
            }
            notificationManager.notify(1, builder.getNotification());
        }
    }

    private void i(int i) {
        if (GameEngine.isPausedStatic2) {
            return;
        }
        ((NotificationManager) GameEngine.getInstance().saveGameName.c("notification")).cancel(i);
    }

    public int an() {
        int i = 0;
        for (int i2 = 0; i2 < PlayerTeam.TEAM_NEUTRAL; i2++) {
            PlayerTeam playerTeamK = PlayerTeam.k(i2);
            if (playerTeamK != null && !playerTeamK.isTeamSpectator) {
                i++;
            }
        }
        return i;
    }

    public int ao() {
        int i = 0;
        for (int i2 = 0; i2 < PlayerTeam.TEAM_NEUTRAL; i2++) {
            if (PlayerTeam.k(i2) != null) {
                i++;
            }
        }
        return i;
    }

    public void e(PlayerTeam playerTeam) {
        if (this.isServer) {
            f(playerTeam);
        } else if (this.isProxyController) {
            k("-kick " + (playerTeam.teamId + 1));
        } else {
            GameEngine.getScaledValue("kickTeamAndAttachedPlayer: but not server or proxy controller");
        }
    }

    public void f(PlayerTeam playerTeam) {
        if (playerTeam instanceof AIController) {
            playerTeam.updateTeamActiveStatus();
        } else {
            if (this.localPlayerTeam == playerTeam) {
                GameEngine.setKeyState("kickTeamAndAttachedPlayer", "Cannot kick self");
                return;
            }
            NetworkConnection networkConnectionC = c(playerTeam);
            if (networkConnectionC == null) {
                g("Kick player: cannot find connection for team");
            } else {
                int i = GameEngine.getInstance().settingsEngine.banTimeInSecondsAfterKick;
                if (i > 0) {
                    writeSyncHeader(networkConnectionC, "Temporarily banned due to recent kick", i);
                }
                a(networkConnectionC, "Kicked by host");
                networkConnectionC.handleRemoteDisconnect("Kicked by host");
            }
            playerTeam.updateTeamActiveStatus();
        }
        P();
        MultiplayerBattleroomActivity.updateUI();
    }

    public void ap() throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!this.isServer) {
            GameEngine.setKeyState("addAIToGame", "We are not a server");
            return;
        }
        int activeTeamCount = PlayerTeam.getActiveTeamCount();
        if (activeTeamCount == -1) {
            gameEngine.runOnMainThread("No free slots for AI", 1);
        }
        AIController aIController = new AIController(activeTeamCount);
        aIController.teamName = "AI";
        aIController.teamColorId = activeTeamCount % 2;
        aIController.teamPingTime = this.roomSettings.f;
        aq();
        gameEngine.networkEngine.callbacks.a(aIController);
        gameEngine.networkEngine.e((NetworkConnection) null);
        MultiplayerBattleroomActivity.updateUI();
    }

    public boolean aq() {
        if (!this.isServer && this.B) {
            GameEngine.setKeyState("updateNamesOfAI", "We are not a server");
            return false;
        }
        boolean z = false;
        for (int i = 0; i < PlayerTeam.TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeamK = PlayerTeam.k(i);
            if (playerTeamK != null && getAIDifficultyString(playerTeamK)) {
                z = true;
            }
        }
        return z;
    }

    public void a(PlayerTeam playerTeam, int i) {
        synchronized (this.bC) {
            c(playerTeam, i);
        }
    }

    private void c(PlayerTeam playerTeam, int i) {
        if (playerTeam.teamId != i) {
            int i2 = playerTeam.teamId;
            int i3 = playerTeam.teamColorId;
            boolean z = false;
            if (i == -3) {
                z = true;
                i = PlayerTeam.getTeamCount();
                if (i == -1) {
                    e("No free spectator slots");
                    return;
                }
            }
            PlayerTeam playerTeamK = PlayerTeam.k(i);
            playerTeam.setTeamId(i);
            playerTeam.teamColorId = i3;
            if (z) {
                playerTeam.teamColorId = -3;
            }
            if (playerTeamK != null) {
                int i4 = playerTeamK.teamColorId;
                playerTeamK.setTeamId(i2);
                if (i4 == -3) {
                    playerTeamK.teamColorId = -3;
                } else {
                    playerTeamK.teamColorId = i3;
                }
            }
            M();
            P();
        }
    }

    public void a(TeamLayoutType teamLayoutType) {
        synchronized (this.bC) {
            b(teamLayoutType);
        }
    }

    private synchronized void b(TeamLayoutType teamLayoutType) {
        if (!GameEngine.getInstance().networkEngine.isServer) {
            GameEngine.logInfo("Not server");
            return;
        }
        if (teamLayoutType == TeamLayoutType.layout_2sides) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < PlayerTeam.TEAM_NEUTRAL; i++) {
                PlayerTeam playerTeamK = PlayerTeam.k(i);
                if (playerTeamK != null) {
                    arrayList.add(playerTeamK);
                }
            }
            Collections.shuffle(arrayList);
            int size = arrayList.size() / 2;
            if (arrayList.size() % 2 != 0) {
                size += Utility.getRandomIntInRange(0, 1);
            }
            if (size >= arrayList.size()) {
                size = arrayList.size();
            }
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                ((PlayerTeam) arrayList.get(i3)).setTeamId(i2);
                i2 += 2;
                ((PlayerTeam) arrayList.get(i3)).teamColorId = 0;
            }
            int i4 = 1;
            for (int i5 = 0 + size; i5 < arrayList.size(); i5++) {
                ((PlayerTeam) arrayList.get(i5)).setTeamId(i4);
                i4 += 2;
                ((PlayerTeam) arrayList.get(i5)).teamColorId = 1;
            }
        } else if (teamLayoutType == TeamLayoutType.layout_3sides) {
            ArrayList arrayList2 = new ArrayList();
            for (int i6 = 0; i6 < PlayerTeam.TEAM_NEUTRAL; i6++) {
                PlayerTeam playerTeamK2 = PlayerTeam.k(i6);
                if (playerTeamK2 != null) {
                    arrayList2.add(playerTeamK2);
                }
            }
            Collections.shuffle(arrayList2);
            int size2 = arrayList2.size() / 3;
            if (size2 >= arrayList2.size()) {
                size2 = arrayList2.size();
            }
            int i7 = 0;
            for (int i8 = 0; i8 < size2; i8++) {
                PlayerTeam playerTeam = (PlayerTeam) arrayList2.get(i8);
                playerTeam.setTeamId(i7);
                playerTeam.teamColorId = 0;
                i7 += 3;
                arrayList2.set(i8, null);
            }
            int size3 = 0 + size2;
            int size4 = size3 + (arrayList2.size() / 3);
            if (size4 >= arrayList2.size()) {
                size4 = arrayList2.size();
            }
            if (size3 >= arrayList2.size()) {
                size3 = arrayList2.size();
            }
            int i9 = 1;
            for (int i10 = size3; i10 < size4; i10++) {
                PlayerTeam playerTeam2 = (PlayerTeam) arrayList2.get(i10);
                playerTeam2.setTeamId(i9);
                playerTeam2.teamColorId = 1;
                i9 += 3;
                arrayList2.set(i10, null);
            }
            int size5 = size3 + size2;
            if (size5 >= arrayList2.size()) {
                size5 = arrayList2.size();
            }
            int i11 = 2;
            for (int i12 = size5; i12 < arrayList2.size(); i12++) {
                PlayerTeam playerTeam3 = (PlayerTeam) arrayList2.get(i12);
                if (i11 >= PlayerTeam.TEAM_NEUTRAL) {
                    playerTeam3.setTeamId(i11);
                    playerTeam3.teamColorId = 2;
                    i11 += 3;
                    arrayList2.set(i12, null);
                }
            }
            for (int i13 = 0; i13 < arrayList2.size(); i13++) {
                PlayerTeam playerTeam4 = (PlayerTeam) arrayList2.get(i13);
                if (playerTeam4 != null) {
                    for (int i14 = 0; i14 < PlayerTeam.TEAM_NEUTRAL; i14++) {
                        if (PlayerTeam.k(i14) == null) {
                            playerTeam4.setTeamId(i14);
                            playerTeam4.teamColorId = 2;
                            arrayList2.set(i13, null);
                        }
                    }
                }
            }
        } else if (teamLayoutType == TeamLayoutType.layout_ffa) {
            ArrayList arrayList3 = new ArrayList();
            for (int i15 = 0; i15 < PlayerTeam.TEAM_NEUTRAL; i15++) {
                PlayerTeam playerTeamK3 = PlayerTeam.k(i15);
                if (playerTeamK3 != null) {
                    arrayList3.add(playerTeamK3);
                }
            }
            Collections.shuffle(arrayList3);
            int i16 = 0;
            for (int i17 = 0; i17 < arrayList3.size(); i17++) {
                ((PlayerTeam) arrayList3.get(i17)).setTeamId(i16);
                ((PlayerTeam) arrayList3.get(i17)).teamColorId = i16;
                i16++;
            }
        } else if (teamLayoutType == TeamLayoutType.layout_spectators) {
            ArrayList arrayList4 = new ArrayList();
            for (int i18 = 0; i18 < PlayerTeam.TEAM_NEUTRAL; i18++) {
                PlayerTeam playerTeamK4 = PlayerTeam.k(i18);
                if (playerTeamK4 != null) {
                    arrayList4.add(playerTeamK4);
                }
            }
            Collections.shuffle(arrayList4);
            int i19 = 0;
            for (int i20 = 0; i20 < arrayList4.size(); i20++) {
                int teamCount = PlayerTeam.getTeamCount();
                if (teamCount != -1) {
                    ((PlayerTeam) arrayList4.get(i20)).setTeamId(teamCount);
                }
                ((PlayerTeam) arrayList4.get(i20)).teamColorId = -3;
                i19++;
            }
        } else {
            throw new RuntimeException("overrideTeamLayout: unhandled layout: " + teamLayoutType);
        }
        M();
    }

    public void a(PlayerTeam playerTeam, int i, Integer num) {
        String str = VariableScope.nullOrMissingString;
        if (num != null) {
            str = " " + num;
        }
        if (!this.isProxyController && this.localPlayerTeam == playerTeam) {
            k("-self_move " + (i + 1) + str);
        } else {
            k("-move " + (playerTeam.teamId + 1) + " " + (i + 1) + str);
        }
    }

    public void b(PlayerTeam playerTeam, int i) {
        if (i != -1) {
            i++;
        }
        if (!this.isProxyController && this.localPlayerTeam == playerTeam) {
            k("-self_team " + i);
        } else {
            k("-team " + (playerTeam.teamId + 1) + " " + i);
        }
    }

    public void g(PlayerTeam playerTeam) {
        if (!playerTeam.isTeamAlliedVictory) {
            playerTeam.isTeamAlliedVictory = true;
            String str = playerTeam.teamName;
            if (str == null) {
                str = "Player - " + (playerTeam.teamId + 1) + VariableScope.nullOrMissingString;
            }
            j(str + " is victorious!");
        }
    }

    public void h(PlayerTeam playerTeam) {
        String str;
        GameEngine gameEngine = GameEngine.getInstance();
        boolean z = false;
        String str2 = playerTeam.teamName;
        if (str2 == null) {
            str2 = "Player - " + (playerTeam.teamId + 1) + VariableScope.nullOrMissingString;
        }
        String str3 = str2 + " was defeated";
        if (!this.bb) {
            str = str3 + " (Team: " + playerTeam.getTeamColorName() + ")";
        } else {
            int teamById = PlayerTeam.getTeamById();
            str = str3 + " (" + teamById + " players remaining)";
            if (teamById == 1) {
                z = true;
            }
        }
        if (!gameEngine.isNetworkConnected() && gameEngine.currentTick < 60) {
            GameEngine.logInfo("Not showing defeated message: " + str);
            str = null;
        }
        if (playerTeam.isTeamVictory) {
            str = null;
        }
        if (str != null) {
            j(str);
        }
        if (z) {
            PlayerTeam.updateTeamWipeStatus();
        }
    }

    public void i(PlayerTeam playerTeam) {
        String str;
        String str2;
        GameEngine gameEngine = GameEngine.getInstance();
        String str3 = playerTeam.teamName;
        if (str3 == null) {
            str3 = "Player - " + (playerTeam.teamId + 1) + VariableScope.nullOrMissingString;
        }
        boolean z = false;
        if (gameEngine.currentTick < 10) {
            str = str3 + " had no starting units";
        } else {
            str = str3 + " has been wiped out";
        }
        if (!this.bb) {
            str2 = str + " (Team: " + playerTeam.getTeamColorName() + ")";
        } else {
            int teamById = PlayerTeam.getTeamById();
            str2 = str + " (" + teamById + " players remaining)";
            if (teamById == 1) {
                z = true;
            }
        }
        if (!gameEngine.isNetworkConnected() && gameEngine.currentTick < 60) {
            GameEngine.logInfo("Not showing defeated message: " + str2);
            str2 = null;
        }
        if (playerTeam.isTeamVictory) {
            str2 = null;
        }
        if (playerTeam.addCredits()) {
            str2 = null;
        }
        if (str2 != null) {
            j(str2);
        }
        if (z) {
            PlayerTeam.updateTeamWipeStatus();
        }
    }

    public synchronized void ar() {
        if (this.bD != null) {
            this.bD.cancel();
            this.bD = null;
        }
    }

    public synchronized void as() {
        if (this.q && this.isServer && this.bD == null) {
            this.bD = new Timer();
            this.bD.schedule(new TimerTask() { // from class: com.corrodinggames.rts.gameFramework.j.ad.6
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    MasterServerClient.updateServerAsync();
                }
            }, 60000L, 60000L);
        }
    }

    public String at() throws SocketException {
        GameEngine gameEngine = GameEngine.getInstance();
        String str = VariableScope.nullOrMissingString;
        if (gameEngine.networkEngine.isServer && !gameEngine.networkEngine.F) {
            String strAi = gameEngine.networkEngine.ai();
            if (this.D) {
                if (this.E != null) {
                    str = str + this.E;
                }
            } else if (strAi != null) {
                String str2 = "Local IP address: " + strAi + " port: " + gameEngine.networkEngine.m;
                if (gameEngine.networkEngine.aV != null) {
                    if (!gameEngine.networkEngine.aV.booleanValue()) {
                        str2 = str2 + "\nUnable to get a public IP address, check your internet connection";
                    } else if (gameEngine.networkEngine.aT != null && gameEngine.networkEngine.aU != null) {
                        str2 = str2 + "\nYour public address is " + (gameEngine.networkEngine.aU.booleanValue() ? "<Open>" : "<CLOSED>") + " to the internet";
                    }
                } else {
                    str2 = str2 + "\nRetrieving your public IP...";
                }
                str = str + str2;
            } else {
                str = str + "You do not have a network connection";
            }
        }
        if (gameEngine.canStartNewGame()) {
            if (this.p) {
                str = str + "SandBox Mode!\nPlace any unit, Control all teams, Special powers";
            } else {
                str = str + "Local skirmish";
            }
        }
        boolean z = true;
        if (GameEngine.isDesktopVersion() && gameEngine.networkEngine.isServer) {
            z = false;
        }
        if (str.length() != 0) {
            str = str + "\n";
            if (GameEngine.isPCVersion()) {
                str = str + "\n";
            }
        }
        if (gameEngine.networkEngine.av || gameEngine.networkEngine.isServer) {
            if (z) {
                if (gameEngine.networkEngine.roomSettings.a != null) {
                    str = str + "Game Mode: " + gameEngine.networkEngine.roomSettings.a.a();
                }
                if (gameEngine.networkEngine.roomSettings.b != null) {
                    str = str + "\nMap: " + LevelSelectActivity.getMapName(gameEngine.networkEngine.roomSettings.b);
                }
            }
            str = (str + "\nStarting Credits: " + gameEngine.networkEngine.j()) + "\nFog: " + gameEngine.networkEngine.g();
            if (gameEngine.networkEngine.roomSettings.g != 1) {
                str = str + "\nStarting Units: " + gameEngine.networkEngine.h();
            }
            if (gameEngine.networkEngine.roomSettings.h != 1.0f) {
                str = str + "\n" + Utility.padString(gameEngine.networkEngine.roomSettings.h, 1) + "X income";
            }
            if (gameEngine.networkEngine.roomSettings.i) {
                str = str + "\nNo nukes";
            }
            if (gameEngine.networkEngine.roomSettings.l) {
                str = str + "\nShared control: On";
            }
            if (this.isServer) {
                if (gameEngine.networkEngine.n != null) {
                    str = str + "\nPassword Protection: On";
                }
                if (!gameEngine.networkEngine.q && !gameEngine.networkEngine.F) {
                    str = str + "\nServer Visibility: Hidden";
                }
                if (gameEngine.networkEngine.o && !gameEngine.networkEngine.F) {
                    ArrayList activeMods = gameEngine.modManager.getActiveMods();
                    str = str + "\n-- Required Mods: --\n";
                    int i = 0;
                    Iterator it = activeMods.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ModInfo modInfo = (ModInfo) it.next();
                        if (i > 2 && i < activeMods.size() - 1) {
                            str = str + VariableScope.nullOrMissingString + (activeMods.size() - i) + " more mods...";
                            break;
                        }
                        i++;
                        String paddedTitle = modInfo.getPaddedTitle();
                        paddedTitle.replace("\"", "'");
                        paddedTitle.replace(";", ".");
                        str = str + " mod: \"" + paddedTitle + "\"\n";
                    }
                }
            }
        }
        return str;
    }

    public String au() {
        if (!this.o) {
            return null;
        }
        ArrayList activeMods = GameEngine.getInstance().modManager.getActiveMods();
        String str = VariableScope.nullOrMissingString;
        int i = 0;
        Iterator it = activeMods.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ModInfo modInfo = (ModInfo) it.next();
            if (i != 0) {
                str = str + "; ";
            }
            if (i > 1 && i < activeMods.size() - 1) {
                str = str + VariableScope.nullOrMissingString + (activeMods.size() - i) + " more...";
                break;
            }
            i++;
            String paddedTitle = modInfo.getPaddedTitle();
            paddedTitle.replace(";", ".");
            str = str + paddedTitle;
        }
        return str;
    }

    public String av() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.networkEngine.roomSettings.b == null || gameEngine.networkEngine.roomSettings.a == null) {
            return null;
        }
        if (gameEngine.networkEngine.roomSettings.a == GameModeType.skirmishMap) {
            return "maps/skirmish/" + gameEngine.networkEngine.roomSettings.b;
        }
        if (gameEngine.networkEngine.roomSettings.a == GameModeType.customMap) {
            return "/SD/rusted_warfare_maps/" + gameEngine.networkEngine.roomSettings.b;
        }
        GameEngine.logInfo("getNetworkMapPath: unhandled type:" + gameEngine.networkEngine.roomSettings.a);
        return null;
    }

    public boolean aw() {
        return this.isServer || this.isProxyController;
    }

    public void a(String str, NetworkConnection networkConnection) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        GameEngine.logInfo("sendCommandError: " + str);
        if (networkConnection == null) {
            b((NetworkConnection) null, -1, (String) null, str);
        } else {
            a(null, null, null, str, networkConnection);
        }
    }

    public boolean b(NetworkConnection networkConnection, PlayerTeam playerTeam, String str, String str2) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        String str3;
        int i;
        PlayerTeam playerTeamK;
        String lowerCase = null;
        String strTrim = VariableScope.nullOrMissingString;
        String[] strArrSplit = new String[0];
        String strTrim2 = str2.trim();
        boolean z = false;
        if (strTrim2.startsWith("-qc ")) {
            strTrim2 = strTrim2.substring("-qc ".length()).trim();
            z = true;
        }
        if ((strTrim2.startsWith("-") || strTrim2.startsWith(".") || strTrim2.startsWith("_")) && strTrim2.length() >= 2) {
            String strTrim3 = strTrim2.substring(1).trim();
            int iIndexOf = strTrim3.indexOf(" ");
            if (iIndexOf == -1) {
                iIndexOf = strTrim3.length();
            }
            lowerCase = strTrim3.substring(0, iIndexOf).toLowerCase(java.util.Locale.ENGLISH);
            if (iIndexOf != -1 && strTrim3.length() >= iIndexOf + 1) {
                strTrim = strTrim3.substring(iIndexOf + 1).trim();
                strArrSplit = strTrim.split(" ");
            }
        }
        if (lowerCase == null) {
            return false;
        }
        if (z && !"self_move".equals(lowerCase) && !"self_team".equals(lowerCase)) {
            return false;
        }
        if ("pause".equals(lowerCase) || "unpause".equals(lowerCase)) {
            if (playerTeam == null) {
                a("[Could not find player]", networkConnection);
                return true;
            }
            if ((!this.isServer || playerTeam != this.localPlayerTeam) && !this.callbacks.b(networkConnection)) {
                a("[Only the host can change pause state]", networkConnection);
                return true;
            }
            if (!this.gameHasBeenStarted) {
                a("[Game not yet started]", networkConnection);
                return true;
            }
            boolean z2 = !this.al;
            if ("unpause".equals(lowerCase)) {
                z2 = false;
            }
            e(z2);
            return true;
        }
        if ("endgame".equals(lowerCase)) {
            if (playerTeam == null) {
                a("[Could not find player]", networkConnection);
                return true;
            }
            if (!this.isServer || playerTeam != this.localPlayerTeam) {
                a("[Only the host can end game]", networkConnection);
                return true;
            }
            if (!this.gameHasBeenStarted) {
                a("[Game not yet started]", networkConnection);
                return true;
            }
            ag();
            return true;
        }
        if ("teamlock".equals(lowerCase)) {
            if (playerTeam == null) {
                a("[Could not find player]", networkConnection);
                return true;
            }
            if ((!this.isServer || playerTeam != this.localPlayerTeam) && !this.callbacks.b(networkConnection)) {
                a("[Only the host can change teamlock]", networkConnection);
                return true;
            }
            if ("true".equalsIgnoreCase(strTrim) || "on".equalsIgnoreCase(strTrim)) {
                this.roomSettings.m = true;
                a("[teams are locked]", networkConnection);
                return true;
            }
            if ("false".equalsIgnoreCase(strTrim) || "off".equalsIgnoreCase(strTrim)) {
                this.roomSettings.m = false;
                a("[teams are unlocked]", networkConnection);
                return true;
            }
            a("[Expected true or false]", networkConnection);
            return true;
        }
        if ("roomlock".equals(lowerCase)) {
            if (playerTeam == null) {
                a("[Could not find player]", networkConnection);
                return true;
            }
            if (!this.isServer || playerTeam != this.localPlayerTeam) {
                a("[Only the host can change roomlock]", networkConnection);
                return true;
            }
            if ("true".equalsIgnoreCase(strTrim) || "on".equalsIgnoreCase(strTrim)) {
                this.roomSettings.p = true;
                a("[room is locked]", networkConnection);
                return true;
            }
            if ("false".equalsIgnoreCase(strTrim) || "off".equalsIgnoreCase(strTrim)) {
                this.roomSettings.p = false;
                a("[room is unlocked]", networkConnection);
                return true;
            }
            a("[Expected true or false]", networkConnection);
            return true;
        }
        if ("share".equals(lowerCase)) {
            if (playerTeam == null) {
                a("[Could not find player]", networkConnection);
                return true;
            }
            if (!this.roomSettings.l) {
                a("[Shared control is not enabled in this game]", networkConnection);
                return true;
            }
            if ("true".equalsIgnoreCase(strTrim) || "on".equalsIgnoreCase(strTrim)) {
                if (!playerTeam.isTeamConnectionActive) {
                    playerTeam.isTeamConnectionActive = true;
                    j("[shared control now on for " + str + "]");
                    return true;
                }
                j("[shared control already on for " + str + "]");
                return true;
            }
            if ("false".equalsIgnoreCase(strTrim) || "off".equalsIgnoreCase(strTrim)) {
                if (playerTeam.isTeamConnectionActive) {
                    playerTeam.isTeamConnectionActive = false;
                    j("[shared control now off for " + str + "]");
                    return true;
                }
                j("[shared control already off for " + str + "]");
                return true;
            }
            a("[Expected true or false]", networkConnection);
            return true;
        }
        if ("self_move".equals(lowerCase)) {
            if (playerTeam == null) {
                a("[Cannot Move - Player not found]", networkConnection);
                return true;
            }
            if (this.gameHasBeenStarted) {
                a("[Cannot Move '" + playerTeam.teamName + "' - Game has been started]", networkConnection);
                return true;
            }
            if (o()) {
                a("[Cannot Move '" + playerTeam.teamName + "' - Game is starting]", networkConnection);
                return true;
            }
            if (this.roomSettings.m) {
                a("[Cannot Move '" + playerTeam.teamName + "' - Teams locked]", networkConnection);
                return true;
            }
            if (strArrSplit.length > 0) {
                try {
                    int iIntValue = Integer.valueOf(strArrSplit[0]).intValue();
                    Integer numValueOf = null;
                    if (strArrSplit.length > 1) {
                        try {
                            numValueOf = Integer.valueOf(strArrSplit[1]);
                            if (numValueOf.intValue() != -1 && (numValueOf.intValue() < 1 || numValueOf.intValue() > 99)) {
                                a("[Cannot Move Team - Ally group - Out of range]", networkConnection);
                                return true;
                            }
                        } catch (NumberFormatException e) {
                            a("[Cannot Move '" + playerTeam.teamName + "' - ally group '" + strArrSplit[1] + "' is not a number]", networkConnection);
                            return true;
                        }
                    }
                    boolean z3 = false;
                    if (iIntValue - 1 == -3) {
                        if (!this.roomSettings.o) {
                            a("[Spectators are disabled on this server]", networkConnection);
                            return true;
                        }
                        synchronized (this.bC) {
                            iIntValue = PlayerTeam.getTeamCount();
                            if (iIntValue != -1) {
                                a(playerTeam, -3);
                            }
                        }
                        z3 = true;
                    }
                    int i2 = playerTeam.teamColorId;
                    boolean z4 = i2 == -3;
                    if (!z3) {
                        if (iIntValue < 1 || iIntValue > PlayerTeam.TEAM_NEUTRAL) {
                            a("[Cannot Move '" + playerTeam.teamName + "' - target slotId must between 1-" + PlayerTeam.TEAM_NEUTRAL + "]", networkConnection);
                            return true;
                        }
                        synchronized (this.bC) {
                            if (this.localPlayerTeam != playerTeam && (playerTeamK = PlayerTeam.k(iIntValue - 1)) != null && !playerTeamK.isTeamSpectator && !playerTeamK.addCredits()) {
                                a("[Cannot move '" + playerTeam.teamName + "' to slot: " + iIntValue + " - Player: " + playerTeamK.teamName + " is in that slot.]", networkConnection);
                                return true;
                            }
                            a(playerTeam, iIntValue - 1);
                        }
                    }
                    playerTeam.teamColorId = i2;
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == -1) {
                            playerTeam.teamColorId = playerTeam.teamId % 2;
                        } else {
                            playerTeam.teamColorId = numValueOf.intValue();
                        }
                    }
                    if (this.roomSettings.n) {
                        playerTeam.teamColorId = playerTeam.teamId % 2;
                    }
                    if (z3) {
                        playerTeam.teamColorId = -3;
                    }
                    if (z3) {
                        if (!z4) {
                            j("Player '" + playerTeam.teamName + "' is now a spectator");
                        }
                    } else {
                        j("Player '" + playerTeam.teamName + "' moved themselves to: " + iIntValue);
                    }
                    P();
                    MultiplayerBattleroomActivity.updateUI();
                    return true;
                } catch (NumberFormatException e2) {
                    a("[Cannot Move '" + playerTeam.teamName + "' - team '" + strArrSplit[0] + "' is not a number]", networkConnection);
                    return true;
                }
            }
            a("[Cannot Move '" + playerTeam.teamName + "' - No target]", networkConnection);
            return true;
        }
        if ("self_team".equals(lowerCase)) {
            if (playerTeam == null) {
                a("[Cannot Set Team - Player not found]", networkConnection);
                return true;
            }
            if (this.gameHasBeenStarted) {
                a("[" + playerTeam.teamName + ": Cannot Set Team - Game has been started]", networkConnection);
                return true;
            }
            if (o()) {
                a("[" + playerTeam.teamName + ": Cannot Set Team - Game is starting]", networkConnection);
                return true;
            }
            if (this.roomSettings.m) {
                a("[" + playerTeam.teamName + ": Cannot Set Team - Teams locked]", networkConnection);
                return true;
            }
            if (this.roomSettings.n) {
                return true;
            }
            try {
                int iIntValue2 = Integer.valueOf(strTrim).intValue();
                if (iIntValue2 == -1) {
                    i = playerTeam.teamId % 2;
                } else {
                    if (iIntValue2 < 1 || iIntValue2 > 99) {
                        a("[Cannot Set Team - Out of range]", networkConnection);
                        return true;
                    }
                    i = iIntValue2 - 1;
                }
                if (playerTeam.teamColorId != i) {
                    playerTeam.teamColorId = i;
                    a("Player '" + playerTeam.teamName + "' team changed to: " + iIntValue2, networkConnection);
                }
                P();
                MultiplayerBattleroomActivity.updateUI();
                return true;
            } catch (NumberFormatException e3) {
                m("'" + strTrim + "' is not a number");
                return true;
            }
        }
        if ("surrender".equals(lowerCase)) {
            if (!this.gameHasBeenStarted) {
                a("[Cannot Surrender - Game has not started]", networkConnection);
                return true;
            }
            if (playerTeam == null) {
                a("[Could not find player]", networkConnection);
                return true;
            }
            if (!playerTeam.isTeamAlly()) {
                playerTeam.updateTeamAllyStatus();
                boolean zIsTeamEnemy = playerTeam.isTeamEnemy();
                GameEngine.logInfo(str + ": Is voting to surrender (can surrender:" + zIsTeamEnemy + ", afk:" + playerTeam.isTeamAutoStartQueued + ", defeated:" + playerTeam.isTeamWipedOut + ", disconnected:" + playerTeam.isTeamActiveCheck() + ")");
                if (zIsTeamEnemy) {
                    str3 = VariableScope.nullOrMissingString;
                } else {
                    str3 = "(Cannot vote) ";
                }
            } else {
                GameEngine.logInfo(str + ": Is already voting to surrender but updating timestamp");
                playerTeam.updateTeamAllyStatus();
                str3 = "(Already voted) ";
            }
            a(networkConnection, playerTeam, str, "-t " + str3 + "[Votes to surrender " + (PlayerTeam.removeCredits(playerTeam.teamColorId) + "/" + PlayerTeam.removeUnitFromTeam(playerTeam.teamColorId)) + "]");
            return true;
        }
        return false;
    }

    public static void a(final PasswordHandler passwordHandler2) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.networkEngine != null) {
            gameEngine.networkEngine.callbacks.a(passwordHandler2);
        }
        if (GameEngine.isPausedStatic2) {
            return;
        }
        AppFrameworkUtils.postRunnable(new Runnable() { // from class: com.corrodinggames.rts.gameFramework.j.ad.7
            @Override // java.lang.Runnable
            public void run() {
                MultiplayerBattleroomActivity.showPasswordDialog(passwordHandler2);
            }
        });
    }

    public ArrayList ax() {
        ArrayList arrayListAddEnergy;
        synchronized (this.bC) {
            arrayListAddEnergy = PlayerTeam.addEnergy();
        }
        return arrayListAddEnergy;
    }

    public void e(boolean z) {
        this.al = z;
        if (this.al) {
            j("Game Paused");
        } else {
            j("Game unpaused");
        }
    }

    public void b(NetworkConnection networkConnection, String str) throws IOException {
        networkConnection.sendPacket(false, false, str);
    }

    public void c(NetworkConnection networkConnection, String str) {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection2 = (NetworkConnection) it.next();
            if (networkConnection2.relayConnection == networkConnection) {
                b(networkConnection2, str);
            }
        }
    }

    public NetworkConnection a(NetworkConnection networkConnection, int i, String str, String str2) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        GameEngine gameEngine = GameEngine.getInstance();
        NetworkConnection networkConnection2 = new NetworkConnection(this, new SteamSocket(networkConnection, i));
        networkConnection2.k = i;
        networkConnection2.relayConnection = networkConnection;
        networkConnection2.m = str;
        networkConnection2.forwardedIpAddress = str2;
        try {
            networkConnection2.startWorkers();
            gameEngine.networkEngine.sendQueue.add(networkConnection2);
            gameEngine.networkEngine.Q();
            return networkConnection2;
        } catch (IOException e) {
            e.printStackTrace();
            networkConnection2.handleRemoteDisconnect("crash");
            return null;
        }
    }

    public NetworkConnection a(NetworkConnection networkConnection, int i) {
        Iterator it = this.sendQueue.iterator();
        while (it.hasNext()) {
            NetworkConnection networkConnection2 = (NetworkConnection) it.next();
            if (networkConnection2.k == i && networkConnection2.relayConnection == networkConnection) {
                return networkConnection2;
            }
        }
        return null;
    }

    public static String p(String str) {
        String str2;
        String strReplace = str.trim().replace("\n", ".").replace("\r", ".").replace("\t", ".").replace("��", ".").replace(" ", "_");
        while (true) {
            str2 = strReplace;
            if (!str2.startsWith(".") && !str2.startsWith("-") && !str2.startsWith(" ")) {
                break;
            }
            strReplace = str2.substring(1);
        }
        StringBuilder sb = new StringBuilder();
        for (char c2 : str2.toCharArray()) {
            if (!Character.isISOControl(c2)) {
                sb.append(c2);
            }
        }
        return sb.toString();
    }

    public void a(ArrayList arrayList, final boolean z) {
        if (this.socketConnector != null) {
            GameEngine.logInfo("startJoinServerInternalThread: Already joining");
        } else if (arrayList.size() == 0) {
            GameEngine.logInfo("startJoinServerInternalThread: no servers");
        } else {
            this.socketConnector = a((String) arrayList.get(0), false, new Runnable() { // from class: com.corrodinggames.rts.gameFramework.j.ad.8
                @Override // java.lang.Runnable
                public void run() throws IllegalAccessException, InterruptedException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
                    GameEngine gameEngine = GameEngine.getInstance();
                    GameEngine.logInfo("startJoinServerInternalThread callback");
                    SocketConnector socketConnector = NetworkEngine.this.socketConnector;
                    NetworkEngine.this.socketConnector = null;
                    if (socketConnector == null) {
                        GameEngine.logInfo("startJoinServerInternalThread callback gameConnector==null");
                        return;
                    }
                    if (socketConnector.errorMessage != null) {
                        GameEngine.logInfo("startJoinServerInternalThread failed to connect: " + socketConnector.errorMessage);
                        if (z) {
                            gameEngine.networkEngine.b("Reconnect failed: " + socketConnector.errorMessage);
                            NetworkEngine.this.b("Reconnect failed", "reconnect failed");
                            gameEngine.setGameModeInfo("Reconnect failed", "Reconnect failed: " + socketConnector.errorMessage);
                            gameEngine.getTeamColorShared("Reconnect failed: " + socketConnector.errorMessage);
                            return;
                        }
                        return;
                    }
                    try {
                        gameEngine.networkEngine.b("starting new");
                        gameEngine.networkEngine.a(socketConnector.connectedSocket);
                    } catch (IOException e) {
                        gameEngine.showDialog(e.getMessage(), "Connection failed");
                        e.printStackTrace();
                    }
                }
            });
        }
    }
}
