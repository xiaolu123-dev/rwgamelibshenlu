package com.corrodinggames.rts.gameFramework.utility;

/* renamed from: com.corrodinggames.rts.gameFramework.utility.ad */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/ad.class */
public class ObjectPool {

    /* renamed from: a */
    private final Object[] pool;

    /* renamed from: b */
    private int size;

    /* renamed from: c */
    private final boolean strict = false;

    public ObjectPool(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.pool = new Object[i];
    }

    /* renamed from: a */
    public Object get() {
        if (this.size > 0) {
            int i = this.size - 1;
            Object obj = this.pool[i];
            this.pool[i] = null;
            this.size--;
            return obj;
        }
        return null;
    }

    /* renamed from: a */
    public boolean release(Object obj) {
        if (this.size < this.pool.length) {
            this.pool[this.size] = obj;
            this.size++;
            return true;
        }
        return false;
    }
}
