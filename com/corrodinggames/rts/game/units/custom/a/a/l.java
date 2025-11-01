package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/l.class */
public class l extends CustomAction {

    /* renamed from: a */
    boolean resetToDefaultTags;

    /* renamed from: b */
    AnimationSet temporarilyAddTags;

    /* renamed from: c */
    AnimationSet temporarilyRemoveTags;

    /* renamed from: d */
    AnimationSet addGlobalTeamTags;

    /* renamed from: e */
    AnimationSet removeGlobalTeamTags;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        boolean zBooleanValue = iniFile.getBoolean(str, str2 + "resetToDefaultTags", (Boolean) false).booleanValue();
        AnimationSet animationSet = iniFile.getAnimationSet(customUnitConfig, str, str2 + "temporarilyAddTags", (AnimationSet) null);
        AnimationSet animationSet2 = iniFile.getAnimationSet(customUnitConfig, str, str2 + "temporarilyRemoveTags", (AnimationSet) null);
        if (zBooleanValue || animationSet != null || animationSet2 != null) {
            l lVar = new l();
            lVar.resetToDefaultTags = zBooleanValue;
            lVar.temporarilyAddTags = animationSet;
            lVar.temporarilyRemoveTags = animationSet2;
            customActionConfig.ac.add(lVar);
        }
        AnimationSet animationSet3 = iniFile.getAnimationSet(customUnitConfig, str, str2 + "addGlobalTeamTags", (AnimationSet) null);
        AnimationSet animationSet4 = iniFile.getAnimationSet(customUnitConfig, str, str2 + "removeGlobalTeamTags", (AnimationSet) null);
        if (animationSet3 != null || animationSet4 != null) {
            l lVar2 = new l();
            lVar2.addGlobalTeamTags = animationSet3;
            lVar2.removeGlobalTeamTags = animationSet4;
            customActionConfig.ac.add(lVar2);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        if (this.resetToDefaultTags) {
            customUnit.j(false);
        }
        if (this.temporarilyRemoveTags != null) {
            customUnit.b(this.temporarilyRemoveTags);
        }
        if (this.temporarilyAddTags != null) {
            customUnit.a(this.temporarilyAddTags);
        }
        if (this.addGlobalTeamTags != null) {
            customUnit.team.b(this.addGlobalTeamTags);
        }
        if (this.removeGlobalTeamTags != null) {
            customUnit.team.c(this.removeGlobalTeamTags);
            return true;
        }
        return true;
    }
}
