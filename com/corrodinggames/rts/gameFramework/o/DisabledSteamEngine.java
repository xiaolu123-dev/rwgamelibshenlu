package com.corrodinggames.rts.gameFramework.o;

import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.i.ModInfo;

/* renamed from: com.corrodinggames.rts.gameFramework.o.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/o/a.class */
public class DisabledSteamEngine {
    public static DisabledSteamEngine a = new DisabledSteamEngine();

    public static DisabledSteamEngine a() {
        return a;
    }

    public void b() {
        GameEngine.logInfo("SteamEngine - blank init");
    }

    public void a(float f) {
    }

    public String c() {
        return null;
    }

    public void d() {
        GameEngine.logInfo("SteamEngine - disableSteam - already disabled");
    }

    public boolean e() {
        return !f();
    }

    public boolean f() {
        return true;
    }

    public void g() {
        GameEngine.logInfo("disabledSteam - showInviteDialog");
        GameEngine.getInstance().getTeamColorShared("steam API not connected");
    }

    public void h() {
        GameEngine.logInfo("Steam: alertNotEnabled");
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine != null) {
            gameEngine.getTeamColorShared("steam API not connected");
        }
    }

    public void i() {
    }

    public void j() {
    }

    public void k() {
    }

    public void l() {
        GameEngine.logInfo("disabledSteam - loadWorkshopMods");
    }

    public void m() {
        GameEngine.logInfo("disabledSteam - showWorkshop");
    }

    public void a(ModInfo modInfo) {
        GameEngine.logInfo("disabledSteam - showWorkshopMod");
    }

    public void b(ModInfo modInfo) {
        GameEngine.logInfo("disabledSteam - publishWorkshopMod");
    }

    public void a(ModInfo modInfo, boolean z, String str) {
        GameEngine.logInfo("disabledSteam - uploadWorkshopMod");
    }
}
