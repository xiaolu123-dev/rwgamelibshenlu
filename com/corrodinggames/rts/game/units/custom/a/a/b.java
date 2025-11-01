package com.corrodinggames.rts.game.units.custom.a.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitCommandType;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitActionHandler;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.UnitTypeReference;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/a/b.class */
public class b extends CustomAction {

    /* renamed from: a */
    public boolean clearAllWaypoints;

    /* renamed from: b */
    public boolean clearActiveWaypoint;

    /* renamed from: c */
    public UnitCommandType waypointType;

    /* renamed from: d */
    public UnitTypeReference waypointUnitType;

    /* renamed from: e */
    public boolean prependWaypoint;

    /* renamed from: f */
    public AnimationSet nearestUnitTagged;

    /* renamed from: g */
    public q nearestUnitTeam;

    /* renamed from: h */
    public float nearestUnitMaxRange;

    /* renamed from: i */
    public boolean targetRandomUnit;

    /* renamed from: j */
    public AnimationSet randomUnitTagged;

    /* renamed from: k */
    public q randomUnitTeam;

    /* renamed from: l */
    public float randomUnitMaxRange;

    /* renamed from: m */
    public boolean mapMustBeReachable;

    /* renamed from: n */
    public boolean positionFromAction;

    /* renamed from: o */
    public PointF positionOffsetFromSelf;

    /* renamed from: p */
    public PointF positionRelativeOffsetFromSelf;

    /* renamed from: q */
    public PointF positionRandomOffsetFromSelf;

    /* renamed from: r */
    public LogicBoolean targetFromReference;

    /* renamed from: s */
    public float waypointMaxTime = -1.0f;

    /* renamed from: t */
    public CustomUnitActionHandler triggerActionIfFailed;

