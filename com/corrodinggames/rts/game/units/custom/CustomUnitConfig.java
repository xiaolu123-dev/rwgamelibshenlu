package com.corrodinggames.rts.game.units.custom;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitBehaviorType;
import com.corrodinggames.rts.game.units.UnitContainer;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.SelectUnitTypeAction;
import com.corrodinggames.rts.game.units.custom.a.C0004g;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.e.HovercraftUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.i.ModInfo;
import com.corrodinggames.rts.gameFramework.i.ModManager;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.corrodinggames.rts.game.units.custom.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/l.class */
public final class CustomUnitConfig implements UnitType {

    /* renamed from: b */
    public static CustomUnitConfig instance;

    /* renamed from: s */
    public boolean isBuiltFromSpawner;

    /* renamed from: t */
    public boolean isBio;

    /* renamed from: u */
    public boolean isBug;

    /* renamed from: v */
    public boolean isBuilder;

    /* renamed from: w */
    public boolean isBuilderNonAssist;

    /* renamed from: x */
    public boolean canBuildOnWater;

    /* renamed from: y */
    public boolean canBuildOnGround;

    /* renamed from: z */
    public boolean isAir;

    /* renamed from: B */
    public boolean isHover;

    /* renamed from: C */
    public Rect tech;

    /* renamed from: D */
    public String configPath;

    /* renamed from: E */
    public String generation_delay;

    /* renamed from: F */
    public String generation_free_in_sandbox;

    /* renamed from: H */
    public int generation_unit;

    /* renamed from: I */
    public String overrideAndReplace;

    /* renamed from: J */
    public ModInfo modInfo;

    /* renamed from: K */
    public String onNewMapSpawn_ifUnitIsMissing;

    /* renamed from: L */
    public String onNewMapSpawn_ifUnitIsPresent;

    /* renamed from: M */
    public String onNewMapSpawn;

    /* renamed from: O */
    public AnimationSet image_shield;

    /* renamed from: P */
    public AnimationSet image_turret;

    /* renamed from: Q */
    public String image_shadow;

    /* renamed from: R */
    public int shadowOffsetX;

    /* renamed from: S */
    public int shadowOffsetY;

    /* renamed from: T */
    public ad teamColors;

    /* renamed from: Y */
    public int lockTurretWithBody;

    /* renamed from: Z */
    public LogicBoolean lockTurretWithBody_ignoreBaseTurret;

    /* renamed from: aa */
    public boolean alsoUseTurretImageForOtherSide;

    /* renamed from: ab */
    public boolean turretMultiTargeting;

    /* renamed from: ac */
    public com.corrodinggames.rts.game.o baseDamage;

    /* renamed from: af */
    public int maxHp;

    /* renamed from: ag */
    public int mass;

    /* renamed from: ah */
    public int maxMass;

    /* renamed from: ai */
    public int techLevel;

    /* renamed from: aj */
    public float armour;

    /* renamed from: ak */
    public boolean armourMinDamageToKeep;

    /* renamed from: am */
    public boolean shield;

    /* renamed from: aq */
    public boolean shieldDisplayOnlyDeflection;

    /* renamed from: as */
    public Texture[] energy;

    /* renamed from: aw */
    public Texture energyNeedsToRechargeToFull;

    /* renamed from: aB */
    public boolean maxTransportingUnits;

    /* renamed from: aC */
    public LocaleString internalName;

    /* renamed from: aD */
    public LocaleString displayName;

    /* renamed from: aE */
    public String baseClassName;

    /* renamed from: aF */
    public boolean transportUnitsKillOnDeath;

    /* renamed from: aH */
    public boolean isBuildingUnit;

    /* renamed from: aI */
    public boolean isMobileUnit;

    /* renamed from: aJ */
    public boolean transportUnitsCanLoadUnitWithTags;

    /* renamed from: aK */
    public boolean transportUnitsUnloadRight;

    /* renamed from: aL */
    public float transportUnitsUnloadLeft;

    /* renamed from: aM */
    public boolean transportUnitsUnloadAndGiveOrder;

    /* renamed from: aN */
    public boolean transportSlotsNeeded;

    /* renamed from: aO */
    public boolean transportSwitchToSlots;

    /* renamed from: aP */
    public boolean addResources;

    /* renamed from: aQ, reason: collision with other field name */
    public boolean f0aQ;

    /* renamed from: aR, reason: collision with other field name */
    public boolean f1aR;

    /* renamed from: aS, reason: collision with other field name */
    public AnimationSet f2aS;

    /* renamed from: aT, reason: collision with other field name */
    public boolean f3aT;

    /* renamed from: aU, reason: collision with other field name */
    public boolean f4aU;

    /* renamed from: aV, reason: collision with other field name */
    public boolean f5aV;

    /* renamed from: aW, reason: collision with other field name */
    public boolean f6aW;

    /* renamed from: aY, reason: collision with other field name */
    public boolean f8aY;

    /* renamed from: ba */
    public boolean isBuilding;

    /* renamed from: bb */
    public float fogOfWarSightRange;

    /* renamed from: bc */
    public float fogOfWarSightRangeWhileNotBuilt;

    /* renamed from: be */
    public float buildingToFootprintOffsetX;

    /* renamed from: bf */
    public float buildingToFootprintOffsetY;

    /* renamed from: bg */
    public boolean isFactory;

    /* renamed from: bh */
    public float isExtractor;

    /* renamed from: bi */
    public boolean isTurret;

    /* renamed from: bj */
    public boolean isConstructionBox;

    /* renamed from: bk */
    public boolean canNotBeGivenOrdersByPlayer;

    /* renamed from: bl */
    public boolean canNotBeDirectlyAttacked;

    /* renamed from: bm */
    public int footprint;

    /* renamed from: bn */
    public boolean displayFootprint;

    /* renamed from: bo */
    public float constructionPylon;

    /* renamed from: bp */
    public float pylonRadius;

    /* renamed from: bq */
    public int pylonRequiresPower;

    /* renamed from: br */
    public boolean pylonBuildWith;

    /* renamed from: bs */
    public boolean pylonBuildWithOr;

    /* renamed from: bt */
    public UnitSize unitSize;

    /* renamed from: bu */
    public boolean softRadius;

    /* renamed from: bv */
    public boolean canRepair;

    /* renamed from: bw */
    public CustomUnitSpawnList canGuard;

    /* renamed from: bx */
    public CustomUnitSpawnList canPatrol;

    /* renamed from: by */
    public CustomUnitSpawnList canAttack;

    /* renamed from: bz */
    public bl canAttackFlying;

    /* renamed from: bC */
    public UnitSpawner canAttackNotTouchingWater;

    /* renamed from: bD */
    public boolean targetGround;

    /* renamed from: bE */
    public boolean targetAir;

    /* renamed from: bF */
    public boolean targetBuildings;

    /* renamed from: bG */
    public boolean targetProjectiles;

    /* renamed from: bJ */
    boolean targetAllyTeam;

    /* renamed from: bK */
    boolean targetEnemyTeam;

    /* renamed from: bL */
    boolean targetGroundOnlyLast;

    /* renamed from: bM */
    boolean canAttackCondition;

    /* renamed from: bN */
    boolean canAttackWhileGarrisoned;

    /* renamed from: bO */
    CustomUnitSpawnList canBeAttacked;

    /* renamed from: bP */
    CustomUnitSpawnList isSelectable;

    /* renamed from: bQ */
    boolean showOnMinimap;

    /* renamed from: bR */
    float showOnMinimapToEnemies;

    /* renamed from: bS */
    boolean showActionsAndWaypoints;

    /* renamed from: bT */
    float showOnHpHover;

    /* renamed from: bU */
    CustomUnitSpawnList showInEditor;

    /* renamed from: bV */
    CustomUnitSpawnList stayNeutral;

    /* renamed from: bW */
    boolean createNeutral;

    /* renamed from: bX */
    float createOnAggressiveTeam;

    /* renamed from: bY */
    CustomUnitSpawnList createOnNeutralTeam;

    /* renamed from: bZ */
    CustomUnitSpawnList createOnSameTeamAsParent;

    /* renamed from: cc */
    public boolean canBeBuiltBy;

    /* renamed from: cd */
    public boolean canBeBuiltByUnit;

    /* renamed from: ce */
    public boolean canBeBuiltByFactory;

    /* renamed from: cf */
    public boolean canBeBuiltByBuilding;

    /* renamed from: cg */
    public boolean canBeBuiltByAir;

    /* renamed from: ch */
    public com.corrodinggames.rts.game.units.custom.d.b canBeBuiltByLand;

    /* renamed from: ci */
    public com.corrodinggames.rts.game.units.custom.d.b generation_resources;

    /* renamed from: cj */
    public com.corrodinggames.rts.game.units.custom.d.b canBeBuiltByExperimental;

