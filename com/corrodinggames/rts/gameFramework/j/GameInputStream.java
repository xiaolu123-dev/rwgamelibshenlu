package com.corrodinggames.rts.gameFramework.j;

import android.graphics.PointF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;

/* renamed from: com.corrodinggames.rts.gameFramework.j.k */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/k.class */
public class GameInputStream {

    /* renamed from: a */
    ByteArrayInputStream byteInputStream;

    /* renamed from: e */
    private DataInputStream rootDataInputStream;

    /* renamed from: f */
    private DataInputStream activeDataInputStream;

    /* renamed from: g */
    private LinkedList blockStack = new LinkedList();

    /* renamed from: b */
    int protocolVersion = 999999;

    /* renamed from: c */
    int maxBlockSize = 999999;

    /* renamed from: d */
    int bytesRead = 0;

    /* renamed from: a */
    void useMainStream() {
        this.activeDataInputStream = this.rootDataInputStream;
    }

    public GameInputStream(PacketData packetData) {
        this.byteInputStream = new ByteArrayInputStream(packetData.data);
        this.rootDataInputStream = new DataInputStream(this.byteInputStream);
        useMainStream();
    }

    public GameInputStream(DataInputStream dataInputStream) {
        this.rootDataInputStream = dataInputStream;
        useMainStream();
    }

    public GameInputStream(String str) {
        this.byteInputStream = new ByteArrayInputStream(str.getBytes());
        this.rootDataInputStream = new DataInputStream(this.byteInputStream);
        useMainStream();
    }

    public GameInputStream(byte[] bArr) {
        this.byteInputStream = new ByteArrayInputStream(bArr);
        this.rootDataInputStream = new DataInputStream(this.byteInputStream);
        useMainStream();
    }

    /* renamed from: a */
    public void setProtocolVersion(int i) {
        this.protocolVersion = i;
    }

    /* renamed from: b */
    public int getProtocolVersion() {
        return this.protocolVersion;
    }

    /* renamed from: b */
    public void setMaxBlockSize(int i) {
        this.maxBlockSize = i;
    }

    /* renamed from: c */
    public int getMaxBlockSize() {
        return this.maxBlockSize;
    }

    /* renamed from: d */
    public byte readByte() {
        return this.activeDataInputStream.readByte();
    }

    /* renamed from: e */
    public boolean readBoolean() {
        return this.activeDataInputStream.readBoolean();
    }

    /* renamed from: f */
    public int readInt() {
        return this.activeDataInputStream.readInt();
    }

    /* renamed from: g */
    public float readFloat() {
        return this.activeDataInputStream.readFloat();
    }

    /* renamed from: h */
    public double readDouble() {
        return this.activeDataInputStream.readDouble();
    }

    /* renamed from: i */
    public long readLong() {
        return this.activeDataInputStream.readLong();
    }

    /* renamed from: j */
    public String readNullableString() {
        if (!readBoolean()) {
            return null;
        }
        return readUTF();
    }

    /* renamed from: k */
    public Integer readNullableInt() {
        if (!readBoolean()) {
            return null;
        }
        return Integer.valueOf(readInt());
    }

    /* renamed from: l */
    public String readUTF() {
        return this.activeDataInputStream.readUTF();
    }

    /* renamed from: m */
    public AnimationTag readAnimationTag() throws IOException {
        String utf = this.activeDataInputStream.readUTF();
        if (utf.equals(VariableScope.nullOrMissingString)) {
            return null;
        }
        return AnimationTag.c(utf);
    }

    /* renamed from: n */
    public long readLongOptional() {
        return this.activeDataInputStream.readLong();
    }

    /* renamed from: a */
    public GameObject readBaseUnitWithStatus(Class cls) {
        return GameObject.a(this.activeDataInputStream.readLong(), cls, false);
    }

    /* renamed from: a */
    public void assertMagicShort(com.corrodinggames.rts.gameFramework.utility.m mVar, Class cls) {
        int i = readInt();
        for (int i2 = 0; i2 < i; i2++) {
            GameObject baseUnitWithStatus = readBaseUnitWithStatus(cls);
            if (baseUnitWithStatus != null) {
                mVar.add(baseUnitWithStatus);
            }
        }
    }

    /* renamed from: o */
    public BaseUnit readBaseUnit() {
        return startBlockNamed(ConnectionStatus.warn);
    }

    /* renamed from: a */
    public BaseUnit startBlockNamed(ConnectionStatus connectionStatus) {
        return GameObject.a(this.activeDataInputStream.readLong(), connectionStatus == ConnectionStatus.expected);
    }

    /* renamed from: p */
    public UnitEntity readUnitEntity() {
        return GameObject.b(this.activeDataInputStream.readLong(), false);
    }

    /* renamed from: b */
    public Enum readEnumOrdinalOrNull(Class cls) throws IOException {
        int i = this.activeDataInputStream.readInt();
        if (i == -1) {
            return null;
        }
        Object[] enumConstants = cls.getEnumConstants();
        if (i < 0 || i >= enumConstants.length) {
            NetworkEngine.g("readEnum:" + i + " is out of range for " + cls.toString());
            return null;
        }
        return (Enum) enumConstants[i];
    }

