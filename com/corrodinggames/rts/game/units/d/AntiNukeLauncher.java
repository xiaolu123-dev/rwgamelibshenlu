package com.corrodinggames.rts.game.units.d;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.d.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/c.class */
public class AntiNukeLauncher extends FactoryWithQueue {

    /* renamed from: c */
    boolean isActive;

    /* renamed from: d */
    int antiNukeCount;

    /* renamed from: e */
    float scanTimer;

    /* renamed from: h */
    PointF tempPoint;

    /* renamed from: i */
    Rect drawRect;

    /* renamed from: a */
    static Texture[] teamTextures = new Texture[10];

    /* renamed from: b */
    static Texture deadTexture = null;

    /* renamed from: f */
    static Texture iconTexture = null;

    /* renamed from: g */
    static Texture[] iconTeamTextures = new Texture[10];

    /* renamed from: j */
    static AbstractUnitAction antiNukeCountAction = new AbstractUnitAction(145) { // from class: com.corrodinggames.rts.game.units.d.c.1
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return VariableScope.nullOrMissingString;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.antiNukeCount", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            if (isActive(baseUnit, false) == 0) {
                return false;
            }
            return true;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.none;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.none;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z) {
            return ((AntiNukeLauncher) baseUnit).antiNukeCount;
        }
    };

    /* renamed from: k */
    static AbstractUnitAction buildAntiNukeAction = new PopupQueueAction(144) { // from class: com.corrodinggames.rts.game.units.d.c.2
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return Locale.get("gui.actions.buildAntiNuke.description", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.buildAntiNuke", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 4000;
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 7.0E-4f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            AntiNukeLauncher antiNukeLauncher = (AntiNukeLauncher) baseUnit;
            if (antiNukeLauncher.antiNukeCount + antiNukeLauncher.a(getActionId(), z) >= 12.0f) {
                return false;
            }
            return super.drawTooltip(baseUnit, z);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.queueUnit;
        }
    };

    /* renamed from: l */
    static ArrayList availableActions = new ArrayList();

    static {
        availableActions.add(antiNukeCountAction);
        availableActions.add(buildAntiNukeAction);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeBoolean(this.isActive);
        gameOutputStream.writeInt(this.antiNukeCount);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.isActive = gameInputStream.readBoolean();
        if (gameInputStream.getProtocolVersion() >= 30) {
            this.antiNukeCount = gameInputStream.readInt();
        }
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return iconTeamTextures[this.team.getTeamColorIndex()];
    }

    /* renamed from: b */
    public static void initializeTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.antinuke_launcher_dead);
        Texture textureA = gameEngine.graphicsEngine2.a(R.drawable.antinuke_launcher);
        teamTextures = PlayerTeam.getUnitCountByType(textureA);
        textureA.n();
        iconTexture = gameEngine.graphicsEngine2.a(R.drawable.unit_icon_building_turrent);
        iconTeamTextures = PlayerTeam.getUnitCountByType(iconTexture);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        GameEngine.getInstance();
        this.baseTexture = deadTexture;
        S(0);
        this.isAttacking = false;
        a(UnitSize.verylargeBuilding);
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadTexture;
        }
        return teamTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
    }

    public AntiNukeLauncher(boolean z) {
        super(z);
        this.tempPoint = new PointF();
        this.drawRect = new Rect();
        this.baseTexture = teamTextures[teamTextures.length - 1];
        b(this.baseTexture);
        this.speed = 24.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 2800.0f;
        this.currentHealth = this.maxHealth;
        this.buildingTargetRect.a(-1, -1, 1, 1);
        this.buildingVelocityRect.a(-1, -1, 1, 1);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (isAlive() && !this.isDestroyed && this.antiNukeCount > 0) {
            Projectile projectile = null;
            this.scanTimer = Utility.trim(this.scanTimer, f);
            if (this.scanTimer == 0.0f) {
                this.scanTimer = 15.0f;
                Iterator it = Projectile.a.iterator();
                while (it.hasNext()) {
                    Projectile projectile2 = (Projectile) it.next();
                    if (projectile2.D && projectile2.posZ > 50.0f && Utility.distanceSq(this.posX, this.posY, projectile2.posX, projectile2.posY) < 2200.0f * 2200.0f && Utility.distanceSq(this.posX, this.posY, projectile2.n, projectile2.o) < 1000000.0f && (projectile2.j == null || (!projectile2.j.team.d(this.team) && projectile2.j.team != this.team))) {
                        if (!isProjectileAlreadyTargeted(projectile2)) {
                            projectile = projectile2;
                        }
                    }
                }
            }
            if (projectile != null) {
                launchAntiNuke(projectile);
            }
        }
    }

    /* renamed from: a */
    public boolean isProjectileAlreadyTargeted(Projectile projectile) {
        Object[] objArrA = Projectile.a.a();
        int i = Projectile.a.a;
        for (int i2 = 0; i2 < i; i2++) {
            Projectile projectile2 = (Projectile) objArrA[i2];
            if (projectile2 != projectile && projectile2.q == projectile) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public void launchAntiNuke(Projectile projectile) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.antiNukeCount <= 0) {
            return;
        }
        this.antiNukeCount--;
        PointF pointFMo191E = mo191E(0);
        Projectile projectileA = Projectile.a(this, pointFMo191E.a, pointFMo191E.b);
        projectileA.S(10);
        projectileA.P = (short) 10;
        projectileA.R = (short) 0;
        projectileA.x = 1.0f;
        projectileA.aC = true;
        projectileA.q = projectile;
        projectileA.h = 99999.0f;
        projectileA.t = 0.2f;
        projectileA.r = 6.5f;
        projectileA.ar = Color.a(255, 80, 60, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT);
        projectileA.U = 600.0f;
        projectileA.aH = true;
        projectileA.aM = true;
        projectileA.aQ = true;
        projectileA.C = true;
        projectileA.aI = 80.0f;
        projectileA.aJ = 100.0f;
        projectileA.aL = 2.0f;
        gameEngine.effectManager.createLightEffect(pointFMo191E.a, pointFMo191E.b, this.posZ, -1127220);
        Effect effectCreateSmallExplosionInternal = gameEngine.effectManager.createSmallExplosionInternal(pointFMo191E.a, pointFMo191E.b, 0.0f, -1);
        if (effectCreateSmallExplosionInternal != null) {
            effectCreateSmallExplosionInternal.G = 0.5f;
            effectCreateSmallExplosionInternal.F = 2.1f;
            effectCreateSmallExplosionInternal.ar = (short) 2;
            effectCreateSmallExplosionInternal.V = 90.0f;
            effectCreateSmallExplosionInternal.W = effectCreateSmallExplosionInternal.V;
            effectCreateSmallExplosionInternal.U = 0.0f;
        }
        gameEngine.soundEngine.playSoundAt(SoundEngine.nukeLaunchSound, 0.15f, 1.5f, pointFMo191E.a, pointFMo191E.b);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public PointF mo191E(int i) {
        tempPointF2.a(this.posX, this.posY - 9.0f);
        return tempPointF2;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 1000.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 4.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public boolean isTurret(int i, float f) {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        return super.drawUnit(f);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.AntiNukeLaucher;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bV */
    public float getAcceleration() {
        return super.getAcceleration();
    }

    /* renamed from: M */
    public void addAntiNuke() {
        this.antiNukeCount++;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(Projectile projectile) {
        if (projectile.j.equals(buildAntiNukeAction.getActionId())) {
            addAntiNuke();
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        if (this.antiNukeCount < 4) {
            return buildAntiNukeAction.getActionId();
        }
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ck */
    public boolean isUnitEnergyCost() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return availableActions;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
        super.damageHeavyTank(f);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: O */
    public void onQueueComplete() {
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cb */
    public void scanForNukes() {
        y.a((BaseUnit) this, 990.0f, false, true);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public boolean searchForEnemyTargets(GameEngine gameEngine) {
        if (this.isSelected) {
            return true;
        }
        return super.searchForEnemyTargets(gameEngine);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public float setTarget(BaseUnit baseUnit, float f, Projectile projectile) {
        if (f > 2600.0f) {
            f = 2600.0f;
        }
        return super.setTarget(baseUnit, f, projectile);
    }
}
