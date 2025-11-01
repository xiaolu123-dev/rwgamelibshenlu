package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.IniFile;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bn.class */
public class bn {

    /* renamed from: a */
    public String name;

    /* renamed from: b */
    public String copyFrom;

    /* renamed from: c */
    public boolean turretMultiTargeting;

    /* renamed from: d */
    public boolean canRotate;

    /* renamed from: e */
    public int rotationSpeed;

    /* renamed from: f */
    public float range;

    /* renamed from: g */
    public float minRange;

    /* renamed from: h */
    public float shootDelay;

    /* renamed from: j */
    public float shootSpeed;

    /* renamed from: k */
    public float shootAccuracy;

    /* renamed from: l */
    public boolean canTargetAir;

    /* renamed from: t */
    public float shootAngle;

    /* renamed from: v */
    public com.corrodinggames.rts.game.units.custom.d.b shootEffect;

    /* renamed from: y */
    public bn parentTurret;

    /* renamed from: z */
    public bn childTurret;

    /* renamed from: A */
    public boolean autoTarget;

    /* renamed from: C */
    public LogicBoolean logicCondition;

    /* renamed from: D */
    public bl sound;

    /* renamed from: E */
    public CustomUnitSpawnList spawnList;

    /* renamed from: F */
    public CustomUnitSpawnList spawnList2;

    /* renamed from: G */
    public Integer spawnCount;

    /* renamed from: H */
    public boolean canSpawn;

    /* renamed from: I */
    public boolean canSpawn2;

    /* renamed from: J */
    public LogicBoolean spawnLogicCondition;

    /* renamed from: K */
    public LogicBoolean spawnLogicCondition2;

    /* renamed from: L */
    public LogicBoolean spawnLogicCondition3;

    /* renamed from: M */
    public LogicBoolean spawnLogicCondition4;

    /* renamed from: N */
    public LogicBoolean spawnLogicCondition5;

    /* renamed from: O */
    public AnimationSet animationSet;

    /* renamed from: P */
    public AnimationSet animationSet2;

    /* renamed from: T */
    public LogicBoolean logicCondition2;

    /* renamed from: U */
    public Float rotationSpeed2;

    /* renamed from: X */
    public float shootSpeed2;

    /* renamed from: Y */
    public float shootAccuracy2;

    /* renamed from: aa */
    public float shootAngle2;

    /* renamed from: ac */
    public Boolean canTargetAir2;

    /* renamed from: ad */
    public float range2;

    /* renamed from: ae */
    public float minRange2;

    /* renamed from: af */
    public float shootDelay2;

    /* renamed from: aj */
    public Float shootSpeed3;

    /* renamed from: ak */
    public AnimationSet animationSet3;

    /* renamed from: ao */
    public bn linkedTurret;

    /* renamed from: au */
    public float rotationSpeed3;

    /* renamed from: av */
    public LogicBoolean logicCondition3;

    /* renamed from: ax */
    public float shootSpeed4;

    /* renamed from: ay */
    public boolean canTargetAir3;

    /* renamed from: az */
    public int rotationSpeed4;

    /* renamed from: aA */
    public CustomUnitAnimationReference animationReference;

    /* renamed from: aB */
    public float shootSpeed5;

    /* renamed from: aC */
    public CustomUnitActionHandler actionHandler;

    /* renamed from: aD */
    public Texture texture;

    /* renamed from: aE */
    public Texture[] textureArray;

    /* renamed from: aF */
    public Texture texture2;

    /* renamed from: aG */
    public float shootSpeed6;

    /* renamed from: aH */
    public float shootAccuracy3;

    /* renamed from: aI */
    public int rotationSpeed5;

    /* renamed from: aJ */
    public AnimationSet animationSet4;
    public float i = 1.0f;
    public float m = -1.0f;
    public float n = 0.0f;
    public float o = 4.0f;
    public float p = 0.0f;
    public float q = 4.0f;
    public float r = 7.0f;
    public boolean s = false;
    public float u = 0.0f;
    public int w = -1;
    public int x = -1;
    public boolean B = true;
    public float Q = 5.0f;
    public int R = 0;
    public int S = -1;
    public float V = -1.0f;
    public float W = -1.0f;
    public float Z = 0.0f;
    public float ab = 99999.0f;
    public float ag = -1.0f;
    public float ah = -1.0f;
    public float ai = -1.0f;
    public float al = -1.0f;
    public float am = 2000.0f;
    public float an = -999.0f;
    public int ap = -1;
    public boolean aq = true;
    public float ar = 0.0f;
    public float as = 0.0f;
    public float at = 10.0f;
    public float aw = -1.0f;