    /* renamed from: u */
    public CustomUnitActionHandler triggerActionIfMatched;
    public static UnitCommand v = new UnitCommand();
    public static final c w = new c();

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, CustomActionConfig customActionConfig, String str3, boolean z) {
        boolean z2 = false;
        boolean zBooleanValue = iniFile.getBoolean(str, str2 + "clearAllWaypoints", (Boolean) false).booleanValue();
        if (zBooleanValue) {
            z2 = true;
        }
        boolean zBooleanValue2 = iniFile.getBoolean(str, str2 + "clearActiveWaypoint", (Boolean) false).booleanValue();
        if (zBooleanValue2) {
            z2 = true;
        }
        UnitCommandType unitCommandType = (UnitCommandType) iniFile.getEnum(str, "addWaypoint_type", (Enum) null, UnitCommandType.class);
        boolean zBooleanValue3 = iniFile.getBoolean(str, str2 + "addWaypoint_prepend", (Boolean) false).booleanValue();
        AnimationSet animationSet = iniFile.getAnimationSet(customUnitConfig, str, str2 + "addWaypoint_target_nearestUnit_tagged", (AnimationSet) null);
        q qVar = (q) iniFile.getEnum(str, "addWaypoint_target_nearestUnit_team", q.own, q.class);
        float fFloatValue = iniFile.getFloat(str, str2 + "addWaypoint_target_nearestUnit_maxRange", Float.valueOf(10000.0f)).floatValue();
        AnimationSet animationSet2 = iniFile.getAnimationSet(customUnitConfig, str, str2 + "addWaypoint_target_randomUnit_tagged", (AnimationSet) null);
        q qVar2 = (q) iniFile.getEnum(str, "addWaypoint_target_randomUnit_team", q.own, q.class);
        float fFloatValue2 = iniFile.getFloat(str, str2 + "addWaypoint_target_randomUnit_maxRange", Float.valueOf(10000.0f)).floatValue();
        float fFloatValue3 = iniFile.b(str, str2 + "addWaypoint_maxTime", Float.valueOf(-1.0f)).floatValue();
        CustomUnitActionHandler customUnitAction = iniFile.getCustomUnitAction(customUnitConfig, str, str2 + "addWaypoint_triggerActionIfFailed", (CustomUnitActionHandler) null);
        CustomUnitActionHandler customUnitAction2 = iniFile.getCustomUnitAction(customUnitConfig, str, str2 + "addWaypoint_triggerActionIfMatched", (CustomUnitActionHandler) null);
        PointF pointF = iniFile.getPointF(str, str2 + "addWaypoint_position_offsetFromSelf", (PointF) null);
        PointF pointF2 = iniFile.getPointF(str, str2 + "addWaypoint_position_relativeOffsetFromSelf", (PointF) null);
        PointF pointF3 = iniFile.getPointF(str, str2 + "addWaypoint_position_randomOffsetFromSelf", (PointF) null);
        boolean z3 = (pointF == null && pointF2 == null && pointF3 == null) ? false : true;
        boolean z4 = animationSet != null;
        boolean z5 = animationSet2 != null;
        boolean zBooleanValue4 = iniFile.getBoolean(str, str2 + "addWaypoint_position_fromAction", (Boolean) false).booleanValue();
        LogicBoolean logicBooleanB = iniFile.b(customUnitConfig, str, str2 + "addWaypoint_target_fromReference", null);
        if (logicBooleanB != null) {
            z2 = true;
            if (z4 || z5) {
                throw new RuntimeException("[" + str + "] addWaypoint_target_nearestUnit/randomUnit and addWaypoint_target_fromReference cannot be used together");
            }
            if (z3) {
                throw new RuntimeException("[" + str + "] addWaypoint_position_offset* and addWaypoint_target_fromReference cannot be used together");
            }
            if (zBooleanValue4) {
                throw new RuntimeException("[" + str + "] addWaypoint_position_fromAction and addWaypoint_target_fromReference cannot be used together");
            }
        }
        if (zBooleanValue4) {
            z2 = true;
            if (z4 || z5) {
                throw new RuntimeException("[" + str + "] addWaypoint_target_* and addWaypoint_position_fromAction cannot be used together");
            }
            if (z3) {
                throw new RuntimeException("[" + str + "] addWaypoint_position_offset* and addWaypoint_position_fromAction cannot be used together");
            }
        }
        if ((z4 || z5 || z3 || logicBooleanB != null) && unitCommandType == null) {
            throw new RuntimeException("[" + str + "] addWaypoint_type is required when using addWaypoint_*");
        }
        if (unitCommandType != null) {
            z2 = true;
            if (!z4 && !z5 && !z3 && !zBooleanValue4 && logicBooleanB == null) {
                throw new RuntimeException("[" + str + "] addWaypoint_target_nearestUnit_tagged, addWaypoint_position_offsetFromSelf or addWaypoint_target_fromReference is required when using addWaypoint_*");
            }
        }
        if (z3) {
            z2 = true;
            if (z4 || z5) {
                throw new RuntimeException("[" + str + "] addWaypoint_target_* and addWaypoint_position_* cannot be used together");
            }
            if (unitCommandType != UnitCommandType.move && unitCommandType != UnitCommandType.attackMove) {
                throw new RuntimeException("[" + str + "] addWaypoint_position_* only supports position based waypoints (eg: move, attackMove)");
            }
        }
        if (z4 && z5) {
            throw new RuntimeException("[" + str + "] addWaypoint_target_nearestUnit_* and addWaypoint_target_randomUnit_* cannot be used together");
        }
        if (z2) {
            b bVar = new b();
            bVar.clearAllWaypoints = zBooleanValue;
            bVar.clearActiveWaypoint = zBooleanValue2;
            if (unitCommandType != null) {
                bVar.waypointType = unitCommandType;
                if (bVar.waypointType == UnitCommandType.build) {
                    bVar.waypointUnitType = customUnitConfig.a(iniFile.getString(str, str2 + "addWaypoint_unitType", (String) null), str2 + "addWaypoint_unitType", str);
                    if (bVar.waypointUnitType == null) {
                        throw new RuntimeException("[" + str + "] addWaypoint_type: build requires addWaypoint_unitType");
                    }
                }
                bVar.prependWaypoint = zBooleanValue3;
                bVar.nearestUnitTagged = animationSet;
                bVar.nearestUnitTeam = qVar;
                bVar.nearestUnitMaxRange = fFloatValue;
                bVar.randomUnitTagged = animationSet2;
                bVar.randomUnitTeam = qVar2;
                bVar.randomUnitMaxRange = fFloatValue2;
                if (z5) {
                    bVar.targetRandomUnit = true;
                }
                bVar.mapMustBeReachable = iniFile.getBoolean(str, str2 + "addWaypoint_target_mapMustBeReachable", (Boolean) true).booleanValue();
                bVar.positionOffsetFromSelf = pointF;
                bVar.positionRelativeOffsetFromSelf = pointF2;
                bVar.positionRandomOffsetFromSelf = pointF3;
                bVar.positionFromAction = zBooleanValue4;
                bVar.targetFromReference = logicBooleanB;
                bVar.waypointMaxTime = fFloatValue3;
                bVar.triggerActionIfFailed = customUnitAction;
                bVar.triggerActionIfMatched = customUnitAction2;
            }
            customActionConfig.ac.add(bVar);
        }
    }

    public UnitCommand a(CustomUnit customUnit, float f, float f2, BaseUnit baseUnit, int i) {
        UnitCommand unitCommandAp;
        if (this.waypointMaxTime == 0.0f) {
            unitCommandAp = v;
            unitCommandAp.resetCommand();
        } else if (this.prependWaypoint) {
            unitCommandAp = customUnit.ao();
            customUnit.aD();
            customUnit.aB();
        } else {
            unitCommandAp = customUnit.ap();
        }
        if (this.waypointType == UnitCommandType.move) {
            unitCommandAp.setMoveTarget(f, f2);
        } else if (this.waypointType == UnitCommandType.attackMove) {
            unitCommandAp.setAttackMoveTarget(f, f2);
        } else if (this.waypointType == UnitCommandType.guard && baseUnit != null) {
            unitCommandAp.setGuardCommand(baseUnit);
        } else if (this.waypointType == UnitCommandType.follow && baseUnit != null) {
            unitCommandAp.setFollowTargetUnit(baseUnit);
        } else if (this.waypointType == UnitCommandType.loadInto && baseUnit != null) {
            unitCommandAp.setLoadIntoTargetUnit(baseUnit);
        } else if (this.waypointType == UnitCommandType.loadUp && baseUnit != null) {
            unitCommandAp.setLoadUpTargetUnit(baseUnit);
        } else if (this.waypointType == UnitCommandType.attack && baseUnit != null) {
            unitCommandAp.setAttackTarget(baseUnit);
        } else if (this.waypointType == UnitCommandType.reclaim && baseUnit != null) {
            unitCommandAp.setReclaimTargetUnit(baseUnit);
        } else if (this.waypointType == UnitCommandType.repair && baseUnit != null) {
            unitCommandAp.setRepairCommand(baseUnit);
        } else if (this.waypointType == UnitCommandType.touchTarget && baseUnit != null) {
            unitCommandAp.setTouchTargetUnit(baseUnit);
        } else if (this.waypointType == UnitCommandType.build) {
            unitCommandAp.setBuildCommand(f, f2, this.waypointUnitType.c(), 1);
        } else {
            customUnit.ay();
        }
        unitCommandAp.patrolRange = this.waypointMaxTime;
        unitCommandAp.isForceMove = true;
        if (this.triggerActionIfMatched != null) {
            this.triggerActionIfMatched.a(customUnit, new PointF(unitCommandAp.getTargetX(), unitCommandAp.getTargetY()), unitCommandAp.getTargetUnit(), i + 1, 0);
        }
        return unitCommandAp;
    }

    @Override // com.corrodinggames.rts.game.units.custom.a.CustomAction
    /* renamed from: a */
    public boolean doAction(CustomUnit customUnit, AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        if (this.clearAllWaypoints) {
            customUnit.az();
        } else if (this.clearActiveWaypoint) {
            customUnit.ay();
        }
        if (this.waypointType != null) {
            if (this.targetFromReference != null) {
                BaseUnit unit = this.targetFromReference.readUnit(customUnit);
                if (unit != null) {
                    a(customUnit, unit.posX, unit.posY, unit, i);
                    return true;
                }
                if (this.triggerActionIfFailed != null) {
                    this.triggerActionIfFailed.a(customUnit, pointF, baseUnit, i + 1, 0);
                    return true;
                }
                return true;
            }
            if (this.positionFromAction) {
                if (pointF == null) {
                    if (this.triggerActionIfFailed != null) {
                        this.triggerActionIfFailed.a(customUnit, pointF, baseUnit, i + 1, 0);
                        return true;
                    }
                    return true;
                }
                a(customUnit, pointF.a, pointF.b, (BaseUnit) null, i);
                return true;
            }
            if (this.positionOffsetFromSelf != null || this.positionRelativeOffsetFromSelf != null || this.positionRandomOffsetFromSelf != null) {
                float deterministicRandomInt = customUnit.posX;
                float deterministicRandomInt2 = customUnit.posY;
                if (this.positionOffsetFromSelf != null) {
                    deterministicRandomInt += this.positionOffsetFromSelf.a;
                    deterministicRandomInt2 += this.positionOffsetFromSelf.b;
                }
                if (this.positionRelativeOffsetFromSelf != null) {
                    float f = this.positionRelativeOffsetFromSelf.a;
                    float f2 = this.positionRelativeOffsetFromSelf.b;
                    float fFastCos = Utility.fastCos(customUnit.rotationSpeed);
                    float fFastSin = Utility.fastSin(customUnit.rotationSpeed);
                    deterministicRandomInt += (fFastCos * f2) - (fFastSin * f);
                    deterministicRandomInt2 += (fFastSin * f2) + (fFastCos * f);
                }
                if (this.positionRandomOffsetFromSelf != null) {
                    deterministicRandomInt += Utility.getDeterministicRandomInt((GameObject) customUnit, -((int) this.positionRandomOffsetFromSelf.a), (int) this.positionRandomOffsetFromSelf.a, i + 1);
                    deterministicRandomInt2 += Utility.getDeterministicRandomInt((GameObject) customUnit, -((int) this.positionRandomOffsetFromSelf.b), (int) this.positionRandomOffsetFromSelf.b, i + 2);
                }
                a(customUnit, deterministicRandomInt, deterministicRandomInt2, (BaseUnit) null, i);
                return true;
            }
            if (this.targetRandomUnit) {
                w.maxRange = this.randomUnitMaxRange * this.randomUnitMaxRange;
                w.unitTags = this.randomUnitTagged;
                w.includeNotBuilt = false;
                w.foundUnit = null;
                w.teamFilter = this.randomUnitTeam;
                w.mapMustBeReachable = this.mapMustBeReachable;
                w.collectMultipleUnits = true;
                w.collectedUnits.clear();
                GameEngine.getInstance().unitSpatialIndex.a(customUnit.posX, customUnit.posY, this.randomUnitMaxRange, customUnit, 0.0f, w);
                if (w.collectedUnits.size() == 0) {
                    if (this.triggerActionIfFailed != null) {
                        this.triggerActionIfFailed.a(customUnit, pointF, baseUnit, i + 1, 0);
                        return true;
                    }
                    return true;
                }
                com.corrodinggames.rts.gameFramework.utility.m mVar = w.collectedUnits;
                int deterministicRandomInt3 = Utility.getDeterministicRandomInt((GameObject) customUnit, 0, mVar.size(), 0);
                customUnit.unitFlags4++;
                if (deterministicRandomInt3 > mVar.size() - 1) {
                    deterministicRandomInt3 = mVar.size() - 1;
                }
                BaseUnit baseUnit2 = (BaseUnit) mVar.get(deterministicRandomInt3);
                a(customUnit, baseUnit2.posX, baseUnit2.posY, baseUnit2, i);
                return true;
            }
            w.maxRange = this.nearestUnitMaxRange * this.nearestUnitMaxRange;
            w.unitTags = this.nearestUnitTagged;
            w.includeNotBuilt = false;
            w.foundUnit = null;
            w.teamFilter = this.nearestUnitTeam;
            w.mapMustBeReachable = this.mapMustBeReachable;
            w.collectMultipleUnits = false;
            GameEngine.getInstance().unitSpatialIndex.a(customUnit.posX, customUnit.posY, this.nearestUnitMaxRange, customUnit, 0.0f, w);
            if (w.foundUnit == null) {
                if (this.triggerActionIfFailed != null) {
                    this.triggerActionIfFailed.a(customUnit, pointF, baseUnit, i + 1, 0);
                    return true;
                }
                return true;
            }
            BaseUnit baseUnit3 = w.foundUnit;
            a(customUnit, baseUnit3.posX, baseUnit3.posY, baseUnit3, i);
            return true;
        }
        return true;
    }
}
