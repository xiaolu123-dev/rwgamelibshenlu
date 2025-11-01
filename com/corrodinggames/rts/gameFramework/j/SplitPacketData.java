package com.corrodinggames.rts.gameFramework.j;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ay */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ay.class */
public class SplitPacketData extends PacketData {

    /* renamed from: f */
    public PacketData originalPacket;

    /* renamed from: g */
    public int steamChannelId;

    public SplitPacketData(int i, PacketData packetData) {
        super(175);
        this.steamChannelId = i;
        this.originalPacket = packetData;
    }
}
