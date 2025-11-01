package com.corrodinggames.rts.gameFramework.utility;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnitActionHandler;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.LocaleString;
import com.corrodinggames.rts.game.units.custom.bc;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.game.units.custom.logicBooleans.BooleanParseException;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBooleanLoader;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.local.Locale;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.corrodinggames.rts.gameFramework.utility.ab */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/ab.class */
public class IniFile {

    /* renamed from: g */
    private static final Pattern controlCharPattern = Pattern.compile("\\p{C}");

    /* renamed from: h */
    private static final Pattern sectionPattern = Pattern.compile("\\s*\\[([^]]*)\\]\\s*");

    /* renamed from: i */
    private static final Pattern keyValuePattern = Pattern.compile("\\s*([^=:]*)(?:=|:)(.*)");

    /* renamed from: a */
    String fileName;

    /* renamed from: k */
    private boolean strict;

    /* renamed from: f */
    public String path;

    /* renamed from: j */
    private LinkedHashMap sections = new LinkedHashMap();

    /* renamed from: b */
    boolean trackReads = true;

    /* renamed from: c */
    LinkedHashSet usedKeys = new LinkedHashSet();

    /* renamed from: d */
    public ArrayList duplicateKeys = new ArrayList();

    /* renamed from: e */
    public ArrayList errors = new ArrayList();

    /* renamed from: a */
    public void enableStrict() {
        this.strict = true;
        this.trackReads = false;
    }

    /* renamed from: a */
    public void trackRead(String str, String str2) {
        trackReadWithSource(str, str2, "Unknown");
    }

    /* renamed from: a */
    public void trackReadWithSource(String str, String str2, String str3) {
        if (this.trackReads) {
            this.usedKeys.add(str + ":" + str2);
        }
    }

    /* renamed from: b */
    public void checkForUnusedKeys() {
        if (!this.trackReads) {
            throw new RuntimeException("Not tracking reads");
        }
        for (String str : this.sections.keySet()) {
            if (str == null || !str.startsWith("template_")) {
                boolean z = false;
                String str2 = null;
                Map map = (Map) this.sections.get(str);
                for (String str3 : map.keySet()) {
                    if (str3 == null || (!str3.startsWith("@define ") && !str3.startsWith("@global "))) {
                        if (!this.usedKeys.contains(str + ":" + str3)) {
                            if (!"IGNORE".equals((String) map.get(str3)) && str2 == null) {
                                if (str3 != null && str3.trim().equals(VariableScope.nullOrMissingString)) {
                                    str2 = this.fileName + " Found line in [" + str + "] with no key name.";
                                } else {
                                    str2 = this.fileName + ": The key '[" + str + "]" + str3 + "' was not used. (hint: make sure it's valid and in the right section)";
                                }
                            }
                        } else {
                            z = true;
                        }
                    }
                }
                if (str2 != null) {
                    if (z || this.sections.size() == 1) {
                        throw new RuntimeException(str2);
                    }
                    throw new RuntimeException(this.fileName + ": No keys in section: [" + str + "] were used (is this section named correctly?)");
                }
            }
        }
    }

