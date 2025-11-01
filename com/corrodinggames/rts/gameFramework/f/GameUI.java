package com.corrodinggames.rts.gameFramework.f;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.ai.AIController;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.CommandType;
import com.corrodinggames.rts.game.units.EditorOrBuilder;
import com.corrodinggames.rts.game.units.PathfindingUtils;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitCommandType;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.a.AttackModeAction;
import com.corrodinggames.rts.game.units.a.AttackMoveAction;
import com.corrodinggames.rts.game.units.a.GuardUnitAction;
import com.corrodinggames.rts.game.units.a.MapPingToolAction;
import com.corrodinggames.rts.game.units.a.PatrolAction;
import com.corrodinggames.rts.game.units.a.PingMapAction;
import com.corrodinggames.rts.game.units.a.TeamChatToolAction;
import com.corrodinggames.rts.game.units.a.WrapperUnitAction;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfigParser;
import com.corrodinggames.rts.game.units.custom.LocaleString;
import com.corrodinggames.rts.game.units.custom.a.C0004g;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.d.FactoryQueueInterface;
import com.corrodinggames.rts.gameFramework.Command;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Serializable;
import com.corrodinggames.rts.gameFramework.SettingsEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.d.BuildPreview;
import com.corrodinggames.rts.gameFramework.d.Effect;
import com.corrodinggames.rts.gameFramework.d.EffectQuality;
import com.corrodinggames.rts.gameFramework.d.EffectType;
import com.corrodinggames.rts.gameFramework.f.a.MenuDialog;
import com.corrodinggames.rts.gameFramework.f.a.NinePatchStyle;
import com.corrodinggames.rts.gameFramework.f.a.UIElement;
import com.corrodinggames.rts.gameFramework.f.a.UIEvent;
import com.corrodinggames.rts.gameFramework.f.a.UIState;
import com.corrodinggames.rts.gameFramework.f.a.UIStyle;
import com.corrodinggames.rts.gameFramework.i.ModInfo;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.n.MissionEngine;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import com.corrodinggames.rts.gameFramework.utility.UnitList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.f.g */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/g.class */
public final class GameUI extends Serializable {

    /* renamed from: f */
    EditorOrBuilder editorOrBuilder;

    /* renamed from: g */
    public GameInterfaceRenderer interfaceRenderer;

    /* renamed from: h */
    public MessageManager messageManager;

    /* renamed from: i */
    public WarLogDisplay warLogDisplay;

    /* renamed from: j */
    public Leaderboard leaderboard;

    /* renamed from: k */
    public EndGameScreen endGameScreen;

    /* renamed from: v */
    double gameTime;

    /* renamed from: C */
    boolean isGamePaused;

    /* renamed from: D */
    boolean isDoubleClick;

    /* renamed from: E */
    float touchStartTime;

    /* renamed from: F */
    public float touchX;

    /* renamed from: G */
    public float touchY;

    /* renamed from: W */
    public BaseUnit lastSelectedUnit;

    /* renamed from: X */
    public float lastSelectionTime;

    /* renamed from: Y */
    public int selectionChangeCounter;

    /* renamed from: Z */
    public float selectionBoxStartTime;

    /* renamed from: aa */
    public BaseUnit selectedBuilder;

    /* renamed from: ac */
    public AbstractUnitAction currentAction;

    /* renamed from: ad */
    public int buildQueueId;

    /* renamed from: ae */
    public boolean isBuildingMode;

    /* renamed from: af */
    public float buildingRotation;

    /* renamed from: ag */
    public float buildingPlaceX;

    /* renamed from: ah */
    public float buildingPlaceY;

    /* renamed from: ai */
    public boolean isQueuedBuild;

    /* renamed from: aj */
    public float cameraShakeX;

    /* renamed from: ak */
    public float cameraShakeY;

    /* renamed from: al */
    public float cameraShakeIntensity;

    /* renamed from: am */
    public float cameraShakeDecay;

    /* renamed from: an */
    public float screenFlashIntensity;

    /* renamed from: ao */
    public float screenFlashDecay;

    /* renamed from: ap */
    public boolean isScreenFlashActive;

    /* renamed from: aq */
    public float screenFlashRed;

    /* renamed from: ar */
    public float screenFlashGreen;

    /* renamed from: as */
    public int screenFlashBlue;

    /* renamed from: au */
    public Paint unitHealthBarPaint;

    /* renamed from: av */
    public Paint unitHealthBarBackgroundPaint;

    /* renamed from: aw */
    public Paint unitShieldBarPaint;

    /* renamed from: ax */
    public Paint unitSelectionPaint;

    /* renamed from: ay */
    public Paint unitSelectionBorderPaint;

    /* renamed from: az */
    public Paint selectionBoxPaint;

    /* renamed from: aA */
    public Paint selectionBoxBorderPaint;

    /* renamed from: aB */
    public Paint rallyPointPaint;

    /* renamed from: aC */
    public Paint buildingPreviewPaint;

    /* renamed from: aD */
    public Paint buildingPreviewInvalidPaint;

    /* renamed from: aE */
    public Paint unitRangePaint;

    /* renamed from: aF */
    public Paint unitRangeBorderPaint;

    /* renamed from: aG */
    public Paint unitPathPaint;

    /* renamed from: aH */
    public Paint unitPathBorderPaint;

    /* renamed from: aI */
    public Paint unitTargetLinePaint;

    /* renamed from: aJ */
    public Paint unitTargetLineBorderPaint;

    /* renamed from: aK */
    Paint fogOfWarPaint;

    /* renamed from: aL */
    Paint minimapPaint;

    /* renamed from: aM */
    Paint minimapBorderPaint;

    /* renamed from: aN */
    Paint minimapUnitPaint;

    /* renamed from: aO */
    Paint minimapViewportPaint;

    /* renamed from: aP */
    Paint minimapViewportBorderPaint;

    /* renamed from: aQ */
    com.corrodinggames.rts.gameFramework.m.ag unitIconTexture;

    /* renamed from: aR */
    com.corrodinggames.rts.gameFramework.m.ag buildingIconTexture;

    /* renamed from: aS */
    com.corrodinggames.rts.gameFramework.m.ag effectIconTexture;

    /* renamed from: aT */
    public float tooltipDelay;

    /* renamed from: aX */
    int selectedUnitCount;

    /* renamed from: aZ */
    public boolean showDebugInfo;

    /* renamed from: bd */
    boolean isTooltipVisible;

    /* renamed from: be */
    float tooltipTimer;

    /* renamed from: bf */
    Paint tooltipBackgroundPaint;

    /* renamed from: bg */
    Paint tooltipBorderPaint;

    /* renamed from: bn */
    public Texture uiTexture1;

    /* renamed from: bo */
    public Texture uiTexture2;

    /* renamed from: bp */
    NinePatchStyle ninePatchStyle1;

    /* renamed from: bq */
    NinePatchStyle ninePatchStyle2;

    /* renamed from: br */
    NinePatchStyle ninePatchStyle3;

    /* renamed from: bs */
    NinePatchStyle ninePatchStyle4;

    /* renamed from: bt */
    NinePatchStyle ninePatchStyle5;

    /* renamed from: bu */
    NinePatchStyle ninePatchStyle6;

    /* renamed from: bG */
    String notAvailableInDemoText;

    /* renamed from: bH */
    String lockedText;

    /* renamed from: bI */
    LocaleString notEnoughResourcesText;

    /* renamed from: bJ */
    String cannotPlaceGeneralText;

    /* renamed from: bK */
    String cannotPlaceNeedsResourcePoolText;

    /* renamed from: bL */
    String cannotPlaceNeedsWaterText;
    private int cf;
    private int cg;
    private int ch;
    private float ci;

    /* renamed from: cj */
    private int privateInt4;
    private int ck;
    private int cl;
    public static boolean bR;

    /* renamed from: bW */
    long lastUpdateTime;

    /* renamed from: bX */
    boolean isFirstUpdate;

    /* renamed from: ca */
    public static BaseUnit lastSelectedNonBuilderUnit;

    /* renamed from: ce */
    static boolean selectionChanged;
    public static boolean a = false;
    public static boolean bO = false;
    public static boolean bP = false;
    public static boolean bQ = false;

    /* renamed from: cd */
    static int globalSelectionCounter = 1;
    public boolean b = true;
    public boolean c = false;
    public float d = 0.0f;
    public boolean e = false;

    /* renamed from: l */
    AttackMoveAction attackMoveAction = new AttackMoveAction();

    /* renamed from: m */
    GuardUnitAction guardUnitAction = new GuardUnitAction();

    /* renamed from: n */
    PatrolAction patrolAction = new PatrolAction();

    /* renamed from: o */
    AttackModeAction attackModeAction = new AttackModeAction();

    /* renamed from: p */
    public PingMapAction pingMapAction = new PingMapAction();

    /* renamed from: q */
    MapPingToolAction mapPingToolAction = new MapPingToolAction();

    /* renamed from: r */
    TeamChatToolAction teamChatToolAction = new TeamChatToolAction();

    /* renamed from: s */
    UIElement rootUIElement = new com.corrodinggames.rts.gameFramework.f.a.a();

    /* renamed from: t */
    boolean isUIInitialized = false;

    /* renamed from: u */
    public boolean isDraggingSelection = false;

    /* renamed from: w */
    float uiScale = 0.0f;

    /* renamed from: x */
    public float selectionBoxStartX = 0.0f;

    /* renamed from: y */
    public float selectionBoxStartY = 0.0f;

    /* renamed from: z */
    float selectionBoxMinWidth = 40.0f;

    /* renamed from: A */
    float selectionBoxMinHeight = 40.0f;

    /* renamed from: B */
    int lastTouchCount = 0;

    /* renamed from: H */
    boolean isMouseOverUI = false;

    /* renamed from: I */
    boolean isMousePressed = false;

    /* renamed from: J */
    boolean isRightMousePressed = false;

    /* renamed from: K */
    boolean isMiddleMousePressed = false;

    /* renamed from: L */
    boolean isKeyboardShiftPressed = false;

    /* renamed from: M */
    boolean isKeyboardCtrlPressed = false;

    /* renamed from: N */
    float mouseWorldX = 0.0f;

    /* renamed from: O */
    float mouseWorldY = 0.0f;

    /* renamed from: P */
    float mouseScreenX = 0.0f;

    /* renamed from: Q */
    float mouseScreenY = 0.0f;

    /* renamed from: R */
    float lastMouseX = 0.0f;

    /* renamed from: S */
    float lastMouseY = 0.0f;

    /* renamed from: T */
    boolean isInputDisabled = false;

    /* renamed from: U */
    boolean isSelectionBoxActive = false;

    /* renamed from: V */
    boolean isRightClickDrag = false;
    public final boolean ab = true;
    public final Paint at = new Paint();

    /* renamed from: aU */
    public float tooltipX = 0.0f;

    /* renamed from: aV */
    public float tooltipY = 0.0f;

    /* renamed from: aW */
    public float tooltipWidth = 0.0f;

    /* renamed from: aY */
    public float tooltipHeight = 0.0f;
    Texture ba = null;
    Texture bb = null;
    Texture bc = null;
    Texture bh = null;
    Texture bi = null;
    public Texture bj = null;
    public Texture bk = null;
    public Texture bl = null;
    Texture bm = null;
    final Rect bv = new Rect();
    final Rect bw = new Rect();
    final Rect bx = new Rect();
    final Rect by = new Rect();
    final Rect bz = new Rect();
    final Paint bA = new Paint();
    final Paint bB = new Paint();
    final Paint bC = new com.corrodinggames.rts.gameFramework.m.ag();
    public final Paint bD = new com.corrodinggames.rts.gameFramework.m.ag();
    final Paint bE = new com.corrodinggames.rts.gameFramework.m.ag();
    final Paint bF = new Paint();

    /* renamed from: bM */
    public ArrayList selectedUnits = new ArrayList();

    /* renamed from: bN */
    public boolean isUILoggingEnabled = false;

    /* renamed from: bS */
    UIEvent lastUIEvent = UIEvent.b(-1, -1);

    /* renamed from: bT */
    com.corrodinggames.rts.game.units.custom.e.f temporaryResources = new com.corrodinggames.rts.game.units.custom.e.f();

    /* renamed from: bU */
    long lastActionConfirmTime = -1;

    /* renamed from: bV */
    long lastActionCancelTime = -1;

    /* renamed from: bY */
    public UnitList tempUnitList = new UnitList();

    /* renamed from: bZ */
    public UnitList selectedUnitsList = new UnitList();

    /* renamed from: cb */
    Paint debugTextPaint = new Paint();

    /* renamed from: cc */
    Rect debugTextRect = new Rect();

    /* renamed from: a */
    public boolean shouldUseCircleSelect() {
        if (GameEngine.isIOSVersion()) {
            return false;
        }
        return GameEngine.getInstance().settingsEngine.shouldUseCircleSelect;
    }

    /* renamed from: b */
    float calculateUIWidth() {
        return Math.min(this.uiScale * 2.5f, 290.0f) + 10.0f;
    }

    /* renamed from: c */
    float calculateCameraOpacity() {
        GameEngine gameEngine = GameEngine.getInstance();
        float f = 0.7f;
        if (GameEngine.isPCVersion()) {
            f = 0.9f;
        }
        if (gameEngine.cameraDragStartY < 1.0f) {
            float f2 = gameEngine.cameraDragStartY;
            if (f2 < 0.4d) {
                f2 = 0.4f;
            }
            f *= f2;
        }
        return f;
    }

    /* renamed from: a */
    public void showInfoMessageWithPriority(String str, int i) {
        this.interfaceRenderer.a(str, i);
    }

    /* renamed from: b */
    public void showMessageWithPriority(String str, int i) {
        this.interfaceRenderer.b(str, i);
    }

    /* renamed from: a */
    public void showInfoMessage(String str) {
        this.interfaceRenderer.a(str);
    }

    /* renamed from: b */
    public void showMediumPriorityMessage(String str) {
        this.interfaceRenderer.a(str, 100);
    }

    /* renamed from: c */
    public void showHighPriorityMessage(String str) {
        this.interfaceRenderer.a(str, 50);
    }

    /* renamed from: d */
    public void showDebugMessage(String str) {
        this.interfaceRenderer.a(str, 5);
    }

    /* renamed from: d */
    public void resetMouseState() {
        this.isSelectionBoxActive = false;
        this.isRightClickDrag = false;
        this.isMousePressed = false;
    }

