package com.corrodinggames.rts.game.units;

import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.ScorchMark;
import com.corrodinggames.rts.game.ai.AIUnitGroupBase;
import com.corrodinggames.rts.game.ai.BaseZone;
import com.corrodinggames.rts.game.map.MapTile;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.FilteredUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.be;
import com.corrodinggames.rts.game.units.d.BaseBuilding;
import com.corrodinggames.rts.game.units.d.RepairBay;
import com.corrodinggames.rts.game.units.g.AirUnitEffectManager;
import com.corrodinggames.rts.gameFramework.CommandTarget;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.ProfilerSection;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.BuildPreview;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectEmitter;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.d.EffectType;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.k.PathEngine;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.UnitList;
import com.corrodinggames.rts.gameFramework.utility.Vector3D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.corrodinggames.rts.game.units.y */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/y.class */
public abstract class UnitEntity extends UnitBase {

    /* renamed from: M */
    protected Texture baseTexture;

    /* renamed from: N */
    protected Texture shadowTexture;
    private int a;
    private float b;
    private float c;
    private float d;
    private float e;

    /* renamed from: f */
    private int waypointCount;

    /* renamed from: g */
    private UnitCommand[] waypoints;

    /* renamed from: P */
    public AttackMode attackMode;

    /* renamed from: Q */
    int attackCooldown;

    /* renamed from: R */
    public BaseUnit attackTarget;

    /* renamed from: S */
    public float turretRotation;

    /* renamed from: T */
    public float targetTurretRotation;

    /* renamed from: U */
    public float turretTurnSpeed;

    /* renamed from: h */
    private boolean isMoving;
    private int i;

    /* renamed from: V */
    public float drawHeight;

    /* renamed from: W */
    public float radius;

    /* renamed from: X */
    public float health;

    /* renamed from: Y */
    public float maxHealth;

    /* renamed from: j */
    private boolean canAttack;

    /* renamed from: k */
    private boolean isPathingActive;
    private float l;
    private float m;
    private int n;
    private float o;
    private float p;
    private byte q;
    private int r;
    private float s;

    /* renamed from: t */
    private boolean isDead;

    /* renamed from: Z */
    public BaseUnit lastDamagedBy;
    public int aa;
    public float ab;
    public int ac;

    /* renamed from: ad */
    public UnitEntity transportedBy;
    public boolean ae;
    public boolean af;
    public int ag;
    public short ah;
    public float ai;
    public boolean aj;
    public float ak;
    public float al;
    public float am;
    public int an;
    public float ao;
    public boolean ap;
    public float aq;
    public boolean ar;
    public boolean as;
    public com.corrodinggames.rts.gameFramework.k.c au;

    /* renamed from: av */
    protected PositionData[] pathPositions;

    /* renamed from: aw */
    protected int activePathCount;

    /* renamed from: u */
    private boolean isVisible;
    private int v;
    private int w;
    public boolean ax;
    public boolean ay;
    public float az;
    public float aA;
    public AIUnitGroupBase aB;
    public BaseZone aC;
    public boolean aD;

    /* renamed from: aF */
    public static final com.corrodinggames.rts.gameFramework.m.ag selectedTeamPaint;
    public static final PointF aG;
    private com.corrodinggames.rts.gameFramework.m.ag x;
    private int y;
    private com.corrodinggames.rts.gameFramework.m.ag z;
    private int A;

    /* renamed from: B */
    private static final Paint paralyzedOverlayPaint;
    private static int C;

    /* renamed from: D */
    private static final com.corrodinggames.rts.gameFramework.m.ag baseTeamTint;

    /* renamed from: E */
    private static final com.corrodinggames.rts.gameFramework.m.ag selectedTeamTint;
    public static com.corrodinggames.rts.game.units.f.j aH;
    public byte aI;

    /* renamed from: aJ */
    public BaseUnit[] nearbyUnits;

    /* renamed from: aK */
    public float[] nearbyUnitDistances;

    /* renamed from: aL */
    public int nearbyUnitCount;
    public static final UnitList aM;
    public boolean aN;
    public boolean aO;
    static final UnitStateTracker aP;
    public static PassiveTargetCallback aQ;
    public static PassiveTargetCallback aR;
    public static MultiTargetPassiveCallback aS;
    public static MultiTargetPassiveCallback aT;
    com.corrodinggames.rts.gameFramework.k.k aU;
    static com.corrodinggames.rts.gameFramework.utility.m aV;
    public static final PositionData aW;

    /* renamed from: aX */
    protected static PorterDuffColorFilter overlayFilterLightGreen;

    /* renamed from: aY */
    protected static PorterDuffColorFilter overlayFilterGreen;

    /* renamed from: aZ */
    protected static PorterDuffColorFilter overlayFilterRed;

    /* renamed from: ba */
    protected static PorterDuffColorFilter overlayFilterBlue;

    /* renamed from: bb */
    protected static Paint overlayPaint1;

    /* renamed from: bc */
    protected static Paint overlayPaint2;

    /* renamed from: bd */
    protected static Paint overlayPaint3;

    /* renamed from: be */
    static final PointF tempPointF1;
    protected static final Vector3D bf;

    /* renamed from: bg */
    protected static final PointF tempPointF2;

    /* renamed from: bh */
    protected static final PointF tempPointF3;
    protected static final Vector3D bi;

    /* renamed from: bj */
    protected static final PointF tempPointF4;

    /* renamed from: bk */
    static final Point tempPoint1;

    /* renamed from: bl */
    static final Point tempPoint2;
    static final PointF bm;
    static final z bn;
    public static final NearestUnitFinder bo;
    public com.corrodinggames.rts.gameFramework.utility.m bp;
    static com.corrodinggames.rts.gameFramework.utility.m bq;
    public static boolean L = false;
    public static final UnitCommand[] O = new UnitCommand[0];
    public static final PositionData[] at = new PositionData[0];

    /* renamed from: aE */
    public static final com.corrodinggames.rts.gameFramework.m.ag defaultTeamPaint = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: d */
    public abstract Texture getTexture();

    /* renamed from: k */
    public abstract Texture getShadowTexture();

    /* renamed from: d */
    public abstract Texture getHeavyTankTurretTexture(int i);

    /* renamed from: I */
    public abstract boolean isBuildingTransportFull();

    /* renamed from: m */
    public abstract float getHeavyTankMovementSpeed();

    /* renamed from: b */
    public abstract float getHeavyTankAttackDamage(int i);

    /* renamed from: A */
    public abstract float getBuildingEffectVolume();

    /* renamed from: c */
    public abstract float getHeavyTankAttackRange(int i);

    /* renamed from: z */
    public abstract float getBuildingHealthBarSize();

    /* renamed from: a */
    public abstract void fireProjectile(BaseUnit baseUnit, int i);

    static {
        defaultTeamPaint.a(128, 255, 255, 255);
        defaultTeamPaint.o();
        selectedTeamPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        selectedTeamPaint.a(defaultTeamPaint);
        selectedTeamPaint.a(true);
        selectedTeamPaint.d(true);
        selectedTeamPaint.b(true);
        selectedTeamPaint.o();
        aG = new PointF();
        paralyzedOverlayPaint = new Paint();
        baseTeamTint = a(false);
        selectedTeamTint = a(true);
        aH = new com.corrodinggames.rts.game.units.f.j() { // from class: com.corrodinggames.rts.game.units.y.1
            @Override // com.corrodinggames.rts.game.units.f.j
            public void callback(UnitEntity unitEntity, float f, BaseUnit baseUnit) {
                unitEntity.a(baseUnit, f, true);
            }
        };
        aM = new UnitList();
        aP = new UnitStateTracker();
        aQ = new PassiveTargetCallback(true);
        aR = new PassiveTargetCallback(false);
        aS = new MultiTargetPassiveCallback(true);
        aT = new MultiTargetPassiveCallback(false);
        aV = new com.corrodinggames.rts.gameFramework.utility.m();
        aW = new PositionData();
        overlayFilterLightGreen = new PorterDuffColorFilter(Color.a(200, 255, 200), PorterDuff.Mode.MULTIPLY);
        overlayFilterGreen = new PorterDuffColorFilter(Color.a(70, 255, 70), PorterDuff.Mode.MULTIPLY);
        overlayFilterRed = new PorterDuffColorFilter(Color.a(255, 40, 40), PorterDuff.Mode.MULTIPLY);
        overlayFilterBlue = new PorterDuffColorFilter(Color.a(120, 120, 255), PorterDuff.Mode.MULTIPLY);
        overlayPaint1 = com.corrodinggames.rts.gameFramework.utility.y.b();
        overlayPaint2 = com.corrodinggames.rts.gameFramework.utility.y.b();
        overlayPaint3 = com.corrodinggames.rts.gameFramework.utility.y.b();
        tempPointF1 = new PointF();
        bf = new Vector3D();
        tempPointF2 = new PointF();
        tempPointF3 = new PointF();
        bi = new Vector3D();
        tempPointF4 = new PointF();
        tempPoint1 = new Point();
        tempPoint2 = new Point();
        bm = new PointF();
        bn = new z();
        bo = new NearestUnitFinder();
        bq = new com.corrodinggames.rts.gameFramework.utility.m();
    }

    /* renamed from: b */
    public void setBuiltPercentage(float f) {
        if (this.az < f) {
            this.az = f;
        }
    }

    /* renamed from: R */
    public Paint getSelectionPaint() {
        if (aO()) {
            return selectedTeamPaint;
        }
        return defaultTeamPaint;
    }

