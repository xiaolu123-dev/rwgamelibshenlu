package com.corrodinggames.rts.game.units;

import android.graphics.Paint;
import android.graphics.PointF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionFilter;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.a.FilteredUnitAction;
import com.corrodinggames.rts.game.units.a.NoneAction;
import com.corrodinggames.rts.game.units.a.PlaceBuildingAction;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;
import com.corrodinggames.rts.game.units.d.NukeLauncher;
import com.corrodinggames.rts.game.units.e.BuilderUnit;
import com.corrodinggames.rts.game.units.e.LandUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.f.GameUI;
import com.corrodinggames.rts.gameFramework.f.a.MenuDialog;
import com.corrodinggames.rts.gameFramework.f.a.UIEvent;
import com.corrodinggames.rts.gameFramework.f.a.UIEventHandler;
import com.corrodinggames.rts.gameFramework.i.ModInfo;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.j.PasswordHandler;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.h */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/h.class */
public class EditorOrBuilder extends LandUnit implements UnitPathPoints {

    /* renamed from: a */
    PointF[] controlPoints;

    /* renamed from: b */
    PointF[] targetPoints;

    /* renamed from: c */
    boolean controlPointPaints;

    /* renamed from: d */
    static Paint targetPointPaints;

    /* renamed from: e */
    static Paint editorSelectionPaint;

    /* renamed from: f */
    static Paint editorSelectionTexture;

    /* renamed from: g */
    static Texture editorSelectionTexture2;

    /* renamed from: r */
    String editorIconTexture10;
    static ArrayList D;
    ModInfo E;
    o F;
    n G;
    String H;
    boolean I;
    String J;

    /* renamed from: h */
    static AbstractUnitAction editorSelectionTexture3 = new AbstractUnitAction("reloadUnits") { // from class: com.corrodinggames.rts.game.units.h.1
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            if (EditorOrBuilder.w()) {
                return false;
            }
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Reload all unit data from disk (for modding)";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Reload units";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z2) {
            return -1;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g_, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.none;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.action;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h */
        public boolean getIconForUnit() {
            return true;
        }
    };

    /* renamed from: i */
    static AbstractUnitAction editorIconTexture = new AbstractUnitAction("reloadOnlyActiveUnits") { // from class: com.corrodinggames.rts.game.units.h.12
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            if (EditorOrBuilder.w()) {
                return false;
            }
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Reload data only for active units on map (for modding). This is a faster than reload but will be incomplete.";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Quick reload";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z2) {
            return -1;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.none;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.action;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h */
        public boolean getIconForUnit() {
            return true;
        }
    };

    /* renamed from: j */
    static AbstractUnitAction editorIconTexture2 = new AbstractUnitAction("unitClone") { // from class: com.corrodinggames.rts.game.units.h.17
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Clones units at point x50";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Unit Clone";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z2) {
            return -1;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.targetGround;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.action;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h */
        public boolean getIconForUnit() {
            return true;
        }
    };

    /* renamed from: k */
    static AbstractUnitAction editorIconTexture3 = new AbstractUnitAction("removeUnits") { // from class: com.corrodinggames.rts.game.units.h.18
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Delete all units at a point";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Delete units at";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h_ */
        public boolean shouldShowDisplayText() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z2) {
            return -1;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: i_, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.targetGround;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.action;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h */
        public boolean getIconForUnit() {
            return true;
        }
    };

    /* renamed from: l */
    static AbstractUnitAction editorIconTexture4 = new AbstractUnitAction("killUnits") { // from class: com.corrodinggames.rts.game.units.h.19
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Kill units at a point";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Kill units at";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h_ */
        public boolean shouldShowDisplayText() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z2) {
            return -1;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: j_, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.targetGround;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.action;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h */
        public boolean getIconForUnit() {
            return true;
        }
    };

    /* renamed from: m */
    static AbstractUnitAction editorIconTexture5 = new AbstractUnitAction("finishQueue") { // from class: com.corrodinggames.rts.game.units.h.20
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Finish all unit queues at";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Finish queue at";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h_ */
        public boolean shouldShowDisplayText() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z2) {
            return -1;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: k_, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.targetGround;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.action;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h */
        public boolean getIconForUnit() {
            return true;
        }
    };

    /* renamed from: n */
    static AbstractUnitAction editorIconTexture6 = new AbstractUnitAction("nukeAt") { // from class: com.corrodinggames.rts.game.units.h.21
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Create a nuke at a point";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Nuke at";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h_ */
        public boolean shouldShowDisplayText() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z2) {
            return -1;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: l_, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.targetGround;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.action;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: h */
        public boolean getIconForUnit() {
            return true;
        }
    };

    /* renamed from: o */
    static AbstractUnitAction editorIconTexture7 = new NoneAction("freezeAI") { // from class: com.corrodinggames.rts.game.units.h.22
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Freeze high level AI logic (120secs)";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Freeze AI";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public String d() {
            String str = "Freeze AI";
            GameEngine.getInstance();
            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
            if (editorOrBuilderL != null) {
                int i = -1;
                if (editorOrBuilderL.team instanceof AIController) {
                    i = ((int) ((AIController) editorOrBuilderL.team).aiUnitManagementTimer) / 60;
                }
                if (i > 0) {
                    str = str + "(" + i + ")";
                }
            }
            return str;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            return baseUnit.team instanceof AIController;
        }
    };

