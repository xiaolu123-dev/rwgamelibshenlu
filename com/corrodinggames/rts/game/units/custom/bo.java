package com.corrodinggames.rts.game.units.custom;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bo.class */
public class bo extends Exception {

    /* renamed from: b */
    public String messageDetail;

    /* renamed from: c */
    public String filePath;

    /* renamed from: d */
    public String errorContext;

    public bo(String str, String str2) {
        super(str);
        this.messageDetail = str2;
    }

    public bo(String str) {
        super(str);
    }

    public bo(String str, String str2, String str3) {
        super(str);
        this.filePath = str2;
        this.errorContext = str3;
    }

    public bo(String str, Exception exc) {
        super(str, exc);
    }
}
