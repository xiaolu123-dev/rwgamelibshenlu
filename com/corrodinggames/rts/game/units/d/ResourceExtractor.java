package com.corrodinggames.rts.game.units.d;

import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.map.MapTile;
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
import com.corrodinggames.rts.gameFramework.d.EffectEmitter;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/g.class */
public class ResourceExtractor extends FactoryWithQueue {

    /* renamed from: a */
    float resourceGenerationTimer;

    /* renamed from: b */
    int extractorLevel;

    /* renamed from: c */
    float animationTimer;

    /* renamed from: d */
    int animationFrame;
    Rect j;
    Rect k;

    /* renamed from: w */
    static ArrayList level2Actions;

    /* renamed from: x */
    static ArrayList level3Actions;

    /* renamed from: e */
    static Texture[] level1Textures = new Texture[10];

    /* renamed from: f */
    static Texture[] level2Textures = new Texture[10];

    /* renamed from: g */
    static Texture[] level3Textures = new Texture[10];

    /* renamed from: h */
    static Texture backgroundTexture = null;

    /* renamed from: i */
    static Texture deadTexture = null;
    public static int l = 0;

    /* renamed from: t */
    static AbstractUnitAction upgradeToLevel2Action = new PopupQueueAction(102) { // from class: com.corrodinggames.rts.game.units.d.g.1
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return Locale.get("units.extractor.upgrade.description", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.upgradeT2", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return UnitTypeEnum.extractor.getUpgradeCost(2);
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 6.0E-4f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            ResourceExtractor resourceExtractor = (ResourceExtractor) baseUnit;
            if (resourceExtractor.extractorLevel != 1 || resourceExtractor.a(getActionId(), z) > 0) {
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
            return ActionDisplayType.upgrade;
        }
    };

    /* renamed from: u */
    static AbstractUnitAction upgradeToLevel3Action = new PopupQueueAction(103) { // from class: com.corrodinggames.rts.game.units.d.g.2
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return Locale.get("units.extractor.upgrade.descriptionT3", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.upgradeT3", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return UnitTypeEnum.extractor.getUpgradeCost(3);
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 3.0E-4f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            ResourceExtractor resourceExtractor = (ResourceExtractor) baseUnit;
            if (resourceExtractor.extractorLevel != 2 || resourceExtractor.a(getActionId(), z) > 0) {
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
            return ActionDisplayType.upgrade;
        }
    };

    /* renamed from: v */
    static ArrayList level1Actions = new ArrayList();

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeFloat(this.resourceGenerationTimer);
        gameOutputStream.writeBoolean(this.extractorLevel > 1);
        gameOutputStream.writeInt(this.extractorLevel);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.resourceGenerationTimer = gameInputStream.readFloat();
        int i = 1;
        if (gameInputStream.readBoolean()) {
            i = 2;
        }
        if (gameInputStream.getProtocolVersion() >= 31) {
            i = gameInputStream.readInt();
        }
        if (i != 1) {
            setFactoryLevel(i);
        }
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.extractor;
    }

    static {
        level1Actions.add(upgradeToLevel2Action);
        level2Actions = new ArrayList();
        level2Actions.add(upgradeToLevel3Action);
        level3Actions = new ArrayList();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public boolean canBePlacedAt(PlayerTeam playerTeam) {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.tileMap.setCursorTileIndexFromWorldPoint(this.posX, this.posY);
        MapTile pathingOverrideTileAt = gameEngine.tileMap.getPathingOverrideTileAt(gameEngine.tileMap.cursorTileX, gameEngine.tileMap.cursorTileY);
        if (pathingOverrideTileAt == null || !pathingOverrideTileAt.isResourcePool) {
            return false;
        }
        return super.canBePlacedAt(playerTeam);
    }

    /* renamed from: K */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        Texture textureA = gameEngine.graphicsEngine2.a(R.drawable.extractor);
        Texture textureA2 = gameEngine.graphicsEngine2.a(R.drawable.extractor_t2);
        Texture textureA3 = gameEngine.graphicsEngine2.a(R.drawable.extractor_t3);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.extractor_dead);
        level1Textures = PlayerTeam.getUnitCountByType(textureA);
        level2Textures = PlayerTeam.getUnitCountByType(textureA2);
        level3Textures = PlayerTeam.getUnitCountByType(textureA3);
        textureA.n();
        textureA2.n();
        textureA3.n();
        backgroundTexture = gameEngine.graphicsEngine2.a(R.drawable.extractor_back);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createExplosion(this.posX, this.posY, this.posZ);
        this.baseTexture = deadTexture;
        this.overlayTexture = null;
        S(0);
        this.isAttacking = false;
        gameEngine.soundEngine.playSound(SoundEngine.buildingExplodeSound, 0.8f, this.posX, this.posY);
        EffectEmitter.a(this.posX, this.posY).j = -6684775;
        EffectEmitter effectEmitterB = EffectEmitter.b(this.posX, this.posY);
        effectEmitterB.a = 500.0f;
        effectEmitterB.j = -6684775;
        gameEngine.effectManager.setOverrideEffectQuality(EffectQuality.critical);
        Effect effectCreateSmallExplosion = gameEngine.effectManager.createSmallExplosion(this.posX, this.posY, this.posZ, -1127220);
        if (effectCreateSmallExplosion != null) {
            effectCreateSmallExplosion.G = 0.15f;
            effectCreateSmallExplosion.F = 1.0f;
            effectCreateSmallExplosion.ar = (short) 2;
            effectCreateSmallExplosion.V = 35.0f;
            effectCreateSmallExplosion.W = effectCreateSmallExplosion.V;
            effectCreateSmallExplosion.U = 0.0f;
            effectCreateSmallExplosion.x = -13378253;
        }
        bo();
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bp */
    public int getUnitUpgradeLevel() {
        return 16;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: S */
    public void updateTextures() {
        super.updateTextures();
        if (this.isDestroyed) {
            this.overlayTexture = null;
        } else {
            this.overlayTexture = backgroundTexture;
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: ds */
    public boolean isBuildingActive() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadTexture;
        }
        if (this.team == null) {
            return level1Textures[level1Textures.length - 1];
        }
        if (this.extractorLevel == 3) {
            return level3Textures[this.team.getTeamColorIndex()];
        }
        if (this.extractorLevel == 2) {
            return level2Textures[this.team.getTeamColorIndex()];
        }
        return level1Textures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    public ResourceExtractor(boolean z) {
        super(z);
        this.extractorLevel = 1;
        this.animationTimer = 0.0f;
        this.animationFrame = 0;
        this.j = new Rect();
        this.k = new Rect();
        this.baseTexture = level1Textures[9];
        T(37);
        U(56);
        this.speed = 18.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 800.0f;
        this.currentHealth = this.maxHealth;
        this.buildingTargetRect.a(0, -1, 0, 0);
        this.buildingVelocityRect.a(this.buildingTargetRect);
        updateTextures();
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!isAlive() || this.isDestroyed) {
            return;
        }
        this.animationTimer = Utility.trim(this.animationTimer, f * this.extractorLevel);
        if (this.animationTimer == 0.0f) {
            this.animationTimer = 17.0f;
            this.animationFrame++;
            if (this.animationFrame > 7) {
                this.animationFrame = 0;
            }
            if (this.animationFrame <= 3) {
                this.currentAnimationFrame = this.animationFrame;
            } else {
                this.currentAnimationFrame = 7 - this.animationFrame;
            }
        }
        this.resourceGenerationTimer += f;
        if (this.resourceGenerationTimer > PlayerTeam.teamColorGreen - 0.1f) {
            this.resourceGenerationTimer -= PlayerTeam.teamColorGreen;
            this.team.b(getResourceGenerationRate() * (PlayerTeam.teamColorGreen / PlayerTeam.teamColorRed));
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cy */
    public float getResourceGenerationRate() {
        if (this.extractorLevel == 3) {
            return 18.0f;
        }
        if (this.extractorLevel == 2) {
            return 12.0f;
        }
        return 8.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        return super.drawUnit(f);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        throw new RuntimeException("Unit cannot shoot");
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 0.0f;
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
        if (this.extractorLevel == 1) {
            return upgradeToLevel2Action.getActionId();
        }
        if (this.extractorLevel == 2) {
            return upgradeToLevel3Action.getActionId();
        }
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: V */
    public int getUnitMovementType() {
        return this.extractorLevel;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
        PlayerTeam.b((BaseUnit) this);
        if (this.extractorLevel > i) {
            this.extractorLevel = 1;
            this.maxHealth = 800.0f;
            if (this.currentHealth > this.maxHealth) {
                this.currentHealth = this.maxHealth;
            }
        }
        if (this.extractorLevel < 2 && i >= 2) {
            this.maxHealth += 200.0f;
            this.currentHealth += 200.0f;
        }
        if (this.extractorLevel < 3 && i >= 3) {
            this.maxHealth += 1000.0f;
            this.currentHealth += 1000.0f;
        }
        this.extractorLevel = i;
        PlayerTeam.c(this);
        updateTextures();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        if (this.extractorLevel == 1) {
            return level1Actions;
        }
        if (this.extractorLevel == 2) {
            return level2Actions;
        }
        return level3Actions;
    }
}
