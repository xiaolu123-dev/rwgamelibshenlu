package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.local.Locale;
import java.util.ArrayList;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/aj.class */
public class aj {

    /* renamed from: a */
    public static final aj EMPTY_INSTANCE = a(VariableScope.nullOrMissingString);

    /* renamed from: b */
    public ak[] parsedParts;

    /* renamed from: c */
    public bc[] localizedParts;

    /* renamed from: d */
    public String cachedString;

    /* renamed from: e */
    public int cacheState = -1;

    /* renamed from: f */
    public String formatString;

    /* renamed from: g */
    public String errorMessage;

    /* renamed from: h */
    CustomUnitConfig customUnitConfig;

    public static aj a(String str) {
        aj ajVar = new aj();
        ArrayList arrayList = new ArrayList();
        bc bcVar = new bc();
        bcVar.locale = null;
        bcVar.text = str;
        arrayList.add(bcVar);
        ajVar.localizedParts = (bc[]) arrayList.toArray(new bc[0]);
        ajVar.a();
        return ajVar;
    }

    public static aj a(LocaleString localeString) {
        if (localeString == null) {
            return null;
        }
        aj ajVar = new aj();
        ajVar.customUnitConfig = CustomUnitConfig.instance;
        ajVar.localizedParts = localeString.b;
        ajVar.formatString = localeString.e;
        if (ajVar.localizedParts != null) {
            for (bc bcVar : ajVar.localizedParts) {
                if (bcVar.text == null || bcVar.text.contains("%{")) {
                }
            }
        }
        ajVar.c();
        return ajVar;
    }

    public aj() {
    }

    public aj(CustomUnitConfig customUnitConfig, LocaleString localeString) {
        this.customUnitConfig = customUnitConfig;
        this.localizedParts = localeString.b;
        this.formatString = localeString.e;
        if (this.localizedParts != null) {
            for (bc bcVar : this.localizedParts) {
                if (bcVar.text != null && bcVar.text.contains("%{")) {
                    a(bcVar.text, true);
                }
            }
        }
        a();
    }

    public void a() {
        a(true);
    }

    public void a(boolean z) {
        c();
        if (this.cachedString != null && this.cachedString.contains("%{")) {
            this.parsedParts = a(this.cachedString, z);
        } else {
            this.parsedParts = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x012f, code lost:
    
        return (com.corrodinggames.rts.game.units.custom.ak[]) r0.toArray(new com.corrodinggames.rts.game.units.custom.ak[0]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.corrodinggames.rts.game.units.custom.ak[] a(java.lang.String r7, boolean r8) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.units.custom.aj.a(java.lang.String, boolean):com.corrodinggames.rts.game.units.custom.ak[]");
    }

    public String a(BaseUnit baseUnit) {
        if (!(baseUnit instanceof UnitEntity)) {
            return "<No unit>:" + this.cachedString;
        }
        UnitEntity unitEntity = (UnitEntity) baseUnit;
        StringBuffer stringBuffer = new StringBuffer();
        for (ak akVar : this.parsedParts) {
            stringBuffer.append(akVar.a(unitEntity));
        }
        return stringBuffer.toString();
    }

    public String b(BaseUnit baseUnit) {
        if (this.cacheState == Locale.reloadCount) {
            if (this.parsedParts != null) {
                return a(baseUnit);
            }
            return this.cachedString;
        }
        a(false);
        if (this.parsedParts != null) {
            return a(baseUnit);
        }
        return this.cachedString;
    }

    public String b() {
        if (this.cacheState == Locale.reloadCount) {
            return this.cachedString;
        }
        a(false);
        return this.cachedString;
    }

    public void c() {
        if (this.formatString != null) {
            this.cacheState = Locale.reloadCount;
            this.cachedString = Locale.get(this.formatString, new Object[0]);
            return;
        }
        String language = Locale.getLanguage();
        for (bc bcVar : this.localizedParts) {
            if (language.equals(bcVar.locale)) {
                this.cacheState = Locale.reloadCount;
                this.cachedString = bcVar.text;
                return;
            }
        }
        for (bc bcVar2 : this.localizedParts) {
            if (bcVar2.locale == null) {
                this.cacheState = Locale.reloadCount;
                this.cachedString = bcVar2.text;
                return;
            }
        }
        this.cacheState = Locale.reloadCount;
        this.cachedString = "<NO DEFAULT TEXT FOUND>";
    }
}
