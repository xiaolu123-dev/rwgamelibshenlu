package com.corrodinggames.rts.game.units.custom;

import android.graphics.Color;
import android.graphics.PointF;
import com.corrodinggames.rts.game.Projectile;
import com.corrodinggames.rts.game.ProjectileTemplate;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.GameObject;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.m.Texture;
import com.corrodinggames.rts.gameFramework.utility.IniFile;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/custom/bh.class */
public class bh extends ProjectileTemplate {

    /* renamed from: bh */
    public String projectileName;

    /* renamed from: bi */
    public int projectileId;

    /* renamed from: bj */
    public CustomUnitConfig customUnitConfig;

    public static void a(bh bhVar, CustomUnitConfig customUnitConfig, IniFile iniFile, String str) {
        Integer numB = iniFile.b(str, "directDamage", (Integer) null);
        Integer numB2 = iniFile.b(str, "areaDamage", (Integer) null);
        if (numB == null && numB2 == null) {
            throw new RuntimeException("[" + str + "]: directDamage or areaDamage must be set");
        }
        bhVar.s = iniFile.getBoolean(str, "targetGround", Boolean.valueOf(bhVar.s)).booleanValue();
        bhVar.t = iniFile.getBoolean(str, "targetGround_includeTargetHeight", Boolean.valueOf(bhVar.t)).booleanValue();
        Integer numB3 = iniFile.b(str, "areaRadius", (Integer) null);
        if (numB3 != null) {
            bhVar.i = numB3.intValue();
        }
        bhVar.b = iniFile.b(str, "directDamage", Integer.valueOf(bhVar.b)).intValue();
        bhVar.c = iniFile.b(str, "areaDamage", Integer.valueOf(bhVar.c)).intValue();
        bhVar.d = iniFile.getBoolean(str, "interceptProjectile_removeTargetLifeOnly", Boolean.valueOf(bhVar.d)).booleanValue();
        bhVar.g = iniFile.getBoolean(str, "areaDamageNoFalloff", Boolean.valueOf(bhVar.g)).booleanValue();
        bhVar.j = iniFile.getFloat(str, "areaIgnoreUnitsCloserThan", Float.valueOf(bhVar.j)).floatValue();
        bhVar.h = iniFile.getBoolean(str, "areaRadiusFromEdge", Boolean.valueOf(bhVar.h)).booleanValue();
        if ("only-ignoreEnemy".equalsIgnoreCase(iniFile.getString(str, "friendlyFire", (String) null))) {
            bhVar.l = true;
        } else {
            Boolean bool = iniFile.getBoolean(str, "friendlyFire", (Boolean) null);
            if (bool != null) {
                bhVar.l = false;
                bhVar.k = bool.booleanValue();
            }
        }
        bhVar.m = iniFile.getBoolean(str, "areaHitAirAndLandAtSameTime", Boolean.valueOf(bhVar.m)).booleanValue();
        bhVar.n = iniFile.getBoolean(str, "areaHitUnderwaterAlways", Boolean.valueOf(bhVar.n)).booleanValue();
        bhVar.o = iniFile.getFloat(str, "deflectionPower", Float.valueOf(bhVar.o)).floatValue();
        bhVar.p = iniFile.getBoolean(str, "nukeWeapon", Boolean.valueOf(bhVar.p)).booleanValue();
        bhVar.q = iniFile.getBoolean(str, "shouldRevealFog", Boolean.valueOf(bhVar.q)).booleanValue();
        bhVar.r = iniFile.getBoolean(str, "alwaysVisibleInFog", Boolean.valueOf(bhVar.r)).booleanValue();
        bhVar.v = iniFile.h(str, "life").floatValue();
        bhVar.u = iniFile.b(str, "delayedStartTimer", Float.valueOf(0.0f)).floatValue();
        bhVar.w = iniFile.getFloat(str, "speed", Float.valueOf(bhVar.w)).floatValue();
        bhVar.x = iniFile.getShort(str, "frame", Short.valueOf(bhVar.x)).shortValue();
        bhVar.y = iniFile.getShort(str, "drawType", Short.valueOf(bhVar.y)).shortValue();
        bhVar.z = iniFile.getShort(str, "shadowFrame", Short.valueOf(bhVar.z)).shortValue();
        Texture textureA = customUnitConfig.a(iniFile, str, "image");
        if (textureA != null) {
            bhVar.B = textureA;
        }
        Texture textureA2 = customUnitConfig.a(iniFile, str, "shadowImage");
        if (textureA2 != null) {
            bhVar.C = textureA2;
        }
        bhVar.ad = iniFile.getFloat(str, "beamImageOffsetRate", Float.valueOf(bhVar.ad)).floatValue();
        Texture textureA3 = customUnitConfig.a(iniFile, str, "beamImage");
        if (textureA3 != null) {
            bhVar.Y = textureA3;
            bhVar.X = true;
            if (textureA3.q < 20 && !GameEngine.isDebugVersion()) {
                throw new RuntimeException("beamImage height must currently be 20 pixels or greater (performance when tiling)");
            }
        }
        Texture textureA4 = customUnitConfig.a(iniFile, str, "beamImageStart");
        if (textureA4 != null) {
            bhVar.Z = textureA4;
            if (textureA3 == null) {
                throw new RuntimeException("beamImageStart requires beamImage to be set");
            }
        }
        bhVar.aa = iniFile.getBoolean(str, "beamImageStartRotated", (Boolean) false).booleanValue();
        Texture textureA5 = customUnitConfig.a(iniFile, str, "beamImageEnd");
        if (textureA5 != null) {
            bhVar.ab = textureA5;
            if (textureA3 == null) {
                throw new RuntimeException("beamImageEnd requires beamImage to be set");
            }
        }
        bhVar.ac = iniFile.getBoolean(str, "beamImageEndRotated", (Boolean) false).booleanValue();
        bhVar.A = iniFile.getBoolean(str, "invisible", Boolean.valueOf(bhVar.A)).booleanValue();
        bhVar.D = iniFile.getFloat(str, "initialUnguidedSpeedHeight", Float.valueOf(bhVar.D)).floatValue();
        bhVar.E = iniFile.getFloat(str, "initialUnguidedSpeedX", Float.valueOf(bhVar.E)).floatValue();
        bhVar.F = iniFile.getFloat(str, "initialUnguidedSpeedY", Float.valueOf(bhVar.F)).floatValue();
        bhVar.G = iniFile.getFloat(str, "gravity", Float.valueOf(bhVar.G)).floatValue();
        bhVar.H = iniFile.getFloat(str, "trueGravity", Float.valueOf(bhVar.H)).floatValue();
        bhVar.I = iniFile.getBoolean(str, "instant", Boolean.valueOf(bhVar.I)).booleanValue();
        bhVar.L = iniFile.getBoolean(str, "instantReuseLast", Boolean.valueOf(bhVar.L)).booleanValue();
        bhVar.M = iniFile.getBoolean(str, "instantReuseLast_alsoChangeTurretAim", Boolean.valueOf(bhVar.M)).booleanValue();
        if (bhVar.M) {
            if (!bhVar.L) {
                throw new RuntimeException("[" + str + "]instantReuseLast_alsoChangeTurretAim also requires instantReuseLast");
            }
            customUnitConfig.canBeBuiltByOrTagsOrLogicAndTagsAndLogicOrTagsAndLogicOrTags = true;
        }
        bhVar.N = iniFile.getBoolean(str, "instantReuseLast_keepAreaDamageList", Boolean.valueOf(bhVar.N)).booleanValue();
        bhVar.T = iniFile.getBoolean(str, "moveWithParent", Boolean.valueOf(bhVar.T)).booleanValue();
        bhVar.J = iniFile.getBoolean(str, "disableLeadTargeting", Boolean.valueOf(bhVar.J)).booleanValue();
        bhVar.K = iniFile.getFloat(str, "leadTargetingSpeedCalculation", Float.valueOf(bhVar.K)).floatValue();
        bhVar.ae = iniFile.getBoolean(str, "ballistic", Boolean.valueOf(bhVar.ae)).booleanValue();
        String string = iniFile.getString(str, "trailEffect", (String) null);
        if (string != null) {
            if (string.equalsIgnoreCase("true")) {
                bhVar.af = true;
            } else if (string.equalsIgnoreCase("false")) {
                bhVar.af = false;
            } else {
                bhVar.af = false;
                bhVar.ah = customUnitConfig.a(string, (CustomUnitSpawnList) null);
            }
        }
        String string2 = iniFile.getString(str, "effectOnCreate", (String) null);
        if (string2 != null) {
            bhVar.ai = customUnitConfig.a(string2, (CustomUnitSpawnList) null);
        }
        bhVar.ag = iniFile.getFloat(str, "trailEffectRate", Float.valueOf(bhVar.ag)).floatValue();
        if (bhVar.af) {
            bhVar.ao = -1118720;
        }
        bhVar.am = iniFile.getFloat(str, "wobbleAmplitude", Float.valueOf(bhVar.am)).floatValue();
        bhVar.an = iniFile.b(str, "wobbleFrequency", Float.valueOf(bhVar.an)).floatValue();
        if (bhVar.an <= 0.0f) {
            throw new RuntimeException("wobbleFrequency must be greater than 0");
        }
        bhVar.ak = bi.a(customUnitConfig, iniFile, str, "spawnProjectilesOnEndOfLife", (bi) null);
        bhVar.aj = bi.a(customUnitConfig, iniFile, str, "spawnProjectilesOnExplode", (bi) null);
        bhVar.al = bi.a(customUnitConfig, iniFile, str, "spawnProjectilesOnCreate", (bi) null);
        bhVar.ao = iniFile.getInt(str, "lightColor", Integer.valueOf(bhVar.ao)).intValue();
        bhVar.ap = iniFile.getFloat(str, "lightSize", Float.valueOf(bhVar.ap)).floatValue();
        bhVar.aq = iniFile.getBoolean(str, "lightCastOnGround", Boolean.valueOf(bhVar.aq)).booleanValue();
        bhVar.ar = iniFile.getBoolean(str, "largeHitEffect", Boolean.valueOf(bhVar.ar)).booleanValue();
        bhVar.O = iniFile.getFloat(str, "turnSpeed", Float.valueOf(bhVar.O)).floatValue();
        bhVar.P = iniFile.getFloat(str, "turnSpeedWhenNear", Float.valueOf(bhVar.P)).floatValue();
        bhVar.Q = iniFile.getFloat(str, "sweepSpeed", Float.valueOf(bhVar.Q)).floatValue();
        bhVar.R = iniFile.getFloat(str, "sweepOffset", Float.valueOf(bhVar.R)).floatValue();
        bhVar.S = iniFile.getFloat(str, "sweepOffsetFromTargetRadius", Float.valueOf(bhVar.S)).floatValue();
        bhVar.U = iniFile.getBoolean(str, "drawUnderUnits", Boolean.valueOf(bhVar.U)).booleanValue();
        bhVar.V = iniFile.getBoolean(str, "lightingEffect", Boolean.valueOf(bhVar.V)).booleanValue();
        bhVar.W = iniFile.getBoolean(str, "laserEffect", Boolean.valueOf(bhVar.W)).booleanValue();
        if (bhVar.W && bhVar.Y == null) {
            bhVar.aE = Color.a(80, 255, 0, 0);
        }
        if (bhVar.V && bhVar.s) {
            throw new RuntimeException("lightingEffect must be targeted, cannot be targetGround");
        }
        if (bhVar.W && bhVar.s) {
            throw new RuntimeException("laserEffect must be targeted, cannot be targetGround");
        }
        bhVar.as = iniFile.getFloat(str, "ballistic_delaymove_height", Float.valueOf(bhVar.as)).floatValue();
        bhVar.at = iniFile.getFloat(str, "ballistic_height", Float.valueOf(bhVar.at)).floatValue();
        bhVar.au = iniFile.getFloat(str, "targetSpeed", Float.valueOf(bhVar.au)).floatValue();
        bhVar.av = iniFile.getFloat(str, "targetSpeedAcceleration", Float.valueOf(bhVar.av)).floatValue();
        bhVar.aw = iniFile.getBoolean(str, "autoTargetingOnDeadTarget", Boolean.valueOf(bhVar.aw)).booleanValue();
        bhVar.ax = iniFile.getFloat(str, "autoTargetingOnDeadTargetRange", Float.valueOf(bhVar.ax)).floatValue();
        bhVar.ay = iniFile.getFloat(str, "autoTargetingOnDeadTargetLead", Float.valueOf(bhVar.ay)).floatValue();
        bhVar.az = iniFile.getBoolean(str, "retargetingInFlight", Boolean.valueOf(bhVar.az)).booleanValue();
        bhVar.aA = iniFile.getFloat(str, "retargetingInFlightSearchDelay", Float.valueOf(bhVar.aA)).floatValue();
        bhVar.aB = iniFile.getFloat(str, "retargetingInFlightSearchRange", Float.valueOf(bhVar.aB)).floatValue();
        bhVar.aC = iniFile.getFloat(str, "retargetingInFlightSearchLead", Float.valueOf(bhVar.aC)).floatValue();
        bhVar.aD = iniFile.getAnimationSet(customUnitConfig, str, "retargetingInFlightSearchOnlyTags", (AnimationSet) null);
        if (bhVar.ax > 1500.0f) {
            throw new RuntimeException("for performance autoTargetingOnDeadTargetRange cannot be >1500");
        }
        if (bhVar.aB > 1500.0f) {
            throw new RuntimeException("for performance retargetingInFlightSearchRange cannot be >1500");
        }
        bhVar.aE = iniFile.getInt(str, "color", Integer.valueOf(bhVar.aE)).intValue();
        bhVar.aG = iniFile.getFloat(str, "teamColorRatio", Float.valueOf(bhVar.aG)).floatValue();
        if (bhVar.aG < 0.0f || bhVar.aG > 1.0f) {
            throw new RuntimeException("teamColorRatio should be between 0-1 got:" + bhVar.aG);
        }
        bhVar.aH = iniFile.getFloat(str, "teamColorRatio_sourceRatio", Float.valueOf(1.0f - bhVar.aG)).floatValue();
        if (bhVar.aH < 0.0f || bhVar.aH > 1.0f) {
            throw new RuntimeException("teamColorRatio_sourceRatio should be between 0-1 got:" + bhVar.aH);
        }
        if (bhVar.aG == 0.0f && bhVar.aH != 1.0f) {
            throw new RuntimeException("teamColorRatio_sourceRatio requires teamColorRatio");
        }
        bhVar.aF = iniFile.getFloat(str, "drawSize", Float.valueOf(bhVar.aF)).floatValue();
        bhVar.aI = iniFile.getBoolean(str, "flameWeapon", Boolean.valueOf(bhVar.aI)).booleanValue();
        bhVar.aJ = iniFile.getBoolean(str, "hitSound", Boolean.valueOf(bhVar.aJ)).booleanValue();
        bhVar.aL = iniFile.getFloat(str, "targetGroundHeightOffset", Float.valueOf(bhVar.aL)).floatValue();
        bhVar.aK = iniFile.getFloat(str, "targetGroundSpread", Float.valueOf(bhVar.aK)).floatValue();
        bhVar.aM = iniFile.getFloat(str, "speedSpread", Float.valueOf(bhVar.aM)).floatValue();
        bhVar.aO = iniFile.getBoolean(str, "explodeOnEndOfLife", Boolean.valueOf(bhVar.aO)).booleanValue();
        bhVar.aN = iniFile.getBoolean(str, "ignoreParentShootDamageMultiplier", Boolean.valueOf(bhVar.aN)).booleanValue();
        bhVar.aP = iniFile.getFloat(str, "pushForce", Float.valueOf(bhVar.aP)).floatValue();
        bhVar.aQ = iniFile.getFloat(str, "pushVelocity", Float.valueOf(bhVar.aQ)).floatValue();
        bhVar.aR = iniFile.getFloat(str, "buildingDamageMultiplier", Float.valueOf(bhVar.aR)).floatValue();
        bhVar.aS = iniFile.getFloat(str, "shieldDamageMultiplier", Float.valueOf(bhVar.aS)).floatValue();
        bhVar.aT = iniFile.getFloat(str, "shieldDefectionMultiplier", Float.valueOf(bhVar.aT)).floatValue();
        bhVar.aU = iniFile.getFloat(str, "hullDamageMultiplier", Float.valueOf(bhVar.aU)).floatValue();
        bhVar.aV = iniFile.getFloat(str, "armourIgnoreAmount", Float.valueOf(bhVar.aV)).floatValue();
        bhVar.aW = iniFile.getFloat(str, "areaExpandTime", Float.valueOf(bhVar.aW)).floatValue();
        String string3 = iniFile.getString(str, "explodeEffect", (String) null);
        if (string3 != null) {
            bhVar.aX = customUnitConfig.a(string3, (CustomUnitSpawnList) null);
        }
        String string4 = iniFile.getString(str, "explodeEffectOnShield", (String) null);
        if (string4 != null) {
            bhVar.aY = customUnitConfig.a(string4, (CustomUnitSpawnList) null);
        }
        UnitSpawner unitSpawnerA = UnitSpawner.a(customUnitConfig, iniFile, str, "spawnUnit");
        if (unitSpawnerA != null && !unitSpawnerA.b()) {
            bhVar.aZ = unitSpawnerA;
        }
        bhVar.ba = iniFile.b(str, "unloadUpToXUnitsFromSource", Integer.valueOf(bhVar.ba)).intValue();
        bhVar.bb = iniFile.getBoolean(str, "teleportSource", Boolean.valueOf(bhVar.bb)).booleanValue();
        bhVar.bc = iniFile.getBoolean(str, "convertHitToSourceTeam", Boolean.valueOf(bhVar.bc)).booleanValue();
        bhVar.bd = AnimationTag.a(iniFile.getString(str, "tags", (String) null));
        com.corrodinggames.rts.gameFramework.utility.m mVarK = iniFile.k(str, "mutator");
        com.corrodinggames.rts.gameFramework.utility.m mVar = new com.corrodinggames.rts.gameFramework.utility.m();
        Iterator it = mVarK.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = ((String) it.next()).split("_");
            if (strArrSplit.length > 1) {
                String str2 = strArrSplit[0];
                String str3 = str2 + "_";
                if (!mVar.contains(str3) && str2.length() > "mutator".length()) {
                    mVar.add(str3);
                }
            }
        }
        Iterator it2 = mVar.iterator();
        while (it2.hasNext()) {
            String str4 = (String) it2.next();
            com.corrodinggames.rts.game.h hVar = new com.corrodinggames.rts.game.h();
            hVar.a = AnimationTag.a(iniFile.getString(str, str4 + "ifUnitWithTags", (String) null));
            hVar.b = AnimationTag.a(iniFile.getString(str, str4 + "ifUnitWithoutTags", (String) null));
            if (hVar.a == null && hVar.b == null) {
                throw new RuntimeException("[" + str + "]" + str4 + " requires: unitWithTags and/or unitWithoutTags");
            }
            hVar.c = iniFile.getFloat(str, str4 + "directDamageMultiplier", Float.valueOf(1.0f)).floatValue();
            hVar.d = iniFile.getFloat(str, str4 + "areaDamageMultiplier", Float.valueOf(1.0f)).floatValue();
            com.corrodinggames.rts.game.units.custom.d.b bVarA = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str4 + "addResourcesDirectHit", true);
            if (bVarA != null && bVarA.d()) {
                hVar.e = bVarA;
                if (bhVar.s) {
                    throw new RuntimeException("[" + str + "]" + str4 + "addResourcesDirectHit doesn't work with targetGround, as it will never get direct hits (use addResourcesAreaHit)");
                }
            }
            com.corrodinggames.rts.game.units.custom.d.b bVarA2 = com.corrodinggames.rts.game.units.custom.d.b.a(customUnitConfig, iniFile, str, str4 + "addResourcesAreaHit", true);
            if (bVarA2 != null && bVarA2.d()) {
                hVar.f = bVarA2;
                if (numB3 == null) {
                    throw new RuntimeException("[" + str + "]" + str4 + "addResourcesAreaHit requires areaRadius to be set");
                }
            }
            String string5 = iniFile.getString(str, str4 + "changedExplodeEffect", (String) null);
            if (string5 != null) {
                hVar.g = customUnitConfig.a(string5, (CustomUnitSpawnList) null);
                if (hVar.g != null && !hVar.g.a()) {
                    hVar.g = null;
                }
            }
            boolean z = false;
            boolean z2 = false;
            if (!Utility.isLessThan(hVar.c, 1.0f)) {
                z = true;
            }
            if (!Utility.isLessThan(hVar.d, 1.0f) && bhVar.c != 0 && bhVar.i > 0) {
                z2 = true;
            }
            if (hVar.e != null) {
                z = true;
            }
            if (hVar.f != null) {
                z2 = true;
            }
            if (z) {
                if (bhVar.be == null) {
                    bhVar.be = new com.corrodinggames.rts.gameFramework.utility.m();
                }
                bhVar.be.add(hVar);
            }
            if (z2) {
                if (bhVar.bf == null) {
                    bhVar.bf = new com.corrodinggames.rts.gameFramework.utility.m();
                }
                bhVar.e = true;
                bhVar.bf.add(hVar);
            }
            if (hVar.g != null) {
                if (bhVar.bg == null) {
                    bhVar.bg = new com.corrodinggames.rts.gameFramework.utility.m();
                }
                bhVar.bg.add(hVar);
            }
        }
        if (bhVar.c != 0 && bhVar.i > 0) {
            bhVar.e = true;
        }
        if ((bhVar.aP != 0.0f || bhVar.aQ != 0.0f) && bhVar.i > 0) {
            bhVar.e = true;
        }
        bhVar.f = !bhVar.e;
        customUnitConfig.f65fT.add(bhVar);
    }

    public static void a(bh bhVar, GameOutputStream gameOutputStream) throws IOException {
        gameOutputStream.writeUnitTypeId(bhVar.customUnitConfig);
        gameOutputStream.writeStringUTF(bhVar.projectileName);
    }

    public static ProjectileTemplate b(GameInputStream gameInputStream) throws IOException {
        UnitType unitTypeQ = gameInputStream.q();
        String utf = gameInputStream.readUTF();
        if (unitTypeQ == null) {
            return null;
        }
        if (!(unitTypeQ instanceof CustomUnitConfig)) {
            GameEngine.getScaledValue("ProjectileTemplate:readInLinkCustom: Got non CustomUnitMetadata object of:" + unitTypeQ.getUnitTypeDescriptionShort() + " loading real_meta");
            return null;
        }
        bh bhVarF = ((CustomUnitConfig) unitTypeQ).f(utf);
        if (bhVarF == null) {
            GameEngine.getScaledValue("ProjectileTemplate:readInLinkCustom: Could not find projectile with name:" + utf);
            return null;
        }
        return bhVarF;
    }

    public void a(BaseUnit baseUnit, Projectile projectile, BaseUnit baseUnit2, float f, float f2, float f3) {
        if (baseUnit2 == null) {
            projectile.aC = true;
            projectile.n = f;
            projectile.o = f2;
            if (this.aK != 0.0f) {
                projectile.n += Utility.getDeterministicRandomInt((GameObject) baseUnit, (int) ((-this.aK) * 100.0f), (int) (this.aK * 100.0f), 2) / 100.0f;
                baseUnit.unitFlags4 = (int) (baseUnit.unitFlags4 + projectile.n);
                projectile.o += Utility.getDeterministicRandomInt((GameObject) baseUnit, (int) ((-this.aK) * 100.0f), (int) (this.aK * 100.0f), 3) / 100.0f;
                baseUnit.unitFlags4 = (int) (baseUnit.unitFlags4 + projectile.o);
            }
            projectile.p = 0.0f;
            projectile.p += this.aL;
            return;
        }
        if (projectile.m) {
            projectile.aC = true;
            if (!this.J) {
                float f4 = projectile.t;
                if (this.au != -1.0f) {
                    f4 = this.au;
                }
                if (this.K >= 0.0f) {
                    f4 = this.K;
                }
                PointF pointFA = baseUnit2.a(projectile.posX, projectile.posY, f4, projectile.h, f3);
                projectile.n = pointFA.a;
                projectile.o = pointFA.b;
            } else {
                projectile.n = baseUnit2.posX;
                projectile.o = baseUnit2.posY;
            }
            if (this.t) {
                projectile.p = baseUnit2.posZ;
            } else {
                projectile.p = 0.0f;
            }
            projectile.p += this.aL;
            if (this.aK != 0.0f) {
                projectile.n += Utility.getDeterministicRandomInt((GameObject) baseUnit, (int) ((-this.aK) * 100.0f), (int) (this.aK * 100.0f), 2) / 100.0f;
                projectile.o += Utility.getDeterministicRandomInt((GameObject) baseUnit, (int) ((-this.aK) * 100.0f), (int) (this.aK * 100.0f), 7) / 100.0f;
                return;
            }
            return;
        }
        projectile.l = baseUnit2;
    }
}
