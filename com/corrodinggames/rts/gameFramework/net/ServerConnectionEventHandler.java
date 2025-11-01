package com.corrodinggames.rts.gameFramework.net;

/* renamed from: a.a.f */
/* loaded from: game-lib.jar:a/a/f.class */
class ServerConnectionEventHandler implements ConnectionEventListener {

    /* renamed from: a */
    final /* synthetic */ ReliableServerSocket serverSocket;

    private ServerConnectionEventHandler(ReliableServerSocket reliableServerSocket) {
        this.serverSocket = reliableServerSocket;
    }

    @Override // com.corrodinggames.rts.gameFramework.net.ConnectionEventListener
    /* renamed from: a */
    public void onConnected(NetworkConnection networkConnection) {
        if (networkConnection instanceof ReliableSocketConnection) {
            synchronized (this.serverSocket.acceptedConnections) {
                while (this.serverSocket.acceptedConnections.size() > 50) {
                    try {
                        this.serverSocket.acceptedConnections.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                this.serverSocket.acceptedConnections.add((ReliableSocketConnection) networkConnection);
                this.serverSocket.acceptedConnections.notify();
            }
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.net.ConnectionEventListener
    /* renamed from: b */
    public void onConnectFailed(NetworkConnection networkConnection) {
    }

    @Override // com.corrodinggames.rts.gameFramework.net.ConnectionEventListener
    /* renamed from: c */
    public void onClosed(NetworkConnection networkConnection) {
        if (networkConnection instanceof ReliableSocketConnection) {
            this.serverSocket.unregisterActiveConnection(((ReliableSocketConnection) networkConnection).getPeerAddress());
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.net.ConnectionEventListener
    /* renamed from: d */
    public void onTimeout(NetworkConnection networkConnection) {
        if (networkConnection instanceof ReliableSocketConnection) {
            this.serverSocket.unregisterActiveConnection(((ReliableSocketConnection) networkConnection).getPeerAddress());
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.net.ConnectionEventListener
    /* renamed from: e */
    public void onPacketReceived(NetworkConnection networkConnection) {
    }
}
