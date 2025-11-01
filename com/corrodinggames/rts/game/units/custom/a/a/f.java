package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.aj;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.regex.Pattern;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/f.class */
public class f extends CustomAction {

    /* renamed from: a */
    aj showMessageToPlayer;

    /* renamed from: b */
    aj showMessageToAllPlayers;

    /* renamed from: c */
    aj showMessageToAllEnemyPlayers;

    /* renamed from: d */
    aj showQuickWarLogToPlayer;

    /* renamed from: e */
    aj showQuickWarLogToAllPlayers;

    /* renamed from: f */
    aj debugMessage;
    static final Pattern g = Pattern.compile("%\\{([^\\]]*?)\\}");

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        aj ajVarA = CustomUnitConfigParser.a(customUnitConfig, iniFile, str, "showMessageToPlayer", (String) null);
        aj ajVarA2 = CustomUnitConfigParser.a(customUnitConfig, iniFile, str, "showMessageToAllPlayers", (String) null);
        aj ajVarA3 = CustomUnitConfigParser.a(customUnitConfig, iniFile, str, "showMessageToAllEnemyPlayers", (String) null);
        aj ajVarA4 = CustomUnitConfigParser.a(customUnitConfig, iniFile, str, "showQuickWarLogToPlayer", (String) null);
        aj ajVarA5 = CustomUnitConfigParser.a(customUnitConfig, iniFile, str, "showQuickWarLogToAllPlayers", (String) null);
        aj ajVarA6 = CustomUnitConfigParser.a(customUnitConfig, iniFile, str, "debugMessage", (String) null);
        if (ajVarA != null || ajVarA2 != null || ajVarA3 != null || ajVarA4 != null || ajVarA5 != null || ajVarA6 != null) {
            f fVar = new f();
            fVar.showMessageToPlayer = ajVarA;
            fVar.showMessageToAllPlayers = ajVarA2;
            fVar.showMessageToAllEnemyPlayers = ajVarA3;
            fVar.showQuickWarLogToPlayer = ajVarA4;
            fVar.showQuickWarLogToAllPlayers = ajVarA5;
            fVar.debugMessage = ajVarA6;
            customActionConfig.ac.add(fVar);
        }
    }

    public String a(CustomUnit customUnit, String str) {
        if (str == null) {
            str = null;
        }
        return str;
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.showMessageToPlayer != null && customUnit.team == gameEngine.playerTeam) {
            NetworkEngine.a((String) null, a(customUnit, this.showMessageToPlayer.b(customUnit)));
        }
        if (this.showMessageToAllPlayers != null) {
            NetworkEngine.a((String) null, a(customUnit, this.showMessageToAllPlayers.b(customUnit)));
        }
        if (this.showMessageToAllEnemyPlayers != null && gameEngine.playerTeam != null && customUnit.team.c(gameEngine.playerTeam)) {
            NetworkEngine.a((String) null, a(customUnit, this.showMessageToAllEnemyPlayers.b(customUnit)));
        }
        if (this.showQuickWarLogToPlayer != null && customUnit.team == gameEngine.playerTeam) {
            gameEngine.gameUI.warLogDisplay.a(a(customUnit, this.showQuickWarLogToPlayer.b(customUnit)));
        }
        if (this.showQuickWarLogToAllPlayers != null) {
            gameEngine.gameUI.warLogDisplay.a(a(customUnit, this.showQuickWarLogToAllPlayers.b(customUnit)));
        }
        if (this.debugMessage != null && gameEngine.isGameStarted && gameEngine.isNetworkGameActive) {
            NetworkEngine.a((String) null, customUnit.r().getUnitTypeDescriptionShort() + "(" + customUnit.objectId + ") Debug: " + a(customUnit, this.debugMessage.b(customUnit)));
            return true;
        }
        return true;
    }
}
