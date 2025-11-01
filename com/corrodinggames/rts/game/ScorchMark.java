package com.corrodinggames.rts.game;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.l */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/l.class */
public class ScorchMark extends GameObject {

    /* renamed from: a */
    int type;

    /* renamed from: b */
    int variant;

    /* renamed from: e */
    m markType;

    /* renamed from: f */
    int frame;
    static final Rect h = new Rect();
    static final Rect i = new Rect();
    static final Paint j = y.b();
    static Texture k = null;
    static Texture l = null;
    static Texture m = null;
    static final RectF n = new RectF();

    /* renamed from: c */
    int width = 50;

    /* renamed from: d */
    int height = 40;

    /* renamed from: g */
    int status = -1;

    public static void b() {
        GameEngine gameEngine = GameEngine.getInstance();
        k = gameEngine.graphicsEngine2.a(R.drawable.scorch_mark, true);
        k.m = true;
        l = gameEngine.graphicsEngine2.a(R.drawable.scorch_mark_nuke, true);
        l.m = true;
        m = gameEngine.graphicsEngine2.a(R.drawable.blood_mark, true);
        m.m = true;
    }

    public ScorchMark() {
        GameEngine gameEngine = GameEngine.getInstance();
        S(-1);
        this.frame = gameEngine.lastTick;
    }

    public static void a(float f, float f2) {
        a(f, f2, m.normal);
    }

    public static void a(float f, float f2, m mVar) {
        if (!b(f, f2, mVar)) {
            return;
        }
        ScorchMark scorchMark = new ScorchMark();
        scorchMark.posX = f;
        scorchMark.posY = f2;
        if (mVar == m.normal) {
            scorchMark.type = 0;
            scorchMark.variant = Utility.getDeterministicRandomInt(scorchMark, 0, 3, 0);
        } else {
            scorchMark.type = 2;
        }
        if (scorchMark.type == 2) {
            scorchMark.width = l.m();
            scorchMark.height = l.l();
        }
        scorchMark.markType = mVar;
        scorchMark.d();
    }

    public static void a(UnitEntity unitEntity, int i2) {
        if (!unitEntity.remove()) {
            m mVar = i2 == 2 ? m.nuke : m.normal;
            if (!b(unitEntity.posX, unitEntity.posY, mVar)) {
                return;
            }
            ScorchMark scorchMark = new ScorchMark();
            scorchMark.type = i2;
            if (scorchMark.type == 2) {
                scorchMark.width = l.m();
                scorchMark.height = l.l();
            }
            scorchMark.posX = unitEntity.posX;
            scorchMark.posY = unitEntity.posY;
            scorchMark.markType = mVar;
            scorchMark.variant = Utility.getDeterministicRandomInt(scorchMark, 0, 3, 0);
            scorchMark.d();
        }
    }

    public static boolean b(float f, float f2, m mVar) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 25;
        if (mVar == m.nuke) {
            i4 = 45;
        }
        GameObject[] gameObjectArrA = GameObject.fastGameObjectList.a();
        int size = GameObject.fastGameObjectList.size();
        for (int i5 = 0; i5 < size; i5++) {
            GameObject gameObject = gameObjectArrA[i5];
            if (gameObject instanceof ScorchMark) {
                ScorchMark scorchMark = (ScorchMark) gameObject;
                if (Utility.abs(scorchMark.posX - f) < i4 && Utility.abs(scorchMark.posY - f2) < i4 && scorchMark.markType == mVar) {
                    i2++;
                    if (Utility.abs(scorchMark.posX - f) < 5 && Utility.abs(scorchMark.posY - f2) < 5) {
                        i3++;
                    }
                }
            }
        }
        if (i2 >= 3 || i3 >= 1) {
            return false;
        }
        return true;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public boolean searchForEnemyTargets(GameEngine gameEngine) {
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: f */
    public boolean isUnitInRange(float f) {
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        return true;
    }

    public RectF c() {
        n.a = this.posX - (this.width * 0.5f);
        n.c = this.posX + (this.width * 0.5f);
        n.b = this.posY - (this.height * 0.5f);
        n.d = this.posY + (this.height * 0.5f);
        return n;
    }

    public void a(GraphicsEngine graphicsEngine, int i2, int i3, float f) {
        int i4 = this.variant * this.width;
        Texture texture = null;
        int i5 = this.width;
        int i6 = this.height;
        if (this.type == 0) {
            texture = k;
        } else if (this.type == 1) {
            texture = m;
        } else if (this.type == 2) {
            texture = l;
        }
        Rect rect = h;
        Rect rect2 = i;
        rect2.a = i4;
        rect2.b = 0;
        rect2.c = i4 + i5;
        rect2.d = 0 + i6;
        int i7 = ((int) this.posX) - i2;
        int i8 = i5 >> 1;
        int i9 = i6 >> 1;
        float f2 = i7 - i8;
        float f3 = (((int) this.posY) - i3) - i9;
        rect.a = (int) (f2 * f);
        rect.b = (int) (f3 * f);
        rect.c = (int) ((i7 + i8) * f);
        rect.d = (int) ((r0 + i9) * f);
        graphicsEngine.b(texture, rect2, rect, j);
    }

    private void d() {
        GameEngine.getInstance().tileMap.enqueueScorchMark(this);
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: e */
    public void damageHeavyTank(float f) {
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void isValidAttackTarget(float f, boolean z) {
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    public void d(float f) {
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void updateAirUnitPhysics(float f) {
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeFloat(this.posX);
        gameOutputStream.writeFloat(this.posY);
        gameOutputStream.writeInt(this.type);
        gameOutputStream.writeInt(this.variant);
        gameOutputStream.writeInt(this.width);
        gameOutputStream.writeInt(this.height);
        gameOutputStream.writeEnumOrdinalOrMinusOne(this.markType);
        gameOutputStream.writeInt(this.frame);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        this.posX = gameInputStream.readFloat();
        this.posY = gameInputStream.readFloat();
        this.type = gameInputStream.readInt();
        this.variant = gameInputStream.readInt();
        this.width = gameInputStream.readInt();
        this.height = gameInputStream.readInt();
        if (gameInputStream.getProtocolVersion() >= 87) {
            this.markType = (m) gameInputStream.readEnumOrdinalOrNull(m.class);
            this.frame = gameInputStream.readInt();
        } else {
            this.markType = this.type == 2 ? m.nuke : m.normal;
            if (this.type == 2) {
                this.width = l.m();
                this.height = l.l();
            }
        }
        super.readFromStream(gameInputStream);
    }
}
