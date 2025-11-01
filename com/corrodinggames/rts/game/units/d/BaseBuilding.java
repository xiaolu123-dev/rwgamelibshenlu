package com.corrodinggames.rts.game.units.d;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.map.MapTile;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.UnitSize;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.custom.be;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.d.BuildPreview;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.game.units.d.d */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/d.class */
public abstract class BaseBuilding extends UnitEntity {

    /* renamed from: m */
    Texture overlayTexture;

    /* renamed from: n */
    public Rect buildingTargetRect;

    /* renamed from: o */
    public Rect buildingVelocityRect;

    /* renamed from: p */
    public static Texture buildingIconTexture = null;

    /* renamed from: q */
    public static Texture[] teamColoredIconTextures = new Texture[10];

    /* renamed from: r */
    int buildingAnimationState;

    /* renamed from: s */
    int currentAnimationFrame;

    /* renamed from: ds */
    public boolean isBuildingActive() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject, com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeInt(this.buildingAnimationState);
        super.writeToOutputStream(gameOutputStream);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.PositionedObject, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: a */
    public void readFromStream(GameInputStream gameInputStream) {
        if (gameInputStream.getProtocolVersion() >= 15) {
            setBuildingAnimationState(gameInputStream.readInt());
        }
        super.readFromStream(gameInputStream);
    }

    /* renamed from: a */
    public static boolean canBuildingBePlacedAt(UnitType unitType, float f, float f2, PlayerTeam playerTeam) {
        GameEngine gameEngine = GameEngine.getInstance();
        UnitEntity unitEntity = (UnitEntity) BaseUnit.findTurretPosition(unitType);
        gameEngine.tileMap.exportTmxToFile(f, f2);
        unitEntity.posX = gameEngine.tileMap.cursorTileX + unitEntity.getUnitAIState();
        unitEntity.posY = gameEngine.tileMap.cursorTileY + unitEntity.getUnitAIState();
        unitEntity.setUnitTeam(playerTeam);
        return unitEntity.canBePlacedAt((PlayerTeam) null);
    }

