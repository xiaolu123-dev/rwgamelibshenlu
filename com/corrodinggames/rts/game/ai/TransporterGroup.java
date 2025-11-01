package com.corrodinggames.rts.game.ai;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.TransportUnitInterface;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.gameFramework.Command;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.a.n */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/n.class */
public class TransporterGroup extends AIUnitGroupBase {
    boolean a;
    int b;
    int c;
    BaseZone d;
    float e;
    float f;
    float g;
    float h;
    float i;
    float j;
    float k;
    int l;
    AIUnitGroupBase m;
    UnitEntity n;
    float o;
    boolean p;
    boolean q;
    float r;
    float s;

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeBoolean(this.a);
        gameOutputStream.writeInt(this.b);
        gameOutputStream.writeInt(this.c);
        gameOutputStream.writeInt(this.F.size());
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            gameOutputStream.writeUnitIdOrNullUnitEntity((UnitEntity) it.next());
        }
        gameOutputStream.writeByte(5);
        gameOutputStream.writeInt(this.aiController.filterUnitAndCommand(this.m));
        gameOutputStream.writeBoolean(this.q);
        gameOutputStream.writeUnitIdOrNullUnitEntity(this.n);
        gameOutputStream.writeFloat(this.o);
        gameOutputStream.writeBoolean(this.p);
        gameOutputStream.writeFloat(this.r);
        gameOutputStream.writeFloat(this.s);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode
    /* renamed from: a */
    public void readFromInputStream(GameInputStream gameInputStream) {
        this.a = gameInputStream.readBoolean();
        this.b = gameInputStream.readInt();
        this.c = gameInputStream.readInt();
        q();
        int i = gameInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            UnitEntity unitEntity = gameInputStream.readUnitEntity();
            if (unitEntity != null) {
                if (!this.aiController.isNonCombatCustomUnit(unitEntity)) {
                    GameEngine.getScaledValue("TransporterGroup:readIn: Unit is not transporterUnit");
                } else {
                    a(unitEntity);
                }
            }
        }
        byte b = gameInputStream.readByte();
        if (b >= 1) {
            this.m = (AIUnitGroupBase) this.aiController.findNodeById(gameInputStream.readInt());
        }
        if (b >= 2) {
            this.q = gameInputStream.readBoolean();
        }
        if (b >= 3) {
            this.n = gameInputStream.readUnitEntity();
        }
        if (b >= 4) {
            this.o = gameInputStream.readFloat();
            this.p = gameInputStream.readBoolean();
        }
        if (b >= 5) {
            this.r = gameInputStream.readFloat();
            this.s = gameInputStream.readFloat();
        }
        super.readFromInputStream(gameInputStream);
    }

    public TransporterGroup(AIController aIController) {
        super(aIController);
        this.e = 100.0f;
        this.f = 4000.0f;
        this.g = 100.0f;
        this.o = 0.0f;
        this.p = false;
    }

    public void c() {
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (!baseUnit.isDestroyed && baseUnit.team == this.aiController && this.l > this.F.size() && (baseUnit instanceof UnitEntity)) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (!unitEntity.isAIUnit && unitEntity.aB == null && this.aiController.isNonCombatCustomUnit(unitEntity) && this.aiController.isEligibleUnitForRandomSelection(unitEntity)) {
                    a(unitEntity);
                }
            }
        }
    }

    public boolean d() {
        return this.m != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.corrodinggames.rts.game.ai.AIUnitGroupBase
    public void c(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.h += f;
        n();
        if (this.l <= this.F.size()) {
        }
        this.i = Utility.trim(this.i, f);
        this.j = Utility.trim(this.j, f);
        this.k = Utility.trim(this.k, f);
        if (!d() && !this.q && this.l > this.F.size() && this.i == 0.0f) {
            this.i = 300.0f;
            c();
        }
        if (!d() && this.F.size() != 0) {
            if (!d()) {
                this.f = Utility.trim(this.f, f);
                if (this.f == 0.0f) {
                    this.f = 4000.0f;
                    if (this.d != null) {
                        PointF pointFW = this.d.getRandomPointInside();
                        this.posX = pointFW.a;
                        this.posY = pointFW.b;
                    }
                }
            }
            if (this.j == 0.0f) {
                this.j = 400.0f;
                Command commandA = gameEngine.commandController.a(this.aiController);
                Iterator it = this.F.iterator();
                while (it.hasNext()) {
                    UnitEntity unitEntity = (UnitEntity) it.next();
                    if (getDistanceSqToUnit(unitEntity) > 28900.0f && !unitEntity.aw()) {
                        commandA.setTargetUnit(unitEntity);
                    } else if (((TransportUnitInterface) unitEntity).getLoadedUnitCount() != 0) {
                        ActionId actionIdCp = unitEntity.getUnitAIPathfindPath();
                        Command commandA2 = gameEngine.commandController.a(this.aiController);
                        commandA2.setTargetUnit(unitEntity);
                        commandA2.setActionId(actionIdCp);
                    }
                }
                commandA.setTargetPosition(this.posX, this.posY);
            }
            if (this.m == null) {
                this.g = Utility.trim(this.g, f);
                if (this.g == 0.0f) {
                    this.g = 100.0f;
                    if (Utility.getRandomIntInRange(0, 100) < 80) {
                        a(f, true);
                    }
                    if (this.m == null) {
                        a(f, false);
                    }
                }
            }
        }
        if (this.m != null && this.m.isDestroyed) {
            this.m = null;
        }
        if (!this.q) {
            if (this.m != null) {
                ArrayList arrayList = this.m.G;
                if (this.n != null && (this.n.isDestroyed || this.n.unitTransportTarget != null || this.n.parentEntity != null)) {
                    arrayList.remove(this.n);
                    this.n = null;
                }
                if (this.n == null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        UnitEntity unitEntity2 = (UnitEntity) it2.next();
                        if (unitEntity2.unitTransportTarget == null) {
                            Iterator it3 = this.F.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                } else if (((UnitEntity) it3.next()).getUnitHeight((BaseUnit) unitEntity2, false)) {
                                    this.n = unitEntity2;
                                    break;
                                }
                            }
                        }
                    }
                    if (this.n == null) {
                        this.q = true;
                        this.j = 0.0f;
                        this.k = 0.0f;
                        this.r = this.m.posX;
                        this.s = this.m.posY;
                    }
                }
                if (this.n != null) {
                    if (this.j == 0.0f) {
                        this.j = 400.0f;
                        Command commandA3 = gameEngine.commandController.a(this.aiController);
                        Iterator it4 = this.F.iterator();
                        while (it4.hasNext()) {
                            commandA3.setTargetUnit((UnitEntity) it4.next());
                        }
                        commandA3.setTargetPosition(this.n.posX, this.n.posY);
                    }
                    if (this.k == 0.0f) {
                        this.k = 80.0f;
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            UnitEntity unitEntity3 = (UnitEntity) it5.next();
                            Iterator it6 = this.F.iterator();
                            while (true) {
                                if (it6.hasNext()) {
                                    UnitEntity unitEntity4 = (UnitEntity) it6.next();
                                    if (unitEntity4.getUnitHeight((BaseUnit) unitEntity3, false) && Utility.distanceSq(unitEntity4.posX, unitEntity4.posY, unitEntity3.posX, unitEntity3.posY) < 14400.0f) {
                                        Command commandA4 = gameEngine.commandController.a(this.aiController);
                                        commandA4.setTargetUnit(unitEntity3);
                                        commandA4.setLoadIntoTarget(unitEntity4);
                                        break;
                                    }
                                }
                            }
                        }
                        boolean z = false;
                        Iterator it7 = this.F.iterator();
                        while (it7.hasNext()) {
                            if (((UnitEntity) it7.next()).getUnitHeight((BaseUnit) this.n, false)) {
                                z = true;
                            }
                        }
                        if (!z) {
                            this.n = null;
                        }
                    }
                }
            }
        } else if (this.m == null) {
            e();
        } else {
            if (this.j == 0.0f) {
                this.j = 400.0f;
                float fRandomFloatInRange = this.m.posX + Utility.randomFloatInRange(-40.0f, 40.0f);
                float fRandomFloatInRange2 = this.m.posY + Utility.randomFloatInRange(-40.0f, 40.0f);
                if (this.o > 600.0f) {
                    fRandomFloatInRange += Utility.randomFloatInRange(-300.0f, 300.0f);
                    fRandomFloatInRange2 += Utility.randomFloatInRange(-300.0f, 300.0f);
                }
                if (this.o > 1200.0f) {
                    fRandomFloatInRange += Utility.randomFloatInRange(-300.0f, 300.0f);
                    fRandomFloatInRange2 += Utility.randomFloatInRange(-300.0f, 300.0f);
                }
                if (y.a(fRandomFloatInRange, fRandomFloatInRange2, UnitMovementType.LAND)) {
                    fRandomFloatInRange += Utility.randomFloatInRange(-100.0f, 100.0f);
                    fRandomFloatInRange2 += Utility.randomFloatInRange(-100.0f, 100.0f);
                }
                if (y.a(fRandomFloatInRange, fRandomFloatInRange2, UnitMovementType.LAND)) {
                    fRandomFloatInRange += Utility.randomFloatInRange(-200.0f, 200.0f);
                    fRandomFloatInRange2 += Utility.randomFloatInRange(-200.0f, 200.0f);
                }
                if (y.a(fRandomFloatInRange, fRandomFloatInRange2, UnitMovementType.LAND)) {
                    fRandomFloatInRange += Utility.randomFloatInRange(-200.0f, 200.0f);
                    fRandomFloatInRange2 += Utility.randomFloatInRange(-200.0f, 200.0f);
                }
                if (y.a(fRandomFloatInRange, fRandomFloatInRange2, UnitMovementType.LAND)) {
                    this.j = 30.0f;
                } else {
                    this.r = fRandomFloatInRange;
                    this.s = fRandomFloatInRange2;
                    Command commandA5 = gameEngine.commandController.a(this.aiController);
                    Iterator it8 = this.F.iterator();
                    while (it8.hasNext()) {
                        UnitEntity unitEntity5 = (UnitEntity) it8.next();
                        if (((TransportUnitInterface) unitEntity5).getLoadedUnitCount() == 0) {
                            Command commandA6 = gameEngine.commandController.a(this.aiController);
                            commandA6.setTargetUnit(unitEntity5);
                            commandA6.setTargetPosition(this.posX, this.posY);
                        } else if (Utility.distanceSq(unitEntity5.posX, unitEntity5.posY, this.r, this.s) > 1600.0f) {
                            commandA5.setTargetUnit(unitEntity5);
                        }
                    }
                    commandA5.setTargetPosition(this.r, this.s);
                }
            }
            if (this.k == 0.0f) {
                this.k = 100.0f;
                Iterator it9 = this.F.iterator();
                while (it9.hasNext()) {
                    UnitEntity unitEntity6 = (UnitEntity) it9.next();
                    if (Utility.distanceSq(unitEntity6.posX, unitEntity6.posY, this.r, this.s) < 6400.0f) {
                        this.p = true;
                        ActionId actionIdCp2 = unitEntity6.getUnitAIPathfindPath();
                        Command commandA7 = gameEngine.commandController.a(this.aiController);
                        commandA7.setTargetUnit(unitEntity6);
                        commandA7.setActionId(actionIdCp2);
                    }
                }
            }
            if (this.p) {
                this.m.o();
                this.o += f;
            }
            boolean z2 = false;
            Iterator it10 = this.F.iterator();
            while (it10.hasNext()) {
                UnitEntity unitEntity7 = (UnitEntity) it10.next();
                if (!unitEntity7.isDestroyed && ((TransportUnitInterface) unitEntity7).getLoadedUnitCount() != 0) {
                    z2 = true;
                }
            }
            if (!z2 || this.o > 1700.0f) {
                e();
            }
        }
        if (this.h > 1500.0f && this.F.size() == 0) {
            destroy();
        }
    }

    public void e() {
        this.q = false;
        this.m = null;
        this.o = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.p = false;
        f();
    }

    public void a(float f, boolean z) {
        Iterator it = this.aiController.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if ((aIStrategyNode instanceof AIUnitGroupBase) && !(aIStrategyNode instanceof TransporterGroup) && (!z || (aIStrategyNode instanceof RallyGroup))) {
                AIUnitGroupBase aIUnitGroupBase = (AIUnitGroupBase) aIStrategyNode;
                if (aIUnitGroupBase.G.size() != 0 && !aIUnitGroupBase.m()) {
                    this.m = aIUnitGroupBase;
                    this.n = null;
                    return;
                }
            }
        }
    }

    public BaseZone a(boolean z) {
        BaseZone baseZone = null;
        Iterator it = this.aiController.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                BaseZone baseZone2 = (BaseZone) aIStrategyNode;
                if (!baseZone2.isUnderAttack || !z) {
                    if (baseZone2.stage == BaseZoneStage.Active) {
                        baseZone = baseZone2;
                        if (Utility.getRandomInt(3) == 0) {
                            return baseZone;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return baseZone;
    }

    public void f() {
        PointF randomTilePosition = null;
        if (1 != 0) {
            this.d = a(true);
            if (this.d == null) {
                this.d = a(false);
            }
            if (this.d != null) {
                randomTilePosition = this.d.getRandomPointInside();
            }
        }
        if (randomTilePosition == null) {
            randomTilePosition = this.aiController.getRandomTilePosition();
            this.d = null;
        }
        this.posX = randomTilePosition.a;
        this.posY = randomTilePosition.b;
    }
}
