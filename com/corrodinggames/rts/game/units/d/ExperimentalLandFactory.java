package com.corrodinggames.rts.game.units.d;

import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.game.units.a.QueueUnitAction;
import com.corrodinggames.rts.game.units.a.SetRallyAction;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.d.f */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/f.class */
public class ExperimentalLandFactory extends FactoryWithQueue {

    /* renamed from: f */
    boolean isUpgraded;

    /* renamed from: a */
    static Texture baseTexture = null;

    /* renamed from: b */
    static Texture backgroundTexture = null;

    /* renamed from: c */
    static Texture[] teamTextures = new Texture[10];

    /* renamed from: d */
    static Texture[] upgradedTeamTextures = new Texture[10];

    /* renamed from: e */
    static Texture deadTexture = null;

    /* renamed from: g */
    static AbstractUnitAction upgradeAction = new PopupQueueAction(110) { // from class: com.corrodinggames.rts.game.units.d.f.1
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: g */
        public boolean isHighPriority() {
            return false;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "-Allows factory to build Tech 2 units";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.upgradeT2", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: c */
        public int isConfirmed() {
            return 1500;
        }

        @Override // com.corrodinggames.rts.game.units.a.PopupQueueAction
        /* renamed from: K */
        public float getUpgradeProgress() {
            return 5.0E-4f;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            ExperimentalLandFactory experimentalLandFactory = (ExperimentalLandFactory) baseUnit;
            if (experimentalLandFactory.isUpgraded || experimentalLandFactory.a(getActionId(), z) > 0) {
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
            M();
        }
        gameInputStream.readByte();
        super.readFromStream(gameInputStream);
    }

    public static void b() {
        GameEngine gameEngine = GameEngine.getInstance();
        baseTexture = gameEngine.graphicsEngine2.a(R.drawable.experimental_unit_factory_front);
        backgroundTexture = gameEngine.graphicsEngine2.a(R.drawable.experimental_unit_factory_base);
        deadTexture = gameEngine.graphicsEngine2.a(R.drawable.experimental_unit_factory_dead);
        teamTextures = PlayerTeam.getUnitCountByType(baseTexture);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.experimentalLandFactory;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: L */
    public boolean onDeath() {
        GameEngine.getInstance();
        this.overlayTexture = null;
        this.baseTexture = deadTexture;
        S(0);
        this.isAttacking = false;
        a(UnitSize.verylargeBuilding);
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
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
        if (!this.isUpgraded) {
            return teamTextures[this.team.getTeamColorIndex()];
        }
        return upgradedTeamTextures[this.team.getTeamColorIndex()];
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
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    public ExperimentalLandFactory(boolean z) {
        super(z);
        this.baseTexture = baseTexture;
        this.overlayTexture = backgroundTexture;
        b(this.baseTexture);
        this.speed = 55.0f;
        this.maxSpeed = this.speed;
        this.maxHealth = 3200.0f;
        this.currentHealth = this.maxHealth;
        S(4);
        this.buildingTargetRect.a(-2, -2, 2, 2);
        this.buildingVelocityRect.a(-2, -2, 2, 4);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryWithQueue, com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    /* renamed from: a */
    public void onUpgrade(Projectile projectile) {
        if (projectile.j.equals(upgradeAction.getActionId())) {
            M();
        } else {
            super.onUpgrade(projectile);
        }
    }

    public void M() {
        if (!this.isUpgraded) {
            this.isUpgraded = true;
            updateTextures();
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cm */
    public ActionId getUpgradeAction() {
        return AbstractUnitAction.NONE_ACTION_ID;
    }

    public static void a(ArrayList arrayList, int i) {
        arrayList.add(new SetRallyAction());
        arrayList.add(new QueueUnitAction(UnitTypeEnum.experimentalTank, 2.0f));
        arrayList.add(new QueueUnitAction(UnitTypeEnum.experimentalHoverTank, 3.0f));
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

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: V */
    public int getUnitMovementType() {
        return 2;
    }
}