    public int a(CustomUnit customUnit) {
        if (this.S >= 0 && this.logicCondition2.read(customUnit)) {
            return this.S;
        }
        return this.R;
    }

    public void a(bn bnVar) {
        this.range = bnVar.range;
        this.minRange = bnVar.minRange;
        this.shootDelay = bnVar.shootDelay;
        this.shootSpeed = bnVar.shootSpeed;
        this.shootAccuracy = bnVar.shootAccuracy;
        this.canTargetAir = bnVar.canTargetAir;
        this.m = bnVar.m;
        this.n = bnVar.n;
        this.o = bnVar.o;
        this.u = bnVar.u;
        this.shootEffect = bnVar.shootEffect;
        this.rotationSpeed5 = bnVar.rotationSpeed5;
        this.animationSet4 = bnVar.animationSet4;
        this.s = bnVar.s;
        this.shootAngle = bnVar.shootAngle;
        this.p = bnVar.p;
        this.q = bnVar.q;
        this.r = bnVar.r;
        this.parentTurret = bnVar.parentTurret;
        this.autoTarget = bnVar.autoTarget;
        this.B = bnVar.B;
        this.logicCondition = bnVar.logicCondition;
        this.sound = bnVar.sound;
        this.spawnList = bnVar.spawnList;
        this.spawnCount = bnVar.spawnCount;
        this.spawnList2 = bnVar.spawnList2;
        this.spawnLogicCondition = bnVar.spawnLogicCondition;
        this.spawnLogicCondition2 = bnVar.spawnLogicCondition2;
        this.spawnLogicCondition3 = bnVar.spawnLogicCondition3;
        this.spawnLogicCondition4 = bnVar.spawnLogicCondition4;
        this.spawnLogicCondition5 = bnVar.spawnLogicCondition5;
        this.animationSet = bnVar.animationSet;
        this.animationSet2 = bnVar.animationSet2;
        this.Q = bnVar.Q;
        this.texture = bnVar.texture;
        this.textureArray = bnVar.textureArray;
        this.texture2 = bnVar.texture2;
        this.R = bnVar.R;
        this.S = bnVar.S;
        this.logicCondition2 = bnVar.logicCondition2;
        this.rotationSpeed2 = bnVar.rotationSpeed2;
        this.V = bnVar.V;
        this.W = bnVar.W;
        this.shootSpeed2 = bnVar.shootSpeed2;
        this.shootAccuracy2 = bnVar.shootAccuracy2;
        this.Z = bnVar.Z;
        this.shootAngle2 = bnVar.shootAngle2;
        this.linkedTurret = bnVar.linkedTurret;
        this.aq = bnVar.aq;
        this.as = bnVar.as;
        this.at = bnVar.at;
        this.rotationSpeed3 = bnVar.rotationSpeed3;
        this.logicCondition3 = bnVar.logicCondition3;
        this.aw = bnVar.aw;
        this.shootSpeed4 = bnVar.shootSpeed4;
        this.ab = bnVar.ab;
        this.ag = bnVar.ag;
        this.ai = bnVar.ai;
        this.shootDelay2 = bnVar.shootDelay2;
        this.canTargetAir3 = bnVar.canTargetAir3;
        this.rotationSpeed4 = bnVar.rotationSpeed4;
        this.animationSet3 = bnVar.animationSet3;
        this.al = bnVar.al;
        this.am = bnVar.am;
        this.an = bnVar.an;
        this.animationReference = bnVar.animationReference;
        this.shootSpeed6 = bnVar.shootSpeed6;
        this.shootAccuracy3 = bnVar.shootAccuracy3;
    }

