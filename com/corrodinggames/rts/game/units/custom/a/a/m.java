package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitActionHandler;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/m.class */
public class m extends CustomAction {

    /* renamed from: a */
    public com.corrodinggames.rts.game.units.custom.d.b takeResources;

    /* renamed from: b */
    public boolean takeResources_includeUnitsInTransport;

    /* renamed from: c */
    public boolean takeResources_includeParent;

    /* renamed from: e */
    public q takeResources_includeUnitsWithinRange_team;

    /* renamed from: f */
    public LogicBoolean takeResources_includeReference;

    /* renamed from: g */
    public AnimationSet takeResources_excludeUnitsWithoutTags;

    /* renamed from: i */
    public com.corrodinggames.rts.game.units.custom.d.b takeResources_excludeUnitsWithTheseResources;

    /* renamed from: j */
    public UnitReference takeResources_excludeUnitsWithoutCustomTarget1EqualTo;

    /* renamed from: l */
    public CustomUnitActionHandler takeResources_triggerActionIfAnyCollected;

    /* renamed from: m */
    public CustomUnitActionHandler takeResources_triggerActionIfNoneCollected;

    /* renamed from: n */
    public CustomUnitActionHandler takeResources_triggerActionForEach;

    /* renamed from: o */
    public boolean takeResources_saveFirstUnitToCustomTarget1;

    /* renamed from: p */
    public boolean takeResources_saveFirstUnitToCustomTarget2;

    /* renamed from: q */
    public boolean takeResources_discardCollected;

    /* renamed from: r */
    public boolean takeResources_keepResourcesOnTarget;
    public static final com.corrodinggames.rts.gameFramework.utility.m t = new com.corrodinggames.rts.gameFramework.utility.m();
    public static final n u = new n();

    /* renamed from: d */
    public float takeResources_includeUnitsWithinRange = -1.0f;

    /* renamed from: h */
    public boolean takeResources_excludeUnitsWithoutAllResources = true;

    /* renamed from: k */
    public int takeResources_maxUnits = 1;

