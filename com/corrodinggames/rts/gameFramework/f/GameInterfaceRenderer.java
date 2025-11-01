package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Menu;
import android.view.MenuItem;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.appFramework.GameView;
import com.corrodinggames.rts.appFramework.InGameActivity;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.EditorOrBuilder;
import com.corrodinggames.rts.game.units.UnitBase;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitStatistics;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.UnitTypeEnum;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionDisplayType;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.ActionType;
import com.corrodinggames.rts.game.units.a.AttackModeAction;
import com.corrodinggames.rts.game.units.a.FilteredUnitAction;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.game.units.a.RepairTargetAction;
import com.corrodinggames.rts.game.units.a.SelectUnitTypeAction;
import com.corrodinggames.rts.game.units.a.UnitInfoAction;
import com.corrodinggames.rts.game.units.a.WrapperUnitAction;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.game.units.custom.CustomUnit;
import com.corrodinggames.rts.game.units.custom.CustomUnitConfig;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.game.units.g.SpecialActionBlockEffect;
import com.corrodinggames.rts.gameFramework.Command;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.KeyBinding;
import com.corrodinggames.rts.gameFramework.Serializable;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.audio.SoundEngine;
import com.corrodinggames.rts.gameFramework.f.a.UIState;
import com.corrodinggames.rts.gameFramework.f.a.UIStyle;
import com.corrodinggames.rts.gameFramework.g.TeamStats;
import com.corrodinggames.rts.gameFramework.i.ModInfo;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.l.PlatformExtension;
import com.corrodinggames.rts.gameFramework.local.Locale;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.SlickToAndroidKeycodes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.f.a */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/a.class */
public class GameInterfaceRenderer extends Serializable {

    /* renamed from: a */
    GameUI gameUI;

    /* renamed from: b */
    GameEngine gameEngine;

    /* renamed from: e */
    public boolean isSelecting;

    /* renamed from: f */
    public float selectionTimer;

    /* renamed from: n */
    com.corrodinggames.rts.gameFramework.m.ag paint1;

    /* renamed from: o */
    com.corrodinggames.rts.gameFramework.m.ag paint2;

    /* renamed from: q */
    Paint textPaint;

    /* renamed from: r */
    Paint textPaint2;

    /* renamed from: D */
    boolean isZoomButtonPressed;

    /* renamed from: E */
    float initialTouchY;

    /* renamed from: F */
    float zoomButtonTimer;

    /* renamed from: G */
    float mouseWheelZoomAccumulator;
    int H;

    /* renamed from: I */
    boolean isMultiTouchZooming;

    /* renamed from: J */
    float multiTouchCenterX;

    /* renamed from: K */
    float multiTouchCenterY;

    /* renamed from: L */
    float multiTouchInitialDistance;

    /* renamed from: M */
    float multiTouchCurrentX;

    /* renamed from: N */
    float multiTouchCurrentY;

    /* renamed from: O */
    float multiTouchCurrentDistance;

    /* renamed from: P */
    int multiTouchPointerCount;

    /* renamed from: Q */
    float initialZoomLevel;

    /* renamed from: R */
    float gestureZoomTimer;

    /* renamed from: Y */
    static Paint staticPaint = new Paint();

    /* renamed from: Z */
    static PorterDuffColorFilter staticColorFilter = new PorterDuffColorFilter(Color.a(200, 255, 200), PorterDuff.Mode.MULTIPLY);

    /* renamed from: aa */
    BaseUnit selectedUnit;

    /* renamed from: ab */
    AbstractUnitAction unitCommand;

    /* renamed from: ac */
    float commandTimer;

    /* renamed from: ad */
    long lastCommandTime;

    /* renamed from: ae */
    float commandX;

    /* renamed from: af */
    float commandY;

    /* renamed from: ag */
    String unselectAllText;

    /* renamed from: ah */
    String allyUnitText;

    /* renamed from: ai */
    String enemyUnitText;

    /* renamed from: aj */
    String neutralUnitText;

    /* renamed from: ak */
    String ownedByText;

    /* renamed from: al */
    public String unitCapReachedText;

    /* renamed from: ao */
    public float infoTextAlpha;

    /* renamed from: ap */
    public boolean showInfoText;

    /* renamed from: aC */
    float infoTextTimer;

    /* renamed from: c */
    public boolean isDragging = false;

    /* renamed from: d */
    public boolean isDraggingSelectionBox = false;

    /* renamed from: g */
    Paint paintSelectionBox = new Paint();

    /* renamed from: h */
    Paint paintHealthBar = new Paint();

    /* renamed from: i */
    Paint paintUnitInfo = new Paint();

    /* renamed from: j */
    Paint paintUnitName = new Paint();

    /* renamed from: k */
    Paint paintUnitType = new Paint();

    /* renamed from: l */
    Paint paintUnitTeam = new Paint();

    /* renamed from: m */
    Paint paintUnitStatus = new Paint();

    /* renamed from: p */
    Paint paintMinimap = new Paint();

    /* renamed from: s */
    Rect zoomButtonRect = new Rect();

    /* renamed from: t */
    RectF zoomButtonRectF = new RectF();

    /* renamed from: u */
    Rect unitRect = new Rect();

    /* renamed from: v */
    Rect unitRect2 = new Rect();

    /* renamed from: w */
    Rect unitRect3 = new Rect();

    /* renamed from: x */
    RectF selectionRectF = new RectF();

    /* renamed from: y */
    RectF selectionRectF2 = new RectF();

    /* renamed from: z */
    Rect selectionRect = new Rect();

    /* renamed from: A */
    RectF selectionRectF3 = new RectF();

    /* renamed from: B */
    Rect minimapRect = new Rect();

    /* renamed from: C */
    RectF minimapRectF = new RectF();

    /* renamed from: S */
    Texture zoomButtonTexture = null;

    /* renamed from: T */
    Texture lockIconTexture = null;

    /* renamed from: U */
    Texture pauseTexture = null;

    /* renamed from: V */
    Texture replayPauseTexture = null;

    /* renamed from: W */
    Texture fastTexture = null;

    /* renamed from: X */
    Texture leaderboardTexture = null;

    /* renamed from: am */
    String messageText = null;

    /* renamed from: an */
    float messageTimer = 0.0f;

    /* renamed from: aq */
    ArrayList unitList = new ArrayList();
    UnitInfoAction ar = new UnitInfoAction(false);

    /* renamed from: as */
    UnitInfoAction commandY2 = new UnitInfoAction(true);

    /* renamed from: at */
    AttackModeAction commandD = new AttackModeAction();

    /* renamed from: au */
    ArrayList unitList2 = new ArrayList();

    /* renamed from: av */
    ArrayList unitList3 = new ArrayList();

    /* renamed from: aw */
    com.corrodinggames.rts.gameFramework.utility.m gameObjectList = new com.corrodinggames.rts.gameFramework.utility.m();

    /* renamed from: ax */
    ArrayList unitList4 = new ArrayList();

    /* renamed from: ay */
    RectF rectF = new RectF();
    HashMap az = new HashMap();

    /* renamed from: aA */
    ArrayList arrayList = new ArrayList();

    /* renamed from: aB */
    Rect rect = new Rect();

    /* renamed from: aD */
    v vObject = new v();

    GameInterfaceRenderer(GameEngine gameEngine, GameUI gameUI) {
        this.gameUI = gameUI;
        this.gameEngine = gameEngine;
        initializeUI();
    }

    /* renamed from: a */
    public void initializeStrings() {
        this.unselectAllText = Locale.get("gui.unselectall", new Object[0]);
        this.allyUnitText = Locale.get("gui.common.allyUnit", new Object[0]);
        this.enemyUnitText = Locale.get("gui.common.enemyUnit", new Object[0]);
        this.neutralUnitText = Locale.get("gui.common.neutralUnit", new Object[0]);
        this.ownedByText = Locale.get("gui.infoText.ownedBy", new Object[0]);
        this.unitCapReachedText = Locale.get("gui.infoText.unitCapReached", new Object[0]);
    }

