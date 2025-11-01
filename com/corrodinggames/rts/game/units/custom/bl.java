package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bl.class */
public class bl {

    /* renamed from: a */
    ArrayList soundList = new ArrayList();

    /* renamed from: b */
    int playIndex;

    public void a(float f) {
        Iterator it = this.soundList.iterator();
        while (it.hasNext()) {
            ((bm) it.next()).volume = f;
        }
    }

    public boolean a() {
        return a(0.0f, 0.0f, 1.0f, true);
    }

    public boolean a(float f, float f2, float f3) {
        return a(f, f2, f3, false);
    }

    public boolean a(float f, float f2, float f3, boolean z) {
        if (this.soundList.size() == 0) {
            return false;
        }
        if (this.playIndex >= this.soundList.size()) {
            this.playIndex = 0;
        }
        bm bmVar = (bm) this.soundList.get(this.playIndex);
        GameEngine gameEngine = GameEngine.getInstance();
        if (z) {
            gameEngine.soundEngine.playGameSound(bmVar.sound, bmVar.volume);
        } else {
            gameEngine.soundEngine.playSound(bmVar.sound, bmVar.volume, f, f2);
        }
        this.playIndex++;
        return true;
    }

    public static bl a(CustomUnitConfig customUnitConfig, String str) {
        return a(customUnitConfig, str, (bl) null);
    }

    public static bl a(CustomUnitConfig customUnitConfig, String str, bl blVar) {
        if ((str == null || str.equals(VariableScope.nullOrMissingString)) && blVar != null) {
            return blVar;
        }
        return new bl(customUnitConfig, str);
    }

    public bl() {
    }

    public bl(CustomUnitConfig customUnitConfig, String str) {
        if (str == null || str.equals(VariableScope.nullOrMissingString) || str.equalsIgnoreCase("NONE")) {
            return;
        }
        for (String str2 : str.split(",")) {
            bm bmVar = new bm(this);
            String strTrim = str2.trim();
            String str3 = VariableScope.nullOrMissingString;
            if (strTrim.startsWith("ROOT:")) {
                strTrim = strTrim.substring("ROOT:".length());
                str3 = str3 + "ROOT:";
            }
            if (strTrim.startsWith("SHARED:")) {
                strTrim = strTrim.substring("SHARED:".length());
                str3 = str3 + "SHARED:";
            }
            String[] strArrSplit = strTrim.split(":");
            String strTrim2 = null;
            String strTrim3 = strArrSplit[0].trim();
            if (strArrSplit.length != 1) {
                if (strArrSplit.length == 2) {
                    strTrim2 = strArrSplit[1].trim();
                } else {
                    throw new RuntimeException("Unknown sound format:" + strTrim);
                }
            }
            if (strTrim2 != null) {
                try {
                    bmVar.volume = Float.parseFloat(strTrim2);
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Failed to parse volume float: '" + strTrim2 + "' of sound: '" + strTrim + "'");
                }
            }
            bmVar.sound = CustomUnitConfigParser.a(customUnitConfig.generation_free_in_sandbox, str3 + strTrim3, customUnitConfig);
            if (bmVar.sound != null) {
                this.soundList.add(bmVar);
            }
        }
    }
}
