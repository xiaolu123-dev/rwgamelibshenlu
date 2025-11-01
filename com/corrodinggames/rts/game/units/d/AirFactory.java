package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.QueueUnitAction;
import com.corrodinggames.rts.game.units.a.SetRallyAction;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/a.class */
public class AirFactory extends FactoryWithQueue {

    /* renamed from: f */
    int factoryLevel;

    /* renamed from: g */
    float animationTiming;

    /* renamed from: a */
    static Texture level1Texture = null;

    /* renamed from: b */
    static Texture level2Texture = null;

    /* renamed from: c */
    static Texture[] level1Textures = new Texture[10];

    /* renamed from: d */
    static Texture[] level2Textures = new Texture[10];

    /* renamed from: e */
    static Texture deadTexture = null;

    /* renamed from: h */
    static final ActionId upgradeActionId = ActionId.isSameInstance(String.valueOf(110));

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeInt(this.factoryLevel);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        if (gameInputStream.getProtocolVersion() >= 17) {
            setFactoryLevel(gameInputStream.readInt());
        }
        super.readFromStream(gameInputStream);
    }

    /* renamed from: b */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        level1Texture = gameEngine.graphicsEngine2.a(R.drawable.air_factory);
        level2Texture = gameEngine.graphicsEngine2.a(R.drawable.air_factory_t2);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.air_factory_dead);
        level1Textures = PlayerTeam.getUnitCountByType(level1Texture);
        level2Textures = PlayerTeam.getUnitCountByType(level2Texture);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.airFactory;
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
            return level1Textures[level1Textures.length - 1];
        }
        if (this.factoryLevel == 1) {
            return level1Textures[this.team.getTeamColorIndex()];
        }
        return level2Textures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    public AirFactory(boolean z) {
        super(z);
        this.factoryLevel = 1;
        this.animationTiming = 0.0f;
        this.baseTexture = level1Texture;
        T(40);
        U(61);
        this.speed = 30.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 1000.0f;
        this.currentHealth = this.maxHealth;
        this.buildingTargetRect.a(-1, -1, 1, 1);
        this.buildingVelocityRect.a(-1, -1, 1, 2);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!isAlive() || this.isDestroyed) {
            return;
        }
        this.animationTiming = Utility.trim(this.animationTiming, f);
        if (this.animationTiming == 0.0f) {
            this.animationTiming = 27.0f;
            this.currentAnimationFrame++;
            if (this.currentAnimationFrame > 4) {
                this.currentAnimationFrame = 0;
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(Projectile projectile) {
        if (projectile.j.equals(upgradeActionId)) {
            PlayerTeam.b((BaseUnit) this);
            setFactoryLevel(2);
            PlayerTeam.c(this);
            W();
            return;
        }
        super.onUpgrade(projectile);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: V */
    public int getUnitMovementType() {
        return this.factoryLevel;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
        if (i == 1) {
            this.factoryLevel = 1;
        } else if (i == 2 && this.factoryLevel == 1) {
            this.factoryLevel = 2;
        }
        updateTextures();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        if (this.factoryLevel == 1) {
            return upgradeActionId;
        }
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    /* renamed from: a */
    public static void addAvailableActions(ArrayList arrayList, int i) {
        arrayList.add(new SetRallyAction());
        if (i == 1) {
            arrayList.add(new AirFactoryUpgradeT2());
        }
        if (i > 1) {
            arrayList.add(new QueueUnitAction(UnitTypeEnum.dropship, 3.2f));
            arrayList.add(new QueueUnitAction(UnitTypeEnum.gunShip, 4.0f));
            arrayList.add(new QueueUnitAction(UnitTypeEnum.amphibiousJet, 5.0f));
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return r().getUnitsByCount(getUnitMovementType());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bJ */
    public boolean isSelectable() {
        return true;
    }
}
