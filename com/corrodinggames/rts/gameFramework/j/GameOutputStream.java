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
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.zip.DataFormatException;

/* renamed from: com.corrodinggames.rts.gameFramework.j.as */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/as.class */
public class GameOutputStream {

    /* renamed from: b */
    ByteArrayOutputStream rootBuffer;

    /* renamed from: c */
    DataOutputStream rootOut;

    /* renamed from: a */
    private DataOutputStream currentOut;

    /* renamed from: e */
    private LinkedList blockStack;

    /* renamed from: d */
    public int maxBufferSize;

    /* renamed from: a */
    public void flushAllBuffers() throws IOException {
        ListIterator listIterator = this.blockStack.listIterator(this.blockStack.size());
        while (listIterator.hasPrevious()) {
            ((StreamBlock) listIterator.previous()).flush();
        }
        this.rootOut.flush();
        if (this.rootBuffer != null) {
            this.rootBuffer.flush();
        }
    }

    /* renamed from: b */
    void useMainStream() {
        this.currentOut = this.rootOut;
    }

    public GameOutputStream(int i) {
        this();
        this.maxBufferSize = i;
    }

    public GameOutputStream() {
        this.blockStack = new LinkedList();
        this.maxBufferSize = 999999;
        this.rootBuffer = new ByteArrayOutputStream();
        this.rootOut = new DataOutputStream(this.rootBuffer);
        useMainStream();
    }

    public GameOutputStream(DataOutputStream dataOutputStream) {
        this.blockStack = new LinkedList();
        this.maxBufferSize = 999999;
        this.rootOut = dataOutputStream;
        useMainStream();
    }

    /* renamed from: b */
    public PacketData buildPacketData(int i) {
        return writeBytesWithLength(i, -1);
    }

