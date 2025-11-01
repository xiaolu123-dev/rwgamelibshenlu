package com.corrodinggames.rts.game.units.custom;

/* renamed from: com.corrodinggames.rts.game.units.custom.b */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/b.class */
class CustomUnitAnimation extends CustomUnitData {

    /* renamed from: e */
    public CustomUnitSpawnList effect;

    /* renamed from: f */
    public float offsetX;

    /* renamed from: g */
    public float offsetY;

    /* renamed from: h */
    public boolean finalized;

    public CustomUnitAnimation(float f, float f2) {
        super(f, f2);
    }

    public void a(CustomUnitConfig customUnitConfig, String str, String str2) {
        try {
            if (str.equalsIgnoreCase("x")) {
                this.offsetX = Float.parseFloat(str2);
            } else if (str.equalsIgnoreCase("y")) {
                this.offsetY = Float.parseFloat(str2);
            } else {
                if (str.equalsIgnoreCase("name")) {
                    this.effect = customUnitConfig.a(str2, (CustomUnitSpawnList) null);
                    return;
                }
                throw new bo("Unknown event key:" + str + " on animation");
            }
        } catch (NumberFormatException e) {
            throw new bo("Failed to parse float:" + str2);
        }
    }

    public void finalize() {
        this.finalized = true;
        if (this.effect == null) {
            throw new bo("Animation effect missing key 'name'");
        }
    }

    public void a(CustomUnit customUnit) {
        if (this.effect != null) {
            float f = customUnit.posX;
            float f2 = customUnit.posY;
            this.effect.a(f + this.offsetX, f2 + this.offsetY, customUnit.posZ, customUnit.rotationSpeed, customUnit);
        }
    }
}
