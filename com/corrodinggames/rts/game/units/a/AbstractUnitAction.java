package com.corrodinggames.rts.game.units.a;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.a.ActionType;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.g.SpecialActionBlockEffect;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.KeyBinding;
import com.corrodinggames.rts.gameFramework.f.GameInterfaceRenderer;
import com.corrodinggames.rts.gameFramework.f.ae;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.a.s */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/s.class */
public abstract class AbstractUnitAction implements Comparable {

    /* renamed from: g */
    public float sortOrder = -999.0f;

    /* renamed from: h */
    public UnitAction unitAction = UnitAction.a;

    /* renamed from: i */
    public static final ActionId NONE_ACTION_ID = ActionId.NONE;

    /* renamed from: a */
    private ActionId actionId;

    /* renamed from: b */
    private com.corrodinggames.rts.game.units.custom.d.b cost;

    /* renamed from: b */
    public abstract String getCostForUnit();

    /* renamed from: a */
    public abstract String isLocked();

    /* renamed from: c */
    public abstract int isConfirmed();

    /* renamed from: b */
    public abstract int isActive(BaseUnit baseUnit, boolean z);

    /* renamed from: i */
    public abstract UnitType getUnitType();

    /* renamed from: g */
    public abstract boolean isHighPriority();

    public abstract ActionType e();

    /* renamed from: f */
    public abstract ActionDisplayType isAlsoSelected();

