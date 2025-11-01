package com.corrodinggames.rts.gameFramework.n;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/n/i.class */
class i {
    boolean a;
    com.corrodinggames.rts.gameFramework.utility.m b = new com.corrodinggames.rts.gameFramework.utility.m();
    final /* synthetic */ MissionEngine c;

    i(MissionEngine missionEngine) {
        this.c = missionEngine;
    }

    public void a(UnitType unitType, int i) {
        UnitType unitTypeC = CustomUnitConfig.c(unitType);
        if (unitTypeC != null) {
            unitType = unitTypeC;
        }
        b(unitType, i);
    }

    public void b(UnitType unitType, int i) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            if (jVar.a == unitType) {
                jVar.b += i;
                return;
            }
        }
        j jVar2 = new j(this);
        jVar2.a = unitType;
        jVar2.b = i;
        this.b.add(jVar2);
    }

    public void a(float f, float f2) {
        GameEngine gameEngine = GameEngine.getInstance();
        int i = 0;
        PlayerTeam playerTeamK = PlayerTeam.k(1);
        if (playerTeamK == null) {
            GameEngine.logInfo("Warning: Creating missing wave team AI");
            playerTeamK = new AIController(1);
            playerTeamK.teamColorId = 100;
            playerTeamK.isTeamObserver = true;
        }
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            for (int i2 = 0; i2 < jVar.b; i2++) {
                BaseUnit baseUnitCreateUnitInstance = jVar.a.createUnitInstance();
                baseUnitCreateUnitInstance.posX = f + Utility.getDeterministicRandomIntInRange(-85, 85, i + 0);
                baseUnitCreateUnitInstance.posY = f2 + Utility.getDeterministicRandomIntInRange(-85, 85, i + 1);
                baseUnitCreateUnitInstance.rotationSpeed = Utility.getDeterministicRandomIntInRange(-180, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, i + 2);
                i += 3;
                baseUnitCreateUnitInstance.setUnitTeam(playerTeamK);
                if (baseUnitCreateUnitInstance.posX < 0.0f) {
                    baseUnitCreateUnitInstance.posX = 0.0f;
                }
                if (baseUnitCreateUnitInstance.posY < 0.0f) {
                    baseUnitCreateUnitInstance.posY = 0.0f;
                }
                if (baseUnitCreateUnitInstance.posX > gameEngine.tileMap.getWorldWidth()) {
                    baseUnitCreateUnitInstance.posX = gameEngine.tileMap.getWorldWidth();
                }
                if (baseUnitCreateUnitInstance.posY > gameEngine.tileMap.getWorldHeight()) {
                    baseUnitCreateUnitInstance.posY = gameEngine.tileMap.getWorldHeight();
                }
                if (i2 == 0) {
                    gameEngine.minimap.addGraphicsOperation(baseUnitCreateUnitInstance);
                }
            }
        }
    }

    public String toString() {
        if (this.b.size() == 0) {
            return "No units";
        }
        String str = VariableScope.nullOrMissingString;
        boolean z = true;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            j jVar = (j) it.next();
            if (!z) {
                str = str + ", ";
            }
            z = false;
            str = (str + jVar.b + "x ") + jVar.a.getUnitName();
        }
        return str;
    }
}
