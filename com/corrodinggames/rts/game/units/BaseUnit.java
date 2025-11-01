package com.corrodinggames.rts.game.units;

import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.map.MapLoadException;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.b.AirUnit;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.BaseBuilding;
import com.corrodinggames.rts.game.units.d.LaserDefense;
import com.corrodinggames.rts.game.units.d.RepairBay;
import com.corrodinggames.rts.game.units.e.BuilderUnit;
import com.corrodinggames.rts.game.units.e.LandUnit;
import com.corrodinggames.rts.game.units.h.WaterUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.SizedObject;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.d.BuildPreview;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectEmitter;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.d.EffectType;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.UnitList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.am */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/am.class */
public abstract class BaseUnit extends SizedObject {
    public float br;
    public int bs;

    /* renamed from: bt */
    public BaseUnit unitTarget1;

    /* renamed from: bu */
    public BaseUnit unitTarget2;

    /* renamed from: bv */
    public BaseUnit unitTarget3;

    /* renamed from: bw */
    public VariableScope unitVariables;

    /* renamed from: bx */
    public com.corrodinggames.rts.game.units.custom.d.b unitData1;

    /* renamed from: by */
    public com.corrodinggames.rts.game.units.custom.d.b unitData2;

    /* renamed from: bz */
    public int unitFlags1;

    /* renamed from: bA */
    public int unitFlags2;

    /* renamed from: bB */
    public int unitFlags3;

    /* renamed from: bC */
    public int unitFlags4;

    /* renamed from: bD */
    public boolean isVisible;
    public static final UnitList bE = new UnitList();
    private static final com.corrodinggames.rts.gameFramework.utility.o a = new com.corrodinggames.rts.gameFramework.utility.o();
    public static HashMap bF = new HashMap();
    public static HashMap bG = new HashMap();
    public static HashMap bH = new HashMap();
    public static final Paint bI = new com.corrodinggames.rts.gameFramework.m.ag();
    public static final Paint bJ;
    static final LightingColorFilter bK;

    /* renamed from: bL */
    public boolean isHighlighted;

    /* renamed from: bM */
    public boolean isActive;

    /* renamed from: bN */
    public boolean isAIUnit;

    /* renamed from: bO */
    public boolean isSelectable;

    /* renamed from: bP */
    public boolean isTargetable;

    /* renamed from: bQ */
    public BaseUnit targetUnit;

    /* renamed from: bR */
    public BaseUnit attackTargetUnit;
    public float bS;

    /* renamed from: bT */
    public boolean isAttacking;

    /* renamed from: bU */
    public int attackCooldown;

    /* renamed from: bV */
    public boolean isDestroyed;

    /* renamed from: bW */
    public long unitCreationTime;

    /* renamed from: bX */
    public PlayerTeam team;

    /* renamed from: bY */
    public boolean isHidden;

    /* renamed from: bZ */
    public float worldX;

    /* renamed from: ca */
    public float worldY;

    /* renamed from: cb */
    public boolean isMoving;

    /* renamed from: cc */
    public float velocityX;

    /* renamed from: cd */
    public float velocityY;

    /* renamed from: ce */
    public float direction;

    /* renamed from: cf */
    public float rotation;

    /* renamed from: cg */
    public float rotationSpeed;

    /* renamed from: ch */
    public float targetRotation;

    /* renamed from: ci */
    public boolean isRotating;

    /* renamed from: cj */
    public float speed;

    /* renamed from: ck */
    public float maxSpeed;

    /* renamed from: cl */
    public float acceleration;

    /* renamed from: cm */
    public float deceleration;

    /* renamed from: cn */
    public float movementAngle;

    /* renamed from: co */
    public boolean isUnitStunned;

    /* renamed from: cp */
    public boolean isUnitParalyzed;

    /* renamed from: cq */
    public boolean isUnitInvulnerable;

    /* renamed from: cr */
    public boolean isUnitUntargetable;

    /* renamed from: cs */
    public boolean isUnitDisabled;

    /* renamed from: ct */
    public boolean isUnitCapturable;

    /* renamed from: cu */
    public float currentHealth;

    /* renamed from: cv */
    public float maxHealth;

    /* renamed from: cw */
    public float unitArmor;

    /* renamed from: cx */
    public float shield;

    /* renamed from: cy */
    public float unitShieldMax;

    /* renamed from: cz */
    public float energy;

    /* renamed from: cA */
    public float unitEnergyMax;
    public float cB;
    public float cC;

    /* renamed from: cD */
    public float unitDefenseMultiplier;

    /* renamed from: cE */
    public int unitLevel;

    /* renamed from: cF */
    public int unitExperience;

    /* renamed from: cG */
    public boolean isSelected;

    /* renamed from: cH */
    public int lastSelectedTick;

    /* renamed from: cI */
    public boolean isUnitBuilt;

    /* renamed from: cJ */
    public float unitBuildProgress;

    /* renamed from: cK */
    public boolean isRepairing;

    /* renamed from: cL */
    public UnitMovementData[] movementLevels;

    /* renamed from: cM */
    public boolean isUnitTransporting;

    /* renamed from: cN */
    public BaseUnit unitTransportTarget;

    /* renamed from: cO */
    public UnitEntity parentEntity;

    /* renamed from: cP */
    public com.corrodinggames.rts.game.units.custom.b.n attachmentData;

    /* renamed from: cQ */
    public int unitTransportCapacity;

    /* renamed from: cR */
    public boolean isUnitFull;

    /* renamed from: cS */
    public int unitCargoCount;

    /* renamed from: cT */
    public int unitCargoMax;

    /* renamed from: cU */
    public int unitCargoType;

    /* renamed from: cV */
    public float unitCargoMass;
    public static final Paint cW;
    public static final Paint cX;
    public static final Paint cY;
    public static final Paint cZ;
    public static final Paint da;
    public static final Paint db;
    public static final Paint dc;
    public static final Paint dd;
    public static final Paint de;
    public static final Paint df;
    public static final Paint dg;
    public static final Paint dh;
    public static final Paint di;
    public static final Paint dj;
    public static final Paint dk;

    /* renamed from: dl */
    public int unitAnimationFrame;

    /* renamed from: dm */
    public int unitAnimationSpeed;

    /* renamed from: dn */
    public int unitAnimationType;

    /* renamed from: do */
    public float unitAnimationOffset;

    /* renamed from: dp */
    public float unitAnimationScale;

    /* renamed from: dq */
    public float unitAnimationRotation;
    static final RectF dr;
    static Paint ds;
    static Paint dt;
    public static final RectF du;
    public static final Rect dv;
    static final Rect dw;
    static final ArrayList dx;
    static ArrayList dy;

    /* renamed from: dz */
    public UnitType unitType;
    static final RectF dA;
    static final RectF dB;
    static final Rect dC;
    static final PointF dD;
    static final PointF dE;

    /* renamed from: dF */
    UnitEffectData[] unitEffects;
    static final PointF dG;

    /* renamed from: dH */
    com.corrodinggames.rts.game.units.custom.e.f unitCustomEffects;

    /* renamed from: dI */
    public com.corrodinggames.rts.game.units.custom.c.c unitCustomComponents;

    /* renamed from: dJ */
    com.corrodinggames.rts.game.units.custom.d.b unitCustomData;

    /* renamed from: h */
    public abstract UnitMovementType getAirUnitMovementType();

    /* renamed from: i */
    public abstract boolean isBuildingSelectable();

    /* renamed from: Q */
    public abstract boolean hasBuildingAttackRange();

    /* renamed from: aj */
    public abstract boolean canUnitAttack();

    /* renamed from: ak */
    public abstract boolean canMove();

    /* renamed from: s_ */
    public abstract boolean isBuilding();

    public abstract UnitType r();

    /* renamed from: l */
    public abstract boolean canAttack();