    /* renamed from: cl */
    public int canBeBuiltByTurret;

    /* renamed from: cm */
    public boolean canBeBuiltByExtractor;

    /* renamed from: cn */
    public boolean canBeBuiltByBuilder;

    /* renamed from: cr */
    public int canBeBuiltByNotTags;

    /* renamed from: cs */
    public float canBeBuiltByOrTags;

    /* renamed from: cx */
    public LogicBoolean canBeBuiltByOrTagsOrLogic;

    /* renamed from: cy */
    public boolean canBeBuiltByAndTagsAndLogic;

    /* renamed from: cz */
    public boolean canBeBuiltByAndTagsOrLogic;

    /* renamed from: cA */
    public boolean canBeBuiltByOrTagsAndLogicOrTags;

    /* renamed from: cB */
    public boolean canBeBuiltByOrTagsAndLogicAndTags;

    /* renamed from: cC */
    public boolean canBeBuiltByAndTagsAndLogicOrTags;

    /* renamed from: cD */
    public boolean canBeBuiltByAndTagsAndLogicAndTags;

    /* renamed from: cE */
    public boolean canBeBuiltByOrTagsOrLogicOrTags;

    /* renamed from: cF */
    public float canBeBuiltByOrTagsOrLogicAndTags;

    /* renamed from: cG */
    public int canBeBuiltByAndTagsOrLogicOrTags;

    /* renamed from: cH */
    public AnimationSet canBeBuiltByAndTagsOrLogicAndTags;

    /* renamed from: cJ */
    public float canBeBuiltByOrTagsAndLogicOrTagsOrLogic;

    /* renamed from: cK */
    public float canBeBuiltByOrTagsAndLogicAndTagsAndLogic;

    /* renamed from: cM */
    public boolean canBeBuiltByAndTagsAndLogicOrTagsAndLogic;

    /* renamed from: cN */
    public float canBeBuiltByAndTagsAndLogicOrTagsOrLogic;

    /* renamed from: cO */
    public boolean canBeBuiltByAndTagsAndLogicAndTagsAndLogic;

    /* renamed from: cP */
    public float canBeBuiltByAndTagsAndLogicAndTagsOrLogic;

    /* renamed from: cQ */
    public float canBeBuiltByOrTagsOrLogicOrTagsAndLogic;

    /* renamed from: cR */
    public boolean canBeBuiltByOrTagsOrLogicOrTagsOrLogic;

    /* renamed from: cS */
    public float canBeBuiltByOrTagsOrLogicAndTagsAndLogic;

    /* renamed from: cT */
    public LocaleString canBeBuiltByOrTagsOrLogicAndTagsOrLogic;

    /* renamed from: cU */
    public boolean canBeBuiltByAndTagsOrLogicOrTagsAndLogic;

    /* renamed from: cV */
    public float canBeBuiltByAndTagsOrLogicOrTagsOrLogic;

    /* renamed from: cW */
    public int canBeBuiltByAndTagsOrLogicAndTagsAndLogic;

    /* renamed from: da */
    public float canBeBuiltByOrTagsAndLogicOrTagsOrLogicOrTags;

    /* renamed from: db */
    public float canBeBuiltByOrTagsAndLogicOrTagsOrLogicAndTags;

    /* renamed from: dc */
    public boolean canBeBuiltByOrTagsAndLogicAndTagsAndLogicOrTags;

    /* renamed from: dd */
    public int canBeBuiltByOrTagsAndLogicAndTagsAndLogicAndTags;

    /* renamed from: de */
    public float canBeBuiltByOrTagsAndLogicAndTagsOrLogicOrTags;

    /* renamed from: df */
    public int canBeBuiltByOrTagsAndLogicAndTagsOrLogicAndTags;

    /* renamed from: dg */
    public int canBeBuiltByAndTagsAndLogicOrTagsAndLogicOrTags;

    /* renamed from: dh */
    public int canBeBuiltByAndTagsAndLogicOrTagsAndLogicAndTags;

    /* renamed from: di */
    public float canBeBuiltByAndTagsAndLogicOrTagsOrLogicOrTags;

    /* renamed from: dj */
    public float canBeBuiltByAndTagsAndLogicOrTagsOrLogicAndTags;

    /* renamed from: dk */
    public Float canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags;

    /* renamed from: dl */
    public float canBeBuiltByAndTagsAndLogicAndTagsAndLogicAndTags;

    /* renamed from: dm */
    public boolean canBeBuiltByAndTagsAndLogicAndTagsOrLogicOrTags;

    /* renamed from: dn */
    public Float canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags;

    /* renamed from: do, reason: not valid java name */
    public bl f9do;

    /* renamed from: dp */
    public bl canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTags;

    /* renamed from: dq */
    public bl canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTags;

    /* renamed from: dv */
    AnimationConfig canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTags;

    /* renamed from: dw */
    AnimationConfig canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTags;

    /* renamed from: dx */
    AnimationConfig canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTags;

    /* renamed from: dy */
    AnimationConfig canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTags;

    /* renamed from: dz */
    AnimationConfig canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTags;

    /* renamed from: dA */
    AnimationConfig canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTags;

    /* renamed from: dB */
    public boolean canBeBuiltByAndTagsOrLogicAndTagsAndLogicAndTags;

    /* renamed from: dC */
    public boolean canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTags;

    /* renamed from: dD */
    public boolean canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTags;

    /* renamed from: dE */
    public boolean canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogic;

    /* renamed from: dF */
    public bn canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogic;

    /* renamed from: dG */
    public int canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic;

    /* renamed from: dH */
    public float canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogic;

    /* renamed from: dI */
    CustomUnitDirectionConfig canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogic;

    /* renamed from: dJ */
    public float canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogic;

    /* renamed from: dK */
    public Boolean canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogic;

    /* renamed from: dL */
    public boolean canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogic;

    /* renamed from: dM */
    public float canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogic;

    /* renamed from: dN */
    public float canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogic;

    /* renamed from: dO */
    public float canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogic;

    /* renamed from: dP */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogic;

    /* renamed from: dQ */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogic;

    /* renamed from: dR */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogic;

    /* renamed from: dT */
    public float canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic;

    /* renamed from: dX */
    public boolean canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTagsOrLogic;

    /* renamed from: dY */
    public boolean canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTagsAndLogic;

    /* renamed from: dZ */
    public int canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTagsOrLogic;

    /* renamed from: ea */
    public float canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTagsAndLogic;

    /* renamed from: eb */
    public float canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTagsOrLogic;

    /* renamed from: ec */
    public UnitBehaviorType canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsAndLogic;

    /* renamed from: ed */
    public float canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsOrLogic;

    /* renamed from: ee */
    public float canBeBuiltByAndTagsOrLogicAndTagsAndLogicAndTagsAndLogic;

    /* renamed from: ef */
    public boolean canBeBuiltByAndTagsOrLogicAndTagsAndLogicAndTagsOrLogic;

    /* renamed from: eg */
    public boolean canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTagsAndLogic;

    /* renamed from: eh */
    public boolean canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTagsOrLogic;

    /* renamed from: ei */
    public boolean canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTagsAndLogic;

    /* renamed from: ej */
    public float canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTagsOrLogic;

    /* renamed from: ek */
    public float canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogicOrTags;

    /* renamed from: el */
    public float canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogicAndTags;

    /* renamed from: eo */
    public float canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicOrTags;

    /* renamed from: ep */
    public boolean canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicAndTags;

    /* renamed from: eq */
    public LogicBoolean canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogicOrTags;

    /* renamed from: er */
    public LogicBoolean canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogicAndTags;

    /* renamed from: es */
    public LogicBoolean canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicOrTags;

    /* renamed from: et */
    public LogicBoolean canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicAndTags;

    /* renamed from: eu */
    public boolean canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicOrTags;

    /* renamed from: ev */
    public AnimationSet canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicAndTags;

    /* renamed from: ew */
    public AnimationSet canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicOrTags;

    /* renamed from: ex */
    public boolean canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicAndTags;

    /* renamed from: ey */
    public boolean canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogicOrTags;

    /* renamed from: ez */
    public float canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogicAndTags;

    /* renamed from: eA */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogicOrTags;

    /* renamed from: eB */
    public int canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogicAndTags;

    /* renamed from: eC */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicOrTags;

    /* renamed from: eD */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicAndTags;

    /* renamed from: eE */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicOrTags;

    /* renamed from: eF */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicAndTags;

    /* renamed from: eG */
    public float canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogicOrTags;

    /* renamed from: eH */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogicAndTags;

    /* renamed from: eI */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogicAndTags;

    /* renamed from: eN */
    public float canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicAndTags;

    /* renamed from: eO */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicOrTags;

