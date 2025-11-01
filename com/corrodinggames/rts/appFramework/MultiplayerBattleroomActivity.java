package com.corrodinggames.rts.appFramework;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.text.Spanned;
import android.widget.EditText;
import android.widget.TextView;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameMode;
import com.corrodinggames.rts.gameFramework.j.GameModeType;
import com.corrodinggames.rts.gameFramework.j.PasswordHandler;
import com.corrodinggames.rts.gameFramework.local.Locale;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.appFramework.n */
/* loaded from: game-lib.jar:com/corrodinggames/rts/appFramework/n.class */
public class MultiplayerBattleroomActivity extends TaskQueueActivity {

    /* renamed from: c */
    public static MultiplayerBattleroomActivity instance;

    /* renamed from: d */
    boolean onCreateFinished;

    /* renamed from: e */
    final Handler uiHandler;

    /* renamed from: f */
    public static boolean startGamePending = false;

    /* renamed from: g */
    public boolean isActivityOpen;

    /* renamed from: h */
    TextView chatLog;

    /* renamed from: k */
    private Handler chatLogUpdateHandler;

    /* renamed from: l */
    private Runnable updateUIRunnable;

    /* renamed from: m */
    private Runnable startGameRunnable;

    /* renamed from: i */
    static PasswordHandler passwordHandler;

    /* renamed from: j */
    static AlertDialog passwordDialog;

    /* renamed from: l */
    public static boolean isActivityOpen() {
        if (instance == null) {
            return false;
        }
        return instance.isActivityOpen;
    }

    /* renamed from: m */
    public static void refreshChatLog() {
        if (instance != null) {
            instance.uiHandler.a(new Runnable() { // from class: com.corrodinggames.rts.appFramework.n.1
                @Override // java.lang.Runnable
                public void run() {
                    MultiplayerBattleroomActivity.this.refreshChatLogInternal();
                }
            });
        }
    }

    /* renamed from: d */
    public static void addMessageToChatLog(String str) {
        MultiplayerBattleroomActivity multiplayerBattleroomActivity = instance;
        if (multiplayerBattleroomActivity == null) {
            return;
        }
        Message messageA = multiplayerBattleroomActivity.chatLogUpdateHandler.a();
        messageA.d().putString("text", str);
        multiplayerBattleroomActivity.chatLogUpdateHandler.c(messageA);
    }

