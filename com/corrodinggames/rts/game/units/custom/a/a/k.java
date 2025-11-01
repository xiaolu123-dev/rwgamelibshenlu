package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.UnitSpawner;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/k.class */
public class k extends CustomAction {

    /* renamed from: a */
    public UnitSpawner produceUnits;

    /* renamed from: b */
    public UnitSpawner spawnUnits;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        UnitSpawner unitSpawnerA = UnitSpawner.a(customUnitConfig, iniFile, str, str2 + "produceUnits");
        if (!unitSpawnerA.b()) {
            k kVar = new k();
            kVar.produceUnits = unitSpawnerA;
            customActionConfig.ac.add(kVar);
        }
        UnitSpawner unitSpawnerA2 = UnitSpawner.a(customUnitConfig, iniFile, str, str2 + "spawnUnits");
        if (!unitSpawnerA2.b()) {
            k kVar2 = new k();
            kVar2.spawnUnits = unitSpawnerA2;
            customActionConfig.ac.add(kVar2);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        if (this.produceUnits != null) {
            com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
            this.produceUnits.a(mVar, customUnit.team, (BaseUnit) customUnit, false);
            Iterator it = mVar.iterator();
            while (it.hasNext()) {
                BaseUnit baseUnit2 = (BaseUnit) it.next();
                customUnit.getAttackDamage(baseUnit2);
                customUnit.F(baseUnit2);
            }
        }
        if (this.spawnUnits != null) {
            this.spawnUnits.a(customUnit.posX, customUnit.posY, customUnit.posZ, customUnit.rotationSpeed, customUnit.team, false, customUnit);
            return true;
        }
        return true;
    }
}
