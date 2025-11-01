package com.corrodinggames.rts.a;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/* renamed from: com.corrodinggames.rts.a.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/a/b.class */
public class DebugSocketConnection implements Runnable {

    /* renamed from: a */
    Socket socket;

    /* renamed from: b */
    final /* synthetic */ DebugSocketServer server;

    public DebugSocketConnection(DebugSocketServer debugSocketServer, Socket socket) {
        this.server = debugSocketServer;
        this.socket = socket;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        String line;
        try {
            try {
                PrintWriter printWriter = new PrintWriter(this.socket.getOutputStream(), true);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.socket.getInputStream()));
                while (this.server.running && (line = bufferedReader.readLine()) != null) {
                    printWriter.print(DebugSocketServer.executeCommand(line));
                    printWriter.flush();
                }
            } catch (IOException e) {
                e.printStackTrace();
                try {
                    this.socket.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        } finally {
            try {
                this.socket.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
    }
}
