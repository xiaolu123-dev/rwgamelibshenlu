package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.gameFramework.GameEngine;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketException;

/* renamed from: com.corrodinggames.rts.gameFramework.j.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/d.class */
final class ReceiveWorker implements Runnable {

    /* renamed from: a */
    Boolean running;

    /* renamed from: b */
    final /* synthetic */ NetworkConnection networkConnection;

    private ReceiveWorker(NetworkConnection networkConnection) {
        this.networkConnection = networkConnection;
        this.running = true;
    }

    @Override // java.lang.Runnable
    /* renamed from: run */
    public void runReceiveLoop() throws IllegalAccessException, InterruptedException, InstantiationException, ClassNotFoundException, IOException, IllegalArgumentException, InvocationTargetException {
        String message;
        GameEngine.clearTempDirectory();
        Thread.currentThread().setName("ReceiveWorker-" + this.networkConnection.getDisplayIpAddress());
        try {
            readPacketsLoop();
        } catch (EOFException e) {
            this.networkConnection.logErrorWithException("network:ReceiveWorker: EOF reading packet", e);
        } catch (IOException e2) {
            if (!this.networkConnection.disconnecting) {
                e2.printStackTrace();
            }
            if (GameEngine.isDebugVersionStatic2 && (e2 instanceof SocketException) && !this.networkConnection.disconnecting) {
                GameEngine gameEngine = GameEngine.getInstance();
                if (!gameEngine.networkEngine.isServer && gameEngine.networkEngine.gameHasBeenStarted && (message = e2.getMessage()) != null && message.contains("EBADF")) {
                    gameEngine.getTeamColorShared("Warning: This disconnect likely due to iOS removing sockets of background apps. Avoid minimising the game in multiplayer. Note: Games can be rejoined.");
                }
            }
            this.networkConnection.logInfo("network:ReceiveWorker: " + e2.getMessage());
        } catch (OutOfMemoryError e3) {
            GameEngine.printStackTrace(e3);
            this.networkConnection.logInfo("network:ReceiveWorker OutOfMemoryError: " + e3.getMessage());
        }
        this.networkConnection.handleTimeoutDisconnect(true, false);
    }

    /* renamed from: a */
    void readPacketsLoop() throws IllegalAccessException, InterruptedException, InstantiationException, IOException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        DataInputStream dataInputStream = new DataInputStream(this.networkConnection.socket.getInputStream());
        while (this.running.booleanValue() && !this.networkConnection.disconnecting && !this.networkConnection.socket.isClosed()) {
            int i = dataInputStream.readInt();
            int i2 = dataInputStream.readInt();
            if (i > 20000000) {
                this.networkConnection.getRecentPingMs("readData(): new packet of type:" + i2 + " has size of:" + i);
            }
            if (i > 10000) {
                int i3 = 50000000;
                if (this.networkConnection.networkEngine.isServer) {
                    i3 = 1000000;
                }
                if (!this.networkConnection.allowLargeIncomingPackets) {
                    i3 = 10000;
                }
                if (i > i3) {
                    this.networkConnection.getRecentPingMs("Requested packet too large rejecting (max:" + i3 + ")");
                    return;
                }
            }
            if (i < 0) {
                this.networkConnection.getRecentPingMs("Requested packet negative size:" + i + " rejecting");
                return;
            }
            PacketData packetData = new PacketData(i2);
            packetData.data = new byte[i];
            this.networkConnection.bytesReadSoFar = 0;
            this.networkConnection.bytesReadTotalCurrentPacket = i;
            int i4 = 0;
            packetData.networkConnection = this.networkConnection;
            while (i4 < i && !this.networkConnection.disconnecting) {
                int i5 = dataInputStream.read(packetData.data, i4, i - i4);
                if (i5 == -1) {
                    this.networkConnection.getRecentPingMs("we got to the end of the stream?!?");
                    return;
                }
                i4 += i5;
                this.networkConnection.bytesReadIterations++;
                this.networkConnection.bytesReadSoFar = i4;
            }
            this.networkConnection.bytesReadTotalCurrentPacket = 0;
            this.networkConnection.bytesReadSoFar = 0;
            if (!this.networkConnection.disconnecting) {
                if (packetData.typeId > 100) {
                    this.networkConnection.networkEngine.c(packetData);
                } else {
                    this.networkConnection.networkEngine.recvQueue.add(packetData);
                }
            }
        }
    }
}