    /* renamed from: a */
    public boolean isWorldClickAllowedAt(float f, float f2) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!bO || this.interfaceRenderer.showInfoText) {
            return f < gameEngine.cameraZoom - gameEngine.cameraZoomVelocity;
        }
        if (gameEngine.minimap.screenToWorld(f, f2) != null) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public void initializeLocalizedStrings() {
        if (this.interfaceRenderer != null) {
            this.interfaceRenderer.initializeStrings();
        }
    }

    /* renamed from: a */
    public void toggleGameAndUIState(boolean z) {
        if (z) {
            this.interfaceRenderer.j();
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        this.interfaceRenderer.k();
        clearCurrentAction();
        this.isDraggingSelection = false;
        this.c = false;
        this.d = 0.0f;
        this.selectedUnits.clear();
        if (!z) {
            gameEngine.gameSpeed = 1.0f;
            gameEngine.isGameThreadRunning = false;
            gameEngine.isGameStarted = false;
            gameEngine.isNetworkGameActive = false;
            gameEngine.isNetworkServer = false;
        }
        if (gameEngine.isNetworkConnected() && gameEngine.canStartNewGame()) {
            gameEngine.isGameStarted = gameEngine.networkEngine.p;
        }
        an.a();
        notifySelectionChanged();
    }

    /* renamed from: f */
    public void setupInterfaceFlags() {
        bO = false;
        bP = false;
        bQ = false;
        if (GameEngine.isPCVersion()) {
            bO = true;
            bP = true;
            a = true;
            bQ = true;
        }
        if (GameEngine.isPCVersionStatic2) {
            bO = true;
            bP = true;
            bQ = true;
        }
        if (GameEngine.isDesktopVersion() && !GameEngine.getInstance().settingsEngine.isClassicInterfaceEnabled) {
            bO = true;
            bP = true;
            bQ = true;
        }
    }

    /* renamed from: a */
    public void initializeUIResources(Context context) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (GameEngine.logInfo()) {
            this.isUILoggingEnabled = true;
        }
        setupInterfaceFlags();
        this.notAvailableInDemoText = Locale.get("gui.notAvailableInDemoText", new Object[0]);
        this.lockedText = "Locked";
        this.notEnoughResourcesText = LocaleString.b("gui.notEnoughResources");
        this.cannotPlaceGeneralText = Locale.get("gui.cannotPlace.general", new Object[0]);
        this.cannotPlaceNeedsResourcePoolText = Locale.get("gui.cannotPlace.needsResourcePool", new Object[0]);
        this.cannotPlaceNeedsWaterText = Locale.get("gui.cannotPlace.needsWater", new Object[0]);
        this.interfaceRenderer = new GameInterfaceRenderer(gameEngine, this);
        initializeLocalizedStrings();
        this.messageManager = new MessageManager(gameEngine, this);
        this.warLogDisplay = new WarLogDisplay(gameEngine);
        this.leaderboard = new Leaderboard(gameEngine, this);
        this.endGameScreen = new EndGameScreen();
        if (GameEngine.isAndroidVersion()) {
            this.b = true;
        }
        this.ba = gameEngine.graphicsEngine2.a(R.drawable.button_no);
        this.bb = gameEngine.graphicsEngine2.a(R.drawable.button_yes);
        this.bc = gameEngine.graphicsEngine2.a(R.drawable.button_more);
        this.tooltipBackgroundPaint = new Paint();
        this.tooltipBackgroundPaint.d(true);
        this.tooltipBorderPaint = new Paint();
        this.tooltipBorderPaint.d(true);
        this.tooltipBorderPaint.a(40, 255, 255, 255);
        this.bh = gameEngine.graphicsEngine2.a(R.drawable.button_add);
        this.bi = gameEngine.graphicsEngine2.a(R.drawable.button_subtract);
        this.bj = gameEngine.graphicsEngine2.a(R.drawable.icon_rally);
        this.uiTexture1 = gameEngine.graphicsEngine2.a(R.drawable.rounded_glow_button);
        this.uiTexture2 = gameEngine.graphicsEngine2.a(R.drawable.rounded_white_button);
        this.ninePatchStyle1 = new NinePatchStyle(this.uiTexture1, 32, 27);
        this.ninePatchStyle2 = new NinePatchStyle(gameEngine.graphicsEngine2.a(R.drawable.rounded_glow_highlight_button), 32, 27);
        this.ninePatchStyle3 = this.ninePatchStyle1.clone();
        this.ninePatchStyle3.v = this.ninePatchStyle2;
        this.ninePatchStyle4 = new NinePatchStyle(gameEngine.graphicsEngine2.a(R.drawable.rounded_dark_box), 32, 27);
        this.ninePatchStyle5 = new NinePatchStyle(gameEngine.graphicsEngine2.a(R.drawable.rounded_dark_box_titled), 36, 36);
        this.ninePatchStyle5.r = new NinePatchStyle(gameEngine.graphicsEngine2.a(R.drawable.rounded_shadow), 36, 36);
        this.ninePatchStyle5.f = true;
        this.ninePatchStyle6 = new NinePatchStyle(gameEngine.graphicsEngine2.a(R.drawable.rounded_green), 36, 36);
        this.ninePatchStyle6.r = this.ninePatchStyle5.r;
        this.ninePatchStyle6.u = 20;
        this.bk = gameEngine.graphicsEngine2.a(R.drawable.icon_upgrade);
        this.bl = gameEngine.graphicsEngine2.a(R.drawable.metal_dark, false);
        this.bm = gameEngine.graphicsEngine2.a(R.drawable.touch_indicator, false);
        UIStyle.b();
        this.bE.a(145, 0, 175, 0);
        this.bE.a(6.0f);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.bE);
        this.bD.a(true);
        this.unitHealthBarPaint = new Paint();
        this.unitHealthBarBackgroundPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitHealthBarBackgroundPaint.a(255, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 0);
        this.unitHealthBarBackgroundPaint.a(true);
        this.unitHealthBarBackgroundPaint.c(true);
        this.unitHealthBarBackgroundPaint.a(Typeface.a(Typeface.c, 1));
        gameEngine.drawUnitOnMap(this.unitHealthBarBackgroundPaint, 20.0f);
        this.unitHealthBarBackgroundPaint.a(Paint.Align.LEFT);
        this.unitSelectionBorderPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitSelectionBorderPaint.a(255, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 0);
        this.unitSelectionBorderPaint.a(true);
        this.unitSelectionBorderPaint.c(true);
        this.unitSelectionBorderPaint.a(Typeface.a(Typeface.c, 1));
        gameEngine.drawUnitOnMap(this.unitSelectionBorderPaint, 18.0f);
        this.unitSelectionBorderPaint.a(Paint.Align.LEFT);
        this.unitShieldBarPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitShieldBarPaint.a(this.unitHealthBarBackgroundPaint);
        this.unitShieldBarPaint.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 0);
        this.unitSelectionPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitSelectionPaint.b(Color.a(100, 0, 0, 0));
        this.unitSelectionPaint.a(Paint.Style.FILL_AND_STROKE);
        this.selectionBoxPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.selectionBoxPaint.a(100, 30, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 30);
        this.selectionBoxPaint.a(Paint.Align.LEFT);
        this.selectionBoxPaint.c(true);
        this.selectionBoxPaint.a(true);
        gameEngine.drawUnitOnMap(this.selectionBoxPaint, 12.0f);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.selectionBoxPaint);
        this.buildingPreviewPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        if (this.isUILoggingEnabled) {
            this.buildingPreviewPaint.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE);
        } else {
            this.buildingPreviewPaint.a(255, 30, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 30);
        }
        this.buildingPreviewPaint.a(Paint.Align.CENTER);
        this.buildingPreviewPaint.c(true);
        this.buildingPreviewPaint.a(true);
        gameEngine.drawUnitOnMap(this.buildingPreviewPaint, 12.0f);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.buildingPreviewPaint);
        GameEngine.logInfo("smallTextPaint size: " + this.buildingPreviewPaint.k());
        this.rallyPointPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.rallyPointPaint.a(this.buildingPreviewPaint);
        gameEngine.drawUnitOnMap(this.rallyPointPaint, 10.0f);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.rallyPointPaint);
        this.selectionBoxBorderPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.selectionBoxBorderPaint.a(this.buildingPreviewPaint);
        gameEngine.drawUnitOnMap(this.selectionBoxBorderPaint, 8.0f);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.selectionBoxBorderPaint);
        this.buildingPreviewInvalidPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        if (this.isUILoggingEnabled) {
            this.buildingPreviewInvalidPaint.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE);
        } else {
            this.buildingPreviewInvalidPaint.a(255, 30, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 30);
        }
        this.buildingPreviewInvalidPaint.a(Paint.Align.CENTER);
        this.buildingPreviewInvalidPaint.c(true);
        this.buildingPreviewInvalidPaint.a(true);
        gameEngine.drawUnitOnMap(this.buildingPreviewInvalidPaint, 20.0f);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.buildingPreviewInvalidPaint);
        this.unitRangePaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitRangePaint.a(255, 30, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 30);
        this.unitRangePaint.a(Paint.Align.CENTER);
        this.unitRangePaint.c(true);
        this.unitRangePaint.a(true);
        gameEngine.drawUnitOnMap(this.unitRangePaint, 20.0f);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.unitRangePaint);
        this.unitTargetLinePaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitTargetLinePaint.a(150, 20, 20, 20);
        gameEngine.getStackTraceString(this.unitTargetLinePaint);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.unitTargetLinePaint);
        this.unitRangeBorderPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitRangeBorderPaint.a(this.buildingPreviewInvalidPaint);
        this.unitRangeBorderPaint.a(255, 128, 0, 0);
        gameEngine.drawUnitOnMap(this.unitRangeBorderPaint, 14.0f);
        this.unitRangeBorderPaint.a(Paint.Align.CENTER);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.unitRangeBorderPaint);
        this.unitPathPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitPathPaint.a(this.unitRangeBorderPaint);
        this.unitPathPaint.a(255, 220, 222, 49);
        this.unitPathBorderPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitPathBorderPaint.a(this.buildingPreviewInvalidPaint);
        gameEngine.drawUnitOnMap(this.unitPathBorderPaint, 12.0f);
        this.unitPathBorderPaint.a(125, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE);
        this.unitPathBorderPaint.a(Paint.Align.CENTER);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.unitPathBorderPaint);
        this.unitIconTexture = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitIconTexture.b(-16777216);
        this.unitIconTexture.a(true);
        this.unitIconTexture.c(true);
        this.unitIconTexture.a(Typeface.a(Typeface.c, 0));
        gameEngine.drawUnitOnMap(this.unitIconTexture, 14.0f);
        this.buildingIconTexture = new com.corrodinggames.rts.gameFramework.m.ag();
        this.buildingIconTexture.a(this.unitIconTexture);
        this.buildingIconTexture.a(Typeface.a(Typeface.c, 1));
        gameEngine.drawUnitOnMap(this.buildingIconTexture, 16.0f);
        this.effectIconTexture = new com.corrodinggames.rts.gameFramework.m.ag();
        this.effectIconTexture.a(this.buildingIconTexture);
        this.effectIconTexture.b(Color.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_RADIO_SERVICE, 63, 80));
        gameEngine.drawUnitOnMap(this.effectIconTexture, 16.0f);
        this.fogOfWarPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.fogOfWarPaint.b(-16777216);
        this.fogOfWarPaint.a(Paint.Align.CENTER);
        this.fogOfWarPaint.a(true);
        this.fogOfWarPaint.c(true);
        this.fogOfWarPaint.a(Typeface.a(Typeface.c, 0));
        gameEngine.drawUnitOnMap(this.fogOfWarPaint, 20.0f);
        this.minimapPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.minimapPaint.b(-1);
        this.minimapPaint.c(160);
        if (GameEngine.isPCVersion()) {
            this.minimapPaint.c(140);
        }
        gameEngine.getStackTraceString(this.minimapPaint);
        this.minimapBorderPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.minimapBorderPaint.b(-16777216);
        this.minimapBorderPaint.c(210);
        gameEngine.getStackTraceString(this.minimapBorderPaint);
        this.minimapViewportBorderPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.minimapViewportBorderPaint.b(-7829368);
        this.minimapViewportBorderPaint.c(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE);
        this.minimapViewportBorderPaint.a(Paint.Style.STROKE);
        this.minimapViewportBorderPaint.a(1.0f);
        gameEngine.getStackTraceString(this.minimapViewportBorderPaint);
        this.minimapUnitPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.minimapUnitPaint.b(-16711936);
        this.minimapUnitPaint.c(80);
        this.minimapUnitPaint.a(Paint.Style.FILL);
        this.minimapUnitPaint.a(4.0f);
        gameEngine.getStackTraceString(this.minimapUnitPaint);
        this.minimapViewportPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.minimapViewportPaint.b(Color.a(120, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, 167, 49));
        this.minimapViewportPaint.a(Paint.Style.FILL);
        this.minimapViewportPaint.a(8.0f);
        gameEngine.getStackTraceString(this.minimapViewportPaint);
        this.unitTargetLineBorderPaint = new com.corrodinggames.rts.gameFramework.m.ag();
        this.unitTargetLineBorderPaint.c(true);
        this.unitTargetLineBorderPaint.a(true);
        gameEngine.drawUnitOnMap(this.unitTargetLineBorderPaint, 12.0f);
        com.corrodinggames.rts.gameFramework.m.ag.b(this.unitTargetLineBorderPaint);
    }

    /* renamed from: g */
    public void clearMessages() {
        this.messageManager.clear();
        this.warLogDisplay.b();
        this.isFirstUpdate = false;
    }

    /* renamed from: a */
    public void updateInput(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.gameTime += f;
        this.tooltipX = Utility.trim(this.tooltipX, f);
        this.tooltipY = Utility.trim(this.tooltipY, f);
        this.tooltipHeight = Utility.trim(this.tooltipHeight, 0.08f * f);
        this.tooltipWidth = Utility.trim(this.tooltipWidth, f);
        this.touchStartTime += f;
        this.tooltipDelay += 0.05f * f;
        if (this.tooltipDelay > 1.0f) {
            this.tooltipDelay -= 1.0f;
            if (this.tooltipDelay > 1.0f) {
                this.tooltipDelay = 0.0f;
            }
        }
        gameEngine.pinchStartZoom = 4.0f * this.tooltipHeight;
        float f2 = 1.0f * f;
        if (!this.isMousePressed) {
            float f3 = this.lastMouseX * f;
            float f4 = this.lastMouseY * f;
            float fMin = Utility.min(80.0f, f3);
            float fMin2 = Utility.min(80.0f, f4);
            gameEngine.worldHeight += fMin;
            gameEngine.screenWidth += fMin2;
        } else {
            f2 *= 4.0f;
        }
        float fDistance = Utility.distance(0.0f, 0.0f, this.lastMouseX, this.lastMouseY);
        float angleBetweenPoints = Utility.getAngleBetweenPoints(0.0f, 0.0f, this.lastMouseX, this.lastMouseY);
        if (fDistance > 30.0f) {
            fDistance = 30.0f;
        }
        float fTrim = Utility.trim(fDistance, f2);
        this.lastMouseX = Utility.fastCos(angleBetweenPoints) * fTrim;
        this.lastMouseY = Utility.fastSin(angleBetweenPoints) * fTrim;
        this.showDebugInfo = false;
        this.isMousePressed = gameEngine.clearGameCaches() && gameEngine.gameModeEnabled[0] && this.tooltipX == 0.0f;
        if (this.tooltipY != 0.0f) {
            if (!this.isMousePressed) {
                this.tooltipY = 0.0f;
            }
            this.isMousePressed = false;
            this.isMouseOverUI = false;
        }
        boolean z = false;
        if (this.tooltipWidth > 0.0f) {
            z = true;
        }
        if (gameEngine.clearGameCaches() && gameEngine.pauseGame() > 1) {
            z = true;
            this.tooltipWidth = 4.0f;
        }
        if (z) {
            this.isMousePressed = false;
            this.isMouseOverUI = false;
            this.isInputDisabled = false;
            this.uiScale = 0.0f;
        }
        this.isKeyboardCtrlPressed = false;
        this.isKeyboardShiftPressed = gameEngine.resumeGame() > gameEngine.cameraShakeX;
        this.isSelectionBoxActive = !this.isMousePressed && this.isMouseOverUI;
        this.isRightClickDrag = this.isMousePressed && !this.isMouseOverUI;
        if (GameEngine.isPCVersion() && gameEngine.settingsEngine.isMouseSupportEnabled) {
            this.selectionBoxMinWidth = gameEngine.resumeGame();
            this.selectionBoxMinHeight = gameEngine.getBuildingCount();
        }
        if (!this.isMousePressed && !this.isSelectionBoxActive) {
            this.isDoubleClick = false;
        }
        if (this.isMousePressed) {
            this.uiScale += f;
            this.selectionBoxStartX = gameEngine.drawTextWithShadow(0);
            this.selectionBoxStartY = gameEngine.getScaledValue(0);
            this.selectionBoxMinWidth = this.selectionBoxStartX;
            this.selectionBoxMinHeight = this.selectionBoxStartY;
            this.lastTouchCount = gameEngine.d(0);
            this.isGamePaused = isWorldClickAllowedAt(this.selectionBoxStartX, this.selectionBoxStartY);
            boolean z2 = false;
            if (this.isGamePaused && !this.isMouseOverUI) {
                if (this.touchStartTime < 30.0f) {
                    float fDistanceSq = Utility.distanceSq(this.touchX, this.touchY, this.selectionBoxStartX, this.selectionBoxStartY);
                    float f5 = 10.0f * gameEngine.cameraY;
                    if (GameEngine.isAndroidVersion()) {
                        f5 = (float) (f5 * 1.5d);
                    }
                    if (fDistanceSq < f5 * f5) {
                        z2 = true;
                    }
                }
                this.touchStartTime = 0.0f;
                this.touchX = this.selectionBoxStartX;
                this.touchY = this.selectionBoxStartY;
            }
            if (z2) {
                this.isDoubleClick = true;
            }
            if (!this.isMouseOverUI) {
                this.isInputDisabled = false;
                this.mouseWorldX = this.selectionBoxStartX;
                this.mouseWorldY = this.selectionBoxStartY;
                this.mouseScreenX = this.selectionBoxStartX;
                this.mouseScreenY = this.selectionBoxStartY;
                this.isRightMousePressed = gameEngine.minimap.screenToWorld(this.selectionBoxStartX, this.selectionBoxStartY) != null;
                this.isMiddleMousePressed = false;
                if (!this.isRightMousePressed) {
                    this.isMiddleMousePressed = this.selectionBoxStartX > gameEngine.cameraShakeX;
                }
            }
            this.isMouseOverUI = true;
        }
        if (this.isMousePressed && (this.uiScale <= 20.0f || !shouldUseCircleSelect())) {
            float fDistanceSq2 = Utility.distanceSq(this.mouseWorldX, this.mouseWorldY, this.selectionBoxStartX, this.selectionBoxStartY);
            if (!this.isRightMousePressed) {
                float f6 = 30.0f * gameEngine.cameraY;
                if (GameEngine.isPCVersion() && gameEngine.settingsEngine.isMouseSupportEnabled && gameEngine.e(3)) {
                    f6 = 0.0f;
                }
                if (!this.isInputDisabled && fDistanceSq2 > f6 * f6) {
                    boolean z3 = false;
                    int i = 1;
                    if (gameEngine.settingsEngine.mouseOrders == 2) {
                        i = 2;
                    }
                    if ((!gameEngine.settingsEngine.isMouseSupportEnabled || this.lastTouchCount != i) && !isKeyboardSupportAndGraphicsEnabled(gameEngine)) {
                        z3 = true;
                    }
                    if (z3) {
                        this.isInputDisabled = true;
                    }
                    this.mouseScreenX = this.selectionBoxStartX;
                    this.mouseScreenY = this.selectionBoxStartY;
                }
            }
        }
        if (GameEngine.isPCVersion() && !gameEngine.gameStarted && gameEngine.activity != null && ((gameEngine.activity.isRendering() || GameEngine.isNetworkConnectedStatic2) && (!this.isMousePressed || this.interfaceRenderer.isDragging))) {
            float f7 = (24.0f * gameEngine.settingsEngine.edgeScrollSpeed) / gameEngine.cameraDragStartY;
            float f8 = gameEngine.worldHeight;
            float f9 = gameEngine.screenWidth;
            float f10 = 0.0f;
            float f11 = 0.0f;
            if (this.selectionBoxMinWidth <= 1.0f) {
                f10 = 0.0f - (f7 * f);
            }
            if (this.selectionBoxMinWidth >= gameEngine.cameraZoom - 1.0f) {
                f10 += f7 * f;
            }
            if (this.selectionBoxMinHeight <= 1.0f) {
                f11 = 0.0f - (f7 * f);
            }
            if (this.selectionBoxMinHeight >= gameEngine.targetCameraZoom - 1.0f) {
                f11 += f7 * f;
            }
            gameEngine.worldHeight += f10;
            gameEngine.screenWidth += f11;
            gameEngine.clampCameraPosition();
            this.interfaceRenderer.selectionRectF2.a -= (gameEngine.worldHeight - f8) * gameEngine.cameraDragStartY;
            this.interfaceRenderer.selectionRectF2.b -= (gameEngine.screenWidth - f9) * gameEngine.cameraDragStartY;
        }
        com.corrodinggames.rts.gameFramework.ac acVar = gameEngine.aiController;
        if (gameEngine.settingsEngine.isKeyboardSupportEnabled) {
            if (gameEngine.logMessage()) {
                float f12 = 12.0f * gameEngine.settingsEngine.scrollSpeed;
                if (acVar.p.b()) {
                    gameEngine.worldHeight -= f12 * f;
                }
                if (acVar.q.b()) {
                    gameEngine.worldHeight += f12 * f;
                }
                if (acVar.n.b()) {
                    gameEngine.screenWidth -= f12 * f;
                }
                if (acVar.o.b()) {
                    gameEngine.screenWidth += f12 * f;
                }
                if (acVar.r.b()) {
                    gameEngine.cameraEdgeScrollZone += 0.1f;
                }
                if (acVar.s.b()) {
                    gameEngine.cameraEdgeScrollZone -= 0.1f;
                }
            }
            if (acVar.y.a()) {
                clearCurrentAction();
                clearSelection();
            }
            if (acVar.z.a()) {
                this.warLogDisplay.d();
            }
            if (acVar.A.a()) {
                clearCurrentAction();
                clearSelection();
                Iterator it = GameObject.fastGameObjectList.iterator();
                while (it.hasNext()) {
                    GameObject gameObject = (GameObject) it.next();
                    if (gameObject instanceof UnitEntity) {
                        UnitEntity unitEntity = (UnitEntity) gameObject;
                        if (!unitEntity.isDestroyed && unitEntity.team == gameEngine.playerTeam && unitEntity.canAttack() && !unitEntity.canMove() && unitEntity.isUnitVisible() && unitEntity.unitTransportTarget == null) {
                            selectUnit(unitEntity);
                        }
                    }
                }
            }
            if (acVar.B.a()) {
                clearCurrentAction();
                clearSelection();
                Iterator it2 = GameObject.fastGameObjectList.iterator();
                while (it2.hasNext()) {
                    GameObject gameObject2 = (GameObject) it2.next();
                    if (gameObject2 instanceof UnitEntity) {
                        UnitEntity unitEntity2 = (UnitEntity) gameObject2;
                        if (unitEntity2.team == gameEngine.playerTeam && unitEntity2.r() == UnitTypeEnum.commandCenter && !unitEntity2.isDestroyed && unitEntity2.unitTransportTarget == null) {
                            selectUnit(unitEntity2);
                            gameEngine.setPaintTeamColor(unitEntity2.posX, unitEntity2.posY);
                        }
                    }
                }
            }
            if (acVar.C.a()) {
                al.a(this.selectedUnits, al.a, al.b);
            }
            if (acVar.D.a()) {
                al.a(this.selectedUnits, al.c, null);
            }
            if (acVar.E.a()) {
                al.a(this.selectedUnits, al.d, null);
            }
            if (acVar.F.a()) {
                al.a(this.selectedUnits, al.e, null);
            }
            if (acVar.G.a()) {
                al.a(this.selectedUnits, al.f, null);
            }
            if (acVar.x.a()) {
                this.interfaceRenderer.a(12);
            }
            if (acVar.N.a() && hasCombatUnitsSelected() && hasMovableUnitsSelected()) {
                clearCurrentAction();
                this.selectedBuilder = null;
                this.currentAction = this.attackMoveAction;
                return;
            }
            if (acVar.P.a() && hasUpgradedUnitsSelected()) {
                clearCurrentAction();
                this.selectedBuilder = null;
                this.currentAction = this.guardUnitAction;
                return;
            }
            if (acVar.Q.a() && hasMovableUnitsSelected()) {
                clearCurrentAction();
                this.selectedBuilder = null;
                this.currentAction = this.patrolAction;
                return;
            }
            if (acVar.O.a()) {
                stopSelectedUnits();
            }
            if (acVar.v.a()) {
                activatePingMapMode();
            }
            if (acVar.t.a() && gameEngine.isNetworkConnected()) {
                GameEngine.logInfo("showing send chat");
                this.interfaceRenderer.a(13);
            }
            if (acVar.u.a() && gameEngine.isNetworkConnected()) {
                GameEngine.logInfo("showing send team chat");
                this.interfaceRenderer.a(16);
            }
            if (gameEngine.canStartNewGame() || gameEngine.replayEngine.j()) {
                if (acVar.L.a()) {
                    if (gameEngine.gameSpeed != 0.0f) {
                        if (!gameEngine.replayEngine.j()) {
                            NetworkEngine.a((String) null, "Game paused");
                        }
                        gameEngine.gameSpeed = 0.0f;
                    } else {
                        gameEngine.gameSpeed = 1.0f;
                    }
                }
                boolean zA = acVar.J.a();
                boolean zA2 = acVar.K.a();
                if (zA || zA2) {
                    if (zA) {
                        boolean z4 = gameEngine.gameSpeed > 1.0f;
                        if (gameEngine.gameSpeed < 2.0f) {
                            gameEngine.gameSpeed = (float) (gameEngine.gameSpeed - 0.25d);
                        } else if (gameEngine.gameSpeed < 6.0f) {
                            gameEngine.gameSpeed = (float) (gameEngine.gameSpeed - 0.5d);
                        } else if (gameEngine.gameSpeed < 16.0f) {
                            gameEngine.gameSpeed -= 2.0f;
                        } else {
                            gameEngine.gameSpeed -= 4.0f;
                        }
                        if (gameEngine.gameSpeed < 0.0f) {
                            gameEngine.gameSpeed = 0.0f;
                        }
                        if (z4 && gameEngine.gameSpeed < 1.0f) {
                            gameEngine.gameSpeed = 1.0f;
                        }
                    } else if (zA2) {
                        boolean z5 = gameEngine.gameSpeed < 1.0f;
                        if (gameEngine.gameSpeed < 2.0f) {
                            gameEngine.gameSpeed = (float) (gameEngine.gameSpeed + 0.25d);
                        } else if (gameEngine.gameSpeed < 6.0f) {
                            gameEngine.gameSpeed = (float) (gameEngine.gameSpeed + 0.5d);
                        } else if (gameEngine.gameSpeed < 16.0f) {
                            gameEngine.gameSpeed += 2.0f;
                        } else {
                            gameEngine.gameSpeed += 4.0f;
                        }
                        if (gameEngine.replayEngine.j()) {
                            if (gameEngine.gameSpeed > 64.0f) {
                                gameEngine.gameSpeed = 64.0f;
                            }
                        } else if (gameEngine.gameSpeed > 5.0f) {
                            gameEngine.gameSpeed = 5.0f;
                        }
                        if (z5 && gameEngine.gameSpeed > 1.0f) {
                            gameEngine.gameSpeed = 1.0f;
                        }
                    }
                    if (!gameEngine.replayEngine.j()) {
                        NetworkEngine.a((String) null, "Game speed now: " + gameEngine.gameSpeed);
                    }
                }
            } else if (acVar.L.a() && gameEngine.networkEngine.isServer && gameEngine.networkEngine.gameHasBeenStarted) {
                gameEngine.networkEngine.e(!gameEngine.networkEngine.al);
            }
            gameEngine.cameraZoomSpeed = Utility.trim(gameEngine.cameraZoomSpeed, f);
            if (acVar.Y.a()) {
                gameEngine.cameraZoomSpeed = 180.0f;
            }
            if (gameEngine.isGameStarted && acVar.ab.a()) {
                gameEngine.isNetworkGameActive = !gameEngine.isNetworkGameActive;
                GameEngine.logInfo("debugTempMode now: " + gameEngine.isNetworkGameActive);
                showMediumPriorityMessage("debug: " + gameEngine.isNetworkGameActive);
            }
            if (gameEngine.isGameStarted && gameEngine.isNetworkGameActive && acVar.ac.a()) {
                AIController.unitCountsUpdated = !AIController.unitCountsUpdated;
                showMediumPriorityMessage("AI debug view: " + AIController.unitCountsUpdated);
            }
            if (gameEngine.isGameStarted && gameEngine.isNetworkGameActive && acVar.ad.a()) {
                MissionEngine.a = !MissionEngine.a;
                showMediumPriorityMessage("Map debug: " + MissionEngine.a);
            }
            if (gameEngine.canStartNewGame() || gameEngine.replayEngine.j()) {
                if (gameEngine.isGameStarted) {
                    if (acVar.V.a()) {
                        gameEngine.isShowingDialog = !gameEngine.isShowingDialog;
                    }
                    if (acVar.W.a()) {
                        if (gameEngine.gameSpeed == 1.0f) {
                            gameEngine.gameSpeed = 0.1f;
                        } else {
                            gameEngine.gameSpeed = 1.0f;
                        }
                    }
                    if (acVar.X.a()) {
                        GameEngine.logInfo("Adding test popup");
                        gameEngine.networkEngine.U();
                    }
                    if (acVar.Z.a()) {
                        gameEngine.isGameThreadRunning = !gameEngine.isGameThreadRunning;
                    }
                    if (acVar.aa.a()) {
                        Iterator it3 = GameObject.fastGameObjectList.iterator();
                        while (it3.hasNext()) {
                            GameObject gameObject3 = (GameObject) it3.next();
                            if (gameObject3 instanceof UnitEntity) {
                                UnitEntity unitEntity3 = (UnitEntity) gameObject3;
                                if (unitEntity3.isSelected) {
                                    unitEntity3.getTransportLoadPosition();
                                }
                            }
                        }
                    }
                }
                if (acVar.U.a()) {
                    gameEngine.isGameStarted = !gameEngine.isGameStarted;
                    if (gameEngine.isGameStarted) {
                        clearSelection();
                    }
                }
            }
        }
        if (gameEngine.isGameStarted && !gameEngine.canStartNewGame() && !gameEngine.replayEngine.j()) {
            gameEngine.isGameStarted = false;
        }
        if (gameEngine.isGameStarted) {
            if (this.editorOrBuilder != null && (this.editorOrBuilder.ej || this.editorOrBuilder.isDestroyed)) {
                this.editorOrBuilder = null;
            }
            if (this.editorOrBuilder == null) {
                GameEngine.logInfo("Creating new debug editor");
                this.editorOrBuilder = new EditorOrBuilder(false);
                this.editorOrBuilder.setUnitTeam(gameEngine.playerTeam);
            }
            if (getSelectedUnitCount() == 0) {
                clearSelection();
                selectUnit(this.editorOrBuilder);
            }
            if (gameEngine.settingsEngine.isLiveReloadingEnabled && gameEngine.currentTick % 100 == 0 && !gameEngine.replayEngine.i()) {
                CustomUnitConfigParser.c();
            }
        } else {
            if (this.editorOrBuilder != null && (this.editorOrBuilder.ej || this.editorOrBuilder.isDestroyed)) {
                this.editorOrBuilder = null;
            }
            if (this.editorOrBuilder != null && !gameEngine.replayEngine.j()) {
                clearEditorOrBuilder();
            }
        }
        if (this.isInputDisabled) {
            if (this.isMiddleMousePressed) {
                this.interfaceRenderer.infoTextAlpha = this.mouseScreenY - this.selectionBoxStartY;
            } else {
                int i2 = 1;
                if (gameEngine.settingsEngine.mouseOrders == 2) {
                    i2 = 2;
                }
                if ((!gameEngine.settingsEngine.isMouseSupportEnabled || this.lastTouchCount != i2) && !isKeyboardSupportAndGraphicsEnabled(gameEngine)) {
                    SettingsEngine settingsEngine = gameEngine.settingsEngine;
                    double d = this.mouseScreenX - this.selectionBoxStartX;
                    double d2 = this.mouseScreenY - this.selectionBoxStartY;
                    float fDistance2 = Utility.distance(0.0f, 0.0f, (float) d, (float) d2);
                    double d3 = (d * settingsEngine.scrollSpeed) / gameEngine.cameraDragStartY;
                    double d4 = (d2 * settingsEngine.scrollSpeed) / gameEngine.cameraDragStartY;
                    if (f != 0.0f && fDistance2 > 50.0d * f) {
                        float f13 = 0.7f;
                        if (GameEngine.isPCVersion()) {
                            f13 = 1.7f;
                        }
                        this.lastMouseX = (float) (d3 * f13);
                        this.lastMouseY = (float) (d4 * f13);
                    }
                    gameEngine.worldHeight = (float) (gameEngine.worldHeight + (d3 * 2.0d));
                    gameEngine.screenWidth = (float) (gameEngine.screenWidth + (d4 * 2.0d));
                }
            }
            this.mouseScreenX = this.selectionBoxStartX;
            this.mouseScreenY = this.selectionBoxStartY;
        }
        if (gameEngine.settingsEngine.isMouseSupportEnabled && (this.lastUIEvent.a != ((int) gameEngine.resumeGame()) || this.lastUIEvent.b != ((int) gameEngine.getBuildingCount()))) {
            this.lastUIEvent.a = (int) gameEngine.resumeGame();
            this.lastUIEvent.b = (int) gameEngine.getBuildingCount();
            this.rootUIElement.b(this.lastUIEvent);
        }
        if (this.isSelectionBoxActive && isInputEnabled()) {
            this.rootUIElement.b(UIEvent.a((int) this.selectionBoxMinWidth, (int) this.selectionBoxMinHeight));
        }
        this.rootUIElement.b(f);
        this.endGameScreen.update(f);
    }

    /* renamed from: h */
    public void clearEditorOrBuilder() {
        if (this.editorOrBuilder != null) {
            deselectUnit(this.editorOrBuilder);
            this.editorOrBuilder.getUnitAICondition();
            this.editorOrBuilder = null;
        }
    }

    /* renamed from: i */
    public EditorOrBuilder getEditorOrBuilder() {
        return this.editorOrBuilder;
    }

    /* renamed from: a */
    public void drawTextInRect(EditorOrBuilder editorOrBuilder) {
        this.editorOrBuilder = editorOrBuilder;
    }

    /* renamed from: a */
    public boolean drawRectWithBorder(GameEngine gameEngine) {
        if (!gameEngine.settingsEngine.isKeyboardSupportEnabled) {
            return false;
        }
        return gameEngine.isAnyGraphicsSettingEnabled(59, 60);
    }

    /* renamed from: b */
    public boolean drawSelectionBox(GameEngine gameEngine) {
        if (!gameEngine.settingsEngine.isKeyboardSupportEnabled) {
            return false;
        }
        return gameEngine.isAnyGraphicsSettingEnabled(113, 114);
    }

    /* renamed from: c */
    public boolean isKeyboardSupportAndGraphicsEnabled(GameEngine gameEngine) {
        if (!gameEngine.settingsEngine.isKeyboardSupportEnabled) {
            return false;
        }
        return gameEngine.isAnyGraphicsSettingEnabled(57, 58);
    }

    /* renamed from: b */
    public void processTouchInput(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.selectionBoxStartTime += 0.2f * f;
        if (this.selectionBoxStartTime > 360.0f) {
            this.selectionBoxStartTime -= 360.0f;
        }
        this.bx.a((int) (gameEngine.cameraZoom - gameEngine.cameraZoomVelocity), 0, (int) gameEngine.cameraZoom, (int) gameEngine.targetCameraZoom);
        if (!bO) {
            if (this.isUILoggingEnabled) {
                this.bA.a();
                this.bA.b(Color.a(255, 33, 40, 52));
                this.bA.a(Paint.Style.FILL);
                gameEngine.graphicsEngine2.b(this.bx, this.bA);
            } else {
                gameEngine.graphicsEngine2.a(this.bl, this.bx, (Paint) null);
            }
            this.bA.a();
            this.bA.b(Color.a(255, 0, 0, 0));
            this.bA.a(Paint.Style.STROKE);
            gameEngine.graphicsEngine2.b(this.bx, this.bA);
        }
        this.cf = 0;
        this.ch = 0;
        this.cg = 0;
        this.ck = this.cl;
        this.cl = 0;
        if (gameEngine.replayEngine.j() || (gameEngine.playerTeam != null && gameEngine.playerTeam.addCredits())) {
            UnitEntity firstSelectedUnit = getFirstSelectedUnit();
            if (firstSelectedUnit != null) {
                drawTeamResources(gameEngine, firstSelectedUnit.team, false, true);
            }
        } else {
            UnitEntity firstControllableSelectedUnit = getFirstControllableSelectedUnit();
            if (gameEngine.playerTeam != null && gameEngine.playerTeam != PlayerTeam.TEAM_ALL && !gameEngine.playerTeam.addCredits() && !gameEngine.replayEngine.j()) {
                drawTeamResources(gameEngine, gameEngine.playerTeam, false, true);
            }
            if (firstControllableSelectedUnit != null && gameEngine.playerTeam != firstControllableSelectedUnit.team && canControlUnit(firstControllableSelectedUnit)) {
                drawTeamResources(gameEngine, firstControllableSelectedUnit.team, true, true);
            }
        }
        if (gameEngine.isGameStarted && !gameEngine.replayEngine.j()) {
            String str = VariableScope.nullOrMissingString;
            if (gameEngine.isGameStarted) {
                str = str + "Editor Active\n";
            }
            if (gameEngine.gameSpeed != 1.0f) {
                str = str + "Game Speed: " + gameEngine.gameSpeed + "x\n";
            }
            if (gameEngine.isGameThreadRunning) {
                str = str + "Invincible Units\n";
            }
            boolean z = false;
            Iterator it = PlayerTeam.addEnergy().iterator();
            while (it.hasNext()) {
                PlayerTeam playerTeam = (PlayerTeam) it.next();
                if (playerTeam instanceof AIController) {
                    z = ((AIController) playerTeam).aiUnitManagementTimer > 0.0f;
                }
            }
            if (z) {
                str = str + "AIs frozen\n";
            }
            this.bA.a();
            this.bA.b(Color.a(0, 0, 0, 0));
            this.bA.a(Paint.Style.FILL);
            float f2 = 70.0f * gameEngine.cameraY;
            float f3 = 40.0f;
            if (gameEngine.cameraZoom < 600.0f && gameEngine.targetCameraZoom > 650.0f) {
                f2 = 10.0f;
                f3 = 60.0f * gameEngine.cameraY;
            }
            gameEngine.graphicsEngine2.a(str, f2, f3, this.unitSelectionBorderPaint, this.bA, 6.0f);
        }
        emptyGameEngineCall();
        this.rootUIElement.f();
    }

    /* renamed from: j */
    public void emptyGameEngineCall() {
        GameEngine.getInstance();
    }

    /* renamed from: a */
    public void drawTeamResources(GameEngine gameEngine, PlayerTeam playerTeam, boolean isAily, boolean showDetails) {
        if (playerTeam.isTeamControlledByAI) {
            highlightRect(gameEngine, playerTeam, isAily, com.corrodinggames.rts.game.units.custom.e.a.c.D, playerTeam.getDisplayedResourcesTotal(), (com.corrodinggames.rts.game.units.custom.e.f) null, 0, (com.corrodinggames.rts.game.units.custom.e.a) null);
        }
        if (showDetails) {
            this.temporaryResources.g(playerTeam.getTeamColorEffect2());
            Iterator it = com.corrodinggames.rts.game.units.custom.e.a.f().iterator();
            while (it.hasNext()) {
                com.corrodinggames.rts.game.units.custom.e.a aVar = (com.corrodinggames.rts.game.units.custom.e.a) it.next();
                if (aVar.d() && (aVar.p || aVar.j)) {
                    this.temporaryResources.c(aVar);
                }
            }
            this.temporaryResources.e();
            drawRect(gameEngine, playerTeam, isAily, this.temporaryResources);
        }
    }

    /* renamed from: a */
    public void drawRect(GameEngine gameEngine, PlayerTeam playerTeam, boolean z, com.corrodinggames.rts.game.units.custom.e.f fVar) {
        Iterator it = fVar.b.iterator();
        while (it.hasNext()) {
            com.corrodinggames.rts.game.units.custom.e.e eVar = (com.corrodinggames.rts.game.units.custom.e.e) it.next();
            if (!eVar.a.a()) {
                highlightRect(gameEngine, playerTeam, z, eVar.a, eVar.b, fVar, 0, (com.corrodinggames.rts.game.units.custom.e.a) null);
            }
        }
    }

    /* renamed from: a */
    public boolean highlightRect(GameEngine gameEngine, PlayerTeam playerTeam, boolean z, com.corrodinggames.rts.game.units.custom.e.a aVar, double d, com.corrodinggames.rts.game.units.custom.e.f fVar, int i, com.corrodinggames.rts.game.units.custom.e.a aVar2) {
        float f;
        com.corrodinggames.rts.game.units.custom.e.a aVar3;
        if (i == 0) {
            this.privateInt4 = 0;
        }
        boolean z2 = false;
        if (i < 6 && fVar != null && (aVar3 = aVar.i) != null && ((aVar.j || d != 0.0d) && highlightRect(gameEngine, playerTeam, z, aVar3, fVar.a(aVar3), fVar, i + 1, aVar))) {
            z2 = true;
        }
        if ((d == 0.0d && !aVar.p) || (i == 0 && !aVar.l)) {
            if (z2) {
                return true;
            }
            return false;
        }
        String strA = aVar.a(d, true);
        int iB = playerTeam.b(aVar);
        int iIsAllyToTeam = playerTeam.isAllyToTeam(aVar);
        if (iIsAllyToTeam != 0) {
            strA = strA + "(+" + iB + ")(-" + iIsAllyToTeam + ")";
        } else if (iB != 0) {
            if (iB >= 0) {
                strA = strA + "(+" + iB + ")";
            } else {
                strA = strA + "(" + iB + ")";
            }
        }
        int i2 = ((int) (gameEngine.cameraZoom - gameEngine.cameraZoomVelocity)) - this.privateInt4;
        Paint paint = this.unitHealthBarBackgroundPaint;
        if (z) {
            paint = this.unitShieldBarPaint;
        } else {
            Integer numH = aVar.h();
            if (numH != null) {
                this.at.a(paint);
                paint = this.at;
                paint.b(numH.intValue());
            }
        }
        float fB = gameEngine.graphicsEngine2.b(strA, paint);
        float fA = gameEngine.graphicsEngine2.a(strA, paint);
        this.ci = fA + 6;
        if (this.cl < fB) {
            this.cl = (int) fB;
        }
        int i3 = this.ch;
        if (aVar.w) {
            i3 = 0;
        }
        int i4 = 0;
        int i5 = 0;
        if (i3 == 0) {
            i4 = this.cg;
        } else {
            i5 = this.cf;
        }
        int iB2 = 0;
        int i6 = 6;
        int i7 = 6;
        int i8 = 6;
        boolean z3 = false;
        float f2 = fB + 6 + 6;
        if (aVar.k) {
            f2 += 80.0f;
        }
        if (i2 < f2 && aVar.i != null) {
            z3 = true;
            this.cf = (int) (this.cf + this.ci);
            i5 = this.cf;
            i2 += this.privateInt4;
            this.privateInt4 = 0;
        }
        if (i3 != 0) {
            i6 = 0;
        }
        if (aVar2 != null && !aVar2.k) {
            i7 = 0;
        }
        if (z2 && !aVar.k) {
            i2 += 6;
            i8 = 0;
        }
        if (z2 && aVar.k && !z3) {
            iB2 = gameEngine.graphicsEngine2.b("AA", paint);
        }
        int i9 = i2 - iB2;
        Texture textureK = aVar.k();
        float scale = 1.0f;
        if (textureK != null) {
            float f3 = fA - 3.0f;
            if (f3 < 3.0f) {
                f3 = 3.0f;
            }
            scale = C0005d.getScale(textureK, fA * 3.0f, f3);
            f = (textureK.p * scale) + 3.0f;
            i7 += (int) f;
        } else {
            f = 0.0f;
        }
        C0005d.drawTextWithBackground(strA, ((i9 - fB) - i4) - 6, i5 + 6, paint, this.unitSelectionPaint, i7, i6, i8, 6);
        if (textureK != null) {
            gameEngine.graphicsEngine2.a(textureK, (int) (((r0 - (f / 2.0f)) - (textureK.r * scale)) - 3.0f), (int) (((i5 + 6) + (fA / 2.0f)) - (textureK.s * scale)), this.bD, 0.0f, scale);
        }
        if (i == 0) {
            if (i3 == 0) {
                this.cg = (int) (this.cg + fB + i8 + i7);
            }
            if (this.ch == i3) {
                this.cf = (int) (this.cf + this.ci);
                this.ch++;
            }
        }
        this.privateInt4 = (int) (this.privateInt4 + fB + i8 + i7 + iB2);
        return true;
    }

    /* renamed from: k */
    public boolean cancelCurrentAction() {
        return drawInteractiveLabel(ConfirmationResult.no, true);
    }

    /* renamed from: b */
    public boolean removeFromSelection(boolean z) {
        return drawInteractiveLabel(z ? ConfirmationResult.yes : ConfirmationResult.no, false);
    }

    /* renamed from: a */
    public boolean drawLabelInBox(ConfirmationResult confirmationResult) {
        return drawInteractiveLabel(confirmationResult, false);
    }

    /* renamed from: a */
    public boolean drawInteractiveLabel(ConfirmationResult confirmationResult, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (GameEngine.isPCVersion() && !z) {
            return false;
        }
        this.isTooltipVisible = true;
        float f = gameEngine.cameraY * 0.6f;
        int i = (int) (100.0f * f);
        int i2 = (int) (10.0f * f);
        int i3 = (int) ((gameEngine.targetCameraZoom - ((int) (9.0f * f))) - (i * this.tooltipTimer));
        if (bR) {
            i3 = (int) (i3 - gameEngine.minimap.height);
        }
        if (confirmationResult == ConfirmationResult.more) {
            int i4 = ((int) (20.0f * f)) + i + ((int) (20.0f * f)) + i;
            this.by.a(i2 + i4, i3, i2 + i4 + i, i3 + i);
            gameEngine.graphicsEngine2.a(this.bc, this.by.a, this.by.b, this.tooltipBackgroundPaint, 0.0f, f);
        } else if (confirmationResult == ConfirmationResult.yes) {
            this.by.a(i2, i3, i2 + i, i3 + i);
            gameEngine.graphicsEngine2.a(this.bb, this.by.a, this.by.b, this.tooltipBackgroundPaint, 0.0f, f);
        } else {
            int i5 = ((int) (20.0f * f)) + i;
            this.by.a(i2 + i5, i3, i2 + i5 + i, i3 + i);
            gameEngine.graphicsEngine2.a(this.ba, this.by.a, this.by.b, this.tooltipBackgroundPaint, 0.0f, f);
        }
        boolean z2 = false;
        Utility.grow(this.by, 10.0f * f);
        if (this.isSelectionBoxActive && !this.isInputDisabled && this.by.b((int) this.selectionBoxStartX, (int) this.selectionBoxStartY)) {
            z2 = true;
        }
        a(this.by.a, this.by.b, this.by.b(), this.by.c());
        return z2;
    }

    /* renamed from: l */
    public boolean clearCurrentAction() {
        GameEngine.getInstance();
        if (this.currentAction != null) {
            if (this.currentAction.e() == ActionType.placeBuilding) {
                this.currentAction = null;
                this.isBuildingMode = false;
                this.isQueuedBuild = false;
                this.selectedBuilder = null;
                this.isScreenFlashActive = false;
                this.buildQueueId++;
            } else {
                this.currentAction = null;
            }
            this.screenFlashBlue = 0;
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public void handleTouchGestures(float f) {
        float f2;
        float f3;
        GameEngine gameEngine = GameEngine.getInstance();
        Point pointScreenToWorld = gameEngine.minimap.screenToWorld(this.selectionBoxStartX, this.selectionBoxStartY);
        if (pointScreenToWorld != null) {
            f2 = pointScreenToWorld.worldX;
            f3 = pointScreenToWorld.worldY;
        } else {
            f2 = (this.selectionBoxStartX / gameEngine.cameraDragStartY) + gameEngine.mapHeight;
            f3 = (this.selectionBoxStartY / gameEngine.cameraDragStartY) + gameEngine.worldWidth;
        }
        this.buildingRotation = Utility.trim(this.buildingRotation, f);
        this.bx.a((int) (gameEngine.cameraZoom - gameEngine.cameraZoomVelocity), 0, (int) gameEngine.cameraZoom, (int) gameEngine.targetCameraZoom);
        if (!bO && ((this.isSelectionBoxActive || this.isMousePressed) && this.bx.b((int) this.selectionBoxStartX, (int) this.selectionBoxStartY))) {
            this.showDebugInfo = true;
        }
        this.interfaceRenderer.handleZoomAndGestures(f);
        this.interfaceRenderer.handleUnitSelection(f);
        this.lastSelectionTime += f;
        if (!gameEngine.isGamePaused()) {
            this.interfaceRenderer.a(f, this.interfaceRenderer.d(f));
            this.interfaceRenderer.e(f);
            this.messageManager.draw(f, MessageManager.MAX_MESSAGES);
            this.warLogDisplay.a(f);
            this.leaderboard.draw(f, Math.max((int) (this.cf + (this.ci * 2.0f)), 130));
            if (this.isDraggingSelection) {
                this.interfaceRenderer.c(f);
            }
            this.endGameScreen.draw(f);
            this.interfaceRenderer.a(f, true);
        }
        drawActionPreview(f, f2, f3, pointScreenToWorld);
        if (!gameEngine.isGamePaused() && !this.isDraggingSelection) {
            this.interfaceRenderer.c(f);
        }
        boolean z = false;
        if (!this.isInputDisabled) {
            boolean z2 = true;
            boolean z3 = true;
            boolean z4 = true;
            if (GameEngine.isPCVersion() && gameEngine.settingsEngine.isMouseSupportEnabled) {
                if (gameEngine.settingsEngine.mouseOrders == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                    z3 = false;
                    z4 = false;
                    if (gameEngine.settingsEngine.mouseOrders == 1) {
                        if (gameEngine.e(1)) {
                            z3 = true;
                        } else if (gameEngine.e(2)) {
                            z4 = true;
                        }
                    } else if (gameEngine.e(2)) {
                        z3 = true;
                    } else if (gameEngine.e(1)) {
                        z4 = true;
                    }
                }
            }
            float f4 = f2;
            float f5 = f3;
            if (this.isMousePressed && pointScreenToWorld != null && this.isRightMousePressed) {
                boolean z5 = false;
                if (!z2 && !z4) {
                    z5 = true;
                }
                if (getSelectedUnitCount() == 0 || !hasMovableUnitsSelected()) {
                    z5 = true;
                }
                if (z2 && this.uiScale > 20.0f) {
                    z5 = true;
                }
                if (z5) {
                    gameEngine.setPaintTeamColor(f4, f5);
                    z = true;
                }
            }
            if ((this.isGamePaused || (pointScreenToWorld != null && (z2 || z4))) && !z && this.currentAction == null && this.isSelectionBoxActive) {
                if (this.uiScale > 30.0f) {
                    if (shouldUseCircleSelect() && pointScreenToWorld == null) {
                        float fCalculateUIWidth = calculateUIWidth() / gameEngine.cameraDragStartY;
                        clearSelection();
                        selectUnitsInArea(f4, f5, fCalculateUIWidth);
                        emptyMethod();
                    }
                } else {
                    gameEngine.cameraEdgeScrollSpeed = false;
                    if (!z2) {
                        if (z3) {
                            BaseUnit baseUnitFindUnitAtPosition = null;
                            if (pointScreenToWorld == null) {
                                baseUnitFindUnitAtPosition = findUnitAtPosition(f4, f5, true);
                            }
                            drawButtonAndHandleEvent(baseUnitFindUnitAtPosition);
                        } else if (z4) {
                            BaseUnit baseUnitFindUnitAtPosition2 = null;
                            if (pointScreenToWorld == null) {
                                baseUnitFindUnitAtPosition2 = findUnitAtPosition(f4, f5, false);
                            }
                            boolean z6 = false;
                            if (baseUnitFindUnitAtPosition2 == null || !drawButtonAndHandleEventWithStyle(baseUnitFindUnitAtPosition2, false, f4, f5, pointScreenToWorld)) {
                                z6 = true;
                            }
                            if (z6) {
                                issueMarchOrMoveCommand(f4, f5, pointScreenToWorld);
                            }
                        }
                    } else {
                        BaseUnit baseUnitFindUnitAtPosition3 = null;
                        BaseUnit baseUnitFindUnitAtPosition4 = null;
                        if (pointScreenToWorld == null) {
                            baseUnitFindUnitAtPosition3 = findUnitAtPosition(f4, f5, true);
                            baseUnitFindUnitAtPosition4 = findUnitAtPosition(f4, f5, false);
                        }
                        if (baseUnitFindUnitAtPosition3 == null && baseUnitFindUnitAtPosition4 == null) {
                            issueMarchOrMoveCommand(f4, f5, pointScreenToWorld);
                        } else if (baseUnitFindUnitAtPosition4 != null) {
                            if (!drawButtonAndHandleEventWithStyle(baseUnitFindUnitAtPosition4, true, f4, f5, pointScreenToWorld)) {
                                if (!baseUnitFindUnitAtPosition4.isRevealer()) {
                                    drawButtonAndHandleEvent(baseUnitFindUnitAtPosition4);
                                } else if (baseUnitFindUnitAtPosition3 != null) {
                                    drawButtonAndHandleEvent(baseUnitFindUnitAtPosition3);
                                }
                            }
                        } else {
                            drawButtonAndHandleEvent(baseUnitFindUnitAtPosition3);
                        }
                    }
                }
            }
        }
        if (this.currentAction == null && this.isMousePressed && !this.isInputDisabled && !this.isRightMousePressed && !this.showDebugInfo) {
            this.unitHealthBarPaint.a(Paint.Style.FILL);
            this.unitHealthBarPaint.a(1.0f);
            if (this.uiScale > 20.0f && shouldUseCircleSelect()) {
                float fCalculateUIWidth2 = calculateUIWidth();
                this.unitHealthBarPaint.a(100, 0, 255, 0);
                gameEngine.graphicsEngine2.a(this.selectionBoxStartX, this.selectionBoxStartY, fCalculateUIWidth2, this.unitHealthBarPaint);
                this.unitHealthBarPaint.a(Paint.Style.STROKE);
                this.unitHealthBarPaint.a(1.0f);
                this.unitHealthBarPaint.a(200, 0, 255, 0);
                gameEngine.graphicsEngine2.a(this.selectionBoxStartX, this.selectionBoxStartY, fCalculateUIWidth2, this.unitHealthBarPaint);
            }
        }
        if (gameEngine.isGamePausedOrMinimized && gameEngine.clearGameCaches() && gameEngine.pauseGame() > 0) {
            Paint paint = new Paint();
            paint.c(100);
            for (int i = 0; i < gameEngine.pauseGame(); i++) {
                gameEngine.graphicsEngine2.i();
                gameEngine.graphicsEngine2.a(0.7f, 0.7f, gameEngine.drawTextWithShadow(i), gameEngine.getScaledValue(i));
                gameEngine.graphicsEngine2.a(this.bm, gameEngine.drawTextWithShadow(i), gameEngine.getScaledValue(i), paint);
                gameEngine.graphicsEngine2.j();
            }
        }
        if (!this.isMousePressed) {
            this.uiScale = 0.0f;
            this.isInputDisabled = false;
        }
        this.isMouseOverUI = this.isMousePressed;
        gameEngine.getContext();
        if (selectionChanged) {
            notifySelectionChanged();
            selectionChanged = false;
        }
    }

    /* renamed from: a */
    public void drawActionPreview(float f, float f2, float f3, Point point) {
        GameEngine gameEngine = GameEngine.getInstance();
        BaseUnit baseUnitF = this.interfaceRenderer.f();
        if (this.isTooltipVisible) {
            this.tooltipTimer = Utility.distanceSq(this.tooltipTimer, 1.0f, 0.05f * f);
            this.tooltipTimer = (float) (this.tooltipTimer + (0.08d * (1.0f - this.tooltipTimer)));
        } else {
            this.tooltipTimer = Utility.distanceSq(this.tooltipTimer, 0.0f, 0.3f * f);
        }
        this.isTooltipVisible = false;
        if (this.currentAction != null) {
            if (this.currentAction instanceof WrapperUnitAction) {
                WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) this.currentAction;
                if (wrapperUnitAction.b != null) {
                    baseUnitF = wrapperUnitAction.b;
                }
            }
            if (this.currentAction.e() == ActionType.reclaimTarget) {
                drawActionTooltip(this.currentAction, false, baseUnitF, false, true);
                if (removeFromSelection(false) || isMouseSelectionActive()) {
                    clearCurrentAction();
                    this.isSelectionBoxActive = false;
                    return;
                }
                if (this.isSelectionBoxActive && !this.isInputDisabled && !shouldShowMouseCursor()) {
                    BaseUnit baseUnitFindUnitAtPosition = findUnitAtPosition(f2, f3, false);
                    if (baseUnitFindUnitAtPosition != null && this.currentAction.isAvailableAndVisible(baseUnitFindUnitAtPosition)) {
                        isPressedInRect(baseUnitFindUnitAtPosition);
                        if (!drawRectWithBorder(gameEngine)) {
                            clearCurrentAction();
                        }
                    } else {
                        showCommandFeedback(f2, f3, 0.0f);
                    }
                    this.isSelectionBoxActive = false;
                    return;
                }
                return;
            }
            if (this.currentAction.e() == ActionType.repairTarget) {
                drawActionTooltip(this.currentAction, false, baseUnitF, false, true);
                if (removeFromSelection(false) || isMouseSelectionActive()) {
                    clearCurrentAction();
                    this.isSelectionBoxActive = false;
                    return;
                }
                if (this.isSelectionBoxActive && !this.isInputDisabled && !shouldShowMouseCursor()) {
                    BaseUnit baseUnitFindUnitAtPosition2 = findUnitAtPosition(f2, f3, true);
                    if (baseUnitFindUnitAtPosition2 != null && this.currentAction.isAvailableAndVisible(baseUnitFindUnitAtPosition2)) {
                        showRepairFeedback(baseUnitFindUnitAtPosition2);
                        if (!drawRectWithBorder(gameEngine)) {
                            clearCurrentAction();
                        }
                    } else {
                        showCommandFeedback(f2, f3, 0.0f);
                    }
                    this.isSelectionBoxActive = false;
                    return;
                }
                return;
            }
            if (this.currentAction.e() == ActionType.setRally) {
                drawActionTooltip(this.currentAction, false, baseUnitF, false, true);
                if (removeFromSelection(false) || isMouseSelectionActive()) {
                    clearCurrentAction();
                    this.isSelectionBoxActive = false;
                    return;
                } else {
                    if (this.isSelectionBoxActive && !this.isInputDisabled && !shouldShowMouseCursor()) {
                        b(f2, f3);
                        clearCurrentAction();
                        this.isSelectionBoxActive = false;
                        return;
                    }
                    return;
                }
            }
            if (this.currentAction.e() == ActionType.targetGround) {
                drawActionTooltip(this.currentAction, false, baseUnitF, false, true);
                BaseUnit baseUnitF2 = this.interfaceRenderer.f();
                AbstractUnitAction abstractUnitAction = this.currentAction;
                if (this.currentAction instanceof WrapperUnitAction) {
                    WrapperUnitAction wrapperUnitAction2 = (WrapperUnitAction) abstractUnitAction;
                    if (wrapperUnitAction2.b != null) {
                        baseUnitF2 = wrapperUnitAction2.b;
                    }
                    abstractUnitAction = wrapperUnitAction2.a;
                }
                boolean zCancelCurrentAction = cancelCurrentAction();
                boolean z = (!this.isSelectionBoxActive || this.isKeyboardCtrlPressed || !this.isGamePaused || this.isInputDisabled || shouldShowMouseCursor()) ? false : true;
                if (this.currentAction.isInstant()) {
                    if (GameEngine.isIOSVersion()) {
                        z = isMouseInputActive() && !this.isKeyboardCtrlPressed && this.isGamePaused && !this.isMiddleMousePressed && isInputEnabled();
                    } else {
                        z = this.isMousePressed && !this.isKeyboardCtrlPressed && this.isGamePaused && !this.isMiddleMousePressed && isInputEnabled();
                    }
                }
                if (baseUnitF2 != null && (baseUnitF2 instanceof UnitEntity)) {
                    gameEngine.graphicsEngine2.i();
                    gameEngine.applyZoomTransform();
                    boolean z2 = (!this.isMousePressed || this.isInputDisabled || this.isKeyboardCtrlPressed || this.isMiddleMousePressed || point != null) ? false : true;
                    float fResumeGame = f2;
                    float buildingCount = f3;
                    if (GameEngine.isIOSVersion() && gameEngine.settingsEngine.isMouseSupportEnabled) {
                        fResumeGame = (gameEngine.resumeGame() / gameEngine.cameraDragStartY) + gameEngine.mapHeight;
                        buildingCount = (gameEngine.getBuildingCount() / gameEngine.cameraDragStartY) + gameEngine.worldWidth;
                        z2 = true;
                        if (this.isKeyboardCtrlPressed) {
                            z2 = false;
                        }
                    }
                    if (!isWorldClickAllowedAt(this.selectionBoxMinWidth, this.selectionBoxMinHeight)) {
                        z2 = false;
                    }
                    ((UnitEntity) baseUnitF2).a(abstractUnitAction, z2, fResumeGame, buildingCount);
                    gameEngine.graphicsEngine2.j();
                }
                if (zCancelCurrentAction || isMouseSelectionActive()) {
                    clearCurrentAction();
                    this.isSelectionBoxActive = false;
                    return;
                }
                if (z && point == null) {
                    boolean z3 = false;
                    if (drawRectCoords(this.currentAction, f2, f3)) {
                        z3 = true;
                    }
                    if (!z3) {
                        executeUnitAction(this.currentAction, f2, f3);
                        if (!drawRectWithBorder(gameEngine) && !this.currentAction.isCancel()) {
                            clearCurrentAction();
                        }
                    } else {
                        showCommandFeedback(f2, f3, 0.0f);
                    }
                    this.isSelectionBoxActive = false;
                    return;
                }
                return;
            }
            if (this.currentAction.e() == ActionType.attackMove) {
                drawActionTooltip(this.currentAction, false, baseUnitF, false, true);
                if (removeFromSelection(false) || isMouseSelectionActive()) {
                    clearCurrentAction();
                    this.isSelectionBoxActive = false;
                    return;
                } else {
                    if (this.isSelectionBoxActive && !this.isInputDisabled && !shouldShowMouseCursor()) {
                        issueAttackCommand(f2, f3, point);
                        if (!drawRectWithBorder(gameEngine)) {
                            clearCurrentAction();
                            this.isSelectionBoxActive = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            if (this.currentAction.e() == ActionType.guardUnit) {
                drawActionTooltip(this.currentAction, false, baseUnitF, false, true);
                if (removeFromSelection(false) || isMouseSelectionActive()) {
                    clearCurrentAction();
                    this.isSelectionBoxActive = false;
                    return;
                }
                if (this.isSelectionBoxActive && !this.isInputDisabled && !shouldShowMouseCursor()) {
                    BaseUnit baseUnitFindUnitAtPosition3 = findUnitAtPosition(f2, f3, true);
                    if (baseUnitFindUnitAtPosition3 != null && this.currentAction.isAvailableAndVisible(baseUnitFindUnitAtPosition3)) {
                        issueReclaimCommand(baseUnitFindUnitAtPosition3);
                        clearCurrentAction();
                    } else {
                        showCommandFeedback(f2, f3, 0.0f);
                    }
                    this.isSelectionBoxActive = false;
                    return;
                }
                return;
            }
            if (this.currentAction.e() == ActionType.patrol) {
                drawActionTooltip(this.currentAction, false, baseUnitF, false, true);
                if (drawInteractiveLabel(ConfirmationResult.yes, true) || isMouseSelectionActive()) {
                    clearCurrentAction();
                    this.isSelectionBoxActive = false;
                    return;
                } else {
                    if (this.isSelectionBoxActive && !this.isInputDisabled && !shouldShowMouseCursor()) {
                        executeUnitAction(f2, f3, point, this.screenFlashBlue == 0);
                        this.screenFlashBlue++;
                        return;
                    }
                    return;
                }
            }
            if (this.currentAction.e() == ActionType.pingMap) {
                drawActionTooltip(this.currentAction, false, baseUnitF, false, true);
                if (cancelCurrentAction() || isMouseSelectionActive()) {
                    clearCurrentAction();
                    this.isSelectionBoxActive = false;
                    return;
                } else {
                    if (this.isSelectionBoxActive && !this.isInputDisabled && !shouldShowMouseCursor() && point == null) {
                        if (this.currentAction instanceof PingMapAction) {
                            applyActionToCommand(f2, f3, point, (PingMapAction) this.currentAction);
                        } else {
                            GameEngine.getScaledValue("orderBuildingSpecialAction is not a PingMapAction, it is: " + this.currentAction.getClass().getName());
                        }
                        clearCurrentAction();
                        this.isSelectionBoxActive = false;
                        return;
                    }
                    return;
                }
            }
            if (this.currentAction.getUnitType() != null && this.currentAction.e() == ActionType.placeBuilding) {
                handleBuildingPlacement(f2, f3, point);
            }
        }
    }

    /* renamed from: a */
    public void handleBuildingPlacement(float f, float f2, Point point) {
        boolean z;
        GameEngine gameEngine = GameEngine.getInstance();
        BaseUnit baseUnitF = this.interfaceRenderer.f();
        boolean z2 = false;
        if (baseUnitF != null && baseUnitF.validateActionId(this.currentAction.getActionId()) != null) {
            z2 = this.currentAction.drawTooltip(baseUnitF, true) && !GameInterfaceRenderer.a(this.currentAction);
            if (!this.currentAction.canUpgrade(baseUnitF)) {
                z2 = false;
            }
        }
        drawActionTooltip(this.currentAction, false, baseUnitF, !z2, true);
        float fDrawTextWithShadow = this.selectionBoxMinWidth / gameEngine.cameraDragStartY;
        float scaledValue = this.selectionBoxMinHeight / gameEngine.cameraDragStartY;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        if (GameEngine.isIOSVersion() && gameEngine.settingsEngine.isMouseSupportEnabled) {
            z3 = true;
            z6 = this.isKeyboardShiftPressed;
        }
        if (z3) {
            if (isMouseInputActive()) {
                if (!this.isScreenFlashActive) {
                    this.isScreenFlashActive = true;
                    this.screenFlashIntensity = fDrawTextWithShadow + gameEngine.mapHeight;
                    this.screenFlashDecay = scaledValue + gameEngine.worldWidth;
                }
            } else {
                this.isScreenFlashActive = false;
            }
            if (this.isScreenFlashActive) {
                float f3 = fDrawTextWithShadow - (this.screenFlashIntensity - gameEngine.mapHeight);
                float f4 = scaledValue - (this.screenFlashDecay - gameEngine.worldWidth);
                if (Utility.abs(f3) > 4.0f || Utility.abs(f4) > 4.0f) {
                    z4 = true;
                }
            }
        }
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = true;
        boolean z12 = false;
        if (GameEngine.isPCVersion() && gameEngine.settingsEngine.isMouseSupportEnabled) {
            z12 = true;
        }
        if (this.isBuildingMode && !z12) {
            if (z2) {
                if (!this.isQueuedBuild && drawLabelInBox(ConfirmationResult.yes)) {
                    gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickAddSound, 0.5f);
                    this.isSelectionBoxActive = false;
                    z7 = true;
                }
                if (drawLabelInBox(ConfirmationResult.more)) {
                    gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickAddSound, 0.5f);
                    this.isSelectionBoxActive = false;
                    z9 = true;
                }
            }
            if (drawLabelInBox(ConfirmationResult.no)) {
                gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickRemoveSound, 0.7f);
                this.isSelectionBoxActive = false;
                z8 = true;
            }
        }
        boolean z13 = false;
        if (GameEngine.isIOSVersion() && gameEngine.settingsEngine.isMouseSupportEnabled) {
            z13 = true;
        }
        if (this.isSelectionBoxActive && !this.isInputDisabled) {
            z13 = true;
        }
        if (GameEngine.isAndroidVersion()) {
            z5 = true;
            if (gameEngine.pauseGame() == 2) {
                z13 = true;
                fDrawTextWithShadow = gameEngine.drawTextWithShadow(0) / gameEngine.cameraDragStartY;
                scaledValue = gameEngine.getScaledValue(0) / gameEngine.cameraDragStartY;
                float fDrawTextWithShadow2 = gameEngine.drawTextWithShadow(1) / gameEngine.cameraDragStartY;
                float scaledValue2 = gameEngine.getScaledValue(1) / gameEngine.cameraDragStartY;
                this.isScreenFlashActive = true;
                this.screenFlashIntensity = fDrawTextWithShadow2;
                this.screenFlashDecay = scaledValue2;
            } else if (this.isSelectionBoxActive && !this.isInputDisabled) {
                this.isScreenFlashActive = false;
            }
            if (this.isScreenFlashActive) {
                z4 = true;
            }
        }
        if (z13) {
            this.isBuildingMode = true;
            this.buildingPlaceX = fDrawTextWithShadow * gameEngine.cameraDragStartY;
            this.buildingPlaceY = scaledValue * gameEngine.cameraDragStartY;
            if (!isWorldClickAllowedAt(gameEngine.resumeGame(), gameEngine.getBuildingCount())) {
                this.isBuildingMode = false;
                z11 = false;
            }
        }
        float f5 = this.screenFlashIntensity;
        float f6 = this.screenFlashDecay;
        if (z5) {
            f5 += gameEngine.mapHeight + gameEngine.cameraBoundsMinX;
            f6 += gameEngine.worldWidth + gameEngine.cameraBoundsMinY;
        }
        UnitType unitType = this.currentAction.getUnitType();
        int queueSize = this.currentAction.getQueueSize();
        boolean z14 = false;
        if (GameEngine.isIOSVersion() && gameEngine.settingsEngine.isMouseSupportEnabled && !gameEngine.cameraBoundsEnabled.b((int) this.selectionBoxMinWidth, (int) this.selectionBoxMinHeight)) {
            z14 = true;
        }
        GameObject gameObjectCanAttack = BaseUnit.canAttack(unitType);
        if ((gameObjectCanAttack == null || !(gameObjectCanAttack instanceof UnitEntity)) && CustomUnitConfig.instance != null) {
            gameObjectCanAttack = BaseUnit.canAttack(CustomUnitConfig.instance);
        }
        if (this.isBuildingMode && !z14) {
            UnitEntity unitEntity = (UnitEntity) gameObjectCanAttack;
            gameEngine.tileMap.exportTmxToFile((this.buildingPlaceX / gameEngine.cameraDragStartY) + gameEngine.mapHeight, (this.buildingPlaceY / gameEngine.cameraDragStartY) + gameEngine.worldWidth);
            unitEntity.posX = gameEngine.tileMap.cursorTileX;
            unitEntity.posY = gameEngine.tileMap.cursorTileY;
            if (unitType.isLocked()) {
                z4 = false;
                if (PlacementFinder.findClosestOpenPlacement((int) unitEntity.posX, (int) unitEntity.posY, 3) != null) {
                    unitEntity.posX = r0.worldX;
                    unitEntity.posY = r0.worldY;
                }
            }
            if (!unitEntity.isBuildingLocked()) {
                unitEntity.rotationSpeed = 0.0f;
            } else {
                unitEntity.rotationSpeed = -90.0f;
            }
            unitEntity.posX += unitEntity.getUnitAIState();
            unitEntity.posY += unitEntity.getUnitAIPathfindStatus();
            unitEntity.setUnitTeam(this.selectedBuilder.team);
            unitEntity.setFactoryLevel(queueSize);
            unitEntity.isUnitParalyzed = true;
            String strB = unitEntity.b(false, gameEngine.playerTeam);
            if (BuildPreview.isUnitOverBlueprint(gameEngine.playerTeam, unitEntity, this.buildQueueId)) {
                strB = "{0}";
            }
            if (getSelectedUnitCount() == 1 && baseUnitF != null && (baseUnitF instanceof UnitEntity)) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnitF;
                if (!unitEntity2.isUnitSelected()) {
                    float fDistanceSq = Utility.distanceSq(unitEntity2.posX, unitEntity2.posY, unitEntity.posX, unitEntity.posY);
                    float f7 = unitEntity2.f(unitEntity.r());
                    if (f7 > 800000.0f) {
                        z = true;
                    } else {
                        z = fDistanceSq <= f7 * f7;
                    }
                    if (!z) {
                        strB = "{0}";
                    }
                }
            }
            if (z4) {
            }
            BaseUnit baseUnit = null;
            if (getSelectedUnitCount() == 1) {
                baseUnit = baseUnitF;
            }
            if (z2) {
                if (z4) {
                    if (GameEngine.isPCVersion() || (GameEngine.isAndroidVersion() && gameEngine.pauseGame() == 2)) {
                        gameEngine.graphicsEngine2.a(fDrawTextWithShadow * gameEngine.cameraDragStartY, scaledValue * gameEngine.cameraDragStartY, (f5 - gameEngine.mapHeight) * gameEngine.cameraDragStartY, (f6 - gameEngine.worldWidth) * gameEngine.cameraDragStartY, this.bE);
                    } else {
                        gameEngine.graphicsEngine2.a((unitEntity.posX - gameEngine.mapHeight) * gameEngine.cameraDragStartY, (unitEntity.posY - gameEngine.worldWidth) * gameEngine.cameraDragStartY, (f5 - gameEngine.mapHeight) * gameEngine.cameraDragStartY, (f6 - gameEngine.worldWidth) * gameEngine.cameraDragStartY, this.bE);
                    }
                    strB = null;
                    a(unitEntity, f5, f6, unitEntity.posX, unitEntity.posY, true, (ArrayList) null, baseUnit);
                } else {
                    validateBuildingPlacement(unitEntity, unitEntity.posX, unitEntity.posY, true, z6, baseUnit);
                }
            }
            unitEntity.setFactoryLevel(1);
            if (z11 && canUseMouseSelection()) {
                this.isSelectionBoxActive = false;
                if (drawRectWithBorder(gameEngine)) {
                    z9 = true;
                    z10 = true;
                } else {
                    z7 = true;
                }
            }
            if (isMouseSelectionActive()) {
                this.isSelectionBoxActive = false;
                z8 = true;
            }
            if (this.isSelectionBoxActive && !this.isInputDisabled) {
                float f8 = scaledValue;
                float f9 = this.screenFlashRed;
                float f10 = this.screenFlashGreen;
                if (Utility.abs(f9 - fDrawTextWithShadow) < 15.0f && Utility.abs(f10 - f8) < 15.0f && this.buildingRotation != 0.0f) {
                    this.isSelectionBoxActive = false;
                    gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickAddSound, 0.5f);
                    if (this.isQueuedBuild) {
                        z9 = true;
                    } else {
                        z7 = true;
                    }
                }
                this.buildingRotation = 80.0f;
                this.screenFlashRed = fDrawTextWithShadow;
                this.screenFlashGreen = scaledValue;
            }
            if (z7 || z9) {
                if (!z2) {
                    gameEngine.soundEngine.playInterfaceSound(SoundEngine.interfaceErrorSound, 0.7f);
                    if (strB == null && baseUnitF != null && this.currentAction != null && baseUnitF.validateActionId(this.currentAction.getActionId()) != null) {
                        strB = this.currentAction.getIcon(baseUnitF);
                        if (strB == null && getActionDisplayText(this.currentAction) != null) {
                            strB = this.notEnoughResourcesText.b();
                        }
                    }
                    if (strB != "{0}") {
                        showHighPriorityMessage(strB);
                    }
                } else if (strB != null) {
                    gameEngine.soundEngine.playInterfaceSound(SoundEngine.interfaceErrorSound, 0.7f);
                    if (strB != "{0}") {
                        String str = strB;
                        if (str == "{2}") {
                            str = this.cannotPlaceNeedsResourcePoolText;
                        }
                        if (str == "{3}") {
                            str = this.cannotPlaceNeedsWaterText;
                        }
                        if (str == "{1}") {
                            str = this.cannotPlaceGeneralText;
                        }
                        showHighPriorityMessage(str);
                    }
                } else {
                    float f11 = unitEntity.posX;
                    float f12 = unitEntity.posY;
                    ArrayList arrayList = new ArrayList();
                    if (z4) {
                        a(unitEntity, f5, f6, unitEntity.posX, unitEntity.posY, false, arrayList, (BaseUnit) null);
                    } else {
                        arrayList.add(new PointF(f11, f12));
                    }
                    int i = 0;
                    boolean z15 = true;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        PointF pointF = (PointF) it.next();
                        if (this.currentAction.getDescription()) {
                            Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
                            setTargetForCommand(commandCreateCommandForSelectedUnits);
                            commandCreateCommandForSelectedUnits.a(this.currentAction.getActionId(), pointF, (BaseUnit) null);
                        } else {
                            Command commandCreateCommandForSelectedUnits2 = createCommandForSelectedUnits();
                            if (z15) {
                                z15 = false;
                                if (z9) {
                                    if (!commandCreateCommandForSelectedUnits2.isQueued) {
                                        commandCreateCommandForSelectedUnits2.isInstantCommand = true;
                                    }
                                    this.isQueuedBuild = true;
                                }
                            } else {
                                commandCreateCommandForSelectedUnits2.isQueued = true;
                            }
                            UnitEntity firstControllableSelectedUnit = getFirstControllableSelectedUnit();
                            if (this.currentAction instanceof WrapperUnitAction) {
                                UnitEntity unitEntity3 = ((WrapperUnitAction) this.currentAction).b;
                                commandCreateCommandForSelectedUnits2.setTargetUnit(unitEntity3);
                                firstControllableSelectedUnit = unitEntity3;
                            } else {
                                setTargetForCommand(commandCreateCommandForSelectedUnits2);
                            }
                            commandCreateCommandForSelectedUnits2.setBuildTarget(pointF.a, pointF.b, unitType, queueSize);
                            if (firstControllableSelectedUnit != null) {
                                BuildPreview buildPreview = new BuildPreview();
                                buildPreview.unitType = unitType;
                                buildPreview.tempPoint = pointF.a;
                                buildPreview.tempRectF1 = pointF.b;
                                buildPreview.isBuilding = true;
                                buildPreview.builder = firstControllableSelectedUnit;
                                buildPreview.team = gameEngine.playerTeam;
                                buildPreview.someCounterF = queueSize;
                                buildPreview.placingTeam = gameEngine.playerTeam;
                                buildPreview.buildQueueId = this.buildQueueId;
                                buildPreview.fadeInProgress = 1.0f + (0.15f * i);
                                if (firstControllableSelectedUnit.av() >= 29) {
                                    buildPreview.forceDraw = true;
                                }
                            }
                            i++;
                        }
                    }
                    this.tooltipX = 5.0f;
                    if (GameEngine.isIOSVersion()) {
                        this.tooltipX = 1.0f;
                    }
                    this.isScreenFlashActive = false;
                    if (!z9) {
                        if (i > 0) {
                            boolean z16 = true;
                            if (unitEntity != null && !canSelectedUnitsReclaim(unitEntity)) {
                                z16 = false;
                            }
                            this.currentAction = null;
                            this.isBuildingMode = false;
                            this.isQueuedBuild = false;
                            this.selectedBuilder = null;
                            if (z16) {
                                clearSelection();
                            }
                            this.buildQueueId++;
                        }
                    } else if (!z10) {
                        float f13 = unitEntity.posX;
                        float f14 = unitEntity.posY;
                        boolean z17 = false;
                        if (Utility.abs(f13 - this.cameraShakeX) < (unitEntity.getBuildingVelocityRect().b() * gameEngine.tileMap.tileWorldSizeX * 2.0f) + (3 * gameEngine.tileMap.tileWorldSizeX) && Utility.abs(f14 - this.cameraShakeY) < (unitEntity.getBuildingVelocityRect().c() * gameEngine.tileMap.tileWorldSizeY * 2.0f) + (3 * gameEngine.tileMap.tileWorldSizeY)) {
                            this.cameraShakeIntensity = f13 - this.cameraShakeX;
                            this.cameraShakeDecay = f14 - this.cameraShakeY;
                            if (Utility.abs(this.cameraShakeIntensity) > Utility.abs(this.cameraShakeDecay)) {
                                this.cameraShakeDecay = 0.0f;
                            } else {
                                this.cameraShakeIntensity = 0.0f;
                            }
                        }
                        if (unitEntity.getBuildingVelocityRect().c() > unitEntity.getBuildingVelocityRect().b() + 1) {
                            this.cameraShakeDecay = 0.0f;
                        }
                        this.cameraShakeX = f13;
                        this.cameraShakeY = f14;
                        float f15 = 0.0f;
                        float f16 = 0.0f;
                        if (this.cameraShakeDecay < 0.0f) {
                            f15 = -1.0f;
                        }
                        if (this.cameraShakeIntensity < 0.0f) {
                            f16 = -1.0f;
                        }
                        if (this.cameraShakeDecay > 0.0f) {
                            f15 = 1.0f;
                        }
                        if (this.cameraShakeIntensity > 0.0f) {
                            f16 = 1.0f;
                        }
                        if (f16 == 0.0f && f15 == 0.0f) {
                            f16 = 1.0f;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        float f17 = f13 + (200.0f * f16);
                        float f18 = f14 + (200.0f * f15);
                        float f19 = (-unitEntity.getUnitAIState()) + 1.0f;
                        float f20 = (-unitEntity.getUnitAIPathfindStatus()) + 1.0f;
                        a(unitEntity, f13 + f19, f14 + f20, f17 + f19, f18 + f20, false, arrayList2, (BaseUnit) null);
                        if (arrayList2.size() > 0) {
                            unitEntity.posX = ((PointF) arrayList2.get(0)).a;
                            unitEntity.posY = ((PointF) arrayList2.get(0)).b;
                            z17 = true;
                        }
                        if (!z17) {
                            a(unitEntity, f13 + f19, f14 + f20, f13 + (200.0f * (-f16)) + f19, f14 + (200.0f * (-f15)) + f20, false, arrayList2, (BaseUnit) null);
                            if (arrayList2.size() > 0) {
                                unitEntity.posX = ((PointF) arrayList2.get(0)).a;
                                unitEntity.posY = ((PointF) arrayList2.get(0)).b;
                                z17 = true;
                            }
                        }
                        if (!z17) {
                            unitEntity.posX += 3 * gameEngine.tileMap.tileWorldSizeX;
                            unitEntity.posY += gameEngine.tileMap.tileWorldSizeX;
                        }
                        if (z17) {
                            float f21 = unitEntity.posX - f13;
                            float f22 = unitEntity.posY - f14;
                            float f23 = gameEngine.worldHeight;
                            float f24 = gameEngine.screenWidth;
                            gameEngine.cameraBoundsMinX += f21;
                            gameEngine.cameraBoundsMinY += f22;
                            gameEngine.worldHeight += gameEngine.cameraBoundsMinX;
                            gameEngine.screenWidth += gameEngine.cameraBoundsMinY;
                            float f25 = gameEngine.worldHeight;
                            float f26 = gameEngine.screenWidth;
                            gameEngine.clampCameraPosition();
                            float f27 = gameEngine.worldHeight - f25;
                            float f28 = gameEngine.screenWidth - f26;
                            gameEngine.cameraBoundsMinX += f27;
                            gameEngine.cameraBoundsMinY += f28;
                            float f29 = (f23 + f21) - gameEngine.worldHeight;
                            float f30 = (f24 + f22) - gameEngine.screenWidth;
                            if (Utility.abs(f29) > 1.0f) {
                                this.buildingPlaceX += f29 * gameEngine.cameraDragStartY;
                            }
                            if (Utility.abs(f30) > 1.0f) {
                                this.buildingPlaceY += f30 * gameEngine.cameraDragStartY;
                            }
                            gameEngine.worldHeight -= gameEngine.cameraBoundsMinX;
                            gameEngine.screenWidth -= gameEngine.cameraBoundsMinY;
                        }
                    }
                }
            }
            if (z8) {
                clearCurrentAction();
                if (this.isQueuedBuild) {
                    clearSelection();
                }
            }
        }
    }

    /* renamed from: m */
    public boolean shouldShowMouseCursor() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (GameEngine.isIOSVersion() && gameEngine.settingsEngine.isMouseSupportEnabled && !isMouseSelectionActive() && !canUseMouseSelection()) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public boolean isMouseSelectionActive() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (GameEngine.isIOSVersion() && gameEngine.settingsEngine.isMouseSupportEnabled && this.isSelectionBoxActive && !this.isInputDisabled && !this.showDebugInfo) {
            int i = 1;
            int i2 = 2;
            if (gameEngine.settingsEngine.mousePlacement == 2) {
                i = 2;
                i2 = 1;
            }
            if (gameEngine.e(i)) {
            }
            if (gameEngine.e(i2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: o */
    public boolean isMouseInputActive() {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!GameEngine.isPCVersion() || !gameEngine.settingsEngine.isMouseSupportEnabled) {
            return false;
        }
        if (this.isSelectionBoxActive || this.isMousePressed) {
            int i = 1;
            int i2 = 2;
            if (gameEngine.settingsEngine.mousePlacement == 2) {
                i = 2;
                i2 = 1;
            }
            if (gameEngine.e(i)) {
                return true;
            }
            if (gameEngine.e(i2)) {
            }
            return false;
        }
        return false;
    }

    /* renamed from: p */
    public boolean canUseMouseSelection() {
        if (this.isSelectionBoxActive && !this.isInputDisabled && !this.showDebugInfo) {
            return isMouseInputActive();
        }
        return false;
    }

    /* renamed from: a */
    public void drawButtonAndHandleEvent(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (baseUnit != null && this.lastSelectedUnit == baseUnit && this.lastSelectionTime < 40.0f && !drawSelectionBox(gameEngine)) {
            if (!drawRectWithBorder(gameEngine)) {
                clearSelection();
            }
            selectAllSimilarBuildings(baseUnit);
        } else if (baseUnit != null) {
            if (!drawRectWithBorder(gameEngine) && !drawSelectionBox(gameEngine)) {
                clearSelection();
            }
            drawTeamResources(baseUnit, drawSelectionBox(gameEngine));
            this.lastSelectedUnit = baseUnit;
            this.lastSelectionTime = 0.0f;
        }
    }

    /* renamed from: a */
    public boolean drawButtonAndHandleEventWithStyle(BaseUnit baseUnit, boolean z, float f, float f2, Point point) {
        GameEngine.getInstance();
        PlayerTeam selectedUnitsTeam = getSelectedUnitsTeam();
        boolean zC = selectedUnitsTeam.c(baseUnit.team);
        if (zC && hasCombatUnitsSelected() && m302q(baseUnit)) {
            showAttackFeedback(baseUnit);
            return true;
        }
        if (selectedUnitsTeam.d(baseUnit.team) && ((baseUnit.currentHealth < baseUnit.maxHealth || baseUnit.deceleration < 1.0f) && getSelectedUnitCount() != 0)) {
            boolean z2 = true;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            if (baseUnit.getUnitAIPathfindCost() && canSelectedUnitsReachUnit(baseUnit)) {
                z3 = true;
            }
            Iterator it = this.selectedUnitsList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                GameObject gameObject = (GameObject) it.next();
                if (gameObject instanceof UnitEntity) {
                    UnitEntity unitEntity = (UnitEntity) gameObject;
                    if (!unitEntity.isSelected) {
                        continue;
                    } else {
                        if (!canControlUnit(unitEntity)) {
                            z2 = false;
                            break;
                        }
                        if (!unitEntity.isBuildingBlocked(baseUnit)) {
                            z2 = false;
                            break;
                        }
                        if (unitEntity.isUnitVisible()) {
                            z5 = true;
                        }
                        UnitCommand unitCommandAr = unitEntity.ar();
                        if (unitCommandAr != null && unitCommandAr.getCommandType() == UnitCommandType.repair) {
                            z4 = true;
                        }
                    }
                }
            }
            if (z2 && (!z4 || !z3)) {
                if (z5) {
                    showRepairFeedback(baseUnit);
                    return true;
                }
                showRepairFeedback(baseUnit);
                return true;
            }
        }
        if (baseUnit.getUnitHealthPercent() > 0.0f && getSelectedUnitCount() != 0) {
            boolean z6 = true;
            Iterator it2 = GameObject.fastGameObjectList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                GameObject gameObject2 = (GameObject) it2.next();
                if (gameObject2 instanceof UnitEntity) {
                    UnitEntity unitEntity2 = (UnitEntity) gameObject2;
                    if (!unitEntity2.isSelected) {
                        continue;
                    } else {
                        if (!canControlUnit(unitEntity2)) {
                            z6 = false;
                            break;
                        }
                        if (!unitEntity2.h(baseUnit, true)) {
                            z6 = false;
                            break;
                        }
                    }
                }
            }
            if (z6) {
                isPressedInRect(baseUnit);
                return true;
            }
        }
        if (baseUnit.getUnitAIPathfindCost() && canSelectedUnitsReachUnit(baseUnit)) {
            issueRepairCommand(baseUnit);
            return true;
        }
        if (GameEngine.isPCVersion() && hasMovableUnitsSelected() && canSelectedUnitsReachTarget(baseUnit)) {
            issueAttackCommand(baseUnit);
            return true;
        }
        boolean z7 = false;
        if ((!z || baseUnit.isRevealer()) && !selectedUnitsTeam.c(baseUnit.team)) {
            if (baseUnit.isBuildingLocked()) {
                if (baseUnit.getBuildingTargetRect().a()) {
                    z7 = true;
                }
            } else if (!baseUnit.isAttacking) {
                z7 = true;
            }
            if (!z7 && !baseUnit.isBuildingSelectable() && canSelectBuildings()) {
                z7 = true;
            }
        }
        if (!z7 && zC && hasCombatUnitsSelected()) {
            showCommandFeedback(baseUnit.posX, baseUnit.posY, baseUnit.posZ);
            return true;
        }
        return false;
    }

    /* renamed from: q */
    public int getSelectedUnitCount() {
        return this.selectedUnitCount;
    }

    /* renamed from: a */
    void setTargetForCommand(Command command) {
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) gameObject;
                if (unitEntity.isSelected && canControlUnit(unitEntity)) {
                    command.setTargetUnit(unitEntity);
                }
            }
        }
    }

    /* renamed from: r */
    public PlayerTeam getSelectedUnitsTeam() {
        GameEngine gameEngine = GameEngine.getInstance();
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.team == gameEngine.playerTeam) {
                    return unitEntity.team;
                }
            }
        }
        Iterator it2 = this.selectedUnitsList.iterator();
        while (it2.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it2.next();
            if (baseUnit2 instanceof UnitEntity) {
                UnitEntity unitEntity2 = (UnitEntity) baseUnit2;
                if (canControlUnit(unitEntity2)) {
                    return unitEntity2.team;
                }
            }
        }
        return gameEngine.playerTeam;
    }

    /* renamed from: s */
    public UnitEntity getFirstSelectedUnit() {
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                return (UnitEntity) baseUnit;
            }
        }
        return null;
    }

    /* renamed from: t */
    public UnitEntity getFirstControllableSelectedUnit() {
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (canControlUnit(unitEntity)) {
                    return unitEntity;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    void drawButtonAndHandleEventAdvanced(Command command, AbstractUnitAction abstractUnitAction, boolean z) {
        AbstractUnitAction abstractUnitActionA;
        if (abstractUnitAction instanceof WrapperUnitAction) {
            command.setTargetUnit(((WrapperUnitAction) abstractUnitAction).b);
            return;
        }
        ActionId actionId = abstractUnitAction.getActionId();
        UnitEntity unitEntity = null;
        int i = -99;
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof UnitEntity) {
                UnitEntity unitEntity2 = (UnitEntity) gameObject;
                if (unitEntity2.isSelected && canControlUnit(unitEntity2) && (abstractUnitActionA = unitEntity2.validateActionId(actionId)) != null && abstractUnitActionA.canUpgrade(unitEntity2) && (abstractUnitActionA.drawTooltip((BaseUnit) unitEntity2, true) || z)) {
                    int iA = 0;
                    if (unitEntity2 instanceof FactoryQueueInterface) {
                        iA = ((FactoryQueueInterface) unitEntity2).a(actionId, true);
                        if (unitEntity != null) {
                            if (!z) {
                                if (iA >= i) {
                                    break;
                                }
                            } else if (iA <= i) {
                                break;
                            }
                        }
                    }
                    unitEntity = unitEntity2;
                    i = iA;
                }
            }
        }
        if (unitEntity != null) {
            command.setTargetUnit(unitEntity);
        }
    }

    /* renamed from: a */
    boolean drawRectCoords(AbstractUnitAction abstractUnitAction, float f, float f2) {
        AbstractUnitAction abstractUnitActionA;
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            UnitEntity unitEntity = wrapperUnitAction.b;
            AbstractUnitAction abstractUnitActionP_ = wrapperUnitAction.p_();
            boolean z = false;
            if (abstractUnitActionP_.canUpgrade(unitEntity) && abstractUnitActionP_.drawTooltip((BaseUnit) unitEntity, true) && !unitEntity.a(abstractUnitActionP_, f, f2)) {
                z = true;
            }
            return z;
        }
        boolean z2 = false;
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof UnitEntity) {
                UnitEntity unitEntity2 = (UnitEntity) gameObject;
                if (unitEntity2.isSelected && canControlUnit(unitEntity2) && (abstractUnitActionA = unitEntity2.validateActionId(abstractUnitAction.getActionId())) != null && abstractUnitActionA.canUpgrade(unitEntity2) && abstractUnitActionA.drawTooltip((BaseUnit) unitEntity2, true)) {
                    if (!unitEntity2.a(abstractUnitActionA, f, f2)) {
                        z2 = true;
                    } else {
                        return false;
                    }
                }
            }
        }
        if (!z2) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    void drawActionPreviewWithTarget(Command command, AbstractUnitAction abstractUnitAction) {
        AbstractUnitAction abstractUnitActionA;
        if (abstractUnitAction instanceof WrapperUnitAction) {
            command.setTargetUnit(((WrapperUnitAction) abstractUnitAction).b);
            return;
        }
        ActionId actionId = abstractUnitAction.getActionId();
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) gameObject;
                if (unitEntity.isSelected && canControlUnit(unitEntity) && (abstractUnitActionA = unitEntity.validateActionId(actionId)) != null && abstractUnitActionA.canUpgrade(unitEntity)) {
                    command.setTargetUnit(unitEntity);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean drawActionPreviewWithFlag(AbstractUnitAction abstractUnitAction, boolean z) {
        AbstractUnitAction abstractUnitActionA;
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            return wrapperUnitAction.drawTooltip((BaseUnit) wrapperUnitAction.b, true);
        }
        ActionId actionId = abstractUnitAction.getActionId();
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && canControlUnit(unitEntity) && (abstractUnitActionA = unitEntity.validateActionId(actionId)) != null && abstractUnitActionA.drawTooltip(unitEntity, z)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean setMenuDialog(AbstractUnitAction abstractUnitAction) {
        AbstractUnitAction abstractUnitActionA;
        ActionId actionId = abstractUnitAction.getActionId();
        if (abstractUnitAction.isLockedAndDisabled()) {
            return false;
        }
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            return wrapperUnitAction.isTargetingGround((BaseUnit) wrapperUnitAction.b);
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && canControlUnit(unitEntity) && (abstractUnitActionA = unitEntity.validateActionId(actionId)) != null && abstractUnitActionA.isTargetingGround((BaseUnit) unitEntity)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public boolean canUpgradeActionForSelectedUnits(AbstractUnitAction abstractUnitAction) {
        AbstractUnitAction abstractUnitActionA;
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            return wrapperUnitAction.canUpgrade(wrapperUnitAction.b);
        }
        ActionId actionId = abstractUnitAction.getActionId();
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && canControlUnit(unitEntity) && (abstractUnitActionA = unitEntity.validateActionId(actionId)) != null && abstractUnitActionA.canUpgrade(unitEntity)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public boolean isActionAvailableForSelectedUnits(AbstractUnitAction abstractUnitAction) {
        AbstractUnitAction abstractUnitActionA;
        boolean z = false;
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            return wrapperUnitAction.isNotAvailable(wrapperUnitAction.b);
        }
        ActionId actionId = abstractUnitAction.getActionId();
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && canControlUnit(unitEntity) && (abstractUnitActionA = unitEntity.validateActionId(actionId)) != null) {
                    if (!abstractUnitActionA.isNotAvailable(unitEntity)) {
                        return false;
                    }
                    z = true;
                }
            }
        }
        if (!z) {
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public String getActionIcon(AbstractUnitAction abstractUnitAction) {
        AbstractUnitAction abstractUnitActionA;
        String icon;
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            return wrapperUnitAction.getIcon(wrapperUnitAction.b);
        }
        ActionId actionId = abstractUnitAction.getActionId();
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && canControlUnit(unitEntity) && (abstractUnitActionA = unitEntity.validateActionId(actionId)) != null && abstractUnitActionA.isNotAvailable(unitEntity) && (icon = abstractUnitActionA.getIcon(unitEntity)) != null) {
                    return icon;
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public UnitList getUnitsForAction(AbstractUnitAction abstractUnitAction) {
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            this.tempUnitList.clear();
            if (wrapperUnitAction.b != null) {
                this.tempUnitList.add(wrapperUnitAction.b);
            }
            return this.tempUnitList;
        }
        return this.selectedUnitsList;
    }

    /* renamed from: f */
    public String getActionDisplayText(AbstractUnitAction abstractUnitAction) {
        AbstractUnitAction abstractUnitActionA;
        UnitList unitsForAction = getUnitsForAction(abstractUnitAction);
        ActionId actionId = abstractUnitAction.getActionId();
        String str = null;
        boolean z = false;
        Iterator it = unitsForAction.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (canControlUnit(unitEntity) && (abstractUnitActionA = unitEntity.validateActionId(actionId)) != null) {
                    if (abstractUnitActionA.getDisplayText() != null && !abstractUnitActionA.getDisplayText().b(unitEntity)) {
                        String strA = abstractUnitActionA.getDisplayText().a((BaseUnit) unitEntity, 4, true);
                        if (strA != null) {
                            str = strA;
                        }
                    } else {
                        z = true;
                    }
                }
            }
        }
        if (z) {
            return null;
        }
        return str;
    }

    /* renamed from: u */
    public boolean canSetRallyPoint() {
        if (this.selectedUnitCount == 0) {
            return false;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (!unitEntity.isSelected) {
                    continue;
                } else {
                    if (!canControlUnit(unitEntity)) {
                        return false;
                    }
                    ArrayList arrayListN = unitEntity.getAvailableActions();
                    boolean z = false;
                    if (arrayListN != null) {
                        Iterator it2 = arrayListN.iterator();
                        while (it2.hasNext()) {
                            if (((AbstractUnitAction) it2.next()).e() == ActionType.setRally) {
                                z = true;
                            }
                        }
                    }
                    if (!z) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public boolean addUnitToSelection(CommandType commandType) {
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (canControlUnit(unitEntity) && applyActionToCommandWithFlag(commandType, unitEntity)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean applyActionToCommandWithFlag(CommandType commandType, BaseUnit baseUnit) {
        if (baseUnit instanceof UnitEntity) {
            UnitEntity unitEntity = (UnitEntity) baseUnit;
            if ((commandType == CommandType.attack || commandType == CommandType.move) && !GameEngine.sendMessageToUnit(this.lastActionConfirmTime, 1000L)) {
                return true;
            }
            if (commandType == CommandType.newSelection) {
                if (GameEngine.getInstance().currentTick < 10) {
                    return false;
                }
                if (!GameEngine.sendMessageToUnit(this.lastActionCancelTime, 1000L)) {
                    return true;
                }
            }
            if (unitEntity.a(commandType)) {
                if (commandType == CommandType.attack || commandType == CommandType.move) {
                    this.lastActionConfirmTime = GameEngine.getCurrentTimeMillis();
                }
                if (commandType == CommandType.newSelection) {
                    this.lastActionCancelTime = GameEngine.getCurrentTimeMillis();
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: b */
    public void issueMoveCommand(float worldX, float worldY, Point ScreenPoint) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!hasMovableUnitsSelected()) {
            if (gameEngine.settingsEngine.isQuickRallyEnabled && canSetRallyPoint()) {
                b(worldX, worldY);
                return;
            }
            return;
        }
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        commandCreateCommandForSelectedUnits.isHighPriority = true;
        commandCreateCommandForSelectedUnits.setTargetPosition(worldX, worldY);
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        if (!addUnitToSelection(CommandType.move)) {
            gameEngine.soundEngine.playInterfaceSound(SoundEngine.moveSound, 0.2f);
        }
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(worldX, worldY, 0.0f, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.ap = 8;
            effectCreateEffect.V = 30.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.G = 2.8f * calculateCameraOpacity();
            effectCreateEffect.F = 1.6f * calculateCameraOpacity();
            effectCreateEffect.H = true;
        }
        if (ScreenPoint != null) {
            Point pointWorldToScreen = gameEngine.minimap.worldToScreen(ScreenPoint.worldX, ScreenPoint.worldY);
            Effect effectCreateEffect2 = gameEngine.effectManager.createEffect(pointWorldToScreen.worldX, pointWorldToScreen.worldY, 0.0f, EffectType.custom, true, EffectQuality.critical);
            if (effectCreateEffect2 != null) {
                effectCreateEffect2.ar = (short) 4;
                effectCreateEffect2.ap = 8;
                effectCreateEffect2.V = 35.0f;
                effectCreateEffect2.W = effectCreateEffect.V;
                effectCreateEffect2.r = true;
                effectCreateEffect2.E = 2.0f;
                effectCreateEffect2.G = 1.3f;
                effectCreateEffect2.F = 0.6f;
            }
        }
    }

    /* renamed from: c */
    public void issueMarchOrMoveCommand(float worldX, float worldY, Point screennPoint) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (this.isDoubleClick && gameEngine.settingsEngine.isDoubleClickToAttackMoveEnabled && hasCombatUnitsSelected() && hasMovableUnitsSelected()) {
            issueAttackCommand(worldX, worldY, screennPoint);
        } else {
            issueMoveCommand(worldX, worldY, screennPoint);
        }
    }

    /* renamed from: d */
    public void issueAttackCommand(float worldX, float worldY, Point screenPoint) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        commandCreateCommandForSelectedUnits.isHighPriority = true;
        commandCreateCommandForSelectedUnits.setAttackPosition(worldX, worldY);
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        if (!addUnitToSelection(CommandType.move)) {
            gameEngine.soundEngine.playInterfaceSound(SoundEngine.moveSound, 0.2f);
        }
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(worldX, worldY, 0.0f, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.aq = 17;
            effectCreateEffect.ap = 2;
            effectCreateEffect.V = 30.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.Z = 1.0f;
            effectCreateEffect.G = 1.9f * calculateCameraOpacity();
            effectCreateEffect.F = 3.5f * calculateCameraOpacity();
            effectCreateEffect.H = true;
        }
        if (screenPoint != null) {
            Point pointWorldToScreen = gameEngine.minimap.worldToScreen(screenPoint.worldX, screenPoint.worldY);
            Effect effectCreateEffect2 = gameEngine.effectManager.createEffect(pointWorldToScreen.worldX, pointWorldToScreen.worldY, 0.0f, EffectType.custom, true, EffectQuality.critical);
            if (effectCreateEffect2 != null) {
                effectCreateEffect2.ar = (short) 4;
                effectCreateEffect2.ap = 9;
                effectCreateEffect2.V = 35.0f;
                effectCreateEffect2.W = effectCreateEffect.V;
                effectCreateEffect2.r = true;
                effectCreateEffect2.E = 2.0f;
                effectCreateEffect2.G = 1.3f;
                effectCreateEffect2.F = 0.6f;
            }
        }
    }

    /* renamed from: v */
    public void stopSelectedUnits() {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        commandCreateCommandForSelectedUnits.executeUnitCommand();
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.moveSound, 0.2f);
    }

    /* renamed from: a */
    public void unknownFun(AbstractUnitAction abstractUnitAction, PointF pointF, BaseUnit baseUnit, Command command) {
        if (abstractUnitAction instanceof C0004g) {
            GameEngine.getInstance();
        }
    }

    /* renamed from: b */
    public void executeUnitAction(AbstractUnitAction abstractUnitAction, float f, float f2) {
        GameEngine gameEngine = GameEngine.getInstance();
        PointF pointF = new PointF(f, f2);
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        if (!abstractUnitAction.getTargetUnit()) {
            drawActionPreviewWithTarget(commandCreateCommandForSelectedUnits, abstractUnitAction);
        } else {
            drawButtonAndHandleEventAdvanced(commandCreateCommandForSelectedUnits, abstractUnitAction, false);
        }
        commandCreateCommandForSelectedUnits.a(abstractUnitAction.getActionId(), pointF, (BaseUnit) null);
        unknownFun(abstractUnitAction, pointF, (BaseUnit) null, commandCreateCommandForSelectedUnits);
        if (!abstractUnitAction.a(f, f2)) {
            gameEngine.soundEngine.playInterfaceSound(SoundEngine.moveSound, 0.2f);
            Effect effectCreateEffect = gameEngine.effectManager.createEffect(f, f2, 0.0f, EffectType.custom, true, EffectQuality.critical);
            if (effectCreateEffect != null) {
                effectCreateEffect.ap = 9;
                effectCreateEffect.V = 60.0f;
                effectCreateEffect.W = effectCreateEffect.V;
                effectCreateEffect.r = true;
                effectCreateEffect.E = 2.0f;
                effectCreateEffect.G = 3.8f * calculateCameraOpacity();
                effectCreateEffect.F = 2.0f * calculateCameraOpacity();
                effectCreateEffect.H = true;
                effectCreateEffect.Z = 1.5f;
            }
        }
    }

    /* renamed from: b */
    public void isPressedInRect(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        commandCreateCommandForSelectedUnits.setReclaimTarget(baseUnit);
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.moveSound, 0.2f);
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(baseUnit.posX, baseUnit.posY, baseUnit.posZ, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.ap = 12;
            effectCreateEffect.V = 25.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.H = true;
            effectCreateEffect.G = 1.2f * calculateCameraOpacity();
            effectCreateEffect.F = 1.8f * calculateCameraOpacity();
        }
    }

    public void b(float f, float f2) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateBaseCommand = createBaseCommand();
        setTargetForCommand(commandCreateBaseCommand);
        commandCreateBaseCommand.setPoint(new PointF(f, f2));
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.moveSound, 0.2f);
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(f, f2, 0.0f, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.ap = 8;
            effectCreateEffect.V = 65.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.H = true;
            effectCreateEffect.Z = 2.0f;
            effectCreateEffect.G = 2.0f * calculateCameraOpacity();
            effectCreateEffect.F = 1.5f * calculateCameraOpacity();
        }
    }

    /* renamed from: a */
    public void applyActionToCommand(float f, float f2, Point point, PingMapAction pingMapAction) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!gameEngine.settingsEngine.shouldShowMapPingsOnBattlefield && !gameEngine.settingsEngine.shouldShowMapPingsOnMinimap) {
            showMediumPriorityMessage("Cannot send map ping, you have disabled both battlefield and minimap pings in your settings");
            return;
        }
        createCommandForSelectedUnits().a(pingMapAction.getActionId(), new PointF(f, f2), (BaseUnit) null);
        if (this.lastUpdateTime == 0 || this.lastUpdateTime + 15000 < System.currentTimeMillis()) {
            this.lastUpdateTime = System.currentTimeMillis();
            gameEngine.networkEngine.l("MAP PING - [i:" + pingMapAction.K() + "]");
        }
    }

    /* renamed from: a */
    public void sendMapPing(float f, float f2, PlayerTeam playerTeam, PingMapAction pingMapAction) {
        Effect effectCreateEffect;
        GameEngine gameEngine = GameEngine.getInstance();
        int iOrdinal = 7 + pingMapAction.a.ordinal();
        if (!gameEngine.settingsEngine.shouldShowMapPingsOnBattlefield && !gameEngine.settingsEngine.shouldShowMapPingsOnMinimap) {
            if (!this.isFirstUpdate && !gameEngine.replayEngine.j()) {
                this.isFirstUpdate = true;
                this.messageManager.addMessage((String) null, "[WARNING: A player send a map ping, but you have disabled both battlefield and minimap pings in your settings]");
                return;
            }
            return;
        }
        if (gameEngine.settingsEngine.shouldShowMapPingsOnBattlefield) {
            Effect effectCreateEffect2 = gameEngine.effectManager.createEffect(f, f2, 0.0f, EffectType.custom, true, EffectQuality.critical);
            if (effectCreateEffect2 != null) {
                effectCreateEffect2.aq = 9;
                effectCreateEffect2.ap = 6;
                effectCreateEffect2.E = 0.7f;
                effectCreateEffect2.V = 490.0f;
                effectCreateEffect2.W = effectCreateEffect2.V;
                effectCreateEffect2.r = true;
                effectCreateEffect2.S = 6.0f;
                effectCreateEffect2.T = 60.0f;
                effectCreateEffect2.J -= effectCreateEffect2.S;
                effectCreateEffect2.G = 2.0f * 1.0f;
                effectCreateEffect2.F = effectCreateEffect2.G;
                effectCreateEffect2.ao = -0.5f;
                effectCreateEffect2.H = true;
                if (playerTeam != null) {
                    effectCreateEffect2.x = playerTeam.getTeamUnitCount();
                    if (GameEngine.isDesktopVersion()) {
                        effectCreateEffect2.B = new LightingColorFilter(effectCreateEffect2.x, 0);
                    }
                }
            }
            if (iOrdinal != -1 && (effectCreateEffect = gameEngine.effectManager.createEffect(f, f2, 0.0f, EffectType.custom, true, EffectQuality.critical)) != null) {
                effectCreateEffect.aq = 9;
                effectCreateEffect.ap = iOrdinal;
                effectCreateEffect.V = 490.0f;
                effectCreateEffect.W = effectCreateEffect.V;
                effectCreateEffect.r = true;
                effectCreateEffect.E = 1.2f;
                effectCreateEffect.S = 6.0f;
                effectCreateEffect.T = 60.0f;
                effectCreateEffect.J -= effectCreateEffect.S;
                effectCreateEffect.G = 2.0f * 1.0f;
                effectCreateEffect.F = effectCreateEffect.G;
                effectCreateEffect.ao = -0.7f;
                effectCreateEffect.H = true;
            }
        }
        if (gameEngine.settingsEngine.shouldShowMapPingsOnMinimap) {
            Point pointWorldToScreen = gameEngine.minimap.worldToScreen(f, f2);
            Effect effectCreateEffect3 = gameEngine.effectManager.createEffect(pointWorldToScreen.worldX, pointWorldToScreen.worldY, 0.0f, EffectType.custom, true, EffectQuality.critical);
            if (effectCreateEffect3 != null) {
                effectCreateEffect3.ar = (short) 4;
                effectCreateEffect3.aq = 9;
                effectCreateEffect3.ap = 6;
                effectCreateEffect3.E = 0.8f;
                effectCreateEffect3.V = 470.0f;
                effectCreateEffect3.W = effectCreateEffect3.V;
                effectCreateEffect3.r = true;
                effectCreateEffect3.J -= 2.0f;
                effectCreateEffect3.S = 2.0f;
                effectCreateEffect3.T = 60.0f;
                effectCreateEffect3.ao = -0.5f;
                if (playerTeam != null) {
                    effectCreateEffect3.x = playerTeam.getTeamUnitCount();
                    if (GameEngine.isDesktopVersion()) {
                        effectCreateEffect3.B = new LightingColorFilter(effectCreateEffect3.x, 0);
                    }
                }
                effectCreateEffect3.G = 1.0f;
                effectCreateEffect3.F = 1.0f;
            }
            Effect effectCreateEffect4 = gameEngine.effectManager.createEffect(pointWorldToScreen.worldX, pointWorldToScreen.worldY, 0.0f, EffectType.custom, true, EffectQuality.critical);
            if (effectCreateEffect4 != null) {
                effectCreateEffect4.ar = (short) 4;
                effectCreateEffect4.aq = 9;
                effectCreateEffect4.ap = iOrdinal;
                effectCreateEffect4.V = 470.0f;
                effectCreateEffect4.W = effectCreateEffect4.V;
                effectCreateEffect4.r = true;
                effectCreateEffect4.E = 0.8f;
                effectCreateEffect4.J -= 2.0f;
                effectCreateEffect4.S = 2.0f;
                effectCreateEffect4.T = 60.0f;
                if (playerTeam != null) {
                }
                effectCreateEffect4.G = 1.0f;
                effectCreateEffect4.F = 1.0f;
                effectCreateEffect4.ao = -0.7f;
            }
        }
    }

    /* renamed from: w */
    public Command createBaseCommand() {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForTeam = gameEngine.commandController.createCommandForTeam(gameEngine.playerTeam);
        if (gameEngine.networkEngine.B) {
            commandCreateCommandForTeam.sourceTeam = gameEngine.playerTeam;
        }
        return commandCreateCommandForTeam;
    }

    /* renamed from: x */
    public Command createCommandForSelectedUnits() {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateBaseCommand = createBaseCommand();
        if (drawRectWithBorder(gameEngine)) {
            commandCreateBaseCommand.isQueued = true;
        }
        return commandCreateBaseCommand;
    }

    /* renamed from: c */
    public void showAttackFeedback(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        commandCreateCommandForSelectedUnits.setAttackMode(baseUnit);
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        if (!addUnitToSelection(CommandType.attack)) {
            gameEngine.soundEngine.playInterfaceSound(SoundEngine.attack2Sound, 1.0f);
        }
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(baseUnit.posX, baseUnit.posY, baseUnit.posZ, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.b = baseUnit;
            effectCreateEffect.I = 0.0f;
            effectCreateEffect.J = 0.0f;
            effectCreateEffect.K = 0.0f;
            effectCreateEffect.ap = 9;
            effectCreateEffect.V = 35.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 1.5f;
            effectCreateEffect.H = true;
            effectCreateEffect.Z = 0.8f;
            effectCreateEffect.G = 1.9f * calculateCameraOpacity();
            effectCreateEffect.F = 3.3f * calculateCameraOpacity();
        }
        Effect effectCreateEffect2 = gameEngine.effectManager.createEffect(baseUnit.posX, baseUnit.posY, baseUnit.posZ, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect2 != null) {
            effectCreateEffect2.b = baseUnit;
            effectCreateEffect2.I = 0.0f;
            effectCreateEffect2.J = 0.0f;
            effectCreateEffect2.K = 0.0f;
            effectCreateEffect2.aq = 17;
            effectCreateEffect2.ap = 0;
            effectCreateEffect2.V = 25.0f;
            effectCreateEffect2.W = effectCreateEffect2.V;
            effectCreateEffect2.r = true;
            effectCreateEffect2.E = 1.0f;
            effectCreateEffect2.H = true;
            effectCreateEffect2.Z = 0.8f;
            effectCreateEffect2.G = 2.2f * calculateCameraOpacity();
            effectCreateEffect2.F = 1.1f * calculateCameraOpacity();
        }
    }

    /* renamed from: d */
    public void showRepairFeedback(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        commandCreateCommandForSelectedUnits.setRepairTarget(baseUnit);
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.attack2Sound, 1.0f);
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(baseUnit.posX, baseUnit.posY, baseUnit.posZ, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.ap = 10;
            effectCreateEffect.V = 35.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.H = true;
            effectCreateEffect.G = 1.5f * calculateCameraOpacity();
            effectCreateEffect.F = 2.2f * calculateCameraOpacity();
        }
    }

    /* renamed from: e */
    public void issueReclaimCommand(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        commandCreateCommandForSelectedUnits.setGuardTarget(baseUnit);
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.attack2Sound, 1.0f);
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(baseUnit.posX, baseUnit.posY, baseUnit.posZ, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.aq = 17;
            effectCreateEffect.ap = 1;
            effectCreateEffect.V = 40.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 1.0f;
            effectCreateEffect.H = true;
            effectCreateEffect.Z = 0.0f;
            effectCreateEffect.G = 1.2f * calculateCameraOpacity();
            effectCreateEffect.F = 1.9f * calculateCameraOpacity();
        }
    }

    /* renamed from: a */
    public void showCommandFeedback(float f, float f2, float f3) {
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.interfaceErrorSound, 0.2f);
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(f, f2, f3, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.aq = 9;
            effectCreateEffect.ap = 14;
            effectCreateEffect.V = 10.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.Z = 0.0f;
            effectCreateEffect.G = 1.1f * calculateCameraOpacity();
            effectCreateEffect.F = 1.6f * calculateCameraOpacity();
            effectCreateEffect.H = true;
        }
    }

    /* renamed from: a */
    public void executeUnitAction(float f, float f2, Point point, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        commandCreateCommandForSelectedUnits.setPatrolTarget(f, f2);
        if (!z) {
            commandCreateCommandForSelectedUnits.isQueued = true;
        }
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.moveSound, 0.2f);
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(f, f2, 0.0f, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.aq = 17;
            effectCreateEffect.ap = 0;
            effectCreateEffect.V = 40.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.Z = 8.0f;
            effectCreateEffect.G = 1.1f * calculateCameraOpacity();
            effectCreateEffect.F = 1.9f * calculateCameraOpacity();
            effectCreateEffect.H = true;
        }
        if (point != null) {
            Point pointWorldToScreen = gameEngine.minimap.worldToScreen(point.worldX, point.worldY);
            Effect effectCreateEffect2 = gameEngine.effectManager.createEffect(pointWorldToScreen.worldX, pointWorldToScreen.worldY, 0.0f, EffectType.custom, true, EffectQuality.critical);
            if (effectCreateEffect2 != null) {
                effectCreateEffect2.ar = (short) 4;
                effectCreateEffect2.ap = 9;
                effectCreateEffect2.V = 35.0f;
                effectCreateEffect2.W = effectCreateEffect.V;
                effectCreateEffect2.r = true;
                effectCreateEffect2.E = 2.0f;
                effectCreateEffect2.G = 1.3f;
                effectCreateEffect2.F = 0.6f;
            }
        }
    }

    /* renamed from: f */
    public void issueRepairCommand(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        commandCreateCommandForSelectedUnits.setLoadIntoTarget(baseUnit);
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.attack2Sound, 1.0f);
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(baseUnit.posX, baseUnit.posY, baseUnit.posZ, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.ap = 11;
            effectCreateEffect.V = 25.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.H = true;
            effectCreateEffect.G = 1.8f * calculateCameraOpacity();
            effectCreateEffect.F = 1.6f * calculateCameraOpacity();
        }
    }

    /* renamed from: g */
    public void issueAttackCommand(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        Command commandCreateCommandForSelectedUnits = createCommandForSelectedUnits();
        setTargetForCommand(commandCreateCommandForSelectedUnits);
        commandCreateCommandForSelectedUnits.setLoadUpTarget(baseUnit);
        gameEngine.soundEngine.playInterfaceSound(SoundEngine.attack2Sound, 1.0f);
        Effect effectCreateEffect = gameEngine.effectManager.createEffect(baseUnit.posX, baseUnit.posY, baseUnit.posZ, EffectType.custom, true, EffectQuality.critical);
        if (effectCreateEffect != null) {
            effectCreateEffect.ap = 11;
            effectCreateEffect.V = 25.0f;
            effectCreateEffect.W = effectCreateEffect.V;
            effectCreateEffect.r = true;
            effectCreateEffect.E = 2.0f;
            effectCreateEffect.H = true;
            effectCreateEffect.G = 1.8f * calculateCameraOpacity();
            effectCreateEffect.F = 1.6f * calculateCameraOpacity();
        }
    }

    /* renamed from: a */
    public BaseUnit findUnitAtPosition(float f, float f2, boolean z) {
        float f3;
        GameEngine gameEngine = GameEngine.getInstance();
        BaseUnit baseUnit = null;
        float f4 = -1.0f;
        float f5 = 10.0f / gameEngine.cameraDragStartY;
        float f6 = 5.0f / gameEngine.cameraDragStartY;
        float f7 = 5.0f / gameEngine.cameraDragStartY;
        PlayerTeam selectedUnitsTeam = getSelectedUnitsTeam();
        Iterator it = BaseUnit.bE.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it.next();
            if (z) {
                if (!baseUnit2.isRevealer()) {
                    if (baseUnit2.isDestroyed && baseUnit2.unitTransportTarget == null) {
                        float fDistanceSq = Utility.distanceSq(f, f2, baseUnit2.posX, baseUnit2.posY - baseUnit2.posZ);
                        float fMo145do = baseUnit2.mo145do();
                        if (!baseUnit2.isSelected) {
                            f3 = fMo145do + f5;
                        } else {
                            f3 = fMo145do + f6;
                        }
                        boolean zC = selectedUnitsTeam.c(baseUnit2.team);
                        if (zC) {
                            f3 += f7;
                        }
                        if (fDistanceSq < f3 * f3 && (!zC || baseUnit2.getUnitAIPriority())) {
                            if (baseUnit == null || fDistanceSq < f4) {
                                baseUnit = baseUnit2;
                                f4 = fDistanceSq;
                            }
                        }
                    }
                }
            } else if (!baseUnit2.getUnitState()) {
                if (baseUnit2.isDestroyed) {
                }
            }
        }
        if (baseUnit != null && baseUnit.team != gameEngine.playerTeam && !baseUnit.getWeight()) {
            return null;
        }
        return baseUnit;
    }

    /* renamed from: b */
    public void selectUnitsInArea(float x, float y, float radius) {
        GameEngine gameEngine = GameEngine.getInstance();
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof BaseUnit) {
                BaseUnit baseUnit = (BaseUnit) gameObject;
                if (!baseUnit.isDestroyed && baseUnit.unitTransportTarget == null && baseUnit.team == gameEngine.playerTeam && Utility.distanceSq(x, y, baseUnit.posX, baseUnit.posY - baseUnit.posZ) < radius * radius) {
                    selectUnit(baseUnit);
                }
            }
        }
    }

    /* renamed from: h */
    public void selectAllSimilarBuildings(BaseUnit baseUnit) {
        this.lastSelectedUnit = null;
        GameEngine gameEngine = GameEngine.getInstance();
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof BaseUnit) {
                BaseUnit baseUnit2 = (BaseUnit) gameObject;
                if (!baseUnit2.isDestroyed && baseUnit2.unitTransportTarget == null && baseUnit2.team == baseUnit.team && baseUnit2.isBuilding() && GameInterfaceRenderer.a(baseUnit2, baseUnit) && (baseUnit2.team == gameEngine.playerTeam || baseUnit2.getWeight())) {
                    selectUnit(baseUnit2);
                }
            }
        }
    }

    /* renamed from: y */
    public void clearSelection() {
        this.lastSelectedUnit = null;
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof BaseUnit) {
                ((BaseUnit) gameObject).isSelected = false;
            }
        }
        this.selectedUnitCount = 0;
        this.selectionChangeCounter++;
        this.selectedUnitsList.clear();
        notifySelectionChanged();
    }

    /* renamed from: i */
    public boolean canUnitBeSelected(BaseUnit baseUnit) {
        if (baseUnit.isRevealer()) {
            return false;
        }
        PlayerTeam playerTeam = GameEngine.getInstance().playerTeam;
        if (playerTeam != null && playerTeam.c(baseUnit.team) && !baseUnit.getUnitAIPriority()) {
            return false;
        }
        return true;
    }

    /* renamed from: j */
    public boolean selectUnit(BaseUnit baseUnit) {
        if (baseUnit.isSelected) {
            return true;
        }
        if (!canUnitBeSelected(baseUnit)) {
            return false;
        }
        addToSelection(baseUnit);
        applyActionToCommandWithFlag(CommandType.newSelection, baseUnit);
        return true;
    }

    /* renamed from: k */
    public void addToSelection(BaseUnit baseUnit) {
        if (baseUnit.isSelected || !canUnitBeSelected(baseUnit)) {
            return;
        }
        baseUnit.isSelected = true;
        baseUnit.lastSelectedTick = GameEngine.getInstance().lastTickTime;
        this.selectedUnitCount++;
        if (!(baseUnit instanceof EditorOrBuilder)) {
            lastSelectedNonBuilderUnit = baseUnit;
        }
        this.selectionChangeCounter++;
        this.selectedUnitsList.add(baseUnit);
        notifySelectionChanged();
    }

    /* renamed from: z */
    public static ModInfo getLastSelectedUnitModInfo() {
        UnitType unitTypeR;
        BaseUnit baseUnit = lastSelectedNonBuilderUnit;
        if (baseUnit == null || (unitTypeR = baseUnit.r()) == null || !(unitTypeR instanceof CustomUnitConfig)) {
            return null;
        }
        return ((CustomUnitConfig) unitTypeR).modInfo;
    }

    /* renamed from: a */
    public void drawTeamResources(BaseUnit baseUnit, boolean z) {
        if (!z) {
            selectUnit(baseUnit);
        } else if (baseUnit.isSelected) {
            deselectUnit(baseUnit);
        } else {
            selectUnit(baseUnit);
        }
    }

    /* renamed from: l */
    public void deselectUnit(BaseUnit baseUnit) {
        if (baseUnit.isSelected) {
            baseUnit.isSelected = false;
            this.selectedUnitCount--;
            this.selectedUnitsList.remove(baseUnit);
            this.selectionChangeCounter++;
            notifySelectionChanged();
        }
    }

    /* renamed from: A */
    public boolean hasUpgradedUnitsSelected() {
        if (getSelectedUnitCount() == 0) {
            return false;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && canControlUnit(unitEntity)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: B */
    public boolean hasCombatUnitsSelected() {
        if (getSelectedUnitCount() == 0) {
            return false;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && canControlUnit(unitEntity) && unitEntity.canAttack()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: C */
    public boolean hasMovableUnitsSelected() {
        if (getSelectedUnitCount() == 0) {
            return false;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && unitEntity.isUnitVisible() && canControlUnit(unitEntity)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: D */
    public boolean canSelectBuildings() {
        if (getSelectedUnitCount() == 0) {
            return true;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.isSelected && !unitEntity.isBuildingSelectable()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: m */
    public boolean canControlUnit(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (baseUnit.getUnitStatus()) {
            return false;
        }
        if (baseUnit.team == gameEngine.playerTeam) {
            return true;
        }
        if ((baseUnit.team != null && baseUnit.team.b(gameEngine.playerTeam)) || gameEngine.isGameStarted || gameEngine.replayEngine.j()) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public boolean canSelectedUnitsReachUnit(BaseUnit baseUnit) {
        if (getSelectedUnitCount() == 0) {
            return false;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it.next();
            if (baseUnit2 instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit2;
                if (unitEntity.isSelected && unitEntity != baseUnit && canControlUnit(unitEntity) && baseUnit.getUnitHeight(unitEntity, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public boolean canSelectedUnitsReachTarget(BaseUnit baseUnit) {
        if (getSelectedUnitCount() == 0) {
            return false;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it.next();
            if (baseUnit2 instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit2;
                if (unitEntity.isSelected && unitEntity != baseUnit && canControlUnit(unitEntity) && unitEntity.getUnitHeight(baseUnit, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public boolean canSelectedUnitsReclaim(BaseUnit baseUnit) {
        if (getSelectedUnitCount() == 0) {
            return false;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it.next();
            if (baseUnit2 instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit2;
                if (unitEntity.isSelected && unitEntity != baseUnit && canControlUnit(unitEntity) && unitEntity.isBuildingBlocked(baseUnit)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: q, reason: collision with other method in class */
    public boolean m302q(BaseUnit baseUnit) {
        if (getSelectedUnitCount() == 0) {
            return false;
        }
        Iterator it = this.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit2 = (BaseUnit) it.next();
            if (baseUnit2 instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit2;
                if (unitEntity.isSelected && unitEntity != baseUnit && canControlUnit(unitEntity) && PathfindingUtils.a(unitEntity, baseUnit)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: E */
    public void emptyMethod() {
    }

    /* renamed from: F */
    public boolean returnsFalse() {
        return false;
    }

    @Override // com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) {
        this.interfaceRenderer.writeToOutputStream(gameOutputStream);
        gameOutputStream.writeByte(1);
        gameOutputStream.writeInt(this.buildQueueId);
    }

    public void a(GameInputStream gameInputStream, boolean z) {
        this.interfaceRenderer.a(gameInputStream, z);
        if (gameInputStream.readByte() >= 1) {
            this.buildQueueId = gameInputStream.readInt();
        }
    }

    public void a(UnitEntity unitEntity, float f, float f2, float f3, float f4, boolean z, ArrayList arrayList, BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        float f5 = unitEntity.posX;
        float f6 = unitEntity.posY;
        UnitEntity unitEntity2 = null;
        BaseUnit baseUnitFindCollisionSize = BaseUnit.findCollisionSize(unitEntity.r());
        if (!(baseUnitFindCollisionSize instanceof UnitEntity)) {
            GameEngine.logInfo("buildingBlockoutUnit not OrderableUnit is: " + baseUnitFindCollisionSize.getClass().getName());
        } else {
            unitEntity2 = (UnitEntity) baseUnitFindCollisionSize;
        }
        boolean z2 = false;
        gameEngine.tileMap.exportTmxToFile(f, f2);
        float f7 = gameEngine.tileMap.cursorTileX;
        float f8 = gameEngine.tileMap.cursorTileY;
        float fCZ = f7 + unitEntity.getUnitAIState();
        float fDa = f8 + unitEntity.getUnitAIPathfindStatus();
        float fCZ2 = f3 + unitEntity.getUnitAIState();
        float fDa2 = f4 + unitEntity.getUnitAIPathfindStatus();
        float fDistance = Utility.distance(fCZ, fDa, fCZ2, fDa2);
        float angleBetweenPoints = Utility.getAngleBetweenPoints(fCZ, fDa, fCZ2, fDa2);
        int i = 0;
        float f9 = 0.0f;
        while (true) {
            float f10 = f9;
            if (f10 <= fDistance) {
                gameEngine.tileMap.exportTmxToFile((fCZ + (Utility.fastCos(angleBetweenPoints) * f10)) - unitEntity.getUnitAIState(), (fDa + (Utility.fastSin(angleBetweenPoints) * f10)) - unitEntity.getUnitAIPathfindStatus());
                float f11 = gameEngine.tileMap.cursorTileX;
                float f12 = gameEngine.tileMap.cursorTileY;
                float fCZ3 = f11 + unitEntity.getUnitAIState();
                float fDa3 = f12 + unitEntity.getUnitAIPathfindStatus();
                unitEntity.posX = fCZ3;
                unitEntity.posY = fDa3;
                if ((!z2 || unitEntity2 == null || (!BuildPreview.doUnitsOverlap(unitEntity, unitEntity2) && !unitEntity.r(unitEntity2))) && 0 == 0) {
                    boolean zValidateBuildingPlacement = validateBuildingPlacement(unitEntity, fCZ3, fDa3, z, false, baseUnit);
                    if (arrayList != null && zValidateBuildingPlacement) {
                        arrayList.add(new PointF(fCZ3, fDa3));
                    }
                    if (zValidateBuildingPlacement) {
                        i++;
                        if (i >= 29) {
                            return;
                        }
                    }
                    z2 = true;
                    if (unitEntity2 != null) {
                        unitEntity2.posX = fCZ3;
                        unitEntity2.posY = fDa3;
                    }
                }
                f9 = f10 + gameEngine.tileMap.halfTileWorldSizeX;
            } else {
                unitEntity.posX = f5;
                unitEntity.posY = f6;
                return;
            }
        }
    }

    /* renamed from: a */
    public boolean validateBuildingPlacement(UnitEntity unitEntity, float f, float f2, boolean z, boolean z2, BaseUnit baseUnit) {
        boolean z3;
        GameEngine gameEngine = GameEngine.getInstance();
        float f3 = unitEntity.posX;
        float f4 = unitEntity.posY;
        unitEntity.posX = f;
        unitEntity.posY = f2;
        boolean zCanBePlacedAt = unitEntity.canBePlacedAt(gameEngine.playerTeam);
        if (BuildPreview.isUnitOverBlueprint(gameEngine.playerTeam, unitEntity, this.buildQueueId)) {
            zCanBePlacedAt = false;
        }
        if (baseUnit != null && baseUnit != null && (baseUnit instanceof UnitEntity)) {
            UnitEntity unitEntity2 = (UnitEntity) baseUnit;
            if (!unitEntity2.isUnitSelected()) {
                float fDistanceSq = Utility.distanceSq(unitEntity2.posX, unitEntity2.posY, unitEntity.posX, unitEntity.posY);
                float f5 = unitEntity2.f(unitEntity.r());
                if (f5 > 800000.0f) {
                    z3 = true;
                } else {
                    z3 = fDistanceSq <= f5 * f5;
                }
                if (!z3) {
                    zCanBePlacedAt = false;
                }
            }
        }
        boolean z4 = unitEntity.isUnitParalyzed;
        unitEntity.isUnitParalyzed = true;
        unitEntity.isUnitDisabled = zCanBePlacedAt;
        unitEntity.isUnitCapturable = !zCanBePlacedAt;
        unitEntity.isUnitUntargetable = z2;
        if (z) {
            gameEngine.graphicsEngine2.k();
            gameEngine.applyZoomTransform();
            unitEntity.d(0.0f);
            unitEntity.drawUnit(0.0f);
            unitEntity.isValidAttackTarget(0.0f, false);
            float heavyTankMovementSpeed = unitEntity.getHeavyTankMovementSpeed();
            if (heavyTankMovementSpeed > 30.0f) {
                com.corrodinggames.rts.gameFramework.utility.y.a((BaseUnit) unitEntity, heavyTankMovementSpeed, true, true);
            }
            unitEntity.scanForNukes();
            if (!z2) {
                unitEntity.N(-1);
            }
            gameEngine.graphicsEngine2.l();
        }
        unitEntity.posX = f3;
        unitEntity.posY = f4;
        unitEntity.isUnitUntargetable = false;
        unitEntity.isUnitParalyzed = z4;
        return zCanBePlacedAt;
    }

    /* renamed from: G */
    public void startGameEndSequence() {
        clearCurrentAction();
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.isTouchDown = true;
        gameEngine.gameStatistics.c();
        if (gameEngine.lastTick < 1500 && gameEngine.gameUI.editorOrBuilder != null) {
            gameEngine.isTouchMoving = true;
        }
        this.endGameScreen.update(0.0f);
        this.endGameScreen.loadStats();
    }

    /* renamed from: H */
    public void endGameSequence() {
        clearCurrentAction();
        GameEngine gameEngine = GameEngine.getInstance();
        gameEngine.touchStartY = true;
        gameEngine.gameStatistics.c();
        this.endGameScreen.update(0.0f);
        this.endGameScreen.loadStats();
    }

    /* renamed from: I */
    public void activatePingMapMode() {
        clearCurrentAction();
        this.selectedBuilder = null;
        this.currentAction = this.pingMapAction;
    }

    public void a(String str, Rect rect, Paint paint, Paint paint2) {
        Paint paint3;
        GameEngine gameEngine = GameEngine.getInstance();
        int i = 0;
        for (String str2 : Utility.splitByChar(str, '\n')) {
            if (i == 0) {
                paint3 = paint;
            } else {
                paint3 = paint2;
            }
            Paint paint4 = paint3;
            int lineHeight = C0005d.getLineHeight(paint4);
            gameEngine.graphicsEngine2.a(str2, rect.d(), rect.b + (lineHeight / 2) + (i * lineHeight), paint4);
            i++;
        }
    }

    /* renamed from: a */
    public boolean drawActionTooltip(AbstractUnitAction abstractUnitAction, boolean z, BaseUnit baseUnit, boolean z2, boolean z3) {
        return drawActionTooltip2(abstractUnitAction, z, baseUnit, z2, false, -1.0f, z3);
    }

    /* renamed from: a */
    public boolean drawActionTooltip2(AbstractUnitAction abstractUnitAction, boolean z, BaseUnit baseUnit, boolean z2, boolean z3, float f, boolean z4) {
        int buildingCount;
        int iA;
        Paint paint;
        Paint paint2;
        int iA2;
        int iA3;
        String actionIcon;
        GameEngine gameEngine = GameEngine.getInstance();
        String strB = null;
        boolean z5 = false;
        boolean z6 = true;
        if (GameEngine.isIOSVersion()) {
            z6 = false;
        }
        if (baseUnit != null && abstractUnitAction.isTargetingAction(baseUnit)) {
            z6 = false;
        }
        if (z4) {
            z6 = false;
        }
        boolean z7 = false;
        boolean z8 = false;
        if (GameInterfaceRenderer.a(abstractUnitAction)) {
            z7 = true;
            z8 = true;
        }
        if (isActionAvailableForSelectedUnits(abstractUnitAction)) {
            z7 = true;
            strB = this.lockedText;
            String actionIcon2 = getActionIcon(abstractUnitAction);
            if (actionIcon2 != null) {
                strB = actionIcon2;
            }
        }
        if (!z7 && z2 && (actionIcon = getActionIcon(abstractUnitAction)) != null) {
            strB = actionIcon;
        }
        if (strB == null) {
            float fB = this.interfaceRenderer.b(abstractUnitAction);
            if (fB > 0.0f) {
                strB = Utility.toString(fB / 1000.0f);
            }
        }
        String actionDisplayText = getActionDisplayText(abstractUnitAction);
        boolean z9 = actionDisplayText != null;
        if (actionDisplayText != null) {
        }
        if (z2 && strB == null && actionDisplayText != null) {
            strB = this.notEnoughResourcesText.b();
        }
        ae aeVar = new ae();
        aeVar.d = this.unitIconTexture;
        aeVar.e = this.buildingIconTexture;
        com.corrodinggames.rts.gameFramework.m.ag agVar = null;
        if (z9) {
            agVar = this.effectIconTexture;
        }
        aeVar.a(true);
        abstractUnitAction.isWaiting(baseUnit, aeVar, null, agVar);
        if (strB != null) {
            aeVar.a("\n" + strB, this.effectIconTexture);
        }
        aeVar.a(false);
        abstractUnitAction.onPurchase(baseUnit, aeVar);
        if (z8) {
            aeVar.b();
            aeVar.a(this.notAvailableInDemoText, this.buildingIconTexture);
        }
        this.bv.a = 20;
        int i = (int) ((gameEngine.cameraZoom - gameEngine.cameraZoomVelocity) - 20);
        this.bv.c = i;
        boolean z10 = gameEngine.settingsEngine.shouldShowActionInfoHoverNearMouse;
        if (z) {
            buildingCount = (int) (gameEngine.cameraVelocityY - 40.0f);
        } else {
            buildingCount = 40;
        }
        if (GameEngine.isAndroidVersion() && f > 0.0f) {
            buildingCount = (int) f;
            z5 = true;
        }
        if (GameEngine.isPCVersion() && z10 && z3) {
            buildingCount = (int) (gameEngine.getBuildingCount() - 40.0f);
        }
        this.bv.b = buildingCount;
        this.bv.d = this.bv.b;
        boolean z11 = true;
        boolean z12 = true;
        int i2 = 7;
        if (GameEngine.isPCVersion()) {
            if (!z10) {
                z11 = false;
                z12 = false;
            } else if (!z3) {
                z12 = false;
                z11 = true;
                i2 = 20;
            }
        } else if (!z) {
            z12 = false;
        }
        if (!GameEngine.isPCVersion() || z || !z10 || !z3) {
        }
        if (strB != null) {
        }
        com.corrodinggames.rts.gameFramework.m.ag agVar2 = this.buildingIconTexture;
        if (z2) {
            com.corrodinggames.rts.gameFramework.m.ag agVar3 = this.effectIconTexture;
        }
        aj ajVarA = aeVar.a(this.bv.b(), z11);
        float fD = this.bv.d();
        this.bv.a = (int) (fD - (ajVarA.b.b() / 2));
        this.bv.c = (int) (fD + (ajVarA.b.b() / 2));
        this.bv.d = this.bv.b + ajVarA.b.c();
        if (z11) {
            this.bv.a = (int) (r0.a - (i2 * gameEngine.cameraY));
            this.bv.c = (int) (r0.c + (i2 * gameEngine.cameraY));
        }
        if (z12) {
            this.bv.a((int) ((i - (7.0f * gameEngine.cameraY)) - this.bv.c), 0);
        }
        this.bw.a(this.bv);
        this.bw.b -= 20;
        this.bw.d += 15;
        int iIsActive = -1;
        if (baseUnit != null) {
            iIsActive = abstractUnitAction.isActive(baseUnit, true);
        }
        if (baseUnit != null && z6 && iIsActive != -1) {
            this.bw.d = (int) (r0.d + (55.0f * gameEngine.cameraY));
        }
        if (this.bw.d > gameEngine.targetCameraZoom) {
            int i3 = (int) (gameEngine.targetCameraZoom - this.bw.d);
            this.bv.a(0, i3);
            this.bw.a(0, i3);
        }
        UnitType unitType = abstractUnitAction.getUnitType();
        if (!abstractUnitAction.getDisplayTextForUnit()) {
            unitType = null;
        }
        if (unitType != null && baseUnit != null) {
            this.bw.b = (int) (r0.b - (40.0f * gameEngine.cameraY));
        }
        if (z5) {
            int i4 = -this.bv.c();
            this.bv.a(0, i4);
            this.bw.a(0, i4);
        }
        if (0 != 0) {
            int i5 = (int) ((gameEngine.targetCameraZoom - 30.0f) - this.bw.d);
            this.bw.a(0, i5);
            this.bv.a(0, i5);
        }
        if (this.bw.b < 0) {
            int i6 = 0 - this.bw.b;
            this.bw.a(0, i6);
            this.bv.a(0, i6);
        }
        if (this.bw.d > gameEngine.targetCameraZoom - 20.0f) {
            int i7 = (int) ((gameEngine.targetCameraZoom - 20.0f) - this.bw.d);
            this.bw.a(0, i7);
            this.bv.a(0, i7);
        }
        gameEngine.graphicsEngine2.b(this.bw, this.minimapViewportBorderPaint);
        gameEngine.graphicsEngine2.b(this.bw, this.minimapPaint);
        if (z7) {
        }
        if (unitType != null && baseUnit != null) {
            UnitTypeEnum.drawUnit(unitType, this.bw.d(), this.bw.b + (22.0f * gameEngine.cameraY), this.selectionBoxStartTime, 0.0f, baseUnit.team, 30.0f * gameEngine.cameraY, 100.0f * gameEngine.cameraY, false, false, abstractUnitAction.getQueueSize(), null);
        }
        ajVarA.a(this.bv.d(), this.bv.b);
        if (baseUnit != null && iIsActive != -1 && z6) {
            float f2 = gameEngine.cameraY * 0.5f;
            int i8 = (int) (60.0f * f2);
            float timerValue = UnitActionTimer.getTimerValue(baseUnit, abstractUnitAction, true);
            if (!z7 || iIsActive > 0) {
                this.fogOfWarPaint.b(-16777216);
                if (timerValue != 0.0f) {
                    float fClampTo255 = Utility.clampTo255((Utility.abs(timerValue) * 0.5f) - 0.4f, 0.0f, 1.0f);
                    if (timerValue > 0.0f) {
                        iA = Color.a(110, 30, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 30);
                    } else {
                        iA = Color.a(110, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 30, 30);
                    }
                    Utility.getRandomIntInRange(iA, this.fogOfWarPaint.e(), fClampTo255);
                }
                float charWidth = (this.bw.d - ((65.0f * f2) / 2.0f)) + (C0005d.getCharWidth(this.fogOfWarPaint) / 2);
                if (timerValue > 0.5d) {
                    charWidth += 1.0f;
                }
                if (timerValue < -0.5d) {
                    charWidth -= 1.0f;
                }
                gameEngine.graphicsEngine2.a(VariableScope.nullOrMissingString + iIsActive, this.bw.d(), charWidth, this.fogOfWarPaint);
            }
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = !z7 && drawActionPreviewWithFlag(abstractUnitAction, true);
            boolean z16 = iIsActive > 0 && abstractUnitAction.getDisplayTextWithQueueCount(baseUnit, true);
            int iD = (int) (this.bw.d() + (60.0f * f2));
            int i9 = (int) (this.bw.d - (65.0f * f2));
            this.by.a(iD, i9, iD + i8, i9 + i8);
            if (z15) {
                paint = this.tooltipBackgroundPaint;
            } else {
                paint = this.tooltipBorderPaint;
            }
            if (timerValue > 0.0f) {
                float fClampTo2552 = Utility.clampTo255((Utility.abs(timerValue) * 0.7f) - 0.3f, 0.0f, 1.0f);
                if (timerValue > 0.0f) {
                    iA3 = Color.a(110, 210, 210, 210);
                } else {
                    iA3 = Color.a(110, 210, 110, 110);
                }
                int randomIntInRange = Utility.getRandomIntInRange(iA3, paint.e(), fClampTo2552);
                paint = this.bA;
                paint.b(randomIntInRange);
            }
            if (timerValue > 0.5d) {
                this.by.a(0, 1);
            }
            gameEngine.graphicsEngine2.a(this.bh, this.by.a, this.by.b, paint, 0.0f, f2);
            Utility.grow(this.by, this.by.b() * 0.8f);
            if (this.isSelectionBoxActive && !this.isInputDisabled && !z8 && this.by.b((int) this.selectionBoxStartX, (int) this.selectionBoxStartY)) {
                this.isSelectionBoxActive = false;
                z13 = true;
            }
            int iD2 = (int) ((this.bw.d() - i8) - (60.0f * f2));
            int i10 = (int) (this.bw.d - (65.0f * f2));
            this.by.a(iD2, i10, iD2 + i8, i10 + i8);
            if (z16) {
                paint2 = this.tooltipBackgroundPaint;
            } else {
                paint2 = this.tooltipBorderPaint;
            }
            if (timerValue < 0.0f) {
                float fClampTo2553 = Utility.clampTo255((Utility.abs(timerValue) * 0.7f) - 0.3f, 0.0f, 1.0f);
                if (timerValue > 0.0f) {
                    iA2 = Color.a(110, 210, 210, 210);
                } else {
                    iA2 = Color.a(110, 210, 110, 110);
                }
                int randomIntInRange2 = Utility.getRandomIntInRange(iA2, paint2.e(), fClampTo2553);
                paint2 = this.bA;
                paint2.b(randomIntInRange2);
            }
            if (timerValue < -0.5d) {
                this.by.a(0, 1);
            }
            gameEngine.graphicsEngine2.a(this.bi, this.by.a, this.by.b, paint2, 0.0f, f2);
            Utility.grow(this.by, this.by.b() * 0.8f);
            if (this.isSelectionBoxActive && !this.isInputDisabled && this.by.b((int) this.selectionBoxStartX, (int) this.selectionBoxStartY)) {
                this.isSelectionBoxActive = false;
                z14 = true;
            }
            int i11 = 1;
            if ((z13 || z14) && abstractUnitAction.isHighPriority()) {
                if (drawRectWithBorder(gameEngine)) {
                    i11 = 5;
                }
                if (drawSelectionBox(gameEngine)) {
                    i11 = 10;
                }
            }
            if (z13) {
                if (abstractUnitAction.isHighPriority() && gameEngine.playerTeam.getTeamBuildingCountInt() <= gameEngine.playerTeam.getTeamUnitCountInt()) {
                    showMediumPriorityMessage(this.interfaceRenderer.unitCapReachedText);
                }
                if (z15) {
                    gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickAddSound, 0.5f);
                    UnitActionTimer.startTimer(baseUnit, abstractUnitAction, false, true);
                }
                for (int i12 = 0; i12 < i11; i12++) {
                    Command commandCreateBaseCommand = createBaseCommand();
                    if (drawRectWithBorder(gameEngine)) {
                        commandCreateBaseCommand.isQueued = true;
                    }
                    drawActionPreviewWithTarget(commandCreateBaseCommand, abstractUnitAction);
                    commandCreateBaseCommand.setActionId(abstractUnitAction.getQueueId());
                    unknownFun(abstractUnitAction, (PointF) null, (BaseUnit) null, commandCreateBaseCommand);
                }
            }
            if (z14) {
                if (z16) {
                    UnitActionTimer.startTimer(baseUnit, abstractUnitAction, true, true);
                    gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickRemoveSound, 0.5f);
                }
                for (int i13 = 0; i13 < i11; i13++) {
                    Command commandCreateBaseCommand2 = createBaseCommand();
                    drawActionPreviewWithTarget(commandCreateBaseCommand2, abstractUnitAction);
                    commandCreateBaseCommand2.stopCurrentAction = true;
                    commandCreateBaseCommand2.setActionId(abstractUnitAction.getQueueId());
                }
            }
            if (!z13 && !z14 && this.isSelectionBoxActive && !this.isInputDisabled && !this.bw.b((int) this.selectionBoxStartX, (int) this.selectionBoxStartY)) {
                return true;
            }
        }
        if (!z6 && GameEngine.isAndroidVersion() && this.isSelectionBoxActive && !this.isInputDisabled && !this.bw.b((int) this.selectionBoxStartX, (int) this.selectionBoxStartY)) {
            return true;
        }
        return false;
    }

    public void a(Rect rect, Paint paint, Paint paint2) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (bO) {
            gameEngine.graphicsEngine2.a(this.bl, rect, paint2, rect.a, rect.b, 0, 0);
            if (paint != null) {
                int iF = paint.f() + 0;
                if (iF > 255) {
                    iF = 255;
                }
                paint.c(iF);
            }
        }
        if (paint != null) {
            gameEngine.graphicsEngine2.b(rect, paint);
        }
    }

    public void a(Rect rect, int i, boolean z) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.bF.b(i);
        this.bF.a(Paint.Style.STROKE);
        this.bF.a(1.0f);
        gameEngine.graphicsEngine2.b(rect, this.bF);
        if (this.isUILoggingEnabled) {
            this.bF.b(Color.a(255, 116, 136, 160));
            int i2 = 1;
            if (z && rect.b() > 100) {
                i2 = 2;
            }
            this.bF.a(i2);
            this.bz.a(rect);
            this.bz.d -= i2;
            this.bz.b += i2;
            this.bz.a += i2;
            this.bz.c -= i2;
            gameEngine.graphicsEngine2.b(this.bz, this.bF);
        }
    }

    public void a(int i, int i2, int i3, int i4, String str, int i5, Paint paint, boolean z, UIStyle uIStyle, UIState uIState) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.bx.a(i, i2, i + i3, i2 + i4);
        this.bF.b(i5);
        if (uIStyle != null) {
            uIStyle.a(gameEngine.graphicsEngine2, this.bx, uIState);
        } else if (!z) {
            this.bF.a(Paint.Style.FILL);
            gameEngine.graphicsEngine2.b(this.bx, this.bF);
        } else {
            a(this.bx, (Paint) null, this.bF);
        }
        if (uIStyle == null) {
            int iA = Color.a(255, 0, 0, 0);
            if (bO) {
                iA = Color.a(100, 0, 0, 0);
            }
            a(this.bx, iA, false);
        }
        a(i, i2, i3, i4, str, i5, paint);
    }

    public void a(int i, int i2, int i3, int i4, String str, int i5, Paint paint) {
        GameEngine gameEngine = GameEngine.getInstance();
        this.bx.a(i, i2, i + i3, i2 + i4);
        if (GameEngine.isAndroidVersionStatic2) {
            gameEngine.graphicsEngine2.a(str, this.bx.d(), this.bx.e() + (gameEngine.graphicsEngine2.a(str, paint) / 2), paint);
        } else {
            gameEngine.graphicsEngine2.a(str, this.bx.d(), this.bx.e() - ((paint.l() + paint.m()) / 2.0f), paint);
        }
    }

    /* renamed from: J */
    public boolean isInputEnabled() {
        if (this.isInputDisabled) {
            return false;
        }
        return true;
    }

    public boolean a(int i, int i2, int i3, int i4, String str, IconGroup iconGroup, boolean z, int i5) {
        return a(i, i2, i3, i4, str, iconGroup, z, i5, this.buildingPreviewPaint, false, null);
    }

    public boolean b(int i, int i2, int i3, int i4, String str, IconGroup iconGroup, boolean z, int i5) {
        return a(i, i2, i3, i4, str, iconGroup, z, i5, this.buildingPreviewPaint, true, null);
    }

    public boolean a(int i, int i2, int i3, int i4, String str, IconGroup iconGroup, boolean z, int i5, Paint paint, UIStyle uIStyle) {
        return a(i, i2, i3, i4, str, iconGroup, z, i5, paint, false, uIStyle);
    }

    public boolean a(int i, int i2, int i3, int i4, String str, IconGroup iconGroup, boolean z, int i5, Paint paint, boolean z2, UIStyle uIStyle) {
        boolean zA = a(i, i2, i3, i4, iconGroup);
        boolean zA2 = a(i, i2, i3, i4, iconGroup, z);
        UIState uIState = UIState.normal;
        if (zA) {
            uIState = UIState.hovered;
        }
        a(i, i2, i3, i4, str, i5, paint, z2, uIStyle, uIState);
        return zA2;
    }

    public void a(Rect rect) {
        if (rect.b((int) this.selectionBoxMinWidth, (int) this.selectionBoxMinHeight)) {
            this.isKeyboardShiftPressed = true;
            this.isKeyboardCtrlPressed = true;
            if (this.isRightClickDrag) {
                this.isMiddleMousePressed = true;
            }
        }
    }

    public void a(float f, float f2, float f3, float f4) {
        this.debugTextRect.a((int) f, (int) f2, (int) (f + f3), (int) (f2 + f4));
        a(this.debugTextRect);
    }

    public boolean a(int i, int i2, int i3, int i4, IconGroup iconGroup, boolean z) {
        a(i, i2, i3, i4);
        this.bx.a(i, i2, i + i3, i2 + i4);
        if (((z && this.isMousePressed) || this.isSelectionBoxActive) && this.bx.b((int) this.selectionBoxStartX, (int) this.selectionBoxStartY)) {
            return true;
        }
        return false;
    }

    public boolean a(int i, int i2, int i3, int i4, IconGroup iconGroup) {
        this.bx.a(i, i2, i + i3, i2 + i4);
        GameEngine gameEngine = GameEngine.getInstance();
        if (GameEngine.isIOSVersion() && gameEngine.settingsEngine.isMouseSupportEnabled && this.bx.b((int) gameEngine.resumeGame(), (int) gameEngine.getBuildingCount())) {
            return true;
        }
        return false;
    }

    public boolean b(int i, int i2, int i3, int i4, IconGroup iconGroup) {
        this.bx.a(i, i2, i + i3, i2 + i4);
        if (this.isRightClickDrag && this.bx.b((int) this.selectionBoxStartX, (int) this.selectionBoxStartY)) {
            return true;
        }
        return false;
    }

    /* renamed from: r */
    public float getUnitSelectionFadeEffect(BaseUnit baseUnit) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (baseUnit.lastSelectedTick < gameEngine.lastTickTime && baseUnit.lastSelectedTick + 200 > gameEngine.lastTickTime) {
            return (1.0f - ((gameEngine.lastTickTime - baseUnit.lastSelectedTick) / 200.0f)) * 6.0f;
        }
        return GameEngine.getInstance().pinchStartZoom;
    }

    public void a(MenuDialog menuDialog) {
        GameEngine gameEngine = GameEngine.getInstance();
        menuDialog.u_();
        menuDialog.c(gameEngine.cameraVelocityX);
        menuDialog.d(gameEngine.cameraVelocityY);
        this.rootUIElement.a(menuDialog);
    }

    /* renamed from: K */
    public static void notifySelectionChanged() {
        globalSelectionCounter++;
        selectionChanged = true;
    }
}
