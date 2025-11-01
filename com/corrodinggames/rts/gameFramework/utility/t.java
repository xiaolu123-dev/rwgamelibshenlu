package com.corrodinggames.rts.gameFramework.utility;

import com.corrodinggames.rts.gameFramework.GameObject;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/t.class */
class t implements Iterator {
    private int b;
    private int c;
    private int d;
    final /* synthetic */ s a;

    private t(s sVar) {
        this.a = sVar;
        this.b = this.a.b;
        this.c = -1;
        this.d = this.a.modCount;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b != 0;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public GameObject next() {
        s sVar = this.a;
        int i = this.b;
        if (sVar.modCount != this.d) {
            throw new ConcurrentModificationException("on:" + this.a.d + " (modCount:" + this.a.modCount + " expectedModCount:" + this.d + ")");
        }
        if (i == 0) {
            throw new NoSuchElementException();
        }
        this.b = i - 1;
        GameObject[] gameObjectArr = sVar.c;
        int i2 = sVar.b - i;
        this.c = i2;
        return gameObjectArr[i2];
    }

    @Override // java.util.Iterator
    public void remove() {
        GameObject[] gameObjectArr = this.a.c;
        int i = this.c;
        if (this.a.modCount != this.d) {
            throw new ConcurrentModificationException("on:" + this.a.d + " (modCount:" + this.a.modCount + " expectedModCount:" + this.d + ")");
        }
        if (i < 0) {
            throw new IllegalStateException();
        }
        System.arraycopy(gameObjectArr, i + 1, gameObjectArr, i, this.b);
        s sVar = this.a;
        int i2 = sVar.b - 1;
        sVar.b = i2;
        gameObjectArr[i2] = null;
        this.c = -1;
        this.d = s.f(this.a);
    }
}