    /* renamed from: eP */
    public AnimationSet canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicAndTags;

    /* renamed from: eR */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogicAndTags;

    /* renamed from: eS, reason: collision with other field name */
    public boolean f12eS;

    /* renamed from: eT, reason: collision with other field name */
    public boolean f13eT;

    /* renamed from: eU, reason: collision with other field name */
    public LogicBoolean f14eU;

    /* renamed from: eV, reason: collision with other field name */
    public LogicBoolean f15eV;

    /* renamed from: eW, reason: collision with other field name */
    public LogicBoolean f16eW;

    /* renamed from: eX, reason: collision with other field name */
    public boolean f17eX;

    /* renamed from: eY, reason: collision with other field name */
    public float f18eY;

    /* renamed from: fc, reason: collision with other field name */
    public LogicBoolean f22fc;

    /* renamed from: fd, reason: collision with other field name */
    public LogicBoolean f23fd;

    /* renamed from: ff, reason: collision with other field name */
    public be f25ff;

    /* renamed from: fg, reason: collision with other field name */
    public UnitMovementType f26fg;

    /* renamed from: fh, reason: collision with other field name */
    public UnitMovementType f27fh;

    /* renamed from: fi, reason: collision with other field name */
    public boolean f28fi;

    /* renamed from: fj, reason: collision with other field name */
    public boolean f29fj;

    /* renamed from: fk, reason: collision with other field name */
    public boolean f30fk;

    /* renamed from: fl, reason: collision with other field name */
    public AnimationSet f31fl;

    /* renamed from: fm, reason: collision with other field name */
    public int f32fm;

    /* renamed from: fn, reason: collision with other field name */
    public AnimationSet f33fn;

    /* renamed from: fo, reason: collision with other field name */
    public AnimationSet f34fo;

    /* renamed from: fp, reason: collision with other field name */
    public boolean f35fp;

    /* renamed from: fq, reason: collision with other field name */
    public boolean f36fq;

    /* renamed from: fr, reason: collision with other field name */
    public boolean f37fr;

    /* renamed from: fs, reason: collision with other field name */
    public boolean f38fs;

    /* renamed from: ft, reason: collision with other field name */
    public boolean f39ft;

    /* renamed from: fu, reason: collision with other field name */
    public boolean f40fu;

    /* renamed from: fv, reason: collision with other field name */
    public AnimationSet f41fv;

    /* renamed from: fw, reason: collision with other field name */
    public boolean f42fw;

    /* renamed from: fx, reason: collision with other field name */
    public int f43fx;

    /* renamed from: fy, reason: collision with other field name */
    public int f44fy;

    /* renamed from: fz, reason: collision with other field name */
    public float f45fz;

    /* renamed from: fA, reason: collision with other field name */
    public int f46fA;

    /* renamed from: fB, reason: collision with other field name */
    public float f47fB;

    /* renamed from: fC, reason: collision with other field name */
    public float f48fC;

    /* renamed from: fD, reason: collision with other field name */
    public float f49fD;

    /* renamed from: fE, reason: collision with other field name */
    public int f50fE;

    /* renamed from: fF, reason: collision with other field name */
    public int f51fF;

    /* renamed from: fG, reason: collision with other field name */
    public boolean f52fG;

    /* renamed from: fH, reason: collision with other field name */
    public AnimationSet f53fH;

    /* renamed from: fI, reason: collision with other field name */
    public String f54fI;

    /* renamed from: fJ, reason: collision with other field name */
    public boolean f55fJ;

    /* renamed from: fM, reason: collision with other field name */
    public boolean f58fM;

    /* renamed from: fN, reason: collision with other field name */
    public boolean f59fN;

    /* renamed from: fO, reason: collision with other field name */
    public AnimationSet f60fO;

    /* renamed from: fP, reason: collision with other field name */
    public boolean f61fP;

    /* renamed from: fR, reason: collision with other field name */
    public bh[] f63fR;

    /* renamed from: fX, reason: collision with other field name */
    boolean f69fX;

    /* renamed from: fY, reason: collision with other field name */
    CustomUnitCondition[] f70fY;

    /* renamed from: fZ, reason: collision with other field name */
    CustomUnitCondition[] f71fZ;

    /* renamed from: ga, reason: collision with other field name */
    CustomUnitCondition[] f72ga;

    /* renamed from: gi, reason: collision with other field name */
    public boolean f80gi;

    /* renamed from: gk, reason: collision with other field name */
    String f82gk;

    /* renamed from: gl, reason: collision with other field name */
    String f83gl;

    /* renamed from: gm, reason: collision with other field name */
    HashMap f84gm;

    /* renamed from: gn, reason: collision with other field name */
    UnitContainer[] f85gn;

    /* renamed from: gr, reason: collision with other field name */
    public boolean f89gr;

    /* renamed from: gs, reason: collision with other field name */
    public boolean f90gs;
    public static final Rect a = new Rect();
    public static final ArrayList c = new ArrayList();
    public static ArrayList d = new ArrayList();
    public static ArrayList e = null;
    public static final HashMap f = new HashMap();
    public static ArrayList g = new ArrayList();

    /* renamed from: fa, reason: collision with other field name */
    public static LogicBoolean f20fa = LogicBoolean.create(null, "if not self.isOverLiquid() and not self.isMoving()");

    /* renamed from: fb, reason: collision with other field name */
    public static LogicBoolean f21fb = LogicBoolean.create(null, "if not self.isOverLiquid()");

    /* renamed from: ge, reason: collision with other field name */
    static final ay[] f76ge = new ay[0];

    /* renamed from: gf, reason: collision with other field name */
    static final ay[] f77gf = new ay[0];
    public final com.corrodinggames.rts.gameFramework.utility.m h = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m i = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m j = new com.corrodinggames.rts.gameFramework.utility.m();
    final com.corrodinggames.rts.gameFramework.utility.m k = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m l = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m m = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m n = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m o = new com.corrodinggames.rts.gameFramework.utility.m();
    final com.corrodinggames.rts.gameFramework.utility.m p = new com.corrodinggames.rts.gameFramework.utility.m();
    public final com.corrodinggames.rts.gameFramework.utility.m q = new com.corrodinggames.rts.gameFramework.utility.m();
    public final VariableScope.VariableMapping r = new VariableScope.VariableMapping();

    /* renamed from: A */
    public boolean isLand = true;

    /* renamed from: G */
    public boolean generation_repeat = true;

    /* renamed from: N */
    public com.corrodinggames.rts.gameFramework.utility.m autoTriggerAction = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: U */
    public int turretSize = 1;

    /* renamed from: V */
    public int turretTurnSpeed = Integer.MAX_VALUE;

    /* renamed from: W */
    public int turretRotateWithBody = -1;
    public int X = -1;

    /* renamed from: ad */
    public Texture baseTexture = null;

    /* renamed from: ae */
    public boolean hp = true;

    /* renamed from: al */
    public Texture disableCustomShields = null;

    /* renamed from: an */
    public Texture maxShield = null;

    /* renamed from: ao */
    public Texture shieldRegen = null;

    /* renamed from: ap */
    public Texture shieldRegenMoving = null;

    /* renamed from: ar */
    public Texture[] startShieldAtZero = new Texture[10];

    /* renamed from: at */
    public Texture[] maxEnergy = null;

    /* renamed from: au */
    public Texture energyRegen = null;

    /* renamed from: av */
    public boolean energyRegenWhenRecharging = false;

    /* renamed from: ax */
    public ba[] energyDisplayName = null;

    /* renamed from: ay */
    public boolean energyStartPercentage = false;

    /* renamed from: az */
    public boolean energyCanBeRecievedFromInAnotherUnit = false;

    /* renamed from: aA */
    public final com.corrodinggames.rts.gameFramework.utility.m energyCanTransferToOtherUnits = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: aG */
    public float transportUnitsHealBy = 1.0f;

    /* renamed from: aX, reason: collision with other field name */
    public int f7aX = -1;

    /* renamed from: aZ */
    public int isExperimental = -1;

    /* renamed from: bd */
    public float useBuildingSmoke = 1.0f;

    /* renamed from: bA */
    public int canAttackLand = -1;

    /* renamed from: bB */
    public int canAttackUnderwater = -1;

    /* renamed from: bH */
    public float targetOwnTeam = 1.0f;

    /* renamed from: bI */
    public float targetNeutralTeam = 1.0f;

    /* renamed from: ca */
    public float startInAggressiveTeam = 60.0f;

    /* renamed from: cb */
    public UpdateFrequency startInNeutralTeam = UpdateFrequency.everyFrame;

    /* renamed from: ck */
    public float canBeBuiltByBio = 0.001f;

    /* renamed from: co */
    public com.corrodinggames.rts.game.units.custom.d.b canBeBuiltByCommander = com.corrodinggames.rts.game.units.custom.d.b.a;

