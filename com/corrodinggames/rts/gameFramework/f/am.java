package com.corrodinggames.rts.gameFramework.f;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Serializable;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/am.class */
public class am extends Serializable {
    private final GameInterfaceRenderer i;
    public ArrayList a = new ArrayList();
    public float b;
    public long c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public boolean h;

    public am(GameInterfaceRenderer gameInterfaceRenderer, boolean z) {
        this.i = gameInterfaceRenderer;
        this.g = z;
    }

    public void a() {
        BaseUnit baseUnit = null;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it.next();
            if (!baseUnit2.isDestroyed && baseUnit2.unitTransportTarget == null && this.i.gameUI.selectUnit(baseUnit2) && baseUnit2.getWeight()) {
                baseUnit = baseUnit2;
            }
        }
        if (this.c > GameEngine.getCurrentTimeMillis() - 700 && baseUnit != null) {
            this.i.gameEngine.setPaintTeamColor(baseUnit.posX, baseUnit.posY);
        }
        this.c = GameEngine.getCurrentTimeMillis();
    }

    public void b() {
        this.a.clear();
    }

    public void c() {
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) gameObject;
                if (unitEntity.isSelected && !this.a.contains(unitEntity)) {
                    this.a.add(unitEntity);
                }
            }
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        d();
        gameOutputStream.writeFloat(this.b);
        gameOutputStream.writeLong(this.c);
        gameOutputStream.writeInt(this.a.size());
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            gameOutputStream.writeUnitIdOrNullBaseUnit((BaseUnit) it.next());
        }
        gameOutputStream.writeByte(0);
    }

    public void a(GameInputStream gameInputStream) {
        this.b = gameInputStream.readFloat();
        this.c = gameInputStream.readLong();
        this.a.clear();
        int i = gameInputStream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            BaseUnit baseUnit = gameInputStream.readBaseUnit();
            if (baseUnit != null) {
                this.a.add(baseUnit);
            }
        }
        gameInputStream.readByte();
    }

    public void d() {
        if (this.a.size() == 0) {
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((BaseUnit) it.next()).isDestroyed) {
                it.remove();
            }
        }
    }

    public void e() {
        if (this.a.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnitA = GameObject.a(((BaseUnit) it.next()).objectId, true);
            if (baseUnitA != null && !baseUnitA.isDestroyed) {
                arrayList.add(baseUnitA);
            }
        }
        this.a = arrayList;
    }
}
