package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.game.units.BaseUnit;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.bl */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/bl.class */
public class UnitEventManager {
    com.corrodinggames.rts.gameFramework.utility.m a = new com.corrodinggames.rts.gameFramework.utility.m();

    public void a(BaseUnit baseUnit, BaseUnit baseUnit2) {
        if (this.a.a > 0) {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((UnitEventListener) it.next()).a(baseUnit, baseUnit2, null);
            }
        }
    }
}
