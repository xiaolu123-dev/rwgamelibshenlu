package com.corrodinggames.rts.game.units.d.a;

import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.game.units.d.FactoryWithQueue;
import com.corrodinggames.rts.game.units.d.Projectile;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.a.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/a/b.class */
public class TurretFactory extends FactoryWithQueue {

    /* renamed from: j */
    boolean isUpgraded;

    /* renamed from: k */
    int turretType;

    /* renamed from: l */
    TurretImplementation turretImplementation;

    /* renamed from: H */
    boolean isAnimating;

    /* renamed from: I */
    float animationTargetAngle;

    /* renamed from: J */
    float animationTimer;

    /* renamed from: K */
    boolean animationDirection;

    /* renamed from: dK */
    Rect drawRect;

    /* renamed from: g */
    static Texture baseTexture = null;

    /* renamed from: a */
    private static Texture turretTopL1Texture = null;

    /* renamed from: b */
    private static Texture turretTopL2Texture = null;

    /* renamed from: c */
    private static Texture turretTopL3Texture = null;

    /* renamed from: d */
    private static Texture turretTopArtilleryTexture = null;

    /* renamed from: e */
    private static Texture turretTopFlameTexture = null;

    /* renamed from: h */
    static Texture[] teamTextures = new Texture[10];

    /* renamed from: i */
    static Texture deadTexture = null;

    /* renamed from: t */
    static String GUN_TURRET_TYPE = "gun";

    /* renamed from: u */
    static String GUN_TURRET_T2_TYPE = "gunT2";

    /* renamed from: v */
    static String GUN_TURRET_T3_TYPE = "gunT3";

    /* renamed from: w */
    static String ARTILLERY_TURRET_TYPE = "artillery";

    /* renamed from: x */
    static String FLAMETHROWER_TURRET_TYPE = "flamethrower";

    /* renamed from: C */
    static String AA_TURRET_T1_TYPE = "aa_t1";

    /* renamed from: D */
    static String AA_TURRET_T2_TYPE = "aa_t2";

    /* renamed from: E */
    static String AA_FLAK_TURRET_TYPE = "aa_flak";

    /* renamed from: F */
    static Texture iconTexture = null;

    /* renamed from: G */
    static Texture[] teamIconTextures = new Texture[10];

    /* renamed from: dL */
    public static AbstractUnitAction upgradeToT2Action = new PopupQueueAction(101) { // from class: com.corrodinggames.rts.game.units.d.a.b.1
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "-Increases HP, attack damage, and range";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.upgradeToGunT2", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 1000;
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 0.001f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            TurretFactory turretFactory = (TurretFactory) baseUnit;
            if (turretFactory.getTurretTechLevel() != 1 || turretFactory.a(AbstractUnitAction.NONE_ACTION_ID, z) > 0) {
                return false;
            }
            return super.drawTooltip(baseUnit, z);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            if (((TurretFactory) baseUnit).getTurretTechLevel() != 1) {
                return false;
            }
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.upgrade;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public void onConfirmed(BaseUnit baseUnit) {
            TurretFactory turretFactory = (TurretFactory) baseUnit;
            turretFactory.setTurretTypeInternal(TurretFactory.GUN_TURRET_T2_TYPE);
            turretFactory.W();
        }
    };

    /* renamed from: dM */
    public static AbstractUnitAction upgradeToT3Action = new PopupQueueAction(104) { // from class: com.corrodinggames.rts.game.units.d.a.b.2
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "-Extra attack damage, and range.\n-Large amount of HP\n-Self repair";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.upgradeToGunT3", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 11000;
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 3.0E-4f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            if (((TurretFactory) baseUnit).a(AbstractUnitAction.NONE_ACTION_ID, z) > 0) {
                return false;
            }
            return super.drawTooltip(baseUnit, z);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            if (!(((TurretFactory) baseUnit).turretImplementation instanceof GunTurretT2)) {
                return false;
            }
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.upgrade;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public void onConfirmed(BaseUnit baseUnit) {
            TurretFactory turretFactory = (TurretFactory) baseUnit;
            turretFactory.setTurretTypeInternal(TurretFactory.GUN_TURRET_T3_TYPE);
            turretFactory.W();
        }
    };

    /* renamed from: dN */
    public static AbstractUnitAction upgradeToArtilleryAction = new PopupQueueAction(102) { // from class: com.corrodinggames.rts.game.units.d.a.b.3
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "-Large increase in range";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.upgradeToArtillery", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 1600;
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 4.0E-4f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            TurretFactory turretFactory = (TurretFactory) baseUnit;
            if (turretFactory.getTurretTechLevel() != 1 || turretFactory.a(AbstractUnitAction.NONE_ACTION_ID, z) > 0) {
                return false;
            }
            return super.drawTooltip(baseUnit, z);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            if (((TurretFactory) baseUnit).getTurretTechLevel() != 1) {
                return false;
            }
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.upgrade;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public void onConfirmed(BaseUnit baseUnit) {
            TurretFactory turretFactory = (TurretFactory) baseUnit;
            turretFactory.setTurretTypeInternal(TurretFactory.ARTILLERY_TURRET_TYPE);
            turretFactory.W();
        }
    };

