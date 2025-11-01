package com.corrodinggames.rts.game;

import android.graphics.Color;
import android.graphics.Paint;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnitAnimationTags;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.CommandCenter;
import com.corrodinggames.rts.gameFramework.Command;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.PerformanceProfiler;
import com.corrodinggames.rts.gameFramework.ProfilerSection;
import com.corrodinggames.rts.gameFramework.Serializable;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.m.TeamColorTexture;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.m.aa;
import com.corrodinggames.rts.gameFramework.m.ag;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.n */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/n.class */
public abstract class PlayerTeam extends Serializable implements Comparable {

    /* renamed from: k */
    public int teamId;

    /* renamed from: l */
    public final String MODDER_CREDITS_WARNING = "Note to modifiers: Changing credits will not allow you to cheat in multiplayer games, but it will only break sync";

    /* renamed from: m */
    public boolean isTeamActive;

    /* renamed from: n */
    public boolean isTeamControlledByAI;

    /* renamed from: o */
    public double credits;

    /* renamed from: p */
    public double energy;

    /* renamed from: q */
    public int teamUnitCount;

    /* renamed from: r */
    public int teamColorId;

    /* renamed from: s */
    public UnitEntity teamCommandCenter;

    /* renamed from: t */
    public UnitEntity teamPrimaryUnit;

    /* renamed from: u */
    public boolean isTeamDefeated;

    /* renamed from: v */
    public String teamName;

    /* renamed from: w */
    public boolean isTeamSpectator;

    /* renamed from: x */
    public int teamPingTime;

    /* renamed from: y */
    public boolean isTeamLocked;

    /* renamed from: z */
    public Integer teamAIDifficultyOverride;

    /* renamed from: A */
    public Integer teamAIBehaviourOverride;

    /* renamed from: B */
    public Integer teamAILevelOverride;

    /* renamed from: C */
    public Integer teamAIControlOverride;

    /* renamed from: D */
    public int teamAIGroupOverride;

    /* renamed from: at */
    private boolean teamColorBrightness;

    /* renamed from: au */
    private int teamColorHex;

    /* renamed from: E */
    public boolean isTeamVictory;

    /* renamed from: av */
    private int teamColorPacked;

    /* renamed from: F */
    public boolean isTeamDefeatedTech;

    /* renamed from: G */
    public boolean isTeamWipedOut;

    /* renamed from: H */
    public boolean isTeamAlliedVictory;

    /* renamed from: I */
    public boolean isTeamConnectionActive;

    /* renamed from: J */
    public boolean isTeamNetworkActive;

    /* renamed from: K */
    public final Object synchronizationLock;

    /* renamed from: L */
    public int fogOfWarWidth;

    /* renamed from: M */
    public int fogOfWarHeight;

    /* renamed from: N */
    public byte[][] fogOfWarData;

    /* renamed from: O */
    public String teamSharedControlType;

    /* renamed from: P */
    public String teamAIHint;

    /* renamed from: Q */
    public int teamAILevel;

    /* renamed from: R */
    public int teamAIBaseLevel;

    /* renamed from: S */
    public boolean isTeamReady;

    /* renamed from: T */
    public s teamStatistics;

    /* renamed from: U */
    public boolean isTeamObserver;

    /* renamed from: V */
    public byte teamColorIndex;

    /* renamed from: W */
    public int teamNetworkId;

    /* renamed from: X */
    public long teamLastPingTime;

    /* renamed from: Y */
    public long teamLastConnectionTime;

    /* renamed from: Z */
    public int teamPingCount;

    /* renamed from: aa */
    public boolean isTeamAutoStart;

    /* renamed from: ab */
    public boolean isTeamAutoStartQueued;

    /* renamed from: ac */
    public int teamSortIndex;

    /* renamed from: ad */
    int lastUnitCountCacheTick;

    /* renamed from: ae */
    public Paint teamColorPaint;

    /* renamed from: af */
    public Paint teamTextPaint;

    /* renamed from: ai */
    int lastCustomColorCacheTick;

    /* renamed from: ak */
    AnimationSet teamAnimationSet;

    /* renamed from: al */
    com.corrodinggames.rts.game.units.custom.e.f teamColorEffect;

    /* renamed from: am */
    public com.corrodinggames.rts.game.units.custom.e.c teamColorTexture;

    /* renamed from: an */
    public float teamColorAlpha;

    /* renamed from: aq */
    long teamColorBlue;

    /* renamed from: ar */
    double teamColorHue;

    /* renamed from: a */
    static com.corrodinggames.rts.gameFramework.utility.m teamStaticHelper = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: b */
    static PlayerTeam[] teamInstances = new PlayerTeam[0];

    /* renamed from: c */
    public static int TEAM_NEUTRAL = 10;

    /* renamed from: d */
    public static int TEAM_ALL_NEUTRAL = 0;

    /* renamed from: e */
    public static int TEAM_ALLIES = 100;

    /* renamed from: f */
    public static int TEAM_ENEMIES = TEAM_NEUTRAL + TEAM_ALL_NEUTRAL;

    /* renamed from: g */
    public static final PlayerTeam TEAM_NULL = new e(-1, false, "<blank>");

    /* renamed from: h */
    public static final PlayerTeam TEAM_UNKNOWN = new d(-2);

    /* renamed from: i */
    public static final PlayerTeam TEAM_ALL = new d(-1);

    /* renamed from: as */
    private static PlayerTeam[] teamColorArray = new PlayerTeam[TEAM_ENEMIES];

    /* renamed from: j */
    public static PlayerTeam TEAM_SELF = new u(-99);

    /* renamed from: ag */
    static int[] teamColorIds = new int[10];

    /* renamed from: ah */
    static String[] teamColorNames = new String[10];

    /* renamed from: aj */
    static int teamColorCount = -99;

    /* renamed from: ao */
    public static float teamColorRed = 40.0f;

    /* renamed from: ap */
    public static float teamColorGreen = 10.0f;

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(PlayerTeam playerTeam) {
        int i = this.teamSortIndex - playerTeam.teamSortIndex;
        if (i != 0) {
            return i;
        }
        int i2 = this.teamId - playerTeam.teamId;
        if (i2 != 0) {
            return i2;
        }
        if (this.teamName != null && playerTeam.teamName != null) {
            return this.teamName.compareTo(playerTeam.teamName);
        }
        return 0;
    }

    /* renamed from: b */
    public void writeToStream(GameOutputStream gameOutputStream) {
        gameOutputStream.writeByte(this.teamId);
        gameOutputStream.writeInt((int) this.credits);
        gameOutputStream.writeInt(this.teamColorId);
        gameOutputStream.writeStringNullable(this.teamName);
        gameOutputStream.writeBoolean(this.isTeamObserver);
        if (gameOutputStream.getMaxSize() > 26) {
            gameOutputStream.writeInt(getTeamId());
            gameOutputStream.debugPlaceholder("lastPingTimeReceivedAt");
            gameOutputStream.writeLong(this.teamLastPingTime);
        }
        if (gameOutputStream.getMaxSize() >= 55) {
            gameOutputStream.writeBoolean(this.isTeamSpectator);
            gameOutputStream.writeInt(this.teamPingTime);
        }
        if (gameOutputStream.getMaxSize() >= 91) {
            gameOutputStream.writeInt(this.teamSortIndex);
            gameOutputStream.writeByte(0);
        }
        if (gameOutputStream.getMaxSize() >= 97) {
            gameOutputStream.writeBoolean(this.isTeamConnectionActive);
            gameOutputStream.writeBoolean(this.isTeamNetworkActive);
        }
        if (gameOutputStream.getMaxSize() >= 125) {
            gameOutputStream.writeBoolean(this.isTeamVictory);
            gameOutputStream.writeBoolean(this.teamColorBrightness);
            gameOutputStream.writeInt(this.teamColorHex);
        }
        if (gameOutputStream.getMaxSize() >= 149) {
            gameOutputStream.writeStringNullable(this.teamAIHint);
            gameOutputStream.writeInt(this.teamAILevel);
        }
        if (gameOutputStream.getMaxSize() >= 156) {
            gameOutputStream.writeIntNullable(this.teamAIDifficultyOverride);
            gameOutputStream.writeIntNullable(this.teamAIBehaviourOverride);
            gameOutputStream.writeIntNullable(this.teamAILevelOverride);
            gameOutputStream.writeIntNullable(this.teamAIControlOverride);
            gameOutputStream.writeInt(this.teamAIGroupOverride);
        }
    }

