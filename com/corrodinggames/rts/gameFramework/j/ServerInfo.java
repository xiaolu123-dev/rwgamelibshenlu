package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.appFramework.LevelSelectActivity;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;

/* renamed from: com.corrodinggames.rts.gameFramework.j.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/g.class */
public class ServerInfo {

    /* renamed from: a */
    public boolean isLanServer;

    /* renamed from: b */
    public String serverId;

    /* renamed from: c */
    public String publicHost;

    /* renamed from: d */
    public String lanHost;

    /* renamed from: e */
    public String serverUrl;

    /* renamed from: f */
    public String serverMessage;

    /* renamed from: g */
    public int port;

    /* renamed from: h */
    public boolean isPortOpen;

    /* renamed from: j */
    public String gameVersionCodeText;

    /* renamed from: k */
    public String gameVersionString;

    /* renamed from: l */
    public int gameVersionCode;

    /* renamed from: m */
    public boolean requiresPassword;

    /* renamed from: n */
    public String createdBy;

    /* renamed from: o */
    public long firstSeenTimeMs;

    /* renamed from: p */
    public int lastSeenSequence;

    /* renamed from: q */
    public String mapPath;

    /* renamed from: r */
    public String gameMode;

    /* renamed from: s */
    public String gameState;

    /* renamed from: t */
    public String currentPlayersText;

    /* renamed from: u */
    public String maxPlayersText;

    /* renamed from: x */
    public boolean isDedicatedServer;

    /* renamed from: y */
    public boolean hasMods;

    /* renamed from: z */
    public String modsRequired;

    /* renamed from: A */
    public int gameVersionNumber;

    /* renamed from: i */
    public long lastUpdateTimeMs = -1;

    /* renamed from: v */
    public int currentPlayers = -1;

    /* renamed from: w */
    public int maxPlayers = 8;

    /* renamed from: a */
    public boolean isCurrentServer() {
        String str = GameEngine.getInstance().networkEngine.serverAddress;
        if (str != null && str.equals(this.serverId)) {
            return true;
        }
        return false;
    }

    /* renamed from: b */
    public String getInfoText() {
        String str;
        String url = getUrl();
        if (url != null) {
            String strReplace = this.serverMessage;
            if (strReplace != null) {
                strReplace = strReplace.replace("\\n", "\n");
            }
            return (VariableScope.nullOrMissingString + strReplace + "\n") + "Url: " + url + "\n";
        }
        String str2 = VariableScope.nullOrMissingString;
        if (this.isLanServer) {
            str2 = str2 + "Lan: " + this.lanHost + ":" + this.port + "\n";
        }
        String str3 = (str2 + "User: " + this.createdBy + "\n") + "Map: " + LevelSelectActivity.getMapName(this.mapPath) + "\n";
        if (this.requiresPassword) {
            str3 = str3 + "Password Required\n";
        }
        if (!this.isPortOpen && !this.isLanServer) {
            str3 = str3 + "Port: not open (Connecting over the internet may fail)\n";
        }
        if ("ANY".equalsIgnoreCase(this.gameVersionString)) {
            str = str3 + "Version: " + this.gameVersionString + "\n";
        } else {
            str = str3 + "Version: v" + this.gameVersionString + (isVersionCompatible() ? VariableScope.nullOrMissingString : " (different game version!)") + "\n";
        }
        if (this.modsRequired != null && !this.modsRequired.equals(VariableScope.nullOrMissingString)) {
            str = str + "Mods Needed: " + this.modsRequired + "\n";
        }
        return str;
    }

    /* renamed from: c */
    public String getUrl() {
        return this.serverUrl;
    }

    /* renamed from: d */
    public boolean hasUrl() {
        return this.serverUrl != null;
    }

    /* renamed from: e */
    public String getConnectDescriptor() {
        if (this.gameVersionNumber == 0) {
            return this.publicHost + ":" + this.port;
        }
        return "get|" + this.serverId.replace("|", ".") + "|" + this.gameVersionNumber + "|" + this.requiresPassword + "|" + this.port;
    }

    /* renamed from: f */
    public String getLanAddress() {
        return this.lanHost + ":" + this.port;
    }

    /* renamed from: g */
    public boolean isVersionCompatible() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.isDedicatedServer && "ANY".equals(this.gameVersionString)) {
            return true;
        }
        return (this.isDedicatedServer && this.gameVersionString != null && this.gameVersionString.contains("+") && gameEngine.isPositionValid(true) >= this.gameVersionCode) || gameEngine.isPositionValid(true) == this.gameVersionCode;
    }
}
