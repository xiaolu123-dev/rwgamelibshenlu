package com.corrodinggames.rts.game.units.custom.a;

import android.graphics.PointF;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.CustomUnitActionHandler;
import com.corrodinggames.rts.game.units.custom.CustomUnitAnimationReference;
import com.corrodinggames.rts.game.units.custom.CustomUnitDataField;
import com.corrodinggames.rts.game.units.custom.CustomUnitSpawnList;
import com.corrodinggames.rts.game.units.custom.LocaleString;
import com.corrodinggames.rts.game.units.custom.UnitTypeReference;
import com.corrodinggames.rts.game.units.custom.aj;
import com.corrodinggames.rts.game.units.custom.bh;
import com.corrodinggames.rts.game.units.custom.bl;
import com.corrodinggames.rts.game.units.custom.bn;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.m;

/* renamed from: com.corrodinggames.rts.game.units.custom.a.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/a/d.class */
public class CustomActionConfig {

    /* renamed from: a */
    public int id;

    /* renamed from: b */
    public String name;

    /* renamed from: c */
    public String displayName;

    /* renamed from: d */
    public aj description;

    /* renamed from: e */
    public UnitReference.UnitReferenceOrUnitType targetUnitType;

    /* renamed from: f */
    public UnitReference.UnitReferenceOrUnitType sourceUnitType;

    /* renamed from: g */
    public UnitReference.UnitReferenceOrUnitType relatedUnitType;

    /* renamed from: h */
    public LocaleString message;

    /* renamed from: i */
    public aj requiredUnitType;

    /* renamed from: k */
    public String stringId;

    /* renamed from: l */
    public UnitTypeReference spawnUnitType;

    /* renamed from: m */
    public CustomUnitDataField[] setUnitData;

    /* renamed from: n */
    public boolean addToBuildQueue;

    /* renamed from: o */
    public boolean isBuildAction;

    /* renamed from: q */
    public com.corrodinggames.rts.game.units.custom.d.b buildCost;

    /* renamed from: r */
    public com.corrodinggames.rts.game.units.custom.d.b resourceCost;

    /* renamed from: s */
    public AnimationSet animationSet;

    /* renamed from: t */
    public LogicBoolean displayCondition;

    /* renamed from: u */
    public LogicBoolean availableCondition;

    /* renamed from: v */
    public LogicBoolean enabledCondition;

    /* renamed from: w */
    public boolean showInBuildMenu;

    /* renamed from: x */
    public boolean disableInBuildMenu;

    /* renamed from: y */
    public boolean hideInBuildMenu;

    /* renamed from: z */
    public LogicBoolean highlightCondition;

    /* renamed from: A */
    public aj highlightText;

    /* renamed from: B */
    public LogicBoolean highlightColorCondition;

    /* renamed from: C */
    public aj highlightColor;

    /* renamed from: D */
    public LogicBoolean iconCondition;

    /* renamed from: E */
    public aj icon;

    /* renamed from: F */
    public LogicBoolean iconColorCondition;

    /* renamed from: G */
    public LogicBoolean iconColor;

    /* renamed from: H */
    public UnitTypeReference iconUnitType;

    /* renamed from: I */
    public UnitTypeReference iconUnitType2;

    /* renamed from: J */
    public UnitTypeReference iconUnitType3;

    /* renamed from: Q */
    public boolean isDefaultBuildCommand5;

    /* renamed from: R */
    public CustomUnitDataField[] setUnitData2;

    /* renamed from: V */
    public CustomUnitAnimationReference animationReference;

    /* renamed from: W */
    public Float animationSpeed;

    /* renamed from: X */
    public boolean isAnimation;

    /* renamed from: Y */
    public boolean isAnimation2;

    /* renamed from: Z */
    public boolean isAnimation3;

    /* renamed from: aa */
    public bn animation;

    /* renamed from: ab */
    public CustomUnitActionHandler actionHandler;

    /* renamed from: ad */
    public Float delay;

    /* renamed from: ae */
    public com.corrodinggames.rts.game.units.custom.d.b energyCost;

    /* renamed from: af */
    public com.corrodinggames.rts.game.units.custom.d.b energyCost2;

    /* renamed from: ag */
    public Integer energyCost3;

    /* renamed from: ah */
    public PointF offset;

    /* renamed from: ai */
    public LogicBoolean condition;

    /* renamed from: aj */
    public bh condition2;

    /* renamed from: ak */
    public int condition3;

    /* renamed from: al */
    public UnitMovementType condition4;

    /* renamed from: am */
    public com.corrodinggames.rts.game.units.custom.b.g condition5;

    /* renamed from: an */
    public LogicBoolean condition6;

    /* renamed from: ao */
    public LogicBoolean condition7;

    /* renamed from: ap */
    public CustomUnitActionHandler actionHandler2;

    /* renamed from: aq */
    public CustomUnitActionHandler actionHandler3;

    /* renamed from: ar */
    public LogicBoolean condition8;

    /* renamed from: as */
    public CustomUnitSpawnList spawnList;

    /* renamed from: at */
    public CustomUnitSpawnList spawnList2;

    /* renamed from: au */
    public bl spawnList3;

    /* renamed from: av */
    public bl spawnList4;

    /* renamed from: aw */
    public bl spawnList5;

    /* renamed from: ax */
    public bl spawnList6;

    /* renamed from: ay */
    public Texture texture;

    /* renamed from: az */
    public Texture texture2;

    /* renamed from: aA */
    public int texture3;

    /* renamed from: aB */
    public LogicBoolean condition9;

    /* renamed from: aC */
    public UnitReference.UnitReferenceOrUnitType unitType;

    /* renamed from: aD */
    public boolean isUnitType;

    /* renamed from: aE */
    public boolean isUnitType2;

    /* renamed from: aF */
    public LogicBoolean condition10;

    /* renamed from: aH */
    public LogicBoolean condition11;

    /* renamed from: aI */
    public boolean isCondition;

    /* renamed from: aJ */
    public int condition12;

    /* renamed from: aK */
    public boolean isCondition2;

    /* renamed from: aL */
    public String condition13;

    /* renamed from: j */
    public ActionType queueType = ActionType.popupQueue;

    /* renamed from: p */
    public float buildTime = -999.0f;

    /* renamed from: K */
    public boolean isDefaultAction = false;

    /* renamed from: L */
    public boolean isDefaultBuildCommand = false;

    /* renamed from: M */
    public boolean isDefaultBuildCommand2 = true;

    /* renamed from: N */
    public boolean isQueueUnitCommand = true;

    /* renamed from: O */
    public boolean isDefaultBuildCommand3 = false;

    /* renamed from: P */
    public boolean isDefaultBuildCommand4 = false;

    /* renamed from: S */
    public float cooldownTime = 0.01f;

    /* renamed from: T */
    public boolean autoRepeat = false;

    /* renamed from: U */
    public boolean autoRepeat2 = false;
    public m ac = new m();
    public ActionDisplayType aG = ActionDisplayType.queueUnit;
    public BuildType aM = BuildType.build;
    public ActionType aN = ActionType.auto;

    public String a() {
        if (this.description != null) {
            return this.description.b();
        }
        return this.displayName;
    }
}
