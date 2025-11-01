package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.gameFramework.j.f, reason: case insensitive filesystem */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/f.class */
public class C0006f extends GameOutputStream {
    public String a = VariableScope.nullOrMissingString;

    @Override // com.corrodinggames.rts.gameFramework.j.GameOutputStream
    /* renamed from: a */
    public void writeInt(int i) throws IOException {
        this.a += "|" + i;
        super.writeInt(i);
    }

    @Override // com.corrodinggames.rts.gameFramework.j.GameOutputStream
    /* renamed from: a */
    public void writeFloat(float f) throws IOException {
        this.a += "|" + f;
        super.writeFloat(f);
    }

    @Override // com.corrodinggames.rts.gameFramework.j.GameOutputStream
    /* renamed from: a */
    public void writeShort(short s) throws IOException {
        this.a += "|" + ((int) s);
        super.writeShort(s);
    }

    @Override // com.corrodinggames.rts.gameFramework.j.GameOutputStream
    /* renamed from: a */
    public void writeBoolean(boolean z) throws IOException {
        this.a += "|" + z;
        super.writeBoolean(z);
    }

    @Override // com.corrodinggames.rts.gameFramework.j.GameOutputStream
    /* renamed from: a */
    public void beginBlockInternal(String str, boolean z) {
        this.a += "<" + str + ">";
        super.beginBlockInternal(str, z);
    }

    @Override // com.corrodinggames.rts.gameFramework.j.GameOutputStream
    /* renamed from: a */
    public void endBlock(String str) throws IOException {
        this.a += "</" + str + ">";
        super.endBlock(str);
    }

    @Override // com.corrodinggames.rts.gameFramework.j.GameOutputStream
    /* renamed from: a */
    public void writeUnitIdOrNullBaseUnit(BaseUnit baseUnit) throws IOException {
        this.a += "|u:" + baseUnit;
        super.writeUnitIdOrNullBaseUnit(baseUnit);
    }
}
