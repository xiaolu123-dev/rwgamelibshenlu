package com.corrodinggames.rts.game.units.custom;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.ScorchMark;
import com.corrodinggames.rts.game.units.AttackMode;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.CommandType;
import com.corrodinggames.rts.game.units.FireUnit;
import com.corrodinggames.rts.game.units.MovableUnit;
import com.corrodinggames.rts.game.units.TransportUnitInterface;
import com.corrodinggames.rts.game.units.UnitBehaviorType;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitCommandType;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementData;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitPathPoints;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.custom.a.ActionType;
import com.corrodinggames.rts.game.units.custom.a.C0004g;
import com.corrodinggames.rts.game.units.custom.a.CustomAction;
import com.corrodinggames.rts.game.units.custom.a.CustomActionConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;
import com.corrodinggames.rts.game.units.d.FactoryQueueManager;
import com.corrodinggames.rts.game.units.d.FactoryWithQueue;
import com.corrodinggames.rts.game.units.d.NukeLauncher;
import com.corrodinggames.rts.game.units.e.BuilderUnit;
import com.corrodinggames.rts.game.units.e.HovercraftUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectEmitter;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.d.EffectType;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.Vector3D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.custom.j */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/j.class */
public class CustomUnit extends MovableUnit implements TransportUnitInterface, UnitPathPoints, FactoryQueueInterface {

    /* renamed from: a */
    public int animationFrameIndex;

    /* renamed from: b */
    public final CustomUnitAnimationController animationController;

    /* renamed from: c */
    float currentFrameTime;

    /* renamed from: d */
    float frameAnimationSpeed;

    /* renamed from: e */
    float frameAnimationTimer;

    /* renamed from: f */
    public float frameAnimationDelay;

    /* renamed from: g */
    boolean frameAnimationLooping;

    /* renamed from: h */
    public boolean frameAnimationPlaying;

    /* renamed from: i */
    public boolean frameAnimationReverse;

    /* renamed from: j */
    float unknownFloat1;

    /* renamed from: k */
    boolean unknownBoolean1;

    /* renamed from: l */
    boolean unknownBoolean2;

    /* renamed from: m */
    float unknownFloat2;

    /* renamed from: n */
    boolean isUnloading;
    float o;
    public boolean p;
    float q;
    boolean r;
    float s;
    float t;
    public float u;
    public boolean v;
    float w;

    /* renamed from: x */
    public CustomUnitConfig unitConfig;
    public as y;

    /* renamed from: z */
    public CustomUnitConfig customUnitCOnfig;

    /* renamed from: A */
    public CustomUnitDataField[] attachmentPoints;

    /* renamed from: B */
    public final com.corrodinggames.rts.gameFramework.utility.m transportedUnits;
    public com.corrodinggames.rts.gameFramework.utility.m C;
    public float D;
    PointF[] E;
    PointF[] F;
    Projectile[] G;
    Paint J;

    /* renamed from: dL */
    final FactoryQueueManager unitEffectManager;
    public static PointF dM;
    public static BaseUnit dN;
    public static int dO;
    public float dP;
    public float dQ;
    public float dR;
    public float dS;

    /* renamed from: dT */
    public com.corrodinggames.rts.game.units.custom.b.i[] legInstances;
    static boolean dY;
    static final HashMap dZ;
    static int ea;
    static String eb;
    static final PointF ec;

    /* renamed from: ed */
    AnimationSet currentActionHandler;
    protected static final Vector3D ee;
    protected static final PointF ef;
    com.corrodinggames.rts.gameFramework.utility.m eg;
    static final PointF H = new PointF();
    static final PointF I = new PointF();
    protected static final PointF K = new PointF();
    protected static final Vector3D dK = new Vector3D();
    static ArrayList dU = new ArrayList();
    public static com.corrodinggames.rts.gameFramework.utility.m dV = new com.corrodinggames.rts.gameFramework.utility.m();
    public static com.corrodinggames.rts.gameFramework.utility.m dW = new com.corrodinggames.rts.gameFramework.utility.m();
    public static com.corrodinggames.rts.gameFramework.utility.m dX = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: K */
    public void getMaxTransportedUnits() {
        this.E = new PointF[6];
        this.F = new PointF[this.E.length];
        for (int i = 0; i < this.E.length; i++) {
            this.E[i] = new PointF();
            this.F[i] = new PointF();
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: b */
    public PointF[] getTargetPriority() {
        if (this.E == null) {
            getMaxTransportedUnits();
        }
        return this.E;
    }

    @Override // com.corrodinggames.rts.game.units.UnitPathPoints
    /* renamed from: e_ */
    public PointF[] isUnitHidden() {
        if (this.E == null) {
            getMaxTransportedUnits();
        }
        return this.F;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeInt(11);
        gameOutputStream.writeFloat(this.frameAnimationTimer);
        gameOutputStream.writeFloat(this.unknownFloat2);
        gameOutputStream.writeBoolean(this.isUnloading);
        gameOutputStream.writeInt(this.transportedUnits.size());
        Iterator it = this.transportedUnits.iterator();
        while (it.hasNext()) {
            gameOutputStream.writeUnitIdOrNullBaseUnit((BaseUnit) it.next());
        }
        gameOutputStream.writeBoolean(this.r);
        gameOutputStream.writeFloat(this.o);
        gameOutputStream.writeFloat(this.frameAnimationDelay);
        gameOutputStream.writeFloat(this.s);
        gameOutputStream.writeBoolean(this.v);
        byte length = 0;
        if (this.legInstances != null) {
            length = (byte) this.legInstances.length;
        }
        gameOutputStream.writeByte(length);
        if (this.legInstances != null) {
            for (int i = 0; i < length; i++) {
                com.corrodinggames.rts.game.units.custom.b.i iVar = this.legInstances[i];
                gameOutputStream.writeFloat(iVar.b);
                gameOutputStream.writeFloat(iVar.c);
                gameOutputStream.writeFloat(iVar.d);
                gameOutputStream.writeFloat(iVar.i);
                gameOutputStream.writeBoolean(iVar.k);
                gameOutputStream.writeBoolean(iVar.j);
                gameOutputStream.writeBoolean(iVar.m);
                gameOutputStream.writeBoolean(iVar.n);
            }
        }
        this.unitEffectManager.a(gameOutputStream);
        gameOutputStream.writeUnitTypeId(this.customUnitCOnfig);
        gameOutputStream.writeBoolean(this.frameAnimationReverse);
        gameOutputStream.writeBoolean(this.frameAnimationPlaying);
        boolean z = this.currentActionHandler != this.unitConfig.image_shield;
        gameOutputStream.writeBoolean(z);
        if (z) {
            AnimationTag.a(this.currentActionHandler, gameOutputStream);
        }
        as.a(this.y, this, gameOutputStream);
        gameOutputStream.writeFloat(this.q);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        UnitType unitTypeQ;
        int i;
        com.corrodinggames.rts.game.units.custom.b.i iVar;
        if (gameInputStream.getProtocolVersion() >= 32) {
            int i2 = gameInputStream.readInt();
            this.frameAnimationTimer = gameInputStream.readFloat();
            this.unknownFloat2 = gameInputStream.readFloat();
            this.isUnloading = gameInputStream.readBoolean();
            this.transportedUnits.clear();
            int i3 = gameInputStream.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                BaseUnit baseUnit = gameInputStream.readBaseUnit();
                if (baseUnit != null) {
                    this.transportedUnits.add(baseUnit);
                }
            }
            if (i2 >= 1) {
                this.r = gameInputStream.readBoolean();
            }
            if (i2 >= 2) {
                this.o = gameInputStream.readFloat();
            }
            if (i2 >= 3) {
                this.frameAnimationDelay = gameInputStream.readFloat();
                this.s = gameInputStream.readFloat();
            }
            if (i2 >= 4) {
                this.v = gameInputStream.readBoolean();
            }
            if (i2 >= 5 && (i = gameInputStream.readByte()) != 0) {
                du();
                if (this.legInstances == null) {
                    GameEngine.logInfo("readIn: legs==null but leg data found in save, this might be due to missing or changed mods");
                }
                for (int i5 = 0; i5 < i; i5++) {
                    if (this.legInstances == null) {
                        iVar = new com.corrodinggames.rts.game.units.custom.b.i();
                    } else if (i5 >= this.legInstances.length) {
                        GameEngine.logInfo("readIn: legs " + i5 + ">=" + this.legInstances.length);
                        iVar = new com.corrodinggames.rts.game.units.custom.b.i();
                    } else {
                        iVar = this.legInstances[i5];
                    }
                    com.corrodinggames.rts.game.units.custom.b.i iVar2 = iVar;
                    iVar2.b = gameInputStream.readFloat();
                    iVar2.c = gameInputStream.readFloat();
                    iVar2.d = gameInputStream.readFloat();
                    iVar2.i = gameInputStream.readFloat();
                    iVar2.k = gameInputStream.readBoolean();
                    iVar2.o = true;
                    iVar2.j = gameInputStream.readBoolean();
                    iVar2.m = gameInputStream.readBoolean();
                    iVar2.n = gameInputStream.readBoolean();
                }
            }
            if (i2 >= 6) {
                this.unitEffectManager.a(gameInputStream);
            }
            if (i2 >= 7 && (unitTypeQ = gameInputStream.q()) != null) {
                if (unitTypeQ instanceof CustomUnitConfig) {
                    this.customUnitCOnfig = (CustomUnitConfig) unitTypeQ;
                } else {
                    GameEngine.getScaledValue("Got non CustomUnitMetadata object of:" + unitTypeQ.getUnitTypeDescriptionShort() + " loading real_meta");
                    this.customUnitCOnfig = CustomUnitConfig.instance;
                }
            }
            if (i2 >= 8) {
                this.frameAnimationReverse = gameInputStream.readBoolean();
                this.frameAnimationPlaying = gameInputStream.readBoolean();
            }
            if (i2 >= 9 && gameInputStream.readBoolean()) {
                a(AnimationTag.a(gameInputStream), true);
            }
            if (i2 >= 10) {
                as.a(this, gameInputStream, i2);
            }
            if (i2 >= 11) {
                this.q = gameInputStream.readFloat();
            }
        }
        super.readFromStream(gameInputStream);
        if (this.legInstances != null) {
            this.dP = this.posX;
            this.dQ = this.posY;
            this.dR = this.posZ;
            this.dS = this.rotationSpeed;
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cr */
    public boolean getUnitAIPathfindCost() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags > 0;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.TransportUnitInterface
    /* renamed from: bB */
    public int getLoadedUnitCount() {
        return this.transportedUnits.size();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.TransportUnitInterface
    /* renamed from: bA */
    public boolean isTransportUnloading() {
        return this.isUnloading;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: d */
    public boolean getUnitHeight(BaseUnit baseUnit, boolean z) {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags == 0 || this.isUnloading || this.deceleration < 1.0f || !getUnitArmor(baseUnit) || baseUnit == this) {
            return false;
        }
        if (this.team != baseUnit.team && !z && (!this.unitConfig.canBeBuiltByOrTagsAndLogicAndTags || this.team != PlayerTeam.TEAM_ALL)) {
            return false;
        }
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicAndTags != null && !this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicAndTags.a() && !AnimationTag.a(this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicAndTags, baseUnit.getUnitCombatAnimation())) {
            return false;
        }
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogicOrTags.size() > 0) {
            boolean z2 = false;
            Iterator it = this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogicOrTags.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((UnitMovementType) it.next()) == baseUnit.getAirUnitMovementType()) {
                    z2 = true;
                    break;
                }
            }
            if (!z2) {
                return false;
            }
        }
        return com.corrodinggames.rts.gameFramework.utility.y.a(baseUnit, this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogicAndTags, this.unitConfig.f12eS);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean tryTransportUnit(BaseUnit baseUnit, boolean z) {
        if (!getUnitHeight(baseUnit, z)) {
            return false;
        }
        loadTransportedUnit(baseUnit);
        return true;
    }

    /* renamed from: C */
    public void loadTransportedUnit(BaseUnit baseUnit) {
        baseUnit.unitTransportTarget = this;
        this.transportedUnits.add(baseUnit);
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicOrTags && this.team == PlayerTeam.TEAM_ALL) {
            isSelectable(baseUnit.team);
        }
        a(af.transportingNewUnit, baseUnit);
        baseUnit.a(af.enteredTransport, this);
        GameEngine.getInstance().gameUI.deselectUnit(baseUnit);
    }

