package com.corrodinggames.librocket;

import android.app.Activity;
import com.corrodinggames.librocket.scripts.Root;
import com.corrodinggames.librocket.scripts.ScriptEngine;
import com.corrodinggames.rts.appFramework.GameView;
import com.corrodinggames.rts.appFramework.LevelSelectActivity;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.j.PasswordHandler;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.k;
import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.LinkedList;

/* renamed from: com.corrodinggames.librocket.a */
/* loaded from: game-lib.jar:com/corrodinggames/librocket/a.class */
public abstract class GameMainManager {

    /* renamed from: a */
    protected static GameMainManager instance;

    /* renamed from: b */
    public LibRocketManager libRocketManager;

    /* renamed from: c */
    public GameView gameView;
    boolean d = true;

    /* renamed from: e */
    boolean isGamePaused = true;

    /* renamed from: g */
    public abstract void applyResolution();

    /* renamed from: h */
    public abstract void postUpdate();

    /* renamed from: i */
    public abstract int getModifiers();

    /* renamed from: d */
    public abstract void setMouseGrabbed(boolean z);

    /* renamed from: a */
    public static GameMainManager getInstance() {
        return instance;
    }

    /* renamed from: a */
    public void init(LibRocketManager libRocketManager, GameView gameView) {
        this.libRocketManager = libRocketManager;
        this.gameView = gameView;
    }

