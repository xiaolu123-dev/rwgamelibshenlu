package com.corrodinggames.rts.gameFramework;

import java.util.Comparator;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.corrodinggames.rts.gameFramework.x */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/x.class */
public class GameObjectComparator implements Comparator {
    GameObjectComparator() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(GameObject gameObject, GameObject gameObject2) {
        if (gameObject.em > gameObject2.em) {
            return 1;
        }
        if (gameObject.em < gameObject2.em) {
            return -1;
        }
        if (gameObject.en > gameObject2.en) {
            return 1;
        }
        if (gameObject.en < gameObject2.en) {
            return -1;
        }
        if (gameObject.posY > gameObject2.posY) {
            return 1;
        }
        return gameObject.posY < gameObject2.posY ? -1 : 0;
    }
}
