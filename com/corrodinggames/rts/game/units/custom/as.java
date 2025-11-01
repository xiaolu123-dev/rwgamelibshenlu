package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/as.class */
public class as implements Cloneable {
    public boolean a;
    public float b;
    public int c;
    public float d;
    public float e = 1.0f;
    public float f = 1.0f;
    public int g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public boolean m;
    public int n;
    public int o;
    public float p;
    public float q;
    public float r;
    static LinkedHashMap s = new LinkedHashMap();
    static LinkedHashMap t;

    public as(boolean z) {
        this.a = z;
    }

    public static VariableScope.CachedWriter a(String str, CustomUnitConfig customUnitConfig, String str2, String str3) {
        try {
            return VariableScope.CachedWriter.create(str, new au(customUnitConfig));
        } catch (bo e) {
            throw new RuntimeException("[" + str2 + "]" + str3 + ": " + e.getMessage(), e);
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public as clone() {
        try {
            as asVar = (as) super.clone();
            asVar.a = false;
            return asVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    static void a(LinkedHashMap linkedHashMap, CustomUnitDataField customUnitDataField) {
        linkedHashMap.put(customUnitDataField.b, customUnitDataField);
    }

    static {
        a(s, new aw(s.size(), "mass") { // from class: com.corrodinggames.rts.game.units.custom.as.1
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.b;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.b = (float) d;
            }
        });
        a(s, new aw(s.size(), "maxenergy") { // from class: com.corrodinggames.rts.game.units.custom.as.12
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.d = (float) d;
            }
        });
        a(s, new ax(s.size(), "energy") { // from class: com.corrodinggames.rts.game.units.custom.as.13
            @Override // com.corrodinggames.rts.game.units.custom.ax
            public double a(CustomUnit customUnit) {
                return customUnit.cB;
            }

            @Override // com.corrodinggames.rts.game.units.custom.ax
            public void b(CustomUnit customUnit, double d) {
                customUnit.cB = (float) d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.ax, com.corrodinggames.rts.game.units.custom.CustomUnitDataField
            public void a(CustomUnit customUnit, double d) {
                super.a(customUnit, d);
                customUnit.cB = (float) d;
            }
        });
        a(s, new aw(s.size(), "maxhp") { // from class: com.corrodinggames.rts.game.units.custom.as.14
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.c;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.c = (int) d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw, com.corrodinggames.rts.game.units.custom.CustomUnitDataField
            public void a(CustomUnit customUnit, double d) {
                super.a(customUnit, d);
                customUnit.maxHealth = (float) d;
            }
        });
        a(s, new ax(s.size(), "hp") { // from class: com.corrodinggames.rts.game.units.custom.as.15
            @Override // com.corrodinggames.rts.game.units.custom.ax
            public double a(CustomUnit customUnit) {
                return customUnit.currentHealth;
            }

            @Override // com.corrodinggames.rts.game.units.custom.ax
            public void b(CustomUnit customUnit, double d) {
                customUnit.currentHealth = (float) d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.ax, com.corrodinggames.rts.game.units.custom.CustomUnitDataField
            public void a(CustomUnit customUnit, double d) {
                super.a(customUnit, d);
                customUnit.o((float) d);
            }
        });
        a(s, new aw(s.size(), "maxshield") { // from class: com.corrodinggames.rts.game.units.custom.as.16
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.g;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.g = (int) d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw, com.corrodinggames.rts.game.units.custom.CustomUnitDataField
            public void a(CustomUnit customUnit, double d) {
                super.a(customUnit, d);
                customUnit.unitEnergyMax = (float) d;
            }
        });
        a(s, new ax(s.size(), "shield") { // from class: com.corrodinggames.rts.game.units.custom.as.17
            @Override // com.corrodinggames.rts.game.units.custom.ax
            public double a(CustomUnit customUnit) {
                return customUnit.shield;
            }

            @Override // com.corrodinggames.rts.game.units.custom.ax
            public void b(CustomUnit customUnit, double d) {
                customUnit.shield = (float) d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.ax, com.corrodinggames.rts.game.units.custom.CustomUnitDataField
            public void a(CustomUnit customUnit, double d) {
                super.a(customUnit, d);
                customUnit.shield = (float) d;
            }
        });
        a(s, new aw(s.size(), "shieldregen") { // from class: com.corrodinggames.rts.game.units.custom.as.18
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.h;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.h = (float) d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw, com.corrodinggames.rts.game.units.custom.CustomUnitDataField
            public void a(CustomUnit customUnit, double d) {
                super.a(customUnit, d);
            }
        });
        a(s, new aw(s.size(), "armour") { // from class: com.corrodinggames.rts.game.units.custom.as.19
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.l;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.l = (float) d;
            }
        });
        a(s, new aw(s.size(), "maxattackrange") { // from class: com.corrodinggames.rts.game.units.custom.as.2
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.i;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.i = (float) d;
            }
        });
        a(s, new aw(s.size(), "shootdelaymultiplier") { // from class: com.corrodinggames.rts.game.units.custom.as.3
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.e;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.e = (float) d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw, com.corrodinggames.rts.game.units.custom.CustomUnitDataField
            public void a(CustomUnit customUnit, double d) {
                super.a(customUnit, d);
                customUnit.aW();
            }
        });
        a(s, new aw(s.size(), "shootdamagemultiplier") { // from class: com.corrodinggames.rts.game.units.custom.as.4
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.f;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.f = (float) d;
            }
        });
        a(s, new aw(s.size(), "movespeed") { // from class: com.corrodinggames.rts.game.units.custom.as.5
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.j;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.j = (float) d;
            }
        });
        a(s, new aw(s.size(), "maxturnspeed") { // from class: com.corrodinggames.rts.game.units.custom.as.6
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.k;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.k = (float) d;
            }
        });
        a(s, new aw(s.size(), "fogofwarsightrange") { // from class: com.corrodinggames.rts.game.units.custom.as.7
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.n;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.n = (int) d;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw, com.corrodinggames.rts.game.units.custom.CustomUnitDataField
            public void a(CustomUnit customUnit, double d) {
                int sightRange = customUnit.getSightRange();
                super.a(customUnit, d);
                if (customUnit.getSightRange() > sightRange && !customUnit.ax) {
                    customUnit.c(false);
                }
            }
        });
        a(s, new aw(s.size(), "nanorange") { // from class: com.corrodinggames.rts.game.units.custom.as.8
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.o;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.o = (int) d;
            }
        });
        a(s, new aw(s.size(), "selfregenrate") { // from class: com.corrodinggames.rts.game.units.custom.as.9
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.p;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.p = (float) d;
            }
        });
        a(s, new aw(s.size(), "targetHeight") { // from class: com.corrodinggames.rts.game.units.custom.as.10
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.q;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.q = (float) d;
            }
        });
        a(s, new aw(s.size(), "nanoFactorySpeed") { // from class: com.corrodinggames.rts.game.units.custom.as.11
            @Override // com.corrodinggames.rts.game.units.custom.aw
            public double a(as asVar) {
                return asVar.r;
            }

            @Override // com.corrodinggames.rts.game.units.custom.aw
            public void a(as asVar, double d) {
                asVar.r = (float) d;
            }
        });
        t = new LinkedHashMap();
        for (String str : s.keySet()) {
            if (!str.equals(str.toLowerCase(Locale.ROOT))) {
                throw new RuntimeException(str);
            }
            CustomUnitDataField customUnitDataField = (CustomUnitDataField) s.get(str);
            if (!customUnitDataField.b()) {
                t.put(str, customUnitDataField);
            }
        }
    }

    public as b() {
        as asVarClone = clone();
        asVarClone.a = false;
        return asVarClone;
    }

    public static CustomUnitDataField a(int i) {
        for (CustomUnitDataField customUnitDataField : s.values()) {
            if (i == customUnitDataField.a) {
                return customUnitDataField;
            }
        }
        return null;
    }

    public static void a(CustomUnit customUnit, as asVar, CustomUnitDataField[] customUnitDataFieldArr) {
        for (CustomUnitDataField customUnitDataField : customUnitDataFieldArr) {
            double dA = customUnitDataField.a(customUnit, customUnit.y);
            double dA2 = customUnitDataField.a(customUnit, asVar);
            if (dA != dA2) {
                customUnit.dJ();
                customUnitDataField.a(customUnit, dA2);
            }
        }
    }

    public static void a(CustomUnit customUnit, as asVar, CustomUnitConfig customUnitConfig) {
        if (!(asVar != customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic)) {
            return;
        }
        Iterator it = t.keySet().iterator();
        while (it.hasNext()) {
            CustomUnitDataField customUnitDataField = (CustomUnitDataField) t.get((String) it.next());
            double dA = customUnitDataField.a(customUnit, customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic);
            double dA2 = customUnitDataField.a(customUnit, asVar);
            if (dA != dA2) {
                customUnit.dJ();
                customUnitDataField.a(customUnit, dA2);
            }
        }
    }

    public static void a(as asVar, CustomUnit customUnit, GameOutputStream gameOutputStream) {
        CustomUnitConfig customUnitConfig = customUnit.unitConfig;
        if (!(asVar != customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic)) {
            gameOutputStream.writeBoolean(true);
            return;
        }
        gameOutputStream.writeBoolean(false);
        short s2 = 0;
        Iterator it = t.keySet().iterator();
        while (it.hasNext()) {
            CustomUnitDataField customUnitDataField = (CustomUnitDataField) t.get((String) it.next());
            if (customUnitDataField.a(customUnit, customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic) != customUnitDataField.a(customUnit, asVar)) {
                s2 = (short) (s2 + 1);
            }
        }
        gameOutputStream.writeShort(s2);
        int i = 0;
        Iterator it2 = t.keySet().iterator();
        while (it2.hasNext()) {
            CustomUnitDataField customUnitDataField2 = (CustomUnitDataField) t.get((String) it2.next());
            double dA = customUnitDataField2.a(customUnit, customUnitConfig.canBeBuiltByOrTagsAndLogicAndTagsOrLogic);
            double dA2 = customUnitDataField2.a(customUnit, asVar);
            if (dA != dA2) {
                i++;
                if (s2 < i) {
                    throw new IOException("numberOfChangedFields>fieldsWritten: " + ((int) s2) + ">" + i);
                }
                gameOutputStream.writeShort((short) customUnitDataField2.a);
                gameOutputStream.writeDouble(dA2);
                gameOutputStream.writeDouble(dA);
            }
        }
    }

    public static void a(CustomUnit customUnit, GameInputStream gameInputStream, int i) {
        CustomUnitConfig customUnitConfig = customUnit.unitConfig;
        if (gameInputStream.readBoolean()) {
            return;
        }
        int shortValue = gameInputStream.readShortValue();
        for (int i2 = 0; i2 < shortValue; i2++) {
            short shortValue2 = gameInputStream.readShortValue();
            double d = gameInputStream.readDouble();
            gameInputStream.readDouble();
            CustomUnitDataField customUnitDataFieldA = a(shortValue2);
            if (customUnitDataFieldA == null) {
                throw new IOException("Field " + ((int) shortValue2) + " doesn't exist");
            }
            customUnit.dJ();
            customUnitDataFieldA.a(customUnit, d);
        }
    }

    public static CustomUnitDataField[] a(IniFile iniFile, String str, String str2, CustomUnitDataField[] customUnitDataFieldArr) {
        try {
            return a(iniFile.getString(str, str2, (String) null), customUnitDataFieldArr);
        } catch (RuntimeException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": " + e.getMessage(), e);
        }
    }

    public static CustomUnitDataField[] a(String str, CustomUnitDataField[] customUnitDataFieldArr) {
        if (str == null) {
            return customUnitDataFieldArr;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : Utility.splitByChar(str, ',')) {
            String lowerCase = str2.trim().toLowerCase(Locale.ROOT);
            CustomUnitDataField customUnitDataField = (CustomUnitDataField) t.get(lowerCase);
            if (arrayList.contains(customUnitDataField)) {
                throw new RuntimeException("Value: " + lowerCase + " is repeated");
            }
            if (customUnitDataField == null) {
                String str3 = VariableScope.nullOrMissingString;
                for (String str4 : t.keySet()) {
                    if (!str3.equals(VariableScope.nullOrMissingString)) {
                        str3 = str3 + ", ";
                    }
                    str3 = str3 + str4;
                }
                throw new RuntimeException("Unknown value: " + lowerCase + " (Expected: " + Utility.truncateWithEllipsis(str3, 100) + ")");
            }
            arrayList.add(customUnitDataField);
        }
        return (CustomUnitDataField[]) arrayList.toArray(new CustomUnitDataField[0]);
    }
}