    /* renamed from: s */
    public boolean takeResources_directTransferStoppingAtZero = false;

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        boolean zBooleanValue = iniFile.getBoolean(str, str2 + "takeResources_includeUnitsInTransport", (Boolean) false).booleanValue();
        boolean zBooleanValue2 = iniFile.getBoolean(str, str2 + "takeResources_includeParent", (Boolean) false).booleanValue();
        LogicBoolean logicBooleanB = iniFile.b(customUnitConfig, str, str2 + "takeResources_includeReference", null);
        float fFloatValue = iniFile.getFloat(str, str2 + "takeResources_includeUnitsWithinRange", Float.valueOf(-1.0f)).floatValue();
        boolean zBooleanValue3 = iniFile.getBoolean(str, str2 + "takeResources_searchOnly", (Boolean) false).booleanValue();
        com.corrodinggames.rts.game.units.custom.d.b bVarA = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str2 + "takeResources", true);
        if (zBooleanValue3 && bVarA != null && !bVarA.c()) {
            throw new bo("[" + str + "]takeResources not supported with takeResources_searchOnly");
        }
        boolean zBooleanValue4 = iniFile.getBoolean(str, str2 + "takeResources_saveFirstUnitToCustomTarget1", (Boolean) false).booleanValue();
        boolean zBooleanValue5 = iniFile.getBoolean(str, str2 + "takeResources_saveFirstUnitToCustomTarget2", (Boolean) false).booleanValue();
        if (!zBooleanValue && !zBooleanValue2 && fFloatValue < 0.0f && logicBooleanB == null) {
            if (bVarA != null && !bVarA.c()) {
                throw new bo("[" + str + "]takeResources requires an include (eg: takeResources_includeUnitsWithinRange, takeResources_includeUnitsInTransport) otherwise no results would be found");
            }
            if (zBooleanValue3) {
                throw new bo("[" + str + "]takeResources_searchOnly requires an include (eg: takeResources_includeUnitsWithinRange) otherwise no results would be found");
            }
            return;
        }
        m mVar = new m();
        customActionConfig.ac.add(mVar);
        mVar.takeResources_includeUnitsInTransport = zBooleanValue;
        mVar.takeResources_includeUnitsWithinRange = fFloatValue;
        mVar.takeResources_includeParent = zBooleanValue2;
        mVar.takeResources_includeReference = logicBooleanB;
        mVar.takeResources = bVarA;
        mVar.takeResources_directTransferStoppingAtZero = iniFile.getBoolean(str, str2 + "takeResources_directTransferStoppingAtZero", Boolean.valueOf(mVar.takeResources_directTransferStoppingAtZero)).booleanValue();
        mVar.takeResources_includeUnitsWithinRange_team = (q) iniFile.getEnum(str, "takeResources_includeUnitsWithinRange_team", q.own, q.class);
        mVar.takeResources_excludeUnitsWithoutTags = iniFile.getAnimationSet(customUnitConfig, str, str2 + "takeResources_excludeUnitsWithoutTags", (AnimationSet) null);
        mVar.takeResources_excludeUnitsWithoutCustomTarget1EqualTo = UnitReference.parseUnitReferenceFromConf(customUnitConfig, iniFile, str, str2 + "takeResources_excludeUnitsWithoutCustomTarget1EqualTo", null);
        if (mVar.takeResources_directTransferStoppingAtZero) {
            mVar.takeResources_excludeUnitsWithoutAllResources = false;
        }
        mVar.takeResources_excludeUnitsWithoutAllResources = iniFile.getBoolean(str, str2 + "takeResources_excludeUnitsWithoutAllResources", Boolean.valueOf(mVar.takeResources_excludeUnitsWithoutAllResources)).booleanValue();
        if (zBooleanValue3) {
            mVar.takeResources_maxUnits = 200;
            mVar.takeResources_discardCollected = true;
            mVar.takeResources_keepResourcesOnTarget = true;
        }
        mVar.takeResources_maxUnits = iniFile.b(str, str2 + "takeResources_maxUnits", Integer.valueOf(mVar.takeResources_maxUnits)).intValue();
        mVar.takeResources_triggerActionIfAnyCollected = iniFile.getCustomUnitAction(customUnitConfig, str, str2 + "takeResources_triggerActionIfAnyCollected", (CustomUnitActionHandler) null);
        mVar.takeResources_triggerActionIfNoneCollected = iniFile.getCustomUnitAction(customUnitConfig, str, str2 + "takeResources_triggerActionIfNoneCollected", (CustomUnitActionHandler) null);
        mVar.takeResources_triggerActionForEach = iniFile.getCustomUnitAction(customUnitConfig, str, str2 + "takeResources_triggerActionForEach", (CustomUnitActionHandler) null);
        mVar.takeResources_saveFirstUnitToCustomTarget1 = zBooleanValue4;
        mVar.takeResources_saveFirstUnitToCustomTarget2 = zBooleanValue5;
        mVar.takeResources_discardCollected = iniFile.getBoolean(str, str2 + "takeResources_discardCollected", Boolean.valueOf(mVar.takeResources_discardCollected)).booleanValue();
        mVar.takeResources_keepResourcesOnTarget = iniFile.getBoolean(str, str2 + "takeResources_keepResourcesOnTarget", Boolean.valueOf(mVar.takeResources_keepResourcesOnTarget)).booleanValue();
        if (zBooleanValue3 && (!mVar.takeResources_discardCollected || !mVar.takeResources_keepResourcesOnTarget)) {
            throw new bo("[" + str + "]takeResources_searchOnly shortcut expects takeResources_discardCollected and takeResources_keepResourcesOnTarget to be true");
        }
        mVar.takeResources_excludeUnitsWithTheseResources = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str2 + "takeResources_excludeUnitsWithTheseResources", true);
        if (mVar.takeResources_excludeUnitsWithTheseResources != null && mVar.takeResources_excludeUnitsWithTheseResources.c()) {
            mVar.takeResources_excludeUnitsWithTheseResources = null;
        }
        if (mVar.takeResources_directTransferStoppingAtZero) {
            if (mVar.takeResources.e()) {
                throw new bo("[" + str + "]takeResources_directTransferStoppingAtZero:true only supports custom resources right now");
            }
            if (mVar.takeResources_excludeUnitsWithoutAllResources) {
                throw new bo("[" + str + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_excludeUnitsWithoutAllResources:true");
            }
            if (mVar.takeResources_keepResourcesOnTarget) {
                throw new bo("[" + str + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_keepResourcesOnTarget:true");
            }
            if (mVar.takeResources_discardCollected) {
                throw new bo("[" + str + "]takeResources_directTransferStoppingAtZero:true is not supported at the same time as takeResources_discardCollected:true");
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        BaseUnit unit;
        com.corrodinggames.rts.gameFramework.utility.m mVar = t;
        mVar.clear();
        if (this.takeResources_includeUnitsInTransport) {
            Iterator it = customUnit.transportedUnits.iterator();
            while (it.hasNext()) {
                BaseUnit baseUnit2 = (BaseUnit) it.next();
                if (baseUnit2 != null && !baseUnit2.isDestroyed) {
                    mVar.add(baseUnit2);
                }
            }
        }
        if (this.takeResources_includeParent && (customUnit.parentEntity != null || customUnit.unitTransportTarget != null)) {
            mVar.add(customUnit.parentEntity);
        }
        if (this.takeResources_includeReference != null && (unit = this.takeResources_includeReference.readUnit(customUnit)) != null && !unit.isDestroyed) {
            mVar.add(unit);
        }
        if (this.takeResources_includeUnitsWithinRange > 0.0f) {
            u.rangeSq = this.takeResources_includeUnitsWithinRange * this.takeResources_includeUnitsWithinRange;
            u.tags = this.takeResources_excludeUnitsWithoutTags;
            u.includeDead = true;
            u.teamFilter = this.takeResources_includeUnitsWithinRange_team;
            u.foundUnits = mVar;
            GameEngine.getInstance().unitSpatialIndex.a(customUnit.posX, customUnit.posY, this.takeResources_includeUnitsWithinRange, customUnit, 0.0f, u);
        }
        if (this.takeResources_excludeUnitsWithoutTags != null) {
            for (int size = mVar.size() - 1; size >= 0; size--) {
                if (!AnimationTag.a(this.takeResources_excludeUnitsWithoutTags, ((BaseUnit) mVar.get(size)).getUnitCombatAnimation())) {
                    mVar.remove(size);
                }
            }
        }
        if (this.takeResources_excludeUnitsWithoutAllResources) {
            for (int size2 = mVar.size() - 1; size2 >= 0; size2--) {
                if (!this.takeResources.b((BaseUnit) mVar.get(size2))) {
                    mVar.remove(size2);
                }
            }
        }
        if (this.takeResources_excludeUnitsWithTheseResources != null) {
            for (int size3 = mVar.size() - 1; size3 >= 0; size3--) {
                if (this.takeResources_excludeUnitsWithTheseResources.b((BaseUnit) mVar.get(size3))) {
                    mVar.remove(size3);
                }
            }
        }
        if (this.takeResources_excludeUnitsWithoutCustomTarget1EqualTo != null) {
            BaseUnit baseUnit3 = this.takeResources_excludeUnitsWithoutCustomTarget1EqualTo.get((UnitEntity) customUnit);
            for (int size4 = mVar.size() - 1; size4 >= 0; size4--) {
                if (((BaseUnit) mVar.get(size4)).unitTarget2 != baseUnit3) {
                    mVar.remove(size4);
                }
            }
        }
        if (this.takeResources_triggerActionForEach != null) {
            mVar = new com.corrodinggames.rts.gameFramework.utility.m(mVar);
        }
        boolean z = false;
        BaseUnit baseUnit4 = null;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < mVar.size(); i4++) {
            BaseUnit baseUnit5 = (BaseUnit) mVar.get(i4);
            if (baseUnit4 == null) {
                baseUnit4 = baseUnit5;
            }
            if (this.takeResources_directTransferStoppingAtZero) {
                if (!this.takeResources.a(baseUnit5, customUnit)) {
                    continue;
                }
            } else {
                if (!this.takeResources_keepResourcesOnTarget) {
                    this.takeResources.a(baseUnit5);
                }
                if (!this.takeResources_discardCollected) {
                    this.takeResources.h(customUnit);
                }
            }
            if (this.takeResources_triggerActionForEach != null && baseUnit5 != null) {
                this.takeResources_triggerActionForEach.a(customUnit, new PointF(baseUnit5.posX, baseUnit5.posY), baseUnit5, i + 1, i3);
                i3++;
            }
            z = true;
            i2++;
            if (i2 >= this.takeResources_maxUnits) {
                break;
            }
        }
        if (baseUnit4 != null) {
            if (this.takeResources_saveFirstUnitToCustomTarget1) {
                customUnit.unitTarget2 = baseUnit4;
            }
            if (this.takeResources_saveFirstUnitToCustomTarget2) {
                customUnit.unitTarget3 = baseUnit4;
            }
        }
        if (z) {
            if (this.takeResources_triggerActionIfAnyCollected != null) {
                this.takeResources_triggerActionIfAnyCollected.a(customUnit, pointF, baseUnit, i + 1, 0);
            }
        } else if (this.takeResources_triggerActionIfNoneCollected != null) {
            this.takeResources_triggerActionIfNoneCollected.a(customUnit, pointF, baseUnit, i + 1, 0);
        }
        mVar.clear();
        return true;
    }
}
