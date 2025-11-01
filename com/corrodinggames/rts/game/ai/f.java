package com.corrodinggames.rts.game.ai;

import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitCommandType;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.a.ActionType;
import com.corrodinggames.rts.gameFramework.Utility;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/a/f.class */
public class f {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(UnitEntity unitEntity) {
        UnitCommand unitCommandAr;
        boolean z = false;
        if (unitEntity.aq()) {
            z = true;
        }
        if (!z && (unitCommandAr = unitEntity.ar()) != null && unitCommandAr.getCommandType() == UnitCommandType.reclaim) {
            z = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(UnitEntity unitEntity) {
        boolean z = false;
        if (unitEntity.aq()) {
            z = true;
        }
        return z;
    }

    public static Object a(AbstractList abstractList) {
        int size = abstractList.size();
        if (size == 0) {
            return null;
        }
        return abstractList.get(Utility.getRandomIntInRange(0, size - 1));
    }

    public static boolean a(UnitEntity unitEntity, AnimationTag animationTag) {
        UnitType unitTypeR = unitEntity.r();
        if ((unitTypeR instanceof CustomUnitConfig) && AnimationTag.a(animationTag, ((CustomUnitConfig) unitTypeR).f41fv)) {
            return true;
        }
        return false;
    }

    public static AbstractUnitAction a(AIController aIController, UnitEntity unitEntity, ActionType actionType) {
        ArrayList arrayListN = unitEntity.getAvailableActions();
        ArrayList reusableList = aIController.getReusableList();
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
            if (abstractUnitAction.getActionTypeForUnit(unitEntity) == actionType) {
                reusableList.add(abstractUnitAction);
            }
        }
        if (reusableList.size() > 0) {
            return (AbstractUnitAction) a(reusableList);
        }
        return null;
    }
}