    /* renamed from: D */
    public void unloadTransportedUnit(BaseUnit baseUnit) {
        a(af.transportUnloadedOrRemovedUnit, baseUnit);
        baseUnit.a(af.leftTransport, this);
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTags && this.transportedUnits.size() == 0) {
            isSelectable(PlayerTeam.TEAM_ALL);
        }
    }

    @Override // com.corrodinggames.rts.game.units.TransportUnitInterface
    public void e(BaseUnit baseUnit) {
        if (baseUnit.unitTransportTarget == this) {
            this.transportedUnits.remove(baseUnit);
            baseUnit.unitTransportTarget = null;
            unloadTransportedUnit(baseUnit);
            return;
        }
        GameEngine.getGameContext("Unit is not being transported");
    }

    /* renamed from: L */
    public void getTransportedUnits() {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags == 0) {
            return;
        }
        this.isUnloading = true;
        this.unknownFloat2 = 30.0f;
    }

    /* renamed from: M */
    public void getLoadedUnits() {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags == 0) {
            return;
        }
        this.isUnloading = false;
    }

    public boolean g(boolean z) {
        if (this.transportedUnits.size() == 0) {
            return false;
        }
        return b((BaseUnit) this.transportedUnits.remove(this.transportedUnits.size() - 1), z, this.transportedUnits.size() % 2 == 0);
    }

    /* renamed from: a */
    public boolean canAttackTargetUnit(BaseUnit baseUnit, boolean z, boolean z2) {
        this.transportedUnits.remove(baseUnit);
        return b(baseUnit, z, z2);
    }

    private boolean b(BaseUnit baseUnit, boolean z, boolean z2) {
        boolean z3;
        float fFloatValue = 180.0f;
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags != null) {
            fFloatValue = this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags.floatValue();
        }
        float fFloatValue2 = 70.0f;
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags != null) {
            fFloatValue2 = this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags.floatValue();
        }
        float f = this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogicOrTags;
        float f2 = this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogicAndTags;
        float fFastCos = (this.posX + (Utility.fastCos(this.rotationSpeed + fFloatValue) * f2)) - (Utility.fastSin(this.rotationSpeed + fFloatValue) * f);
        float fFastSin = this.posY + (Utility.fastSin(this.rotationSpeed + fFloatValue) * f2) + (Utility.fastCos(this.rotationSpeed + fFloatValue) * f);
        float fFastCos2 = fFastCos + (Utility.fastCos(this.rotationSpeed + 90.0f) * (z2 ? -7.0f : 7.0f));
        float fFastSin2 = fFastSin + (Utility.fastSin(this.rotationSpeed + 90.0f) * (z2 ? -7.0f : 7.0f));
        if (!z && !isBuildingLocked()) {
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(baseUnit, fFastCos2, fFastSin2)) {
                fFastCos2 += 10.0f;
            }
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(baseUnit, fFastCos2, fFastSin2)) {
                fFastCos2 -= 20.0f;
            }
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(baseUnit, fFastCos2, fFastSin2)) {
                fFastCos2 -= 10.0f;
                fFastSin2 += 10.0f;
            }
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(baseUnit, fFastCos2, fFastSin2)) {
                fFastSin2 -= 20.0f;
            }
        }
        if (!z && !com.corrodinggames.rts.gameFramework.utility.y.a(baseUnit, fFastCos2, fFastSin2) && !isBuildingLocked()) {
            z3 = false;
        } else {
            z3 = true;
            boolean z4 = false;
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.parentEntity == this) {
                    com.corrodinggames.rts.game.units.custom.b.n nVarDn = unitEntity.dn();
                    if (nVarDn == null) {
                        GameEngine.logInfo("Unload, attachment data is null");
                    }
                    if (nVarDn != null) {
                        z4 = nVarDn.E;
                    }
                }
            }
            com.corrodinggames.rts.gameFramework.utility.y.a(baseUnit, this);
            float f3 = this.rotationSpeed + fFloatValue;
            if (!z4) {
                baseUnit.posX = fFastCos2;
                baseUnit.posY = fFastSin2;
                baseUnit.rotationSpeed = f3;
                baseUnit.velocityY = 0.0f;
                baseUnit.velocityX = 0.0f;
                baseUnit.worldX = 0.0f;
                baseUnit.worldY = 0.0f;
                baseUnit.worldX += 0.1f;
            }
            baseUnit.attackTargetUnit = this;
            baseUnit.bS = 45.0f;
            if (z4) {
                baseUnit.bS = 85.0f;
            }
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnit;
                if (!z4) {
                    unitEntity2.j(baseUnit.rotationSpeed);
                }
                if (!this.unitConfig.f16eW.read(this)) {
                    unitEntity2.az();
                    if (fFloatValue2 != 0.0f) {
                        unitEntity2.d(baseUnit.posX + (Utility.fastCos(f3 + (z2 ? -7.0f : 7.0f)) * fFloatValue2), baseUnit.posY + (Utility.fastSin(f3 + (z2 ? -7.0f : 7.0f)) * fFloatValue2));
                    }
                    unitEntity2.ac = 0;
                } else {
                    unitEntity2.aH();
                }
            }
            if (!z4) {
                if (!this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicOrTags) {
                    baseUnit.posZ = this.posZ;
                }
                baseUnit.posZ += this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicAndTags;
            }
            if (baseUnit instanceof CustomUnit) {
                ((CustomUnit) baseUnit).dF();
            }
        }
        if (!z3) {
            this.transportedUnits.add(baseUnit);
        } else {
            unloadTransportedUnit(baseUnit);
        }
        return z3;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bY */
    public int getTransportedUnitsWeight() {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags == 0 || !this.unitConfig.canBuildOnWater) {
            return -1;
        }
        return dI();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bZ */
    public int getMaxTransportWeight() {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags == 0 || !this.unitConfig.canBuildOnWater) {
            return -1;
        }
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags;
    }

    public void ds() {
        if (this.transportedUnits.a > 0) {
            h(this.unitConfig.f15eV.read(this));
        }
    }

    public void h(boolean z) {
        Iterator it = this.transportedUnits.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            baseUnit.unitTransportTarget = null;
            baseUnit.posX = this.posX + (Utility.fastCos(this.rotationSpeed) * (-9.0f));
            baseUnit.posY = this.posY + (Utility.fastSin(this.rotationSpeed) * (-9.0f));
            if (z) {
                baseUnit.getUnitAIConditionTime();
            }
        }
        this.transportedUnits.clear();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bu */
    public void updateUnitEffects() {
        if (!this.isDestroyed) {
            a(af.destroyed);
        }
        Object[] objArrA = this.unitConfig.h.a();
        for (int i = this.unitConfig.h.a - 1; i >= 0; i--) {
            ((com.corrodinggames.rts.game.units.custom.b.a) objArrA[i]).b(this);
        }
        super.updateUnitEffects();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.SizedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void renderUnit() {
        ds();
        Object[] objArrA = this.unitConfig.h.a();
        for (int i = this.unitConfig.h.a - 1; i >= 0; i--) {
            ((com.corrodinggames.rts.game.units.custom.b.a) objArrA[i]).c(this);
        }
        PlayerTeam.a((BaseUnit) this);
        this.unitEffectManager.a(true);
        super.renderUnit();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: dt, reason: merged with bridge method [inline-methods] */
    public CustomUnitConfig r() {
        return this.unitConfig;
    }

    @Override // com.corrodinggames.rts.game.units.MovableUnit, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: I */
    public boolean isBuildingTransportFull() {
        if (this.unitConfig.isBuildingUnit || this.frameAnimationLooping || this.parentEntity != null) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aR */
    public boolean isUnitSelected() {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogic) {
            return false;
        }
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && !nVarDn.O) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aS */
    public boolean isUnitVisible() {
        if (this.unitConfig.isBuildingUnit) {
            return false;
        }
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && !nVarDn.H) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: h */
    public UnitMovementType getAirUnitMovementType() {
        return this.unitConfig.f27fh;
    }

    @Override // com.corrodinggames.rts.game.units.MovableUnit, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: i */
    public boolean isBuildingSelectable() {
        return this.unitConfig.f27fh == UnitMovementType.AIR && this.posZ >= 4.0f;
    }

    @Override // com.corrodinggames.rts.game.units.MovableUnit, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: Q */
    public boolean hasBuildingAttackRange() {
        return this.posZ <= -1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cv */
    public boolean getUnitAIPathfindTimeout() {
        if (getAirUnitMovementType() == UnitMovementType.WATER) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ct */
    public boolean getUnitAIPathfindMaxDepth() {
        if (getAirUnitMovementType() == UnitMovementType.AIR) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1 || this.unitConfig.energy == null) {
            return null;
        }
        return this.unitConfig.energy[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed && this.unitConfig.maxShield != null) {
            return this.unitConfig.maxShield;
        }
        return this.unitConfig.startShieldAtZero[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return this.unitConfig.shieldRegenMoving;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return GameEngine.getInstance().settingsEngine.shouldRenderExtraShadows && (!this.isDestroyed || this.posZ >= 1.0f) && this.posZ >= -1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        bn bnVar = this.unitConfig.f62fQ[i];
        if (bnVar.logicCondition != null && bnVar.logicCondition.read(this)) {
            return null;
        }
        if (bnVar.textureArray != null) {
            return bnVar.textureArray[this.team.getTeamColorIndex()];
        }
        if (bnVar.texture != null) {
            return bnVar.texture;
        }
        if (this.unitConfig.maxEnergy != null) {
            return this.unitConfig.maxEnergy[this.team.getTeamColorIndex()];
        }
        return this.unitConfig.shieldRegen;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float h(int i) {
        return this.unitConfig.f62fQ[i].shootSpeed6;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float i(int i) {
        return this.unitConfig.f62fQ[i].shootAccuracy3;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        PlayerTeam playerTeam;
        GameEngine gameEngine = GameEngine.getInstance();
        if (isBuildingLocked()) {
            gameEngine.pathfindingEngine.a(this);
        }
        if (this.deceleration < 1.0f) {
            if (this.unitConfig.canPatrol != null && this.unitConfig.canPatrol.b()) {
                this.unitConfig.canPatrol.a(this.posX, this.posY, this.posZ, this.rotationSpeed, null);
                return false;
            }
            if (this.unitConfig.canAttack != null && this.unitConfig.canAttack.b()) {
                this.unitConfig.canAttack.a(this.posX, this.posY, this.posZ, this.rotationSpeed, null);
                return false;
            }
            a(UnitSize.verysmall);
            return false;
        }
        if (!this.unitConfig.f28fi) {
            S(0);
        }
        if (this.unitConfig.canAttack != null && this.unitConfig.canAttack.b()) {
            this.unitConfig.canAttack.a(this.posX, this.posY, this.posZ, this.rotationSpeed, null);
        }
        if (this.unitConfig.canAttackUnderwater != -1) {
            a((BaseUnit) null, this.posX, this.posY, this.unitConfig.canAttackUnderwater, (bh) null, 0);
        }
        if (this.unitConfig.canAttackNotTouchingWater != null) {
            if (this.unitConfig.targetGround && this.unitTarget1 != null && this.unitTarget1.team != null) {
                playerTeam = this.unitTarget1.team;
            } else {
                playerTeam = this.team;
            }
            if (!playerTeam.isTeamVictory) {
                this.unitConfig.canAttackNotTouchingWater.a(this.posX, this.posY, this.posZ, this.rotationSpeed, playerTeam, this.isSelected, this);
            }
        }
        this.isAttacking = false;
        if (!this.unitConfig.f28fi) {
            ds();
        }
        if (this.unitConfig.displayFootprint) {
            boolean z = false;
            if (this.unitConfig.pylonBuildWith && gameEngine.isInGameOrLobby() && gameEngine.networkEngine.roomSettings.i) {
                z = true;
            }
            if (!z) {
                Projectile projectileA = NukeLauncher.a(this, this.posX, this.posY, this.posX, this.posY);
                projectileA.aH = false;
                projectileA.Z = this.unitConfig.constructionPylon;
                projectileA.Y = this.unitConfig.pylonRadius;
            }
        }
        if (this.unitConfig.footprint != 0) {
            FireUnit fireUnit = new FireUnit(false);
            fireUnit.posX = this.posX;
            fireUnit.posY = this.posY;
            fireUnit.setUnitTeam(PlayerTeam.TEAM_UNKNOWN);
            PlayerTeam.c(fireUnit);
        }
        if (this.unitConfig.canAttackFlying != null) {
            this.unitConfig.canAttackFlying.a(this.posX, this.posY, 1.0f);
        }
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicAndTags) {
            if (this.unitConfig.canAttackFlying == null) {
                gameEngine.soundEngine.playSound(SoundEngine.bugDieSound, 0.8f, this.posX, this.posY);
            }
            if (this.unitConfig.softRadius) {
                if (!isBuildingSelectable() && !this.unitConfig.f10eJ) {
                    ScorchMark.a(this, 1);
                }
                if (this.unitConfig.unitSize != null) {
                    a(this.unitConfig.unitSize, true);
                } else if (this.unitConfig.isConstructionBox) {
                    a(UnitSize.large);
                }
            }
            if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicOrTags) {
                for (int i = 0; i < getUnitUpgradeLevel(); i++) {
                    gameEngine.effectManager.createBloodEffect(this.posX, this.posY, this.posZ);
                }
            }
        } else {
            if (this.legInstances != null) {
                dv();
                for (int i2 = 0; i2 < this.legInstances.length; i2++) {
                    com.corrodinggames.rts.game.units.custom.b.i iVar = this.legInstances[i2];
                    ba baVar = this.unitConfig.energyDisplayName[i2];
                    float f = this.posX + iVar.b;
                    float f2 = this.posY + iVar.c;
                    if (baVar.J && !baVar.p && (baVar.q == null || !baVar.q.read(this))) {
                        if (!com.corrodinggames.rts.gameFramework.utility.y.d(f, f2) && !this.unitConfig.f10eJ) {
                            ScorchMark.a(f, f2);
                        }
                        gameEngine.effectManager.createSmallExplosion(f, f2, 0.0f);
                    }
                }
            }
            if (!isBuildingSelectable()) {
                if (this.unitConfig.softRadius) {
                    if (this.unitConfig.unitSize != null) {
                        a(this.unitConfig.unitSize, true);
                    } else {
                        a(UnitSize.small);
                    }
                }
            } else {
                if (this.unitConfig.softRadius) {
                    if (this.unitConfig.unitSize != null) {
                        a(this.unitConfig.unitSize, false);
                    } else {
                        gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
                    }
                }
                for (int i3 = 0; i3 < getUnitUpgradeLevel(); i3++) {
                    gameEngine.effectManager.createBloodEffect2(this.posX, this.posY, this.posZ);
                }
            }
        }
        if (this.unitConfig.f28fi) {
            return true;
        }
        if (this.unitConfig.maxShield != null) {
            this.baseTexture = this.unitConfig.maxShield;
            this.animationFrameIndex = 0;
            this.ew = true;
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bq */
    public void resetUnitState() {
        if (!this.unitConfig.f10eJ) {
            super.resetUnitState();
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: U */
    public void getTransportLoadPosition() {
        super.getTransportLoadPosition();
        for (int i = 0; i < this.unitConfig.f62fQ.length; i++) {
            UnitMovementData unitMovementData = this.movementLevels[i];
            GameEngine.logInfo("Dir was:" + unitMovementData.targetX + " for name:" + this.unitConfig.f62fQ[i].name);
            GameEngine.logInfo("lockDelay:" + unitMovementData.velocityY + " shootCooldown:" + unitMovementData.rotation);
            GameEngine.logInfo("updateAndShouldResetTurret:" + isTurret(i, 0.0f));
            float unitWidth = getUnitWidth(i);
            GameEngine.logInfo("idleDir:" + unitWidth);
            GameEngine.logInfo("diffDir:" + Utility.endsWith(unitMovementData.targetX, unitWidth, 360.0f));
        }
    }

    public void a(CustomUnitConfig customUnitConfig, boolean z, boolean z2) {
        a(customUnitConfig, z, z2, (CustomUnitDataField[]) null);
    }

    public void a(CustomUnitConfig customUnitConfig, boolean z, boolean z2, CustomUnitDataField[] customUnitDataFieldArr) {
        GameEngine gameEngine = GameEngine.getInstance();
        CustomUnitConfig customUnitConfig2 = this.unitConfig;
        as asVar = this.y;
        this.unitConfig = customUnitConfig;
        this.unitType = this.unitConfig;
        this.y = customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic;
        if (z2) {
            as.a(this, asVar, customUnitConfig2);
        } else if (customUnitDataFieldArr != null) {
            as.a(this, asVar, customUnitDataFieldArr);
        }
        bS();
        if (!z2) {
            j(true);
        }
        if (!z) {
            if (customUnitConfig.f62fQ.length > 1) {
                boolean z3 = true;
                if (customUnitConfig.f62fQ.length != customUnitConfig2.f62fQ.length) {
                    z3 = false;
                } else {
                    int i = 0;
                    while (true) {
                        if (i >= customUnitConfig.f62fQ.length) {
                            break;
                        }
                        if (customUnitConfig.f62fQ[i].name.equalsIgnoreCase(customUnitConfig2.f62fQ[i].name)) {
                            i++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                }
                if (!z3) {
                    UnitMovementData[] unitMovementDataArr = new UnitMovementData[customUnitConfig.f62fQ.length];
                    for (int i2 = 0; i2 < customUnitConfig.f62fQ.length; i2++) {
                        bn bnVar = customUnitConfig.f62fQ[i2];
                        bn bnVarE = customUnitConfig2.e(bnVar.name);
                        if (bnVarE != null) {
                            unitMovementDataArr[bnVar.rotationSpeed] = this.movementLevels[bnVarE.rotationSpeed];
                            this.movementLevels[bnVarE.rotationSpeed] = null;
                        }
                    }
                    for (int i3 = 0; i3 < customUnitConfig.f62fQ.length; i3++) {
                        if (unitMovementDataArr[i3] == null) {
                            int i4 = 0;
                            while (true) {
                                if (i4 >= customUnitConfig.f62fQ.length) {
                                    break;
                                }
                                if (this.movementLevels[i4] == null) {
                                    i4++;
                                } else {
                                    unitMovementDataArr[i3] = this.movementLevels[i4];
                                    this.movementLevels[i4] = null;
                                    break;
                                }
                            }
                            if (unitMovementDataArr[i3] == null) {
                                unitMovementDataArr[i3] = new UnitMovementData();
                            }
                            unitMovementDataArr[i3].a(this.rotationSpeed);
                        }
                    }
                    this.movementLevels = unitMovementDataArr;
                }
            }
        } else {
            for (int i5 = 0; i5 < customUnitConfig.f62fQ.length; i5++) {
                this.movementLevels[i5].a(this.rotationSpeed + drawCustomUnit(i5));
            }
        }
        if (this.unitConfig.hp) {
            V(this.unitConfig.maxHp);
            W(this.unitConfig.mass);
        } else {
            T(this.unitConfig.maxHp);
            U(this.unitConfig.mass);
        }
        this.ew = false;
        this.speed = this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogic;
        this.maxSpeed = this.unitConfig.canBeBuiltByOrTagsAndLogicAndTagsAndLogicAndTags;
        if (this.isDestroyed) {
            this.animationFrameIndex = 0;
        } else {
            this.animationFrameIndex = this.unitConfig.lockTurretWithBody;
        }
        this.frameAnimationLooping = false;
        if (z) {
            this.posZ += this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogic;
        }
        float f = this.maxHealth;
        this.maxHealth = this.y.c;
        if (z || f == 0.0f) {
            o(this.maxHealth);
        } else {
            o((this.currentHealth / f) * this.maxHealth);
        }
        float f2 = this.unitEnergyMax;
        this.unitEnergyMax = this.y.g;
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogic) {
            if (this.shield > this.unitEnergyMax) {
                this.shield = this.unitEnergyMax;
            }
        } else if (z || f2 == 0.0f) {
            this.shield = this.unitEnergyMax;
        } else {
            this.shield = (this.shield / f2) * this.unitEnergyMax;
        }
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogic) {
            if (this.cB > this.y.d) {
                this.cB = this.y.d;
            }
        } else if (z) {
            this.cB = this.y.d * this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogic;
        } else if (asVar.d == 0.0f) {
            this.cB = this.y.d;
        } else {
            this.cB = (this.cB / asVar.d) * this.y.d;
        }
        if (this.team == null) {
            this.baseTexture = this.unitConfig.baseTexture;
        } else {
            updateTextures();
        }
        if (this.unitConfig.isBuildingUnit && z) {
            this.rotationSpeed = -90.0f;
        }
        updateBuildingLogic();
        if (!z && ((this.unitData1 != null || this.unitData2 != null) && (!com.corrodinggames.rts.game.units.custom.d.b.b(this.unitConfig.canBeBuiltByLand, customUnitConfig2.canBeBuiltByLand) || !com.corrodinggames.rts.game.units.custom.d.b.b(this.unitConfig.canBeBuiltByExperimental, customUnitConfig2.canBeBuiltByExperimental)))) {
            this.unitData1 = null;
            this.unitData2 = null;
        }
        if (!z) {
            boolean z4 = this.unitConfig.isBuilding() != customUnitConfig2.isBuilding();
            if (this.unitConfig.isBuilding()) {
                this.velocityY = 0.0f;
                this.velocityX = 0.0f;
                if (customUnitConfig2.isBuilding() && !this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogic.equals(customUnitConfig2.canBeBuiltByAndTagsOrLogicAndTagsOrLogic)) {
                    z4 = true;
                }
            }
            if (z4) {
                gameEngine.pathfindingEngine.a(this);
            }
        }
        this.unknownFloat1 = 1.0f;
        if (this.unitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic != -2) {
        }
        if (!this.isDestroyed) {
            dF();
        }
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicAndTags) {
        }
        du();
        getUnitCombatCooldown().a(this.unitConfig);
        if (!z) {
            int techLevel = getTechLevel();
            for (int i6 = 0; i6 < techLevel; i6++) {
                UnitMovementData unitMovementData = this.movementLevels[i6];
                bn bnVar2 = this.unitConfig.f62fQ[i6];
                if (bnVar2 != null) {
                    if (unitMovementData.rotation > bnVar2.m) {
                        unitMovementData.rotation = bnVar2.m;
                    }
                    if (unitMovementData.speed > bnVar2.n) {
                        unitMovementData.speed = bnVar2.n;
                    }
                }
            }
        }
        if (!z) {
            if (!this.unitConfig.canBeBuiltByOrTagsAndLogicAndTagsAndLogicOrTags) {
                this.unitEffectManager.b = null;
            }
            if (this.unitConfig.f26fg != customUnitConfig2.f26fg) {
                aH();
            }
        }
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTags && this.transportedUnits.size() == 0) {
            setUnitTeam(PlayerTeam.TEAM_ALL);
        }
        if (this.isSelected && !gameEngine.gameUI.canUnitBeSelected(this)) {
            gameEngine.gameUI.deselectUnit(this);
        }
        if (!z) {
            Object[] objArrA = this.unitConfig.h.a();
            for (int i7 = this.unitConfig.h.a - 1; i7 >= 0; i7--) {
                ((com.corrodinggames.rts.game.units.custom.b.a) objArrA[i7]).a(this, customUnitConfig2);
            }
            if (this.deceleration >= 1.0f) {
                if (this.y.n > asVar.n) {
                    c(false);
                }
            } else {
                if ((this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogicAndTags != -1 ? this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogicAndTags : this.y.n) > (customUnitConfig2.canBeBuiltByAndTagsAndLogicOrTagsAndLogicAndTags != -1 ? customUnitConfig2.canBeBuiltByAndTagsAndLogicOrTagsAndLogicAndTags : asVar.n)) {
                    c(false);
                }
            }
        }
        if (this.frameAnimationReverse && this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTags != null) {
            this.animationController.a(this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTags, 7, true);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: f_ */
    public void updateBuildingLogic() {
        if (!this.unitConfig.isBuildingUnit && !this.isDestroyed) {
            this.isAttacking = true;
            if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicOrTags) {
                this.isAttacking = false;
            }
        } else {
            this.isAttacking = false;
        }
        if (this.parentEntity != null) {
            this.isAttacking = false;
        }
    }

    public CustomUnit(boolean z, CustomUnitConfig customUnitConfig) {
        super(z);
        this.animationController = new CustomUnitAnimationController(this);
        this.currentFrameTime = 1.0f;
        this.frameAnimationPlaying = true;
        this.frameAnimationReverse = true;
        this.unknownFloat1 = 1.0f;
        this.unknownBoolean1 = false;
        this.p = true;
        this.transportedUnits = new com.corrodinggames.rts.gameFramework.utility.m();
        this.C = null;
        this.E = null;
        this.F = null;
        this.unitEffectManager = new FactoryQueueManager(this);
        this.legInstances = null;
        this.eg = new com.corrodinggames.rts.gameFramework.utility.m();
        a(customUnitConfig, true, false);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        float fAbs;
        Effect effectCreateSmallExplosion;
        float fA;
        UnitType unitTypeC;
        float fAbs2;
        float fAbs3;
        float f2;
        Effect effectCreateSmokeEffect;
        boolean z = this.frameAnimationReverse;
        if (z) {
            this.frameAnimationReverse = false;
            Object[] objArrA = this.unitConfig.h.a();
            for (int i = this.unitConfig.h.a - 1; i >= 0; i--) {
                ((com.corrodinggames.rts.game.units.custom.b.a) objArrA[i]).a(this);
            }
            b(af.created);
        }
        CustomUnitConfig customUnitConfig = this.unitConfig;
        super.updateAirUnitPhysics(f);
        if (this.isDestroyed && !this.unknownBoolean2) {
            if (this.posZ > 0.0f) {
                if (customUnitConfig.f28fi && !(this.rotation == 0.0f && this.velocityX == 0.0f && this.velocityY == 0.0f)) {
                    this.frameAnimationDelay += 0.017f * f;
                    this.posZ -= this.frameAnimationDelay * f;
                    PointF pointFN = n(f);
                    this.posX += pointFN.a;
                    this.posY += pointFN.b;
                    if (customUnitConfig.f26fg == UnitMovementType.AIR) {
                        GameEngine gameEngine = GameEngine.getInstance();
                        this.unitAnimationRotation += f;
                        this.unitAnimationOffset += f;
                        if (customUnitConfig.f29fj && this.unitAnimationRotation > 9.0f) {
                            this.unitAnimationRotation = Utility.randomFloatInRange(1.0f, 3.0f);
                            Effect effectCreateEffectInternal = gameEngine.effectManager.createEffectInternal(this.posX, this.posY, this.posZ, EffectType.custom, false, EffectQuality.low);
                            if (effectCreateEffectInternal != null) {
                                effectCreateEffectInternal.aq = 0;
                                effectCreateEffectInternal.ap = 0;
                                effectCreateEffectInternal.ar = (short) 2;
                                effectCreateEffectInternal.r = true;
                                effectCreateEffectInternal.E = 0.5f;
                                effectCreateEffectInternal.W = 60.0f;
                                effectCreateEffectInternal.V = 60.0f;
                                effectCreateEffectInternal.G = 0.9f;
                                effectCreateEffectInternal.F = 1.2f;
                                effectCreateEffectInternal.as = false;
                                effectCreateEffectInternal.P = 0.0f;
                                effectCreateEffectInternal.Q = 0.0f;
                            }
                        }
                        if (this.unitAnimationOffset > 7.0f) {
                            this.unitAnimationOffset = 0.0f;
                            Effect effectCreateEffectInternal2 = gameEngine.effectManager.createEffectInternal(this.posX, this.posY, this.posZ, EffectType.custom, false, EffectQuality.verylow);
                            if (effectCreateEffectInternal2 != null) {
                                EffectEmitter.b(effectCreateEffectInternal2, true);
                                effectCreateEffectInternal2.I = this.posX;
                                effectCreateEffectInternal2.J = this.posY;
                                effectCreateEffectInternal2.K = this.posZ;
                                effectCreateEffectInternal2.P += Utility.randomFloatInRange(-0.1f, 0.1f) + this.velocityX;
                                effectCreateEffectInternal2.Q += Utility.randomFloatInRange(-0.1f, 0.1f) + this.velocityY;
                                effectCreateEffectInternal2.I += Utility.randomFloatInRange(-4.0f, 4.0f);
                                effectCreateEffectInternal2.J += Utility.randomFloatInRange(-4.0f, 4.0f);
                            }
                        }
                    }
                } else {
                    this.frameAnimationDelay += customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTagsAndLogic * f;
                    this.posZ -= this.frameAnimationDelay * f;
                }
            } else if (!this.unknownBoolean1) {
                this.unknownBoolean1 = true;
                if (customUnitConfig.f28fi) {
                    ds();
                    S(0);
                    if (customUnitConfig.maxShield != null) {
                        this.baseTexture = customUnitConfig.maxShield;
                        this.animationFrameIndex = 0;
                        this.ew = true;
                    } else {
                        getUnitAICondition();
                    }
                }
                if (this.frameAnimationDelay > 0.5d) {
                    if (customUnitConfig.canGuard != null && customUnitConfig.canGuard.a()) {
                        customUnitConfig.canGuard.a(this.posX, this.posY, this.posZ, this.rotationSpeed, null);
                    }
                    if (isMoving()) {
                        if (customUnitConfig.canRepair) {
                            a(UnitSize.verysmall);
                        }
                        if (remove()) {
                            GameEngine.getInstance().effectManager.createDirectedExplosion(this.posX, this.posY, 0.0f, 0, 0.0f, 0.0f, this.rotationSpeed);
                        }
                    } else if (customUnitConfig.canRepair) {
                        a(UnitSize.small);
                    }
                }
                this.frameAnimationDelay = 0.0f;
            } else if (!isMoving()) {
                this.posZ = 0.0f;
                this.unknownBoolean2 = true;
            } else if (this.posZ > -10.0f) {
                this.frameAnimationDelay += 8.0E-4f * f;
                this.posZ -= this.frameAnimationDelay * f;
                if (remove()) {
                    this.t += f;
                    if (this.t > 30.0f) {
                        this.t = 0.0f;
                        if (isBuilding() && (effectCreateSmokeEffect = GameEngine.getInstance().effectManager.createSmokeEffect(this.posX, this.posY, this.posZ, this.rotationSpeed)) != null) {
                            effectCreateSmokeEffect.P = 0.0f;
                            effectCreateSmokeEffect.Q = -0.1f;
                        }
                    }
                }
            } else {
                this.unknownBoolean2 = true;
            }
        }
        if (this.isDestroyed) {
            return;
        }
        GameEngine gameEngine2 = GameEngine.getInstance();
        if (customUnitConfig.isExtractor != 0.0f && this.deceleration < 1.0f) {
            float f3 = this.deceleration + (customUnitConfig.isExtractor * f);
            if (f3 >= 1.0f) {
                PlayerTeam.b((BaseUnit) this);
                this.deceleration = 1.0f;
                this.movementAngle = 1.0f;
                PlayerTeam.c(this);
            } else {
                this.deceleration = f3;
                this.movementAngle = f3;
            }
        }
        if (!isAlive()) {
            if (this.deceleration < 1.0f) {
                if (customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTags != null) {
                    this.animationController.a(customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTags, 8);
                    this.animationController.a(f);
                } else if (customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTags != null) {
                    this.animationController.a(customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTags, 99);
                    this.animationController.currentTime = this.deceleration;
                    this.animationController.speedMultiplier = 0.0f;
                    this.animationController.a(f);
                }
            }
            Object[] objArrA2 = customUnitConfig.h.a();
            for (int i2 = customUnitConfig.h.a - 1; i2 >= 0; i2--) {
                ((com.corrodinggames.rts.game.units.custom.b.a) objArrA2[i2]).a(this, f);
            }
            boolean z2 = true;
            if ((this.deceleration < 1.0f && !customUnitConfig.canBeBuiltByUnit) || (this.unitTransportTarget != null && !customUnitConfig.canBeBuiltBy)) {
                z2 = false;
            }
            if (z2) {
                b(f, z);
                CustomUnitConfig customUnitConfig2 = this.unitConfig;
                return;
            }
            return;
        }
        Object[] objArrA3 = customUnitConfig.h.a();
        for (int i3 = customUnitConfig.h.a - 1; i3 >= 0; i3--) {
            ((com.corrodinggames.rts.game.units.custom.b.a) objArrA3[i3]).b(this, f);
        }
        if (this.frameAnimationPlaying) {
            this.frameAnimationPlaying = false;
            a(af.completeAndActive);
        }
        if (this.y.p != 0.0f && (this.currentHealth < this.maxHealth || this.y.p < 0.0f)) {
            this.currentHealth += this.y.p * f;
            if (this.currentHealth > this.maxHealth) {
                this.currentHealth = this.maxHealth;
            }
        }
        if (this.y.d != 0.0f) {
            if (!this.v) {
                f2 = customUnitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogic;
            } else {
                f2 = customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogic;
            }
            if (this.cB < this.y.d || f2 < 0.0f) {
                this.cB += f2 * f;
            }
            if (this.cB >= this.y.d) {
                this.cB = this.y.d;
                this.v = false;
            }
            if (this.cB <= 0.0f) {
                if (customUnitConfig.canNotBeGivenOrdersByPlayer) {
                    updateUnitAnimation();
                    return;
                }
                this.cB = 0.0f;
            }
        }
        if (this.unitEnergyMax != 0.0f) {
            if (this.y.h != 0.0f) {
                this.shield += this.y.h * f;
                if (this.shield > this.unitEnergyMax) {
                    this.shield = this.unitEnergyMax;
                }
            }
            if (this.shield < 0.0f) {
                this.shield = 0.0f;
            }
            if (this.unitShieldMax != 0.0f) {
                this.unitShieldMax -= (this.unitShieldMax * 0.02f) * f;
                this.unitShieldMax = Utility.distanceSq(this.unitShieldMax, 0.0f, customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogic * f);
                if (this.unitShieldMax > 50.0f) {
                    this.unitShieldMax = 50.0f;
                }
            }
        }
        this.unitEffectManager.a(f);
        CustomUnitConfig customUnitConfig3 = this.unitConfig;
        if (customUnitConfig3.f35fp) {
            BuilderUnit.updateTargetPriorityPoints(f, this);
        }
        if (customUnitConfig3.canBeBuiltByBuilder) {
            this.o += f;
            if (this.o > customUnitConfig3.canBeBuiltByNotTags - 0.1f) {
                this.o -= customUnitConfig3.canBeBuiltByNotTags;
                boolean z3 = customUnitConfig3.canBeBuiltByOrTagsOrLogic.read(this);
                if (this.p != z3) {
                    PlayerTeam.a((BaseUnit) this);
                    this.p = z3;
                    PlayerTeam.c(this);
                }
                if (this.p) {
                    customUnitConfig3.canBeBuiltByCommander.g(this);
                }
            }
        }
        if (customUnitConfig3.canBeBuiltByAndTags != null) {
            this.q += f;
            if (this.q >= customUnitConfig3.canBeBuiltByOrLogic) {
                this.q = 0.0f;
                customUnitConfig3.canBeBuiltByAndTags.writeToUnit(this);
            }
        }
        if (this.isRepairing) {
            this.animationController.a(customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTags, 3);
        } else if (!this.animationController.animationPlaying || this.animationController.currentAnimation == customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTags) {
            this.animationController.a(customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTags, 2);
        }
        if (customUnitConfig3.targetGroundOnlyLast) {
            if (customUnitConfig3.targetAllyTeam && gameEngine2.mouseScreenY) {
                if (this.rotation > 0.0f || (this.rotation < 0.0f && customUnitConfig3.targetEnemyTeam)) {
                    this.t += f;
                }
                if (this.t > 10.0f) {
                    this.t = 0.0f;
                    if (this.el && remove()) {
                        float f4 = this.rotationSpeed + 180.0f;
                        if (this.rotation < 0.0f) {
                            f4 += 180.0f;
                        }
                        float f5 = this.speed - 6.0f;
                        if (f5 < 4.0f) {
                            f5 = 4.0f;
                        }
                        gameEngine2.effectManager.createSmokeEffect(this.posX + (Utility.fastCos(f4) * f5), this.posY + (Utility.fastSin(f4) * f5), 0.0f, f4);
                    }
                }
            }
            if (gameEngine2.mouseScreenX && ((this.rotation > 0.0f || this.rotation < 0.0f) && this.el)) {
                this.frameAnimationSpeed += f;
                if (this.frameAnimationSpeed > customUnitConfig3.showOnMinimapToEnemies) {
                    this.frameAnimationSpeed = 0.0f;
                    if (this.rotation > 0.0f) {
                        if (customUnitConfig3.canBeAttacked != null) {
                            customUnitConfig3.canBeAttacked.a(this.posX, this.posY, this.posZ, this.rotationSpeed, this);
                        }
                    } else if (customUnitConfig3.isSelectable != null) {
                        float f6 = this.rotationSpeed;
                        if (customUnitConfig3.showOnMinimap) {
                            f6 += 180.0f;
                        }
                        customUnitConfig3.isSelectable.a(this.posX, this.posY, this.posZ, f6, this);
                    }
                    if (customUnitConfig3.canAttackCondition && ((this.rotation > 0.0f || customUnitConfig3.canAttackWhileGarrisoned) && !remove())) {
                        int i4 = 0;
                        while (i4 <= 1) {
                            float f7 = i4 == 0 ? -20 : 20;
                            float f8 = this.rotationSpeed + 180.0f;
                            if (this.rotation < 0.0f) {
                                f7 += 180.0f;
                                f8 += 180.0f;
                            }
                            Effect effectCreateMuzzleFlash = gameEngine2.effectManager.createMuzzleFlash(this.posX + (Utility.fastCos(this.rotationSpeed + 180.0f + f7) * (this.speed - 1.0f)), this.posY + (Utility.fastSin(this.rotationSpeed + 180.0f + f7) * (this.speed - 1.0f)), this.posZ, f8 + Utility.randomFloatInRange(-7.0f, 7.0f), 0);
                            if (effectCreateMuzzleFlash != null) {
                                effectCreateMuzzleFlash.P += Utility.randomFloatInRange(-0.15f, 0.15f);
                                effectCreateMuzzleFlash.Q += Utility.randomFloatInRange(-0.15f, 0.15f);
                            }
                            i4++;
                        }
                    }
                }
            }
        }
        if (customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags > 0) {
            if (customUnitConfig3.f18eY != 0.0f && this.transportedUnits.a > 0) {
                Object[] objArrA4 = this.transportedUnits.a();
                for (int i5 = 0; i5 < this.transportedUnits.a; i5++) {
                    BaseUnit baseUnit = (BaseUnit) objArrA4[i5];
                    if (baseUnit.currentHealth < baseUnit.maxHealth || customUnitConfig3.f18eY < 0.0f) {
                        baseUnit.currentHealth += customUnitConfig3.f18eY * f;
                        if (baseUnit.currentHealth > baseUnit.maxHealth) {
                            baseUnit.currentHealth = baseUnit.maxHealth;
                        }
                    }
                }
            }
            if (this.isUnloading && customUnitConfig3.f22fc.read(this)) {
                this.unknownFloat2 = Utility.trim(this.unknownFloat2, f);
                if (this.unknownFloat2 == 0.0f) {
                    this.unknownFloat2 = customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicAndTags;
                    if (this.transportedUnits.size() == 0) {
                        this.isUnloading = false;
                    } else {
                        g(false);
                        if (this.transportedUnits.size() == 0) {
                            this.isUnloading = false;
                        }
                    }
                }
            }
        }
        if (this.isRepairing) {
            this.s = 0.0f;
        } else {
            this.s += f;
        }
        if (customUnitConfig3.f26fg != UnitMovementType.AIR && this.parentEntity == null) {
            dF();
        }
        if ((customUnitConfig3.f26fg == UnitMovementType.OVER_CLIFF || customUnitConfig3.f26fg == UnitMovementType.OVER_CLIFF_WATER) && this.isRepairing) {
            if (isUnitTransportCategory()) {
                this.unknownFloat1 = 0.7f;
            } else {
                this.unknownFloat1 = 1.0f;
            }
        }
        if (customUnitConfig3.f26fg == UnitMovementType.AIR) {
            this.frameAnimationTimer += 2.0f * f;
            if (this.frameAnimationTimer > 360.0f) {
                this.frameAnimationTimer -= 360.0f;
            }
            boolean zIsBuildingSelectable = isBuildingSelectable();
            boolean z4 = false;
            if (customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogic) {
                boolean zCK = isMoving();
                if (!this.isRepairing && !zCK && this.s > 3.0f && (!customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogic || aq())) {
                    z4 = true;
                }
            }
            if (this.parentEntity == null) {
                if (z4) {
                    if (customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic < 0.0f) {
                        fAbs3 = (Utility.abs(this.posZ - 2.0f) * 0.05f * 0.4f) + 0.2f;
                    } else {
                        fAbs3 = customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic;
                    }
                    this.posZ = Utility.distanceSq(this.posZ, 2.0f, fAbs3 * f);
                } else {
                    float fFastSin = this.y.q + (Utility.fastSin(this.frameAnimationTimer) * customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic);
                    if (customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic < 0.0f) {
                        fAbs2 = (Utility.abs(this.posZ - 2.0f) * 0.05f * 0.4f) + 0.2f;
                    } else {
                        fAbs2 = customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic;
                    }
                    this.posZ = Utility.distanceSq(this.posZ, fFastSin, Utility.clamp(fAbs2, (Utility.abs(this.posZ - fFastSin) * 0.05f * 0.3f) + 0.1f) * f);
                }
                if (zIsBuildingSelectable != isBuildingSelectable()) {
                    this.ay = true;
                    dF();
                }
            }
        } else {
            float f9 = this.y.q - customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic;
            if (this.posZ < f9) {
                this.posZ += 0.2f * f;
                if (this.posZ >= f9) {
                    this.posZ = f9;
                }
            }
            if ((this.y.q != 0.0f || customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic != 0.0f || this.posZ > 0.0f) && this.parentEntity == null) {
                float fFastSin2 = this.y.q;
                if (customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic != 0.0f) {
                    this.frameAnimationTimer += 2.0f * f;
                    if (this.frameAnimationTimer > 360.0f) {
                        this.frameAnimationTimer -= 360.0f;
                    }
                    fFastSin2 += Utility.fastSin(this.frameAnimationTimer) * customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic;
                }
                if (customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic < 0.0f) {
                    fAbs = (Utility.abs(this.posZ - 2.0f) * 0.05f * 0.4f) + 0.2f;
                } else {
                    fAbs = customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsAndLogic;
                }
                this.posZ = Utility.distanceSq(this.posZ, fFastSin2, Utility.clamp(fAbs, (Utility.abs(this.posZ - fFastSin2) * 0.05f * 0.3f) + 0.1f) * f);
                boolean z5 = false;
                if (this.posZ > this.y.q + customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic + 1.0f) {
                    this.frameAnimationDelay += customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsAndLogicOrTagsOrLogic * f;
                    if (this.posZ < 0.0f) {
                        this.frameAnimationDelay = Utility.clamp(this.frameAnimationDelay, 0.2f);
                    }
                    this.posZ -= this.frameAnimationDelay * f;
                    if (this.frameAnimationDelay > 1.5d) {
                        this.unitAnimationRotation += f;
                        if (this.unitAnimationRotation > 0.5d) {
                            this.unitAnimationRotation = 0.0f;
                            Effect effectCreateEffectInternal3 = gameEngine2.effectManager.createEffectInternal(this.posX + Utility.randomFloatInRange(-this.speed, this.speed), this.posY + Utility.randomFloatInRange(-this.speed, this.speed), this.posZ, EffectType.custom, false, EffectQuality.high);
                            if (effectCreateEffectInternal3 != null) {
                                effectCreateEffectInternal3.aq = 0;
                                effectCreateEffectInternal3.ap = 0;
                                effectCreateEffectInternal3.ar = (short) 2;
                                effectCreateEffectInternal3.r = true;
                                effectCreateEffectInternal3.s = true;
                                effectCreateEffectInternal3.t = 40.0f;
                                effectCreateEffectInternal3.an = true;
                                effectCreateEffectInternal3.P = 0.1f;
                                effectCreateEffectInternal3.R = 0.0f;
                                effectCreateEffectInternal3.u = true;
                                effectCreateEffectInternal3.E = 0.4f;
                                effectCreateEffectInternal3.W = 380.0f;
                                effectCreateEffectInternal3.V = effectCreateEffectInternal3.W;
                                effectCreateEffectInternal3.G = 0.8f;
                                effectCreateEffectInternal3.F = 1.7f;
                                effectCreateEffectInternal3.as = false;
                                effectCreateEffectInternal3.P += Utility.randomFloatInRange(-0.04f, 0.04f);
                                effectCreateEffectInternal3.Q += Utility.randomFloatInRange(-0.04f, 0.04f);
                            }
                        }
                    }
                    if (this.posZ <= this.y.q + customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic + 1.0f) {
                        if (this.frameAnimationDelay > 2.0f) {
                            z5 = true;
                        }
                        if (this.posZ < this.y.q + customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic) {
                            this.posZ = this.y.q + customUnitConfig3.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsOrLogic;
                        }
                        this.frameAnimationDelay = 0.0f;
                    }
                } else {
                    if (this.frameAnimationDelay > 2.0f) {
                        z5 = true;
                    }
                    this.frameAnimationDelay = 0.0f;
                }
                if (z5 && (effectCreateSmallExplosion = gameEngine2.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ, 0)) != null) {
                    effectCreateSmallExplosion.G = 0.8f;
                    effectCreateSmallExplosion.F = 1.4f;
                    effectCreateSmallExplosion.V = 60.0f;
                    effectCreateSmallExplosion.W = effectCreateSmallExplosion.V;
                }
            }
        }
        boolean z6 = false;
        boolean z7 = false;
        if (customUnitConfig3.isFactory) {
            z7 = true;
        }
        if (this.customUnitCOnfig != null && this.customUnitCOnfig.isFactory) {
            z7 = true;
        }
        if (z7) {
            AbstractUnitAction abstractUnitActionD = this.unitEffectManager.d();
            boolean zL = false;
            if (abstractUnitActionD != null) {
                if (abstractUnitActionD instanceof C0004g) {
                    C0004g c0004g = (C0004g) abstractUnitActionD;
                    CustomActionConfig customActionConfig = c0004g.a;
                    boolean z8 = false;
                    zL = c0004g.L();
                    if (customActionConfig.spawnUnitType != null && (unitTypeC = customActionConfig.spawnUnitType.c()) != null && (unitTypeC instanceof CustomUnitConfig)) {
                        z6 = true;
                        if (unitTypeC != customUnitConfig3) {
                            if (this.customUnitCOnfig != null) {
                                PlayerTeam.b((BaseUnit) this);
                                a(this.customUnitCOnfig, false, false, this.attachmentPoints);
                                this.customUnitCOnfig = null;
                                this.attachmentPoints = null;
                                customUnitConfig3 = this.unitConfig;
                                PlayerTeam.c(this);
                            }
                            PlayerTeam.b((BaseUnit) this);
                            this.customUnitCOnfig = customUnitConfig3;
                            this.attachmentPoints = customActionConfig.setUnitData;
                            a((CustomUnitConfig) unitTypeC, false, false, customActionConfig.setUnitData);
                            customUnitConfig3 = this.unitConfig;
                            PlayerTeam.c(this);
                        }
                    }
                    if (customActionConfig.animationSpeed != null) {
                        float fFloatValue = customActionConfig.animationSpeed.floatValue();
                        if (customActionConfig.isAnimation3) {
                            float f10 = this.posX;
                            float f11 = this.posY;
                            com.corrodinggames.rts.game.units.d.Projectile projectileB = this.unitEffectManager.b();
                            if (projectileB != null) {
                                float f12 = Float.MIN_VALUE;
                                float f13 = Float.MIN_VALUE;
                                if (projectileB.i != null) {
                                    f12 = projectileB.i.posX;
                                    f13 = projectileB.i.posY;
                                } else if (projectileB.h != null) {
                                    f12 = projectileB.h.a;
                                    f13 = projectileB.h.b;
                                }
                                if (f12 > Float.MIN_VALUE) {
                                    fFloatValue += Utility.getAngleBetweenPoints(f10, f11, f12, f13);
                                }
                            }
                        }
                        if (customActionConfig.animation == null) {
                            fA = a(f, fFloatValue, true, customActionConfig.isAnimation);
                        } else {
                            int i6 = customActionConfig.animation.rotationSpeed;
                            fA = a(f, fFloatValue, i6);
                            UnitMovementData unitMovementData = this.movementLevels[i6];
                            unitMovementData.b(5);
                            unitMovementData.targetY = unitMovementData.targetX;
                        }
                        if (customActionConfig.isAnimation2 && Utility.abs(fA) > 5.0f) {
                            z8 = true;
                        }
                    }
                    if (customActionConfig.animationReference != null && !z8) {
                        this.animationController.a(customActionConfig.animationReference.b(), 10);
                    }
                    if (z8) {
                        this.unitEffectManager.e = 0.0f;
                    }
                }
                if (customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTags != null && abstractUnitActionD.getUnitType() != null && this.unitEffectManager.e >= customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTags.q) {
                    this.animationController.a(customUnitConfig3.canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTags, 5);
                }
            }
            this.frameAnimationLooping = zL;
            if (this.frameAnimationLooping) {
                this.velocityX = 0.0f;
                this.velocityY = 0.0f;
                this.rotation = 0.0f;
            }
        }
        if (this.customUnitCOnfig != null && !z6) {
            PlayerTeam.b((BaseUnit) this);
            a(this.customUnitCOnfig, false, false, this.attachmentPoints);
            this.customUnitCOnfig = null;
            this.attachmentPoints = null;
            CustomUnitConfig customUnitConfig4 = this.unitConfig;
            PlayerTeam.c(this);
        }
        this.animationController.a(f);
        b(f, z);
        CustomUnitConfig customUnitConfig5 = this.unitConfig;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cy */
    public float getResourceGenerationRate() {
        int i = this.unitConfig.canBeBuiltByCommander.b;
        if (!this.p) {
            return 0.0f;
        }
        return i * this.unitConfig.canBeBuiltByOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cz */
    public com.corrodinggames.rts.game.units.custom.e.f getUnitAIPathfindResult() {
        if (!this.p) {
            return com.corrodinggames.rts.game.units.custom.e.f.a;
        }
        return this.unitConfig.canBeBuiltByCondition;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cA */
    public com.corrodinggames.rts.game.units.custom.e.f getUnitRotationData() {
        if (!this.p) {
            return com.corrodinggames.rts.game.units.custom.e.f.a;
        }
        return this.unitConfig.canBeBuiltByTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean a(int i, BaseUnit baseUnit, boolean z, boolean z2) {
        return a(this.unitConfig.f62fQ[i], i, baseUnit, z, z2);
    }

    public final boolean a(bn bnVar, int i, float f, float f2, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, f, f2);
        if (fDistanceSq > bnVar.minRange2) {
            if (this.team == gameEngine.playerTeam) {
                gameEngine.gameUI.showMediumPriorityMessage("Location too far");
                return false;
            }
            return false;
        }
        if (fDistanceSq < bnVar.ah) {
            if (this.team == gameEngine.playerTeam) {
                gameEngine.gameUI.showMediumPriorityMessage("Location too close");
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean a(bn bnVar, int i, BaseUnit baseUnit, boolean z, boolean z2) {
        float f;
        if (!z && (bnVar.canSpawn2 || z2)) {
            float fDistanceSq = Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY);
            if (fDistanceSq > bnVar.minRange2 || fDistanceSq < bnVar.ah) {
                return false;
            }
        }
        if (!bnVar.canSpawn) {
            return true;
        }
        if (bnVar.ai != -1.0f) {
            if (bnVar.w != -1) {
                f = this.movementLevels[bnVar.w].targetX + bnVar.shootSpeed;
            } else {
                f = this.rotationSpeed + bnVar.shootSpeed;
            }
            if (Utility.abs(Utility.endsWith(f, Utility.getAngleBetweenPoints(this.posX, this.posY, baseUnit.posX, baseUnit.posY), 360.0f)) > bnVar.ai) {
                return false;
            }
        }
        if (bnVar.spawnLogicCondition5 != null && !bnVar.spawnLogicCondition5.read(this)) {
            return false;
        }
        if (bnVar.animationSet != null && !AnimationTag.a(bnVar.animationSet, baseUnit.getUnitCombatAnimation())) {
            return false;
        }
        if (bnVar.animationSet2 != null && AnimationTag.a(bnVar.animationSet2, baseUnit.getUnitCombatAnimation())) {
            return false;
        }
        if (baseUnit.isBuildingSelectable()) {
            if (bnVar.spawnLogicCondition != null) {
                return bnVar.spawnLogicCondition.read(this);
            }
            return true;
        }
        if (baseUnit.hasBuildingAttackRange()) {
            if (bnVar.spawnLogicCondition3 != null) {
                return bnVar.spawnLogicCondition3.read(this);
            }
            return true;
        }
        if (bnVar.spawnLogicCondition4 != null && !bnVar.spawnLogicCondition4.read(this) && !baseUnit.checkTransportSlots()) {
            return false;
        }
        if (bnVar.spawnLogicCondition2 != null) {
            return bnVar.spawnLogicCondition2.read(this);
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        bn bnVar = this.unitConfig.f62fQ[i];
        if (!bnVar.B || !a(bnVar, i, baseUnit, false, false)) {
            return;
        }
        for (int i2 = 0; i2 < this.unitConfig.f62fQ.length; i2++) {
            bn bnVar2 = this.unitConfig.f62fQ[i2];
            if (bnVar2 != null && i2 != i && bnVar2.linkedTurret != null && bnVar2.linkedTurret == bnVar && this.movementLevels[i2].rotation < 9000.0f - ((getHeavyTankAttackDamage(i) * 0.5f) - bnVar2.n)) {
                this.movementLevels[i2].rotation = 0.0f;
            }
        }
        if (bnVar.w != -1) {
            bn bnVar3 = this.unitConfig.f62fQ[bnVar.w];
            if (!bnVar3.B && bnVar3.p != 0.0f) {
                this.movementLevels[bnVar.w].rotation = getHeavyTankAttackDamage(bnVar.w) + t(bnVar.w);
            }
        }
        this.animationController.a(this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTags, 11, true);
        b(bnVar);
        a(baseUnit, -1.0f, -1.0f, i, (bh) null, 0);
    }

    public boolean a(bn bnVar) {
        if (bnVar.u > 0.0f && (bnVar.u > this.cB || this.v)) {
            return false;
        }
        if (bnVar.shootEffect != null && !bnVar.shootEffect.b(this)) {
            return false;
        }
        return true;
    }

    public void b(bn bnVar) {
        if (bnVar.u > 0.0f) {
            this.cB -= bnVar.u;
            if (this.cB < bnVar.u && this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogic) {
                this.v = true;
            }
        }
        if (bnVar.shootEffect != null) {
            bnVar.shootEffect.a(this);
        }
    }

    public static Projectile a(BaseUnit baseUnit, int i, bh bhVar, float f, float f2, float f3, float f4) {
        Projectile projectileA = Projectile.a(baseUnit, f, f2, f3, i);
        a(projectileA, baseUnit, i, bhVar, f, f2, f3, f4);
        return projectileA;
    }

    public static void a(Projectile projectile, BaseUnit baseUnit, int i, bh bhVar, float f, float f2, float f3, float f4) {
        Effect effectCreateLightEffect;
        GameEngine gameEngine = GameEngine.getInstance();
        projectile.az = f4;
        projectile.aT = f4;
        if (baseUnit == null) {
            throw new RuntimeException("Source cannot be null");
        }
        projectile.g = bhVar;
        projectile.G = bhVar.aI;
        projectile.aR = bhVar.aJ;
        projectile.U = bhVar.b;
        projectile.Y = bhVar.c;
        if (!bhVar.aN && (baseUnit instanceof CustomUnit)) {
            CustomUnit customUnit = (CustomUnit) baseUnit;
            projectile.U *= customUnit.y.f;
            projectile.Y *= customUnit.y.f;
        }
        projectile.Z = bhVar.i;
        if (bhVar.l) {
            projectile.aa = false;
            projectile.ab = true;
        } else {
            projectile.aa = !bhVar.k;
        }
        projectile.ac = bhVar.n;
        if (bhVar.m) {
            projectile.ad = true;
            projectile.ae = false;
        }
        projectile.D = bhVar.p;
        projectile.aY = bhVar.q;
        projectile.aZ = bhVar.r;
        if (bhVar.o < 0.5d) {
            projectile.C = true;
        } else {
            projectile.H = bhVar.o;
        }
        projectile.h = bhVar.v;
        projectile.i = bhVar.u;
        projectile.t = bhVar.w;
        if (bhVar.aM != 0.0f) {
            projectile.t += Utility.getDeterministicRandomInt((GameObject) baseUnit, (int) ((-bhVar.aM) * 100.0f), (int) (bhVar.aM * 100.0f), 1) / 100.0f;
        }
        if (bhVar.T && i != -1) {
            projectile.au = baseUnit;
            if (baseUnit instanceof UnitEntity) {
                projectile.av = i;
                Vector3D attackRange = ((UnitEntity) baseUnit).getAttackRange(i);
                projectile.aw = attackRange.a;
                projectile.ax = attackRange.b;
                projectile.ay = baseUnit.posZ + attackRange.c;
            } else {
                projectile.aw = baseUnit.posX;
                projectile.ax = baseUnit.posY;
                projectile.ay = baseUnit.posZ;
            }
        }
        projectile.w = bhVar.D;
        projectile.u = bhVar.E;
        projectile.v = bhVar.F;
        projectile.af = bhVar.aO;
        projectile.ag = bhVar.aP;
        projectile.ah = bhVar.aQ;
        projectile.ai = bhVar.aR;
        projectile.ak = bhVar.aS;
        projectile.al = bhVar.aT;
        projectile.am = bhVar.aU;
        projectile.an = bhVar.aV;
        if (bhVar.aW > 0.0f) {
            projectile.ao = true;
            projectile.W = bhVar.aW;
            projectile.X = projectile.W;
        }
        projectile.ar = bhVar.aE;
        if (bhVar.aG != 0.0f) {
            float f5 = bhVar.aH;
            int iA = Color.a(projectile.ar);
            int iB = (int) (Color.b(projectile.ar) * f5);
            int iC = (int) (Color.c(projectile.ar) * f5);
            int iD = (int) (Color.d(projectile.ar) * f5);
            int teamUnitCount = baseUnit.team.getTeamUnitCount();
            projectile.ar = Color.a(iA, Utility.distance((int) (iB + (Color.b(teamUnitCount) * bhVar.aG)), 0, 255), Utility.distance((int) (iC + (Color.c(teamUnitCount) * bhVar.aG)), 0, 255), Utility.distance((int) (iD + (Color.d(teamUnitCount) * bhVar.aG)), 0, 255));
        }
        projectile.P = bhVar.x;
        projectile.R = bhVar.y;
        projectile.S = !bhVar.A;
        projectile.Q = bhVar.z;
        if (bhVar.B != null) {
            projectile.P = (short) 0;
            projectile.R = (short) 0;
        }
        projectile.x = bhVar.aF;
        projectile.m = bhVar.s;
        projectile.A = bhVar.I;
        projectile.M = bhVar.V;
        projectile.B = bhVar.W;
        projectile.aH = bhVar.ae;
        projectile.aG = bhVar.aw;
        projectile.aM = bhVar.af;
        if (bhVar.ai != null) {
            bhVar.ai.a(projectile.posX, projectile.posY, projectile.posZ, projectile.az, projectile);
        }
        if (bhVar.ao != -1) {
            boolean z = false;
            Effect effect = projectile.aP;
            if (effect != null && effect.b == projectile && effect.d && effect != null) {
                if (effect.V < 150.0f) {
                    effect.V = 200.0f;
                }
                z = true;
            }
            if (!z && (effectCreateLightEffect = gameEngine.effectManager.createLightEffect(projectile, bhVar.ao, bhVar.ap)) != null) {
                if (bhVar.aq) {
                    effectCreateLightEffect.c = true;
                }
                if (bhVar.L) {
                    projectile.aP = effectCreateLightEffect;
                }
            }
        }
        projectile.aQ = bhVar.ar;
        if (bhVar.as != -1.0f) {
            projectile.aI = bhVar.as;
        }
        if (bhVar.at != -1.0f) {
            projectile.aJ = bhVar.at;
        }
        projectile.aL = -1.0f;
        if (bhVar.au != -1.0f) {
            projectile.r = bhVar.au;
        }
        projectile.s = bhVar.av;
        if (bhVar.aZ != null) {
        }
        projectile.aE = bhVar.bd;
        projectile.em = baseUnit.em;
        if (projectile.em < 4 && f3 >= -1.0f) {
            projectile.em = 4;
        }
        if (bhVar.U) {
            projectile.em = 1;
        }
    }

    public Projectile a(BaseUnit baseUnit, float f, float f2, int i, bh bhVar, int i2) {
        bh bhVar2;
        GameEngine gameEngine = GameEngine.getInstance();
        bn bnVar = this.unitConfig.f62fQ[i];
        if (bnVar.animationReference != null) {
            this.animationController.a(bnVar.animationReference.b(), 6, true);
        }
        if (bnVar.shootSpeed5 > 0.0f) {
            setBuiltPercentage(bnVar.shootSpeed5);
        }
        if (bnVar.actionHandler != null) {
            bnVar.actionHandler.a(this, new PointF(f, f2), baseUnit, i2 + 1, 0);
        }
        if (bhVar == null) {
            bhVar2 = this.unitConfig.f63fR[bnVar.a(this)];
        } else {
            bhVar2 = bhVar;
        }
        PointF shadowTexture = getShadowTexture(i);
        Vector3D attackRange = getAttackRange(i);
        if (bnVar.rotationSpeed5 > 0) {
            for (int i3 = 0; i3 < bnVar.rotationSpeed5; i3++) {
                if (this.transportedUnits != null && this.transportedUnits.size() > 0) {
                    BaseUnit baseUnit2 = (BaseUnit) this.transportedUnits.remove(this.transportedUnits.size() - 1);
                    UnitMovementData unitMovementData = this.movementLevels[i];
                    com.corrodinggames.rts.gameFramework.utility.y.a(baseUnit2, this);
                    baseUnit2.posX = attackRange.a;
                    baseUnit2.posY = attackRange.b;
                    baseUnit2.rotationSpeed = unitMovementData.targetX;
                    if (baseUnit2 instanceof UnitEntity) {
                        UnitEntity unitEntity = (UnitEntity) baseUnit2;
                        unitEntity.az();
                        if (baseUnit != null) {
                            unitEntity.n(baseUnit);
                        } else {
                            unitEntity.e(f, f2);
                        }
                    }
                }
            }
        }
        Projectile projectileA = null;
        if (bhVar2.L && bhVar == null) {
            if (this.G == null) {
                this.G = new Projectile[31];
            }
            if (this.G[i] != null && !this.G[i].ej) {
                projectileA = this.G[i];
                projectileA.a(this, attackRange.a, attackRange.b, this.posZ + attackRange.c);
                if (!bhVar2.N && projectileA.ap != null) {
                    projectileA.ap.clear();
                }
            }
        }
        this.unitFlags4 = (int) (this.unitFlags4 + 1 + this.objectId);
        float f3 = this.movementLevels[i].targetX;
        boolean z = false;
        if (projectileA == null) {
            projectileA = Projectile.a(this, attackRange.a, attackRange.b, this.posZ + attackRange.c, i);
            if (bhVar2.L && bhVar == null) {
                this.G[i] = projectileA;
            }
        } else {
            projectileA.g = bhVar2;
            z = true;
        }
        a(projectileA, this, i, bhVar2, attackRange.a, attackRange.b, this.posZ + attackRange.c, f3);
        bhVar2.a(this, projectileA, baseUnit, f, f2, getHeavyTankMovementSpeed());
        if (!z && bhVar2.R == 0.0f && bhVar2.S == 0.0f) {
            projectileA.K = shadowTexture.a;
            projectileA.L = shadowTexture.b;
        }
        if (bnVar.spawnCount != null) {
            gameEngine.effectManager.createLightEffect(attackRange.a, attackRange.b, this.posZ + attackRange.c, bnVar.spawnCount.intValue());
        }
        if (bnVar.spawnList != null) {
            bnVar.spawnList.a(attackRange.a, attackRange.b, this.posZ + attackRange.c, this.movementLevels[i].targetX, this);
        }
        if (bnVar.sound != null) {
            bnVar.sound.a(attackRange.a, attackRange.b, 1.0f + Utility.randomFloatInRange(-0.07f, 0.07f));
        }
        if (this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTagsAndLogic) {
            this.attackTarget = null;
        }
        if (bnVar.canTargetAir3) {
            this.movementLevels[i].targetUnit = null;
        }
        if (this.unitConfig.isConstructionBox && !this.isDestroyed) {
            updateUnitAnimation();
        }
        if (this.unitConfig.canNotBeDirectlyAttacked && !this.isDestroyed) {
            renderUnit();
            this.isDestroyed = true;
        }
        return projectileA;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return this.y.i;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: y */
    public int getRepairRange() {
        if (this.y.o != -1) {
            return this.y.o;
        }
        return super.getRepairRange();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: u */
    public int setHeight(BaseUnit baseUnit) {
        int unitProperty = baseUnit.r().getUnitProperty(this);
        if (this.unitConfig.f7aX != -1) {
            if (this.unitConfig.f8aY) {
                int i = (int) (this.unitConfig.f7aX + this.speed);
                if (baseUnit != null) {
                    i = (int) (i + baseUnit.speed);
                }
                return i + unitProperty;
            }
            return this.unitConfig.f7aX + unitProperty;
        }
        return getRepairRange() + unitProperty;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public int v(BaseUnit baseUnit) {
        int unitProperty = baseUnit.r().getUnitProperty(this);
        if (this.unitConfig.isExperimental != -1) {
            if (this.unitConfig.isBuilding) {
                int i = (int) (this.unitConfig.isExperimental + this.speed);
                if (baseUnit != null) {
                    i = (int) (i + baseUnit.speed);
                }
                return i + unitProperty;
            }
            return this.unitConfig.isExperimental + unitProperty;
        }
        return getRepairRange() + unitProperty;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean w(BaseUnit baseUnit) {
        return this.unitConfig.isBuilding;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean x(BaseUnit baseUnit) {
        return this.unitConfig.f8aY;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cx */
    public float getUnitAIPathfindMemory() {
        return this.y.r;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: c */
    public float getUnitDistanceToTarget(BaseUnit baseUnit) {
        return this.unitConfig.fogOfWarSightRange;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: z */
    public float calculateUnitSpeed(BaseUnit baseUnit) {
        float unitHealthPercent = this.unitConfig.fogOfWarSightRangeWhileNotBuilt;
        if (baseUnit.getUnitHealthPercent() > 0.0f) {
            unitHealthPercent = baseUnit.getUnitHealthPercent() * this.unitConfig.useBuildingSmoke;
        }
        return unitHealthPercent;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float f(BaseUnit baseUnit) {
        return this.unitConfig.buildingToFootprintOffsetX;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b */
    public float getDistanceToTarget(BaseUnit baseUnit) {
        return this.unitConfig.buildingToFootprintOffsetY;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return this.y.j * this.unknownFloat1;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aZ */
    public float getUnitMaxSpeed() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: ba */
    public float getUnitScale() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return this.y.k;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        bn bnVar = this.unitConfig.f62fQ[i];
        if (bnVar.rotationSpeed2 != null) {
            return bnVar.rotationSpeed2.floatValue();
        }
        return this.unitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float x(int i) {
        return this.unitConfig.f62fQ[i].Q;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: w */
    public float getTurretTurnSpeed(int i) {
        return this.unitConfig.f62fQ[i].V;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float y(int i) {
        return this.unitConfig.f62fQ[i].W;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cD */
    public float getMaxHealth() {
        return this.unitConfig.targetOwnTeam * this.currentFrameTime;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float p(int i) {
        return this.unitConfig.targetNeutralTeam;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: d */
    public float getUnitArmorRating(boolean z) {
        if (!this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicAndTags) {
            return 0.0f;
        }
        if (z && this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTags) {
            return this.movementLevels[this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].targetX + 90.0f;
        }
        if (this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTags) {
            return this.movementLevels[this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].targetX + 90.0f;
        }
        return super.getUnitArmorRating(z);
    }

    static {
        for (int i = 0; i < 10; i++) {
            dX.add(new CustomUnitEventData());
        }
        dY = true;
        dZ = new HashMap();
        ea = 0;
        eb = VariableScope.nullOrMissingString;
        ec = new PointF();
        ee = new Vector3D();
        ef = new PointF();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cY */
    public PointF getUnitAIPosition() {
        PointF pointF = H;
        CustomUnitConfig customUnitConfig = this.unitConfig;
        if (customUnitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTags && this.movementLevels[customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].rotation != 0.0f && customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogic.p != 0.0f) {
            pointF.a(canTransportUnitType(customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic));
            pointF.b(-this.posX, -this.posY);
            return pointF;
        }
        pointF.a = 0.0f;
        pointF.b = 0.0f;
        return pointF;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aP */
    public PointF getUnitPosition() {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        PointF unitAIPosition = getUnitAIPosition();
        I.a = unitAIPosition.a + customUnitConfig.canBeBuiltByOrTagsAndLogicOrTagsOrLogic;
        I.b = unitAIPosition.b + customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsAndLogic;
        return I;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        Texture transportUnloadPosition;
        float fClamp;
        float f2;
        CustomUnitConfig customUnitConfig = this.unitConfig;
        boolean z = this.isDestroyed;
        if (this.legInstances != null && !z) {
            com.corrodinggames.rts.game.units.custom.b.h.a(this, f, false, false);
        }
        GameEngine gameEngine = GameEngine.getInstance();
        GraphicsEngine graphicsEngine = gameEngine.graphicsEngine2;
        Paint unitPaint = getUnitPaint();
        float maxHealth = getMaxHealth();
        PointF unitAIPosition = getUnitAIPosition();
        aQ();
        int i = customUnitConfig.i.a;
        if (i > 0) {
            Object[] objArrA = customUnitConfig.i.a();
            for (int i2 = i - 1; i2 >= 0; i2--) {
                ((com.corrodinggames.rts.game.units.custom.b.a) objArrA[i2]).d(this, f);
            }
        }
        if (this.ew) {
            float f3 = (this.posX + unitAIPosition.a) - gameEngine.mapHeight;
            float f4 = ((this.posY + unitAIPosition.b) - gameEngine.worldWidth) - this.posZ;
            if (maxHealth != 1.0f) {
                graphicsEngine.k();
                graphicsEngine.a(maxHealth, maxHealth, f3, f4);
            }
            graphicsEngine.a(this.baseTexture, f3, f4, getUnitArmorRating(false) - 90.0f, unitPaint);
            if (maxHealth != 1.0f) {
                graphicsEngine.l();
            }
        } else {
            RectF unitBounds = getUnitBounds();
            float f5 = unitAIPosition.a;
            float f6 = unitAIPosition.b - this.posZ;
            unitBounds.a += f5;
            unitBounds.b += f6;
            unitBounds.c += f5;
            unitBounds.d += f6;
            Rect heavyTankBounds = getHeavyTankBounds(false);
            float f7 = (unitBounds.a + unitBounds.c) * 0.5f;
            float f8 = (unitBounds.b + unitBounds.d) * 0.5f;
            graphicsEngine.k();
            if (maxHealth != 1.0f) {
                graphicsEngine.a(maxHealth, maxHealth, f7, f8);
            }
            graphicsEngine.a(getUnitArmorRating(false), f7, f8);
            graphicsEngine.a(this.baseTexture, heavyTankBounds, unitBounds, unitPaint);
            graphicsEngine.l();
        }
        if (i > 0) {
            Object[] objArrA2 = customUnitConfig.i.a();
            for (int i3 = i - 1; i3 >= 0; i3--) {
                ((com.corrodinggames.rts.game.units.custom.b.a) objArrA2[i3]).e(this, f);
            }
        }
        com.corrodinggames.rts.gameFramework.utility.y.a((UnitEntity) this);
        if (this.legInstances != null && !z && customUnitConfig.energyStartPercentage) {
            com.corrodinggames.rts.game.units.custom.b.h.a(this, f, true, false);
        }
        if (canMove() && customUnitConfig.f67fV != null && !z) {
            float muzzlePoint = this.movementLevels[customUnitConfig.f67fV.rotationSpeed].speed / getMuzzlePoint(customUnitConfig.f67fV.rotationSpeed);
            if (muzzlePoint != 0.0f) {
                boolean z2 = true;
                boolean zY = Y();
                if (zY && customUnitConfig.createNeutral) {
                    z2 = false;
                } else if (!zY && customUnitConfig.showActionsAndWaypoints) {
                    z2 = false;
                }
                if (z2 && customUnitConfig.f62fQ[customUnitConfig.f67fV.rotationSpeed].texture2 == null) {
                    Vector3D vector3DBn = bn();
                    gameEngine.graphicsEngine2.k();
                    gameEngine.graphicsEngine2.b(vector3DBn.a - gameEngine.mapHeight, ((vector3DBn.b - vector3DBn.c) - gameEngine.worldWidth) - this.posZ);
                    gameEngine.graphicsEngine2.a(muzzlePoint, muzzlePoint);
                    if (zY) {
                        gameEngine.graphicsEngine2.a(BuilderUnit.builderDechargeTexture, 0.0f, 0.0f, (Paint) null);
                    } else {
                        gameEngine.graphicsEngine2.a(BuilderUnit.builderChargeTexture, 0.0f, 0.0f, (Paint) null);
                    }
                    gameEngine.graphicsEngine2.l();
                }
            }
        }
        if (customUnitConfig.f61fP && !z) {
            int techLevel = getTechLevel();
            for (int i4 = 0; i4 < techLevel; i4++) {
                float muzzlePoint2 = this.movementLevels[i4].speed / getMuzzlePoint(i4);
                bn bnVar = customUnitConfig.f62fQ[i4];
                if (bnVar != null && muzzlePoint2 != 0.0f && bnVar.texture2 != null) {
                    com.corrodinggames.rts.gameFramework.utility.y.a(this, bnVar.texture2, muzzlePoint2, i4);
                }
            }
        }
        if (!z && this.shield > 0.0f && this.energy == 0.0f && (transportUnloadPosition = getTransportUnloadPosition()) != null) {
            if (!customUnitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogic) {
                fClamp = 0.0f + 0.09f + ((this.shield / this.unitEnergyMax) * 0.4f) + ((Utility.clamp(this.unitShieldMax, 50.0f) / 50.0f) * 0.5f);
            } else {
                float fClamp2 = 0.0f + ((Utility.clamp(this.unitShieldMax, 50.0f) / 50.0f) * 0.5f);
                float f9 = this.unitShieldMax;
                if (f9 > 5.0f) {
                    f9 = 5.0f;
                }
                fClamp = fClamp2 + ((f9 / 5.0f) * 0.2f);
            }
            if (fClamp > 0.0f) {
                if (fClamp > 1.0f) {
                    fClamp = 1.0f;
                }
                if (this.J == null) {
                    this.J = com.corrodinggames.rts.gameFramework.utility.y.a();
                }
                Paint paint = this.J;
                paint.a((int) (fClamp * 255.0f), 255, 255, 255);
                float f10 = this.posX - gameEngine.mapHeight;
                float f11 = (this.posY - gameEngine.worldWidth) - this.posZ;
                if (!customUnitConfig.energyRegenWhenRecharging) {
                    f2 = ((customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogicAndTags * 2) / 87.0f) * 1.25f;
                } else {
                    f2 = ((customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogicAndTags * 2) / transportUnloadPosition.p) * 1.25f;
                }
                gameEngine.graphicsEngine2.k();
                gameEngine.graphicsEngine2.a(f2, f2, f10, f11);
                gameEngine.graphicsEngine2.a(transportUnloadPosition, f10, f11, getUnitArmorRating(false) - 90.0f, paint);
                gameEngine.graphicsEngine2.l();
            }
        }
        if (i > 0) {
            Object[] objArrA3 = customUnitConfig.i.a();
            for (int i5 = i - 1; i5 >= 0; i5--) {
                ((com.corrodinggames.rts.game.units.custom.b.a) objArrA3[i5]).c(this, f);
            }
            return true;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: T */
    public Texture getTransportUnloadPosition() {
        return this.unitConfig.energyRegen;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bi */
    public boolean isUnitGenerator() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogicOrTagsAndLogicAndTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bj */
    public boolean isUnitConverter() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicOrTagsAndLogic;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: ag */
    public boolean isStealth() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogicAndTags.read(this);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: af */
    public boolean isHeavyTankAggressive() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogicOrTags.read(this);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: ae */
    public boolean isUnitDefensive() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicOrTags.read(this);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: ah */
    public boolean isUnitFlying() {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicAndTags == null) {
            return true;
        }
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogicAndTags.read(this);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean k(BaseUnit baseUnit) {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicOrTags) {
            if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicAndTags != null && !AnimationTag.a(customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogicAndTags, baseUnit.getUnitCombatAnimation())) {
                return false;
            }
            if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicOrTags != null && AnimationTag.a(customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicOrTags, baseUnit.getUnitCombatAnimation())) {
                return false;
            }
            if (customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogicAndTags) {
                boolean z = false;
                for (int i = 0; i < customUnitConfig.f62fQ.length; i++) {
                    bn bnVar = customUnitConfig.f62fQ[i];
                    if ((bnVar.animationSet2 == null || !AnimationTag.a(bnVar.animationSet2, baseUnit.getUnitCombatAnimation())) && (bnVar.animationSet == null || AnimationTag.a(bnVar.animationSet, baseUnit.getUnitCombatAnimation()))) {
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    return false;
                }
            }
        }
        if (baseUnit.isBuildingSelectable()) {
            return isHeavyTankAggressive();
        }
        if (baseUnit.hasBuildingAttackRange()) {
            return isUnitDefensive();
        }
        if (!isUnitFlying() && !baseUnit.checkTransportSlots()) {
            return false;
        }
        return isStealth();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public boolean spawnUnitFromTransport() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return this.unitConfig.f62fQ[i].shootSpeed2;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float z(int i) {
        return this.unitConfig.f62fQ[i].ab;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float updateCustomUnit(int i) {
        return this.unitConfig.f62fQ[i].ah;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float drawCustomUnit(int i) {
        return this.unitConfig.f62fQ[i].shootSpeed;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getUnitWidth(int i) {
        float f;
        float f2;
        bn bnVar = this.unitConfig.f62fQ[i];
        if (bnVar.w != -1) {
            f = this.movementLevels[bnVar.w].targetX;
        } else {
            f = this.rotationSpeed;
        }
        if (this.isRotating && getHeavyTankAnimationSpeed() > 0.95d) {
            f2 = f + bnVar.shootAccuracy;
        } else {
            f2 = f + bnVar.shootSpeed;
        }
        if (bnVar.ar != 0.0f) {
            return 999.0f;
        }
        return f2;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bm */
    public boolean isUnitUpgraded() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        bn bnVar = this.unitConfig.f62fQ[i];
        if (!bnVar.B) {
            return 0.0f;
        }
        bh bhVar = this.unitConfig.f63fR[bnVar.a(this)];
        float f = 0.0f;
        if (!bhVar.s) {
            f = 0.0f + bhVar.b;
        }
        float f2 = f + bhVar.c;
        if (!bhVar.aN) {
            f2 *= this.y.f;
        }
        return f2;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return this.unitConfig.f62fQ[i].m * this.y.e;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        return this.unitConfig.f62fQ[i].n;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float f(int i) {
        return this.unitConfig.f62fQ[i].o;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean s(int i) {
        return this.unitConfig.f62fQ[i].s;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public float t(int i) {
        bn bnVar = this.unitConfig.f62fQ[i];
        if (bnVar.shootAngle == 0.0f || bnVar.n == 0.0f) {
            return 0.0f;
        }
        return -(bnVar.shootAngle * (this.movementLevels[i].speed / bnVar.n));
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: r */
    public boolean canAttackWeapon(int i) {
        if (this.unitConfig.f62fQ[i].B) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public void b(BaseUnit baseUnit, int i) {
        bn bnVar = this.unitConfig.f62fQ[i];
        if (bnVar.spawnList2 != null) {
            PointF pointFMo191E = mo191E(i);
            bnVar.spawnList2.a(pointFMo191E.a, pointFMo191E.b, this.posZ, this.movementLevels[i].targetX, this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: u */
    public boolean canAttack(int i) {
        if (!a(this.unitConfig.f62fQ[i])) {
            return false;
        }
        return super.canAttack(i);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: s */
    public int updateTexture(BaseUnit baseUnit) {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bO */
    public boolean isUnitStunned() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsOrLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bP */
    public boolean isUnitSilenced() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return this.y.b;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cG */
    public boolean isUnitTransportWeight() {
        return this.unitConfig.shieldDisplayOnlyDeflection;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a_ */
    public Rect getHeavyTankBounds(boolean z) {
        float f;
        if (z && !this.unitConfig.shieldDisplayOnlyDeflection) {
            return super.getHeavyTankBounds(z);
        }
        if (this.isDestroyed) {
            return super.getHeavyTankBounds(z);
        }
        CustomUnitConfig customUnitConfig = this.unitConfig;
        int i = this.animationFrameIndex;
        int i2 = 0;
        CustomUnitDirectionConfig customUnitDirectionConfig = customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsAndLogic;
        if (this.animationController.currentAnimation != null && this.animationController.currentAnimation.k != null) {
            customUnitDirectionConfig = this.animationController.currentAnimation.k;
        }
        if (customUnitDirectionConfig != null) {
            float f2 = customUnitDirectionConfig.directionUnits;
            if (f2 < 0.0f) {
                f2 = -f2;
                f = -this.rotationSpeed;
                if (customUnitDirectionConfig.useMainTurret) {
                    f = -this.movementLevels[customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].targetX;
                }
            } else {
                f = this.rotationSpeed;
                if (customUnitDirectionConfig.useMainTurret) {
                    f = this.movementLevels[customUnitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].targetX;
                }
            }
            int i3 = (int) (360.0f / f2);
            int i4 = ((int) (((f - customUnitDirectionConfig.startingDirection) - (f2 * 0.5f)) / f2)) % i3;
            if (i4 < 0) {
                i4 += i3;
            }
            if (customUnitDirectionConfig.strideX > 0) {
                i += i4 * customUnitDirectionConfig.strideX;
            }
            if (customUnitDirectionConfig.strideY > 0) {
                i2 = 0 + (i4 * customUnitDirectionConfig.strideY);
            }
        }
        if (i >= customUnitConfig.turretTurnSpeed) {
            i2 += i / customUnitConfig.turretTurnSpeed;
            i %= customUnitConfig.turretTurnSpeed;
        }
        return super.a(z, i, i2);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cF */
    public RectF getUnitBounds() {
        RectF rectFCF = super.getUnitBounds();
        if (this.unitConfig.armourMinDamageToKeep) {
            rectFCF.a(this.unitConfig.maxMass, this.unitConfig.techLevel - this.unitConfig.armour);
        }
        return rectFCF;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bl */
    public int getTechLevel() {
        if (this.unitConfig == null) {
            return 1;
        }
        return this.unitConfig.f62fQ.length;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: v */
    public int getTurretIndex(int i) {
        return this.unitConfig.f62fQ[i].x;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: F */
    public Vector3D updateTransportAnimation(int i) {
        return a(i, false);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public PointF canTransportUnitType(int i) {
        Vector3D vector3DA = a(i, false);
        K.a = vector3DA.a;
        K.b = vector3DA.b;
        return K;
    }

    public Vector3D a(int i, boolean z) {
        float fFastCos;
        float fFastSin;
        float f;
        float f2;
        bn bnVar = this.unitConfig.f62fQ[i];
        if (bnVar.w == -1) {
            fFastCos = this.posX;
            fFastSin = this.posY;
            f = 0.0f;
            f2 = this.rotationSpeed;
        } else {
            if (z) {
                throw new RuntimeException("Turret can not be attached to turret that is not attached to the body");
            }
            Vector3D vector3DA = a(bnVar.w, true);
            fFastCos = vector3DA.a;
            fFastSin = vector3DA.b;
            f = vector3DA.c;
            f2 = this.movementLevels[bnVar.w].targetX;
        }
        if (this.movementLevels[i].rotation > 0.0f && bnVar.p != 0.0f) {
            float f3 = 0.0f;
            float heavyTankAttackDamage = (getHeavyTankAttackDamage(i) + t(i)) - this.movementLevels[i].rotation;
            if (heavyTankAttackDamage < bnVar.q) {
                f3 = (heavyTankAttackDamage / bnVar.q) * bnVar.p;
            } else if (heavyTankAttackDamage < bnVar.q + bnVar.r) {
                f3 = bnVar.p - (((heavyTankAttackDamage - bnVar.q) / bnVar.r) * bnVar.p);
            }
            if (f3 != 0.0f) {
                fFastCos += Utility.fastCos(this.movementLevels[i].targetX) * f3;
                fFastSin += Utility.fastSin(this.movementLevels[i].targetX) * f3;
            }
        }
        float f4 = bnVar.range;
        float f5 = bnVar.minRange;
        float f6 = bnVar.shootDelay;
        if (f4 != 0.0f || f5 != 0.0f) {
            float fFastSin2 = Utility.fastSin(f2);
            float fFastCos2 = Utility.fastCos(f2);
            fFastCos += (fFastCos2 * f5) - (fFastSin2 * f4);
            fFastSin += ((fFastSin2 * f5) + (fFastCos2 * f4)) * bnVar.i;
        }
        dK.a = fFastCos;
        dK.b = fFastSin;
        dK.c = f + f6;
        return dK;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        if (this.customUnitCOnfig != null) {
            return this.customUnitCOnfig.getUnitsByCount(getUnitMovementType());
        }
        return this.unitConfig.getUnitsByCount(getUnitMovementType());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public AbstractUnitAction validateActionId(ActionId actionId) {
        CustomUnitConfig customUnitConfig;
        if (this.customUnitCOnfig != null) {
            customUnitConfig = this.customUnitCOnfig;
        } else {
            customUnitConfig = this.unitConfig;
        }
        return customUnitConfig.a(actionId);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: V */
    public int getUnitMovementType() {
        return this.unitConfig.canBeBuiltByTurret;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public AbstractUnitAction getUnitAction(UnitType unitType) {
        return this.unitEffectManager.b(unitType);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void a(AbstractUnitAction abstractUnitAction, boolean z, PointF pointF, BaseUnit baseUnit) {
        if (abstractUnitAction == HovercraftUnit.i) {
            if (!z) {
                getTransportedUnits();
                return;
            } else {
                getLoadedUnits();
                return;
            }
        }
        if (abstractUnitAction == HovercraftUnit.j) {
            if (!z) {
                getLoadedUnits();
                return;
            }
            return;
        }
        if (!z) {
            if (pointF != null && !a(abstractUnitAction, pointF.a, pointF.b)) {
                return;
            }
            if (abstractUnitAction instanceof C0004g) {
                C0004g c0004g = (C0004g) abstractUnitAction;
                if (c0004g.a.spawnList6 != null) {
                    GameEngine gameEngine = GameEngine.getInstance();
                    if (this.team == gameEngine.playerTeam && !gameEngine.isGameThreadRunning()) {
                        c0004g.a.spawnList6.a();
                    }
                }
                if (c0004g.a.spawnList2 != null) {
                    c0004g.a.spawnList2.a(this.posX, this.posY, this.posZ, this.rotationSpeed, this);
                }
            }
        }
        if (z && (abstractUnitAction instanceof C0004g) && !((C0004g) abstractUnitAction).a.isDefaultBuildCommand2) {
            return;
        }
        com.corrodinggames.rts.game.units.d.Projectile projectileA = this.unitEffectManager.a(abstractUnitAction, z, pointF, baseUnit);
        if (!z) {
            if (projectileA != null) {
                a(af.queueItemAdded, (BaseUnit) null, abstractUnitAction.getAnimationSet(), (VariableScope) null);
                return;
            }
            return;
        }
        if (projectileA != null) {
            a(af.queueItemCancelled, (BaseUnit) null, abstractUnitAction.getAnimationSet(), (VariableScope) null);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void performUnitAction(AbstractUnitAction abstractUnitAction, boolean z) {
        a(abstractUnitAction, z, (PointF) null, (BaseUnit) null);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b */
    public void stopMoving(AbstractUnitAction abstractUnitAction, boolean z) {
        this.unitEffectManager.a(abstractUnitAction, z);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void a(AbstractUnitAction abstractUnitAction) {
        this.unitEffectManager.a(abstractUnitAction);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean a(AbstractUnitAction abstractUnitAction, float f, float f2) {
        if (abstractUnitAction instanceof C0004g) {
            GameEngine gameEngine = GameEngine.getInstance();
            C0004g c0004g = (C0004g) abstractUnitAction;
            if (c0004g.a.energyCost3 != null && c0004g.a.offset == null) {
                if (c0004g.a.energyCost3.intValue() >= this.unitConfig.f62fQ.length) {
                    a("checkTargetedActionOrder: " + c0004g.a.energyCost3 + " larger than max turret size");
                    return true;
                }
                if (!a(this.unitConfig.f62fQ[c0004g.a.energyCost3.intValue()], c0004g.a.energyCost3.intValue(), f, f2, true)) {
                    return false;
                }
                if (c0004g.a.condition4 != null && com.corrodinggames.rts.gameFramework.utility.y.a(f, f2, c0004g.a.condition4)) {
                    if (this.team == gameEngine.playerTeam) {
                        gameEngine.gameUI.showMediumPriorityMessage("Invalid map location (Must be passable by " + c0004g.a.condition4.name() + ")");
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public void a(AbstractUnitAction abstractUnitAction, boolean z, float f, float f2) {
        AbstractUnitAction abstractUnitActionValidateActionId;
        if ((abstractUnitAction instanceof C0004g) && (abstractUnitActionValidateActionId = validateActionId(abstractUnitAction.getActionId())) != null) {
            C0004g c0004g = (C0004g) abstractUnitActionValidateActionId;
            Integer num = c0004g.a.energyCost3;
            if (num != null && c0004g.a.offset == null && num.intValue() < this.unitConfig.f62fQ.length) {
                bn bnVar = this.unitConfig.f62fQ[num.intValue()];
                if (bnVar.ag > 0.0f) {
                    com.corrodinggames.rts.gameFramework.utility.y.b((BaseUnit) this, bnVar.ag, true);
                }
                com.corrodinggames.rts.gameFramework.utility.y.a((BaseUnit) this, bnVar.range2, true, true);
            }
            if (z && c0004g.a.condition5 != null) {
                c0004g.a.condition5.a(this, f, f2);
            }
        }
        super.a(abstractUnitAction, z, f, f2);
    }

    public boolean a(AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i, int i2) {
        PointF pointF2 = null;
        BaseUnit baseUnit2 = null;
        int i3 = 0;
        if (i > 0) {
            pointF2 = dM;
            baseUnit2 = dN;
            i3 = dO;
        }
        dM = pointF;
        dN = baseUnit;
        dO = i2;
        boolean zA = a(abstractUnitAction, pointF, baseUnit, i);
        dM = pointF2;
        dN = baseUnit2;
        dO = i3;
        return zA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v123, types: [com.corrodinggames.rts.game.units.as] */
    public boolean a(AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, int i) {
        BaseUnit unit;
        GameEngine gameEngine = GameEngine.getInstance();
        if (i > 10) {
            return false;
        }
        abstractUnitAction.isPickAction(this, baseUnit);
        if (abstractUnitAction instanceof C0004g) {
            C0004g c0004g = (C0004g) abstractUnitAction;
            CustomActionConfig customActionConfig = c0004g.a;
            if (customActionConfig.displayCondition != null && !customActionConfig.displayCondition.read(this)) {
                return true;
            }
            boolean z = false;
            if (customActionConfig.delay != null) {
                this.cB += c0004g.a.delay.floatValue();
                z = true;
            }
            if (customActionConfig.energyCost != null) {
                customActionConfig.energyCost.h(this);
                z = true;
            }
            if (customActionConfig.energyCost2 != null) {
                customActionConfig.energyCost2.a((BaseUnit) this, this.team.getSpectatorEnergyFactor(), true);
                z = true;
            }
            if (customActionConfig.condition11 != null) {
                if (customActionConfig.condition11.read(this)) {
                    this.unitFlags2 = gameEngine.lastTick;
                }
                z = true;
            }
            if (customActionConfig.energyCost3 != null) {
                PointF pointF2 = pointF;
                for (int i2 = 0; i2 < customActionConfig.condition3; i2++) {
                    if (customActionConfig.offset != null) {
                        pointF2 = new PointF();
                        if (customActionConfig.condition != null && (unit = customActionConfig.condition.readUnit(this)) != null) {
                            pointF2.a(unit.posX, unit.posY);
                        } else {
                            pointF2.a(this.posX, this.posY);
                        }
                        float fFastCos = Utility.fastCos(this.rotationSpeed);
                        float fFastSin = Utility.fastSin(this.rotationSpeed);
                        float f = customActionConfig.offset.a;
                        float f2 = customActionConfig.offset.b;
                        pointF2.b((fFastCos * f2) - (fFastSin * f), (fFastSin * f2) + (fFastCos * f));
                    }
                    if (pointF2 == null) {
                        NetworkEngine.g("completeQueueItem:" + c0004g.getActionId() + " for fireTurretXAtGround needs points but it is missing");
                    } else {
                        a((BaseUnit) null, pointF2.a, pointF2.b, c0004g.a.energyCost3.intValue(), c0004g.a.condition2, i);
                    }
                }
                z = true;
            }
            if (customActionConfig.spawnList != null) {
                customActionConfig.spawnList.a(this.posX, this.posY, this.posZ, this.rotationSpeed, this);
                z = true;
            }
            if (customActionConfig.spawnList3 != null) {
                customActionConfig.spawnList3.a(this.posX, this.posY, 1.0f);
                z = true;
            }
            if (customActionConfig.spawnList4 != null && !gameEngine.isGameThreadRunning()) {
                customActionConfig.spawnList4.a();
                z = true;
            }
            if (customActionConfig.spawnList5 != null) {
                if (this.team == gameEngine.playerTeam && !gameEngine.isGameThreadRunning()) {
                    customActionConfig.spawnList5.a();
                }
                z = true;
            }
            if (customActionConfig.ac.a > 0) {
                Object[] objArrA = customActionConfig.ac.a();
                for (int i3 = 0; i3 < customActionConfig.ac.a; i3++) {
                    if (((CustomAction) objArrA[i3]).doAction(this, abstractUnitAction, pointF, baseUnit, i)) {
                        z = true;
                    }
                }
            }
            PointF pointF3 = pointF;
            BaseUnit unit2 = baseUnit;
            if ((customActionConfig.actionHandler2 != null || c0004g.a.actionHandler3 != null) && customActionConfig.condition6 != null) {
                unit2 = customActionConfig.condition6.readUnit(this);
                pointF3 = new PointF();
                if (unit2 != null) {
                    pointF3.a = unit2.posX;
                    pointF3.b = unit2.posY;
                } else {
                    pointF3.a = this.posX;
                    pointF3.b = this.posY;
                }
            }
            if (customActionConfig.actionHandler2 != null) {
                if (customActionConfig.condition7 == null || customActionConfig.condition7.read(this)) {
                    int number = 1;
                    if (customActionConfig.condition8 != null) {
                        number = (int) customActionConfig.condition8.readNumber(this);
                        if (number > 10000) {
                            number = 10000;
                        }
                    }
                    for (int i4 = 0; i4 < number; i4++) {
                        c0004g.a.actionHandler2.a(this, pointF3, unit2, i + 1, i4);
                    }
                }
                z = true;
            }
            if (c0004g.a.actionHandler3 != null) {
                if (customActionConfig.condition7 == null || customActionConfig.condition7.read(this)) {
                    c0004g.a.actionHandler3.a(this, pointF3, unit2);
                }
                z = true;
            }
            CustomUnitConfig customUnitConfigC = null;
            if (customActionConfig.iconUnitType != null) {
                customUnitConfigC = customActionConfig.iconUnitType.c();
            }
            if (customUnitConfigC != null) {
                if (GameEngine.isIOSVersionStatic) {
                    GameEngine.getScaledValue(getUnitShortName() + ": converting unit: " + abstractUnitAction.getActionIdString());
                }
                if (!(customUnitConfigC instanceof CustomUnitConfig)) {
                    BaseUnit baseUnitCreateUnitInstance = customUnitConfigC.createUnitInstance();
                    baseUnitCreateUnitInstance.posX = this.posX;
                    baseUnitCreateUnitInstance.posY = this.posY;
                    if (!baseUnitCreateUnitInstance.isBuildingLocked()) {
                        baseUnitCreateUnitInstance.rotationSpeed = this.rotationSpeed;
                    }
                    baseUnitCreateUnitInstance.f(this.team);
                    baseUnitCreateUnitInstance.getUnitType(null);
                    float f3 = this.maxHealth;
                    float f4 = baseUnitCreateUnitInstance.maxHealth;
                    if (f3 == 0.0f) {
                        baseUnitCreateUnitInstance.o(baseUnitCreateUnitInstance.maxHealth);
                    } else {
                        baseUnitCreateUnitInstance.o((this.currentHealth / f3) * f4);
                    }
                    if (this.isSelected) {
                        GameEngine.getInstance().gameUI.addToSelection(baseUnitCreateUnitInstance);
                    }
                    PlayerTeam.c(baseUnitCreateUnitInstance);
                    getUnitAICondition();
                } else {
                    AnimationSet unitCombatAnimation = null;
                    if (customActionConfig.isDefaultBuildCommand5) {
                        unitCombatAnimation = getUnitCombatAnimation();
                    }
                    PlayerTeam.b((BaseUnit) this);
                    this.customUnitCOnfig = null;
                    a(customUnitConfigC, false, false, customActionConfig.setUnitData2);
                    if (unitCombatAnimation != null) {
                        a(unitCombatAnimation, true);
                    }
                    updateTextures();
                    this.unitEffectManager.e();
                    this.unitFlags3 = GameEngine.getInstance().lastTick;
                    PlayerTeam.c(this);
                }
                z = true;
                if (!c0004g.getDisplayText().c()) {
                    W();
                }
            }
            if (!z && customActionConfig.addToBuildQueue) {
                GameEngine.logInfo("completeQueueItem:" + c0004g.getActionId() + " had no effect (but should have)");
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public void b(com.corrodinggames.rts.game.units.d.Projectile projectile) {
        AbstractUnitAction abstractUnitActionValidateActionId = validateActionId(projectile.j);
        if (abstractUnitActionValidateActionId != null && (abstractUnitActionValidateActionId instanceof C0004g)) {
            CustomActionConfig customActionConfig = ((C0004g) abstractUnitActionValidateActionId).a;
            if (customActionConfig.actionHandler != null) {
                ec.a = this.posX;
                ec.b = this.posY;
                customActionConfig.actionHandler.a(this, ec, null, 0, 0);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public boolean c(com.corrodinggames.rts.game.units.d.Projectile projectile) {
        return true;
    }

    public void i(boolean z) {
        this.unitEffectManager.a(z);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(com.corrodinggames.rts.game.units.d.Projectile projectile) {
        float fFloatValue;
        AbstractUnitAction abstractUnitActionValidateActionId = validateActionId(projectile.j);
        if (abstractUnitActionValidateActionId != null && a(abstractUnitActionValidateActionId, projectile.h, projectile.i, 0, 0)) {
            return;
        }
        float fFloatValue2 = 0.0f;
        if (this.unitConfig.isBuildingUnit && this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags != null) {
            fFloatValue2 = this.rotationSpeed + this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags.floatValue() + 90.0f;
        }
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags != null) {
            fFloatValue = this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags.floatValue();
        } else if (this.unitEffectManager.b != null) {
            fFloatValue = this.speed * 3.0f;
        } else {
            fFloatValue = this.speed * 2.0f;
        }
        BaseUnit baseUnitA = this.unitEffectManager.a(projectile, fFloatValue, this.r, fFloatValue2);
        if (baseUnitA != null) {
            F(baseUnitA);
            PlayerTeam.c(baseUnitA);
            a(af.queuedUnitFinished, baseUnitA);
        }
    }

    /* renamed from: E */
    public void getAttackDamage(BaseUnit baseUnit) {
        float fFloatValue = 0.0f;
        if (this.unitConfig.isBuildingUnit && this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags != null) {
            fFloatValue = this.rotationSpeed + this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags.floatValue() + 90.0f;
        }
        baseUnit.rotationSpeed = 90.0f + fFloatValue;
        float fFloatValue2 = 70.0f;
        if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags != null) {
            fFloatValue2 = this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags.floatValue();
        }
        this.unitEffectManager.a(baseUnit, fFloatValue2, this.r);
    }

    public void F(BaseUnit baseUnit) {
        baseUnit.posX = this.posX + this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogicOrTags;
        baseUnit.posY = this.posY + this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogicAndTags;
        if (!this.unitConfig.isBuildingUnit) {
            float fFloatValue = 180.0f;
            if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags != null) {
                fFloatValue = this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicOrTags.floatValue();
            }
            float fFloatValue2 = 70.0f;
            if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags != null) {
                fFloatValue2 = this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicAndTags.floatValue();
            }
            boolean zA = HovercraftUnit.a(this, baseUnit, this.r, 7.0f, fFloatValue, fFloatValue2, this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogicOrTags, this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogicAndTags);
            if (!this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsOrLogicOrTags) {
                baseUnit.posZ = this.posZ;
            }
            baseUnit.posZ += this.unitConfig.canBeBuiltByAndTagsAndLogicAndTagsAndLogicAndTags;
            if (baseUnit instanceof CustomUnit) {
                ((CustomUnit) baseUnit).dF();
            }
            if ((isBuildingSelectable() || !zA || this.unitConfig.f14eU.read(this)) && getUnitAIPathfindCost()) {
                loadTransportedUnit(baseUnit);
            }
        }
        this.r = !this.r;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: by */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitDisplayConfig() {
        com.corrodinggames.rts.gameFramework.utility.m mVarG = this.unitEffectManager.g();
        int size = mVarG.size();
        if (size == 0) {
            return com.corrodinggames.rts.game.units.custom.d.b.a;
        }
        com.corrodinggames.rts.game.units.custom.d.b bVar = new com.corrodinggames.rts.game.units.custom.d.b();
        Object[] objArrA = mVarG.a();
        for (int i = 0; i < size; i++) {
            AbstractUnitAction abstractUnitActionValidateActionId = validateActionId(((com.corrodinggames.rts.game.units.d.Projectile) objArrA[i]).j);
            if (abstractUnitActionValidateActionId != null && (abstractUnitActionValidateActionId instanceof C0004g)) {
                C0004g c0004g = (C0004g) abstractUnitActionValidateActionId;
                if (c0004g.a.delay != null) {
                    bVar.c += c0004g.a.delay.floatValue();
                }
                if (c0004g.a.energyCost != null) {
                    com.corrodinggames.rts.game.units.custom.d.b bVar2 = c0004g.a.energyCost;
                    if (!bVar2.c()) {
                        bVar = com.corrodinggames.rts.game.units.custom.d.b.a(bVar, bVar2);
                    }
                }
                if (c0004g.a.energyCost2 != null) {
                    com.corrodinggames.rts.game.units.custom.d.b bVar3 = c0004g.a.energyCost2;
                    if (!bVar3.c()) {
                        bVar = com.corrodinggames.rts.game.units.custom.d.b.a(bVar, bVar3);
                    }
                }
            }
        }
        return bVar;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public boolean dA() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags > 0 && dI() > this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public int h(UnitType unitType) {
        return this.unitEffectManager.a(unitType);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public int f(boolean z) {
        return this.unitEffectManager.a(AbstractUnitAction.NONE_ACTION_ID, z, true);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public int a(ActionId actionId, boolean z) {
        return this.unitEffectManager.a(actionId, z);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public com.corrodinggames.rts.game.units.d.Projectile dw() {
        return this.unitEffectManager.b();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bD */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitConfig() {
        return this.unitEffectManager.c();
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public com.corrodinggames.rts.gameFramework.utility.m dx() {
        return this.unitEffectManager.c;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public void dz() {
        this.unitEffectManager.e = 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public boolean dy() {
        return this.unitEffectManager.a();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public int a(AnimationTag animationTag) {
        return this.unitEffectManager.a(animationTag);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public void a(PointF pointF) {
        if (this.unitConfig.canBeBuiltByOrTagsAndLogicAndTagsAndLogicOrTags) {
            this.unitEffectManager.b = pointF;
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public float x() {
        if (!this.unitConfig.isBio) {
            return -1.0f;
        }
        return super.x();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bU */
    public boolean isUnitInvulnerable() {
        return this.unitConfig.isBug;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bV */
    public float getAcceleration() {
        if (isAlive() && !this.unitEffectManager.a() && this.unitConfig.isAir) {
            return this.unitEffectManager.e;
        }
        return super.getAcceleration();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bW */
    public float getUnitTeamData() {
        if (this.y.d > 0.0f && this.cB < this.y.d && this.unitConfig.isBuilder) {
            return this.cB / this.y.d;
        }
        if (this.unitEnergyMax > 0.0f && this.shield < this.unitEnergyMax && this.unitConfig.canBuildOnGround) {
            return this.shield / this.unitEnergyMax;
        }
        if (this.y.d == 0.0f && this.unitEnergyMax == 0.0f) {
            if (this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicOrTags != -1 && this.movementLevels[this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicOrTags].rotation > 0.0f) {
                return 1.0f - (this.movementLevels[this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicOrTags].rotation / getHeavyTankAttackDamage(this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicOrTags));
            }
            if (this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicAndTags != -1 && this.movementLevels[this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicAndTags].speed != 0.0f) {
                return this.movementLevels[this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicAndTags].speed / getMuzzlePoint(this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsOrLogicAndTags);
            }
        }
        return super.getUnitTeamData();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: f */
    public boolean isUnitInRange(float f) {
        return super.isUnitInRange(f);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    public void p(float f) {
        int i = this.unitConfig.i.a;
        if (i > 0) {
            Object[] objArrA = this.unitConfig.i.a();
            for (int i2 = i - 1; i2 >= 0; i2--) {
                ((com.corrodinggames.rts.game.units.custom.b.a) objArrA[i2]).f(this, f);
            }
        }
        super.p(f);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ca */
    public void getUnitAISettings() {
        if (this.unitEffectManager.b != null) {
            GameEngine.getInstance().graphicsEngine2.a((int) (this.posX - r0.mapHeight), (int) (this.posY - r0.worldWidth), (int) (this.unitEffectManager.b.a - r0.mapHeight), (int) (this.unitEffectManager.b.b - r0.worldWidth), FactoryWithQueue.y);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cb */
    public void scanForNukes() {
        boolean z = false;
        if ((this.y.i > 70.0f && this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicAndTags && this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogic == null) || (this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogic != null && this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicAndTagsAndLogic.booleanValue())) {
            com.corrodinggames.rts.gameFramework.utility.y.a((BaseUnit) this, getHeavyTankMovementSpeed(), true);
            z = true;
        } else if (this.unitConfig.isBuildingUnit && this.y.o > 50 && !this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogicAndTags) {
            com.corrodinggames.rts.gameFramework.utility.y.a((BaseUnit) this, this.y.o, true);
            z = true;
        }
        if (this.unitConfig.o.size() != 0) {
            Iterator it = this.unitConfig.o.iterator();
            while (it.hasNext()) {
                com.corrodinggames.rts.gameFramework.utility.y.a((BaseUnit) this, ((CustomUnitFloatValue) it.next()).value, true);
                z = true;
            }
        }
        if (this.unitConfig.targetBuildings) {
            int techLevel = getTechLevel();
            for (int i = 0; i < techLevel; i++) {
                bn bnVar = this.unitConfig.f62fQ[i];
                if (bnVar.animationSet3 != null && bnVar.al > 0.0f) {
                    int i2 = 90;
                    if (z) {
                        i2 = 40;
                    }
                    com.corrodinggames.rts.gameFramework.utility.y.a((BaseUnit) this, bnVar.al, Color.a(i2, 35, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, 35), 1, true);
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    public void d(float f) {
        super.d(f);
        if (this.isDestroyed) {
            return;
        }
        this.unitCustomComponents.a(f, this);
        if (this.unitConfig.disableCustomShields != null) {
            GameEngine gameEngine = GameEngine.getInstance();
            float f2 = this.posX - gameEngine.mapHeight;
            float f3 = (this.posY - gameEngine.worldWidth) - this.posZ;
            float maxHealth = getMaxHealth();
            if (maxHealth != 1.0f) {
                gameEngine.graphicsEngine2.k();
                gameEngine.graphicsEngine2.a(maxHealth, maxHealth, f2, f3);
            }
            if (this.unitConfig.shield) {
                int i = this.unitConfig.disableCustomShields.p;
                int i2 = this.unitConfig.disableCustomShields.q;
                int i3 = i / 2;
                int i4 = i2 / 2;
                du.a(f2 - i3, f3 - i4, f2 + i3, f3 + i4);
                dv.a(0, 0, 0 + i, 0 + i2);
            } else {
                du.a(f2 - this.eu, f3 - this.ev, f2 + this.eu, f3 + this.ev);
                dv.a(0, 0, 0 + this.es, 0 + this.et);
            }
            gameEngine.graphicsEngine2.a(this.unitConfig.disableCustomShields, dv, du, getUnitPaint());
            if (maxHealth != 1.0f) {
                gameEngine.graphicsEngine2.l();
            }
        }
        if (this.unitConfig.energyCanBeRecievedFromInAnotherUnit && this.legInstances != null && !this.isDestroyed) {
            com.corrodinggames.rts.game.units.custom.b.h.a(this, f, false, true);
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aM */
    public float getUnitHitPoints() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aN */
    public Paint getUnitPaint() {
        return super.getUnitPaint();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aV */
    public boolean isUnitAlive() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bI */
    public boolean isBuildingLocked() {
        return this.unitConfig.isBuildingUnit;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean q() {
        if (this.parentEntity != null && this.parentEntity.deceleration < 1.0f) {
            return true;
        }
        return this.unitConfig.transportUnitsUnloadRight;
    }

    /* renamed from: H */
    private boolean getTransportedUnitCount(BaseUnit baseUnit) {
        if (baseUnit.q() || baseUnit == this) {
            return false;
        }
        if (baseUnit.isBuildingLocked()) {
            if (this.unitConfig.f4aU) {
                return true;
            }
            return false;
        }
        if (this.unitConfig.f5aV) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public boolean isBuildingBlocked(BaseUnit baseUnit) {
        if (this.unitConfig.f34fo != null && !AnimationTag.a(this.unitConfig.f34fo, baseUnit.getUnitCombatAnimation())) {
            return false;
        }
        return getTransportedUnitCount(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean l(BaseUnit baseUnit) {
        if (baseUnit.getUnitHealthPercent() != 0.0f && h(baseUnit, true)) {
            return true;
        }
        if (this.unitConfig.f33fn != null && !AnimationTag.a(this.unitConfig.f33fn, baseUnit.getUnitCombatAnimation())) {
            return false;
        }
        return getTransportedUnitCount(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public void m(BaseUnit baseUnit) {
        com.corrodinggames.rts.gameFramework.ab abVar;
        if (this.unitConfig.isTurret) {
            UnitCommand unitCommandAr = ar();
            if (unitCommandAr != null && (abVar = unitCommandAr.transportTarget) != null) {
                abVar.a(unitCommandAr);
            }
            if (this.isSelected && baseUnit != null) {
                GameEngine.getInstance().gameUI.addToSelection(baseUnit);
            }
            getUnitAICondition();
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: al */
    public boolean isUnitRepairable() {
        if (this.unitConfig.isTurret) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: aj */
    public boolean canUnitAttack() {
        return this.unitConfig.f36fq;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cu */
    public boolean getUnitAIPathfindMaxNodes() {
        return this.unitConfig.f59fN;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ak */
    public boolean canMove() {
        return this.unitConfig.f35fp;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: g */
    public boolean canRepairUnit(BaseUnit baseUnit, boolean z) {
        if (!h(baseUnit, z)) {
            return false;
        }
        if (z && baseUnit.c((UnitEntity) this)) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean h(BaseUnit baseUnit, boolean z) {
        if (!this.unitConfig.f30fk) {
            return false;
        }
        if (this.unitConfig.f31fl != null && !AnimationTag.a(this.unitConfig.f31fl, baseUnit.getUnitCombatAnimation())) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cS */
    public int getUnitType() {
        return this.unitConfig.f32fm;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bJ */
    public boolean isSelectable() {
        return this.unitConfig.f40fu;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f, boolean z) {
        super.isValidAttackTarget(f, z);
        if (!this.isDestroyed && canMove()) {
            if (Y()) {
                if (!this.unitConfig.createNeutral) {
                    BuilderUnit.drawTargetPriorityPoints(f, this);
                }
            } else if (!this.unitConfig.showActionsAndWaypoints) {
                BuilderUnit.drawTargetPriorityPoints(f, this);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean o() {
        return this.unitConfig.canBeBuiltByAndTagsAndLogic;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean p() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cO */
    public boolean isUnitIcon() {
        return this.unitConfig.canBeBuiltByOrTagsAndLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void f(PlayerTeam playerTeam) {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicOrTags) {
            setUnitTeam(PlayerTeam.TEAM_UNKNOWN);
        } else if (this.unitConfig.canBeBuiltByAndTagsAndLogicAndTags && this.transportedUnits.size() == 0) {
            setUnitTeam(PlayerTeam.TEAM_ALL);
        } else {
            super.f(playerTeam);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: B */
    public void getUnitType(BaseUnit baseUnit) {
        super.getUnitType(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: g */
    public float getUnitHealthPercent() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cQ */
    public int getUnitTypeName() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cR */
    public AnimationSet getUnitTypeId() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cP */
    public void getUnitCategory() {
        if (this.unitConfig.isExtractor == 0.0f && getUnitHealthPercent() > 0.0f) {
            PlayerTeam.b((BaseUnit) this);
            this.deceleration = 1.0f;
            PlayerTeam.c(this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cp */
    public ActionId getUnitAIPathfindPath() {
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags != 0) {
            return HovercraftUnit.i.getActionId();
        }
        return super.getUnitAIPathfindPath();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: L */
    public float getUnitMass(int i) {
        return this.unitConfig.f62fQ[i].shootDelay2;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: K */
    public PointF getShadowTexture(int i) {
        Projectile projectile;
        PointF pointFK = super.getShadowTexture(i);
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogicOrTags) {
            if (this.unitConfig.f63fR[this.unitConfig.f62fQ[i].a(this)].M && this.G != null && (projectile = this.G[i]) != null && !projectile.ej) {
                pointFK.a += projectile.K;
                pointFK.b += projectile.L;
            }
        }
        return pointFK;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bd */
    public float getUnitAnimationTime() {
        return this.y.d;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: be */
    public UnitBehaviorType getUnitBehaviorType() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsAndLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bf */
    public boolean isUnitBuilder() {
        if (this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicAndTagsOrLogic) {
            return false;
        }
        if (this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTagsAndLogic == UnitBehaviorType.bomber) {
            UnitCommand unitCommandAr = ar();
            if ((unitCommandAr != null && (unitCommandAr.getCommandType() == UnitCommandType.attackMove || unitCommandAr.getCommandType() == UnitCommandType.patrol)) || this.attackMode == AttackMode.outOfRange) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bX */
    public boolean isUnitAtPositionX() {
        return this.v;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bg */
    public boolean isUnitExtractor() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicAndTagsAndLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bc */
    public float getHeavyTankAnimationSpeed() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void f(float f, float f2) {
        super.f(f, f2);
        a(af.teleported);
        float f3 = this.rotationSpeed;
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogic) {
            f3 = this.movementLevels[this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].targetX;
        }
        this.dP = this.posX;
        this.dQ = this.posY;
        this.dR = this.posZ;
        this.dS = f3;
    }

    public void du() {
        if (this.unitConfig.energyDisplayName == null && this.legInstances == null) {
            return;
        }
        if (this.unitConfig.energyDisplayName == null || this.unitConfig.energyDisplayName.length == 0) {
            this.legInstances = null;
            return;
        }
        if (this.legInstances != null && this.legInstances.length == this.unitConfig.energyDisplayName.length) {
            return;
        }
        this.legInstances = new com.corrodinggames.rts.game.units.custom.b.i[this.unitConfig.energyDisplayName.length];
        for (int i = 0; i < this.unitConfig.energyDisplayName.length; i++) {
            com.corrodinggames.rts.game.units.custom.b.i iVar = new com.corrodinggames.rts.game.units.custom.b.i();
            this.legInstances[i] = iVar;
            iVar.a = i;
            iVar.s = this.unitConfig.energyDisplayName[i].r;
        }
        float f = this.rotationSpeed;
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicOrTagsAndLogic) {
            f = this.movementLevels[this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTagsAndLogic].targetX;
        }
        this.dP = this.posX;
        this.dQ = this.posY;
        this.dR = this.posZ;
        this.dS = f;
        dv();
        for (int i2 = 0; i2 < this.unitConfig.energyDisplayName.length; i2++) {
            this.legInstances[i2].m = true;
        }
    }

    public void dv() {
        com.corrodinggames.rts.game.units.custom.b.h.a.b(this, 0.0f);
    }

    public void dB() {
        if (this.legInstances != null) {
            for (int i = 0; i < this.legInstances.length; i++) {
                this.legInstances[i].n = true;
                this.legInstances[i].m = true;
            }
            dv();
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aT, reason: collision with other method in class */
    public int mo190aT() {
        if (this.unitConfig.f67fV == null) {
            return -1;
        }
        return this.unitConfig.f67fV.rotationSpeed;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: s */
    public int getSightRange() {
        return this.y.n;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    public void c(boolean z) {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.unitTransportTarget != null || this.parentEntity != null) {
            return;
        }
        int i = this.y.n;
        if (this.deceleration < 1.0f && customUnitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogicAndTags != -1) {
            i = customUnitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogicAndTags;
        }
        if (i > 0) {
            gameEngine.tileMap.updateFogVisibilityForTeamsAtWorldPoint(this.posX, this.posY, i, this.team, z);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cc */
    public Rect getBuildingTargetRect() {
        return this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ce */
    public Rect getUnitAIUpdateTime() {
        return this.unitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cd */
    public Rect getBuildingVelocityRect() {
        return this.unitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public boolean isTurret(int i, float f) {
        float unitWidth;
        bn bnVar = this.unitConfig.f62fQ[i];
        if (bnVar.as != 0.0f) {
            boolean z = true;
            if (bnVar.logicCondition3 != null && !bnVar.logicCondition3.read(this)) {
                z = false;
            }
            if (z) {
                UnitMovementData unitMovementData = this.movementLevels[i];
                if (bnVar.ar != 0.0f) {
                    unitWidth = unitMovementData.targetX;
                } else if (!bnVar.aq) {
                    unitWidth = unitMovementData.targetY;
                } else {
                    unitWidth = getUnitWidth(i);
                }
                unitMovementData.k += f;
                float f2 = f * bnVar.rotationSpeed3;
                if (unitMovementData.l > 0.0f) {
                    if (unitMovementData.l < Float.POSITIVE_INFINITY && a(f2, unitWidth + unitMovementData.l, i) == 0.0f) {
                        unitMovementData.l = Float.POSITIVE_INFINITY;
                    }
                } else if (unitMovementData.l > Float.NEGATIVE_INFINITY && a(f2, unitWidth + unitMovementData.l, i) == 0.0f) {
                    unitMovementData.l = Float.NEGATIVE_INFINITY;
                }
                if (unitMovementData.k > bnVar.at) {
                    unitMovementData.k = -Utility.readStreamToString(this, 0, (int) bnVar.aw);
                    float fClamp = bnVar.as;
                    if (bnVar.shootSpeed4 > 0.0f) {
                        fClamp += Utility.clamp(this, 0.0f, bnVar.shootSpeed4, i);
                    }
                    unitMovementData.l = unitMovementData.l > 0.0f ? -fClamp : fClamp;
                    return false;
                }
                return false;
            }
        }
        if (bnVar.ar != 0.0f) {
            this.movementLevels[i].targetX += bnVar.ar * f;
            if (this.movementLevels[i].targetX > 180.0f) {
                this.movementLevels[i].targetX -= 360.0f;
            }
            if (this.movementLevels[i].targetX < -180.0f) {
                this.movementLevels[i].targetX += 360.0f;
                return false;
            }
            return false;
        }
        return bnVar.aq;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cw */
    public int getUnitAIPathfindIterations() {
        return this.unitConfig.f19eZ;
    }

    public ArrayList dC() {
        dU.clear();
        ArrayList availableActions = getAvailableActions();
        if (availableActions.size() != 0) {
            Iterator it = availableActions.iterator();
            while (it.hasNext()) {
                AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
                if (abstractUnitAction instanceof C0004g) {
                    C0004g c0004g = (C0004g) abstractUnitAction;
                    if (c0004g.c == ActionType.upgrade) {
                        dU.add(c0004g);
                    }
                }
            }
        }
        return dU;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        ArrayList arrayListDC = dC();
        if (arrayListDC.size() > 0) {
            return ((AbstractUnitAction) arrayListDC.get(0)).getActionId();
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void clearAndAddAction(ArrayList arrayList) {
        arrayList.clear();
        ArrayList arrayListDC = dC();
        if (arrayListDC.size() < 2) {
            return;
        }
        arrayListDC.remove(0);
        Iterator it = arrayListDC.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractUnitAction) it.next()).getActionId());
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cZ */
    public float getUnitAIState() {
        return this.unitConfig.canBeBuiltByOrTagsAndLogicOrTagsOrLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: da */
    public float getUnitAIPathfindStatus() {
        return this.unitConfig.canBeBuiltByOrTagsAndLogicOrTagsOrLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bv */
    public void updateUnitAnimation() {
        PlayerTeam.a((BaseUnit) this);
        this.unitEffectManager.a(true);
        super.updateUnitAnimation();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: dc */
    public void getUnitAICombatState() {
        this.posZ = 170.0f;
        this.frameAnimationDelay = 1.5f;
        dB();
        super.getUnitAICombatState();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: dd */
    public boolean getUnitAICombatTarget() {
        return this.unitConfig.canBeBuiltByExtractor;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bp */
    public int getUnitUpgradeLevel() {
        return this.unitConfig.pylonRequiresPower;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public void a(int i, float f) {
        this.movementLevels[i].targetX += f;
        if (this.unitConfig.f66fU) {
            for (int i2 = 0; i2 < this.unitConfig.f62fQ.length; i2++) {
                if (this.unitConfig.f62fQ[i2].w == i) {
                    this.movementLevels[i2].targetX += f;
                    this.movementLevels[i2].a(2);
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: db */
    public float getUnitAIPathfindError() {
        return super.getUnitAIPathfindError() + this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsAndLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: H */
    public float getTurretHeight(int i) {
        return this.unitConfig.f62fQ[i].p;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: I */
    public float getHeavyTankTurretOffsetY(int i) {
        return this.unitConfig.f62fQ[i].q;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: J */
    public float getHeavyTankTransportSlots(int i) {
        return this.unitConfig.f62fQ[i].r;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public float setTarget(BaseUnit baseUnit, float f, Projectile projectile) {
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && this.parentEntity != null && nVarDn.j) {
            int i = 0;
            if (projectile != null) {
                i = projectile.aD;
            }
            if (i >= 0) {
                Projectile projectileA = Projectile.a(projectile);
                if (nVarDn.k) {
                    projectileA.am = 0.0f;
                }
                f = this.parentEntity.setTarget(baseUnit, f, projectileA);
                if (f < 0.0f) {
                    f = 0.0f;
                }
            }
        }
        if (mo192J()) {
            f = 0.0f;
        }
        if (this.y.l > 0.0f && f > this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogic) {
            float f2 = this.y.l;
            if (projectile != null) {
                f2 -= projectile.an;
            }
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            f -= f2;
            if (f < this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogic) {
                f = this.unitConfig.canBeBuiltByAndTagsAndLogicOrTagsOrLogic;
            }
        }
        if (projectile != null) {
            a(af.tookDamage, baseUnit, projectile.aE, (VariableScope) null);
        } else {
            a(af.tookDamage, baseUnit);
        }
        return super.setTarget(baseUnit, f, projectile);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: aU */
    public float getUnitRotation() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTagsOrLogic;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: ac */
    public boolean isUnitAttacking() {
        if (!this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsOrLogicOrTagsOrLogic) {
            return false;
        }
        return super.isUnitAttacking();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean a(CommandType commandType) {
        if (commandType == CommandType.attack) {
            return this.unitConfig.f9do.a();
        }
        if (commandType == CommandType.move) {
            return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsAndLogicAndTags.a();
        }
        if (commandType == CommandType.newSelection) {
            return this.unitConfig.canBeBuiltByOrTagsOrLogicOrTagsOrLogicOrTags.a();
        }
        return false;
    }

    public void b(af afVar) {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        if (customUnitConfig.f88gq.a == 0) {
            return;
        }
        Object[] objArrA = customUnitConfig.f88gq.a();
        for (int i = customUnitConfig.f88gq.a - 1; i >= 0; i--) {
            CustomEventInfo customEventInfo = (CustomEventInfo) objArrA[i];
            if (customEventInfo.a == afVar) {
                ec.a = this.posX;
                ec.b = this.posY;
                a(customEventInfo.b, ec, (BaseUnit) null, 0, 0);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void a(af afVar, BaseUnit baseUnit, AnimationSet animationSet, VariableScope variableScope) {
        CustomUnitEventData customUnitEventData;
        CustomUnitConfig customUnitConfig = this.unitConfig;
        if (customUnitConfig.f88gq.a == 0) {
            return;
        }
        Object[] objArrA = customUnitConfig.f88gq.a();
        for (int i = customUnitConfig.f88gq.a - 1; i >= 0; i--) {
            CustomEventInfo customEventInfo = (CustomEventInfo) objArrA[i];
            if (customEventInfo.a == afVar && (customEventInfo.d == null || AnimationTag.a(customEventInfo.d, animationSet))) {
                if (dX.size() > 0) {
                    customUnitEventData = (CustomUnitEventData) dX.b();
                } else {
                    customUnitEventData = new CustomUnitEventData();
                }
                customUnitEventData.eventInfo = customEventInfo;
                customUnitEventData.customUnit = this;
                customUnitEventData.unit = baseUnit;
                customUnitEventData.animationSet = animationSet;
                customUnitEventData.variableScope = variableScope;
                dW.add(customUnitEventData);
            }
        }
    }

    public static void s(float f) {
    }

    public static void dD() {
        if (dW.a == 0) {
            return;
        }
        dW = new com.corrodinggames.rts.gameFramework.utility.m();
    }

    public static void a(float f, int i) {
        int i2;
        if (dW.a == 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= 105 || (i2 = dW.a) == 0) {
                break;
            }
            Object[] objArrA = dW.a();
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                CustomUnitEventData customUnitEventData = (CustomUnitEventData) objArrA[i4];
                CustomEventInfo customEventInfo = customUnitEventData.eventInfo;
                CustomUnit customUnit = customUnitEventData.customUnit;
                if (customEventInfo.c == customUnit.unitConfig) {
                    ec.a = customUnit.posX;
                    ec.b = customUnit.posY;
                    PointF pointF = ec;
                    LogicBoolean.setContextEventSource(customUnitEventData);
                    customUnit.a(customEventInfo.b, pointF, (BaseUnit) null, 0, 0);
                    LogicBoolean.clearContext();
                }
            }
            if (i3 < 105) {
                if (i2 == dW.a) {
                    break;
                }
                Object[] objArrA2 = dW.a();
                int i5 = 0;
                for (int i6 = i2; i6 < dW.a; i6++) {
                    if (i3 < ((CustomUnitEventData) objArrA2[i6]).eventInfo.e) {
                        i5++;
                    }
                }
                if (i5 <= 0) {
                    break;
                }
                dV.clear();
                for (int i7 = 0; i7 < dW.a; i7++) {
                    CustomUnitEventData customUnitEventData2 = (CustomUnitEventData) objArrA2[i7];
                    boolean z = true;
                    if (i7 < i2) {
                        z = false;
                    } else if (i3 >= customUnitEventData2.eventInfo.e) {
                        z = false;
                    }
                    if (!z) {
                        customUnitEventData2.a();
                        dX.add(customUnitEventData2);
                    } else {
                        dV.add(customUnitEventData2);
                    }
                }
                dW.clear();
                com.corrodinggames.rts.gameFramework.utility.m mVar = dV;
                dV = dW;
                dW = mVar;
                if (i5 != dW.a) {
                    GameEngine.logInfo("processAllQueuedEvents: " + i5 + "!=" + dW.a);
                }
                i3++;
            } else {
                GameEngine.logInfo("processAllQueuedEvents: recursion limit reached");
                break;
            }
        }
        Object[] objArrA3 = dW.a();
        for (int i8 = dW.a - 1; i8 >= 0; i8--) {
            CustomUnitEventData customUnitEventData3 = (CustomUnitEventData) objArrA3[i8];
            customUnitEventData3.a();
            dX.add(customUnitEventData3);
        }
        dW.clear();
    }

    public static void dE() {
    }

    public void b(float f, boolean z) {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        if (!customUnitConfig.f69fX) {
            return;
        }
        if (this.w != 0.0f) {
            this.w = Utility.trim(this.w, f);
            if (this.w == 0.0f) {
                z = true;
            } else {
                return;
            }
        }
        CustomUnitCondition[] customUnitConditionArr = customUnitConfig.f70fY;
        if (customUnitConditionArr != null) {
            a(f, customUnitConditionArr);
            if (customUnitConfig != this.unitConfig) {
                return;
            }
        }
        CustomUnitCondition[] customUnitConditionArr2 = customUnitConfig.f71fZ;
        if (customUnitConditionArr2 != null && (((int) (GameEngine.getInstance().currentTick + this.objectId)) % 4 == 0 || z)) {
            a(f, customUnitConditionArr2);
            if (customUnitConfig != this.unitConfig) {
                return;
            }
        }
        CustomUnitCondition[] customUnitConditionArr3 = customUnitConfig.f72ga;
        if (customUnitConditionArr3 != null) {
            if (((int) (GameEngine.getInstance().currentTick + this.objectId)) % 8 == 0 || z) {
                a(f, customUnitConditionArr3);
                if (customUnitConfig != this.unitConfig) {
                }
            }
        }
    }

    public void a(float f, CustomUnitCondition[] customUnitConditionArr) {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        GameEngine gameEngine = GameEngine.getInstance();
        for (CustomUnitCondition customUnitCondition : customUnitConditionArr) {
            if (customUnitCondition.logicBoolean.read(this)) {
                if (gameEngine.isNetworkGameActive && gameEngine.isNetworkServer && this.isSelected) {
                    if (customUnitCondition.action != null) {
                        String str = VariableScope.nullOrMissingString + customUnitCondition.action.getActionIdString();
                    }
                    String str2 = "autoTrigger fired on: " + getVelocityX() + " details: " + customUnitCondition.logicBoolean.getDebugDetails(this);
                    GameEngine.logInfo(str2);
                    gameEngine.gameUI.warLogDisplay.a(str2, 2000);
                }
                ec.a = this.posX;
                ec.b = this.posY;
                a(customUnitCondition.action, ec, (BaseUnit) null, 0, 0);
                this.w = this.unitConfig.startInAggressiveTeam;
                if (customUnitConfig != this.unitConfig) {
                    return;
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: de */
    public AnimationSet getUnitCombatAnimation() {
        return this.currentActionHandler;
    }

    public void a(AnimationSet animationSet, boolean z) {
        if (z) {
            this.currentActionHandler = animationSet;
            return;
        }
        PlayerTeam.b((BaseUnit) this);
        this.currentActionHandler = animationSet;
        PlayerTeam.c(this);
    }

    public void j(boolean z) {
        a(this.unitConfig.image_shield, z);
    }

    public void a(AnimationSet animationSet) {
        AnimationSet unitCombatAnimation = getUnitCombatAnimation();
        if (unitCombatAnimation == null || unitCombatAnimation.b() == 0) {
            a(animationSet, false);
        } else {
            if (AnimationTag.b(unitCombatAnimation, animationSet)) {
                return;
            }
            CustomUnitAnimationTags customUnitAnimationTags = new CustomUnitAnimationTags(unitCombatAnimation);
            if (customUnitAnimationTags.a(animationSet)) {
                a(customUnitAnimationTags.a(), false);
            }
        }
    }

    public void b(AnimationSet animationSet) {
        AnimationSet unitCombatAnimation = getUnitCombatAnimation();
        if (unitCombatAnimation == null || unitCombatAnimation.b() == 0 || !AnimationTag.a(animationSet, unitCombatAnimation)) {
            return;
        }
        CustomUnitAnimationTags customUnitAnimationTags = new CustomUnitAnimationTags(unitCombatAnimation);
        if (customUnitAnimationTags.b(animationSet)) {
            a(customUnitAnimationTags.a(), false);
        }
    }

    public final void dF() {
        if (this.unitConfig.f26fg == UnitMovementType.AIR) {
            if (isBuildingSelectable()) {
                S(5);
            } else if (getUnitAIPathfindCost() && this.acceleration == 0.0f) {
                S(3);
            } else {
                S(2);
            }
        } else if (this.acceleration == 0.0f) {
            S(this.unitConfig.canBeBuiltByOrTagsAndLogicOrTagsAndLogic);
        } else {
            S(2);
        }
        this.en = 0;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ck */
    public boolean isUnitEnergyCost() {
        if (!this.unitConfig.f80gi) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.TransportUnitInterface
    public boolean f() {
        return this.unitConfig.f23fd.read(this);
    }

    @Override // com.corrodinggames.rts.game.units.TransportUnitInterface
    public boolean j() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public Vector3D getAttackRange(int i) {
        UnitMovementData unitMovementData = this.movementLevels[i];
        bn bnVar = this.unitConfig.f62fQ[i];
        float f = bnVar.shootSpeed2;
        float f2 = bnVar.shootAccuracy2;
        if (bnVar.Z != 0.0f && unitMovementData.m) {
            f2 += bnVar.Z;
        }
        float f3 = spawnUnitFromTransport() ? this.rotationSpeed : unitMovementData.targetX;
        Vector3D vector3DUpdateTransportAnimation = updateTransportAnimation(i);
        float fFastCos = Utility.fastCos(f3);
        float fFastSin = Utility.fastSin(f3);
        float f4 = vector3DUpdateTransportAnimation.a;
        float f5 = vector3DUpdateTransportAnimation.b;
        float f6 = vector3DUpdateTransportAnimation.c;
        ee.a = f4 + ((fFastCos * f) - (fFastSin * f2));
        ee.b = f5 + (fFastSin * f) + (fFastCos * f2);
        ee.c = f6 + bnVar.shootAngle2;
        return ee;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E, reason: collision with other method in class */
    public PointF mo191E(int i) {
        Vector3D attackRange = getAttackRange(i);
        ef.a = attackRange.a;
        ef.b = attackRange.b;
        return ef;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cl */
    public boolean isUnitBuilding() {
        return this.unitConfig.f55fJ;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cn */
    public float getUnitAIPathfindState() {
        return this.unitConfig.f56fK;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public void a(BaseUnit baseUnit, float f, int i) {
        if (this.unitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTags != null) {
            this.animationController.a(this.unitConfig.canBeBuiltByAndTagsOrLogicOrTagsOrLogicAndTags, 5);
        }
        if (this.unitConfig.showActionsAndWaypoints) {
            this.turretTurnSpeed = Utility.trim(this.turretTurnSpeed, f);
            if (this.turretTurnSpeed == 0.0f) {
                this.turretTurnSpeed = this.unitConfig.showOnHpHover;
                if (this.unitConfig.showInEditor != null) {
                    UnitMovementData unitMovementData = this.movementLevels[i];
                    PointF pointFMo191E = mo191E(i);
                    this.unitConfig.showInEditor.a(pointFMo191E.a, pointFMo191E.b, this.posZ, unitMovementData.targetX, this);
                }
                if (this.unitConfig.stayNeutral != null) {
                    this.unitConfig.stayNeutral.a(baseUnit.posX, baseUnit.posY, baseUnit.posZ, baseUnit.rotationSpeed, baseUnit);
                    return;
                }
                return;
            }
            return;
        }
        super.a(baseUnit, f, i);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public void b(BaseUnit baseUnit, float f, int i) {
        if (this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTags != null) {
            this.animationController.a(this.unitConfig.canBeBuiltByAndTagsOrLogicAndTagsAndLogicOrTags, 5);
        }
        if (this.unitConfig.createNeutral) {
            this.turretTurnSpeed = Utility.trim(this.turretTurnSpeed, f);
            if (this.turretTurnSpeed == 0.0f) {
                this.turretTurnSpeed = this.unitConfig.createOnAggressiveTeam;
                if (this.unitConfig.createOnNeutralTeam != null) {
                    UnitMovementData unitMovementData = this.movementLevels[i];
                    PointF pointFMo191E = mo191E(i);
                    this.unitConfig.createOnNeutralTeam.a(pointFMo191E.a, pointFMo191E.b, this.posZ, unitMovementData.targetX, this);
                }
                if (this.unitConfig.createOnSameTeamAsParent != null) {
                    this.unitConfig.createOnSameTeamAsParent.a(baseUnit.posX, baseUnit.posY, baseUnit.posZ, baseUnit.rotationSpeed, baseUnit);
                    return;
                }
                return;
            }
            return;
        }
        super.b(baseUnit, f, i);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cg */
    public boolean getUnitAIPriority() {
        return this.y.m;
    }

    public boolean dG() {
        if (this.unitConfig.lockTurretWithBody_ignoreBaseTurret != null && !this.unitConfig.lockTurretWithBody_ignoreBaseTurret.read(this)) {
            return false;
        }
        if (!this.y.m) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine.playerTeam.c(this.team) && !gameEngine.playerTeam.addCredits()) {
                return false;
            }
        }
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && !nVarDn.o) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: t */
    public boolean isRevealer() {
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && nVarDn.m) {
            return true;
        }
        return this.unitConfig.transportUnitsUnloadAndGiveOrder;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cV */
    public boolean getUnitState() {
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && nVarDn.n) {
            return true;
        }
        return this.unitConfig.transportSlotsNeeded;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean d(BaseUnit baseUnit) {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        return ((customUnitConfig.f2aS != null && !AnimationTag.a(customUnitConfig.f2aS, baseUnit.getUnitCombatAnimation())) || dH() || customUnitConfig.transportSwitchToSlots) ? false : true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cW */
    public boolean getUnitStatus() {
        return this.unitConfig.f3aT;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cT */
    public boolean getUnitVersion() {
        return this.unitConfig.transportSwitchToSlots || isStealth() || (this.deceleration < 1.0f && this.unitConfig.isExtractor <= 0.0f);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: dh */
    public AnimationSet getUnitAICombatTimer() {
        return this.unitConfig.image_turret;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: am */
    public float getUnitElevation() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsOrLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: an */
    public boolean isUnitOnGround() {
        return super.isUnitOnGround() || this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicAndTagsAndLogicAndTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public boolean searchForEnemyTargets(GameEngine gameEngine) {
        if (!gameEngine.cameraFollowSpeed.b(this.posX, this.posY)) {
            if (!this.unitConfig.isHover) {
                return false;
            }
            boolean z = false;
            if (this.unitConfig.tech != null) {
                CustomUnitConfig.a.a(this.unitConfig.tech);
                CustomUnitConfig.a.a((int) this.posX, (int) this.posY);
                if (gameEngine.cameraSmoothing.b(CustomUnitConfig.a)) {
                    z = true;
                }
            }
            if (gameEngine.cameraFollowSpeed.b(this.posX, this.posY - this.posZ)) {
                z = true;
            }
            if (!z) {
                return false;
            }
        }
        if (this.unitTransportTarget != null) {
            return false;
        }
        if ((this.attachmentData != null && this.attachmentData.I) || !d(gameEngine.playerTeam) || !dG()) {
            return false;
        }
        return true;
    }

    public UnitEntity a(com.corrodinggames.rts.game.units.custom.b.n nVar) {
        return com.corrodinggames.rts.game.units.custom.b.m.a(this, nVar);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public com.corrodinggames.rts.game.units.custom.b.n a(short s) {
        return com.corrodinggames.rts.game.units.custom.b.m.a(this, s);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean a(UnitEntity unitEntity, com.corrodinggames.rts.game.units.custom.b.n nVar) {
        if (unitEntity == this) {
            return false;
        }
        if (nVar == null) {
            GameEngine.getScaledValue("attachRequest: No attachedSlotData");
            return false;
        }
        UnitEntity unitEntityA = com.corrodinggames.rts.game.units.custom.b.m.a(this, nVar);
        if (unitEntityA != null) {
            GameEngine.getScaledValue("attachRequest: a unit is already in slot (parent:" + getVelocityX() + " slot:" + nVar.b() + " existing:" + unitEntityA.getVelocityY() + ")");
            return false;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        com.corrodinggames.rts.game.units.custom.b.m.a(this, nVar, unitEntity);
        unitEntity.parentEntity = this;
        unitEntity.attachmentData = nVar;
        unitEntity.unitTransportCapacity = gameEngine.lastTick;
        unitEntity.isAttacking = false;
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public boolean b(UnitEntity unitEntity) {
        if (unitEntity.parentEntity != this) {
            GameEngine.getScaledValue("deattachRequest: unit is not attached");
            return false;
        }
        com.corrodinggames.rts.game.units.custom.b.n nVar = unitEntity.attachmentData;
        if (nVar == null) {
            GameEngine.getScaledValue("deattachRequest: unit has no attachedSlotData");
            return false;
        }
        UnitEntity unitEntityA = com.corrodinggames.rts.game.units.custom.b.m.a(this, nVar);
        if (unitEntityA == null) {
            GameEngine.getScaledValue("deattachRequest: Failed, no unit in slot");
            GameEngine.getGameContext("deattachRequest");
            return false;
        }
        if (unitEntity != unitEntityA) {
            String strCB = "null";
            if (unitEntityA != null) {
                strCB = unitEntityA.getVelocityX();
            }
            GameEngine.getScaledValue("deattachRequest: unit and slot don't match - requested:" + unitEntity.getVelocityX() + " current:" + strCB);
            return false;
        }
        if (this.transportedUnits.remove(unitEntity)) {
            unloadTransportedUnit(unitEntity);
        }
        com.corrodinggames.rts.game.units.custom.b.m.a(this, nVar, (UnitEntity) null);
        unitEntity.parentEntity = null;
        unitEntity.attachmentData = null;
        unitEntity.updateBuildingLogic();
        a(af.attachmentRemoved, this);
        return true;
    }

    public boolean dH() {
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && !nVarDn.l) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: J, reason: collision with other method in class */
    public boolean mo192J() {
        if (dH() || this.unitConfig.addResources) {
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: di */
    public void updateUnitCombatTimer() {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        if (!customUnitConfig.canBeBuiltByAndLogic.c()) {
            customUnitConfig.canBeBuiltByAndLogic.a(this);
        }
        if (!customUnitConfig.canBeBuiltByOrTagsAndLogic.c() && this.deceleration >= 1.0f) {
            customUnitConfig.canBeBuiltByOrTagsAndLogic.a(this);
        }
        super.updateUnitCombatTimer();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: dj */
    public void getUnitAICombatStateTime() {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        if (!customUnitConfig.canBeBuiltByAndLogic.c()) {
            customUnitConfig.canBeBuiltByAndLogic.h(this);
        }
        if (!customUnitConfig.canBeBuiltByOrTagsAndLogic.c() && this.deceleration >= 1.0f) {
            customUnitConfig.canBeBuiltByOrTagsAndLogic.h(this);
        }
        super.getUnitAICombatStateTime();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    public void a(UnitCommand unitCommand) {
        a(af.newWaypointGivenByPlayer);
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && nVarDn.H) {
            UnitCommandType commandType = unitCommand.getCommandType();
            if (commandType == UnitCommandType.attackMove || commandType == UnitCommandType.move) {
                bx();
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: c_ */
    public boolean isUnitCloaked() {
        CustomUnitConfig customUnitConfig = this.unitConfig;
        if (!customUnitConfig.f1aR && GameEngine.getInstance().playerTeam.c(this.team)) {
            return false;
        }
        return customUnitConfig.f0aQ;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean dk() {
        return this.unitConfig.alsoUseTurretImageForOtherSide;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean dl() {
        return this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsAndLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean dm() {
        return this.unitConfig.f11eL;
    }

    /* renamed from: G */
    public boolean getUnitArmor(BaseUnit baseUnit) {
        int iDI = dI();
        int unitAIPathfindIterations = baseUnit.getUnitAIPathfindIterations();
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicOrTags) {
            unitAIPathfindIterations = 1;
        }
        if (iDI + unitAIPathfindIterations <= this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicOrTagsOrLogicOrTags) {
            return true;
        }
        return false;
    }

    public int dI() {
        int unitAIPathfindIterations = 0;
        if (this.unitConfig.canBeBuiltByOrTagsOrLogicAndTagsOrLogicAndTagsAndLogicOrTags) {
            unitAIPathfindIterations = 0 + this.transportedUnits.size();
        } else if (this.transportedUnits.a > 0) {
            Iterator it = this.transportedUnits.iterator();
            while (it.hasNext()) {
                unitAIPathfindIterations += ((BaseUnit) it.next()).getUnitAIPathfindIterations();
            }
        }
        return unitAIPathfindIterations;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public void isSelectable(PlayerTeam playerTeam) {
        com.corrodinggames.rts.game.units.custom.b.n nVarDn;
        if (this.team == playerTeam) {
            return;
        }
        super.isSelectable(playerTeam);
        if (this.transportedUnits != null && !this.unitConfig.f17eX) {
            Iterator it = this.transportedUnits.iterator();
            while (it.hasNext()) {
                ((BaseUnit) it.next()).isSelectable(playerTeam);
            }
        }
        if (this.C != null) {
            Iterator it2 = this.C.iterator();
            while (it2.hasNext()) {
                BaseUnit baseUnit = (BaseUnit) it2.next();
                if (baseUnit != null && (nVarDn = baseUnit.dn()) != null && !nVarDn.z) {
                    baseUnit.isSelectable(playerTeam);
                }
            }
        }
        a(af.teamChanged);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cN */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitDisplayName() {
        return this.unitConfig.generation_resources;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ch */
    public void updateUnitAI() {
        if (!this.unitConfig.pylonBuildWithOr) {
            super.updateUnitAI();
        } else if (this.currentHealth <= -1.0f) {
            this.currentHealth = -1.0f;
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bz */
    public com.corrodinggames.rts.gameFramework.utility.m getTransportedUnitsList() {
        return this.transportedUnits;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public com.corrodinggames.rts.gameFramework.utility.m e(boolean z) {
        this.eg.clear();
        if (this.unitConfig.energyCanTransferToOtherUnits.a > 0) {
            com.corrodinggames.rts.game.units.custom.b.m.a(this, this.eg, z);
        }
        if (this.eg.a > 0) {
            return this.eg;
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: do */
    public float mo145do() {
        return this.unitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogicOrTags;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean dp() {
        return this.unitConfig.isLand;
    }

    public void dJ() {
        if (this.y.a) {
            this.y = this.y.b();
        }
    }
}