    /* renamed from: c */
    public int getHash() {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            for (String str : this.sections.keySet()) {
                Map map = (Map) this.sections.get(str);
                for (String str2 : map.keySet()) {
                    messageDigest.update((str + ":" + str2 + ":" + ((String) map.get(str2))).getBytes("UTF-8"));
                }
            }
            return new BigInteger(1, messageDigest.digest()).intValue();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    public IniFile(String str) throws IOException {
        this.fileName = "ini";
        this.fileName = str;
        this.path = str;
        loadFile(str);
    }

    public IniFile(InputStream inputStream, String str) throws IOException {
        this.fileName = "ini";
        this.fileName = str;
        loadStream(inputStream);
    }

    /* renamed from: a */
    public void loadFile(String str) throws IOException {
        parse(new BufferedReader(new FileReader(str)));
    }

    /* renamed from: a */
    public void loadStream(InputStream inputStream) throws IOException {
        parse(new BufferedReader(new InputStreamReader(inputStream, "UTF-8")));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0117 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void parse(java.io.BufferedReader r7) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 830
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.utility.IniFile.parse(java.io.BufferedReader):void");
    }

    /* renamed from: a */
    private String getValueInternal(String str, String str2, boolean z, String str3) {
        String valueOrThrow = getValueOrThrow(str, str2, z);
        if (valueOrThrow != null) {
            trackReadWithSource(str, str2, str3);
        }
        return valueOrThrow;
    }

    /* renamed from: b */
    public String getValue(String str, String str2) {
        Map map = (Map) this.sections.get(str);
        if (map == null) {
            return null;
        }
        return (String) map.get(str2);
    }

    /* renamed from: a */
    private String getValueOrThrow(String str, String str2, boolean z) {
        Map map = (Map) this.sections.get(str);
        if (map == null) {
            if (!z) {
                throw new RuntimeException("Could not find section: [" + str + "] in configuration file");
            }
            return null;
        }
        String str3 = (String) map.get(str2);
        if (str3 == null) {
            if (!z) {
                throw new RuntimeException("Could not find: " + str2 + " in configuration file under [" + str + "]");
            }
            return null;
        }
        if (str3.equals("IGNORE")) {
            if (!z) {
                throw new RuntimeException("Key: " + str2 + " under [" + str + "], is set to IGNORE but is required and has no default");
            }
            return null;
        }
        return str3;
    }

    /* renamed from: a */
    public String getValueFromTwoKeys(String str, String str2, String str3, String str4) {
        String string = getString(str, str2, (String) null);
        String string2 = getString(str, str3, (String) null);
        if (string == null || string2 == null) {
            return string != null ? string : string2 != null ? string2 : str4;
        }
        throw new RuntimeException("[" + str + "]Cannot set " + str2 + " and " + str3 + " at the same time");
    }

    /* renamed from: a */
    public Boolean getBooleanFromTwoKeys(String str, String str2, String str3, Boolean bool) {
        String valueFromTwoKeys = getValueFromTwoKeys(str, str2, str3, (String) null);
        if (valueFromTwoKeys == null) {
            return bool;
        }
        if (valueFromTwoKeys.equalsIgnoreCase("true")) {
            return true;
        }
        if (valueFromTwoKeys.equalsIgnoreCase("false")) {
            return false;
        }
        if (valueFromTwoKeys.equalsIgnoreCase("1")) {
            return true;
        }
        if (valueFromTwoKeys.equalsIgnoreCase("0")) {
            return false;
        }
        throw new RuntimeException(str2 + ": unexpected boolean value:'" + valueFromTwoKeys + "' in section:" + str);
    }

    /* renamed from: a */
    public Boolean getBoolean(String str, String str2, Boolean bool) {
        String string = getString(str, str2, (String) null);
        if (string == null) {
            return bool;
        }
        if (string.equalsIgnoreCase("true")) {
            return true;
        }
        if (string.equalsIgnoreCase("false")) {
            return false;
        }
        if (string.equalsIgnoreCase("1")) {
            return true;
        }
        if (string.equalsIgnoreCase("0")) {
            return false;
        }
        throw new RuntimeException(str2 + ": unexpected boolean value:'" + string + "' in section:" + str);
    }

    /* renamed from: c */
    public void throwFailedToFind(String str, String str2) {
        throw new RuntimeException("Could not find " + str2 + " in configuration file in section:" + str);
    }

    /* renamed from: d */
    public boolean getBooleanStrict(String str, String str2) {
        Boolean bool = getBoolean(str, str2, (Boolean) null);
        if (bool == null) {
            throwFailedToFind(str, str2);
        }
        return bool.booleanValue();
    }

    /* renamed from: e */
    public String getValueStrict(String str, String str2) {
        String string = getString(str, str2, (String) null);
        if (string == null) {
            throwFailedToFind(str, str2);
        }
        return string;
    }

    /* renamed from: b */
    public String getString(String str, String str2, String str3) {
        String valueInternal = getValueInternal(str, str2, true, "string");
        if (valueInternal == null) {
            return str3;
        }
        if (valueInternal.contains("%{") && valueInternal.contains("}")) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Doesn't support dynamic %{} sections");
        }
        return valueInternal;
    }

    /* renamed from: c */
    public String getStringRaw(String str, String str2, String str3) {
        String valueInternal = getValueInternal(str, str2, true, "string");
        if (valueInternal == null) {
            return str3;
        }
        return valueInternal;
    }