    public static void a(bn bnVar, CustomUnitConfig customUnitConfig, IniFile iniFile, String str) {
        bnVar.turretMultiTargeting = true;
        if (bnVar.canRotate) {
            return;
        }
        Float fValueOf = Float.valueOf(iniFile.i(str, "x"));
        Float fValueOf2 = Float.valueOf(iniFile.i(str, "y"));
        String string = iniFile.getString(str, "copyFrom", (String) null);
        if (string != null) {
            bn bnVarE = customUnitConfig.e(string);
            if (bnVarE == null) {
                throw new RuntimeException("[" + str + "] Could not find copy turret target with name:" + string);
            }
            if (bnVarE.turretMultiTargeting && !bnVarE.canRotate) {
                throw new RuntimeException("[" + str + "] Infinite loop detected with turret copies:" + string);
            }
            if (!bnVarE.canRotate) {
                a(bnVarE, customUnitConfig, iniFile, bnVarE.copyFrom);
            }
            bnVar.a(bnVarE);
        } else {
            bnVar.shootDelay2 = customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogicAndTags;
            bnVar.shootSpeed2 = customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTagsAndLogic;
        }
        bnVar.range = fValueOf.floatValue();
        bnVar.minRange = fValueOf2.floatValue();
        bnVar.shootDelay = iniFile.getFloat(str, "height", Float.valueOf(0.0f)).floatValue();
        bnVar.i = iniFile.getFloat(str, "yAxisScaling", Float.valueOf(1.0f)).floatValue();
        String string2 = iniFile.getString(str, "linkDelayWithTurret", (String) null);
        if (string2 != null) {
            bnVar.linkedTurret = customUnitConfig.e(string2);
            if (bnVar.linkedTurret == null) {
                throw new RuntimeException("[" + str + "] Could not find 'linkDelayWithTurret' turret target with name:" + string2);
            }
            bnVar.m = 9000.0f;
        }
        Float fB = iniFile.b(str, "delay", (Float) null);
        if (fB != null) {
            bnVar.m = fB.floatValue();
        }
        if (bnVar.m == -1.0f) {
            bnVar.m = customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogic;
        }
        Float fB2 = iniFile.b(str, "warmup", (Float) null);
        if (fB2 != null) {
            bnVar.n = fB2.floatValue();
        }
        Float f = iniFile.getFloat(str, "warmupCallDownRate", (Float) null);
        if (f != null) {
            bnVar.o = f.floatValue();
        }
        Boolean bool = iniFile.getBoolean(str, "warmupNoReset", (Boolean) null);
        if (bool != null) {
            bnVar.s = bool.booleanValue();
        }
        Float f2 = iniFile.getFloat(str, "warmupShootDelayTransfer", (Float) null);
        if (f2 != null) {
            bnVar.shootAngle = f2.floatValue();
        }
        bnVar.p = iniFile.getFloat(str, "recoilOffset", Float.valueOf(bnVar.p)).floatValue();
        bnVar.q = iniFile.getFloat(str, "recoilOutTime", Float.valueOf(bnVar.q)).floatValue();
        bnVar.r = iniFile.b(str, "recoilReturnTime", Float.valueOf(bnVar.r)).floatValue();
        Float f3 = iniFile.getFloat(str, "energyUsage", (Float) null);
        if (f3 != null) {
            bnVar.u = f3.floatValue();
        }
        bnVar.rotationSpeed5 = iniFile.b(str, "unloadUpToXUnitsAndGiveAttackOrder", Integer.valueOf(bnVar.rotationSpeed5)).intValue();
        com.corrodinggames.rts.game.units.custom.d.b bVarA = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, "resourceUsage", true);
        if (bVarA != null && bVarA.d()) {
            bnVar.shootEffect = bVarA;
            customUnitConfig.a(bVarA);
        }
        String string3 = iniFile.getString(str, "attachedTo", (String) null);
        if (string3 != null) {
            bnVar.parentTurret = customUnitConfig.e(string3);
            if (bnVar.parentTurret == null) {
                throw new RuntimeException("[" + str + "] Could not find attachedTo turret target:" + string3);
            }
            if (bnVar.parentTurret == bnVar) {
                throw new RuntimeException("Turret cannot be attachedTo self");
            }
            customUnitConfig.f66fU = true;
        }
        Float f4 = iniFile.getFloat(str, "idleDir", (Float) null);
        if (f4 != null) {
            bnVar.shootSpeed = f4.floatValue();
        }
        Float f5 = iniFile.getFloat(str, "idleDirReversing", (Float) null);
        if (f5 != null) {
            bnVar.shootAccuracy = f5.floatValue();
            bnVar.canTargetAir = true;
        } else if (!bnVar.canTargetAir) {
            if (bnVar.parentTurret != null) {
                bnVar.shootAccuracy = 0.0f;
            } else {
                bnVar.shootAccuracy = bnVar.shootSpeed + 180.0f;
            }
        }
        Boolean bool2 = iniFile.getBoolean(str, "canShoot", (Boolean) null);
        Boolean bool3 = iniFile.getBoolean(str, "canAttack", (Boolean) null);
        if (bool2 != null && bool3 != null) {
            throw new RuntimeException("[" + str + "] Cannot use canShoot and canAttack at the same time, they have the same meaning");
        }
        if (bool2 != null) {
            bnVar.B = bool2.booleanValue();
        } else if (bool3 != null) {
            bnVar.B = bool3.booleanValue();
        }
        bnVar.sound = bl.a(customUnitConfig, iniFile.getString(str, "shoot_sound", (String) null), bnVar.sound);
        Float f6 = iniFile.getFloat(str, "shoot_sound_vol", (Float) null);
        if (f6 != null) {
            bnVar.sound.a(f6.floatValue());
        }
        bnVar.spawnList = customUnitConfig.a(iniFile.getString(str, "shoot_flame", (String) null), bnVar.spawnList);
        bnVar.spawnCount = iniFile.getInt(str, "shoot_light", bnVar.spawnCount);
        bnVar.spawnList2 = customUnitConfig.a(iniFile.getString(str, "warmupStartEffect", (String) null), bnVar.spawnList2);
        bnVar.autoTarget = iniFile.getBoolean(str, "slave", Boolean.valueOf(bnVar.autoTarget)).booleanValue();
        if (bnVar.autoTarget) {
            if (bnVar.parentTurret == null) {
                throw new RuntimeException("Turret cannot be a slave without being 'attachedTo' to another turret");
            }
            bnVar.childTurret = bnVar.parentTurret;
        }
        bnVar.logicCondition = iniFile.getLogicBoolean(customUnitConfig, str, "invisible", bnVar.logicCondition);
        bnVar.spawnLogicCondition = iniFile.getLogicBoolean(customUnitConfig, str, "canAttackFlyingUnits", bnVar.spawnLogicCondition);
        bnVar.spawnLogicCondition2 = iniFile.getLogicBoolean(customUnitConfig, str, "canAttackLandUnits", bnVar.spawnLogicCondition2);
        bnVar.spawnLogicCondition3 = iniFile.getLogicBoolean(customUnitConfig, str, "canAttackUnderwaterUnits", bnVar.spawnLogicCondition3);
        bnVar.spawnLogicCondition4 = iniFile.getLogicBoolean(customUnitConfig, str, "canAttackNotTouchingWaterUnits", bnVar.spawnLogicCondition4);
        bnVar.spawnLogicCondition5 = iniFile.getLogicBoolean(customUnitConfig, str, "canAttackCondition", bnVar.spawnLogicCondition5);
        bnVar.animationSet = iniFile.getAnimationSet(customUnitConfig, str, "canOnlyAttackUnitsWithTags", bnVar.animationSet);
        bnVar.animationSet2 = iniFile.getAnimationSet(customUnitConfig, str, "canOnlyAttackUnitsWithoutTags", bnVar.animationSet2);
        String string4 = iniFile.getString(str, "projectile", (String) null);
        if (string4 != null) {
            bh bhVarF = customUnitConfig.f(string4);
            if (bhVarF == null) {
                if ("0".equals(string4) && customUnitConfig.f65fT.size() == 1 && customUnitConfig.f("1") != null) {
                    bnVar.R = 0;
                } else {
                    throw new RuntimeException("[" + str + "] Could not find projectile with name:" + string4);
                }
            } else {
                bnVar.R = bhVarF.projectileId;
            }
        }
        String string5 = iniFile.getString(str, "altProjectile", (String) null);
        if (string5 != null) {
            bh bhVarF2 = customUnitConfig.f(string5);
            if (bhVarF2 == null) {
                throw new RuntimeException("[" + str + "]altProjectile: Could not find projectile with name:" + string5);
            }
            bnVar.S = bhVarF2.projectileId;
        }
        bnVar.logicCondition2 = iniFile.getLogicBoolean(customUnitConfig, str, "altProjectileCondition", bnVar.logicCondition2);
        if (bnVar.S >= 0 && bnVar.logicCondition2 == null) {
            throw new RuntimeException("[" + str + "]altProjectileCondition is required with altProjectile");
        }
        bnVar.Q = iniFile.getFloat(str, "canAttackMaxAngle", Float.valueOf(bnVar.Q)).floatValue();
        bnVar.rotationSpeed2 = iniFile.getFloat(str, "turnSpeed", bnVar.rotationSpeed2);
        bnVar.V = iniFile.getFloat(str, "turnSpeedAcceleration", Float.valueOf(bnVar.V)).floatValue();
        bnVar.W = iniFile.getFloat(str, "turnSpeedDeceleration", Float.valueOf(bnVar.W)).floatValue();
        Float f7 = iniFile.getFloat(str, "barrelY", (Float) null);
        Float f8 = iniFile.getFloat(str, "size", (Float) null);
        if (f7 != null && f8 != null) {
            throw new RuntimeException("Turret [" + str + "]: barrelY and size can not both be used at the same time as they have the same meaning");
        }
        if (f7 != null) {
            bnVar.shootSpeed2 = f7.floatValue();
        }
        if (f8 != null) {
            bnVar.shootSpeed2 = f8.floatValue();
        }
        bnVar.shootAccuracy2 = iniFile.getFloat(str, "barrelX", Float.valueOf(bnVar.shootAccuracy2)).floatValue();
        bnVar.Z = iniFile.getFloat(str, "barrelOffsetX_onOddShots", Float.valueOf(bnVar.Z)).floatValue();
        bnVar.shootAngle2 = iniFile.getFloat(str, "barrelHeight", Float.valueOf(bnVar.shootAngle2)).floatValue();
        bnVar.ab = iniFile.getFloat(str, "limitingRange", Float.valueOf(bnVar.ab)).floatValue();
        bnVar.ai = iniFile.getFloat(str, "limitingAngle", Float.valueOf(bnVar.ai)).floatValue();
        bnVar.ag = iniFile.getFloat(str, "limitingMinRange", Float.valueOf(bnVar.ag)).floatValue();
        bnVar.shootDelay2 = iniFile.getFloat(str, "aimOffsetSpread", Float.valueOf(bnVar.shootDelay2)).floatValue();
        if (bnVar.ai >= 0.0f) {
            customUnitConfig.targetProjectiles = true;
        }
        if (bnVar.ab < 99999.0f) {
            bnVar.range2 = bnVar.ab;
        } else {
            bnVar.range2 = customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic.i;
        }
        bnVar.minRange2 = bnVar.range2 * bnVar.range2;
        if (bnVar.ag > 0.0f) {
            bnVar.ah = bnVar.ag * bnVar.ag;
        } else {
            bnVar.ah = -1.0f;
        }
        bnVar.canTargetAir2 = iniFile.getBoolean(str, "showRangeUIGuide", (Boolean) null);
        bnVar.shootSpeed3 = iniFile.getFloat(str, "laserDefenceEnergyUse", bnVar.shootSpeed3);
        if (bnVar.shootSpeed3 != null) {
            customUnitConfig.targetAir = true;
            customUnitConfig.a(com.corrodinggames.rts.game.units.custom.b.k.a);
        }
        bnVar.animationSet3 = AnimationTag.a(iniFile.getString(str, "interceptProjectiles_withTags", (String) null), bnVar.animationSet3);
        if (bnVar.animationSet3 != null) {
            customUnitConfig.targetBuildings = true;
            customUnitConfig.a(com.corrodinggames.rts.game.units.custom.b.k.a);
            bnVar.al = iniFile.getFloat(str, "interceptProjectiles_andTargetingGroundUnderDistance", Float.valueOf(bnVar.al)).floatValue();
            bnVar.am = iniFile.getFloat(str, "interceptProjectiles_andUnderDistance", Float.valueOf(bnVar.am)).floatValue();
            bnVar.an = iniFile.getFloat(str, "interceptProjectiles_andOverHeight", Float.valueOf(bnVar.an)).floatValue();
        }
        bnVar.aq = iniFile.getBoolean(str, "shouldResetTurret", Boolean.valueOf(bnVar.aq)).booleanValue();
        bnVar.ar = iniFile.getFloat(str, "idleSpin", Float.valueOf(bnVar.ar)).floatValue();
        bnVar.as = iniFile.getFloat(str, "idleSweepAngle", Float.valueOf(bnVar.as)).floatValue();
        bnVar.at = iniFile.getFloat(str, "idleSweepDelay", Float.valueOf(bnVar.at)).floatValue();
        bnVar.rotationSpeed3 = iniFile.getFloat(str, "idleSweepSpeed", Float.valueOf(bnVar.rotationSpeed3)).floatValue();
        bnVar.logicCondition3 = iniFile.getLogicBoolean(customUnitConfig, str, "idleSweepCondition", bnVar.logicCondition3);
        bnVar.logicCondition3 = LogicBoolean.convertAlwaysTrueToNull(bnVar.logicCondition3);
        bnVar.aw = iniFile.getFloat(str, "idleSweepAddRandomDelay", Float.valueOf(bnVar.aw)).floatValue();
        if (bnVar.aw < 0.0f) {
            float f9 = 1.0f;
            if (bnVar.at > 200.0f) {
                f9 = 20.0f;
            } else if (bnVar.at > 50.0f) {
                f9 = 5.0f;
            }
            bnVar.aw = f9;
        }
        bnVar.shootSpeed4 = iniFile.getFloat(str, "idleSweepAddRandomAngle", Float.valueOf(bnVar.shootSpeed4)).floatValue();
        if (bnVar.shootSpeed4 < 0.0f) {
            throw new RuntimeException("Turret [" + str + "]: idleSweepAddRandomAngle must be >= 0");
        }
        if (bnVar.as < 0.0f) {
            throw new RuntimeException("Turret [" + str + "]: idleSweepAngle must be >= 0");
        }
        bnVar.canTargetAir3 = iniFile.getBoolean(str, "clearTurretTargetAfterFiring", Boolean.valueOf(bnVar.canTargetAir3)).booleanValue();
        bnVar.animationReference = customUnitConfig.loadCore(iniFile.getString(str, "onShoot_playAnimation", (String) null), bnVar.animationReference);
        bnVar.shootSpeed5 = iniFile.b(str, "onShoot_freezeBodyMovementFor", Float.valueOf(bnVar.shootSpeed5)).floatValue();
        bnVar.actionHandler = iniFile.getCustomUnitAction(customUnitConfig, str, "onShoot_triggerActions", bnVar.actionHandler);
        if (iniFile.getBoolean(str, "isMainNanoTurret", (Boolean) false).booleanValue()) {
            customUnitConfig.f67fV = bnVar;
        }
        Texture textureA = customUnitConfig.a(iniFile, str, "image");
        if (textureA != null) {
            bnVar.texture = textureA;
            boolean zBooleanValue = customUnitConfig.isBuiltFromSpawner;
            Boolean bool4 = iniFile.getBoolean(str, "image_applyTeamColors", (Boolean) null);
            if (bool4 != null) {
                zBooleanValue = bool4.booleanValue();
            }
            if (zBooleanValue) {
                bnVar.textureArray = customUnitConfig.a(bnVar.texture, customUnitConfig.baseDamage);
            } else {
                bnVar.textureArray = null;
            }
        }
        bnVar.shootSpeed6 = iniFile.getFloat(str, "image_drawOffsetX", Float.valueOf(bnVar.shootSpeed6)).floatValue();
        bnVar.shootAccuracy3 = iniFile.getFloat(str, "image_drawOffsetY", Float.valueOf(bnVar.shootAccuracy3)).floatValue();
        Texture textureA2 = customUnitConfig.a(iniFile, str, "chargeEffectImage");
        if (textureA2 != null) {
            bnVar.texture2 = textureA2;
            customUnitConfig.f61fP = true;
        }
        if (customUnitConfig.f63fR[bnVar.R] == null) {
            throw new RuntimeException("Turret [" + str + "]: cannot find linked projectile:" + bnVar.R);
        }
        if (bnVar.S >= 0 && customUnitConfig.f63fR[bnVar.S] == null) {
            throw new RuntimeException("Turret [" + str + "]altProjectile: cannot find linked projectile");
        }
        bnVar.spawnLogicCondition = LogicBoolean.convertAlwaysTrueToNull(bnVar.spawnLogicCondition);
        bnVar.spawnLogicCondition2 = LogicBoolean.convertAlwaysTrueToNull(bnVar.spawnLogicCondition2);
        bnVar.spawnLogicCondition3 = LogicBoolean.convertAlwaysTrueToNull(bnVar.spawnLogicCondition3);
        bnVar.spawnLogicCondition4 = LogicBoolean.convertAlwaysTrueToNull(bnVar.spawnLogicCondition4);
        bnVar.spawnLogicCondition5 = LogicBoolean.convertAlwaysTrueToNull(bnVar.spawnLogicCondition5);
        if (bnVar.ai != -1.0f || bnVar.spawnLogicCondition != null || bnVar.spawnLogicCondition2 != null || bnVar.spawnLogicCondition3 != null || bnVar.spawnLogicCondition4 != null || bnVar.spawnLogicCondition5 != null) {
            bnVar.canSpawn = true;
        }
        if (bnVar.ab < 99999.0f || bnVar.ag > 0.0f) {
            bnVar.canSpawn = true;
            bnVar.canSpawn2 = true;
        }
        if (bnVar.animationSet != null || bnVar.animationSet2 != null) {
            bnVar.canSpawn = true;
        }
        bnVar.canRotate = true;
    }
}
