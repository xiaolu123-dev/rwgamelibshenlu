package com.corrodinggames.rts.gameFramework.n;

import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Typeface;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.map.MapLoadException;
import com.corrodinggames.rts.game.map.MapObject;
import com.corrodinggames.rts.game.map.MapObjectLayer;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.Tree;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.LocaleString;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.CommandCenter;
import com.corrodinggames.rts.game.units.d.ResourceExtractor;
import com.corrodinggames.rts.game.units.d.a.TurretFactory;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Serializable;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.d.EffectManager;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.n.f */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/n/f.class */
public class MissionEngine extends Serializable {
    public static boolean a = false;
    int b;
    int c;
    PlayerTeam d;
    l e;
    public LocaleString h;
    boolean i;
    boolean j;
    public boolean k;
    public boolean l;
    boolean m;
    boolean n;
    boolean o;
    boolean p;
    public boolean q;
    public Paint E;
    public Paint F;
    public Paint G;
    public Paint H;
    public boolean N;
    l f = l.allUnitsAndBuildings;
    public ArrayList g = new ArrayList();
    public int r = 0;
    String s = null;
    String t = null;
    int u = 0;
    int v = 2;
    int w = 1;
    int x = 0;
    public int y = 0;
    float z = 3000.0f;
    float A = 0.0f;
    float B = 0.0f;
    h C = h.normal;
    ArrayList D = new ArrayList();
    final boolean I = true;
    public ArrayList J = new ArrayList();
    PointF K = new PointF();
    int L = 0;
    float M = 0.0f;
    public ArrayList O = new ArrayList();
    PointF P = new PointF();
    boolean Q = false;
    boolean R = false;
    ArrayList S = new ArrayList();
    ArrayList T = new ArrayList();

    public void a(String str) {
        GameEngine.setKeyState("MissionEngine", "Map warning: " + str);
        NetworkEngine.a((String) null, "Map error: " + str);
    }

