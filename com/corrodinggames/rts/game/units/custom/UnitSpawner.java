package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.custom.bp */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bp.class */
public class UnitSpawner {

    /* renamed from: a */
    com.corrodinggames.rts.gameFramework.utility.m spawnQueue;

    public static UnitSpawner a(String str, String str2, String str3) {
        return b(null, str, str2, str3, false);
    }

    public static UnitSpawner a(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2) {
        return a(customUnitConfig, iniFile.getString(str, str2, (String) null), str, str2, false);
    }

    public static UnitSpawner b(CustomUnitConfig customUnitConfig, IniFile iniFile, String str, String str2) {
        return a(customUnitConfig, iniFile.getString(str, str2, (String) null), str, str2, true);
    }

    public static UnitSpawner a(CustomUnitConfig customUnitConfig, String str, String str2, String str3, boolean z) {
        if (customUnitConfig == null) {
            throw new RuntimeException("meta==null");
        }
        return b(customUnitConfig, str, str2, str3, z);
    }

    public static UnitSpawner b(CustomUnitConfig customUnitConfig, String str, String str2, String str3, boolean z) throws bo, NumberFormatException {
        int iA;
        UnitSpawner unitSpawner = new UnitSpawner();
        if (str == null || VariableScope.nullOrMissingString.equals(str) || "NONE".equalsIgnoreCase(str)) {
            return unitSpawner;
        }
        Iterator it = com.corrodinggames.rts.gameFramework.utility.al.a(str, ",", false).iterator();
        while (it.hasNext()) {
            String strTrim = ((String) it.next()).trim();
            if (!VariableScope.nullOrMissingString.equals(strTrim)) {
                String strTrim2 = null;
                if (strTrim.contains("(") && strTrim.contains(")")) {
                    String[] strArrB = com.corrodinggames.rts.gameFramework.utility.al.b(strTrim, "(");
                    if (strArrB == null) {
                        throw new bo("[" + str2 + "]" + str3 + " UnitList: Unexpected format for '" + strTrim + "' of " + str);
                    }
                    strTrim = strArrB[0];
                    strTrim2 = strArrB[1].trim();
                }
                String[] strArrSplit = strTrim.split("\\*");
                String str4 = strArrSplit[0];
                int i = 1;
                if (strArrSplit.length >= 2) {
                    i = Integer.parseInt(strArrSplit[1]);
                }
                UnitTypeReference unitTypeReference = new UnitTypeReference();
                unitTypeReference.configKey = str3;
                unitTypeReference.sectionName = str2;
                unitTypeReference.unitTypeName = str4;
                if (customUnitConfig != null) {
                    customUnitConfig.p.add(unitTypeReference);
                } else {
                    unitTypeReference.a();
                }
                SpawnConfig spawnConfig = new SpawnConfig(unitTypeReference);
                if (unitSpawner.spawnQueue == null) {
                    unitSpawner.spawnQueue = new com.corrodinggames.rts.gameFramework.utility.m();
                }
                spawnConfig.spawnCount = i;
                if (strTrim2 != null) {
                    if (!strTrim2.endsWith(")")) {
                        throw new bo("[" + str2 + "]" + str3 + " UnitList: Expected ')' in '" + strTrim + "' of " + str);
                    }
                    Iterator it2 = com.corrodinggames.rts.gameFramework.utility.al.a(strTrim2.substring(0, strTrim2.length() - 1), ",", false, false).iterator();
                    while (it2.hasNext()) {
                        String str5 = (String) it2.next();
                        if (!str5.trim().equals(VariableScope.nullOrMissingString)) {
                            String[] strArrB2 = com.corrodinggames.rts.gameFramework.utility.al.b(str5, "=");
                            if (strArrB2 == null) {
                                throw new RuntimeException("[" + str2 + "]" + str3 + " UnitList: Unexpected key format for '" + strTrim + "' of " + str);
                            }
                            String strTrim3 = strArrB2[0].trim();
                            String strTrim4 = strArrB2[1].trim();
                            if (strTrim3.equalsIgnoreCase("neutralTeam")) {
                                spawnConfig.neutralTeam = IniFile.g(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("setToTeamOfLastAttacker")) {
                                spawnConfig.setToTeamOfLastAttacker = IniFile.g(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("aggressiveTeam")) {
                                spawnConfig.aggressiveTeam = IniFile.g(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("spawnChance")) {
                                spawnConfig.spawnChance = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("maxSpawnLimit")) {
                                spawnConfig.maxSpawnLimit = IniFile.i(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("techLevel")) {
                                spawnConfig.techLevel = IniFile.i(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("gridAlign")) {
                                spawnConfig.gridAlign = IniFile.g(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("skipIfOverlapping")) {
                                spawnConfig.skipIfOverlapping = IniFile.g(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("falling")) {
                                spawnConfig.falling = IniFile.g(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("transportedUnitsToTransfer")) {
                                spawnConfig.transportedUnitsToTransfer = (short) IniFile.i(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("alwaysStartDirAtZero")) {
                                spawnConfig.alwaysStartDirAtZero = IniFile.g(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("alwayStartDirAtZero")) {
                                spawnConfig.alwaysStartDirAtZero = IniFile.g(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetX")) {
                                spawnConfig.offsetX = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetY")) {
                                spawnConfig.offsetY = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetRandomXY")) {
                                float fH = IniFile.h(str2, str3, strTrim4);
                                spawnConfig.offsetRandomX = fH;
                                spawnConfig.offsetRandomY = fH;
                            } else if (strTrim3.equalsIgnoreCase("offsetRandomX")) {
                                spawnConfig.offsetRandomX = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetRandomY")) {
                                spawnConfig.offsetRandomY = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetHeight")) {
                                spawnConfig.offsetHeight = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetRandomDir")) {
                                spawnConfig.offsetRandomDir = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("offsetDir")) {
                                spawnConfig.offsetDir = IniFile.h(str2, str3, strTrim4);
                            } else if (strTrim3.equalsIgnoreCase("addResources")) {
                                if (customUnitConfig == null) {
                                    throw new bo("[" + str2 + "]" + str3 + " addResources not supported from here");
                                }
                                try {
                                    spawnConfig.addResources = com.corrodinggames.rts.game.units.custom.d.b.b(customUnitConfig, strTrim4);
                                } catch (bo e) {
                                    e.printStackTrace();
                                    throw new bo("[" + str2 + "]" + str3 + " addResources:" + e.getMessage());
                                }
                            } else if (strTrim3.equalsIgnoreCase("spawnSource")) {
                                spawnConfig.spawnSource = IniFile.getLogicBooleanBlock(strTrim4, customUnitConfig, str2, str3, (LogicBoolean) null);
                            } else if (strTrim3.equalsIgnoreCase("copyWaypointsFrom")) {
                                spawnConfig.copyWaypointsFrom = IniFile.getLogicBooleanBlock(strTrim4, customUnitConfig, str2, str3, (LogicBoolean) null);
                            } else {
                                throw new bo("[" + str2 + "]" + str3 + " UnitList: Unknown parameter '" + strTrim3 + "' for '" + strTrim + "' of " + str);
                            }
                        }
                    }
                    if (spawnConfig.setToTeamOfLastAttacker && spawnConfig.neutralTeam) {
                        throw new bo("[" + str2 + "]" + str3 + " Cannot set setToTeamOfLastAttacker and neutralTeam at same time in " + str);
                    }
                    if (spawnConfig.aggressiveTeam && spawnConfig.neutralTeam) {
                        throw new bo("[" + str2 + "]" + str3 + " Cannot set aggressiveTeam and neutralTeam at same time in " + str);
                    }
                    if (spawnConfig.aggressiveTeam && spawnConfig.setToTeamOfLastAttacker) {
                        throw new bo("[" + str2 + "]" + str3 + " Cannot set aggressiveTeam and setToTeamOfLastAttacker at same time in " + str);
                    }
                }
                unitSpawner.spawnQueue.add(spawnConfig);
            }
        }
        if (z && (iA = unitSpawner.a()) > 1) {
            throw new bo("[" + str2 + "]" + str3 + " Too many units: " + iA + ", only single unit is allowed here");
        }
        return unitSpawner;
    }

    public int a() {
        if (this.spawnQueue == null || this.spawnQueue.size() == 0) {
            return 0;
        }
        int i = 0;
        Iterator it = this.spawnQueue.iterator();
        while (it.hasNext()) {
            i += ((SpawnConfig) it.next()).spawnCount;
        }
        return i;
    }

    public boolean b() {
        if (this.spawnQueue == null || this.spawnQueue.size() == 0) {
            return true;
        }
        return false;
    }

    public void a(com.corrodinggames.rts.gameFramework.utility.m mVar, PlayerTeam playerTeam, BaseUnit baseUnit, boolean z) {
        a(0.0f, 0.0f, 0.0f, 0.0f, playerTeam, false, baseUnit, mVar, z);
    }

    public void a(float f, float f2, float f3, float f4, PlayerTeam playerTeam, boolean z, BaseUnit baseUnit) {
        a(f, f2, f3, f4, playerTeam, z, baseUnit, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x063d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0272  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(float r9, float r10, float r11, float r12, com.corrodinggames.rts.game.PlayerTeam r13, boolean r14, com.corrodinggames.rts.game.units.BaseUnit r15, com.corrodinggames.rts.gameFramework.utility.m r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 1607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.game.units.custom.UnitSpawner.a(float, float, float, float, com.corrodinggames.rts.game.n, boolean, com.corrodinggames.rts.game.units.am, com.corrodinggames.rts.gameFramework.utility.m, boolean):void");
    }

    @Deprecated
    public static UnitSpawner a(GameInputStream gameInputStream, boolean z) throws IOException {
        int i = gameInputStream.readInt();
        if (z && i == 0) {
            return null;
        }
        UnitSpawner unitSpawner = new UnitSpawner();
        for (int i2 = 0; i2 < i; i2++) {
            SpawnConfig spawnConfig = new SpawnConfig(null);
            UnitType unitTypeQ = gameInputStream.q();
            if (unitTypeQ != null) {
                if (unitSpawner.spawnQueue == null) {
                    unitSpawner.spawnQueue = new com.corrodinggames.rts.gameFramework.utility.m();
                }
                spawnConfig.unitType = CustomUnitConfig.a(unitTypeQ);
            }
            if (gameInputStream.getProtocolVersion() >= 75 && gameInputStream.readBoolean()) {
                spawnConfig.spawnCount = gameInputStream.readInt();
                spawnConfig.neutralTeam = gameInputStream.readBoolean();
                spawnConfig.setToTeamOfLastAttacker = gameInputStream.readBoolean();
                if (gameInputStream.getProtocolVersion() >= 76) {
                    spawnConfig.spawnChance = gameInputStream.readFloat();
                }
            }
            if (unitTypeQ != null) {
                unitSpawner.spawnQueue.add(spawnConfig);
            }
        }
        return unitSpawner;
    }
}