    /* renamed from: a */
    public static void copyWaypoints(UnitEntity unitEntity, UnitEntity unitEntity2) {
        try {
            GameOutputStream gameOutputStream = new GameOutputStream();
            int i = unitEntity.waypointCount;
            for (int i2 = 0; i2 < i; i2++) {
                unitEntity.waypoints[i2].serialize(gameOutputStream);
            }
            GameInputStream gameInputStream = new GameInputStream(gameOutputStream.toByteArray());
            unitEntity2.waypointCount = i;
            for (int i3 = 0; i3 < i; i3++) {
                int length = i3;
                unitEntity2.m(length);
                if (length >= unitEntity2.waypoints.length) {
                    GameEngine.getScaledValue("Too many waypoints:" + i3);
                    length = unitEntity2.waypoints.length - 1;
                }
                if (unitEntity2.waypoints[length] == null) {
                    unitEntity2.waypoints[length] = new UnitCommand();
                }
                unitEntity2.waypoints[length].deserialize(gameInputStream);
                unitEntity2.waypoints[length].resolveTargetUnitFromId();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeFloat(this.b);
        gameOutputStream.writeFloat(this.c);
        gameOutputStream.writeFloat(this.movementLevels[0].rotation);
        gameOutputStream.writeInt(this.waypointCount);
        int i = this.waypointCount;
        gameOutputStream.writeInt(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.waypoints[i2].serialize(gameOutputStream);
        }
        gameOutputStream.writeEnumOrdinalOrMinusOne(this.attackMode);
        BaseUnit baseUnit = this.attackTarget;
        if (baseUnit != null && baseUnit.isDestroyed) {
            baseUnit = null;
        }
        gameOutputStream.writeUnitIdOrNullBaseUnit(baseUnit);
        gameOutputStream.writeFloat(this.turretRotation);
        gameOutputStream.writeFloat(this.turretTurnSpeed);
        gameOutputStream.writeFloat(this.drawHeight);
        gameOutputStream.debugPlaceholder("pathing_active:");
        gameOutputStream.writeBoolean(this.isPathingActive);
        gameOutputStream.writeFloat(this.l);
        gameOutputStream.writeFloat(this.m);
        gameOutputStream.writeFloat(this.s);
        gameOutputStream.writeUnitIdOrNullUnitEntity(this.transportedBy);
        gameOutputStream.writeBoolean(this.ae);
        gameOutputStream.writeBoolean(this.af);
        gameOutputStream.writeBoolean(this.aj);
        gameOutputStream.writeFloat(this.ak);
        gameOutputStream.writeFloat(this.al);
        gameOutputStream.writeFloat(this.am);
        gameOutputStream.writeInt(this.an);
        gameOutputStream.writeInt(this.ac);
        gameOutputStream.debugPlaceholder("activePathCount:");
        gameOutputStream.writeInt(this.activePathCount);
        for (int i3 = 0; i3 < this.activePathCount; i3++) {
            this.pathPositions[i3].a(gameOutputStream);
        }
        gameOutputStream.writeInt(this.activePathCount);
        gameOutputStream.writeInt(this.v);
        if (gameOutputStream.isCompressionEnabled()) {
        }
        gameOutputStream.writeByte(12);
        gameOutputStream.writeFloat(this.o);
        gameOutputStream.writeFloat(this.p);
        gameOutputStream.writeFloat(this.d);
        gameOutputStream.writeFloat(this.e);
        gameOutputStream.writeBoolean(this.isVisible);
        gameOutputStream.writeFloat(this.ai);
        gameOutputStream.writeInt(this.n);
        gameOutputStream.writeFloat(this.radius);
        gameOutputStream.writeFloat(this.aq);
        gameOutputStream.writeBoolean(this.ar);
        gameOutputStream.writeBoolean(this.as);
        gameOutputStream.writeShort(this.ah);
        gameOutputStream.writeFloat(this.ab);
        gameOutputStream.writeInt(this.w);
        gameOutputStream.writeFloat(this.health);
        gameOutputStream.writeFloat(this.az);
        gameOutputStream.writeFloat(this.aA);
        AirUnitEffectManager.a(this, gameOutputStream);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.b = gameInputStream.readFloat();
        this.c = gameInputStream.readFloat();
        this.movementLevels[0].rotation = gameInputStream.readFloat();
        this.waypointCount = gameInputStream.readInt();
        if (this.waypointCount > 0) {
            m(Utility.min(this.waypointCount - 1, 29));
        }
        int i = 30;
        if (gameInputStream.getProtocolVersion() >= 42) {
            i = gameInputStream.readInt();
        }
        for (int i2 = 0; i2 < i; i2++) {
            int length = i2;
            m(length);
            if (length >= this.waypoints.length) {
                GameEngine.getScaledValue("Too many waypoints:" + i2);
                length = this.waypoints.length - 1;
            }
            if (this.waypoints[length] == null) {
                this.waypoints[length] = new UnitCommand();
            }
            this.waypoints[length].deserialize(gameInputStream);
        }
        this.attackMode = (AttackMode) gameInputStream.readEnumOrdinalOrNull(AttackMode.class);
        if (this.attackMode == AttackMode.outOfRange) {
            if (!isBuildingTransportFull()) {
                this.attackMode = AttackMode.onlyInRange;
            }
            if (gameInputStream.getProtocolVersion() < 74) {
                this.attackMode = AttackMode.onlyInRange;
            }
        }
        long longOptional = gameInputStream.readLongOptional();
        this.turretRotation = gameInputStream.readFloat();
        this.turretTurnSpeed = gameInputStream.readFloat();
        this.drawHeight = gameInputStream.readFloat();
        this.isPathingActive = gameInputStream.readBoolean();
        this.l = gameInputStream.readFloat();
        this.m = gameInputStream.readFloat();
        this.s = gameInputStream.readFloat();
        a(gameInputStream.readUnitEntity());
        this.ae = gameInputStream.readBoolean();
        this.af = gameInputStream.readBoolean();
        this.aj = gameInputStream.readBoolean();
        this.ak = gameInputStream.readFloat();
        this.al = gameInputStream.readFloat();
        this.am = gameInputStream.readFloat();
        this.an = gameInputStream.readInt();
        if (gameInputStream.getProtocolVersion() >= 18) {
            this.ac = gameInputStream.readInt();
        }
        if (gameInputStream.getProtocolVersion() >= 21) {
            int i3 = gameInputStream.readInt();
            for (int i4 = 0; i4 < i3; i4++) {
                l(i4);
                if (this.pathPositions[i4] == null) {
                    this.pathPositions[i4] = new PositionData();
                }
                this.pathPositions[i4].a(gameInputStream);
            }
        } else {
            for (int i5 = 0; i5 < 60; i5++) {
                l(i5);
                if (this.pathPositions[i5] == null) {
                    this.pathPositions[i5] = new PositionData();
                }
                this.pathPositions[i5].a(gameInputStream);
            }
        }
        this.activePathCount = gameInputStream.readInt();
        this.v = gameInputStream.readInt();
        byte b = gameInputStream.readByte();
        if (b >= 1) {
            this.o = gameInputStream.readFloat();
            this.p = gameInputStream.readFloat();
        }
        if (b >= 2) {
            this.d = gameInputStream.readFloat();
            this.e = gameInputStream.readFloat();
        }
        if (b >= 3) {
            this.isVisible = gameInputStream.readBoolean();
        }
        if (b >= 4) {
            this.ai = gameInputStream.readFloat();
            this.n = gameInputStream.readInt();
        }
        if (b >= 5) {
            this.radius = gameInputStream.readFloat();
        }
        if (b >= 6) {
            this.aq = gameInputStream.readFloat();
            this.ar = gameInputStream.readBoolean();
            this.as = gameInputStream.readBoolean();
        }
        if (b >= 7) {
            this.ah = gameInputStream.readShortValue();
        }
        if (b >= 8) {
            this.ab = gameInputStream.readFloat();
        }
        if (b >= 9) {
            this.w = gameInputStream.readInt();
        }
        if (b >= 10) {
            this.health = gameInputStream.readFloat();
        }
        if (b >= 11) {
            this.az = gameInputStream.readFloat();
            this.aA = gameInputStream.readFloat();
        }
        if (b >= 12) {
            AirUnitEffectManager.a(this, gameInputStream);
        }
        super.readFromStream(gameInputStream);
        if (!this.isDestroyed) {
            this.attackTarget = GameObject.a(longOptional, false);
            for (int i6 = 0; i6 < this.waypointCount; i6++) {
                if (this.waypoints[i6] == null) {
                    GameEngine.logInfo("readIn: convertUnitIds is null: " + i6 + " waypointsCount:" + this.waypointCount);
                } else {
                    this.waypoints[i6].resolveTargetUnitFromId();
                }
            }
        }
        updateTextures();
        if (this.isDestroyed) {
            this.ew = true;
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b */
    public void setUnitTeam(PlayerTeam playerTeam) {
        super.setUnitTeam(playerTeam);
        updateTextures();
    }

    /* renamed from: S */
    public void updateTextures() {
        this.baseTexture = getTexture();
        this.shadowTexture = getShadowTexture();
    }

    public float h(int i) {
        return 0.0f;
    }

    public float i(int i) {
        return 0.0f;
    }

    /* renamed from: T */
    public Texture getTransportUnloadPosition() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r0v33, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r0v34, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r0v35, types: [android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r0v36, types: [android.graphics.Paint] */
    public Paint a(int i, ColorFilter colorFilter, boolean z) {
        com.corrodinggames.rts.gameFramework.m.ag agVar;
        int i2;
        if (i == -1 && colorFilter == null) {
            if (z) {
                return selectedTeamTint;
            }
            return baseTeamTint;
        }
        if (this.isUnitParalyzed) {
            if (colorFilter == null) {
                agVar = paralyzedOverlayPaint;
                i2 = C;
                C = i;
            } else {
                agVar = paralyzedOverlayPaint;
                i2 = -1;
                if (colorFilter == overlayFilterRed) {
                    agVar = overlayPaint2;
                }
                if (colorFilter == overlayFilterGreen) {
                    agVar = overlayPaint1;
                }
                if (colorFilter == overlayFilterBlue) {
                    agVar = overlayPaint3;
                }
            }
        } else if (z) {
            if (this.z == null) {
                this.z = a(true);
            }
            agVar = this.z;
            i2 = this.A;
            this.A = i;
        } else {
            if (this.x == null) {
                this.x = a(false);
            }
            agVar = this.x;
            i2 = this.y;
            this.y = i;
        }
        if (i2 != i) {
            agVar.b(i);
        }
        if (agVar.h() != colorFilter) {
            agVar.a(colorFilter);
        }
        return agVar;
    }

    public static com.corrodinggames.rts.gameFramework.m.ag a(boolean z) {
        com.corrodinggames.rts.gameFramework.m.ag agVar = new com.corrodinggames.rts.gameFramework.m.ag();
        if (z) {
            agVar.a(true);
            agVar.d(true);
            agVar.b(true);
        } else {
            agVar.a(false);
            agVar.d(false);
            agVar.b(false);
        }
        return agVar;
    }

    public UnitEntity(boolean z) {
        super(z);
        this.waypointCount = 0;
        this.waypoints = O;
        this.attackMode = AttackMode.onlyInRange;
        this.attackCooldown = -9999;
        this.i = -9999;
        this.l = 3.0f;
        this.m = 3.0f;
        this.aj = false;
        this.ak = 0.0f;
        this.al = 0.0f;
        this.am = 0.0f;
        this.an = 0;
        this.ao = 0.0f;
        this.aq = -999.0f;
        this.ar = false;
        this.as = false;
        this.pathPositions = at;
        this.activePathCount = 0;
        this.v = 0;
        this.ax = true;
        this.x = null;
        this.z = null;
        this.aI = (byte) 0;
        this.nearbyUnitCount = -9999;
        this.aU = null;
    }

    public final void j(int i) {
        int techLevel = getTechLevel();
        for (int i2 = 0; i2 < techLevel; i2++) {
            this.movementLevels[i2].a(i);
        }
    }

    public void a(String str) {
        String unitTypeDescriptionShort;
        if (r() != null) {
            unitTypeDescriptionShort = r().getUnitTypeDescriptionShort();
        } else {
            unitTypeDescriptionShort = "<NO UNIT TYPE>";
        }
        GameEngine.logInfo("(Unit log:" + unitTypeDescriptionShort + " id:" + this.objectId + "): " + str);
    }

    /* renamed from: U */
    public void getTransportLoadPosition() {
        String unitTypeDescriptionShort;
        if (r() != null) {
            unitTypeDescriptionShort = r().getUnitTypeDescriptionShort();
        } else {
            unitTypeDescriptionShort = "<NO UNIT TYPE>";
        }
        GameEngine.logInfo("---- Debug for:" + unitTypeDescriptionShort + " id:" + this.objectId + "---");
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        float heavyTankShadowTexture;
        float fFastCos;
        float fFastSin;
        super.updateAirUnitPhysics(f);
        if (this.ay) {
            this.ay = false;
        }
        if (this.acceleration != 0.0f) {
            this.acceleration = Utility.trim(this.acceleration, f);
        }
        if (!this.isDestroyed && isAlive()) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (this.az > 0.0f) {
                this.az = Utility.trim(this.az, f);
            }
            if (this.aA > 0.0f) {
                this.aA = Utility.trim(this.aA, f);
            }
            if (this.bp != null) {
                AirUnitEffectManager.a(this, f);
            }
            float fFastCos2 = this.posX;
            float unitMaxSpeed = this.posY;
            int techLevel = getTechLevel();
            for (int i = 0; i < techLevel; i++) {
                UnitMovementData unitMovementData = this.movementLevels[i];
                if (unitMovementData.velocityY == 0.0f) {
                    float unitWidth = getUnitWidth(i);
                    if (isTurret(i, f) && unitMovementData.targetX != unitWidth) {
                        if (Utility.abs(Utility.endsWith(unitMovementData.targetX, unitWidth, 360.0f)) < 0.5f) {
                            unitMovementData.velocityY = 20.0f;
                            unitMovementData.velocityX = 0.0f;
                        } else {
                            a(f, unitWidth, i);
                        }
                    }
                } else {
                    unitMovementData.velocityY = Utility.trim(unitMovementData.velocityY, f);
                }
            }
            if (!bk()) {
                k(f);
            }
            for (int i2 = 0; i2 < techLevel; i2++) {
                UnitMovementData unitMovementData2 = this.movementLevels[i2];
                if (unitMovementData2.rotation != 0.0f) {
                    unitMovementData2.rotation = Utility.trim(unitMovementData2.rotation, f);
                }
            }
            boolean zIsUnitGenerator = isUnitGenerator();
            boolean z = (this.velocityX == 0.0f && this.velocityY == 0.0f) ? false : true;
            if ((this.rotation != 0.0f || z) && isBuildingTransportFull()) {
                float f2 = this.rotationSpeed;
                float buildingHealthBarSize = getBuildingHealthBarSize();
                if (isUnitConverter()) {
                    f2 = this.targetRotation;
                }
                if (!zIsUnitGenerator) {
                    float f3 = buildingHealthBarSize * this.rotation * f;
                    fFastCos2 += Utility.fastCos(f2) * f3;
                    unitMaxSpeed += Utility.fastSin(f2) * f3 * getUnitMaxSpeed();
                    if (z) {
                        fFastCos2 += this.velocityX * f;
                        unitMaxSpeed += this.velocityY * f * getUnitMaxSpeed();
                        if (Utility.distanceSq(0.0f, 0.0f, this.velocityX, this.velocityY) > buildingHealthBarSize * buildingHealthBarSize) {
                            this.velocityX = (float) (this.velocityX - ((this.velocityX * 0.05d) * f));
                            this.velocityY = (float) (this.velocityY - ((this.velocityY * 0.05d) * f));
                        }
                        this.velocityX = Utility.distanceSq(this.velocityX, 0.0f, 0.5f * buildingHealthBarSize * f);
                        this.velocityY = Utility.distanceSq(this.velocityY, 0.0f, 0.5f * buildingHealthBarSize * f);
                    }
                } else {
                    if (this.rotation != 0.0f) {
                        heavyTankShadowTexture = getHeavyTankReloadTime() * 1.41f;
                        fFastCos = Utility.fastCos(f2) * buildingHealthBarSize * this.rotation;
                        fFastSin = Utility.fastSin(f2) * buildingHealthBarSize * this.rotation;
                    } else {
                        heavyTankShadowTexture = getHeavyTankShadowTexture() * 1.41f;
                        fFastCos = 0.0f;
                        fFastSin = 0.0f;
                    }
                    float fDistanceSq = Utility.distanceSq(this.velocityX, this.velocityY, fFastCos, fFastSin);
                    if (fDistanceSq > buildingHealthBarSize * buildingHealthBarSize) {
                        this.velocityX = (float) (this.velocityX - ((this.velocityX * 0.05d) * f));
                        this.velocityY = (float) (this.velocityY - ((this.velocityY * 0.05d) * f));
                    }
                    float f4 = heavyTankShadowTexture * f;
                    if (fDistanceSq < f4 * f4) {
                        this.velocityX = fFastCos;
                        this.velocityY = fFastSin;
                    } else {
                        float angleBetweenPoints = Utility.getAngleBetweenPoints(this.velocityX, this.velocityY, fFastCos, fFastSin);
                        this.velocityX += Utility.fastCos(angleBetweenPoints) * f4;
                        this.velocityY += Utility.fastSin(angleBetweenPoints) * f4;
                    }
                    fFastCos2 += this.velocityX * f;
                    unitMaxSpeed += this.velocityY * f * getUnitMaxSpeed();
                }
                this.ay = true;
            }
            if (this.worldX != 0.0f || this.worldY != 0.0f) {
                this.worldX = Utility.clampTo255(this.worldX, -9.0f, 9.0f);
                this.worldY = Utility.clampTo255(this.worldY, -9.0f, 9.0f);
                fFastCos2 += this.worldX;
                unitMaxSpeed += this.worldY;
                this.worldY = 0.0f;
                this.worldX = 0.0f;
                this.ay = true;
            }
            if (this.ay && isBuildingTransportFull() && this.parentEntity == null) {
                a(f, gameEngine, fFastCos2, unitMaxSpeed);
            }
            if (this.ax) {
                this.ax = false;
                c(false);
                this.ay = true;
            }
        }
    }

    private void a(float f, GameEngine gameEngine, float f2, float f3) {
        TileMap tileMap = gameEngine.tileMap;
        float f4 = tileMap.tileScaleX;
        float f5 = tileMap.tileScaleY;
        float f6 = this.posX * f4;
        float f7 = this.posY * f5;
        float f8 = f2 * f4;
        float f9 = f3 * f5;
        PointF pointFA = null;
        boolean z = false;
        int iMax = Utility.max(f6);
        int iMax2 = Utility.max(f7);
        int iMax3 = Utility.max(f8);
        int iMax4 = Utility.max(f9);
        if ((iMax != iMax3 || iMax2 != iMax4) && this.acceleration == 0.0f && gameEngine.pathfindingEngine.a(getAirUnitMovementType(), iMax3, iMax4)) {
            if (iMax != iMax3 && iMax2 != iMax4) {
                boolean zA = gameEngine.pathfindingEngine.a(getAirUnitMovementType(), iMax, iMax4);
                boolean zA2 = gameEngine.pathfindingEngine.a(getAirUnitMovementType(), iMax3, iMax2);
                if (zA && zA2) {
                    z = true;
                    aG.a(f6, f7);
                    pointFA = aG;
                }
                if (pointFA == null && zA) {
                    pointFA = PathfindingUtils.a(getAirUnitMovementType(), f6, f7, f8, f9, iMax, iMax4, false);
                }
                if (pointFA == null && zA2) {
                    pointFA = PathfindingUtils.a(getAirUnitMovementType(), f6, f7, f8, f9, iMax3, iMax2, false);
                }
            }
            if (pointFA == null) {
                pointFA = PathfindingUtils.a(getAirUnitMovementType(), f6, f7, f8, f9, iMax3, iMax4, false);
            }
            if (pointFA == null) {
                z = true;
                aG.a(f6, f7);
                pointFA = aG;
            }
        }
        boolean z2 = false;
        if (pointFA != null) {
            boolean z3 = false;
            if (gameEngine.pathfindingEngine.a(getAirUnitMovementType(), iMax, iMax2) && !gameEngine.pathfindingEngine.b(getAirUnitMovementType(), iMax3, iMax4)) {
                z3 = true;
            }
            if (!z3) {
                f2 = pointFA.a * tileMap.tileWorldSizeX;
                f3 = pointFA.b * tileMap.tileWorldSizeY;
                z2 = true;
            } else {
                z = false;
            }
        }
        if (z2) {
            this.b += f;
            this.a = 0;
        } else if (this.b != 0.0f && f > 0.0f) {
            this.a++;
            if (this.a >= 3) {
                this.b = 0.0f;
            }
        }
        if (!z) {
            int iMax5 = Utility.max(f2 * f4);
            int iMax6 = Utility.max(f3 * f5);
            this.posX = f2;
            this.posY = f3;
            if (iMax != iMax5 || iMax2 != iMax6) {
                c(true);
            }
        }
    }

    public void b(float f, float f2) {
        TileMap tileMap = GameEngine.getInstance().tileMap;
        float f3 = tileMap.tileScaleX;
        float f4 = tileMap.tileScaleY;
        int iMax = Utility.max(this.posX * f3);
        int iMax2 = Utility.max(this.posY * f4);
        int iMax3 = Utility.max(f * f3);
        int iMax4 = Utility.max(f2 * f4);
        this.posX = f;
        this.posY = f2;
        if (iMax != iMax3 || iMax2 != iMax4) {
            c(true);
        }
    }

    public static void g(float f) {
        int i;
        float f2;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.performanceProfiler.a(ProfilerSection.update_do_all_collisions);
        int i2 = gameEngine.lastTick;
        UnitList unitList = aM;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i3 = 0; i3 < size; i3++) {
            baseUnitArrA[i3].bR();
        }
        for (int i4 = 0; i4 < size; i4++) {
            if (baseUnitArrA[i4] instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnitArrA[i4];
                if ((unitEntity.ay || unitEntity.isMoving) && unitEntity.isBuildingTransportFull() && unitEntity.nearbyUnitCount <= i2) {
                    unitEntity.isMoving = false;
                    unitEntity.ay = true;
                    if (unitEntity.isRepairing) {
                        f2 = unitEntity.speed + 7.0f;
                        if (unitEntity.aI > 9) {
                            unitEntity.nearbyUnitCount = i2 + 200 + (i4 % 50);
                        } else {
                            unitEntity.nearbyUnitCount = i2 + 50 + (i4 % 50);
                        }
                    } else {
                        f2 = unitEntity.speed + 5.0f;
                        unitEntity.nearbyUnitCount = i2 + 250 + (i4 % 50);
                    }
                    unitEntity.aI = (byte) 0;
                    unitList.clear();
                    gameEngine.unitSpatialIndex.b(unitEntity.posX, unitEntity.posY, f2, unitList);
                    BaseUnit[] baseUnitArrA2 = unitList.a();
                    int i5 = unitList.b;
                    for (int i6 = 0; i6 < i5; i6++) {
                        unitEntity.a(baseUnitArrA2[i6], f, true);
                    }
                    if (unitEntity.aI > 9 && unitEntity.unitFlags1 > i2 - 400) {
                        unitEntity.nearbyUnitCount = gameEngine.lastTick + 5 + (i4 % 5);
                        unitEntity.isMoving = true;
                    }
                }
            }
        }
        gameEngine.performanceProfiler.b(ProfilerSection.update_do_all_collisions);
        gameEngine.performanceProfiler.a(ProfilerSection.update_do_all_collisions2);
        for (int i7 = 0; i7 < size; i7++) {
            if (baseUnitArrA[i7] instanceof UnitEntity) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnitArrA[i7];
                if (unitEntity2.ay && (i = unitEntity2.aI) > 0 && unitEntity2.isBuildingTransportFull()) {
                    if (!unitEntity2.isMoving) {
                        unitEntity2.isMoving = true;
                    }
                    for (int i8 = 0; i8 < i; i8++) {
                        unitEntity2.a(unitEntity2.nearbyUnits[i8], f, false);
                    }
                }
            }
        }
        gameEngine.performanceProfiler.b(ProfilerSection.update_do_all_collisions2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(BaseUnit baseUnit, float f, boolean z) {
        int i;
        UnitCommand unitCommandAr;
        UnitCommand unitCommandAr2;
        if (baseUnit == this || (i = this.attackCooldown) == -1 || i != baseUnit.attackCooldown || this.targetUnit == baseUnit || baseUnit.targetUnit == this) {
            return;
        }
        float f2 = this.posX + this.worldX;
        float f3 = this.posY + this.worldY;
        float f4 = baseUnit.posX + baseUnit.worldX;
        float f5 = baseUnit.posY + baseUnit.worldY;
        float fDistanceSq = Utility.distanceSq(f2, f3, f4, f5);
        float f6 = this.speed + baseUnit.speed;
        if (z) {
            float f7 = fDistanceSq;
            if (fDistanceSq < f6 * f6) {
                f7 = 0.0f;
            }
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                int i2 = unitEntity.aI;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (unitEntity.nearbyUnits[i3] == this) {
                        return;
                    }
                }
            }
            if (this.nearbyUnits == null) {
                this.nearbyUnits = new BaseUnit[10];
                this.nearbyUnitDistances = new float[10];
            }
            BaseUnit[] baseUnitArr = this.nearbyUnits;
            float[] fArr = this.nearbyUnitDistances;
            int i4 = -1;
            int i5 = 0;
            while (true) {
                if (i5 >= this.aI) {
                    break;
                }
                if (f7 >= fArr[i5]) {
                    i5++;
                } else {
                    i4 = i5;
                    break;
                }
            }
            if (i4 == -1) {
                if (this.aI < baseUnitArr.length) {
                    i4 = this.aI;
                } else {
                    return;
                }
            }
            if (this.aI < baseUnitArr.length) {
                this.aI = (byte) (this.aI + 1);
            }
            for (int i6 = this.aI - 1; i6 > i4; i6--) {
                baseUnitArr[i6] = baseUnitArr[i6 - 1];
            }
            baseUnitArr[i4] = baseUnit;
            fArr[i4] = f7;
            return;
        }
        if (fDistanceSq < f6 * f6 && !baseUnit.a(this, f) && !a(baseUnit, f)) {
            float angleBetweenPoints = Utility.getAngleBetweenPoints(f2, f3, f4, f5);
            float fSqrt = (f6 - ((float) Math.sqrt(fDistanceSq))) + 0.001f;
            if (fSqrt <= 0.0f) {
                return;
            }
            int iS = updateTexture(baseUnit);
            int iUpdateTexture = baseUnit.updateTexture(this);
            int i7 = iS > iUpdateTexture ? iS : iUpdateTexture;
            if (i7 != 0) {
                float f8 = (fSqrt / i7) * f;
                if (f8 > fSqrt) {
                    f8 = fSqrt;
                }
                fSqrt = f8;
            }
            float f9 = fSqrt * 0.95f;
            if (f9 > 1.0f) {
                f9 *= 0.7f;
            }
            if (f9 > 3.0f) {
                f9 = 3.0f + ((f9 - 3.0f) * 0.7f);
            }
            if (f9 > 6.0f) {
                f9 = 6.0f + ((f9 - 6.0f) * 0.7f);
            }
            if (f9 > 10.0f) {
                f9 = 10.0f + ((f9 - 10.0f) * 0.7f);
            }
            float f10 = 0.0f;
            float fBN = getHeavyTankMaxHealth();
            float heavyTankMaxHealth = baseUnit.getHeavyTankMaxHealth();
            UnitEntity unitEntity2 = null;
            if (baseUnit instanceof UnitEntity) {
                unitEntity2 = (UnitEntity) baseUnit;
            }
            if (this.team == baseUnit.team) {
                boolean z2 = false;
                float f11 = 1.7f;
                if (unitEntity2 != null) {
                    UnitEntity unitEntity3 = unitEntity2;
                    if (this.radius > 200.0f || unitEntity3.radius > 200.0f) {
                        f11 = 5.0f;
                    }
                    if (this.transportedBy == unitEntity3) {
                        heavyTankMaxHealth *= f11;
                        z2 = true;
                    }
                    if (unitEntity3.transportedBy == this) {
                        fBN *= f11;
                        z2 = true;
                    }
                    if (!z2) {
                        if (this.ae && unitEntity3.transportedBy != null) {
                            fBN *= f11;
                        } else if (unitEntity3.ae && this.transportedBy != null) {
                            heavyTankMaxHealth *= f11;
                        } else if (this.c == 0.0f && unitEntity3.c != 0.0f) {
                            fBN *= f11;
                        } else if (unitEntity3.c == 0.0f && this.c != 0.0f) {
                            heavyTankMaxHealth *= f11;
                        }
                    }
                }
            }
            if (baseUnit instanceof MovableUnit) {
                f10 = fBN / (fBN + heavyTankMaxHealth);
            }
            float f12 = 1.0f - f10;
            float fFastCos = Utility.fastCos(angleBetweenPoints);
            float fFastSin = Utility.fastSin(angleBetweenPoints);
            if (baseUnit instanceof MovableUnit) {
                float f13 = f9 * f10;
                baseUnit.worldX += fFastCos * f13;
                baseUnit.worldY += fFastSin * f13;
            }
            float f14 = f9 * f12;
            this.worldX -= fFastCos * f14;
            this.worldY -= fFastSin * f14;
            int i8 = GameEngine.getInstance().currentTick;
            this.lastDamagedBy = baseUnit;
            this.aa = i8;
            if (unitEntity2 != null) {
                UnitEntity unitEntity4 = unitEntity2;
                unitEntity4.lastDamagedBy = this;
                unitEntity4.aa = i8;
                if (this.ac != 0 && this.ac == unitEntity4.ac) {
                    if (ar() == null && (unitCommandAr2 = unitEntity4.ar()) != null && (unitCommandAr2.commandType == UnitCommandType.move || unitCommandAr2.commandType == UnitCommandType.attackMove)) {
                        unitEntity4.ay();
                    }
                    if (unitEntity4.ar() == null && (unitCommandAr = ar()) != null) {
                        if (unitCommandAr.commandType == UnitCommandType.move || unitCommandAr.commandType == UnitCommandType.attackMove) {
                            ay();
                        }
                    }
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: V */
    public int getUnitMovementType() {
        return 1;
    }

    /* renamed from: a */
    public void setFactoryLevel(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void W() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.team == gameEngine.playerTeam) {
            gameEngine.gameUI.warLogDisplay.b(this);
        }
    }

    public float b(float f, float f2, float f3) {
        if (spawnUnitFromTransport()) {
            if (isBuildingLocked()) {
                return 0.0f;
            }
            return c(f, Utility.getAngleBetweenPoints(this.posX, this.posY, f2, f3));
        }
        if (getTechLevel() < 1) {
            return 0.0f;
        }
        int iMo190aT = mo190aT();
        if (iMo190aT == -1) {
            iMo190aT = 0;
        }
        PointF pointFCanTransportUnitType = canTransportUnitType(iMo190aT);
        float angleBetweenPoints = Utility.getAngleBetweenPoints(pointFCanTransportUnitType.a, pointFCanTransportUnitType.b, f2, f3);
        this.movementLevels[iMo190aT].a(70);
        return a(f, angleBetweenPoints, iMo190aT);
    }

    public float c(float f, float f2) {
        boolean z = false;
        boolean z2 = false;
        if (this.isRotating && bb()) {
            z = true;
            z2 = true;
        }
        return a(f, f2, z, z2);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void h(float f) {
        float fEndsWith = Utility.endsWith(this.rotationSpeed, f, 360.0f);
        if (Utility.abs(fEndsWith) > 0.01d) {
            i(fEndsWith);
        }
    }

    public float a(float f, float f2, boolean z, boolean z2) {
        this.targetRotation = f2;
        if (Utility.abs(this.rotationSpeed - f2) < 0.01f) {
            if (z && this.isRotating) {
                j(25);
                this.isRotating = false;
                return 0.0f;
            }
            return 0.0f;
        }
        float fEndsWith = Utility.endsWith(this.rotationSpeed, f2, 360.0f);
        if (z) {
            if (z2 && Utility.abs(fEndsWith) > 100.0f) {
                fEndsWith = Utility.endsWith(this.rotationSpeed, f2 + 180.0f, 360.0f);
                if (!this.isRotating) {
                    j(25);
                    this.isRotating = true;
                }
            } else if (this.isRotating) {
                j(25);
                this.isRotating = false;
            }
        }
        if (Utility.abs(fEndsWith) < 0.01f) {
            return 0.0f;
        }
        if (this.az <= 0.0f) {
            float heavyTankSoundPitch = getHeavyTankSoundPitch();
            if (heavyTankSoundPitch <= 0.0f) {
                float buildingEffectVolume = (fEndsWith > 0.0f ? 1.0f : -1.0f) * getBuildingEffectVolume() * f;
                if (Utility.abs(buildingEffectVolume) > Utility.abs(fEndsWith)) {
                    buildingEffectVolume = fEndsWith;
                }
                i(buildingEffectVolume);
            } else {
                float f3 = fEndsWith > 0.0f ? 1.0f : -1.0f;
                if (Utility.abs(fEndsWith) < Utility.abs(this.direction) / heavyTankSoundPitch) {
                    this.direction = Utility.distanceSq(this.direction, f3 * heavyTankSoundPitch, heavyTankSoundPitch * f);
                } else {
                    this.direction = Utility.distanceSq(this.direction, f3 * getBuildingEffectVolume(), heavyTankSoundPitch * f);
                }
                float f4 = this.direction * f;
                if (Utility.abs(f4) > Utility.abs(fEndsWith)) {
                    this.direction = 0.0f;
                    f4 = fEndsWith;
                }
                i(f4);
            }
        }
        return fEndsWith;
    }

    public void i(float f) {
        this.rotationSpeed += f;
        if (this.rotationSpeed > 180.0f) {
            this.rotationSpeed -= 360.0f;
        }
        if (this.rotationSpeed < -180.0f) {
            this.rotationSpeed += 360.0f;
        }
        if (isUnitUpgraded()) {
            int techLevel = getTechLevel();
            for (int i = 0; i < techLevel; i++) {
                UnitMovementData unitMovementData = this.movementLevels[i];
                unitMovementData.targetX += f;
                if (unitMovementData.targetX > 180.0f) {
                    unitMovementData.targetX -= 360.0f;
                }
                if (unitMovementData.targetX < -180.0f) {
                    unitMovementData.targetX += 360.0f;
                }
            }
        }
    }

    public void j(float f) {
        int techLevel = getTechLevel();
        for (int i = 0; i < techLevel; i++) {
            this.movementLevels[i].targetX = f + drawCustomUnit(i);
        }
    }

    public void a(int i, float f) {
        this.movementLevels[i].targetX += f;
    }

    public float a(float f, float f2, int i) {
        float f3;
        UnitMovementData unitMovementData = this.movementLevels[i];
        float fEndsWith = Utility.endsWith(unitMovementData.targetX, f2, 360.0f);
        if (fEndsWith == 0.0f) {
            return fEndsWith;
        }
        float turretTurnSpeed = getTurretTurnSpeed(i);
        if (turretTurnSpeed <= 0.0f) {
            float fEndsWith2 = Utility.endsWith(unitMovementData.targetX, f2, getHeavyTankAttackRange(i) * f);
            a(i, fEndsWith2);
            f3 = fEndsWith - fEndsWith2;
        } else {
            float fY = y(i);
            float f4 = fEndsWith > 0.0f ? 1.0f : -1.0f;
            float fAbs = Utility.abs(unitMovementData.velocityX) / fY;
            boolean z = ((fEndsWith > 0.0f ? 1 : (fEndsWith == 0.0f ? 0 : -1)) > 0) == ((unitMovementData.velocityX > 0.0f ? 1 : (unitMovementData.velocityX == 0.0f ? 0 : -1)) > 0);
            if (Utility.abs(fEndsWith) < fAbs && z) {
                unitMovementData.velocityX = Utility.distanceSq(unitMovementData.velocityX, f4 * fY, fY * f);
            } else {
                unitMovementData.velocityX = Utility.distanceSq(unitMovementData.velocityX, f4 * getHeavyTankAttackRange(i), turretTurnSpeed * f);
            }
            float f5 = unitMovementData.velocityX * f;
            if (Utility.abs(f5) > Utility.abs(fEndsWith)) {
                unitMovementData.velocityX = 0.0f;
                f5 = fEndsWith;
            }
            a(i, f5);
            f3 = fEndsWith - f5;
        }
        return f3;
    }

    public BaseUnit X() {
        UnitCommand unitCommandAr;
        if (this.isMoving && (unitCommandAr = ar()) != null) {
            if ((unitCommandAr.commandType == UnitCommandType.repair || unitCommandAr.commandType == UnitCommandType.reclaim) && unitCommandAr.targetUnit != null && !unitCommandAr.targetUnit.isDestroyed) {
                return unitCommandAr.targetUnit;
            }
            return null;
        }
        return null;
    }

    public boolean Y() {
        UnitCommand unitCommandAr = ar();
        if (unitCommandAr != null && unitCommandAr.commandType == UnitCommandType.reclaim) {
            return true;
        }
        return false;
    }

    private void a(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        if (unitCommand.actionId == null) {
            ay();
            unitCommand = null;
        }
        if (unitCommand != null) {
            if (unitCommand.commandType == UnitCommandType.triggerActionWhenInRange) {
            }
            if (1 != 0) {
                AbstractUnitAction abstractUnitActionA = validateActionId(unitCommand.actionId);
                getTransportLoadPosition();
                if (abstractUnitActionA == null) {
                    a("Failed to find action:" + unitCommand.actionId.getId());
                } else {
                    a(abstractUnitActionA, false, new PointF(unitCommand.targetX, unitCommand.targetY), unitCommand.targetUnit);
                }
                ay();
            }
        }
    }

    private void b(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        BaseUnit targetUnit = unitCommand.getTargetUnit();
        if (targetUnit != null) {
            this.attackTarget = targetUnit;
            if (this.targetTurretRotation > 5.0f) {
                this.targetTurretRotation = 5.0f;
            }
        }
        ay();
    }

    private void c(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        float f2;
        BaseUnit baseUnitX;
        UnitCommand unitCommandAo;
        UnitCommand unitCommandAo2;
        float targetX = unitCommand.getTargetX();
        float targetY = unitCommand.getTargetY();
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, targetX, targetY);
        boolean z = unitCommand.commandType == UnitCommandType.guard || unitCommand.commandType == UnitCommandType.follow;
        boolean z2 = unitCommand.commandType == UnitCommandType.guard;
        BaseUnit baseUnit = unitCommand.targetUnit;
        if (z) {
            if (baseUnit == null || baseUnit.isDestroyed) {
                ay();
                unitCommand = null;
            }
            if (unitCommand != null && baseUnit != null && !baseUnit.getUnitAIPriority() && this.team.c(baseUnit.team)) {
                ay();
                unitCommand = null;
            }
        }
        if (unitCommand != null) {
            boolean z3 = false;
            float f3 = this.speed;
            if (z) {
                f3 += baseUnit.speed;
            }
            if (unitCommand.commandType == UnitCommandType.follow) {
                if (this.isRepairing) {
                    f2 = f3 + 30.0f;
                } else {
                    f2 = f3 + 50.0f;
                }
            } else if (this.isRepairing) {
                f2 = f3 + 80.0f;
            } else {
                f2 = f3 + 100.0f;
            }
            if (fDistanceSq > f2 * f2) {
                this.isPathingActive = true;
                this.l = targetX;
                this.m = targetY;
                this.n = 2;
                if (this.s > 90.0f) {
                    this.s = 90.0f;
                }
                this.r = 18;
                if (this.transportedBy != null && !this.transportedBy.isAlive()) {
                    unitStateTracker.isReset = false;
                }
            } else {
                this.w = 0;
            }
            unitStateTracker.isReset = false;
            if (0 == 0 && this.attackTarget != null && !this.attackTarget.isDestroyed) {
                boolean z4 = false;
                if (b(this.attackTarget, false)) {
                    z4 = true;
                }
                if (z4) {
                    float fDistanceSq2 = Utility.distanceSq(this.posX, this.posY, this.attackTarget.posX, this.attackTarget.posY);
                    float fO = o(this.attackTarget);
                    boolean z5 = false;
                    boolean z6 = false;
                    if (fDistanceSq2 < fO * fO) {
                        z6 = true;
                    }
                    if (z6 && !aa()) {
                        z6 = false;
                    }
                    if (fDistanceSq < 22500.0f) {
                        this.w = 0;
                    }
                    if (!z6 && (this.w == 1 || fDistanceSq > 122500.0f)) {
                        z5 = true;
                        this.w = 1;
                    }
                    if (fDistanceSq > 302500.0f || (this.w == 1 && fDistanceSq > 202500.0f)) {
                        z5 = true;
                        this.w = 1;
                    }
                    if (!z5) {
                        z3 = true;
                        this.w = 0;
                        if (z6) {
                            this.isPathingActive = false;
                        } else {
                            if (this.s > 90.0f) {
                                this.s = 90.0f;
                            }
                            this.isPathingActive = true;
                            this.l = this.attackTarget.posX;
                            this.m = this.attackTarget.posY;
                            this.n = 0;
                            this.canAttack = true;
                        }
                    }
                }
            }
            if (z2 && !z3) {
                BaseUnit baseUnitQ = baseUnit.q(2.0f);
                if (baseUnitQ != null && !b(baseUnitQ, true)) {
                    baseUnitQ = null;
                }
                if (baseUnitQ == null && this.w != 1) {
                    baseUnitQ = q(2.0f);
                    if (baseUnitQ != null && !b(baseUnitQ, true)) {
                        baseUnitQ = null;
                    }
                }
                if (baseUnitQ != null) {
                    z3 = true;
                    if (this.s > 90.0f) {
                        this.s = 90.0f;
                    }
                    this.isPathingActive = true;
                    this.l = baseUnitQ.posX;
                    this.m = baseUnitQ.posY;
                    this.n = 0;
                    this.canAttack = true;
                }
            }
            if (z2 && !z3 && isBuildingBlocked(baseUnit) && ((baseUnit.currentHealth < baseUnit.maxHealth || baseUnit.deceleration < 1.0f) && isBuildingBlocked(baseUnit) && (unitCommandAo2 = ao()) != null)) {
                unitCommandAo2.setRepairCommand(baseUnit);
                unitCommandAo2.isRepeating = true;
                z3 = true;
                if (this.s > 20.0f) {
                    this.s = 20.0f;
                }
            }
            if (z2 && !z3 && canMove() && (baseUnit instanceof UnitEntity) && (baseUnitX = ((UnitEntity) baseUnit).X()) != null && isBuildingBlocked(baseUnitX) && (unitCommandAo = ao()) != null) {
                unitCommandAo.setRepairCommand(baseUnitX);
                unitCommandAo.isRepeating = true;
                if (this.s > 20.0f) {
                    this.s = 20.0f;
                }
            }
        }
    }

    private void d(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        float targetX = unitCommand.getTargetX();
        float targetY = unitCommand.getTargetY();
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, targetX, targetY);
        if (unitCommand.targetUnit == null || unitCommand.targetUnit.isDestroyed) {
            ay();
            unitCommand = null;
        }
        if (unitCommand != null) {
            boolean z = false;
            if (unitCommand.targetUnit.isBuildingLocked()) {
                if (fDistanceSq < 961.0f) {
                    this.maxHealth += f;
                }
                if (this.maxHealth > 240.0f) {
                    z = true;
                }
                float f2 = 21.0f;
                if (unitCommand.targetUnit.getBuildingTargetRect().a()) {
                    f2 = 11.0f;
                }
                if (this.b > 0.0f) {
                    f2 = unitCommand.targetUnit.speed + this.speed + 31.0f;
                }
                if (fDistanceSq < f2 * f2) {
                    z = true;
                }
            } else {
                float f3 = unitCommand.targetUnit.speed + this.speed + 5.0f;
                if (fDistanceSq < f3 * f3) {
                    z = true;
                }
            }
            if (!z) {
                this.isPathingActive = true;
                this.l = targetX;
                this.m = targetY;
                this.n = 0;
                if (unitCommand.targetUnit.isBuildingLocked()) {
                    Rect buildingTargetRect = unitCommand.targetUnit.getBuildingTargetRect();
                    this.n = Utility.min(buildingTargetRect.c() / 2, buildingTargetRect.b() / 2) + 1;
                }
                if (this.s > 90.0f) {
                    this.s = 90.0f;
                }
                this.r = 18;
                if (fDistanceSq < 48400.0f) {
                    unitStateTracker.isReset = false;
                    if (this.s > 0.0f && aE() == null) {
                        this.canAttack = true;
                    }
                }
                if (this.transportedBy != null && !this.transportedBy.isAlive()) {
                    unitStateTracker.isReset = false;
                }
            }
            if (z) {
                a(com.corrodinggames.rts.game.units.custom.af.touchTargetSuccess, unitCommand.targetUnit);
                ay();
            }
        }
    }

    private void e(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        float targetX = unitCommand.getTargetX();
        float targetY = unitCommand.getTargetY();
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, targetX, targetY);
        if (unitCommand.targetUnit == null || unitCommand.targetUnit.isDestroyed || !unitCommand.targetUnit.isAlive()) {
            ay();
            unitCommand = null;
        }
        if (unitCommand != null && !getUnitHeight(unitCommand.targetUnit, false)) {
            ay();
        }
        if (unitCommand != null) {
            this.targetUnit = unitCommand.targetUnit;
            float fCs = getUnitAIPathfindHeuristic();
            if (fDistanceSq > fCs * fCs) {
                this.isPathingActive = true;
                this.l = targetX;
                this.m = targetY;
                if (this.s > 90.0f) {
                    this.s = 90.0f;
                }
                this.r = 18;
                if (fDistanceSq < 72900.0f) {
                    unitStateTracker.isReset = false;
                    if (this.s > 0.0f && this.aU == null) {
                        this.canAttack = true;
                    }
                }
                if (this.transportedBy != null && !this.transportedBy.isAlive()) {
                    unitStateTracker.isReset = false;
                    return;
                }
                return;
            }
            tryTransportUnit(unitCommand.targetUnit, false);
            ay();
        }
    }

    private void a(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker, boolean z) {
        UnitCommand unitCommandA;
        BaseUnit baseUnitQ;
        float targetX = unitCommand.getTargetX();
        float targetY = unitCommand.getTargetY();
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, targetX, targetY);
        GameEngine gameEngine = GameEngine.getInstance();
        if (!isUnitSelected()) {
            boolean z2 = false;
            com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
            if (nVarDn != null && nVarDn.H) {
                bx();
                z2 = true;
            }
            if (!z2) {
                ax();
                unitCommand = null;
            }
        }
        float f2 = 7.0f;
        if (fDistanceSq < 1681.0f) {
            this.maxHealth += f;
        }
        if (this.maxHealth > 240.0f) {
            f2 = 16.0f;
        }
        if (this.maxHealth > 340.0f) {
            f2 = 36.0f;
        }
        if (unitCommand != null && unitCommand.commandType == UnitCommandType.patrol) {
            if (av() != 1) {
                f2 = 20.0f;
                float f3 = 30.0f;
                if (!z || this.aa == gameEngine.currentTick || this.aa == gameEngine.currentTick - 1) {
                    f3 = 70.0f;
                }
                if (fDistanceSq < f3 * f3) {
                    d(unitCommand);
                    ax();
                    unitCommand = null;
                }
            } else {
                f2 = 30.0f;
                if (!z || this.aa == gameEngine.currentTick || this.aa == gameEngine.currentTick - 1) {
                    f2 = 80.0f;
                }
            }
        }
        if (unitCommand != null) {
            if (fDistanceSq < f2 * f2) {
                if (unitCommand.commandType == UnitCommandType.patrol) {
                    if (av() == 1) {
                    }
                } else if (unitCommand.commandType == UnitCommandType.attackMove) {
                    boolean z3 = false;
                    if (this.attackTarget != null && !this.attackTarget.isDestroyed && a(this.attackTarget, false)) {
                        z3 = true;
                    }
                    if (!z3) {
                        ax();
                        unitCommand = null;
                    }
                } else {
                    ax();
                    unitCommand = null;
                }
            } else {
                this.isPathingActive = true;
                this.l = targetX;
                this.m = targetY;
                this.n = 0;
                if (unitCommand.commandType == UnitCommandType.patrol) {
                    this.isDead = true;
                    aB();
                }
            }
        }
        if (unitCommand != null) {
            if (unitCommand.commandType == UnitCommandType.attackMove || unitCommand.commandType == UnitCommandType.patrol) {
                if (this.attackTarget != null && !this.attackTarget.isDestroyed && a(this.attackTarget, false)) {
                    a(f, this.attackTarget, unitStateTracker, true);
                }
                if (this.transportedBy != null && this.transportedBy.attackTarget != null) {
                    unitStateTracker.isReset = false;
                }
            }
            if (unitCommand.commandType == UnitCommandType.patrol) {
                if (this.attackTarget == null && (baseUnitQ = q(3.0f)) != null && b(baseUnitQ, true)) {
                    if (this.s > 90.0f) {
                        this.s = 90.0f;
                    }
                    this.isPathingActive = true;
                    this.l = baseUnitQ.posX;
                    this.m = baseUnitQ.posY;
                    this.n = 0;
                    this.canAttack = true;
                }
                if (canMove() && gameEngine.currentTick % 10 == this.objectId % 10 && (unitCommandA = RepairBay.a(this, f, 150.0f, true)) != null) {
                    unitCommandA.isRepeating = false;
                    unitCommandA.attackMoveRange = 200.0f;
                    this.isPathingActive = false;
                    aH();
                }
            }
        }
    }

    private void f(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        boolean z;
        float targetX = unitCommand.getTargetX();
        float targetY = unitCommand.getTargetY();
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, targetX, targetY);
        GameEngine gameEngine = GameEngine.getInstance();
        UnitType unitType = unitCommand.buildUnitType;
        if (unitType == null) {
            a("activeBuildingType==null, removing waypoint");
            ay();
            unitCommand = null;
        }
        if (unitCommand != null) {
            float f2 = f(unitType);
            boolean z2 = false;
            if (f2 <= 30.0f) {
            }
            if (f2 <= 25.0f && this.posZ > 4.0f) {
                z2 = true;
            }
            if (this.transportedBy != null) {
                UnitCommand unitCommandAr = this.transportedBy.ar();
                if (unitCommandAr == null || unitCommandAr.commandType != UnitCommandType.build) {
                    unitStateTracker.isReset = false;
                }
                if (unitCommandAr != null && !unitCommand.isSameCommand(unitCommandAr)) {
                    unitStateTracker.isReset = false;
                }
            }
            boolean z3 = false;
            if (!com.corrodinggames.rts.gameFramework.utility.y.a(this.attackCooldown, 200)) {
                z3 = true;
            }
            if (f2 > 800000.0f) {
                z = true;
            } else {
                z = fDistanceSq <= f2 * f2;
            }
            if (!z || z2) {
                if (!isUnitSelected()) {
                    ay();
                    return;
                }
                this.isPathingActive = true;
                this.l = targetX;
                this.m = targetY;
                if (f2 > 58.0f) {
                    this.n = (int) ((f2 - 41.0f) / (gameEngine.tileMap.tileWorldSizeX * 1.414f));
                }
                if (this.s > 90.0f) {
                    this.s = 90.0f;
                }
                if (this.q > 3) {
                    ay();
                    return;
                }
                return;
            }
            if (!z3) {
                if (!isBuildingConstructionComplete() || Utility.abs(b(f, targetX, targetY)) <= 30.0f) {
                    z zVarA = a(unitCommand, unitCommand.buildUnitType, unitCommand.buildQueueSize, unitCommand.targetX, unitCommand.targetY);
                    BaseUnit baseUnit = null;
                    if (zVarA.sourceUnit != null) {
                        baseUnit = zVarA.sourceUnit;
                    } else if (zVarA.targetUnit != null) {
                        baseUnit = zVarA.targetUnit;
                    }
                    if (baseUnit != null) {
                        zVarA.action.isPickAction(this, baseUnit);
                        if (!isBuildingBlocked(baseUnit)) {
                            ay();
                        } else if (getDistanceToTarget(baseUnit) > 10000.0f) {
                            baseUnit.r(1.0f);
                            ax();
                        } else {
                            unitCommand.resetCommand();
                            unitCommand.commandType = UnitCommandType.repair;
                            unitCommand.targetUnit = baseUnit;
                            aH();
                        }
                        this.attackCooldown = -9999;
                        return;
                    }
                    if (unitCommand.buildUnitType == null) {
                        GameEngine.logInfo("active.build==null");
                    }
                    if (!zVarA.isActive) {
                        ay();
                    }
                }
            }
        }
    }

    private void a(float f, BaseUnit baseUnit, UnitStateTracker unitStateTracker, boolean z) {
        UnitBehaviorType unitBehaviorType = getUnitBehaviorType();
        float f2 = baseUnit.posX;
        float f3 = baseUnit.posY;
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, f2, f3);
        if (this.transportedBy != null) {
            if (fDistanceSq < 490000.0f) {
                if (fDistanceSq < 48400.0f) {
                    unitStateTracker.isReset = false;
                }
                float fDistanceSq2 = Utility.distanceSq(this.transportedBy.posX, this.transportedBy.posY, f2, f3);
                if (fDistanceSq2 < 48400.0f) {
                    unitStateTracker.isReset = false;
                }
                if (fDistanceSq2 < 270400.0f && isUnitAlive()) {
                    unitStateTracker.isReset = false;
                }
            }
            if (this.transportedBy.attackTarget == baseUnit) {
                unitStateTracker.isReset = false;
            }
            if (unitStateTracker.isReset) {
                this.ai = 0.0f;
            } else {
                this.ai += f;
            }
        } else {
            this.ai = 500.0f;
        }
        float fO = o(baseUnit);
        boolean z2 = true;
        if (fDistanceSq < fO * fO) {
            if (this.attackTarget != baseUnit) {
                if (PathfindingUtils.a(this, baseUnit)) {
                    this.attackTarget = baseUnit;
                    this.turretRotation = 10.0f;
                    setAttackSpeed(-1);
                }
            } else {
                this.turretRotation = 10.0f;
            }
            float f4 = fO;
            if (!spawnUnitFromTransport()) {
                f4 -= 1.0f;
                if (isUnitAlive()) {
                    f4 -= 2.0f;
                }
                if (getMuzzlePoint(0) > 5.0f) {
                    f4 -= 3.0f;
                }
            }
            if (fDistanceSq < f4 * f4 && getUnitBehaviorType() != UnitBehaviorType.bomber) {
                if (baseUnit == null) {
                    z2 = false;
                } else if (i(baseUnit)) {
                    z2 = false;
                    if (z) {
                        this.isPathingActive = false;
                    }
                } else if (!j(baseUnit)) {
                    z2 = false;
                }
            }
        }
        if (z2) {
            this.isPathingActive = true;
            this.l = f2;
            this.m = f3;
            this.n = 0;
            if (unitBehaviorType == UnitBehaviorType.bomber) {
                a(fDistanceSq, f2, f3);
            }
            this.n = q(baseUnit);
            if (this.s > 90.0f) {
                this.s = 90.0f;
            }
            if (fDistanceSq < 810000.0f) {
                if (getUnitAIPathfindMaxDepth() || isUnitAlive()) {
                    this.canAttack = true;
                }
                if (!unitStateTracker.isReset && this.ai < 120.0f) {
                    this.s = 0.1f;
                    this.canAttack = true;
                }
            }
        }
    }