    @Override // com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeBoolean(this.j);
        gameOutputStream.writeInt(this.r);
        gameOutputStream.writeInt(this.u);
        gameOutputStream.writeInt(this.v);
        gameOutputStream.writeInt(this.w);
        gameOutputStream.writeInt(this.x);
        gameOutputStream.writeFloat(this.z);
        gameOutputStream.writeFloat(this.A);
        gameOutputStream.writeFloat(this.B);
        gameOutputStream.writeBoolean(this.m);
        gameOutputStream.writeInt(6);
        gameOutputStream.writeInt(this.J.size());
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            MapTrigger mapTrigger = (MapTrigger) it.next();
            gameOutputStream.writeStringUTF(mapTrigger.c);
            gameOutputStream.writeBoolean(mapTrigger.j);
            gameOutputStream.writeInt(mapTrigger.k);
            gameOutputStream.writeInt(mapTrigger.l);
            gameOutputStream.writeBoolean(mapTrigger.m);
            gameOutputStream.writeInt(mapTrigger.n);
        }
        gameOutputStream.writeInt(this.y);
        gameOutputStream.writeBoolean(this.l);
    }

    public void a(GameInputStream gameInputStream) {
        this.j = gameInputStream.readBoolean();
        this.r = gameInputStream.readInt();
        this.u = gameInputStream.readInt();
        this.v = gameInputStream.readInt();
        this.w = gameInputStream.readInt();
        this.x = gameInputStream.readInt();
        this.z = gameInputStream.readFloat();
        this.A = gameInputStream.readFloat();
        this.B = gameInputStream.readFloat();
        this.m = gameInputStream.readBoolean();
        int i = gameInputStream.readInt();
        if (i >= 1) {
            int i2 = gameInputStream.readInt();
            for (int i3 = 0; i3 < i2; i3++) {
                String utf = gameInputStream.readUTF();
                boolean z = gameInputStream.readBoolean();
                int i4 = 0;
                int i5 = 0;
                boolean z2 = false;
                int i6 = 0;
                if (i >= 2) {
                    i4 = gameInputStream.readInt();
                    i5 = gameInputStream.readInt();
                }
                if (i >= 3) {
                    z2 = gameInputStream.readBoolean();
                }
                if (i >= 4) {
                    i6 = gameInputStream.readInt();
                }
                MapTrigger mapTriggerE = e(utf);
                if (mapTriggerE == null) {
                    GameEngine.getScaledValue("MissionEngine:readIn: Could not find saved trigger:" + utf + " for de/activation");
                } else {
                    mapTriggerE.j = z;
                    mapTriggerE.k = i4;
                    mapTriggerE.l = i5;
                    mapTriggerE.m = z2;
                    mapTriggerE.n = i6;
                }
            }
        }
        if (i >= 5) {
            this.y = gameInputStream.readInt();
        }
        if (i >= 6) {
            this.l = gameInputStream.readBoolean();
        } else {
            this.l = true;
        }
    }

    public void b(String str) {
        GameEngine.setKeyState("MissionEngine:triggerLog", str);
    }

    public boolean a() {
        return this.n;
    }

    public boolean b() {
        return this.o;
    }

    public void a(boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.q = false;
        this.b = gameEngine.lastTick - 1000;
        this.c = gameEngine.lastTick - 1000;
        this.E = new Paint();
        this.E.a(255, 255, 255, 255);
        this.E.a(true);
        this.E.a(Paint.Align.CENTER);
        this.E.a(Typeface.a(Typeface.c, 1));
        gameEngine.drawUnitOnMap(this.E, 24.0f);
        this.G = new Paint();
        this.G.a(255, 255, 255, 255);
        this.G.a(true);
        this.G.a(Paint.Align.CENTER);
        gameEngine.drawUnitOnMap(this.G, 18.0f);
        this.H = new Paint();
        this.H.a(255, 255, 255, 255);
        this.H.a(true);
        this.H.a(Paint.Align.CENTER);
        gameEngine.drawUnitOnMap(this.H, 14.0f);
        this.F = new Paint();
        this.F.a(this.H);
        gameEngine.drawUnitOnMap(this.F, 18.0f);
        this.j = true;
        boolean z2 = false;
        MapObject mapObjectFindObjectByName = null;
        if (gameEngine.tileMap.objectsLayer == null) {
            GameEngine.setKeyState("MissionEngine", "Error: 'triggers' object layer is missing from this map");
            z2 = true;
        } else {
            mapObjectFindObjectByName = gameEngine.tileMap.objectsLayer.findObjectByName("map_info");
        }
        if (mapObjectFindObjectByName == null) {
            GameEngine.setKeyState("MissionEngine", "Error: map_info is missing from this map");
            z2 = true;
        }
        if (mapObjectFindObjectByName != null && mapObjectFindObjectByName.getDescription("type") == null) {
            a("type is missing from map_info");
            z2 = true;
        }
        if (z2) {
            GameEngine.setKeyState("MissionEngine", "Defaulting to skirmish");
            this.n = true;
            this.e = l.noConstructionOrTech;
            return;
        }
        this.k = "survival".equalsIgnoreCase(mapObjectFindObjectByName.getDescription("type"));
        if (this.k) {
            this.l = "true".equalsIgnoreCase(mapObjectFindObjectByName.getDescription("survivalWavesClassic"));
            if (this.l) {
                GameEngine.logInfo("Classic survial waves selected");
            }
            f();
            this.p = false;
            this.y = gameEngine.settingsEngine.aiDifficulty;
            if (!this.l) {
                this.z = 1200.0f;
                if (this.y < 0) {
                    this.z = 3000.0f;
                }
            } else {
                this.z = 3000.0f;
            }
        }
        String description = mapObjectFindObjectByName.getDescription("survivalWaves");
        if (description != null) {
            g(description);
        }
        String description2 = mapObjectFindObjectByName.getDescription("startWithMusic");
        if (description2 != null) {
            gameEngine.musicManager.playMusic(description2);
        }
        this.n = "skirmish".equalsIgnoreCase(mapObjectFindObjectByName.getDescription("type"));
        if (this.n) {
            this.e = l.noConstructionOrTech;
        }
        this.o = "true".equalsIgnoreCase(mapObjectFindObjectByName.getDescription("shareFogWithAllies"));
        String description3 = mapObjectFindObjectByName.getDescription("winCondition");
        if (description3 == null && !this.n) {
            throw new MapLoadException("win condition not set");
        }
        if (description3 != null) {
            if (description3.equalsIgnoreCase("none")) {
                this.e = l.none;
            } else if (description3.equalsIgnoreCase("allUnitsAndBuildings")) {
                this.e = l.allUnitsAndBuildings;
            } else if (description3.equalsIgnoreCase("allBuildings")) {
                this.e = l.allBuildings;
            } else if (description3.equalsIgnoreCase("mainBuilings") || description3.equalsIgnoreCase("mainBuildings")) {
                this.e = l.mainBuildings;
            } else if (description3.equalsIgnoreCase("commandCenter")) {
                this.e = l.commandCenter;
            } else if (description3.equalsIgnoreCase("requiredObjectives")) {
                this.e = l.requiredObjectives;
            } else {
                throw new MapLoadException("unknown win condition:" + description3);
            }
        }
        if (this.n) {
            this.f = this.e;
        }
        this.h = mapObjectFindObjectByName.createLocaleStringFromProperty("introText", (LocaleString) null);
        if (this.h != null) {
            this.h.a("\\\\n", "\n");
            if (this.h.a()) {
                this.h = null;
            }
        }
        if (!gameEngine.isSandboxMode() && !this.n) {
            this.d = PlayerTeam.k(3);
            if (this.d != null) {
                this.d.teamColorId = 0;
            }
        }
        if (gameEngine.isSandboxMode()) {
        }
        Iterator it = gameEngine.tileMap.objectsLayer.mapObjects.iterator();
        while (it.hasNext()) {
            MapObject mapObject = (MapObject) it.next();
            if ("team_info".equalsIgnoreCase(mapObject.type)) {
                int i = Integer.parseInt(mapObject.getPropertyOrDefault("team", "-2"));
                if (i == -2) {
                    throw new RuntimeException("cannot find team for:" + mapObject.name);
                }
                PlayerTeam playerTeamK = PlayerTeam.k(i);
                if (playerTeamK == null) {
                    GameEngine.getScaledValue("No team loaded for:" + i + " skipping");
                } else {
                    if (mapObject.getIntegerProperty("credits") != null) {
                        playerTeamK.credits = r0.intValue();
                    }
                    if (mapObject.getDescription("basicAI") != null && gameEngine.canStartNewGame() && (playerTeamK instanceof AIController)) {
                        GameEngine.getScaledValue("Using basic AI:" + i + " by map request");
                        ((AIController) playerTeamK).isAggressive = true;
                    }
                    String description4 = mapObject.getDescription("lockAiDifficulty");
                    if (description4 != null && (playerTeamK instanceof AIController)) {
                        GameEngine.getScaledValue("Locking lockAiDifficulty:" + i + " by map request to: " + description4);
                        AIController aIController = (AIController) playerTeamK;
                        aIController.teamPingTime = Integer.parseInt(description4);
                        aIController.isTeamLocked = true;
                        gameEngine.networkEngine.aq();
                    }
                    if (mapObject.getDescription("disabledAI") != null && gameEngine.canStartNewGame() && (playerTeamK instanceof AIController)) {
                        GameEngine.getScaledValue("Disabling AI:" + i + " by map request");
                        ((AIController) playerTeamK).canBuild = true;
                    }
                    String description5 = mapObject.getDescription("allyGroup");
                    if (description5 != null && gameEngine.canStartNewGame()) {
                        playerTeamK.teamColorId = Integer.parseInt(description5);
                    }
                    String description6 = mapObject.getDescription("ai");
                    if (description6 != null) {
                        playerTeamK.isTeamObserver = description6.equalsIgnoreCase("survival");
                    }
                }
            }
            if ("camera_start".equalsIgnoreCase(mapObject.name) && !z) {
                gameEngine.setPaintTeamColor(mapObject.x, mapObject.y);
                this.q = true;
                if (mapObject.getIntegerProperty("zoomTo") != null) {
                    gameEngine.cameraEdgeScrollZone = r0.intValue();
                }
            }
            if ("attack_point".equalsIgnoreCase(mapObject.name)) {
                this.D.add(new PointF(mapObject.x, mapObject.y));
            }
            if ("rotate".equalsIgnoreCase(mapObject.type)) {
                float f = Float.parseFloat(mapObject.getDescription("dir"));
                Iterator it2 = BaseUnit.bE.iterator();
                while (it2.hasNext()) {
                    BaseUnit baseUnit = (BaseUnit) it2.next();
                    if ((baseUnit instanceof UnitEntity) && !baseUnit.isBuildingLocked() && mapObject.containsUnitPosition(baseUnit)) {
                        baseUnit.rotationSpeed = f;
                    }
                }
            }
            if ("fall".equalsIgnoreCase(mapObject.type)) {
                Iterator it3 = BaseUnit.bE.iterator();
                while (it3.hasNext()) {
                    BaseUnit baseUnit2 = (BaseUnit) it3.next();
                    if ((baseUnit2 instanceof UnitEntity) && !baseUnit2.isBuildingLocked() && mapObject.containsUnitPosition(baseUnit2)) {
                        baseUnit2.getUnitAICombatState();
                    }
                }
            }
            if ("set_team".equalsIgnoreCase(mapObject.type)) {
                int i2 = Integer.parseInt(mapObject.getDescription("team"));
                Iterator it4 = BaseUnit.bE.iterator();
                while (it4.hasNext()) {
                    BaseUnit baseUnit3 = (BaseUnit) it4.next();
                    if ((baseUnit3 instanceof UnitEntity) && mapObject.containsUnitPosition(baseUnit3)) {
                        baseUnit3.setUnitSelected(i2);
                    }
                }
            }
            if ("ai_allow_full_use".equalsIgnoreCase(mapObject.type)) {
                Iterator it5 = BaseUnit.bE.iterator();
                while (it5.hasNext()) {
                    BaseUnit baseUnit4 = (BaseUnit) it5.next();
                    if ((baseUnit4 instanceof UnitEntity) && mapObject.containsUnitPosition(baseUnit4)) {
                        ((UnitEntity) baseUnit4).isActive = false;
                    }
                }
            }
            if ("disable_unit_ai".equalsIgnoreCase(mapObject.type)) {
                Iterator it6 = BaseUnit.bE.iterator();
                while (it6.hasNext()) {
                    BaseUnit baseUnit5 = (BaseUnit) it6.next();
                    if ((baseUnit5 instanceof UnitEntity) && mapObject.containsUnitPosition(baseUnit5)) {
                        baseUnit5.isAIUnit = true;
                    }
                }
            }
        }
        Iterator it7 = BaseUnit.bE.iterator();
        while (it7.hasNext()) {
            BaseUnit baseUnit6 = (BaseUnit) it7.next();
            if (!baseUnit6.isStealth() && !(baseUnit6 instanceof Tree) && !baseUnit6.isBuildingLocked() && baseUnit6.unitTransportTarget == null && baseUnit6.parentEntity == null) {
                BaseUnit baseUnit7 = null;
                float f2 = 4900.0f;
                Iterator it8 = BaseUnit.bE.iterator();
                while (it8.hasNext()) {
                    BaseUnit baseUnit8 = (BaseUnit) it8.next();
                    if (baseUnit8.getUnitAIPathfindCost() && baseUnit6 != baseUnit8 && (baseUnit6.team == PlayerTeam.TEAM_ALL || baseUnit8.team.d(baseUnit6.team))) {
                        float fDistanceSq = Utility.distanceSq(baseUnit8.posX, baseUnit8.posY, baseUnit6.posX, baseUnit6.posY);
                        if (fDistanceSq < f2 && baseUnit8.getUnitHeight(baseUnit6, true)) {
                            baseUnit7 = baseUnit8;
                            f2 = fDistanceSq;
                        }
                    }
                }
                if (baseUnit7 != null) {
                    baseUnit7.tryTransportUnit(baseUnit6, true);
                }
            }
        }
        this.J.clear();
        Iterator it9 = gameEngine.tileMap.objectsLayer.mapObjects.iterator();
        while (it9.hasNext()) {
            MapObject mapObject2 = (MapObject) it9.next();
            if (!"team_info".equalsIgnoreCase(mapObject2.type) && !"point".equalsIgnoreCase(mapObject2.type) && !"camera_pan".equalsIgnoreCase(mapObject2.type) && !"camera_start".equalsIgnoreCase(mapObject2.name) && !"map_info".equalsIgnoreCase(mapObject2.name) && !"attack_point".equalsIgnoreCase(mapObject2.name) && !"rotate".equalsIgnoreCase(mapObject2.type) && !"fall".equalsIgnoreCase(mapObject2.type) && !"set_team".equalsIgnoreCase(mapObject2.type) && !"ai_allow_full_use".equalsIgnoreCase(mapObject2.type) && !"disable_unit_ai".equalsIgnoreCase(mapObject2.type) && !"info".equalsIgnoreCase(mapObject2.type)) {
                if (mapObject2.properties == null) {
                    c("Error: Skipping trigger:" + mapObject2.name + " - no properties found");
                } else {
                    MapTrigger mapTriggerA = TriggerFactory.a(this, mapObject2);
                    if (mapTriggerA != null) {
                        this.J.add(mapTriggerA);
                    }
                }
            }
        }
        Iterator it10 = this.J.iterator();
        while (it10.hasNext()) {
            MapTrigger mapTrigger = (MapTrigger) it10.next();
            String strB = mapTrigger.b("activateIds");
            if (strB == null) {
                strB = mapTrigger.b("alsoActivate");
            }
            if (strB != null) {
                for (String str : strB.split(",")) {
                    MapTrigger mapTriggerD = d(str);
                    if (mapTriggerD == null) {
                        mapTrigger.g("linkedTo target not found: " + strB);
                        GameEngine.logInfo("Possible IDs:");
                        Iterator it11 = this.J.iterator();
                        while (it11.hasNext()) {
                            MapTrigger mapTrigger2 = (MapTrigger) it11.next();
                            if (mapTrigger2.b != null) {
                                GameEngine.logInfo(mapTrigger2.b);
                            }
                        }
                        GameEngine.logInfo("--------");
                    } else {
                        mapTriggerD.d.a(mapTrigger);
                    }
                }
            }
            String strB2 = mapTrigger.b("whenActivatedIds");
            if (strB2 == null) {
                strB2 = mapTrigger.b("activatedBy");
            }
            if (strB2 != null) {
                for (String str2 : strB2.split(",")) {
                    MapTrigger mapTriggerD2 = d(str2);
                    if (mapTriggerD2 == null) {
                        mapTrigger.g("linkedFrom target not found: " + str2);
                    } else {
                        mapTrigger.d.a(mapTriggerD2);
                    }
                }
            }
            String strB3 = mapTrigger.b("deactivatedBy");
            if (strB3 != null) {
                for (String str3 : strB3.split(",")) {
                    MapTrigger mapTriggerD3 = d(str3);
                    if (mapTriggerD3 == null) {
                        mapTrigger.g("deactivatedBy: target not found: " + str3);
                    } else {
                        mapTrigger.e.a(mapTriggerD3);
                    }
                }
            }
        }
        GameEngine.logInfo("Found " + this.J.size() + " map triggers");
        Iterator it12 = this.J.iterator();
        while (it12.hasNext()) {
            MapTrigger mapTrigger3 = (MapTrigger) it12.next();
            for (String str4 : mapTrigger3.t.getUnvisitedPropertyNames()) {
                mapTrigger3.g("Key was not used: " + str4);
            }
        }
        c();
    }

    public void c() {
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            MapTrigger mapTrigger = (MapTrigger) it.next();
            if (mapTrigger.g == TriggerType.objective) {
                boolean z = false;
                Iterator it2 = this.g.iterator();
                while (it2.hasNext()) {
                    if (((m) it2.next()).a == mapTrigger) {
                        z = true;
                    }
                }
                if (!z) {
                    m mVar = new m();
                    mVar.a = mapTrigger;
                    this.g.add(mVar);
                    GameEngine.logInfo("Found objective: " + mVar.a());
                }
            }
        }
    }

    public static void c(String str) {
        GameEngine.getInstance();
        GameEngine.setKeyState("MissionEngine", str);
        NetworkEngine.g(str);
    }

    public MapTrigger d(String str) {
        String strTrim = str.trim();
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            MapTrigger mapTrigger = (MapTrigger) it.next();
            if (mapTrigger.b != null && mapTrigger.b.equalsIgnoreCase(strTrim)) {
                return mapTrigger;
            }
        }
        return null;
    }

    public MapTrigger e(String str) {
        String strTrim = str.trim();
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            MapTrigger mapTrigger = (MapTrigger) it.next();
            if (mapTrigger.c.equalsIgnoreCase(strTrim)) {
                return mapTrigger;
            }
        }
        return null;
    }

    public PointF f(String str) {
        MapObjectLayer mapObjectLayer = GameEngine.getInstance().tileMap.objectsLayer;
        if (mapObjectLayer != null) {
            Iterator it = mapObjectLayer.mapObjects.iterator();
            while (it.hasNext()) {
                MapObject mapObject = (MapObject) it.next();
                if ("point".equalsIgnoreCase(mapObject.type) && mapObject.normalizedName != null && mapObject.normalizedName.equalsIgnoreCase(str)) {
                    this.K.a(mapObject.x, mapObject.y);
                    return this.K;
                }
            }
            return null;
        }
        return null;
    }

    public void a(float f) {
        GameEngine.getInstance();
    }

    public void b(float f) {
        g gVarD;
        i iVarC;
        String strB;
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.i) {
            Iterator it = this.J.iterator();
            while (it.hasNext()) {
                MapTrigger mapTrigger = (MapTrigger) it.next();
                if (mapTrigger.g == TriggerType.mapText && mapTrigger.j) {
                    float fB = mapTrigger.b() - gameEngine.mapHeight;
                    float fC = mapTrigger.c() - gameEngine.worldWidth;
                    float f2 = fB * gameEngine.cameraDragStartY;
                    float f3 = fC * gameEngine.cameraDragStartY;
                    float f4 = f2 + mapTrigger.w;
                    float f5 = f3 + mapTrigger.x;
                    if (mapTrigger.C) {
                        EffectManager.effectTemplates[9].drawSprite(2, f4, f5, mapTrigger.B);
                        f5 -= r0.c - 2;
                    }
                    if (mapTrigger.z != null && (strB = mapTrigger.z.b()) != null && !strB.equals(VariableScope.nullOrMissingString)) {
                        gameEngine.graphicsEngine2.a(strB, f4, f5, mapTrigger.B);
                    }
                }
            }
        }
        if (this.k && !this.N) {
            boolean z = false;
            this.B = Utility.trim(this.B, f);
            if (this.B == 0.0f && this.A != 0.0f) {
                this.A = Utility.trim(this.A, f);
                z = true;
            }
            if (1 != 0) {
                if (z) {
                    int iK = (int) (23.0f + (this.E.k() / 2.0f));
                    gameEngine.graphicsEngine2.a("- Wave " + this.r + " -", gameEngine.cameraShakeX / 2.0f, iK, this.E);
                    if (this.s != null) {
                        gameEngine.graphicsEngine2.a(this.s, gameEngine.cameraShakeX / 2.0f, iK + this.E.k() + 2.0f, this.F);
                    }
                } else {
                    int iK2 = (int) (23.0f + (this.G.k() / 2.0f));
                    String str = "Wave " + (this.r + 1) + " in " + Utility.formatSize(String.valueOf((int) (this.z / 60.0d)), 3);
                    if (this.m) {
                        str = "Defeat - Wave " + this.r;
                    }
                    gameEngine.graphicsEngine2.a(str, gameEngine.cameraShakeX / 2.0f, iK2, this.G);
                    if (this.t == null) {
                        if (!this.l) {
                            iVarC = b(false);
                        } else {
                            iVarC = c(false);
                        }
                        this.t = iVarC.toString();
                    }
                    gameEngine.graphicsEngine2.a(this.t, gameEngine.cameraShakeX / 2.0f, iK2 + this.G.k() + 2.0f, this.H);
                }
            }
        }
        if (this.k && this.N && (gVarD = d()) != null) {
            int i = gVarD.e - (gameEngine.lastTick / 1000);
            int iK3 = (int) (23.0f + (this.G.k() / 2.0f));
            String str2 = "Wave " + (this.r + 1) + " in " + Utility.formatSize(String.valueOf(i), 3);
            if (this.m) {
                str2 = "Defeat - Wave " + this.r;
            }
            gameEngine.graphicsEngine2.a(str2, gameEngine.cameraShakeX / 2.0f, iK3, this.G);
            String str3 = gVarD.f;
            if (str3 != null) {
                gameEngine.graphicsEngine2.a(str3, gameEngine.cameraShakeX / 2.0f, iK3 + this.G.k() + 2.0f, this.H);
            }
        }
    }

    public void g(String str) {
        GameEngine.logInfo("Loading survival waves");
        this.N = true;
        int i = 0;
        int i2 = 0;
        for (String str2 : str.split("\n")) {
            i2++;
            g gVar = new g(this);
            if (gVar.a(str2)) {
                gVar.e = i + ((int) gVar.d);
                i = gVar.e;
                GameEngine.logInfo("Adding wave " + i2 + " at " + gVar.e);
                this.O.add(gVar);
            }
        }
    }

    public g d() {
        if (this.r < this.O.size()) {
            return (g) this.O.get(this.r);
        }
        return null;
    }

    public void e() {
        this.R = true;
        this.P.a((PointF) this.D.get(Utility.getDeterministicRandomIntInRange(0, this.D.size() - 1, this.r)));
    }

    public void f() {
        this.S.clear();
        a(this.S, "scout", 0.7f);
        a(this.S, UnitTypeEnum.tank, 2.1f);
        a(this.S, "mechGun", 1.0f);
        a(this.S, "lightGunship", 2.8f);
        a(this.S, UnitTypeEnum.hoverTank, 1.9f);
        a(this.S, UnitTypeEnum.helicopter, 0.8f);
        a(this.S, UnitTypeEnum.heavyTank, 1.0f);
        a(this.S, UnitTypeEnum.heavyHoverTank, 0.8f);
        a(this.S, UnitTypeEnum.gunShip, 0.7f);
        a(this.S, "plasmaTank", 0.6f);
        a(this.S, "missileAirship", 0.4f);
        this.T.clear();
        a(this.T, UnitTypeEnum.experimentalTank, 1.0f);
        a(this.T, UnitTypeEnum.experimentalHoverTank, 0.5f);
    }

    public void a(ArrayList arrayList, String str, float f) {
        a(arrayList, CustomUnitConfig.s(str), f);
    }

    public void a(ArrayList arrayList, UnitType unitType, float f) {
        if (unitType == null) {
            unitType = UnitTypeEnum.tank;
        }
        UnitType unitTypeC = CustomUnitConfig.c(unitType);
        if (unitTypeC != null) {
            unitType = unitTypeC;
        }
        k kVar = new k(this);
        kVar.a = unitType;
        kVar.b = f;
        arrayList.add(kVar);
    }

    public void a(i iVar, int i, float f) {
        if (i < 0) {
            i = 0;
        }
        int size = this.S.size();
        if (size == 0) {
            GameEngine.getScaledValue("error maxTypeNum: " + size);
            return;
        }
        k kVar = (k) this.S.get(i % size);
        int iCreateAndOpenFile = (int) Utility.createAndOpenFile((int) ((i + 3) * 0.5d * kVar.b * f), 0.8f);
        if (iCreateAndOpenFile < 1) {
            iCreateAndOpenFile = 1;
        }
        iVar.b(kVar.a, iCreateAndOpenFile);
    }

    public i b(boolean z) {
        i iVar = new i(this);
        boolean z2 = false;
        if (this.u > 50 && (this.u + 1) % 100 == 0) {
            int size = this.T.size();
            int i = this.u / 100;
            if (size == 0) {
                GameEngine.getScaledValue("error maxTypeNum: " + size);
            } else {
                k kVar = (k) this.T.get(i % size);
                int i2 = (int) (i * kVar.b);
                if (i2 < 1) {
                    i2 = 1;
                }
                iVar.b(kVar.a, i2);
            }
            z2 = true;
        }
        int i3 = 0;
        if (this.y > 0) {
            i3 = this.y;
        }
        a(iVar, this.u + i3, 1.0f);
        if (this.u > 15 && !z2) {
            a(iVar, ((int) ((this.u + i3) * 1.1f)) - 11, 0.5f);
        }
        if (z) {
            this.u++;
            this.v++;
        }
        return iVar;
    }

    public i c(boolean z) {
        i iVar = new i(this);
        iVar.a = false;
        int i = this.v;
        UnitTypeEnum unitTypeEnum = null;
        if (this.p) {
            unitTypeEnum = UnitTypeEnum.ladybug;
        } else {
            if (this.u == 0) {
                i++;
                unitTypeEnum = UnitTypeEnum.tank;
            }
            if (this.u == 1) {
                unitTypeEnum = UnitTypeEnum.hoverTank;
            }
            if (this.u == 2) {
                unitTypeEnum = UnitTypeEnum.helicopter;
            }
            if (this.u == 3) {
                i = this.w;
                unitTypeEnum = UnitTypeEnum.heavyTank;
            }
            if (this.u == 4) {
                i = this.w;
                unitTypeEnum = UnitTypeEnum.heavyHoverTank;
                if (this.w % 2 == 0) {
                    unitTypeEnum = UnitTypeEnum.gunShip;
                }
            }
            if (this.u == 5) {
                iVar.a = true;
                i = 1;
                unitTypeEnum = UnitTypeEnum.experimentalTank;
            }
            if (z) {
                this.u++;
                boolean z2 = false;
                if (this.w == 1) {
                    if (this.u > 2) {
                        z2 = true;
                    }
                } else if (this.w < 5) {
                    if (this.u > 4) {
                        z2 = true;
                    }
                } else {
                    if (this.u > 5) {
                        z2 = true;
                    }
                    if (this.u > 4 && this.w % 2 == 0) {
                        z2 = true;
                    }
                }
                if (z2) {
                    this.u = 0;
                    this.v += 2;
                    this.w++;
                }
            }
        }
        iVar.a(unitTypeEnum, i);
        return iVar;
    }

    public void c(float f) {
        i iVarC;
        GameEngine gameEngine = GameEngine.getInstance();
        int i = gameEngine.lastTick;
        this.M = Utility.trim(this.M, f);
        if (gameEngine.gameStarted && gameEngine.reloadMap) {
            MapObject mapObject = null;
            if (gameEngine.tileMap.objectsLayer != null) {
                Iterator it = gameEngine.tileMap.objectsLayer.mapObjects.iterator();
                while (it.hasNext()) {
                    MapObject mapObject2 = (MapObject) it.next();
                    if ("camera_pan".equalsIgnoreCase(mapObject2.type) && this.L == Integer.parseInt(mapObject2.getPropertyOrDefault("index", "-1"))) {
                        mapObject = mapObject2;
                    }
                }
            }
            if (mapObject == null) {
                this.L = 0;
            } else {
                float worldWidth = mapObject.x;
                float worldHeight = mapObject.y;
                if (worldWidth < gameEngine.cameraShakeDecay + 2.0f) {
                    worldWidth = gameEngine.cameraShakeDecay + 2.0f;
                }
                if (worldHeight < gameEngine.cameraShakeTime + 2.0f) {
                    worldHeight = gameEngine.cameraShakeTime + 2.0f;
                }
                if (worldWidth > (gameEngine.tileMap.getWorldWidth() - gameEngine.cameraShakeDecay) - 2.0f) {
                    worldWidth = (gameEngine.tileMap.getWorldWidth() - gameEngine.cameraShakeDecay) - 2.0f;
                }
                if (worldHeight > (gameEngine.tileMap.getWorldHeight() - gameEngine.cameraShakeTime) - 2.0f) {
                    worldHeight = (gameEngine.tileMap.getWorldHeight() - gameEngine.cameraShakeTime) - 2.0f;
                }
                float angleBetweenPoints = Utility.getAngleBetweenPoints(gameEngine.worldHeight + gameEngine.cameraShakeDecay, gameEngine.screenWidth + gameEngine.cameraShakeTime, worldWidth, worldHeight);
                float fDistanceSq = Utility.distanceSq(gameEngine.worldHeight + gameEngine.cameraShakeDecay, gameEngine.screenWidth + gameEngine.cameraShakeTime, worldWidth, worldHeight);
                if (this.M == 0.0f && (fDistanceSq < 225.0f || gameEngine.cameraBoundsMaxX)) {
                    this.L++;
                    this.M = 50.0f;
                }
                float f2 = 0.45f * f;
                gameEngine.worldHeight += Utility.fastCos(angleBetweenPoints) * f2;
                gameEngine.screenWidth += Utility.fastSin(angleBetweenPoints) * f2;
                gameEngine.getKeyCode(gameEngine.worldHeight, gameEngine.screenWidth);
                gameEngine.clampCameraPosition();
            }
        }
        if (this.k) {
            if (!this.N) {
                if (!this.m) {
                    this.z = Utility.trim(this.z, f);
                }
                if (this.z == 0.0f && !this.m) {
                    this.r++;
                    this.A = 180.0f;
                    PointF pointF = (PointF) this.D.get(Utility.getDeterministicRandomIntInRange(0, this.D.size() - 1, this.r));
                    if (!this.l) {
                        this.s = b(false).toString();
                        iVarC = b(true);
                    } else {
                        this.s = c(false).toString();
                        iVarC = c(true);
                    }
                    this.z = 1800.0f;
                    if (!this.l) {
                        if (this.y > 0) {
                            this.z -= (this.y * 3) * 60;
                        } else {
                            this.z -= (this.y * 9) * 60;
                        }
                    }
                    iVarC.a(pointF.a, pointF.b);
                    this.t = null;
                }
            } else if (!this.m) {
                g gVarD = d();
                if (gVarD != null) {
                    if (gVarD.e * 1000 < gameEngine.lastTick) {
                        gVarD.a();
                        this.r++;
                    }
                } else if (!gameEngine.isTouchDown && !gameEngine.replayEngine.j()) {
                    gameEngine.gameUI.startGameEndSequence();
                }
            }
        }
        if (this.j) {
            this.j = false;
            if (this.h != null) {
                gameEngine.isPointInScreenBounds("Briefing", this.h);
            }
        }
        if (i > this.b + 250) {
            this.b = i;
            a(i);
        }
        if (i > this.c + 1000) {
            this.c = i;
            if (h()) {
                h();
                h();
            }
            boolean z = false;
            if (gameEngine.playerTeam != null) {
                if (gameEngine.playerTeam.getTeamColorNameById()) {
                }
                if (gameEngine.playerTeam.addCredits()) {
                    z = true;
                }
            }
            if (!gameEngine.isTouchDown && !gameEngine.touchStartY && !gameEngine.replayEngine.j() && !z) {
                boolean z2 = true;
                boolean z3 = true;
                if (this.e == l.none) {
                    z2 = false;
                } else if (this.e == l.requiredObjectives) {
                    Iterator it2 = this.g.iterator();
                    while (it2.hasNext()) {
                        if (!((m) it2.next()).b()) {
                            z2 = false;
                        }
                    }
                } else if (gameEngine.playerTeam != null) {
                    Iterator it3 = BaseUnit.bE.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        BaseUnit baseUnit = (BaseUnit) it3.next();
                        if (gameEngine.playerTeam.c(baseUnit.team) && a(this.e, baseUnit)) {
                            z2 = false;
                            break;
                        }
                    }
                }
                if (this.f == l.none || this.f == l.requiredObjectives) {
                    z3 = false;
                } else if (gameEngine.playerTeam != null) {
                    Iterator it4 = BaseUnit.bE.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        BaseUnit baseUnit2 = (BaseUnit) it4.next();
                        if (gameEngine.playerTeam.d(baseUnit2.team) && a(this.f, baseUnit2)) {
                            z3 = false;
                            break;
                        }
                    }
                }
                if (z3 && !z2) {
                    gameEngine.gameUI.endGameSequence();
                }
                if (z2) {
                    gameEngine.gameUI.startGameEndSequence();
                    if (gameEngine.lastTick > 1500) {
                        gameEngine.settingsEngine.numberOfWins++;
                        gameEngine.settingsEngine.save();
                    }
                }
            }
            if (this.k && !this.m) {
                boolean z4 = true;
                Iterator it5 = BaseUnit.bE.iterator();
                while (it5.hasNext()) {
                    BaseUnit baseUnit3 = (BaseUnit) it5.next();
                    if ((baseUnit3 instanceof CommandCenter) || baseUnit3.isTargetable) {
                        if (!baseUnit3.isDestroyed && !baseUnit3.isStealth() && baseUnit3.team == gameEngine.playerTeam) {
                            z4 = false;
                        }
                    }
                }
                if (z4) {
                    this.m = true;
                    gameEngine.gameUI.endGameSequence();
                }
            }
        }
    }

    public boolean a(l lVar, BaseUnit baseUnit) {
        if (!(baseUnit instanceof UnitEntity) || baseUnit.isDestroyed || baseUnit.getUnitVersion() || lVar == l.none) {
            return false;
        }
        if (lVar == l.allUnitsAndBuildings) {
            return true;
        }
        if (lVar == l.allBuildings) {
            return baseUnit.isBuildingLocked();
        }
        if (lVar == l.commandCenter) {
            return (baseUnit instanceof CommandCenter) || baseUnit.isTargetable;
        }
        if (lVar == l.mainBuildings) {
            return baseUnit.isBuildingLocked() && baseUnit.isSelectable() && !(baseUnit instanceof TurretFactory) && !(baseUnit instanceof ResourceExtractor);
        }
        if (lVar == l.noConstructionOrTech) {
            if (baseUnit.isSelectable() || baseUnit.canMove()) {
                return true;
            }
            return false;
        }
        if (lVar == l.requiredObjectives) {
            return false;
        }
        return false;
    }

    public void h(String str) {
        GameEngine.logInfo("Map Script: " + str);
    }

    public void a(MapTrigger mapTrigger) {
        if (g()) {
            h("Activiated trigger:" + mapTrigger.a + " (id:" + mapTrigger.b + ")");
        }
    }

    public boolean g() {
        return a && GameEngine.getInstance().isNetworkGameActive;
    }

    public static void i(String str) {
        NetworkEngine.g("Map ScriptError: " + str);
    }

    public void a(int i) {
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            MapTrigger mapTrigger = (MapTrigger) it.next();
            if (mapTrigger.j && mapTrigger.q != -1 && i >= mapTrigger.k + mapTrigger.q) {
                mapTrigger.j = false;
                mapTrigger.u = false;
            }
            if (!mapTrigger.j && !mapTrigger.u && mapTrigger.d()) {
                mapTrigger.u = true;
            }
            if ((mapTrigger.j || mapTrigger.u) && mapTrigger.e.b()) {
                mapTrigger.j = false;
                mapTrigger.u = false;
                mapTrigger.m = true;
            }
            if (mapTrigger.j && mapTrigger.p > 0 && i >= mapTrigger.k + mapTrigger.p) {
                mapTrigger.u = true;
            }
            if (mapTrigger.u) {
                mapTrigger.u = false;
                try {
                    TriggerExecutor.a(this, mapTrigger);
                } catch (MapLoadException e) {
                    e.printStackTrace();
                    mapTrigger.g("Error activating trigger: " + e.getMessage());
                }
            }
        }
    }

    public boolean h() {
        boolean z;
        boolean z2 = false;
        GameEngine gameEngine = GameEngine.getInstance();
        BaseUnit[] baseUnitArrA = BaseUnit.bE.a();
        int size = BaseUnit.bE.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit.team == PlayerTeam.TEAM_ALL && (baseUnit instanceof UnitEntity) && baseUnit.isAlive() && !baseUnit.o()) {
                int i2 = 0;
                int size2 = BaseUnit.bE.size();
                while (true) {
                    if (i2 < size2) {
                        BaseUnit baseUnit2 = baseUnitArrA[i2];
                        if (!gameEngine.isSandboxMode()) {
                            z = baseUnit2.team == gameEngine.playerTeam;
                        } else {
                            z = !baseUnit2.team.isTeamSpectator;
                            if (baseUnit.isUnitIcon()) {
                                z = true;
                            }
                        }
                        if (baseUnit2.team != null && baseUnit2.team.teamId < 0) {
                            z = false;
                        }
                        if (!z || baseUnit2.team == baseUnit.team || !(baseUnit2 instanceof UnitEntity) || baseUnit2.isBuildingSelectable() || !baseUnit2.isAlive() || Utility.distanceSq(baseUnit2.posX, baseUnit2.posY, baseUnit.posX, baseUnit.posY) >= 28900.0f) {
                            i2++;
                        } else {
                            baseUnit.isSelectable(baseUnit2.team);
                            baseUnit.unitBuildProgress = 60.0f;
                            z2 = true;
                            break;
                        }
                    }
                }
            }
        }
        return z2;
    }
}
