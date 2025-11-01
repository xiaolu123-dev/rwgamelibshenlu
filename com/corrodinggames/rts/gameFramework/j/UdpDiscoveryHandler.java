package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.corrodinggames.rts.gameFramework.j.af */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/af.class */
final class UdpDiscoveryHandler implements Runnable {
    boolean a;
    DatagramSocket b;
    Timer c;
    final /* synthetic */ NetworkEngine d;

    @Override // java.lang.Runnable
    public void run() throws IOException {
        try {
            this.d.d("starting socket for broadcast..");
            this.b = new DatagramSocket((SocketAddress) null);
            this.b.setReuseAddress(true);
            this.b.bind(new InetSocketAddress(this.d.udpPort));
            this.d.d("reading..");
            byte[] bArr = new byte[1500];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length);
            TimerTask timerTask = new TimerTask() { // from class: com.corrodinggames.rts.gameFramework.j.af.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() throws IOException {
                    if (!UdpDiscoveryHandler.this.d.isServer) {
                        UdpDiscoveryHandler.this.a();
                    }
                }
            };
            this.c = new Timer();
            this.c.scheduleAtFixedRate(timerTask, 20L, 5000L);
            while (this.a) {
                this.b.receive(datagramPacket);
                String str = new String(datagramPacket.getData(), datagramPacket.getOffset(), datagramPacket.getLength());
                this.d.d("accepted udp socket..");
                GameInputStream gameInputStream = new GameInputStream(str);
                if (!gameInputStream.readUTF().equals("com.corrodinggames.rts")) {
                    this.d.d("ignoring udp packet: MAGIC_GAME_ID doesn't match");
                } else {
                    int i = gameInputStream.readInt();
                    gameInputStream.readInt();
                    String utf = gameInputStream.readUTF();
                    if (utf.equals("ping")) {
                        this.d.d("got ping");
                        if (this.d.isServer) {
                            GameOutputStream gameOutputStream = new GameOutputStream();
                            gameOutputStream.writeStringUTF("com.corrodinggames.rts");
                            gameOutputStream.writeInt(this.d.e);
                            gameOutputStream.writeInt(0);
                            gameOutputStream.writeStringUTF("pong");
                            gameOutputStream.writeInt(this.d.m);
                            String bufferAsString = gameOutputStream.getBufferAsString();
                            this.b.send(new DatagramPacket(bufferAsString.getBytes(), bufferAsString.length(), datagramPacket.getAddress(), this.d.udpPort));
                        } else {
                            this.d.d("not server");
                        }
                    } else if (!utf.equals("pong")) {
                        this.d.d("got pong");
                        ServerInfo serverInfo = new ServerInfo();
                        serverInfo.isLanServer = true;
                        serverInfo.port = gameInputStream.readInt();
                        serverInfo.publicHost = datagramPacket.getAddress().toString();
                        serverInfo.gameVersionCodeText = VariableScope.nullOrMissingString + i;
                        this.d.a(serverInfo);
                    } else {
                        this.d.d("ignoring udp packet: unknown mode:" + utf);
                    }
                }
            }
        } catch (SocketException e) {
            if (this.a) {
                throw new RuntimeException(e);
            }
            e.printStackTrace();
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void a() throws IOException {
        this.d.d("sending ping");
        if (this.b == null) {
            this.d.d("failed to send a broadcast ping: datagramSocket is null");
            return;
        }
        InetAddress inetAddressAl = this.d.al();
        if (inetAddressAl == null) {
            this.d.d("failed to send a broadcast ping: could not get a broadcast address");
            return;
        }
        try {
            GameOutputStream gameOutputStream = new GameOutputStream();
            gameOutputStream.writeStringUTF("com.corrodinggames.rts");
            gameOutputStream.writeInt(this.d.e);
            gameOutputStream.writeInt(0);
            gameOutputStream.writeStringUTF("ping");
            String bufferAsString = gameOutputStream.getBufferAsString();
            this.d.d("sending ping on :" + inetAddressAl.toString());
            this.b.send(new DatagramPacket(bufferAsString.getBytes(), bufferAsString.length(), inetAddressAl, this.d.udpPort));
        } catch (IOException e) {
            e.printStackTrace();
            this.d.d("failed to send a broadcast ping, IOException");
        }
    }

    public void b() {
        this.a = false;
        if (this.b != null) {
            this.b.close();
        }
        if (this.c != null) {
            this.c.cancel();
        }
    }
}
