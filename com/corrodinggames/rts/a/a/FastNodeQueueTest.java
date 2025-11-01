package com.corrodinggames.rts.a.a;

import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.a.a.k */
/* loaded from: game-lib.jar:com/corrodinggames/rts/a/a/k.class */
public class FastNodeQueueTest extends Test {
    /* renamed from: a */
    public com.corrodinggames.rts.gameFramework.k.n createTestNode(int i) {
        com.corrodinggames.rts.gameFramework.k.n nVar = new com.corrodinggames.rts.gameFramework.k.n();
        nVar.a((short) i, (short) 0);
        nVar.a(0, 0, 0);
        return nVar;
    }

    /* renamed from: a */
    public void runAllTests() {
        GameEngine.logInfo("== Testing FastNodeQueue ==");
        runQueueTest(new com.corrodinggames.rts.gameFramework.k.d());
        GameEngine.logInfo("== Testing FastNodeQueue2 ==");
        runQueueTest(new com.corrodinggames.rts.gameFramework.k.e());
    }

    /* renamed from: a */
    public void runQueueTest(com.corrodinggames.rts.gameFramework.k.j jVar) {
        com.corrodinggames.rts.gameFramework.k.n nVarCreateTestNode = createTestNode(1);
        com.corrodinggames.rts.gameFramework.k.n nVarCreateTestNode2 = createTestNode(2);
        com.corrodinggames.rts.gameFramework.k.n nVarCreateTestNode3 = createTestNode(3);
        com.corrodinggames.rts.gameFramework.k.n nVarCreateTestNode4 = createTestNode(4);
        GameEngine.logInfo("sequential");
        jVar.b();
        jVar.a(nVarCreateTestNode);
        jVar.a(nVarCreateTestNode2);
        jVar.a(nVarCreateTestNode3);
        jVar.a(nVarCreateTestNode4);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode2);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode3);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode4);
        GameEngine.logInfo("reverse sequence");
        jVar.b();
        jVar.a(nVarCreateTestNode4);
        jVar.a(nVarCreateTestNode3);
        jVar.a(nVarCreateTestNode2);
        jVar.a(nVarCreateTestNode);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode2);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode3);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode4);
        GameEngine.logInfo("sequential with noise");
        jVar.b();
        jVar.a(nVarCreateTestNode);
        for (int i = 0; i < 1000; i++) {
            jVar.a(createTestNode(100 + i));
        }
        Assert.assertEquals(jVar.a(), nVarCreateTestNode);
        jVar.a(nVarCreateTestNode2);
        jVar.a(nVarCreateTestNode3);
        for (int i2 = 0; i2 < 1000; i2++) {
            jVar.a(createTestNode(100 + i2));
        }
        Assert.assertEquals(jVar.a(), nVarCreateTestNode2);
        jVar.a(nVarCreateTestNode4);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode3);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode4);
        GameEngine.logInfo("reverse sequence with noise");
        jVar.b();
        jVar.a(nVarCreateTestNode4);
        jVar.a(nVarCreateTestNode3);
        for (int i3 = 0; i3 < 1000; i3++) {
            jVar.a(createTestNode(100 + i3));
        }
        jVar.a(nVarCreateTestNode2);
        for (int i4 = 0; i4 < 1000; i4++) {
            jVar.a(createTestNode(100 + i4));
        }
        jVar.a(nVarCreateTestNode);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode2);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode3);
        Assert.assertEquals(jVar.a(), nVarCreateTestNode4);
    }
}
