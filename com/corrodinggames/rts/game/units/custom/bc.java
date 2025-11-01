package com.corrodinggames.rts.game.units.custom;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bc.class */
public class bc {

    /* renamed from: a */
    public String locale;

    /* renamed from: b */
    public String text;

    public bc() {
    }

    public bc(String str, String str2) {
        this.locale = str;
        this.text = str2;
    }

    public void a(String str, String str2) {
        if (this.text != null) {
            this.text = this.text.replaceAll(str, str2);
        }
    }
}
