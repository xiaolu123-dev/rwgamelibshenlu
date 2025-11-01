package com.corrodinggames.rts.game.units.custom;

import com.corrodinggames.rts.game.units.custom.logicBooleans.LogicBoolean;

/* renamed from: com.corrodinggames.rts.game.units.custom.bq */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bq.class */
public class SpawnConfig {

    /* renamed from: a */
    UnitTypeReference unitType;

    /* renamed from: b */
    LogicBoolean spawnSource;

    /* renamed from: c */
    LogicBoolean copyWaypointsFrom;

    /* renamed from: e */
    boolean neutralTeam;

    /* renamed from: f */
    boolean aggressiveTeam;

    /* renamed from: g */
    boolean setToTeamOfLastAttacker;

    /* renamed from: k */
    boolean skipIfOverlapping;

    /* renamed from: l */
    boolean falling;

    /* renamed from: n */
    boolean alwaysStartDirAtZero;

    /* renamed from: s */
    float offsetRandomX;

    /* renamed from: t */
    float offsetRandomY;

    /* renamed from: u */
    float offsetRandomDir;

    /* renamed from: v */
    com.corrodinggames.rts.game.units.custom.d.b addResources;

    /* renamed from: w */
    short transportedUnitsToTransfer;

    /* renamed from: d */
    int spawnCount = 1;

    /* renamed from: h */
    float spawnChance = 1.0f;

    /* renamed from: i */
    int maxSpawnLimit = Integer.MAX_VALUE;

    /* renamed from: j */
    boolean gridAlign = false;

    /* renamed from: m */
    int techLevel = -1;

    /* renamed from: o */
    float offsetX = 0.0f;

    /* renamed from: p */
    float offsetY = 0.0f;

    /* renamed from: q */
    float offsetHeight = 0.0f;

    /* renamed from: r */
    float offsetDir = 0.0f;

    public SpawnConfig(UnitTypeReference unitTypeReference) {
        this.unitType = unitTypeReference;
    }
}
