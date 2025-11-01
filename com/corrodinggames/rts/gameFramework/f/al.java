package com.corrodinggames.rts.gameFramework.f;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/al.class */
abstract class al {
    static al a = new al() { // from class: com.corrodinggames.rts.gameFramework.f.al.1
        @Override // com.corrodinggames.rts.gameFramework.f.al
        public boolean a(UnitEntity unitEntity) {
            if (unitEntity.canUnitAttack() && !unitEntity.isStealth() && unitEntity.unitTransportTarget == null && unitEntity.aq()) {
                return true;
            }
            return false;
        }
    };
    static al b = new al() { // from class: com.corrodinggames.rts.gameFramework.f.al.2
        @Override // com.corrodinggames.rts.gameFramework.f.al
        public boolean a(UnitEntity unitEntity) {
            if (unitEntity.canUnitAttack() && !unitEntity.isStealth() && unitEntity.unitTransportTarget == null) {
                return true;
            }
            return false;
        }
    };
    static al c = new al() { // from class: com.corrodinggames.rts.gameFramework.f.al.3
        @Override // com.corrodinggames.rts.gameFramework.f.al
        public boolean a(UnitEntity unitEntity) {
            if (unitEntity.r() != null && unitEntity.r().isLocked() && unitEntity.unitTransportTarget == null) {
                return true;
            }
            return false;
        }
    };
    static al d = new al() { // from class: com.corrodinggames.rts.gameFramework.f.al.4
        @Override // com.corrodinggames.rts.gameFramework.f.al
        public boolean a(UnitEntity unitEntity) {
            if (unitEntity.r() == UnitTypeEnum.fabricator && unitEntity.getUnitMovementType() < 3 && unitEntity.unitTransportTarget == null) {
                return true;
            }
            return false;
        }
    };
    static al e = new al() { // from class: com.corrodinggames.rts.gameFramework.f.al.5
        @Override // com.corrodinggames.rts.gameFramework.f.al
        public boolean a(UnitEntity unitEntity) {
            if (unitEntity.r() == UnitTypeEnum.landFactory && unitEntity.unitTransportTarget == null) {
                return true;
            }
            return false;
        }
    };
    static al f = new al() { // from class: com.corrodinggames.rts.gameFramework.f.al.6
        @Override // com.corrodinggames.rts.gameFramework.f.al
        public boolean a(UnitEntity unitEntity) {
            if (unitEntity.r() == UnitTypeEnum.airFactory && unitEntity.unitTransportTarget == null) {
                return true;
            }
            return false;
        }
    };

    public abstract boolean a(UnitEntity unitEntity);

    al() {
    }

    public static void a(ArrayList arrayList, al alVar, al alVar2) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.gameUI.getSelectedUnitCount() != 1) {
            arrayList.clear();
        }
        UnitEntity firstControllableSelectedUnit = gameEngine.gameUI.getFirstControllableSelectedUnit();
        if (firstControllableSelectedUnit != null) {
            if (alVar.a(firstControllableSelectedUnit) || (alVar2 != null && alVar2.a(firstControllableSelectedUnit))) {
                if (!arrayList.contains(firstControllableSelectedUnit)) {
                    arrayList.add(firstControllableSelectedUnit);
                }
            } else {
                arrayList.clear();
            }
        }
        UnitEntity unitEntityA = a(arrayList, alVar);
        if (unitEntityA == null && alVar2 != null) {
            unitEntityA = a(arrayList, alVar2);
        }
        if (unitEntityA == null) {
            arrayList.clear();
            if (firstControllableSelectedUnit != null) {
                arrayList.add(firstControllableSelectedUnit);
            }
            unitEntityA = a(arrayList, alVar);
            if (unitEntityA == null && alVar2 != null) {
                unitEntityA = a(arrayList, alVar2);
            }
        }
        if (unitEntityA != null) {
            gameEngine.gameUI.clearSelection();
            gameEngine.gameUI.selectUnit(unitEntityA);
            gameEngine.setPaintTeamColor(unitEntityA.posX, unitEntityA.posY);
            arrayList.add(unitEntityA);
        }
    }

    public static UnitEntity a(ArrayList arrayList, al alVar) {
        GameEngine gameEngine = GameEngine.getInstance();
        UnitEntity unitEntity = null;
        float f2 = -1.0f;
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnit;
                if (gameEngine.gameUI.canControlUnit(unitEntity2) && alVar.a(unitEntity2) && !arrayList.contains(unitEntity2)) {
                    float fDistanceSq = Utility.distanceSq(gameEngine.worldHeight + gameEngine.cameraShakeDecay, gameEngine.screenWidth + gameEngine.cameraShakeTime, unitEntity2.posX, unitEntity2.posY);
                    if (unitEntity == null || fDistanceSq < f2) {
                        f2 = fDistanceSq;
                        unitEntity = unitEntity2;
                    }
                }
            }
        }
        return unitEntity;
    }
}
