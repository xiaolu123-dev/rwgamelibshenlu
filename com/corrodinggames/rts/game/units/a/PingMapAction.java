package com.corrodinggames.rts.game.units.a;

import android.graphics.Rect;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.gameFramework.d.EffectManager;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.a.j */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/j.class */
public class PingMapAction extends AbstractUnitAction {
    public PingType a;
    static ArrayList b = new ArrayList();
    static Rect c;

    public PingMapAction() {
        this(PingType.normal);
    }

    public PingMapAction(PingType pingType) {
        super("c_6_" + pingType.name());
        this.a = pingType;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public int isActive(BaseUnit baseUnit, boolean z) {
        return -1;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: c */
    public int isConfirmed() {
        return 0;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public UnitTypeEnum getUnitType() {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    public ActionType e() {
        return ActionType.pingMap;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: f */
    public ActionDisplayType isAlsoSelected() {
        return ActionDisplayType.none;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: g */
    public boolean isHighPriority() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: a */
    public String isLocked() {
        return "Ping Map" + this.a.a();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: b */
    public String getCostForUnit() {
        return this.a.b();
    }

    public String K() {
        return this.a.c();
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: h_ */
    public boolean shouldShowDisplayText() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: s */
    public boolean isWaitingForTarget() {
        return true;
    }

    static {
        for (PingType pingType : PingType.values()) {
            b.add(new PingMapAction(pingType));
        }
        c = new Rect();
    }

    public static PingMapAction a(ActionId actionId) {
        Iterator it = b.iterator();
        while (it.hasNext()) {
            AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
            if (abstractUnitAction.isAvailableForUnit(actionId)) {
                return (PingMapAction) abstractUnitAction;
            }
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: q */
    public ArrayList isPurchase(BaseUnit baseUnit) {
        return b;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: j */
    public Texture getIconColor() {
        return EffectManager.effectTemplates[9].i;
    }

    @Override // com.corrodinggames.rts.game.units.a.AbstractUnitAction
    /* renamed from: v */
    public Rect getIconRect() {
        int iOrdinal = 7 + this.a.ordinal();
        c.a(29 * iOrdinal, 0, (29 * iOrdinal) + 28, 28);
        return c;
    }
}
