package com.corrodinggames.rts.game.units.custom.logicBooleans;

import android.graphics.PointF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.q;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitEventData;
import com.corrodinggames.rts.game.units.custom.UnitTypeReference;
import com.corrodinggames.rts.game.units.custom.b.n;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBooleanLoader;
import com.corrodinggames.rts.game.units.f.i;
import com.corrodinggames.rts.game.units.t;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import com.corrodinggames.rts.gameFramework.utility.al;
import com.corrodinggames.rts.gameFramework.utility.am;
import com.corrodinggames.rts.gameFramework.utility.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference.class */
public abstract class UnitReference extends LogicBoolean implements Cloneable {
    public static final SelfUnitReference selfUnitReference = new SelfUnitReference();
    static HashMap referenceTypes = new HashMap();
    static final LogicBooleanLoader.LogicBooleanContext unitContextChangingContext;
    static final LogicBooleanLoader.LogicBooleanContext placeholderUnitContext;

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$UnitContextChangingContext.class */
    public class UnitContextChangingContext extends LogicBooleanLoader.LogicBooleanContextWithDefault {
    }

    public abstract BaseUnit getSingleRaw(UnitEntity unitEntity);

    static {
        addUnitReferenceType(new AttachmentUnitReference(), "attachment");
        addUnitReferenceType(new ParentUnitReference(), "parent");
        addUnitReferenceType(new TransportingUnitReference(), "transporting");
        addUnitReferenceType(new ActiveWaypointTargetReference(), "activeWaypointTarget");
        addUnitReferenceType(new AttackingReference(), "attacking");
        addUnitReferenceType(new Memory1UnitReference(), "customTarget1");
        addUnitReferenceType(new Memory2UnitReference(), "customTarget2");
        addUnitReferenceType(new LastDamagedByUnitReference(), "lastDamagedBy");
        addUnitReferenceType(new NearestUnitReference(), "nearestUnit");
        addUnitReferenceType(new FirstUnitReference(), "globalSearchForFirstUnit");
        addUnitReferenceType(new NullUnitReference(), "nullUnit");
        addUnitReferenceType(new NullUnitReference(), "null");
        addUnitReferenceType(new GetOffsetAbsolute(), "getOffsetAbsolute");
        addUnitReferenceType(new GetOffsetRelative(), "getOffsetRelative");
        addUnitReferenceType(new GetAsMarker(), "getAsMarker");
        addUnitReferenceType(new ThisActionTargetReference(), "thisActionTarget");
        addUnitReferenceType(new EventSourceReference(), "eventSource");
        unitContextChangingContext = new UnitContextChangingContext();
        placeholderUnitContext = new UnitContextChangingContext();
    }

    public final BaseUnit get(BaseUnit baseUnit) {
        if (!(baseUnit instanceof UnitEntity)) {
            return null;
        }
        return getSingleRaw((UnitEntity) baseUnit);
    }

    public final BaseUnit get(UnitEntity unitEntity) {
        return getSingleRaw(unitEntity);
    }

    public final BaseUnit getRealUnitOnly(UnitEntity unitEntity) {
        BaseUnit singleRaw = getSingleRaw(unitEntity);
        if (singleRaw instanceof t) {
            return null;
        }
        return singleRaw;
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public void forMeta(CustomUnitConfig customUnitConfig) {
    }

    static void addUnitReferenceType(UnitReference unitReference, String... strArr) {
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            referenceTypes.put(lowerCase, unitReference);
            if (!lowerCase.replace("self.", "subject.").equals(lowerCase)) {
            }
        }
    }

    public static UnitReferenceOrUnitType parseUnitTypeOrReferenceFromConf(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, UnitReferenceOrUnitType unitReferenceOrUnitType) {
        return parseUnitTypeOrReference(customUnitConfig, iniFile.getString(str, str2, (String) null), str, str2, unitReferenceOrUnitType);
    }

    public static UnitReferenceOrUnitType parseUnitTypeOrReference(CustomUnitConfig customUnitConfig, String str, String str2, String str3, UnitReferenceOrUnitType unitReferenceOrUnitType) {
        if (str == null) {
            return unitReferenceOrUnitType;
        }
        String strTrim = str.trim();
        if (VariableScope.nullOrMissingString.equals(strTrim) || "NONE".equalsIgnoreCase(strTrim)) {
            return unitReferenceOrUnitType;
        }
        if (strTrim.toLowerCase(Locale.ROOT).startsWith("unitref ")) {
            return new UnitReferenceOrUnitType(parseUnitReference(customUnitConfig, strTrim, str2, str3, null, true));
        }
        UnitTypeReference unitTypeReferenceA = customUnitConfig.a(strTrim, str3, str2);
        if (unitTypeReferenceA != null) {
            unitTypeReferenceA.f = true;
        }
        return new UnitReferenceOrUnitType(unitTypeReferenceA);
    }

