package com.corrodinggames.rts.java.audio.a;

import java.util.NoSuchElementException;

/* loaded from: game-lib.jar:com/corrodinggames/rts/java/audio/a/p.class */
public class p extends r {
    q a;

    @Override // com.corrodinggames.rts.java.audio.a.r, java.util.Iterator
    public /* bridge */ /* synthetic */ void remove() {
        super.remove();
    }

    @Override // com.corrodinggames.rts.java.audio.a.r
    public /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    public p(ObjectMap objectMap) {
        super(objectMap);
        this.a = new q();
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public q next() {
        if (!this.b) {
            throw new NoSuchElementException();
        }
        if (!this.f) {
            throw new AudioException("#iterator() cannot be used nested.");
        }
        Object[] objArr = this.c.b;
        this.a.a = objArr[this.d];
        this.a.b = this.c.c[this.d];
        this.e = this.d;
        d();
        return this.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f) {
            return this.b;
        }
        throw new AudioException("#iterator() cannot be used nested.");
    }

    @Override // java.lang.Iterable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public p iterator() {
        return this;
    }
}
