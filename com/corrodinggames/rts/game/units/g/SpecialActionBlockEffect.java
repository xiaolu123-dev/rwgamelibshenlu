package com.corrodinggames.rts.game.units.g;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.io.IOException;

/* renamed from: com.corrodinggames.rts.game.units.g.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/g/e.class */
public class SpecialActionBlockEffect extends AirUnitEffect {

    /* renamed from: b */
    int startTime;

    /* renamed from: c */
    ActionId blockedAction;

    public SpecialActionBlockEffect() {
        this.blockedAction = ActionId.NONE;
    }

    public SpecialActionBlockEffect(int i, ActionId actionId) {
        super(i);
        this.blockedAction = ActionId.NONE;
        this.blockedAction = actionId;
        this.startTime = GameEngine.getInstance().lastTick;
    }

    @Override // com.corrodinggames.rts.game.units.g.AirUnitEffect
    public AirUnitEffectType b() {
        return AirUnitEffectType.specialActionBlock;
    }

    public boolean a(ActionId actionId) {
        return this.blockedAction == ActionId.NONE || this.blockedAction == actionId;
    }

    public float c() {
        int i = this.effectId - this.startTime;
        if (i <= 0) {
            return 1.0f;
        }
        return (this.effectId - GameEngine.getInstance().lastTick) / i;
    }

    public static void a(UnitEntity unitEntity, ActionId actionId, int i) {
        AirUnitEffectManager.a(unitEntity, new SpecialActionBlockEffect(GameEngine.getInstance().lastTick + i, actionId));
    }

    public static int a(BaseUnit baseUnit, ActionId actionId) {
        SpecialActionBlockEffect specialActionBlockEffectB;
        if (!(baseUnit instanceof UnitEntity) || ((UnitEntity) baseUnit).bp == null || (specialActionBlockEffectB = b(baseUnit, actionId)) == null) {
            return 0;
        }
        return specialActionBlockEffectB.d();
    }

    public int d() {
        return this.effectId - GameEngine.getInstance().lastTick;
    }

    public static SpecialActionBlockEffect b(BaseUnit baseUnit, ActionId actionId) {
        m mVar;
        if (!(baseUnit instanceof UnitEntity) || (mVar = ((UnitEntity) baseUnit).bp) == null) {
            return null;
        }
        int i = GameEngine.getInstance().lastTick;
        SpecialActionBlockEffect specialActionBlockEffect = null;
        Object[] objArrA = mVar.a();
        for (int i2 = mVar.a - 1; i2 >= 0; i2--) {
            AirUnitEffect airUnitEffect = (AirUnitEffect) objArrA[i2];
            if (airUnitEffect instanceof SpecialActionBlockEffect) {
                SpecialActionBlockEffect specialActionBlockEffect2 = (SpecialActionBlockEffect) airUnitEffect;
                if (specialActionBlockEffect2.a(actionId) && specialActionBlockEffect2.effectId > i) {
                    i = specialActionBlockEffect2.effectId;
                    specialActionBlockEffect = specialActionBlockEffect2;
                }
            }
        }
        if (specialActionBlockEffect == null) {
            return null;
        }
        return specialActionBlockEffect;
    }

    @Override // com.corrodinggames.rts.game.units.g.AirUnitEffect
    public void a(UnitEntity unitEntity, GameOutputStream gameOutputStream) throws IOException {
        ActionId.serialize(gameOutputStream, this.blockedAction);
        gameOutputStream.writeInt(this.startTime);
        super.a(unitEntity, gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.g.AirUnitEffect
    public void a(UnitEntity unitEntity, GameInputStream gameInputStream) {
        this.blockedAction = ActionId.deserialize(gameInputStream);
        if (this.blockedAction == null) {
            this.blockedAction = ActionId.NONE;
        }
        this.startTime = gameInputStream.readInt();
        super.a(unitEntity, gameInputStream);
    }

    public static void c(BaseUnit baseUnit, ActionId actionId) {
        m mVar;
        if (!(baseUnit instanceof UnitEntity) || (mVar = ((UnitEntity) baseUnit).bp) == null) {
            return;
        }
        int i = GameEngine.getInstance().lastTick;
        Object[] objArrA = mVar.a();
        for (int i2 = mVar.a - 1; i2 >= 0; i2--) {
            AirUnitEffect airUnitEffect = (AirUnitEffect) objArrA[i2];
            if (airUnitEffect instanceof SpecialActionBlockEffect) {
                SpecialActionBlockEffect specialActionBlockEffect = (SpecialActionBlockEffect) airUnitEffect;
                if (actionId == ActionId.NONE || specialActionBlockEffect.a(actionId)) {
                    specialActionBlockEffect.effectId = i - 1;
                }
            }
        }
    }
}