    private void g(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (getUnitBehaviorType() == UnitBehaviorType.bomber) {
            if (unitCommand != null && ((unitCommand.targetUnit == null || unitCommand.targetUnit.isDestroyed || unitCommand.targetUnit.team == this.team) && !this.as)) {
                if (this.attackTarget != null && this.attackTarget.isDestroyed) {
                    this.attackTarget = null;
                }
                a(gameEngine, f, b(true) + 200.0f);
                if (this.attackTarget != null) {
                    unitCommand.targetUnit = this.attackTarget;
                    aB();
                    aH();
                } else {
                    this.as = true;
                    this.ar = true;
                }
            }
            if (unitCommand != null && ((unitCommand.targetUnit == null || unitCommand.targetUnit.isDestroyed || unitCommand.targetUnit.team == this.team) && (unitCommand.targetUnit == null || !this.ar))) {
                ay();
                unitCommand = null;
            }
        } else if (unitCommand.targetUnit == null || unitCommand.targetUnit.isDestroyed || unitCommand.targetUnit.team == this.team) {
            boolean z = true;
            if (av() > 1) {
                z = false;
            }
            unitCommand.targetUnit = null;
            if (z) {
                if (this.attackTarget != null && this.attackTarget.isDestroyed) {
                    this.attackTarget = null;
                }
                a(gameEngine, f, b(true));
                if (this.attackTarget != null) {
                    unitCommand.targetUnit = this.attackTarget;
                    aB();
                    aH();
                }
            }
            if (unitCommand.targetUnit == null) {
                ay();
                unitCommand = null;
            }
        }
        if (unitCommand != null && unitCommand.targetUnit != null && !unitCommand.targetUnit.isDestroyed && !unitCommand.targetUnit.getUnitAIPriority() && this.team.c(unitCommand.targetUnit.team) && !PathfindingUtils.b(this, unitCommand.targetUnit)) {
            ay();
            return;
        }
        if (unitCommand != null && !isUnitSelected() && !canAttack()) {
            ay();
            unitCommand = null;
        }
        if (unitCommand != null) {
            a(f, unitCommand.targetUnit, unitStateTracker, false);
        }
    }