    /* renamed from: n */
    void refreshChatLogInternal() {
        if (!this.onCreateFinished) {
            GameEngine.getScaledValue("addMessageToChatLogInternal: !onCreateFinished");
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        Spanned spannedB = gameEngine.networkEngine.chatLog.b(true);
        if (this.chatLog == null) {
            throw new RuntimeException("chatLog==null");
        }
        if (spannedB == null) {
            throw new RuntimeException("chatLogHTML==null");
        }
        try {
            this.chatLog.clearFocus();
            this.chatLog.setTextKeepState(spannedB);
        } catch (NullPointerException e) {
            GameEngine.setTeamChatColor("chatLog.setText error", (Throwable) e);
            gameEngine.runOnMainThread("chatLog.setText error", 1);
        }
    }

    /* renamed from: a */
    public static void finishActivity(String str, final String str2) {
        if (instance != null) {
            instance.uiHandler.a(new Runnable() { // from class: com.corrodinggames.rts.appFramework.n.2
                @Override // java.lang.Runnable
                public void run() {
                    MultiplayerBattleroomActivity.this.finish();
                    if (str2 != null) {
                    }
                }
            });
        }
    }

    /* renamed from: o */
    public static void updateUI() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.networkEngine != null) {
            gameEngine.networkEngine.O();
            gameEngine.networkEngine.callbacks.c();
        }
        if (GameEngine.isPausedStatic2) {
            return;
        }
        if (gameEngine.networkEngine != null && gameEngine.networkEngine.gameHasBeenStarted) {
            return;
        }
        if (instance != null) {
            instance.uiHandler.a(instance.updateUIRunnable);
        } else {
            GameEngine.getScaledValue("MultiplayerBattleroomActivity:updateUI() lastLoaded==null");
        }
    }

    /* renamed from: p */
    public static void startGame() {
        if (instance != null) {
            instance.uiHandler.a(instance.startGameRunnable);
            startGamePending = false;
        } else {
            GameEngine.getScaledValue("MultiplayerBattleroomActivity:startGame() lastLoaded==null");
            GameEngine.printStackTrace();
            startGamePending = true;
        }
    }

    /* renamed from: q */
    public static void showTeamStats() {
        TeamStats teamStats = new TeamStats("Starting unit count");
        TeamStats teamStats2 = new TeamStats("Total unit HP");
        TeamStats teamStats3 = new TeamStats("Team Credits");
        Iterator it = PlayerTeam.addEnergy().iterator();
        while (it.hasNext()) {
            PlayerTeam playerTeam = (PlayerTeam) it.next();
            int i = 0;
            int i2 = 0;
            BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
            int size = BaseUnit.bE.size();
            for (int i3 = 0; i3 < size; i3++) {
                BaseUnit baseUnit = baseUnitArrA[i3];
                if (baseUnit.team == playerTeam) {
                    i++;
                    i2 = (int) (i2 + baseUnit.currentHealth);
                }
            }
            if (i != 0) {
                teamStats.addValue(playerTeam, i);
                teamStats2.addValue(playerTeam, i2);
                teamStats3.addValue(playerTeam, (int) playerTeam.credits);
            }
        }
        if (!teamStats.checkForImbalance()) {
            teamStats2.checkForImbalance();
        }
        teamStats3.checkForImbalance();
    }

    /* renamed from: r */
    public static void setupGame() {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.touchPoints = null;
        if (gameEngine.networkEngine.roomSettings.a == GameModeType.savedGame) {
            if (!gameEngine.networkEngine.isServer) {
                gameEngine.gameSaver.a(gameEngine.networkEngine.aA, true, false, false);
                gameEngine.gameUI.messageManager.addMessage((String) null, "Note: Game was started from a saved game.");
            } else {
                gameEngine.gameSaver.c(gameEngine.networkEngine.roomSettings.b, true);
            }
            showTeamStats();
            return;
        }
        if (gameEngine.networkEngine.roomSettings.a == GameModeType.customMap) {
            if (!gameEngine.networkEngine.isServer) {
                gameEngine.mouseDoubleClickTime = VariableScope.nullOrMissingString;
                gameEngine.touchPoints = gameEngine.networkEngine.aB;
                gameEngine.logErrorWithThrowable(true, GameMode.normal);
                gameEngine.gameUI.messageManager.addMessage((String) null, "Note: Game was started from a custom map on server.");
            } else {
                gameEngine.mouseDoubleClickTime = gameEngine.networkEngine.az;
                gameEngine.logErrorWithThrowable(true, GameMode.normal);
            }
            showTeamStats();
            return;
        }
        gameEngine.mouseDoubleClickTime = gameEngine.networkEngine.az;
        gameEngine.logErrorWithThrowable(true, GameMode.normal);
    }

    /* renamed from: a */
    public static void showPasswordDialog(final PasswordHandler passwordHandler2) {
        AlertDialog.Builder builder = new AlertDialog.Builder(GameEngine.getInstance().clearGameState());
        String str = "Password Required";
        String strConvertInlineBlocks = "This server requires a password to join";
        if (passwordHandler2.b != null) {
            str = "Server Question";
            strConvertInlineBlocks = Locale.convertInlineBlocks(passwordHandler2.b);
        }
        if (passwordHandler2.e != null) {
            str = passwordHandler2.e;
        }
        builder.setTitle(str);
        builder.setMessage(strConvertInlineBlocks);
        final EditText editText = new EditText(builder.getContext());
        builder.setView(editText);
        if (passwordHandler2.b != null) {
            editText.setHint("Enter text...");
        } else {
            editText.setHint("Enter password...");
        }
        builder.setPositiveButton(passwordHandler2.f != null ? passwordHandler2.f : "Submit", new DialogInterface.OnClickListener() { // from class: com.corrodinggames.rts.appFramework.n.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                passwordHandler2.a(editText.getText().toString());
                MultiplayerBattleroomActivity.passwordHandler = null;
                MultiplayerBattleroomActivity.passwordDialog = null;
            }
        });
        builder.setNegativeButton(passwordHandler2.g != null ? passwordHandler2.g : "Disconnect", new DialogInterface.OnClickListener() { // from class: com.corrodinggames.rts.appFramework.n.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                passwordHandler2.a();
                MultiplayerBattleroomActivity.passwordHandler = null;
                MultiplayerBattleroomActivity.passwordDialog = null;
            }
        });
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.corrodinggames.rts.appFramework.n.5
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                passwordHandler2.a();
                MultiplayerBattleroomActivity.passwordHandler = null;
                MultiplayerBattleroomActivity.passwordDialog = null;
            }
        });
        AlertDialog alertDialog = passwordDialog;
        if (alertDialog != null) {
            try {
                alertDialog.dismiss();
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
        AlertDialog alertDialogShow = builder.show();
        passwordHandler = passwordHandler2;
        passwordDialog = alertDialogShow;
        editText.requestFocus();
    }
}
