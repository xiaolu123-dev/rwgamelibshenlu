package com.corrodinggames.rts.game.ai;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.a.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/l.class */
public class RallyGroup extends AIUnitGroupBase {
    float a;

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeInt(this.F.size());
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            gameOutputStream.writeUnitIdOrNullUnitEntity((UnitEntity) it.next());
        }
        gameOutputStream.writeByte(1);
        gameOutputStream.writeInt(this.G.size());
        Iterator it2 = this.G.iterator();
        while (it2.hasNext()) {
            gameOutputStream.writeUnitIdOrNullUnitEntity((UnitEntity) it2.next());
        }
        gameOutputStream.writeFloat(this.a);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode
    /* renamed from: a */
    public void readFromInputStream(GameInputStream gameInputStream) {
        q();
        int i = gameInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            UnitEntity unitEntity = gameInputStream.readUnitEntity();
            if (unitEntity != null) {
                a(unitEntity);
            }
        }
        if (gameInputStream.readByte() >= 1) {
            this.G.clear();
            int i3 = gameInputStream.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                UnitEntity unitEntity2 = gameInputStream.readUnitEntity();
                if (unitEntity2 != null) {
                    this.G.add(unitEntity2);
                }
            }
            this.a = gameInputStream.readFloat();
        }
        super.readFromInputStream(gameInputStream);
    }

    public RallyGroup(AIController aIController) {
        super(aIController);
        this.a = 0.0f;
    }

    @Override // com.corrodinggames.rts.game.ai.AIUnitGroupBase
    public void c(float f) {
        n();
        if (!m()) {
            this.a += f;
        }
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (getDistanceSqToUnit((BaseUnit) unitEntity) < 3600.0f && unitEntity.unitTransportTarget == null) {
                if (unitEntity.aB == this) {
                    unitEntity.aB = null;
                }
                it.remove();
            }
        }
        if (this.F.size() == 0 || this.a > 5000.0f) {
            destroy();
        }
    }

    public void c(UnitEntity unitEntity) {
        a(unitEntity);
        this.G.add(unitEntity);
    }
}
