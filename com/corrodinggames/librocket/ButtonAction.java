package com.corrodinggames.librocket;

/* renamed from: com.corrodinggames.librocket.e */
/* loaded from: game-lib.jar:com/corrodinggames/librocket/e.class */
public class ButtonAction {

    /* renamed from: a */
    public String text;

    /* renamed from: b */
    public Runnable runnable;

    /* renamed from: c */
    public boolean closesDialog = false;

    public ButtonAction(String str, Runnable runnable) {
        this.text = str;
        this.runnable = runnable;
    }
}
