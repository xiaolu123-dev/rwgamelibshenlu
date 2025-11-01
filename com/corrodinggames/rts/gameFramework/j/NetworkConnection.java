package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.appFramework.MultiplayerBattleroomActivity;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: com.corrodinggames.rts.gameFramework.j.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/c.class */
public class NetworkConnection {

    /* renamed from: W */
    private final NetworkEngine networkEngine;

    /* renamed from: c */
    public int connectionId;

    /* renamed from: d */
    public Socket socket;

    /* renamed from: e */
    InetAddress inetAddress;
    public long g;
    public boolean h;
    public boolean i;

    /* renamed from: j */
    public NetworkConnection relayConnection;

    /* renamed from: l */
    PacketData lastPacket;
    public String m;

    /* renamed from: n */
    public String forwardedIpAddress;
    public String o;

    /* renamed from: p */
    public boolean allowLargeIncomingPackets;

    /* renamed from: q */
    public boolean trackLastPacket;

    /* renamed from: r */
    public boolean optimizeSplitContinuation;

    /* renamed from: s */
    public boolean isRelayServer;

    /* renamed from: t */
    public boolean isRelayLinked;

    /* renamed from: u */
    public boolean isDirectClient;

    /* renamed from: v */
    public boolean isDirectServer;

    /* renamed from: w */
    public boolean isForwarded;
    public int x;
    public int y;

    /* renamed from: z */
    public com.corrodinggames.rts.game.e player;

    /* renamed from: F */
    ReceiveWorker receiveWorker;

    /* renamed from: G */
    SendWorker sendWorker;

    /* renamed from: H */
    Thread receiveThread;

    /* renamed from: I */
    Thread sendThread;
    public String L;

    /* renamed from: M */
    public int sessionRandomId;
    public boolean N;
    public boolean O;

    /* renamed from: P */
    public int bytesReadIterations;
    public boolean Q;

    /* renamed from: R */
    public int commandCounter;

    /* renamed from: S */
    public long commandWindowStartMs;

    /* renamed from: T */
    public boolean commandLimitReached;

    /* renamed from: U */
    volatile int bytesReadTotalCurrentPacket;

    /* renamed from: V */
    volatile int bytesReadSoFar;

    /* renamed from: a */
    volatile boolean disconnecting = false;

    /* renamed from: b */
    volatile boolean localDisconnectRequested = false;

    /* renamed from: f */
    ConcurrentLinkedQueue outgoingPackets = new ConcurrentLinkedQueue();
    public int k = -1;
    int A = -1;
    long B = -1;
    boolean C = false;
    boolean D = false;
    public int E = 999999;

    /* renamed from: J */
    boolean inputClosed = false;

    /* renamed from: K */
    boolean outputClosed = false;

    public NetworkConnection(NetworkEngine networkEngine, Socket socket) {
        this.networkEngine = networkEngine;
        this.socket = socket;
        synchronized (this.networkEngine.aQ) {
            this.connectionId = this.networkEngine.aP;
            this.networkEngine.aP++;
        }
        this.sessionRandomId = Utility.getRandomIntInRange(1, 1000000);
    }

    /* renamed from: a */
    public boolean disconnectWithMessage() {
        if (this.commandWindowStartMs < System.currentTimeMillis() - 10000) {
            this.commandWindowStartMs = System.currentTimeMillis();
            this.commandCounter = 0;
        }
        if (this.commandCounter > 100) {
            if (!this.commandLimitReached) {
                this.commandLimitReached = true;
                logInfo("Command limit was reached");
                return true;
            }
            return true;
        }
        this.commandCounter++;
        return false;
    }

    /* renamed from: b */
    public int logDebug() {
        if (this.B == -1) {
            return -2;
        }
        if (this.B < System.currentTimeMillis() - 5000) {
            return -1;
        }
        return this.A;
    }

    /* renamed from: c */
    int getPlayerTeamId() {
        com.corrodinggames.rts.game.e eVar = this.player;
        if (eVar != null) {
            return eVar.teamId;
        }
        return -1;
    }

    /* renamed from: d */
    public synchronized void startWorkers() {
        this.sendWorker = new SendWorker(this);
        this.sendThread = new Thread(this.sendWorker);
        this.sendThread.setDaemon(true);
        this.sendThread.start();
        this.receiveWorker = new ReceiveWorker(this);
        this.receiveThread = new Thread(this.receiveWorker);
        this.receiveThread.setDaemon(true);
        this.receiveThread.start();
    }

    /* renamed from: i */
    private void performDisconnectCleanup() {
        com.corrodinggames.rts.game.e eVar;
        this.disconnecting = true;
        if (this.networkEngine.isServer && !this.networkEngine.n() && (eVar = this.player) != null) {
            this.player = null;
            if (this.networkEngine.d(eVar) == null) {
                eVar.updateTeamActiveStatus();
                this.networkEngine.P();
                MultiplayerBattleroomActivity.updateUI();
            }
        }
        if (this.receiveThread != null) {
            this.receiveThread.interrupt();
        }
        this.networkEngine.b(this);
        this.allowLargeIncomingPackets = false;
        if (this.trackLastPacket) {
            this.networkEngine.c(this, "Closing");
        }
    }

    /* renamed from: j */
    private synchronized void requestLocalDisconnect() {
        if (this.disconnecting) {
            return;
        }
        this.localDisconnectRequested = true;
        if (this.sendWorker != null) {
            this.sendWorker.notifySendLoop();
        }
        if (this.receiveThread != null) {
            this.receiveThread.interrupt();
        }
        this.networkEngine.b(this);
    }

