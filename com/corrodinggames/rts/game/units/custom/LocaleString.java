package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.local.Locale;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.custom.bb */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bb.class */
public class LocaleString {
    public static final LocaleString a = a(VariableScope.nullOrMissingString);
    public bc[] b;
    public String c;
    public int d = -1;
    public String e;

    public static LocaleString a(String str) {
        LocaleString localeString = new LocaleString();
        ArrayList arrayList = new ArrayList();
        bc bcVar = new bc();
        bcVar.locale = null;
        bcVar.text = str;
        arrayList.add(bcVar);
        localeString.b = (bc[]) arrayList.toArray(new bc[0]);
        localeString.b();
        return localeString;
    }

    public static LocaleString b(String str) {
        LocaleString localeString = new LocaleString();
        localeString.e = str;
        localeString.b();
        return localeString;
    }

    public LocaleString() {
    }

    public LocaleString(bc[] bcVarArr) {
        this.b = bcVarArr;
    }

    public boolean a() {
        if (this.b != null) {
            for (bc bcVar : this.b) {
                if (bcVar.text != null && !VariableScope.nullOrMissingString.equals(bcVar.text)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public void a(String str, String str2) {
        if (this.b != null) {
            for (bc bcVar : this.b) {
                bcVar.a(str, str2);
            }
        } else {
            GameEngine.getScaledValue("LocaleString: replaceAll with null strings");
        }
        this.d = -1;
    }

    public String b() {
        if (this.d == Locale.reloadCount) {
            return this.c;
        }
        if (this.e != null) {
            this.d = Locale.reloadCount;
            this.c = Locale.get(this.e, new Object[0]);
            return this.c;
        }
        String language = Locale.getLanguage();
        for (bc bcVar : this.b) {
            if (language.equals(bcVar.locale)) {
                this.d = Locale.reloadCount;
                this.c = bcVar.text;
                return this.c;
            }
        }
        for (bc bcVar2 : this.b) {
            if (bcVar2.locale == null) {
                this.d = Locale.reloadCount;
                this.c = bcVar2.text;
                return this.c;
            }
        }
        this.d = Locale.reloadCount;
        this.c = "<NO DEFAULT TEXT FOUND>";
        return this.c;
    }
}