    private void h(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        float targetX = unitCommand.getTargetX();
        float targetY = unitCommand.getTargetY();
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, targetX, targetY);
        if (unitCommand.targetUnit == null || unitCommand.targetUnit.isDestroyed) {
            ay();
            unitCommand = null;
        }
        if (unitCommand != null && !unitCommand.targetUnit.getUnitHeight(this, false)) {
            ay();
        }
        if (unitCommand != null) {
            BaseUnit baseUnit = unitCommand.targetUnit;
            this.targetUnit = baseUnit;
            boolean z = false;
            if (baseUnit.isBuildingLocked()) {
                float unitAIPathfindHeuristic = baseUnit.getUnitAIPathfindHeuristic() + 10.0f;
                if (fDistanceSq < unitAIPathfindHeuristic * unitAIPathfindHeuristic) {
                    this.maxHealth += f;
                }
                if (this.maxHealth > 240.0f) {
                    z = true;
                }
                float f2 = 21.0f;
                if (baseUnit.getBuildingTargetRect().a()) {
                    f2 = 11.0f;
                }
                if (this.b > 0.0f) {
                    f2 = baseUnit.speed + 31.0f;
                }
                if (fDistanceSq < f2 * f2) {
                    z = true;
                }
            } else {
                float unitAIPathfindHeuristic2 = baseUnit.getUnitAIPathfindHeuristic();
                if (fDistanceSq < unitAIPathfindHeuristic2 * unitAIPathfindHeuristic2) {
                    z = true;
                }
            }
            if (!z) {
                this.isPathingActive = true;
                this.l = targetX;
                this.m = targetY;
                if (this.s > 90.0f) {
                    this.s = 90.0f;
                }
                this.r = 18;
                if (fDistanceSq < 48400.0f) {
                    unitStateTracker.isReset = false;
                    if (this.s > 0.0f && this.aU == null) {
                        this.canAttack = true;
                    }
                }
                if (this.transportedBy != null && !this.transportedBy.isAlive()) {
                    unitStateTracker.isReset = false;
                }
            }
            if (z) {
                unitCommand.targetUnit.tryTransportUnit(this, false);
                ay();
            }
        }
    }

    public float a_(BaseUnit baseUnit) {
        float fD = baseUnit.r().D();
        if (baseUnit.getUnitMovementType() == 2) {
            fD *= 0.5f;
        }
        if (baseUnit.getUnitMovementType() == 3) {
            fD *= 0.25f;
        }
        return fD * getDistanceToTarget(baseUnit);
    }

    public float f(BaseUnit baseUnit) {
        return 0.001f * 5.1f;
    }

    public com.corrodinggames.rts.game.units.custom.d.b g(BaseUnit baseUnit) {
        if (baseUnit.unitData2 != null) {
            return baseUnit.unitData2;
        }
        return baseUnit.r().loadResources();
    }

    private void i(float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        int iU;
        boolean zX;
        GameEngine gameEngine = GameEngine.getInstance();
        boolean z = false;
        boolean z2 = false;
        if (unitCommand == null) {
            return;
        }
        float targetX = unitCommand.getTargetX();
        float targetY = unitCommand.getTargetY();
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, targetX, targetY);
        if (unitCommand != null && unitCommand.commandType == UnitCommandType.reclaim && unitCommand.targetUnit != null && unitCommand.targetUnit.getUnitHealthPercent() > 0.0f) {
            z2 = true;
        }
        if (unitCommand != null && (unitCommand.targetUnit == null || unitCommand.targetUnit.isDestroyed || unitCommand.targetUnit.unitTransportTarget != null)) {
            if (z2) {
                z = true;
            } else {
                ax();
                unitCommand = null;
            }
        }
        if (unitCommand != null && !z && z2 && unitCommand.targetUnit != null) {
            boolean z3 = true;
            if (this.i < gameEngine.lastTick - 100) {
                z3 = false;
            }
            if (!canRepairUnit(unitCommand.targetUnit, z3)) {
                z = true;
            }
            if (!z) {
                this.i = gameEngine.lastTick;
            }
        }
        if (unitCommand != null && z) {
            AnimationSet unitTypeId = null;
            if (unitCommand.targetUnit != null) {
                unitTypeId = unitCommand.targetUnit.getUnitTypeId();
            }
            BaseUnit baseUnitA = a(this, unitCommand.targetUnit.posX, unitCommand.targetUnit.posY, getUnitType(), unitTypeId);
            if (baseUnitA != null) {
                unitCommand.targetUnit = baseUnitA;
                targetX = unitCommand.getTargetX();
                targetY = unitCommand.getTargetY();
                fDistanceSq = Utility.distanceSq(this.posX, this.posY, targetX, targetY);
                aB();
            } else {
                ax();
                unitCommand = null;
            }
        }
        if (unitCommand != null) {
            if (unitCommand.commandType == UnitCommandType.repair) {
                if (!isBuildingBlocked(unitCommand.targetUnit)) {
                    ay();
                    unitCommand = null;
                }
            } else if (!z2 && !l(unitCommand.targetUnit)) {
                ay();
                unitCommand = null;
            }
        }
        if (unitCommand != null && unitCommand.commandType == UnitCommandType.repair && unitCommand.targetUnit != null && unitCommand.targetUnit.currentHealth >= unitCommand.targetUnit.maxHealth && unitCommand.targetUnit.deceleration >= 1.0f) {
            ax();
            unitCommand = null;
        }
        if (unitCommand != null && unitCommand.targetUnit == this) {
            ay();
            unitCommand = null;
        }
        if (unitCommand != null && unitCommand != null && unitCommand.targetUnit != null && unitCommand.targetUnit.getUnitHealthPercent() != 0.0f) {
            boolean z4 = false;
            if (unitCommand.commandType == UnitCommandType.repair) {
                z4 = true;
            }
            if (z4) {
                ay();
                unitCommand = null;
            }
        }
        if (unitCommand != null && unitCommand.commandType == UnitCommandType.reclaim && unitCommand.targetUnit.team != this.team && unitCommand.targetUnit.getUnitHealthPercent() == 0.0f) {
            boolean z5 = true;
            if (gameEngine.canStartNewGame() && this.team.d(unitCommand.targetUnit.team)) {
                z5 = false;
            }
            if (z5) {
                ay();
                unitCommand = null;
            }
        }
        if (unitCommand != null) {
            if (unitCommand.commandType == UnitCommandType.reclaim) {
                iU = v(unitCommand.targetUnit);
                zX = w(unitCommand.targetUnit);
            } else {
                iU = setHeight(unitCommand.targetUnit);
                zX = x(unitCommand.targetUnit);
            }
            if (this.transportedBy != null) {
                int i = iU + 80;
                if (Utility.distanceSq(this.transportedBy.posX, this.transportedBy.posY, targetX, targetY) < i * i) {
                    unitStateTracker.isReset = false;
                }
                UnitCommand unitCommandAr = this.transportedBy.ar();
                if (unitCommandAr == null) {
                    unitStateTracker.isReset = false;
                }
                if (unitCommandAr != null && !unitCommand.isSameCommand(unitCommandAr)) {
                    unitStateTracker.isReset = false;
                }
            }
            float f2 = iU;
            if (this.isMoving) {
                f2 += 5.0f;
            }
            if (iU <= 30) {
            }
            if (fDistanceSq > f2 * f2) {
                if (!isUnitSelected() || unitCommand.attackMoveRange == 0.0f) {
                    ay();
                    return;
                }
                boolean z6 = false;
                if (unitCommand.attackMoveRange >= 0.0f) {
                    if (unitCommand.attackMoveRange < Utility.sqrt((int) fDistanceSq) - f2) {
                        z6 = true;
                    }
                }
                if (z6) {
                    ay();
                    return;
                }
                this.isPathingActive = true;
                this.l = targetX;
                this.m = targetY;
                if (iU > 58) {
                    this.n = (int) ((iU - 41.0f) / (gameEngine.tileMap.tileWorldSizeX * 1.414f));
                } else {
                    this.n = 0;
                }
                if (iU < 30 || zX) {
                    if (fDistanceSq < 841.0f) {
                        this.canAttack = true;
                    }
                    float f3 = iU + 14;
                    if (fDistanceSq < f3 * f3 && this.s > 0.0f && this.aU == null) {
                        this.canAttack = true;
                    }
                }
                this.r = this.n;
                if (this.s > 90.0f) {
                    this.s = 90.0f;
                    return;
                }
                return;
            }
            int iMo190aT = mo190aT();
            if (iMo190aT == -1) {
                iMo190aT = 0;
            }
            float fB = 0.0f;
            if (isBuildingConstructionComplete()) {
                fB = b(f, targetX, targetY);
            }
            boolean z7 = false;
            if (Utility.abs(fB) < 30.0f || !isBuildingConstructionComplete()) {
                this.isMoving = true;
                unitStateTracker.stateFlag1 = true;
                UnitMovementData unitMovementData = this.movementLevels[iMo190aT];
                if (unitMovementData.speed < getMuzzlePoint(iMo190aT)) {
                    unitMovementData.speed += f;
                } else {
                    unitMovementData.speed = getMuzzlePoint(iMo190aT);
                    z7 = true;
                }
            }
            if (z7) {
                BaseUnit baseUnit = unitCommand.targetUnit;
                if (unitCommand.commandType != UnitCommandType.reclaim) {
                    if (baseUnit.deceleration < 1.0f) {
                        updateUnitMovement();
                        float fA_ = a_(baseUnit);
                        float f4 = fA_ * f;
                        boolean z8 = false;
                        boolean z9 = false;
                        com.corrodinggames.rts.game.units.custom.d.b bVarG = g(baseUnit);
                        if (bVarG != null) {
                            if (baseUnit.deceleration + f4 > 1.0f) {
                                f4 = 1.0f - baseUnit.deceleration;
                                z8 = true;
                            }
                            double d = (baseUnit.deceleration + f4) - baseUnit.movementAngle;
                            double d2 = 0.0d;
                            if (z8) {
                                d2 = 1.0f - baseUnit.movementAngle;
                            } else if (d >= 0.0010000000474974513d) {
                                d2 = ((int) (d / 0.0010000000474974513d)) * 0.0010000000474974513d;
                            }
                            boolean z10 = false;
                            if (d2 > 0.0d && this.team.teamColorTexture.a(bVarG)) {
                                z10 = true;
                            }
                            if (!z10 && (d2 <= 0.0d || bVarG.c(this, d2))) {
                                baseUnit.movementAngle = (float) (baseUnit.movementAngle + d2);
                            } else {
                                if (!z10) {
                                    this.team.teamColorTexture.a(bVarG, this, d2);
                                }
                                f4 = 0.0f;
                                z8 = false;
                                z9 = true;
                            }
                        }
                        if (!z9) {
                            a(baseUnit, f, iMo190aT);
                            float f5 = baseUnit.deceleration + f4;
                            if (z8) {
                                f5 = 1.0f;
                            }
                            baseUnit.r(f5);
                            if (f5 >= 1.0f && fA_ < 0.3d && baseUnit.team == gameEngine.playerTeam) {
                                gameEngine.gameUI.warLogDisplay.a(baseUnit);
                            }
                            this.aO = false;
                            return;
                        }
                        this.aO = true;
                        return;
                    }
                    a(baseUnit, f, iMo190aT);
                    baseUnit.currentHealth += getUnitDistanceToTarget(baseUnit) * f;
                    if (baseUnit.currentHealth > baseUnit.maxHealth) {
                        baseUnit.currentHealth = baseUnit.maxHealth;
                        ay();
                    }
                    this.aO = false;
                    return;
                }
                b(baseUnit, f, iMo190aT);
                this.aO = false;
                updateUnitMovement();
                boolean z11 = false;
                boolean zY = y(baseUnit);
                float fZ = calculateUnitSpeed(baseUnit);
                boolean z12 = unitCommand.targetUnit.getUnitHealthPercent() > 0.0f;
                com.corrodinggames.rts.game.units.custom.d.b bVarG2 = g(baseUnit);
                if (z12 || bVarG2 != null) {
                }
                boolean z13 = false;
                if (!z12 && this.drawHeight < 100.0f && !z12) {
                    if (baseUnit.deceleration < 0.5d) {
                        if (bVarG2 == null) {
                            z13 = true;
                        }
                    } else if (baseUnit.currentHealth / baseUnit.maxHealth < 0.5d) {
                        z13 = true;
                    }
                }
                if (!z13) {
                    if (baseUnit.deceleration < 1.0f) {
                        float f6 = f(baseUnit) * f;
                        if (f6 >= baseUnit.deceleration) {
                            f6 = baseUnit.deceleration;
                            baseUnit.deceleration = 0.0f;
                        } else {
                            baseUnit.deceleration -= f6;
                        }
                        baseUnit.movementAngle = baseUnit.deceleration;
                        if (bVarG2 != null) {
                            bVarG2.a((BaseUnit) this, f6, true);
                        }
                        if (baseUnit.deceleration <= 0.0f) {
                            z11 = true;
                        }
                    } else {
                        float f7 = fZ * f;
                        if (f7 >= baseUnit.currentHealth) {
                            f7 = baseUnit.currentHealth;
                            baseUnit.currentHealth = -1.0f;
                        } else {
                            baseUnit.currentHealth -= f7;
                        }
                        baseUnit.unitAnimationScale = 1000.0f;
                        if (zY) {
                            float f8 = f7 / baseUnit.maxHealth;
                            com.corrodinggames.rts.game.units.custom.d.b unitDescription = baseUnit.getUnitDescription();
                            com.corrodinggames.rts.game.units.custom.d.b unitDisplayName = baseUnit.getUnitDisplayName();
                            if (unitDisplayName != null) {
                                unitDescription = unitDisplayName;
                            }
                            if (z12 || bVarG2 != null) {
                            }
                            if (unitDescription.a() > 0) {
                                this.ab += f8 * unitDescription.a();
                                if (this.ab > 1.0f) {
                                    this.team.credits += (int) this.ab;
                                    this.ab -= (int) this.ab;
                                }
                                unitDescription.a((BaseUnit) this, f8, false);
                            } else {
                                unitDescription.a((BaseUnit) this, f8, true);
                            }
                        }
                        if (baseUnit.currentHealth <= 0.0f) {
                            z11 = true;
                        }
                    }
                }
                if (z11 && !baseUnit.isDestroyed) {
                    if (!zY) {
                        com.corrodinggames.rts.game.units.custom.d.b unitDisplayName2 = baseUnit.getUnitDisplayName();
                        if (unitDisplayName2 != null) {
                            GameEngine.logInfo("refund: " + unitDisplayName2.a(false, true, 10, true));
                            unitDisplayName2.a((BaseUnit) this, 1.0d, true);
                        } else {
                            com.corrodinggames.rts.game.units.custom.d.b unitDescription2 = baseUnit.getUnitDescription();
                            if (baseUnit.unitData1 != null) {
                                unitDescription2 = baseUnit.unitData1;
                                GameEngine.logInfo("refund==null overridePriceBuildCost: " + unitDescription2.a(false, true, 10, true));
                            }
                            unitDescription2.a((BaseUnit) this, 0.800000011920929d, true);
                            if (baseUnit.deceleration >= 1.0f && bVarG2 != null) {
                                bVarG2.a((BaseUnit) this, 0.800000011920929d, true);
                            }
                        }
                    }
                    baseUnit.isDestroyed = true;
                    baseUnit.unitCreationTime = gameEngine.lastTick;
                    baseUnit.getUnitAICondition();
                    if ((baseUnit instanceof UnitEntity) && baseUnit.isBuildingLocked()) {
                        gameEngine.pathfindingEngine.a((UnitEntity) baseUnit);
                    }
                }
            }
        }
    }

    public void k(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.targetUnit != null) {
            this.targetUnit = null;
        }
        if (this.attackTargetUnit != null) {
            this.bS = Utility.trim(this.bS, f);
            this.targetUnit = this.attackTargetUnit;
            if (this.bS == 0.0f) {
                this.attackTargetUnit = null;
            }
        }
        if (this.s != 0.0f) {
            this.s = Utility.trim(this.s, f);
        }
        if (this.rotation != 0.0f) {
            this.c = Utility.trim(this.c, f);
        }
        UnitCommand unitCommandAr = ar();
        this.canAttack = false;
        boolean z = this.isPathingActive;
        this.isPathingActive = false;
        this.isDead = false;
        this.r = 150;
        if (unitCommandAr != null && unitCommandAr.patrolRange > 0.0f && unitCommandAr.patrolRange < this.drawHeight) {
            ax();
            unitCommandAr = null;
        }
        UnitStateTracker unitStateTracker = aP;
        unitStateTracker.a();
        if (unitCommandAr != null) {
            this.drawHeight += f;
            UnitCommandType unitCommandType = unitCommandAr.commandType;
            if (unitCommandType == UnitCommandType.move || unitCommandType == UnitCommandType.attackMove || unitCommandType == UnitCommandType.patrol) {
                a(f, unitCommandAr, unitStateTracker, z);
            } else if (unitCommandType == UnitCommandType.attack) {
                g(f, unitCommandAr, unitStateTracker);
            } else if (unitCommandType == UnitCommandType.build) {
                f(f, unitCommandAr, unitStateTracker);
            } else if (unitCommandType == UnitCommandType.repair || unitCommandType == UnitCommandType.reclaim) {
                i(f, unitCommandAr, unitStateTracker);
            } else if (unitCommandType == UnitCommandType.loadInto) {
                h(f, unitCommandAr, unitStateTracker);
            } else if (unitCommandType == UnitCommandType.loadUp) {
                e(f, unitCommandAr, unitStateTracker);
            } else if (unitCommandType == UnitCommandType.touchTarget) {
                d(f, unitCommandAr, unitStateTracker);
            } else if (unitCommandType == UnitCommandType.guard || unitCommandType == UnitCommandType.guardAt || unitCommandType == UnitCommandType.follow) {
                c(f, unitCommandAr, unitStateTracker);
            } else if (unitCommandType == UnitCommandType.triggerAction || unitCommandType == UnitCommandType.triggerActionWhenInRange) {
                a(f, unitCommandAr, unitStateTracker);
            } else if (unitCommandType == UnitCommandType.setPassiveTarget) {
                b(f, unitCommandAr, unitStateTracker);
            }
            if (unitCommandAr != ar()) {
                unitCommandAr = null;
            }
        }
        this.isMoving = unitStateTracker.stateFlag1;
        if (unitCommandAr != null && unitCommandAr.isRepeating && this.waypointCount > 1) {
            boolean z2 = true;
            UnitCommand unitCommandK = k(1);
            if (unitCommandK != null && (unitCommandK.commandType == UnitCommandType.guard || unitCommandK.commandType == UnitCommandType.patrol)) {
                z2 = false;
            }
            if (z2) {
                ay();
                unitCommandAr = null;
            }
        }
        if (unitCommandAr == null) {
            this.isPathingActive = false;
        }
        if (this.isPathingActive) {
            com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
            if (nVarDn != null && nVarDn.H) {
                bx();
            }
        } else if (this.q != 0) {
            this.q = (byte) 0;
        }
        b(gameEngine, f);
        a(gameEngine, f, unitCommandAr, unitStateTracker);
    }

    private void a(float f, float f2, float f3) {
        if (this.aq < -900.0f) {
            this.aq = Utility.getAngleBetweenPoints(this.posX, this.posY, f2, f3);
        }
        if (f < 10000.0f && isUnitAtPositionX()) {
            this.ar = true;
        }
        if (this.ar) {
            if (this.cB < getUnitAnimationTime() * 0.6d || (f < 40000.0f && this.cB < getUnitAnimationTime())) {
                this.l += Utility.fastCos(this.aq + 180.0f) * 600.0f;
                this.m += Utility.fastSin(this.aq + 180.0f) * 600.0f;
            } else {
                this.ar = false;
                this.aq = -999.0f;
                aH();
            }
        }
    }

    private void a(float f, PositionData positionData, UnitStateTracker unitStateTracker, UnitCommand unitCommand) {
        PositionData positionDataO;
        PositionData positionDataO2;
        float f2;
        float f3;
        float f4;
        GameEngine gameEngine = GameEngine.getInstance();
        UnitEntity unitEntity = this.transportedBy;
        float f5 = unitEntity.posX + this.ak;
        float f6 = unitEntity.posY + this.al;
        int i = gameEngine.lastTick - unitEntity.an;
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, f5, f6);
        if (i > 300 || this.b > 1.0f) {
            this.d += f;
        }
        boolean z = false;
        if (this.d > 300.0f) {
            z = true;
        }
        if (i > 300 && fDistanceSq > 250000.0f) {
            z = true;
        }
        if (this.b > 1.0f) {
            if (this.c != 0.0f) {
                z = true;
            }
            if (this.d > 10.0f) {
                z = true;
            }
        }
        if (z) {
            this.c = 90.0f;
        }
        if (this.c == 0.0f) {
            aH();
            unitStateTracker.stateValue1 = f5;
            unitStateTracker.stateValue2 = f6;
            PositionData positionDataO3 = null;
            if (i < 3000 && 0 == 0 && unitEntity.v > 2 && unitEntity.v - unitEntity.activePathCount <= 2) {
                positionDataO3 = unitEntity.o(2);
            }
            if (i < 1500 && positionDataO3 == null && unitEntity.v > 0 && unitEntity.activePathCount + 0 >= unitEntity.v) {
                PositionData positionDataO4 = unitEntity.o(0);
                positionDataO3 = aW;
                float angleBetweenPoints = Utility.getAngleBetweenPoints(unitEntity.posX, unitEntity.posY, positionDataO4.posX, positionDataO4.posY);
                float f7 = 80.0f;
                if (i > 300) {
                    f7 = 80.0f - ((i - 300) * 0.06666667f);
                }
                positionDataO3.posX = unitEntity.posX + (Utility.fastCos(angleBetweenPoints) * f7);
                positionDataO3.posY = unitEntity.posY + (Utility.fastSin(angleBetweenPoints) * f7);
            }
            if (positionDataO3 != null) {
                unitStateTracker.stateFlag3 = true;
                unitStateTracker.stateValue1 = positionDataO3.posX + this.ak;
                unitStateTracker.stateValue2 = positionDataO3.posY + this.al;
            } else if (unitEntity.v >= 2 && unitEntity.activePathCount >= 1) {
                if (unitEntity.activePathCount >= 2) {
                    positionDataO = unitEntity.o(0);
                    positionDataO2 = unitEntity.o(1);
                } else {
                    positionDataO = unitEntity.o(0);
                    positionDataO2 = unitEntity.o(0);
                }
                if (positionDataO != null && positionDataO2 != null) {
                    float fDistanceInt = 1.0f - ((Utility.distanceInt(unitEntity.posX, unitEntity.posY, positionDataO.posX, positionDataO.posY) - 15.0f) * 0.05f);
                    if (fDistanceInt > 2.0f) {
                        fDistanceInt = 2.0f;
                    }
                    if (fDistanceInt < 0.0f) {
                        fDistanceInt = 0.0f;
                    }
                    if (fDistanceInt > 1.0f) {
                        if (unitEntity.activePathCount >= 3) {
                            PositionData positionDataO5 = unitEntity.o(2);
                            float f8 = positionDataO2.posX - positionDataO.posX;
                            float f9 = positionDataO2.posY - positionDataO.posY;
                            f2 = f8 + ((positionDataO5.posX - positionDataO2.posX) * (fDistanceInt - 1.0f));
                            f3 = f9 + ((positionDataO5.posY - positionDataO2.posY) * (fDistanceInt - 1.0f));
                        } else {
                            f2 = positionDataO2.posX - positionDataO.posX;
                            f3 = positionDataO2.posY - positionDataO.posY;
                        }
                    } else {
                        f2 = (positionDataO2.posX - positionDataO.posX) * fDistanceInt;
                        f3 = (positionDataO2.posY - positionDataO.posY) * fDistanceInt;
                    }
                    float f10 = positionDataO.posX + this.ak + f2;
                    float f11 = positionDataO.posY + this.al + f3;
                    unitStateTracker.stateValue1 = f10;
                    unitStateTracker.stateValue2 = f11;
                }
            }
            float f12 = 45.0f;
            if (this.b <= 1.0f) {
                f12 = 60.0f;
            } else if (i < 500 && this.b <= 1.0f) {
                f12 = 110.0f;
            }
            if (fDistanceSq < f12 * f12) {
                this.d = 0.0f;
            }
            boolean z2 = false;
            UnitCommand unitCommandAr = unitEntity.ar();
            if (unitCommandAr == null || unitCommand != null) {
            }
            if (unitCommandAr == null || 0 != 0) {
                this.e += f;
                boolean z3 = false;
                if (unitCommand != null && (unitCommand.commandType == UnitCommandType.move || unitCommand.commandType == UnitCommandType.attackMove || unitCommand.commandType == UnitCommandType.patrol)) {
                    z3 = true;
                }
                if (z3 && this.e > 600.0f) {
                    f4 = 260.0f;
                } else if (z3 && this.e > 360.0f) {
                    f4 = 140.0f;
                } else if (z3 && this.e > 180.0f) {
                    f4 = 70.0f;
                } else if (z3 && this.e > 120.0f) {
                    f4 = 50.0f;
                } else {
                    f4 = 16.0f;
                }
                if (fDistanceSq < f4 * f4) {
                    z2 = true;
                }
                if (0 != 0) {
                    z2 = true;
                }
            }
            if (z2) {
                boolean z4 = false;
                if (unitCommandAr == null) {
                    z4 = true;
                }
                if (0 != 0) {
                    z4 = true;
                }
                if (z4 && Utility.abs(c(f, this.am)) < 3.0f && unitCommand != null) {
                    if (unitCommand.commandType == UnitCommandType.move || unitCommand.commandType == UnitCommandType.attackMove) {
                        ay();
                        if (unitEntity != null) {
                            boolean z5 = false;
                            UnitCommand unitCommandAr2 = ar();
                            UnitCommand unitCommandAr3 = unitEntity.ar();
                            if (unitCommandAr2 != null && unitCommandAr3 != null && unitCommandAr2.isSameCommand(unitCommandAr3)) {
                                z5 = true;
                            }
                            if (!z5) {
                                a((UnitEntity) null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (0 == 0) {
                unitStateTracker.stateFlag2 = true;
                return;
            }
            return;
        }
        PositionData positionDataO6 = null;
        if (0 == 0 && unitEntity.v > 2 && 8 < unitEntity.activePathCount) {
            positionDataO6 = unitEntity.o(8);
        }
        if (positionDataO6 == null) {
            positionDataO6 = aW;
            positionDataO6.posX = unitEntity.posX;
            positionDataO6.posY = unitEntity.posY;
        }
        float fDistanceSq2 = Utility.distanceSq(this.posX, this.posY, positionDataO6.posX, positionDataO6.posY);
        float f13 = this.speed + unitEntity.speed + 15.0f;
        float f14 = this.speed + unitEntity.speed + 100.0f;
        if (fDistanceSq2 < f13 * f13) {
            this.d = 0.0f;
            this.c = 0.0f;
        } else if (fDistanceSq2 < f14 * f14) {
        }
        if (this.aU == null && positionData != null && ((Utility.abs(this.o - positionDataO6.posX) > 300.0f || Utility.abs(this.p - positionDataO6.posY) > 300.0f) && this.s > 30.0f)) {
            this.s = 30.0f;
        }
        if (this.s == 0.0f && this.aU == null) {
            this.s = 700.0f;
            a(positionDataO6.posX, positionDataO6.posY, 0, false, false);
        }
        if (positionData != null) {
            unitStateTracker.stateValue1 = positionData.posX;
            unitStateTracker.stateValue2 = positionData.posY;
            if (0 == 0) {
                unitStateTracker.stateFlag2 = true;
            }
        }
    }

    private void a(GameEngine gameEngine, float f, UnitCommand unitCommand, UnitStateTracker unitStateTracker) {
        UnitCommand unitCommandAr;
        boolean zIsBuildingTransportFull = isBuildingTransportFull();
        if (this.aU != null) {
            b(gameEngine);
        }
        if (this.transportedBy != null && (this.transportedBy.isDestroyed || !this.transportedBy.isAlive())) {
            a((UnitEntity) null);
        }
        if (this.isPathingActive) {
            PositionData positionDataAE = aE();
            UnitCommand unitCommandAr2 = ar();
            if (unitCommandAr2 == null) {
                unitStateTracker.isReset = false;
            }
            if (L) {
                unitStateTracker.isReset = false;
            }
            if (this.ae && this.ag > 0 && aG()) {
                this.an = gameEngine.lastTick;
            }
            if (unitCommandAr2 != null && this.transportedBy != null && unitStateTracker.isReset && (unitCommandAr = this.transportedBy.ar()) != null && !unitCommandAr.isSameCommand(unitCommandAr2)) {
                unitStateTracker.isReset = false;
            }
            if (this.transportedBy != null && unitStateTracker.isReset) {
                a(f, positionDataAE, unitStateTracker, unitCommand);
            } else if (this.acceleration != 0.0f) {
                unitStateTracker.stateValue1 = this.l;
                unitStateTracker.stateValue2 = this.m;
                unitStateTracker.stateFlag2 = true;
            } else {
                boolean z = false;
                if (this.aU == null) {
                    if (positionDataAE == null) {
                        if (this.isVisible && this.s < 450.0f && this.aU == null) {
                            z = true;
                        }
                        if (this.s == 0.0f) {
                            z = true;
                        }
                    }
                    if (this.s == 0.0f && (getUnitAIPathfindMaxDepth() || isUnitAlive())) {
                        float heavyTankMovementSpeed = getHeavyTankMovementSpeed() - 1.0f;
                        if (Utility.abs(this.o - this.l) > heavyTankMovementSpeed || Utility.abs(this.p - this.m) > heavyTankMovementSpeed) {
                            z = true;
                        }
                    }
                    if (unitCommand != null && this.s == 0.0f && ((unitCommand.commandType == UnitCommandType.loadInto || unitCommand.commandType == UnitCommandType.loadUp) && (Utility.abs(this.o - this.l) > 12.0f || Utility.abs(this.p - this.m) > 12.0f))) {
                        z = true;
                    }
                    if (unitCommand != null) {
                        float f2 = this.r;
                        if (Utility.abs(this.o - this.l) > f2 || Utility.abs(this.p - this.m) > f2) {
                            if (this.s > 30.0f) {
                                this.s = 30.0f;
                            }
                            if (this.s == 0.0f) {
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    this.s = 500.0f;
                    a(this.l, this.m, this.n, this.ae && this.ah > 1, this.isDead);
                }
                if (positionDataAE != null && this.au == null && this.activePathCount >= 2 && getBuildingHealthBarSize() > 5.0f) {
                    PositionData positionData = this.pathPositions[1];
                    float fDistanceSq = Utility.distanceSq(this.posX, this.posY, positionDataAE.posX, positionDataAE.posY);
                    float fDistanceSq2 = Utility.distanceSq(this.posX, this.posY, positionData.posX, positionData.posY);
                    if (fDistanceSq < 36.0f || fDistanceSq2 < 361.0f) {
                        aJ();
                        positionDataAE = aE();
                    }
                }
                if (positionDataAE != null) {
                    unitStateTracker.stateValue1 = positionDataAE.posX;
                    unitStateTracker.stateValue2 = positionDataAE.posY;
                    unitStateTracker.stateFlag2 = true;
                } else if (this.canAttack) {
                    unitStateTracker.stateValue1 = this.l;
                    unitStateTracker.stateValue2 = this.m;
                    unitStateTracker.stateFlag2 = true;
                }
            }
        }
        a(f, unitStateTracker, unitCommand, zIsBuildingTransportFull);
    }

    private void a(float f, UnitStateTracker unitStateTracker, UnitCommand unitCommand, boolean z) {
        float heavyTankAnimationSpeed = 0.0f;
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.isPathingActive && unitStateTracker.stateFlag2 && z) {
            float f2 = unitStateTracker.stateValue1;
            float f3 = unitStateTracker.stateValue2;
            float buildingHealthBarSize = getBuildingHealthBarSize();
            float fDistanceSq = Utility.distanceSq(this.posX, this.posY, f2, f3);
            float angleBetweenPoints = Utility.getAngleBetweenPoints(this.posX, this.posY, f2, ((f3 - this.posY) * getUnitScale()) + this.posY);
            boolean z2 = false;
            float heavyTankAnimationSpeed2 = getHeavyTankAnimationSpeed();
            if (heavyTankAnimationSpeed2 > 0.95f) {
                z2 = true;
            } else if (heavyTankAnimationSpeed2 > 0.87d) {
                if (this.ah <= 1 && this.activePathCount > 0 && this.activePathCount <= 9 && this.ae && fDistanceSq < 250000.0f) {
                    z2 = true;
                }
            } else if (heavyTankAnimationSpeed2 > 0.7d) {
                if (this.ah <= 1 && this.activePathCount > 0 && this.activePathCount <= 4 && this.ae && fDistanceSq < 40000.0f) {
                    z2 = true;
                }
            } else if (heavyTankAnimationSpeed2 > 0.4d && this.ah <= 1 && this.activePathCount > 0 && this.activePathCount <= 2 && this.ae && fDistanceSq < 10000.0f) {
                z2 = true;
            }
            float fA = 179.0f;
            if (this.attackTarget != null && spawnUnitFromTransport() && isUnitConverter() && !isUnitAlive()) {
                this.targetRotation = angleBetweenPoints;
            } else if (this.az <= 0.0f) {
                fA = a(f, angleBetweenPoints, true, z2);
            }
            float f4 = 20.0f;
            if (fDistanceSq > 361.0f) {
                f4 = 46.0f;
            }
            if (fDistanceSq > 3600.0f) {
                f4 = 89.0f;
            }
            float buildingEffectVolume = getBuildingEffectVolume();
            if (buildingEffectVolume < 1.4d) {
                if (fDistanceSq > 6400.0f) {
                    f4 *= 0.5f;
                } else {
                    f4 = 17.0f;
                }
            }
            if (buildingHealthBarSize > 5.0f && this.rotation < 0.01d && this.rotation > -0.01d) {
                f4 = 1.0f;
            }
            if (buildingEffectVolume < 1.1d) {
                f4 *= 0.7f;
            }
            if (this.rotation > 0.4d && fDistanceSq > 16900.0f) {
                f4 = 180.0f;
            }
            if (aY() && this.v == this.activePathCount) {
                f4 = 1.0f;
            }
            if (isUnitConverter()) {
                f4 = 181.0f;
            }
            boolean z3 = this.activePathCount == 1;
            if ((!z3 || fDistanceSq >= 4.0f * 4.0f) && Utility.abs(fA) <= f4) {
                heavyTankAnimationSpeed = 1.0f;
                if (unitStateTracker.stateFlag3) {
                    if (fDistanceSq < 2500.0f) {
                        heavyTankAnimationSpeed = 1.0f - 0.15f;
                    }
                    if (fDistanceSq < 900.0f) {
                        heavyTankAnimationSpeed -= 0.15f;
                    }
                    if (fDistanceSq < 225.0f) {
                        heavyTankAnimationSpeed -= 0.3f;
                    }
                } else if (this.transportedBy != null) {
                    if (fDistanceSq > 400.0f) {
                        heavyTankAnimationSpeed = 1.0f + 0.2f;
                    }
                    if (fDistanceSq < 49.0f) {
                        heavyTankAnimationSpeed -= 0.15f;
                    }
                    if (fDistanceSq < 9.0f) {
                        heavyTankAnimationSpeed -= 0.15f;
                    }
                }
                if (fDistanceSq < 9.0f) {
                    heavyTankAnimationSpeed = 0.0f;
                }
            }
            if (z3 && heavyTankAnimationSpeed != 0.0f) {
                if (fDistanceSq < 324.0f && getHeavyTankShadowTexture() < 0.13f && getBuildingHealthBarSize() > 1.0f) {
                    heavyTankAnimationSpeed = 0.5f * heavyTankAnimationSpeed;
                }
                if (fDistanceSq < 169.0f && getHeavyTankShadowTexture() < 0.15f && getBuildingHealthBarSize() > 0.9f) {
                    heavyTankAnimationSpeed = 0.5f * heavyTankAnimationSpeed;
                }
                if (buildingHealthBarSize > 5.0f) {
                    if (fDistanceSq < 324.0f && heavyTankAnimationSpeed > 0.5f) {
                        heavyTankAnimationSpeed = 0.5f;
                    }
                    if (fDistanceSq < 81.0f && heavyTankAnimationSpeed > 0.25f) {
                        heavyTankAnimationSpeed = 0.25f;
                    }
                }
            }
            boolean z4 = false;
            if (!z3 && fDistanceSq < 256.0f) {
                z4 = true;
            }
            if (z3 && fDistanceSq < 4.0f * 4.0f) {
                z4 = true;
            }
            if ((this.aa == gameEngine.currentTick || this.aa == gameEngine.currentTick - 1) && this.lastDamagedBy != null && this.lastDamagedBy.checkAttackCooldown(f2, f3, 2.0f)) {
                z4 = true;
            }
            if (heavyTankAnimationSpeed > 0.0f) {
                this.radius += f;
                if (this.radius > 200.0f && fDistanceSq < 3600.0f && this.activePathCount >= 2) {
                    float f5 = this.radius;
                    aJ();
                    this.radius = f5;
                }
                if (this.radius > 600.0f && this.activePathCount >= 2 && this.au == null) {
                    aH();
                }
                if (this.radius > 80.0f && this.b > 30.0f) {
                    aH();
                }
                if (this.radius > 40.0f && this.activePathCount >= 2 && this.au == null) {
                    PositionData positionData = this.pathPositions[1];
                    if (Utility.distanceSq(this.posX, this.posY, positionData.posX, positionData.posY) < fDistanceSq) {
                        float f6 = this.radius;
                        aJ();
                        this.radius = f6;
                    }
                }
            }
            if (z4) {
                aJ();
                if (z3) {
                    this.d = 0.0f;
                    this.c = 0.0f;
                    if (!this.isVisible && this.transportedBy == null && unitCommand != null && unitCommand.commandType == UnitCommandType.move) {
                        ax();
                    }
                }
            }
        }
        if (this.isRotating && !isUnitConverter()) {
            heavyTankAnimationSpeed = (-heavyTankAnimationSpeed) * getHeavyTankAnimationSpeed();
        }
        if (this.az > 0.0f) {
            heavyTankAnimationSpeed = 0.0f;
        }
        if (isUnitGenerator()) {
            this.rotation = heavyTankAnimationSpeed;
        } else {
            if (this.rotation < heavyTankAnimationSpeed) {
                this.rotation = Utility.distanceSq(this.rotation, heavyTankAnimationSpeed, getHeavyTankReloadTime() * f);
            }
            if (this.rotation > heavyTankAnimationSpeed) {
                this.rotation = Utility.distanceSq(this.rotation, heavyTankAnimationSpeed, getHeavyTankShadowTexture() * f);
            }
        }
        this.isRepairing = unitStateTracker.stateFlag2 && z;
    }

    @Deprecated
    public boolean Z() {
        return this.attackTarget != null;
    }

    public boolean aa() {
        if (this.attackTarget != null && !this.attackTarget.isDestroyed) {
            int techLevel = getTechLevel();
            for (int i = 0; i < techLevel; i++) {
                if (this.movementLevels[i].targetUnit != null && canAttackWeapon(i)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public BaseUnit ab() {
        if (this.attackTarget != null && !this.attackTarget.isDestroyed) {
            return this.attackTarget;
        }
        UnitCommand unitCommandAr = ar();
        if (unitCommandAr != null && unitCommandAr.targetUnit != null && !unitCommandAr.targetUnit.isDestroyed) {
            return unitCommandAr.targetUnit;
        }
        return null;
    }

    private void a(GameEngine gameEngine, float f, float f2) {
        aQ.a(f2);
        gameEngine.unitSpatialIndex.a(this.posX, this.posY, f2, this, f, aQ);
        if (aQ.callbackCount != 0) {
            if (this.attackTarget == null || !h(this.attackTarget)) {
                aR.a(f2);
                gameEngine.unitSpatialIndex.a(this.posX, this.posY, f2, this, f, aR);
            }
        }
    }

    /* renamed from: ac */
    public boolean isUnitAttacking() {
        return getTechLevel() > 1;
    }

    private void a(GameEngine gameEngine, float f) {
        int techLevel = getTechLevel();
        if (!isUnitAttacking()) {
            for (int i = 0; i < techLevel; i++) {
                this.movementLevels[i].targetUnit = this.attackTarget;
            }
            return;
        }
        boolean z = false;
        for (int i2 = 0; i2 < techLevel; i2++) {
            UnitMovementData unitMovementData = this.movementLevels[i2];
            if (getTurretIndex(i2) == -1) {
                if (a(i2, this.attackTarget, false, false)) {
                    unitMovementData.targetUnit = this.attackTarget;
                } else {
                    z = true;
                    if (unitMovementData.targetUnit == this.attackTarget) {
                        unitMovementData.targetUnit = null;
                    }
                }
            }
        }
        if (z) {
            float fB = b(false);
            aT.a(this);
            gameEngine.unitSpatialIndex.a(this.posX, this.posY, fB, this, f, aT);
        }
        for (int i3 = 0; i3 < techLevel; i3++) {
            int turretIndex = getTurretIndex(i3);
            if (turretIndex != -1) {
                this.movementLevels[i3].targetUnit = this.movementLevels[turretIndex].targetUnit;
            }
        }
    }

    public boolean ad() {
        if (!canAttack()) {
            return false;
        }
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && !nVarDn.M) {
            return false;
        }
        return true;
    }

    private void b(GameEngine gameEngine, float f) {
        int techLevel = getTechLevel();
        boolean z = false;
        if (ad()) {
            boolean z2 = false;
            boolean z3 = false;
            if (this.attackTarget != null) {
                com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
                if (nVarDn != null && this.parentEntity != null && nVarDn.L && this.parentEntity.attackTarget == this.attackTarget) {
                    z2 = true;
                }
                if (!a(this.attackTarget, false) && !z2 && 1 != 0) {
                    this.attackTarget = null;
                }
            }
            if (this.attackTarget != null && !z2) {
                z3 = !h(this.attackTarget);
            }
            this.turretRotation = Utility.trim(this.turretRotation, f);
            this.targetTurretRotation = Utility.trim(this.targetTurretRotation, f);
            if ((this.attackTarget == null || z3) && this.turretRotation == 0.0f && isUnitBuilder()) {
                this.turretRotation = 20.0f + (this.posX % 5.0f) + (this.posY % 5.0f);
                a(gameEngine, f, b(false));
                if (this.attackTarget != null) {
                    this.targetTurretRotation = 0.0f;
                }
            }
            if (this.attackTarget != null && this.targetTurretRotation == 0.0f) {
                this.targetTurretRotation = 20.0f + (this.posX % 5.0f) + (this.posY % 5.0f);
                a(gameEngine, f);
            }
            for (int i = 0; i < techLevel; i++) {
                this.movementLevels[i].isActive = false;
            }
            if (this.attackTarget != null) {
                float fDistanceSq = Utility.distanceSq(this.posX, this.posY, this.attackTarget.posX, this.attackTarget.posY);
                float fO = o(this.attackTarget);
                if (fDistanceSq < fO * fO || z2) {
                    int iMo190aT = mo190aT();
                    for (int i2 = 0; i2 < techLevel; i2++) {
                        UnitMovementData unitMovementData = this.movementLevels[i2];
                        BaseUnit baseUnit = unitMovementData.targetUnit;
                        if (baseUnit != null) {
                            boolean z4 = baseUnit == this.attackTarget;
                            if (!z4 && !b(baseUnit, true)) {
                                unitMovementData.targetUnit = null;
                            } else if (!a(i2, baseUnit, false, !z4)) {
                                unitMovementData.targetUnit = null;
                            } else {
                                PointF pointFCanTransportUnitType = canTransportUnitType(i2);
                                PointF shadowTexture = getShadowTexture(i2);
                                shadowTexture.a += baseUnit.posX;
                                shadowTexture.b += baseUnit.posY;
                                float angleBetweenPoints = Utility.getAngleBetweenPoints(pointFCanTransportUnitType.a, pointFCanTransportUnitType.b, shadowTexture.a, shadowTexture.b);
                                if (getTurretIndex(i2) == -1 && i2 != iMo190aT) {
                                    if (!spawnUnitFromTransport()) {
                                        unitMovementData.a(70);
                                        unitMovementData.targetY = unitMovementData.targetX;
                                        float fA = 179.0f;
                                        if (!unitMovementData.b()) {
                                            fA = a(f, angleBetweenPoints, i2);
                                        }
                                        if (Utility.abs(fA) < x(i2)) {
                                            unitMovementData.isActive = true;
                                        }
                                    } else {
                                        boolean z5 = false;
                                        UnitCommand unitCommandAr = ar();
                                        if (unitCommandAr != null && (unitCommandAr.commandType == UnitCommandType.build || unitCommandAr.commandType == UnitCommandType.repair || unitCommandAr.commandType == UnitCommandType.reclaim)) {
                                            z5 = true;
                                        }
                                        if (!z5 && (!this.isPathingActive || isUnitConverter())) {
                                            float fC = c(f, angleBetweenPoints);
                                            unitMovementData.targetY = unitMovementData.targetX;
                                            if (Utility.abs(fC) < x(i2)) {
                                                unitMovementData.isActive = true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    for (int i3 = 0; i3 < techLevel; i3++) {
                        UnitMovementData unitMovementData2 = this.movementLevels[i3];
                        BaseUnit baseUnit2 = unitMovementData2.targetUnit;
                        if (baseUnit2 != null) {
                            if (canAttack(i3) && unitMovementData2.rotation == 0.0f) {
                                z = true;
                            }
                            if (canAttack(i3)) {
                                a(f, baseUnit2, i3);
                            }
                        }
                    }
                } else if (!this.isPathingActive && isUnitOnGround()) {
                    this.canAttack = true;
                    this.isPathingActive = true;
                    this.l = this.attackTarget.posX;
                    this.m = this.attackTarget.posY;
                    this.n = 0;
                }
            }
        }
        if (this.aN && X() != null) {
            z = true;
        }
        for (int i4 = 0; i4 < techLevel; i4++) {
            UnitMovementData unitMovementData3 = this.movementLevels[i4];
            if (!z && unitMovementData3.speed != 0.0f) {
                unitMovementData3.speed = Utility.trim(unitMovementData3.speed, f(i4) * f);
            }
        }
    }

    public void b(BaseUnit baseUnit, int i) {
    }

    public boolean a(float f, BaseUnit baseUnit, int i) {
        UnitMovementData unitMovementData = this.movementLevels[i];
        int turretIndex = getTurretIndex(i);
        if (turretIndex != -1) {
            unitMovementData.targetX = this.movementLevels[turretIndex].targetX;
        }
        boolean zS = s(i);
        boolean z = false;
        if (zS) {
            if (unitMovementData.speed < getMuzzlePoint(i)) {
                if (unitMovementData.speed == 0.0f) {
                    b(baseUnit, i);
                }
                unitMovementData.speed += f;
            } else {
                unitMovementData.speed = getMuzzlePoint(i);
            }
            z = true;
        }
        if (unitMovementData.rotation == 0.0f && canAttackWeapon(i)) {
            if (!a(i, baseUnit, false, false)) {
                unitMovementData.rotation = -10.0f;
                return false;
            }
            if (!zS) {
                if (unitMovementData.speed < getMuzzlePoint(i)) {
                    if (unitMovementData.speed == 0.0f) {
                        b(baseUnit, i);
                    }
                    unitMovementData.speed += f;
                } else {
                    z = true;
                }
            }
            if (z) {
                unitMovementData.rotation = getHeavyTankAttackDamage(i) + t(i);
                if (!zS) {
                    unitMovementData.speed = 0.0f;
                }
                fireProjectile(baseUnit, i);
                setAttackSpeed(i);
                unitMovementData.m = !unitMovementData.m;
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean h(BaseUnit baseUnit) {
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY);
        float fO = o(baseUnit);
        if (fDistanceSq < fO * fO) {
            return true;
        }
        return false;
    }

    /* renamed from: ae */
    public boolean isUnitDefensive() {
        return false;
    }

    /* renamed from: af */
    public boolean isHeavyTankAggressive() {
        return true;
    }

    /* renamed from: ag */
    public boolean isStealth() {
        return true;
    }

    /* renamed from: ah */
    public boolean isUnitFlying() {
        return true;
    }

    public boolean i(BaseUnit baseUnit) {
        int turretIndex;
        int techLevel = getTechLevel();
        for (int i = 0; i < techLevel; i++) {
            if (canAttackWeapon(i) && a(i, baseUnit, false, false) && ((turretIndex = getTurretIndex(i)) == -1 || a(turretIndex, baseUnit, false, false))) {
                return true;
            }
        }
        return false;
    }

    public boolean j(BaseUnit baseUnit) {
        int turretIndex;
        int techLevel = getTechLevel();
        for (int i = 0; i < techLevel; i++) {
            if (canAttackWeapon(i) && a(i, baseUnit, true, false) && ((turretIndex = getTurretIndex(i)) == -1 || a(turretIndex, baseUnit, true, false))) {
                return true;
            }
        }
        return false;
    }

    public boolean a(int i, BaseUnit baseUnit, boolean z, boolean z2) {
        if (!z && z2 && !h(baseUnit)) {
            return false;
        }
        return true;
    }

    public boolean k(BaseUnit baseUnit) {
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

    /* renamed from: a */
    public boolean isBuildingBlocked(BaseUnit baseUnit) {
        return false;
    }

    public boolean l(BaseUnit baseUnit) {
        if (baseUnit.getUnitHealthPercent() != 0.0f && h(baseUnit, true)) {
            return true;
        }
        return isBuildingBlocked(baseUnit);
    }

    public AbstractUnitAction a(UnitType unitType, boolean z) {
        return a(unitType, -1, z);
    }

    public boolean ai() {
        Iterator it = getAvailableActions().iterator();
        while (it.hasNext()) {
            if (((AbstractUnitAction) it.next()).isHighPriority()) {
                return true;
            }
        }
        return false;
    }

    public AbstractUnitAction a(UnitType unitType, int i, boolean z) {
        UnitType actionType;
        ArrayList arrayListN = getAvailableActions();
        AbstractUnitAction abstractUnitAction = null;
        if (arrayListN.size() > 0) {
            Iterator it = arrayListN.iterator();
            while (it.hasNext()) {
                AbstractUnitAction abstractUnitAction2 = (AbstractUnitAction) it.next();
                UnitType attachedUnitType = abstractUnitAction2.getAttachedUnitType();
                if (z && (actionType = abstractUnitAction2.getActionType()) != null) {
                    attachedUnitType = actionType;
                }
                if (attachedUnitType == unitType && (i == -1 || i == abstractUnitAction2.getQueueSize())) {
                    abstractUnitAction = abstractUnitAction2;
                    if (abstractUnitAction2.canUpgrade(this) && abstractUnitAction2.drawTooltip((BaseUnit) this, false)) {
                        return abstractUnitAction2;
                    }
                }
            }
        }
        return abstractUnitAction;
    }

    public boolean b(UnitType unitType, boolean z) {
        AbstractUnitAction abstractUnitActionA = a(unitType, z);
        if (abstractUnitActionA == null || abstractUnitActionA.isNotAvailable(this) || !abstractUnitActionA.canUpgrade(this)) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: aj */
    public boolean canUnitAttack() {
        return r().hasTransport();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ak */
    public boolean canMove() {
        return r().isFlying();
    }

    public void m(BaseUnit baseUnit) {
    }

    /* renamed from: al */
    public boolean isUnitRepairable() {
        return false;
    }

    public final boolean a(BaseUnit baseUnit, boolean z) {
        if (this.team == baseUnit.team || baseUnit.isDestroyed || !this.team.c(baseUnit.team) || this.attackMode == AttackMode.holdFire || this.attackMode == AttackMode.returnFire || baseUnit.unitTransportTarget != null || !k(baseUnit) || !baseUnit.d((BaseUnit) this)) {
            return false;
        }
        if (!z) {
            float fDistanceSq = Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY);
            float fB = b(false);
            if (fDistanceSq < fB * fB) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean b(BaseUnit baseUnit, boolean z) {
        if (baseUnit.getUnitAIPathfindMaxNodes()) {
            return false;
        }
        return a(baseUnit, z);
    }

    /* renamed from: am */
    public float getUnitElevation() {
        return 0.0f;
    }

    /* renamed from: an */
    public boolean isUnitOnGround() {
        return this.attackMode == AttackMode.outOfRange || this.attackMode == AttackMode.guardArea || this.attackMode == AttackMode.aggressive;
    }

    public float b(boolean z) {
        float unitElevation;
        float heavyTankMovementSpeed = getHeavyTankMovementSpeed();
        UnitCommand unitCommandAr = ar();
        if (unitCommandAr != null && (unitCommandAr.commandType == UnitCommandType.attackMove || unitCommandAr.commandType == UnitCommandType.patrol || unitCommandAr.commandType == UnitCommandType.guard)) {
            if (unitCommandAr.commandType == UnitCommandType.patrol) {
                heavyTankMovementSpeed += 110.0f;
            } else if (unitCommandAr.commandType == UnitCommandType.guard) {
                heavyTankMovementSpeed += 90.0f;
            } else {
                heavyTankMovementSpeed += 20.0f;
            }
            if (heavyTankMovementSpeed < 190.0f) {
                heavyTankMovementSpeed = 190.0f;
            }
        }
        if (this.attackMode == AttackMode.outOfRange) {
            unitElevation = heavyTankMovementSpeed + 250.0f;
        } else if (this.attackMode == AttackMode.guardArea) {
            unitElevation = heavyTankMovementSpeed + 150.0f;
        } else if (this.attackMode == AttackMode.aggressive) {
            unitElevation = heavyTankMovementSpeed + 180.0f;
        } else {
            unitElevation = heavyTankMovementSpeed + getUnitElevation();
            if (z) {
                unitElevation += 110.0f;
            }
        }
        return unitElevation;
    }

    public UnitCommand ao() {
        m(29);
        if (this.waypointCount > 0) {
            b(this.waypoints[0]);
        }
        UnitCommand unitCommand = this.waypoints[29];
        for (int i = 29; i >= 1; i--) {
            this.waypoints[i] = this.waypoints[i - 1];
        }
        this.waypoints[0] = unitCommand;
        if (this.waypointCount < 29) {
            this.waypointCount++;
        }
        if (this.waypoints[0] == null) {
            this.waypoints[0] = new UnitCommand();
        }
        UnitCommand unitCommand2 = this.waypoints[0];
        unitCommand2.resetCommand();
        this.drawHeight = 0.0f;
        this.maxHealth = 0.0f;
        this.radius = 0.0f;
        c(unitCommand2);
        aH();
        return unitCommand2;
    }

    public void a(UnitCommand unitCommand) {
    }

    public final void b(UnitCommand unitCommand) {
        this.isMoving = false;
    }

    public void c(UnitCommand unitCommand) {
        updateUnitMovement();
        this.i = -9999;
        if (this.attackTarget != null && this.attackTarget.getUnitAIPathfindMaxNodes()) {
            this.attackTarget = null;
        }
    }

    public UnitCommand ap() {
        m(this.waypointCount);
        if (this.waypoints[this.waypointCount] == null) {
            this.waypoints[this.waypointCount] = new UnitCommand();
        }
        UnitCommand unitCommand = this.waypoints[this.waypointCount];
        unitCommand.resetCommand();
        if (this.waypointCount < 29) {
            this.waypointCount++;
        }
        if (this.waypointCount > 0) {
            c(this.waypoints[0]);
        }
        return unitCommand;
    }

    public UnitCommand d(float f, float f2) {
        UnitCommand unitCommandAp = ap();
        unitCommandAp.setMoveTarget(f, f2);
        return unitCommandAp;
    }

    public UnitCommand n(BaseUnit baseUnit) {
        UnitCommand unitCommandAp = ap();
        unitCommandAp.setAttackTarget(baseUnit);
        return unitCommandAp;
    }

    public UnitCommand e(float f, float f2) {
        UnitCommand unitCommandAp = ap();
        unitCommandAp.setAttackMoveTarget(f, f2);
        return unitCommandAp;
    }

    public boolean a(UnitCommand unitCommand, boolean z) {
        if (unitCommand == null) {
            if (z) {
                GameEngine.getScaledValue("isValidNewWaypoint: Skipping null waypoint");
                return false;
            }
            return false;
        }
        if (unitCommand.getCommandType() == UnitCommandType.build) {
            if (unitCommand.buildUnitType == null) {
                if (z) {
                    GameEngine.getScaledValue("isValidNewWaypoint: Skipping build waypoint with no buildType");
                    return false;
                }
                return false;
            }
            AbstractUnitAction abstractUnitActionA = a(unitCommand.buildUnitType, unitCommand.buildQueueSize, false);
            if (abstractUnitActionA == null) {
                if (z) {
                    GameEngine.getScaledValue("Unit '" + r().getUnitTypeDescriptionShort() + "' can not queue build:" + unitCommand.buildUnitType.getUnitTypeDescriptionShort());
                    return false;
                }
                return false;
            }
            if (!unitCommand.isForceMove) {
                if (abstractUnitActionA.isNotAvailable(this)) {
                    if (z) {
                        GameEngine.getScaledValue("Builder '" + r().getUnitTypeDescriptionShort() + "' tried to queue a locked building:" + abstractUnitActionA.getActionIdString());
                        return false;
                    }
                    return false;
                }
                if (!abstractUnitActionA.canUpgrade(this)) {
                    if (z) {
                        GameEngine.getScaledValue("Builder '" + r().getUnitTypeDescriptionShort() + "' tried to queue a unavailable building:" + abstractUnitActionA.getActionIdString());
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

    public UnitCommand d(UnitCommand unitCommand) {
        UnitCommand unitCommandAp = ap();
        unitCommandAp.copyFrom(unitCommand);
        return unitCommandAp;
    }

    public boolean aq() {
        return ar() == null;
    }

    public UnitCommand ar() {
        if (this.waypointCount == 0) {
            return null;
        }
        return this.waypoints[0];
    }

    public UnitCommand as() {
        if (this.waypointCount <= 1) {
            return null;
        }
        return this.waypoints[1];
    }

    public UnitCommand at() {
        if (this.waypointCount == 0) {
            return null;
        }
        return this.waypoints[this.waypointCount - 1];
    }

    public void au() {
        if (this.waypointCount == 0) {
            return;
        }
        if (this.waypointCount == 1) {
            ay();
        } else {
            this.waypointCount--;
        }
    }

    public UnitCommand k(int i) {
        return this.waypoints[i];
    }

    public int av() {
        return this.waypointCount;
    }

    public boolean aw() {
        UnitCommand unitCommandAr = ar();
        if (unitCommandAr != null && unitCommandAr.commandType == UnitCommandType.attack) {
            return true;
        }
        return false;
    }

    public boolean a(UnitType unitType, float f, float f2) {
        for (int i = 0; i < this.waypointCount; i++) {
            UnitCommand unitCommand = this.waypoints[i];
            if (unitCommand.commandType == UnitCommandType.build && unitCommand.buildUnitType == unitType && Utility.abs(unitCommand.targetX - f) < 10.0f && Utility.abs(unitCommand.targetY - f2) < 10.0f) {
                return true;
            }
        }
        return false;
    }

    public void l(int i) {
        if (i >= 120) {
            throw new RuntimeException("PathNode index:" + i + " too large");
        }
        if (this.pathPositions == at) {
            this.pathPositions = new PositionData[120];
        }
    }

    public void m(int i) {
        if (i >= 30) {
            throw new RuntimeException("Waypoint index:" + i + " too large");
        }
        if (this.waypoints == O) {
            this.waypoints = new UnitCommand[30];
        }
    }

    public void n(int i) {
        if (this.waypointCount <= i) {
            throw new IndexOutOfBoundsException("completeWaypoint: waypointsCount:" + this.waypointCount + ", waypointIndex:" + i);
        }
        if (i == 0) {
            ay();
            return;
        }
        if (this.waypoints.length > 0) {
            UnitCommand unitCommand = this.waypoints[i];
            for (int i2 = i; i2 < this.waypointCount - 1; i2++) {
                this.waypoints[i2] = this.waypoints[i2 + 1];
            }
            this.waypoints[this.waypointCount - 1] = unitCommand;
        }
        this.waypointCount--;
    }

    public void ax() {
        aC();
        ay();
    }

    public void ay() {
        this.drawHeight = 0.0f;
        this.maxHealth = 0.0f;
        this.radius = 0.0f;
        this.ar = false;
        this.aq = -999.0f;
        this.as = false;
        this.w = 0;
        if (this.waypointCount == 0) {
            aH();
            this.e = 0.0f;
            this.d = 0.0f;
            this.c = 0.0f;
            return;
        }
        if (this.waypointCount == 1) {
            b(this.waypoints[0]);
            this.waypointCount = 0;
            aH();
            this.e = 0.0f;
            this.d = 0.0f;
            this.c = 0.0f;
            c((UnitCommand) null);
            return;
        }
        if (this.waypoints.length > 0) {
            UnitCommand unitCommand = this.waypoints[0];
            b(unitCommand);
            for (int i = 0; i < this.waypointCount - 1; i++) {
                this.waypoints[i] = this.waypoints[i + 1];
            }
            this.waypoints[this.waypointCount - 1] = unitCommand;
        }
        this.waypointCount--;
        if (this.waypointCount > 0) {
            c(this.waypoints[0]);
        } else {
            c((UnitCommand) null);
        }
        aH();
    }

    public void az() {
        int i = this.waypointCount;
        if (this.waypointCount > 0) {
            b(this.waypoints[0]);
        }
        this.drawHeight = 0.0f;
        this.maxHealth = 0.0f;
        this.ar = false;
        this.aq = -999.0f;
        this.as = false;
        this.waypointCount = 0;
        aH();
        aD();
        a((UnitEntity) null);
        this.e = 0.0f;
        this.d = 0.0f;
        this.c = 0.0f;
        this.w = 0;
        if (i > 0) {
            c((UnitCommand) null);
        }
    }

    public void aA() {
        for (int i = 0; i < this.waypointCount; i++) {
            UnitCommand unitCommand = this.waypoints[i];
            if (unitCommand != null && unitCommand.commandType != UnitCommandType.build && unitCommand.commandType != UnitCommandType.repair) {
                n(i);
            }
        }
    }

    public void a(UnitEntity unitEntity) {
        if (this.transportedBy != null) {
            this.transportedBy.ag--;
        }
        this.transportedBy = unitEntity;
        if (unitEntity != null) {
            this.transportedBy.ag++;
        }
    }

    public void aB() {
        a((UnitEntity) null);
        this.ae = false;
        this.aj = false;
        this.ak = 0.0f;
        this.al = 0.0f;
        this.ac = 0;
        this.c = 0.0f;
    }

    public void aC() {
        if (this.ag == 0) {
            return;
        }
        UnitCommand unitCommandAs = as();
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.transportedBy == this) {
                    boolean z = Utility.distanceSq(this.posX, this.posY, unitEntity.posX, unitEntity.posY) < 108900.0f;
                    boolean z2 = false;
                    boolean z3 = false;
                    UnitCommand unitCommandAs2 = unitEntity.as();
                    if (unitCommandAs != null && unitCommandAs2 != null) {
                        if (unitCommandAs.isSameCommand(unitCommandAs2)) {
                            z2 = true;
                        }
                    } else if (unitCommandAs == null && unitCommandAs2 == null) {
                        z3 = true;
                    }
                    if (z2 && z) {
                        unitEntity.ay();
                    } else if (!z3) {
                        unitEntity.a((UnitEntity) null);
                    }
                }
            }
        }
    }

    public void aD() {
        UnitCommand unitCommandAr;
        com.corrodinggames.rts.gameFramework.ab abVar;
        UnitEntity unitEntity = null;
        if (this.ag == 0) {
            return;
        }
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnit;
                if (unitEntity2.transportedBy == this) {
                    unitEntity2.a((UnitEntity) null);
                    unitEntity = unitEntity2;
                }
            }
        }
        if (this.ag != 0) {
            this.ag = 0;
        }
        if (unitEntity != null && (unitCommandAr = unitEntity.ar()) != null && (abVar = unitCommandAr.transportTarget) != null) {
            abVar.c();
        }
    }

    public PositionData aE() {
        if (this.activePathCount == 0) {
            return null;
        }
        if (this.au != null) {
            return this.au.a(this);
        }
        return this.pathPositions[0];
    }

    public PositionData aF() {
        if (this.activePathCount < 2) {
            return null;
        }
        if (this.au != null) {
            return this.au.b(this);
        }
        return this.pathPositions[1];
    }

    public void a(int i, float f, float f2) {
        l(i);
        if (this.pathPositions[i] == null) {
            this.pathPositions[i] = new PositionData();
        }
        this.pathPositions[i].posX = f;
        this.pathPositions[i].posY = f2;
    }

    public boolean aG() {
        if (this.au != null || this.activePathCount < 2) {
            return false;
        }
        if (getBuildingHealthBarSize() > 0.5d) {
            if (this.radius > 150.0f || this.health > 150.0f) {
                return true;
            }
            return false;
        }
        if (this.radius > 300.0f || this.health > 300.0f) {
            return true;
        }
        return false;
    }

    public void aH() {
        this.activePathCount = 0;
        this.isVisible = false;
        this.v = 0;
        this.s = 0.0f;
        this.radius = 0.0f;
        this.health = 0.0f;
        this.q = (byte) 0;
    }

    public void aI() {
        aH();
        this.pathPositions = at;
        this.aI = (byte) 0;
        this.nearbyUnits = null;
        this.nearbyUnitDistances = null;
    }

    public void aJ() {
        this.health = this.radius;
        this.radius = 0.0f;
        if (this.au != null) {
            this.au.c(this);
            return;
        }
        if (this.activePathCount == 0) {
            return;
        }
        if (this.activePathCount == 1) {
            this.activePathCount = 0;
            return;
        }
        PositionData positionData = this.pathPositions[0];
        for (int i = 0; i < this.activePathCount - 1; i++) {
            this.pathPositions[i] = this.pathPositions[i + 1];
        }
        this.pathPositions[this.activePathCount - 1] = positionData;
        this.activePathCount--;
    }

    public boolean aK() {
        GameEngine gameEngine = GameEngine.getInstance();
        boolean z = false;
        if (getUnitAIPathfindMaxDepth()) {
            z = true;
        }
        gameEngine.tileMap.setCursorTileIndexFromWorldPoint(this.posX, this.posY);
        int i = gameEngine.tileMap.cursorTileX;
        int i2 = gameEngine.tileMap.cursorTileY;
        if (gameEngine.pathfindingEngine.a(getAirUnitMovementType(), i, i2) && !gameEngine.pathfindingEngine.b(getAirUnitMovementType(), i, i2)) {
            z = true;
        }
        return z;
    }

    public void a(float f, float f2, int i, boolean z, boolean z2) {
        GameEngine gameEngine = GameEngine.getInstance();
        PathEngine pathEngine = gameEngine.pathfindingEngine;
        TileMap tileMap = gameEngine.tileMap;
        this.isRepairing = true;
        boolean z3 = false;
        boolean z4 = false;
        if (getUnitAIPathfindMaxDepth()) {
            z3 = true;
        }
        tileMap.setCursorTileIndexFromWorldPoint(this.posX, this.posY);
        int i2 = tileMap.cursorTileX;
        int i3 = tileMap.cursorTileY;
        if (pathEngine.a(getAirUnitMovementType(), i2, i3) && !pathEngine.b(getAirUnitMovementType(), i2, i3)) {
            z3 = true;
            z4 = true;
        }
        if (f != this.o || this.p != f2) {
            this.q = (byte) 0;
        }
        this.o = f;
        this.p = f2;
        if (z3) {
            this.isVisible = false;
            this.activePathCount = 0;
            this.au = null;
            float fClampWorldX = tileMap.clampWorldX(f);
            float fOpenOriginalMapStream = tileMap.openOriginalMapStream(f2);
            if (z4) {
                float angleBetweenPoints = Utility.getAngleBetweenPoints(this.posX, this.posY, fClampWorldX, fOpenOriginalMapStream);
                float fDistance = Utility.distance(this.posX, this.posY, fClampWorldX, fOpenOriginalMapStream);
                if (fDistance > 60.0f) {
                    fDistance = 60.0f;
                    this.isVisible = true;
                    if (this.s > 10.0f) {
                        this.s = 10.0f;
                    }
                }
                fClampWorldX = this.posX + (Utility.fastCos(angleBetweenPoints) * fDistance);
                fOpenOriginalMapStream = this.posY + (Utility.fastSin(angleBetweenPoints) * fDistance);
            }
            a(this.activePathCount, fClampWorldX, fOpenOriginalMapStream);
            this.activePathCount++;
            this.v = this.activePathCount;
            return;
        }
        int i4 = 0;
        if (z) {
            i4 = 3;
        }
        if (PathfindingUtils.a(getAirUnitMovementType(), this.posX, this.posY, f, f2, 80, i4, 1)) {
            this.isVisible = false;
            this.activePathCount = 0;
            this.au = null;
            float fClampWorldX2 = tileMap.clampWorldX(f);
            float fOpenOriginalMapStream2 = tileMap.openOriginalMapStream(f2);
            float f3 = this.posX;
            float f4 = this.posY;
            float angleBetweenPoints2 = Utility.getAngleBetweenPoints(this.posX, this.posY, fClampWorldX2, fOpenOriginalMapStream2);
            float fDistance2 = Utility.distance(this.posX, this.posY, fClampWorldX2, fOpenOriginalMapStream2);
            float fFastCos = Utility.fastCos(angleBetweenPoints2);
            float fFastSin = Utility.fastSin(angleBetweenPoints2);
            int i5 = (int) ((fDistance2 * 0.05f) - 1.0f);
            int i6 = 1;
            if (i5 < 4) {
                i6 = 0;
            }
            int i7 = 0;
            while (true) {
                if (i7 >= i5) {
                    break;
                }
                f3 += fFastCos * 20.0f;
                f4 += fFastSin * 20.0f;
                if (i6 > 0) {
                    i6--;
                } else {
                    a(this.activePathCount, f3, f4);
                    this.activePathCount++;
                    if (this.activePathCount >= 119) {
                        this.isVisible = true;
                        break;
                    }
                }
                i7++;
            }
            if (!this.isVisible) {
                if (this.activePathCount < 119) {
                    a(this.activePathCount, fClampWorldX2, fOpenOriginalMapStream2);
                    this.activePathCount++;
                } else {
                    this.isVisible = true;
                }
            }
            this.v = this.activePathCount;
            return;
        }
        com.corrodinggames.rts.gameFramework.ab abVar = null;
        UnitCommand unitCommandAr = ar();
        if (unitCommandAr != null) {
            abVar = unitCommandAr.transportTarget;
            if (abVar == null) {
            }
        }
        if (abVar != null && abVar.g != null) {
            CommandTarget commandTarget = null;
            Iterator it = abVar.g.iterator();
            while (it.hasNext()) {
                CommandTarget commandTarget2 = (CommandTarget) it.next();
                if (commandTarget2.a != null && commandTarget2.a.a() != null && Utility.abs(commandTarget2.e - f) <= 10.0f && Utility.abs(commandTarget2.f - f2) <= 10.0f && commandTarget2.g + SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT >= gameEngine.currentTick && commandTarget2.h == getAirUnitMovementType() && Utility.distanceSq(this.posX, this.posY, commandTarget2.c, commandTarget2.d) < 3600.0f) {
                    commandTarget = commandTarget2;
                }
            }
            if (commandTarget != null) {
                this.aU = commandTarget.a;
                return;
            }
        }
        if (L && i > 2) {
            i = 2;
        }
        this.aU = a(f, f2, i, z, true, z2);
    }

    public com.corrodinggames.rts.gameFramework.k.k a(float f, float f2, int i, boolean z, boolean z2, boolean z3) {
        GameEngine gameEngine = GameEngine.getInstance();
        PathEngine pathEngine = gameEngine.pathfindingEngine;
        TileMap tileMap = gameEngine.tileMap;
        com.corrodinggames.rts.gameFramework.k.k kVarA = pathEngine.a(z2);
        tileMap.setCursorTileIndexFromWorldPoint(this.posX, this.posY);
        boolean z4 = false;
        if (bb() || this.isRotating) {
            z4 = true;
        }
        kVarA.a(getAirUnitMovementType(), (short) tileMap.cursorTileX, (short) tileMap.cursorTileY, Float.valueOf(this.rotationSpeed), z4);
        tileMap.setCursorTileIndexFromWorldPoint(f, f2);
        kVarA.a((short) tileMap.cursorTileX, (short) tileMap.cursorTileY, (short) i);
        kVarA.p = z;
        kVarA.q = bh();
        kVarA.r = z3;
        boolean z5 = this.isRepairing;
        this.isRepairing = true;
        if (z2 && kVarA.b()) {
            Iterator it = aV.iterator();
            while (it.hasNext()) {
                com.corrodinggames.rts.gameFramework.k.k kVar = (com.corrodinggames.rts.gameFramework.k.k) it.next();
                if (kVar.g + 60 < gameEngine.currentTick) {
                    it.remove();
                } else if (kVar.a(kVarA)) {
                    return kVar;
                }
            }
        }
        pathEngine.a(kVarA, z2);
        this.isRepairing = z5;
        if (z2 && kVarA.b()) {
            aV.add(kVarA);
        }
        return kVarA;
    }

    void b(GameEngine gameEngine) {
        if (this.aU != null) {
            TileMap tileMap = gameEngine.tileMap;
            LinkedList linkedListA = this.aU.a();
            if (linkedListA != null) {
                this.au = this.aU.a(this);
                com.corrodinggames.rts.gameFramework.k.k kVar = this.aU;
                this.activePathCount = 0;
                this.isVisible = false;
                Iterator it = linkedListA.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.corrodinggames.rts.gameFramework.k.p pVar = (com.corrodinggames.rts.gameFramework.k.p) it.next();
                    tileMap.setCursorTileIndexFromTileIndex((int) pVar.a, (int) pVar.b);
                    a(this.activePathCount, tileMap.cursorTileX + tileMap.halfTileWorldSizeX, tileMap.cursorTileY + tileMap.halfTileWorldSizeY);
                    this.activePathCount++;
                    if (this.activePathCount >= 120) {
                        this.isVisible = true;
                        break;
                    }
                }
                if (this.activePathCount == 1) {
                    this.q = (byte) (this.q + 1);
                }
                boolean z = false;
                if (linkedListA.size() != 0) {
                    tileMap.setCursorTileIndexFromWorldPoint(this.o, this.p);
                    if (!this.isVisible && ((com.corrodinggames.rts.gameFramework.k.p) linkedListA.getLast()).a == tileMap.cursorTileX && ((com.corrodinggames.rts.gameFramework.k.p) linkedListA.getLast()).b == tileMap.cursorTileY) {
                        z = true;
                    }
                }
                if (z) {
                    if (1 == 0) {
                        if (this.activePathCount < 120) {
                            a(this.activePathCount, this.o, this.p);
                            this.activePathCount++;
                        }
                    } else {
                        if (this.activePathCount == 0) {
                            this.activePathCount++;
                        }
                        a(this.activePathCount - 1, this.o, this.p);
                    }
                }
                this.aU = null;
                if (this.activePathCount > 120) {
                    GameEngine.getScaledValue("activePathCount>maxPathNodes: activePathCount:" + this.activePathCount);
                    this.activePathCount = 120;
                }
                this.v = this.activePathCount;
            }
        }
    }

    public long aL() {
        long jFloatToRawIntBits = 0;
        for (int i = 0; i < this.activePathCount; i++) {
            if (this.pathPositions[i] != null) {
                jFloatToRawIntBits = jFloatToRawIntBits + Float.floatToRawIntBits(r0.posX) + Float.floatToRawIntBits(r0.posY);
            }
        }
        return jFloatToRawIntBits;
    }

    PositionData o(int i) {
        if (this.au != null) {
            if (i == 0) {
                return aE();
            }
            return aF();
        }
        if (i >= this.activePathCount) {
            return null;
        }
        return this.pathPositions[i];
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    public void d(float f) {
        super.d(f);
    }

    /* renamed from: aM */
    public float getUnitHitPoints() {
        return 1.0f;
    }

    public int l(float f) {
        if (f < -0.3f) {
            int i = (int) (((1.0f - ((-f) / 10.0f)) * 130.0f) + 45.0f);
            if (i < 45) {
                i = 45;
            }
            return i;
        }
        return 255;
    }

    /* renamed from: aN */
    public Paint getUnitPaint() {
        int iA;
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (this.posZ < -0.3f) {
            iA = Color.a(l(this.posZ), 255, 255, 255);
        } else {
            iA = -1;
        }
        if (this.deceleration < 1.0f && this.deceleration < getUnitHitPoints()) {
            iA = Color.a((int) (20.0f + ((this.deceleration / getUnitHitPoints()) * 220.0f)), 140, 255, 140);
            porterDuffColorFilter = overlayFilterLightGreen;
        }
        if (this.isUnitParalyzed) {
            if (this.isUnitDisabled) {
                iA = Color.a(200, 20, 255, 20);
                porterDuffColorFilter = overlayFilterGreen;
            }
            if (this.isUnitCapturable) {
                iA = Color.a(200, 255, 20, 20);
                porterDuffColorFilter = overlayFilterRed;
            }
            if (this.isUnitInvulnerable) {
                iA = Color.a(50, 70, 70, 245);
                porterDuffColorFilter = overlayFilterBlue;
                if (this.isUnitCapturable) {
                    iA = Color.a(50, 255, 20, 20);
                    porterDuffColorFilter = overlayFilterRed;
                }
            }
            if (this.isUnitUntargetable) {
                iA = Color.a(150, 100, 100, 100);
            }
        }
        return a(iA, porterDuffColorFilter, aO());
    }

    public boolean aO() {
        GameEngine gameEngine = GameEngine.getInstance();
        boolean z = gameEngine.settingsEngine.isRenderAntiAliasEnabled;
        if (!dk()) {
            z = false;
            if (gameEngine.cameraDragStartY < 1.0f) {
                z = true;
            }
        }
        if (this.isUnitStunned) {
            z = UnitTypeEnum.ag;
        }
        return z;
    }

    public float p(int i) {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        GraphicsEngine graphicsEngine = gameEngine.graphicsEngine2;
        Paint unitPaint = getUnitPaint();
        float fCD = getMaxHealth();
        if (this.ew) {
            PointF pointFCY = getUnitAIPosition();
            float f2 = (this.posX + pointFCY.a) - gameEngine.mapHeight;
            float f3 = ((this.posY + pointFCY.b) - gameEngine.worldWidth) - this.posZ;
            aQ();
            if (fCD != 1.0f) {
                graphicsEngine.k();
                graphicsEngine.a(fCD, fCD, f2, f3);
            }
            graphicsEngine.a(this.baseTexture, f2, f3, getUnitArmorRating(false) - 90.0f, unitPaint);
            if (fCD != 1.0f) {
                graphicsEngine.l();
                return true;
            }
            return true;
        }
        PointF pointFCY2 = getUnitAIPosition();
        RectF rectFCF = getUnitBounds();
        float f4 = pointFCY2.a;
        float f5 = pointFCY2.b - this.posZ;
        rectFCF.a += f4;
        rectFCF.b += f5;
        rectFCF.c += f4;
        rectFCF.d += f5;
        Rect rectA_ = getHeavyTankBounds(false);
        float f6 = (rectFCF.a + rectFCF.c) * 0.5f;
        float f7 = (rectFCF.b + rectFCF.d) * 0.5f;
        graphicsEngine.k();
        aQ();
        if (fCD != 1.0f) {
            graphicsEngine.a(fCD, fCD, f6, f7);
        }
        graphicsEngine.a(getUnitArmorRating(false), f6, f7);
        graphicsEngine.a(this.baseTexture, rectA_, rectFCF, unitPaint);
        graphicsEngine.l();
        return true;
    }

    /* renamed from: F */
    public boolean shouldHeavyTankRenderShadow() {
        return this.posZ > 0.0f && this.deceleration >= 1.0f && !this.isUnitInvulnerable;
    }

    /* renamed from: aP */
    public PointF getUnitPosition() {
        tempPointF1.a(getHeavyTankHealthBarSize(), getHeavyTankTurretSize());
        return tempPointF1;
    }

    /* renamed from: G */
    public float getHeavyTankHealthBarSize() {
        return 0.0f;
    }

    /* renamed from: H */
    public float getHeavyTankTurretSize() {
        return 0.0f;
    }

    public boolean aQ() {
        if (this.shadowTexture != null && shouldHeavyTankRenderShadow()) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (!gameEngine.mouseWorldX && this.speed < 18.0f && this.posZ < 0.5d) {
                return true;
            }
            if (!gameEngine.mouseWorldY && this.speed < 28.0f && this.posZ < 5.0f) {
                return true;
            }
            PointF unitPosition = getUnitPosition();
            float f = (this.posX + unitPosition.a) - gameEngine.mapHeight;
            float f2 = (this.posY + unitPosition.b) - gameEngine.worldWidth;
            float fCD = getMaxHealth();
            GraphicsEngine graphicsEngine = gameEngine.graphicsEngine2;
            if (fCD != 1.0f) {
                graphicsEngine.k();
                graphicsEngine.a(fCD, fCD, f, f2);
            }
            if (isUnitTransportWeight()) {
                Rect rectA_ = getHeavyTankBounds(true);
                RectF rectF = dB;
                rectF.a(f - this.eu, f2 - this.ev, f + this.eu, f2 + this.ev);
                graphicsEngine.k();
                graphicsEngine.a(getUnitArmorRating(true), f, f2);
                graphicsEngine.a(this.shadowTexture, rectA_, rectF, getSelectionPaint());
                graphicsEngine.l();
            } else {
                graphicsEngine.a(this.shadowTexture, f, f2, getUnitArmorRating(true) - 90.0f, getSelectionPaint());
            }
            if (fCD != 1.0f) {
                graphicsEngine.l();
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: s_ */
    public boolean isBuilding() {
        return RectF.a(GameEngine.getInstance().cameraFollowMode, getUnitMassBounds());
    }

    /* renamed from: aR */
    public boolean isUnitSelected() {
        com.corrodinggames.rts.game.units.custom.b.n nVarDn = dn();
        if (nVarDn != null && !nVarDn.O) {
            return false;
        }
        return isBuildingTransportFull();
    }

    /* renamed from: aS */
    public boolean isUnitVisible() {
        return isUnitSelected();
    }

    /* renamed from: b_ */
    public boolean isBuildingConstructionComplete() {
        return true;
    }

    /* renamed from: aT */
    public int mo190aT() {
        return -1;
    }

    public float o(BaseUnit baseUnit) {
        if (isUnitAlive() && baseUnit != null) {
            return getHeavyTankMovementSpeed() + this.speed + baseUnit.speed;
        }
        return getHeavyTankMovementSpeed();
    }

    public float p(BaseUnit baseUnit) {
        if (isUnitAlive() && baseUnit != null) {
            return getUnitRotation() + this.speed + baseUnit.speed;
        }
        return getUnitRotation();
    }

    /* renamed from: aU */
    public float getUnitRotation() {
        return getHeavyTankMovementSpeed();
    }

    public int q(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        int i = 0;
        float fP = p(baseUnit);
        if (fP > 58.0f) {
            i = (int) ((fP - 41.0f) / (gameEngine.tileMap.tileWorldSizeX * 1.414f));
        }
        return i;
    }

    /* renamed from: aV */
    public boolean isUnitAlive() {
        return false;
    }

    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        return 0.0f;
    }

    public void aW() {
        int techLevel = getTechLevel();
        for (int i = 0; i < techLevel; i++) {
            if (i < this.movementLevels.length) {
                UnitMovementData unitMovementData = this.movementLevels[i];
                if (unitMovementData.rotation > getHeavyTankAttackDamage(i)) {
                    unitMovementData.rotation = getHeavyTankAttackDamage(i);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList aX() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.units.UnitEntity.aX():java.util.ArrayList");
    }

    /* renamed from: r */
    public boolean canAttackWeapon(int i) {
        return true;
    }

    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        return 0.0f;
    }

    public boolean s(int i) {
        return false;
    }

    public float t(int i) {
        return 0.0f;
    }

    public float f(int i) {
        return 4.0f;
    }

    /* renamed from: u */
    public boolean canAttack(int i) {
        int turretIndex = getTurretIndex(i);
        if (turretIndex == -1) {
            return this.movementLevels[i].isActive;
        }
        return this.movementLevels[turretIndex].isActive;
    }

    /* renamed from: v */
    public int getTurretIndex(int i) {
        return -1;
    }

    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return -1.0f;
    }

    /* renamed from: w */
    public float getTurretTurnSpeed(int i) {
        return -1.0f;
    }

    public float x(int i) {
        return 5.0f;
    }

    public float y(int i) {
        return getTurretTurnSpeed(i);
    }

    /* renamed from: E */
    public boolean spawnUnitFromTransport() {
        return false;
    }

    public boolean aY() {
        return false;
    }

    /* renamed from: aZ */
    public float getUnitMaxSpeed() {
        return 1.0f;
    }

    /* renamed from: ba */
    public float getUnitScale() {
        return 1.0f;
    }

    public boolean bb() {
        return getHeavyTankAnimationSpeed() > 0.95f;
    }

    /* renamed from: bc */
    public float getHeavyTankAnimationSpeed() {
        return 0.6f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bd */
    public float getUnitAnimationTime() {
        return 0.0f;
    }

    /* renamed from: be */
    public UnitBehaviorType getUnitBehaviorType() {
        return UnitBehaviorType.normal;
    }

    /* renamed from: bf */
    public boolean isUnitBuilder() {
        return true;
    }

    /* renamed from: bg */
    public boolean isUnitExtractor() {
        return true;
    }

    public int bh() {
        return 0;
    }

    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 99.0f;
    }

    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 99.0f;
    }

    /* renamed from: bi */
    public boolean isUnitGenerator() {
        return false;
    }

    /* renamed from: bj */
    public boolean isUnitConverter() {
        return false;
    }

    /* renamed from: b */
    public boolean isTurret(int i, float f) {
        return true;
    }

    public boolean bk() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bl */
    public int getTechLevel() {
        return 1;
    }

    /* renamed from: bm */
    public boolean isUnitUpgraded() {
        return true;
    }

    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 0.0f;
    }

    public float z(int i) {
        return 99999.0f;
    }

    /* renamed from: A */
    public float updateCustomUnit(int i) {
        return -1.0f;
    }

    /* renamed from: B */
    public float drawCustomUnit(int i) {
        return 0.0f;
    }

    /* renamed from: C */
    public float getUnitWidth(int i) {
        if (this.isRotating && bb()) {
            return this.rotationSpeed + 180.0f;
        }
        return this.rotationSpeed;
    }

    public Vector3D bn() {
        int iMo190aT = mo190aT();
        if (iMo190aT == -1) {
            return getAttackRange(0);
        }
        return getAttackRange(iMo190aT);
    }

    /* renamed from: D */
    public Vector3D getAttackRange(int i) {
        bf.a(mo191E(i));
        return bf;
    }

    /* renamed from: E */
    public PointF mo191E(int i) {
        UnitMovementData unitMovementData = this.movementLevels[i];
        float heavyTankAttackCooldown = getHeavyTankAttackCooldown(i);
        float f = spawnUnitFromTransport() ? this.rotationSpeed : unitMovementData.targetX;
        PointF pointFCanTransportUnitType = canTransportUnitType(i);
        tempPointF2.a(pointFCanTransportUnitType.a + (Utility.fastCos(f) * heavyTankAttackCooldown), pointFCanTransportUnitType.b + (Utility.fastSin(f) * heavyTankAttackCooldown));
        return tempPointF2;
    }

    /* renamed from: F */
    public Vector3D updateTransportAnimation(int i) {
        bi.a(canTransportUnitType(i));
        bi.c = 0.0f;
        return bi;
    }

    /* renamed from: G */
    public PointF canTransportUnitType(int i) {
        UnitMovementData unitMovementData = this.movementLevels[i];
        float fFastCos = this.posX;
        float fFastSin = this.posY;
        float turretHeight = getTurretHeight(i);
        if (unitMovementData.rotation != 0.0f && turretHeight != 0.0f) {
            float heavyTankTurretOffsetY = getHeavyTankTurretOffsetY(i);
            float heavyTankTransportSlots = getHeavyTankTransportSlots(i);
            float f = 0.0f;
            float heavyTankAttackDamage = getHeavyTankAttackDamage(i) - unitMovementData.rotation;
            if (heavyTankAttackDamage < heavyTankTurretOffsetY) {
                f = (heavyTankAttackDamage / heavyTankTurretOffsetY) * turretHeight;
            } else if (heavyTankAttackDamage < heavyTankTransportSlots + heavyTankTurretOffsetY) {
                f = turretHeight - (((heavyTankAttackDamage - heavyTankTurretOffsetY) / heavyTankTransportSlots) * turretHeight);
            }
            if (f != 0.0f) {
                fFastCos += Utility.fastCos(unitMovementData.targetX) * f;
                fFastSin += Utility.fastSin(unitMovementData.targetX) * f;
            }
        }
        tempPointF3.a(fFastCos, fFastSin);
        return tempPointF3;
    }

    /* renamed from: H */
    public float getTurretHeight(int i) {
        return 0.0f;
    }

    /* renamed from: I */
    public float getHeavyTankTurretOffsetY(int i) {
        return 4.0f;
    }

    /* renamed from: J */
    public float getHeavyTankTransportSlots(int i) {
        return 6.0f;
    }

    /* renamed from: K */
    public PointF getShadowTexture(int i) {
        PointF pointF = tempPointF4;
        pointF.a(0.0f, 0.0f);
        UnitMovementData unitMovementData = this.movementLevels[i];
        pointF.a += unitMovementData.h;
        pointF.b += unitMovementData.i;
        return pointF;
    }

    /* renamed from: L */
    public float getUnitMass(int i) {
        return 0.6f;
    }

    /* renamed from: M */
    public void setAttackSpeed(int i) {
        if (i == -1) {
            int techLevel = getTechLevel();
            for (int i2 = 0; i2 < techLevel; i2++) {
                setAttackSpeed(i2);
            }
            return;
        }
        UnitMovementData unitMovementData = this.movementLevels[i];
        unitMovementData.h = 0.0f;
        unitMovementData.i = 0.0f;
        if (this.attackTarget != null && getUnitMass(i) != 0.0f) {
            float unitMass = this.attackTarget.speed * getUnitMass(i);
            unitMovementData.h += Utility.getDeterministicRandomInt((GameObject) this, (int) (-unitMass), (int) unitMass, 1 + i);
            unitMovementData.i += Utility.getDeterministicRandomInt((GameObject) this, (int) (-unitMass), (int) unitMass, 2 + i);
        }
    }

    public void a(UnitSize unitSize) {
        a(unitSize, true);
    }

    public void a(UnitSize unitSize, boolean z) {
        Effect effectCreateSmallExplosionInternal;
        GameEngine gameEngine = GameEngine.getInstance();
        if (unitSize == UnitSize.verylargeBuilding) {
            gameEngine.soundEngine.playSound(SoundEngine.buildingExplodeSound, 0.8f, this.posX, this.posY);
            gameEngine.effectManager.createExplosion(this.posX, this.posY, this.posZ);
            gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
            Effect effectCreateSmallExplosion = gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ, -1127220);
            if (effectCreateSmallExplosion != null) {
                effectCreateSmallExplosion.G = 0.2f;
                effectCreateSmallExplosion.F = 2.0f;
                effectCreateSmallExplosion.ar = (short) 2;
                effectCreateSmallExplosion.V = 45.0f;
                effectCreateSmallExplosion.W = effectCreateSmallExplosion.V;
                effectCreateSmallExplosion.U = 0.0f;
            }
        } else if (unitSize == UnitSize.large || unitSize == UnitSize.building || unitSize == UnitSize.buildingNoShockwaveOrSmoke) {
            gameEngine.soundEngine.playSound(SoundEngine.buildingExplodeSound, 0.8f, this.posX, this.posY);
            gameEngine.effectManager.createExplosion(this.posX, this.posY, this.posZ);
        } else if (unitSize == UnitSize.verysmall) {
            gameEngine.soundEngine.playSoundAt(SoundEngine.unitExplodeSound, 0.4f, 1.0f + Utility.randomFloatInRange(-0.07f, 0.07f), this.posX, this.posY);
            gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
        } else if (unitSize == UnitSize.largeUnit) {
            gameEngine.soundEngine.playSoundAt(SoundEngine.unitExplodeSound, 0.8f, 1.0f + Utility.randomFloatInRange(-0.07f, 0.07f), this.posX, this.posY);
            gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
            gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
            Effect effectCreateSmallExplosion2 = gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ, -1127220);
            if (effectCreateSmallExplosion2 != null) {
                effectCreateSmallExplosion2.G = 0.2f;
                effectCreateSmallExplosion2.F = 2.0f;
                effectCreateSmallExplosion2.ar = (short) 2;
                effectCreateSmallExplosion2.V = 45.0f;
                effectCreateSmallExplosion2.W = effectCreateSmallExplosion2.V;
                effectCreateSmallExplosion2.U = 0.0f;
            }
        } else {
            gameEngine.soundEngine.playSoundAt(SoundEngine.unitExplodeSound, 0.8f, 1.0f + Utility.randomFloatInRange(-0.07f, 0.07f), this.posX, this.posY);
            gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
        }
        if (unitSize != UnitSize.verysmall) {
            if (unitSize != UnitSize.buildingNoShockwaveOrSmoke && (effectCreateSmallExplosionInternal = gameEngine.effectManager.createSmallExplosionInternal(this.posX, this.posY, this.posZ, 0)) != null) {
                effectCreateSmallExplosionInternal.E = 0.9f;
            }
            if (z) {
                if (!isUnitStunned()) {
                    bo();
                }
                if (unitSize != UnitSize.buildingNoShockwaveOrSmoke && !isMoving()) {
                    EffectEmitter.a(this.posX, this.posY);
                    EffectEmitter.b(this.posX, this.posY);
                    resetUnitState();
                }
            }
        }
    }

    public void bo() {
        GameEngine gameEngine = GameEngine.getInstance();
        float f = 1.0f;
        float f2 = 1.0f;
        int unitUpgradeLevel = getUnitUpgradeLevel();
        if (unitUpgradeLevel >= 10) {
            f = 1.2f;
            f2 = 1.4f;
        }
        if (unitUpgradeLevel >= 20) {
            f = 1.5f;
            f2 = 1.7f;
        }
        if (this.posZ > -1.0f) {
            for (int i = 0; i < unitUpgradeLevel; i++) {
                gameEngine.effectManager.createBloodEffectInternal(this.posX, this.posY, this.posZ, f, f2);
            }
        }
    }

    /* renamed from: bp */
    public int getUnitUpgradeLevel() {
        if (getUnitAICombatTarget()) {
            return 8;
        }
        if (isBuildingLocked()) {
            return 7;
        }
        return 4;
    }

    /* renamed from: bq */
    public void resetUnitState() {
        if (!isMoving()) {
            ScorchMark.a(this.posX, this.posY);
        }
    }

    /* renamed from: s */
    public int getSightRange() {
        return 15;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void c(boolean z) {
        int sightRange;
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.unitTransportTarget == null && this.parentEntity == null && (sightRange = getSightRange()) > 0) {
            gameEngine.tileMap.updateFogVisibilityForTeamsAtWorldPoint(this.posX, this.posY, sightRange, this.team, z);
        }
    }

    public void br() {
        GameEngine gameEngine = GameEngine.getInstance();
        RectF rectF = new RectF();
        rectF.a(getBuildingVelocityRect());
        rectF.b *= gameEngine.tileMap.tileWorldSizeY;
        rectF.d *= gameEngine.tileMap.tileWorldSizeY;
        rectF.a *= gameEngine.tileMap.tileWorldSizeX;
        rectF.c *= gameEngine.tileMap.tileWorldSizeX;
        rectF.a(this.posX, this.posY);
        rectF.a(-getUnitAIState(), -getUnitAIPathfindStatus());
        rectF.b -= 10.0f;
        rectF.d += 10.0f;
        rectF.a -= 10.0f;
        rectF.c += 10.0f;
        Iterator it = BaseUnit.getGlobalUnitList().iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if ((baseUnit instanceof BaseUnit) && baseUnit != this && baseUnit.heal(rectF)) {
                if ((baseUnit instanceof UnitEntity) && baseUnit.isDestroyed) {
                    baseUnit.renderUnit();
                }
                if (baseUnit instanceof Tree) {
                    ((Tree) baseUnit).k();
                }
            }
        }
    }

    /* renamed from: c */
    public boolean canBePlacedAt(PlayerTeam playerTeam) {
        return b(false, playerTeam) == null;
    }

    public boolean a(boolean z, PlayerTeam playerTeam) {
        return b(z, playerTeam) == null;
    }

    public String b(boolean z, PlayerTeam playerTeam) {
        String strA;
        GameEngine gameEngine = GameEngine.getInstance();
        be customUnitMetadata = r().getCustomUnitMetadata();
        if (customUnitMetadata != null && (strA = customUnitMetadata.a(this, this.posX, this.posY)) != null) {
            return strA;
        }
        if (r().isLocked()) {
            gameEngine.tileMap.setCursorTileIndexFromWorldPoint(this.posX, this.posY);
            MapTile pathingOverrideTileAt = gameEngine.tileMap.getPathingOverrideTileAt(gameEngine.tileMap.cursorTileX, gameEngine.tileMap.cursorTileY);
            if (pathingOverrideTileAt == null || !pathingOverrideTileAt.isResourcePool) {
                return "{2}";
            }
        }
        if (!z && a((BaseUnit) null, playerTeam)) {
            return "{0}";
        }
        if (!r().isLocked()) {
            Rect rectCd = getBuildingVelocityRect();
            Point pointA = a(gameEngine.tileMap, tempPoint1);
            int i = pointA.worldX;
            int i2 = pointA.worldY;
            UnitType unitTypeR = r();
            UnitMovementType unitMovementType = unitTypeR.getUnitMovementType();
            for (int i3 = i + rectCd.a; i3 <= i + rectCd.c; i3++) {
                for (int i4 = i2 + rectCd.b; i4 <= i2 + rectCd.d; i4++) {
                    String strA2 = BaseBuilding.a(this, unitTypeR, unitMovementType, i3, i4, false, playerTeam);
                    if (strA2 != null) {
                        return strA2;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public void N(int i) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!r().isLocked()) {
            Rect rectCd = getBuildingVelocityRect();
            Point pointA = a(gameEngine.tileMap, tempPoint2);
            int i2 = pointA.worldX;
            int i3 = pointA.worldY;
            r();
            int i4 = i2 + rectCd.a;
            int i5 = i3 + rectCd.b;
            int i6 = i2 + rectCd.c;
            int i7 = i3 + rectCd.d;
            if (i != -2) {
                gameEngine.tileMap.renderBuildPlacementOverlay(this, i4, i5, i6, i7, (int) gameEngine.mapHeight, (int) gameEngine.worldWidth, gameEngine.graphicsEngine2, true, i);
            }
        }
    }

    public boolean r(BaseUnit baseUnit) {
        float fDistanceSq = Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY);
        float f = 9.0f;
        if (!baseUnit.isBuildingLocked()) {
            f = this.speed + baseUnit.speed;
            if (f < 11.0f) {
                f = 11.0f;
            }
        }
        if (fDistanceSq < f * f) {
            return true;
        }
        return false;
    }

    public boolean a(BaseUnit baseUnit, PlayerTeam playerTeam) {
        boolean z = false;
        if (!isBuildingLocked()) {
            z = true;
        }
        float f = this.speed + CustomUnitConfigParser.p + 10.0f;
        float f2 = this.posX - f;
        float f3 = this.posX + f;
        float f4 = this.posY - f;
        float f5 = this.posY + f;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit2 = baseUnitArrA[i];
            float f6 = baseUnit2.posX;
            float f7 = baseUnit2.posY;
            if (f2 <= f6 && f6 <= f3 && f4 <= f7 && f7 <= f5 && baseUnit2 != this && ((z || baseUnit2.isBuildingLocked()) && !baseUnit2.isDestroyed && r(baseUnit2) && baseUnit2 != baseUnit && (playerTeam == null || baseUnit2.d(playerTeam)))) {
                return true;
            }
        }
        return false;
    }

    public UnitEntity bs() {
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit != this && (baseUnit instanceof UnitEntity)) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (!unitEntity.isDestroyed && unitEntity.team == this.team && unitEntity.r() == r() && setWidth(unitEntity)) {
                    return unitEntity;
                }
            }
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.SizedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void renderUnit() {
        if (this.parentEntity != null) {
            bx();
        }
        az();
        aI();
        super.renderUnit();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void bt() {
        a((UnitEntity) null);
        this.attackTarget = null;
        az();
        aI();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bu */
    public void updateUnitEffects() {
        if (this.parentEntity != null) {
            bx();
        }
        super.updateUnitEffects();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bv */
    public void updateUnitAnimation() {
        super.updateUnitAnimation();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public int bw() {
        return (((((((((((0 * 31) + super.bw()) * 31) + ((int) (getBuildingHealthBarSize() * 100.0f))) * 31) + ((int) (getBuildingEffectVolume() * 100.0f))) * 31) + ((int) (getHeavyTankMovementSpeed() * 100.0f))) * 31) + ((int) getHeavyTankAttackDamage(0))) * 31) + ((int) (getHeavyTankReloadTime() * 100.0f));
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: m */
    PointF calculateMaxAttackRange(float f) {
        PointF pointFN = n(f);
        dE.a(this.posX + pointFN.a, this.posY + pointFN.b);
        return dE;
    }

    public PointF n(float f) {
        float fFastCos = 0.0f;
        float fFastSin = 0.0f;
        if (isBuildingTransportFull() && this.b == 0.0f) {
            if (isUnitGenerator()) {
                fFastCos = this.velocityX * f;
                fFastSin = this.velocityY * f;
            } else if (this.rotation != 0.0f) {
                float f2 = this.rotationSpeed;
                if (isUnitConverter()) {
                    f2 = this.targetRotation;
                }
                float buildingHealthBarSize = getBuildingHealthBarSize() * this.rotation * f;
                fFastCos = Utility.fastCos(f2) * buildingHealthBarSize;
                fFastSin = Utility.fastSin(f2) * buildingHealthBarSize;
            }
        }
        bm.a(fFastCos, fFastSin);
        return bm;
    }

    public boolean a(CommandType commandType) {
        return false;
    }

    public void a(AbstractUnitAction abstractUnitAction, boolean z, float f, float f2) {
    }

    public boolean a(AbstractUnitAction abstractUnitAction, float f, float f2) {
        return true;
    }

    public void a(BaseUnit baseUnit, float f, int i) {
        this.turretTurnSpeed = Utility.trim(this.turretTurnSpeed, f);
        if (this.turretTurnSpeed == 0.0f) {
            this.turretTurnSpeed = 5.0f;
            if (isBuilding()) {
                Vector3D vector3DBn = bn();
                Effect effectCreateEffectInternal = GameEngine.getInstance().effectManager.createEffectInternal(vector3DBn.a, vector3DBn.b, this.posZ + vector3DBn.c, EffectType.custom, false, EffectQuality.low);
                if (effectCreateEffectInternal != null) {
                    float angleBetweenPoints = Utility.getAngleBetweenPoints(vector3DBn.a, vector3DBn.b, (float) (baseUnit.posX + (-8.0d) + (Math.random() * 16.0d)), (float) (baseUnit.posY + (-8.0d) + (Math.random() * 16.0d)));
                    effectCreateEffectInternal.P = Utility.fastCos(angleBetweenPoints) * Utility.randomFloatInRange(2.0f, 4.0f);
                    effectCreateEffectInternal.Q = Utility.fastSin(angleBetweenPoints) * Utility.randomFloatInRange(2.0f, 4.0f);
                    effectCreateEffectInternal.ap = 6;
                    effectCreateEffectInternal.V = 20.0f;
                    effectCreateEffectInternal.W = effectCreateEffectInternal.V;
                    effectCreateEffectInternal.r = true;
                    effectCreateEffectInternal.E = 0.8f;
                    effectCreateEffectInternal.G = 0.2f;
                    effectCreateEffectInternal.F = 1.0f;
                }
            }
        }
    }

    public void b(BaseUnit baseUnit, float f, int i) {
        this.turretTurnSpeed = Utility.trim(this.turretTurnSpeed, f);
        if (this.turretTurnSpeed == 0.0f) {
            this.turretTurnSpeed = 5.0f;
            if (isBuilding()) {
                PointF pointFMo191E = mo191E(0);
                Effect effectCreateEffectInternal = GameEngine.getInstance().effectManager.createEffectInternal(baseUnit.posX, baseUnit.posY, baseUnit.posZ, EffectType.custom, false, EffectQuality.low);
                if (effectCreateEffectInternal != null) {
                    float angleBetweenPoints = Utility.getAngleBetweenPoints(baseUnit.posX, baseUnit.posY - baseUnit.posZ, (float) (pointFMo191E.a + (-8.0d) + (Math.random() * 16.0d)), (float) (pointFMo191E.b + (-8.0d) + (Math.random() * 16.0d)));
                    effectCreateEffectInternal.P = Utility.fastCos(angleBetweenPoints) * Utility.randomFloatInRange(2.0f, 4.0f);
                    effectCreateEffectInternal.Q = Utility.fastSin(angleBetweenPoints) * Utility.randomFloatInRange(2.0f, 4.0f);
                    effectCreateEffectInternal.ap = 5;
                    effectCreateEffectInternal.V = 20.0f;
                    effectCreateEffectInternal.W = effectCreateEffectInternal.V;
                    effectCreateEffectInternal.r = true;
                    effectCreateEffectInternal.E = 0.8f;
                    effectCreateEffectInternal.G = 0.2f;
                    effectCreateEffectInternal.F = 1.0f;
                }
            }
        }
    }

    public z a(UnitCommand unitCommand, UnitType unitType, int i, float f, float f2) {
        GameEngine gameEngine = GameEngine.getInstance();
        AbstractUnitAction abstractUnitActionA = a(unitType, i, false);
        if (abstractUnitActionA == null) {
            GameEngine.getScaledValue("Unit '" + r().getUnitTypeDescriptionShort() + "' can not build:" + unitType.getUnitTypeDescriptionShort());
            return bn.a();
        }
        if (!unitCommand.isForceMove) {
            if (abstractUnitActionA.isNotAvailable(this)) {
                GameEngine.getScaledValue("Builder '" + r().getUnitTypeDescriptionShort() + "' tried to build a locked building:" + abstractUnitActionA.getActionIdString());
                return bn.a();
            }
            if (!abstractUnitActionA.canUpgrade(this) && !abstractUnitActionA.isActivated(this)) {
                GameEngine.getScaledValue("Builder '" + r().getUnitTypeDescriptionShort() + "' tried to build a unavailable building:" + abstractUnitActionA.getActionIdString() + " (add isLocked:false to fix)");
                return bn.a();
            }
        }
        if (!unitType.isMobile() && !abstractUnitActionA.isRightClickAction() && this.team.getTeamUnitCountInt() >= this.team.getTeamBuildingCountInt()) {
            if (this.team == gameEngine.playerTeam) {
                gameEngine.gameUI.showMediumPriorityMessage(gameEngine.gameUI.interfaceRenderer.unitCapReachedText);
            }
            return bn.a();
        }
        if (BaseUnit.findTurretPosition(unitType) == null) {
            String unitTypeDescriptionShort = "{build is null}";
            if (unitCommand.buildUnitType != null) {
                unitTypeDescriptionShort = unitCommand.buildUnitType.getUnitTypeDescriptionShort();
            }
            GameEngine.logInfo("Build unit type missing: " + unitTypeDescriptionShort);
            return bn.a();
        }
        BaseUnit baseUnitG = BaseBuilding.g(unitType);
        if (!com.corrodinggames.rts.game.units.custom.d.b.b(unitType.getUnitTypeIcon(), abstractUnitActionA.getDisplayText()) || !com.corrodinggames.rts.game.units.custom.d.b.b(unitType.loadResources(), abstractUnitActionA.getAdditionalCost())) {
            baseUnitG.unitData1 = abstractUnitActionA.getDisplayText();
            baseUnitG.unitData2 = abstractUnitActionA.getAdditionalCost();
        }
        if (abstractUnitActionA instanceof FilteredUnitAction) {
            baseUnitG.unitData1 = null;
            baseUnitG.unitData2 = null;
        }
        baseUnitG.deceleration = 0.0f;
        baseUnitG.movementAngle = 0.0f;
        gameEngine.tileMap.exportTmxToFile((f - baseUnitG.getUnitAIState()) + 1.0f, (f2 - baseUnitG.getUnitAIPathfindStatus()) + 1.0f);
        baseUnitG.posX = gameEngine.tileMap.cursorTileX + baseUnitG.getUnitAIState();
        baseUnitG.posY = gameEngine.tileMap.cursorTileY + baseUnitG.getUnitAIPathfindStatus();
        baseUnitG.f(this.team);
        baseUnitG.getUnitType(this);
        if (i != 1 && (baseUnitG instanceof UnitEntity)) {
            ((UnitEntity) baseUnitG).setFactoryLevel(i);
        }
        baseUnitG.getUnitCategory();
        if (baseUnitG instanceof UnitEntity) {
            UnitEntity unitEntity = (UnitEntity) baseUnitG;
            boolean z = false;
            UnitEntity unitEntity2 = null;
            if (isUnitRepairable()) {
                unitEntity2 = this;
            } else if (!this.isAttacking && !isBuildingLocked()) {
                unitEntity2 = this;
            }
            if (unitEntity.a(unitEntity2, (PlayerTeam) null)) {
                z = true;
            }
            if (!z && !unitEntity.a(true, (PlayerTeam) null)) {
                z = true;
            }
            if (z) {
                baseUnitG.renderUnit();
                z zVarA = bn.a();
                UnitEntity unitEntityBs = ((UnitEntity) baseUnitG).bs();
                zVarA.targetUnit = unitEntityBs;
                zVarA.action = abstractUnitActionA;
                if (unitEntityBs == null) {
                }
                return zVarA;
            }
        }
        com.corrodinggames.rts.game.units.custom.d.b displayText = abstractUnitActionA.getDisplayText();
        if (unitCommand.isForceMove) {
            displayText = com.corrodinggames.rts.game.units.custom.d.b.a;
        }
        if (!displayText.c(this)) {
            baseUnitG.renderUnit();
            z zVarA2 = bn.a();
            this.attackCooldown = gameEngine.lastTick;
            if (this.drawHeight < 1000.0f) {
                zVarA2.isActive = true;
                BuildPreview buildPreviewFindClosestPreview = BuildPreview.findClosestPreview(this.team, baseUnitG.posX, baseUnitG.posY);
                if (buildPreviewFindClosestPreview != null) {
                    buildPreviewFindClosestPreview.showFoundation = true;
                }
            }
            return zVarA2;
        }
        m(baseUnitG);
        if (baseUnitG instanceof UnitEntity) {
            UnitEntity unitEntity3 = (UnitEntity) baseUnitG;
            unitEntity3.br();
            if (baseUnitG.isBuildingLocked()) {
                gameEngine.pathfindingEngine.a(unitEntity3);
            }
        }
        PlayerTeam.c(baseUnitG);
        z zVarA3 = bn.a();
        zVarA3.sourceUnit = baseUnitG;
        zVarA3.action = abstractUnitActionA;
        return zVarA3;
    }

    public boolean a(UnitEntity unitEntity, com.corrodinggames.rts.game.units.custom.b.n nVar) {
        return false;
    }

    public boolean b(UnitEntity unitEntity) {
        return false;
    }

    public void bx() {
        if (this.parentEntity == null) {
            return;
        }
        if (this.parentEntity.isDestroyed) {
        }
        if (!this.parentEntity.b(this)) {
            GameEngine.getScaledValue("Deattach failed, forcing deattach. Child:" + getVelocityX() + " Parent:" + this.parentEntity.getVelocityX());
            this.parentEntity = null;
            this.attachmentData = null;
        }
    }

    public com.corrodinggames.rts.game.units.custom.b.n a(short s) {
        return null;
    }

    public static BaseUnit a(UnitEntity unitEntity, float f, float f2, float f3, AnimationSet animationSet) {
        if (f3 <= 0.0f) {
            return null;
        }
        bo.checkLineOfSight = true;
        bo.includeNonGroundUnits = false;
        bo.nearestUnit = null;
        bo.closestDistanceSq = f3 * f3;
        bo.animationSetFilter = animationSet;
        bo.searchPosX = f;
        bo.searchPosY = f2;
        GameEngine.getInstance().unitSpatialIndex.a(f, f2, f3, unitEntity, 0.0f, bo);
        return bo.nearestUnit;
    }

    /* renamed from: by */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitDisplayConfig() {
        return com.corrodinggames.rts.game.units.custom.d.b.a;
    }

    /* renamed from: bz */
    public com.corrodinggames.rts.gameFramework.utility.m getTransportedUnitsList() {
        return bq;
    }

    /* renamed from: bA */
    public boolean isTransportUnloading() {
        return false;
    }

    /* renamed from: bB */
    public int getLoadedUnitCount() {
        return 0;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bC */
    public void updateUnitMovement() {
        com.corrodinggames.rts.game.units.custom.d.b bVarA;
        com.corrodinggames.rts.game.units.custom.d.b bVarBE = bE();
        com.corrodinggames.rts.game.units.custom.d.b unitConfig = getUnitConfig();
        if (bVarBE == null) {
            bVarA = unitConfig;
        } else if (unitConfig == null) {
            bVarA = bVarBE;
        } else {
            bVarA = com.corrodinggames.rts.game.units.custom.d.b.a(bVarBE, unitConfig);
        }
        if (this.unitCustomData == null && bVarA == null) {
            return;
        }
        if (this.unitCustomData != null && bVarA != null && this.unitCustomData.b(bVarA)) {
            return;
        }
        PlayerTeam.b((BaseUnit) this);
        this.unitCustomData = bVarA;
        PlayerTeam.c(this);
    }

    /* renamed from: bD */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitConfig() {
        return null;
    }

    public com.corrodinggames.rts.game.units.custom.d.b bE() {
        UnitCommand unitCommandAr;
        BaseUnit baseUnitX = X();
        if (baseUnitX != null && (unitCommandAr = ar()) != null) {
            if (unitCommandAr.commandType == UnitCommandType.repair && baseUnitX.deceleration < 1.0f) {
                com.corrodinggames.rts.game.units.custom.d.b bVarG = g(baseUnitX);
                float fA_ = a_(baseUnitX) * 60.0f;
                if (bVarG != null) {
                    return com.corrodinggames.rts.game.units.custom.d.b.a(bVarG, -fA_);
                }
            }
            if (unitCommandAr.commandType != UnitCommandType.reclaim) {
                return null;
            }
            if (baseUnitX.deceleration < 1.0f) {
                com.corrodinggames.rts.game.units.custom.d.b bVarG2 = g(baseUnitX);
                float f = f(baseUnitX) * 60.0f;
                if (bVarG2 != null) {
                    return com.corrodinggames.rts.game.units.custom.d.b.a(bVarG2, f);
                }
                return null;
            }
            if (y(baseUnitX)) {
                float fZ = calculateUnitSpeed(baseUnitX);
                com.corrodinggames.rts.game.units.custom.d.b unitDescription = baseUnitX.getUnitDescription();
                com.corrodinggames.rts.game.units.custom.d.b unitDisplayName = baseUnitX.getUnitDisplayName();
                if (unitDisplayName != null) {
                    unitDescription = unitDisplayName;
                }
                return com.corrodinggames.rts.game.units.custom.d.b.a(unitDescription, (fZ * 60.0f) / baseUnitX.maxHealth);
            }
            return null;
        }
        return null;
    }
}
