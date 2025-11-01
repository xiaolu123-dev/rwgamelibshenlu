package com.corrodinggames.rts.gameFramework.n;

import android.graphics.PointF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.gameFramework.Command;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.f.Message;
import com.corrodinggames.rts.gameFramework.f.MinimapEffectType;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.n.a.TriggerCondition;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.n.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/n/d.class */
public class TriggerExecutor {
    public static void a(MissionEngine missionEngine, MapTrigger mapTrigger) {
        GameEngine gameEngine = GameEngine.getInstance();
        boolean z = false;
        if (!mapTrigger.j) {
            z = true;
        }
        missionEngine.a(mapTrigger);
        mapTrigger.i = true;
        mapTrigger.j = true;
        mapTrigger.k = gameEngine.lastTick;
        boolean z2 = false;
        if (mapTrigger.A != null) {
            Message messageAddMessage = gameEngine.gameUI.messageManager.addMessage((String) null, mapTrigger.A.b());
            if (messageAddMessage != null) {
                String strB = mapTrigger.b("globalMessage_delayPerChar");
                if (strB != null) {
                    if (strB.equals("slow")) {
                        messageAddMessage.field_e = 18;
                    } else {
                        int iB = mapTrigger.b("globalMessage_delayPerChar", -1);
                        if (iB != -1) {
                            messageAddMessage.field_e = iB;
                        }
                    }
                }
                int iC = mapTrigger.c("globalMessage_textColor", -1);
                if (iC != -1) {
                    messageAddMessage.field_f = iC;
                }
            }
            z2 = true;
        }
        String strB2 = mapTrigger.b("debugMessage");
        if (strB2 != null) {
            mapTrigger.h("Debug: " + strB2);
            if (gameEngine.isGameStarted && gameEngine.isNetworkGameActive) {
                NetworkEngine.a((String) null, "Debug: " + strB2);
            }
            z2 = true;
        }
        if (mapTrigger.a("showOnMap", false)) {
            gameEngine.minimap.addEffect(mapTrigger.b(), mapTrigger.c(), MinimapEffectType.message);
            z2 = true;
        }
        if (mapTrigger.f.a > 0) {
            Iterator it = mapTrigger.f.iterator();
            while (it.hasNext()) {
                if (((TriggerCondition) it.next()).c(mapTrigger)) {
                    z2 = true;
                }
            }
        }
        if (mapTrigger.g == TriggerType.objective) {
            if (z) {
                mapTrigger.h("objective met");
            }
            z2 = true;
        }
        if (mapTrigger.g == TriggerType.trigger_basic) {
            z2 = true;
        }
        if (mapTrigger.g == TriggerType.trigger_unitDetect) {
            z2 = true;
        }
        if (mapTrigger.g == TriggerType.trigger_teamTagDetect) {
            z2 = true;
        }
        if (mapTrigger.g == TriggerType.mapText) {
            z2 = true;
        }
        if (mapTrigger.g == TriggerType.moveCamera) {
            z2 = true;
            gameEngine.setPaintTeamColor(mapTrigger.b(), mapTrigger.c());
        }
        if (mapTrigger.g == TriggerType.event_unitAdd) {
            float fB = mapTrigger.b();
            float fC = mapTrigger.c();
            PlayerTeam playerTeamA = mapTrigger.a();
            if (playerTeamA == null) {
                mapTrigger.g("No team set, cannot spawn");
            } else if (mapTrigger.v != null) {
                mapTrigger.v.a(fB, fC, 0.0f, 0.0f, playerTeamA, false, null, null, false);
            } else {
                mapTrigger.g("No valid unit list to spawn");
            }
            z2 = true;
        }
        if (mapTrigger.g == TriggerType.event_changeCredits) {
            PlayerTeam playerTeamA2 = mapTrigger.a();
            if (playerTeamA2 == null) {
                mapTrigger.g("Team not set for changeCredits");
                return;
            }
            if (mapTrigger.d("set") != null) {
                playerTeamA2.credits = r0.intValue();
            }
            if (mapTrigger.d("add") != null) {
                playerTeamA2.d(r0.intValue());
            }
            return;
        }
        if (mapTrigger.g == TriggerType.event_teamTags) {
            PlayerTeam playerTeamA3 = mapTrigger.a();
            if (playerTeamA3 == null) {
                mapTrigger.g("Team not set for event_teamTags");
                return;
            }
            String strA = mapTrigger.a("addTeamTags", (String) null);
            if (strA != null) {
                playerTeamA3.b(AnimationTag.a(strA));
            }
            String strA2 = mapTrigger.a("removeTeamTags", (String) null);
            if (strA2 != null) {
                playerTeamA3.c(AnimationTag.a(strA2));
            }
            return;
        }
        if (mapTrigger.g == TriggerType.event_move) {
            String strB3 = mapTrigger.b("target");
            if (strB3 == null) {
                MissionEngine.i("Move trigger has no target id:" + mapTrigger.a);
                return;
            }
            PointF pointFF = missionEngine.f(strB3);
            if (pointFF == null) {
                MissionEngine.i("Move trigger: Cannot find target for:" + mapTrigger.a + " target:" + strB3);
                return;
            }
            PlayerTeam playerTeamA4 = mapTrigger.a();
            if (playerTeamA4 == null) {
                MissionEngine.i("Team not set map trigger:" + mapTrigger.a);
                return;
            }
            int i = 0;
            Command commandCreateCommandForTeam = gameEngine.commandController.createCommandForTeam(playerTeamA4);
            Iterator it2 = BaseUnit.bE.iterator();
            while (it2.hasNext()) {
                BaseUnit baseUnit = (BaseUnit) it2.next();
                if (baseUnit.team == playerTeamA4 && (baseUnit instanceof UnitEntity) && mapTrigger.a(baseUnit) && mapTrigger.b(baseUnit)) {
                    commandCreateCommandForTeam.setTargetUnit((UnitEntity) baseUnit);
                    i++;
                }
            }
            commandCreateCommandForTeam.setTargetPosition(pointFF.a, pointFF.b);
            if (z) {
                missionEngine.b("firstActivation: move at:" + gameEngine.lastTick + " for teamId:" + playerTeamA4.teamId + " to targetId:" + strB3 + " (#units:" + i + ")");
            }
            if (mapTrigger.b("unload") != null) {
                Iterator it3 = BaseUnit.bE.iterator();
                while (it3.hasNext()) {
                    BaseUnit baseUnit2 = (BaseUnit) it3.next();
                    if (baseUnit2.team == playerTeamA4 && (baseUnit2 instanceof UnitEntity) && mapTrigger.a(baseUnit2) && mapTrigger.b(baseUnit2) && baseUnit2.getUnitAIPathfindCost()) {
                        UnitEntity unitEntity = (UnitEntity) baseUnit2;
                        Command commandCreateCommandForTeam2 = gameEngine.commandController.createCommandForTeam(playerTeamA4);
                        commandCreateCommandForTeam2.isQueued = true;
                        commandCreateCommandForTeam2.setTargetUnit(unitEntity);
                        commandCreateCommandForTeam2.setActionId(unitEntity.getUnitAIPathfindPath());
                    }
                }
            }
            return;
        }
        if (mapTrigger.g == TriggerType.event_unitRemove) {
            com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
            Iterator it4 = BaseUnit.bE.iterator();
            while (it4.hasNext()) {
                BaseUnit baseUnit3 = (BaseUnit) it4.next();
                if ((baseUnit3 instanceof UnitEntity) && mapTrigger.a(baseUnit3) && mapTrigger.b(baseUnit3)) {
                    mVar.add(baseUnit3);
                }
            }
            if (mVar.size() > 0) {
                Iterator it5 = mVar.iterator();
                while (it5.hasNext()) {
                    BaseUnit baseUnit4 = (BaseUnit) it5.next();
                    baseUnit4.getUnitAICondition();
                    if ((baseUnit4 instanceof UnitEntity) && baseUnit4.isBuildingLocked()) {
                        gameEngine.pathfindingEngine.a((UnitEntity) baseUnit4);
                    }
                }
            }
            z2 = true;
        }
        if (!z2) {
            mapTrigger.h("Trigger activated with no effect");
        }
    }
}