    /* renamed from: m_ */
    public float getSortOrder() {
        if (this instanceof SetRallyAction) {
            return -100.0f;
        }
        if (this.sortOrder != -999.0f) {
            return this.sortOrder;
        }
        if (getUnitType() != null && isHighPriority()) {
            return r0.getBuildPoints();
        }
        return 1.0f;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractUnitAction abstractUnitAction) {
        if (abstractUnitAction == null) {
            return 0;
        }
        float sortOrder = getSortOrder() - abstractUnitAction.getSortOrder();
        if (sortOrder < 0.0f) {
            return -1;
        }
        return sortOrder > 0.0f ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass() || !this.actionId.equals(((AbstractUnitAction) obj).actionId)) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public static final boolean getBuildQueueCount(ActionId actionId) {
        if (actionId == null || actionId == NONE_ACTION_ID) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static final boolean isMove(ActionId actionId) {
        return !getBuildQueueCount(actionId);
    }

    /* renamed from: a */
    public static boolean onTargetSelected(AbstractUnitAction abstractUnitAction, AbstractUnitAction abstractUnitAction2) {
        return abstractUnitAction == abstractUnitAction2;
    }

    /* renamed from: d */
    public final boolean isAvailableForUnit(ActionId actionId) {
        return this.actionId == actionId;
    }

    public AbstractUnitAction(int i) {
        canAfford(String.valueOf(i));
    }

    public AbstractUnitAction(String str) {
        canAfford(str);
    }

    public AbstractUnitAction(ActionId actionId) {
        getDescriptionForUnit(actionId);
    }

    /* renamed from: a */
    public final void canAfford(String str) {
        this.actionId = ActionId.isSameInstance(str);
    }

    /* renamed from: e */
    public final void getDescriptionForUnit(ActionId actionId) {
        this.actionId = actionId;
    }

    /* renamed from: N */
    public final ActionId getActionId() {
        return this.actionId;
    }

    /* renamed from: z */
    public ActionId getQueueId() {
        return getActionId();
    }

    /* renamed from: O */
    public final String getActionIdString() {
        if (this.actionId == null) {
            return "<null index>";
        }
        return this.actionId.getId();
    }

    /* renamed from: P */
    public AnimationSet getAnimationSet() {
        return null;
    }

    /* renamed from: d */
    public String isVisible(BaseUnit baseUnit) {
        return getCostForUnit();
    }

    /* renamed from: e */
    public String getProducedUnitType(BaseUnit baseUnit) {
        return isLocked();
    }

    /* renamed from: B */
    public com.corrodinggames.rts.game.units.custom.d.b getDisplayText() {
        com.corrodinggames.rts.game.units.custom.d.b bVarA = this.unitAction.a();
        if (bVarA != null) {
            return bVarA;
        }
        int iIsConfirmed = isConfirmed();
        if (iIsConfirmed == 0) {
            return com.corrodinggames.rts.game.units.custom.d.b.a;
        }
        if (this.cost == null || this.cost.a() != iIsConfirmed) {
            this.cost = com.corrodinggames.rts.game.units.custom.d.b.a(iIsConfirmed);
        }
        return this.cost;
    }

    /* renamed from: r_ */
    public com.corrodinggames.rts.game.units.custom.d.b getAdditionalCost() {
        if (this.unitAction.b() != null) {
            return this.unitAction.b();
        }
        return null;
    }

    /* renamed from: n_ */
    public boolean isQueuable() {
        return false;
    }

    /* renamed from: g */
    public boolean isNotAvailable(BaseUnit baseUnit) {
        return this.unitAction.b(baseUnit);
    }

    /* renamed from: j */
    public String getIcon(BaseUnit baseUnit) {
        return this.unitAction.c(baseUnit);
    }

    /* renamed from: a */
    public void isPickAction(BaseUnit baseUnit, BaseUnit baseUnit2) {
        this.unitAction.a(baseUnit, baseUnit2);
    }

    /* renamed from: d */
    public boolean getDisplayTextWithQueueCount(BaseUnit baseUnit, boolean z) {
        return true;
    }

    /* renamed from: k */
    public boolean isSingleUse(BaseUnit baseUnit) {
        return false;
    }

    /* renamed from: l */
    public boolean isTargetingAction(BaseUnit baseUnit) {
        return false;
    }

    /* renamed from: a */
    public boolean drawTooltip(BaseUnit baseUnit, boolean z) {
        if (isNotAvailable(baseUnit) || SpecialActionBlockEffect.a(baseUnit, getActionId()) > 0) {
            return false;
        }
        if (z) {
            return getDisplayText().c(baseUnit, getOptions());
        }
        return getDisplayText().b(baseUnit);
    }

    /* renamed from: r */
    public boolean isAvailable(BaseUnit baseUnit) {
        return canUpgrade(baseUnit);
    }

    /* renamed from: u */
    public boolean isActivated(BaseUnit baseUnit) {
        return this.unitAction.a(baseUnit);
    }

    /* renamed from: b */
    public boolean canUpgrade(BaseUnit baseUnit) {
        return this.unitAction.a(baseUnit, false);
    }

    /* renamed from: a */
    public boolean appendTooltip(BaseUnit baseUnit, PlayerTeam playerTeam) {
        return false;
    }

    /* renamed from: u */
    public boolean isGuiBlinking() {
        return false;
    }

    /* renamed from: h */
    public boolean getIconForUnit() {
        return false;
    }

    /* renamed from: C */
    public boolean getCost() {
        return false;
    }

    /* renamed from: D */
    public boolean getDisplayTextForUnit() {
        return true;
    }

    /* renamed from: A */
    public boolean getDescription() {
        return false;
    }

    /* renamed from: y */
    public UnitType getAttachedUnitType() {
        return null;
    }

    /* renamed from: E */
    public UnitType getActionType() {
        return null;
    }

    /* renamed from: F */
    public boolean getDisplayType() {
        return false;
    }

    /* renamed from: t */
    public int getQueueSize() {
        return 1;
    }

    /* renamed from: o */
    public boolean isCancel() {
        return false;
    }

    /* renamed from: m */
    public boolean getEnergyCost(BaseUnit baseUnit) {
        return false;
    }

    /* renamed from: n */
    public boolean isSecondary(BaseUnit baseUnit) {
        return false;
    }

    /* renamed from: v */
    public ActionType getActionTypeForUnit(BaseUnit baseUnit) {
        return null;
    }

    public String d() {
        String costForUnit = null;
        GameEngine gameEngine = GameEngine.getInstance();
        int i = 0;
        BaseUnit[] baseUnitArrA = gameEngine.gameUI.selectedUnitsList.a();
        int size = gameEngine.gameUI.selectedUnitsList.size();
        for (int i2 = 0; i2 < size; i2++) {
            BaseUnit baseUnit = baseUnitArrA[i2];
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (costForUnit == null) {
                    costForUnit = isVisible(unitEntity);
                }
                int iIsActive = isActive(unitEntity, true);
                if (iIsActive != -1 && iIsActive != 0) {
                    i += iIsActive;
                }
            }
        }
        if (costForUnit == null) {
            costForUnit = getCostForUnit();
        }
        if (i != -1 && i != 0) {
            costForUnit = costForUnit + " (" + i + ")";
        }
        return costForUnit;
    }

    /* renamed from: h_ */
    public boolean shouldShowDisplayText() {
        return true;
    }

    /* renamed from: w */
    public String getDisplayTextForUnitWithQueueCount(BaseUnit baseUnit) {
        return isVisible(baseUnit);
    }

