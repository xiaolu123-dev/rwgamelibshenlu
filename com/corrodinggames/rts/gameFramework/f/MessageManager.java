package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;
import android.graphics.Typeface;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.f.m */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/m.class */
public class MessageManager {

    /* renamed from: a */
    public static int MAX_MESSAGES = 95;

    /* renamed from: b */
    GameUI gameUi;

    /* renamed from: c */
    GameEngine gameEngine;

    /* renamed from: d */
    Paint textPaint;

    /* renamed from: e */
    boolean hasShownMuteWarning;

    /* renamed from: f */
    ArrayList messages = new ArrayList();

    MessageManager(GameEngine gameEngine, GameUI gameUI) {
        this.gameUi = gameUI;
        this.gameEngine = gameEngine;
        initialize();
    }

    /* renamed from: a */
    public void initialize() {
        this.textPaint = new Paint();
        this.textPaint.a(255, 255, 255, 255);
        this.textPaint.a(true);
        this.textPaint.c(true);
        this.textPaint.a(Typeface.a(Typeface.c, 1));
        this.gameEngine.drawUnitOnMap(this.textPaint, 16.0f);
    }

    /* renamed from: b */
    public synchronized void clear() {
        this.hasShownMuteWarning = false;
        this.messages.clear();
    }

    /* renamed from: c */
    public synchronized void pruneMessages() {
        Iterator it = this.messages.iterator();
        while (it.hasNext()) {
            if (this.messages.size() > 15) {
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public synchronized Message addMessage(String str, String str2) {
        GameEngine gameEngine = GameEngine.getInstance();
        Message message = new Message();
        message.author = str;
        message.text = str2;
        message.timestamp = System.currentTimeMillis();
        message.formattedTimestamp = new SimpleDateFormat("HH:mm:ss").format(new Date());
        if (str != null && !str.equals(VariableScope.nullOrMissingString) && !gameEngine.settingsEngine.shouldShowPlayerChatInGame) {
            if (!this.hasShownMuteWarning) {
                this.hasShownMuteWarning = true;
                addMessage((String) null, "[WARNING: A player send a chat message, but you have chat muted in your settings]");
            }
            return message;
        }
        pruneMessages();
        this.messages.add(message);
        return message;
    }

    /* renamed from: a */
    public synchronized int draw(float f, int i) {
        String strSubstring;
        GameEngine gameEngine = GameEngine.getInstance();
        pruneMessages();
        int i2 = (int) (20.0f * gameEngine.cameraY);
        boolean zCreateInstance = gameEngine.createInstance();
        for (int size = this.messages.size() - 1; size >= 0; size--) {
            Message message = (Message) this.messages.get(size);
            if (message.shouldDisplay()) {
                if (message.author == null || message.author.equals(VariableScope.nullOrMissingString)) {
                    strSubstring = message.text;
                } else {
                    strSubstring = message.author + ": " + message.text;
                }
                if (zCreateInstance) {
                    strSubstring = message.formattedTimestamp + ": " + strSubstring;
                }
                if (message.field_e > 0) {
                    int timeDifference = message.getTimeDifference() / message.field_e;
                    if (timeDifference < 0) {
                        timeDifference = 0;
                    }
                    if (timeDifference < strSubstring.length()) {
                        strSubstring = strSubstring.substring(0, timeDifference);
                    }
                }
                this.textPaint.b(message.field_f);
                gameEngine.graphicsEngine2.a(strSubstring, 20, i, this.textPaint);
                i += i2;
            }
        }
        return i;
    }
}
