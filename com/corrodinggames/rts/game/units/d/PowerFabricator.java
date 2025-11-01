package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.h */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/h.class */
public class PowerFabricator extends FactoryWithQueue {

    /* renamed from: h */
    float powerGenerationTimer;

    /* renamed from: i */
    float animationTimer;

    /* renamed from: j */
    int animationFrame;

    /* renamed from: a */
    static Texture level1Texture = null;

    /* renamed from: b */
    static Texture level2Texture = null;

    /* renamed from: c */
    static Texture level3Texture = null;

    /* renamed from: d */
    static Texture[] level1TeamTextures = new Texture[10];

    /* renamed from: e */
    static Texture[] level2TeamTextures = new Texture[10];

    /* renamed from: f */
    static Texture[] level3TeamTextures = new Texture[10];

    /* renamed from: g */
    static Texture deadTexture = null;

    /* renamed from: k */
    static AbstractUnitAction upgradeToLevel2Action = new PopupQueueAction(102) { // from class: com.corrodinggames.rts.game.units.d.h.1
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return Locale.get("units.fabricator.upgrade.description", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("units.fabricator.upgrade.name", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return UnitTypeEnum.fabricator.getUpgradeCost(2);
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 3.0E-4f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            PowerFabricator powerFabricator = (PowerFabricator) baseUnit;
            if (powerFabricator.buildingAnimationState != 1 || powerFabricator.a(getActionId(), z) > 0) {
                return false;
            }
            return super.drawTooltip(baseUnit, z);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            if (((PowerFabricator) baseUnit).buildingAnimationState != 1) {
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

    /* renamed from: l */
    static AbstractUnitAction upgradeToLevel3Action = new PopupQueueAction(103) { // from class: com.corrodinggames.rts.game.units.d.h.2
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return Locale.get("units.fabricator.upgrade.descriptionT3", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("units.fabricator.upgrade.nameT3", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return UnitTypeEnum.fabricator.getUpgradeCost(3);
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 2.0E-4f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            PowerFabricator powerFabricator = (PowerFabricator) baseUnit;
            if (powerFabricator.buildingAnimationState != 2 || powerFabricator.a(getActionId(), z) > 0) {
                return false;
            }
            return super.drawTooltip(baseUnit, z);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            if (((PowerFabricator) baseUnit).buildingAnimationState != 2) {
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

    /* renamed from: t */
    static ArrayList availableActions = new ArrayList();

    static {
        availableActions.add(upgradeToLevel2Action);
        availableActions.add(upgradeToLevel3Action);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeFloat(this.powerGenerationTimer);
        gameOutputStream.writeBoolean(this.buildingAnimationState == 2);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.powerGenerationTimer = gameInputStream.readFloat();
        boolean z = gameInputStream.readBoolean();
        if (gameInputStream.getProtocolVersion() < 51 && z) {
            setFactoryLevel(2);
        }
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: R */
    public void setBuildingAnimationState(int i) {
        setFactoryLevel(i);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.fabricator;
    }

    /* renamed from: K */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        level1Texture = gameEngine.graphicsEngine2.a(R.drawable.power);
        level2Texture = gameEngine.graphicsEngine2.a(R.drawable.power_t2);
        level3Texture = gameEngine.graphicsEngine2.a(R.drawable.power_t3);
        level1TeamTextures = PlayerTeam.getUnitCountByType(level1Texture);
        level2TeamTextures = PlayerTeam.getUnitCountByType(level2Texture);
        level3TeamTextures = PlayerTeam.getUnitCountByType(level3Texture);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.power_dead);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createExplosion(this.posX, this.posY, this.posZ);
        this.baseTexture = deadTexture;
        S(0);
        this.isAttacking = false;
        gameEngine.soundEngine.playSound(SoundEngine.buildingExplodeSound, 0.8f, this.posX, this.posY);
        gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
        Effect effectCreateSmallExplosion = gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ, -1127220);
        if (effectCreateSmallExplosion != null) {
            effectCreateSmallExplosion.G = 0.15f;
            effectCreateSmallExplosion.F = 1.0f;
            effectCreateSmallExplosion.ar = (short) 2;
            effectCreateSmallExplosion.V = 35.0f;
            effectCreateSmallExplosion.W = effectCreateSmallExplosion.V;
            effectCreateSmallExplosion.U = 0.0f;
            effectCreateSmallExplosion.x = -14492382;
        }
        bo();
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadTexture;
        }
        if (this.team == null) {
            return level1TeamTextures[level1TeamTextures.length - 1];
        }
        if (this.buildingAnimationState == 1) {
            return level1TeamTextures[this.team.getTeamColorIndex()];
        }
        if (this.buildingAnimationState == 2) {
            return level2TeamTextures[this.team.getTeamColorIndex()];
        }
        if (this.buildingAnimationState == 3) {
            return level3TeamTextures[this.team.getTeamColorIndex()];
        }
        GameEngine.logInfo("Unknown tech level:" + this.buildingAnimationState);
        return level1TeamTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    public PowerFabricator(boolean z) {
        super(z);
        this.animationTimer = 0.0f;
        this.animationFrame = 0;
        this.baseTexture = level1Texture;
        a(this.baseTexture, 3);
        this.speed = 25.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 800.0f;
        this.currentHealth = this.maxHealth;
        this.buildingTargetRect.a(-1, -1, 1, 1);
        this.buildingVelocityRect.a(this.buildingTargetRect);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!isAlive() || this.isDestroyed) {
            return;
        }
        this.animationTimer = Utility.trim(this.animationTimer, f);
        if (this.animationTimer == 0.0f) {
            this.animationTimer = 17.0f;
            this.animationFrame++;
            if (this.animationFrame > 5) {
                this.animationFrame = 0;
            }
            if (this.animationFrame <= 2) {
                this.currentAnimationFrame = this.animationFrame;
            } else {
                this.currentAnimationFrame = 5 - this.animationFrame;
            }
        }
        this.powerGenerationTimer += f;
        if (this.powerGenerationTimer > PlayerTeam.teamColorGreen - 0.1f) {
            this.powerGenerationTimer -= PlayerTeam.teamColorGreen;
            this.team.b(getResourceGenerationRate() * (PlayerTeam.teamColorGreen / PlayerTeam.teamColorRed));
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cy */
    public float getResourceGenerationRate() {
        if (this.buildingAnimationState == 1) {
            return 2.0f;
        }
        if (this.buildingAnimationState == 2) {
            return 7.0f;
        }
        return 14.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(Projectile projectile) {
        if (projectile.j.equals(upgradeToLevel2Action.getActionId())) {
            setFactoryLevel(2);
            W();
        }
        if (projectile.j.equals(upgradeToLevel3Action.getActionId())) {
            setFactoryLevel(3);
            W();
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        if (this.buildingAnimationState == 1) {
            return upgradeToLevel2Action.getActionId();
        }
        if (this.buildingAnimationState == 2) {
            return upgradeToLevel3Action.getActionId();
        }
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: V */
    public int getUnitMovementType() {
        return this.buildingAnimationState;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
        PlayerTeam.b((BaseUnit) this);
        if (this.buildingAnimationState > i) {
            this.buildingAnimationState = 1;
            this.maxHealth = 800.0f;
            if (this.currentHealth > this.maxHealth) {
                this.currentHealth = this.maxHealth;
            }
        }
        if (this.buildingAnimationState < 2 && i >= 2) {
            this.maxHealth += 500.0f;
            this.currentHealth += 500.0f;
        }
        if (this.buildingAnimationState < 3 && i >= 3) {
            this.maxHealth += 1300.0f;
            this.currentHealth += 1300.0f;
        }
        this.buildingAnimationState = i;
        PlayerTeam.c(this);
        updateTextures();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return availableActions;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: db */
    public float getUnitAIPathfindError() {
        return super.getUnitAIPathfindError() - 8.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bp */
    public int getUnitUpgradeLevel() {
        return 12;
    }
}
