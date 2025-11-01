package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.gameFramework.j.MasterServerClient;
import java.lang.Thread;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/i.class */
public class i implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler a;

    i(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public synchronized void uncaughtException(Thread thread, Throwable th) {
        GameEngine gameEngine = null;
        try {
            try {
                GameEngine.gameModeRules = null;
                GameEngine.gameModeSettings = null;
                GameEngine.gameModeFlags = null;
                System.gc();
                try {
                    GameEngine.logInfo("uncaughtException start");
                    gameEngine = GameEngine.getInstance();
                    if (gameEngine != null && (th instanceof OutOfMemoryError)) {
                        GameEngine.logInfo("Freeing memory");
                        try {
                            TileMap.layerBufferManager = null;
                            if (gameEngine.tileMap != null) {
                                gameEngine.tileMap = null;
                            }
                            if (gameEngine.musicManager != null) {
                                gameEngine.musicManager.release();
                                gameEngine.musicManager = null;
                            }
                            System.gc();
                            GameEngine.logInfo("uncaughtException: Memory freed");
                        } catch (Throwable th2) {
                            GameEngine.logInfo("exception freeing memory");
                            th2.printStackTrace();
                        }
                    }
                    GameEngine.setTeamChatColor("gameEngine:uncaughtExceptionHandler", th);
                    String strHandleException = GameEngine.handleException(th);
                    boolean z = false;
                    boolean z2 = false;
                    if (gameEngine != null) {
                        SettingsEngine settingsEngine = gameEngine.settingsEngine;
                        if (settingsEngine != null) {
                            z = settingsEngine.shouldSendReports;
                        } else {
                            GameEngine.logInfo("CustomExceptionHandler: no settings");
                        }
                    } else {
                        GameEngine.logInfo("CustomExceptionHandler: no game");
                    }
                    if (GameEngine.isGameModeSandbox) {
                        GameEngine.logInfo("CustomExceptionHandler: a crash was already sent");
                        z = false;
                        z2 = true;
                    }
                    GameEngine.isGameModeSandbox = true;
                    if (z) {
                        try {
                            GameEngine.logInfo("Starting errorReport");
                            MasterServerClient.sendErrorReportAsync("uncaughtException", strHandleException);
                            GameEngine.logInfo("waiting");
                            Thread.sleep(800L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (!z2 && gameEngine != null && gameEngine.missionEngine2 != null) {
                        gameEngine.missionEngine2.a(th);
                    }
                    GameEngine.e("fatal", strHandleException);
                } catch (Exception e2) {
                    GameEngine.logInfo("exception sending crash");
                    e2.printStackTrace();
                }
                if (gameEngine != null) {
                    if (gameEngine.missionEngine2 != null && gameEngine.missionEngine2.a()) {
                        GameEngine.logInfo("gameCrashesDontExit=true");
                        if (1 == 0) {
                            GameEngine.logInfo("Crash was not handled, exiting");
                            Runtime.getRuntime().halt(1);
                            return;
                        }
                        return;
                    }
                    if (gameEngine.networkEngine != null && gameEngine.networkEngine.B) {
                        GameEngine.logInfo("Sending disconnect");
                        gameEngine.networkEngine.c("Game crash");
                    }
                }
                if (!GameEngine.isDesktopVersionStatic) {
                    if (this.a != null) {
                        GameEngine.logInfo("CustomExceptionHandler: sending to: defaultUEH.uncaughtException");
                        this.a.uncaughtException(thread, th);
                        GameEngine.logInfo("CustomExceptionHandler: back from: defaultUEH.uncaughtException");
                    } else {
                        GameEngine.logInfo("CustomExceptionHandler: defaultUEH==null");
                        System.exit(2);
                    }
                }
                GameEngine.lastThrowable = th;
                if (1 == 0) {
                    GameEngine.logInfo("Crash was not handled, exiting");
                    Runtime.getRuntime().halt(1);
                }
            } catch (Throwable th3) {
                GameEngine.logInfo("Exception in uncaughtException");
                th3.printStackTrace();
                if (0 == 0) {
                    GameEngine.logInfo("Crash was not handled, exiting");
                    Runtime.getRuntime().halt(1);
                }
            }
        } catch (Throwable th4) {
            if (0 == 0) {
                GameEngine.logInfo("Crash was not handled, exiting");
                Runtime.getRuntime().halt(1);
            }
            throw th4;
        }
    }
}
