package com.corrodinggames.rts.gameFramework;

import java.util.HashMap;

/* renamed from: com.corrodinggames.rts.gameFramework.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/b.class */
public class CommandGroup {
    public byte a;
    HashMap b = new HashMap();

    public void a(CommandGroup commandGroup) {
        this.b.put(Byte.valueOf(commandGroup.a), commandGroup);
    }
}
