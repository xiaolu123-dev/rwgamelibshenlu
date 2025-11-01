package com.corrodinggames.rts.gameFramework.utility;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/p.class */
class p implements Iterator {
    private int b;
    private int c;
    private int d;
    final /* synthetic */ o a;

    private p(o oVar) {
        this.a = oVar;
        this.b = this.a.c;
        this.c = -1;
        this.d = this.a.modCount;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b != 0;
    }

    @Override // java.util.Iterator
    public Object next() {
        o oVar = this.a;
        int i = this.b;
        if (oVar.modCount != this.d) {
            throw new ConcurrentModificationException();
        }
        if (i == 0) {
            throw new NoSuchElementException();
        }
        this.b = i - 1;
        Object[] objArr = oVar.d;
        int i2 = oVar.c - i;
        this.c = i2;
        return objArr[i2];
    }

    @Override // java.util.Iterator
    public void remove() {
        Object[] objArr = this.a.d;
        int i = this.c;
        if (this.a.modCount != this.d) {
            throw new ConcurrentModificationException();
        }
        if (i < 0) {
            throw new IllegalStateException();
        }
        System.arraycopy(objArr, i + 1, objArr, i, this.b);
        o oVar = this.a;
        int i2 = oVar.c - 1;
        oVar.c = i2;
        objArr[i2] = null;
        this.c = -1;
        this.d = o.d(this.a);
    }
}
