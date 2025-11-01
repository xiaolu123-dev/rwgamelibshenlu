package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.IOException;
import java.net.Socket;

/* renamed from: com.corrodinggames.rts.gameFramework.j.an */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/an.class */
public class SocketConnector implements Runnable {

    /* renamed from: a */
    String serverAddress;

    /* renamed from: b */
    boolean useUdp;

    /* renamed from: c */
    boolean isConnecting;

    /* renamed from: d */
    Thread connectThread;

    /* renamed from: e */
    public String errorMessage;

    /* renamed from: f */
    Runnable onCompleteCallback;

    /* renamed from: g */
    public Socket connectedSocket;

    /* renamed from: h */
    boolean cancelRequested = false;

    public SocketConnector(String str, boolean z, Runnable runnable) {
        this.serverAddress = str;
        this.useUdp = z;
        this.onCompleteCallback = runnable;
    }

    public boolean a() {
        if (!this.isConnecting) {
            return false;
        }
        this.cancelRequested = true;
        return true;
    }

    public void b() {
        this.isConnecting = true;
        this.connectThread = new Thread(this);
        this.connectThread.start();
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        try {
            try {
                this.connectedSocket = NetworkEngine.b(this.serverAddress, this.useUdp);
                this.isConnecting = false;
                if (!this.cancelRequested) {
                    this.onCompleteCallback.run();
                    return;
                }
                if (this.connectedSocket != null) {
                    try {
                        this.connectedSocket.close();
                        this.connectedSocket = null;
                        this.errorMessage = "cancelled";
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } catch (NetworkException e2) {
                GameEngine.logInfo("Cancelled connectSocketToServer");
                this.errorMessage = "CANCELLED";
                this.isConnecting = false;
                if (!this.cancelRequested) {
                    this.onCompleteCallback.run();
                    return;
                }
                if (this.connectedSocket != null) {
                    try {
                        this.connectedSocket.close();
                        this.connectedSocket = null;
                        this.errorMessage = "cancelled";
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
            } catch (IOException e4) {
                this.errorMessage = e4.getMessage();
                e4.printStackTrace();
                this.isConnecting = false;
                if (!this.cancelRequested) {
                    this.onCompleteCallback.run();
                    return;
                }
                if (this.connectedSocket != null) {
                    try {
                        this.connectedSocket.close();
                        this.connectedSocket = null;
                        this.errorMessage = "cancelled";
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            this.isConnecting = false;
            if (!this.cancelRequested) {
                this.onCompleteCallback.run();
            } else if (this.connectedSocket != null) {
                try {
                    this.connectedSocket.close();
                    this.connectedSocket = null;
                    this.errorMessage = "cancelled";
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
            }
            throw th;
        }
    }
}
