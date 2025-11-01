package com.corrodinggames.rts.game.ai;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.d.BaseBuilding;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Serializable;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.a.o */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/o.class */
public abstract class AIStrategyNode extends Serializable {

    /* renamed from: Q */
    public int strategyId;

    /* renamed from: R */
    protected final AIController aiController;

    /* renamed from: S */
    public float posX;

    /* renamed from: T */
    public float posY;

    /* renamed from: U */
    public float radius;

    /* renamed from: V */
    public boolean isDestroyed;

    /* renamed from: W */
    static final ArrayList tempPointList = new ArrayList();

    @Override // com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) {
        gameOutputStream.writeFloat(this.posX);
        gameOutputStream.writeFloat(this.posY);
        gameOutputStream.writeFloat(this.radius);
    }

    /* renamed from: a */
    public void readFromInputStream(GameInputStream gameInputStream) {
        this.posX = gameInputStream.readFloat();
        this.posY = gameInputStream.readFloat();
        this.radius = gameInputStream.readFloat();
    }

    public AIStrategyNode(AIController aIController) {
        aIController.nextStrategyId++;
        this.strategyId = aIController.nextStrategyId;
        this.aiController = aIController;
        this.aiController.strategyNodes.add(this);
        this.aiController.activeStrategies.add(this);
    }

    public AIStrategyNode(AIController aIController, float f, float f2) {
        this(aIController);
        this.posX = f;
        this.posY = f2;
    }

    /* renamed from: p */
    public void destroy() {
        this.aiController.strategyNodes.remove(this);
        this.aiController.activeStrategies.remove(this);
        this.isDestroyed = true;
    }

    /* renamed from: c */
    public boolean isPointInside(float f, float f2) {
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, f, f2);
        float f3 = this.radius;
        if (fDistanceSq < f3 * f3) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public boolean isUnitInside(BaseUnit baseUnit) {
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY);
        float f = this.radius + baseUnit.speed;
        if (fDistanceSq < f * f) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean isUnitInRange(BaseUnit baseUnit, float f) {
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY);
        float f2 = this.radius + baseUnit.speed + f;
        if (fDistanceSq < f2 * f2) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public float getDistanceSqToUnit(BaseUnit baseUnit) {
        return Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY);
    }

    /* renamed from: a */
    public float getDistanceSqToZone(BaseZone baseZone) {
        return Utility.distanceSq(this.posX, this.posY, baseZone.posX, baseZone.posY);
    }

    /* renamed from: d */
    public float getDistanceSqToPoint(float f, float f2) {
        return Utility.distanceSq(this.posX, this.posY, f, f2);
    }

    /* renamed from: w */
    public PointF getRandomPointInside() {
        PointF pointF = new PointF();
        float fRandom = (float) (Math.random() * 360.0d);
        float fRandom2 = (float) (Math.random() * this.radius);
        pointF.a(this.posX + (Utility.fastCos(fRandom) * fRandom2), this.posY + (Utility.fastSin(fRandom) * fRandom2));
        return pointF;
    }

    /* renamed from: e */
    public PointF findBuildLocation(UnitType unitType) {
        int iC;
        GameEngine gameEngine = GameEngine.getInstance();
        PointF pointF = new PointF();
        float f = this.radius;
        UnitMovementType unitMovementType = UnitMovementType.LAND;
        GameObject gameObjectCanAttack = null;
        if (unitType == UnitTypeEnum.seaFactory) {
            f = 600.0f;
            unitMovementType = UnitMovementType.WATER;
        }
        for (int i = 0; i < 15; i++) {
            UnitTypeEnum unitTypeEnum = null;
            boolean z = false;
            boolean z2 = false;
            if (this instanceof BaseZone) {
                BaseZone baseZone = (BaseZone) this;
                if (i < 6 && unitType == UnitTypeEnum.fabricator) {
                    unitTypeEnum = UnitTypeEnum.fabricator;
                }
                if (unitTypeEnum != null) {
                    UnitEntity unitEntity = null;
                    if (gameObjectCanAttack == null) {
                        gameObjectCanAttack = BaseUnit.canAttack(unitType);
                    }
                    if (gameObjectCanAttack instanceof UnitEntity) {
                        unitEntity = (UnitEntity) gameObjectCanAttack;
                    }
                    int iCountUnitsOfType = baseZone.countUnitsOfType(unitTypeEnum);
                    if (unitEntity != null && iCountUnitsOfType > 1) {
                        int i2 = -1;
                        int randomIntInRange = Utility.getRandomIntInRange(0, iCountUnitsOfType - 1);
                        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
                        int size = BaseUnit.bE.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            BaseUnit baseUnit = baseUnitArrA[i3];
                            if (baseUnit.team == this.aiController && baseZone.countUnitsForStrategy(baseUnit) && baseUnit.isAlive() && this.aiController.isEligibleUnitForRandomSelection(baseUnit) && baseUnit.r() == unitTypeEnum) {
                                i2++;
                                if (i2 == randomIntInRange) {
                                    float f2 = baseUnit.posX;
                                    float f3 = baseUnit.posY;
                                    float fRandomFloatInRange = f2;
                                    float fRandomFloatInRange2 = f3;
                                    if (Utility.getRandomIntInRange(0, 1) == 0) {
                                        fRandomFloatInRange2 += Utility.randomFloatInRange(-150.0f, 150.0f);
                                    } else {
                                        fRandomFloatInRange += Utility.randomFloatInRange(-150.0f, 150.0f);
                                    }
                                    tempPointList.clear();
                                    gameEngine.gameUI.a(unitEntity, f2, f3, fRandomFloatInRange, fRandomFloatInRange2, false, tempPointList, (BaseUnit) null);
                                    if (tempPointList.size() > 0) {
                                        PointF pointF2 = (PointF) tempPointList.get(0);
                                        pointF.a(pointF2.a, pointF2.b);
                                        z = true;
                                    } else {
                                        z2 = true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (!z2) {
                if (!z) {
                    float fRandom = (float) (Math.random() * 360.0d);
                    float fRandom2 = (float) (Math.random() * f);
                    pointF.a(this.posX + (Utility.fastCos(fRandom) * fRandom2), this.posY + (Utility.fastSin(fRandom) * fRandom2));
                }
                gameEngine.tileMap.setCursorTileIndexFromWorldPoint(pointF.a, pointF.b);
                int i4 = gameEngine.tileMap.cursorTileX;
                int i5 = gameEngine.tileMap.cursorTileY;
                if (gameEngine.tileMap.isInBounds(i4, i5) && (((iC = y.c(i4, i5, unitMovementType)) > 5 || iC == 0) && BaseBuilding.canBuildingBePlacedAt(unitType, pointF.a, pointF.b, this.aiController))) {
                    return pointF;
                }
                if (unitType == UnitTypeEnum.seaFactory) {
                    f += 100.0f;
                }
            }
        }
        return null;
    }
}
