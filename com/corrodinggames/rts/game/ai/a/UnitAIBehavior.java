package com.corrodinggames.rts.game.ai.a;

import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.UnitList;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.a.a.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/a/c.class */
public abstract class UnitAIBehavior extends AIBehavior {

    /* renamed from: a */
    UnitList managedUnits = new UnitList();

    /* renamed from: c */
    public abstract boolean isApplicableToUnit(AIController aIController, UnitEntity unitEntity);

    @Override // com.corrodinggames.rts.game.ai.a.AIBehavior
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        super.readFromStream(gameInputStream);
        int i = gameInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            UnitEntity unitEntity = gameInputStream.readUnitEntity();
            if (unitEntity != null) {
                this.managedUnits.add(unitEntity);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.ai.a.AIBehavior
    /* renamed from: a */
    public void writeToStream(GameOutputStream gameOutputStream) throws IOException {
        super.writeToStream(gameOutputStream);
        gameOutputStream.writeInt(this.managedUnits.size());
        Iterator it = this.managedUnits.iterator();
        while (it.hasNext()) {
            gameOutputStream.writeUnitIdOrNullUnitEntity((UnitEntity) it.next());
        }
    }

    @Override // com.corrodinggames.rts.game.ai.a.AIBehavior
    /* renamed from: a */
    public void onUnitAdded(AIController aIController, UnitEntity unitEntity) {
        if (isApplicableToUnit(aIController, unitEntity) && !this.managedUnits.contains(unitEntity)) {
            this.managedUnits.add(unitEntity);
        }
    }

    @Override // com.corrodinggames.rts.game.ai.a.AIBehavior
    /* renamed from: b */
    public void onUnitRemoved(AIController aIController, UnitEntity unitEntity) {
    }
}
