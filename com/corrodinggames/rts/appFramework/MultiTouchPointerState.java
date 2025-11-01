package com.corrodinggames.rts.appFramework;

/* renamed from: com.corrodinggames.rts.appFramework.m */
/* loaded from: game-lib.jar:com/corrodinggames/rts/appFramework/m.class */
public class MultiTouchPointerState {

    /* renamed from: a */
    private int numPointers;

    /* renamed from: b */
    private float[] x = new float[10];

    /* renamed from: c */
    private float[] y = new float[10];

    /* renamed from: d */
    private float[] pressure = new float[10];

    /* renamed from: e */
    private int[] pointerIds = new int[10];

    /* renamed from: f */
    private float startX;

    /* renamed from: g */
    private float startY;

    /* renamed from: h */
    private float startPressure;

    /* renamed from: i */
    private float distX;

    /* renamed from: j */
    private float distY;

    /* renamed from: k */
    private boolean isDown;

    /* renamed from: l */
    private boolean isMultiTouch;

    /* renamed from: m */
    private boolean wasDown;

    /* renamed from: n */
    private int lastNumPointers;

    /* renamed from: o */
    private boolean isDragging;

    /* renamed from: p */
    private boolean isPinching;

    /* renamed from: q */
    private boolean isRotating;

    /* renamed from: r */
    private int historyCount;

    public MultiTouchPointerState() {
        for (int i = 0; i < this.x.length; i++) {
            this.x[i] = 40.0f;
        }
        for (int i2 = 0; i2 < this.y.length; i2++) {
            this.y[i2] = 40.0f;
        }
    }

    /* renamed from: a */
    public int getLastNumPointers() {
        return this.lastNumPointers;
    }

    /* renamed from: b */
    public boolean wasDown() {
        return this.wasDown;
    }

    /* renamed from: c */
    public void updateState() {
        this.wasDown = this.isDown;
        this.lastNumPointers = this.numPointers;
    }

    /* renamed from: a */
    public void setStart(float f, float f2) {
        this.x[0] = f;
        this.y[0] = f2;
        this.startX = this.x[0];
        this.startY = this.y[0];
        this.distY = 0.0f;
        this.distX = 0.0f;
    }

    /* renamed from: a */
    public void processEvent(float f, float f2, boolean z, int i) {
        this.historyCount = 0;
        this.numPointers = z ? 1 : 0;
        if (i != -1) {
            MultiTouchController.pointerIndices[0] = i;
        }
        this.x[0] = f;
        this.y[0] = f2;
        this.pressure[0] = 0.0f;
        this.pointerIds[0] = 0;
        this.isDown = z;
        this.isMultiTouch = false;
        if (this.isDown) {
            this.wasDown = this.isDown;
        }
        if (this.numPointers > 0) {
            this.lastNumPointers = this.numPointers;
        }
        this.startX = this.x[0];
        this.startY = this.y[0];
        this.startPressure = this.pressure[0];
        this.distY = 0.0f;
        this.distX = 0.0f;
        this.isRotating = false;
        this.isPinching = false;
        this.isDragging = false;
    }

    /* renamed from: d */
    public float[] getX() {
        return this.x;
    }

    /* renamed from: e */
    public int[] getPointerIndices() {
        return MultiTouchController.pointerIndices;
    }

    /* renamed from: f */
    public float[] getY() {
        return this.y;
    }
}
