package com.corrodinggames.rts.game.units.a;

import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import java.util.HashMap;

/* renamed from: com.corrodinggames.rts.game.units.a.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/a/c.class */
public class ActionId {

    /* renamed from: c */
    private static final HashMap internMap = new HashMap();

    /* renamed from: a */
    public static final ActionId NONE = isSameInstance("-1");

    /* renamed from: b */
    String id;

    /* renamed from: a */
    public static ActionId isSameInstance(String str) {
        ActionId actionId = (ActionId) internMap.get(str);
        if (actionId != null) {
            return actionId;
        }
        ActionId actionId2 = new ActionId(str);
        internMap.put(str, actionId2);
        return actionId2;
    }

    /* renamed from: a */
    public String getId() {
        return this.id;
    }

    private ActionId(String str) {
        this.id = str;
    }

    /* renamed from: a */
    public static void serialize(GameOutputStream gameOutputStream, ActionId actionId) {
        String str = null;
        if (actionId != null) {
            str = actionId.id;
        }
        gameOutputStream.writeStringNullable(str);
    }

    /* renamed from: a */
    public static ActionId deserialize(GameInputStream gameInputStream) {
        String nullableString = gameInputStream.readNullableString();
        if (nullableString != null) {
            return isSameInstance(nullableString);
        }
        return null;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return this.id.hashCode();
    }

    public String toString() {
        return "ActionId(" + this.id + ")";
    }

    /* renamed from: a */
    public final boolean fromString(ActionId actionId) {
        return this == actionId;
    }
}
