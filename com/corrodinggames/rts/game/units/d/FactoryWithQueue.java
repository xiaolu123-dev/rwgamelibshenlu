package com.corrodinggames.rts.game.units.d;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;

/* renamed from: com.corrodinggames.rts.game.units.d.i */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/i.class */
public abstract class FactoryWithQueue extends BaseBuilding implements FactoryQueueInterface {
    public static final Paint y = new Paint();
    FactoryQueueManager z;
    Rect A;
    Rect B;

    static {
        y.a(255, 0, 255, 0);
        y.a(1.5f);
        y.a(true);
    }

    public FactoryWithQueue(boolean z) {
        super(z);
        this.z = du();
        this.A = new Rect();
        this.B = new Rect();
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) {
        gameOutputStream.writeInt(this.buildingAnimationState);
        this.z.a(gameOutputStream);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        if (gameInputStream.getProtocolVersion() >= 69) {
            setBuildingAnimationState(gameInputStream.readInt());
        }
        this.z.a(gameInputStream);
        super.readFromStream(gameInputStream);
    }

    public FactoryQueueManager du() {
        return new FactoryQueueManager(this);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public void b(Projectile projectile) {
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public boolean c(Projectile projectile) {
        return true;
    }

    /* renamed from: a */
    public void onUpgrade(Projectile projectile) {
        float f;
        if (this.z.b != null) {
            f = this.speed * 2.0f;
        } else {
            f = this.speed * 3.0f;
        }
        BaseUnit baseUnitA = this.z.a(projectile, f, false, 0.0f);
        if (baseUnitA != null) {
            if (baseUnitA.posY - baseUnitA.speed < this.posY + getWaterDepth()) {
                baseUnitA.posY = this.posY + getWaterDepth() + baseUnitA.speed;
            }
            PlayerTeam.c(baseUnitA);
        }
    }

    /* renamed from: dv */
    public int getWaterDepth() {
        return -100;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public int f(boolean z) {
        return this.z.a(AbstractUnitAction.NONE_ACTION_ID, z, true);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public final int a(ActionId actionId, boolean z) {
        return this.z.a(actionId, z);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public Projectile dw() {
        return this.z.b();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bD */
    public com.corrodinggames.rts.game.units.custom.d.b getUnitConfig() {
        return this.z.c();
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public com.corrodinggames.rts.gameFramework.utility.m dx() {
        return this.z.c;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public int h(UnitType unitType) {
        return this.z.a(unitType);
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public boolean dy() {
        return this.z.a();
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public void dz() {
        this.z.e = 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public void a(PointF pointF) {
        this.z.b = pointF;
    }

    @Override // com.corrodinggames.rts.game.units.d.FactoryQueueInterface
    public boolean dA() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bV */
    public float getAcceleration() {
        if (isAlive() && !this.z.a()) {
            return this.z.e;
        }
        return super.getAcceleration();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public AbstractUnitAction getUnitAction(UnitType unitType) {
        return this.z.b(unitType);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void performUnitAction(AbstractUnitAction abstractUnitAction, boolean z) {
        this.z.a(abstractUnitAction, z, (PointF) null, (BaseUnit) null);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b */
    public void stopMoving(AbstractUnitAction abstractUnitAction, boolean z) {
        this.z.a(abstractUnitAction, z);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void a(AbstractUnitAction abstractUnitAction) {
        this.z.a(abstractUnitAction);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (!isAlive() || this.isDestroyed) {
            return;
        }
        this.z.a(f);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        return super.drawUnit(f);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bv */
    public void updateUnitAnimation() {
        PlayerTeam.a((BaseUnit) this);
        this.z.a(true);
        super.updateUnitAnimation();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.SizedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void renderUnit() {
        PlayerTeam.a((BaseUnit) this);
        this.z.a(true);
        super.renderUnit();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        throw new RuntimeException("Unit cannot shoot");
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ca */
    public void getUnitAISettings() {
        if (this.z.b != null) {
            GameEngine.getInstance().graphicsEngine2.a((int) (this.posX - r0.mapHeight), (int) (this.posY - r0.worldWidth), (int) (this.z.b.a - r0.mapHeight), (int) (this.z.b.b - r0.worldWidth), y);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public int a(AnimationTag animationTag) {
        return this.z.a(animationTag);
    }
}