    /* renamed from: a */
    public void isWaiting(BaseUnit baseUnit, ae aeVar, Paint paint, Paint paint2) {
        String displayTextForUnitWithQueueCount;
        Paint paint3 = aeVar.g;
        if (paint != null) {
            aeVar.a(paint);
        }
        if (shouldShowDisplayText() && (displayTextForUnitWithQueueCount = getDisplayTextForUnitWithQueueCount(baseUnit)) != null && !displayTextForUnitWithQueueCount.equals(VariableScope.nullOrMissingString)) {
            aeVar.b(displayTextForUnitWithQueueCount);
        }
        if (paint != null) {
            aeVar.a(paint3);
        }
        ActionDisplayType actionDisplayTypeIsAlsoSelected = isAlsoSelected();
        com.corrodinggames.rts.game.units.custom.d.b displayText = getDisplayText();
        if (!displayText.c() && actionDisplayTypeIsAlsoSelected != ActionDisplayType.infoOnlyStockpile) {
            aeVar.b(" (");
            BaseUnit baseUnit2 = null;
            int iE = 0;
            if (paint2 != null) {
                baseUnit2 = baseUnit;
                iE = paint2.e();
            }
            displayText.a(aeVar, false, true, 5, true, baseUnit2, iE);
            aeVar.b(")");
        }
        com.corrodinggames.rts.game.units.custom.d.b additionalCost = getAdditionalCost();
        if (additionalCost != null && !additionalCost.c() && actionDisplayTypeIsAlsoSelected != ActionDisplayType.infoOnlyStockpile) {
            aeVar.b(" (");
            additionalCost.a(aeVar, false, true, 5, true, null, 0);
            aeVar.b(")");
        }
    }

    /* renamed from: a */
    public void onPurchase(BaseUnit baseUnit, ae aeVar) {
        String strA = GameInterfaceRenderer.a(this, false);
        if (strA != null && !VariableScope.nullOrMissingString.equals(strA)) {
            aeVar.b("\n" + strA.trim());
        }
        String producedUnitType = getProducedUnitType(baseUnit);
        if (producedUnitType != null && !VariableScope.nullOrMissingString.equals(producedUnitType)) {
            aeVar.b("\n" + producedUnitType.trim());
        }
    }

    /* renamed from: c */
    public boolean onClicked(BaseUnit baseUnit, boolean z) {
        return false;
    }

    /* renamed from: f */
    public void onConfirmed(BaseUnit baseUnit) {
    }

    /* renamed from: j */
    public Texture getIconColor() {
        if (isAlsoSelected() == ActionDisplayType.upgrade) {
            return GameEngine.getInstance().gameUI.bk;
        }
        return null;
    }

    /* renamed from: h */
    public Texture isShowingNotEnoughEnergy(BaseUnit baseUnit) {
        return null;
    }

    /* renamed from: J */
    public int getNotAvailableReason() {
        return Color.a(100, 255, 255, 255);
    }

    /* renamed from: v */
    public Rect getIconRect() {
        return null;
    }

    /* renamed from: i */
    public BaseUnit isShowingNotEnoughResources(BaseUnit baseUnit) {
        return null;
    }

    /* renamed from: s */
    public boolean shouldShowProgress(BaseUnit baseUnit) {
        return true;
    }

    /* renamed from: t */
    public boolean shouldShowCount(BaseUnit baseUnit) {
        return true;
    }

    /* renamed from: a */
    public boolean isTargetingGround(BaseUnit baseUnit) {
        return this.unitAction.d(baseUnit);
    }

    /* renamed from: s */
    public boolean isWaitingForTarget() {
        return false;
    }

    /* renamed from: o */
    public boolean isAvailableAndVisible(BaseUnit baseUnit) {
        return true;
    }

    /* renamed from: G */
    public boolean isBuildOption() {
        return false;
    }

    public void c(BaseUnit baseUnit) {
    }

    /* renamed from: l */
    public float getBuildSpeed() {
        return 1.0f;
    }

    /* renamed from: m */
    public int getKeyBinding() {
        return -1;
    }

    /* renamed from: H */
    public boolean isAttack() {
        return false;
    }

    /* renamed from: I */
    public boolean getTargetUnit() {
        return false;
    }

    /* renamed from: x */
    public boolean isRightClickAction() {
        return false;
    }

    /* renamed from: p */
    public float getProgress(BaseUnit baseUnit) {
        return -1.0f;
    }

    /* renamed from: q */
    public ArrayList isPurchase(BaseUnit baseUnit) {
        return null;
    }

    /* renamed from: M */
    public KeyBinding isPrimary() {
        return null;
    }

    /* renamed from: o_ */
    public boolean isLockedAndDisabled() {
        return false;
    }

    /* renamed from: Q */
    public boolean getOptions() {
        return false;
    }

    public void a(UnitEntity unitEntity) {
    }

    public boolean a(float f, float f2) {
        return false;
    }

    /* renamed from: p */
    public boolean isInstant() {
        return false;
    }
}