    /* renamed from: f */
    public String getStringRawStrict(String str, String str2) {
        String stringRaw = getStringRaw(str, str2, (String) null);
        if (stringRaw == null) {
            throwFailedToFind(str, str2);
        }
        return stringRaw;
    }

    /* renamed from: b */
    public static String unescape(String str) {
        if (str == null) {
            return null;
        }
        return Utility.readStreamToString(str, "\\n", "\n");
    }

    /* renamed from: a */
    public com.corrodinggames.rts.game.units.custom.aj getUnitReference(CustomUnitConfig customUnitConfig, String str, String str2, String str3) {
        LocaleString localeString = getLocaleString(str, str2, str3, true);
        if (localeString == null) {
            return null;
        }
        try {
            return new com.corrodinggames.rts.game.units.custom.aj(customUnitConfig, localeString);
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw new bo("[" + str + "]" + str2 + ": " + e.getMessage());
        }
    }

    /* renamed from: a */
    public LocaleString getLocaleString(String str, String str2, String str3, boolean z) {
        String string;
        String valueStrict;
        if (z) {
            string = getStringRaw(str, str2, (String) null);
        } else {
            string = getString(str, str2, (String) null);
        }
        if (string == null) {
            if (str3 == null) {
                return null;
            }
            string = str3;
        }
        String strUnescape = unescape(string);
        LocaleString localeString = new LocaleString();
        if (strUnescape != null && strUnescape.startsWith("i:")) {
            localeString.e = strUnescape.substring("i:".length());
            localeString.e = localeString.e.trim();
            Locale.get(localeString.e, new Object[0]);
            return localeString;
        }
        ArrayList arrayList = new ArrayList();
        bc bcVar = new bc();
        bcVar.locale = null;
        bcVar.text = strUnescape;
        arrayList.add(bcVar);
        String str4 = str2 + "_";
        Iterator it = k(str, str4).iterator();
        while (it.hasNext()) {
            String str5 = (String) it.next();
            String lowerCase = str5.substring(str4.length()).toLowerCase(java.util.Locale.ROOT);
            if (z) {
                valueStrict = getStringRawStrict(str, str5);
            } else {
                valueStrict = getValueStrict(str, str5);
            }
            String strUnescape2 = unescape(valueStrict);
            bc bcVar2 = new bc();
            bcVar2.locale = lowerCase;
            bcVar2.text = strUnescape2;
            arrayList.add(bcVar2);
        }
        localeString.b = (bc[]) arrayList.toArray(new bc[0]);
        localeString.b();
        return localeString;
    }

