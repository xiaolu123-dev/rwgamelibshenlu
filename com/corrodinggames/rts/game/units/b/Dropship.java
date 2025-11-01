package com.corrodinggames.rts.game.units.b;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.TransportUnitInterface;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.NoneAction;
import com.corrodinggames.rts.game.units.e.HovercraftUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.m;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.b.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/b/d.class */
public class Dropship extends AirUnit implements TransportUnitInterface {
    float e;
    float f;
    boolean g;
    m o;
    Rect p;
    static Texture a = null;
    static Texture b = null;
    static Texture c = null;
    static Texture[] d = new Texture[10];
    public static final AbstractUnitAction q = new NoneAction(109) { // from class: com.corrodinggames.rts.game.units.b.d.1
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "-Will unload all units when stopped";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.unload", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.NoneAction, com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public int isActive(BaseUnit baseUnit, boolean z) {
            return ((Dropship) baseUnit).o.size();
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            return (((Dropship) baseUnit).g || ((UnitEntity) baseUnit).isMoving() || ((Dropship) baseUnit).o.size() <= 0) ? false : true;
        }
    };
    public static final AbstractUnitAction r = new NoneAction(110) { // from class: com.corrodinggames.rts.game.units.b.d.2
        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public String isLocked() {
            return "-Stop unloading";
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public String getCostForUnit() {
            return Locale.get("gui.actions.cancel", new Object[0]);
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: a */
        public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
            return ((Dropship) baseUnit).g;
        }

        @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
        /* renamed from: b */
        public boolean canUpgrade(BaseUnit baseUnit) {
            return drawTooltip(baseUnit, false);
        }
    };
    static ArrayList s = new ArrayList();

    static {
        s.add(q);
        s.add(r);
    }

    @Override // com.corrodinggames.rts.game.units.b.AirUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeFloat(this.e);
        gameOutputStream.writeFloat(this.f);
        gameOutputStream.writeBoolean(this.g);
        gameOutputStream.writeInt(this.o.size());
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            gameOutputStream.writeUnitIdOrNullBaseUnit((BaseUnit) it.next());
        }
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.b.AirUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.e = gameInputStream.readFloat();
        this.f = gameInputStream.readFloat();
        this.g = gameInputStream.readBoolean();
        this.o.clear();
        int i = gameInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            BaseUnit baseUnit = gameInputStream.readBaseUnit();
            if (baseUnit != null) {
                this.o.add(baseUnit);
            }
        }
        super.readFromStream(gameInputStream);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bY */
    public int getTransportedUnitsWeight() {
        return HovercraftUnit.a(this.o);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bZ */
    public int getMaxTransportWeight() {
        return 4;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        return UnitTypeEnum.dropship;
    }

    public static void L() {
        GameEngine gameEngine = GameEngine.getInstance();
        b = gameEngine.graphicsEngine2.a(R.drawable.dropship);
        c = gameEngine.graphicsEngine2.a(R.drawable.dropship_shadow);
        a = gameEngine.graphicsEngine2.a(R.drawable.dropship_dead);
        d = PlayerTeam.getUnitCountByType(b);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getTexture() {
        if (this.isDestroyed) {
            return a;
        }
        return d[this.team.getTeamColorIndex()];
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: k */
    public Texture getShadowTexture() {
        return c;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.b.AirUnit, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine.getInstance().effectManager.createSmallExplosion(this.posX, this.posY, this.posZ);
        this.baseTexture = a;
        S(0);
        this.isAttacking = false;
        f(true);
        return true;
    }

    public Dropship(boolean z) {
        super(z);
        this.e = 0.0f;
        this.o = new m();
        this.p = new Rect();
        T(45);
        U(47);
        this.speed = 20.0f;
        this.maxSpeed = this.speed + 0.0f;
        this.maxHealth = 500.0f;
        this.currentHealth = this.maxHealth;
        this.baseTexture = b;
        this.shadowTexture = c;
        this.posZ = 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.MovableUnit, com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: I */
    public boolean isBuildingTransportFull() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.MovableUnit, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: i */
    public boolean isBuildingSelectable() {
        return this.posZ >= 4.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: ct */
    public boolean getUnitAIPathfindMaxDepth() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.b.AirUnit, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (this.isDestroyed) {
            return;
        }
        boolean zCK = isMoving();
        if (this.g && !zCK && !this.isRepairing && this.posZ < 4.0f) {
            this.f = Utility.trim(this.f, f);
            if (this.f == 0.0f) {
                this.f = 30.0f;
                if (this.o.size() == 0) {
                    this.g = false;
                } else {
                    boolean z = this.o.size() % 2 == 0;
                    float fFastCos = this.posX + (Utility.fastCos(this.rotationSpeed) * (-9.0f));
                    float fFastSin = this.posY + (Utility.fastSin(this.rotationSpeed) * (-9.0f));
                    float fFastCos2 = fFastCos + (Utility.fastCos(this.rotationSpeed + 90.0f) * (z ? -7 : 7)) + (Utility.fastSin(this.rotationSpeed + 90.0f) * (z ? -7 : 7));
                    BaseUnit baseUnit = (BaseUnit) this.o.remove(this.o.size() - 1);
                    if (!y.a(baseUnit, fFastCos2, fFastSin)) {
                        fFastCos2 += 10.0f;
                    }
                    if (!y.a(baseUnit, fFastCos2, fFastSin)) {
                        fFastCos2 -= 20.0f;
                    }
                    if (!y.a(baseUnit, fFastCos2, fFastSin)) {
                        fFastCos2 -= 10.0f;
                        fFastSin += 10.0f;
                    }
                    if (!y.a(baseUnit, fFastCos2, fFastSin)) {
                        fFastSin -= 20.0f;
                    }
                    if (!y.a(baseUnit, fFastCos2, fFastSin)) {
                        this.o.add(baseUnit);
                    } else {
                        baseUnit.unitTransportTarget = null;
                        baseUnit.posX = fFastCos2;
                        baseUnit.posY = fFastSin;
                        baseUnit.worldX += 0.1f;
                        baseUnit.rotationSpeed = this.rotationSpeed + 180.0f;
                        baseUnit.attackTargetUnit = this;
                        baseUnit.bS = 45.0f;
                        if (baseUnit instanceof UnitEntity) {
                            UnitEntity unitEntity = (UnitEntity) baseUnit;
                            unitEntity.az();
                            unitEntity.d(this.posX + (Utility.fastCos(this.rotationSpeed) * (-66.0f)), this.posY + (Utility.fastSin(this.rotationSpeed) * (-66.0f)));
                        }
                        if (this.o.size() == 0) {
                            this.g = false;
                        }
                    }
                }
            }
        }
        this.e += 2.0f * f;
        if (this.e > 360.0f) {
            this.e -= 360.0f;
        }
        boolean zIsBuildingSelectable = isBuildingSelectable();
        if (isAlive()) {
            if (aq() && !zCK) {
                this.posZ = Utility.distanceSq(this.posZ, 2.0f, 0.4f * f);
            } else {
                this.posZ = Utility.distanceSq(this.posZ, 35.0f + (Utility.fastSin(this.e) * 1.5f), 0.35f * f);
            }
        }
        if (zIsBuildingSelectable != isBuildingSelectable()) {
            this.ay = true;
            if (isBuildingSelectable()) {
                S(5);
            } else {
                S(2);
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public PointF mo191E(int i) {
        float heavyTankAttackCooldown = getHeavyTankAttackCooldown(i);
        float f = this.rotationSpeed;
        tempPointF2.a(this.posX + (Utility.fastCos(f) * heavyTankAttackCooldown), this.posY + (Utility.fastSin(f) * heavyTankAttackCooldown));
        return tempPointF2;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void fireProjectile(BaseUnit baseUnit, int i) {
        PointF pointFMo191E = mo191E(i);
        Projectile projectileA = Projectile.a(this, pointFMo191E.a, pointFMo191E.b, this.posZ, i);
        projectileA.ar = Color.a(255, 150, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 40);
        projectileA.U = 35.0f;
        projectileA.l = baseUnit;
        projectileA.h = 80.0f;
        projectileA.t = 4.0f;
        projectileA.x = 2.0f;
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.effectManager.createLightEffect(pointFMo191E.a, pointFMo191E.b, this.posZ, -1127220);
        gameEngine.effectManager.createFlameEffect(pointFMo191E.a, pointFMo191E.b, this.posZ, this.movementLevels[i].targetX);
        gameEngine.soundEngine.playSound(SoundEngine.gunFire4Sound, 0.3f, this.posX, this.posY);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: m */
    public float getHeavyTankMovementSpeed() {
        return 140.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b */
    public float getHeavyTankAttackDamage(int i) {
        return 40.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 2.3f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 1.4f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: c */
    public float getHeavyTankAttackRange(int i) {
        return 99.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: E */
    public boolean spawnUnitFromTransport() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: C */
    public float getHeavyTankReloadTime() {
        return 0.03f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: D */
    public float getHeavyTankShadowTexture() {
        return 0.05f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: l */
    public boolean canAttack() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: g */
    public float getHeavyTankAttackCooldown(int i) {
        return 15.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.SizedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void renderUnit() {
        f(true);
        super.renderUnit();
    }

    public void f(boolean z) {
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            baseUnit.unitTransportTarget = null;
            baseUnit.posX = this.posX + (Utility.fastCos(this.rotationSpeed) * (-9.0f));
            baseUnit.posY = this.posY + (Utility.fastSin(this.rotationSpeed) * (-9.0f));
            if (z) {
                baseUnit.getUnitAIConditionTime();
            }
        }
        this.o.clear();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.TransportUnitInterface
    /* renamed from: bA */
    public boolean isTransportUnloading() {
        return this.g;
    }

    public void M() {
        this.g = true;
        this.f = 30.0f;
    }

    public void ds() {
        this.g = false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bN */
    public float getHeavyTankMaxHealth() {
        return 16000.0f;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: d */
    public boolean getUnitHeight(BaseUnit baseUnit, boolean z) {
        if (this.g || !HovercraftUnit.a(this.o, 4, baseUnit) || baseUnit == this) {
            return false;
        }
        if (this.team != baseUnit.team && !z) {
            return false;
        }
        return y.a(baseUnit, true, true);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean tryTransportUnit(BaseUnit baseUnit, boolean z) {
        if (!getUnitHeight(baseUnit, z)) {
            return false;
        }
        C(baseUnit);
        return true;
    }

    public void C(BaseUnit baseUnit) {
        baseUnit.unitTransportTarget = this;
        this.o.add(baseUnit);
        GameEngine.getInstance().gameUI.deselectUnit(baseUnit);
    }

    @Override // com.corrodinggames.rts.game.units.TransportUnitInterface
    public void e(BaseUnit baseUnit) {
        if (baseUnit.unitTransportTarget == this) {
            this.o.remove(baseUnit);
            baseUnit.unitTransportTarget = null;
        } else {
            GameEngine.getGameContext("Unit is not being transported");
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: a */
    public void performUnitAction(AbstractUnitAction abstractUnitAction, boolean z) {
        if (abstractUnitAction == q) {
            M();
        }
        if (abstractUnitAction == r) {
            ds();
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.TransportUnitInterface
    /* renamed from: bB */
    public int getLoadedUnitCount() {
        return this.o.size();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cr */
    public boolean getUnitAIPathfindCost() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cp */
    public ActionId getUnitAIPathfindPath() {
        return q.getActionId();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: N */
    public ArrayList getAvailableActions() {
        return s;
    }

    @Override // com.corrodinggames.rts.game.units.TransportUnitInterface
    public boolean f() {
        return !isMoving();
    }

    @Override // com.corrodinggames.rts.game.units.TransportUnitInterface
    public boolean j() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: bz */
    public m getTransportedUnitsList() {
        return this.o;
    }
}