    /* renamed from: a */
    public void handleRemoteDisconnect(String str) {
        GameOutputStream gameOutputStream = new GameOutputStream();
        if (str == null) {
            str = "NULL";
        }
        try {
            gameOutputStream.writeStringUTF(str);
            enqueuePacket(gameOutputStream.buildPacketData(111));
            requestLocalDisconnect();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void handleTimeoutDisconnect(boolean z, boolean z2) throws IOException {
        sendPacket(z, z2, "Time out");
    }

    /* renamed from: e */
    public String getPlayerDisplayName() {
        String str = "<null>";
        if (this.player != null) {
            str = this.player.teamName;
        }
        return str;
    }

    /* renamed from: f */
    public String getIpAddress() {
        InetAddress inetAddress;
        if (this.relayConnection != null) {
            return this.forwardedIpAddress;
        }
        try {
            Socket socket = this.socket;
            if (socket != null && (inetAddress = socket.getInetAddress()) != null) {
                return inetAddress.getHostAddress();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public String getDisplayIpAddress() {
        if (this.relayConnection != null) {
            return this.forwardedIpAddress == null ? "<forwarded unknown>" : this.forwardedIpAddress;
        }
        String hostAddress = "<no socket>";
        try {
            Socket socket = this.socket;
            if (socket != null) {
                hostAddress = "<no bond socket>";
                InetAddress inetAddress = socket.getInetAddress();
                if (inetAddress != null) {
                    hostAddress = inetAddress.getHostAddress();
                }
            }
            return hostAddress;
        } catch (Exception e) {
            e.printStackTrace();
            return "<socket error>";
        }
    }

    /* renamed from: a */
    public synchronized void sendPacket(boolean z, boolean z2, String str) throws IOException {
        if (!this.disconnecting) {
            logInfo("handleRemoteDisconnect");
            String str2 = null;
            if (this.player != null) {
                str2 = this.player.teamName;
            }
            String str3 = null;
            if (this.player != null) {
                String str4 = "player";
                String str5 = VariableScope.nullOrMissingString;
                if (this.player.addCredits()) {
                    str4 = "spectator";
                } else if (this.networkEngine.gameHasBeenStarted) {
                    str5 = this.player.addUnitToTeam(false, false) == 0 ? " (Had no units)" : " (Team " + this.player.getTeamColorName() + ")";
                }
                str3 = str4 + " '" + this.player.teamName + "' disconnected" + str5;
            } else if (this.allowLargeIncomingPackets) {
                if (this.isRelayServer && this.trackLastPacket) {
                    str3 = "relay server disconnected";
                } else {
                    str3 = "a player disconnected";
                }
            }
            if (!this.networkEngine.isServer) {
                str3 = "The server disconnected";
            }
            if (str3 != null && str != null) {
                str3 = str3 + "  (" + NetworkEngine.i(str) + ")";
            }
            performDisconnectCleanup();
            if (str3 != null) {
                boolean z3 = false;
                if (this.player != null && this.networkEngine.isServer && this.networkEngine.d(this.player) != null) {
                    z3 = true;
                }
                if (!z3) {
                    if (!this.networkEngine.isServer) {
                        this.networkEngine.f(str3);
                    } else {
                        this.networkEngine.j(str3);
                    }
                } else {
                    logInfo("Not sending: '" + str3 + "' still another active connection");
                }
            }
            this.networkEngine.callbacks.b(this, str2);
        } else {
            logInfo("handleRemoteDisconnect: connection is already disconnecting");
        }
        if (!z2 && this.sendWorker != null) {
            this.sendWorker.notifySendLoop();
        }
        if (z2) {
            this.inputClosed = true;
        }
        if (z) {
            this.outputClosed = true;
        }
        if (this.inputClosed && this.outputClosed) {
            try {
                this.socket.close();
            } catch (IOException e) {
                GameEngine.setTeamChatColor("Error while closing network socket", (Throwable) e);
            }
            this.sendThread = null;
            this.receiveThread = null;
            this.sendWorker = null;
            this.receiveWorker = null;
            if (this.outgoingPackets != null) {
                this.outgoingPackets.clear();
            }
        }
    }

    /* renamed from: a */
    public void logErrorWithException(String str, Throwable th) {
        GameEngine.setTeamChatColor(formatLogPrefix(str), th);
    }

    /* renamed from: b */
    public void getRecentPingMs(String str) {
        GameEngine.getScaledValue(formatLogPrefix(str));
    }

    /* renamed from: c */
    public void logInfo(String str) {
        GameEngine.logInfo(formatLogPrefix(str));
    }

    /* renamed from: d */
    public String formatLogPrefix(String str) {
        String str2 = "id:" + this.connectionId + ": " + str;
        com.corrodinggames.rts.game.e eVar = this.player;
        if (eVar != null) {
            str2 = str2 + " (Player:" + eVar.teamName + ")";
        }
        return str2;
    }

    /* renamed from: a */
    public void enqueuePacket(PacketData packetData) {
        if (this.sendWorker == null && this.disconnecting) {
            return;
        }
        this.sendWorker.enqueueOutgoingPacket(packetData);
    }

    /* renamed from: h */
    public boolean isConnected() {
        return !this.disconnecting;
    }

    public void finalize() throws IOException {
        try {
            if (this.socket == null || this.socket.isClosed()) {
                return;
            }
            GameEngine.logInfo("Connection::finalize called on unclosed socket (index:" + this.connectionId + ")");
            if (this.socket.getInetAddress() == null) {
                GameEngine.logInfo("Skipping possible steam socket");
            }
            try {
                this.socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (RuntimeException e2) {
            e2.printStackTrace();
        }
    }
}
