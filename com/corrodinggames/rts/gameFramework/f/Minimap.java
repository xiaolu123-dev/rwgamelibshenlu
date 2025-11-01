package com.corrodinggames.rts.gameFramework.f;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.map.TileMap;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.PerformanceProfiler;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.d.BuildPreview;
import com.corrodinggames.rts.gameFramework.m.GraphicsEngine;
import com.corrodinggames.rts.gameFramework.m.GraphicsOperation;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.f.o */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/o.class */
public class Minimap {

    /* renamed from: a */
    float x;

    /* renamed from: b */
    float y;

    /* renamed from: e */
    public boolean isSetup;

    /* renamed from: f */
    public boolean isMapReady;

    /* renamed from: g */
    public int mapWidth;

    /* renamed from: h */
    public int mapHeight;

    /* renamed from: i */
    public float scaleX;

    /* renamed from: j */
    public float scaleY;

    /* renamed from: k */
    int field_k;

    /* renamed from: l */
    int field_l;

    /* renamed from: m */
    boolean field_m;

    /* renamed from: F */
    Texture backgroundTexture;

    /* renamed from: G */
    GraphicsEngine backgroundGraphics;

    /* renamed from: H */
    Texture fogTexture;

    /* renamed from: I */
    GraphicsEngine fogGraphics;

    /* renamed from: J */
    public Texture unitsTexture;

    /* renamed from: K */
    GraphicsEngine unitsGraphics;

    /* renamed from: M */
    float field_M;

    /* renamed from: N */
    float field_N;

    /* renamed from: T */
    public Texture pingTexture;

    /* renamed from: U */
    public Texture buildingTexture;

    /* renamed from: W */
    com.corrodinggames.rts.gameFramework.m.ag[] pings;

    /* renamed from: X */
    com.corrodinggames.rts.gameFramework.m.ag lastPing;

    /* renamed from: Y */
    float lastPingTime;

    /* renamed from: ac */
    static ArrayList resPool = new ArrayList();

    /* renamed from: c */
    public float width = 120.0f;

    /* renamed from: d */
    public float height = 120.0f;

    /* renamed from: n */
    final Paint paint = new Paint();

    /* renamed from: o */
    final Paint paint2 = new Paint();

    /* renamed from: p */
    final Paint paint3 = new Paint();

    /* renamed from: q */
    float field_q = 0.0f;

    /* renamed from: r */
    float field_r = 0.0f;

    /* renamed from: s */
    final Paint paint4 = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: t */
    final Paint paint5 = new Paint();

    /* renamed from: u */
    final Paint paint6 = new Paint();

    /* renamed from: v */
    final Paint paint7 = new Paint();

    /* renamed from: w */
    public final Rect rect = new Rect();

    /* renamed from: x */
    final Paint paint8 = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: y */
    final Paint paint9 = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: z */
    final Paint paint10 = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: A */
    final Paint paint11 = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: B */
    final Paint paint12 = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: C */
    final Paint paint13 = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: D */
    final Paint paint14 = new com.corrodinggames.rts.gameFramework.m.ag();

    /* renamed from: E */
    final Rect rect2 = new Rect();

    /* renamed from: L */
    float field_L = 0.0f;

    /* renamed from: O */
    public boolean field_O = false;

    /* renamed from: P */
    public boolean field_P = false;

    /* renamed from: Q */
    public float field_Q = 0.0f;

    /* renamed from: R */
    int field_R = 30;

    /* renamed from: S */
    int field_S = -1;

    /* renamed from: V */
    final Rect rect3 = new Rect();

    /* renamed from: Z */
    public final ArrayList list = new ArrayList();

    /* renamed from: aa */
    public final ArrayList list2 = new ArrayList();

    /* renamed from: ag */
    private final ArrayList list3 = new ArrayList();

    /* renamed from: ab */
    Rect rect4 = new Rect();

    /* renamed from: ad */
    Point point = new Point();

    /* renamed from: ae */
    GraphicsOperation graphicsOperation = new GraphicsOperation() { // from class: com.corrodinggames.rts.gameFramework.f.o.1
        @Override // com.corrodinggames.rts.gameFramework.m.GraphicsOperation
        /* renamed from: a */
        public void draw(GraphicsEngine graphicsEngine) {
            Minimap.this.drawUnitsAndBuildings(graphicsEngine, 0, 0, 0.0f, 1.0f);
        }
    };

    /* renamed from: af */
    ArrayList _graphicsOperations = new ArrayList();