    /* renamed from: a */
    public LogicBoolean getLogicBoolean(CustomUnitConfig customUnitConfig, String str, String str2) {
        try {
            return LogicBoolean.create(customUnitConfig, getValueStrict(str, str2), null);
        } catch (RuntimeException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public LogicBoolean getLogicBoolean(CustomUnitConfig customUnitConfig, String str, String str2, LogicBoolean logicBoolean) {
        try {
            return LogicBoolean.create(customUnitConfig, getString(str, str2, (String) null), logicBoolean);
        } catch (RuntimeException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": " + e.getMessage(), e);
        }
    }

    public LogicBoolean b(CustomUnitConfig customUnitConfig, String str, String str2, LogicBoolean logicBoolean) {
        return getLogicBooleanWithReturnType(customUnitConfig, str, str2, logicBoolean, LogicBoolean.ReturnType.unit);
    }

    public LogicBoolean c(CustomUnitConfig customUnitConfig, String str, String str2, LogicBoolean logicBoolean) {
        return getLogicBooleanWithReturnType(customUnitConfig, str, str2, logicBoolean, LogicBoolean.ReturnType.number);
    }

    /* renamed from: a */
    public LogicBoolean getLogicBooleanWithReturnType(CustomUnitConfig customUnitConfig, String str, String str2, LogicBoolean logicBoolean, LogicBoolean.ReturnType returnType) {
        return getLogicBooleanBlockWithReturnType(getString(str, str2, (String) null), customUnitConfig, str, str2, logicBoolean, returnType);
    }

    /* renamed from: a */
    public static LogicBoolean getLogicBooleanBlock(String str, CustomUnitConfig customUnitConfig, String str2, String str3, LogicBoolean logicBoolean) {
        return getLogicBooleanBlockWithReturnType(str, customUnitConfig, str2, str3, logicBoolean, LogicBoolean.ReturnType.unit);
    }

    /* renamed from: a */
    public static LogicBoolean getLogicBooleanBlockWithReturnType(String str, CustomUnitConfig customUnitConfig, String str2, String str3, LogicBoolean logicBoolean, LogicBoolean.ReturnType returnType) {
        if (str == null) {
            return logicBoolean;
        }
        try {
            if (returnType == LogicBoolean.ReturnType.number && Utility.isNumeric(str)) {
                return LogicBoolean.StaticValueBoolean.getStaticNumber(str);
            }
            if (str.toLowerCase(java.util.Locale.ROOT).startsWith("unitref ")) {
                str = str.substring("unitref ".length()).trim();
            }
            LogicBoolean booleanBlock = LogicBooleanLoader.parseBooleanBlock(customUnitConfig, str, false);
            if (booleanBlock == null) {
                return null;
            }
            LogicBoolean.ReturnType returnType2 = booleanBlock.getReturnType();
            if (returnType2 != returnType) {
                throw new RuntimeException("[" + str2 + "]" + str3 + ": Type mismatch. Expected type:" + returnType + " got:" + returnType2);
            }
            return booleanBlock;
        } catch (RuntimeException e) {
            throw new RuntimeException("[" + str2 + "]" + str3 + ": " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public AnimationTag getAnimationTag(String str, String str2, AnimationTag animationTag) throws bo {
        String string = getString(str, str2, (String) null);
        if (string == null) {
            return animationTag;
        }
        if (string.trim().equals(VariableScope.nullOrMissingString)) {
            return animationTag;
        }
        if (string.contains(",")) {
            throw new bo("[" + str + "]" + str2 + ": Expected single tag, got:" + string);
        }
        return AnimationTag.c(string);
    }

    /* renamed from: a */
    public AnimationSet getAnimationSet(CustomUnitConfig customUnitConfig, String str, String str2, AnimationSet animationSet) {
        return AnimationTag.a(getString(str, str2, (String) null), animationSet);
    }

    /* renamed from: a */
    public CustomUnitActionHandler getCustomUnitAction(CustomUnitConfig customUnitConfig, String str, String str2, CustomUnitActionHandler customUnitActionHandler) {
        String string = getString(str, str2, (String) null);
        if (string == null) {
            return customUnitActionHandler;
        }
        return customUnitConfig.c(string, str2, str);
    }

    /* renamed from: a */
    public com.corrodinggames.rts.game.units.custom.e.a getAttachmentData(CustomUnitConfig customUnitConfig, String str, String str2, com.corrodinggames.rts.game.units.custom.e.a aVar, boolean z) {
        com.corrodinggames.rts.game.units.custom.e.a aVarA;
        String string = getString(str, str2, (String) null);
        if (string == null) {
            return aVar;
        }
        if (z && (aVarA = com.corrodinggames.rts.game.units.custom.e.a.a(string)) != null) {
            return aVarA;
        }
        com.corrodinggames.rts.game.units.custom.e.a aVarK = customUnitConfig.k(string);
        if (aVarK == null) {
            throw new BooleanParseException("[" + str + "]" + str2 + ": Could not find custom resource type of:" + string);
        }
        return aVarK;
    }

    /* renamed from: a */
    public Integer getInt(String str, String str2, Integer num) {
        String string = getString(str, str2, (String) null);
        if (string == null) {
            return num;
        }
        if (string.equals(VariableScope.nullOrMissingString)) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Unknown color: ''");
        }
        try {
            return Integer.valueOf(Color.a(string));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Unknown color:" + string);
        }
    }

    public int g(String str, String str2) {
        String valueInternal = getValueInternal(str, str2, false, "int");
        try {
            return Integer.parseInt(valueInternal);
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Not a static integer: " + valueInternal);
        }
    }

    /* renamed from: a */
    public Short getShort(String str, String str2, Short sh) {
        String valueInternal = getValueInternal(str, str2, true, "short");
        if (valueInternal == null) {
            return sh;
        }
        try {
            return Short.valueOf(Short.parseShort(valueInternal));
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Not a static integer: " + valueInternal);
        }
    }

    public Integer b(String str, String str2, Integer num) {
        String valueInternal = getValueInternal(str, str2, true, "int");
        if (valueInternal == null) {
            return num;
        }
        try {
            return Integer.valueOf(Integer.parseInt(valueInternal));
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Not a static integer: " + valueInternal);
        }
    }

    /* renamed from: a */
    public Float getFloat(String str, String str2, Float f) {
        String valueInternal = getValueInternal(str, str2, true, "float");
        if (valueInternal == null) {
            return f;
        }
        try {
            return Float.valueOf(Float.parseFloat(valueInternal));
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Not a static float: " + valueInternal);
        }
    }

    /* renamed from: a */
    public PointF getPointF(String str, String str2, PointF pointF) {
        String valueInternal = getValueInternal(str, str2, true, "point");
        if (valueInternal == null) {
            return pointF;
        }
        if (valueInternal.equalsIgnoreCase("NONE")) {
            return null;
        }
        try {
            String[] strArrSplit = valueInternal.split(",");
            if (strArrSplit.length != 2) {
                throw new NumberFormatException("Got:" + strArrSplit.length + " elements expected 2");
            }
            PointF pointF2 = new PointF();
            pointF2.a = Float.parseFloat(strArrSplit[0]);
            pointF2.b = Float.parseFloat(strArrSplit[1]);
            return pointF2;
        } catch (NumberFormatException e) {
            throw new RuntimeException("Failed to read point:" + valueInternal + " in key:" + str2 + " section:" + str + " expected format: x,y");
        }
    }

    /* renamed from: a */
    public Vector3D getResourceOrAsset(String str, String str2, Vector3D vector3D) {
        String valueInternal = getValueInternal(str, str2, true, "point3d");
        if (valueInternal == null) {
            return vector3D;
        }
        if (valueInternal.equalsIgnoreCase("NONE")) {
            return null;
        }
        try {
            String[] strArrSplit = valueInternal.split(",");
            if (strArrSplit.length != 2 && strArrSplit.length != 3) {
                throw new NumberFormatException("Got:" + strArrSplit.length + " elements expected 2 or 3");
            }
            Vector3D vector3D2 = new Vector3D();
            vector3D2.a = Float.parseFloat(strArrSplit[0]);
            vector3D2.b = Float.parseFloat(strArrSplit[1]);
            if (strArrSplit.length > 2) {
                vector3D2.c = Float.parseFloat(strArrSplit[2]);
            }
            return vector3D2;
        } catch (NumberFormatException e) {
            throw new RuntimeException("Failed to read point:" + valueInternal + " in key:" + str2 + " section:" + str + " expected format: x,y,[height]");
        }
    }

    public Float h(String str, String str2) {
        Float fB = b(str, str2, (Float) null);
        if (fB == null) {
            throw new RuntimeException("Could not find key:" + str2 + " in section:" + str);
        }
        return fB;
    }

    public Float b(String str, String str2, Float f) {
        return getFloatOrTime(str, str2, f, false);
    }

    public Float c(String str, String str2, Float f) {
        Float floatOrTime = getFloatOrTime(str, str2, (Float) null, false);
        if (floatOrTime == null) {
            return f;
        }
        return Float.valueOf(floatOrTime.floatValue() * 16.666666f);
    }

    /* renamed from: a */
    public Float getFloatOrTime(String str, String str2, Float f, boolean z) {
        String valueInternal = getValueInternal(str, str2, true, "time");
        if (valueInternal == null) {
            return f;
        }
        try {
            return Float.valueOf(parseUnitValue(valueInternal, z, str, str2));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Failed to read time:" + valueInternal + " in key:" + str2 + " section:" + str + " expected a float with optional 's' or 'ms' postfix");
        }
    }

    public Float d(String str, String str2, Float f) {
        return getFloatOrTime(str, str2, f, true);
    }

    /* renamed from: a */
    public static float parseUnitValue(String str, boolean z, String str2, String str3) {
        float f;
        boolean z2 = false;
        if (str.endsWith("s")) {
            str = str.substring(0, str.length() - 1);
            f = 60.0f;
            z2 = true;
        } else {
            f = 1.0f;
        }
        try {
            float f2 = Float.parseFloat(str) * f;
            if (z) {
                if (z2) {
                    return 1.0f / f2;
                }
                return f2;
            }
            return f2;
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str2 + "]" + str3 + ": Failed to read time:" + str + " expected a float with optional 's' postfix");
        }
    }

    public float i(String str, String str2) {
        String valueInternal = getValueInternal(str, str2, false, "float");
        try {
            return Float.parseFloat(valueInternal);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Failed to read float:" + valueInternal + " in key:" + str2 + " section:" + str);
        }
    }

    public double j(String str, String str2) {
        String valueInternal = getValueInternal(str, str2, false, "double");
        try {
            return Double.parseDouble(valueInternal);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Failed to read float:" + valueInternal + " in key:" + str2 + " section:" + str);
        }
    }

    /* renamed from: a */
    public double getDouble(String str, String str2, double d) {
        String valueInternal = getValueInternal(str, str2, true, "double");
        if (valueInternal == null) {
            return d;
        }
        try {
            return Double.parseDouble(valueInternal);
        } catch (NumberFormatException e) {
            throw new RuntimeException("Failed to read float:" + valueInternal + " in key:" + str2 + " section:" + str);
        }
    }

    /* renamed from: a */
    public long getLong(String str, String str2, long j) {
        String valueInternal = getValueInternal(str, str2, true, "long");
        if (valueInternal == null) {
            return j;
        }
        try {
            return Long.parseLong(valueInternal);
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Failed to read long:" + valueInternal + " in key:" + str2 + " section:" + str);
        }
    }

    public void d(String str, String str2, String str3) {
        if (this.strict) {
            throw new RuntimeException("locked changes");
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.sections.get(str);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            this.sections.put(str, linkedHashMap);
        }
        if (linkedHashMap.get(str2) == null) {
            linkedHashMap.put(str2, str3);
        }
    }

    public void e(String str, String str2, String str3) {
        if (this.strict) {
            throw new RuntimeException("locked changes");
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.sections.get(str);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            this.sections.put(str, linkedHashMap);
        }
        linkedHashMap.put(str2, str3);
    }

    /* renamed from: a */
    public void merge(IniFile iniFile) {
        if (this.strict) {
            throw new RuntimeException("locked changes");
        }
        for (String str : iniFile.sections.keySet()) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) iniFile.sections.get(str);
            if (!getBoolean(str, "@copyFrom_skipThisSection", (Boolean) false).booleanValue()) {
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.sections.get(str);
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                    this.sections.put(str, linkedHashMap2);
                }
                for (String str2 : linkedHashMap.keySet()) {
                    if (linkedHashMap2.get(str2) == null) {
                        linkedHashMap2.put(str2, linkedHashMap.get(str2));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public Rect getRect(String str, String str2, Rect rect) {
        String string = getString(str, str2, (String) null);
        if (string == null) {
            return rect;
        }
        String[] strArrSplit = string.split(",");
        if (strArrSplit.length != 4) {
            throw new RuntimeException("[" + str + "]" + str2 + ": getRect: expected 4 ints, not:" + strArrSplit.length);
        }
        try {
            return new Rect(Integer.valueOf(strArrSplit[0].trim()).intValue(), Integer.valueOf(strArrSplit[1].trim()).intValue(), Integer.valueOf(strArrSplit[2].trim()).intValue(), Integer.valueOf(strArrSplit[3].trim()).intValue());
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": getRect expected ints got: " + string);
        }
    }

    /* renamed from: a */
    public Enum getEnum(String str, String str2, Enum r8, Class cls) {
        try {
            return parseEnum(getString(str, str2, (String) null), r8, cls);
        } catch (bo e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public static Enum parseEnum(String str, Enum r4, Class cls) {
        if (str == null) {
            return r4;
        }
        String strTrim = str.trim();
        for (Object obj : cls.getEnumConstants()) {
            Enum r0 = (Enum) obj;
            if (r0.name().equalsIgnoreCase(strTrim)) {
                return r0;
            }
        }
        throw createEnumParseException(strTrim, cls);
    }

    /* renamed from: a */
    private static RuntimeException createEnumParseException(String str, Class cls) throws bo {
        String str2 = VariableScope.nullOrMissingString;
        for (Object obj : cls.getEnumConstants()) {
            Enum r0 = (Enum) obj;
            if (!str2.equals(VariableScope.nullOrMissingString)) {
                str2 = str2 + ",";
            }
            str2 = str2 + r0.name();
        }
        throw new bo("Unknown value: " + str + " (Expected: " + Utility.truncateWithEllipsis(str2, 100) + ")");
    }

    public m c(String str) {
        m mVar = new m();
        for (String str2 : this.sections.keySet()) {
            if (((Map) this.sections.get(str2)).get(str) != null) {
                mVar.add(str2);
            }
        }
        return mVar;
    }

    public m d(String str) {
        m mVar = new m();
        for (String str2 : this.sections.keySet()) {
            Map map = (Map) this.sections.get(str2);
            Iterator it = map.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    String str3 = (String) it.next();
                    if (str3.startsWith(str) && !"IGNORE".equals(map.get(str3))) {
                        mVar.add(str2);
                        break;
                    }
                }
            }
        }
        return mVar;
    }

    public LinkedHashMap d() {
        return this.sections;
    }

    public m k(String str, String str2) {
        m mVar = new m();
        Map map = (Map) this.sections.get(str);
        if (map != null) {
            for (String str3 : map.keySet()) {
                if (str3.startsWith(str2) && !"IGNORE".equals(map.get(str3))) {
                    mVar.add(str3);
                }
            }
        }
        return mVar;
    }

    public m f(String str, String str2, String str3) {
        m mVar = new m();
        Map map = (Map) this.sections.get(str);
        if (map != null) {
            for (String str4 : map.keySet()) {
                if (str4.startsWith(str2) || str4.startsWith(str3)) {
                    mVar.add(str4);
                }
            }
        }
        return mVar;
    }

    public boolean l(String str, String str2) {
        Map map = (Map) this.sections.get(str);
        if (map != null) {
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                if (((String) it.next()).startsWith(str2)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public m e(String str) {
        m mVar = new m();
        for (String str2 : this.sections.keySet()) {
            if (str2.startsWith(str) && g(str2)) {
                mVar.add(str2);
            }
        }
        return mVar;
    }

    public m m(String str, String str2) {
        m mVar = new m();
        for (String str3 : this.sections.keySet()) {
            if (str3.startsWith(str) || str3.startsWith(str2)) {
                if (g(str3)) {
                    mVar.add(str3);
                }
            }
        }
        return mVar;
    }

    public boolean f(String str) {
        if (this.sections.get(str) != null) {
            return true;
        }
        return false;
    }

    public boolean g(String str) {
        Map map = (Map) this.sections.get(str);
        if (map == null) {
            return false;
        }
        for (String str2 : map.keySet()) {
            if (str2 != null && !str2.startsWith("@")) {
                return true;
            }
        }
        return false;
    }

    public boolean n(String str, String str2) {
        if (getValueOrThrow(str, str2, true) != null) {
            return true;
        }
        return false;
    }

    public static boolean g(String str, String str2, String str3) {
        if (str3.equalsIgnoreCase("true")) {
            return true;
        }
        if (str3.equalsIgnoreCase("false")) {
            return false;
        }
        throw new RuntimeException("[" + str + "]" + str2 + ": Unexpected boolean value:'" + str3 + "'");
    }

    public static float h(String str, String str2, String str3) {
        try {
            return Float.parseFloat(str3);
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Failed to read float:" + str3);
        }
    }

    public static int i(String str, String str2, String str3) {
        try {
            return Integer.parseInt(str3);
        } catch (NumberFormatException e) {
            throw new RuntimeException("[" + str + "]" + str2 + ": Failed to read int:" + str3);
        }
    }

    public static AnimationTag j(String str, String str2, String str3) {
        String strTrim = str3.trim();
        if (strTrim.contains(",")) {
            throw new bo("[" + str + "]" + str2 + ": Unexpected single tag, got:'" + strTrim + "'");
        }
        if (strTrim.contains("\"")) {
            throw new bo("[" + str + "]" + str2 + ": tag cannot contain quote, got:'" + strTrim + "'");
        }
        if (strTrim.contains("'")) {
            throw new bo("[" + str + "]" + str2 + ": tag cannot contain quote, got:'" + strTrim + "'");
        }
        if (strTrim.contains(" ")) {
            throw new bo("[" + str + "]" + str2 + ": tag cannot contain space, got:'" + strTrim + "'");
        }
        return AnimationTag.c(strTrim);
    }
}