    /* renamed from: p */
    static AbstractUnitAction editorIconTexture8 = new NoneAction("changeAlliance") { // from class: com.corrodinggames.rts.game.units.h.23
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Change selected player's alliance (players with the same letter are allied)";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Ally:";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public String d() {
            String str = "Ally";
            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
            if (editorOrBuilderL != null) {
                str = "Ally: " + editorOrBuilderL.team.getTeamColorName();
            }
            return str;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            return true;
        }
    };

    /* renamed from: q */
    static AbstractUnitAction editorIconTexture9 = new NoneAction("startRecording") { // from class: com.corrodinggames.rts.game.units.h.2
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Start recording a replay to file";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Start Recording";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public String d() {
            String str;
            if (!GameEngine.getInstance().replayEngine.k()) {
                str = "Start Recording";
            } else {
                str = "Stop Recording";
            }
            return str;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            if (GameEngine.getInstance().replayEngine.j()) {
                return false;
            }
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean isTargetingGround(BaseUnit baseUnit) {
            return GameEngine.getInstance().replayEngine.k();
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public boolean onClicked(BaseUnit baseUnit, boolean z2) {
            GameEngine gameEngine = GameEngine.getInstance();
            GameEngine.logInfo("Start recording clicked");
            if (gameEngine.replayEngine.j()) {
                GameEngine.logInfo("Already in a replay");
                return false;
            }
            gameEngine.isPositionInBounds(new Runnable() { // from class: com.corrodinggames.rts.game.units.h.2.1
                @Override // java.lang.Runnable
                public void run() throws IOException {
                    GameEngine gameEngine2 = GameEngine.getInstance();
                    if (!gameEngine2.replayEngine.k()) {
                        EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
                        gameEngine2.gameUI.e = true;
                        if (!gameEngine2.networkEngine.B) {
                            long j = gameEngine2.networkEngine.nextUnitId;
                            gameEngine2.networkEngine.o = true;
                            int i = gameEngine2.networkEngine.roomSettings.d;
                            gameEngine2.networkEngine.R();
                            gameEngine2.networkEngine.roomSettings.d = i;
                            gameEngine2.networkEngine.nextUnitId = j;
                            gameEngine2.networkEngine.gameHasBeenStarted = true;
                            gameEngine2.currentTick = 0;
                            gameEngine2.networkEngine.X = gameEngine2.currentTick + 1;
                            gameEngine2.networkEngine.w();
                        }
                        String str = "[sandbox]" + gameEngine2.getGameModeName() + " [v" + gameEngine2.getTeamColorPlayerWithAlpha9() + "] (" + Utility.formatDate("d MMM yyyy HH.mm.ss") + ").replay";
                        gameEngine2.replayEngine.d(str);
                        gameEngine2.gameUI.e = false;
                        GameEngine.addUIMessage(null, "Replay started as: " + str);
                        EditorOrBuilder editorOrBuilderL2 = EditorOrBuilder.L();
                        if (editorOrBuilderL2 != null && editorOrBuilderL != null) {
                            editorOrBuilderL2.a(editorOrBuilderL);
                            editorOrBuilderL2.editorIconTexture10 = str;
                            return;
                        } else {
                            GameEngine.getScaledValue("Failed copySettingsFromAnotherEditor");
                            return;
                        }
                    }
                    gameEngine2.replayEngine.e();
                }
            });
            return false;
        }
    };
    static AbstractUnitAction s = new NoneAction("startReplayPlayback") { // from class: com.corrodinggames.rts.game.units.h.3
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Start playback of last a replay";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Start Playback";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public String d() {
            String str;
            if (!GameEngine.getInstance().replayEngine.j()) {
                str = "Start Playback";
            } else {
                str = "Stop Playback";
            }
            return str;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            boolean zK = GameEngine.getInstance().replayEngine.k();
            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
            return (editorOrBuilderL == null || editorOrBuilderL.editorIconTexture10 == null || zK) ? false : true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
            return (editorOrBuilderL == null || editorOrBuilderL.editorIconTexture10 == null) ? false : true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean isTargetingGround(BaseUnit baseUnit) {
            return GameEngine.getInstance().replayEngine.j();
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public boolean onClicked(BaseUnit baseUnit, boolean z2) {
            final GameEngine gameEngine = GameEngine.getInstance();
            final String str = EditorOrBuilder.L().editorIconTexture10;
            if (str == null) {
                gameEngine.getTeamColorShared("No last replay found");
                return false;
            }
            if (!gameEngine.replayEngine.j()) {
                final Runnable runnable = new Runnable() { // from class: com.corrodinggames.rts.game.units.h.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GameEngine gameEngine2 = GameEngine.getInstance();
                        if (!gameEngine2.replayEngine.j()) {
                            boolean z3 = gameEngine2.tileMap.fogEnabled;
                            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
                            boolean z4 = gameEngine2.isTouchDown;
                            boolean z5 = gameEngine2.isTouchMoving;
                            gameEngine2.replayEngine.h = true;
                            gameEngine2.replayEngine.c(str);
                            gameEngine2.replayEngine.h = false;
                            gameEngine2.isTouchDown = z4;
                            gameEngine2.isTouchMoving = z5;
                            EditorOrBuilder editorOrBuilderL2 = EditorOrBuilder.L();
                            if (editorOrBuilderL2 != null && editorOrBuilderL != null) {
                                editorOrBuilderL2.a(editorOrBuilderL);
                            } else {
                                GameEngine.getScaledValue("Failed copySettingsFromAnotherEditor");
                            }
                            gameEngine2.isGameStarted = true;
                            if (gameEngine2.tileMap != null) {
                                gameEngine2.tileMap.fogEnabled = z3;
                            }
                            gameEngine2.cameraEdgeScrollSpeed = true;
                            if (editorOrBuilderL2 != null) {
                                editorOrBuilderL2.M();
                                return;
                            }
                            return;
                        }
                        GameEngine.logInfo("stopPlaybackRunnable: Already started");
                    }
                };
                final MenuDialog menuDialogA = MenuDialog.a("Start playback of last recording?", true);
                menuDialogA.a(Locale.get("menus.common.ok", new Object[0]), new UIEventHandler() { // from class: com.corrodinggames.rts.game.units.h.3.2
                    @Override // com.corrodinggames.rts.gameFramework.f.a.UIEventHandler
                    public boolean a(UIEvent uIEvent) {
                        menuDialogA.i();
                        gameEngine.isPositionInBounds(runnable);
                        return true;
                    }
                });
                gameEngine.gameUI.a(menuDialogA);
                return false;
            }
            gameEngine.isPositionInBounds(new Runnable() { // from class: com.corrodinggames.rts.game.units.h.3.3
                @Override // java.lang.Runnable
                public void run() {
                    GameEngine gameEngine2 = GameEngine.getInstance();
                    if (!gameEngine2.replayEngine.j()) {
                        GameEngine.logInfo("stopPlaybackRunnable: Already stopped");
                        return;
                    }
                    gameEngine2.replayEngine.e();
                    gameEngine2.gameSpeed = 1.0f;
                    gameEngine2.isGameStarted = true;
                    EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
                    if (editorOrBuilderL != null) {
                        gameEngine2.playerTeam = editorOrBuilderL.team;
                    }
                }
            });
            return false;
        }
    };
    static AbstractUnitAction t = new NoneAction("hideInterface") { // from class: com.corrodinggames.rts.game.units.h.4
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            String str = "Hide interface till the screen is clicked/pressed";
            if (GameEngine.isPCVersion()) {
                str = str + "\n-Enable mouse capture to also hide the mouse";
            }
            return str;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Hide interface";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public boolean onClicked(BaseUnit baseUnit, boolean z2) {
            GameEngine.getInstance().cameraEdgeScrollSpeed = true;
            return false;
        }
    };
    static AbstractUnitAction u = new NoneAction("freezeAllAI") { // from class: com.corrodinggames.rts.game.units.h.5
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Freeze full high level logic for all AI forever";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Freeze AI";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public String d() {
            String str = "Freeze AI";
            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
            if (editorOrBuilderL != null && editorOrBuilderL.controlPointPaints) {
                str = "Unfreeze AIs";
            }
            return str;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z2) {
            return true;
        }
    };
    static AbstractUnitAction v = new NoneAction("pauseGame") { // from class: com.corrodinggames.rts.game.units.h.6
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Pause Game";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            if (GameEngine.getInstance().gameSpeed != 0.0f) {
                return "Pause: Off";
            }
            return "Pause: On";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public boolean onClicked(BaseUnit baseUnit, boolean z2) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine.replayEngine.j()) {
            }
            if (gameEngine.gameSpeed != 0.0f) {
                gameEngine.gameSpeed = 0.0f;
                return false;
            }
            gameEngine.gameSpeed = 1.0f;
            return false;
        }
    };
    static AbstractUnitAction w = new NoneAction("slowGame") { // from class: com.corrodinggames.rts.game.units.h.7
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Slow motion";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            if (GameEngine.getInstance().gameSpeed != 0.1f) {
                return "Slow motion: Off";
            }
            return "Slow motion: On";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public boolean onClicked(BaseUnit baseUnit, boolean z2) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine.replayEngine.j()) {
            }
            if (gameEngine.gameSpeed == 1.0f) {
                gameEngine.gameSpeed = 0.1f;
                return false;
            }
            gameEngine.gameSpeed = 1.0f;
            return false;
        }
    };
    static AbstractUnitAction x = new NoneAction("fastForward") { // from class: com.corrodinggames.rts.game.units.h.8
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Fast Forward 1-5x";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return "Fast Forward: " + GameEngine.getInstance().gameSpeed;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public boolean onClicked(BaseUnit baseUnit, boolean z2) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine.replayEngine.j()) {
            }
            if (gameEngine.gameSpeed == 1.0f) {
                gameEngine.gameSpeed = 2.0f;
                return false;
            }
            if (gameEngine.gameSpeed == 2.0f) {
                gameEngine.gameSpeed = 3.0f;
                return false;
            }
            if (gameEngine.gameSpeed == 3.0f) {
                gameEngine.gameSpeed = 4.0f;
                return false;
            }
            if (gameEngine.gameSpeed == 4.0f) {
                gameEngine.gameSpeed = 5.0f;
                return false;
            }
            if (gameEngine.gameSpeed == 5.0f) {
                gameEngine.gameSpeed = 10.0f;
                return false;
            }
            gameEngine.gameSpeed = 1.0f;
            return false;
        }
    };
    static AbstractUnitAction y = new NoneAction("search") { // from class: com.corrodinggames.rts.game.units.h.9
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: j */
        public Texture getIconColor() {
            return EditorOrBuilder.editorSelectionTexture2;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Search for units";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            GameEngine.getInstance();
            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
            if (editorOrBuilderL != null && editorOrBuilderL.G == n.search) {
                return "Search: " + Utility.truncateWithEllipsis(editorOrBuilderL.H, 8);
            }
            return "Search units";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public boolean onClicked(BaseUnit baseUnit, boolean z2) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine.replayEngine.i()) {
                gameEngine.showDialog("Reply active", "Changing search filter is currently not supported while recording a replay");
                return false;
            }
            PasswordHandler passwordHandler = new PasswordHandler() { // from class: com.corrodinggames.rts.game.units.h.9.1
                @Override // com.corrodinggames.rts.gameFramework.j.PasswordHandler
                public void a(String str) {
                    GameEngine.logInfo("Searching for: " + str);
                    GameEngine gameEngine2 = GameEngine.getInstance();
                    if (gameEngine2.replayEngine.i()) {
                        gameEngine2.showDialog("Reply active", "Changing search filter is currently not supported while recording a replay");
                        return;
                    }
                    EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
                    if (editorOrBuilderL == null) {
                        GameEngine.logInfo("search: No editor");
                        return;
                    }
                    if (str == null || str.trim().equals(VariableScope.nullOrMissingString)) {
                        GameEngine.logInfo("search: No text entered");
                        if (editorOrBuilderL.G == n.search) {
                            editorOrBuilderL.G = n.all;
                        }
                        editorOrBuilderL.H = null;
                        editorOrBuilderL.I = true;
                        GameUI.notifySelectionChanged();
                        return;
                    }
                    editorOrBuilderL.G = n.search;
                    editorOrBuilderL.H = str;
                    editorOrBuilderL.I = true;
                    GameUI.notifySelectionChanged();
                }

                @Override // com.corrodinggames.rts.gameFramework.j.PasswordHandler
                public void a() {
                }
            };
            passwordHandler.b = "Search units by internal name or text title.";
            passwordHandler.e = "Search units";
            passwordHandler.f = "Search";
            passwordHandler.g = "Cancel";
            NetworkEngine.a(passwordHandler);
            return false;
        }
    };
    static AbstractUnitAction z = new NoneAction("enableDebug") { // from class: com.corrodinggames.rts.game.units.h.10
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Show hidden unit information in tooltips including flags, ammo, tags and resources";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            if (!GameEngine.getInstance().isNetworkGameActive) {
                return "Debug: Off";
            }
            return "Debug: On";
        }
    };
    static AbstractUnitAction A = new NoneAction("enableAIDebug") { // from class: com.corrodinggames.rts.game.units.h.11
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "AI debug view";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            GameEngine.getInstance();
            if (!AIController.unitCountsUpdated) {
                return "AI Debug: Off";
            }
            return "AI Debug: On";
        }
    };
    static AbstractUnitAction B = new NoneAction("enableTriggerDebug") { // from class: com.corrodinggames.rts.game.units.h.13
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "For debugging autoTriggers. When enabled will log a message when any auto triggers fire on any selected units";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            if (!GameEngine.getInstance().isNetworkServer) {
                return "Trigger Debug: Off";
            }
            return "Trigger Debug: On";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            return GameEngine.getInstance().isNetworkGameActive;
        }
    };
    static AbstractUnitAction C = new NoneAction("clearSaveHistory") { // from class: com.corrodinggames.rts.game.units.h.14
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "Clear save history";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            GameEngine.getInstance();
            return "Clear history";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            return GameEngine.getInstance().isNetworkGameActive;
        }
    };
    static ActionFilter K = new ActionFilter() { // from class: com.corrodinggames.rts.game.units.h.16
        @Override // com.corrodinggames.rts.game.units.a.ActionFilter
        public boolean isAvailable(AbstractUnitAction abstractUnitAction, BaseUnit baseUnit) {
            if (abstractUnitAction instanceof FilteredUnitAction) {
                abstractUnitAction = ((FilteredUnitAction) abstractUnitAction).q_();
            }
            EditorOrBuilder editorOrBuilderL = EditorOrBuilder.L();
            if (editorOrBuilderL == null) {
                return true;
            }
            n nVar = editorOrBuilderL.G;
            if (nVar == null) {
                nVar = n.all;
            }
            if (nVar == n.all && EditorOrBuilder.a(abstractUnitAction, baseUnit)) {
                return false;
            }
            if (nVar == n.modded && abstractUnitAction == EditorOrBuilder.editorSelectionTexture3) {
                return true;
            }
            if (nVar == n.modded && abstractUnitAction == EditorOrBuilder.editorIconTexture) {
                return true;
            }
            if (nVar == n.search && abstractUnitAction == EditorOrBuilder.y) {
                return true;
            }
            if (abstractUnitAction == EditorOrBuilder.B && !EditorOrBuilder.B.canUpgrade(baseUnit)) {
                return false;
            }
            if (abstractUnitAction == EditorOrBuilder.C && !EditorOrBuilder.C.canUpgrade(baseUnit)) {
                return false;
            }
            return nVar.a(abstractUnitAction.getUnitType());
        }
    };

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.editorOrBuilder;
    }

    public static boolean w() {
        if (GameEngine.getInstance().replayEngine.i()) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: b */
    public PointF[] getTargetPriority() {
        return this.controlPoints;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: e_ */
    public PointF[] isUnitHidden() {
        return this.targetPoints;
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return landUnitIconTextures[this.team.getTeamColorIndex()];
    }

    public static void K() {
        editorSelectionTexture2 = GameEngine.getInstance().graphicsEngine2.a(R.drawable.icon_search);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public boolean isBuildingBlocked(BaseUnit baseUnit) {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return BuilderUnit.builderTexture_dead;
        }
        return BuilderUnit.builderTexture_teamColors[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
        this.baseTexture = BuilderUnit.builderTexture_dead;
        S(0);
        this.isAttacking = false;
        gameEngine.soundEngine.playSound(SoundEngine.unitExplodeSound, 0.8f, this.posX, this.posY);
        resetUnitState();
        return true;
    }

    public EditorOrBuilder(boolean z2) {
        super(z2);
        this.controlPoints = new PointF[6];
        this.targetPoints = new PointF[this.controlPoints.length];
        targetPointPaints = new Paint();
        targetPointPaints.a(40, 0, 255, 0);
        targetPointPaints.a(true);
        targetPointPaints.a(2.0f);
        targetPointPaints.a(Paint.Cap.ROUND);
        editorSelectionPaint = new Paint();
        editorSelectionPaint.a(targetPointPaints);
        editorSelectionPaint.a(55, 255, 60, 60);
        editorSelectionTexture = new Paint();
        editorSelectionTexture.a(60, 255, 255, 255);
        this.E = null;
        this.F = o.land;
        this.G = n.all;
        this.I = true;
        T(20);
        U(20);
        this.speed = 10.0f;
        this.posX = -1000.0f;
        this.posY = -1000.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 170000.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = BuilderUnit.builderTexture_dead;
        for (int i = 0; i < this.controlPoints.length; i++) {
            this.controlPoints[i] = new PointF();
            this.targetPoints[i] = new PointF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(float f, UnitPathPoints unitPathPoints) {
        UnitEntity unitEntity = (UnitEntity) unitPathPoints;
        PointF[] targetPriority = unitPathPoints.getTargetPriority();
        PointF[] pointFArrIsUnitHidden = unitPathPoints.isUnitHidden();
        BaseUnit baseUnitX = unitEntity.X();
        unitEntity.aN = baseUnitX != null;
        if (baseUnitX == null) {
            if (targetPriority[0].a != 0.0f || targetPriority[0].b != 0.0f) {
                for (int i = 0; i < targetPriority.length; i++) {
                    PointF pointF = targetPriority[i];
                    PointF pointF2 = pointFArrIsUnitHidden[i];
                    pointF.a = 0.0f;
                    pointF.b = 0.0f;
                    pointF2.a = 0.0f;
                    pointF2.b = 0.0f;
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < targetPriority.length; i2++) {
            PointF pointF3 = targetPriority[i2];
            PointF pointF4 = pointFArrIsUnitHidden[i2];
            pointF3.a = Utility.distanceSq(pointF3.a, pointF4.a, 0.1f * f);
            pointF3.b = Utility.distanceSq(pointF3.b, pointF4.b, 0.1f * f);
            pointF3.a += (pointF4.a - pointF3.a) * 0.04f * f;
            pointF3.b += (pointF4.b - pointF3.b) * 0.04f * f;
            float f2 = baseUnitX.speed * 0.75f;
            if (Utility.abs(pointF3.a - pointF4.a) < 1.0f) {
                pointF4.a = Utility.m286d(-f2, f2);
            }
            if (Utility.abs(pointF3.b - pointF4.b) < 1.0f) {
                pointF4.b = Utility.m286d(-f2, f2);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.e.LandUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        if (f < 0.3f) {
            f = 0.3f;
        }
        if (this.ax && this.team.addCredits()) {
            int i = 0;
            while (true) {
                if (i < PlayerTeam.TEAM_NEUTRAL) {
                    PlayerTeam playerTeamK = PlayerTeam.k(i);
                    if (playerTeamK == null || playerTeamK.addCredits()) {
                        i++;
                    } else {
                        isSelectable(playerTeamK);
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        super.updateAirUnitPhysics(f);
        if (!this.isDestroyed) {
            a(f, this);
        }
        this.currentHealth = this.maxHealth;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f, boolean z2) {
        if (!this.isDestroyed) {
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float f(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        if (!super.drawUnit(f)) {
            return false;
        }
        GameEngine.getInstance();
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b_ */
    public boolean isBuildingConstructionComplete() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: y */
    public int getRepairRange() {
        return 850000;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b */
    public float getDistanceToTarget(BaseUnit baseUnit) {
        return 1.0E7f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: c */
    public float getUnitDistanceToTarget(BaseUnit baseUnit) {
        return 1.0E7f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 30.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 100.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 9.8f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 9.35f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 99.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.04f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.1f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void performUnitAction(AbstractUnitAction abstractUnitAction, boolean z2) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (abstractUnitAction instanceof TeamChangeAction) {
            TeamChangeAction teamChangeAction = (TeamChangeAction) abstractUnitAction;
            boolean z3 = true;
            if (z2) {
                z3 = 1 == 0;
            }
            if (teamChangeAction.a) {
                z3 = !z3;
            }
            if (z3) {
                PlayerTeam playerTeamK = null;
                int i = this.team.teamId + 1;
                while (true) {
                    if (i < PlayerTeam.TEAM_NEUTRAL) {
                        PlayerTeam playerTeamK2 = PlayerTeam.k(i);
                        if (playerTeamK2 == null || playerTeamK2.addCredits()) {
                            i++;
                        } else {
                            playerTeamK = playerTeamK2;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (playerTeamK == null && this.team.teamId < 4) {
                    playerTeamK = PlayerTeam.k(this.team.teamId + 1);
                    if (playerTeamK == null) {
                        GameEngine.logInfo("Sandbox adding new team:" + this.team.teamId);
                        AIController aIController = new AIController(this.team.teamId + 1);
                        playerTeamK = aIController;
                        playerTeamK.teamColorId = 1;
                        playerTeamK.isTeamDefeatedTech = true;
                        playerTeamK.isTeamWipedOut = true;
                        if (!this.controlPointPaints) {
                            aIController.aiUnitManagementTimer = 0.0f;
                        } else {
                            aIController.aiUnitManagementTimer = Float.MAX_VALUE;
                        }
                    }
                }
                if (playerTeamK == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 < PlayerTeam.TEAM_NEUTRAL) {
                            PlayerTeam playerTeamK3 = PlayerTeam.k(i2);
                            if (playerTeamK3 == null || playerTeamK3.addCredits()) {
                                i2++;
                            } else {
                                playerTeamK = playerTeamK3;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (playerTeamK != null) {
                    isSelectable(playerTeamK);
                    if (!gameEngine.replayEngine.j()) {
                        gameEngine.playerTeam = playerTeamK;
                    }
                }
            } else {
                PlayerTeam playerTeam = null;
                int i3 = this.team.teamId - 1;
                while (true) {
                    if (i3 >= 0) {
                        PlayerTeam playerTeamK4 = PlayerTeam.k(i3);
                        if (playerTeamK4 == null || playerTeamK4.addCredits()) {
                            i3--;
                        } else {
                            playerTeam = playerTeamK4;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (playerTeam == null) {
                    int i4 = PlayerTeam.TEAM_NEUTRAL - 1;
                    while (true) {
                        if (i4 >= 0) {
                            PlayerTeam playerTeamK5 = PlayerTeam.k(i4);
                            if (playerTeamK5 == null || playerTeamK5.addCredits()) {
                                i4--;
                            } else {
                                playerTeam = playerTeamK5;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (playerTeam != null) {
                    isSelectable(playerTeam);
                    if (!gameEngine.replayEngine.j()) {
                        gameEngine.playerTeam = playerTeam;
                    }
                }
            }
        }
        if (abstractUnitAction instanceof ModFilterAction) {
            ModFilterAction modFilterAction = (ModFilterAction) abstractUnitAction;
            boolean z4 = true;
            if (z2) {
                z4 = 1 == 0;
            }
            if (modFilterAction.a) {
                z4 = !z4;
            }
            ArrayList activeMods = gameEngine.modManager.getActiveMods();
            if (activeMods.size() == 0) {
                this.E = null;
            } else if (z4) {
                if (this.E == null) {
                    this.E = (ModInfo) activeMods.get(0);
                } else {
                    ModInfo modInfo = null;
                    boolean z5 = false;
                    Iterator it = activeMods.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ModInfo modInfo2 = (ModInfo) it.next();
                        if (z5) {
                            modInfo = modInfo2;
                            break;
                        } else if (modInfo2 == this.E) {
                            z5 = true;
                        }
                    }
                    this.E = modInfo;
                }
            } else if (this.E == null) {
                this.E = (ModInfo) activeMods.get(activeMods.size() - 1);
            } else {
                ModInfo modInfo3 = null;
                boolean z6 = false;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(activeMods);
                Collections.reverse(arrayList);
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ModInfo modInfo4 = (ModInfo) it2.next();
                    if (z6) {
                        modInfo3 = modInfo4;
                        break;
                    } else if (modInfo4 == this.E) {
                        z6 = true;
                    }
                }
                this.E = modInfo3;
            }
        }
        if (abstractUnitAction instanceof l) {
            l lVar = (l) abstractUnitAction;
            boolean z7 = true;
            if (z2) {
                z7 = 1 == 0;
            }
            if (lVar.a) {
                z7 = !z7;
            }
            this.F = this.F.a(!z7);
        }
        if (abstractUnitAction instanceof AddCreditsAction) {
            this.team.d(10000.0f);
        }
        if (abstractUnitAction instanceof m) {
            ((m) abstractUnitAction).n();
        }
    }

    static EditorOrBuilder L() {
        return GameEngine.getInstance().gameUI.getEditorOrBuilder();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void a(AbstractUnitAction abstractUnitAction, boolean z2, PointF pointF, BaseUnit baseUnit) throws InterruptedException, IOException {
        GameEngine gameEngine = GameEngine.getInstance();
        if (abstractUnitAction instanceof FilteredUnitAction) {
            abstractUnitAction = ((FilteredUnitAction) abstractUnitAction).q_();
        }
        if (abstractUnitAction == editorSelectionTexture3) {
            if (w()) {
                GameEngine.getScaledValue("Not reloading units: Need to keep network sync");
                gameEngine.gameUI.showMediumPriorityMessage("Not reloading units: Need to keep network sync");
                return;
            }
            if (z2) {
                return;
            }
            if (gameEngine.modManager.getActiveModCount() == 0) {
                gameEngine.gameUI.showMediumPriorityMessage("No custom units to reload");
                return;
            }
            GameEngine.logInfo("Reload units requested");
            gameEngine.modManager.applyMods(true, false);
            Iterator it = PlayerTeam.addEnergy().iterator();
            while (it.hasNext()) {
                PlayerTeam playerTeam = (PlayerTeam) it.next();
                if (playerTeam instanceof AIController) {
                    ((AIController) playerTeam).initializeBuildStrategies();
                }
            }
            gameEngine.gameUI.showMediumPriorityMessage("All custom unit files reloaded");
        }
        if (abstractUnitAction == editorIconTexture) {
            if (w()) {
                GameEngine.getScaledValue("Not reloading units: Need to keep network sync");
                return;
            }
            if (z2) {
                return;
            }
            if (gameEngine.modManager.getActiveModCount() == 0) {
                gameEngine.gameUI.showMediumPriorityMessage("No custom units to reload");
                return;
            }
            GameEngine.logInfo("Reload active only requested");
            gameEngine.modManager.applyMods(true, true);
            Iterator it2 = PlayerTeam.addEnergy().iterator();
            while (it2.hasNext()) {
                PlayerTeam playerTeam2 = (PlayerTeam) it2.next();
                if (playerTeam2 instanceof AIController) {
                    ((AIController) playerTeam2).initializeBuildStrategies();
                }
            }
            int i = CustomUnitConfigParser.d;
            int i2 = 100;
            String str = "Quick reloaded changed data for " + i + " units active on map.";
            if (gameEngine.settingsEngine.isLiveReloadingEnabled && i == 0) {
                str = str + " (Note: Live reloading is currently enabled, so changed units may have already be reloaded)";
                i2 = 170;
            }
            gameEngine.gameUI.showInfoMessageWithPriority(str, i2);
        }
        if (abstractUnitAction == editorIconTexture3 || abstractUnitAction == editorIconTexture4 || abstractUnitAction == editorIconTexture2) {
            int i3 = 0;
            if (z2) {
                return;
            }
            Iterator it3 = BaseUnit.getGlobalUnitList().iterator();
            while (it3.hasNext()) {
                BaseUnit baseUnit2 = (BaseUnit) it3.next();
                if ((baseUnit2 instanceof BaseUnit) && Utility.distanceSq(baseUnit2.posX, baseUnit2.posY, pointF.a, pointF.b) < 2500.0f) {
                    if (abstractUnitAction == editorIconTexture3) {
                        if (baseUnit2.unitTransportTarget == null && baseUnit2.parentEntity == null) {
                            baseUnit2.getUnitAICondition();
                            if ((baseUnit2 instanceof UnitEntity) && baseUnit2.isBuildingLocked()) {
                                gameEngine.pathfindingEngine.a((UnitEntity) baseUnit2);
                            }
                        }
                    } else if (abstractUnitAction == editorIconTexture4) {
                        if (baseUnit2.unitTransportTarget == null && baseUnit2.parentEntity == null) {
                            baseUnit2.currentHealth = -1.0f;
                        }
                    } else if (abstractUnitAction != editorIconTexture2) {
                        continue;
                    } else if (i3 <= 4) {
                        if (!baseUnit2.isBuildingLocked() && !(baseUnit2 instanceof Tree) && !baseUnit2.isDestroyed && baseUnit2.unitTransportTarget == null && baseUnit2.parentEntity == null) {
                            i3++;
                            UnitType unitTypeR = baseUnit2.r();
                            for (int i4 = -25; i4 < 25; i4++) {
                                BaseUnit baseUnitCreateUnitInstance = unitTypeR.createUnitInstance();
                                baseUnitCreateUnitInstance.posX = baseUnit2.posX + (i4 * 0.5f) + 1.0f;
                                baseUnitCreateUnitInstance.posY = baseUnit2.posY + (i4 * 0.5f) + 1.0f;
                                baseUnitCreateUnitInstance.setUnitTeam(baseUnit2.team);
                                PlayerTeam.c(baseUnitCreateUnitInstance);
                                baseUnitCreateUnitInstance.rotationSpeed = Utility.getDeterministicRandomInt((GameObject) baseUnit2, -180, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 25 + i4);
                                if (baseUnitCreateUnitInstance instanceof UnitEntity) {
                                    ((UnitEntity) baseUnitCreateUnitInstance).ay = true;
                                }
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
            return;
        }
        if (abstractUnitAction == editorIconTexture6) {
            if (z2) {
                return;
            }
            Projectile projectileA = NukeLauncher.a(this, pointF.a, pointF.b, pointF.a, pointF.b);
            if (projectileA != null) {
                projectileA.posZ = 100.0f;
                projectileA.j = null;
            }
        }
        if (abstractUnitAction == editorIconTexture5) {
            if (z2) {
                return;
            }
            Iterator it4 = BaseUnit.getGlobalUnitList().iterator();
            while (it4.hasNext()) {
                GameObject gameObject = (GameObject) it4.next();
                if ((gameObject instanceof UnitEntity) && (gameObject instanceof FactoryQueueInterface) && Utility.distanceSq(gameObject.posX, gameObject.posY, pointF.a, pointF.b) < 2500.0f) {
                    ((FactoryQueueInterface) gameObject).dz();
                }
            }
            return;
        }
        if (abstractUnitAction == editorIconTexture7) {
            PlayerTeam playerTeam3 = this.team;
            if (playerTeam3 instanceof AIController) {
                AIController aIController = (AIController) playerTeam3;
                if (aIController.aiUnitManagementTimer > 0.0f) {
                    aIController.aiUnitManagementTimer = 0.0f;
                } else {
                    aIController.aiUnitManagementTimer = 10800.0f;
                }
            }
        }
        if (abstractUnitAction == editorIconTexture8) {
            PlayerTeam playerTeam4 = this.team;
            playerTeam4.teamColorId++;
            if (playerTeam4.teamColorId > 4) {
                playerTeam4.teamColorId = 0;
            }
        }
        if (abstractUnitAction == u) {
            boolean z3 = false;
            boolean z4 = false;
            Iterator it5 = PlayerTeam.addEnergy().iterator();
            while (it5.hasNext()) {
                PlayerTeam playerTeam5 = (PlayerTeam) it5.next();
                if (playerTeam5 instanceof AIController) {
                    if (((AIController) playerTeam5).aiUnitManagementTimer > 0.0f) {
                        z3 = true;
                    }
                    z4 = true;
                }
            }
            boolean z5 = !z3;
            if (!z4) {
                z5 = !this.controlPointPaints;
            }
            this.controlPointPaints = z5;
            M();
        }
        if (abstractUnitAction == v) {
        }
        if (abstractUnitAction == w) {
        }
        if (abstractUnitAction == x) {
        }
        if (abstractUnitAction == z) {
            gameEngine.isNetworkGameActive = !gameEngine.isNetworkGameActive;
        }
        if (abstractUnitAction == A) {
            AIController.unitCountsUpdated = !AIController.unitCountsUpdated;
        }
        if (abstractUnitAction == B) {
            gameEngine.isNetworkServer = !gameEngine.isNetworkServer;
        }
        if (abstractUnitAction == C) {
            gameEngine.gameStatistics.a();
        }
        if (abstractUnitAction instanceof q) {
            p.a(((q) abstractUnitAction).a, pointF);
        }
        super.a(abstractUnitAction, z2, pointF, baseUnit);
    }

    public void M() {
        Iterator it = PlayerTeam.addEnergy().iterator();
        while (it.hasNext()) {
            PlayerTeam playerTeam = (PlayerTeam) it.next();
            if (playerTeam instanceof AIController) {
                AIController aIController = (AIController) playerTeam;
                if (!this.controlPointPaints) {
                    aIController.aiUnitManagementTimer = 0.0f;
                } else {
                    aIController.aiUnitManagementTimer = Float.MAX_VALUE;
                }
            }
        }
    }

    public static boolean a(AbstractUnitAction abstractUnitAction, BaseUnit baseUnit) {
        if (abstractUnitAction instanceof FilteredUnitAction) {
            abstractUnitAction = ((FilteredUnitAction) abstractUnitAction).q_();
        }
        if (abstractUnitAction == editorIconTexture7 || abstractUnitAction == w || abstractUnitAction == x || abstractUnitAction == editorIconTexture5 || abstractUnitAction == editorIconTexture3 || abstractUnitAction == editorIconTexture2 || abstractUnitAction == z || abstractUnitAction == editorIconTexture8 || abstractUnitAction == editorIconTexture9 || abstractUnitAction == s || abstractUnitAction == t || abstractUnitAction == B || abstractUnitAction == C) {
            return true;
        }
        return false;
    }

    public static void a(ArrayList arrayList, int i) {
        if (i != 1) {
            return;
        }
        D = new ArrayList();
        D.add(new TeamChangeAction(true, false));
        D.add(new TeamChangeAction(true, true));
        D.add(new TeamChangeAction(false, false));
        D.add(new m(true, false));
        D.add(new m(true, true));
        D.add(new m(false, false));
        D.add(new ModFilterAction(true, false));
        D.add(new ModFilterAction(true, true));
        D.add(new ModFilterAction(false, false));
        D.add(new l(true, false));
        D.add(new l(true, true));
        D.add(new l(false, false));
        D.add(new q(r.grass));
        D.add(new q(r.sea));
        D.add(new q(r.sand));
        D.add(new q(r.dust));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new AddCreditsAction());
        arrayList2.add(y);
        arrayList2.add(editorSelectionTexture3);
        arrayList2.add(editorIconTexture);
        arrayList2.add(editorIconTexture3);
        arrayList2.add(editorIconTexture2);
        arrayList2.add(editorIconTexture4);
        arrayList2.add(editorIconTexture6);
        arrayList2.add(editorIconTexture5);
        arrayList2.add(u);
        arrayList2.add(v);
        arrayList2.add(w);
        arrayList2.add(x);
        arrayList2.add(z);
        arrayList2.add(editorIconTexture8);
        arrayList2.add(editorIconTexture9);
        arrayList2.add(s);
        arrayList2.add(t);
        if (GameEngine.isSandboxModeStatic) {
            arrayList2.add(A);
        }
        arrayList2.add(B);
        arrayList2.add(C);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            D.add(new FilteredUnitAction((AbstractUnitAction) it.next(), K, true));
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.addAll(UnitTypeEnum.ae);
        Collections.sort(arrayList3, new Comparator() { // from class: com.corrodinggames.rts.game.units.h.15
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(UnitType unitType, UnitType unitType2) {
                BaseUnit baseUnitCanAttack = BaseUnit.canAttack(unitType);
                BaseUnit baseUnitCanAttack2 = BaseUnit.canAttack(unitType2);
                int iCompareTo = Boolean.valueOf(baseUnitCanAttack.isUnitSilenced()).compareTo(Boolean.valueOf(baseUnitCanAttack2.isUnitSilenced()));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(unitType.isBuilding()).compareTo(Boolean.valueOf(unitType2.isBuilding()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
                int iCompareTo3 = Boolean.valueOf(baseUnitCanAttack.isUnitStunned()).compareTo(Boolean.valueOf(baseUnitCanAttack2.isUnitStunned()));
                if (iCompareTo3 != 0) {
                    return iCompareTo3;
                }
                com.corrodinggames.rts.game.units.custom.d.b unitTypeIcon = unitType.getUnitTypeIcon();
                com.corrodinggames.rts.game.units.custom.d.b unitTypeIcon2 = unitType2.getUnitTypeIcon();
                com.corrodinggames.rts.game.units.custom.d.b bVarLoadResources = unitType.loadResources();
                com.corrodinggames.rts.game.units.custom.d.b bVarLoadResources2 = unitType2.loadResources();
                if (bVarLoadResources != null) {
                    unitTypeIcon = com.corrodinggames.rts.game.units.custom.d.b.a(unitTypeIcon, bVarLoadResources);
                }
                if (bVarLoadResources2 != null) {
                    unitTypeIcon2 = com.corrodinggames.rts.game.units.custom.d.b.a(unitTypeIcon2, bVarLoadResources2);
                }
                int iCompareTo4 = unitTypeIcon.compareTo(unitTypeIcon2);
                if (iCompareTo4 != 0) {
                    return iCompareTo4;
                }
                return 0;
            }
        });
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            UnitType unitType = (UnitType) it2.next();
            if (unitType != UnitTypeEnum.wall_v && !unitType.getUnitTypeDescriptionShort().equals("test_tank") && !unitType.getUnitTypeDescriptionShort().equals("missing") && unitType != UnitTypeEnum.tankDestroyer && unitType != UnitTypeEnum.megaTank && unitType != UnitTypeEnum.fogRevealer && unitType != UnitTypeEnum.crystalResource && unitType != UnitTypeEnum.damagingBorder && unitType != UnitTypeEnum.zoneMarker && unitType != UnitTypeEnum.editorOrBuilder && unitType != UnitTypeEnum.dummyNonUnitWithTeam && unitType != UnitTypeEnum.supplyDepot && (BaseUnit.canAttack(unitType) instanceof UnitEntity) && (!(unitType instanceof CustomUnitConfig) || ((CustomUnitConfig) unitType).transportUnitsKillOnDeath)) {
                FilteredUnitAction filteredUnitAction = new FilteredUnitAction(new PlaceBuildingAction(unitType, 1, null), K);
                boolean z2 = false;
                Iterator it3 = D.iterator();
                while (it3.hasNext()) {
                    if (((AbstractUnitAction) it3.next()).equals(filteredUnitAction)) {
                        z2 = true;
                    }
                }
                if (!z2) {
                    D.add(filteredUnitAction);
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        GameEngine.getInstance();
        return D;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public boolean spawnUnitFromTransport() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 10.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && !this.isDestroyed;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public float getHeavyTankHealthBarSize() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: H */
    public float getHeavyTankTurretSize() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: u */
    public boolean isStealth() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.MovableUnit, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: I */
    public boolean isBuildingTransportFull() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean d(BaseUnit baseUnit) {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: J */
    public boolean mo192J() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public float setTarget(BaseUnit baseUnit, float f, Projectile projectile) {
        return super.setTarget(baseUnit, 0.0f, projectile);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: O */
    public void onQueueComplete() {
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean P() {
        return true;
    }

    public void a(EditorOrBuilder editorOrBuilder) {
        this.editorIconTexture10 = editorOrBuilder.editorIconTexture10;
        this.controlPointPaints = editorOrBuilder.controlPointPaints;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeByte(1);
        gameOutputStream.writeEnumOrdinalOrMinusOne(this.G);
        gameOutputStream.writeStringNullable(this.H);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        byte b = gameInputStream.readByte();
        this.G = (n) gameInputStream.readEnumOrdinalOrNull(n.class);
        if (this.G == null) {
            this.G = n.all;
        }
        if (b >= 1) {
            this.H = gameInputStream.readNullableString();
        }
        super.readFromStream(gameInputStream);
    }
}
