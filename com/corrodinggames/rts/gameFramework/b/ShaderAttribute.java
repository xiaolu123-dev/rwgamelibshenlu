package com.corrodinggames.rts.gameFramework.b;

import android.opengl.GLES20;
import android.util.Log;

/* renamed from: com.corrodinggames.rts.gameFramework.b.o */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/b/o.class */
class ShaderAttribute extends ShaderVariable {
    public ShaderAttribute(String str) {
        super(str);
    }

    @Override // com.corrodinggames.rts.gameFramework.b.ShaderVariable
    public void a(int i) {
        if (this.c != i) {
            this.a = GLES20.glGetAttribLocation(i, this.b);
            this.c = i;
            OpenGLRenderer.r();
            if (this.a == -1) {
                Log.d(OpenGLRenderer.G, "loadHandle: Failed to find: " + this.b);
            }
        }
    }
}