    @Override // com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) {
        gameOutputStream.writeBoolean(this.isActive);
        gameOutputStream.writeUnitIdOrNullBaseUnit(this.targetUnit);
        gameOutputStream.writeUnitIdOrNullBaseUnit(this.attackTargetUnit);
        gameOutputStream.writeFloat(this.bS);
        gameOutputStream.writeBoolean(this.isAttacking);
        gameOutputStream.writeBoolean(this.isDestroyed);
        gameOutputStream.writeLong(this.unitCreationTime);
        gameOutputStream.writeTeamIdByte(this.team);
        gameOutputStream.writeFloat(this.worldX);
        gameOutputStream.writeFloat(this.worldY);
        gameOutputStream.writeFloat(this.velocityX);
        gameOutputStream.writeFloat(this.velocityY);
        gameOutputStream.writeFloat(this.rotation);
        gameOutputStream.writeFloat(this.rotationSpeed);
        gameOutputStream.writeFloat(this.speed);
        gameOutputStream.writeFloat(this.maxSpeed);
        gameOutputStream.writeFloat(this.acceleration);
        gameOutputStream.writeFloat(this.deceleration);
        gameOutputStream.writeBoolean(this.isUnitParalyzed);
        gameOutputStream.writeBoolean(this.isUnitDisabled);
        gameOutputStream.writeFloat(this.currentHealth);
        gameOutputStream.writeFloat(this.maxHealth);
        gameOutputStream.writeBoolean(this.isRepairing);
        gameOutputStream.writeFloat(this.movementLevels[0].targetX);
        gameOutputStream.writeFloat(this.movementLevels[0].velocityY);
        gameOutputStream.writeUnitIdOrNullBaseUnit(this.unitTransportTarget);
        gameOutputStream.writeByte(26);
        gameOutputStream.writeInt(this.unitCargoType);
        gameOutputStream.writeFloat(this.unitCargoMass);
        gameOutputStream.writeFloat(this.direction);
        gameOutputStream.writeFloat(this.targetRotation);
        int techLevel = getTechLevel();
        gameOutputStream.writeInt(techLevel);
        for (int i = 0; i < techLevel; i++) {
            UnitMovementData unitMovementData = this.movementLevels[i];
            gameOutputStream.writeFloat(unitMovementData.targetX);
            gameOutputStream.writeFloat(unitMovementData.velocityX);
            gameOutputStream.writeFloat(unitMovementData.velocityY);
            gameOutputStream.writeFloat(unitMovementData.rotation);
            gameOutputStream.writeFloat(unitMovementData.speed);
            gameOutputStream.writeFloat(unitMovementData.h);
            gameOutputStream.writeFloat(unitMovementData.i);
            BaseUnit baseUnit = unitMovementData.targetUnit;
            if (baseUnit != null && baseUnit.isDestroyed) {
                baseUnit = null;
            }
            gameOutputStream.writeUnitIdOrNullBaseUnit(baseUnit);
            gameOutputStream.writeBoolean(this.isUnitTransporting);
        }
        gameOutputStream.writeInt(this.bs);
        gameOutputStream.writeFloat(this.shield);
        gameOutputStream.writeFloat(this.unitShieldMax);
        gameOutputStream.writeFloat(this.energy);
        gameOutputStream.writeFloat(this.unitEnergyMax);
        gameOutputStream.writeBoolean(this.isUnitInvulnerable);
        gameOutputStream.writeBoolean(this.isUnitUntargetable);
        gameOutputStream.writeBoolean(this.isUnitCapturable);
        gameOutputStream.writeBoolean(this.isAIUnit);
        gameOutputStream.writeFloat(this.cB);
        gameOutputStream.writeBoolean(this.isRotating);
        gameOutputStream.writeBoolean(this.unitEffects != null);
        if (this.unitEffects != null) {
            gameOutputStream.writeInt(this.unitEffects.length);
            for (int i2 = 0; i2 < this.unitEffects.length; i2++) {
                UnitEffectData unitEffectData = this.unitEffects[i2];
                gameOutputStream.writeBoolean(unitEffectData.a);
                gameOutputStream.writeInt(unitEffectData.b);
            }
        }
        gameOutputStream.writeFloat(this.unitArmor);
        gameOutputStream.writeUnitIdIfAlive(this.unitTarget1);
        gameOutputStream.writeInt(this.unitLevel);
        gameOutputStream.writeInt(this.unitExperience);
        gameOutputStream.writeInt(this.unitFlags1);
        gameOutputStream.writeInt(this.unitFlags2);
        gameOutputStream.writeInt(this.unitFlags3);
        gameOutputStream.writeInt(this.unitFlags4);
        gameOutputStream.writeBoolean(this.isSelectable);
        gameOutputStream.writeBoolean(this.isTargetable);
        this.unitCustomEffects.a(gameOutputStream);
        this.unitCustomComponents.a(gameOutputStream);
        gameOutputStream.writeUnitIdIfAlive((BaseUnit) this.parentEntity);
        short sA = -1;
        if (this.parentEntity != null && this.attachmentData != null) {
            sA = this.attachmentData.a();
        }
        gameOutputStream.writeShort(sA);
        gameOutputStream.writeInt(this.unitTransportCapacity);
        VariableScope.writeOutUnitOrPlaceholder(gameOutputStream, this.unitTarget2);
        VariableScope.writeOutUnitOrPlaceholder(gameOutputStream, this.unitTarget3);
        VariableScope.writeOut(gameOutputStream, this.unitVariables);
        com.corrodinggames.rts.game.units.custom.d.b.a(gameOutputStream, this.unitData1);
        com.corrodinggames.rts.game.units.custom.d.b.a(gameOutputStream, this.unitData2);
        gameOutputStream.writeFloat(this.movementAngle);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) throws IOException {
        com.corrodinggames.rts.game.units.custom.b.n nVarA;
        this.isActive = gameInputStream.readBoolean();
        this.targetUnit = gameInputStream.readBaseUnit();
        this.attackTargetUnit = gameInputStream.readBaseUnit();
        this.bS = gameInputStream.readFloat();
        this.isAttacking = gameInputStream.readBoolean();
        this.isDestroyed = gameInputStream.readBoolean();
        this.unitCreationTime = gameInputStream.readLong();
        setUnitTeam(gameInputStream.readRequiredPlayerTeam());
        this.worldX = gameInputStream.readFloat();
        this.worldY = gameInputStream.readFloat();
        this.velocityX = gameInputStream.readFloat();
        this.velocityY = gameInputStream.readFloat();
        this.rotation = gameInputStream.readFloat();
        this.rotationSpeed = gameInputStream.readFloat();
        gameInputStream.readFloat();
        gameInputStream.readFloat();
        this.acceleration = gameInputStream.readFloat();
        this.deceleration = gameInputStream.readFloat();
        this.isUnitParalyzed = gameInputStream.readBoolean();
        this.isUnitDisabled = gameInputStream.readBoolean();
        o(gameInputStream.readFloat());
        this.maxHealth = gameInputStream.readFloat();
        this.isRepairing = gameInputStream.readBoolean();
        this.movementLevels[0].targetX = gameInputStream.readFloat();
        this.movementLevels[0].velocityY = gameInputStream.readFloat();
        this.unitTransportTarget = gameInputStream.readBaseUnit();
        byte b = gameInputStream.readByte();
        if (b >= 1) {
            this.unitCargoType = gameInputStream.readInt();
            this.unitCargoMass = gameInputStream.readFloat();
        }
        if (b >= 2) {
            this.direction = gameInputStream.readFloat();
            this.targetRotation = gameInputStream.readFloat();
            int i = gameInputStream.readInt();
            setUnitLevel(i);
            for (int i2 = 0; i2 < i; i2++) {
                UnitMovementData unitMovementData = this.movementLevels[i2];
                unitMovementData.targetX = gameInputStream.readFloat();
                unitMovementData.velocityX = gameInputStream.readFloat();
                unitMovementData.velocityY = gameInputStream.readFloat();
                unitMovementData.rotation = gameInputStream.readFloat();
                unitMovementData.speed = gameInputStream.readFloat();
                if (b >= 8) {
                    unitMovementData.h = gameInputStream.readFloat();
                    unitMovementData.i = gameInputStream.readFloat();
                    unitMovementData.targetUnit = gameInputStream.readBaseUnit();
                }
                if (b >= 12) {
                    this.isUnitTransporting = gameInputStream.readBoolean();
                }
            }
        }
        if (b >= 3) {
            this.bs = gameInputStream.readInt();
        }
        if (b >= 4) {
            this.shield = gameInputStream.readFloat();
            this.unitShieldMax = gameInputStream.readFloat();
            this.energy = gameInputStream.readFloat();
            this.unitEnergyMax = gameInputStream.readFloat();
        }
        if (b >= 5) {
            this.isUnitInvulnerable = gameInputStream.readBoolean();
            this.isUnitUntargetable = gameInputStream.readBoolean();
        }
        if (b >= 6) {
            this.isUnitCapturable = gameInputStream.readBoolean();
        }
        if (b >= 7) {
            this.isAIUnit = gameInputStream.readBoolean();
        }
        if (b >= 9) {
            this.cB = gameInputStream.readFloat();
        }
        if (b >= 10) {
            this.isRotating = gameInputStream.readBoolean();
        }
        if (b >= 11 && gameInputStream.readBoolean()) {
            this.unitEffects = new UnitEffectData[gameInputStream.readInt()];
            for (int i3 = 0; i3 < this.unitEffects.length; i3++) {
                this.unitEffects[i3] = new UnitEffectData();
                UnitEffectData unitEffectData = this.unitEffects[i3];
                unitEffectData.a = gameInputStream.readBoolean();
                unitEffectData.b = gameInputStream.readInt();
            }
        }
        if (b >= 13) {
            this.unitArmor = gameInputStream.readFloat();
        }
        if (b >= 14) {
            this.unitTarget1 = gameInputStream.readBaseUnit();
        }
        if (b >= 15) {
            this.unitLevel = gameInputStream.readInt();
            this.unitExperience = gameInputStream.readInt();
        }
        if (b >= 16) {
            this.unitFlags1 = gameInputStream.readInt();
            this.unitFlags2 = gameInputStream.readInt();
            this.unitFlags3 = gameInputStream.readInt();
        }
        if (b >= 17) {
            this.unitFlags4 = gameInputStream.readInt();
        }
        if (b >= 18) {
            this.isSelectable = gameInputStream.readBoolean();
            this.isTargetable = gameInputStream.readBoolean();
        }
        if (b >= 19) {
            this.unitCustomEffects.a(gameInputStream);
            this.unitCustomComponents.a(this, gameInputStream);
        }
        if (b >= 20) {
            UnitEntity unitEntity = gameInputStream.readUnitEntity();
            short shortValue = gameInputStream.readShortValue();
            if (shortValue != -1) {
                boolean z = false;
                if (unitEntity != null && (this instanceof UnitEntity) && (nVarA = unitEntity.a(shortValue)) != null && unitEntity.a((UnitEntity) this, nVarA)) {
                    z = true;
                }
                if (!z) {
                    getUnitAIConditionTime();
                }
            }
        }
        if (b >= 21) {
            this.unitTransportCapacity = gameInputStream.readInt();
        }
        if (b >= 22) {
            if (b < 24) {
                throw new IOException("extension >=22 but <24");
            }
            this.unitTarget2 = VariableScope.readInUnitOrPlaceholder(gameInputStream);
            this.unitTarget3 = VariableScope.readInUnitOrPlaceholder(gameInputStream);
        }
        if (b >= 23) {
            this.unitVariables = VariableScope.readIn(gameInputStream);
        }
        if (b >= 25) {
            this.unitData1 = com.corrodinggames.rts.game.units.custom.d.b.a(gameInputStream);
            this.unitData2 = com.corrodinggames.rts.game.units.custom.d.b.a(gameInputStream);
        }
        if (b >= 26) {
            this.movementAngle = gameInputStream.readFloat();
        }
        if (this.isDestroyed) {
            GameEngine gameEngine = GameEngine.getInstance();
            bE.remove(this);
            gameEngine.unitSpatialIndex.a(this);
        }
        super.readFromStream(gameInputStream);
    }

    /* renamed from: a */
    public static Texture getUnitTextureSize(Texture texture) {
        return attackUnit(texture, texture.m(), texture.l());
    }

    /* renamed from: a */
    public static Texture attackUnit(Texture texture, int i, int i2) {
        Texture textureA = texture.a(i, i2, false);
        texture.x();
        textureA.j();
        int iM = textureA.m();
        int iL = textureA.l();
        for (int i3 = 0; i3 < iM; i3++) {
            for (int i4 = 0; i4 < iL; i4++) {
                textureA.a(i3, i4, Color.a(Color.a(texture.a(i3, i4)), 0, 0, 0));
            }
        }
        textureA.p();
        textureA.s();
        texture.y();
        textureA.a("shadow:" + texture.a());
        textureA.n = true;
        return textureA;
    }

    static {
        bI.a(true);
        bI.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_8, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_8, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_8);
        bJ = new com.corrodinggames.rts.gameFramework.m.ag();
        bJ.a(true);
        bK = new LightingColorFilter(Color.a(255, 255, 255), Color.a(100, 100, 100));
        bJ.a(255, 255, 255, 255);
        bJ.a(bK);
        cW = new Paint();
        cX = new com.corrodinggames.rts.gameFramework.m.ag();
        cY = new com.corrodinggames.rts.gameFramework.m.ag();
        cZ = new com.corrodinggames.rts.gameFramework.m.ag();
        da = new com.corrodinggames.rts.gameFramework.m.ag();
        db = new com.corrodinggames.rts.gameFramework.m.ag();
        dc = new com.corrodinggames.rts.gameFramework.m.ag();
        dd = new Paint();
        de = new Paint();
        df = new Paint();
        dg = new com.corrodinggames.rts.gameFramework.m.ag();
        dh = new com.corrodinggames.rts.gameFramework.m.ag();
        di = new com.corrodinggames.rts.gameFramework.m.ag();
        dj = new com.corrodinggames.rts.gameFramework.m.ag();
        dk = new Paint();
        cW.a(Paint.Style.STROKE);
        cW.a(2.0f);
        setPosition(cW);
        cX.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 0, 255, 0);
        cX.a(Paint.Style.STROKE);
        cX.a(2.0f);
        takeDamage(cX, true);
        cY.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 0, 255, 0);
        cY.a(Paint.Style.STROKE);
        cY.a(2.0f);
        setPosition(cY);
        cZ.a(130, 0, 255, 0);
        cZ.a(Paint.Style.STROKE);
        cZ.a(2.0f);
        setPosition(cZ);
        dd.a(70, 0, 255, 0);
        dd.a(Paint.Style.STROKE);
        dd.a(1.0f);
        setPosition(dd);
        da.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 255, 0, 0);
        da.a(Paint.Style.STROKE);
        da.a(2.0f);
        setPosition(da);
        de.a(70, 255, 0, 0);
        de.a(Paint.Style.STROKE);
        de.a(1.0f);
        setPosition(de);
        dc.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 255, 255, 0);
        dc.a(Paint.Style.STROKE);
        dc.a(2.0f);
        setPosition(dc);
        df.a(70, 255, 255, 0);
        df.a(Paint.Style.STROKE);
        df.a(1.0f);
        setPosition(df);
        db.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 255, 255, 255);
        db.a(Paint.Style.STROKE);
        db.a(2.0f);
        setPosition(db);
        dg.a(90, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG);
        dg.a(Paint.Style.STROKE);
        dg.a(1.0f);
        setPosition(dg);
        dh.a(100, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG);
        dh.a(Paint.Style.STROKE);
        dh.a(2.0f);
        setPosition(dh);
        di.a(90, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, 0, 0);
        di.a(Paint.Style.STROKE);
        di.a(1.0f);
        setPosition(di);
        dj.a(Paint.Style.STROKE);
        dk.a(Paint.Style.STROKE);
        dr = new RectF();
        ds = new Paint();
        dt = new Paint();
        du = new RectF();
        dv = new Rect();
        dw = new Rect();
        dx = new ArrayList();
        dy = new ArrayList();
        dA = new RectF();
        dB = new RectF();
        dC = new Rect();
        dD = new PointF();
        dE = new PointF();
        dG = new PointF();
    }

    /* renamed from: bF */
    public static com.corrodinggames.rts.gameFramework.utility.o getGlobalUnitList() {
        a.a();
        return a;
    }

    public static void bG() {
        a.a();
    }

    /* renamed from: bH */
    public static void loadAllUnits() {
        LandUnit.loadTextures();
        BaseBuilding.dt();
        com.corrodinggames.rts.game.units.e.h.K();
        WaterUnit.loadTextures();
        AirUnit.loadAirUnitTextures();
        if (GameEngine.getInstance().isPaused()) {
            Iterator it = EnumSet.allOf(UnitTypeEnum.class).iterator();
            while (it.hasNext()) {
                ((UnitTypeEnum) it.next()).abstractMethodB();
            }
        } else {
            BuilderUnit.loadTextures();
            LaserDefense.initializeTextures();
            RepairBay.initializeTextures();
            Tree.b();
        }
        UnitTypeEnum.loadUnitTypeSounds();
    }

    /* renamed from: bI */
    public boolean isBuildingLocked() {
        return false;
    }

    /* renamed from: bJ */
    public boolean isSelectable() {
        return false;
    }

    public static HashMap bK() {
        HashMap map = new HashMap();
        if (GameEngine.getInstance().isPaused()) {
            Iterator it = EnumSet.allOf(UnitTypeEnum.class).iterator();
            while (it.hasNext()) {
                UnitTypeEnum unitTypeEnum = (UnitTypeEnum) it.next();
                BaseUnit baseUnitCreateUnitInstanceWithBoolean = unitTypeEnum.createUnitInstanceWithBoolean(true);
                baseUnitCreateUnitInstanceWithBoolean.renderUnit();
                baseUnitCreateUnitInstanceWithBoolean.setUnitTeam(PlayerTeam.TEAM_ALL);
                baseUnitCreateUnitInstanceWithBoolean.isUnitParalyzed = true;
                map.put(unitTypeEnum, baseUnitCreateUnitInstanceWithBoolean);
            }
        }
        Iterator it2 = CustomUnitConfig.d.iterator();
        while (it2.hasNext()) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) it2.next();
            BaseUnit baseUnitA = customUnitConfig.a(true);
            baseUnitA.renderUnit();
            baseUnitA.setUnitTeam(PlayerTeam.TEAM_ALL);
            baseUnitA.isUnitParalyzed = true;
            map.put(customUnitConfig, baseUnitA);
        }
        return map;
    }

    /* renamed from: bL */
    public static void getAttachmentCount() {
        bG = bK();
        bH = bK();
        bF = bK();
    }

    /* renamed from: a */
    public static BaseUnit findTurretPosition(UnitType unitType) {
        return (BaseUnit) bF.get(unitType);
    }

    /* renamed from: b */
    public static BaseUnit findAttackDamageSource(UnitType unitType) {
        return canAttack(unitType);
    }

    /* renamed from: c */
    public static BaseUnit canAttack(UnitType unitType) {
        BaseUnit baseUnit = (BaseUnit) bG.get(unitType);
        if (baseUnit == null) {
            if (CustomUnitConfig.instance == null) {
                GameEngine.logInfo("Could not find:" + unitType.getUnitTypeDescriptionShort() + " and missing place holder is null");
                return null;
            }
            baseUnit = (BaseUnit) bG.get(CustomUnitConfig.instance);
            if (baseUnit == null) {
                GameEngine.logInfo("name: " + CustomUnitConfig.instance.onNewMapSpawn);
                GameEngine.logInfo("contains:" + bG.containsKey(CustomUnitConfig.instance));
                Iterator it = bG.keySet().iterator();
                while (it.hasNext()) {
                    GameEngine.logInfo("has:" + ((UnitType) it.next()).getUnitTypeDescriptionShort());
                }
                GameEngine.logInfo("Could not find:" + unitType.getUnitTypeDescriptionShort() + " and missing place holder could not be found");
            }
        }
        return baseUnit;
    }

    /* renamed from: d */
    public static BaseUnit findCollisionSize(UnitType unitType) {
        BaseUnit baseUnit = (BaseUnit) bH.get(unitType);
        if (baseUnit == null) {
            baseUnit = (BaseUnit) bH.get(CustomUnitConfig.instance);
        }
        return baseUnit;
    }

    public static int bM() {
        int iBw = 0;
        if (GameEngine.getInstance().isPaused()) {
            Iterator it = EnumSet.allOf(UnitTypeEnum.class).iterator();
            while (it.hasNext()) {
                iBw = (iBw * 31) + findTurretPosition((UnitTypeEnum) it.next()).bw();
            }
        }
        return iBw;
    }

    protected BaseUnit(boolean z) {
        super(z);
        this.bs = -9999;
        this.unitTarget1 = null;
        this.unitTarget2 = null;
        this.unitTarget3 = null;
        this.unitFlags1 = -9999;
        this.unitFlags2 = -9999;
        this.unitFlags3 = -9999;
        this.isActive = false;
        this.isAIUnit = false;
        this.isSelectable = false;
        this.isTargetable = false;
        this.targetUnit = null;
        this.isAttacking = true;
        this.attackCooldown = 1;
        this.isDestroyed = false;
        this.unitCreationTime = 0L;
        this.worldX = 0.0f;
        this.worldY = 0.0f;
        this.isMoving = false;
        this.velocityX = 0.0f;
        this.velocityY = 0.0f;
        this.direction = 0.0f;
        this.rotation = 0.0f;
        this.deceleration = 1.0f;
        this.movementAngle = 1.0f;
        this.isUnitStunned = false;
        this.isUnitParalyzed = false;
        this.isUnitInvulnerable = false;
        this.isUnitUntargetable = false;
        this.isUnitDisabled = false;
        this.isUnitCapturable = false;
        this.lastSelectedTick = -9999;
        this.unitBuildProgress = 0.0f;
        this.isRepairing = true;
        this.unitTransportTarget = null;
        this.parentEntity = null;
        this.attachmentData = null;
        this.unitTransportCapacity = -9999;
        this.unitAnimationFrame = -1;
        this.unitAnimationSpeed = -1;
        this.unitAnimationType = -99;
        this.unitAnimationRotation = 70.0f;
        this.unitCustomEffects = new com.corrodinggames.rts.game.units.custom.e.f();
        this.unitCustomComponents = new com.corrodinggames.rts.game.units.custom.c.c();
        this.unitCustomData = null;
        bS();
        if (!z) {
            this.isHighlighted = true;
            bE.add(this);
            a.a(this);
        }
        this.unitFlags1 = GameEngine.getInstance().lastTick;
        this.unitType = r();
    }

    @Override // com.corrodinggames.rts.gameFramework.SizedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void renderUnit() {
        PlayerTeam.a(this);
        if (this.isHighlighted) {
            bE.remove(this);
            a.b(this);
        }
        GameEngine.getInstance().gameUI.deselectUnit(this);
        super.renderUnit();
    }

    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 3000.0f;
    }

    /* renamed from: s */
    public int updateTexture(BaseUnit baseUnit) {
        return 0;
    }

    /* renamed from: bO */
    public boolean isUnitStunned() {
        return false;
    }

    /* renamed from: bP */
    public boolean isUnitSilenced() {
        return false;
    }

    public float bQ() {
        return -1.0f;
    }

    final void bR() {
        int i = 1;
        if (isBuildingSelectable()) {
            i = 3;
        } else if (hasBuildingAttackRange()) {
            i = 2;
        }
        if (this.unitTransportTarget != null) {
            i = -1;
        }
        if (!this.isAttacking) {
            i = -1;
        }
        this.attackCooldown = i;
    }

    public void o(float f) {
        this.currentHealth = f;
    }

    public void bS() {
        setUnitLevel(1);
    }

    /* renamed from: O */
    public void setUnitLevel(int i) {
        int length;
        int techLevel = getTechLevel();
        if (techLevel < i) {
            techLevel = i;
        }
        if (this.movementLevels == null) {
            length = 0;
            this.movementLevels = new UnitMovementData[techLevel];
        } else if (this.movementLevels.length < techLevel) {
            length = this.movementLevels.length;
            this.movementLevels = (UnitMovementData[]) Arrays.copyOf(this.movementLevels, techLevel);
        } else {
            return;
        }
        for (int i2 = length; i2 < this.movementLevels.length; i2++) {
            this.movementLevels[i2] = new UnitMovementData();
        }
    }

    /* renamed from: a */
    public static void setPosition(Paint paint) {
        takeDamage(paint, false);
    }

    /* renamed from: a */
    public static void takeDamage(Paint paint, boolean z) {
        if (!GameEngine.isPCVersion() && z) {
            paint.a(0.0f);
        }
    }

    /* renamed from: d */
    public float getUnitArmorRating(boolean z) {
        return this.rotationSpeed + 90.0f;
    }

    /* renamed from: bT */
    public final boolean isAlive() {
        return this.unitTransportTarget == null && this.deceleration >= 1.0f;
    }

    public float x() {
        if (this.currentHealth < this.maxHealth) {
            return this.currentHealth / this.maxHealth;
        }
        return -1.0f;
    }

    /* renamed from: bU */
    public boolean isUnitInvulnerable() {
        return true;
    }

    /* renamed from: bV */
    public float getAcceleration() {
        if (this.deceleration < 1.0f) {
            if (this.parentEntity == null || this.parentEntity.deceleration >= 1.0f) {
                return this.deceleration;
            }
            return -1.0f;
        }
        return -1.0f;
    }

    /* renamed from: bW */
    public float getUnitTeamData() {
        return -1.0f;
    }

    /* renamed from: bX */
    public boolean isUnitAtPositionX() {
        return false;
    }

    /* renamed from: bY */
    public int getTransportedUnitsWeight() {
        return -1;
    }

    /* renamed from: bZ */
    public int getMaxTransportWeight() {
        return -1;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f, boolean z) {
        float f2;
        int iLongToIntArray;
        int iLongToIntArray2;
        int iLongToIntArray3;
        int iLongToIntArray4;
        if (this.isDestroyed || this.unitTransportTarget != null) {
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        float f3 = this.speed;
        if (z) {
            return;
        }
        boolean z2 = false;
        int transportedUnitsWeight = getTransportedUnitsWeight();
        if (getAcceleration() >= 0.0f) {
            z2 = true;
        }
        if (getUnitTeamData() >= 0.0f) {
            z2 = true;
        }
        if (this.isSelected || gameEngine.settingsEngine.shouldShowHp) {
            if (x() >= 0.0f) {
                z2 = true;
            }
            if (transportedUnitsWeight >= 0) {
                z2 = true;
            }
        }
        if (!z2) {
            return;
        }
        float f4 = this.posX - gameEngine.mapHeight;
        float f5 = (this.posY - gameEngine.worldWidth) - this.posZ;
        float f6 = f3 + 4.0f;
        int i = 4;
        float f7 = 2.0f * f3;
        if (this.isUnitStunned) {
            f2 = 1.0f;
        } else {
            f2 = gameEngine.cameraDragStartY;
        }
        if (f2 < 1.0f) {
            gameEngine.graphicsEngine2.k();
            gameEngine.restoreZoomTransform();
            f4 *= gameEngine.cameraDragStartY;
            f5 *= gameEngine.cameraDragStartY;
            f6 *= gameEngine.cameraDragStartY;
        }
        float f8 = 3.0f;
        if (this.isSelected || gameEngine.settingsEngine.shouldShowHp) {
            if (x() >= 0.0f) {
                boolean z3 = false;
                boolean z4 = false;
                com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
                if (nVarDn != null) {
                    z3 = nVarDn.p;
                    z4 = nVarDn.q;
                }
                if (!z4) {
                    if (gameEngine.playerTeam.c(this.team)) {
                        iLongToIntArray = Utility.longToIntArray(200, 183, 44, 44);
                        iLongToIntArray2 = Utility.longToIntArray(120, 255, 60, 60);
                    } else {
                        iLongToIntArray = Utility.longToIntArray(200, 0, 150, 0);
                        iLongToIntArray2 = Utility.longToIntArray(120, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 0);
                    }
                    Paint paintA = com.corrodinggames.rts.gameFramework.utility.y.a(iLongToIntArray, Paint.Style.FILL);
                    Paint paintA2 = com.corrodinggames.rts.gameFramework.utility.y.a(iLongToIntArray2, Paint.Style.STROKE);
                    int i2 = 4;
                    if (z3) {
                        i2 = 1;
                    }
                    dr.a(f4 - f3, f5 + f6, (f4 - f3) + (f7 * x()), f5 + f6 + i2);
                    gameEngine.graphicsEngine2.a(dr, paintA);
                    dr.a(f4 - f3, f5 + f6, (f4 - f3) + f7, f5 + f6 + i2);
                    gameEngine.graphicsEngine2.a(dr, paintA2);
                    if (this.cC != 0.0f && isUnitInvulnerable() && gameEngine.settingsEngine.shouldShowHpChanges) {
                        float fX = x();
                        float f9 = fX + ((-this.cC) / this.maxHealth);
                        if (f9 < 0.0f) {
                            f9 = 0.0f;
                        }
                        if (f9 >= 1.0f) {
                            f9 = 1.0f;
                        }
                        Paint paintA3 = com.corrodinggames.rts.gameFramework.utility.y.a(Utility.longToIntArray(100, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_RADIO_SERVICE, 208, 26), Paint.Style.FILL);
                        dr.a((f4 - f3) + (f7 * fX), f5 + f6, (f4 - f3) + (f7 * f9), f5 + f6 + i2);
                        gameEngine.graphicsEngine2.a(dr, paintA3);
                    }
                }
            }
            if (transportedUnitsWeight >= 0) {
                int maxTransportWeight = getMaxTransportWeight();
                float f10 = f7;
                if (maxTransportWeight > 10) {
                    f10 += 20.0f;
                }
                float f11 = f4 - (f10 / 2.0f);
                float f12 = (int) ((f10 / maxTransportWeight) + 0.5f);
                float f13 = f12 - 2.0f;
                for (int i3 = 1; i3 <= maxTransportWeight; i3++) {
                    float f14 = f11 + ((i3 - 1) * f12);
                    dr.a(f14, f5 + f6 + 3.0f, f14 + f13, f5 + f6 + 3.0f + 3.0f);
                    if (transportedUnitsWeight >= i3) {
                        gameEngine.graphicsEngine2.a(dr, com.corrodinggames.rts.gameFramework.utility.y.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 0, 0, 255, Paint.Style.FILL));
                    }
                    gameEngine.graphicsEngine2.a(dr, com.corrodinggames.rts.gameFramework.utility.y.a(110, 0, 0, 210, Paint.Style.STROKE));
                }
                f8 = 3.0f + 5.0f;
            }
        }
        if (getUnitTeamData() >= 0.0f) {
            int i4 = 2 + 1;
            boolean zIsUnitAtPositionX = isUnitAtPositionX();
            dr.a(f4 - f3, f5 + f6 + i4 + f8, (f4 - f3) + (f7 * getUnitTeamData()), f5 + f6 + i4 + 2 + f8);
            if (zIsUnitAtPositionX) {
                iLongToIntArray3 = Utility.longToIntArray(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_PROG_YELLOW, 103, 117, 119);
            } else {
                iLongToIntArray3 = Utility.longToIntArray(200, 23, 179, 207);
            }
            gameEngine.graphicsEngine2.a(dr, com.corrodinggames.rts.gameFramework.utility.y.a(iLongToIntArray3, Paint.Style.FILL));
            dr.a(f4 - f3, f5 + f6 + i4 + f8, (f4 - f3) + f7, f5 + f6 + i4 + 2 + f8);
            if (zIsUnitAtPositionX) {
                iLongToIntArray4 = Utility.longToIntArray(105, 123, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_AVR_INPUT, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_6);
            } else {
                iLongToIntArray4 = Utility.longToIntArray(120, 45, 211, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_NETWORK);
            }
            gameEngine.graphicsEngine2.a(dr, com.corrodinggames.rts.gameFramework.utility.y.a(iLongToIntArray4, Paint.Style.STROKE));
            f8 += 2;
            i = 4;
        }
        if (getAcceleration() >= 0.0f) {
            int i5 = i + 1;
            dr.a(f4 - f3, f5 + f6 + i5 + f8, (f4 - f3) + (f7 * getAcceleration()), f5 + f6 + i5 + i + f8);
            gameEngine.graphicsEngine2.a(dr, com.corrodinggames.rts.gameFramework.utility.y.a(200, 0, 0, 150, Paint.Style.FILL));
            dr.a(f4 - f3, f5 + f6 + i5 + f8, (f4 - f3) + f7, f5 + f6 + i5 + i + f8);
            gameEngine.graphicsEngine2.a(dr, com.corrodinggames.rts.gameFramework.utility.y.a(120, 0, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, Paint.Style.STROKE));
            float f15 = f8 + i;
        }
        if (f2 < 1.0f) {
            gameEngine.graphicsEngine2.l();
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    public void d(float f) {
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    public void p(float f) {
        if (!this.isDestroyed && this.unitTransportTarget == null && this.isSelected) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (this.team == gameEngine.playerTeam || gameEngine.gameUI.canControlUnit(this)) {
                if (gameEngine.settingsEngine.shouldShowUnitWaypoints && gameEngine.lastPinchDistance <= 40) {
                    gameEngine.lastPinchDistance++;
                    onQueueComplete();
                }
                getUnitAISettings();
            }
            if (com.corrodinggames.rts.gameFramework.utility.y.a(this)) {
                scanForNukes();
            }
        }
    }

    /* renamed from: ca */
    public void getUnitAISettings() {
    }

    /* renamed from: O */
    public void onQueueComplete() {
        GameEngine gameEngine = GameEngine.getInstance();
        UnitCommand unitCommand = null;
        UnitCommand unitCommand2 = null;
        if (this instanceof UnitEntity) {
            UnitEntity unitEntity = (UnitEntity) this;
            int iAv = unitEntity.av();
            float f = this.posX;
            float f2 = this.posY;
            for (int i = 0; i < iAv; i++) {
                UnitCommand unitCommandK = unitEntity.k(i);
                if (unitCommandK != null) {
                    if (GameEngine.isPCVersion()) {
                        ds.a(2.0f);
                    } else {
                        ds.a(0.0f);
                    }
                    if (unitCommandK.getCommandType() == UnitCommandType.attack) {
                        ds.b(Color.a(160, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 0, 0));
                    } else if (unitCommandK.getCommandType() == UnitCommandType.attackMove) {
                        ds.b(Color.a(160, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 0));
                    } else if (unitCommandK.getCommandType() == UnitCommandType.build || unitCommandK.getCommandType() == UnitCommandType.repair) {
                        ds.b(Color.a(160, 0, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT));
                    } else if (unitCommandK.getCommandType() == UnitCommandType.loadInto || unitCommandK.getCommandType() == UnitCommandType.loadUp) {
                        ds.b(Color.a(160, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT));
                    } else if (unitCommandK.getCommandType() == UnitCommandType.reclaim) {
                        ds.b(Color.a(160, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 0, 42));
                    } else if (unitCommandK.getCommandType() == UnitCommandType.guard || unitCommandK.getCommandType() == UnitCommandType.guardAt) {
                        ds.b(Color.a(160, 97, 20, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_LAST_CHANNEL));
                    } else if (unitCommandK.getCommandType() == UnitCommandType.patrol) {
                        ds.b(Color.a(160, 0, 210, 210));
                        if (unitCommand == null) {
                            unitCommand = unitCommandK;
                        } else {
                            unitCommand2 = unitCommandK;
                        }
                    } else {
                        ds.b(Color.a(160, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 0));
                    }
                    float targetX = unitCommandK.getTargetX();
                    float targetY = unitCommandK.getTargetY();
                    BaseUnit targetUnit = unitCommandK.getTargetUnit();
                    if (targetUnit != null && unitCommandK.isUnitTargetCommand() && !targetUnit.isBuildingLocked() && !targetUnit.d(gameEngine.playerTeam)) {
                        float angleBetweenPoints = Utility.getAngleBetweenPoints(f, f2, targetX, targetY);
                        targetX = f + (Utility.fastCos(angleBetweenPoints) * 400.0f);
                        targetY = f2 + (Utility.fastSin(angleBetweenPoints) * 400.0f);
                    }
                    gameEngine.graphicsEngine2.a(f - gameEngine.mapHeight, f2 - gameEngine.worldWidth, targetX - gameEngine.mapHeight, targetY - gameEngine.worldWidth, ds);
                    if (0 != 0) {
                        float fDistance = Utility.distance(f, f2, targetX, targetY);
                        float angleBetweenPoints2 = Utility.getAngleBetweenPoints(f, f2, targetX, targetY);
                        float f3 = gameEngine.gameUI.tooltipDelay * fDistance;
                        float fFastCos = f + (Utility.fastCos(angleBetweenPoints2) * f3);
                        float fFastSin = f2 + (Utility.fastSin(angleBetweenPoints2) * f3);
                        dr.a(fFastCos - 1.0f, fFastSin - 1.0f, fFastCos + 1.0f, fFastSin + 1.0f);
                        dr.a(-gameEngine.mapHeight, -gameEngine.worldWidth);
                        gameEngine.graphicsEngine2.a(dr, ds);
                    }
                    f = targetX;
                    f2 = targetY;
                }
            }
        }
        if (unitCommand != null && unitCommand2 != null && unitCommand != unitCommand2) {
            ds.b(Color.a(50, 0, 210, 210));
            UnitCommand unitCommand3 = unitCommand;
            gameEngine.graphicsEngine2.a(unitCommand2.getTargetX() - gameEngine.mapHeight, unitCommand2.getTargetY() - gameEngine.worldWidth, unitCommand3.getTargetX() - gameEngine.mapHeight, unitCommand3.getTargetY() - gameEngine.worldWidth, ds);
        }
    }

    /* renamed from: cb */
    public void scanForNukes() {
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        Paint paint;
        boolean z = false;
        if (this.unitBuildProgress != 0.0f) {
            this.unitBuildProgress = Utility.trim(this.unitBuildProgress, f);
            if (this.unitBuildProgress % 15.0f < 7.0f) {
                z = true;
            }
        }
        if (this.isSelected || z) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (dp()) {
                float f2 = this.posX - gameEngine.mapHeight;
                float f3 = (this.posY - gameEngine.worldWidth) - this.posZ;
                PlayerTeam playerTeam = gameEngine.playerTeam;
                if (playerTeam == this.team) {
                    if (this.maxSpeed < 8.0f) {
                        paint = cX;
                    } else {
                        paint = cY;
                    }
                } else if (playerTeam.c(this.team)) {
                    paint = da;
                } else if (this.team != null && gameEngine.replayEngine.j()) {
                    cW.b(PlayerTeam.i(this.team.teamColorId));
                    paint = cW;
                } else {
                    paint = dc;
                }
                if (z) {
                    paint = db;
                }
                if (isBuildingLocked()) {
                    if (paint == cY) {
                        paint = cZ;
                    }
                    Rect unitAIUpdateTime = getUnitAIUpdateTime();
                    if (unitAIUpdateTime != null) {
                        dr.a(unitAIUpdateTime);
                        dr.b *= gameEngine.tileMap.tileWorldSizeY;
                        dr.d *= gameEngine.tileMap.tileWorldSizeY;
                        dr.a *= gameEngine.tileMap.tileWorldSizeX;
                        dr.c *= gameEngine.tileMap.tileWorldSizeX;
                        float unitAIPathfindError = getUnitAIPathfindError();
                        dr.a(-(getUnitAIState() - gameEngine.tileMap.halfTileWorldSizeX), -(getUnitAIPathfindStatus() - gameEngine.tileMap.halfTileWorldSizeY));
                        Utility.grow(dr, unitAIPathfindError);
                        dr.a(f2, f3);
                        gameEngine.graphicsEngine2.a(dr.a - 11.0f, dr.b, dr.c + 11.0f, dr.b, paint);
                        gameEngine.graphicsEngine2.a(dr.a - 11.0f, dr.d, dr.c + 11.0f, dr.d, paint);
                        gameEngine.graphicsEngine2.a(dr.a, dr.b - 11.0f, dr.a, dr.d + 11.0f, paint);
                        gameEngine.graphicsEngine2.a(dr.c, dr.b - 11.0f, dr.c, dr.d + 11.0f, paint);
                        return;
                    }
                    return;
                }
                float unitSelectionFadeEffect = this.maxSpeed + gameEngine.gameUI.getUnitSelectionFadeEffect(this);
                if (gameEngine.handleNetworkPacket(f2, f3, unitSelectionFadeEffect)) {
                    gameEngine.graphicsEngine2.a(f2, f3, unitSelectionFadeEffect, paint);
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        return true;
    }

    /* renamed from: cc */
    public Rect getBuildingTargetRect() {
        return dw;
    }

    /* renamed from: cd */
    public Rect getBuildingVelocityRect() {
        return dw;
    }

    /* renamed from: ce */
    public Rect getUnitAIUpdateTime() {
        return getBuildingTargetRect();
    }

    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        return null;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: f */
    public boolean isUnitInRange(float f) {
        Paint paint;
        Texture airUnitIconTexture = getAirUnitIconTexture();
        if (airUnitIconTexture == null) {
            return false;
        }
        if (this.isDestroyed) {
            return true;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.graphicsEngine2.l();
        float f2 = (int) (this.posX - gameEngine.mapHeight);
        float f3 = (int) (this.posY - gameEngine.worldWidth);
        float f4 = f2 * gameEngine.cameraDragStartY;
        float f5 = f3 * gameEngine.cameraDragStartY;
        if (this.isSelected) {
            paint = bJ;
        } else {
            paint = bI;
        }
        gameEngine.graphicsEngine2.a(airUnitIconTexture, f4, f5, paint);
        gameEngine.graphicsEngine2.k();
        gameEngine.applyZoomTransform();
        return true;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public boolean searchForEnemyTargets(GameEngine gameEngine) {
        if (!gameEngine.cameraFollowSpeed.b(this.posX, this.posY) || this.unitTransportTarget != null) {
            return false;
        }
        if ((this.attachmentData != null && (this.attachmentData.I || this.attachmentData.C)) || !d(gameEngine.playerTeam)) {
            return false;
        }
        return true;
    }

    /* renamed from: c_ */
    public boolean isUnitCloaked() {
        return true;
    }

    /* renamed from: cf */
    public final boolean getWeight() {
        return d(GameEngine.getInstance().playerTeam);
    }

    public boolean d(PlayerTeam playerTeam) {
        TileMap tileMap = GameEngine.getInstance().tileMap;
        if ((this.team != playerTeam || this.parentEntity != null) && tileMap.fogEnabled && playerTeam.fogOfWarData != null) {
            tileMap.setCursorTileIndexFromWorldPoint(this.posX, this.posY);
            int i = tileMap.cursorTileX;
            int i2 = tileMap.cursorTileY;
            if (tileMap.isInBounds(i, i2) && playerTeam.fogOfWarData[i][i2] >= 5) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* renamed from: cg */
    public boolean getUnitAIPriority() {
        return true;
    }

    /* renamed from: f_ */
    public void updateBuildingLogic() {
        if (this.isDestroyed) {
            this.isAttacking = false;
        } else {
            this.isAttacking = true;
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        Effect effectCreateEffectInternal;
        if (this.isDestroyed) {
            return;
        }
        if (this.unitArmor > 0.0f) {
            if (this.unitArmor > this.maxHealth * 2.0f) {
                this.unitArmor = this.maxHealth * 2.0f;
            }
            this.unitArmor = Utility.trim(this.unitArmor, f);
        }
        if (this.currentHealth < this.maxHealth * 0.33f && this.posZ > -1.0f) {
            GameEngine gameEngine = GameEngine.getInstance();
            this.unitAnimationOffset += f;
            this.unitAnimationScale += f;
            this.unitAnimationRotation += f;
            if (this.unitAnimationOffset > 10.0f && this.unitAnimationScale < 300.0f && !dl()) {
                this.unitAnimationOffset = 0.0f;
                if (this.el && gameEngine.mouseScreenY && (effectCreateEffectInternal = gameEngine.effectManager.createEffectInternal(this.posX, this.posY, this.posZ, EffectType.custom, false, EffectQuality.verylow)) != null) {
                    EffectEmitter.b(effectCreateEffectInternal, true);
                    effectCreateEffectInternal.I = this.posX;
                    effectCreateEffectInternal.J = this.posY;
                    effectCreateEffectInternal.K = this.posZ;
                    effectCreateEffectInternal.P += Utility.randomFloatInRange(-0.1f, 0.1f) + this.velocityX;
                    effectCreateEffectInternal.Q += Utility.randomFloatInRange(-0.1f, 0.1f) + this.velocityY;
                    effectCreateEffectInternal.I += Utility.randomFloatInRange(-4.0f, 4.0f);
                    effectCreateEffectInternal.J += Utility.randomFloatInRange(-4.0f, 4.0f);
                }
            }
            if (this.unitAnimationRotation > 30.0f && this.unitAnimationScale < 600.0f && !dm()) {
                this.unitAnimationRotation = 0.0f;
                gameEngine.effectManager.setOnlyOnScreen();
                Effect effectCreateEffectInternal2 = gameEngine.effectManager.createEffectInternal(this.posX, this.posY, this.posZ, EffectType.custom, false, EffectQuality.verylow);
                if (effectCreateEffectInternal2 != null) {
                    EffectEmitter.a(effectCreateEffectInternal2, true);
                    effectCreateEffectInternal2.I = this.posX;
                    effectCreateEffectInternal2.J = this.posY;
                    effectCreateEffectInternal2.K = this.posZ;
                    effectCreateEffectInternal2.P += Utility.randomFloatInRange(-0.1f, 0.1f);
                    effectCreateEffectInternal2.Q += Utility.randomFloatInRange(-0.1f, 0.1f);
                    effectCreateEffectInternal2.I += Utility.randomFloatInRange(-4.0f, 4.0f);
                    effectCreateEffectInternal2.J += Utility.randomFloatInRange(-4.0f, 4.0f);
                }
            }
        } else if (this.unitAnimationScale != 0.0f) {
            this.unitAnimationScale = 0.0f;
        }
        if (this.cC != 0.0f) {
            this.cC = Utility.trim(this.cC, this.maxHealth * this.unitDefenseMultiplier * 0.005f * f);
            this.unitDefenseMultiplier += f + (0.2f * this.unitDefenseMultiplier * f);
            if (this.cC == 0.0f) {
                this.unitDefenseMultiplier = 0.0f;
            }
        }
        if (this.currentHealth <= 0.0f) {
            updateUnitAI();
        }
    }

    /* renamed from: b */
    public float calculateTurnSpeed(BaseUnit baseUnit, float f, Projectile projectile) {
        float f2 = f;
        float f3 = 1.0f;
        float f4 = 1.0f;
        float f5 = 1.0f;
        if (projectile != null) {
            f3 = projectile.ak;
            f4 = projectile.al;
            f5 = projectile.am;
        }
        if (this.shield < this.unitEnergyMax) {
            float f6 = f2 * f3;
            if (this.unitEnergyMax - this.shield > f6) {
                this.shield += f6;
                f2 -= f6 * f4;
            } else {
                this.shield = this.unitEnergyMax;
                f2 -= f6 * f4;
            }
        }
        if (f2 > 0.0f && this.currentHealth < this.maxHealth) {
            float f7 = f2 * f5;
            float f8 = this.maxHealth - this.currentHealth;
            if (f8 > f7) {
                o(this.currentHealth + f7);
                return 0.0f;
            }
            o(this.maxHealth);
            float f9 = f2 - f8;
            return 0.0f;
        }
        return 0.0f;
    }

    /* renamed from: J */
    public boolean mo192J() {
        return false;
    }

    /* renamed from: a */
    public float setTarget(BaseUnit baseUnit, float f, Projectile projectile) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.deceleration < 1.0f) {
            f *= 1.75f;
        }
        float f2 = 1.0f;
        float f3 = 1.0f;
        float f4 = 1.0f;
        if (projectile != null) {
            f2 = projectile.ak;
            f3 = projectile.al;
            f4 = projectile.am;
        }
        float f5 = f;
        float f6 = 0.0f;
        if (this.energy == 0.0f && this.shield > 0.0f) {
            float f7 = f5 * f2;
            if (this.shield < f7) {
                f5 -= this.shield * f3;
                f6 = 0.0f + this.shield;
                this.unitShieldMax += this.shield;
                this.shield = 0.0f;
            } else {
                this.shield -= f7;
                this.unitShieldMax += f7;
                f6 = 0.0f + f7;
                f5 -= f5 * f3;
            }
        }
        if (f5 > 0.0f) {
            float f8 = f5 * f4;
            if (this.currentHealth < f8) {
                f5 -= this.currentHealth;
                float f9 = f6 + this.currentHealth;
                o(0.0f);
                this.cC += this.currentHealth;
            } else {
                o(this.currentHealth - f8);
                float f10 = f6 + f8;
                f5 -= f8;
                this.cC -= f8;
            }
        }
        this.bs = gameEngine.lastTick;
        if (baseUnit != null) {
            this.unitTarget1 = baseUnit;
        } else {
            this.unitTarget1 = null;
        }
        updateUnitAI();
        return f5;
    }

    public BaseUnit q(float f) {
        if (GameEngine.getInstance().lastTick - (f * 1000.0f) < this.bs) {
            return this.unitTarget1;
        }
        return null;
    }

    /* renamed from: ch */
    public void updateUnitAI() {
        if (!this.isDestroyed && this.currentHealth <= 0.0f) {
            updateUnitAnimation();
        }
    }

    public void n() {
    }

    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine.getInstance().effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
        return false;
    }

    public void bt() {
    }

    /* renamed from: bu */
    public void updateUnitEffects() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.gameUI.deselectUnit(this);
        PlayerTeam.a(this);
        if (bE.remove(this)) {
        }
        this.isDestroyed = true;
        this.unitCreationTime = gameEngine.lastTick;
        if (this.currentHealth > 0.0f) {
            this.currentHealth = 0.0f;
        }
        if (this.movementLevels != null) {
            int techLevel = getTechLevel();
            for (int i = 0; i < techLevel; i++) {
                this.movementLevels[i].targetUnit = null;
            }
        }
        gameEngine.unitSpatialIndex.a(this);
    }

    /* renamed from: ci */
    public void getUnitAICondition() {
        updateUnitEffects();
        renderUnit();
        bt();
    }

    /* renamed from: cj */
    public void getUnitAIConditionTime() {
        this.currentHealth = -1.0f;
    }

    /* renamed from: bv */
    public void updateUnitAnimation() {
        updateUnitEffects();
        if (!destroyAirUnit()) {
            renderUnit();
        }
        bt();
    }

    /* renamed from: a */
    public boolean heal(RectF rectF) {
        if (this.posX + this.speed > rectF.a && this.posX - this.speed < rectF.c && this.posY + this.speed > rectF.b && this.posY - this.speed < rectF.d) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public final boolean checkAttackCooldown(float f, float f2, float f3) {
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, f, f2);
        float f4 = this.speed + f3;
        if (fDistanceSq < f4 * f4) {
            return true;
        }
        return false;
    }

    /* renamed from: t */
    public boolean setWidth(BaseUnit baseUnit) {
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY);
        float f = this.speed + baseUnit.speed;
        if (fDistanceSq < f * f) {
            return true;
        }
        return false;
    }

    /* renamed from: P */
    public final void setUnitSelected(int i) throws MapLoadException {
        PlayerTeam playerTeamK = PlayerTeam.k(i);
        if (playerTeamK == null) {
            throw new MapLoadException("Could not find team with id: " + i);
        }
        isSelectable(playerTeamK);
    }

    /* renamed from: e */
    public void isSelectable(PlayerTeam playerTeam) {
        if (this.team == playerTeam) {
            return;
        }
        if (playerTeam == null) {
            throw new RuntimeException("Could not set team to null");
        }
        if (this.team != null) {
            PlayerTeam.b(this);
            this.team.onUnitDestroyed(this);
        }
        setUnitTeam(playerTeam);
        PlayerTeam.c(this);
        if (playerTeam != PlayerTeam.TEAM_ALL) {
            c(false);
        }
    }

    /* renamed from: b */
    public void setUnitTeam(PlayerTeam playerTeam) {
        if (playerTeam == null) {
            throw new RuntimeException("Could not set team to null");
        }
        this.team = playerTeam;
    }

    /* renamed from: Q */
    public final void setTeam(int i) throws MapLoadException {
        this.team = PlayerTeam.k(i);
        if (this.team == null) {
            throw new MapLoadException("Could not find team with id: " + i);
        }
        setUnitTeam(this.team);
    }

    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return dx;
    }

    /* renamed from: V */
    public int getUnitMovementType() {
        return 1;
    }

    /* renamed from: a */
    public void performUnitAction(AbstractUnitAction abstractUnitAction, boolean z) {
    }

    public void a(AbstractUnitAction abstractUnitAction, boolean z, PointF pointF, BaseUnit baseUnit) {
        performUnitAction(abstractUnitAction, z);
    }

    /* renamed from: b */
    public void stopMoving(AbstractUnitAction abstractUnitAction, boolean z) {
    }

    public void a(AbstractUnitAction abstractUnitAction) {
    }

    /* renamed from: a */
    public AbstractUnitAction validateActionId(ActionId actionId) {
        ArrayList availableActions = getAvailableActions();
        int size = availableActions.size();
        for (int i = 0; i < size; i++) {
            AbstractUnitAction abstractUnitAction = (AbstractUnitAction) availableActions.get(i);
            if (abstractUnitAction.isAvailableForUnit(actionId)) {
                return abstractUnitAction;
            }
        }
        return null;
    }

    /* renamed from: ck */
    public boolean isUnitEnergyCost() {
        if (isBuildingLocked()) {
            return AbstractUnitAction.isMove(getUpgradeAction());
        }
        return false;
    }

    /* renamed from: cl */
    public boolean isUnitBuilding() {
        return false;
    }

    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    /* renamed from: cn */
    public float getUnitAIPathfindState() {
        return -1.0f;
    }

    /* renamed from: co */
    public boolean getUnitAIPathfindTarget() {
        return false;
    }

    /* renamed from: a */
    public void clearAndAddAction(ArrayList arrayList) {
        arrayList.clear();
    }

    /* renamed from: cp */
    public ActionId getUnitAIPathfindPath() {
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    /* renamed from: e */
    public AbstractUnitAction getUnitAction(UnitType unitType) {
        return null;
    }

    /* renamed from: cq */
    public final int getUnitAIPathfindDistance() {
        int i = 0;
        Iterator it = getAvailableActions().iterator();
        while (it.hasNext()) {
            AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
            if (abstractUnitAction.canUpgrade(this) || abstractUnitAction.isWaitingForTarget()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: c */
    public boolean isUnitArmorEffective(BaseUnit baseUnit, boolean z) {
        BaseUnit baseUnit2 = baseUnit.unitTransportTarget;
        UnitEntity unitEntity = baseUnit.parentEntity;
        baseUnit.unitTransportTarget = null;
        baseUnit.parentEntity = null;
        boolean unitHeight = getUnitHeight(baseUnit, z);
        baseUnit.unitTransportTarget = baseUnit2;
        baseUnit.parentEntity = unitEntity;
        return unitHeight;
    }

    /* renamed from: d */
    public boolean getUnitHeight(BaseUnit baseUnit, boolean z) {
        return false;
    }

    /* renamed from: e */
    public boolean tryTransportUnit(BaseUnit baseUnit, boolean z) {
        return false;
    }

    /* renamed from: cr */
    public boolean getUnitAIPathfindCost() {
        return false;
    }

    /* renamed from: cs */
    public float getUnitAIPathfindHeuristic() {
        return 21.0f;
    }

    /* renamed from: ct */
    public boolean getUnitAIPathfindMaxDepth() {
        return isBuildingSelectable();
    }

    /* renamed from: cu */
    public boolean getUnitAIPathfindMaxNodes() {
        return false;
    }

    /* renamed from: cv */
    public boolean getUnitAIPathfindTimeout() {
        return false;
    }

    public boolean P() {
        return false;
    }

    /* renamed from: cw */
    public int getUnitAIPathfindIterations() {
        return 1;
    }

    /* renamed from: y */
    public int getRepairRange() {
        return 85;
    }

    public float f(UnitType unitType) {
        return unitType.getUnitProperty(this) + getRepairRange();
    }

    /* renamed from: u */
    public int setHeight(BaseUnit baseUnit) {
        return getRepairRange() + baseUnit.r().getUnitProperty(this);
    }

    public int v(BaseUnit baseUnit) {
        return getRepairRange() + baseUnit.r().getUnitProperty(this);
    }

    public boolean w(BaseUnit baseUnit) {
        return false;
    }

    public boolean x(BaseUnit baseUnit) {
        return false;
    }

    /* renamed from: b */
    public float getDistanceToTarget(BaseUnit baseUnit) {
        return 1.0f;
    }

    /* renamed from: c */
    public float getUnitDistanceToTarget(BaseUnit baseUnit) {
        return 0.2f;
    }

    public boolean y(BaseUnit baseUnit) {
        boolean z = false;
        if (baseUnit.getUnitHealthPercent() > 0.0f) {
            z = true;
        }
        return z;
    }

    /* renamed from: z */
    public float calculateUnitSpeed(BaseUnit baseUnit) {
        float unitDistanceToTarget = getUnitDistanceToTarget(baseUnit) * 5.1f;
        if (baseUnit.getUnitHealthPercent() > 0.0f) {
            unitDistanceToTarget = baseUnit.getUnitHealthPercent();
        }
        return unitDistanceToTarget;
    }

    /* renamed from: cx */
    public float getUnitAIPathfindMemory() {
        return 1.0f;
    }

    /* renamed from: cy */
    public float getResourceGenerationRate() {
        return 0.0f;
    }

    /* renamed from: cz */
    public com.corrodinggames.rts.game.units.custom.e.f getUnitAIPathfindResult() {
        float resourceGenerationRate = getResourceGenerationRate();
        if (resourceGenerationRate == 0.0f) {
            return com.corrodinggames.rts.game.units.custom.e.f.a;
        }
        com.corrodinggames.rts.game.units.custom.e.f fVar = new com.corrodinggames.rts.game.units.custom.e.f();
        fVar.b(com.corrodinggames.rts.game.units.custom.e.a.D, resourceGenerationRate);
        return fVar;
    }

    /* renamed from: cA */
    public com.corrodinggames.rts.game.units.custom.e.f getUnitRotationData() {
        return com.corrodinggames.rts.game.units.custom.e.f.a;
    }

    /* renamed from: cB */
    public String getVelocityX() {
        return r().getUnitTypeDescriptionShort() + "(id:" + this.objectId + ")";
    }

    public static String f(BaseUnit baseUnit, boolean z) {
        if (baseUnit != null) {
            return baseUnit.r().getUnitName();
        }
        return "No unit";
    }

    /* renamed from: A */
    public static String serialize(BaseUnit baseUnit) {
        if (baseUnit != null) {
            return baseUnit.getUnitShortName();
        }
        return "<null unit>";
    }

    /* renamed from: c */
    public String getUnitShortName() {
        String str = r().getUnitTypeDescriptionShort() + "(pos:" + ((int) this.posX) + "," + ((int) this.posY) + " id:" + this.objectId + VariableScope.nullOrMissingString;
        if (this.team != null) {
            str = str + " t:" + this.team.teamId;
        }
        if (this.isDestroyed) {
            str = str + " [dead]";
        }
        if (this.ej) {
            str = str + " [deleted]";
        }
        return str + ")";
    }

    /* renamed from: cC */
    public String getVelocityY() {
        String str = (r().getUnitTypeDescriptionShort() + "(pos:" + ((int) this.posX) + "," + ((int) this.posY) + " id:" + this.objectId + VariableScope.nullOrMissingString) + ", hp:" + this.currentHealth + ", dead:" + this.isDestroyed + ", deleted:" + this.ej + " tags:" + getUnitCombatAnimation();
        if (this.team != null) {
            str = str + " t:" + this.team.teamId;
        }
        return str + ")";
    }

    /* renamed from: cD */
    public float getMaxHealth() {
        return 1.0f;
    }

    /* renamed from: cE */
    public RectF getUnitMassBounds() {
        GameEngine gameEngine = GameEngine.getInstance();
        float maxHealth = getMaxHealth();
        dA.a((this.posX - (this.eu * maxHealth)) - gameEngine.mapHeight, (this.posY - (this.ev * maxHealth)) - gameEngine.worldWidth, (this.posX + (this.eu * maxHealth)) - gameEngine.mapHeight, (this.posY + (this.ev * maxHealth)) - gameEngine.worldWidth);
        return dA;
    }

    /* renamed from: cF */
    public RectF getUnitBounds() {
        GameEngine gameEngine = GameEngine.getInstance();
        RectF rectF = dA;
        float f = gameEngine.mapHeight;
        float f2 = gameEngine.worldWidth;
        float f3 = this.eu;
        float f4 = this.ev;
        rectF.a = (this.posX - f3) - f;
        rectF.c = (this.posX + f3) - f;
        rectF.b = (this.posY - f4) - f2;
        rectF.d = (this.posY + f4) - f2;
        return rectF;
    }

    /* renamed from: cG */
    public boolean isUnitTransportWeight() {
        return false;
    }

    /* renamed from: a_ */
    public Rect getHeavyTankBounds(boolean z) {
        dC.a = 0;
        dC.b = 0;
        dC.c = 0 + this.es;
        dC.d = 0 + this.et;
        return dC;
    }

    public Rect a(boolean z, int i) {
        int i2 = 0 + (i * this.es);
        dC.a(i2, 0, i2 + this.es, 0 + this.et);
        return dC;
    }

    public Rect a(boolean z, int i, int i2) {
        int i3 = this.es;
        int i4 = this.et;
        int i5 = i * i3;
        int i6 = i2 * i4;
        dC.a = i5;
        dC.b = i6;
        dC.c = i5 + i3;
        dC.d = i6 + i4;
        return dC;
    }

    public boolean a(BaseUnit baseUnit, float f) {
        return false;
    }

    /* renamed from: a_ */
    public void setTurretType(String str) {
    }

    /* renamed from: cH */
    public final boolean checkTransportSlots() {
        if (!remove() || this.posZ > 2.0f) {
            return false;
        }
        return true;
    }

    /* renamed from: cI */
    public boolean isUnitTransportCategory() {
        return com.corrodinggames.rts.gameFramework.utility.y.b(this.posX, this.posY);
    }

    /* renamed from: cJ */
    public boolean remove() {
        return com.corrodinggames.rts.gameFramework.utility.y.c(this.posX, this.posY);
    }

    /* renamed from: cK */
    public boolean isMoving() {
        return com.corrodinggames.rts.gameFramework.utility.y.d(this.posX, this.posY);
    }

    public int bw() {
        return (((0 * 31) + ((int) getHeavyTankMaxHealth())) * 31) + ((int) this.maxHealth);
    }

    /* renamed from: cL */
    public int getAttackingState() {
        return r().getUnitPropertyWithInt(getUnitMovementType());
    }

    /* renamed from: cM */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitDescription() {
        return r().getUnitTypeDescription(getUnitMovementType());
    }

    /* renamed from: cN */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitDisplayName() {
        return null;
    }

    public PointF a(float f, float f2, float f3, float f4, float f5) {
        float fDistance = 0.0f;
        if (f3 > 0.1d && this.isRepairing) {
            float f6 = 1.0f / f3;
            for (int i = 0; i < 3; i++) {
                PointF pointFCalculateMaxAttackRange = calculateMaxAttackRange(fDistance);
                fDistance = Utility.distance(f, f2, pointFCalculateMaxAttackRange.a, pointFCalculateMaxAttackRange.b) * f6;
            }
        }
        if (fDistance > f4) {
            fDistance = f4;
        }
        PointF pointFCalculateMaxAttackRange2 = calculateMaxAttackRange(fDistance);
        float fDistanceSq = Utility.distanceSq(f, f2, pointFCalculateMaxAttackRange2.a, pointFCalculateMaxAttackRange2.b);
        if (f5 >= 0.0f && f5 * f5 < fDistanceSq) {
            float angleBetweenPoints = Utility.getAngleBetweenPoints(f, f2, pointFCalculateMaxAttackRange2.a, pointFCalculateMaxAttackRange2.b);
            pointFCalculateMaxAttackRange2.a = f + (Utility.fastCos(angleBetweenPoints) * f5);
            pointFCalculateMaxAttackRange2.b = f2 + (Utility.fastSin(angleBetweenPoints) * f5);
        }
        dD.a(pointFCalculateMaxAttackRange2);
        return dD;
    }

    /* renamed from: m */
    PointF calculateMaxAttackRange(float f) {
        dE.a(this.posX + (this.velocityX * f), this.posY + (this.velocityY * f));
        return dE;
    }

    public boolean o() {
        return false;
    }

    public boolean p() {
        return false;
    }

    /* renamed from: cO */
    public boolean isUnitIcon() {
        return false;
    }

    public void f(PlayerTeam playerTeam) {
        if (p()) {
            setUnitTeam(PlayerTeam.TEAM_ALL);
        } else {
            setUnitTeam(playerTeam);
        }
    }

    /* renamed from: B */
    public void getUnitType(BaseUnit baseUnit) {
        if (baseUnit instanceof EditorOrBuilder) {
            baseUnit = null;
        }
        this.unitTarget2 = baseUnit;
    }

    /* renamed from: cP */
    public void getUnitCategory() {
    }

    /* renamed from: g */
    public float getUnitHealthPercent() {
        return 0.0f;
    }

    /* renamed from: cQ */
    public int getUnitTypeName() {
        return Integer.MAX_VALUE;
    }

    /* renamed from: cR */
    public AnimationSet getUnitTypeId() {
        return null;
    }

    /* renamed from: g */
    public boolean canRepairUnit(BaseUnit baseUnit, boolean z) {
        return false;
    }

    public boolean h(BaseUnit baseUnit, boolean z) {
        return canRepairUnit(baseUnit, z);
    }

    /* renamed from: cS */
    public int getUnitType() {
        return 500;
    }

    public boolean c(UnitEntity unitEntity) {
        int unitTypeName = getUnitTypeName();
        if (unitTypeName < Integer.MAX_VALUE && d(unitEntity) >= unitTypeName) {
            return true;
        }
        return false;
    }

    public int d(UnitEntity unitEntity) {
        UnitCommand unitCommandAr;
        int i = 0;
        PlayerTeam playerTeam = unitEntity.team;
        BaseUnit[] baseUnitArrA = bE.a();
        int size = bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit.team == playerTeam && (baseUnit instanceof UnitEntity) && (unitCommandAr = ((UnitEntity) baseUnit).ar()) != null && unitCommandAr.getCommandType() == UnitCommandType.reclaim && unitCommandAr.targetUnit == this && baseUnit != unitEntity) {
                i++;
            }
        }
        return i;
    }

    public int e(UnitEntity unitEntity) {
        UnitCommand unitCommandAr;
        int i = 0;
        PlayerTeam playerTeam = unitEntity.team;
        BaseUnit[] baseUnitArrA = bE.a();
        int size = bE.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit.team == playerTeam && (baseUnit instanceof UnitEntity) && (unitCommandAr = ((UnitEntity) baseUnit).ar()) != null && unitCommandAr.getCommandType() == UnitCommandType.repair && unitCommandAr.targetUnit == this && baseUnit != unitEntity) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: bl */
    public int getTechLevel() {
        return 1;
    }

    /* renamed from: u */
    public boolean isStealth() {
        return false;
    }

    /* renamed from: cT */
    public boolean getUnitVersion() {
        return isStealth() || this.deceleration < 1.0f || this.team == PlayerTeam.TEAM_UNKNOWN;
    }

    /* renamed from: cU */
    public boolean getUnitFlags() {
        return !isStealth();
    }

    /* renamed from: t */
    public boolean isRevealer() {
        return false;
    }

    /* renamed from: cV */
    public boolean getUnitState() {
        return isRevealer();
    }

    /* renamed from: cW */
    public boolean getUnitStatus() {
        return false;
    }

    public boolean d(BaseUnit baseUnit) {
        return true;
    }

    public void g(PlayerTeam playerTeam) {
        if (this.unitEffects == null || this.unitEffects.length != PlayerTeam.TEAM_NEUTRAL) {
            this.unitEffects = new UnitEffectData[PlayerTeam.TEAM_NEUTRAL];
            for (int i = 0; i < this.unitEffects.length; i++) {
                this.unitEffects[i] = new UnitEffectData();
            }
        }
        UnitEffectData unitEffectData = this.unitEffects[playerTeam.teamId];
        if (this.isDestroyed) {
            if (unitEffectData.a && d(playerTeam)) {
                unitEffectData.a = false;
                return;
            }
            return;
        }
        if (d(playerTeam)) {
            unitEffectData.a = true;
            unitEffectData.b = getUnitMovementType();
        }
    }

    /* renamed from: cX */
    public void getUnitAIType() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.playerTeam != null && this.team != gameEngine.playerTeam && gameEngine.playerTeam.teamId >= 0 && gameEngine.playerTeam.teamId < PlayerTeam.TEAM_NEUTRAL) {
            UnitEffectData unitEffectData = this.unitEffects[gameEngine.playerTeam.teamId];
            if (unitEffectData.c != null && unitEffectData.c.isDead) {
                unitEffectData.c = null;
            }
            if (unitEffectData.c == null && unitEffectData.a && !d(gameEngine.playerTeam)) {
                BuildPreview buildPreview = new BuildPreview();
                unitEffectData.c = buildPreview;
                buildPreview.unitType = r();
                buildPreview.tempPoint = this.posX;
                buildPreview.tempRectF1 = this.posY;
                buildPreview.isBuilding = false;
                buildPreview.team = this.team;
                buildPreview.someCounterF = unitEffectData.b;
                buildPreview.placingTeam = gameEngine.playerTeam;
                buildPreview.someFlagU = isUnitCloaked();
                buildPreview.attachedUnit = this;
            }
        }
    }

    /* renamed from: cY */
    public PointF getUnitAIPosition() {
        dG.a(0.0f, 0.0f);
        return dG;
    }

    /* renamed from: cZ */
    public float getUnitAIState() {
        return GameEngine.getInstance().tileMap.halfTileWorldSizeX;
    }

    /* renamed from: da */
    public float getUnitAIPathfindStatus() {
        return GameEngine.getInstance().tileMap.halfTileWorldSizeY;
    }

    /* renamed from: db */
    public float getUnitAIPathfindError() {
        return r0.tileMap.halfTileWorldSizeX + 2 + GameEngine.getInstance().gameUI.getUnitSelectionFadeEffect(this);
    }

    public Point a(TileMap tileMap, Point point) {
        point.worldX = (int) (((this.posX - getUnitAIState()) + 1.0f) * tileMap.tileScaleX);
        point.worldY = (int) (((this.posY - getUnitAIPathfindStatus()) + 1.0f) * tileMap.tileScaleY);
        return point;
    }

    public RectF a(TileMap tileMap, RectF rectF) {
        tileMap.setCursorTileIndexFromTileIndex((int) (((this.posX - getUnitAIState()) + 1.0f) * tileMap.tileScaleX), (int) (((this.posY - getUnitAIPathfindStatus()) + 1.0f) * tileMap.tileScaleY));
        float f = tileMap.cursorTileX;
        float f2 = tileMap.cursorTileY;
        Rect buildingVelocityRect = getBuildingVelocityRect();
        rectF.a(f + (buildingVelocityRect.a * tileMap.tileWorldSizeX), f2 + (buildingVelocityRect.b * tileMap.tileWorldSizeY), f + ((buildingVelocityRect.c + 1) * tileMap.tileWorldSizeX), f2 + ((buildingVelocityRect.d + 1) * tileMap.tileWorldSizeY));
        return rectF;
    }

    /* renamed from: dc */
    public void getUnitAICombatState() {
    }

    /* renamed from: dd */
    public boolean getUnitAICombatTarget() {
        return false;
    }

    public boolean q() {
        return false;
    }

    /* renamed from: de */
    public AnimationSet getUnitCombatAnimation() {
        return null;
    }

    /* renamed from: df */
    public com.corrodinggames.rts.game.units.custom.e.f getUnitAICombatRange() {
        return this.unitCustomEffects;
    }

    public double a(com.corrodinggames.rts.game.units.custom.e.a aVar) {
        return this.unitCustomEffects.a(aVar);
    }

    /* renamed from: dg */
    public com.corrodinggames.rts.game.units.custom.c.c getUnitCombatCooldown() {
        return this.unitCustomComponents;
    }

    /* renamed from: dh */
    public AnimationSet getUnitAICombatTimer() {
        return null;
    }

    /* renamed from: bd */
    public float getUnitAnimationTime() {
        return 0.0f;
    }

    /* renamed from: di */
    public void updateUnitCombatTimer() {
    }

    /* renamed from: dj */
    public void getUnitAICombatStateTime() {
    }

    public boolean dk() {
        return false;
    }

    public boolean dl() {
        return isUnitStunned();
    }

    public boolean dm() {
        return isUnitStunned();
    }

    public final com.corrodinggames.rts.game.units.custom.b.n dn() {
        return this.attachmentData;
    }

    public String toString() {
        return "unit(id=" + this.objectId + ",type=" + r().getUnitTypeDescriptionShort() + ")";
    }

    public void r(float f) {
        if (f >= 1.0f) {
            if (!(this.deceleration >= 1.0f)) {
                PlayerTeam.b(this);
                this.deceleration = 1.0f;
                PlayerTeam.c(this);
                return;
            }
            return;
        }
        if (this.deceleration >= 1.0f) {
            PlayerTeam.b(this);
            this.deceleration = f;
            PlayerTeam.c(this);
            return;
        }
        this.deceleration = f;
    }

    public final void a(com.corrodinggames.rts.game.units.custom.af afVar) {
        a(afVar, (BaseUnit) null, (AnimationSet) null, (VariableScope) null);
    }

    public final void a(com.corrodinggames.rts.game.units.custom.af afVar, BaseUnit baseUnit) {
        a(afVar, baseUnit, (AnimationSet) null, (VariableScope) null);
    }

    public void a(com.corrodinggames.rts.game.units.custom.af afVar, BaseUnit baseUnit, AnimationSet animationSet, VariableScope variableScope) {
    }

    public void h(float f) {
        this.rotationSpeed = f;
    }

    public int a(AnimationTag animationTag) {
        return 0;
    }

    public com.corrodinggames.rts.gameFramework.utility.m e(boolean z) {
        return null;
    }

    public boolean a(int i, int i2) {
        return false;
    }

    public void c(boolean z) {
    }

    /* renamed from: do, reason: not valid java name */
    public float mo145do() {
        return this.speed;
    }

    public boolean dp() {
        return true;
    }

    /* renamed from: bC */
    public void updateUnitMovement() {
    }

    public final com.corrodinggames.rts.game.units.custom.d.b dq() {
        return this.unitCustomData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.corrodinggames.rts.game.units.am] */
    public final BaseUnit dr() {
        UnitEntity unitEntity = this.parentEntity;
        if (unitEntity == null && this.unitTransportTarget != null) {
            unitEntity = this.unitTransportTarget;
        }
        return unitEntity;
    }

    public void f(float f, float f2) {
        this.posX = f;
        this.posY = f2;
        c(true);
    }
}