    public UnitType q() throws IOException {
        int i = this.activeDataInputStream.readInt();
        if (i == -1) {
            return null;
        }
        if (i == -2) {
            String utf = readUTF();
            CustomUnitConfig customUnitConfigN = CustomUnitConfig.n(utf);
            if (customUnitConfigN == null) {
                NetworkEngine.g("readUnitType: Could not find customUnitMetadata:" + utf);
            }
            UnitType unitTypeC = CustomUnitConfig.c(customUnitConfigN);
            if (unitTypeC != null) {
                if (unitTypeC instanceof CustomUnitConfig) {
                    customUnitConfigN = (CustomUnitConfig) unitTypeC;
                } else {
                    GameEngine.getScaledValue("replacement not a custom unit:" + unitTypeC.getUnitTypeDescriptionShort());
                }
            }
            return customUnitConfigN;
        }
        Object[] enumConstants = UnitTypeEnum.class.getEnumConstants();
        if (i < 0 || i >= enumConstants.length) {
            NetworkEngine.g("readUnitType:" + i + " is out of range for UnitType");
            return null;
        }
        return (UnitTypeEnum) enumConstants[i];
    }

    /* renamed from: r */
    public PlayerTeam readRequiredPlayerTeam() throws IOException {
        byte b = this.activeDataInputStream.readByte();
        PlayerTeam playerTeamK = PlayerTeam.k(b);
        if (playerTeamK == null) {
            throw new IOException("Error loading save data, could not find referenced team:" + ((int) b) + VariableScope.nullOrMissingString);
        }
        return playerTeamK;
    }

    /* renamed from: s */
    public PlayerTeam readOptionalPlayerTeam() {
        return PlayerTeam.k(this.activeDataInputStream.readByte());
    }

    /* renamed from: t */
    public byte[] readBytesWithLength() {
        int i;
        int i2 = 0;
        int i3 = readInt();
        byte[] bArr = new byte[i3];
        while (i2 < i3 && (i = this.activeDataInputStream.read(bArr, i2, i3 - i2)) != -1) {
            i2 += i;
        }
        return bArr;
    }

    /* renamed from: u */
    public GameInputStream readNestedStream() {
        return new GameInputStream(readBytesWithLength());
    }

    /* renamed from: v */
    public short readShortValue() {
        return this.activeDataInputStream.readShort();
    }

    public void a(String str) {
        if (readShortValue() != 12345) {
            NetworkEngine.g("Mark wasn't read for:" + str);
            if (GameEngine.getInstance().isGamePausedOrMinimized()) {
                throw new RuntimeException("Mark wasn't read for:" + str);
            }
        }
    }

    /* renamed from: w */
    public InputStream getActiveInputStream() {
        return this.activeDataInputStream;
    }

    /* renamed from: b */
    public void startBlockNamed(String str) throws IOException {
        a(str, false);
    }

    /* renamed from: x */
    public String startBlockAndGetName() {
        return a(false, false);
    }

    public void a(String str, boolean z) throws IOException {
        a(str, z, false);
    }

    public void a(String str, boolean z, boolean z2) throws IOException {
        if (this.protocolVersion < 11) {
            GameEngine.logInfo("Skipping start block:" + str);
            return;
        }
        String strA = a(z, z2);
        if (!strA.equals(str)) {
            GameEngine.setKeyState("InputNetStream:endBlock", "Name does not match: expected:" + str + " , got:" + strA);
        }
    }

    public byte[] c(String str) throws IOException {
        String utf = this.activeDataInputStream.readUTF();
        if (!utf.equals(str)) {
            GameEngine.setKeyState("getBlockRaw", "Name does not match: expected:" + str + " , got:" + utf);
        }
        return readBytesWithLength();
    }

    public String a(boolean z, boolean z2) throws IOException {
        if (this.protocolVersion < 11) {
            GameEngine.logInfo("Skipping start block: startBlockAndGetName()");
            return "<skipped>";
        }
        String utf = this.activeDataInputStream.readUTF();
        BlockInput blockInput = new BlockInput(readBytesWithLength(), z, z2);
        blockInput.blockName = utf;
        this.blockStack.add(blockInput);
        this.activeDataInputStream = ((BlockInput) this.blockStack.getLast()).dataInputStream;
        return utf;
    }

    public void d(String str) {
        if (this.protocolVersion < 11) {
            GameEngine.logInfo("Skipping end block:" + str);
            return;
        }
        BlockInput blockInput = (BlockInput) this.blockStack.removeLast();
        if (!blockInput.blockName.equals(str)) {
            GameEngine.setKeyState("InputNetStream:endBlock", "Name does not match: expected" + str + " ," + blockInput.blockName);
        }
        if (this.blockStack.isEmpty()) {
            this.activeDataInputStream = this.rootDataInputStream;
        } else {
            this.activeDataInputStream = ((BlockInput) this.blockStack.getLast()).dataInputStream;
        }
    }

    public PointF y() {
        if (!readBoolean()) {
            return null;
        }
        PointF pointF = new PointF();
        pointF.a = readFloat();
        pointF.b = readFloat();
        return pointF;
    }
}
