package com.corrodinggames.rts.game.units.custom.f;

import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.bo;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/f/a.class */
public class a {
    static final Pattern a = Pattern.compile("\\$\\{([^\\}]*)\\}");
    static final Pattern b = Pattern.compile("[A-Za-z_][A-Za-z_.0-9]*");
    static b c = new b();

    public static void a(CustomUnitConfig customUnitConfig, IniFile iniFile) {
        int i = 0;
        c.a();
        Iterator it = iniFile.d("@global ").iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = iniFile.k(str, "@global ").iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                String strTrim = str2.substring("@global ".length()).trim();
                try {
                    e.a(strTrim);
                    if (iniFile.f(strTrim)) {
                        throw new bo("[" + str + "]" + str2 + ": A section already has that name");
                    }
                    String valueStrict = iniFile.getValueStrict(str, str2);
                    if (valueStrict.contains("${")) {
                        throw new bo("[" + str + "]" + str2 + " has dynamic value: '" + valueStrict + "', this is not yet supported");
                    }
                    c.a.a(strTrim, valueStrict);
                } catch (bo e) {
                    throw new bo("[" + str + "]" + str2 + ": " + e.getMessage());
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMapD = iniFile.d();
        for (String str3 : linkedHashMapD.keySet()) {
            if (str3 != null && !str3.startsWith("comment_") && !str3.startsWith("template_")) {
                b bVarB = c.b();
                Iterator it3 = iniFile.k(str3, "@define ").iterator();
                while (it3.hasNext()) {
                    String str4 = (String) it3.next();
                    String strTrim2 = str4.substring("@define ".length()).trim();
                    try {
                        e.a(strTrim2);
                        if (iniFile.f(strTrim2)) {
                            throw new bo("[" + str3 + "]" + str4 + ": A section already has that name");
                        }
                        String valueStrict2 = iniFile.getValueStrict(str3, str4);
                        if (valueStrict2.contains("${")) {
                            throw new bo("[" + str3 + "]" + str4 + " has dynamic value: '" + valueStrict2 + "', this is not yet supported");
                        }
                        bVarB.b.a(strTrim2, valueStrict2);
                    } catch (bo e2) {
                        throw new bo("[" + str3 + "]" + str4 + ": " + e2.getMessage());
                    }
                }
                Map map = (Map) linkedHashMapD.get(str3);
                for (String str5 : map.keySet()) {
                    String str6 = (String) map.get(str5);
                    if (str6 != null && str6.contains("${")) {
                        int i2 = 0;
                        StringBuffer stringBuffer = new StringBuffer();
                        Matcher matcher = a.matcher(str6);
                        while (matcher.find()) {
                            i2++;
                            if (i2 > 100) {
                                throw new bo("[" + str3 + "]" + str5 + ": Too many loops while parsing");
                            }
                            String strGroup = matcher.group(1);
                            i++;
                            try {
                                String strA = bVarB.a(customUnitConfig, iniFile, str3, strGroup);
                                if (!strGroup.equals(strA)) {
                                }
                                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement(strA));
                            } catch (bo e3) {
                                e3.printStackTrace();
                                throw new bo("[" + str3 + "]" + str5 + ": " + e3.getMessage());
                            }
                        }
                        matcher.appendTail(stringBuffer);
                        arrayList.add(new c(str3, str5, stringBuffer.toString()));
                    }
                }
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            c cVar = (c) it4.next();
            iniFile.e(cVar.a, cVar.b, cVar.c);
        }
        arrayList.clear();
    }
}
