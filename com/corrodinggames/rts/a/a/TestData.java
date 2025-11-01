package com.corrodinggames.rts.a.a;

/* renamed from: com.corrodinggames.rts.a.a.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/a/a/g.class */
public final class TestData {

    /* renamed from: a */
    int valueA;

    /* renamed from: b */
    int valueB;

    /* renamed from: c */
    boolean useValueB;
    final /* synthetic */ PerformanceTests d;

    public TestData(PerformanceTests performanceTests) {
        this.d = performanceTests;
    }

    /* renamed from: a */
    public final int getValue() {
        return this.useValueB ? this.valueB : this.valueA;
    }
}
