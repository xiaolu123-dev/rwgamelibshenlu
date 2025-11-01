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
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.q */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/q.class */
public class NukeLauncher extends FactoryWithQueue {

    /* renamed from: c */
    int nukeCount;

    /* renamed from: f */
    PointF tempPoint;

    /* renamed from: g */
    Rect drawRect;

    /* renamed from: a */
    static Texture[] teamTextures = new Texture[10];

    /* renamed from: b */
    static Texture deadTexture = null;

    /* renamed from: d */
    static Texture iconTexture = null;

    /* renamed from: e */
    static Texture[] teamIconTextures = new Texture[10];

    /* renamed from: h */
    static AbstractUnitAction launchNukeAction = new AbstractUnitAction(142) { // from class: com.corrodinggames.rts.game.units.d.q.1
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return Locale.get("gui.actions.launchNuke", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.launchNuke", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 0;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z) {
            return ((NukeLauncher) baseUnit).nukeCount;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public UnitTypeEnum getUnitType() {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        public ActionType e() {
            return ActionType.targetGround;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: f */
        public ActionDisplayType isAlsoSelected() {
            return ActionDisplayType.action;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            return ((NukeLauncher) baseUnit).nukeCount > 0;
        }
    };

    /* renamed from: i */
    static AbstractUnitAction buildNukeAction = new PopupQueueAction(143) { // from class: com.corrodinggames.rts.game.units.d.q.2
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return Locale.get("gui.actions.buildNuke.description", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.buildNuke", new Object[0]);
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
            NukeLauncher nukeLauncher = (NukeLauncher) baseUnit;
            if (nukeLauncher.nukeCount + nukeLauncher.a(getActionId(), z) >= 4.0f) {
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

    /* renamed from: j */
    static ArrayList availableActions = new ArrayList();

    static {
        availableActions.add(launchNukeAction);
        availableActions.add(buildNukeAction);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeInt(this.nukeCount);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.nukeCount = gameInputStream.readInt();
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

    public static void b() {
        GameEngine gameEngine = GameEngine.getInstance();
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.nuke_launcher_dead);
        Texture textureA = gameEngine.graphicsEngine2.a(R.drawable.nuke_launcher);
        teamTextures = PlayerTeam.getUnitCountByType(textureA);
        textureA.n();
        iconTexture = gameEngine.graphicsEngine2.a(R.drawable.unit_icon_building);
        teamIconTextures = PlayerTeam.getUnitCountByType(iconTexture);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bp */
    public int getUnitUpgradeLevel() {
        return 20;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.baseTexture = deadTexture;
        S(0);
        this.isAttacking = false;
        a(UnitSize.verylargeBuilding);
        float f = this.posX;
        float f2 = this.posY;
        gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
        Effect effectCreateLightEffect = gameEngine.effectManager.createLightEffect(f, f2, this.posZ, Color.a(255, 255, 255, 255));
        if (effectCreateLightEffect != null) {
            effectCreateLightEffect.G = 8.0f;
            effectCreateLightEffect.F = 5.0f;
            effectCreateLightEffect.E = 0.9f;
            effectCreateLightEffect.V = 20.0f;
            effectCreateLightEffect.W = effectCreateLightEffect.V;
            effectCreateLightEffect.r = true;
        }
        gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
        Effect effectCreateSmallExplosion = gameEngine.effectManager.createSmallExplosion(f, f2, 0.0f, -1127220);
        if (effectCreateSmallExplosion != null) {
            effectCreateSmallExplosion.G = 0.2f;
            effectCreateSmallExplosion.F = 2.0f;
            effectCreateSmallExplosion.ar = (short) 2;
            effectCreateSmallExplosion.V = 45.0f;
            effectCreateSmallExplosion.W = effectCreateSmallExplosion.V;
            effectCreateSmallExplosion.U = 0.0f;
        }
        gameEngine.effectManager.createExplosionWithVelocity(this.posX, this.posY, this.posZ, 40.0f, 120.0f);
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

    public NukeLauncher(boolean z) {
        super(z);
        this.tempPoint = new PointF();
        this.drawRect = new Rect();
        this.baseTexture = teamTextures[teamTextures.length - 1];
        b(this.baseTexture);
        this.speed = 40.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 1500.0f;
        this.currentHealth = this.maxHealth;
        this.buildingTargetRect.a(-2, -1, 2, 1);
        this.buildingVelocityRect.a(-2, -1, 2, 2);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!isAlive() || this.isDestroyed) {
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public PointF mo191E(int i) {
        tempPointF2.a(this.posX, this.posY - 3.0f);
        return tempPointF2;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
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
        return UnitTypeEnum.NukeLaucher;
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

    public void a(float f, float f2) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.nukeCount <= 0) {
            return;
        }
        if (Utility.distanceSq(this.posX, this.posY, f, f2) < 202500.0f) {
            if (this.team == gameEngine.playerTeam) {
                gameEngine.gameUI.showMediumPriorityMessage("Nuke target too close");
                return;
            }
            return;
        }
        this.nukeCount--;
        PointF pointFMo191E = mo191E(0);
        a(this, pointFMo191E.a, pointFMo191E.b, f, f2).i = 5.0f;
        Effect effectCreateLightEffect = gameEngine.effectManager.createLightEffect(pointFMo191E.a, pointFMo191E.b, this.posZ, -1127220);
        if (effectCreateLightEffect != null) {
            effectCreateLightEffect.U = 5.0f;
            effectCreateLightEffect.G = 2.1f;
            effectCreateLightEffect.F = 2.1f;
            effectCreateLightEffect.ar = (short) 2;
            effectCreateLightEffect.s = true;
            effectCreateLightEffect.t = 70.0f;
            effectCreateLightEffect.V = 370.0f;
            effectCreateLightEffect.W = effectCreateLightEffect.V;
            effectCreateLightEffect.E = 1.0f;
        }
        Effect effectCreateSmallExplosionInternal = gameEngine.effectManager.createSmallExplosionInternal(pointFMo191E.a, pointFMo191E.b, 0.0f, -1);
        if (effectCreateSmallExplosionInternal != null) {
            effectCreateSmallExplosionInternal.G = 1.0f;
            effectCreateSmallExplosionInternal.F = 3.1f;
            effectCreateSmallExplosionInternal.ar = (short) 2;
            effectCreateSmallExplosionInternal.V = 170.0f;
            effectCreateSmallExplosionInternal.W = effectCreateSmallExplosionInternal.V;
            effectCreateSmallExplosionInternal.U = 5.0f + 20.0f;
        }
        gameEngine.soundEngine.playSoundAt(SoundEngine.nukeLaunchSound, 0.27f, 0.8f, pointFMo191E.a, pointFMo191E.b);
    }

    public static Projectile a(BaseUnit baseUnit, float f, float f2, float f3, float f4) {
        Projectile projectileA = Projectile.a(baseUnit, f, f2);
        projectileA.S(10);
        projectileA.P = (short) 0;
        projectileA.Q = (short) 1;
        projectileA.R = (short) 1;
        projectileA.x = 1.0f;
        projectileA.aC = true;
        projectileA.m = true;
        projectileA.n = f3;
        projectileA.o = f4;
        projectileA.h = 99999.0f;
        projectileA.t = 0.1f;
        projectileA.r = 2.7f;
        projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_PAIRING, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_PAIRING, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_PAIRING);
        projectileA.U = 300.0f;
        projectileA.aH = true;
        projectileA.aM = true;
        projectileA.aQ = true;
        projectileA.C = true;
        projectileA.D = true;
        projectileA.aI = 80.0f;
        projectileA.aJ = 100.0f;
        projectileA.aL = 1.1f;
        projectileA.Y = 5400.0f;
        projectileA.Z = 250.0f;
        projectileA.ad = true;
        projectileA.ae = false;
        projectileA.ao = true;
        projectileA.W = 75.0f;
        projectileA.X = projectileA.W;
        projectileA.aY = true;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
        Effect effectCreateLightEffect = gameEngine.effectManager.createLightEffect(projectileA, -1118720);
        if (effectCreateLightEffect != null) {
            effectCreateLightEffect.V = 1300.0f;
            effectCreateLightEffect.W = effectCreateLightEffect.V;
            effectCreateLightEffect.E = 0.2f;
            effectCreateLightEffect.G = 1.0f;
        }
        return projectileA;
    }

    /* renamed from: M */
    public void initializeTextures() {
        this.nukeCount++;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(Projectile projectile) {
        if (projectile.j.equals(buildNukeAction.getActionId())) {
            initializeTextures();
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void a(AbstractUnitAction abstractUnitAction, boolean z, PointF pointF, BaseUnit baseUnit) {
        if (z) {
            return;
        }
        if (abstractUnitAction == launchNukeAction) {
            if (pointF == null) {
                NetworkEngine.g("action:" + launchNukeAction.getActionId() + " needs point but it is missing");
                return;
            } else {
                a(pointF.a, pointF.b);
                return;
            }
        }
        super.a(abstractUnitAction, z, pointF, baseUnit);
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
        y.b((BaseUnit) this, 450.0f, false);
    }
}
