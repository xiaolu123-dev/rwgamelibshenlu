package com.corrodinggames.rts.game.units;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.units.d.BaseBuilding;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;

/* renamed from: com.corrodinggames.rts.game.units.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/e.class */
public class CrystalResource extends BaseBuilding {

    /* renamed from: b */
    float animationTimer;
    static Texture a = null;
    static PorterDuffColorFilter c = new PorterDuffColorFilter(Color.a(200, 200, 200), PorterDuff.Mode.MULTIPLY);

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.crystalResource;
    }

    public static void a_() {
        a = GameEngine.getInstance().graphicsEngine2.a(R.drawable.crystal);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        return a;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
    }

    public CrystalResource(boolean z) {
        super(z);
        this.baseTexture = a;
        b(a);
        this.speed = 11.0f;
        this.maxSpeed = this.speed + 1.0f;
        this.maxHealth = 600.0f;
        this.currentHealth = this.maxHealth;
        S(1);
        this.buildingTargetRect.a(0, -1, 0, 0);
        this.buildingVelocityRect.a(this.buildingTargetRect);
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding
    /* renamed from: f */
    public Paint getBuildingPaint() {
        return super.getBuildingPaint();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        this.animationTimer += 0.01f * f;
        if (this.animationTimer > 1.0f) {
            this.animationTimer -= 1.0f;
            if (this.animationTimer > 1.0f) {
                this.animationTimer = 0.0f;
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: g */
    public float getUnitHealthPercent() {
        return 0.02f;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: h */
    public UnitMovementType getAirUnitMovementType() {
        return UnitMovementType.NONE;
    }

    @Override // com.corrodinggames.rts.game.units.d.BaseBuilding, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: i */
    public boolean isBuildingSelectable() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: s_ */
    public boolean isBuilding() {
        GameEngine gameEngine = GameEngine.getInstance();
        du.a(getUnitMassBounds());
        return RectF.a(gameEngine.cameraFollowMode, du);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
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

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public void n() {
        super.n();
        this.animationTimer = ((this.posY * 5.0f) + (this.posX * 3.0f)) % 1.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean o() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean p() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean q() {
        return true;
    }
}
