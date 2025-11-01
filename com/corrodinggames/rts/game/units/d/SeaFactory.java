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
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.t */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/t.class */
public class SeaFactory extends FactoryWithQueue {

    /* renamed from: a */
    static Texture baseFactoryTexture = null;

    /* renamed from: b */
    static Texture tier2FactoryTexture = null;

    /* renamed from: c */
    static Texture shadowTexture = null;

    /* renamed from: d */
    static Texture[] baseFactoryTeamTextures = new Texture[10];

    /* renamed from: e */
    static Texture[] tier2FactoryTeamTextures = new Texture[10];

    /* renamed from: f */
    static Texture deadFactoryTexture = null;

    /* renamed from: g */
    static final ActionId upgradeActionId = ActionId.isSameInstance(String.valueOf(110));

    /* renamed from: b */
    public static void loadTextures() {
        GameEngine gameEngine = GameEngine.getInstance();
        baseFactoryTexture = gameEngine.graphicsEngine2.a(R.drawable.sea_factory);
        tier2FactoryTexture = gameEngine.graphicsEngine2.a(R.drawable.sea_factory_t2);
        deadFactoryTexture = gameEngine.graphicsEngine2.a(R.drawable.sea_factory_dead);
        baseFactoryTeamTextures = PlayerTeam.getUnitCountByType(baseFactoryTexture);
        tier2FactoryTeamTextures = PlayerTeam.getUnitCountByType(tier2FactoryTexture);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.seaFactory;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        this.overlayTexture = null;
        this.baseTexture = deadFactoryTexture;
        S(0);
        this.isAttacking = false;
        a(UnitSize.large);
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return deadFactoryTexture;
        }
        if (this.team == null) {
            return baseFactoryTeamTextures[baseFactoryTeamTextures.length - 1];
        }
        if (this.buildingAnimationState == 1) {
            return baseFactoryTeamTextures[this.team.getTeamColorIndex()];
        }
        return tier2FactoryTeamTextures[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    public SeaFactory(boolean z) {
        super(z);
        this.baseTexture = baseFactoryTexture;
        b(baseFactoryTexture);
        this.speed = 45.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 1000.0f;
        this.currentHealth = this.maxHealth;
        S(2);
        this.buildingTargetRect.a(-1, -1, 1, 2);
        this.buildingVelocityRect.a(-2, -1, 2, 4);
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

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue
    /* renamed from: dv */
    public int getWaterDepth() {
        return -20;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: V */
    public int getUnitMovementType() {
        return this.buildingAnimationState;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
        if (i == 1) {
            this.buildingAnimationState = 1;
        } else if (i == 2 && this.buildingAnimationState == 1) {
            this.buildingAnimationState = 2;
        }
        updateTextures();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        if (this.buildingAnimationState == 1) {
            return upgradeActionId;
        }
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    /* renamed from: a */
    public static void addAvailableActions(ArrayList arrayList, int i) {
        arrayList.add(new SetRallyAction());
        arrayList.add(new SeaFactoryT2Upgrade());
        arrayList.add(new QueueUnitAction(UnitTypeEnum.builderShip, 1.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.gunBoat, 2.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.missileShip, 3.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.hovercraft, 4.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.battleShip, 5.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.attackSubmarine, 6.0f));
        if (i > 1) {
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
