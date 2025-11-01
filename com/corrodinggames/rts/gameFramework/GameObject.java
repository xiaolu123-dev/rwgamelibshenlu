package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;

/* renamed from: com.corrodinggames.rts.gameFramework.w */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/w.class */
public abstract class GameObject extends Serializable {

    /* renamed from: eh */
    public long objectId;
    public boolean ej;
    public boolean ek;
    public boolean el;
    public int em;
    public int en;

    /* renamed from: eo */
    public float posX;

    /* renamed from: ep */
    public float posY;

    /* renamed from: eq */
    public float posZ;
    public static GameObjectComparator ei = new GameObjectComparator();
    private static final com.corrodinggames.rts.gameFramework.utility.o a = new com.corrodinggames.rts.gameFramework.utility.o();

    /* renamed from: er */
    public static final com.corrodinggames.rts.gameFramework.utility.s fastGameObjectList = new com.corrodinggames.rts.gameFramework.utility.s("fastGameObjectList");

    /* renamed from: a */
    public abstract void updateAirUnitPhysics(float f);

    /* renamed from: a */
    public abstract void isValidAttackTarget(float f, boolean z);

    public abstract void d(float f);

    /* renamed from: e */
    public abstract void damageHeavyTank(float f);

    /* renamed from: c */
    public abstract boolean drawUnit(float f);

    /* renamed from: f */
    public abstract boolean isUnitInRange(float f);

    public void S(int i) {
        this.em = i;
    }

    @Override // com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) {
        gameOutputStream.writeBoolean(this.ej);
        gameOutputStream.writeBoolean(this.ek);
        gameOutputStream.writeInt(this.em);
    }

    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.ej = gameInputStream.readBoolean();
        this.ek = gameInputStream.readBoolean();
        this.em = gameInputStream.readInt();
    }

    public GameObject() {
        this(false);
    }

    public GameObject(boolean z) {
        this.ej = false;
        this.ek = false;
        this.em = 2;
        this.en = 0;
        this.posZ = 0.0f;
        if (!z) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (this.objectId != 0) {
                throw new RuntimeException("ID for GameObject is already set at:" + this.objectId);
            }
            this.objectId = gameEngine.networkEngine.y();
            if (this.objectId == 0) {
                throw new RuntimeException("Adding object with id:0 class:" + getClass().getSimpleName());
            }
            a.a(this);
            fastGameObjectList.add(this);
            return;
        }
        this.objectId = 0L;
    }

    public void p(float f) {
    }

    /* renamed from: a */
    public boolean searchForEnemyTargets(GameEngine gameEngine) {
        return true;
    }

    /* renamed from: a */
    public void renderUnit() {
        if (this.objectId != 0) {
            a.b(this);
            fastGameObjectList.remove(this);
        }
        this.ej = true;
    }

    public static GameObject a(long j, Class cls, boolean z) {
        if (j == -1) {
            return null;
        }
        GameObject[] gameObjectArrA = fastGameObjectList.a();
        int size = fastGameObjectList.size();
        for (int i = 0; i < size; i++) {
            GameObject gameObject = gameObjectArrA[i];
            if (gameObject.objectId == j) {
                if (cls.isInstance(gameObject)) {
                    return gameObject;
                }
                String name = gameObject.getClass().getName();
                String name2 = cls.getName();
                NetworkEngine.g("object id:" + j + " was found, but with type " + name.replace("com.corrodinggames.rts.", VariableScope.nullOrMissingString) + " instead of " + name2.replace("com.corrodinggames.rts.", VariableScope.nullOrMissingString));
            }
        }
        if (!z) {
            NetworkEngine.g("getFromId:" + j + " was not found");
            return null;
        }
        return null;
    }

    public static BaseUnit a(long j, boolean z) {
        return (BaseUnit) a(j, BaseUnit.class, z);
    }

    public static UnitEntity b(long j, boolean z) {
        return (UnitEntity) a(j, UnitEntity.class, z);
    }

    public static com.corrodinggames.rts.gameFramework.utility.o dK() {
        a.a();
        return a;
    }

    public static void dL() {
        a.a();
        BaseUnit.bG();
    }
}