    /* renamed from: R */
    public void setBuildingAnimationState(int i) {
        this.buildingAnimationState = i;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: d */
    public Texture getHeavyTankTurretTexture(int i) {
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: v */
    public Texture getAirUnitIconTexture() {
        if (this.team.teamId == -1) {
            return null;
        }
        return teamColoredIconTextures[this.team.getTeamColorIndex()];
    }

    public static void dt() {
        buildingIconTexture = GameEngine.getInstance().graphicsEngine2.a(R.drawable.unit_icon_building);
        teamColoredIconTextures = PlayerTeam.getUnitCountByType(buildingIconTexture);
    }

    public BaseBuilding(boolean z) {
        super(z);
        this.buildingTargetRect = new Rect();
        this.buildingVelocityRect = new Rect();
        this.buildingAnimationState = 1;
        this.currentAnimationFrame = 0;
        this.rotationSpeed = -90.0f;
        this.isAttacking = false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: f_ */
    public void updateBuildingLogic() {
        this.isAttacking = false;
    }

    /* renamed from: L */
    public boolean onDeath() {
        a(UnitSize.large);
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: e */
    public boolean destroyAirUnit() {
        GameEngine.getInstance().pathfindingEngine.a(this);
        if (this.deceleration < 1.0f) {
            a(UnitSize.verysmall);
            return false;
        }
        this.currentAnimationFrame = 0;
        return onDeath();
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cd */
    public Rect getBuildingVelocityRect() {
        return this.buildingVelocityRect;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: cc */
    public Rect getBuildingTargetRect() {
        return this.buildingTargetRect;
    }

    public static boolean a(UnitEntity unitEntity, UnitType unitType, UnitMovementType unitMovementType, int i, int i2, int i3) {
        GameEngine gameEngine = GameEngine.getInstance();
        TileMap tileMap = gameEngine.tileMap;
        if (!tileMap.isInBounds(i, i2)) {
            return false;
        }
        boolean z = false;
        if (tileMap.fogEnabled && gameEngine.playerTeam.fogOfWarData != null) {
            if (!tileMap.fogRenderActive && gameEngine.playerTeam.fogOfWarData[i][i2] == 10) {
                return false;
            }
            z = gameEngine.playerTeam.fogOfWarData[i][i2] >= 5;
        }
        if (a(unitEntity, unitType, unitMovementType, i, i2, z)) {
            if (unitType.isLocked()) {
                MapTile pathingOverrideTileAt = tileMap.getPathingOverrideTileAt(i, i2);
                if (pathingOverrideTileAt != null && pathingOverrideTileAt.isResourcePool) {
                    return true;
                }
                return false;
            }
            if (BuildPreview.isTileOverBlueprint(gameEngine.playerTeam, i, i2, i3)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean a(UnitEntity unitEntity, UnitType unitType, UnitMovementType unitMovementType, int i, int i2, boolean z) {
        return a(unitEntity, unitType, unitMovementType, i, i2, z, null) == null;
    }

    public static String a(UnitEntity unitEntity, UnitType unitType, UnitMovementType unitMovementType, int i, int i2, boolean z, PlayerTeam playerTeam) {
        String strA;
        GameEngine gameEngine = GameEngine.getInstance();
        if (!gameEngine.tileMap.isInBounds(i, i2)) {
            return "{0}";
        }
        be customUnitMetadata = unitType.getCustomUnitMetadata();
        if (customUnitMetadata != null && (strA = customUnitMetadata.a(unitEntity, i, i2)) != null) {
            return strA;
        }
        if (unitType == UnitTypeEnum.seaFactory || unitMovementType == UnitMovementType.WATER) {
            if (!gameEngine.pathfindingEngine.a(gameEngine.pathfindingEngine.A, i, i2)) {
                return null;
            }
            return "{3}";
        }
        MapTile pathingOverrideTileAt = gameEngine.tileMap.getPathingOverrideTileAt(i, i2);
        if (pathingOverrideTileAt != null && pathingOverrideTileAt.isResourcePool) {
            if (unitType.isLocked()) {
                return null;
            }
            return "{0}";
        }
        if (unitMovementType == UnitMovementType.AIR) {
            return null;
        }
        if (unitMovementType == UnitMovementType.HOVER) {
            if (!gameEngine.pathfindingEngine.a(gameEngine.pathfindingEngine.C, i, i2)) {
                return null;
            }
            return "{0}";
        }
        if (unitMovementType == UnitMovementType.OVER_CLIFF) {
            if (!gameEngine.pathfindingEngine.a(gameEngine.pathfindingEngine.D, i, i2)) {
                return null;
            }
            return "{0}";
        }
        if (unitMovementType == UnitMovementType.OVER_CLIFF_WATER) {
            if (!gameEngine.pathfindingEngine.a(gameEngine.pathfindingEngine.E, i, i2)) {
                return null;
            }
            return "{0}";
        }
        if (gameEngine.pathfindingEngine.a(gameEngine.pathfindingEngine.z, i, i2, z)) {
            boolean z2 = false;
            if (playerTeam != null && !gameEngine.tileMap.isTileVisibleForTeam(i, i2, playerTeam)) {
                z2 = true;
            }
            if (!z2) {
                return "{0}";
            }
            return null;
        }
        return null;
    }

    public static BaseUnit b(int i, int i2) {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.tileMap.setCursorTileIndexFromTileIndex(i, i2);
        float f = gameEngine.tileMap.cursorTileX + gameEngine.tileMap.halfTileWorldSizeX;
        float f2 = gameEngine.tileMap.cursorTileY + gameEngine.tileMap.halfTileWorldSizeY;
        Iterator it = gameEngine.unitSpatialIndex.b(f, f2, 0.0f).iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit.isBuildingLocked() && !baseUnit.isDestroyed && baseUnit.checkAttackCooldown(f, f2, 0.0f)) {
                return baseUnit;
            }
        }
        return null;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: a */
    public void setFactoryLevel(int i) {
    }

    public static BaseUnit g(UnitType unitType) {
        if (unitType == null) {
            throw new RuntimeException("type is null");
        }
        return unitType.createUnitInstance();
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: I */
    public boolean isBuildingTransportFull() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: h */
    public UnitMovementType getAirUnitMovementType() {
        return UnitMovementType.NONE;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: i */
    public boolean isBuildingSelectable() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: Q */
    public boolean hasBuildingAttackRange() {
        return false;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: z */
    public float getBuildingHealthBarSize() {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: A */
    public float getBuildingEffectVolume() {
        return 0.0f;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity
    /* renamed from: b_ */
    public boolean isBuildingConstructionComplete() {
        return false;
    }

    /* renamed from: f */
    public Paint getBuildingPaint() {
        int iA;
        GameEngine gameEngine = GameEngine.getInstance();
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (this.deceleration < 1.0f) {
            iA = Color.a((int) (40.0f + (this.deceleration * 200.0f)), 140, 255, 140);
            porterDuffColorFilter = overlayFilterLightGreen;
        } else {
            iA = Color.a(255, 255, 255, 255);
        }
        if (this.isUnitParalyzed) {
            if (this.isUnitDisabled) {
                iA = Color.a(200, 20, 255, 20);
                porterDuffColorFilter = overlayFilterGreen;
            }
            if (this.isUnitCapturable) {
                iA = Color.a(200, 255, 20, 20);
                porterDuffColorFilter = overlayFilterRed;
            }
            if (this.isUnitInvulnerable) {
                iA = Color.a(70, 70, 70, 245);
                porterDuffColorFilter = overlayFilterBlue;
                if (this.isUnitCapturable) {
                    iA = Color.a(70, 255, 20, 20);
                    porterDuffColorFilter = overlayFilterRed;
                }
            }
            if (this.isUnitUntargetable) {
                iA = Color.a(150, 100, 100, 100);
            }
        }
        boolean z = gameEngine.settingsEngine.isRenderAntiAliasEnabled;
        if (!dk()) {
            z = false;
            if (gameEngine.cameraDragStartY < 1.0f) {
                z = true;
            }
        }
        if (this.isUnitStunned) {
            z = UnitTypeEnum.ag;
        }
        return a(iA, porterDuffColorFilter, z);
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    /* renamed from: c */
    public boolean drawUnit(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        int i = this.currentAnimationFrame * this.es;
        RectF rectFCF = getUnitBounds();
        dv.a(i, 0, i + this.es, 0 + this.et);
        gameEngine.graphicsEngine2.a(this.baseTexture, dv, rectFCF, getBuildingPaint());
        return true;
    }

    @Override // com.corrodinggames.rts.game.units.UnitEntity, com.corrodinggames.rts.game.units.BaseUnit, com.corrodinggames.rts.gameFramework.GameObject
    public void d(float f) {
        super.d(f);
        if (this.overlayTexture == null) {
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        if (isBuildingActive()) {
            gameEngine.graphicsEngine2.b(this.overlayTexture, (this.posX - ((int) (this.overlayTexture.t + 0.1f))) - gameEngine.mapHeight, (this.posY - ((int) (this.overlayTexture.u + 0.1f))) - gameEngine.worldWidth, getBuildingPaint());
            return;
        }
        RectF rectFCF = getUnitBounds();
        dv.a(0, 0, 0 + this.es, 0 + this.et);
        gameEngine.graphicsEngine2.a(this.overlayTexture, dv, rectFCF, getBuildingPaint());
    }

    @Override // com.corrodinggames.rts.game.units.BaseUnit
    /* renamed from: bI */
    public boolean isBuildingLocked() {
        return true;
    }
}
