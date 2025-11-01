package com.corrodinggames.rts.gameFramework.n;

import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.n.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/n/b.class */
public class TriggerGroup {
    com.corrodinggames.rts.gameFramework.utility.m a = new com.corrodinggames.rts.gameFramework.utility.m();
    boolean b;

    public void a(MapTrigger mapTrigger) {
        this.a.add(mapTrigger);
    }

    public boolean a() {
        return this.a.a > 0;
    }

    public boolean b() {
        boolean z = false;
        boolean z2 = true;
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            if (((MapTrigger) it.next()).j) {
                z = true;
            } else {
                z2 = false;
            }
        }
        if (this.b && !z2) {
            z = false;
        }
        return z;
    }
}
