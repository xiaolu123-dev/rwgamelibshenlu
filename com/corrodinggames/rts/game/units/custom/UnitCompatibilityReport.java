package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.i.ModInfo;

/* renamed from: com.corrodinggames.rts.game.units.custom.ab */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/ab.class */
public class UnitCompatibilityReport {

    /* renamed from: a */
    String modIdentifier;

    /* renamed from: b */
    String unitName;

    /* renamed from: c */
    int serverChecksum;

    /* renamed from: d */
    int clientChecksum;

    /* renamed from: e */
    String clientUnitConfig;

    /* renamed from: f */
    CustomUnitConfig serverUnitConfig;

    /* renamed from: a */
    public String generateErrorMessage() {
        String sourceDesc = "from internal units";
        if (this.modIdentifier != null) {
            sourceDesc = "from mod:'" + this.modIdentifier + "'";
        }
        ModInfo modByName = GameEngine.getInstance().modManager.getModByName(this.modIdentifier);
        if (modByName != null) {
            if (!modByName.isEnabled()) {
                sourceDesc = sourceDesc + " (You seem to have this mod but it is not enabled)";
            } else {
                sourceDesc = sourceDesc + " (You seem to have this mod but it might be a different version)";
            }
        }
        String configDifference = VariableScope.nullOrMissingString;
        if (this.serverUnitConfig != null && this.clientUnitConfig != null) {
            if (this.serverUnitConfig.overrideAndReplace == null) {
                configDifference = " (Extra debug not enabled)";
            } else {
                String[] clientLines = this.clientUnitConfig.split("\n");
                String[] serverLines = this.serverUnitConfig.overrideAndReplace.split("\n");
                int minLines = Utility.min(clientLines.length, serverLines.length);
                if (clientLines.length != serverLines.length) {
                    configDifference = configDifference + "Line length difference: " + clientLines.length + " vs " + serverLines.length;
                }
                int i = 0;
                while (true) {
                    if (i >= minLines) {
                        break;
                    }
                    if (clientLines[i].equals(serverLines[i])) {
                        i++;
                    } else {
                        configDifference = configDifference + "Difference on line " + i + ": '" + clientLines[i] + "' vs '" + serverLines[i] + "'";
                        break;
                    }
                }
            }
        }
        if (this.clientChecksum == -1) {
            return "The server requires the unit:" + this.unitName + " that was not found " + sourceDesc + configDifference;
        }
        return "Found unit:" + this.unitName + " but it does not match the server's copy " + sourceDesc + configDifference + " (checksum c:" + this.clientChecksum + " s:" + this.serverChecksum + ")";
    }
}
