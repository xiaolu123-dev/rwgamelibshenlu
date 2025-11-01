package com.corrodinggames.rts.game.ai;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.PathfindingUtils;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.h.WaterUnit;
import com.corrodinggames.rts.gameFramework.Command;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.m;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.a.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/g.class */
public class UnitGroup extends AIUnitGroupBase {
    boolean a;
    String b;
    boolean c;
    boolean d;
    boolean e;
    boolean f;
    UnitEntity g;
    boolean h;
    int i;
    int j;
    BaseZone k;
    float l;
    float m;
    float n;
    float o;
    float p;
    boolean q;
    boolean r;
    boolean s;
    float t;
    float u;
    boolean v;
    BaseUnit w;
    float x;
    float y;
    float z;
    int A;
    boolean B;
    public int C;
    public BaseUnit D;
    UnitMovementType E;

    @Override // com.corrodinggames.rts.game.ai.AIUnitGroupBase
    public boolean a() {
        return this.a;
    }

    @Override // com.corrodinggames.rts.game.ai.AIUnitGroupBase
    public boolean b() {
        if (!this.h) {
            return true;
        }
        return false;
    }

    public static UnitGroup a(AIController aIController, UnitEntity unitEntity) {
        UnitGroup unitGroup = new UnitGroup(aIController, false);
        unitGroup.a = true;
        unitGroup.c = true;
        unitGroup.d = true;
        unitGroup.e = true;
        unitGroup.g = unitEntity;
        unitGroup.a(unitEntity);
        unitGroup.A = 0;
        unitGroup.k();
        return unitGroup;
    }

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeBoolean(this.h);
        gameOutputStream.writeInt(this.i);
        gameOutputStream.writeInt(this.j);
        gameOutputStream.writeInt(this.F.size());
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            gameOutputStream.writeUnitIdOrNullUnitEntity((UnitEntity) it.next());
        }
        gameOutputStream.writeByte(7);
        gameOutputStream.writeBoolean(false);
        gameOutputStream.writeBoolean(this.s);
        gameOutputStream.writeFloat(this.o);
        gameOutputStream.writeInt(this.G.size());
        Iterator it2 = this.G.iterator();
        while (it2.hasNext()) {
            gameOutputStream.writeUnitIdOrNullUnitEntity((UnitEntity) it2.next());
        }
        gameOutputStream.writeBoolean(this.B);
        gameOutputStream.writeBoolean(this.a);
        gameOutputStream.writeBoolean(this.c);
        gameOutputStream.writeBoolean(this.d);
        gameOutputStream.writeBoolean(this.e);
        gameOutputStream.writeBoolean(this.f);
        gameOutputStream.writeUnitIdOrNullUnitEntity(this.g);
        gameOutputStream.writeInt(this.A);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.ai.AIStrategyNode
    /* renamed from: a */
    public void readFromInputStream(GameInputStream gameInputStream) {
        this.h = gameInputStream.readBoolean();
        this.i = gameInputStream.readInt();
        this.j = gameInputStream.readInt();
        q();
        int i = gameInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            UnitEntity unitEntity = gameInputStream.readUnitEntity();
            if (unitEntity != null) {
                a(unitEntity);
            }
        }
        byte b = gameInputStream.readByte();
        if (b >= 1) {
            gameInputStream.readBoolean();
        }
        if (b >= 2) {
            this.s = gameInputStream.readBoolean();
        }
        if (b >= 3) {
            this.o = gameInputStream.readFloat();
        }
        if (b >= 4) {
            this.G.clear();
            int i3 = gameInputStream.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                UnitEntity unitEntity2 = gameInputStream.readUnitEntity();
                if (unitEntity2 != null) {
                    this.G.add(unitEntity2);
                }
            }
        }
        if (b >= 5) {
            this.B = gameInputStream.readBoolean();
        }
        if (b >= 6) {
            this.a = gameInputStream.readBoolean();
            this.c = gameInputStream.readBoolean();
            this.d = gameInputStream.readBoolean();
            this.e = gameInputStream.readBoolean();
            this.f = gameInputStream.readBoolean();
            this.g = gameInputStream.readUnitEntity();
        }
        if (b >= 7) {
            this.A = gameInputStream.readInt();
        }
        if (!this.B) {
            Iterator it = this.F.iterator();
            while (it.hasNext()) {
                UnitEntity unitEntity3 = (UnitEntity) it.next();
                if (unitEntity3 instanceof WaterUnit) {
                    if (unitEntity3 != null && unitEntity3.aB == this) {
                        unitEntity3.aB = null;
                    }
                    if (unitEntity3 != null) {
                        this.G.remove(unitEntity3);
                    }
                    it.remove();
                }
            }
        }
        super.readFromInputStream(gameInputStream);
    }

    public UnitGroup(AIController aIController) {
        super(aIController);
        this.h = true;
        this.l = 1000.0f;
        this.m = 100.0f;
        this.n = 4000.0f;
        this.o = 0.0f;
        this.p = 1000.0f;
        this.q = false;
        this.r = false;
        this.s = false;
        this.t = 0.0f;
        this.u = 0.0f;
        this.C = -9999;
        this.D = null;
        this.E = UnitMovementType.NONE;
    }

    public UnitGroup(AIController aIController, boolean z) {
        this(aIController);
        this.h = z;
    }

    @Override // com.corrodinggames.rts.game.ai.AIUnitGroupBase
    protected void a(UnitEntity unitEntity) {
        super.a(unitEntity);
        this.E = j();
    }

    public void c() {
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (!baseUnit.isDestroyed && baseUnit.team == this.aiController && this.A > this.F.size() && (baseUnit instanceof UnitEntity)) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (!unitEntity.isActive && !unitEntity.isAIUnit && unitEntity.aB == null && this.aiController.isCombatCustomUnit(unitEntity) && this.aiController.isEligibleUnitForRandomSelection(unitEntity)) {
                    if (this.B) {
                        if (baseUnit.getAirUnitMovementType() != UnitMovementType.LAND) {
                            if (!this.aiController.isPathPossibleForUnit(unitEntity, this.posX, this.posY) || (!b() && Utility.getRandomIntInRange(0, 100) <= 2)) {
                                a(unitEntity);
                            }
                        }
                    } else if (baseUnit.getAirUnitMovementType() != UnitMovementType.WATER) {
                        if (!this.aiController.isPathPossibleForUnit(unitEntity, this.posX, this.posY)) {
                        }
                        a(unitEntity);
                    }
                }
            }
        }
    }

    public boolean d() {
        if (this.A <= this.F.size()) {
            return true;
        }
        return false;
    }

    public BaseUnit a(float f) {
        if (GameEngine.getInstance().lastTick - (f * 1000.0f) < this.C) {
            return this.D;
        }
        return null;
    }

    public BaseUnit e() {
        BaseUnit baseUnitA = a(6.0f);
        if (baseUnitA != null) {
            return baseUnitA;
        }
        return null;
    }

    public BaseUnit f() {
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnitAb = ((UnitEntity) it.next()).ab();
            if (baseUnitAb != null) {
                return baseUnitAb;
            }
        }
        return null;
    }

    public void a(Command command, boolean z, BaseUnit baseUnit) {
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (!z || unitEntity.aq()) {
                if (baseUnit == null || this.aiController.canUnitReachUnit(unitEntity, baseUnit)) {
                    command.setTargetUnit(unitEntity);
                }
            }
        }
    }

    public void a(String str) {
        this.b = str;
    }

    public PointF a(BaseUnit baseUnit) {
        PointF pointF = new PointF();
        pointF.a = this.posX;
        pointF.b = this.posY;
        float fRandom = (float) (Math.random() * 360.0d);
        float fRandomFloatInRange = Utility.randomFloatInRange(50.0f, 100.0f);
        pointF.a += Utility.fastCos(fRandom) * fRandomFloatInRange;
        pointF.b += Utility.fastSin(fRandom) * fRandomFloatInRange;
        if (baseUnit != null) {
            float angleBetweenPoints = Utility.getAngleBetweenPoints(pointF.a, pointF.b, baseUnit.posX, baseUnit.posY);
            float fRandomFloatInRange2 = Utility.randomFloatInRange(100.0f, 200.0f);
            pointF.a += Utility.fastCos(angleBetweenPoints) * (-fRandomFloatInRange2);
            pointF.b += Utility.fastSin(angleBetweenPoints) * (-fRandomFloatInRange2);
        }
        return pointF;
    }

    @Override // com.corrodinggames.rts.game.ai.AIUnitGroupBase
    public void b(float f) {
        BaseUnit baseUnitE;
        super.b(f);
        n();
        this.E = j();
        if (!this.f && (baseUnitE = e()) != null && f() == null) {
            if (a(baseUnitE, false)) {
                a("fighting attacker");
                Command commandA = GameEngine.getInstance().commandController.a(this.aiController);
                a(commandA, true, baseUnitE);
                commandA.setAttackMoveTarget(baseUnitE.posX, baseUnitE.posY, false);
                return;
            }
            a("flight from attacker");
            PointF pointFA = a(baseUnitE);
            this.posX = pointFA.a;
            this.posY = pointFA.b;
            if (this.z > 200.0f) {
                this.z = 200.0f;
            }
        }
    }

    @Override // com.corrodinggames.rts.game.ai.AIUnitGroupBase
    public void c(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.x += f;
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (unitEntity != null && this.C < unitEntity.bs) {
                this.C = unitEntity.bs;
                this.D = unitEntity.unitTarget1;
            }
        }
        n();
        if (d()) {
            this.l = Utility.trim(this.l, f);
        } else if (this.v) {
        }
        this.y = Utility.trim(this.y, f);
        this.z = Utility.trim(this.z, f);
        this.p = Utility.trim(this.p, f);
        if (!this.v && !this.r && !d() && this.y == 0.0f) {
            this.y = 200 + Utility.getRandomInt(200);
            c();
        }
        if (!this.v || this.q) {
            if (!this.q) {
                this.n = Utility.trim(this.n, f);
                if (this.n == 0.0f) {
                    if (this.k == null) {
                        this.k = g();
                    }
                    if (this.k != null) {
                        PointF pointFW = this.k.getRandomPointInside();
                        if (!a(pointFW.a, pointFW.b)) {
                            this.n = 100.0f;
                            a("random move: bad target");
                        } else {
                            this.n = 4000.0f;
                            this.posX = pointFW.a;
                            this.posY = pointFW.b;
                            a("random move");
                        }
                    } else {
                        a("random move: no linked base");
                    }
                }
            }
            if (this.z == 0.0f) {
                this.z = 800.0f;
                Command commandA = gameEngine.commandController.a(this.aiController);
                Iterator it2 = this.F.iterator();
                while (it2.hasNext()) {
                    UnitEntity unitEntity2 = (UnitEntity) it2.next();
                    boolean z = true;
                    if (getDistanceSqToUnit(unitEntity2) < 28900.0f) {
                        z = false;
                    }
                    if (!this.f && unitEntity2.canUnitAttack() && !unitEntity2.aq()) {
                        z = false;
                    }
                    if (z) {
                        commandA.setTargetUnit(unitEntity2);
                    }
                }
                if (this.f) {
                    commandA.setTargetPosition(this.posX, this.posY);
                } else {
                    commandA.setAttackPosition(this.posX, this.posY);
                }
            }
        }
        if (this.h) {
            e(f);
        } else {
            d(f);
        }
        if (this.A == 0 && this.F.size() == 0) {
            destroy();
        }
        if (this.c) {
            if (this.g == null || this.g.isDestroyed) {
                destroy();
            }
        }
    }

    BaseZone g() {
        float f = -1.0f;
        BaseZone baseZone = null;
        Iterator it = this.aiController.activeStrategies.iterator();
        while (it.hasNext()) {
            AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
            if (aIStrategyNode instanceof BaseZone) {
                BaseZone baseZone2 = (BaseZone) aIStrategyNode;
                if (b(baseZone2.posX, baseZone2.posY)) {
                    float fD = baseZone2.getDistanceSqToPoint(this.posX, this.posY);
                    if (baseZone == null || fD < f) {
                        f = fD;
                        baseZone = baseZone2;
                    }
                }
            }
        }
        return baseZone;
    }

    public void d(float f) {
        if (this.k == null || this.k.isDestroyed) {
            k();
        }
        if (this.c && this.g != null) {
            if (this.e && !this.f) {
                if (this.g.currentHealth / this.g.maxHealth < 0.5d) {
                    this.f = true;
                    if (this.z > 100.0f) {
                        this.z = 100.0f;
                    }
                }
                if (this.w == null) {
                    k();
                }
            } else {
                if (this.g.currentHealth / this.g.maxHealth > 0.6d) {
                    this.f = false;
                }
                boolean z = false;
                if (this.k != null && !this.k.isContested) {
                    z = true;
                }
                if (!z) {
                    BaseZone baseZoneCheckUnitVariableCondition = this.aiController.checkUnitVariableCondition(this.g.getAirUnitMovementType(), this.g.posX, this.g.posY, true);
                    if (baseZoneCheckUnitVariableCondition != null) {
                        this.k = baseZoneCheckUnitVariableCondition;
                    }
                    if (this.k != null) {
                        PointF pointFW = this.k.getRandomPointInside();
                        this.posX = pointFW.a;
                        this.posY = pointFW.b;
                        if (this.z > 100.0f) {
                            this.z = 100.0f;
                        }
                        a("moving to new base");
                    }
                }
            }
        }
        if (this.k != null) {
            for (int i = 0; i < 2; i++) {
                if (this.p == 0.0f) {
                    BaseUnit closestEnemyUnit = this.k.getClosestEnemyUnit();
                    if (closestEnemyUnit == null) {
                        break;
                    }
                    if (a(closestEnemyUnit, false)) {
                        this.w = closestEnemyUnit;
                        this.p = 500.0f;
                        this.n = 2000.0f;
                        if (!this.f) {
                            this.posX = closestEnemyUnit.posX;
                            this.posY = closestEnemyUnit.posY;
                        }
                        if (this.z > 100.0f) {
                            this.z = 100.0f;
                        }
                        a("defending base");
                    }
                }
            }
            if (this.p == 0.0f) {
                this.f = false;
                this.w = null;
            }
        }
    }

    public void e(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.v) {
            if (this.w == null || !this.w.isAlive() || this.w.isDestroyed || !this.r) {
                this.w = this.aiController.getRandomEnemyUnit();
                if (this.w != null && !a(this.w, true)) {
                    this.w = null;
                }
            }
            if (this.w != null) {
                if (this.q) {
                    this.u += f;
                    if (!this.r) {
                        this.t = Utility.trim(this.t, f);
                        if (this.t == 0.0f) {
                            this.t = 20.0f;
                            h();
                        }
                    } else {
                        boolean z = false;
                        Iterator it = this.F.iterator();
                        while (it.hasNext()) {
                            if (getDistanceSqToUnit((UnitEntity) it.next()) > 28900.0f) {
                                z = true;
                            }
                        }
                        if (!z) {
                            this.q = false;
                        }
                        Iterator it2 = this.F.iterator();
                        while (it2.hasNext()) {
                            if (((UnitEntity) it2.next()).bs > gameEngine.lastTick - 1000) {
                                this.q = false;
                                a("Not staging due to damage");
                            }
                        }
                    }
                    if (this.u > 17000.0f) {
                        this.q = false;
                        a("attacking target");
                    }
                } else {
                    this.o += f;
                    if (this.z == 0.0f) {
                        this.z = 800.0f;
                        boolean z2 = false;
                        m mVar = new m();
                        Iterator it3 = this.F.iterator();
                        while (it3.hasNext()) {
                            UnitEntity unitEntity = (UnitEntity) it3.next();
                            boolean z3 = true;
                            if (this.w != null) {
                                if (!this.aiController.canUnitReachUnit(unitEntity, this.w)) {
                                    z3 = false;
                                }
                                if (z3 && !PathfindingUtils.a(unitEntity, this.w)) {
                                    z3 = false;
                                }
                            }
                            if (z3) {
                                z2 = true;
                                mVar.add(unitEntity);
                            }
                        }
                        if (!z2) {
                            this.q = false;
                            a("cannot reach main target");
                        } else {
                            Command commandA = gameEngine.commandController.a(this.aiController);
                            commandA.addUnitsToCommand(mVar);
                            if (this.w != null && Utility.getRandomIntInRange(0, 100) < 80) {
                                commandA.setAttackMoveTarget(this.w.posX, this.w.posY, true);
                            } else {
                                commandA.setAttackTarget(this.w, true);
                            }
                            a("attacking main target");
                        }
                    }
                }
            }
        } else if (this.l == 0.0f) {
            this.v = true;
            this.q = true;
        }
        if (this.v) {
            if (this.F.size() == 0) {
                destroy();
            }
            if (this.o > 1000.0f && this.F.size() < 3) {
                destroy();
            }
            if (this.o > 11000.0f) {
                destroy();
            }
        }
    }

    public void h() {
        float f = this.w.posX;
        float f2 = this.w.posY;
        float angleBetweenPoints = Utility.getAngleBetweenPoints(f, f2, this.posX, this.posY);
        float fDistance = Utility.distance(f, f2, this.posX, this.posY);
        if (Utility.getRandomIntInRange(0, 100) < 80) {
            angleBetweenPoints += Utility.getRandomIntInRange(-110, 110);
        }
        int i = (int) (fDistance * 0.6d);
        if (i < 720) {
            i = 720;
        }
        float randomIntInRange = Utility.getRandomIntInRange(50, i);
        if (Utility.getRandomIntInRange(0, 100) < 80 && randomIntInRange < 450.0f) {
            randomIntInRange = Utility.getRandomIntInRange(450, i);
        }
        float fFastCos = f + (Utility.fastCos(angleBetweenPoints) * randomIntInRange);
        float fFastSin = f2 + (Utility.fastSin(angleBetweenPoints) * randomIntInRange);
        boolean z = true;
        if (!a(fFastCos, fFastSin)) {
            z = false;
        }
        boolean z2 = false;
        boolean z3 = false;
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (unitEntity.getAirUnitMovementType() == UnitMovementType.LAND) {
                z2 = true;
            }
            if (unitEntity.getAirUnitMovementType() == UnitMovementType.WATER) {
                z3 = true;
            }
        }
        if (z2) {
            if (this.aiController.activeTransporterGroupCount == 0 && !b(fFastCos, fFastSin)) {
                z = false;
            }
            if (!this.aiController.isPathPossibleBetweenPoints(fFastCos, fFastSin, this.w.posX, this.w.posY, UnitMovementType.LAND) && Utility.getRandomIntInRange(0, 100) < 98) {
                z = false;
            }
        }
        if (z3) {
            if (!b(fFastCos, fFastSin)) {
                z = false;
            }
            if (!this.aiController.isPathPossibleBetweenPoints(fFastCos, fFastSin, this.w.posX, this.w.posY, UnitMovementType.WATER)) {
                z = false;
            }
        }
        if (z) {
            this.posX = fFastCos;
            this.posY = fFastSin;
            this.z = 0.0f;
            this.r = true;
            this.G.clear();
            Iterator it2 = this.F.iterator();
            while (it2.hasNext()) {
                UnitEntity unitEntity2 = (UnitEntity) it2.next();
                if (unitEntity2.getAirUnitMovementType() != UnitMovementType.WATER && !this.aiController.isPathPossibleForUnit(unitEntity2, this.posX, this.posY)) {
                    this.G.add(unitEntity2);
                }
            }
        }
    }

    public UnitMovementType i() {
        return this.E;
    }

    public UnitMovementType j() {
        if (this.F.size() == 0) {
            if (this.B) {
                return UnitMovementType.WATER;
            }
            return UnitMovementType.LAND;
        }
        boolean z = true;
        Iterator it = this.F.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((UnitEntity) it.next()).getAirUnitMovementType() != UnitMovementType.AIR) {
                z = false;
                break;
            }
        }
        if (z) {
            return UnitMovementType.AIR;
        }
        if (this.B) {
            boolean z2 = true;
            Iterator it2 = this.F.iterator();
            while (it2.hasNext()) {
                if (((UnitEntity) it2.next()).getAirUnitMovementType() == UnitMovementType.WATER) {
                    z2 = false;
                }
            }
            if (z2) {
                return UnitMovementType.HOVER;
            }
            return UnitMovementType.WATER;
        }
        boolean z3 = true;
        Iterator it3 = this.F.iterator();
        while (it3.hasNext()) {
            UnitMovementType unitMovementTypeH = ((UnitEntity) it3.next()).getAirUnitMovementType();
            if (unitMovementTypeH == UnitMovementType.LAND || unitMovementTypeH == UnitMovementType.OVER_CLIFF) {
                z3 = false;
            }
        }
        if (z3) {
            return UnitMovementType.HOVER;
        }
        return UnitMovementType.LAND;
    }

    public boolean a(float f, float f2) {
        return !y.a(f, f2, i());
    }

    public boolean b(float f, float f2) {
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            if (!this.aiController.isPathPossibleForUnit((UnitEntity) it.next(), f, f2)) {
                return false;
            }
        }
        return true;
    }

    public boolean a(BaseUnit baseUnit, boolean z) {
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (z || this.aiController.isPathPossibleForUnit(unitEntity, baseUnit.posX, baseUnit.posY)) {
                if (PathfindingUtils.a(unitEntity, baseUnit)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void k() {
        PointF randomTilePosition = null;
        if (this.c && this.g != null) {
            this.posX = this.g.posX;
            this.posY = this.g.posY;
            this.k = this.aiController.findNearestZone(this.g.posX, this.g.posY);
            return;
        }
        if (1 != 0) {
            int i = 0;
            while (i < 7) {
                boolean z = i > 3;
                if (randomTilePosition == null) {
                    Iterator it = this.aiController.activeStrategies.iterator();
                    while (it.hasNext()) {
                        AIStrategyNode aIStrategyNode = (AIStrategyNode) it.next();
                        if (aIStrategyNode instanceof BaseZone) {
                            BaseZone baseZone = (BaseZone) aIStrategyNode;
                            if (baseZone.stage == BaseZoneStage.Active && (baseZone.u() > 2 || z)) {
                                if (randomTilePosition == null || Utility.getRandomInt(this.aiController.advancedBaseCount + 2) == 0) {
                                    for (int i2 = 0; i2 < 10; i2++) {
                                        if (randomTilePosition == null) {
                                            PointF pointFW = baseZone.getRandomPointInside();
                                            if (a(pointFW.a, pointFW.b)) {
                                                randomTilePosition = pointFW;
                                            }
                                        }
                                    }
                                    this.k = baseZone;
                                }
                            }
                        }
                    }
                }
                i++;
            }
        }
        if (randomTilePosition == null) {
            randomTilePosition = this.aiController.getRandomTilePosition();
            this.k = null;
        }
        this.posX = randomTilePosition.a;
        this.posY = randomTilePosition.b;
    }
}
