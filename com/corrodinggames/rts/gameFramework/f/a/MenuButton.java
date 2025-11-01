package com.corrodinggames.rts.gameFramework.f.a;

/* renamed from: com.corrodinggames.rts.gameFramework.f.a.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/a/b.class */
public class MenuButton extends TextLabel {
    public MenuButton() {
        this.c = UIStyle.j;
    }

    @Override // com.corrodinggames.rts.gameFramework.f.a.TextLabel, com.corrodinggames.rts.gameFramework.f.a.UIElement
    public void a(float f, float f2) {
        if (this.u) {
            this.c = UIStyle.k;
        } else {
            this.c = UIStyle.j;
        }
        super.a(f, f2);
    }
}