    public static UnitReference parseUnitReferenceFromConf(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2, UnitReference unitReference) {
        return parseUnitReference(customUnitConfig, iniFile.getString(str, str2, (String) null), str, str2, unitReference, false);
    }

    public static UnitReference parseUnitReference(CustomUnitConfig customUnitConfig, String str, String str2, String str3, UnitReference unitReference, boolean z) throws bo {
        if (str == null) {
            return unitReference;
        }
        String strTrim = str.trim();
        if (VariableScope.nullOrMissingString.equals(strTrim) || "NONE".equalsIgnoreCase(strTrim)) {
            return unitReference;
        }
        String lowerCase = strTrim.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith("unitref ")) {
            lowerCase = lowerCase.substring("unitref ".length()).trim();
        }
        if (lowerCase.equals("self")) {
            return selfUnitReference;
        }
        if (lowerCase.indexOf("(") == -1) {
            lowerCase.length();
        } else if (lowerCase.indexOf(")") != lowerCase.length() - 1) {
            throw new bo("[" + str2 + "]" + str3 + " UnitReference: Unexpected format for: '" + lowerCase + "'");
        }
        try {
            UnitReference singleUnitReferenceBlock = parseSingleUnitReferenceBlock(customUnitConfig, lowerCase);
            if (singleUnitReferenceBlock == null) {
                throw new RuntimeException("Unknown function:'" + lowerCase + "'");
            }
            return singleUnitReferenceBlock;
        } catch (RuntimeException e) {
            throw new RuntimeException("[" + str2 + "]" + str3 + " UnitReference error: " + e.getMessage() + ", [parsing: '" + lowerCase + "']", e);
        }
    }

    public static UnitReference parseSingleUnitReferenceElement(CustomUnitConfig customUnitConfig, String str) {
        String lowerCase = str.split("\\(")[0].trim().toLowerCase(Locale.ROOT);
        UnitReference unitReference = (UnitReference) referenceTypes.get(lowerCase);
        if (unitReference == null) {
            return null;
        }
        String strTrim = str.substring(lowerCase.length()).trim();
        if (strTrim.equals(VariableScope.nullOrMissingString)) {
            strTrim = "()";
        }
        if (!strTrim.startsWith("(") || !strTrim.endsWith(")")) {
            throw new RuntimeException("Failed to parse unit reference arguments for:'" + str + "'");
        }
        UnitReference unitReferenceWith = unitReference.with(customUnitConfig, strTrim.substring(1, strTrim.length() - 1).trim(), lowerCase);
        if (unitReferenceWith instanceof NullUnitReference) {
        }
        return unitReferenceWith;
    }

    public static UnitReference parseSingleUnitReferenceBlock(CustomUnitConfig customUnitConfig, String str) {
        int iB = al.b(str);
        if (iB != 0) {
            if (iB > 0) {
                throw new RuntimeException("Brackets unbalanced for: '" + str + "'. A '(' was not closed.");
            }
            if (iB < 0) {
                throw new RuntimeException("Brackets unbalanced for: '" + str + "'. Too many ')'.");
            }
        }
        String strBreakOuterLayerBrackets = LogicBooleanLoader.breakOuterLayerBrackets(str.trim());
        String[] strArrB = al.b(strBreakOuterLayerBrackets, ".", false);
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (String str2 : strArrB) {
            if (str2.equalsIgnoreCase("self")) {
                z = true;
            } else {
                UnitReference singleUnitReferenceElement = parseSingleUnitReferenceElement(customUnitConfig, str2);
                if (singleUnitReferenceElement == null) {
                    throw new RuntimeException("Unknown unit reference:'" + str2 + "'");
                }
                arrayList.add(singleUnitReferenceElement);
            }
        }
        if (arrayList.size() == 0) {
            if (z) {
                return selfUnitReference;
            }
            throw new RuntimeException("Unexpected unit reference:'" + strBreakOuterLayerBrackets + "'");
        }
        if (arrayList.size() == 1) {
            return (UnitReference) arrayList.get(0);
        }
        return new ChainedUnitReference((UnitReference[]) arrayList.toArray(new UnitReference[0]));
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public UnitReference with(String str) {
        return with((CustomUnitConfig) null, str, (String) null);
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public UnitReference with(CustomUnitConfig customUnitConfig, String str, String str2) {
        try {
            UnitReference unitReference = (UnitReference) clone();
            unitReference.forMeta(customUnitConfig);
            unitReference.setArgumentsRaw(str, customUnitConfig, str2);
            return unitReference;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public boolean read(UnitEntity unitEntity) {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public BaseUnit readUnit(UnitEntity unitEntity) {
        return getSingleRaw(unitEntity);
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public LogicBoolean.ReturnType getReturnType() {
        return LogicBoolean.ReturnType.unit;
    }

    public String getClassDebugName() {
        return "<unit reference>";
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public String getMatchFailReasonForPlayer(UnitEntity unitEntity) {
        return getClassDebugName() + "(" + BaseUnit.serialize(getSingleRaw(unitEntity)) + ")";
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$ChainedUnitReference.class */
    public class ChainedUnitReference extends UnitReference {
        UnitReference[] chain;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        ChainedUnitReference(UnitReference[] unitReferenceArr) {
            this.chain = unitReferenceArr;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [com.corrodinggames.rts.game.units.am] */
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            UnitReference[] unitReferenceArr = this.chain;
            UnitEntity unitEntity2 = unitEntity;
            LogicBoolean.externalUnitContext = unitEntity;
            for (UnitReference unitReference : unitReferenceArr) {
                unitEntity2 = unitReference.get((BaseUnit) unitEntity2);
                if (unitEntity2 == null) {
                    return null;
                }
            }
            LogicBoolean.externalUnitContext = null;
            return unitEntity2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v25, types: [com.corrodinggames.rts.game.units.am] */
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public String getMatchFailReasonForPlayer(UnitEntity unitEntity) {
            UnitReference[] unitReferenceArr = this.chain;
            UnitEntity unitEntity2 = unitEntity;
            if (unitEntity2 instanceof UnitEntity) {
                LogicBoolean.externalUnitContext = unitEntity2;
            }
            String str = VariableScope.nullOrMissingString + "[";
            int i = 0;
            while (true) {
                if (i >= unitReferenceArr.length) {
                    break;
                }
                str = str + unitReferenceArr[i].getMatchFailReasonForPlayer(unitEntity);
                if (i != unitReferenceArr.length - 1) {
                    str = str + ",";
                }
                unitEntity2 = unitReferenceArr[i].get((BaseUnit) unitEntity2);
                if (unitEntity2 != null) {
                    i++;
                } else {
                    str = str + "<null>";
                    break;
                }
            }
            LogicBoolean.externalUnitContext = null;
            return str + "]";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$AttachmentUnitReference.class */
    public class AttachmentUnitReference extends UnitReference {
        CustomUnitConfig meta;
        AnimationTag _withTag;
        short attachmentId = -1;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public void validate(String str, String str2, String str3, LogicBooleanLoader.LogicBooleanContext logicBooleanContext, boolean z) {
            super.validate(str, str2, str3, logicBooleanContext, z);
            if (logicBooleanContext != null && logicBooleanContext != LogicBooleanLoader.defaultContextReader && this.attachmentId != -1) {
                throw new BooleanParseException("Function:" + str + " only supports use with 'self.' when using 'slot'");
            }
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public void forMeta(CustomUnitConfig customUnitConfig) {
            if (customUnitConfig == null) {
                throw new am("AttachmentUnitReference requires metadata");
            }
            this.meta = customUnitConfig;
        }

        @LogicBoolean.Parameter
        public void withTag(String str) {
            this._withTag = AnimationTag.c(str);
        }

        @LogicBoolean.Parameter
        public void slot(String str) {
            n nVarI = this.meta.i(str);
            if (nVarI == null) {
                throw new am("No attachment slot with name: " + str + " found");
            }
            this.attachmentId = nVarI.a();
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            if (!(unitEntity instanceof CustomUnit)) {
                return null;
            }
            CustomUnit customUnit = (CustomUnit) unitEntity;
            if (customUnit.C == null) {
                return null;
            }
            Object[] objArrA = customUnit.C.a();
            for (int i = customUnit.C.a - 1; i >= 0; i--) {
                UnitEntity unitEntity2 = (UnitEntity) objArrA[i];
                if (unitEntity2 != null && (this.attachmentId == -1 || i == this.attachmentId)) {
                    if (this._withTag != null) {
                        if (!AnimationTag.a(this._withTag, unitEntity2.getUnitCombatAnimation())) {
                        }
                    }
                    return unitEntity2;
                }
            }
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "attachment";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$TransportingUnitReference.class */
    public class TransportingUnitReference extends UnitReference {
        CustomUnitConfig meta;

        @LogicBoolean.Parameter
        public int slot = -1;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public void forMeta(CustomUnitConfig customUnitConfig) {
            if (customUnitConfig == null) {
                throw new am("TransportingUnitReference requires metadata");
            }
            this.meta = customUnitConfig;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            BaseUnit baseUnit = null;
            m transportedUnitsList = unitEntity.getTransportedUnitsList();
            if (transportedUnitsList != null) {
                if (this.slot == -1) {
                    if (transportedUnitsList.size() > 0) {
                        baseUnit = (BaseUnit) transportedUnitsList.get(0);
                    }
                } else if (this.slot >= 0 && this.slot < transportedUnitsList.size()) {
                    baseUnit = (BaseUnit) transportedUnitsList.get(this.slot);
                }
            }
            return baseUnit;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "transporting";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$ParentUnitReference.class */
    public class ParentUnitReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            return unitEntity.dr();
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public String getMatchFailReasonForPlayer(UnitEntity unitEntity) {
            return "parent";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$Memory1UnitReference.class */
    public class Memory1UnitReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            BaseUnit baseUnit = unitEntity.unitTarget2;
            if (baseUnit == null || baseUnit.isDestroyed) {
                return null;
            }
            return baseUnit;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "customTarget1";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$Memory2UnitReference.class */
    public class Memory2UnitReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            BaseUnit baseUnit = unitEntity.unitTarget3;
            if (baseUnit == null || baseUnit.isDestroyed) {
                return null;
            }
            return baseUnit;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "customTarget2";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$LastDamagedByUnitReference.class */
    public class LastDamagedByUnitReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            BaseUnit baseUnit = unitEntity.unitTarget1;
            if (baseUnit == null || baseUnit.isDestroyed) {
                return null;
            }
            return baseUnit;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "lastDamagedBy";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$NearestUnitReference.class */
    public class NearestUnitReference extends UnitReference {
        public AnimationTag _withTag;
        public AnimationTag _withoutTag;

        @LogicBoolean.Parameter
        public boolean incompleteBuildings;
        public static final HandleCallbackNearest handleCallbackNearest = new HandleCallbackNearest();
        public float withinRange = 500.0f;
        public float withinRangeSq = this.withinRange * this.withinRange;
        public q relation = q.any;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "NearestUnit";
        }

        @LogicBoolean.Parameter
        public void withinRange(float f) {
            if (f > 1500.0f) {
                throw new am("NearestUnit distance cannot be over 1500 is: " + f);
            }
            this.withinRange = f;
            this.withinRangeSq = f * f;
        }

        @LogicBoolean.Parameter
        public void withTag(String str) {
            this._withTag = AnimationTag.c(str);
        }

        @LogicBoolean.Parameter
        public void withoutTag(String str) {
            this._withoutTag = AnimationTag.c(str);
        }

        @LogicBoolean.Parameter
        public void relation(String str) {
            try {
                this.relation = (q) IniFile.parseEnum(str, q.any, q.class);
            } catch (bo e) {
                throw new am(e.getMessage(), e);
            }
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            handleCallbackNearest.nearest = null;
            handleCallbackNearest.withinRangeSq = this.withinRangeSq;
            handleCallbackNearest.tag = this._withTag;
            handleCallbackNearest.withoutTag = this._withoutTag;
            handleCallbackNearest.incompleteBuildings = this.incompleteBuildings;
            handleCallbackNearest.relation = this.relation;
            GameEngine.getInstance().unitSpatialIndex.a(unitEntity.posX, unitEntity.posY, this.withinRange, unitEntity, 0.0f, handleCallbackNearest);
            return handleCallbackNearest.nearest;
        }

        /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$NearestUnitReference$HandleCallbackNearest.class */
        public class HandleCallbackNearest extends i {
            public AnimationTag tag;
            public AnimationTag withoutTag;
            public float withinRangeSq;
            public boolean incompleteBuildings;
            public q relation = q.any;
            public BaseUnit nearest;

            @Override // com.corrodinggames.rts.game.units.f.i
            public void setup(UnitEntity unitEntity, float f) {
            }

            @Override // com.corrodinggames.rts.game.units.f.i
            public int excludeTeam(UnitEntity unitEntity) {
                return -3;
            }

            @Override // com.corrodinggames.rts.game.units.f.i
            public PlayerTeam onlyEnemiesOfTeam(UnitEntity unitEntity) {
                return null;
            }

            @Override // com.corrodinggames.rts.game.units.f.i
            public PlayerTeam onlyTeam(UnitEntity unitEntity) {
                return null;
            }

            @Override // com.corrodinggames.rts.game.units.f.j
            public void callback(UnitEntity unitEntity, float f, BaseUnit baseUnit) {
                if ((this.relation != q.any && !unitEntity.team.a(this.relation, baseUnit.team)) || unitEntity == baseUnit) {
                    return;
                }
                AnimationSet unitCombatAnimation = baseUnit.getUnitCombatAnimation();
                if (this.tag == null || (unitCombatAnimation != null && AnimationTag.a(this.tag, unitCombatAnimation))) {
                    float fDistanceSq = Utility.distanceSq(unitEntity.posX, unitEntity.posY, baseUnit.posX, baseUnit.posY);
                    if (fDistanceSq < this.withinRangeSq) {
                        if (baseUnit.deceleration < 1.0f && !this.incompleteBuildings) {
                            return;
                        }
                        if (this.withoutTag != null && unitCombatAnimation != null && AnimationTag.a(this.withoutTag, unitCombatAnimation)) {
                            return;
                        }
                        this.withinRangeSq = fDistanceSq;
                        this.nearest = baseUnit;
                    }
                }
            }
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$FirstUnitReference.class */
    public class FirstUnitReference extends UnitReference {
        public AnimationTag _withTag;
        public q relation = q.any;

        @LogicBoolean.Parameter
        public boolean incompleteBuildings;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "globalSearchForFirstUnit";
        }

        @LogicBoolean.Parameter
        public void withTag(String str) {
            this._withTag = AnimationTag.c(str);
        }

        @LogicBoolean.Parameter
        public void relation(String str) {
            try {
                this.relation = (q) IniFile.parseEnum(str, (Enum) null, q.class);
            } catch (bo e) {
                throw new am(e.getMessage(), e);
            }
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
            int size = BaseUnit.bE.size();
            for (int i = 0; i < size; i++) {
                BaseUnit baseUnit = baseUnitArrA[i];
                if ((this.relation == q.any || unitEntity.team.a(this.relation, baseUnit.team)) && unitEntity != baseUnit) {
                    AnimationSet unitCombatAnimation = baseUnit.getUnitCombatAnimation();
                    if ((this._withTag == null || (unitCombatAnimation != null && AnimationTag.a(this._withTag, unitCombatAnimation))) && (baseUnit.deceleration >= 1.0f || this.incompleteBuildings)) {
                        return baseUnit;
                    }
                }
            }
            return null;
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$PlaceholderUnitReference.class */
    public abstract class PlaceholderUnitReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public LogicBooleanLoader.LogicBooleanContext createContext() {
            return UnitReference.placeholderUnitContext;
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$GetOffsetAbsolute.class */
    public class GetOffsetAbsolute extends PlaceholderUnitReference {

        @LogicBoolean.Parameter(type = LogicBoolean.ReturnType.number, positional = 0)
        public LogicBoolean x = LogicBoolean.StaticValueBoolean.static_0;

        @LogicBoolean.Parameter(type = LogicBoolean.ReturnType.number, positional = 1)
        public LogicBoolean y = LogicBoolean.StaticValueBoolean.static_0;

        @LogicBoolean.Parameter(type = LogicBoolean.ReturnType.number)
        public LogicBoolean height = LogicBoolean.StaticValueBoolean.static_0;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "getOffsetAbsolute";
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            UnitEntity unitEntity2 = unitEntity.team.teamPrimaryUnit;
            UnitEntity parameterContext = getParameterContext(unitEntity);
            unitEntity2.rotationSpeed = unitEntity.rotationSpeed;
            unitEntity2.posX = unitEntity.posX + this.x.readNumber(parameterContext);
            unitEntity2.posY = unitEntity.posY + this.y.readNumber(parameterContext);
            unitEntity2.posZ = unitEntity.posZ + this.height.readNumber(parameterContext);
            return unitEntity2;
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$GetOffsetRelative.class */
    public class GetOffsetRelative extends PlaceholderUnitReference {

        @LogicBoolean.Parameter(type = LogicBoolean.ReturnType.number, positional = 0)
        public LogicBoolean x = LogicBoolean.StaticValueBoolean.static_0;

        @LogicBoolean.Parameter(type = LogicBoolean.ReturnType.number, positional = 1)
        public LogicBoolean y = LogicBoolean.StaticValueBoolean.static_0;

        @LogicBoolean.Parameter(type = LogicBoolean.ReturnType.number)
        public LogicBoolean height = LogicBoolean.StaticValueBoolean.static_0;

        @LogicBoolean.Parameter(type = LogicBoolean.ReturnType.number)
        public LogicBoolean dirOffset = LogicBoolean.StaticValueBoolean.static_0;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "getOffsetRelative";
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public LogicBoolean validateAndOptimize(String str, String str2, String str3, LogicBooleanLoader.LogicBooleanContext logicBooleanContext, boolean z) {
            return super.validateAndOptimize(str, str2, str3, logicBooleanContext, z);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            UnitEntity unitEntity2 = unitEntity.team.teamPrimaryUnit;
            UnitEntity parameterContext = getParameterContext(unitEntity);
            float number = unitEntity.rotationSpeed + this.dirOffset.readNumber(parameterContext);
            float fFastCos = Utility.fastCos(number);
            float fFastSin = Utility.fastSin(number);
            float number2 = this.x.readNumber(parameterContext);
            float number3 = this.y.readNumber(parameterContext);
            float f = (fFastCos * number3) - (fFastSin * number2);
            unitEntity2.rotationSpeed = number;
            unitEntity2.posX = unitEntity.posX + f;
            unitEntity2.posY = unitEntity.posY + (fFastSin * number3) + (fFastCos * number2);
            unitEntity2.posZ = unitEntity.posZ + this.height.readNumber(parameterContext);
            return unitEntity2;
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$GetOffsetRelativeStatic.class */
    public class GetOffsetRelativeStatic extends PlaceholderUnitReference {

        @LogicBoolean.Parameter(positional = 0)
        public float x;

        @LogicBoolean.Parameter(positional = 1)
        public float y;

        @LogicBoolean.Parameter
        public float height;

        @LogicBoolean.Parameter
        public float dirOffset;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "getOffsetRelativeStatic";
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            UnitEntity unitEntity2 = unitEntity.team.teamPrimaryUnit;
            float f = unitEntity.rotationSpeed + this.dirOffset;
            float fFastCos = Utility.fastCos(f);
            float fFastSin = Utility.fastSin(f);
            float f2 = this.x;
            float f3 = this.y;
            float f4 = (fFastCos * f3) - (fFastSin * f2);
            unitEntity2.rotationSpeed = f;
            unitEntity2.posX = unitEntity.posX + f4;
            unitEntity2.posY = unitEntity.posY + (fFastSin * f3) + (fFastCos * f2);
            unitEntity2.posZ = unitEntity.posZ + this.height;
            return unitEntity2;
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$GetAsMarker.class */
    public class GetAsMarker extends PlaceholderUnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "getAsMarker";
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            UnitEntity unitEntity2 = unitEntity.team.teamPrimaryUnit;
            unitEntity2.rotationSpeed = unitEntity.rotationSpeed;
            unitEntity2.posX = unitEntity.posX;
            unitEntity2.posY = unitEntity.posY;
            unitEntity2.posZ = unitEntity.posZ;
            return unitEntity2;
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$ThisActionTargetReference.class */
    public class ThisActionTargetReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            BaseUnit baseUnit = CustomUnit.dN;
            if (baseUnit != null) {
                return baseUnit;
            }
            PointF pointF = CustomUnit.dM;
            if (pointF != null) {
                UnitEntity unitEntity2 = PlayerTeam.TEAM_ALL.teamPrimaryUnit;
                unitEntity2.rotationSpeed = 0.0f;
                unitEntity2.posX = pointF.a;
                unitEntity2.posY = pointF.b;
                unitEntity2.posZ = 0.0f;
                return unitEntity2;
            }
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "ThisActionTarget";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$EventSourceReference.class */
    public class EventSourceReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            CustomUnitEventData customUnitEventData = LogicBoolean.currentEventContext;
            if (customUnitEventData == null) {
                return null;
            }
            return customUnitEventData.unit;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "EventSource";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$ActiveWaypointTargetReference.class */
    public class ActiveWaypointTargetReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            UnitCommand unitCommandAr = unitEntity.ar();
            if (unitCommandAr == null) {
                return null;
            }
            return unitCommandAr.getResolvedTargetEntity();
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "ActiveWaypointTarget";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$AttackingReference.class */
    public class AttackingReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            return unitEntity.attackTarget;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "Attacking";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$NullUnitReference.class */
    public class NullUnitReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            return null;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "NULL";
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public String readString(UnitEntity unitEntity) {
            return null;
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$SelfUnitReference.class */
    public class SelfUnitReference extends UnitReference {
        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            return unitEntity;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "self";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$LockedUnitReference.class */
    public class LockedUnitReference extends UnitReference {
        BaseUnit target;

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return super.with(customUnitConfig, str, str2);
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference, com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public /* bridge */ /* synthetic */ LogicBoolean with(String str) {
            return super.with(str);
        }

        public LockedUnitReference(BaseUnit baseUnit) {
            this.target = baseUnit;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public BaseUnit getSingleRaw(UnitEntity unitEntity) {
            return this.target;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.UnitReference
        public String getClassDebugName() {
            return "unit";
        }
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$UnitReferenceOrUnitType.class */
    public class UnitReferenceOrUnitType {
        UnitTypeReference unitType;
        UnitReference unitReference;

        UnitReferenceOrUnitType(UnitTypeReference unitTypeReference) {
            this.unitType = unitTypeReference;
        }

        UnitReferenceOrUnitType(UnitReference unitReference) {
            this.unitReference = unitReference;
        }

        public BaseUnit getUnitOrSharedUnit(BaseUnit baseUnit) {
            BaseUnit baseUnit2;
            if (this.unitType != null) {
                return BaseUnit.canAttack(this.unitType.c());
            }
            if (this.unitReference != null && (baseUnit2 = this.unitReference.get(baseUnit)) != null) {
                return baseUnit2;
            }
            return null;
        }

        public BaseUnit getUnitReferenceOrNull(BaseUnit baseUnit) {
            BaseUnit baseUnit2;
            if (this.unitReference != null && (baseUnit2 = this.unitReference.get(baseUnit)) != null) {
                return baseUnit2;
            }
            return null;
        }

        public UnitType getTypeOrNull(BaseUnit baseUnit) {
            BaseUnit baseUnit2;
            if (this.unitType != null) {
                return this.unitType.c();
            }
            if (this.unitReference != null && (baseUnit2 = this.unitReference.get(baseUnit)) != null) {
                return baseUnit2.r();
            }
            return null;
        }
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public LogicBooleanLoader.LogicBooleanContext createContext() {
        return unitContextChangingContext;
    }

    @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
    public LogicBoolean setChild(LogicBoolean logicBoolean) {
        return UnitContextChangingBooleanByLogic.create(this, logicBoolean);
    }

    /* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/logicBooleans/UnitReference$UnitContextChangingBooleanByLogic.class */
    public class UnitContextChangingBooleanByLogic extends LogicBoolean {
        LogicBoolean targetBoolean;
        LogicBoolean dynamicContext;
        LogicBoolean[] dynamicContextChain;

        public static UnitContextChangingBooleanByLogic create(LogicBoolean logicBoolean, LogicBoolean logicBoolean2) {
            ArrayList arrayList = null;
            if (logicBoolean2 instanceof UnitContextChangingBooleanByLogic) {
                UnitContextChangingBooleanByLogic unitContextChangingBooleanByLogic = (UnitContextChangingBooleanByLogic) logicBoolean2;
                arrayList = new ArrayList();
                arrayList.add(logicBoolean);
                if (unitContextChangingBooleanByLogic.dynamicContextChain != null) {
                    for (LogicBoolean logicBoolean3 : unitContextChangingBooleanByLogic.dynamicContextChain) {
                        arrayList.add(logicBoolean3);
                    }
                } else {
                    arrayList.add(unitContextChangingBooleanByLogic.dynamicContext);
                }
                logicBoolean2 = unitContextChangingBooleanByLogic.targetBoolean;
            }
            UnitContextChangingBooleanByLogic unitContextChangingBooleanByLogic2 = new UnitContextChangingBooleanByLogic();
            if (arrayList != null) {
                unitContextChangingBooleanByLogic2.dynamicContextChain = (LogicBoolean[]) arrayList.toArray(new LogicBoolean[0]);
            } else {
                unitContextChangingBooleanByLogic2.dynamicContext = logicBoolean;
            }
            unitContextChangingBooleanByLogic2.targetBoolean = logicBoolean2;
            if (logicBoolean == null) {
                throw new RuntimeException("dynamicContext==null");
            }
            if (logicBoolean.getReturnType() != LogicBoolean.ReturnType.unit) {
                throw new RuntimeException("dynamicContext type!=unit. Got:" + logicBoolean.getReturnType());
            }
            return unitContextChangingBooleanByLogic2;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public LogicBoolean setChild(LogicBoolean logicBoolean) {
            return super.setChild(logicBoolean);
        }

        public UnitEntity getUnitContext(UnitEntity unitEntity) {
            if (this.dynamicContextChain != null) {
                UnitEntity unitEntity2 = unitEntity;
                for (LogicBoolean logicBoolean : this.dynamicContextChain) {
                    BaseUnit unit = logicBoolean.readUnit(unitEntity2);
                    if (!(unit instanceof UnitEntity)) {
                        return null;
                    }
                    unitEntity2 = (UnitEntity) unit;
                }
                return unitEntity2;
            }
            BaseUnit unit2 = this.dynamicContext.readUnit(unitEntity);
            if (!(unit2 instanceof UnitEntity)) {
                return null;
            }
            return (UnitEntity) unit2;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public boolean read(UnitEntity unitEntity) {
            LogicBoolean.setOuterUnitParameterContext(unitEntity);
            try {
                UnitEntity unitContext = getUnitContext(unitEntity);
                if (unitContext != null) {
                    boolean z = this.targetBoolean.read(unitContext);
                    LogicBoolean.clearOuterUnitParameterContext();
                    return z;
                }
                LogicBoolean.clearOuterUnitParameterContext();
                return false;
            } catch (Throwable th) {
                LogicBoolean.clearOuterUnitParameterContext();
                throw th;
            }
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public float readNumber(UnitEntity unitEntity) {
            LogicBoolean.setOuterUnitParameterContext(unitEntity);
            try {
                UnitEntity unitContext = getUnitContext(unitEntity);
                if (unitContext != null) {
                    float number = this.targetBoolean.readNumber(unitContext);
                    LogicBoolean.clearOuterUnitParameterContext();
                    return number;
                }
                LogicBoolean.clearOuterUnitParameterContext();
                return 0.0f;
            } catch (Throwable th) {
                LogicBoolean.clearOuterUnitParameterContext();
                throw th;
            }
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public String readString(UnitEntity unitEntity) {
            LogicBoolean.setOuterUnitParameterContext(unitEntity);
            try {
                UnitEntity unitContext = getUnitContext(unitEntity);
                if (unitContext != null) {
                    String string = this.targetBoolean.readString(unitContext);
                    LogicBoolean.clearOuterUnitParameterContext();
                    return string;
                }
                LogicBoolean.clearOuterUnitParameterContext();
                return "<unit not found>";
            } catch (Throwable th) {
                LogicBoolean.clearOuterUnitParameterContext();
                throw th;
            }
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public BaseUnit readUnit(UnitEntity unitEntity) {
            LogicBoolean.setOuterUnitParameterContext(unitEntity);
            try {
                UnitEntity unitContext = getUnitContext(unitEntity);
                if (unitContext != null) {
                    BaseUnit unit = this.targetBoolean.readUnit(unitContext);
                    LogicBoolean.clearOuterUnitParameterContext();
                    return unit;
                }
                LogicBoolean.clearOuterUnitParameterContext();
                return null;
            } catch (Throwable th) {
                LogicBoolean.clearOuterUnitParameterContext();
                throw th;
            }
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public void forMeta(CustomUnitConfig customUnitConfig) {
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public UnitContextChangingBooleanByLogic with(CustomUnitConfig customUnitConfig, String str, String str2) {
            return this;
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public LogicBoolean.ReturnType getReturnType() {
            return this.targetBoolean.getReturnType();
        }

        @Override // com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean
        public String getMatchFailReasonForPlayer(UnitEntity unitEntity) {
            String str;
            if (this.dynamicContextChain != null) {
                String str2 = VariableScope.nullOrMissingString;
                UnitEntity unitEntity2 = unitEntity;
                LogicBoolean.setOuterUnitParameterContext(unitEntity);
                try {
                    for (LogicBoolean logicBoolean : this.dynamicContextChain) {
                        String str3 = str2 + logicBoolean.getMatchFailReasonForPlayer(unitEntity2);
                        BaseUnit unit = logicBoolean.readUnit(unitEntity2);
                        if (unit instanceof UnitEntity) {
                            str2 = str3 + ".";
                            unitEntity2 = (UnitEntity) unit;
                        } else {
                            return str3 + "<unit not found>";
                        }
                    }
                    return str2 + this.targetBoolean.getMatchFailReasonForPlayer(unitEntity2);
                } finally {
                }
            }
            LogicBoolean.setOuterUnitParameterContext(unitEntity);
            try {
                BaseUnit unit2 = this.dynamicContext.readUnit(unitEntity);
                if (!(unit2 instanceof UnitEntity)) {
                    str = "=<unit not found> (type:" + this.dynamicContext.getReturnType() + ")";
                } else {
                    str = "." + this.targetBoolean.getMatchFailReasonForPlayer((UnitEntity) unit2);
                }
                return this.dynamicContext.getMatchFailReasonForPlayer(unitEntity) + str;
            } finally {
            }
        }
    }
}
