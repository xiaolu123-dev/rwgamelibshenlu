package com.corrodinggames.rts.gameFramework.utility;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.map.MapTile;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitMovementType;
import com.corrodinggames.rts.game.units.b.AirUnit;
import com.corrodinggames.rts.game.units.h.WaterUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.k.PathEngine;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/utility/y.class */
public final class y {
    static final Paint a = new Paint();
    static final RectF b = new RectF();
    static ArrayList c = new ArrayList();
    static final Rect d;
    static final RectF e;
    static Paint f;
    static z[] g;
    static boolean h;

    static {
        a.a(205, 255, 0, 0);
        a.a(Paint.Style.STROKE);
        d = new Rect();
        e = new RectF();
        f = new Paint();
        g = new z[30];
        h = false;
    }

    public static void a(BaseUnit baseUnit, float f2) {
        a(baseUnit, f2, false, false);
    }

    public static void a(BaseUnit baseUnit, float f2, boolean z) {
        a(baseUnit, f2, z, false);
    }

    public static boolean a(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (baseUnit.isSelected && gameEngine.gameUI.getSelectedUnitCount() == 1 && !gameEngine.gameUI.interfaceRenderer.isSelecting) {
            return true;
        }
        return false;
    }

    public static void a(BaseUnit baseUnit, float f2, boolean z, boolean z2) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (a(baseUnit) || z) {
            float f3 = baseUnit.posX - gameEngine.mapHeight;
            float f4 = baseUnit.posY - gameEngine.worldWidth;
            Paint paint = BaseUnit.dg;
            if (z2) {
                paint = BaseUnit.dh;
            }
            gameEngine.graphicsEngine2.a(f3, f4, f2, paint);
        }
    }

    public static void a(BaseUnit baseUnit, float f2, int i, int i2, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        if ((baseUnit.isSelected && gameEngine.gameUI.getSelectedUnitCount() < 10) || z) {
            float f3 = baseUnit.posX - gameEngine.mapHeight;
            float f4 = baseUnit.posY - gameEngine.worldWidth;
            Paint paint = BaseUnit.dk;
            paint.b(i);
            paint.a(i2);
            gameEngine.graphicsEngine2.a(f3, f4, f2, paint);
        }
    }

    public static void b(BaseUnit baseUnit, float f2, boolean z) {
        a(baseUnit, f2, z, BaseUnit.di);
    }

    public static void a(BaseUnit baseUnit, float f2, boolean z, Paint paint) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (a(baseUnit) || z) {
            gameEngine.graphicsEngine2.a(baseUnit.posX - gameEngine.mapHeight, baseUnit.posY - gameEngine.worldWidth, f2, paint);
        }
    }

    public static void a(Texture texture, float f2, float f3, float f4, float f5, float f6, Paint paint, int i, int i2, int i3) {
        GameEngine gameEngine = GameEngine.getInstance();
        int i4 = 0 + (i3 * i);
        d.a(i4, 0, i4 + i, 0 + i2);
        float f7 = f6 * 0.5f;
        float f8 = f3 - f4;
        float f9 = i * f7;
        float f10 = i2 * f7;
        e.a(f2 - f9, f8 - f10, f2 + f9, f8 + f10);
        GraphicsEngine graphicsEngine = gameEngine.graphicsEngine2;
        graphicsEngine.k();
        graphicsEngine.a(f5 + 90.0f, f2, f8);
        if (f6 != 1.0f) {
            graphicsEngine.a(f6, f6, f2, f8);
        }
        graphicsEngine.a(texture, d, e, paint);
        graphicsEngine.l();
    }

    public static boolean a(BaseUnit baseUnit, boolean z, boolean z2) {
        if (baseUnit.getUnitAIPathfindCost() && z2) {
            return false;
        }
        if ((z && ((baseUnit instanceof AirUnit) || (baseUnit instanceof WaterUnit))) || baseUnit.isBuildingLocked()) {
            return false;
        }
        if ((z && (baseUnit.getUnitAIPathfindTimeout() || baseUnit.getUnitAIPathfindMaxDepth())) || baseUnit.P() || baseUnit.unitTransportTarget != null || baseUnit.parentEntity != null) {
            return false;
        }
        return true;
    }

    public static Paint a() {
        com.corrodinggames.rts.gameFramework.m.ag agVar = new com.corrodinggames.rts.gameFramework.m.ag();
        if (GameEngine.getInstance().settingsEngine.isRenderAntiAliasEnabled) {
            agVar.a(true);
            agVar.d(true);
            agVar.b(true);
        } else {
            agVar.a(false);
            agVar.d(false);
            agVar.b(false);
        }
        return agVar;
    }

    public static com.corrodinggames.rts.gameFramework.m.ag b() {
        com.corrodinggames.rts.gameFramework.m.ag agVar = new com.corrodinggames.rts.gameFramework.m.ag();
        agVar.a(false);
        agVar.d(false);
        agVar.b(false);
        return agVar;
    }

    public static void a(UnitEntity unitEntity) {
        if (!unitEntity.isDestroyed) {
            int techLevel = unitEntity.getTechLevel();
            for (int i = 0; i < techLevel; i++) {
                a(unitEntity, i);
            }
        }
    }

    public static void a(UnitEntity unitEntity, Texture texture, float f2, int i) {
        if (!unitEntity.isDestroyed && f2 != 0.0f) {
            GameEngine gameEngine = GameEngine.getInstance();
            Vector3D attackRange = unitEntity.getAttackRange(i);
            gameEngine.graphicsEngine2.k();
            gameEngine.graphicsEngine2.b(attackRange.a - gameEngine.mapHeight, ((attackRange.b - attackRange.c) - unitEntity.posZ) - gameEngine.worldWidth);
            gameEngine.graphicsEngine2.a(f2, f2);
            gameEngine.graphicsEngine2.a(texture, 0.0f, 0.0f, (Paint) null);
            gameEngine.graphicsEngine2.l();
        }
    }

    public static void a(UnitEntity unitEntity, int i) {
        Texture heavyTankTurretTexture = unitEntity.getHeavyTankTurretTexture(i);
        if (heavyTankTurretTexture == null) {
            return;
        }
        float fP = unitEntity.p(i);
        Paint unitPaint = unitEntity.getUnitPaint();
        GameEngine gameEngine = GameEngine.getInstance();
        Vector3D vector3DUpdateTransportAnimation = unitEntity.updateTransportAnimation(i);
        float f2 = vector3DUpdateTransportAnimation.a - GameEngine.getInstance().mapHeight;
        float f3 = ((vector3DUpdateTransportAnimation.b - GameEngine.getInstance().worldWidth) - unitEntity.posZ) - vector3DUpdateTransportAnimation.c;
        GraphicsEngine graphicsEngine = gameEngine.graphicsEngine2;
        graphicsEngine.k();
        if (fP != 1.0f) {
            graphicsEngine.a(fP, fP, f2, f3);
        }
        graphicsEngine.a(unitEntity.movementLevels[i].targetX + 90.0f, f2, f3);
        graphicsEngine.b(heavyTankTurretTexture, (f2 - heavyTankTurretTexture.t) - unitEntity.h(i), (f3 - heavyTankTurretTexture.u) - unitEntity.i(i), unitPaint);
        graphicsEngine.l();
    }

    public static boolean a(BaseUnit baseUnit, float f2, float f3) {
        return !a(f2, f3, baseUnit.getAirUnitMovementType());
    }

    public static boolean a(float f2, float f3, UnitMovementType unitMovementType) {
        PathEngine pathEngine = GameEngine.getInstance().pathfindingEngine;
        TileMap tileMap = GameEngine.getInstance().tileMap;
        tileMap.setCursorTileIndexFromWorldPoint(f2, f3);
        return pathEngine.a(unitMovementType, tileMap.cursorTileX, tileMap.cursorTileY);
    }

    public static short b(float f2, float f3, UnitMovementType unitMovementType) {
        PathEngine pathEngine = GameEngine.getInstance().pathfindingEngine;
        TileMap tileMap = GameEngine.getInstance().tileMap;
        com.corrodinggames.rts.gameFramework.k.i iVarA = pathEngine.a(unitMovementType);
        if (iVarA.g == null) {
            return (short) -3;
        }
        tileMap.setCursorTileIndexFromWorldPoint(f2, f3);
        int i = tileMap.cursorTileX;
        int i2 = tileMap.cursorTileY;
        if (!tileMap.isInBounds(i, i2)) {
            return (short) -2;
        }
        return iVarA.g[(i * iVarA.c) + i2];
    }

    public static int c(float f2, float f3, UnitMovementType unitMovementType) {
        short sB = b(f2, f3, unitMovementType);
        if (sB == -3 || sB == -2 || sB == -1 || sB == 0) {
            return 0;
        }
        Integer num = (Integer) GameEngine.getInstance().pathfindingEngine.a(unitMovementType).h.get(Short.valueOf(sB));
        if (num == null) {
            GameEngine.getScaledValue("Could not find groupSize for:" + ((int) sB) + " at X:" + f2 + " y:" + f3);
            return 0;
        }
        return num.intValue();
    }

    public static boolean a(float f2, float f3) {
        TileMap tileMap = GameEngine.getInstance().tileMap;
        if (tileMap == null) {
            GameEngine.logInfo("isInMap called without map loaded");
            return false;
        }
        return tileMap.isInBounds((int) (f2 * tileMap.tileScaleX), (int) (f3 * tileMap.tileScaleY));
    }

    public static boolean b(float f2, float f3) {
        GameEngine gameEngine = GameEngine.getInstance();
        TileMap tileMap = gameEngine.tileMap;
        if (tileMap == null) {
            GameEngine.logInfo("isOverClift called without map loaded");
            return false;
        }
        return gameEngine.pathfindingEngine.b((int) (f2 * tileMap.tileScaleX), (int) (f3 * tileMap.tileScaleY));
    }

    public static boolean c(float f2, float f3) {
        GameEngine gameEngine = GameEngine.getInstance();
        TileMap tileMap = gameEngine.tileMap;
        if (tileMap == null) {
            GameEngine.logInfo("isOverWater called without map loaded");
            return false;
        }
        return gameEngine.pathfindingEngine.a((int) (f2 * tileMap.tileScaleX), (int) (f3 * tileMap.tileScaleY));
    }

    public static boolean d(float f2, float f3) {
        GameEngine gameEngine = GameEngine.getInstance();
        TileMap tileMap = gameEngine.tileMap;
        if (tileMap == null) {
            GameEngine.logInfo("isOverLiquid called without map loaded");
            return false;
        }
        MapTile tileAtWorldPoint = tileMap.getTileAtWorldPoint(f2, f3);
        if (tileAtWorldPoint == null) {
            return false;
        }
        if (tileAtWorldPoint.isWater || tileAtWorldPoint.isLava) {
            return true;
        }
        return gameEngine.pathfindingEngine.a((int) (f2 * tileMap.tileScaleX), (int) (f3 * tileMap.tileScaleY));
    }

    public static final Paint a(int i, int i2, int i3, int i4, Paint.Style style) {
        return a(Utility.longToIntArray(i, i2, i3, i4), style);
    }

    public static final Paint a(int i, Paint.Style style) {
        for (int i2 = 0; i2 < g.length; i2++) {
            if (g[i2] == null) {
                z zVar = new z(i, style);
                g[i2] = zVar;
                return zVar.c;
            }
            z zVar2 = g[i2];
            if (zVar2.a == i && zVar2.b == style) {
                return zVar2.c;
            }
        }
        if (!h) {
            h = true;
            GameEngine.getScaledValue("----- getCachingPaint --- Paint fallback was needed!!");
        }
        f.b(i);
        f.a(style);
        return f;
    }

    public static void a(float f2) {
        if (c.size() == 0) {
            return;
        }
        Iterator it = c.iterator();
        while (it.hasNext()) {
            aa aaVar = (aa) it.next();
            if (aaVar.e <= 0.0f) {
                it.remove();
            } else {
                aaVar.e -= f2;
                if (f2 == 0.0f && aaVar.e < 1.0f) {
                    aaVar.e = -1.0f;
                }
            }
        }
    }

    public static void b(float f2) {
        if (c.size() == 0) {
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        Iterator it = c.iterator();
        while (it.hasNext()) {
            aa aaVar = (aa) it.next();
            float f3 = aaVar.b.a;
            float f4 = aaVar.b.b;
            float f5 = aaVar.b.c;
            float f6 = aaVar.b.d;
            if (aaVar.d) {
                f3 -= GameEngine.getInstance().mapHeight;
                f4 -= GameEngine.getInstance().worldWidth;
                f5 -= GameEngine.getInstance().mapHeight;
                f6 -= GameEngine.getInstance().worldWidth;
            }
            if (aaVar.c) {
                gameEngine.graphicsEngine2.a(f3, f4, f5, f6, aaVar.a);
            } else {
                if (aaVar.d) {
                }
                gameEngine.graphicsEngine2.a(aaVar.b, aaVar.a);
            }
            if (aaVar.f != null) {
                gameEngine.graphicsEngine2.i();
                gameEngine.restoreZoomTransform();
                float f7 = f5;
                float f8 = f6;
                if (aaVar.d) {
                    f7 *= gameEngine.cameraDragStartY;
                    f8 *= gameEngine.cameraDragStartY;
                }
                gameEngine.graphicsEngine2.a(aaVar.f, f7, f8, aaVar.a);
                gameEngine.graphicsEngine2.j();
            }
        }
    }

    public static final boolean a(int i, int i2) {
        int i3 = GameEngine.getInstance().lastTick;
        if (i + i2 < i3 || i3 < i - 1000) {
            return true;
        }
        return false;
    }

    public static final boolean b(int i, int i2) {
        int i3 = GameEngine.getInstance().lastTick;
        if (i >= 0 && i + i2 >= i3 && i <= i3) {
            return true;
        }
        return false;
    }

    public static boolean a(float f2, float f3, float f4, float f5, UnitMovementType unitMovementType) {
        if (unitMovementType == UnitMovementType.AIR || unitMovementType == UnitMovementType.NONE) {
            return true;
        }
        short sB = b(f2, f3, unitMovementType);
        short sB2 = b(f4, f5, unitMovementType);
        if (sB == -3 || sB2 == -3) {
            String strName = "null";
            if (unitMovementType != null) {
                strName = unitMovementType.name();
            }
            GameEngine.getGameContext("pathPossible: no isolatedGroups found! (" + strName + ")");
        }
        if (sB != -1 && sB2 != -1 && sB != -2 && sB2 != -2 && sB == sB2) {
            return true;
        }
        return false;
    }

    public static boolean b(BaseUnit baseUnit, float f2, float f3) {
        return a(baseUnit.posX, baseUnit.posY, f2, f3, baseUnit.getAirUnitMovementType());
    }

    public static void a(PlayerTeam playerTeam, PointF pointF) {
        GameEngine gameEngine = GameEngine.getInstance();
        for (int i = 0; i <= 2; i++) {
            Iterator it = BaseUnit.getGlobalUnitList().iterator();
            while (it.hasNext()) {
                BaseUnit baseUnit = (BaseUnit) it.next();
                if ((baseUnit instanceof BaseUnit) && !baseUnit.isDestroyed && baseUnit.team == playerTeam) {
                    if (i == 0 && baseUnit.isSelectable) {
                        pointF.a(baseUnit.posX, baseUnit.posY);
                        return;
                    } else if (i == 1 && baseUnit.isTargetable) {
                        pointF.a(baseUnit.posX, baseUnit.posY);
                        return;
                    } else if (i == 2) {
                        pointF.a(baseUnit.posX, baseUnit.posY);
                        return;
                    }
                }
            }
        }
        pointF.a(gameEngine.tileMap.getWorldWidth() / 2.0f, gameEngine.tileMap.getWorldHeight() / 2.0f);
    }

    public static void a(BaseUnit baseUnit, UnitEntity unitEntity) {
        baseUnit.unitTransportTarget = null;
        if (baseUnit instanceof UnitEntity) {
            UnitEntity unitEntity2 = (UnitEntity) baseUnit;
            if (unitEntity2.parentEntity == unitEntity) {
                if (unitEntity2.dn() == null) {
                    GameEngine.logInfo("Unload, attachment data is null");
                }
                unitEntity2.bx();
            }
        }
    }
}
