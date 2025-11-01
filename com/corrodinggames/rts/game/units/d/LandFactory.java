package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.QueueUnitAction;
import com.corrodinggames.rts.game.units.a.SetRallyAction;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.m */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/m.class */
public class LandFactory extends FactoryWithQueue {

    /* renamed from: g */
    boolean isUpgraded;

    /* renamed from: a */
    static Texture level1Texture = null;

    /* renamed from: b */
    static Texture level2Texture = null;

    /* renamed from: c */
    static Texture backgroundTexture = null;

    /* renamed from: d */
    static Texture[] level1TeamTextures = new Texture[10];

    /* renamed from: e */
    static Texture[] level2TeamTextures = new Texture[10];

    /* renamed from: f */
    static Texture deadTexture = null;

    /* renamed from: h */
    static final ActionId upgradeActionId = ActionId.isSameInstance(String.valueOf(110));

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeBoolean(this.isUpgraded);
        gameOutputStream.writeByte(0);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        if (gameInputStream.readBoolean()) {
            setFactoryLevel(2);
        }
        gameInputStream.readByte();
        super.readFromStream(gameInputStream);
    }

    /* renamed from: b */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        level1Texture = gameEngine.graphicsEngine2.a(R.drawable.land_factory_front);
        level2Texture = gameEngine.graphicsEngine2.a(R.drawable.land_factory_front_t2);
        backgroundTexture = gameEngine.graphicsEngine2.a(R.drawable.land_factory_back);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.land_factory_dead);
        level1TeamTextures = PlayerTeam.getUnitCountByType(level1Texture);
        level2TeamTextures = PlayerTeam.getUnitCountByType(level2Texture);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.landFactory;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createExplosion(this.posX, this.posY, this.posZ);
        this.overlayTexture = null;
        this.baseTexture = deadTexture;
        S(0);
        this.isAttacking = false;
        gameEngine.soundEngine.playSound(SoundEngine.buildingExplodeSound, 0.8f, this.posX, this.posY);
        return true;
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

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadTexture;
        }
        if (this.team == null) {
            return level1TeamTextures[level1TeamTextures.length - 1];
        }
        if (!this.isUpgraded) {
            return level1TeamTextures[this.team.getTeamColorIndex()];
        }
        return level2TeamTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    public LandFactory(boolean z) {
        super(z);
        this.baseTexture = level1Texture;
        this.overlayTexture = backgroundTexture;
        b(this.baseTexture);
        this.speed = 30.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 1200.0f;
        this.currentHealth = this.maxHealth;
        S(3);
        this.buildingTargetRect.a(-1, -1, 1, 1);
        this.buildingVelocityRect.a(-1, -1, 1, 3);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(Projectile projectile) {
        if (upgradeActionId.fromString(projectile.j)) {
            PlayerTeam.b((BaseUnit) this);
            setFactoryLevel(2);
            PlayerTeam.c(this);
            W();
            return;
        }
        super.onUpgrade(projectile);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
        if (i == 1) {
            this.isUpgraded = false;
        } else if (i == 2 && !this.isUpgraded) {
            this.isUpgraded = true;
        }
        updateTextures();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        if (!this.isUpgraded) {
            return upgradeActionId;
        }
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    /* renamed from: a */
    public static void addAvailableActions(ArrayList arrayList, int i) {
        arrayList.add(new SetRallyAction());
        if (i == 1) {
            arrayList.add(new LandFactoryUpgradeAction());
        }
        arrayList.add(new QueueUnitAction(UnitTypeEnum.builder, 1.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.tank, 2.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.hoverTank, 3.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.artillery, 4.0f));
        if (i >= 2) {
            arrayList.add(new QueueUnitAction(UnitTypeEnum.hovercraft, 5.0f));
            arrayList.add(new QueueUnitAction(UnitTypeEnum.heavyTank, 6.0f));
            arrayList.add(new QueueUnitAction(UnitTypeEnum.heavyHoverTank, 7.0f));
            arrayList.add(new QueueUnitAction(UnitTypeEnum.laserTank, 8.0f));
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return r().getUnitsByCount(getUnitMovementType());
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: V */
    public int getUnitMovementType() {
        if (this.isUpgraded) {
            return 2;
        }
        return 1;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue
    public FactoryQueueManager du() {
        return new LandFactoryQueueManager(this);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bJ */
    public boolean isSelectable() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: db */
    public float getUnitAIPathfindError() {
        return super.getUnitAIPathfindError() - 8.0f;
    }
}
