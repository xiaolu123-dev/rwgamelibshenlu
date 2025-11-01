package com.corrodinggames.rts.game.units;

import com.corrodinggames.rts.game.units.a.SelectUnitTypeAction;
import com.corrodinggames.rts.game.units.custom.AnimationSet;
import com.corrodinggames.rts.game.units.custom.be;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.game.units.as */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/as.class */
public interface UnitType {
    boolean C();

    /* renamed from: w */
    boolean isGlobalUnit();

    /* renamed from: a */
    BaseUnit createUnitInstance();

    /* renamed from: d */
    SelectUnitTypeAction getUnitTypeDescription();

    /* renamed from: c */
    int canBeBuilt();

    /* renamed from: b */
    int getUnitPropertyWithInt(int i);

    /* renamed from: u */
    com.corrodinggames.rts.game.units.custom.d.b getUnitTypeIcon();

    /* renamed from: d */
    com.corrodinggames.rts.game.units.custom.d.b getUnitTypeDescription(int i);

    /* renamed from: B */
    com.corrodinggames.rts.game.units.custom.d.b loadResources();

    /* renamed from: z */
    Texture getUnitIconTexture();

    /* renamed from: y */
    boolean isExperimental();

    float D();

    /* renamed from: g */
    int getBuildPoints();

    /* renamed from: j */
    boolean isBuilding();

    /* renamed from: l */
    boolean isFlying();

    /* renamed from: k */
    boolean isMobile();

    /* renamed from: m */
    boolean hasTransport();

    /* renamed from: n */
    boolean isUnselectable();

    /* renamed from: o */
    UnitMovementType getUnitMovementType();

    /* renamed from: p */
    boolean isLocked();

    /* renamed from: q */
    be getCustomUnitMetadata();

    /* renamed from: e */
    String getUnitName();

    /* renamed from: f */
    String getUnitDescription();

    /* renamed from: i */
    String getUnitTypeDescriptionShort();

    /* renamed from: h */
    void onUnitCreated();

    /* renamed from: a */
    ArrayList getUnitsByCount(int i);

    /* renamed from: v */
    String getUnitTypeDescriptionString();

    /* renamed from: x */
    AnimationSet getUnitCustomData();

    /* renamed from: a */
    int getUnitProperty(BaseUnit baseUnit);
}