    /* renamed from: b */
    public void initializeUI() {
        initializeStrings();
        this.zoomButtonTexture = this.gameEngine.graphicsEngine2.a(R.drawable.zoom_button);
        this.lockIconTexture = this.gameEngine.graphicsEngine2.a(R.drawable.lock_icon_menu);
        this.pauseTexture = this.gameEngine.graphicsEngine2.a(R.drawable.pause);
        this.replayPauseTexture = this.gameEngine.graphicsEngine2.a(R.drawable.replay_pause);
        this.fastTexture = this.gameEngine.graphicsEngine2.a(R.drawable.fast);
        this.leaderboardTexture = this.gameEngine.graphicsEngine2.a(R.drawable.replay_leaderboard);
        staticPaint.a(255, 30, 30, 30);
        staticPaint.a(staticColorFilter);
        staticPaint.d(true);
        this.textPaint = new Paint();
        this.textPaint.a(255, 255, 255, 255);
        this.textPaint.a(Paint.Align.LEFT);
        this.textPaint.c(true);
        this.textPaint.a(true);
        this.textPaint2 = new Paint();
        this.textPaint2.a(255, 255, 255, 255);
        this.textPaint2.a(Paint.Align.LEFT);
        this.textPaint2.c(true);
        this.textPaint2.a(true);
        this.paint1 = new com.corrodinggames.rts.gameFramework.m.ag();
        this.paint1.b(Color.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3, 255, 255, 255));
        this.paint1.o();
        this.paint2 = new com.corrodinggames.rts.gameFramework.m.ag();
        this.paint2.b(Color.a(133, 255, 255, 255));
        this.paint2.o();
        this.arrayList.clear();
        int i = 0;
        while (i < 10) {
            this.arrayList.add(new am(this, i < 3));
            i++;
        }
    }

    /* renamed from: p */
    private float getMaxZoomLevel() {
        float f = 4.6f / this.gameEngine.cameraIsDragging;
        if (f > 4.6f) {
            f = 4.6f;
        }
        return f;
    }

    /* renamed from: q */
    private float getMinZoomLevel() {
        return getScreenRatio() / this.gameEngine.cameraIsDragging;
    }

    /* renamed from: r */
    private float getScreenRatio() {
        if (this.gameEngine.cameraShakeX / this.gameEngine.tileMap.getWorldWidth() < this.gameEngine.cameraShakeIntensity / this.gameEngine.tileMap.getWorldHeight()) {
            return this.gameEngine.cameraShakeX / this.gameEngine.tileMap.getWorldWidth();
        }
        return this.gameEngine.cameraShakeIntensity / this.gameEngine.tileMap.getWorldHeight();
    }

    /* renamed from: a */
    void handleZoomAndGestures(float f) {
        float fPauseGame;
        float fPauseGame2;
        float fDistance;
        float f2;
        if (this.gameEngine.settingsEngine.shouldShowZoomButton) {
            float f3 = this.gameEngine.cameraY * 0.7f;
            int i = (int) (50.0f * f3);
            int i2 = (int) this.gameEngine.cameraVelocityY;
            float fC = PlatformExtension.c();
            if (fC > 20.0f) {
                i = (int) (i + (fC - 20.0f));
            }
            if (this.isZoomButtonPressed) {
                this.zoomButtonRect.a(i - 4, (int) (i2 - (50.0f * this.gameEngine.cameraY)), i + 4, (int) (i2 + (50.0f * this.gameEngine.cameraY)));
                this.paintUnitInfo.a();
                this.paintUnitInfo.b(Color.a(255, 0, 0, 0));
                this.gameEngine.graphicsEngine2.b(this.zoomButtonRect, this.paintUnitInfo);
            }
            float f4 = i2;
            if (this.gameEngine.cameraEdgeScrollZone > 1.0f) {
                f2 = f4 - (((this.gameEngine.cameraEdgeScrollZone - 1.0f) * 3.0f) * this.gameEngine.cameraY);
            } else {
                f2 = f4 + (((this.gameEngine.cameraEdgeScrollZone * (-20.0f)) + 20.0f + 1.0f) * this.gameEngine.cameraY);
            }
            float f5 = 48.0f * f3;
            float f6 = 54.0f * f3;
            float f7 = f5 / 2.0f;
            float f8 = f6 / 2.0f;
            if (f2 < f8) {
                f2 = f8;
            }
            if (f2 > this.gameEngine.targetCameraZoom - f8) {
                f2 = (int) (this.gameEngine.targetCameraZoom - f8);
            }
            this.zoomButtonRect.a((int) (i - f7), (int) (f2 - f8), (int) (i + f7), (int) (f2 + f8));
            if (!this.isZoomButtonPressed) {
                staticPaint.a(140, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_KATAKANA_HIRAGANA, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_KATAKANA_HIRAGANA, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_KATAKANA_HIRAGANA);
            } else {
                staticPaint.a(255, 255, 255, 255);
            }
            this.gameEngine.graphicsEngine2.a(this.zoomButtonTexture, this.zoomButtonRect.a, this.zoomButtonRect.b, staticPaint, 0.0f, f3);
            boolean z = this.isZoomButtonPressed;
            if (!this.isZoomButtonPressed && this.gameUI.b(this.zoomButtonRect.a, this.zoomButtonRect.b, this.zoomButtonRect.b(), this.zoomButtonRect.c(), IconGroup.zoomButton)) {
                this.isZoomButtonPressed = true;
                this.initialTouchY = this.gameUI.selectionBoxStartY;
            }
            if (!this.gameUI.isMousePressed) {
                this.isZoomButtonPressed = false;
            }
            if (this.isZoomButtonPressed) {
                this.zoomButtonTimer += f;
                this.gameUI.resetMouseState();
                float f9 = this.gameUI.selectionBoxStartY - this.initialTouchY;
                if (f9 > 180.0f) {
                    f9 = 180.0f;
                }
                if (f9 < -180.0f) {
                    f9 = -180.0f;
                }
                float f10 = f9 * this.gameEngine.cameraEdgeScrollZone;
                if (f10 > 2.0f) {
                    this.gameEngine.cameraEdgeScrollZone -= (5.0E-4f * Utility.abs(f10)) * f;
                    this.gameEngine.cameraDragStartX = false;
                    if (this.gameEngine.cameraEdgeScrollZone < getMinZoomLevel()) {
                        this.gameEngine.cameraEdgeScrollZone = getMinZoomLevel();
                        this.gameEngine.cameraDragStartX = true;
                    }
                } else if (f10 < -2.0f) {
                    this.gameEngine.cameraEdgeScrollZone += 5.0E-4f * Utility.abs(f10) * f;
                    this.gameEngine.cameraDragStartX = false;
                    if (this.gameEngine.cameraEdgeScrollZone > getMaxZoomLevel()) {
                        this.gameEngine.cameraEdgeScrollZone = getMaxZoomLevel();
                        this.gameEngine.cameraDragStartX = true;
                    }
                }
            } else {
                if (!z || this.zoomButtonTimer < 12.0f) {
                }
                this.zoomButtonTimer = 0.0f;
            }
        }
        if (this.gameEngine.settingsEngine.isMouseSupportEnabled) {
            if (this.gameUI.isWorldClickAllowedAt(this.gameEngine.resumeGame(), this.gameEngine.getBuildingCount()) && !this.gameUI.isKeyboardShiftPressed) {
                int buildingLimit = this.gameEngine.getBuildingLimit();
                if (buildingLimit != 0) {
                    this.mouseWheelZoomAccumulator += (buildingLimit / 120.0f) * 0.18f;
                }
                if (this.mouseWheelZoomAccumulator > 1.0f) {
                    this.mouseWheelZoomAccumulator = 1.0f;
                }
                if (this.mouseWheelZoomAccumulator < -1.0f) {
                    this.mouseWheelZoomAccumulator = -1.0f;
                }
            }
            if (this.mouseWheelZoomAccumulator != 0.0f) {
                float f11 = 0.0032f * f;
                if (this.mouseWheelZoomAccumulator < 0.0f) {
                    f11 = -f11;
                }
                float f12 = f11 + (this.mouseWheelZoomAccumulator * 0.18f * f);
                float f13 = this.mouseWheelZoomAccumulator;
                this.mouseWheelZoomAccumulator = Utility.trim(this.mouseWheelZoomAccumulator, Utility.abs(f12));
                if (this.mouseWheelZoomAccumulator == 0.0f) {
                    f12 = f13;
                }
                float f14 = f12 * this.gameEngine.cameraEdgeScrollZone;
                this.gameEngine.cameraEdgeScrollZone += f14;
                this.gameEngine.cameraLastDragTime = true;
                this.gameEngine.mouseX = this.gameEngine.resumeGame();
                this.gameEngine.mouseY = this.gameEngine.getBuildingCount();
                if (f14 != 0.0f) {
                    this.gameEngine.cameraDragStartX = false;
                }
            }
        }
        if (this.gameEngine.settingsEngine.isGestureZoomEnabled && this.gameEngine.clearGameCaches() && this.gameEngine.pauseGame() >= 3) {
            this.gestureZoomTimer = 20.0f;
        }
        if (this.gestureZoomTimer < 10.0f) {
            this.isMultiTouchZooming = false;
        }
        if (this.gestureZoomTimer > 0.0f) {
            this.gestureZoomTimer = Utility.trim(this.gestureZoomTimer, f);
            boolean z2 = this.gameEngine.clearGameCaches() && this.gameEngine.pauseGame() >= 3;
            this.gameUI.tooltipX = 3.0f;
            float fDrawTextWithShadow = 0.0f;
            float scaledValue = 0.0f;
            if (z2) {
                for (int i3 = 0; i3 < this.gameEngine.pauseGame(); i3++) {
                    fDrawTextWithShadow += this.gameEngine.drawTextWithShadow(i3);
                    scaledValue += this.gameEngine.getScaledValue(i3);
                }
                fPauseGame = fDrawTextWithShadow / this.gameEngine.pauseGame();
                fPauseGame2 = scaledValue / this.gameEngine.pauseGame();
                fDistance = 0.0f;
                for (int i4 = 0; i4 < this.gameEngine.pauseGame(); i4++) {
                    fDistance += Utility.distance(fPauseGame, fPauseGame2, this.gameEngine.drawTextWithShadow(i4), this.gameEngine.getScaledValue(i4));
                }
            } else {
                fPauseGame = this.multiTouchCurrentX;
                fPauseGame2 = this.multiTouchCurrentY;
                fDistance = this.multiTouchCurrentDistance;
            }
            if (this.isMultiTouchZooming && this.multiTouchPointerCount != this.gameEngine.pauseGame()) {
                this.isMultiTouchZooming = false;
            }
            if (!this.isMultiTouchZooming && z2) {
                this.isMultiTouchZooming = true;
                this.multiTouchCenterX = fPauseGame;
                this.multiTouchCenterY = fPauseGame2;
                this.multiTouchInitialDistance = fDistance;
                this.initialZoomLevel = this.gameEngine.cameraEdgeScrollZone;
                this.multiTouchCurrentX = fPauseGame;
                this.multiTouchCurrentY = fPauseGame2;
                this.multiTouchCurrentDistance = fDistance;
                this.multiTouchPointerCount = this.gameEngine.pauseGame();
            }
            if (z2) {
                float f15 = (this.multiTouchCurrentY - fPauseGame2) * 2.0f * this.gameEngine.cameraEdgeScrollZone;
                this.gameEngine.cameraEdgeScrollZone += (f15 / 250.0f) / this.gameEngine.cameraY;
                this.gameEngine.cameraDragStartX = false;
                float f16 = this.multiTouchCurrentDistance - fDistance;
                if (0 != 0) {
                    this.gameEngine.cameraEdgeScrollZone -= (f16 / 350.0f) / this.gameEngine.cameraY;
                    this.gameEngine.cameraDragStartX = false;
                }
                this.multiTouchCurrentX = fPauseGame;
                this.multiTouchCurrentY = fPauseGame2;
                this.multiTouchCurrentDistance = fDistance;
                this.multiTouchPointerCount = this.gameEngine.pauseGame();
                for (int i5 = 0; i5 < this.gameEngine.pauseGame(); i5++) {
                    this.gameEngine.graphicsEngine2.a(fPauseGame, fPauseGame2, this.gameEngine.drawTextWithShadow(i5), this.gameEngine.getScaledValue(i5), this.gameUI.minimapUnitPaint);
                }
                this.gameEngine.graphicsEngine2.a(fPauseGame, fPauseGame2, fPauseGame, this.multiTouchCenterY, this.gameUI.minimapViewportPaint);
                this.gameEngine.graphicsEngine2.a(fPauseGame, fPauseGame2, 6.0f, this.gameUI.minimapUnitPaint);
            }
        }
        if (this.gameEngine.cameraEdgeScrollZone > getMaxZoomLevel()) {
            this.gameEngine.cameraEdgeScrollZone = getMaxZoomLevel();
            this.gameEngine.cameraDragStartX = true;
        }
        if (this.gameEngine.cameraEdgeScrollZone < getMinZoomLevel()) {
            this.gameEngine.cameraEdgeScrollZone = getMinZoomLevel();
            this.gameEngine.cameraDragStartX = true;
        }
    }

    /* renamed from: b */
    void handleUnitSelection(float f) {
        this.isSelecting = false;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        int i = 7;
        if (GameEngine.isIOSVersion()) {
            i = 14;
        }
        if (this.gameEngine.clearGameCaches() && this.gameUI.currentAction == null) {
            boolean zIsKeyboardSupportAndGraphicsEnabled = this.gameUI.isKeyboardSupportAndGraphicsEnabled(this.gameEngine);
            int i2 = 1;
            if (this.gameEngine.settingsEngine.mouseOrders == 2) {
                i2 = 2;
            }
            int iLogDebug = this.gameEngine.logDebug(i2);
            if (zIsKeyboardSupportAndGraphicsEnabled || (this.gameEngine.settingsEngine.isMouseSupportEnabled && iLogDebug != -1 && !this.gameUI.isRightMousePressed && !this.gameUI.isMiddleMousePressed)) {
                float fDrawTextWithShadow = this.gameEngine.drawTextWithShadow(0);
                float scaledValue = this.gameEngine.getScaledValue(0);
                if (iLogDebug != -1) {
                    fDrawTextWithShadow = this.gameEngine.drawTextWithShadow(iLogDebug);
                    scaledValue = this.gameEngine.getScaledValue(iLogDebug);
                }
                if (!this.isDragging) {
                    z2 = true;
                    this.selectionRectF2.a = (int) fDrawTextWithShadow;
                    this.selectionRectF2.b = (int) scaledValue;
                }
                this.selectionRectF2.c = (int) fDrawTextWithShadow;
                this.selectionRectF2.d = (int) scaledValue;
                if (Math.abs(this.selectionRectF2.a - this.selectionRectF2.c) > i || Math.abs(this.selectionRectF2.b - this.selectionRectF2.d) > i) {
                    this.isDraggingSelectionBox = true;
                }
                z = true;
            } else if (this.gameEngine.pauseGame() == 2 && this.gestureZoomTimer == 0.0f) {
                this.selectionRectF2.a = (int) this.gameEngine.drawTextWithShadow(0);
                this.selectionRectF2.b = (int) this.gameEngine.getScaledValue(0);
                this.selectionRectF2.c = (int) this.gameEngine.drawTextWithShadow(1);
                this.selectionRectF2.d = (int) this.gameEngine.getScaledValue(1);
                this.isDraggingSelectionBox = false;
                z = true;
            }
            if (z) {
                this.selectionTimer += f;
                if (this.selectionTimer < 18.0f) {
                    z3 = true;
                }
            } else {
                this.selectionTimer = 0.0f;
            }
            if (z) {
                this.isDragging = true;
                if (Math.abs(this.selectionRectF2.a - this.selectionRectF2.c) > i || Math.abs(this.selectionRectF2.b - this.selectionRectF2.d) > i) {
                    this.selectionRect.d = (int) this.selectionRectF2.d;
                    this.selectionRect.b = (int) this.selectionRectF2.b;
                    this.selectionRect.a = (int) this.selectionRectF2.a;
                    this.selectionRect.c = (int) this.selectionRectF2.c;
                    Utility.sqrt(this.selectionRect);
                    this.paintSelectionBox.b(Color.a(255, 0, 255, 0));
                    this.paintSelectionBox.a(Paint.Style.STROKE);
                    this.paintSelectionBox.a(1.0f);
                    this.gameEngine.graphicsEngine2.b(this.selectionRect, this.paintSelectionBox);
                    this.isSelecting = true;
                }
            }
        }
        boolean z4 = false;
        boolean z5 = false;
        if (this.isDragging && !z) {
            if (z3 && this.gameEngine.pauseGame() == 3) {
                z5 = true;
            } else {
                z4 = true;
            }
        }
        if (z5) {
            this.isDraggingSelectionBox = false;
            this.isDragging = false;
        }
        if ((z && !z3) || z4) {
            if (z2) {
                Iterator it = GameObject.fastGameObjectList.iterator();
                while (it.hasNext()) {
                    GameObject gameObject = (GameObject) it.next();
                    if (gameObject instanceof UnitBase) {
                        UnitBase unitBase = (UnitBase) gameObject;
                        unitBase.isUnitBuilt = unitBase.isSelected;
                    }
                }
            }
            if (z4) {
                this.isDraggingSelectionBox = false;
                this.isDragging = false;
            }
            this.selectionRectF3.a(this.selectionRectF2);
            Utility.sortRect(this.selectionRectF3);
            if (Math.abs(this.selectionRectF3.a - this.selectionRectF3.c) > i || Math.abs(this.selectionRectF3.b - this.selectionRectF3.d) > i) {
                this.selectionRectF3.d /= this.gameEngine.cameraDragStartY;
                this.selectionRectF3.b /= this.gameEngine.cameraDragStartY;
                this.selectionRectF3.a /= this.gameEngine.cameraDragStartY;
                this.selectionRectF3.c /= this.gameEngine.cameraDragStartY;
                this.selectionRectF3.a(this.gameEngine.cameraBoundsMaxY, this.gameEngine.mapWidth);
                this.gameUI.tooltipX = 4.0f;
                this.gameUI.tooltipY = 40.0f;
                this.gameUI.isSelectionBoxActive = false;
                boolean zDrawRectWithBorder = this.gameUI.drawRectWithBorder(this.gameEngine);
                boolean zDrawSelectionBox = this.gameUI.drawSelectionBox(this.gameEngine);
                boolean z6 = true;
                boolean z7 = true;
                boolean z8 = false;
                if (this.gameEngine.settingsEngine.isSmartSelectionV2Enabled) {
                    Iterator it2 = GameObject.fastGameObjectList.iterator();
                    while (it2.hasNext()) {
                        GameObject gameObject2 = (GameObject) it2.next();
                        if (gameObject2 instanceof UnitEntity) {
                            UnitEntity unitEntity = (UnitEntity) gameObject2;
                            if (a(unitEntity) && (!zDrawRectWithBorder || !unitEntity.isUnitBuilt)) {
                                if (!unitEntity.isBuildingLocked()) {
                                    z6 = false;
                                }
                                if (unitEntity.isUnitVisible() && unitEntity.canAttack()) {
                                    z7 = false;
                                }
                            }
                        }
                    }
                }
                if (zDrawSelectionBox) {
                    z6 = true;
                }
                Iterator it3 = GameObject.fastGameObjectList.iterator();
                while (it3.hasNext()) {
                    GameObject gameObject3 = (GameObject) it3.next();
                    if (gameObject3 instanceof UnitBase) {
                        UnitBase unitBase2 = (UnitBase) gameObject3;
                        boolean z9 = false;
                        if (a(unitBase2)) {
                            z9 = true;
                            if (!z6 && unitBase2.isBuildingLocked()) {
                                z9 = false;
                            }
                            if (!z7 && unitBase2.canMove() && !unitBase2.canAttack()) {
                                z9 = false;
                            }
                        }
                        if (zDrawSelectionBox) {
                            if (z9) {
                                z9 = !unitBase2.isUnitBuilt;
                            } else if (unitBase2.isUnitBuilt) {
                                z9 = true;
                            }
                        } else if (zDrawRectWithBorder && unitBase2.isUnitBuilt) {
                            z9 = true;
                        }
                        if (z9) {
                            this.gameUI.selectUnit(unitBase2);
                            if (z4 && unitBase2.lastSelectedTick + 900 < this.gameEngine.lastTickTime && ((!zDrawRectWithBorder && !zDrawSelectionBox) || !unitBase2.isUnitBuilt)) {
                                z8 = true;
                            }
                        } else {
                            this.gameUI.deselectUnit(unitBase2);
                        }
                    }
                }
                if (z8) {
                    Iterator it4 = GameObject.fastGameObjectList.iterator();
                    while (it4.hasNext()) {
                        GameObject gameObject4 = (GameObject) it4.next();
                        if (gameObject4 instanceof UnitBase) {
                            ((UnitBase) gameObject4).lastSelectedTick = this.gameEngine.lastTickTime;
                        }
                    }
                }
                this.gameUI.emptyMethod();
            }
        }
    }

    private boolean a(UnitBase unitBase) {
        if (!unitBase.isDestroyed && unitBase.unitTransportTarget == null) {
            float f = unitBase.posX;
            float f2 = unitBase.posY - unitBase.posZ;
            if (f2 <= 0.0f) {
                f2 += unitBase.posZ;
            }
            if (this.selectionRectF3.b(f, f2)) {
                if ((this.gameUI.canControlUnit(unitBase) || this.gameEngine.playerTeam.addCredits()) && !unitBase.isRevealer()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void a(String str, int i) {
        this.messageText = str;
        this.messageTimer = i;
    }

    public void b(String str, int i) {
        if (this.messageTimer <= 0.0f || str.equals(this.messageText)) {
            this.messageText = str;
            this.messageTimer = i;
        }
    }

    public void a(String str) {
        if (this.messageTimer > 0.0f && str.equals(this.messageText)) {
            this.messageTimer = 0.0f;
        }
    }

    public void c(float f) {
        if (this.messageTimer > 0.0f && this.messageText != null) {
            this.messageTimer = Utility.trim(this.messageTimer, f);
            this.gameEngine.graphicsEngine2.a(this.messageText, this.gameEngine.cameraVelocityX, this.gameEngine.cameraVelocityY, this.gameUI.buildingPreviewInvalidPaint, this.gameUI.unitTargetLinePaint, 8.0f);
        }
    }

    public static boolean a(AbstractUnitAction abstractUnitAction) {
        return GameEngine.getInstance().isGamePaused && abstractUnitAction.isQueuable();
    }

    public void c() {
        this.H = 0;
    }

    public KeyBinding a(AbstractUnitAction abstractUnitAction, int i, ArrayList arrayList) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (!GameEngine.isPCVersion()) {
            return null;
        }
        if (abstractUnitAction.isPrimary() != null) {
            return abstractUnitAction.isPrimary();
        }
        if ((abstractUnitAction instanceof RepairTargetAction) || (abstractUnitAction instanceof AttackModeAction)) {
            return null;
        }
        if (abstractUnitAction.isAlsoSelected() == ActionDisplayType.rally) {
            return gameEngine.aiController.T;
        }
        if (abstractUnitAction.e() == ActionType.patrol) {
            return gameEngine.aiController.Q;
        }
        if (abstractUnitAction.e() == ActionType.guardUnit) {
            return gameEngine.aiController.P;
        }
        if (abstractUnitAction.e() == ActionType.reclaimTarget) {
            return gameEngine.aiController.R;
        }
        if (abstractUnitAction.isAlsoSelected() == ActionDisplayType.upgrade) {
            int i2 = 0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractUnitAction abstractUnitAction2 = (AbstractUnitAction) it.next();
                if (abstractUnitAction2 != abstractUnitAction && abstractUnitAction2.isAlsoSelected() == ActionDisplayType.upgrade && this.gameUI.canUpgradeActionForSelectedUnits(abstractUnitAction2)) {
                    i2++;
                }
            }
            if (i2 == 0) {
                return gameEngine.aiController.S;
            }
        }
        ActionDisplayType actionDisplayTypeIsAlsoSelected = abstractUnitAction.isAlsoSelected();
        if (actionDisplayTypeIsAlsoSelected == ActionDisplayType.infoOnly || actionDisplayTypeIsAlsoSelected == ActionDisplayType.infoOnlyNoBox || actionDisplayTypeIsAlsoSelected == ActionDisplayType.infoOnlyStockpile) {
            return null;
        }
        KeyBinding keyBinding = null;
        KeyBinding[] keyBindingArr = gameEngine.aiController.ag;
        if (this.H < keyBindingArr.length) {
            keyBinding = keyBindingArr[this.H];
            this.H++;
        }
        return keyBinding;
    }

    public ArrayList d() {
        this.unitList2.clear();
        BaseUnit[] baseUnitArrA = this.gameUI.selectedUnitsList.a();
        int size = this.gameUI.selectedUnitsList.size();
        for (int i = 0; i < size; i++) {
            UnitType unitTypeR = baseUnitArrA[i].r();
            if (!this.unitList2.contains(unitTypeR)) {
                this.unitList2.add(unitTypeR);
            }
        }
        return this.unitList2;
    }

    public ArrayList a(BaseUnit baseUnit, ArrayList arrayList) {
        com.corrodinggames.rts.gameFramework.utility.m mVarE;
        ArrayList availableActions;
        int size = 0;
        this.unitList.clear();
        int selectedUnitCount = this.gameUI.getSelectedUnitCount();
        if (selectedUnitCount == 0) {
            if (this.gameEngine.settingsEngine.shouldShowChatAndPingShortcuts && this.gameEngine.isNetworkGameActive()) {
                this.unitList.add(0, this.gameUI.mapPingToolAction);
                this.unitList.add(0, this.gameUI.teamChatToolAction);
            }
            return this.unitList;
        }
        if (GameUI.bO && baseUnit != null && !(baseUnit instanceof EditorOrBuilder)) {
            this.unitList.add(this.ar);
            this.unitList.add(this.commandY2);
        }
        if (baseUnit == null) {
        }
        if (baseUnit != null) {
            size = this.unitList.size();
            if (baseUnit.isSelected) {
                if (this.gameUI.canControlUnit(baseUnit)) {
                    ArrayList availableActions2 = baseUnit.getAvailableActions();
                    if (availableActions2 != null) {
                        this.unitList.addAll(availableActions2);
                    }
                } else {
                    ArrayList availableActions3 = baseUnit.getAvailableActions();
                    if (availableActions3 != null) {
                        this.unitList.addAll(availableActions3);
                    }
                }
            }
            int size2 = arrayList.size();
            for (int i = 0; i < size2; i++) {
                BaseUnit baseUnit2 = (BaseUnit) arrayList.get(i);
                if (this.gameUI.canControlUnit(baseUnit2) && ((baseUnit2.r() != baseUnit.r() || baseUnit2.getUnitMovementType() != baseUnit.getUnitMovementType()) && (availableActions = baseUnit2.getAvailableActions()) != null)) {
                    Iterator it = availableActions.iterator();
                    while (it.hasNext()) {
                        AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
                        boolean z = false;
                        Iterator it2 = this.unitList.iterator();
                        while (it2.hasNext()) {
                            if (((AbstractUnitAction) it2.next()).getActionId().equals(abstractUnitAction.getActionId())) {
                                z = true;
                            }
                        }
                        if (!z) {
                            this.unitList.add(abstractUnitAction);
                        }
                    }
                }
            }
        }
        boolean z2 = false;
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            BaseUnit baseUnit3 = (BaseUnit) arrayList.get(i2);
            if (this.gameUI.canControlUnit(baseUnit3) && (baseUnit3 instanceof UnitEntity) && !((UnitEntity) baseUnit3).isUnitVisible()) {
                z2 = true;
            }
        }
        BaseUnit baseUnitE = e();
        if (!z2 && baseUnitE != null && this.gameUI.canControlUnit(baseUnitE)) {
            this.unitList.add(size, this.gameUI.guardUnitAction);
            this.unitList.add(size, this.gameUI.patrolAction);
        }
        boolean z3 = false;
        if (GameUI.bO && (this.gameEngine.settingsEngine.shouldShowSelectedUnitsList || selectedUnitCount == 1)) {
            z3 = true;
        }
        if (GameEngine.isDesktopVersion() && selectedUnitCount > 0) {
            z3 = true;
        }
        if (z3 && !(baseUnit instanceof EditorOrBuilder)) {
            if (selectedUnitCount == 1 && baseUnitE != null && (mVarE = baseUnitE.e(true)) != null && mVarE.size() > 0) {
                for (int i3 = 0; i3 < mVarE.a; i3++) {
                    AbstractUnitAction abstractUnitAction2 = (AbstractUnitAction) mVarE.get(i3);
                    if (abstractUnitAction2 instanceof WrapperUnitAction) {
                        WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction2;
                        Iterator it3 = this.gameObjectList.iterator();
                        while (it3.hasNext()) {
                            WrapperUnitAction wrapperUnitAction2 = (WrapperUnitAction) it3.next();
                            if (wrapperUnitAction2.a(wrapperUnitAction)) {
                                mVarE.set(i3, wrapperUnitAction2);
                            }
                        }
                    }
                }
                this.gameObjectList.clear();
                Iterator it4 = mVarE.iterator();
                while (it4.hasNext()) {
                    AbstractUnitAction abstractUnitAction3 = (AbstractUnitAction) it4.next();
                    if (abstractUnitAction3 instanceof WrapperUnitAction) {
                        this.gameObjectList.add((WrapperUnitAction) abstractUnitAction3);
                    }
                    this.unitList.add(abstractUnitAction3);
                }
            }
            ArrayList arrayListD = d();
            this.unitList3.clear();
            Iterator it5 = arrayListD.iterator();
            while (it5.hasNext()) {
                SelectUnitTypeAction unitTypeDescription = ((UnitType) it5.next()).getUnitTypeDescription();
                unitTypeDescription.K();
                this.unitList3.add(unitTypeDescription);
            }
            Collections.sort(this.unitList3);
            if (GameUI.bO) {
                Collections.reverse(this.unitList3);
            }
            Iterator it6 = this.unitList3.iterator();
            while (it6.hasNext()) {
                SelectUnitTypeAction selectUnitTypeAction = (SelectUnitTypeAction) it6.next();
                if (GameUI.bO) {
                    this.unitList.add(0, selectUnitTypeAction);
                } else {
                    this.unitList.add(selectUnitTypeAction);
                }
            }
        }
        return this.unitList;
    }

    BaseUnit e() {
        if (this.gameUI.selectedUnitsList.size() > 0) {
            return this.gameUI.selectedUnitsList.get(0);
        }
        return null;
    }

    BaseUnit f() {
        BaseUnit baseUnit = null;
        if (this.gameUI.selectedUnitCount > 0) {
            BaseUnit[] baseUnitArrA = this.gameUI.selectedUnitsList.a();
            int i = 0;
            int size = this.gameUI.selectedUnitsList.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                BaseUnit baseUnit2 = baseUnitArrA[i];
                if (baseUnit2.isSelected) {
                    if (baseUnit == null) {
                        baseUnit = baseUnit2;
                    } else {
                        if (!a(baseUnit, baseUnit2)) {
                            baseUnit = null;
                            break;
                        }
                        if (baseUnit.getUnitMovementType() > baseUnit2.getUnitMovementType()) {
                            baseUnit = baseUnit2;
                        }
                    }
                }
                i++;
            }
        }
        return baseUnit;
    }

    public static boolean a(BaseUnit baseUnit, BaseUnit baseUnit2) {
        UnitType unitTypeR = baseUnit.r();
        UnitType unitTypeR2 = baseUnit2.r();
        if (unitTypeR == unitTypeR2) {
            return true;
        }
        if ((unitTypeR instanceof CustomUnitConfig) && (unitTypeR2 instanceof CustomUnitConfig)) {
            CustomUnitConfig customUnitConfig = (CustomUnitConfig) unitTypeR;
            CustomUnitConfig customUnitConfig2 = (CustomUnitConfig) unitTypeR2;
            if (customUnitConfig.f57fL.contains(unitTypeR2)) {
                return true;
            }
            if (customUnitConfig.f60fO != null && AnimationTag.a(customUnitConfig.f60fO, customUnitConfig2.getUnitCustomData())) {
                return true;
            }
            if (customUnitConfig2.f60fO != null && AnimationTag.a(customUnitConfig2.f60fO, customUnitConfig.getUnitCustomData())) {
                return true;
            }
            return false;
        }
        return false;
    }

    ArrayList g() {
        this.unitList4.clear();
        BaseUnit[] baseUnitArrA = this.gameUI.selectedUnitsList.a();
        int size = this.gameUI.selectedUnitsList.size();
        for (int i = 0; i < size; i++) {
            BaseUnit baseUnit = baseUnitArrA[i];
            if (baseUnit instanceof UnitEntity) {
                this.unitList4.add((UnitEntity) baseUnit);
            }
        }
        return this.unitList4;
    }

    float h() {
        return Utility.clampTo255((this.gameEngine.targetCameraZoom / 14.0f) / this.gameEngine.cameraY, 25.0f * this.gameEngine.cameraY, 40.0f * this.gameEngine.cameraY);
    }

    private boolean c(AbstractUnitAction abstractUnitAction) {
        if (abstractUnitAction.isWaitingForTarget()) {
            return true;
        }
        if (abstractUnitAction instanceof WrapperUnitAction) {
            return this.gameUI.canControlUnit(((WrapperUnitAction) abstractUnitAction).b);
        }
        ArrayList arrayListG = g();
        ActionId actionId = abstractUnitAction.getActionId();
        Iterator it = arrayListG.iterator();
        while (it.hasNext()) {
            UnitEntity unitEntity = (UnitEntity) it.next();
            if (unitEntity.validateActionId(actionId) != null && this.gameUI.canControlUnit(unitEntity)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(AbstractUnitAction abstractUnitAction, ArrayList arrayList) {
        FilteredUnitAction filteredUnitAction = null;
        if (abstractUnitAction instanceof FilteredUnitAction) {
            filteredUnitAction = (FilteredUnitAction) abstractUnitAction;
        }
        if (filteredUnitAction != null && filteredUnitAction.d == GameUI.globalSelectionCounter) {
            return filteredUnitAction.e;
        }
        boolean zB = b(abstractUnitAction, arrayList);
        if (filteredUnitAction != null) {
            filteredUnitAction.d = GameUI.globalSelectionCounter;
            filteredUnitAction.e = zB;
        }
        return zB;
    }

    private boolean b(AbstractUnitAction abstractUnitAction, ArrayList arrayList) {
        if (abstractUnitAction.isWaitingForTarget()) {
            return true;
        }
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            if (!wrapperUnitAction.isAvailable(wrapperUnitAction.b)) {
                return false;
            }
            if (this.gameUI.canControlUnit(wrapperUnitAction.b) || wrapperUnitAction.appendTooltip(wrapperUnitAction.b, this.gameEngine.playerTeam)) {
                return true;
            }
            return false;
        }
        ActionId actionId = abstractUnitAction.getActionId();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (UnitEntity) it.next();
            AbstractUnitAction abstractUnitActionA = baseUnit.validateActionId(actionId);
            if (abstractUnitActionA != null && abstractUnitActionA.isAvailable(baseUnit) && (this.gameUI.canControlUnit(baseUnit) || abstractUnitActionA.appendTooltip(baseUnit, this.gameEngine.playerTeam))) {
                return true;
            }
        }
        return false;
    }

    private boolean c(AbstractUnitAction abstractUnitAction, ArrayList arrayList) {
        if (abstractUnitAction.isWaitingForTarget()) {
            return true;
        }
        if (abstractUnitAction instanceof WrapperUnitAction) {
            WrapperUnitAction wrapperUnitAction = (WrapperUnitAction) abstractUnitAction;
            if (wrapperUnitAction.drawTooltip((BaseUnit) wrapperUnitAction.b, true)) {
                return true;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (UnitEntity) it.next();
            AbstractUnitAction abstractUnitActionA = baseUnit.validateActionId(abstractUnitAction.getActionId());
            if (abstractUnitActionA != null && abstractUnitActionA.drawTooltip(baseUnit, true)) {
                return true;
            }
        }
        return false;
    }

    private float d(AbstractUnitAction abstractUnitAction, ArrayList arrayList) {
        int i = 0;
        float f = -1.0f;
        if (abstractUnitAction.isLockedAndDisabled()) {
            return -1.0f;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (UnitEntity) it.next();
            AbstractUnitAction abstractUnitActionA = baseUnit.validateActionId(abstractUnitAction.getActionId());
            if (abstractUnitActionA != null) {
                float progress = abstractUnitActionA.getProgress(baseUnit);
                if (progress > f) {
                    f = progress;
                    i++;
                }
            }
        }
        return f;
    }

    private SpecialActionBlockEffect d(AbstractUnitAction abstractUnitAction) {
        float fA = -1.0f;
        SpecialActionBlockEffect specialActionBlockEffect = null;
        if (abstractUnitAction.isLockedAndDisabled()) {
            return null;
        }
        if (abstractUnitAction instanceof WrapperUnitAction) {
            SpecialActionBlockEffect specialActionBlockEffectB = SpecialActionBlockEffect.b(((WrapperUnitAction) abstractUnitAction).b, abstractUnitAction.getActionId());
            if (specialActionBlockEffectB == null) {
                return null;
            }
            if (-1.0f < specialActionBlockEffectB.getEffectId()) {
                fA = specialActionBlockEffectB.getEffectId();
                specialActionBlockEffect = specialActionBlockEffectB;
            }
        }
        Iterator it = this.gameUI.selectedUnitsList.iterator();
        while (it.hasNext()) {
            BaseUnit baseUnit = (BaseUnit) it.next();
            if (baseUnit instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) baseUnit;
                if (unitEntity.validateActionId(abstractUnitAction.getActionId()) == null) {
                    continue;
                } else {
                    SpecialActionBlockEffect specialActionBlockEffectB2 = SpecialActionBlockEffect.b(unitEntity, abstractUnitAction.getActionId());
                    if (specialActionBlockEffectB2 == null) {
                        return null;
                    }
                    if (fA < specialActionBlockEffectB2.getEffectId()) {
                        fA = specialActionBlockEffectB2.getEffectId();
                        specialActionBlockEffect = specialActionBlockEffectB2;
                    }
                }
            }
        }
        if (specialActionBlockEffect == null) {
            return null;
        }
        return specialActionBlockEffect;
    }

    private float e(AbstractUnitAction abstractUnitAction) {
        SpecialActionBlockEffect specialActionBlockEffectD = d(abstractUnitAction);
        if (specialActionBlockEffectD == null) {
            return 0.0f;
        }
        return specialActionBlockEffectD.c();
    }

    float b(AbstractUnitAction abstractUnitAction) {
        if (d(abstractUnitAction) == null) {
            return 0.0f;
        }
        return r0.d();
    }

    int d(float f) {
        ArrayList arrayListA;
        float fI;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        com.corrodinggames.rts.gameFramework.m.ag agVar;
        int iA;
        int buildingLimit;
        this.showInfoText = false;
        int i = 1;
        if (GameUI.bP) {
            i = 2;
        }
        int i2 = 0;
        boolean z = false;
        UnitActionTimer.updateTimers(f);
        ArrayList arrayListG = g();
        BaseUnit baseUnitF = f();
        ArrayList arrayListIsPurchase = null;
        if (this.gameUI.currentAction != null) {
            arrayListIsPurchase = this.gameUI.currentAction.isPurchase(baseUnitF);
        }
        if (arrayListIsPurchase != null) {
            arrayListA = arrayListIsPurchase;
        } else {
            arrayListA = a(baseUnitF, arrayListG);
        }
        if (baseUnitF == null && arrayListA.size() > 0) {
            baseUnitF = e();
            if (baseUnitF == null && CustomUnitConfig.instance != null) {
                baseUnitF = BaseUnit.canAttack(CustomUnitConfig.instance);
            }
        }
        this.gameUI.isUIInitialized = false;
        if (arrayListA.contains(this.gameUI.guardUnitAction)) {
            this.gameUI.isUIInitialized = true;
        }
        if (baseUnitF == null) {
            baseUnitF = e();
        }
        boolean z2 = true;
        if (baseUnitF == null) {
            this.lastCommandTime = -1L;
        }
        if (baseUnitF != null && arrayListA.size() > 0) {
            ArrayList arrayList = arrayListA;
            float f7 = 2.0f;
            float fH = h();
            float f8 = 2.0f;
            float f9 = fH + 2.0f;
            boolean z3 = false;
            if (!GameUI.bR) {
                fI = this.gameEngine.minimap.getBottomY() + 2;
                f2 = this.gameEngine.cameraZoom - this.gameEngine.minimap.width;
                f3 = this.gameEngine.minimap.width;
            } else {
                fI = this.gameEngine.minimap.y;
                f2 = this.gameEngine.minimap.width;
                f3 = this.gameEngine.minimap.width;
                z3 = true;
            }
            if (GameUI.bO) {
                fH += 15.0f * this.gameEngine.cameraY;
                float f10 = f9 + (15.0f * this.gameEngine.cameraY);
                f7 = 2.0f * this.gameEngine.cameraY;
                if (GameEngine.isAndroidVersion()) {
                    f7 = 2.0f * this.gameEngine.cameraY;
                }
                f9 = f10 + 2.0f;
                f8 = 2.0f + 2.0f;
                fI += 3.0f;
            }
            if (!GameUI.a) {
                boolean z4 = true;
                if (this.gameUI.editorOrBuilder != null && this.gameUI.selectedUnitCount == 1 && this.gameUI.editorOrBuilder.isSelected) {
                    z4 = false;
                }
                if (z4) {
                    fI = fI + i() + 2.0f;
                }
            }
            int i3 = 0;
            float f11 = 0.0f;
            float f12 = 0.0f;
            float f13 = 0.0f;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractUnitAction abstractUnitAction = (AbstractUnitAction) it.next();
                if (a(abstractUnitAction, arrayListG)) {
                    i3++;
                    float buildSpeed = f9 * abstractUnitAction.getBuildSpeed();
                    int keyBinding = i;
                    if (abstractUnitAction.getKeyBinding() > 0) {
                        keyBinding = abstractUnitAction.getKeyBinding();
                    }
                    float f14 = f3 / keyBinding;
                    boolean z5 = false;
                    if ((f12 + f14) - 0.1f >= f3) {
                        z5 = true;
                    }
                    if (!z5 && f11 > 0.0f && buildSpeed + 0.1f < f11) {
                        z5 = true;
                    }
                    if (z5) {
                        f13 += f11;
                        f11 = 0.0f;
                        f12 = 0.0f;
                    }
                    if (f11 < buildSpeed) {
                        f11 = buildSpeed;
                    }
                    f12 += f14;
                }
            }
            if (f12 > 0.0f) {
                f13 += f11;
            }
            float f15 = fI + f13;
            float f16 = fI;
            float f17 = fI + 1.0f;
            if (this.gameEngine.settingsEngine.shouldShowUnitGroups) {
                f4 = this.gameEngine.cameraShakeIntensity - (34.0f * this.gameEngine.cameraY);
            } else {
                f4 = this.gameEngine.cameraShakeIntensity;
            }
            this.lastCommandTime = baseUnitF.objectId;
            float f18 = f17 - ((int) baseUnitF.br);
            float f19 = 0.0f;
            float f20 = 1.0f + (fH * 0.25f);
            boolean z6 = f15 - baseUnitF.br > f4 + f20;
            boolean z7 = baseUnitF.br > f20;
            this.showInfoText = z6 || z7;
            if (this.gameEngine.settingsEngine.isMouseSupportEnabled && !this.gameUI.isWorldClickAllowedAt(this.gameEngine.resumeGame(), this.gameEngine.getBuildingCount()) && (buildingLimit = this.gameEngine.getBuildingLimit()) != 0) {
                f19 = -(buildingLimit / 120.0f);
            }
            float f21 = 0.0f;
            if (f19 > 0.0f) {
                this.infoTextAlpha = (float) (this.infoTextAlpha + (0.5d * f9));
            }
            if (f19 < 0.0f) {
                this.infoTextAlpha = (float) (this.infoTextAlpha - (0.5d * f9));
            }
            if (z6) {
                this.zoomButtonRect.a = (int) (f2 + 2.0f);
                this.zoomButtonRect.c = (int) ((f2 + f3) - 2.0f);
                this.zoomButtonRect.b = (int) (f4 - (fH * 0.4f));
                this.zoomButtonRect.d = (int) (this.zoomButtonRect.b + (fH * 0.4f));
                if (this.gameUI.a(this.zoomButtonRect.a, this.zoomButtonRect.b, this.zoomButtonRect.b(), this.zoomButtonRect.c(), "\\/", IconGroup.none, false, Color.a(80, 100, 150, 100), this.gameUI.buildingPreviewPaint, (UIStyle) null) && this.gameUI.isInputEnabled()) {
                    f21 = 0.0f + (3.0f * f9);
                    this.gameUI.isSelectionBoxActive = false;
                }
                f4 -= (f9 * 0.4f) + 2.0f;
            }
            if (z7) {
                this.zoomButtonRect.a = (int) (f2 + 2.0f);
                this.zoomButtonRect.c = (int) ((f2 + f3) - 2.0f);
                this.zoomButtonRect.b = (int) f16;
                this.zoomButtonRect.d = (int) (this.zoomButtonRect.b + (fH * 0.4f));
                if (this.gameUI.a(this.zoomButtonRect.a, this.zoomButtonRect.b, this.zoomButtonRect.b(), this.zoomButtonRect.c(), "/\\", IconGroup.none, false, Color.a(80, 100, 150, 100), this.gameUI.buildingPreviewPaint, (UIStyle) null) && this.gameUI.isInputEnabled()) {
                    f21 -= 3.0f * f9;
                    this.gameUI.isSelectionBoxActive = false;
                }
                f16 += (f9 * 0.4f) + 2.0f;
            }
            this.gameEngine.graphicsEngine2.i();
            this.rectF.a(0.0f, f16 - 1.0f, this.gameEngine.cameraZoom, f4 + 1.0f);
            this.gameEngine.graphicsEngine2.a(this.rectF);
            if (GameEngine.isAndroidVersion()) {
                if (this.lastCommandTime != baseUnitF.objectId) {
                    this.commandX = 0.0f;
                    this.commandY = baseUnitF.br;
                } else if (this.infoTextAlpha != 0.0f) {
                    this.commandX = this.infoTextAlpha;
                } else {
                    if (!this.gameUI.isMousePressed) {
                        this.infoTextAlpha += this.commandX * f;
                    }
                    this.commandX = Utility.trim(this.commandX, f);
                }
            }
            baseUnitF.br += this.infoTextAlpha + f21;
            this.infoTextAlpha = 0.0f;
            int i4 = (int) (f15 - f4);
            if (i4 > 0) {
                if (baseUnitF.br > i4 + 0.0f) {
                    baseUnitF.br = i4 + 0.0f;
                }
                if (baseUnitF.br < 0.0f - 0.0f) {
                    baseUnitF.br = 0.0f - 0.0f;
                }
            } else {
                baseUnitF.br = 0.0f;
            }
            int i5 = -1;
            float f22 = 0.0f;
            float f23 = 0.0f;
            float f24 = 0.0f;
            c();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                AbstractUnitAction abstractUnitAction2 = (AbstractUnitAction) it2.next();
                if (a(abstractUnitAction2, arrayListG)) {
                    i2++;
                    boolean zC = c(abstractUnitAction2, arrayListG);
                    i5++;
                    float buildSpeed2 = fH * abstractUnitAction2.getBuildSpeed();
                    int keyBinding2 = i;
                    if (abstractUnitAction2.getKeyBinding() > 0) {
                        keyBinding2 = abstractUnitAction2.getKeyBinding();
                    }
                    float f25 = f3 / keyBinding2;
                    if (!z3) {
                        f5 = buildSpeed2;
                        f6 = f25;
                    } else {
                        f5 = f25;
                        f6 = buildSpeed2;
                    }
                    boolean z8 = false;
                    if ((f24 + f6) - 0.1f > f3) {
                        z8 = true;
                    }
                    if (!z8 && f23 > 0.0f && f5 + 0.1f < f23) {
                        z8 = true;
                    }
                    if (z8) {
                        f22 += f23 + f8;
                        f23 = 0.0f;
                        f24 = 0.0f;
                    }
                    if (f23 < f5) {
                        f23 = f5;
                    }
                    if (!z3) {
                        this.zoomButtonRect.a = (int) (f2 + f7);
                        this.zoomButtonRect.c = (int) ((this.zoomButtonRect.a + f25) - (f7 * 2.0f));
                        this.zoomButtonRect.b = (int) (f22 + f18);
                        this.zoomButtonRect.d = (int) (this.zoomButtonRect.b + buildSpeed2);
                        this.zoomButtonRect.a((int) f24, 0);
                    } else {
                        this.zoomButtonRect.a = (int) (f2 + f7 + f22);
                        this.zoomButtonRect.c = (int) ((this.zoomButtonRect.a + f25) - (f7 * 2.0f));
                        this.zoomButtonRect.b = (int) f18;
                        this.zoomButtonRect.d = (int) (this.zoomButtonRect.b + buildSpeed2);
                        this.zoomButtonRect.a(0, (int) f24);
                    }
                    boolean z9 = true;
                    this.zoomButtonRectF.a(this.zoomButtonRect);
                    if (!this.zoomButtonRectF.b(this.rectF)) {
                        z9 = false;
                    }
                    f24 += f6;
                    ActionDisplayType actionDisplayTypeIsAlsoSelected = abstractUnitAction2.isAlsoSelected();
                    boolean z10 = false;
                    if (actionDisplayTypeIsAlsoSelected == ActionDisplayType.infoOnly || actionDisplayTypeIsAlsoSelected == ActionDisplayType.infoOnlyNoBox || actionDisplayTypeIsAlsoSelected == ActionDisplayType.infoOnlyStockpile) {
                        z10 = true;
                    }
                    boolean zA = a(abstractUnitAction2);
                    boolean zIsBuildOption = abstractUnitAction2.isBuildOption();
                    Paint paint = this.paintUnitName;
                    boolean z11 = zC;
                    if (actionDisplayTypeIsAlsoSelected == ActionDisplayType.infoOnlyStockpile) {
                        z11 = true;
                    }
                    if (z11) {
                        paint.b(Color.a(70, 100, 100, 100));
                    } else {
                        paint.b(Color.a(50, 170, 100, 100));
                    }
                    if (zA) {
                        paint.b(Color.a(100, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 100, 100));
                    }
                    boolean z12 = false;
                    boolean z13 = false;
                    if (this.selectedUnit == baseUnitF && this.unitCommand == abstractUnitAction2) {
                        z12 = true;
                    }
                    if (this.gameUI.currentAction == abstractUnitAction2) {
                        z12 = true;
                        z13 = true;
                    }
                    if (z12) {
                        paint.b(Color.a(80, 100, 100, 200));
                    }
                    if (z13) {
                        paint.b(Color.a(80, 100, 200, 100));
                    }
                    if (zIsBuildOption) {
                        paint.c((int) (paint.f() * 0.7f));
                        agVar = this.paint2;
                    } else {
                        agVar = this.paint1;
                    }
                    float timerValue = 0.0f;
                    if (z9) {
                        timerValue = UnitActionTimer.getTimerValue(baseUnitF, abstractUnitAction2, false);
                        if (abstractUnitAction2.isAlsoSelected() != ActionDisplayType.infoOnlyNoBox) {
                            boolean menuDialog = this.gameUI.setMenuDialog(abstractUnitAction2);
                            float fAbs = 0.0f;
                            if (menuDialog) {
                                fAbs = Utility.abs(Utility.fastCos(((GameEngine.getCurrentTimeMillis() % 1000) / 1000.0f) * 180.0f));
                            }
                            if (timerValue != 0.0f) {
                                float fClampTo255 = Utility.clampTo255((Utility.abs(timerValue) * 0.7f) - 0.3f, 0.0f, 1.0f);
                                if (timerValue > 0.0f) {
                                    iA = Color.a(110, 210, 210, 210);
                                } else {
                                    iA = Color.a(110, 210, 110, 110);
                                }
                                int randomIntInRange = Utility.getRandomIntInRange(iA, paint.e(), fClampTo255);
                                paint = this.paintUnitInfo;
                                paint.b(randomIntInRange);
                            }
                            this.gameUI.a(this.zoomButtonRect, paint, agVar);
                            float fD = d(abstractUnitAction2, arrayListG);
                            if (fD >= 0.0f) {
                                this.paintUnitTeam.a(80, 0, 0, 100);
                                this.minimapRect.a(this.zoomButtonRect);
                                this.minimapRect.c = (int) (r0.c - ((1.0f - fD) * this.minimapRect.b()));
                                this.gameEngine.graphicsEngine2.b(this.minimapRect, this.paintUnitTeam);
                                this.paintUnitStatus.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3, 148, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_2, 255);
                                this.gameEngine.graphicsEngine2.a(this.minimapRect.c, this.minimapRect.b, this.minimapRect.c, this.minimapRect.d, this.paintUnitTeam);
                            } else {
                                float fE = e(abstractUnitAction2);
                                if (fE > 0.0f) {
                                    this.paintUnitTeam.a(80, 100, 0, 0);
                                    this.minimapRect.a(this.zoomButtonRect);
                                    this.minimapRect.c = (int) (r0.c - ((1.0f - fE) * this.minimapRect.b()));
                                    this.gameEngine.graphicsEngine2.b(this.minimapRect, this.paintUnitTeam);
                                    this.paintUnitStatus.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3, 148, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_2, 255);
                                    this.gameEngine.graphicsEngine2.a(this.minimapRect.c, this.minimapRect.b, this.minimapRect.c, this.minimapRect.d, this.paintUnitTeam);
                                }
                            }
                            int iA2 = Color.a(255, 0, 0, 0);
                            if (GameUI.bO) {
                                iA2 = Color.a(100, 0, 0, 0);
                                if (zIsBuildOption) {
                                    iA2 = Color.a(50, 155, 155, 155);
                                }
                            }
                            boolean z14 = false;
                            if (menuDialog) {
                                z14 = true;
                                iA2 = Color.a((int) (100.0f + (150.0f * fAbs)), 255, 255, 255);
                            }
                            this.gameUI.a(this.zoomButtonRect, iA2, z14);
                        }
                    }
                    KeyBinding keyBindingA = a(abstractUnitAction2, i5, arrayList);
                    if (keyBindingA != null && z9) {
                        this.gameEngine.graphicsEngine2.a(keyBindingA.c(), this.zoomButtonRect.a + 3, this.zoomButtonRect.b + this.gameEngine.graphicsEngine2.a("A", this.gameUI.selectionBoxPaint) + 1.0f, this.gameUI.selectionBoxPaint);
                    }
                    boolean z15 = false;
                    UnitType unitType = abstractUnitAction2.getUnitType();
                    Texture iconColor = abstractUnitAction2.getIconColor();
                    BaseUnit baseUnitIsShowingNotEnoughResources = abstractUnitAction2.isShowingNotEnoughResources(baseUnitF);
                    if (baseUnitIsShowingNotEnoughResources != null) {
                        unitType = baseUnitIsShowingNotEnoughResources.r();
                    }
                    if (iconColor == null && unitType != null) {
                        iconColor = unitType.getUnitIconTexture();
                    }
                    if (iconColor != null) {
                        Rect iconRect = abstractUnitAction2.getIconRect();
                        if (iconRect == null) {
                            iconRect = this.minimapRect;
                            iconRect.a(0, 0, iconColor.m(), iconColor.l());
                        }
                        float fC = (this.zoomButtonRect.c() * 0.7f) / iconRect.c();
                        int iD = (int) (this.zoomButtonRect.d() - ((iconRect.b() * 0.5f) * fC));
                        int iE = (int) (this.zoomButtonRect.e() - ((iconRect.c() * 0.5f) * fC));
                        this.paintMinimap.a(100, 255, 255, 255);
                        RectF rectF = this.minimapRectF;
                        rectF.a(iD, iE, iD + (iconRect.b() * fC), iE + (iconRect.c() * fC));
                        this.gameEngine.graphicsEngine2.a(iconColor, iconRect, rectF, this.paintMinimap);
                        z15 = true;
                    } else if (unitType != null) {
                        float fD2 = this.zoomButtonRect.d();
                        float fE2 = this.zoomButtonRect.e();
                        if (timerValue > 0.5d) {
                            fE2 += 1.0f;
                        }
                        if (timerValue < -0.5d) {
                            fE2 -= 1.0f;
                        }
                        float fC2 = this.zoomButtonRect.c() * 0.7f;
                        float fC3 = this.zoomButtonRect.c() * 0.95f;
                        if (GameUI.bO) {
                            fC2 = this.zoomButtonRect.c() * 0.4f;
                            fC3 = this.zoomButtonRect.c() * 0.85f;
                        }
                        this.selectionRectF.a(this.zoomButtonRect);
                        if (this.selectionRectF.b(this.rectF)) {
                            this.gameEngine.graphicsEngine2.i();
                            this.gameEngine.graphicsEngine2.a(this.selectionRectF);
                            UnitTypeEnum.drawUnit(unitType, fD2, fE2, 0.0f, 0.0f, baseUnitF.team, fC2, fC3, false, false, abstractUnitAction2.getQueueSize(), baseUnitIsShowingNotEnoughResources);
                            if (baseUnitIsShowingNotEnoughResources != null) {
                                float fX = baseUnitIsShowingNotEnoughResources.x();
                                float acceleration = baseUnitIsShowingNotEnoughResources.getAcceleration();
                                if (acceleration != -1.0f && abstractUnitAction2.shouldShowCount(baseUnitF)) {
                                    int iLongToIntArray = Utility.longToIntArray(200, 0, 0, 150);
                                    int iLongToIntArray2 = Utility.longToIntArray(120, 0, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE);
                                    Paint paintA = com.corrodinggames.rts.gameFramework.utility.y.a(iLongToIntArray, Paint.Style.FILL);
                                    Paint paintA2 = com.corrodinggames.rts.gameFramework.utility.y.a(iLongToIntArray2, Paint.Style.STROKE);
                                    int iB = ((int) (this.selectionRectF.b() / 3.0f)) - 3;
                                    int i6 = iB * 2;
                                    this.minimapRectF.a(fD2 - iB, fE2 + 0, (fD2 - iB) + (i6 * acceleration), fE2 + 0 + 3);
                                    this.gameEngine.graphicsEngine2.a(this.minimapRectF, paintA);
                                    this.minimapRectF.a(fD2 - iB, fE2 + 0, (fD2 - iB) + i6, fE2 + 0 + 3);
                                    this.gameEngine.graphicsEngine2.a(this.minimapRectF, paintA2);
                                } else if (fX != -1.0f && abstractUnitAction2.shouldShowProgress(baseUnitF)) {
                                    int iLongToIntArray3 = Utility.longToIntArray(200, 0, 150, 0);
                                    int iLongToIntArray4 = Utility.longToIntArray(120, 0, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_DATA_SERVICE, 0);
                                    Paint paintA3 = com.corrodinggames.rts.gameFramework.utility.y.a(iLongToIntArray3, Paint.Style.FILL);
                                    Paint paintA4 = com.corrodinggames.rts.gameFramework.utility.y.a(iLongToIntArray4, Paint.Style.STROKE);
                                    int iB2 = ((int) (this.selectionRectF.b() / 3.0f)) - 3;
                                    int i7 = iB2 * 2;
                                    this.minimapRectF.a(fD2 - iB2, fE2 + 0, (fD2 - iB2) + (i7 * fX), fE2 + 0 + 3);
                                    this.gameEngine.graphicsEngine2.a(this.minimapRectF, paintA3);
                                    this.minimapRectF.a(fD2 - iB2, fE2 + 0, (fD2 - iB2) + i7, fE2 + 0 + 3);
                                    this.gameEngine.graphicsEngine2.a(this.minimapRectF, paintA4);
                                }
                            }
                            this.gameEngine.graphicsEngine2.j();
                        }
                        z15 = true;
                    }
                    Texture textureIsShowingNotEnoughEnergy = abstractUnitAction2.isShowingNotEnoughEnergy(baseUnitF);
                    if (textureIsShowingNotEnoughEnergy != null) {
                        Rect iconRect2 = abstractUnitAction2.getIconRect();
                        if (iconRect2 == null) {
                            iconRect2 = this.minimapRect;
                            iconRect2.a(0, 0, textureIsShowingNotEnoughEnergy.m(), textureIsShowingNotEnoughEnergy.l());
                        }
                        float fC4 = (this.zoomButtonRect.c() * 0.7f) / iconRect2.c();
                        int iD2 = (int) (this.zoomButtonRect.d() - ((iconRect2.b() * 0.5f) * fC4));
                        int iE2 = (int) (this.zoomButtonRect.e() - ((iconRect2.c() * 0.5f) * fC4));
                        this.paintMinimap.b(abstractUnitAction2.getNotAvailableReason());
                        RectF rectF2 = this.minimapRectF;
                        rectF2.a(iD2, iE2, iD2 + (iconRect2.b() * fC4), iE2 + (iconRect2.c() * fC4));
                        this.gameEngine.graphicsEngine2.a(textureIsShowingNotEnoughEnergy, iconRect2, rectF2, this.paintMinimap);
                        z15 = true;
                    }
                    if (z9) {
                        String strD = abstractUnitAction2.d();
                        if (zA) {
                            this.gameEngine.graphicsEngine2.a(this.lockIconTexture, this.zoomButtonRect.a + 25, this.zoomButtonRect.g(), (Paint) null);
                        }
                        if (this.gameEngine.graphicsEngine2.b(strD, this.gameUI.buildingPreviewPaint) <= this.zoomButtonRect.b() - 2) {
                            this.paintUnitInfo.a(this.gameUI.buildingPreviewPaint);
                        } else if (this.gameEngine.graphicsEngine2.b(strD, this.gameUI.rallyPointPaint) > this.zoomButtonRect.b() - 2) {
                            this.paintUnitInfo.a(this.gameUI.selectionBoxBorderPaint);
                        } else {
                            this.paintUnitInfo.a(this.gameUI.rallyPointPaint);
                        }
                        if (!z11) {
                            this.paintUnitInfo.b(Color.a(255, 0, 100, 0));
                        }
                        if (actionDisplayTypeIsAlsoSelected == ActionDisplayType.rally) {
                            this.paintUnitInfo.a(255, 255, 255, 255);
                        } else if (actionDisplayTypeIsAlsoSelected == ActionDisplayType.upgrade || actionDisplayTypeIsAlsoSelected == ActionDisplayType.action) {
                            if (!z11) {
                                this.paintUnitInfo.a(255, 19, 101, 94);
                            } else {
                                this.paintUnitInfo.a(255, 39, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_15, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_2);
                            }
                        } else if (actionDisplayTypeIsAlsoSelected == ActionDisplayType.queueUnit) {
                            UnitType unitType2 = abstractUnitAction2.getUnitType();
                            if (unitType2 != null && unitType2.getBuildPoints() > 1) {
                                if (!z11) {
                                    this.paintUnitInfo.a(255, 117, 120, 15);
                                } else {
                                    this.paintUnitInfo.a(255, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_TERRESTRIAL_ANALOG, SlickToAndroidKeycodes.AndroidCodes.KEYCODE_TV_SATELLITE_SERVICE, 30);
                                }
                            }
                        } else if (z10) {
                            this.paintUnitInfo.a(155, 255, 255, 255);
                        }
                        int iA3 = this.gameEngine.graphicsEngine2.a(strD, this.paintUnitInfo);
                        float fG = this.zoomButtonRect.g() + (iA3 / 2);
                        if (z10) {
                            fG = this.zoomButtonRect.g();
                        }
                        if (z15 && !strD.contains("\n")) {
                            if (z10) {
                                fG = (this.zoomButtonRect.d - (iA3 / 2)) - 1;
                            } else {
                                fG = this.zoomButtonRect.d - 6;
                            }
                        }
                        if (z10) {
                            com.corrodinggames.rts.gameFramework.m.aa.a(strD, this.zoomButtonRect.f(), fG, this.paintUnitInfo);
                        } else {
                            this.gameEngine.graphicsEngine2.a(strD, this.zoomButtonRect.f(), fG, this.paintUnitInfo);
                        }
                    }
                    boolean z16 = false;
                    boolean z17 = false;
                    boolean z18 = false;
                    if (keyBindingA != null && keyBindingA.a()) {
                        z16 = true;
                        z18 = true;
                    }
                    this.unitRect.a(this.zoomButtonRect);
                    if (GameEngine.isAndroidVersion()) {
                        Utility.grow2(this.unitRect, 2.0f);
                    }
                    this.gameUI.a(this.unitRect.a, this.unitRect.b, this.unitRect.b(), this.unitRect.c());
                    if (!this.isDraggingSelectionBox && this.unitRect.b((int) this.gameUI.selectionBoxMinWidth, (int) this.gameUI.selectionBoxMinHeight) && this.rectF.b((int) this.gameUI.selectionBoxMinWidth, (int) this.gameUI.selectionBoxMinHeight)) {
                        z = true;
                        if (GameEngine.isPCVersion()) {
                            z17 = true;
                        }
                        if ((this.gameUI.isSelectionBoxActive || this.gameUI.isMousePressed) && this.gameUI.isSelectionBoxActive && this.gameUI.isInputEnabled()) {
                            this.gameUI.isSelectionBoxActive = false;
                            z16 = true;
                        }
                    }
                    if (GameEngine.isPCVersion() && this.gameUI.currentAction == null) {
                        if (z17) {
                            this.selectedUnit = baseUnitF;
                            this.unitCommand = abstractUnitAction2;
                            this.commandTimer = f22 + f18;
                        } else if (AbstractUnitAction.onTargetSelected(this.unitCommand, abstractUnitAction2)) {
                            this.selectedUnit = null;
                            this.unitCommand = null;
                        }
                    }
                    boolean z19 = false;
                    if (z16 && !z18 && this.gameEngine.settingsEngine.isMouseSupportEnabled && this.gameEngine.e(2)) {
                        z19 = true;
                    }
                    if (z16) {
                        GameUI.notifySelectionChanged();
                        if (abstractUnitAction2.onClicked(baseUnitF, z19)) {
                            z16 = false;
                        }
                        if (this.gameEngine.replayEngine.j()) {
                            z16 = false;
                        }
                        if (!c(abstractUnitAction2)) {
                            z16 = false;
                        }
                    }
                    if (z16) {
                        if (abstractUnitAction2.e() == ActionType.none || abstractUnitAction2.e() == ActionType.popupQueue) {
                            this.gameUI.currentAction = null;
                            boolean z20 = false;
                            if (z18 || !abstractUnitAction2.isGuiBlinking()) {
                                z20 = true;
                            } else {
                                if (abstractUnitAction2.isSingleUse(baseUnitF)) {
                                    z20 = true;
                                } else if (this.selectedUnit == baseUnitF && AbstractUnitAction.onTargetSelected(this.unitCommand, abstractUnitAction2)) {
                                    z20 = true;
                                }
                                this.selectedUnit = baseUnitF;
                                this.unitCommand = abstractUnitAction2;
                                this.commandTimer = f22 + f18;
                            }
                            if (z20) {
                                int i8 = 1;
                                if (abstractUnitAction2.isHighPriority()) {
                                    if (this.gameUI.drawRectWithBorder(this.gameEngine)) {
                                        i8 = 5;
                                    }
                                    if (this.gameUI.drawSelectionBox(this.gameEngine)) {
                                        i8 = 10;
                                    }
                                }
                                boolean z21 = false;
                                if (!z18) {
                                    boolean z22 = false;
                                    if (baseUnitF != null && abstractUnitAction2.isActive(baseUnitF, false) != -1) {
                                        z22 = true;
                                    }
                                    if (z19 && z22) {
                                        z21 = true;
                                    }
                                }
                                if (a(abstractUnitAction2)) {
                                    this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.interfaceErrorSound, 0.8f);
                                } else if (!zC && !z21) {
                                    this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.interfaceErrorSound, 0.8f);
                                } else {
                                    boolean zIsHighPriority = abstractUnitAction2.isHighPriority();
                                    if (zIsHighPriority && !z21 && this.gameEngine.playerTeam.getTeamBuildingCountInt() <= this.gameEngine.playerTeam.getTeamUnitCountInt()) {
                                        this.gameUI.showMediumPriorityMessage(this.unitCapReachedText);
                                    }
                                    if (zIsHighPriority) {
                                        if (!z21) {
                                            this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickAddSound, 0.5f);
                                        } else {
                                            this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickRemoveSound, 0.5f);
                                        }
                                    } else {
                                        this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickSound, 0.8f);
                                    }
                                    UnitActionTimer.startTimer(baseUnitF, abstractUnitAction2, z21, false);
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        Command commandCreateCommandForSelectedUnits = this.gameUI.createCommandForSelectedUnits();
                                        if (!abstractUnitAction2.getTargetUnit()) {
                                            this.gameUI.drawActionPreviewWithTarget(commandCreateCommandForSelectedUnits, abstractUnitAction2);
                                        } else {
                                            this.gameUI.drawButtonAndHandleEventAdvanced(commandCreateCommandForSelectedUnits, abstractUnitAction2, z21);
                                        }
                                        if (z21) {
                                            commandCreateCommandForSelectedUnits.stopCurrentAction = true;
                                        }
                                        commandCreateCommandForSelectedUnits.setActionId(abstractUnitAction2.getQueueId());
                                        if (!z21) {
                                            this.gameUI.unknownFun(abstractUnitAction2, (PointF) null, (BaseUnit) null, commandCreateCommandForSelectedUnits);
                                        }
                                    }
                                }
                            }
                        } else if (abstractUnitAction2.e() == ActionType.patrol || abstractUnitAction2.e() == ActionType.guardUnit || abstractUnitAction2.e() == ActionType.pingMap) {
                            if (z19) {
                                if (abstractUnitAction2 != null && abstractUnitAction2.equals(this.gameUI.currentAction)) {
                                    this.gameUI.clearCurrentAction();
                                }
                            } else if (!zC) {
                                this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.interfaceErrorSound, 0.8f);
                            } else {
                                UnitActionTimer.startTimer(baseUnitF, abstractUnitAction2, false, false);
                                this.selectedUnit = null;
                                this.unitCommand = null;
                                this.gameUI.currentAction = abstractUnitAction2;
                            }
                        } else if (abstractUnitAction2.e() == ActionType.setRally || abstractUnitAction2.e() == ActionType.reclaimTarget || abstractUnitAction2.e() == ActionType.repairTarget || abstractUnitAction2.e() == ActionType.targetGround) {
                            boolean z23 = false;
                            boolean z24 = false;
                            if (abstractUnitAction2.e() == ActionType.targetGround) {
                                z24 = true;
                            }
                            if (z19 && z24) {
                                z23 = true;
                            }
                            if (!z23) {
                                GameEngine.logInfo("Clicked button: actionActive: " + zC);
                                if (!zC) {
                                    this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.interfaceErrorSound, 0.8f);
                                } else {
                                    UnitActionTimer.startTimer(baseUnitF, abstractUnitAction2, false, false);
                                    this.selectedUnit = null;
                                    this.unitCommand = null;
                                    this.gameUI.currentAction = abstractUnitAction2;
                                }
                            } else {
                                Command commandCreateCommandForSelectedUnits2 = this.gameUI.createCommandForSelectedUnits();
                                if (!abstractUnitAction2.getTargetUnit()) {
                                    this.gameUI.drawActionPreviewWithTarget(commandCreateCommandForSelectedUnits2, abstractUnitAction2);
                                } else {
                                    this.gameUI.drawButtonAndHandleEventAdvanced(commandCreateCommandForSelectedUnits2, abstractUnitAction2, z23);
                                }
                                commandCreateCommandForSelectedUnits2.stopCurrentAction = true;
                                commandCreateCommandForSelectedUnits2.setActionId(abstractUnitAction2.getQueueId());
                            }
                        } else if (abstractUnitAction2.e() == ActionType.placeBuilding) {
                            if (a(abstractUnitAction2) || !zC) {
                                this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.interfaceErrorSound, 0.8f);
                            } else {
                                this.gameEngine.soundEngine.playInterfaceSound(SoundEngine.clickSound, 0.8f);
                            }
                            UnitActionTimer.startTimer(baseUnitF, abstractUnitAction2, false, false);
                            this.selectedUnit = null;
                            this.unitCommand = null;
                            if (this.gameUI.currentAction == null) {
                                this.gameUI.isQueuedBuild = false;
                            }
                            this.gameUI.selectedBuilder = baseUnitF;
                            this.gameUI.currentAction = abstractUnitAction2;
                            this.gameUI.buildingRotation = 0.0f;
                            this.gameUI.screenFlashRed = -99.0f;
                            this.gameUI.screenFlashGreen = -99.0f;
                            if (!this.gameUI.isBuildingMode) {
                                this.gameUI.buildingPlaceX = this.gameEngine.cameraShakeDecay * this.gameEngine.cameraDragStartY;
                                this.gameUI.buildingPlaceY = this.gameEngine.cameraShakeTime * this.gameEngine.cameraDragStartY;
                            }
                            this.gameUI.isBuildingMode = true;
                            this.gameEngine.tileMap.noop();
                        } else if (abstractUnitAction2.e() == ActionType.directToAction) {
                            UnitActionTimer.startTimer(baseUnitF, abstractUnitAction2, false, false);
                            abstractUnitAction2.c(baseUnitF);
                        } else if (abstractUnitAction2.e() == ActionType.infoOnly) {
                            if (abstractUnitAction2.getCost()) {
                                this.selectedUnit = baseUnitF;
                                this.unitCommand = abstractUnitAction2;
                                this.commandTimer = f22 + f18;
                                this.gameUI.currentAction = null;
                            }
                        } else {
                            throw new RuntimeException("unknown gui action:" + abstractUnitAction2.e());
                        }
                    }
                    if (this.unitCommand == abstractUnitAction2) {
                        z2 = zC;
                    }
                }
            }
            this.gameEngine.graphicsEngine2.j();
            this.rectF.f();
        }
        if (baseUnitF != null && baseUnitF == this.selectedUnit) {
            if (this.unitCommand != null) {
                boolean z25 = true;
                if (GameEngine.isPCVersion()) {
                    z25 = false;
                }
                boolean z26 = false;
                if (this.unitCommand.isGuiBlinking()) {
                    z26 = true;
                }
                if (GameEngine.isPCVersion() && this.unitCommand.getIconForUnit()) {
                    z26 = true;
                }
                if (z26) {
                    boolean z27 = true;
                    if (!z2) {
                        z27 = false;
                    }
                    if (this.gameUI.drawActionTooltip2(this.unitCommand, z25, this.selectedUnit, !z27, true, this.commandTimer, false)) {
                        this.selectedUnit = null;
                    }
                }
            }
        } else {
            this.selectedUnit = null;
        }
        if (GameEngine.isPCVersion() && !z) {
            this.selectedUnit = null;
            this.unitCommand = null;
        }
        return i2;
    }

    float i() {
        return (float) (Utility.clampTo255((this.gameEngine.targetCameraZoom / 14.0f) / this.gameEngine.cameraY, 25.0f * this.gameEngine.cameraY, 40.0f * this.gameEngine.cameraY) * 0.9d);
    }

    void a(float f, int i) {
        boolean z = true;
        if (i == 0) {
            z = true;
        }
        if (GameUI.a) {
            z = false;
        }
        if (this.gameUI.selectedUnitCount > 0) {
            if (this.gameUI.editorOrBuilder != null && this.gameUI.selectedUnitCount == 1 && this.gameUI.editorOrBuilder.isSelected) {
                z = false;
            }
            if (z) {
                if (this.gameUI.b((int) ((this.gameEngine.cameraZoom - this.gameEngine.minimap.width) + 2.0f), this.gameEngine.minimap.getBottomY() + 2, (int) (this.gameEngine.minimap.width - 4.0f), (int) i(), this.unselectAllText, IconGroup.unselectAllButton, false, Color.a(140, 100, 100, 100)) && !this.gameUI.isInputDisabled) {
                    this.gameUI.resetMouseState();
                    this.gameUI.clearCurrentAction();
                    this.gameUI.clearSelection();
                }
            }
            PlayerTeam playerTeam = null;
            boolean z2 = false;
            this.az.clear();
            BaseUnit baseUnit = null;
            BaseUnit[] baseUnitArrA = this.gameUI.selectedUnitsList.a();
            int size = this.gameUI.selectedUnitsList.size();
            for (int i2 = 0; i2 < size; i2++) {
                BaseUnit baseUnit2 = baseUnitArrA[i2];
                if (baseUnit2.isSelected) {
                    baseUnit = baseUnit2;
                    if (this.gameUI.canControlUnit(baseUnit2)) {
                        UnitType unitTypeR = baseUnit2.r();
                        Integer num = (Integer) this.az.get(unitTypeR);
                        if (num == null) {
                            this.az.put(unitTypeR, 1);
                        } else {
                            this.az.put(unitTypeR, Integer.valueOf(num.intValue() + 1));
                        }
                        z2 = true;
                    } else {
                        playerTeam = baseUnit2.team;
                    }
                }
            }
            boolean z3 = this.gameEngine.isGameStarted;
            if (playerTeam != null && this.gameEngine.playerTeam != null && playerTeam.b(this.gameEngine.playerTeam)) {
                z3 = true;
            }
            int iH = (int) h();
            int i3 = iH + 2;
            int i4 = (int) (10.0f * this.gameEngine.cameraY);
            float bottomY = this.gameEngine.minimap.getBottomY() + iH + 30;
            float f2 = (this.gameEngine.cameraZoom - this.gameEngine.cameraZoomVelocity) + i4;
            float f3 = bottomY + 5.0f;
            if (baseUnit != null) {
                f3 = f3 + i3 + (i3 * i);
                if (this.gameUI.isUIInitialized) {
                    f3 -= (2 * i3) * 0.4f;
                }
            }
            this.zoomButtonRect.a((int) f2, (int) f3, (int) ((f2 + this.gameEngine.cameraZoomVelocity) - (i4 * 2)), (int) (f3 + iH));
            boolean z4 = false;
            if (!GameUI.bQ) {
                if (i < 3 && !z2 && playerTeam != null) {
                    Paint paint = this.gameUI.unitRangeBorderPaint;
                    if (this.gameEngine.playerTeam.d(playerTeam)) {
                        paint = this.gameUI.unitPathPaint;
                    }
                    this.gameUI.a(a(playerTeam), this.zoomButtonRect, paint, paint);
                    z4 = true;
                }
                if (this.gameUI.getSelectedUnitCount() == 1 && baseUnit != null) {
                    if (baseUnit.getUnitAIPathfindDistance() <= 3 || (playerTeam != null && !z3)) {
                        String strA = a(baseUnit, false);
                        if (z4) {
                            strA = "\n" + ("\n" + ("\n" + strA));
                        }
                        Paint paint2 = this.paintUnitInfo;
                        paint2.a();
                        paint2.b(Color.a(50, 100, 100, 100));
                        this.gameUI.a(strA, this.zoomButtonRect, this.gameUI.unitPathBorderPaint, this.gameUI.unitPathBorderPaint);
                    }
                }
            }
        }
    }

    public String a(PlayerTeam playerTeam) {
        String str = VariableScope.nullOrMissingString;
        boolean z = false;
        if (this.gameEngine.playerTeam.addCredits()) {
            z = true;
        } else if (this.gameEngine.playerTeam.d(playerTeam)) {
            str = str + this.allyUnitText;
        } else if (this.gameEngine.playerTeam.c(playerTeam)) {
            str = str + this.enemyUnitText;
        } else {
            z = true;
        }
        if (z) {
            if (playerTeam == PlayerTeam.TEAM_ALL) {
                str = str + this.neutralUnitText;
            } else {
                str = str + "Team - " + playerTeam.getTeamColorName();
            }
        }
        String str2 = str + "\n";
        if (playerTeam.teamName != null) {
            str2 = str2 + playerTeam.teamName;
        }
        if (!playerTeam.isTeamSpectator && this.gameEngine.isNetworkConnected() && playerTeam.isTeamActiveCheck()) {
            str2 = (str2 + "\n") + "(disconnected)";
        }
        return str2;
    }

    public String a(BaseUnit baseUnit, boolean z) {
        String str;
        String str2 = VariableScope.nullOrMissingString;
        if (z) {
            str2 = str2 + baseUnit.r().getUnitName() + "\n";
        }
        if (baseUnit.getUnitHealthPercent() > 0.0f) {
            str = str2 + com.corrodinggames.rts.game.units.custom.d.b.a(baseUnit.getUnitDescription(), baseUnit.currentHealth / baseUnit.maxHealth).a(true, true, 3, false);
        } else {
            str = str2 + ((int) Math.ceil(baseUnit.currentHealth)) + "/" + ((int) baseUnit.maxHealth) + "\n";
        }
        if (baseUnit.unitEnergyMax != 0.0f) {
            str = str + "(" + ((int) baseUnit.shield) + "/" + ((int) baseUnit.unitEnergyMax) + ")\n";
        }
        com.corrodinggames.rts.game.units.custom.d.b bVarDq = baseUnit.dq();
        com.corrodinggames.rts.game.units.custom.e.f unitAIPathfindResult = baseUnit.getUnitAIPathfindResult();
        if (bVarDq != null) {
            unitAIPathfindResult = com.corrodinggames.rts.game.units.custom.e.f.d(unitAIPathfindResult);
            unitAIPathfindResult.a(bVarDq);
        }
        if (!unitAIPathfindResult.c()) {
            Iterator it = unitAIPathfindResult.b.iterator();
            while (it.hasNext()) {
                com.corrodinggames.rts.game.units.custom.e.e eVar = (com.corrodinggames.rts.game.units.custom.e.e) it.next();
                if (eVar.b != 0.0d && !eVar.a.a()) {
                    str = str + eVar.a.a(eVar.b, true, false) + "\n";
                }
            }
        }
        return Utility.getFileName(str);
    }

    public static String a(AbstractUnitAction abstractUnitAction, boolean z) {
        String str;
        if (z) {
            str = "\n";
        } else {
            str = " | ";
        }
        String str2 = VariableScope.nullOrMissingString;
        if (abstractUnitAction instanceof PopupQueueAction) {
            PopupQueueAction popupQueueAction = (PopupQueueAction) abstractUnitAction;
            if (popupQueueAction.getUpgradeProgress() < 1.0f) {
                GameEngine gameEngine = GameEngine.getInstance();
                float f = -1.0f;
                BaseUnit[] baseUnitArrA = gameEngine.gameUI.selectedUnitsList.a();
                int size = gameEngine.gameUI.selectedUnitsList.size();
                for (int i = 0; i < size; i++) {
                    float unitAIPathfindMemory = baseUnitArrA[i].getUnitAIPathfindMemory();
                    if (f == -1.0f || unitAIPathfindMemory < f) {
                        f = unitAIPathfindMemory;
                    }
                }
                if (f == -1.0f) {
                    f = 1.0f;
                }
                str2 = str2 + Utility.toString((1.0f / ((popupQueueAction.getUpgradeProgress() * f) * 60.0f)) + 1.0E-4f) + str;
            }
        }
        return Utility.booleanToString(str2, str);
    }

    public static String a(BaseUnit baseUnit, boolean z, boolean z2, boolean z3) {
        String str;
        ModInfo modInfo;
        if (z2) {
            str = "\n";
        } else {
            str = " | ";
        }
        String str2 = VariableScope.nullOrMissingString;
        CustomUnit customUnit = null;
        CustomUnitConfig customUnitConfig = null;
        if (baseUnit instanceof CustomUnit) {
            customUnit = (CustomUnit) baseUnit;
            customUnitConfig = customUnit.unitConfig;
        }
        if (z) {
            str2 = str2 + baseUnit.r().getUnitName() + str;
        }
        if (customUnitConfig == null || !customUnitConfig.transportSwitchToSlots) {
            if (!z3) {
                str2 = str2 + "HP: " + ((int) Math.ceil(baseUnit.currentHealth)) + "/" + ((int) baseUnit.maxHealth) + str;
            } else {
                str2 = str2 + "HP: " + ((int) baseUnit.maxHealth) + str;
            }
        }
        if (baseUnit.unitEnergyMax != 0.0f) {
            if (!z3) {
                str2 = str2 + "Shield: " + ((int) baseUnit.shield) + "/" + ((int) baseUnit.unitEnergyMax) + str;
            } else {
                str2 = str2 + "Shield: " + ((int) baseUnit.unitEnergyMax) + str;
            }
        }
        if (customUnit != null) {
            float f = customUnit.y.l;
            if (f >= 1.0f) {
                str2 = str2 + "Armour: " + ((int) f) + str;
            }
        }
        com.corrodinggames.rts.game.units.custom.d.b bVarDq = baseUnit.dq();
        float resourceGenerationRate = baseUnit.getResourceGenerationRate();
        if (bVarDq != null) {
            resourceGenerationRate += bVarDq.a();
        }
        if (resourceGenerationRate != 0.0f) {
            if (resourceGenerationRate < 0.0f) {
                str2 = str2 + "Income: -$" + Utility.padString(-resourceGenerationRate, 1) + str;
            } else {
                str2 = str2 + "Income: +$" + Utility.padString(resourceGenerationRate, 1) + str;
            }
        }
        if (baseUnit instanceof UnitEntity) {
            UnitEntity unitEntity = (UnitEntity) baseUnit;
            if (unitEntity.getUnitAnimationTime() != 0.0f && !z3) {
                str2 = str2 + "Energy: " + Utility.min(baseUnit.cB) + "/" + Utility.min(unitEntity.getUnitAnimationTime()) + str;
            }
            float buildingHealthBarSize = unitEntity.getBuildingHealthBarSize();
            if (!unitEntity.isUnitSelected()) {
                buildingHealthBarSize = 0.0f;
            }
            if (buildingHealthBarSize != 0.0f) {
                str2 = str2 + "Speed: " + Utility.min(buildingHealthBarSize) + str;
            }
            if (unitEntity.canAttack()) {
                ArrayList arrayListAX = unitEntity.aX();
                if (arrayListAX.size() > 0) {
                    String str3 = str2 + "Attack: ";
                    boolean z4 = true;
                    Iterator it = arrayListAX.iterator();
                    while (it.hasNext()) {
                        UnitStatistics unitStatistics = (UnitStatistics) it.next();
                        if (!z4) {
                            str3 = str3 + ", ";
                        }
                        z4 = false;
                        String str4 = str3 + Utility.min(unitStatistics.a);
                        if (unitStatistics.d > 1) {
                            str4 = str4 + "x" + unitStatistics.d;
                        }
                        str3 = str4 + "/" + Utility.min(unitStatistics.a()) + "s";
                    }
                    str2 = str3 + str;
                }
            }
            float heavyTankMovementSpeed = unitEntity.getHeavyTankMovementSpeed();
            if (!unitEntity.canAttack()) {
                heavyTankMovementSpeed = 0.0f;
            }
            if (heavyTankMovementSpeed != 0.0f) {
                str2 = str2 + "Range: " + Utility.min(heavyTankMovementSpeed) + str;
            }
            if (z3 && unitEntity.isUnitEnergyCost()) {
                str2 = str2 + "Upgradable" + str;
            }
        }
        if (!z3 && baseUnit.unitCargoType > 0) {
            str2 = str2 + "Kills: " + baseUnit.unitCargoType + str;
        }
        boolean z5 = false;
        if (GameEngine.getInstance().isNetworkGameActive) {
            UnitType unitTypeR = baseUnit.r();
            str2 = ((str2 + "\n") + "--Debug--" + str) + "name: " + unitTypeR.getUnitTypeDescriptionShort() + str;
            if ((unitTypeR instanceof CustomUnitConfig) && (modInfo = ((CustomUnitConfig) unitTypeR).modInfo) != null) {
                str2 = str2 + "(mod: " + Utility.padLeft(modInfo.getDisplayTitle(), 30) + ")" + str;
            }
            if (baseUnit.objectId != 0) {
                str2 = str2 + "id: " + baseUnit.objectId + str;
            }
            if (baseUnit.unitExperience != 0) {
                String str5 = VariableScope.nullOrMissingString;
                for (int i = 0; i < 32; i++) {
                    if (com.corrodinggames.rts.game.units.custom.d.b.a(baseUnit.unitExperience, i)) {
                        if (str5.length() > 0) {
                            str5 = str5 + ",";
                        }
                        str5 = str5 + i;
                    }
                }
                str2 = str2 + "flags: " + str5 + str;
            }
            if (baseUnit.unitLevel != 0) {
                str2 = str2 + "ammo: " + baseUnit.unitLevel + str;
            }
            if (!baseUnit.isUnitParalyzed) {
                str2 = (str2 + "x: " + Utility.min(baseUnit.posX) + str) + "y: " + Utility.min(baseUnit.posY) + str;
            }
            if (baseUnit.velocityX != 0.0f || baseUnit.velocityY != 0.0f) {
                str2 = str2 + "x/y speed: " + Utility.min(baseUnit.velocityX) + ", " + Utility.min(baseUnit.velocityY) + str;
            }
            if (!baseUnit.isUnitParalyzed) {
                str2 = (str2 + "height: " + Utility.min(baseUnit.posZ) + str) + "dir: " + Utility.min(baseUnit.rotationSpeed) + str;
            }
            if (baseUnit.deceleration < 1.0f) {
                str2 = str2 + "built: " + Utility.min(baseUnit.deceleration) + str;
            }
            if (baseUnit instanceof CustomUnit) {
                CustomUnit customUnit2 = (CustomUnit) baseUnit;
                str2 = (str2 + "frame: " + customUnit2.animationFrameIndex + str) + "drawLayer: " + customUnit2.em + str;
                if (customUnit2.getUnitCombatAnimation() != null) {
                    str2 = str2 + "tags: " + customUnit2.getUnitCombatAnimation() + str;
                }
                if (customUnit2.parentEntity != null) {
                    str2 = str2 + "attachedTo: " + customUnit2.parentEntity.getVelocityX() + str;
                }
                if (customUnit2.unitTarget2 != null && !customUnit2.unitTarget2.isDestroyed) {
                    str2 = str2 + "customTarget1: " + customUnit2.unitTarget2.getVelocityX() + str;
                }
                if (customUnit2.unitTarget3 != null && !customUnit2.unitTarget3.isDestroyed) {
                    str2 = str2 + "customTarget2: " + customUnit2.unitTarget3.getVelocityX() + str;
                }
                if (customUnit2.unitFlags2 != -9999) {
                    str2 = str2 + "customTimer: " + Utility.toString(customUnit2.unitFlags2 / 1000.0f) + str;
                }
                if (customUnit2.unitVariables != null && !customUnit2.unitVariables.isEmpty()) {
                    str2 = str2 + "-- memory --: " + str + customUnit2.unitVariables.debugMemory(true, true) + str;
                }
            }
            z5 = true;
        }
        com.corrodinggames.rts.game.units.custom.e.f unitAICombatRange = baseUnit.getUnitAICombatRange();
        if (unitAICombatRange != null && !unitAICombatRange.c()) {
            String strA = unitAICombatRange.a(z2, true, 10, z5, false);
            if (!strA.equals(VariableScope.nullOrMissingString)) {
                str2 = str2 + strA + str;
            }
        }
        return Utility.booleanToString(str2, str);
    }

    void j() {
        Iterator it = this.arrayList.iterator();
        while (it.hasNext()) {
            ((am) it.next()).h = true;
        }
    }

    void k() {
        Iterator it = this.arrayList.iterator();
        while (it.hasNext()) {
            ((am) it.next()).b();
        }
        this.messageText = null;
        this.messageTimer = 0.0f;
    }

    void a(int i, int i2, int i3, String str, String str2, Paint paint, float f) {
        int i4 = (int) (i3 * 2.5d);
        int i5 = (int) (40.0f * this.gameEngine.cameraY);
        int i6 = i + (i3 / 2);
        int i7 = (int) ((i2 - i5) - (35.0f * this.gameEngine.cameraY));
        this.rect.a(i6 - (i4 / 2), i7, i4, i5);
        this.gameUI.a(this.rect.a, this.rect.b, this.rect.c, this.rect.d, VariableScope.nullOrMissingString, Color.a(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_STB_INPUT, 100, 100, 100), this.gameUI.buildingPreviewPaint, false, (UIStyle) null, (UIState) null);
        this.zoomButtonRect.a(this.rect.a, this.rect.b, this.rect.c, this.rect.d);
        this.zoomButtonRect.c = (int) (r0.c * f);
        this.gameEngine.graphicsEngine2.c(this.zoomButtonRect, paint);
        this.gameEngine.graphicsEngine2.a(str, i6, i7 + ((this.gameUI.buildingPreviewPaint.k() + 5.0f) * 1.0f), this.gameUI.buildingPreviewPaint);
        this.gameEngine.graphicsEngine2.a(str2, i6, i7 + ((this.gameUI.buildingPreviewPaint.k() + 5.0f) * 2.0f), this.gameUI.buildingPreviewPaint);
    }

    void a(float f, boolean z) {
        TeamStats teamStats;
        float f2 = this.gameEngine.cameraY * 0.7f;
        if (GameEngine.isAndroidVersion() && f2 < 0.7d) {
            f2 = 0.7f;
        }
        int iM = (int) (this.pauseTexture.m() * f2);
        int i = 4 + (iM / 2);
        int i2 = 4 + (iM / 2);
        if (this.gameEngine.disableUISetting(111)) {
            boolean zClearCurrentAction = false;
            if (!this.gameUI.isDraggingSelection) {
                zClearCurrentAction = this.gameUI.clearCurrentAction();
            }
            if (!zClearCurrentAction) {
                this.gameUI.isDraggingSelection = !this.gameUI.isDraggingSelection;
            }
        }
        if (this.gameUI.isDraggingSelection) {
            this.infoTextTimer += 0.008f * f;
            if (this.infoTextTimer > 1.0f) {
                this.infoTextTimer = 0.0f;
            }
            this.paintHealthBar.c(150 + ((int) (100.0f * Utility.fastSin(this.infoTextTimer * 180.0f))));
        } else {
            this.infoTextTimer = 0.0f;
            this.paintHealthBar.c(80);
        }
        this.unitRect2.a(i, i2, i + iM, i2 + iM);
        this.unitRect2.a(-(iM / 2), -(iM / 2));
        if (z) {
            this.gameEngine.graphicsEngine2.a(this.pauseTexture, this.unitRect2.a, this.unitRect2.b, this.paintHealthBar, 0.0f, f2);
            if (this.gameEngine.settingsEngine.isNewRenderEnabled) {
                this.minimapRect.a(this.unitRect2.d() - 4, this.unitRect2.e() - 4, this.unitRect2.d() + 4, this.unitRect2.e() + 4);
                this.paintMinimap.a(100, 0, 155, 0);
                this.gameEngine.graphicsEngine2.b(this.minimapRect, this.paintMinimap);
            }
        }
        if (GameEngine.isAndroidVersion()) {
            Utility.grow(this.unitRect2, 4.0f);
        }
        if (this.gameUI.isSelectionBoxActive && !this.gameUI.isInputDisabled && this.unitRect2.b((int) this.gameUI.selectionBoxStartX, (int) this.gameUI.selectionBoxStartY)) {
            this.gameUI.isSelectionBoxActive = false;
            this.gameUI.isDraggingSelection = !this.gameUI.isDraggingSelection;
        }
        this.gameUI.a(this.unitRect2);
        if (this.gameEngine.replayEngine.j()) {
            this.paintHealthBar.c(80);
            if (this.gameEngine.replayEngine.v != 1) {
                this.paintHealthBar.c(200);
            }
            int i3 = (int) (this.fastTexture.q * this.gameEngine.cameraY * 1.6f);
            int i4 = (int) (this.gameEngine.cameraShakeX / 2.0f);
            int iK = 7 + ((int) this.gameUI.unitRangePaint.k());
            this.gameEngine.graphicsEngine2.a(Utility.copyStream(this.gameEngine.lastTick / 1000), i4, iK, this.gameUI.unitRangePaint);
            int i5 = iK + (i3 / 2) + 10;
            int i6 = i4 + (i3 / 2) + 5;
            this.unitRect2.a(i6, i5, i6 + i3, i5 + i3);
            this.unitRect2.a((-this.unitRect2.b()) / 2, (-this.unitRect2.c()) / 2);
            if (z) {
                this.gameEngine.graphicsEngine2.a(this.fastTexture, this.unitRect2.a, this.unitRect2.b, this.paintHealthBar, 0.0f, i3 / r0);
            }
            if (this.gameUI.isSelectionBoxActive && !this.gameUI.isInputDisabled && this.unitRect2.b((int) this.gameUI.selectionBoxStartX, (int) this.gameUI.selectionBoxStartY)) {
                this.gameUI.isSelectionBoxActive = false;
                this.gameEngine.replayEngine.b();
            }
            if (this.gameEngine.gameSpeed != 1.0f && z) {
                this.gameEngine.graphicsEngine2.a("x" + this.gameEngine.gameSpeed, this.unitRect2.d() + (i3 / 2), this.unitRect2.e(), this.gameUI.buildingPreviewPaint);
            }
            Texture texture = this.replayPauseTexture;
            int i7 = (int) (texture.q * this.gameEngine.cameraY * 1.6f);
            int i8 = i6 - (i7 + 5);
            this.unitRect2.a(i8, i5, i8 + i7, i5 + i7);
            this.unitRect2.a((-this.unitRect2.b()) / 2, (-this.unitRect2.c()) / 2);
            if (z) {
                this.gameEngine.graphicsEngine2.a(texture, this.unitRect2.a, this.unitRect2.b, this.paintHealthBar, 0.0f, i7 / r0);
            }
            if (this.gameUI.isSelectionBoxActive && !this.gameUI.isInputDisabled && this.unitRect2.b((int) this.gameUI.selectionBoxStartX, (int) this.gameUI.selectionBoxStartY)) {
                this.gameUI.isSelectionBoxActive = false;
                this.gameEngine.replayEngine.a();
            }
            Texture texture2 = this.leaderboardTexture;
            int i9 = (int) ((this.gameEngine.cameraZoom - this.gameEngine.cameraZoomVelocity) - (i7 + 5));
            this.unitRect2.a(i9, i5, i9 + i7, i5 + i7);
            this.unitRect2.a((-this.unitRect2.b()) / 2, (-this.unitRect2.c()) / 2);
            if (z) {
                this.gameEngine.graphicsEngine2.a(texture2, this.unitRect2.a, this.unitRect2.b, this.paintHealthBar, 0.0f, i7 / r0);
            }
            if (this.gameUI.isSelectionBoxActive && !this.gameUI.isInputDisabled && this.unitRect2.b((int) this.gameUI.selectionBoxStartX, (int) this.gameUI.selectionBoxStartY) && (teamStats = this.gameEngine.teamStats) != null) {
                teamStats.nextSort();
            }
        }
        if (this.gameUI.isDraggingSelection) {
            this.gameEngine.cameraEdgeScrollSpeed = false;
            int iIsKeyPressed = this.gameEngine.isKeyPressed(SlickToAndroidKeycodes.AndroidCodes.KEYCODE_BUTTON_3);
            this.zoomButtonRect.a = (int) ((this.gameEngine.cameraShakeX / 2.0f) - (iIsKeyPressed / 2));
            this.zoomButtonRect.c = (int) ((this.gameEngine.cameraShakeX / 2.0f) + (iIsKeyPressed / 2));
            int iIsKeyPressed2 = this.gameEngine.isKeyPressed(34);
            int iIsKeyPressed3 = iIsKeyPressed2 + this.gameEngine.isKeyPressed(15);
            Menu menuO = o();
            int iIsKeyPressed4 = this.gameEngine.isKeyPressed(50) + (iIsKeyPressed3 * (1 + menuO.size()));
            this.zoomButtonRect.b = (int) (this.gameEngine.cameraVelocityY - (iIsKeyPressed4 / 2));
            this.zoomButtonRect.d = (int) (this.gameEngine.cameraVelocityY + (iIsKeyPressed4 / 2));
            if (z) {
                this.gameUI.ninePatchStyle5.c(this.gameEngine.graphicsEngine2, this.zoomButtonRect);
            }
            int iIsKeyPressed5 = this.zoomButtonRect.b + this.gameEngine.isKeyPressed(40);
            int iIsKeyPressed6 = this.gameEngine.isKeyPressed(152);
            int i10 = (int) ((this.gameEngine.cameraShakeX / 2.0f) - (iIsKeyPressed6 / 2));
            int iA = Color.a(140, 100, 100, 100);
            if (this.gameUI.a(i10, iIsKeyPressed5, iIsKeyPressed6, iIsKeyPressed2, Locale.get("menus.ingame.resume", new Object[0]), IconGroup.none, false, iA, this.gameUI.buildingPreviewInvalidPaint, (UIStyle) this.gameUI.ninePatchStyle3)) {
                this.gameUI.isSelectionBoxActive = false;
                this.gameUI.tooltipY = 40.0f;
                this.gameUI.isDraggingSelection = false;
            }
            int i11 = iIsKeyPressed5 + iIsKeyPressed3;
            for (int i12 = 0; i12 < menuO.size(); i12++) {
                MenuItem item = menuO.getItem(i12);
                if (this.gameUI.a(i10, i11, iIsKeyPressed6, iIsKeyPressed2, item.getTitle().toString(), IconGroup.none, false, iA, this.gameUI.buildingPreviewInvalidPaint, (UIStyle) this.gameUI.ninePatchStyle3)) {
                    a(item.getItemId());
                    this.gameUI.isSelectionBoxActive = false;
                    this.gameUI.tooltipY = 40.0f;
                }
                i11 += iIsKeyPressed3;
            }
            this.gameUI.a(this.zoomButtonRect);
        }
    }

    public void l() {
        a(20);
    }

    public void m() {
        a(21);
    }

    public void n() {
        a(16);
    }

    void a(int i) {
        GameView gameView = this.gameEngine.activity;
        if (gameView == null) {
            GameEngine.getScaledValue("selectMenuOption: gameView==null");
            return;
        }
        InGameActivity surfaceHolder = gameView.getSurfaceHolder();
        if (surfaceHolder == null) {
            GameEngine.getScaledValue("selectMenuOption: inGameActivity==null");
        } else {
            surfaceHolder.selectMenuOption(i);
        }
    }

    Menu o() {
        this.vObject.clear();
        GameView gameView = this.gameEngine.activity;
        if (gameView == null) {
            GameEngine.getScaledValue("selectMenuOption: gameView==null");
            return this.vObject;
        }
        InGameActivity surfaceHolder = gameView.getSurfaceHolder();
        if (surfaceHolder == null) {
            GameEngine.getScaledValue("selectMenuOption: inGameActivity==null");
            return this.vObject;
        }
        surfaceHolder.onCreateOptionsMenu(this.vObject);
        return this.vObject;
    }

    void e(float f) {
        String str;
        int i = (int) (this.gameEngine.cameraShakeIntensity - (30.0f * this.gameEngine.cameraY));
        int i2 = (int) ((this.gameEngine.cameraZoom - this.gameEngine.cameraZoomVelocity) + 10.0f);
        int i3 = ((int) (this.gameEngine.cameraZoomVelocity - 20.0f)) / 3;
        int i4 = i3 - 5;
        for (int i5 = 0; i5 < this.arrayList.size(); i5++) {
            am amVar = (am) this.arrayList.get(i5);
            if (amVar.h) {
                amVar.e();
                amVar.h = false;
            }
            amVar.d();
            if (this.gameEngine.settingsEngine.isKeyboardSupportEnabled && i5 < this.gameEngine.aiController.ai.length) {
                if (this.gameEngine.aiController.ak[i5].a()) {
                    amVar.b();
                    amVar.c();
                }
                if (this.gameEngine.aiController.aj[i5].a()) {
                    this.gameUI.clearCurrentAction();
                    amVar.a();
                }
                if (this.gameEngine.aiController.ai[i5].a()) {
                    this.gameUI.clearCurrentAction();
                    this.gameUI.clearSelection();
                    amVar.a();
                }
            }
            if (this.gameEngine.settingsEngine.shouldShowUnitGroups && i5 < 3) {
                if (amVar.a.size() == 0) {
                    if (this.gameUI.isUILoggingEnabled) {
                        str = "Empty";
                    } else {
                        str = "(" + (i5 + 1) + ")";
                    }
                } else {
                    str = VariableScope.nullOrMissingString + amVar.a.size();
                }
                boolean z = false;
                amVar.d = Utility.trim(amVar.d, 0.01f * f);
                amVar.e = Utility.trim(amVar.e, 0.01f * f);
                amVar.f = Utility.trim(amVar.f, 0.01f * f);
                if (this.gameUI.a(i2, i, i4, (int) (31.0f * this.gameEngine.cameraY), str, IconGroup.none, true, Color.a(50, (int) (100.0f + (amVar.f * 100.0f)), (int) (100.0f + (amVar.e * 100.0f)), (int) (100.0f + (amVar.d * 100.0f)))) && this.gameUI.currentAction == null && !this.gameUI.isInputDisabled) {
                    z = true;
                    amVar.b += f;
                    this.gameUI.resetMouseState();
                    float f2 = 1.0f;
                    this.paintUnitInfo.a();
                    this.paintUnitInfo.b(Color.a(120, 200, 0, 0));
                    if (amVar.b < 50.0f) {
                        f2 = amVar.b / 50.0f;
                        this.paintUnitInfo.b(Color.a((int) (150.0f + (f2 * 40.0f)), 0, 200, 0));
                        a(i2, i, i4, "Select Group", "(Hold for more..)", this.paintUnitInfo, f2);
                    } else if (amVar.b < 100.0f) {
                        f2 = (amVar.b - 50.0f) / 50.0f;
                        this.paintUnitInfo.b(Color.a((int) (150.0f + (f2 * 40.0f)), 200, 0, 0));
                        a(i2, i, i4, "Add to Group", "(Hold for more..)", this.paintUnitInfo, f2);
                    } else {
                        a(i2, i, i4, "Replace Group", VariableScope.nullOrMissingString, this.paintUnitInfo, 0.0f);
                    }
                    int i6 = (int) (31.0f * this.gameEngine.cameraY);
                    this.zoomButtonRect.a(i2, (int) ((i + i6) - (i6 * f2)), i2 + i4, i + i6);
                    this.gameEngine.graphicsEngine2.b(this.zoomButtonRect, this.paintUnitInfo);
                }
                if (!z) {
                    if (amVar.b != 0.0f && !this.gameUI.isMousePressed) {
                        if (amVar.b > 100.0f) {
                            amVar.b();
                            amVar.c();
                            amVar.f = 1.0f;
                        } else if (amVar.b > 50.0f) {
                            amVar.c();
                            this.gameUI.clearCurrentAction();
                            this.gameUI.clearSelection();
                            amVar.a();
                            amVar.e = 1.0f;
                        } else if (amVar.a.size() != 0) {
                            this.gameUI.clearCurrentAction();
                            this.gameUI.clearSelection();
                            amVar.a();
                            amVar.d = 1.0f;
                        } else {
                            amVar.b();
                            amVar.c();
                            amVar.e = 1.0f;
                        }
                    }
                    if (!z) {
                        amVar.b = 0.0f;
                    }
                }
                i2 += i3;
            }
        }
    }

    @Override // com.corrodinggames.rts.gameFramework.Serializable
    /* renamed from: a */
    public void writeToOutputStream(GameOutputStream gameOutputStream) {
        gameOutputStream.writeInt(this.arrayList.size());
        Iterator it = this.arrayList.iterator();
        while (it.hasNext()) {
            ((am) it.next()).writeToOutputStream(gameOutputStream);
        }
        gameOutputStream.writeByte(0);
    }

    public void a(GameInputStream gameInputStream, boolean z) {
        if (!z) {
            this.arrayList.clear();
        }
        int i = gameInputStream.readInt();
        int i2 = 0;
        while (i2 < i) {
            am amVar = new am(this, i2 < 3);
            amVar.a(gameInputStream);
            if (!z) {
                this.arrayList.add(amVar);
            }
            i2++;
        }
        gameInputStream.readByte();
    }
}
