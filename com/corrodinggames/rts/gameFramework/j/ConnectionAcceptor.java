package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.net.ReliableServerSocket;
import com.corrodinggames.rts.gameFramework.net.SocketAcceptancePolicy;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ao */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ao.class */
public class ConnectionAcceptor implements Runnable {
    public static boolean b = true;
    private final NetworkEngine r;
    ServerSocket d;
    int e;
    boolean f;
    boolean o;
    boolean p;
    boolean q;
    public final boolean a = false;
    volatile boolean c = true;
    long g = -1;
    final boolean h = false;
    final boolean i = true;
    final Object j = new Object();
    ArrayList k = new ArrayList();
    final Object l = new Object();
    int m = 0;
    int n = 0;

    ConnectionAcceptor(NetworkEngine networkEngine) {
        this.r = networkEngine;
    }

    public boolean a(InetAddress inetAddress, boolean z) {
        if (inetAddress == null) {
            GameEngine.logInfo("isIpAllowed: inetAddress==null");
            return true;
        }
        if (!b) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > this.g + 60000) {
            this.g = jCurrentTimeMillis;
            synchronized (this.l) {
                this.k.clear();
            }
            this.m = 0;
            this.n = 0;
            this.o = false;
            this.p = false;
            this.q = false;
        }
        synchronized (this.l) {
            boolean z2 = false;
            Iterator it = this.k.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ConnectionAttemptTracker connectionAttemptTracker = (ConnectionAttemptTracker) it.next();
                if (inetAddress.equals(connectionAttemptTracker.a)) {
                    connectionAttemptTracker.b++;
                    int i = 30;
                    if (this.n > 100) {
                        i = 10;
                    }
                    if (this.n > 250) {
                        i = 5;
                    }
                    if (connectionAttemptTracker.b > i) {
                        if (!connectionAttemptTracker.c) {
                            connectionAttemptTracker.c = true;
                            GameEngine.logInfo("DOS: Too many attempts:" + connectionAttemptTracker.b + " ip:" + inetAddress.toString());
                        }
                        if (connectionAttemptTracker.b > 300 && !connectionAttemptTracker.d) {
                            connectionAttemptTracker.d = true;
                            GameEngine.logInfo("DOS: Excessive attempts:" + connectionAttemptTracker.b + " ip:" + inetAddress.toString());
                        }
                        return false;
                    }
                    z2 = true;
                }
            }
            if (!z2) {
                if (z) {
                    this.m++;
                }
                if (this.k.size() > 200) {
                    ConnectionAttemptTracker connectionAttemptTracker2 = null;
                    Iterator it2 = this.k.iterator();
                    while (it2.hasNext()) {
                        ConnectionAttemptTracker connectionAttemptTracker3 = (ConnectionAttemptTracker) it2.next();
                        if (connectionAttemptTracker2 == null || connectionAttemptTracker2.b > connectionAttemptTracker3.b) {
                            connectionAttemptTracker2 = connectionAttemptTracker3;
                        }
                    }
                    if (connectionAttemptTracker2 != null) {
                        this.k.remove(connectionAttemptTracker2);
                    }
                }
                ConnectionAttemptTracker connectionAttemptTracker4 = new ConnectionAttemptTracker(this);
                connectionAttemptTracker4.a = inetAddress;
                this.k.add(connectionAttemptTracker4);
            }
            if (this.m > 500) {
                if (!this.p) {
                    this.p = true;
                    GameEngine.logInfo("DOS: Too many unique attempts: " + this.m + ". udp:" + this.f);
                    return false;
                }
                return false;
            }
            int i2 = 0;
            int i3 = 0;
            Iterator it3 = this.r.sendQueue.iterator();
            while (it3.hasNext()) {
                NetworkConnection networkConnection = (NetworkConnection) it3.next();
                i3++;
                if (networkConnection.inetAddress != null && inetAddress.equals(networkConnection.inetAddress)) {
                    i2++;
                }
            }
            int i4 = 20;
            if (i3 > 150) {
                i4 = 10;
            }
            if (i3 > 200) {
                i4 = 5;
            }
            if (i2 > i4) {
                if (!this.q) {
                    this.q = true;
                    GameEngine.logInfo("DOS: Too open connections from same ip:" + inetAddress.toString() + " (count:" + i2 + ") max:" + i4);
                    return false;
                }
                return false;
            }
            if (i3 > 300) {
                if (!this.o) {
                    this.o = true;
                    GameEngine.logInfo("DOS: Too open connections locking down:" + inetAddress.toString() + " (count:" + i3 + ")");
                    return false;
                }
                return false;
            }
            this.n++;
            return true;
        }
    }

    public void a() {
        this.r.d("Recreating server socket " + (this.f ? "udp" : "tcp"));
        synchronized (this.j) {
            if (this.d != null) {
                try {
                    this.d.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                this.d = null;
            }
            if (!this.c) {
                throw new IOException("recreate on non-active socket");
            }
            a(this.f);
        }
    }

    public void a(boolean z) {
        this.e = this.r.m;
        this.r.d("starting socket.. " + (z ? "udp" : "tcp") + " port: " + this.e);
        this.f = z;
        if (!z) {
            this.d = new ServerSocket(this.e);
            return;
        }
        ReliableServerSocket reliableServerSocket = new ReliableServerSocket(this.r.m, 0, null, true);
        reliableServerSocket.setAcceptancePolicy(new SocketAcceptancePolicy() { // from class: com.corrodinggames.rts.gameFramework.j.ao.1
            @Override // com.corrodinggames.rts.gameFramework.net.SocketAcceptancePolicy
            /* renamed from: a */
            public boolean shouldAcceptPeer(SocketAddress socketAddress) {
                if (socketAddress instanceof InetSocketAddress) {
                    return ConnectionAcceptor.this.a(((InetSocketAddress) socketAddress).getAddress(), false);
                }
                GameEngine.logInfo("AcceptFilter: Unhandled SocketAddress type:" + socketAddress.getClass().getName());
                return true;
            }
        });
        this.d = reliableServerSocket;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        GameEngine.clearTempDirectory();
        Thread.currentThread().setName("NewConnectionWorker-" + (this.f ? "udp" : "tcp") + " - " + this.e);
        int i = 0;
        int i2 = 0;
        this.r.d("reading..");
        while (this.c) {
            try {
                Socket socketAccept = this.d.accept();
                try {
                    socketAccept.setTcpNoDelay(true);
                    socketAccept.setSoTimeout(15000);
                    String hostAddress = "<unknown>";
                    InetAddress inetAddress = socketAccept.getInetAddress();
                    if (inetAddress != null) {
                        hostAddress = inetAddress.getHostAddress();
                    }
                    if (!a(inetAddress, true)) {
                        socketAccept.close();
                    } else {
                        NetworkConnection networkConnection = new NetworkConnection(this.r, socketAccept);
                        String str = "Accepted new connection id:" + networkConnection.connectionId + ".. (ip:" + hostAddress + ")";
                        if (this.f) {
                            str = str + " (udp)";
                        }
                        this.r.d(str);
                        networkConnection.h = this.f;
                        networkConnection.inetAddress = inetAddress;
                        networkConnection.startWorkers();
                        this.r.sendQueue.add(networkConnection);
                    }
                } catch (IOException e) {
                    GameEngine.logInfo("Got IOException on new player connection");
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                if (this.c) {
                    GameEngine gameEngine = GameEngine.getInstance();
                    i++;
                    GameEngine.logInfo("ServerSocket-accept(" + (this.f ? "udp" : "tcp") + ") failed: " + e2.getMessage() + " (closed:" + this.d.isClosed() + ")");
                    if (i > 100) {
                        GameEngine.logInfo("Too many server socket fails");
                        b();
                        return;
                    }
                    try {
                        a();
                        if (i2 < 3 && gameEngine.networkEngine.resetSyncState() > 0) {
                            String str2 = "Warning: server socket got closed and needed to be recreated, players were likely disconnected (but can rejoin).";
                            if (GameEngine.isDebugVersionStatic2) {
                                str2 = str2 + "\n This likely due to iOS removing sockets of background apps. Avoid minimising the game when hosting.";
                            }
                            GameEngine.getInstance().getTeamColorShared(str2);
                            i2++;
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        GameEngine.getInstance().getTeamColorShared("Warning server socket got closed and could not be recreated");
                        b();
                        return;
                    }
                } else {
                    GameEngine.logInfo("ServerSocket-accept(" + (this.f ? "udp" : "tcp") + "): Got expected IOException after closed socket");
                    return;
                }
            }
        }
    }

    public void b() {
        synchronized (this.j) {
            this.c = false;
            if (this.d != null) {
                try {
                    this.d.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                this.d = null;
            }
        }
    }
}
