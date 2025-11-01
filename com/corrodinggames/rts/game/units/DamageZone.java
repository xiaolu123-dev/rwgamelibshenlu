package com.corrodinggames.rts.game.units;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.d.EffectType;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.f */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/f.class */
public class DamageZone extends x {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public float h;
    public boolean i;
    public float j;
    static Paint k = new Paint();
    static Paint l;
    static Paint m;
    static Paint n;
    static Paint o;
    static Paint p;
    boolean q;
    static final PointF r;

    static {
        k.a(10.0f);
        k.b(Color.a(100, 160, 0, 0));
        k.a(Paint.Style.STROKE);
        m = new Paint();
        m.a(k);
        m.b(Color.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 160, 0, 0));
        l = new Paint();
        l.a(2.0f);
        l.b(Color.a(100, 160, 0, 0));
        l.a(Paint.Style.STROKE);
        n = new Paint();
        n.a(l);
        n.b(Color.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 160, 0, 0));
        o = new Paint();
        o.a(2.0f);
        o.b(Color.a(50, 255, 255, 255));
        o.a(Paint.Style.STROKE);
        p = new Paint(o);
        r = new PointF();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeByte(0);
        gameOutputStream.writeFloat(this.a);
        gameOutputStream.writeFloat(this.b);
        gameOutputStream.writeFloat(this.c);
        gameOutputStream.writeFloat(this.d);
        gameOutputStream.writeFloat(this.e);
        gameOutputStream.writeFloat(this.f);
        gameOutputStream.writeBoolean(this.g);
        gameOutputStream.writeFloat(this.h);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        gameInputStream.readByte();
        this.a = gameInputStream.readFloat();
        this.b = gameInputStream.readFloat();
        this.c = gameInputStream.readFloat();
        this.d = gameInputStream.readFloat();
        this.e = gameInputStream.readFloat();
        this.f = gameInputStream.readFloat();
        this.g = gameInputStream.readBoolean();
        this.h = gameInputStream.readFloat();
        super.readFromStream(gameInputStream);
        if (!this.isDestroyed) {
            GameEngine.getInstance().minimap.addGraphicsOperation(this);
        }
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum r() {
        if (this.q) {
            return UnitTypeEnum.zoneMarker;
        }
        return UnitTypeEnum.damagingBorder;
    }

    public static void d_() {
        GameEngine.getInstance();
    }

    public DamageZone(boolean z) {
        super(z);
        this.a = 2000.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 2000.0f;
        this.g = true;
        this.h = 1.0f;
    }

    public DamageZone f() {
        Iterator it = BaseUnit.getGlobalUnitList().iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if ((baseUnit instanceof DamageZone) && !baseUnit.isDestroyed && baseUnit != this) {
                DamageZone damageZone = (DamageZone) baseUnit;
                if (damageZone.q == this.q) {
                    return damageZone;
                }
            }
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.x, com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
        super.updateAirUnitPhysics(f);
        if (this.isDestroyed) {
            return;
        }
        if (this.g) {
            this.g = false;
            DamageZone damageZoneF = f();
            if (damageZoneF != null) {
                damageZoneF.e = this.posX;
                damageZoneF.f = this.posY;
                damageZoneF.d = this.d;
                getUnitAICondition();
            } else {
                this.e = this.posX;
                this.f = this.posY;
                if (!this.q) {
                    GameEngine.logInfo("DamagingBorder created " + this.e + "," + this.f + " size:" + this.d);
                }
                GameEngine.getInstance().minimap.addGraphicsOperation(this);
            }
        }
        if (this.q) {
            this.a = this.d;
            this.posX = this.e;
            this.posY = this.f;
        } else if (this.a > this.d) {
            this.b += 2.5E-4f * f;
            this.a -= this.b;
            this.i = true;
            float fDistance = Utility.distance(this.posX, this.posY, this.e, this.f);
            float angleBetweenPoints = Utility.getAngleBetweenPoints(this.posX, this.posY, this.e, this.f);
            if (fDistance > 1.0f) {
                float f2 = this.b;
                if (f2 > fDistance * f) {
                    f2 = fDistance * f;
                }
                this.posX += f2 * Utility.fastCos(angleBetweenPoints) * f;
                this.posY += f2 * Utility.fastSin(angleBetweenPoints) * f;
            }
        } else {
            this.i = false;
            this.posX = (float) (this.posX + ((this.e - this.posX) * 0.003d * f));
            this.posY = (float) (this.posY + ((this.f - this.posY) * 0.003d * f));
        }
        if (this.a < this.d) {
            this.a = this.d;
            this.b = 0.0f;
        }
        if (this.d < 0.0f) {
            getUnitAICondition();
            return;
        }
        this.c -= f;
        if (!this.isDestroyed && this.c <= 0.0f && !this.q) {
            this.c = 2.0f;
            float fFastCos = this.a * Utility.fastCos(45.0f);
            float f3 = this.posX - fFastCos;
            float f4 = this.posX + fFastCos;
            float f5 = this.posY - fFastCos;
            float f6 = this.posY + fFastCos;
            float f7 = this.a * this.a;
            Iterator it = BaseUnit.getGlobalUnitList().iterator();
            while (it.hasNext()) {
                BaseUnit baseUnit = (BaseUnit) it.next();
                if (baseUnit.posX <= f3 || baseUnit.posX >= f4 || baseUnit.posY <= f5 || baseUnit.posY >= f6) {
                    if (Utility.distanceSq(this.posX, this.posY, baseUnit.posX, baseUnit.posY) >= f7 && !baseUnit.isDestroyed && !(baseUnit instanceof Tree) && !baseUnit.isStealth() && baseUnit.unitTransportTarget == null) {
                        baseUnit.setTarget(this, (0.5f + (baseUnit.currentHealth * 0.002f) + (baseUnit.maxHealth * 0.001f)) * this.h, (Projectile) null);
                    }
                }
            }
        }
        if (!this.q) {
            GameEngine gameEngine = GameEngine.getInstance();
            this.j += f;
            if (this.j > 3.0f) {
                this.j = 0.0f;
                int randomIntInRange = gameEngine.cameraBoundsMaxY + Utility.getRandomIntInRange(0, (int) gameEngine.screenHeight);
                int randomIntInRange2 = gameEngine.mapWidth + Utility.getRandomIntInRange(0, (int) gameEngine.uiScale);
                if (Utility.distanceSq(this.posX, this.posY, randomIntInRange, randomIntInRange2) > (this.a + 30.0f) * (this.a + 30.0f)) {
                    gameEngine.tileMap.setCursorTileIndexFromWorldPoint(randomIntInRange, randomIntInRange2);
                    gameEngine.tileMap.setCursorTileIndexFromTileIndex(gameEngine.tileMap.cursorTileX, gameEngine.tileMap.cursorTileY);
                    Effect effectCreateEffectInternal = gameEngine.effectManager.createEffectInternal(gameEngine.tileMap.cursorTileX + 10, (gameEngine.tileMap.cursorTileY - 10) + 10, 0.0f, EffectType.custom, true, EffectQuality.verylow);
                    if (effectCreateEffectInternal != null) {
                        effectCreateEffectInternal.aq = 19;
                        effectCreateEffectInternal.Y = Utility.randomFloatInRange(-180.0f, 180.0f);
                        effectCreateEffectInternal.r = true;
                        effectCreateEffectInternal.ar = (short) 1;
                        effectCreateEffectInternal.E = 0.7f;
                        effectCreateEffectInternal.V = 30.0f;
                        effectCreateEffectInternal.W = effectCreateEffectInternal.V;
                        effectCreateEffectInternal.G = 0.2f;
                        effectCreateEffectInternal.F = 1.2f;
                        effectCreateEffectInternal.x = Color.a(255, 173, 12, 12);
                    }
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: s */
    public int getSightRange() {
        return 0;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: t */
    public boolean isRevealer() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.x, com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: u */
    public boolean isStealth() {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public boolean searchForEnemyTargets(GameEngine gameEngine) {
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.x, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f, boolean z) {
        DamageZone damageZoneF;
        GameEngine gameEngine = GameEngine.getInstance();
        float f2 = this.posX - gameEngine.mapHeight;
        float f3 = this.posY - gameEngine.worldWidth;
        Paint paint = this.i ? m : k;
        if (this.q) {
            paint = o;
        }
        float f4 = this.a;
        if (this.g && (damageZoneF = f()) != null) {
            f4 = damageZoneF.d - 300.0f;
        }
        gameEngine.graphicsEngine2.a(f2, f3, f4, paint);
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    public boolean a(int i, int i2) {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.graphicsEngine2.i();
        gameEngine.graphicsEngine2.a(gameEngine.minimap.rect);
        float fWorldToMinimapX = gameEngine.minimap.worldToMinimapX(this.a);
        Paint paint = this.i ? n : l;
        if (this.q) {
            paint = p;
        }
        com.corrodinggames.rts.gameFramework.m.aa.a(gameEngine.graphicsEngine2, i, i2, fWorldToMinimapX, paint);
        gameEngine.graphicsEngine2.j();
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
        this.a = i * 100;
        this.d = i * 100;
    }

    public boolean a(float f, float f2) {
        return Utility.distanceSq(this.e, this.f, f, f2) >= this.d * this.d;
    }

    public PointF a(float f, float f2, float f3) {
        if (f3 > this.d) {
            f3 = this.d;
        }
        float angleBetweenPoints = Utility.getAngleBetweenPoints(this.posX, this.posY, f, f2);
        float f4 = this.d - f3;
        float fFastCos = this.posX + (Utility.fastCos(angleBetweenPoints) * f4);
        float fFastSin = this.posY + (Utility.fastSin(angleBetweenPoints) * f4);
        r.a = fFastCos;
        r.b = fFastSin;
        return r;
    }
}