    /* renamed from: a */
    public void ping(int i, int i2, float f, BaseUnit baseUnit) {
        boolean z = baseUnit != null && baseUnit.isBuildingLocked();
        Iterator it = this.list.iterator();
        while (it.hasNext()) {
            MinimapPing minimapPing = (MinimapPing) it.next();
            if (minimapPing.isEnemy == z && Utility.abs(i - minimapPing.x) < 40 && Utility.abs(i2 - minimapPing.y) < 40) {
                minimapPing.radius += f;
                return;
            }
        }
        this.list.add(new MinimapPing(this, f, i, i2, z));
    }

    /* renamed from: a */
    public void init(Context context) {
        this.paint2.a(Paint.Style.STROKE);
        this.paint2.a(1.0f);
        this.paint4.a(255, 255, 255, 255);
        this.paint4.a(Paint.Style.STROKE);
        this.paint4.a(1.0f);
        this.pings = new com.corrodinggames.rts.gameFramework.m.ag[11];
        for (int i = 0; i <= 10; i++) {
            this.pings[i] = new com.corrodinggames.rts.gameFramework.m.ag();
            this.pings[i].b(-16777216);
            this.pings[i].a(Paint.Style.FILL);
            this.pings[i].c(i * 25);
        }
        this.lastPing = new com.corrodinggames.rts.gameFramework.m.ag();
        this.lastPing.b(-16777216);
        this.lastPing.a(Paint.Style.FILL);
        this.paint5.a(255, 255, 0, 0);
        this.paint5.a(Paint.Style.STROKE);
        this.paint5.a(2.0f);
        this.paint6.a(155, 255, 0, 0);
        this.paint6.a(Paint.Style.STROKE);
        this.paint6.a(2.0f);
        this.paint7.a(200, 12, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_11, 219);
        this.paint7.a(Paint.Style.STROKE);
        this.paint7.a(2.0f);
        this.paint8.b(-16711936);
        this.paint9.b(-256);
        this.paint10.b(-65536);
        this.paint11.b(darkenColor(this.paint8.e()));
        this.paint12.b(darkenColor(this.paint9.e()));
        this.paint13.b(darkenColor(this.paint10.e()));
        this.paint14.a(210, 255, 255, 255);
    }

    /* renamed from: a */
    public static int darkenColor(int i) {
        return Color.a(Color.a(i), (int) (Color.b(i) * 0.5f), (int) (Color.c(i) * 0.5f), (int) (Color.d(i) * 0.5f));
    }