    /* renamed from: b */
    public void showMainMenu() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine != null) {
            gameEngine.colorizeLogMessage((Activity) null, this.gameView, true);
        } else {
            GameEngine.logInfo("showMainMenu: game is null");
        }
        this.libRocketManager.setDocument("mainMenu.rml");
    }

    /* renamed from: c */
    public void setGamePaused2() {
    }

    /* renamed from: d */
    public void showSettings() {
        this.libRocketManager.setDocument("settings.rml");
    }

    /* renamed from: e */
    public void showLeaderboard() {
        this.libRocketManager.setDocument("leaderboard.rml");
    }

    /* renamed from: a */
    public synchronized void setGamePaused(boolean z) {
        this.isGamePaused = z;
        resumeGame();
    }

    /* renamed from: f */
    public synchronized void resumeGame() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine == null) {
            GameEngine.getScaledValue("Main::resumeGame(): game==null");
        } else {
            gameEngine.isGamePausedOrMinimized2 = true;
            gameEngine.colorizeLogMessage((Activity) null, this.gameView, this.isGamePaused);
        }
    }

    /* renamed from: b */
    public synchronized void endGame(boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!z) {
            GameEngine.logInfo("endGame: queDisconnectAndWait");
            gameEngine.networkEngine.u();
        } else {
            GameEngine.logInfo("endGame: network disconnect");
            gameEngine.networkEngine.b("shutdownServer");
        }
    }

    /* renamed from: a */
    public synchronized void loadGame(String str) {
        endGame(true);
        GameEngine.getInstance();
        this.isGamePaused = false;
        LevelSelectActivity.startNewGame(str, false, 8, 0, true, false);
        resumeGame();
    }

    /* renamed from: c */
    public void showAbout(boolean z) {
        this.isGamePaused = z;
    }

    /* renamed from: j */
    public boolean isUIReady() {
        if (this.libRocketManager != null && !this.libRocketManager.isGuiVisible()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void onKeyDown(int i, char c) {
        int iInitializeGdxToAndroidMapping = SlickToAndroidKeycodes.initializeGdxToAndroidMapping(i);
        if (isUIReady()) {
            Integer numInitializeAndroidToGdxMapping = SlickToAndroidKeycodes.initializeAndroidToGdxMapping(i);
            Object activeDocumentMetadata = this.libRocketManager.getActiveDocumentMetadata("event_onkeydown");
            if (activeDocumentMetadata != null) {
                ScriptEngine.getInstance().addScriptToQueue(activeDocumentMetadata + "(" + iInitializeGdxToAndroidMapping + ");");
                if (this.libRocketManager.getCurrentPopup() != null) {
                    return;
                }
            }
            if (c > 255) {
                ScriptEngine.getInstance().addRunnableToQueue(new Runnable() { // from class: com.corrodinggames.librocket.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GameMainManager.this.libRocketManager.scriptEngine.getRoot().event_unicodeEntered();
                    }
                });
            }
            if (i == 30 && getModifiers() == 1) {
                this.libRocketManager.processKeyDown(93, 0);
                this.libRocketManager.processKeyUp(93, 0);
                this.libRocketManager.processKeyDown(91, 2);
                this.libRocketManager.processKeyUp(91, 2);
                return;
            }
            if (i == 46 && getModifiers() == 1) {
                this.libRocketManager.processKeyDown(14, 1);
                return;
            }
            if (i == 47 && getModifiers() == 1) {
                this.libRocketManager.processKeyDown(33, 1);
                return;
            }
            if (numInitializeAndroidToGdxMapping != null) {
                this.libRocketManager.processKeyDown(numInitializeAndroidToGdxMapping.intValue(), getModifiers());
            } else if (c != 0) {
                if (Character.isISOControl(c)) {
                    if (c == '\b') {
                        GameEngine.logInfo("backspace char pressed");
                        this.libRocketManager.processKeyDown(69, 0);
                        this.libRocketManager.processKeyUp(69, 0);
                    } else {
                        GameEngine.logInfo("keyPressed skipping isISOControl:" + i + " c:" + ((int) c) + " c_print:" + c);
                    }
                } else {
                    this.libRocketManager.processTextInputChar(c);
                }
            }
            if (i == 28 || i == 156) {
                ScriptEngine.getInstance().addScriptToQueue("onEnter();");
            } else if (c == '\r') {
                GameEngine.logInfo("keyPressed: new line entered");
                ScriptEngine.getInstance().addScriptToQueue("onEnter();");
            }
            if (i == 1) {
                ScriptEngine.getInstance().addScriptToQueue("onEscape();");
                return;
            }
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine != null) {
            gameEngine.getScaledFloat(iInitializeGdxToAndroidMapping, true);
            if (i == 1) {
            }
        }
    }

    /* renamed from: k */
    public LinkedList getDebugInfo() {
        return null;
    }

    /* renamed from: b */
    public boolean openURL(String str) throws IOException {
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                try {
                    GameEngine.logInfo("Opening link from desktop api");
                    Desktop.getDesktop().browse(new URI(str));
                    return true;
                } catch (IOException e) {
                    e.printStackTrace();
                } catch (URISyntaxException e2) {
                    e2.printStackTrace();
                }
            } else {
                String lowerCase = System.getProperty("os.name").toLowerCase();
                String[] strArr = null;
                if (lowerCase.contains("win")) {
                    strArr = new String[]{"rundll32", "url.dll,FileProtocolHandler", str};
                }
                if (lowerCase.contains("mac")) {
                    strArr = new String[]{"open", str};
                }
                if (lowerCase.contains("nix") || lowerCase.contains("nux")) {
                    strArr = new String[]{"xdg-open", str};
                }
                if (strArr != null) {
                    try {
                        Runtime.getRuntime().exec(strArr);
                        return true;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
            }
            return false;
        } catch (RuntimeException e4) {
            e4.printStackTrace();
            return false;
        }
    }

    /* renamed from: l */
    public void onUpdate() {
    }

    /* renamed from: m */
    public void onRender() {
    }

    /* renamed from: n */
    public void onResize() {
    }

    /* renamed from: o */
    public void closeBattleroomIfOpen() {
        ScriptEngine scriptEngine;
        if (!GameEngine.getInstance().networkEngine.gameHasBeenStarted && (scriptEngine = ScriptEngine.getInstance()) != null) {
            scriptEngine.addScriptToQueue("mp.closeBattleroomIfOpen()");
        }
    }

    /* renamed from: a */
    public void showPasswordPrompt(PasswordHandler passwordHandler) {
        GameEngine.getInstance();
        ScriptEngine scriptEngine = ScriptEngine.getInstance();
        if (scriptEngine != null) {
            scriptEngine.addRunnableToQueue(new AnonymousClass2(scriptEngine, passwordHandler));
        }
    }

    /* renamed from: com.corrodinggames.librocket.a$2, reason: invalid class name */
    /* loaded from: game-lib.jar:com/corrodinggames/librocket/a$2.class */
    class AnonymousClass2 implements Runnable {
        final k a = new k(false);
        final /* synthetic */ ScriptEngine b;
        final /* synthetic */ PasswordHandler c;

        AnonymousClass2(ScriptEngine scriptEngine, PasswordHandler passwordHandler) {
            this.b = scriptEngine;
            this.c = passwordHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            final Root root = this.b.getRoot();
            ButtonAction buttonAction = new ButtonAction(this.c.f != null ? this.c.f : "Join", new Runnable() { // from class: com.corrodinggames.librocket.a.2.1
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass2.this.a.a) {
                        GameEngine.getScaledValue("AskPasswordCallBack already called");
                        return;
                    }
                    AnonymousClass2.this.a.a = true;
                    String popupText = root.getPopupText();
                    root.closeAlertOnly();
                    AnonymousClass2.this.c.a(popupText);
                }
            });
            buttonAction.closesDialog = true;
            Runnable runnable = new Runnable() { // from class: com.corrodinggames.librocket.a.2.2
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass2.this.a.a) {
                        GameEngine.getScaledValue("AskPasswordCallBack already called");
                        return;
                    }
                    AnonymousClass2.this.a.a = true;
                    root.closeAlertOnly();
                    AnonymousClass2.this.c.a();
                }
            };
            ButtonAction buttonAction2 = new ButtonAction(this.c.g != null ? this.c.g : "Close", runnable);
            String str = "Password Required";
            String strConvertInlineBlocks = "This server requires a password to join";
            if (this.c.b != null) {
                str = "Server Question";
                strConvertInlineBlocks = Locale.convertInlineBlocks(this.c.b);
            }
            if (this.c.e != null) {
                str = this.c.e;
            }
            DialogData dialogData = new DialogData();
            dialogData.title = str;
            dialogData.message = strConvertInlineBlocks;
            dialogData.textInputValue = VariableScope.nullOrMissingString;
            dialogData.button1 = buttonAction2;
            dialogData.button2 = buttonAction;
            dialogData.showBackButton = false;
            dialogData.onClose = runnable;
            GameMainManager.this.libRocketManager.createAndShowDialog(dialogData);
        }
    }
}
