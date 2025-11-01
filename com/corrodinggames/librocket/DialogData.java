package com.corrodinggames.librocket;

import com.ElementDocument;

/* renamed from: com.corrodinggames.librocket.d */
/* loaded from: game-lib.jar:com/corrodinggames/librocket/d.class */
public class DialogData {

    /* renamed from: a */
    ElementDocument document;

    /* renamed from: b */
    public String title;

    /* renamed from: c */
    public String message;

    /* renamed from: d */
    public String textInputValue;

    /* renamed from: e */
    public Object button1;

    /* renamed from: f */
    public Object button2;

    /* renamed from: g */
    public boolean isAlert = true;

    /* renamed from: h */
    public boolean showBackButton = true;

    /* renamed from: i */
    public Runnable onClose;

    public DialogData() {
    }

    public DialogData(ElementDocument elementDocument) {
        this.document = elementDocument;
    }
}