    /* renamed from: c */
    public void updateTeam(GameOutputStream gameOutputStream) {
        gameOutputStream.writeByte(0);
        gameOutputStream.writeInt(getTeamId());
        gameOutputStream.writeBoolean(this.isTeamConnectionActive);
        gameOutputStream.writeBoolean(this.isTeamNetworkActive);
    }

    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        gameInputStream.readByte();
        this.teamNetworkId = gameInputStream.readInt();
        this.teamLastPingTime = System.currentTimeMillis();
        this.isTeamConnectionActive = gameInputStream.readBoolean();
        this.isTeamNetworkActive = gameInputStream.readBoolean();
    }

    /* renamed from: b */
    public void getAlliedTeams(GameInputStream gameInputStream) {
        compareToTeam(gameInputStream, false);
    }

    /* renamed from: a */
    public void compareToTeam(GameInputStream gameInputStream, boolean z) {
        if (!z) {
            setTeamId((int) gameInputStream.readByte());
            this.credits = gameInputStream.readInt();
            this.energy = 0.0d;
            this.teamUnitCount = 0;
            this.teamColorId = gameInputStream.readInt();
            this.teamName = gameInputStream.readNullableString();
            this.isTeamObserver = gameInputStream.readBoolean();
        } else {
            gameInputStream.readByte();
            gameInputStream.readInt();
            gameInputStream.readInt();
            gameInputStream.readNullableString();
            gameInputStream.readBoolean();
        }
        if (gameInputStream.getProtocolVersion() >= 14) {
            this.teamNetworkId = gameInputStream.readInt();
            gameInputStream.readLong();
            this.teamLastPingTime = System.currentTimeMillis();
        }
        if (gameInputStream.getProtocolVersion() >= 34 && gameInputStream.getMaxBlockSize() >= 55) {
            boolean z2 = gameInputStream.readBoolean();
            int i = gameInputStream.readInt();
            if (!z) {
                this.isTeamSpectator = z2;
                this.teamPingTime = i;
            }
        } else if (GameEngine.getInstance().networkEngine.B) {
            NetworkEngine.g("AI was skipping in networked game, steam version:" + gameInputStream.getMaxBlockSize());
        }
        if (gameInputStream.getProtocolVersion() >= 50 && gameInputStream.getMaxBlockSize() >= 91) {
            this.teamSortIndex = gameInputStream.readInt();
            gameInputStream.readByte();
        }
        if (gameInputStream.getProtocolVersion() >= 52 && gameInputStream.getMaxBlockSize() >= 97) {
            this.isTeamConnectionActive = gameInputStream.readBoolean();
            this.isTeamNetworkActive = gameInputStream.readBoolean();
        }
        if (gameInputStream.getProtocolVersion() >= 70 && gameInputStream.getMaxBlockSize() >= 125) {
            boolean z3 = gameInputStream.readBoolean();
            boolean z4 = gameInputStream.readBoolean();
            int i2 = gameInputStream.readInt();
            if (!z) {
                this.isTeamVictory = z3;
                this.teamColorBrightness = z4;
                this.teamColorHex = i2;
            }
        }
        if (gameInputStream.getProtocolVersion() >= 90 && gameInputStream.getMaxBlockSize() >= 149) {
            String nullableString = gameInputStream.readNullableString();
            int i3 = gameInputStream.readInt();
            if (!z) {
                this.teamAIHint = nullableString;
                this.teamAILevel = i3;
            }
        }
        if (gameInputStream.getProtocolVersion() >= 93 && gameInputStream.getMaxBlockSize() >= 156) {
            Integer nullableInt = gameInputStream.readNullableInt();
            Integer nullableInt2 = gameInputStream.readNullableInt();
            Integer nullableInt3 = gameInputStream.readNullableInt();
            Integer nullableInt4 = gameInputStream.readNullableInt();
            int i4 = gameInputStream.readInt();
            if (!z) {
                if (this.teamAIDifficultyOverride != nullableInt) {
                    c("readIn aiDifficultyOverride was:" + this.teamAIDifficultyOverride + " now:  " + nullableInt);
                }
                this.teamAIDifficultyOverride = nullableInt;
                this.teamAIBehaviourOverride = nullableInt2;
                this.teamAILevelOverride = nullableInt3;
                this.teamAIControlOverride = nullableInt4;
                this.teamAIGroupOverride = i4;
            }
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) {
        gameOutputStream.debugPlaceholder("Writing team: " + this.teamName);
        writeToStream(gameOutputStream);
        if (gameOutputStream.getMaxSize() >= 44) {
            gameOutputStream.writeByte(4);
            gameOutputStream.writeBoolean(this.isTeamWipedOut);
            gameOutputStream.writeBoolean(this.isTeamDefeatedTech);
            gameOutputStream.writeBoolean(true);
            if (1 != 0) {
                updateTeam2(gameOutputStream);
            }
            this.teamColorEffect.a(gameOutputStream);
            AnimationTag.a(this.teamAnimationSet, gameOutputStream);
            gameOutputStream.writeBoolean(this.isTeamLocked);
        }
    }

    /* renamed from: c */
    public void getActiveTeams(GameInputStream gameInputStream) {
        getAlliedTeams(gameInputStream);
        if (gameInputStream.getProtocolVersion() >= 26) {
            byte b = gameInputStream.readByte();
            this.isTeamWipedOut = gameInputStream.readBoolean();
            if (b >= 1) {
                this.isTeamDefeatedTech = gameInputStream.readBoolean();
            }
            if (gameInputStream.readBoolean()) {
                updateTeamStatus(gameInputStream);
            }
            if (b >= 2) {
                this.teamColorEffect.a(gameInputStream);
            }
            if (b >= 3) {
                a(AnimationTag.a(gameInputStream));
            }
            if (b >= 4) {
                this.isTeamLocked = gameInputStream.readBoolean();
            }
        }
    }

    /* renamed from: d */
    public void updateTeam2(GameOutputStream gameOutputStream) {
        GameEngine.getInstance();
        gameOutputStream.debugPlaceholder("-- Saving fog --");
        gameOutputStream.writeBoolean(this.fogOfWarData != null);
        if (this.fogOfWarData != null) {
            gameOutputStream.writeInt(this.fogOfWarWidth);
            gameOutputStream.writeInt(this.fogOfWarHeight);
            for (int i = 0; i < this.fogOfWarWidth; i++) {
                for (int i2 = 0; i2 < this.fogOfWarHeight; i2++) {
                    gameOutputStream.writeByte(this.fogOfWarData[i][i2]);
                }
            }
        }
        gameOutputStream.debugPlaceholder("--End fog--");
    }

    /* renamed from: d */
    public void updateTeamStatus(GameInputStream gameInputStream) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameInputStream.readBoolean()) {
            this.fogOfWarWidth = gameInputStream.readInt();
            this.fogOfWarHeight = gameInputStream.readInt();
            int i = this.fogOfWarWidth;
            int i2 = this.fogOfWarHeight;
            if (gameEngine.tileMap != null) {
                i = gameEngine.tileMap.tileCountX;
                i2 = gameEngine.tileMap.tileCountY;
                if (this.fogOfWarWidth != i || this.fogOfWarHeight != i2) {
                    GameEngine.getScaledValue("Map size does not match fog size: " + this.fogOfWarWidth + "!=" + i + "|" + this.fogOfWarHeight + "!=" + i2);
                }
            }
            if (1 != 0) {
                this.fogOfWarData = new byte[i][i2];
            } else {
                this.fogOfWarData = (byte[][]) null;
            }
            for (int i3 = 0; i3 < this.fogOfWarWidth; i3++) {
                for (int i4 = 0; i4 < this.fogOfWarHeight; i4++) {
                    if (1 != 0) {
                        this.fogOfWarData[i3][i4] = gameInputStream.readByte();
                    } else {
                        gameInputStream.readByte();
                    }
                }
            }
            return;
        }
        this.fogOfWarData = (byte[][]) null;
    }

    /* renamed from: a */
    public void writeTeamDataToStream() {
        if (this.fogOfWarData != null) {
            for (int i = 0; i < this.fogOfWarWidth; i++) {
                for (int i2 = 0; i2 < this.fogOfWarHeight; i2++) {
                    this.fogOfWarData[i][i2] = 0;
                }
            }
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.playerTeam == this) {
            gameEngine.minimap.field_O = true;
            if (gameEngine.tileMap != null) {
                gameEngine.tileMap.resetFogToInvisible();
                gameEngine.tileMap.invalidateAllLayerCells();
            }
        }
    }

    /* renamed from: b */
    public boolean addCredits() {
        return this.teamColorId == -3;
    }

    /* renamed from: a */
    public static ArrayList readTeamDataFromStream(boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < TEAM_ENEMIES; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null && (z || playerTeam.addCredits())) {
                arrayList.add(playerTeam);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public static ArrayList addEnergy() {
        return isEnemyToTeam(false);
    }

    /* renamed from: b */
    public static ArrayList isEnemyToTeam(boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < TEAM_ENEMIES; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null && (z || !playerTeam.addCredits())) {
                arrayList.add(playerTeam);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static PlayerTeam[] setTeamDefeated() {
        return teamInstances;
    }

    /* renamed from: e */
    public static void getTeamStatistics() {
        com.corrodinggames.rts.gameFramework.utility.m mVar = teamStaticHelper;
        mVar.clear();
        mVar.add(TEAM_ALL);
        mVar.add(TEAM_UNKNOWN);
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null) {
                mVar.add(playerTeam);
            }
        }
        if (teamInstances.length != mVar.a) {
            teamInstances = new PlayerTeam[mVar.a];
        }
        int i2 = mVar.a;
        Object[] objArrA = mVar.a();
        for (int i3 = 0; i3 < i2; i3++) {
            teamInstances[i3] = (PlayerTeam) objArrA[i3];
        }
    }

    /* renamed from: f */
    public static ArrayList getAllTeams() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null && !playerTeam.addCredits() && !arrayList.contains(Integer.valueOf(playerTeam.teamColorId))) {
                arrayList.add(Integer.valueOf(playerTeam.teamColorId));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public static int updateNetworkTeamData(int i, boolean z) {
        int i2 = 0;
        for (int i3 = 0; i3 < TEAM_NEUTRAL; i3++) {
            PlayerTeam playerTeam = teamColorArray[i3];
            if (playerTeam != null && playerTeam.teamColorId == i && !playerTeam.addCredits() && (!z || !playerTeam.isTeamSpectator)) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: g */
    public static int getTeamById() {
        int i = 0;
        for (int i2 = 0; i2 < TEAM_NEUTRAL; i2++) {
            PlayerTeam playerTeam = teamColorArray[i2];
            if (playerTeam != null && !playerTeam.addCredits() && !playerTeam.isTeamDefeatedTech && !playerTeam.isTeamWipedOut) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static void getResourceCost(int i, boolean z) throws IOException {
        if (i < 10 || i == TEAM_NEUTRAL) {
            return;
        }
        if (i > TEAM_ALLIES) {
            throw new IOException("setMaxTeamId: " + i + " is over limit of:" + TEAM_ALLIES);
        }
        if (!z && i <= TEAM_NEUTRAL) {
            return;
        }
        int i2 = i + TEAM_ALL_NEUTRAL;
        PlayerTeam[] playerTeamArr = new PlayerTeam[i2];
        for (int i3 = 0; i3 < teamColorArray.length; i3++) {
            PlayerTeam playerTeam = teamColorArray[i3];
            if (i3 < playerTeamArr.length) {
                playerTeamArr[i3] = playerTeam;
            }
        }
        teamColorArray = playerTeamArr;
        TEAM_NEUTRAL = i;
        TEAM_ENEMIES = i2;
    }

    /* renamed from: a */
    public static String updateFogOfWar(int i) {
        return i == 0 ? "A" : i == 1 ? "B" : i == 2 ? "C" : i == 3 ? "D" : i == 4 ? "E" : i == 5 ? "F" : i == 6 ? "G" : i == 7 ? "H" : i == 8 ? "I" : i == 9 ? "J" : i == 10 ? "K" : i == -3 ? "S" : VariableScope.nullOrMissingString + i;
    }

    /* renamed from: h */
    public String getTeamColorName() {
        return updateFogOfWar(this.teamColorId);
    }

    /* renamed from: i */
    public void getTeamColorIdByName() {
        this.isTeamVictory = false;
        this.teamColorBrightness = false;
        this.teamColorHex = -9999;
    }

    /* renamed from: j */
    public boolean getTeamColorNameById() {
        return this.isTeamVictory;
    }

    /* renamed from: k */
    public boolean isTeamAlly() {
        return this.teamColorHex >= 0;
    }

    /* renamed from: l */
    public void updateTeamAllyStatus() {
        this.teamColorHex = GameEngine.getInstance().lastTick;
    }

    /* renamed from: m */
    public boolean isTeamEnemy() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (((this.isTeamDefeatedTech || this.isTeamWipedOut) && !gameEngine.networkEngine.roomSettings.l) || this.isTeamSpectator || isTeamActiveCheck()) {
            return false;
        }
        if (this.isTeamAutoStartQueued && !isTeamAlly()) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public static int removeCredits(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < TEAM_NEUTRAL; i3++) {
            PlayerTeam playerTeam = teamColorArray[i3];
            if (playerTeam != null && playerTeam.teamColorId == i && playerTeam.isTeamAlly() && playerTeam.isTeamEnemy()) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: c */
    public static int removeUnitFromTeam(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < TEAM_NEUTRAL; i3++) {
            PlayerTeam playerTeam = teamColorArray[i3];
            if (playerTeam != null && playerTeam.teamColorId == i && playerTeam.isTeamEnemy()) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: n */
    public static void staticUpdateTeamData() {
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null) {
                playerTeam.updateTeamPing();
            }
        }
        staticUpdateTeamColors();
    }

    /* renamed from: o */
    public static void staticUpdateTeamData2() {
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null) {
                playerTeam.teamColorHex = -9999;
            }
        }
    }

    public static void d(int i) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!gameEngine.networkEngine.isServer || gameEngine.replayEngine.j()) {
            return;
        }
        for (int i2 = 0; i2 < TEAM_NEUTRAL; i2++) {
            PlayerTeam playerTeam = teamColorArray[i2];
            if (playerTeam != null && playerTeam.teamColorId == i && !playerTeam.teamColorBrightness) {
                playerTeam.teamColorBrightness = true;
                Command commandCreateCommand = gameEngine.commandController.createCommand();
                commandCreateCommand.team = playerTeam;
                commandCreateCommand.isSystemAction = true;
                commandCreateCommand.systemActionType = 100;
                gameEngine.networkEngine.a(commandCreateCommand);
            }
        }
    }

    /* renamed from: e */
    public static void updateTeamVictoryStatus(int i) {
        int i2 = -9999;
        for (int i3 = 0; i3 < TEAM_NEUTRAL; i3++) {
            PlayerTeam playerTeam = teamColorArray[i3];
            if (playerTeam != null && playerTeam.teamColorId == i && playerTeam.isTeamAlly() && playerTeam.isTeamEnemy() && playerTeam.teamColorHex > i2) {
                i2 = playerTeam.teamColorHex;
            }
        }
        if (i2 >= 0 && y.a(i2, 120000)) {
            for (PlayerTeam playerTeam2 : teamColorArray) {
                if (playerTeam2 != null && playerTeam2.teamColorId == i) {
                    playerTeam2.teamColorHex = -9999;
                }
            }
        }
    }

    public boolean b(PlayerTeam playerTeam) {
        if (isTeamNeutral() && playerTeam != null && d(playerTeam)) {
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public boolean isTeamNeutral() {
        if (this.isTeamConnectionActive || this.isTeamNetworkActive) {
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public boolean isTeamSpectatorCheck() {
        if (GameEngine.getInstance().playerTeam == this) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public void getResourceAmount(boolean z) {
        if (z) {
            this.teamAILevel = 1;
        } else {
            this.teamAILevel = 0;
        }
    }

    /* renamed from: r */
    public boolean isTeamObserverCheck() {
        return this.teamAILevel == 1;
    }

    /* renamed from: a */
    public final int addUnitToTeam(boolean z, boolean z2) {
        s sVar = this.teamStatistics;
        int i = sVar.c;
        if (z) {
            i += sVar.f;
        }
        if (z2) {
            i += sVar.e;
        }
        return i;
    }

    /* renamed from: s */
    public final int getTeamPing() {
        return this.teamStatistics.c + this.teamStatistics.f + this.teamStatistics.e;
    }

    /* renamed from: a */
    public final int canAffordResource(AnimationTag animationTag, boolean z, boolean z2) {
        s sVar = this.teamStatistics;
        if (sVar.d == 0) {
            return 0;
        }
        AnimationTagEntry animationTagEntryA = null;
        AnimationTagList animationTagList = sVar.p;
        AnimationTagEntry[] animationTagEntryArr = animationTagList.b;
        int i = 0;
        int i2 = animationTagList.c;
        while (true) {
            if (i >= i2) {
                break;
            }
            AnimationTagEntry animationTagEntry = animationTagEntryArr[i];
            if (animationTagEntry.a != animationTag) {
                i++;
            } else {
                animationTagEntryA = animationTagEntry;
                break;
            }
        }
        if (animationTagEntryA == null) {
            animationTagEntryA = sVar.a(animationTag);
            if (animationTagEntryA.e > 50) {
                animationTagList.a(animationTagEntryA);
            }
            animationTagEntryA.e = (short) (animationTagEntryA.e + 1);
        }
        int i3 = animationTagEntryA.b;
        if (z) {
            i3 += animationTagEntryA.c;
        }
        if (z2) {
            i3 += animationTagEntryA.d;
        }
        return i3;
    }

    /* renamed from: t */
    public boolean isTeamDefeatedCheck() {
        boolean z = false;
        s sVarE = e(false);
        if (this.teamStatistics.b != sVarE.b) {
            GameEngine.getScaledValue("unitCountExcludingBuildingsIncludingQueued: " + this.teamStatistics.b + "!=" + sVarE.b + " (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (this.teamStatistics.a != sVarE.a) {
            GameEngine.getScaledValue("unitsMax: " + this.teamStatistics.a + "!=" + sVarE.a + " (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (this.teamStatistics.g != sVarE.g) {
            GameEngine.getScaledValue("incomeRate: " + this.teamStatistics.g + "!=" + sVarE.g + " (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (this.teamStatistics.f != sVarE.f) {
            GameEngine.getScaledValue("incompleteUnitCountOfAllTypes: " + this.teamStatistics.f + "!=" + sVarE.f + " (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (this.teamStatistics.e != sVarE.e) {
            GameEngine.getScaledValue("queuedCountOfAllTypes: " + this.teamStatistics.e + "!=" + sVarE.e + " (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (this.teamStatistics.c != sVarE.c) {
            GameEngine.getScaledValue("unitCountOfAllTypesOnlyCompleted: " + this.teamStatistics.c + "!=" + sVarE.c + " (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (!this.teamStatistics.h.e(sVarE.h)) {
            GameEngine.getScaledValue("customIncomeRate: " + this.teamStatistics.h + "!=" + sVarE.h + " (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            GameEngine.getScaledValue("currentCaches:" + this.teamStatistics.h.a(false, true, 30, true, true));
            GameEngine.getScaledValue("targetUnitCache:" + sVarE.h.a(false, true, 30, true, true));
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (!this.teamStatistics.l.e(sVarE.l)) {
            GameEngine.getScaledValue("streamingRateNegative (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            GameEngine.getScaledValue("currentCaches:" + this.teamStatistics.l.a(false, true, 30, true, true));
            GameEngine.getScaledValue("targetUnitCache:" + sVarE.l.a(false, true, 30, true, true));
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (!this.teamStatistics.k.e(sVarE.k)) {
            GameEngine.getScaledValue("streamingRatePositive (team:" + this.teamId + " fails: " + this.lastUnitCountCacheTick + ")");
            GameEngine.getScaledValue("currentCaches:" + this.teamStatistics.k.a(false, true, 30, true, true));
            GameEngine.getScaledValue("targetUnitCache:" + sVarE.k.a(false, true, 30, true, true));
            this.lastUnitCountCacheTick++;
            z = true;
        }
        if (z) {
        }
        return z;
    }

    private s e(boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        s sVar = new s();
        sVar.a = gameEngine.currentTimeMillis;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == this) {
                sVar.a(baseUnit);
                if (z) {
                    baseUnit.isHidden = true;
                }
            }
        }
        if (sVar.a > gameEngine.lastTimeMillis) {
            sVar.a = gameEngine.lastTimeMillis;
        }
        return sVar;
    }

    public void d(boolean z) {
        if (!z && !this.isTeamReady) {
            return;
        }
        this.teamStatistics = e(true);
        this.isTeamReady = false;
        if (this.teamAIBaseLevel < this.teamStatistics.b) {
            this.teamAIBaseLevel = this.teamStatistics.b;
        }
        if (!this.isTeamControlledByAI && this.teamStatistics.m) {
            this.isTeamControlledByAI = true;
        }
        if (!this.isTeamActive && getTeamPing() > 0) {
            this.isTeamActive = true;
        }
        updateTeamColor();
    }

    /* renamed from: u */
    public int getCreditsScaledByEconomy() {
        return (int) (this.teamStatistics.g * getEconomyMultiplier());
    }

    /* renamed from: v */
    public int getEnergyScaledByCredits() {
        return (int) ((getCreditsScaledByEconomy() * getSpectatorEnergyFactor()) + 0.5f);
    }

    /* renamed from: a */
    public int isAllyToTeam(com.corrodinggames.rts.game.units.custom.e.a aVar) {
        return 0 - ((int) this.teamStatistics.l.a(aVar));
    }

    public int b(com.corrodinggames.rts.game.units.custom.e.a aVar) {
        int iA;
        if (aVar == com.corrodinggames.rts.game.units.custom.e.a.D) {
            iA = this.teamStatistics.g;
        } else {
            iA = (int) this.teamStatistics.h.a(aVar);
        }
        int iA2 = iA + ((int) this.teamStatistics.k.a(aVar));
        GameEngine.getInstance();
        boolean z = false;
        if (aVar == com.corrodinggames.rts.game.units.custom.e.a.D) {
            z = true;
        }
        if (z) {
            iA2 = (int) (iA2 * getEconomyMultiplier());
        }
        return iA2;
    }

    /* renamed from: w */
    public int getTeamUnitCountInt() {
        return this.teamStatistics.b;
    }

    /* renamed from: x */
    public int getTeamBuildingCountInt() {
        return this.teamStatistics.a;
    }

    /* renamed from: y */
    public String getTeamDisplayName() {
        int teamId = getTeamId();
        if (teamId == -99 || this.isTeamSpectator) {
            return VariableScope.nullOrMissingString;
        }
        if (teamId == -2 || teamId == -1) {
            return "(disconnected)";
        }
        return "(" + teamId + ")";
    }

    public String z() {
        int teamId = getTeamId();
        if (teamId == -99) {
            return "HOST";
        }
        if (this.isTeamSpectator) {
            return "-";
        }
        if (teamId == -1) {
            return "N/A";
        }
        if (teamId == -2) {
            return "-";
        }
        if (isTeamObserverCheck()) {
            return teamId + " (HOST)";
        }
        return VariableScope.nullOrMissingString + teamId;
    }

    /* renamed from: A */
    public int getTeamId() {
        if (this.teamLastPingTime == -1) {
            return -2;
        }
        if (this.teamLastPingTime < System.currentTimeMillis() - 5000) {
            return -1;
        }
        return this.teamNetworkId;
    }

    /* renamed from: B */
    public boolean isTeamActiveCheck() {
        if (this.teamLastPingTime != -99 && this.teamLastPingTime != -1 && this.teamLastPingTime < System.currentTimeMillis() - 15000) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void update(float f) {
        this.teamColorAlpha += f;
        if (this.teamColorAlpha > 90.0f) {
            this.teamColorAlpha = 0.0f;
            this.teamColorTexture.a();
        }
        this.teamUnitCount++;
        if (this.teamUnitCount > 1000 && this.energy != 0.0d) {
            GameEngine.logInfo("Warning: anti-lag credits is still: " + this.energy + " (force clearing)");
            this.energy = 0.0d;
        }
    }

    /* renamed from: C */
    public final int getTeamColorId() {
        if (this.isTeamLocked) {
            return this.teamPingTime;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if ((gameEngine.networkEngine.B || gameEngine.replayEngine.i()) && !gameEngine.networkEngine.F) {
            if (this.teamAIDifficultyOverride != null && this.teamAIDifficultyOverride.intValue() != this.teamPingTime) {
                c("aiDifficultyOverride:  " + this.teamAIDifficultyOverride + "!=" + this.teamPingTime);
            }
            return this.teamPingTime;
        }
        if (this.teamAIDifficultyOverride != null) {
            return this.teamAIDifficultyOverride.intValue();
        }
        return GameEngine.getInstance().settingsEngine.aiDifficulty;
    }

    /* renamed from: D */
    public final float getEconomyMultiplier() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (gameEngine.isInGameOrLobby()) {
            return gameEngine.networkEngine.roomSettings.h;
        }
        return 1.0f;
    }

    /* renamed from: E */
    public final float getSpectatorEnergyFactor() {
        float f;
        if (!this.isTeamSpectator) {
            return 1.0f;
        }
        int teamColorId = getTeamColorId();
        if (teamColorId > 0) {
            f = 1.0f + (teamColorId * 0.4f);
        } else {
            f = 1.0f + (teamColorId * 0.3f);
        }
        if (teamColorId == 3) {
            f += 1.5f;
        }
        if (f < 0.1f) {
            f = 0.1f;
        }
        return f;
    }

    public final void b(float f) {
        if (!this.isTeamSpectator) {
            isNeutralToTeam(f);
        } else {
            isNeutralToTeam(getSpectatorEnergyFactor() * f);
        }
    }

    /* renamed from: c */
    public final void isNeutralToTeam(float f) {
        d(f * getEconomyMultiplier());
    }

    public final void d(float f) {
        this.credits += f;
        if (this.credits > 9.99999999E8d) {
            this.credits = 9.99999999E8d;
        }
    }

    /* renamed from: F */
    public static void staticInitTeamData() {
        try {
            getResourceCost(10, true);
            for (int i = 0; i < teamColorArray.length; i++) {
                teamColorArray[i] = null;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static e getTeamById(String str) {
        if (str == null || str.equals(VariableScope.nullOrMissingString)) {
            GameEngine.getScaledValue("findExistingPlayer: No clientId id");
            return null;
        }
        for (int i = 0; i < teamColorArray.length; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null && str.equals(playerTeam.teamSharedControlType)) {
                if (playerTeam instanceof e) {
                    return (e) playerTeam;
                }
                GameEngine.getScaledValue("Player:" + i + " with matching clientId is not an instanceof player");
            }
        }
        return null;
    }

    public static e b(String str) {
        if (str == null || str.equals(VariableScope.nullOrMissingString)) {
            GameEngine.getScaledValue("No id");
            return null;
        }
        for (int i = 0; i < teamColorArray.length; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null && str.equals(playerTeam.teamAIHint)) {
                if (playerTeam instanceof e) {
                    return (e) playerTeam;
                }
                GameEngine.getScaledValue("Player:" + i + " with matching clientId is not an instanceof player");
            }
        }
        return null;
    }

    /* renamed from: G */
    public static int getActiveTeamCount() {
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            if (teamColorArray[i] == null) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: H */
    public static int getTeamCount() {
        for (int i = TEAM_NEUTRAL; i < TEAM_ENEMIES; i++) {
            if (teamColorArray[i] == null) {
                return i;
            }
        }
        for (int i2 = TEAM_NEUTRAL - 1; i2 >= 0; i2--) {
            if (teamColorArray[i2] == null) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: I */
    public void updateTeamActiveStatus() {
        for (int i = 0; i < teamColorArray.length; i++) {
            if (teamColorArray[i] == this) {
                teamColorArray[i] = null;
            }
        }
    }

    public PlayerTeam() {
        this.teamId = -1;
        this.MODDER_CREDITS_WARNING = "Note to modifiers: Changing credits will not allow you to cheat in multiplayer games, but it will only break sync";
        this.credits = 4000.0d;
        this.energy = 0.0d;
        this.teamUnitCount = 0;
        this.teamCommandCenter = com.corrodinggames.rts.game.units.t.a(this);
        this.teamPrimaryUnit = com.corrodinggames.rts.game.units.t.a(this);
        this.isTeamDefeated = false;
        this.teamAIGroupOverride = -1;
        this.teamColorHex = -9999;
        this.teamColorPacked = -9999;
        this.synchronizationLock = new Object();
        this.isTeamReady = true;
        this.teamStatistics = new s();
        this.teamNetworkId = -1;
        this.teamLastPingTime = -1L;
        this.teamLastConnectionTime = -1L;
        this.teamPingCount = -1;
        this.teamSortIndex = 0;
        this.teamColorPaint = new ag();
        this.teamTextPaint = new ag();
        this.lastCustomColorCacheTick = -2;
        this.teamAnimationSet = AnimationTag.d;
        this.teamColorEffect = new com.corrodinggames.rts.game.units.custom.e.f();
        this.teamColorTexture = new com.corrodinggames.rts.game.units.custom.e.c();
        this.teamColorBlue = -9999L;
        this.isTeamSpectator = this instanceof AIController;
    }

    public PlayerTeam(int i) {
        this(i, true);
    }

    public PlayerTeam(int i, boolean z) {
        this();
        c(i, z);
    }

    /* renamed from: f */
    public void setTeamId(int i) {
        c(i, true);
    }

    public void c(int i, boolean z) {
        if (this.teamId != i) {
            if (z) {
                updateTeamActiveStatus();
            }
            this.teamId = i;
            this.teamColorId = i;
            if (z && i != -3) {
                PlayerTeam playerTeam = teamColorArray[i];
                if (playerTeam != null) {
                    playerTeam.c("Being replaced");
                }
                teamColorArray[i] = this;
            }
            updateTeamConnectionStatus();
        }
    }

    /* renamed from: J */
    public void updateTeamConnectionStatus() {
        int teamUnitCount = getTeamUnitCount();
        this.teamColorPaint.b(teamUnitCount);
        this.teamTextPaint.b(Color.a(Color.a(teamUnitCount), (int) (Color.b(teamUnitCount) * 0.5f), (int) (Color.c(teamUnitCount) * 0.5f), (int) (Color.d(teamUnitCount) * 0.5f)));
    }

    /* renamed from: a */
    public boolean getTeamColorName(double d) {
        if (this.credits >= d || d == 0.0d) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public boolean isTeamIndexActive(int i) {
        if (this.credits + this.energy >= i || i == 0) {
            return true;
        }
        return false;
    }

    public final boolean c(PlayerTeam playerTeam) {
        return (playerTeam == TEAM_ALL || this == TEAM_ALL || this.teamColorId == playerTeam.teamColorId) ? false : true;
    }

    public final boolean d(PlayerTeam playerTeam) {
        if (playerTeam == TEAM_ALL && this == TEAM_ALL) {
            return true;
        }
        return (playerTeam == TEAM_ALL || this == TEAM_ALL || this.teamColorId != playerTeam.teamColorId) ? false : true;
    }

    /* renamed from: K */
    public int getTeamUnitCount() {
        return i(getTeamColorIndex());
    }

    /* renamed from: L */
    public static void updateAllTeamData() {
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            d(gameEngine.settingsEngine.teamColors);
        } catch (IllegalArgumentException e) {
            GameEngine.setTeamChatColor("initColors: Failed to read setting: '" + gameEngine.settingsEngine.teamColors + "': " + e.getMessage(), (Throwable) e);
            d("#00ff00,#d02013,#0463f3,#ffff40,#00ffff,#d0f8f7,#000000,#ff00ea,#ff7f18,#9368c4");
        }
        try {
            e(gameEngine.settingsEngine.teamColorsNames);
        } catch (IllegalArgumentException e2) {
            GameEngine.setTeamChatColor("initColors: Failed to read setting: '" + gameEngine.settingsEngine.teamColorsNames + "': " + e2.getMessage(), (Throwable) e2);
            e("GREEN,RED,BLUE,YELLOW,CYAN,WHITE,BLACK,PINK,ORANGE,PURPLE");
        }
    }

    private static void d(String str) {
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length != 10) {
            throw new IllegalArgumentException("Expected 10 hex colors");
        }
        for (int i = 0; i < 10; i++) {
            teamColorIds[i] = Color.a(strArrSplit[i]);
        }
    }

    private static void e(String str) {
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length != 10) {
            throw new IllegalArgumentException("Expected 10 team color names");
        }
        for (int i = 0; i < 10; i++) {
            teamColorNames[i] = strArrSplit[i];
        }
    }

    /* renamed from: M */
    public int getTeamBuildingCount() {
        if (this.teamColorId == -3) {
            return i(-3);
        }
        return h(this.teamId);
    }

    public static int h(int i) {
        if (i >= TEAM_NEUTRAL) {
            return i(-3);
        }
        return i(i % 2);
    }

    public static int i(int i) {
        if (i >= 0 && i < 10) {
            return teamColorIds[i];
        }
        if (i == -3) {
            return Color.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_PROG_YELLOW, 90, 90, 90);
        }
        return -7829368;
    }

    /* renamed from: N */
    public String getTeamName() {
        if (this.teamId == -1 || this.teamId == -2) {
            return "GRAY";
        }
        return j(getTeamColorIndex());
    }

    public static String j(int i) {
        if (i >= 0 && i < 10) {
            return teamColorNames[i];
        }
        return "GRAY";
    }

    /* renamed from: a */
    public static Texture[] getUnitCountByType(Texture texture) {
        return compareToNew(texture, o.pureGreen, false);
    }

    /* renamed from: a */
    public static Texture[] compareToNew(Texture texture, o oVar, boolean z) {
        if (!z || texture.A()) {
            return b(texture, oVar);
        }
        return a(texture, oVar);
    }

    public static Texture[] a(Texture texture, o oVar) {
        Texture[] textureArr = new Texture[10];
        if ((GameEngine.isPausedStatic2 && !GameEngine.isAndroidVersionStatic2) || oVar == o.disabled) {
            for (int i = 0; i < textureArr.length; i++) {
                textureArr[i] = texture;
            }
            return textureArr;
        }
        Texture[] textureArrA = texture.a(oVar);
        if (textureArrA != null) {
            return textureArrA;
        }
        PerformanceProfiler performanceProfiler = GameEngine.getInstance().performanceProfiler;
        performanceProfiler.a(ProfilerSection.init_unitcolour);
        for (int i2 = 0; i2 < textureArr.length; i2++) {
            int i3 = i(i2);
            if (i2 == 0) {
                textureArr[i2] = texture;
            } else {
                textureArr[i2] = new TeamColorTexture(texture, i3, oVar, i2);
            }
        }
        performanceProfiler.b(ProfilerSection.init_unitcolour);
        texture.a(oVar, textureArr);
        return textureArr;
    }

    public static Texture[] b(Texture texture, o oVar) {
        Texture[] textureArr = new Texture[10];
        if ((GameEngine.isPausedStatic2 && !GameEngine.isAndroidVersionStatic2) || oVar == o.disabled || texture.A()) {
            for (int i = 0; i < textureArr.length; i++) {
                textureArr[i] = texture;
            }
            return textureArr;
        }
        Texture[] textureArrA = texture.a(oVar);
        if (textureArrA != null) {
            return textureArrA;
        }
        PerformanceProfiler performanceProfiler = GameEngine.getInstance().performanceProfiler;
        performanceProfiler.a(ProfilerSection.init_unitcolour);
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr[i2] = i(i2);
            iArr2[i2] = i2;
        }
        for (int i3 = 0; i3 < textureArr.length; i3++) {
            if (i3 != 0) {
                textureArr[i3] = texture.clone();
                textureArr[i3].a("color(" + i3 + "):" + texture.a());
                textureArr[i3].j();
            }
        }
        texture.j();
        if (oVar == o.hueAdd) {
            b(texture, textureArr, iArr);
        } else if (oVar == o.hueShift) {
            a(texture, textureArr, iArr, iArr2);
        } else {
            a(texture, textureArr, iArr);
        }
        for (int i4 = 0; i4 < textureArr.length; i4++) {
            if (textureArr[i4] != null) {
                textureArr[i4].p();
                textureArr[i4].s();
            }
        }
        texture.r();
        textureArr[0] = texture;
        performanceProfiler.b(ProfilerSection.init_unitcolour);
        texture.a(oVar, textureArr);
        return textureArr;
    }

    public static void a(Texture texture, Texture[] textureArr, int[] iArr) {
        int iB;
        int iM = texture.m();
        int iL = texture.l();
        int[] iArr2 = new int[iArr.length];
        int[] iArr3 = new int[iArr.length];
        int[] iArr4 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = Color.b(iArr[i]);
            iArr3[i] = Color.c(iArr[i]);
            iArr4[i] = Color.d(iArr[i]);
        }
        for (int i2 = 0; i2 < iL; i2++) {
            for (int i3 = 0; i3 < iM; i3++) {
                int iA = texture.a(i3, i2);
                int iA2 = aa.a(iA);
                if (iA2 == 0) {
                    if (iA != 0) {
                        for (int i4 = 0; i4 < textureArr.length; i4++) {
                            if (textureArr[i4] != null) {
                                textureArr[i4].a(i3, i2, 0);
                            }
                        }
                    }
                } else {
                    int iC = aa.c(iA);
                    if (iC > 0 && (iB = aa.b(iA)) == aa.d(iA)) {
                        if (iB == 0) {
                            for (int i5 = 0; i5 < textureArr.length; i5++) {
                                if (textureArr[i5] != null) {
                                    textureArr[i5].a(i3, i2, Color.a(iA2, (iArr2[i5] * iC) >> 8, (iArr3[i5] * iC) >> 8, (iArr4[i5] * iC) >> 8));
                                }
                            }
                        } else if (iC != iB) {
                            float f = (iC * 0.003921569f) - (iB * 0.003921569f);
                            for (int i6 = 0; i6 < textureArr.length; i6++) {
                                if (textureArr[i6] != null) {
                                    textureArr[i6].a(i3, i2, Color.a(iA2, Utility.distance((int) (iB + (iArr2[i6] * f)), 0, 255), Utility.distance((int) (iB + (iArr3[i6] * f)), 0, 255), Utility.distance((int) (iB + (iArr4[i6] * f)), 0, 255)));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void a(Texture texture, Texture[] textureArr, int[] iArr, int[] iArr2) {
        int iM = texture.m();
        int iL = texture.l();
        int[] iArr3 = new int[iArr.length];
        int[] iArr4 = new int[iArr.length];
        int[] iArr5 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr3[i] = Color.b(iArr[i]);
            iArr4[i] = Color.c(iArr[i]);
            iArr5[i] = Color.d(iArr[i]);
        }
        for (int i2 = 0; i2 < iL; i2++) {
            for (int i3 = 0; i3 < iM; i3++) {
                int iA = texture.a(i3, i2);
                int iA2 = Color.a(iA);
                if (iA2 == 0) {
                    if (Color.b(iA) > 0 || Color.c(iA) > 0 || Color.d(iA) > 0) {
                        for (int i4 = 0; i4 < textureArr.length; i4++) {
                            if (textureArr[i4] != null) {
                                textureArr[i4].a(i3, i2, Color.a(0, 0, 0, 0));
                            }
                        }
                    }
                } else {
                    int iC = Color.c(iA);
                    int iB = Color.b(iA);
                    float fMin = Utility.min(Utility.min(iB, iC), Color.d(iA));
                    float fMax = Utility.max(Utility.max(Utility.abs(iB - iC), Utility.abs(iC - r0)), Utility.abs(r0 - iB));
                    if (fMax > 15.0f) {
                        for (int i5 = 0; i5 < textureArr.length; i5++) {
                            if (textureArr[i5] != null) {
                                float f = fMax / 255.0f;
                                textureArr[i5].a(i3, i2, Color.a(iA2, Utility.distance((int) (fMin + (iArr3[i5] * f)), 0, 255), Utility.distance((int) (fMin + (iArr4[i5] * f)), 0, 255), Utility.distance((int) (fMin + (iArr5[i5] * f)), 0, 255)));
                            }
                        }
                    }
                }
            }
        }
    }

    public static void b(Texture texture, Texture[] textureArr, int[] iArr) {
        int iM = texture.m();
        int iL = texture.l();
        int[] iArr2 = new int[iArr.length];
        int[] iArr3 = new int[iArr.length];
        int[] iArr4 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = Color.b(iArr[i]);
            iArr3[i] = Color.c(iArr[i]);
            iArr4[i] = Color.d(iArr[i]);
        }
        for (int i2 = 0; i2 < iM; i2++) {
            for (int i3 = 0; i3 < iL; i3++) {
                int iA = texture.a(i2, i3);
                int iA2 = Color.a(iA);
                if (iA2 > 0) {
                    int iB = Color.b(iA);
                    int iC = Color.c(iA);
                    int iD = Color.d(iA);
                    for (int i4 = 0; i4 < textureArr.length; i4++) {
                        int i5 = (int) (iB + (iArr2[i4] * 0.15f));
                        int i6 = (int) (iC + (iArr3[i4] * 0.15f));
                        int i7 = (int) (iD + (iArr4[i4] * 0.15f));
                        int iDistance = Utility.distance(i5, 0, 255);
                        int iDistance2 = Utility.distance(i6, 0, 255);
                        int iDistance3 = Utility.distance(i7, 0, 255);
                        if (textureArr[i4] != null) {
                            textureArr[i4].a(i2, i3, Color.a(iA2, iDistance, iDistance2, iDistance3));
                        }
                    }
                }
            }
        }
    }

    public static PlayerTeam k(int i) {
        if (i == -1) {
            return TEAM_ALL;
        }
        if (i == -2) {
            return TEAM_UNKNOWN;
        }
        if (i >= TEAM_ENEMIES) {
            GameEngine.getGameContext("team index too high: " + i);
            return null;
        }
        if (i < 0) {
            GameEngine.getGameContext("team index too low: " + i);
            return null;
        }
        return teamColorArray[i];
    }

    public void e(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.lastCustomColorCacheTick > 0) {
            this.lastCustomColorCacheTick--;
            return;
        }
        if (this.lastCustomColorCacheTick == -2) {
            this.lastCustomColorCacheTick = this.teamId;
        } else {
            this.lastCustomColorCacheTick = 10;
        }
        if (!this.isTeamWipedOut && !gameEngine.replayEngine.j()) {
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = gameEngine.networkEngine.roomSettings.l;
            boolean z5 = false;
            BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
            int size = BaseUnit.bE.size();
            for (int i = 0; i < size; i++) {
                BaseUnit baseUnit = baseUnitArrA[i];
                if (baseUnit.team == this) {
                    if (!baseUnit.getUnitVersion()) {
                        z = true;
                        if (!this.isTeamDefeatedTech && (baseUnit.isSelectable() || baseUnit.canMove())) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z5 = true;
                    }
                } else if (z4 && baseUnit.team != null && baseUnit.team.d(this) && !baseUnit.getUnitVersion()) {
                    z3 = true;
                }
            }
            if (!z && !z3) {
                boolean z6 = false;
                if (z5 && gameEngine.currentTick < 100 && gameEngine.isGameStarted) {
                    z6 = true;
                }
                this.isTeamWipedOut = true;
                writeTeamDataToStream();
                Iterator it = BaseUnit.bE.iterator();
                while (it.hasNext()) {
                    BaseUnit baseUnit2 = (BaseUnit) it.next();
                    if (baseUnit2.team == this && !baseUnit2.isStealth()) {
                        if (z6 && !baseUnit2.isDestroyed && baseUnit2.getUnitVersion()) {
                            UnitType unitTypeR = baseUnit2.r();
                            String str = baseUnit2.getUnitShortName() + " Warning: This unit got ignored in defeated check and now being removed";
                            if ((unitTypeR instanceof CustomUnitConfig) && ((CustomUnitConfig) unitTypeR).transportSwitchToSlots) {
                                str = str + " (Likely due to canNotBeDirectlyAttacked:true)";
                            }
                            NetworkEngine.a((String) null, str);
                        }
                        baseUnit2.getUnitAIConditionTime();
                    }
                }
                gameEngine.networkEngine.i(this);
            }
            if (!z2 && !this.isTeamDefeatedTech && !this.isTeamWipedOut) {
                this.isTeamDefeatedTech = true;
                gameEngine.networkEngine.h(this);
            }
        }
    }

    /* renamed from: a */
    public void executeCustomUnitAction(UnitEntity unitEntity) {
    }

    public static void b(UnitEntity unitEntity) {
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null) {
                playerTeam.executeCustomUnitAction(unitEntity);
            }
        }
    }

    public static void a(BaseUnit baseUnit) {
        if (baseUnit.team != null && baseUnit.isHidden && baseUnit.isHighlighted) {
            PlayerTeam playerTeam = baseUnit.team;
            baseUnit.isHidden = false;
            playerTeam.teamStatistics.b(baseUnit);
            baseUnit.getUnitAICombatStateTime();
        }
    }

    public static void b(BaseUnit baseUnit) {
        a(baseUnit);
    }

    public static void c(BaseUnit baseUnit) {
        if (baseUnit.team != null && !baseUnit.isHidden && baseUnit.isHighlighted && !baseUnit.isDestroyed) {
            baseUnit.isHidden = true;
            PlayerTeam playerTeam = baseUnit.team;
            playerTeam.teamStatistics.a(baseUnit);
            baseUnit.updateUnitCombatTimer();
            if (!playerTeam.isTeamControlledByAI && playerTeam.teamStatistics.m) {
                playerTeam.isTeamControlledByAI = true;
            }
            if (!playerTeam.isTeamActive) {
                playerTeam.isTeamActive = true;
            }
            playerTeam.updateTeamColor();
        }
    }

    /* renamed from: O */
    public static void updateTeamVictoryStatus() {
        TEAM_ALL.isTeamReady = true;
        TEAM_UNKNOWN.isTeamReady = true;
        Iterator it = addEnergy().iterator();
        while (it.hasNext()) {
            ((PlayerTeam) it.next()).isTeamReady = true;
        }
    }

    /* renamed from: P */
    public static void updateTeamDefeatStatus() {
        if (GameEngine.getInstance().isNetworkGameActive()) {
            GameEngine.logInfo("Skipping updateAllCachesFromChangedMetadata due to desync risk");
            return;
        }
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null) {
                playerTeam.isTeamReady = true;
            }
        }
    }

    /* renamed from: f */
    public static void update2(float f) {
        int iRemoveCredits;
        GameEngine gameEngine = GameEngine.getInstance();
        TEAM_ALL.update(f);
        TEAM_UNKNOWN.update(f);
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null) {
                playerTeam.update(f);
                playerTeam.e(f);
                if (!playerTeam.teamColorBrightness && (iRemoveCredits = removeCredits(playerTeam.teamColorId)) > 0) {
                    if (iRemoveCredits >= removeUnitFromTeam(playerTeam.teamColorId)) {
                        d(playerTeam.teamColorId);
                        staticUpdateTeamData2();
                    } else {
                        updateTeamVictoryStatus(playerTeam.teamColorId);
                    }
                }
                if (playerTeam.isTeamVictory) {
                    if (playerTeam.teamColorPacked < 0) {
                        playerTeam.teamColorPacked = gameEngine.lastTick;
                    }
                    if (!playerTeam.isTeamWipedOut) {
                        int i2 = 0;
                        Iterator it = BaseUnit.bE.iterator();
                        while (it.hasNext()) {
                            BaseUnit baseUnit = (BaseUnit) it.next();
                            if (baseUnit.team == playerTeam && !baseUnit.isStealth()) {
                                boolean z = false;
                                int i3 = 1;
                                if (y.a(playerTeam.teamColorPacked, 10000)) {
                                    z = true;
                                    i3 = 50;
                                } else if (y.a(playerTeam.teamColorPacked, 6000)) {
                                    z = Utility.readStreamToString(baseUnit, 0, 100) > 90;
                                    i3 = 20;
                                } else if (y.a(playerTeam.teamColorPacked, 2000)) {
                                    z = Utility.readStreamToString(baseUnit, 0, 100) > 98;
                                    i3 = 2;
                                }
                                if (baseUnit instanceof CommandCenter) {
                                    z = true;
                                }
                                if (z) {
                                    baseUnit.currentHealth = -1.0f;
                                    i2++;
                                    if (i2 > i3) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (gameEngine.canStartNewGame() && gameEngine.settingsEngine.aiDifficulty != teamColorCount) {
            gameEngine.networkEngine.aq();
            teamColorCount = gameEngine.settingsEngine.aiDifficulty;
        }
    }

    public static void g(float f) {
        getTeamStatistics();
        for (PlayerTeam playerTeam : setTeamDefeated()) {
            playerTeam.d(false);
        }
    }

    /* renamed from: Q */
    public static void updateTeamWipeStatus() {
        TEAM_ALL.d(false);
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null && !playerTeam.addCredits() && !playerTeam.isTeamWipedOut && !playerTeam.isTeamDefeatedTech && !playerTeam.isTeamVictory) {
                GameEngine.getInstance().networkEngine.g(playerTeam);
            }
        }
    }

    public static void h(float f) {
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null && (playerTeam instanceof AIController)) {
                ((AIController) playerTeam).renderDebugOverlay(f);
            }
        }
    }

    /* renamed from: R */
    public int getTeamColorIndex() {
        if (this.teamAIGroupOverride == -1) {
            return getTeamNetworkId();
        }
        return this.teamAIGroupOverride;
    }

    /* renamed from: S */
    public int getTeamNetworkId() {
        PlayerTeam playerTeam;
        if (this.teamId == -1 || this.teamId == -2) {
            return 5;
        }
        int i = this.teamId;
        if (i >= 10) {
            i %= 10;
        }
        if (TEAM_NEUTRAL > 10 && (playerTeam = GameEngine.getInstance().networkEngine.localPlayerTeam) != null && playerTeam != this && playerTeam.getTeamColorIndex() == i) {
            if (i != 5) {
                i = 5;
            } else {
                i = 4;
            }
        }
        return i;
    }

    /* renamed from: T */
    public void updateTeamColor() {
    }

    public void a(AnimationSet animationSet) {
        this.teamAnimationSet = animationSet;
    }

    /* renamed from: U */
    public AnimationSet getTeamAnimationSet() {
        return this.teamAnimationSet;
    }

    public void b(AnimationSet animationSet) {
        AnimationSet teamAnimationSet = getTeamAnimationSet();
        if (teamAnimationSet == null || teamAnimationSet.b() == 0) {
            a(animationSet);
        } else {
            if (AnimationTag.b(teamAnimationSet, animationSet)) {
                return;
            }
            CustomUnitAnimationTags customUnitAnimationTags = new CustomUnitAnimationTags(teamAnimationSet);
            if (customUnitAnimationTags.a(animationSet)) {
                a(customUnitAnimationTags.a());
            }
        }
    }

    public void c(AnimationSet animationSet) {
        AnimationSet teamAnimationSet = getTeamAnimationSet();
        if (teamAnimationSet == null || teamAnimationSet.b() == 0 || !AnimationTag.a(animationSet, teamAnimationSet)) {
            return;
        }
        CustomUnitAnimationTags customUnitAnimationTags = new CustomUnitAnimationTags(teamAnimationSet);
        if (customUnitAnimationTags.b(animationSet)) {
            a(customUnitAnimationTags.a());
        }
    }

    /* renamed from: V */
    public com.corrodinggames.rts.game.units.custom.e.f getTeamColorEffect() {
        return this.teamColorEffect;
    }

    public double c(com.corrodinggames.rts.game.units.custom.e.a aVar) {
        return this.teamColorEffect.a(aVar);
    }

    public boolean a(q qVar, PlayerTeam playerTeam) {
        if (qVar == q.own) {
            return playerTeam == this;
        }
        if (qVar == q.any) {
            return true;
        }
        if (qVar == q.ally) {
            return d(playerTeam);
        }
        if (qVar == q.allyNotOwn) {
            return playerTeam != this && d(playerTeam);
        }
        if (qVar == q.enemy) {
            return c(playerTeam);
        }
        if (qVar == q.neutral) {
            return playerTeam == TEAM_ALL;
        }
        if (qVar == q.notOwn) {
            return playerTeam != this;
        }
        throw new RuntimeException("Unsupported type: " + qVar);
    }

    /* renamed from: d */
    public void onUnitDestroyed(BaseUnit baseUnit) {
    }

    /* renamed from: W */
    public void updateTeamTextures() {
        GameEngine.logInfo("debugUnitCountByType for team:" + this.teamId);
        com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == this && !baseUnit.isDestroyed) {
                UnitType unitType = baseUnit.unitType;
                boolean z = false;
                Iterator it = mVar.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    r rVar = (r) it.next();
                    if (rVar.a == unitType) {
                        rVar.b++;
                        z = true;
                        break;
                    }
                }
                if (!z) {
                    r rVar2 = new r();
                    rVar2.a = unitType;
                    rVar2.b = 1;
                    mVar.add(rVar2);
                }
            }
        }
        GameEngine.logInfo("--- Units ---");
        int i2 = 0;
        Iterator it2 = mVar.iterator();
        while (it2.hasNext()) {
            r rVar3 = (r) it2.next();
            if (!rVar3.a.isMobile()) {
                GameEngine.logInfo(rVar3.a.getUnitTypeDescriptionShort() + " - count:" + rVar3.b);
                i2 += rVar3.b;
            }
        }
        GameEngine.logInfo("total:" + i2);
        GameEngine.logInfo("--- Buildings/Ignored in count ---");
        int i3 = 0;
        Iterator it3 = mVar.iterator();
        while (it3.hasNext()) {
            r rVar4 = (r) it3.next();
            if (rVar4.a.isMobile()) {
                GameEngine.logInfo(rVar4.a.getUnitTypeDescriptionShort() + " - count:" + rVar4.b);
                i3 += rVar4.b;
            }
        }
        GameEngine.logInfo("total:" + i3);
    }

    public void c(String str) {
        GameEngine.logInfo("Team(id: " + this.teamId + ", name:" + this.teamName + "):" + str);
    }

    public int b(AnimationTag animationTag, boolean z, boolean z2) {
        int iCanAffordResource = 0;
        if (this == TEAM_ALL) {
            return 0;
        }
        PlayerTeam[] playerTeamArr = teamColorArray;
        int i = TEAM_NEUTRAL;
        for (int i2 = 0; i2 < i; i2++) {
            PlayerTeam playerTeam = playerTeamArr[i2];
            if (playerTeam != null && this != playerTeam && this.teamColorId != playerTeam.teamColorId) {
                if (animationTag == null) {
                    iCanAffordResource += playerTeam.addUnitToTeam(z, z2);
                } else {
                    iCanAffordResource += playerTeam.canAffordResource(animationTag, z, z2);
                }
            }
        }
        return iCanAffordResource;
    }

    public int c(AnimationTag animationTag, boolean z, boolean z2) {
        int iCanAffordResource = 0;
        PlayerTeam[] playerTeamArr = teamColorArray;
        int i = TEAM_NEUTRAL;
        for (int i2 = 0; i2 < i; i2++) {
            PlayerTeam playerTeam = playerTeamArr[i2];
            if (playerTeam != null && this != playerTeam && d(playerTeam)) {
                if (animationTag == null) {
                    iCanAffordResource += playerTeam.addUnitToTeam(z, z2);
                } else {
                    iCanAffordResource += playerTeam.canAffordResource(animationTag, z, z2);
                }
            }
        }
        return iCanAffordResource;
    }

    /* renamed from: X */
    public static void staticUpdateAllTeamColors() {
        GameEngine gameEngine = GameEngine.getInstance();
        TEAM_ALL.teamStatistics.a = gameEngine.currentTimeMillis;
        TEAM_UNKNOWN.teamStatistics.a = gameEngine.currentTimeMillis;
        for (int i = 0; i < TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeam = teamColorArray[i];
            if (playerTeam != null) {
                playerTeam.teamStatistics.a = gameEngine.currentTimeMillis;
            }
        }
    }

    /* renamed from: Y */
    public static void staticUpdateTeamColors() {
        TEAM_ALL.updateTeamPing();
        TEAM_UNKNOWN.updateTeamPing();
    }

    /* renamed from: Z */
    public void updateTeamPing() {
        this.isTeamActive = false;
        this.isTeamControlledByAI = false;
        this.credits = 4000.0d;
        this.energy = 0.0d;
        this.teamUnitCount = 0;
        this.lastCustomColorCacheTick = -2;
        this.teamColorBrightness = false;
        this.teamColorHex = -9999;
        this.isTeamVictory = false;
        this.teamColorPacked = -9999;
        this.isTeamDefeatedTech = false;
        this.isTeamWipedOut = false;
        this.isTeamAlliedVictory = false;
        this.isTeamConnectionActive = false;
        this.isTeamNetworkActive = false;
        this.teamColorTexture.a();
        this.teamColorAlpha = 0.0f;
        this.lastUnitCountCacheTick = 0;
        this.teamAIBaseLevel = 0;
        this.isTeamReady = true;
        this.teamStatistics = new s();
        this.teamStatistics.a = GameEngine.getInstance().currentTimeMillis;
        this.teamAnimationSet = AnimationTag.d;
        this.teamColorEffect = new com.corrodinggames.rts.game.units.custom.e.f();
    }

    /* renamed from: aa */
    public double getDisplayedResourcesTotal() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Utility.abs(this.teamColorBlue - jCurrentTimeMillis) > 166.66666f) {
            this.teamColorBlue = jCurrentTimeMillis;
            this.teamColorHue = this.credits + this.energy;
        }
        return this.teamColorHue;
    }

    /* renamed from: ab */
    public com.corrodinggames.rts.game.units.custom.e.f getTeamColorEffect2() {
        return getTeamColorEffect();
    }
}
