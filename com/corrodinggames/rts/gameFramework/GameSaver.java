package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.game.AIPlayer;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.ScorchMark;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.EditorOrBuilder;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.d.EffectEmitter;
import com.corrodinggames.rts.gameFramework.e.FileHelper;
import com.corrodinggames.rts.gameFramework.j.DebugOutputStream;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.n.MissionEngine;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.y */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/y.class */
public class GameSaver {
    public static boolean a = false;
    final boolean b;
    int c;
    int d;

    public GameSaver() {
        if (!GameEngine.isGameBetaStatic) {
        }
        this.b = false;
        this.c = -9999;
        this.d = -9999;
    }

    public File a(String str, boolean z) {
        return a(str, "saves/", z);
    }

    public static File a(String str, String str2, boolean z) {
        return FileHelper.createTempFile(str, str2, z);
    }

    public void b(String str, boolean z) {
        File fileA;
        GameEngine gameEngine = GameEngine.getInstance();
        String str2 = str;
        if (str2 != null && !str2.endsWith(".rwsave")) {
            str2 = str2 + ".rwsave";
        }
        String absolutePath = "SD card";
        File fileA2 = null;
        boolean z2 = false;
        try {
            fileA2 = a(str2 + ".tmp", true);
            if (fileA2.exists()) {
                fileA2 = a(str2 + ".tmp2", true);
            }
            fileA = a(str2, true);
            absolutePath = fileA.getAbsolutePath();
            GameEngine.logInfo("Saving game to: " + absolutePath);
            OutputStream outputStreamOpenOutputStream = FileHelper.openOutputStream(fileA2, false);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStreamOpenOutputStream);
            if (!a) {
                DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream);
                try {
                    a(new GameOutputStream(dataOutputStream));
                    dataOutputStream.close();
                    bufferedOutputStream.close();
                    outputStreamOpenOutputStream.close();
                } catch (Throwable th) {
                    dataOutputStream.close();
                    bufferedOutputStream.close();
                    outputStreamOpenOutputStream.close();
                    throw th;
                }
            } else {
                PrintStream printStream = new PrintStream(bufferedOutputStream);
                try {
                    a(new DebugOutputStream(printStream));
                    printStream.close();
                    bufferedOutputStream.close();
                    outputStreamOpenOutputStream.close();
                    GameEngine.n("DEBUG plain text save created");
                } catch (Throwable th2) {
                    printStream.close();
                    bufferedOutputStream.close();
                    outputStreamOpenOutputStream.close();
                    throw th2;
                }
            }
            if (z && GameEngine.isDesktopVersion() && FileHelper.fileExists(fileA.getAbsolutePath())) {
                GameEngine.logInfo("Autosave file already exists: " + fileA.getAbsolutePath());
                if (!FileHelper.deleteDirectory(fileA)) {
                    GameEngine.logInfo("Old autosave failed to delete");
                }
            }
            GameEngine.logInfo("Finished writing save, renaming to final filename");
        } catch (Exception e) {
            if (z) {
                GameEngine.logInfo("Auto save failed: " + e.getMessage());
                return;
            }
            e.printStackTrace();
            gameEngine.runOnMainThread("Error saving game, please check permissions, disk space, etc. (" + Utility.isGreaterThan(e) + ")", 1);
            if (fileA2 != null && FileHelper.fileExists(fileA2.getAbsolutePath())) {
                GameEngine.logInfo("saveGame: Removing temp save file after crash");
                FileHelper.deleteDirectory(fileA2);
            }
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
            gameEngine.runOnMainThread("Error. Run out of memory error while saving game to " + absolutePath + ".", 1);
            if (fileA2 != null && FileHelper.fileExists(fileA2.getAbsolutePath())) {
                GameEngine.logInfo("saveGame: Removing temp save file after crash");
                FileHelper.deleteDirectory(fileA2);
            }
        }
        if (!FileHelper.renameFileInternal(fileA2, fileA)) {
            GameEngine.logInfo("Failed to rename to final file");
            throw new IOException("Failed to rename to final file. Check file permissions of storage.");
        }
        FileHelper.scanFile(fileA);
        z2 = true;
        if (z2) {
            if (z) {
                gameEngine.gameUI.warLogDisplay.a("Auto Saved", 1000);
            } else {
                gameEngine.gameUI.messageManager.addMessage((String) null, "Game saved");
            }
        }
    }

    public void a(GameOutputStream gameOutputStream) {
        GameEngine gameEngine = GameEngine.getInstance();
        GameEngine.setKeyState("GameSaver", "saveCurrentMap took:" + (System.currentTimeMillis() - System.currentTimeMillis()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            gameOutputStream.writeStringUTF("rustedWarfareSave");
            gameOutputStream.writeInt(gameEngine.isPositionValid(true));
            gameOutputStream.writeInt(96);
            gameOutputStream.writeBoolean(gameEngine.isGamePaused);
            gameOutputStream.beginBlockInternal("saveCompression", true);
            gameOutputStream.startBlock("customUnitsBlock");
            CustomUnitConfig.a(gameOutputStream);
            gameOutputStream.endBlock("customUnitsBlock");
            gameOutputStream.startBlock("gameSetup");
            boolean z = gameEngine.networkEngine.B || gameEngine.networkEngine.F;
            gameOutputStream.writeBoolean(gameEngine.networkEngine.B);
            gameOutputStream.writeBoolean(gameEngine.networkEngine.F);
            gameOutputStream.writeBoolean(z);
            if (z) {
                gameEngine.networkEngine.getFogModeString(gameOutputStream);
            }
            gameOutputStream.endBlock("gameSetup");
            gameOutputStream.writeStringUTF(gameEngine.mouseDoubleClickTime);
            boolean z2 = gameEngine.touchPoints != null;
            gameOutputStream.writeBoolean(z2);
            if (z2) {
                GameEngine.logInfo("Writing remote map steam into save");
                gameOutputStream.writeGameInputStreamWithLength(gameEngine.touchPoints);
            }
            gameOutputStream.writeInt(gameEngine.lastTick);
            gameOutputStream.writeFloat(gameEngine.worldHeight + gameEngine.cameraShakeDecay);
            gameOutputStream.writeFloat(gameEngine.screenWidth + gameEngine.cameraShakeTime);
            gameOutputStream.writeFloat(gameEngine.cameraEdgeScrollZone);
            gameOutputStream.writeInt(gameEngine.effectEngine.a);
            gameOutputStream.writeInt(0);
            gameOutputStream.writeMagicShort();
            gameEngine.tileMap.writeCursorSelectionPresenceFlag(gameOutputStream);
            gameOutputStream.writeBoolean(gameEngine.isGameStarted);
            gameOutputStream.writeBoolean(gameEngine.tileMap.fogEnabled);
            gameOutputStream.writeBoolean(gameEngine.tileMap.fogPeriodicMaintenanceEnabled);
            gameOutputStream.writeBoolean(gameEngine.tileMap.fogRenderActive);
            gameOutputStream.writeBoolean(gameEngine.missionEngine != null);
            if (gameEngine.missionEngine != null) {
                gameEngine.missionEngine.writeToOutputStream(gameOutputStream);
            }
            gameOutputStream.writeMagicShort();
            int i = -1;
            if (gameEngine.playerTeam != null) {
                i = gameEngine.playerTeam.teamId;
            }
            gameOutputStream.writeInt(i);
            gameOutputStream.writeInt(PlayerTeam.TEAM_NEUTRAL);
            for (int i2 = 0; i2 < PlayerTeam.TEAM_NEUTRAL; i2++) {
                PlayerTeam playerTeamK = PlayerTeam.k(i2);
                gameOutputStream.writeBoolean(playerTeamK instanceof AIController);
                gameOutputStream.writeBoolean(playerTeamK instanceof AIPlayer);
                gameOutputStream.writeBoolean(playerTeamK != null);
                if (playerTeamK != null) {
                    playerTeamK.writeToStream(gameOutputStream);
                }
            }
            if (!gameEngine.gameUI.e) {
            }
            gameOutputStream.debugPlaceholder("Section: unit shells");
            gameOutputStream.writeInt(GameObject.fastGameObjectList.size());
            Iterator it = GameObject.fastGameObjectList.iterator();
            while (it.hasNext()) {
                GameObject gameObject = (GameObject) it.next();
                if (gameObject == null) {
                    throw new RuntimeException("Found null in fastGameObjectList");
                }
                if (gameObject instanceof BaseUnit) {
                    BaseUnit baseUnit = (BaseUnit) gameObject;
                    if (baseUnit.r() instanceof UnitTypeEnum) {
                        gameOutputStream.writeByte(1);
                        gameOutputStream.writeEnumOrdinalOrMinusOne((Enum) baseUnit.r());
                    } else if (baseUnit.r() instanceof CustomUnitConfig) {
                        gameOutputStream.writeByte(3);
                        gameOutputStream.writeStringUTF(((CustomUnitConfig) baseUnit.r()).onNewMapSpawn);
                    } else {
                        throw new IOException("Unhandled getUnitType on save:" + baseUnit.r().getClass().toString());
                    }
                } else {
                    gameOutputStream.writeByte(2);
                    if (gameObject instanceof ScorchMark) {
                        gameOutputStream.writeByte(1);
                    } else if (gameObject instanceof Projectile) {
                        gameOutputStream.writeByte(2);
                    } else if (gameObject instanceof EffectEmitter) {
                        gameOutputStream.writeByte(3);
                    } else {
                        String string = null;
                        if (gameObject.getClass() != null) {
                            string = gameObject.getClass().toString();
                        }
                        throw new IOException("Unhandled class on save: " + string);
                    }
                }
                gameOutputStream.writeLong(gameObject.objectId);
            }
            gameOutputStream.debugPlaceholder("Section: CurrentUnitId");
            gameOutputStream.writeLong(gameEngine.networkEngine.z());
            gameEngine.effectEngine.writeToOutputStream(gameOutputStream);
            gameEngine.gameUI.writeToOutputStream(gameOutputStream);
            gameEngine.gameStatistics.a(gameOutputStream);
            for (int i3 = 0; i3 < PlayerTeam.TEAM_NEUTRAL; i3++) {
                PlayerTeam playerTeamK2 = PlayerTeam.k(i3);
                if (playerTeamK2 != null) {
                    playerTeamK2.writeToOutputStream(gameOutputStream);
                }
            }
            gameOutputStream.writeMagicShort();
            Iterator it2 = GameObject.fastGameObjectList.iterator();
            while (it2.hasNext()) {
                GameObject gameObject2 = (GameObject) it2.next();
                if (gameOutputStream.isCompressionEnabled()) {
                    String simpleName = gameObject2.getClass().getSimpleName();
                    if (gameObject2 instanceof BaseUnit) {
                        simpleName = ((BaseUnit) gameObject2).r().getUnitTypeDescriptionShort();
                    }
                    gameOutputStream.debugPlaceholder("Saving unit:" + simpleName + " (id" + gameObject2.objectId + ")");
                }
                gameObject2.writeToOutputStream(gameOutputStream);
                gameOutputStream.writeMagicShort();
            }
            gameOutputStream.endBlock("saveCompression");
            gameOutputStream.writeMagicShort();
            gameOutputStream.writeStringUTF("<SAVE END>");
            GameEngine.setKeyState("GameSaver", "saveGame took:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }

    public String a(String str) {
        if (str == null) {
            return null;
        }
        return str.equals("maps/normal/l010;mission_1__-__Dividing_River.tmx") ? "maps/normal/l010;[demo]mission_1__-__Dividing_River.tmx" : str.equals("maps/normal/l030;mission_3__-__Crossfire.tmx") ? "maps/normal/l030;[demo]mission_3__-__Crossfire.tmx" : str;
    }

    public boolean c(String str, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            File fileA = a(str, false);
            if (fileA.isDirectory()) {
                gameEngine.runOnMainThread("Could not load, is a directory", 1);
                return false;
            }
            AssetInputStream assetInputStreamOpenFileByPath = FileHelper.openFileByPath(fileA.getAbsolutePath());
            if (assetInputStreamOpenFileByPath == null) {
                gameEngine.runOnMainThread("Could not load, failed to open: " + FileHelper.getFileName(fileA.getAbsolutePath()), 1);
                return false;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(assetInputStreamOpenFileByPath);
            DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
            try {
                boolean zA = a(new GameInputStream(dataInputStream), z, false, false);
                dataInputStream.close();
                bufferedInputStream.close();
                assetInputStreamOpenFileByPath.close();
                return zA;
            } catch (Throwable th) {
                dataInputStream.close();
                bufferedInputStream.close();
                assetInputStreamOpenFileByPath.close();
                throw th;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void a(String str, GameOutputStream gameOutputStream) {
        File fileA = a(str, false);
        if (fileA == null) {
            throw new IOException("Failed to get game save: " + str);
        }
        gameOutputStream.writeStreamWithLength(fileA);
    }

    public synchronized boolean a(GameInputStream gameInputStream, boolean z, boolean z2, boolean z3) {
        GameObject effectEmitter;
        PlayerTeam playerTeamK;
        GameEngine gameEngine = GameEngine.getInstance();
        try {
            PerformanceProfiler performanceProfiler = gameEngine.performanceProfiler;
            if (this.b) {
                performanceProfiler.a(ProfilerSection.load_total);
            }
            ArrayList arrayList = null;
            if (z3) {
                arrayList = new ArrayList();
                Iterator it = gameEngine.gameUI.selectedUnitsList.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((BaseUnit) it.next()).objectId));
                }
            }
            try {
                try {
                    String utf = gameInputStream.readUTF();
                    if (!utf.equals("rustedWarfareSave")) {
                        GameEngine.getScaledValue("Map Load: Header is not correct:" + utf.substring(0, Math.min(utf.length(), 50)));
                        String str = "Failed to load save. (Could not find correct header)";
                        if (utf.equals("rustedWarfareReplay")) {
                            str = "Failed to load save. (This file appears to be a replay file, not a save file)";
                        }
                        GameEngine.getScaledValue(str);
                        gameEngine.runOnMainThread(str, 1);
                        return false;
                    }
                    gameInputStream.readInt();
                    int i = gameInputStream.readInt();
                    GameEngine.setKeyState("gameSaver", "Loading save from version: " + i);
                    gameInputStream.setProtocolVersion(i);
                    if (i > 96) {
                        gameEngine.runOnMainThread("Cannot load: This save was made with a newer game", 1);
                        return false;
                    }
                    if (i >= 5) {
                        gameInputStream.readBoolean();
                    }
                    if (i >= 23) {
                        performanceProfiler.a(ProfilerSection.load_compression);
                        gameInputStream.a("saveCompression", true);
                        performanceProfiler.b(ProfilerSection.load_compression);
                    }
                    if (i >= 54) {
                        gameInputStream.startBlockNamed("customUnitsBlock");
                        if (gameEngine.replayEngine.j() && !z3) {
                            GameEngine.logInfo("Loading mods from replay");
                            try {
                                CustomUnitConfig.loadAndValidateCustomUnits(gameInputStream);
                                CustomUnitConfigParser.d();
                            } catch (com.corrodinggames.rts.game.units.custom.bd e) {
                                GameEngine.logInfo("Replay load: Missing unit:" + e.getMessage() + " d:" + e.messageDetail);
                                gameEngine.getTeamColorShared(e.getMessage() + ", this is likely to cause the replay to desync (reverting to default units & mods)");
                                CustomUnitConfigParser.b(true);
                            }
                        }
                        gameInputStream.d("customUnitsBlock");
                    }
                    Integer numValueOf = null;
                    Integer numValueOf2 = null;
                    if (gameEngine.replayEngine.j() && z3) {
                        numValueOf = Integer.valueOf(gameEngine.currentTimeMillis);
                        numValueOf2 = Integer.valueOf(gameEngine.lastTimeMillis);
                    }
                    if (i >= 56) {
                        gameInputStream.startBlockNamed("gameSetup");
                        boolean z4 = gameInputStream.readBoolean();
                        boolean z5 = z4;
                        boolean z6 = false;
                        if (i >= 94) {
                            z6 = gameInputStream.readBoolean();
                            z5 = gameInputStream.readBoolean();
                        }
                        if ((gameEngine.replayEngine.j() || !gameEngine.networkEngine.B) && !z3 && z5) {
                            GameEngine.logInfo("Using game rules from save");
                            gameEngine.replayEngine.O = true;
                            gameEngine.networkEngine.a(gameInputStream);
                            numValueOf = Integer.valueOf(gameEngine.currentTimeMillis);
                            numValueOf2 = Integer.valueOf(gameEngine.lastTimeMillis);
                            if ((z4 || z6) && !gameEngine.networkEngine.F && !gameEngine.networkEngine.B && !gameEngine.replayEngine.j()) {
                                GameEngine.logInfo("Enabling use of singlePlayer rules from saved game.");
                                gameEngine.networkEngine.F = true;
                            }
                        }
                        gameInputStream.d("gameSetup");
                    }
                    gameEngine.touchPoints = null;
                    gameEngine.mouseDoubleClickTime = a(FileHelper.mapPath(gameInputStream.readUTF()));
                    boolean z7 = false;
                    if (i >= 72) {
                        z7 = gameInputStream.readBoolean();
                        if (z7) {
                            GameEngine.logInfo("Reading remote map stream");
                            gameEngine.touchPoints = gameInputStream.readNestedStream();
                        }
                    }
                    if (gameEngine.networkEngine.B && !gameEngine.networkEngine.isServer && z3 && gameEngine.networkEngine.aB != null && !z7) {
                        gameEngine.mouseDoubleClickTime = VariableScope.nullOrMissingString;
                        gameEngine.touchPoints = gameEngine.networkEngine.aB;
                    }
                    performanceProfiler.a(ProfilerSection.load_map);
                    if (z3) {
                        gameEngine.logErrorMessage(true, true, GameMode.normalSave);
                        if (GameEngine.isDesktopVersion()) {
                            gameEngine.pinchDistance = true;
                        }
                    } else {
                        gameEngine.logErrorWithThrowable(true, GameMode.normalSave);
                    }
                    if (!gameEngine.tileMap.isCursorActive) {
                        GameEngine.logInfo("Not loading save because map failed to load");
                        return false;
                    }
                    if (numValueOf != null) {
                        gameEngine.currentTimeMillis = numValueOf.intValue();
                    }
                    if (numValueOf2 != null) {
                        Integer.valueOf(gameEngine.lastTimeMillis);
                    }
                    synchronized (gameEngine) {
                        performanceProfiler.b(ProfilerSection.load_map);
                        gameEngine.lastTick = gameInputStream.readInt();
                        float f = gameInputStream.readFloat();
                        float f2 = gameInputStream.readFloat();
                        float f3 = gameInputStream.readFloat();
                        if (!z3) {
                            gameEngine.setPaintTeamColor(f, f2);
                            gameEngine.cameraEdgeScrollZone = f3;
                        }
                        if (i >= 18) {
                            gameEngine.effectEngine.a = gameInputStream.readInt();
                        }
                        gameInputStream.readInt();
                        if (i >= 19) {
                            gameInputStream.a("end of setup");
                        }
                        gameEngine.tileMap.readCursorSelectionBlockFromStream(gameInputStream);
                        if (i >= 86) {
                            boolean z8 = gameInputStream.readBoolean();
                            boolean z9 = gameInputStream.readBoolean();
                            boolean z10 = gameInputStream.readBoolean();
                            boolean z11 = gameInputStream.readBoolean();
                            if (!z && !z8) {
                                gameEngine.tileMap.fogEnabled = z9;
                                gameEngine.tileMap.fogPeriodicMaintenanceEnabled = z10;
                                gameEngine.tileMap.fogRenderActive = z11;
                            }
                        }
                        if (gameInputStream.readBoolean()) {
                            if (gameEngine.missionEngine == null) {
                                GameEngine.setKeyState("gameSaver", "making new mission engine on load, this shouldn't happen");
                                gameEngine.missionEngine = new MissionEngine();
                                gameEngine.missionEngine.a(false);
                            }
                            gameEngine.missionEngine.a(gameInputStream);
                        }
                        if (i >= 19) {
                            gameInputStream.a("start of teams");
                        }
                        GameEngine.setKeyState("gameSaver", "loading teams");
                        PlayerTeam[] playerTeamArr = new PlayerTeam[PlayerTeam.TEAM_ALLIES];
                        int i2 = -1;
                        if (i >= 36) {
                            i2 = gameInputStream.readInt();
                        }
                        int i3 = 8;
                        if (i >= 49) {
                            i3 = gameInputStream.readInt();
                            PlayerTeam.getResourceCost(i3, false);
                            for (int i4 = 0; i4 < PlayerTeam.TEAM_NEUTRAL; i4++) {
                                if (i4 >= i3 && !z && (playerTeamK = PlayerTeam.k(i4)) != null) {
                                    playerTeamK.updateTeamActiveStatus();
                                }
                            }
                        }
                        for (int i5 = 0; i5 < i3; i5++) {
                            PlayerTeam playerTeamK2 = PlayerTeam.k(i5);
                            boolean z12 = gameInputStream.readBoolean();
                            boolean z13 = false;
                            if (i >= 7) {
                                z13 = gameInputStream.readBoolean();
                            }
                            if (gameInputStream.readBoolean()) {
                                if (z12) {
                                    if (playerTeamK2 == null || !(playerTeamK2 instanceof AIController)) {
                                        if (z && !z3 && playerTeamK2 != null) {
                                            GameEngine.getScaledValue("Would replace team:" + i5 + " with AI, writing to dummy AI");
                                            playerTeamK2 = new AIController(i5, false);
                                            playerTeamArr[i5] = playerTeamK2;
                                        } else {
                                            if (z3) {
                                                GameEngine.getScaledValue("Adding new AI " + i5 + " on resync");
                                            }
                                            playerTeamK2 = new AIController(i5);
                                        }
                                    }
                                } else if (z13) {
                                    if (playerTeamK2 == null || !(playerTeamK2 instanceof AIPlayer)) {
                                        if (z) {
                                            GameEngine.getScaledValue("Replacing team:" + i5 + " with NetworkedPlayer");
                                        }
                                        playerTeamK2 = new AIPlayer(i5);
                                    }
                                } else if (playerTeamK2 == null || !(playerTeamK2 instanceof com.corrodinggames.rts.game.e)) {
                                    if (z) {
                                        GameEngine.getScaledValue("Replacing team:" + i5 + " with Player");
                                        if (playerTeamK2 != null) {
                                            playerTeamK2.c("Existing");
                                        }
                                    }
                                    playerTeamK2 = new com.corrodinggames.rts.game.e(i5);
                                }
                                Integer num = playerTeamK2.teamAIDifficultyOverride;
                                if (i >= 2) {
                                    playerTeamK2.getAlliedTeams(gameInputStream);
                                } else {
                                    playerTeamK2.getActiveTeams(gameInputStream);
                                }
                                if (!z3) {
                                    playerTeamK2.getTeamColorIdByName();
                                    if (z) {
                                        playerTeamK2.teamAIDifficultyOverride = num;
                                        playerTeamK2.c("networkLoad aiDifficultyOverride=" + num);
                                        gameEngine.networkEngine.a(playerTeamK2);
                                        gameEngine.networkEngine.getAIDifficultyString(playerTeamK2);
                                    }
                                    if (playerTeamK2 != null && playerTeamK2 != playerTeamK2) {
                                        playerTeamK2.c("Transfering team stats");
                                        playerTeamK2.credits = playerTeamK2.credits;
                                        playerTeamK2.getTeamColorEffect().a(playerTeamK2.getTeamColorEffect());
                                    }
                                }
                            } else if (z && !gameEngine.replayEngine.j()) {
                                GameEngine.getScaledValue("GameSaver: Would normally remove team:" + i5 + VariableScope.nullOrMissingString);
                                playerTeamArr[i5] = PlayerTeam.TEAM_NULL;
                            } else {
                                PlayerTeam playerTeamK3 = PlayerTeam.k(i5);
                                if (playerTeamK3 != null) {
                                    playerTeamK3.updateTeamActiveStatus();
                                }
                            }
                        }
                        boolean z14 = false;
                        gameEngine.networkEngine.aq();
                        if (gameEngine.replayEngine.j()) {
                            gameEngine.playerTeam = PlayerTeam.TEAM_ALL;
                        } else if (gameEngine.networkEngine.B) {
                            if (gameEngine.networkEngine.localPlayerTeam != null) {
                                int i6 = gameEngine.networkEngine.localPlayerTeam.teamId;
                                if (i6 != -3) {
                                    PlayerTeam playerTeamK4 = PlayerTeam.k(i6);
                                    if (playerTeamK4 == null) {
                                        throw new RuntimeException("GameSaver: Cannot relink player team: " + i6);
                                    }
                                    gameEngine.playerTeam = playerTeamK4;
                                }
                            }
                        } else if (i2 != -1 && i2 != -3) {
                            gameEngine.playerTeam = PlayerTeam.k(i2);
                        } else {
                            for (int i7 = 0; i7 < PlayerTeam.TEAM_NEUTRAL; i7++) {
                                if (PlayerTeam.k(i7) instanceof com.corrodinggames.rts.game.e) {
                                    gameEngine.playerTeam = PlayerTeam.k(i7);
                                }
                            }
                        }
                        Iterator it2 = GameObject.dK().iterator();
                        while (it2.hasNext()) {
                            ((GameObject) it2.next()).renderUnit();
                        }
                        if (gameEngine.isGamePausedOrMinimized()) {
                            Iterator it3 = GameObject.dK().iterator();
                            while (it3.hasNext()) {
                                GameObject gameObject = (GameObject) it3.next();
                                if (gameObject.objectId == 0) {
                                    if (gameObject instanceof BaseUnit) {
                                        GameEngine.logInfo("object: " + ((BaseUnit) gameObject).getUnitShortName());
                                    }
                                    throw new RuntimeException("GameLoad preload: Found object in list with id:0");
                                }
                            }
                        }
                        boolean z15 = false;
                        int i8 = gameInputStream.readInt();
                        for (int i9 = 0; i9 < i8; i9++) {
                            byte b = gameInputStream.readByte();
                            if (b == 1) {
                                UnitTypeEnum unitTypeEnum = (UnitTypeEnum) gameInputStream.readEnumOrdinalOrNull(UnitTypeEnum.class);
                                if (unitTypeEnum == UnitTypeEnum.editorOrBuilder) {
                                    if (gameEngine.replayEngine.j() || gameEngine.isGameStarted) {
                                        GameEngine.logInfo("Creating DebugEditorBuilder for replay");
                                        effectEmitter = new EditorOrBuilder(false);
                                        EditorOrBuilder editorOrBuilder = gameEngine.gameUI.getEditorOrBuilder();
                                        if (editorOrBuilder == null || editorOrBuilder.ej) {
                                            GameEngine.logInfo("Relinking editor");
                                            gameEngine.gameUI.drawTextInRect((EditorOrBuilder) effectEmitter);
                                        }
                                    } else {
                                        GameEngine.logInfo("Creating DebugEditorBuilder for load");
                                        effectEmitter = new EditorOrBuilder(false);
                                        z14 = true;
                                    }
                                } else {
                                    effectEmitter = unitTypeEnum.createUnitInstance();
                                }
                            } else if (b == 3) {
                                String utf2 = gameInputStream.readUTF();
                                CustomUnitConfig customUnitConfigN = CustomUnitConfig.n(utf2);
                                if (customUnitConfigN == null) {
                                    String str2 = "Could not find custom unit:" + utf2;
                                    GameEngine.logInfo(str2);
                                    if (!z15) {
                                        z15 = true;
                                        NetworkEngine.g(str2);
                                    }
                                    customUnitConfigN = CustomUnitConfig.instance;
                                    if (customUnitConfigN == null) {
                                        throw new RuntimeException("Could not find custom unit:" + utf2 + " and missingPlaceHolder is null");
                                    }
                                }
                                UnitType unitTypeC = CustomUnitConfig.c(customUnitConfigN);
                                if (unitTypeC != null) {
                                    if (unitTypeC instanceof CustomUnitConfig) {
                                        customUnitConfigN = (CustomUnitConfig) unitTypeC;
                                    } else {
                                        GameEngine.getScaledValue("replacement not a custom unit:" + unitTypeC.getUnitTypeDescriptionShort());
                                    }
                                }
                                effectEmitter = customUnitConfigN.createUnitInstance();
                            } else if (b == 2) {
                                byte b2 = gameInputStream.readByte();
                                if (b2 == 1) {
                                    effectEmitter = new ScorchMark();
                                } else if (b2 == 2) {
                                    effectEmitter = new Projectile(false);
                                } else if (b2 == 3) {
                                    effectEmitter = new EffectEmitter(gameEngine.effectManager);
                                } else {
                                    throw new IOException("Unhandled gameType on load:" + ((int) b2));
                                }
                            } else {
                                throw new IOException("Unhandled basic type on load:" + ((int) b));
                            }
                            effectEmitter.objectId = gameInputStream.readLong();
                            if (effectEmitter.objectId == 0) {
                                GameEngine.getScaledValue("GameSaver: Adding object with id==0");
                                if (effectEmitter instanceof BaseUnit) {
                                    GameEngine.getScaledValue(((BaseUnit) effectEmitter).getVelocityY());
                                }
                            }
                            GameObject.dL();
                        }
                        if (i >= 3) {
                            long j = gameInputStream.readLong();
                            if (j <= 0) {
                                GameEngine.setTeamChat("GameLoad: Trying to set next unit id <= 0: " + j);
                                j = 100000;
                            }
                            gameEngine.networkEngine.a(j);
                        } else {
                            gameEngine.networkEngine.a(100000L);
                        }
                        if (i >= 24) {
                            gameEngine.effectEngine.a(gameInputStream);
                        }
                        if (i >= 4) {
                            gameEngine.gameUI.a(gameInputStream, z3);
                        }
                        if (i >= 57) {
                            gameEngine.gameStatistics.a(gameInputStream, z3);
                        }
                        if (i >= 7) {
                            for (int i10 = 0; i10 < i3; i10++) {
                                PlayerTeam playerTeamK5 = PlayerTeam.k(i10);
                                if (playerTeamArr[i10] != null) {
                                    playerTeamK5 = playerTeamArr[i10];
                                    if (playerTeamK5 == PlayerTeam.TEAM_NULL) {
                                        playerTeamK5 = null;
                                    }
                                }
                                if (playerTeamK5 != null) {
                                    Integer num2 = playerTeamK5.teamAIDifficultyOverride;
                                    playerTeamK5.getActiveTeams(gameInputStream);
                                    if (!z3) {
                                        if (z) {
                                            playerTeamK5.teamAIDifficultyOverride = num2;
                                            playerTeamK5.c("networkLoad2 aiDifficultyOverride=" + num2);
                                        }
                                        gameEngine.networkEngine.a(playerTeamK5);
                                        gameEngine.networkEngine.getAIDifficultyString(playerTeamK5);
                                    }
                                }
                            }
                        } else if (i >= 2) {
                        }
                        if (i >= 10) {
                            gameInputStream.a("Pre-unit data");
                        }
                        performanceProfiler.a(ProfilerSection.load_units);
                        com.corrodinggames.rts.gameFramework.utility.o oVarDK = GameObject.dK();
                        GameEngine.setKeyState("gameSaver", "Loading unit data for " + oVarDK.size() + " objects.");
                        Iterator it4 = oVarDK.iterator();
                        while (it4.hasNext()) {
                            GameObject gameObject2 = (GameObject) it4.next();
                            gameObject2.readFromStream(gameInputStream);
                            if (i >= 10) {
                                gameInputStream.a("post unit: " + gameObject2.getClass().toString() + " with id:" + gameObject2.objectId);
                            }
                        }
                        GameEngine.setKeyState("gameSaver", "Loading unit data done.");
                        performanceProfiler.b(ProfilerSection.load_units);
                        if (z14) {
                            Iterator it5 = GameObject.dK().iterator();
                            while (it5.hasNext()) {
                                GameObject gameObject3 = (GameObject) it5.next();
                                if (gameObject3 instanceof BaseUnit) {
                                    BaseUnit baseUnit = (BaseUnit) gameObject3;
                                    if (!gameEngine.replayEngine.j() && !gameEngine.isGameStarted && baseUnit.r() == UnitTypeEnum.editorOrBuilder) {
                                        baseUnit.getUnitAICondition();
                                    }
                                }
                            }
                        }
                        if (i >= 23) {
                            gameInputStream.d("saveCompression");
                        }
                        if (i >= 19) {
                            gameInputStream.a("End of Save");
                            gameInputStream.readUTF();
                        }
                        GameEngine.setKeyState("gameSaver", "Checking for ID overlaps");
                        int i11 = 0;
                        if (1 != 0) {
                            GameObject[] gameObjectArrA = GameObject.fastGameObjectList.a();
                            int size = GameObject.fastGameObjectList.size();
                            for (int i12 = 0; i12 < size; i12++) {
                                GameObject gameObject4 = gameObjectArrA[i12];
                                if (gameObject4.objectId == 0) {
                                    GameEngine.getScaledValue("GameSaver: Fixing object with zero id.");
                                    gameObject4.objectId = gameEngine.networkEngine.y();
                                }
                                for (int i13 = i12 + 1; i13 < size; i13++) {
                                    GameObject gameObject5 = gameObjectArrA[i13];
                                    if (gameObject4 != gameObject5 && gameObject4.objectId == gameObject5.objectId) {
                                        i11++;
                                        gameObject5.objectId = gameEngine.networkEngine.y();
                                    }
                                }
                            }
                        }
                        GameEngine.setKeyState("gameSaver", "clearing out dead units.");
                        GameEngine.logInfo("Unit.fastLiveUnitList before:" + BaseUnit.bE.size());
                        Iterator it6 = BaseUnit.bE.iterator();
                        while (it6.hasNext()) {
                            if (((BaseUnit) it6.next()).isDestroyed) {
                                it6.remove();
                            }
                        }
                        GameEngine.logInfo("Unit.fastLiveUnitList after:" + BaseUnit.bE.size());
                        if (i11 > 0) {
                            if (i <= 2) {
                                gameEngine.runOnMainThread("Warning: " + i11 + " errors were found in this save, this is due to a bug in the old version", 1);
                            } else {
                                gameEngine.runOnMainThread("Warning: " + i11 + " errors were found in this save", 1);
                            }
                        }
                        GameEngine.setKeyState("gameSaver", "Fixing map cost.");
                        gameEngine.pathfindingEngine.a((UnitEntity) null);
                        gameEngine.pathfindingEngine.b();
                        GameEngine.setKeyState("gameSaver", "Fixing map cost done.");
                        PlayerTeam.updateTeamVictoryStatus();
                        for (int i14 = 0; i14 < PlayerTeam.TEAM_NEUTRAL; i14++) {
                            PlayerTeam playerTeamK6 = PlayerTeam.k(i14);
                            if (playerTeamK6 != null) {
                                playerTeamK6.d(false);
                            }
                        }
                        PlayerTeam.getTeamStatistics();
                        GameEngine.setKeyState("gameSaver", "Rebuilt unit caches");
                        PlayerTeam.updateTeamVictoryStatus();
                        PlayerTeam.staticUpdateTeamColors();
                        PlayerTeam.TEAM_ALL.d(false);
                        PlayerTeam.TEAM_UNKNOWN.d(false);
                        for (int i15 = 0; i15 < PlayerTeam.TEAM_NEUTRAL; i15++) {
                            PlayerTeam playerTeamK7 = PlayerTeam.k(i15);
                            if (playerTeamK7 != null && (playerTeamK7 instanceof AIController)) {
                                ((AIController) playerTeamK7).checkZoneIntegrity();
                            }
                        }
                        if (arrayList != null) {
                            gameEngine.gameUI.clearSelection();
                            Iterator it7 = arrayList.iterator();
                            while (it7.hasNext()) {
                                BaseUnit baseUnitA = GameObject.a(((Long) it7.next()).longValue(), true);
                                if (baseUnitA != null) {
                                    gameEngine.gameUI.addToSelection(baseUnitA);
                                }
                            }
                        }
                        if (gameEngine.isGamePausedOrMinimized()) {
                            Iterator it8 = GameObject.dK().iterator();
                            while (it8.hasNext()) {
                                GameObject gameObject6 = (GameObject) it8.next();
                                if (gameObject6.objectId == 0) {
                                    if (gameObject6 instanceof BaseUnit) {
                                        GameEngine.logInfo("object: " + ((BaseUnit) gameObject6).getUnitShortName());
                                    }
                                    throw new RuntimeException("GameLoad postload: Found object in list with id:0");
                                }
                            }
                        }
                        GameEngine.logInfo("--- Save file load complete ---");
                        GameEngine.logInfo("GameObject.fastGameObjectList:" + GameObject.fastGameObjectList.size());
                        GameEngine.logInfo("Unit.fastLiveUnitList:" + BaseUnit.bE.size());
                        if (!z3) {
                            gameEngine.replayEngine.a(z3);
                        }
                        if (this.b) {
                            performanceProfiler.b(ProfilerSection.load_total);
                            performanceProfiler.a(true, true);
                        }
                    }
                    return true;
                } catch (EOFException e2) {
                    e2.printStackTrace();
                    GameEngine.getScaledValue("Failed to load save. (End of file trying to read header)");
                    gameEngine.runOnMainThread("Failed to load save. (End of file trying to read header)", 1);
                    return false;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                String str3 = "Failed to load save. (Failed to read header: " + e3.getMessage() + ")";
                GameEngine.getScaledValue(str3);
                gameEngine.runOnMainThread(str3, 1);
                return false;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
            GameEngine.logInfo("Save load error, clearing all units");
            Iterator it9 = GameObject.dK().iterator();
            while (it9.hasNext()) {
                GameObject gameObject7 = (GameObject) it9.next();
                if (gameObject7.objectId == 0) {
                    gameObject7.objectId = gameEngine.networkEngine.y();
                }
                gameObject7.renderUnit();
            }
            throw new RuntimeException(e4);
        }
    }

    public boolean b(String str) {
        GameEngine.logInfo("Deleting: " + str);
        String strMapPath = FileHelper.mapPath(str);
        if (strMapPath.contains("\\") || strMapPath.contains("/")) {
            GameEngine.logInfo("Cannot get save with path: " + str);
            return false;
        }
        File fileA = a(str, true);
        boolean zDeleteDirectory = FileHelper.deleteDirectory(fileA);
        FileHelper.deleteDirectory(a(str + ".map", true));
        if (!zDeleteDirectory) {
            GameEngine.logInfo("Failed to delete: " + fileA.getAbsolutePath());
            GameEngine.getInstance().getTeamColorShared("Failed to delete: " + fileA.getAbsolutePath());
            return true;
        }
        return true;
    }

    public void a(boolean z) {
        GameEngine.getInstance();
        if (!z) {
            this.c = -9999;
            this.d = -9999;
        }
    }

    public boolean a() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!gameEngine.settingsEngine.autosaving || GameEngine.isDebugVersion() || !gameEngine.loadNewGame || gameEngine.reloadMap || gameEngine.replayEngine.j() || gameEngine.isNetworkGameActive()) {
            return false;
        }
        return true;
    }

    public void b() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!a()) {
            return;
        }
        if (this.d == -9999) {
            this.c = gameEngine.lastTick;
            this.d = gameEngine.lastTick;
        }
        if (this.d + 300000 < gameEngine.lastTick) {
            this.d = gameEngine.lastTick;
            long jA = PerformanceProfiler.a();
            c();
            GameEngine.logInfo("Autosaved (" + PerformanceProfiler.a(PerformanceProfiler.a(jA)) + ")");
        }
    }

    public void c() {
        b("autosave", true);
    }
}