    /* renamed from: a */
    public void updateMinimapPosition() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!GameUI.bR) {
            this.x = (int) (gameEngine.cameraZoom - (this.width + 0.0f));
            this.y = 0.0f;
        } else {
            this.x = 0.0f;
            this.y = (int) (gameEngine.targetCameraZoom - (this.height + 0.0f));
        }
    }

    /* renamed from: b */
    public int getBottomY() {
        return (int) (this.y + this.height);
    }

    /* renamed from: a */
    public void reset(TileMap tileMap, boolean z) {
        this._graphicsOperations.clear();
        if (z) {
            this.field_m = true;
            return;
        }
        this.mapWidth = 1;
        this.mapHeight = 1;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.isMapReady = false;
        this.isSetup = false;
    }

    /* renamed from: c */
    public void release() {
        if (this.unitsTexture != null) {
            this.unitsTexture.o();
            this.unitsTexture = null;
        }
        if (this.backgroundTexture != null) {
            this.backgroundTexture.o();
            this.backgroundTexture = null;
        }
        if (this.pingTexture != null) {
            this.pingTexture.o();
            this.pingTexture = null;
        }
        if (this.buildingTexture != null) {
            this.buildingTexture.o();
            this.buildingTexture = null;
        }
        if (this.fogGraphics != null) {
            this.fogGraphics.q();
            this.fogGraphics = null;
        }
        if (this.fogTexture != null) {
            this.fogTexture.o();
            this.fogTexture = null;
        }
        this.unitsGraphics = null;
        this.isSetup = false;
    }

    /* renamed from: d */
    public float getCameraZoom() {
        return GameEngine.getInstance().cameraZoomVelocity;
    }

    /* renamed from: e */
    public void createImageBuffers() {
        GameEngine gameEngine = GameEngine.getInstance();
        updateDimensions();
        GameEngine.logInfo("Creating minimap image buffers..");
        if (this.backgroundTexture == null) {
            this.backgroundTexture = gameEngine.graphicsEngine2.a((int) this.width, (int) this.height, false);
            this.backgroundGraphics = gameEngine.graphicsEngine2.b(this.backgroundTexture);
        }
        if (this.unitsTexture == null) {
            this.unitsTexture = gameEngine.graphicsEngine2.a((int) this.width, (int) this.height, false);
            this.unitsGraphics = gameEngine.graphicsEngine2.b(this.unitsTexture);
        }
        if (this.fogTexture == null) {
            this.fogTexture = gameEngine.graphicsEngine2.a((int) this.width, (int) this.height, false);
            this.fogGraphics = gameEngine.graphicsEngine2.b(this.fogTexture);
        }
    }

    /* renamed from: f */
    public void updateDimensions() {
        this.width = getCameraZoom();
        this.height = this.width;
        updateMinimapPosition();
    }

    /* renamed from: g */
    public void setup() {
        long jA = PerformanceProfiler.a();
        GameEngine.logInfo("--setting up minimap--");
        GameEngine gameEngine = GameEngine.getInstance();
        updateDimensions();
        this.mapWidth = gameEngine.tileMap.tileCountX * gameEngine.tileMap.tileWorldSizeX;
        this.mapHeight = gameEngine.tileMap.tileCountY * gameEngine.tileMap.tileWorldSizeY;
        if (this.mapWidth <= 0) {
            this.mapWidth = 1;
        }
        if (this.mapHeight <= 0) {
            this.mapHeight = 1;
        }
        this.scaleX = 1.0f / this.mapWidth;
        this.scaleY = 1.0f / this.mapHeight;
        this.isMapReady = true;
        createImageBuffers();
        this.list.clear();
        this.list2.clear();
        this.list3.clear();
        Iterator it = gameEngine.tileMap.unitObjects.iterator();
        while (it.hasNext()) {
            Point point = (Point) it.next();
            this.list3.add(new StrategicPoint(this, point.worldX, point.worldY));
        }
        this.backgroundGraphics.b(-16777216);
        this.unitsGraphics.b(-16777216);
        if (1 == 0) {
            Rect rect = new Rect(0, 0, (int) this.width, (int) this.height);
            gameEngine.tileMap.groundLayer.renderLayerRegion(this.backgroundGraphics, 0.0f, 0.0f, 0.0f, 0.0f, this.mapWidth, this.mapHeight, this.width / this.mapWidth, this.height / this.mapHeight, false, false, false);
            Paint paint = new Paint();
            paint.a(50, 0, 0, 0);
            this.backgroundGraphics.b(rect, paint);
        } else {
            for (int i = 0; i < 2; i++) {
                for (int i2 = 0; i2 < 2; i2++) {
                    this.fogGraphics.b(-16777216);
                    int i3 = ((int) this.width) / 2;
                    int i4 = ((int) this.height) / 2;
                    int i5 = this.mapWidth / 2;
                    int i6 = this.mapHeight / 2;
                    gameEngine.tileMap.groundLayer.renderLayerRegion(this.fogGraphics, i5 * i, i6 * i2, i5 * i, i6 * i2, i5, i6, this.width / i5, this.height / i6, false, false, false);
                    Rect rect2 = new Rect(0, 0, (int) this.width, (int) this.height);
                    Rect rect3 = new Rect(i3 * i, i4 * i2, i3 * (i + 1), i4 * (i2 + 1));
                    Paint paint2 = new Paint();
                    paint2.a(true);
                    paint2.d(true);
                    paint2.b(true);
                    this.unitsGraphics.a(this.fogTexture, rect2, rect3, paint2);
                }
            }
            Rect rect4 = new Rect(0, 0, (int) this.width, (int) this.height);
            this.backgroundGraphics.b(-16777216);
            Paint paint3 = new Paint();
            paint3.a(true);
            paint3.d(true);
            paint3.b(true);
            paint3.a(200, 255, 255, 255);
            this.backgroundGraphics.a(this.unitsTexture, rect4, rect4, paint3);
        }
        this.fogGraphics.b(-16777216);
        this.unitsGraphics.b(-16777216);
        this.field_M = 50.0f;
        drawFog(0.0f, 1.0f);
        this.isSetup = true;
        GameEngine.logInfo("Minimap map render took:" + PerformanceProfiler.a(PerformanceProfiler.a(jA)));
    }

    /* renamed from: a */
    void drawFog(float f, float f2) {
        com.corrodinggames.rts.gameFramework.m.ag agVar;
        GameEngine gameEngine = GameEngine.getInstance();
        this.rect4.a(0, (int) (f * this.height), (int) this.width, (int) (f2 * this.height));
        this.fogGraphics.a(this.backgroundTexture, this.rect4, this.rect4, (Paint) null);
        TileMap tileMap = gameEngine.tileMap;
        if (tileMap.fogEnabled) {
            boolean z = tileMap.fogRenderActive;
            com.corrodinggames.rts.gameFramework.m.ag agVar2 = this.pings[5];
            com.corrodinggames.rts.gameFramework.m.ag agVar3 = this.pings[10];
            com.corrodinggames.rts.gameFramework.m.ag agVar4 = this.lastPing;
            agVar4.c(255);
            if (z) {
                agVar4.c((int) ((1.0f - ((1.0f - (agVar2.f() / 255.0f)) * (1.0f - (this.pings[7].f() / 255.0f)))) * 255.0f));
            }
            float f3 = this.width / tileMap.tileCountX;
            float f4 = this.height / tileMap.tileCountY;
            int i = ((int) (f * tileMap.tileCountY)) - 1;
            int i2 = ((int) (f2 * tileMap.tileCountY)) + 1;
            if (i < 0) {
                i = 0;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            if (i > gameEngine.tileMap.tileCountY) {
                i = tileMap.tileCountY;
            }
            if (i2 > gameEngine.tileMap.tileCountY) {
                i2 = tileMap.tileCountY;
            }
            int i3 = 0;
            byte[][] bArr = gameEngine.playerTeam.fogOfWarData;
            if (bArr != null) {
                int i4 = tileMap.tileCountX;
                Rect rect = this.rect3;
                for (int i5 = i; i5 < i2; i5++) {
                    int i6 = 0;
                    while (i6 < i4) {
                        byte b = bArr[i6][i5];
                        if (b != 0) {
                            int i7 = i6;
                            int i8 = i6;
                            while (i8 < i4 - 1 && bArr[i8][i5] == b) {
                                i8++;
                            }
                            i6 = i8;
                            rect.a(0 + ((int) (i7 * f3)), 0 + ((int) (i5 * f4)), 0 + ((int) ((i8 + 1) * f3)), 0 + ((int) ((i5 + 1) * f4)));
                            if (b == 10) {
                                agVar = agVar4;
                            } else {
                                agVar = agVar2;
                            }
                            this.fogGraphics.b(rect, agVar);
                            i3++;
                            if (i3 > 2) {
                                i3 = 0;
                            }
                        }
                        i6++;
                    }
                }
            }
        }
        this.unitsGraphics.a(this.fogTexture, this.rect4, this.rect4, (Paint) null);
        this.unitsTexture.p();
        if (GameEngine.isPCVersionStatic2) {
        }
    }

    /* renamed from: a */
    static LineDrawer getLineDrawer(int i, Paint paint) {
        synchronized (resPool) {
            LineDrawer lineDrawer = null;
            Iterator it = resPool.iterator();
            while (it.hasNext()) {
                LineDrawer lineDrawer2 = (LineDrawer) it.next();
                if (lineDrawer2.capacity >= i && (lineDrawer == null || lineDrawer2.capacity < lineDrawer.capacity)) {
                    lineDrawer = lineDrawer2;
                }
            }
            if (lineDrawer != null) {
                resPool.remove(lineDrawer);
                lineDrawer.paint = paint;
                return lineDrawer;
            }
            return new LineDrawer(i + 15, paint);
        }
    }

    /* renamed from: a */
    static void returnLineDrawer(LineDrawer lineDrawer) {
        lineDrawer.paint = null;
        lineDrawer.vertexIndex = 0;
        synchronized (resPool) {
            if (resPool.size() < 20) {
                resPool.add(lineDrawer);
                return;
            }
            Iterator it = resPool.iterator();
            while (it.hasNext()) {
                if (((LineDrawer) it.next()).capacity < lineDrawer.capacity) {
                    it.remove();
                    resPool.add(lineDrawer);
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    void drawUnitsAndBuildings(GraphicsEngine graphicsEngine, int i, int i2, float f, float f2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.width < 50.0f) {
            i3 = 0;
            i4 = 0;
            i5 = 1;
            i6 = 1;
            i7 = 1;
        } else if (this.width < 120.0f) {
            i3 = 0;
            i4 = 0;
            i5 = 2;
            i6 = 2;
            i7 = 2;
        } else {
            i3 = -1;
            i4 = -1;
            i5 = 2;
            i6 = 2;
            i7 = 3;
        }
        int i8 = i4 + i;
        int i9 = i5 + i;
        int i10 = i6 + i2;
        int i11 = i3 + i2;
        boolean z = false;
        if (gameEngine.playerTeam.addCredits() || gameEngine.replayEngine.j()) {
            z = true;
        }
        for (int i12 = -1; i12 < PlayerTeam.TEAM_NEUTRAL; i12++) {
            PlayerTeam playerTeamK = PlayerTeam.k(i12);
            if (playerTeamK != null) {
                Paint paint = playerTeamK.teamColorPaint;
                if (gameEngine.settingsEngine.shouldUseMinimapAllyColors) {
                    if (z) {
                        this.paint3.b(PlayerTeam.i(playerTeamK.teamColorId));
                        paint = this.paint3;
                    } else if (gameEngine.playerTeam == playerTeamK) {
                        paint = this.paint8;
                    } else if (gameEngine.playerTeam.d(playerTeamK)) {
                        paint = this.paint9;
                    } else if (gameEngine.playerTeam.c(playerTeamK)) {
                        paint = this.paint10;
                    }
                }
                int i13 = 0;
                if (playerTeamK.addUnitToTeam(true, false) > 0) {
                    BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
                    int size = BaseUnit.bE.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        BaseUnit baseUnit = baseUnitArrA[i14];
                        if (baseUnit.team == playerTeamK && baseUnit.isUnitFull) {
                            i13++;
                        }
                    }
                }
                if (i13 > 0) {
                    paint.a(i7);
                    LineDrawer lineDrawer = getLineDrawer(i13, paint);
                    lineDrawer.drawAsPoints = !gameEngine.settingsEngine.shouldRenderWithLineWidth;
                    BaseUnit[] baseUnitArrA2 = BaseUnit.bE.a();
                    int size2 = BaseUnit.bE.size();
                    for (int i15 = 0; i15 < size2; i15++) {
                        BaseUnit baseUnit2 = baseUnitArrA2[i15];
                        if (baseUnit2.team == playerTeamK && baseUnit2.isUnitFull) {
                            lineDrawer.addPoint(baseUnit2.unitCargoCount, baseUnit2.unitCargoMax);
                        }
                    }
                    if (lineDrawer.vertexIndex != 0) {
                        gameEngine.graphicsEngine2.a(lineDrawer);
                    }
                }
                Paint paint2 = playerTeamK.teamTextPaint;
                if (gameEngine.settingsEngine.shouldUseMinimapAllyColors) {
                    if (z) {
                        this.paint3.b(PlayerTeam.i(playerTeamK.teamColorId));
                        Paint paint3 = this.paint3;
                    } else if (gameEngine.playerTeam == playerTeamK) {
                        paint2 = this.paint11;
                    } else if (gameEngine.playerTeam.d(playerTeamK)) {
                        paint2 = this.paint12;
                    } else if (gameEngine.playerTeam.c(playerTeamK)) {
                        paint2 = this.paint13;
                    }
                }
                int i16 = 0;
                Object[] objArrB = BuildPreview.activePreviews.b();
                int size3 = BuildPreview.activePreviews.size();
                for (int i17 = 0; i17 < size3; i17++) {
                    BuildPreview buildPreview = (BuildPreview) objArrB[i17];
                    if (buildPreview.team == playerTeamK && buildPreview.someFlagK) {
                        i16++;
                    }
                }
                if (i16 > 0) {
                    paint2.a(i7);
                    LineDrawer lineDrawer2 = getLineDrawer(i16, paint2);
                    Object[] objArrB2 = BuildPreview.activePreviews.b();
                    int size4 = BuildPreview.activePreviews.size();
                    for (int i18 = 0; i18 < size4; i18++) {
                        BuildPreview buildPreview2 = (BuildPreview) objArrB2[i18];
                        if (buildPreview2.team == playerTeamK && buildPreview2.someFlagK) {
                            lineDrawer2.addPoint(buildPreview2.gridX, buildPreview2.gridY);
                        }
                    }
                    if (lineDrawer2.vertexIndex != 0) {
                        gameEngine.graphicsEngine2.a(lineDrawer2);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void addEffect(int i, int i2, MinimapEffectType minimapEffectType) {
        MinimapEffect minimapEffect = new MinimapEffect(this);
        minimapEffect.x = i;
        minimapEffect.y = i2;
        minimapEffect.type = minimapEffectType;
        minimapEffect.intensity = 0.9f;
        minimapEffect.duration = 0.9f;
        this.list2.add(minimapEffect);
    }

    /* renamed from: h */
    public void updateElementPositions() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.field_m = false;
        this.field_k = (int) this.x;
        this.field_l = (int) this.y;
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (!baseUnit.isDestroyed && baseUnit.unitTransportTarget == null && baseUnit.getWeight() && baseUnit.isUnitCloaked() && !baseUnit.isStealth()) {
                Point pointWorldToScreen = worldToScreen(baseUnit.posX, baseUnit.posY);
                baseUnit.unitCargoCount = pointWorldToScreen.worldX;
                baseUnit.unitCargoMax = pointWorldToScreen.worldY;
                baseUnit.isUnitFull = true;
            } else {
                baseUnit.isUnitFull = false;
            }
        }
        Object[] objArrB = BuildPreview.activePreviews.b();
        int size2 = BuildPreview.activePreviews.size();
        for (int i2 = 0; i2 < size2; i2++) {
            BuildPreview buildPreview = (BuildPreview) objArrB[i2];
            if (!buildPreview.isBuilding && buildPreview.someFlagU) {
                Point pointWorldToScreen2 = worldToScreen(buildPreview.tempPoint, buildPreview.tempRectF1);
                buildPreview.gridX = pointWorldToScreen2.worldX;
                buildPreview.gridY = pointWorldToScreen2.worldY;
                buildPreview.someFlagK = true;
            }
        }
        PlayerTeam playerTeam = gameEngine.playerTeam;
        Iterator it = this.list3.iterator();
        while (it.hasNext()) {
            StrategicPoint strategicPoint = (StrategicPoint) it.next();
            strategicPoint.isVisible = false;
            if (gameEngine.tileMap.clampWorldX(playerTeam, strategicPoint.gridX, strategicPoint.gridY)) {
                strategicPoint.isVisible = true;
                Point pointWorldToScreen3 = worldToScreen(strategicPoint.gridX * gameEngine.tileMap.tileWorldSizeX, strategicPoint.gridY * gameEngine.tileMap.tileWorldSizeY);
                strategicPoint.screenX = pointWorldToScreen3.worldX;
                strategicPoint.screenY = pointWorldToScreen3.worldY;
            }
        }
    }

    /* renamed from: a */
    public void update(float f) {
        if (GameEngine.isPausedStatic2 && !GameEngine.isAndroidVersionStatic2) {
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        this.field_L = Utility.trim(this.field_L, f);
        if (this.field_L == 0.0f) {
            this.field_L = 15.0f;
            updateElementPositions();
        }
        this.lastPingTime += f;
        if (this.lastPingTime > 15.0f) {
            MinimapPing minimapPing = null;
            Iterator it = this.list.iterator();
            while (it.hasNext()) {
                MinimapPing minimapPing2 = (MinimapPing) it.next();
                if (minimapPing2.e != 0.0f) {
                    minimapPing2.radius = 0.0f;
                } else if (minimapPing2.radius > 15.0f) {
                    minimapPing2.radius = 0.0f;
                    minimapPing2.e = 300.0f;
                    MinimapEffect minimapEffect = new MinimapEffect(this);
                    minimapEffect.x = minimapPing2.x;
                    minimapEffect.y = minimapPing2.y;
                    if (minimapPing2.isEnemy) {
                        minimapEffect.type = MinimapEffectType.base;
                    } else {
                        minimapEffect.type = MinimapEffectType.unit;
                        minimapEffect.intensity = 0.4f;
                        minimapEffect.duration = 0.8f;
                    }
                    this.list2.add(minimapEffect);
                }
                minimapPing2.radius = Utility.trim(minimapPing2.radius, 2.0f * this.lastPingTime);
                minimapPing2.e = Utility.trim(minimapPing2.e, this.lastPingTime);
                if (minimapPing2.radius == 0.0f && minimapPing2.e == 0.0f) {
                    minimapPing = minimapPing2;
                }
            }
            if (minimapPing != null) {
                this.list.remove(minimapPing);
            }
            Iterator it2 = this.list2.iterator();
            while (it2.hasNext()) {
                MinimapEffect minimapEffect2 = (MinimapEffect) it2.next();
                if (minimapEffect2.type != MinimapEffectType.message && gameEngine.cameraSmoothing.b(minimapEffect2.x, minimapEffect2.y)) {
                    minimapEffect2.intensity = 0.0f;
                    minimapEffect2.duration = 0.0f;
                }
            }
            this.lastPingTime = 0.0f;
        }
    }

    /* renamed from: b */
    public float worldToMinimapX(float f) {
        return f * this.scaleX * this.width;
    }

    /* renamed from: b */
    public Point worldToScreen(float f, float f2) {
        if (!this.isMapReady) {
            this.point.a(-1, -1);
            return this.point;
        }
        this.point.a((int) ((f * this.scaleX * this.width) + this.x), (int) ((f2 * this.scaleY * this.height) + this.y));
        return this.point;
    }

    /* renamed from: c */
    public Point screenToWorld(float f, float f2) {
        if (f < this.x || f2 < this.y || f > this.x + this.width || f2 > this.y + this.height) {
            return null;
        }
        this.point.a((int) (((f - this.x) / this.width) * this.mapWidth), (int) (((f2 - this.y) / this.height) * this.mapHeight));
        return this.point;
    }

    /* renamed from: c */
    public float clampX(float f) {
        return f < this.x ? this.x : f > this.x + this.width ? this.x + this.width : f;
    }

    /* renamed from: d */
    public float clampY(float f) {
        return f < this.y ? this.y : f > this.y + this.height ? this.y + this.height : f;
    }

    /* renamed from: e */
    public void draw(float f) {
        Paint paint;
        GameEngine gameEngine = GameEngine.getInstance();
        GraphicsEngine graphicsEngine = gameEngine.graphicsEngine2;
        updateMinimapPosition();
        if (this.unitsTexture != null && !Utility.isDifferenceWithinTolerance(this.width, getCameraZoom(), 5.0f)) {
            GameEngine.setKeyState("minimap", "minimap size has changed, reseting");
            release();
        }
        if (!this.isSetup || this.unitsTexture == null) {
            setup();
        }
        if (this.field_k != ((int) this.x) || this.field_l != ((int) this.y) || this.field_m) {
            updateElementPositions();
        }
        if (gameEngine.tileMap.fogEnabled) {
            if (this.field_O && !this.field_P) {
                this.field_M = Utility.trim(this.field_M, 1.0f);
                if (this.field_M == 0.0f) {
                    this.field_M = 40.0f;
                    this.field_O = false;
                    this.field_Q = 0.0f;
                    this.field_P = true;
                }
            }
            if (this.field_P) {
                this.field_N = Utility.trim(this.field_N, 1.0f);
                if (this.field_N == 0.0f) {
                    this.field_N = 3.0f;
                    if (this.unitsTexture != null) {
                        float f2 = this.field_Q - 0.005f;
                        this.field_Q = (float) (this.field_Q + 0.04d);
                        if (f2 < 0.0f) {
                            f2 = 0.0f;
                        }
                        if (this.field_Q >= 1.0f) {
                            this.field_Q = 1.0f;
                            this.field_P = false;
                        }
                        drawFog(f2, this.field_Q);
                    }
                }
            }
        }
        graphicsEngine.b(this.unitsTexture, this.x, this.y, this.paint);
        this.rect.a((int) this.x, (int) this.y, (int) (this.x + this.width), (int) ((this.y + this.height) - 0.4d));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        Object[] objArrA = Projectile.a.a();
        int i = Projectile.a.a;
        for (int i2 = 0; i2 < i; i2++) {
            if (((Projectile) objArrA[i2]).D) {
                z3 = true;
                z2 = true;
            }
        }
        Iterator it = this.list2.iterator();
        while (it.hasNext()) {
            MinimapEffect minimapEffect = (MinimapEffect) it.next();
            if (minimapEffect.type != MinimapEffectType.unit) {
                z = true;
                if (minimapEffect.type != MinimapEffectType.message) {
                    z2 = true;
                }
            }
        }
        if (!z && !z3) {
            this.paint2.a(255, 100, 100, 100);
            this.paint2.a(1.0f);
            if (GameUI.bO) {
                this.paint2.a(115, 0, 0, 0);
                this.paint2.a(2.0f);
            }
        } else {
            this.field_q += 5.0f * f;
            if (this.field_q > 180.0f) {
                this.field_q -= 180.0f;
            }
            float fFastSin = Utility.fastSin(this.field_q);
            if (z3) {
                this.paint2.a(255, 0, (int) (0.0f + (fFastSin * 230.0f)), 0);
            } else if (!z2) {
                this.paint2.a(255, 12, (int) (0.0f + (fFastSin * 220.0f)), (int) (0.0f + (fFastSin * 220.0f)));
            } else {
                this.paint2.a(255, (int) (0.0f + (fFastSin * 230.0f)), 0, 0);
            }
            this.paint2.a(2.0f);
        }
        graphicsEngine.b(this.rect, this.paint2);
        Iterator it2 = this.list3.iterator();
        while (it2.hasNext()) {
            StrategicPoint strategicPoint = (StrategicPoint) it2.next();
            if (strategicPoint.isVisible) {
                this.rect3.a(strategicPoint.screenX, strategicPoint.screenY, strategicPoint.screenX + 2, strategicPoint.screenY + 2);
                graphicsEngine.b(this.rect3, this.paint14);
            }
        }
        drawUnitsAndBuildings(graphicsEngine, 0, 0, 0.0f, 1.0f);
        if (this._graphicsOperations.size() != 0) {
            Iterator it3 = this._graphicsOperations.iterator();
            while (it3.hasNext()) {
                MinimapGraphicsOperation minimapGraphicsOperation = (MinimapGraphicsOperation) it3.next();
                if (minimapGraphicsOperation.unit.isDestroyed) {
                    it3.remove();
                } else {
                    BaseUnit baseUnit = minimapGraphicsOperation.unit;
                    Point pointWorldToScreen = worldToScreen(baseUnit.posX, baseUnit.posY);
                    if (!baseUnit.a(pointWorldToScreen.worldX, pointWorldToScreen.worldY)) {
                        graphicsEngine.a(pointWorldToScreen.worldX, pointWorldToScreen.worldY, 4.0f, baseUnit.team.teamColorPaint);
                    }
                }
            }
        }
        int i3 = Projectile.a.a;
        for (int i4 = 0; i4 < i3; i4++) {
            Projectile projectile = (Projectile) objArrA[i4];
            if ((projectile.D || (projectile.q != null && projectile.q.D)) && projectile.j != null) {
                Point pointWorldToScreen2 = worldToScreen(projectile.posX, projectile.posY);
                float f3 = 2.0f;
                if (projectile.D) {
                    f3 = 4.0f;
                }
                graphicsEngine.a(pointWorldToScreen2.worldX, pointWorldToScreen2.worldY, f3, projectile.j.team.teamColorPaint);
            }
        }
        Point pointWorldToScreen3 = worldToScreen(gameEngine.mapHeight, gameEngine.worldWidth);
        this.rect2.a = pointWorldToScreen3.worldX;
        this.rect2.b = pointWorldToScreen3.worldY;
        Point pointWorldToScreen4 = worldToScreen(gameEngine.mapHeight + gameEngine.screenHeight, gameEngine.worldWidth + gameEngine.uiScale);
        this.rect2.c = pointWorldToScreen4.worldX;
        this.rect2.d = pointWorldToScreen4.worldY;
        if (this.rect2.a < this.rect.a) {
            this.rect2.a = this.rect.a;
        }
        if (this.rect2.c > this.rect.c) {
            this.rect2.c = this.rect.c;
        }
        if (this.rect2.b < this.rect.b) {
            this.rect2.b = this.rect.b;
        }
        if (this.rect2.d > this.rect.d) {
            this.rect2.d = this.rect.d;
        }
        graphicsEngine.b(this.rect2, this.paint4);
        this.field_r += 6.0f * f;
        if (this.field_r > 180.0f) {
            this.field_r -= 180.0f;
        }
        Iterator it4 = this.list2.iterator();
        while (it4.hasNext()) {
            MinimapEffect minimapEffect2 = (MinimapEffect) it4.next();
            Point pointWorldToScreen5 = worldToScreen(minimapEffect2.x, minimapEffect2.y);
            float f4 = minimapEffect2.intensity;
            float f5 = 0.05f;
            if (minimapEffect2.type == MinimapEffectType.unit) {
                paint = this.paint6;
                f5 = 0.03f;
                float fFastSin2 = Utility.fastSin(this.field_r);
                paint.a((int) (50.0f + (fFastSin2 * 190.0f)), (int) (50.0f + (fFastSin2 * 190.0f)), 0, 0);
            } else if (minimapEffect2.type == MinimapEffectType.message) {
                paint = this.paint7;
            } else {
                paint = this.paint5;
                float fFastSin3 = Utility.fastSin(this.field_r);
                paint.a((int) (50.0f + (fFastSin3 * 190.0f)), (int) (50.0f + (fFastSin3 * 190.0f)), 0, 0);
            }
            float fClampTo255 = Utility.clampTo255(f4, f5, 1.0f);
            if (minimapEffect2.type == MinimapEffectType.unit) {
                float f6 = this.width * fClampTo255;
                float f7 = this.height * fClampTo255;
                graphicsEngine.a(clampX(pointWorldToScreen5.worldX - f6), clampY(pointWorldToScreen5.worldY - f7), clampX(pointWorldToScreen5.worldX + f6), clampY(pointWorldToScreen5.worldY + f7), paint);
                graphicsEngine.a(clampX(pointWorldToScreen5.worldX + f6), clampY(pointWorldToScreen5.worldY - f7), clampX(pointWorldToScreen5.worldX - f6), clampY(pointWorldToScreen5.worldY + f7), paint);
            } else {
                graphicsEngine.a(clampX(pointWorldToScreen5.worldX - (this.width * fClampTo255)), clampY(pointWorldToScreen5.worldY), clampX(pointWorldToScreen5.worldX + (this.width * fClampTo255)), clampY(pointWorldToScreen5.worldY), paint);
                graphicsEngine.a(clampX(pointWorldToScreen5.worldX), clampY(pointWorldToScreen5.worldY - (this.height * fClampTo255)), clampX(pointWorldToScreen5.worldX), clampY(pointWorldToScreen5.worldY + (this.height * fClampTo255)), paint);
            }
            minimapEffect2.intensity = Utility.trim(minimapEffect2.intensity, 0.04f * f);
            if (minimapEffect2.intensity == 0.0f) {
                minimapEffect2.duration = Utility.trim(minimapEffect2.duration, 0.005f * f);
                if (minimapEffect2.duration == 0.0f) {
                    it4.remove();
                }
            }
        }
    }

    /* renamed from: a */
    public void addGraphicsOperation(BaseUnit baseUnit) {
        if (this._graphicsOperations.contains(baseUnit)) {
            return;
        }
        MinimapGraphicsOperation minimapGraphicsOperation = new MinimapGraphicsOperation(this);
        minimapGraphicsOperation.unit = baseUnit;
        this._graphicsOperations.add(minimapGraphicsOperation);
    }
}