    /* renamed from: cp */
    public com.corrodinggames.rts.game.units.custom.e.f canBeBuiltByCondition = com.corrodinggames.rts.game.units.custom.e.f.a;

    /* renamed from: cq */
    public com.corrodinggames.rts.game.units.custom.e.f canBeBuiltByTags = com.corrodinggames.rts.game.units.custom.e.f.a;

    /* renamed from: ct */
    public VariableScope.CachedWriter canBeBuiltByAndTags = null;

    /* renamed from: cu */
    public float canBeBuiltByOrLogic = 1.0f;

    /* renamed from: cv */
    public com.corrodinggames.rts.game.units.custom.d.b canBeBuiltByAndLogic = com.corrodinggames.rts.game.units.custom.d.b.a;

    /* renamed from: cw */
    public com.corrodinggames.rts.game.units.custom.d.b canBeBuiltByOrTagsAndLogic = com.corrodinggames.rts.game.units.custom.d.b.a;

    /* renamed from: cI */
    public int canBeBuiltByOrTagsAndLogicOrTagsAndLogic = -2;

    /* renamed from: cL */
    public as canBeBuiltByOrTagsAndLogicAndTagsOrLogic = new as(true);

    /* renamed from: cX */
    public Rect canBeBuiltByAndTagsOrLogicAndTagsOrLogic = new Rect();

    /* renamed from: cY */
    public Rect canBeBuiltByOrTagsAndLogicOrTagsAndLogicOrTags = new Rect();

    /* renamed from: cZ */
    public Rect canBeBuiltByOrTagsAndLogicOrTagsAndLogicAndTags = new Rect();

    /* renamed from: dr */
    com.corrodinggames.rts.gameFramework.utility.m canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTags = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: ds */
    AnimationConfig canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTags = new AnimationConfig("moving");

    /* renamed from: dt */
    AnimationConfig canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTags = new AnimationConfig("idle");

    /* renamed from: du */
    AnimationConfig canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTags = new AnimationConfig("attack");

    /* renamed from: dS */
    public float canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogic = 0.0f;

    /* renamed from: dU */
    public float canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic = -1.0f;

    /* renamed from: dV */
    public float canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsOrLogic = 0.03f;

    /* renamed from: dW */
    public float canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTagsAndLogic = 0.06f;

    /* renamed from: em */
    public int canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicOrTags = -1;

    /* renamed from: en */
    public int canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicAndTags = -1;

    /* renamed from: eJ, reason: collision with other field name */
    public boolean f10eJ = false;

    /* renamed from: eK */
    public boolean canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogicOrTags = false;

    /* renamed from: eL, reason: collision with other field name */
    public boolean f11eL = false;

    /* renamed from: eM */
    public int canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags = 0;

    /* renamed from: eQ */
    public com.corrodinggames.rts.gameFramework.utility.m canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogicOrTags = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: eZ, reason: collision with other field name */
    public int f19eZ = 1;

    /* renamed from: fe, reason: collision with other field name */
    public boolean f24fe = true;

    /* renamed from: fK, reason: collision with other field name */
    public float f56fK = -1.0f;

    /* renamed from: fL, reason: collision with other field name */
    public com.corrodinggames.rts.gameFramework.utility.m f57fL = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: fQ, reason: collision with other field name */
    public bn[] f62fQ = null;

    /* renamed from: fS, reason: collision with other field name */
    ArrayList f64fS = new ArrayList();

    /* renamed from: fT, reason: collision with other field name */
    ArrayList f65fT = new ArrayList();

    /* renamed from: fU, reason: collision with other field name */
    boolean f66fU = false;

    /* renamed from: fV, reason: collision with other field name */
    bn f67fV = null;

    /* renamed from: fW, reason: collision with other field name */
    com.corrodinggames.rts.gameFramework.utility.m f68fW = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: gb, reason: collision with other field name */
    com.corrodinggames.rts.gameFramework.utility.m f73gb = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: gc, reason: collision with other field name */
    ArrayList f74gc = new ArrayList();

    /* renamed from: gd, reason: collision with other field name */
    ArrayList f75gd = new ArrayList();

    /* renamed from: gg, reason: collision with other field name */
    ArrayList f78gg = new ArrayList();

    /* renamed from: gh, reason: collision with other field name */
    ArrayList f79gh = new ArrayList();

    /* renamed from: gj, reason: collision with other field name */
    int f81gj = -1;

    /* renamed from: go, reason: collision with other field name */
    SelectUnitTypeAction f86go = new SelectUnitTypeAction(this);

    /* renamed from: gp, reason: collision with other field name */
    com.corrodinggames.rts.gameFramework.utility.m f87gp = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: gq, reason: collision with other field name */
    com.corrodinggames.rts.gameFramework.utility.m f88gq = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: gt, reason: collision with other field name */
    com.corrodinggames.rts.gameFramework.utility.m f91gt = new com.corrodinggames.rts.gameFramework.utility.m();

    public String b() {
        String strSubstring = this.configPath;
        if (this.modInfo != null) {
            String str = this.modInfo.sourceFolder;
            if (strSubstring.startsWith(str)) {
                strSubstring = strSubstring.substring(str.length());
                if (strSubstring.startsWith("/")) {
                    strSubstring = strSubstring.substring(1);
                }
                if (strSubstring.startsWith("\\")) {
                    strSubstring = strSubstring.substring(1);
                }
            }
            strSubstring = strSubstring + " (in mod " + this.modInfo.getDisplayTitle() + ")";
        }
        return strSubstring;
    }

    /* renamed from: a */
    public CustomUnitAnimationReference loadCore(String str, CustomUnitAnimationReference customUnitAnimationReference) {
        if (str != null) {
            CustomUnitAnimationReference customUnitAnimationReference2 = new CustomUnitAnimationReference(this);
            customUnitAnimationReference2.animationName = str;
            customUnitAnimationReference2.a();
            return customUnitAnimationReference2;
        }
        if (customUnitAnimationReference != null) {
            CustomUnitAnimationReference customUnitAnimationReference3 = new CustomUnitAnimationReference(this);
            customUnitAnimationReference3.animationName = customUnitAnimationReference.animationName;
            customUnitAnimationReference3.a();
            return customUnitAnimationReference3;
        }
        return null;
    }

    /* renamed from: a */
    AnimationConfig loadData(CustomUnitAction customUnitAction, AnimationConfig animationConfig, boolean z) throws bo {
        AnimationConfig animationConfigA = a(customUnitAction);
        if (animationConfigA != null) {
            if (z && animationConfig != null && animationConfig.a()) {
                throw new bo("Cannot define animation " + customUnitAction.name() + " on graphics and with onAction at same time");
            }
            return animationConfigA;
        }
        return animationConfig;
    }

    /* renamed from: a */
    public static String loadData(String str) {
        String strTrim = str.toLowerCase(Locale.ROOT).trim();
        if (strTrim.startsWith("arm_")) {
            strTrim = "arm" + strTrim.substring("arm_".length());
        }
        if (strTrim.startsWith("leg_")) {
            strTrim = "leg" + strTrim.substring("leg_".length());
        }
        return strTrim;
    }

    public int b(String str) {
        String strLoadData = loadData(str);
        GameEngine.logInfo("name:" + strLoadData);
        for (int i = 0; i < this.energyDisplayName.length; i++) {
            GameEngine.logInfo("checking:" + this.energyDisplayName[i].b);
            if (strLoadData.equals(this.energyDisplayName[i].b)) {
                GameEngine.logInfo("got");
                return i;
            }
        }
        return -1;
    }

    AnimationConfig a(CustomUnitAction customUnitAction) {
        Iterator it = this.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTags.iterator();
        while (it.hasNext()) {
            AnimationConfig animationConfig = (AnimationConfig) it.next();
            if (animationConfig.a(customUnitAction)) {
                return animationConfig;
            }
        }
        return null;
    }

    public void a(CustomUnitConfigProcessor customUnitConfigProcessor) {
        this.f73gb.add(customUnitConfigProcessor);
    }

    public CustomUnitSpawnList a(String str, CustomUnitSpawnList customUnitSpawnList) {
        if (str == null && customUnitSpawnList != null) {
            return customUnitSpawnList;
        }
        CustomUnitSpawnList customUnitSpawnList2 = new CustomUnitSpawnList(this, str);
        customUnitSpawnList2.c();
        return customUnitSpawnList2;
    }

    public CustomUnitSpawnList c(String str) {
        return new CustomUnitSpawnList(this, str);
    }

