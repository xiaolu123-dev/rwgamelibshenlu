package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.game.PlayerTeam;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.c */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/c.class */
public class CommandController {

    /* renamed from: a */
    static final boolean DEBUG_TRACE_ENABLED = false;

    /* renamed from: b */
    public ArrayList pendingCommands = new ArrayList();

    /* renamed from: c */
    public ArrayList executedCommands = new ArrayList();

    /* renamed from: d */
    public ArrayList queuedCommands = new ArrayList();

    /* renamed from: e */
    static int logRateLimitCounter;

    /* renamed from: a */
    public static void logWithRateLimit(String str) {
        logRateLimitCounter++;
        if (logRateLimitCounter == 5) {
            GameEngine.logInfo("(Rate Limiting...)");
        }
        if (logRateLimitCounter >= 5) {
            return;
        }
        GameEngine.logInfo(str);
    }

    /* renamed from: a */
    public void clearAllCommands() {
        this.pendingCommands.clear();
        this.executedCommands.clear();
        this.queuedCommands.clear();
    }

    /* renamed from: b */
    public Command createCommand() {
        Command command = new Command(this);
        if (DEBUG_TRACE_ENABLED) {
            GameEngine.logInfo("Tracing source");
            command.debugStackTrace = GameEngine.handleException(new Exception("Test"));
        }
        return command;
    }

    public Command a(PlayerTeam playerTeam) {
        return createCommandForTeam(playerTeam);
    }

    /* renamed from: b */
    public Command createCommandForTeam(PlayerTeam playerTeam) {
        if (playerTeam == null) {
            throw new RuntimeException("team==null");
        }
        GameEngine gameEngine = GameEngine.getInstance();
        Command command = new Command(this);
        command.team = playerTeam;
        command.createdTick = gameEngine.lastTick;
        if (DEBUG_TRACE_ENABLED) {
            GameEngine.logInfo("Tracing source");
            command.debugStackTrace = GameEngine.handleException(new Exception("Test"));
        }
        if (!gameEngine.networkEngine.B) {
            if (!command.hasValidTargets()) {
                GameEngine.getScaledValue("Command failed prepareAndCheckOnServer()");
            }
            this.pendingCommands.add(command);
        } else {
            this.queuedCommands.add(command);
        }
        return command;
    }

    /* renamed from: c */
    public void executeAllCommands() {
        GameEngine gameEngine = GameEngine.getInstance();
        logRateLimitCounter = 0;
        if (!gameEngine.networkEngine.B) {
            executeLocalCommands();
        } else {
            executeNetworkCommands();
        }
    }

    /* renamed from: d */
    public void executeLocalCommands() {
        GameEngine gameEngine = GameEngine.getInstance();
        int i = gameEngine.currentTick;
        int i2 = 0;
        Iterator it = this.pendingCommands.iterator();
        while (it.hasNext()) {
            Command command = (Command) it.next();
            gameEngine.replayEngine.a(command, i);
            command.executeCommand();
            i2++;
        }
        this.pendingCommands.clear();
        if (i2 > 0) {
            gameEngine.replayEngine.c();
        }
    }

    /* renamed from: e */
    public void executeNetworkCommands() {
        GameEngine gameEngine = GameEngine.getInstance();
        int i = gameEngine.currentTick;
        int i2 = 0;
        Iterator it = this.pendingCommands.iterator();
        while (it.hasNext()) {
            Command command = (Command) it.next();
            if (command.scheduledTick == i) {
                gameEngine.replayEngine.a(command, i);
                command.executeCommand();
                it.remove();
                i2++;
            }
        }
        if (i2 > 0) {
            gameEngine.replayEngine.c();
        }
    }
}
