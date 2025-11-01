package com.corrodinggames.rts.gameFramework.utility;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/n.class */
class n implements Iterator {
    private int b;
    private int c;
    private int d;
    final /* synthetic */ m a;

    private n(m mVar) {
        this.a = mVar;
        this.b = this.a.a;
        this.c = -1;
        this.d = this.a.modCount;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b != 0;
    }

    @Override // java.util.Iterator
    public Object next() {
        m mVar = this.a;
        int i = this.b;
        if (mVar.modCount != this.d) {
            throw new ConcurrentModificationException();
        }
        if (i == 0) {
            throw new NoSuchElementException();
        }
        this.b = i - 1;
        Object[] objArr = mVar.b;
        int i2 = mVar.a - i;
        this.c = i2;
        return objArr[i2];
    }

    @Override // java.util.Iterator
    public void remove() {
        Object[] objArr = this.a.b;
        int i = this.c;
        if (this.a.modCount != this.d) {
            throw new ConcurrentModificationException();
        }
        if (i < 0) {
            throw new IllegalStateException();
        }
        System.arraycopy(objArr, i + 1, objArr, i, this.b);
        m mVar = this.a;
        int i2 = mVar.a - 1;
        mVar.a = i2;
        objArr[i2] = null;
        this.c = -1;
        this.d = m.d(this.a);
    }
}