    /* renamed from: dO */
    public static AbstractUnitAction upgradeToFlamethrowerAction = new PopupQueueAction(103) { // from class: com.corrodinggames.rts.game.units.d.a.b.4
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "-Short range area affect\n-Adds self-repair";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.upgradeToFlamethrower", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 700;
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 0.002f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            TurretFactory turretFactory = (TurretFactory) baseUnit;
            if (turretFactory.getTurretTechLevel() != 1 || turretFactory.a(AbstractUnitAction.NONE_ACTION_ID, z) > 0) {
                return false;
            }
            return super.drawTooltip(baseUnit, z);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            if (((TurretFactory) baseUnit).getTurretTechLevel() != 1) {
                return false;
            }
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.upgrade;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public void onConfirmed(BaseUnit baseUnit) {
            TurretFactory turretFactory = (TurretFactory) baseUnit;
            turretFactory.setTurretTypeInternal(TurretFactory.FLAMETHROWER_TURRET_TYPE);
            turretFactory.W();
        }
    };

    /* renamed from: dP */
    static ArrayList upgradeActions = new ArrayList();

    static {
        upgradeActions.add(upgradeToT2Action);
        upgradeActions.add(upgradeToT3Action);
        upgradeActions.add(upgradeToArtilleryAction);
        upgradeActions.add(upgradeToFlamethrowerAction);
    }

    /* renamed from: M */
    public int getTurretTechLevel() {
        return this.turretImplementation.getTechLevel();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: H */
    public float getTurretHeight(int i) {
        return this.turretImplementation.getTurretOffset(i);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a_ */
    public void setTurretType(String str) {
        setTurretTypeInternal(str);
    }

    /* renamed from: b */
    public void setTurretTypeInternal(String str) {
        if (!this.turretImplementation.isSameType(str)) {
            TurretImplementation turretImplementation = this.turretImplementation;
            this.turretImplementation = createTurretImplementation(str);
            this.turretImplementation.copyFrom(turretImplementation);
        }
    }

    /* renamed from: c */
    public TurretImplementation createTurretImplementation(String str) {
        if (str.equals(GUN_TURRET_TYPE)) {
            return new GunTurret(this);
        }
        if (str.equals(GUN_TURRET_T2_TYPE)) {
            return new GunTurretT2(this);
        }
        if (str.equals(GUN_TURRET_T3_TYPE)) {
            return new GunTurretT3(this);
        }
        if (str.equals(ARTILLERY_TURRET_TYPE)) {
            return new ArtilleryTurret(this);
        }
        if (str.equals(FLAMETHROWER_TURRET_TYPE)) {
            return new FlamethrowerTurret(this);
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeBoolean(this.isUpgraded);
        gameOutputStream.writeBoolean(this.turretType == 1);
        gameOutputStream.writeStringUTF(this.turretImplementation.getTurretType());
        gameOutputStream.writeInt(this.turretType);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        boolean z = gameInputStream.readBoolean();
        if (z) {
            setFactoryLevel(2);
        }
        if (gameInputStream.getProtocolVersion() >= 27) {
            this.turretType = gameInputStream.readBoolean() ? 1 : 0;
        }
        if (gameInputStream.getProtocolVersion() >= 35) {
            String utf = gameInputStream.readUTF();
            if (!this.turretImplementation.isSameType(utf)) {
                setTurretTypeInternal(utf);
            }
            this.turretType = gameInputStream.readInt();
        } else if (z && !(this instanceof AntiAirTurret)) {
            setTurretTypeInternal(GUN_TURRET_T2_TYPE);
        }
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return teamIconTextures[this.team.getTeamColorIndex()];
    }

    /* renamed from: dB */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        baseTexture = gameEngine.graphicsEngine2.a(R.drawable.turret_base);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.turret_base_dead);
        turretTopL1Texture = gameEngine.graphicsEngine2.a(R.drawable.turret_top);
        turretTopL2Texture = gameEngine.graphicsEngine2.a(R.drawable.turret_top_l2);
        turretTopL3Texture = gameEngine.graphicsEngine2.a(R.drawable.turret_top_l3);
        turretTopArtilleryTexture = gameEngine.graphicsEngine2.a(R.drawable.turret_top_artillery);
        turretTopFlameTexture = gameEngine.graphicsEngine2.a(R.drawable.turret_top_flame);
        teamTextures = PlayerTeam.getUnitCountByType(baseTexture);
        iconTexture = gameEngine.graphicsEngine2.a(R.drawable.unit_icon_building_turrent);
        teamIconTextures = PlayerTeam.getUnitCountByType(iconTexture);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        this.baseTexture = deadTexture;
        S(0);
        this.isAttacking = false;
        a(UnitSize.large);
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadTexture;
        }
        if (this.team == null) {
            return teamTextures[teamTextures.length - 1];
        }
        return teamTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return this.turretImplementation.getTurretTopTexture(i);
    }