    public ay d(String str) throws bo {
        boolean z = false;
        boolean z2 = false;
        String upperCase = str.toUpperCase();
        if (upperCase.startsWith("CUSTOM:")) {
            str = str.substring("CUSTOM:".length()).trim();
            z = true;
        }
        if (upperCase.startsWith("CUSTOM|")) {
            str = str.substring("CUSTOM|".length()).trim();
            z = true;
        }
        if (upperCase.startsWith("BUILTIN:") || upperCase.startsWith("BUILTIN|")) {
            str = str.substring("BUILTIN:".length()).trim();
            z2 = true;
        }
        if (z) {
            Iterator it = this.f75gd.iterator();
            while (it.hasNext()) {
                ay ayVar = (ay) it.next();
                if (str.equalsIgnoreCase(ayVar.name)) {
                    return ayVar;
                }
            }
            throw new bo("Failed to find custom effect with the name:" + str);
        }
        if (str.contains(":")) {
            throw new bo("Unknown effect format:" + str + " expected built-in effect or CUSTOM:");
        }
        if (str.contains("|")) {
            throw new bo("Unknown effect format:" + str + " expected built-in effect or CUSTOM|");
        }
        if (!z2) {
            Iterator it2 = this.f75gd.iterator();
            while (it2.hasNext()) {
                ay ayVar2 = (ay) it2.next();
                if (str.equalsIgnoreCase(ayVar2.name)) {
                    return ayVar2;
                }
            }
        }
        if ("small".equalsIgnoreCase(str)) {
            return new ay(az.small);
        }
        if ("medium".equalsIgnoreCase(str)) {
            return new ay(az.medium);
        }
        if ("large".equalsIgnoreCase(str)) {
            return new ay(az.large);
        }
        if ("smoke".equalsIgnoreCase(str)) {
            return new ay(az.smoke);
        }
        if ("shockwave".equalsIgnoreCase(str)) {
            return new ay(az.shockwave);
        }
        if ("largeExplosion".equalsIgnoreCase(str)) {
            return new ay(az.largeExplosion);
        }
        if ("smallExplosion".equalsIgnoreCase(str)) {
            return new ay(az.smallExplosion);
        }
        if ("resourcePoolSmoke".equalsIgnoreCase(str)) {
            return new ay(az.resourcePoolSmoke);
        }
        if ("none".equalsIgnoreCase(str)) {
            return new ay(az.noneExplosion);
        }
        throw new bo("Failed to find built-in or custom effect with the name:" + str);
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    public boolean C() {
        return this.canBeBuiltByFactory;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: w */
    public boolean isGlobalUnit() {
        if (this.canBeBuiltByAir) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine.isInGameOrLobby() && gameEngine.networkEngine.roomSettings.i) {
                return true;
            }
        }
        return this.canBeBuiltByBuilding;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: c */
    public int canBeBuilt() {
        return this.canBeBuiltByLand.a();
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: u */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitTypeIcon() {
        return this.canBeBuiltByLand;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: B */
    public com.corrodinggames.rts.game.units.custom.d.b loadResources() {
        return this.canBeBuiltByExperimental;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: d */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitTypeDescription(int i) {
        return this.canBeBuiltByLand;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    public float D() {
        return this.canBeBuiltByBio;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: g */
    public int getBuildPoints() {
        return this.canBeBuiltByTurret;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: a */
    public BaseUnit createUnitInstance() {
        return a(false, this);
    }

    public BaseUnit a(boolean z) {
        return a(z, this);
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: e */
    public String getUnitName() {
        if (this.f81gj != com.corrodinggames.rts.gameFramework.local.Locale.reloadCount || this.f82gk == null) {
            this.f81gj = com.corrodinggames.rts.gameFramework.local.Locale.reloadCount;
            String strB = this.internalName != null ? this.internalName.b() : this.onNewMapSpawn;
            String str = this.onNewMapSpawn;
            if (this.baseClassName != null) {
                str = this.baseClassName;
            }
            this.f82gk = com.corrodinggames.rts.gameFramework.local.Locale.getFormattedString("units." + str + ".name", strB, new Object[0]);
        }
        return this.f82gk;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: f */
    public String getUnitDescription() {
        if (this.f81gj != com.corrodinggames.rts.gameFramework.local.Locale.reloadCount || this.f83gl == null) {
            this.f81gj = com.corrodinggames.rts.gameFramework.local.Locale.reloadCount;
            String strB = this.displayName != null ? this.displayName.b() : this.onNewMapSpawn;
            String str = this.onNewMapSpawn;
            if (this.baseClassName != null) {
                str = this.baseClassName;
            }
            this.f83gl = com.corrodinggames.rts.gameFramework.local.Locale.getFormattedString("units." + str + ".description", strB, new Object[0]);
        }
        return this.f83gl;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: j */
    public boolean isBuilding() {
        return this.isBuildingUnit;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: k */
    public boolean isMobile() {
        return this.isMobileUnit;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: m */
    public boolean hasTransport() {
        return this.f36fq;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: n */
    public boolean isUnselectable() {
        return this.f37fr;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: l */
    public boolean isFlying() {
        return this.f35fp;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: o */
    public UnitMovementType getUnitMovementType() {
        return this.f26fg;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: p */
    public boolean isLocked() {
        return this.transportUnitsCanLoadUnitWithTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: q */
    public be getCustomUnitMetadata() {
        return this.f25ff;
    }

    public void a(ArrayList arrayList, int i) {
        if (this.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags != 0 && this.f13eT) {
            arrayList.add(HovercraftUnit.i);
            arrayList.add(HovercraftUnit.j);
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: h */
    public void onUnitCreated() {
        this.f84gm = null;
        this.f85gn = new UnitContainer[3];
        for (int i = 1; i <= 3; i++) {
            UnitContainer unitContainer = new UnitContainer();
            a(unitContainer.a, i);
            this.f85gn[i - 1] = unitContainer;
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: a */
    public ArrayList getUnitsByCount(int i) {
        if (this.f85gn == null) {
            GameEngine gameEngine = GameEngine.getInstance();
            throw new RuntimeException("specialActionLists==null for:" + this.onNewMapSpawn + " t:" + i + " networked:" + gameEngine.isNetworkConnected() + " replay:" + gameEngine.replayEngine.j() + " sandbox:" + gameEngine.isGameStarted + " active: " + d.contains(this));
        }
        return this.f85gn[i - 1].a;
    }

    public void r() {
        ArrayList unitsByCount = getUnitsByCount(this.canBeBuiltByTurret);
        if (unitsByCount.size() > 4) {
            this.f84gm = new HashMap();
            int size = unitsByCount.size();
            for (int i = 0; i < size; i++) {
                AbstractUnitAction abstractUnitAction = (AbstractUnitAction) unitsByCount.get(i);
                if (this.f84gm.get(abstractUnitAction.getActionId()) == null) {
                    this.f84gm.put(abstractUnitAction.getActionId(), abstractUnitAction);
                }
            }
        }
    }

    public AbstractUnitAction a(ActionId actionId) {
        if (this.f84gm != null) {
            return (AbstractUnitAction) this.f84gm.get(actionId);
        }
        ArrayList unitsByCount = getUnitsByCount(this.canBeBuiltByTurret);
        int size = unitsByCount.size();
        for (int i = 0; i < size; i++) {
            AbstractUnitAction abstractUnitAction = (AbstractUnitAction) unitsByCount.get(i);
            if (abstractUnitAction.isAvailableForUnit(actionId)) {
                return abstractUnitAction;
            }
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: i */
    public String getUnitTypeDescriptionShort() {
        return this.onNewMapSpawn;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: v */
    public String getUnitTypeDescriptionString() {
        return this.onNewMapSpawn;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: b */
    public int getUnitPropertyWithInt(int i) {
        return canBeBuilt();
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: d */
    public SelectUnitTypeAction getUnitTypeDescription() {
        return this.f86go;
    }

    public UnitTypeReference a(String str, String str2, String str3) {
        if (str == null) {
            return null;
        }
        UnitTypeReference unitTypeReference = new UnitTypeReference();
        unitTypeReference.configKey = str2;
        unitTypeReference.sectionName = str3;
        unitTypeReference.unitTypeName = str;
        this.p.add(unitTypeReference);
        return unitTypeReference;
    }

    public CustomUnitProjectileReference b(String str, String str2, String str3) {
        CustomUnitProjectileReference customUnitProjectileReference = new CustomUnitProjectileReference();
        customUnitProjectileReference.configKey = str2;
        customUnitProjectileReference.sectionName = str3;
        customUnitProjectileReference.unitTypeName = "(known unit:)" + getUnitTypeDescriptionShort();
        customUnitProjectileReference.unitType = this;
        customUnitProjectileReference.e = true;
        customUnitProjectileReference.projectileName = str;
        this.p.add(customUnitProjectileReference);
        return customUnitProjectileReference;
    }

    public CustomUnitActionHandler c(String str, String str2, String str3) {
        if (str == null || str.trim().equals(VariableScope.nullOrMissingString)) {
            return null;
        }
        CustomUnitActionHandler customUnitActionHandler = new CustomUnitActionHandler();
        customUnitActionHandler.actionName = str2;
        customUnitActionHandler.actionDescription = str3;
        for (String str4 : Utility.splitByChar(str, ',')) {
            customUnitActionHandler.actionNames.add(str4.trim());
        }
        this.f87gp.add(customUnitActionHandler);
        return customUnitActionHandler;
    }

    public static UnitTypeReference a(UnitType unitType) {
        if (unitType == null) {
            return null;
        }
        UnitTypeReference unitTypeReference = new UnitTypeReference();
        unitTypeReference.configKey = "known";
        unitTypeReference.unitType = unitType;
        unitTypeReference.e = true;
        return unitTypeReference;
    }

    public static CustomUnitConfig c(int i) {
        int i2;
        if (i >= 100 && (i2 = i - 100) < g.size()) {
            return (CustomUnitConfig) g.get(i2);
        }
        return null;
    }

    public static ArrayList s() {
        ArrayList arrayList = new ArrayList();
        int i = 100;
        Iterator it = g.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(i));
            i++;
        }
        return arrayList;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: x */
    public AnimationSet getUnitCustomData() {
        return this.image_shield;
    }

    public bn e(String str) {
        Iterator it = this.f64fS.iterator();
        while (it.hasNext()) {
            bn bnVar = (bn) it.next();
            if (bnVar.name.equalsIgnoreCase(str)) {
                return bnVar;
            }
        }
        return null;
    }

    public bh f(String str) {
        Iterator it = this.f65fT.iterator();
        while (it.hasNext()) {
            bh bhVar = (bh) it.next();
            if (bhVar.projectileName.equalsIgnoreCase(str)) {
                return bhVar;
            }
        }
        return null;
    }

    public CustomActionConfig g(String str) {
        Iterator it = this.f79gh.iterator();
        while (it.hasNext()) {
            CustomActionConfig customActionConfig = (CustomActionConfig) it.next();
            if (customActionConfig.displayName != null && customActionConfig.displayName.equalsIgnoreCase(str)) {
                return customActionConfig;
            }
        }
        return null;
    }

    public AbstractUnitAction h(String str) {
        Iterator it = getUnitsByCount(this.canBeBuiltByTurret).iterator();
        while (it.hasNext()) {
            AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
            if (abstractUnitAction instanceof C0004g) {
                C0004g c0004g = (C0004g) abstractUnitAction;
                if (c0004g.a.displayName.equalsIgnoreCase(str)) {
                    return c0004g;
                }
            }
        }
        return null;
    }

    public void a(com.corrodinggames.rts.game.units.custom.b.a aVar) {
        if (!this.h.contains(aVar)) {
            this.h.add(aVar);
        }
    }

    public void b(com.corrodinggames.rts.game.units.custom.b.a aVar) {
        if (!this.i.contains(aVar)) {
            this.i.add(aVar);
        }
    }

    public void a(com.corrodinggames.rts.game.units.custom.d.b bVar) {
        if (bVar != null && bVar.b != 0) {
            if (this.f90gs) {
                GameEngine.getGameContext("usesCreditResources:" + bVar);
            }
            this.f89gr = true;
        }
    }

    public com.corrodinggames.rts.game.units.custom.b.n i(String str) {
        Iterator it = this.energyCanTransferToOtherUnits.iterator();
        while (it.hasNext()) {
            com.corrodinggames.rts.game.units.custom.b.n nVar = (com.corrodinggames.rts.game.units.custom.b.n) it.next();
            if (nVar.b().equalsIgnoreCase(str)) {
                return nVar;
            }
        }
        return null;
    }

    public com.corrodinggames.rts.game.units.custom.e.a j(String str) {
        com.corrodinggames.rts.game.units.custom.e.a aVarA = com.corrodinggames.rts.game.units.custom.e.a.a(str);
        if (aVarA != null) {
            return aVarA;
        }
        return k(str);
    }

    public com.corrodinggames.rts.game.units.custom.e.a k(String str) {
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            com.corrodinggames.rts.game.units.custom.e.d dVar = (com.corrodinggames.rts.game.units.custom.e.d) it.next();
            if (dVar.a.equalsIgnoreCase(str)) {
                return dVar.b;
            }
        }
        return null;
    }

    public com.corrodinggames.rts.game.units.custom.e.d a(com.corrodinggames.rts.game.units.custom.e.a aVar) {
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            com.corrodinggames.rts.game.units.custom.e.d dVar = (com.corrodinggames.rts.game.units.custom.e.d) it.next();
            if (dVar.b == aVar) {
                return dVar;
            }
        }
        return null;
    }

    public com.corrodinggames.rts.game.units.custom.c.a a(AnimationTag animationTag) {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            com.corrodinggames.rts.game.units.custom.c.a aVar = (com.corrodinggames.rts.game.units.custom.c.a) it.next();
            if (aVar.g == animationTag) {
                return aVar;
            }
        }
        return null;
    }

    public com.corrodinggames.rts.game.units.custom.c.a l(String str) {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            com.corrodinggames.rts.game.units.custom.c.a aVar = (com.corrodinggames.rts.game.units.custom.c.a) it.next();
            if (aVar.g.tagName.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: y */
    public boolean isExperimental() {
        return this.f89gr;
    }

    public String t() {
        if (this.modInfo != null) {
            return this.modInfo.getDisplayTitle();
        }
        return null;
    }

    public static void a(GameOutputStream gameOutputStream) {
        gameOutputStream.startBlock("customUnits");
        gameOutputStream.writeInt(1);
        gameOutputStream.writeInt(d.size());
        Iterator it = d.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) it.next();
            gameOutputStream.writeStringUTF(customUnitConfig.onNewMapSpawn);
            gameOutputStream.writeInt(customUnitConfig.generation_unit);
            gameOutputStream.writeBoolean(true);
            gameOutputStream.writeStringNullable(customUnitConfig.t());
            long j = 0;
            if (customUnitConfig.modInfo != null && customUnitConfig.modInfo.steamId != 0) {
                j = customUnitConfig.modInfo.steamId;
            }
            gameOutputStream.writeLong(j);
            gameOutputStream.writeLong(0L);
        }
        gameOutputStream.endBlock("customUnits");
    }

    /* renamed from: a */
    public static void validateUnitCompatibility(UnitCompatibilityReport report, HashMap map) throws bd {
        String detailedMessage;
        ArrayList missingMods = new ArrayList();
        ArrayList mismathMods = new ArrayList();
        if (!(report.modIdentifier == null)) {
            for (ac acVar : map.values()) {
                if (acVar.b == 0 && acVar.d == 0 && acVar.c > 0) {
                    missingMods.add(acVar);
                } else if (acVar.c > 0 || acVar.d > 0) {
                    mismathMods.add(acVar);
                }
            }
            String errorTitle = null;
            String fullErrorMsg = VariableScope.nullOrMissingString;
            if (missingMods.size() > 0) {
                String modListBuilder = VariableScope.nullOrMissingString;
                boolean isFirstMod = true;
                Iterator it = missingMods.iterator();
                while (it.hasNext()) {
                    ac acVar2 = (ac) it.next();
                    if (isFirstMod) {
                        isFirstMod = false;
                    } else {
                        modListBuilder = modListBuilder + ", \n";
                    }
                    modListBuilder = modListBuilder + "'" + acVar2.a + "'";
                }
                String truncatedModList = Utility.truncateWithEllipsis(modListBuilder, 200);
                if (missingMods.size() == 1) {
                    errorTitle = "Missing 1 mod.";
                    detailedMessage = "Missing mod: '" + ((ac) missingMods.get(0)).a + "'";
                } else {
                    errorTitle = "Missing " + missingMods.size() + " mods";
                    detailedMessage = "missing mods: " + truncatedModList;
                }
                fullErrorMsg = detailedMessage + "\n Required by this server.";
                if (mismathMods.size() > 0) {
                    fullErrorMsg = fullErrorMsg + "\n and " + mismathMods.size() + " mods are different.";
                }
            } else if (mismathMods.size() > 0) {
                String modListBuilder2 = VariableScope.nullOrMissingString;
                boolean isFirstMod2 = true;
                Iterator it2 = mismathMods.iterator();
                while (it2.hasNext()) {
                    ac acVar3 = (ac) it2.next();
                    if (isFirstMod2) {
                        isFirstMod2 = false;
                    } else {
                        modListBuilder2 = modListBuilder2 + ", \n";
                    }
                    modListBuilder2 = modListBuilder2 + "'" + acVar3.a + "'";
                }
                errorTitle = "Different mod data.";
                fullErrorMsg = "Different mod data for: " + Utility.truncateWithEllipsis(modListBuilder2, 200) + " \n Check these mods are the same version as the server you are connecting to.";
            } else {
                GameEngine.logInfo("Skipping nice message: completelyMissedMods:" + missingMods.size() + " differentMods:" + mismathMods.size());
            }
            if (errorTitle != null) {
                bd bdVar = new bd(fullErrorMsg, VariableScope.nullOrMissingString);
                bdVar.a = errorTitle;
                throw bdVar;
            }
        }
        String str = "from internal units";
        if (report.modIdentifier != null) {
            str = "from mod:'" + report.modIdentifier + "'";
        }
        ModInfo modByName = GameEngine.getInstance().modManager.getModByName(report.modIdentifier);
        if (modByName != null) {
            if (!modByName.isEnabled()) {
                str = str + " (You seem to have this mod but it is not enabled)";
            } else {
                str = str + " (You seem to have this mod but it might be a different version)";
            }
        }
        if (report.clientChecksum == -1) {
            throw new bd("The server requires the unit:" + report.unitName + " that was not found " + str, VariableScope.nullOrMissingString);
        }
        throw new bd("Found unit:" + report.unitName + " but it does not match the server's copy " + str, "checksum c:" + report.clientChecksum + " s:" + report.serverChecksum);
    }

    /* renamed from: a */
    public static void loadAndValidateCustomUnits(GameInputStream inputStream) {
        inputStream.startBlockNamed("customUnits");
        try {
            ArrayList vaildUnits = new ArrayList();
            ArrayList mismatchReports = new ArrayList();
            HashMap modStatusMap = new HashMap();
            boolean hasExtendedConfig = false;
            if (inputStream.readInt() >= 2) {
                hasExtendedConfig = inputStream.readBoolean();
                inputStream.readBoolean();
            }
            int i = inputStream.readInt();
            for (int i2 = 0; i2 < i; i2++) {
                String utf = inputStream.readUTF();
                int i3 = inputStream.readInt();
                inputStream.readBoolean();
                String nullableString = inputStream.readNullableString();
                inputStream.readLong();
                inputStream.readLong();
                String nullableString2 = null;
                if (hasExtendedConfig) {
                    nullableString2 = inputStream.readNullableString();
                }
                CustomUnitConfig customUnitConfig = null;
                int i4 = -1;
                CustomUnitConfig customUnitConfig2 = null;
                synchronized (c) {
                    Iterator it = c.iterator();
                    while (it.hasNext()) {
                        CustomUnitConfig customUnitConfig3 = (CustomUnitConfig) it.next();
                        if (utf.equals(customUnitConfig3.onNewMapSpawn)) {
                            if (i3 == customUnitConfig3.generation_unit) {
                                customUnitConfig = customUnitConfig3;
                            } else {
                                customUnitConfig2 = customUnitConfig3;
                                i4 = customUnitConfig3.generation_unit;
                            }
                        }
                    }
                }
                ac acVar = (ac) modStatusMap.get(nullableString);
                if (acVar == null) {
                    acVar = new ac(nullableString);
                    modStatusMap.put(nullableString, acVar);
                }
                if (customUnitConfig == null) {
                    if (customUnitConfig2 != null) {
                        acVar.d++;
                    } else {
                        acVar.c++;
                    }
                    UnitCompatibilityReport unitCompatibilityReport = new UnitCompatibilityReport();
                    unitCompatibilityReport.modIdentifier = nullableString;
                    unitCompatibilityReport.unitName = utf;
                    unitCompatibilityReport.clientChecksum = i4;
                    unitCompatibilityReport.serverChecksum = i3;
                    unitCompatibilityReport.serverUnitConfig = customUnitConfig2;
                    unitCompatibilityReport.clientUnitConfig = nullableString2;
                    mismatchReports.add(unitCompatibilityReport);
                    GameEngine.getScaledValue(unitCompatibilityReport.generateErrorMessage());
                } else {
                    acVar.b++;
                    vaildUnits.add(customUnitConfig);
                }
            }
            if (mismatchReports.size() > 0) {
                Iterator it2 = mismatchReports.iterator();
                while (it2.hasNext()) {
                    UnitCompatibilityReport unitCompatibilityReport2 = (UnitCompatibilityReport) it2.next();
                    if (unitCompatibilityReport2.modIdentifier == null) {
                        validateUnitCompatibility(unitCompatibilityReport2, modStatusMap);
                    }
                }
                validateUnitCompatibility((UnitCompatibilityReport) mismatchReports.get(0), modStatusMap);
            }
            e = vaildUnits;
            inputStream.d("customUnits");
        } catch (Throwable th) {
            inputStream.d("customUnits");
            throw th;
        }
    }

    public void b(UnitType unitType) {
        if (!this.f57fL.contains(unitType) && unitType != this) {
            this.f57fL.add(unitType);
        }
        if (unitType instanceof CustomUnitConfig) {
            Iterator it = ((CustomUnitConfig) unitType).f57fL.iterator();
            while (it.hasNext()) {
                UnitType unitType2 = (UnitType) it.next();
                if (!this.f57fL.contains(unitType2) && unitType != this) {
                    this.f57fL.add(unitType2);
                }
            }
        }
    }

    public static CustomUnitConfig a(CustomUnitConfig customUnitConfig) {
        Iterator it = d.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig2 = (CustomUnitConfig) it.next();
            if (customUnitConfig.configPath.equals(customUnitConfig2.configPath)) {
                return customUnitConfig2;
            }
        }
        Iterator it2 = d.iterator();
        while (it2.hasNext()) {
            CustomUnitConfig customUnitConfig3 = (CustomUnitConfig) it2.next();
            if (customUnitConfig.onNewMapSpawn.equals(customUnitConfig3.onNewMapSpawn)) {
                return customUnitConfig3;
            }
        }
        return null;
    }

    /* renamed from: A */
    public static void load() {
        Iterator it = BaseUnit.getGlobalUnitList().iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof CustomUnit) {
                CustomUnit customUnit = (CustomUnit) baseUnit;
                CustomUnitConfig customUnitConfig = customUnit.unitConfig;
                if (!d.contains(customUnitConfig)) {
                    CustomUnitConfig customUnitConfigA = a(customUnitConfig);
                    if (customUnitConfigA == null) {
                        customUnitConfigA = instance;
                    }
                    if (customUnitConfigA != null) {
                        customUnit.a(customUnitConfigA, false, true);
                    }
                }
            }
        }
    }

    public Texture[] a(Texture texture, com.corrodinggames.rts.game.o oVar) {
        boolean z = false;
        if ((this.modInfo != null || this.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicOrTags) && !GameEngine.getInstance().settingsEngine.isModLazyLoadDisabled) {
            z = true;
        }
        if ((this.canBeBuiltByAndTagsAndLogic && this.canBeBuiltByAndTagsOrLogic) || this.canBeBuiltByOrTagsOrLogicOrTags) {
            z = true;
        }
        Texture[] textureArrCompareToNew = PlayerTeam.compareToNew(texture, oVar, z);
        for (int i = 0; i < textureArrCompareToNew.length; i++) {
            if (z && this.modInfo != null && this.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicOrTags && i == 1) {
                textureArrCompareToNew[i].w();
            }
        }
        CustomUnitConfigParser.a_texture_array(textureArrCompareToNew);
        return textureArrCompareToNew;
    }

    public Texture a(IniFile iniFile, String str, String str2) {
        return a(iniFile, str, str2, this.turretMultiTargeting);
    }

    public Texture a(IniFile iniFile, String str, String str2, boolean z) {
        return a(this.generation_free_in_sandbox, iniFile.getString(str, str2, (String) null), z, str, str2);
    }

    public Texture a(String str, String str2, boolean z, String str3, String str4) {
        return CustomUnitConfigParser.a(str, str2, z, this, str3, str4);
    }

    public static UnitType m(String str) {
        for (UnitType unitType : f.keySet()) {
            if (unitType.getUnitTypeDescriptionShort().equals(str)) {
                return (UnitType) f.get(unitType);
            }
        }
        return null;
    }

    public static UnitType c(UnitType unitType) {
        return (UnitType) f.get(unitType);
    }

    public static CustomUnitConfig n(String str) {
        Iterator it = d.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) it.next();
            if (str.equals(customUnitConfig.onNewMapSpawn)) {
                return customUnitConfig;
            }
        }
        Iterator it2 = d.iterator();
        while (it2.hasNext()) {
            CustomUnitConfig customUnitConfig2 = (CustomUnitConfig) it2.next();
            if (customUnitConfig2.autoTriggerAction.contains(str)) {
                return customUnitConfig2;
            }
        }
        return null;
    }

    public static String E() {
        String str = VariableScope.nullOrMissingString;
        Iterator it = d.iterator();
        while (it.hasNext()) {
            str = str + ((CustomUnitConfig) it.next()).onNewMapSpawn + ", ";
        }
        Iterator it2 = d.iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((CustomUnitConfig) it2.next()).autoTriggerAction.iterator();
            while (it3.hasNext()) {
                str = str + ((String) it3.next()) + ", ";
            }
        }
        return str;
    }

    public static CustomUnit a(boolean z, CustomUnitConfig customUnitConfig) {
        return new CustomUnit(z, customUnitConfig);
    }

    public void o(String str) {
        if (com.corrodinggames.rts.gameFramework.utility.ag.i(str)) {
            return;
        }
        this.k.add(new FileWatcher(str));
    }

    public void p(String str) {
        CustomUnitConfigParser.a(getUnitTypeDescriptionShort(), new bo(str), this);
    }

    public void q(String str) {
        String str2 = "Warning (on " + b() + "): " + str;
        GameEngine.getScaledValue(str2);
        this.f91gt.add(str);
        if (this.modInfo == null) {
            GameEngine.getInstance().runOnMainThread(str2, 1);
            if (GameEngine.isNetworkServerStatic2) {
                GameEngine.logInfo("Crashing on allowed unit warning because automated testing is active");
                throw new RuntimeException(str2);
            }
        }
    }

    public void r(String str) {
        String str2 = "Warning (on " + b() + "): " + str;
        GameEngine.getScaledValue(str2);
        this.f91gt.add(str);
        if (this.modInfo == null) {
            GameEngine.getInstance().runOnMainThread(str2, 1);
            if (GameEngine.isNetworkServerStatic2) {
                GameEngine.logInfo("Crashing on allowed unit warning because automated testing is active");
                throw new RuntimeException(str2);
            }
            return;
        }
        this.modInfo.addWarning(str2);
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: z */
    public Texture getUnitIconTexture() {
        return this.energyNeedsToRechargeToFull;
    }

    public static void F() {
        GameEngine gameEngine = GameEngine.getInstance();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) it.next();
            ad adVar = customUnitConfig.teamColors;
            if (adVar != null) {
                if (adVar == ad.emptyResourcePools_asNeutral || adVar == ad.emptyOrOccupiedResourcePools_asNeutral) {
                    Iterator it2 = gameEngine.tileMap.unitObjects.iterator();
                    while (it2.hasNext()) {
                        Point point = (Point) it2.next();
                        BaseUnit baseUnitCreateUnitInstance = customUnitConfig.createUnitInstance();
                        baseUnitCreateUnitInstance.setUnitTeam(PlayerTeam.TEAM_ALL);
                        gameEngine.tileMap.setCursorTileIndexFromTileIndex(point.worldX, point.worldY);
                        baseUnitCreateUnitInstance.posX = gameEngine.tileMap.cursorTileX;
                        baseUnitCreateUnitInstance.posY = gameEngine.tileMap.cursorTileY;
                        baseUnitCreateUnitInstance.posX += baseUnitCreateUnitInstance.getUnitAIState();
                        baseUnitCreateUnitInstance.posY += baseUnitCreateUnitInstance.getUnitAIPathfindStatus();
                        if (adVar == ad.emptyResourcePools_asNeutral && (baseUnitCreateUnitInstance instanceof UnitEntity) && ((UnitEntity) baseUnitCreateUnitInstance).a((BaseUnit) null, (PlayerTeam) null)) {
                            baseUnitCreateUnitInstance.getUnitAICondition();
                        } else {
                            PlayerTeam.c(baseUnitCreateUnitInstance);
                        }
                    }
                } else if (adVar == ad.mapCenter_asNeutral || adVar == ad.mapCenter_eachActiveTeam) {
                    if (adVar == ad.mapCenter_asNeutral) {
                        BaseUnit baseUnitCreateUnitInstance2 = customUnitConfig.createUnitInstance();
                        baseUnitCreateUnitInstance2.setUnitTeam(PlayerTeam.TEAM_ALL);
                        gameEngine.tileMap.exportTmxToFile(gameEngine.tileMap.getWorldWidth() / 2.0f, gameEngine.tileMap.getWorldHeight() / 2.0f);
                        baseUnitCreateUnitInstance2.posX = gameEngine.tileMap.cursorTileX;
                        baseUnitCreateUnitInstance2.posY = gameEngine.tileMap.cursorTileY;
                        baseUnitCreateUnitInstance2.posX += baseUnitCreateUnitInstance2.getUnitAIState();
                        baseUnitCreateUnitInstance2.posY += baseUnitCreateUnitInstance2.getUnitAIPathfindStatus();
                        PlayerTeam.c(baseUnitCreateUnitInstance2);
                    }
                    if (adVar == ad.mapCenter_eachActiveTeam) {
                        Iterator it3 = PlayerTeam.addEnergy().iterator();
                        while (it3.hasNext()) {
                            PlayerTeam playerTeam = (PlayerTeam) it3.next();
                            if (playerTeam.addUnitToTeam(true, false) > 0) {
                                BaseUnit baseUnitCreateUnitInstance3 = customUnitConfig.createUnitInstance();
                                baseUnitCreateUnitInstance3.setUnitTeam(playerTeam);
                                gameEngine.tileMap.exportTmxToFile(gameEngine.tileMap.getWorldWidth() / 2.0f, gameEngine.tileMap.getWorldHeight() / 2.0f);
                                baseUnitCreateUnitInstance3.posX = gameEngine.tileMap.cursorTileX;
                                baseUnitCreateUnitInstance3.posY = gameEngine.tileMap.cursorTileY;
                                baseUnitCreateUnitInstance3.posX += baseUnitCreateUnitInstance3.getUnitAIState();
                                baseUnitCreateUnitInstance3.posY += baseUnitCreateUnitInstance3.getUnitAIPathfindStatus();
                                PlayerTeam.c(baseUnitCreateUnitInstance3);
                            }
                        }
                    }
                } else if (adVar == ad.spawnPoint_eachActiveTeam) {
                    Iterator it4 = PlayerTeam.addEnergy().iterator();
                    while (it4.hasNext()) {
                        PlayerTeam playerTeam2 = (PlayerTeam) it4.next();
                        if (playerTeam2.addUnitToTeam(true, false) > 0) {
                            PointF pointF = new PointF();
                            com.corrodinggames.rts.gameFramework.utility.y.a(playerTeam2, pointF);
                            BaseUnit baseUnitCreateUnitInstance4 = customUnitConfig.createUnitInstance();
                            baseUnitCreateUnitInstance4.setUnitTeam(playerTeam2);
                            gameEngine.tileMap.exportTmxToFile(pointF.a, pointF.b);
                            baseUnitCreateUnitInstance4.posX = gameEngine.tileMap.cursorTileX;
                            baseUnitCreateUnitInstance4.posY = gameEngine.tileMap.cursorTileY;
                            baseUnitCreateUnitInstance4.posX += baseUnitCreateUnitInstance4.getUnitAIState();
                            baseUnitCreateUnitInstance4.posY += baseUnitCreateUnitInstance4.getUnitAIPathfindStatus();
                            PlayerTeam.c(baseUnitCreateUnitInstance4);
                        }
                    }
                } else {
                    GameEngine.getScaledValue("onNewMapSpawn unhandled: " + customUnitConfig.teamColors);
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitType
    /* renamed from: a */
    public int getUnitProperty(BaseUnit baseUnit) {
        int i = 0;
        if (this.transportUnitsUnloadLeft > 0.0f) {
            return (int) this.transportUnitsUnloadLeft;
        }
        if (this.transportUnitsCanLoadUnitWithTags && this.isBuildingUnit && baseUnit.getRepairRange() < 20) {
            i = 0 + 17;
        }
        return i;
    }

    public void a(String str, int i, String str2, String str3) {
        if (this.modInfo == null || this.modInfo.customUnitCount >= i || !this.modInfo.dataRefreshed) {
            return;
        }
        if (this.modInfo.minVersion == null) {
            throw new bo("[" + str2 + "] minVersion of " + str + " is required to be set in mod-info.txt at the root of this mod to use " + str3);
        }
        try {
            ModManager.checkVersion(str, this.modInfo.minVersion);
            this.modInfo.customUnitCount = i;
        } catch (bo e2) {
            throw new bo("[" + str2 + "]" + str3 + " " + e2.getMessage() + " to be set as minVersion in mod-info.txt");
        }
    }

    public static UnitType s(String str) {
        return a(str, true);
    }

    public static UnitType a(String str, boolean z) {
        UnitType unitTypeByNameWithBoolean = UnitTypeEnum.getUnitTypeByNameWithBoolean(str, z);
        if (unitTypeByNameWithBoolean == UnitTypeEnum.editorOrBuilder) {
            return UnitTypeEnum.builder;
        }
        return unitTypeByNameWithBoolean;
    }
}
