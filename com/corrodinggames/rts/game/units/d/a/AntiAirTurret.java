package com.corrodinggames.rts.game.units.d.a;

import android.graphics.Color;
import android.graphics.PointF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.a.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/a/a.class */
public class AntiAirTurret extends TurretFactory {

    /* renamed from: a */
    static Texture level1Texture = null;

    /* renamed from: b */
    static Texture level2Texture = null;

    /* renamed from: c */
    static Texture unitIconTexture = null;

    /* renamed from: d */
    static Texture[] teamIconTextures = new Texture[10];

    /* renamed from: e */
    public static AbstractUnitAction upgradeToLevel2Action = new PopupQueueAction(102) { // from class: com.corrodinggames.rts.game.units.d.a.a.1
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
            return "Upgrade";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 1200;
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
            if (turretFactory.isUpgraded || turretFactory.a(getActionId(), z) > 0) {
                return false;
            }
            return super.drawTooltip(baseUnit, z);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            if (((TurretFactory) baseUnit).isUpgraded) {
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
    };

    /* renamed from: f */
    static ArrayList availableActions = new ArrayList();

    static {
        availableActions.add(upgradeToLevel2Action);
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return teamIconTextures[this.team.getTeamColorIndex()];
    }

    /* renamed from: b */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        level1Texture = gameEngine.graphicsEngine2.a(R.drawable.anti_air_top);
        level2Texture = gameEngine.graphicsEngine2.a(R.drawable.anti_air_top_l2);
        unitIconTexture = gameEngine.graphicsEngine2.a(R.drawable.unit_icon_building_air_turrent);
        teamIconTextures = PlayerTeam.getUnitCountByType(unitIconTexture);
    }

    public AntiAirTurret(boolean z) {
        super(z);
        this.maxHealth = 800.0f;
        this.currentHealth = this.maxHealth;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        if (!this.isUpgraded) {
            return 250.0f;
        }
        return 320.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        if (!this.isUpgraded) {
            return 80.0f;
        }
        return 70.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: e */
    public float getMuzzlePoint(int i) {
        if (!this.isUpgraded) {
            return super.getMuzzlePoint(i);
        }
        if (i == 2) {
            return 25.0f;
        }
        return super.getMuzzlePoint(i);
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public PointF mo191E(int i) {
        if (!this.isUpgraded || i == 0) {
            return super.mo191E(i);
        }
        float f = spawnUnitFromTransport() ? this.rotationSpeed : this.movementLevels[i].targetX;
        PointF pointFG = canTransportUnitType(i);
        float f2 = f + (i == 1 ? -30.0f : 30.0f);
        tempPointF2.a(pointFG.a + (Utility.fastCos(f2) * 10.0f), pointFG.b + (Utility.fastSin(f2) * 10.0f));
        return tempPointF2;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFMo191E = mo191E(i);
        Projectile projectileA = Projectile.a(this, pointFMo191E.a, pointFMo191E.b);
        PointF pointFK = getShadowTexture(i);
        projectileA.K = pointFK.a;
        projectileA.L = pointFK.b;
        projectileA.t = 0.3f;
        projectileA.r = 6.0f;
        if (!this.isUpgraded) {
            projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 50);
            projectileA.U = 60.0f;
            projectileA.h = 220.0f;
        } else {
            projectileA.ar = Color.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 50, 50);
            projectileA.U = 60.0f;
            projectileA.h = 250.0f;
            projectileA.t = 0.5f;
            projectileA.r = 7.0f;
        }
        projectileA.P = (short) 4;
        projectileA.x = 1.0f;
        projectileA.l = baseUnit;
        projectileA.aH = false;
        projectileA.aI = 0.0f;
        projectileA.aJ = 0.0f;
        projectileA.aM = true;
        projectileA.aQ = true;
        projectileA.aG = true;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.soundEngine.playSoundAt(SoundEngine.missileFireSound, 0.3f, 1.0f + Utility.randomFloatInRange(-0.07f, 0.07f), pointFMo191E.a, pointFMo191E.b);
        gameEngine.effectManager.createLightEffect(projectileA, -1118720);
        gameEngine.effectManager.createLightEffect(pointFMo191E.a, pointFMo191E.b, this.posZ, -1127220);
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K */
    public UnitTypeEnum r() {
        if (this.isUpgraded) {
            return UnitTypeEnum.antiAirTurretT2;
        }
        return UnitTypeEnum.antiAirTurret;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        if (!this.isUpgraded) {
            return level1Texture;
        }
        return level2Texture;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: af */
    public boolean isHeavyTankAggressive() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: ag */
    public boolean isStealth() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory
    /* renamed from: s */
    public void updateTurretRotation(float f) {
        if (this.movementLevels[0].a()) {
            this.movementLevels[0].targetX += getHeavyTankAttackRange(0) * f * 0.1f;
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 9.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 6.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: B */
    public float getHeavyTankSoundPitch() {
        return 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: u */
    public boolean canAttack(int i) {
        if (!this.isUpgraded) {
            return super.canAttack(i);
        }
        if (i == 0) {
            return false;
        }
        return super.canAttack(i);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: v */
    public int getTurretIndex(int i) {
        if (!this.isUpgraded) {
            return -1;
        }
        if (i == 1 || i == 2) {
            return 0;
        }
        return -1;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bl */
    public int getTechLevel() {
        return 3;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: r */
    public boolean canAttackWeapon(int i) {
        if (!this.isUpgraded && i > 1) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(com.corrodinggames.rts.game.units.d.Projectile projectile) {
        if (projectile.j.equals(upgradeToLevel2Action.getActionId())) {
            setFactoryLevel(2);
            W();
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        if (!this.isUpgraded) {
            return upgradeToLevel2Action.getActionId();
        }
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void clearAndAddAction(ArrayList arrayList) {
        arrayList.clear();
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
        if (i == 1) {
            this.isUpgraded = false;
        } else if (i == 2 && !this.isUpgraded) {
            this.isUpgraded = true;
            this.maxHealth += 600.0f;
            this.currentHealth += 600.0f;
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.a.TurretFactory, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return availableActions;
    }
}