    public TurretFactory(boolean z) {
        super(z);
        this.turretImplementation = new GunTurret(this);
        this.isAnimating = true;
        this.drawRect = new Rect();
        T(35);
        U(42);
        this.speed = 16.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 700.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = baseTexture;
        this.movementLevels[0].targetX = Utility.readStreamToString(this, -180, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT);
        this.buildingTargetRect.a(0, 0, 1, 1);
        this.buildingVelocityRect.a(0, 0, 1, 1);
    }

    /* renamed from: s */
    public void updateTurretRotation(float f) {
        if (this.movementLevels[0].a()) {
            if (this.isAnimating) {
                this.animationTargetAngle = this.movementLevels[0].targetX;
                this.isAnimating = false;
                this.animationTimer = Utility.readStreamToString(this, 0, 120);
            }
            this.animationTimer += f;
            if (this.animationTimer > 450.0f) {
                this.animationTimer = Utility.readStreamToString(this, 0, 30);
                this.animationDirection = !this.animationDirection;
            }
            if (this.animationTimer < 120.0f) {
                if (this.animationDirection) {
                    a(f * 0.3f, this.animationTargetAngle - 20.0f, 0);
                    return;
                } else {
                    a(f * 0.3f, this.animationTargetAngle + 20.0f, 0);
                    return;
                }
            }
            return;
        }
        this.isAnimating = true;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (isAlive()) {
            this.turretImplementation.update(f);
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        this.turretImplementation.fireProjectile(baseUnit, i);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return this.turretImplementation.getAttackRange();
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return this.turretImplementation.getAttackDelay(i);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return this.turretImplementation.getTurretRestingRotationSpeed(i);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: w */
    public float getTurretTurnSpeed(int i) {
        return this.turretImplementation.getTurretTurnSpeed(i);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public boolean isTurret(int i, float f) {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        if (!super.drawUnit(f)) {
            return false;
        }
        if (!this.isDestroyed) {
            drawTurret();
            return true;
        }
        return true;
    }

    /* renamed from: dC */
    void drawTurret() {
        GameEngine gameEngine = GameEngine.getInstance();
        Texture heavyTankTurretTexture = getHeavyTankTurretTexture(0);
        PointF pointFCanTransportUnitType = canTransportUnitType(0);
        gameEngine.graphicsEngine2.a(heavyTankTurretTexture, pointFCanTransportUnitType.a - GameEngine.getInstance().mapHeight, pointFCanTransportUnitType.b - GameEngine.getInstance().worldWidth, this.movementLevels[0].targetX, getBuildingPaint());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.turret;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: af */
    public boolean isHeavyTankAggressive() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return this.turretImplementation.getTurretHeight(i);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: M */
    public void setAttackSpeed(int i) {
        if (getHeavyTankAttackDamage(i) < 10.0f) {
            return;
        }
        super.setAttackSpeed(i);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(Projectile projectile) {
        AbstractUnitAction abstractUnitActionA = validateActionId(projectile.j);
        if (abstractUnitActionA != null) {
            abstractUnitActionA.onConfirmed(this);
        } else {
            NetworkEngine.a("specialAction=null on completeQueueItem(turret) for item.uIndex:" + projectile.j + " id:" + this.objectId, true);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        if (getTurretTechLevel() == 1) {
            return upgradeToT2Action.getActionId();
        }
        if (this.turretImplementation instanceof GunTurretT2) {
            return upgradeToT3Action.getActionId();
        }
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void clearAndAddAction(ArrayList arrayList) {
        arrayList.clear();
        if (getTurretTechLevel() == 1) {
            arrayList.add(upgradeToArtilleryAction.getActionId());
            arrayList.add(upgradeToFlamethrowerAction.getActionId());
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
        if (i == 1) {
            this.isUpgraded = false;
        } else if (i == 2 && !this.isUpgraded) {
            this.isUpgraded = true;
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public PointF mo191E(int i) {
        return this.turretImplementation.getTurretType(i);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bV */
    public float getAcceleration() {
        if (this.movementLevels[0].rotation > 0.0f && this.turretImplementation.isSameType(ARTILLERY_TURRET_TYPE)) {
            return 1.0f - (this.movementLevels[0].rotation / getHeavyTankAttackDamage(0));
        }
        return super.getAcceleration();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: G */
    public PointF canTransportUnitType(int i) {
        tempPointF3.a(super.canTransportUnitType(i));
        tempPointF3.b(0.0f, -5.0f);
        return tempPointF3;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return upgradeActions;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
        y.a(this, getHeavyTankMovementSpeed());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cZ */
    public float getUnitAIState() {
        return GameEngine.getInstance().tileMap.tileWorldSizeX;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: da */
    public float getUnitAIPathfindStatus() {
        return GameEngine.getInstance().tileMap.tileWorldSizeY;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: db */
    public float getUnitAIPathfindError() {
        return super.getUnitAIPathfindError() - 8.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cL */
    public int getAttackingState() {
        return this.turretImplementation.getBuildCost();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: q */
    public float getHeavyTankProjectileSpeed(int i) {
        return this.turretImplementation.getAttackDamage(i);
    }
}
