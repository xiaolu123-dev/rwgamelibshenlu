package com.corrodinggames.rts.gameFramework.j;

/* renamed from: com.corrodinggames.rts.gameFramework.j.au */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/au.class */
public class PacketData {

    /* renamed from: b */
    public int typeId;

    /* renamed from: c */
    public byte[] data;

    /* renamed from: e */
    public boolean urgent;

    /* renamed from: a */
    public NetworkConnection networkConnection = null;

    /* renamed from: d */
    public int sendDelayMs = -1;

    public PacketData(int i) {
        this.typeId = i;
    }
}
