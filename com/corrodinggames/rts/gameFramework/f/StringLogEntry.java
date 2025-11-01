package com.corrodinggames.rts.gameFramework.f;

/* renamed from: com.corrodinggames.rts.gameFramework.f.aq */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/aq.class */
class StringLogEntry extends WarLogEntry {
    public StringLogEntry(String str) {
        super(-1000.0f, -1000.0f);
        this.g = str;
    }

    @Override // com.corrodinggames.rts.gameFramework.f.WarLogEntry
    public boolean a(WarLogEntry warLogEntry) {
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.f.WarLogEntry
    public void b(WarLogEntry warLogEntry) {
    }

    @Override // com.corrodinggames.rts.gameFramework.f.WarLogEntry
    public String a() {
        return this.g;
    }
}