    /* renamed from: a */
    public PacketData writeBytesWithLength(int i, int i2) {
        try {
            flushAllBuffers();
            PacketData packetData = new PacketData(i);
            packetData.data = this.rootBuffer.toByteArray();
            packetData.sendDelayMs = i2;
            return packetData;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public String getBufferAsString() {
        try {
            flushAllBuffers();
            return this.rootBuffer.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: d */
    public byte[] toByteArray() {
        try {
            flushAllBuffers();
            return this.rootBuffer.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: c */
    public void writeByte(int i) throws IOException {
        this.currentOut.writeByte(i);
    }

    /* renamed from: a */
    public void writeBoolean(boolean z) throws IOException {
        this.currentOut.writeBoolean(z);
    }

    /* renamed from: a */
    public void writeInt(int i) throws IOException {
        this.currentOut.writeInt(i);
    }

    /* renamed from: a */
    public void writeFloat(float f) throws IOException {
        this.currentOut.writeFloat(f);
    }

    /* renamed from: a */
    public void writeDouble(double d) throws IOException {
        this.currentOut.writeDouble(d);
    }

    /* renamed from: a */
    public void writeLong(long j) throws IOException {
        this.currentOut.writeLong(j);
    }

    /* renamed from: b */
    public void writeStringNullable(String str) {
        writeBoolean(str != null);
        if (str != null) {
            writeStringUTF(str);
        }
    }

    /* renamed from: a */
    public void writeIntNullable(Integer num) throws IOException {
        writeBoolean(num != null);
        if (num != null) {
            writeInt(num.intValue());
        }
    }

    /* renamed from: c */
    public void writeStringUTF(String str) {
        this.currentOut.writeUTF(str);
    }

    /* renamed from: a */
    public void writeAnimationTag(AnimationTag animationTag) throws IOException {
        if (animationTag == null) {
            this.currentOut.writeUTF(VariableScope.nullOrMissingString);
        }
        this.currentOut.writeUTF(animationTag.toString());
    }

    /* renamed from: a */
    public void writeObjectIdOrMinusOne(GameObject gameObject) throws IOException {
        if (gameObject == null) {
            this.currentOut.writeLong(-1L);
        } else {
            this.currentOut.writeLong(gameObject.objectId);
        }
    }

    /* renamed from: b */
    public void writeExistingObjectIdOrMinusOne(GameObject gameObject) throws IOException {
        if (gameObject != null && !gameObject.ej) {
            this.currentOut.writeLong(gameObject.objectId);
        } else {
            this.currentOut.writeLong(-1L);
        }
    }

    /* renamed from: a */
    public void startBlockInternal(com.corrodinggames.rts.gameFramework.utility.m mVar) throws IOException {
        if (mVar == null) {
            writeInt(0);
            return;
        }
        writeInt(mVar.size());
        Iterator it = mVar.iterator();
        while (it.hasNext()) {
            writeExistingObjectIdOrMinusOne((GameObject) it.next());
        }
    }

    /* renamed from: b */
    public void writeUnitIdIfAlive(BaseUnit baseUnit) throws IOException {
        if (baseUnit != null && !baseUnit.ej && !baseUnit.isDestroyed) {
            writeObjectIdOrMinusOne((GameObject) baseUnit);
        } else {
            writeObjectIdOrMinusOne((GameObject) null);
        }
    }

    /* renamed from: a */
    public void writeUnitIdOrNullBaseUnit(BaseUnit baseUnit) throws IOException {
        if (baseUnit != null && !baseUnit.ej) {
            writeObjectIdOrMinusOne((GameObject) baseUnit);
        } else {
            writeObjectIdOrMinusOne((GameObject) null);
        }
    }

    /* renamed from: a */
    public void writeUnitIdOrNullUnitEntity(UnitEntity unitEntity) throws IOException {
        if (unitEntity != null && !unitEntity.ej) {
            writeObjectIdOrMinusOne((GameObject) unitEntity);
        } else {
            writeObjectIdOrMinusOne((GameObject) null);
        }
    }

    /* renamed from: a */
    public void writePointFNullable(PointF pointF) throws IOException {
        writeBoolean(pointF != null);
        if (pointF != null) {
            writeFloat(pointF.a);
            writeFloat(pointF.b);
        }
    }

    /* renamed from: a */
    public void writeEnumOrdinalOrMinusOne(Enum r4) throws IOException {
        if (r4 == null) {
            this.currentOut.writeInt(-1);
        } else {
            this.currentOut.writeInt(r4.ordinal());
        }
    }

    /* renamed from: a */
    public void writeUnitTypeId(UnitType unitType) throws IOException {
        if (unitType == null) {
            this.currentOut.writeInt(-1);
        } else if (unitType instanceof CustomUnitConfig) {
            this.currentOut.writeInt(-2);
            writeStringUTF(((CustomUnitConfig) unitType).onNewMapSpawn);
        } else {
            this.currentOut.writeInt(((UnitTypeEnum) unitType).ordinal());
        }
    }

    /* renamed from: a */
    public void writeConnectionIdInt(NetworkConnection networkConnection) throws IOException {
        if (networkConnection == null) {
            this.currentOut.writeInt(0);
        } else {
            this.currentOut.writeInt(networkConnection.connectionId);
        }
    }

    /* renamed from: a */
    public void writeTeamIdByte(PlayerTeam playerTeam) throws IOException {
        this.currentOut.writeByte(playerTeam.teamId);
    }

    /* renamed from: a */
    public void writeStreamWithLength(File file) throws IOException {
        AssetInputStream assetInputStreamOpenFile = FileHelper.openFile(file);
        if (assetInputStreamOpenFile == null) {
            throw new IOException("Failed to read save file data");
        }
        try {
            writeInputStreamWithLength(assetInputStreamOpenFile, (int) file.length());
            if (assetInputStreamOpenFile != null) {
                assetInputStreamOpenFile.close();
            }
        } catch (Throwable th) {
            if (assetInputStreamOpenFile != null) {
                assetInputStreamOpenFile.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public void writeGameInputStreamWithLength(GameInputStream gameInputStream) throws IOException {
        InputStream activeInputStream = gameInputStream.getActiveInputStream();
        try {
            activeInputStream.reset();
        } catch (IOException e) {
            e.printStackTrace();
        }
        writeInputStreamWithLength(activeInputStream, activeInputStream.available());
    }

    /* renamed from: a */
    public void writeInputStreamWithLength(InputStream inputStream, int i) throws IOException {
        int i2 = 0;
        writeInt(i);
        byte[] bArr = new byte[16384];
        while (true) {
            int i3 = inputStream.read(bArr, 0, bArr.length);
            if (i3 != -1) {
                if (i2 + i3 > i) {
                    int i4 = i - i2;
                    if (i4 < 0) {
                        NetworkEngine.g("writeStream: bytesTillFull is " + i4);
                        return;
                    } else {
                        this.currentOut.write(bArr, 0, i4);
                        return;
                    }
                }
                this.currentOut.write(bArr, 0, i3);
                i2 += i3;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public void writeByteArrayWithLength(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        writeInt(byteArrayOutputStream.size());
        byteArrayOutputStream.writeTo(this.currentOut);
    }

    /* renamed from: a */
    public void writeBytesWithLength(byte[] bArr) throws IOException {
        writeInt(bArr.length);
        this.currentOut.write(bArr);
    }

    /* renamed from: b */
    public void writeBytesRaw(byte[] bArr) {
        this.currentOut.write(bArr);
    }

    /* renamed from: a */
    public void writeShort(short s) throws IOException {
        this.currentOut.writeShort(s);
    }

    /* renamed from: e */
    public void writeMagicShort() throws IOException {
        writeShort((short) 12345);
    }

    /* renamed from: d */
    public void debugPlaceholder(String str) {
    }

    /* renamed from: f */
    public boolean isCompressionEnabled() {
        return false;
    }

    /* renamed from: e */
    public void startBlock(String str) {
        beginBlockInternal(str, false);
    }

    /* renamed from: a */
    public void beginBlockInternal(String str, boolean z) {
        StreamBlock streamBlock = new StreamBlock(z);
        streamBlock.blockName = str;
        this.blockStack.add(streamBlock);
        this.currentOut = ((StreamBlock) this.blockStack.getLast()).dataOut;
    }

    /* renamed from: a */
    public void endBlock(String str) throws IOException {
        StreamBlock streamBlock = (StreamBlock) this.blockStack.removeLast();
        if (!streamBlock.blockName.equals(str)) {
            GameEngine.setKeyState("OutputNetStream:endBlock", "Name does not match: expected" + str + " , got:" + streamBlock.blockName);
        }
        streamBlock.flush();
        if (this.blockStack.isEmpty()) {
            this.currentOut = this.rootOut;
        } else {
            this.currentOut = ((StreamBlock) this.blockStack.getLast()).dataOut;
        }
        this.currentOut.writeUTF(streamBlock.blockName);
        writeByteArrayWithLength(streamBlock.buffer);
        try {
            streamBlock.close();
        } catch (Exception e) {
            if (e instanceof DataFormatException) {
                if (!GameEngine.isDebugVersionStatic2) {
                    GameEngine.getScaledValue("DataFormatException error calling streamBlock.close() (this is expected on android 4.4)");
                }
            } else {
                GameEngine.getScaledValue("Error calling streamBlock.close() to clean up memory");
                e.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public int getMaxSize() {
        return this.maxBufferSize;
    }

    /* renamed from: h */
    public void close() throws IOException {
        this.rootOut = null;
        this.currentOut = null;
        try {
            if (this.rootBuffer != null) {
                this.rootBuffer.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.rootBuffer = null;
    }
}
