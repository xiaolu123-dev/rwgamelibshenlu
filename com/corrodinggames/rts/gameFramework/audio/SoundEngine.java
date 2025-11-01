package com.corrodinggames.rts.gameFramework.audio;

import android.content.Context;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.gameFramework.AssetType;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.utility.AssetInputStream;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.gameFramework.a.e */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/a/e.class */
public class SoundEngine {

    /* renamed from: a */
    ArrayList playingSounds = new ArrayList();

    /* renamed from: b */
    public boolean soundDisabled;

    /* renamed from: c */
    public static SoundFactory soundFactory = new AndroidSoundFactory();

    /* renamed from: d */
    public static Sound attack2Sound;

    /* renamed from: e */
    public static Sound attackSound;

    /* renamed from: f */
    public static Sound moveSound;

    /* renamed from: g */
    public static Sound clickSound;

    /* renamed from: h */
    public static Sound clickAddSound;

    /* renamed from: i */
    public static Sound clickRemoveSound;

    /* renamed from: j */
    public static Sound warningSound;

    /* renamed from: k */
    public static Sound messageSound;

    /* renamed from: l */
    public static Sound interfaceErrorSound;

    /* renamed from: m */
    public static Sound missileFireSound;

    /* renamed from: n */
    public static Sound missileHitSound;

    /* renamed from: o */
    public static Sound unitExplodeSound;

    /* renamed from: p */
    public static Sound buildingExplodeSound;

    /* renamed from: q */
    public static Sound tankFiringSound;

    /* renamed from: r */
    public static Sound cannonFiringSound;

    /* renamed from: s */
    public static Sound gunFireSound;

    /* renamed from: t */
    public static Sound gunFire3Sound;

    /* renamed from: u */
    public static Sound gunFire4Sound;

    /* renamed from: v */
    public static Sound largeGunFire1Sound;

    /* renamed from: w */
    public static Sound largeGunFire2Sound;

    /* renamed from: x */
    public static Sound lightingBurstSound;

    /* renamed from: y */
    public static Sound plasmaFireSound;

    /* renamed from: z */
    public static Sound plasmaFire2Sound;

    /* renamed from: A */
    public static Sound bugDieSound;

    /* renamed from: B */
    public static Sound bugAttackSound;

    /* renamed from: C */
    public static Sound nukeExplodeSound;

    /* renamed from: D */
    public static Sound nukeLaunchSound;

    /* renamed from: E */
    public static Sound laserDeflectSound;

    /* renamed from: F */
    public static Sound laserDeflect2Sound;

    /* renamed from: a */
    public boolean trackSound(Sound sound, float f) {
        if (this.playingSounds.contains(sound)) {
            return false;
        }
        this.playingSounds.add(sound);
        return true;
    }

    /* renamed from: a */
    public boolean isSoundEnabled() {
        GameEngine gameEngine = GameEngine.getInstance();
        return isVolumeEnabled(gameEngine.settingsEngine.masterVolume * gameEngine.settingsEngine.gameVolume);
    }

    /* renamed from: a */
    public boolean isVolumeEnabled(float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        if (f < 0.01f || this.soundDisabled) {
            return false;
        }
        return gameEngine.settingsEngine.enableSounds;
    }

    /* renamed from: b */
    public static void noop() {
    }

    /* renamed from: a */
    public void loadSounds(Context context) {
        soundFactory.setContext(context);
        attackSound = soundFactory.createSound(R.raw.attack);
        attackSound.d = 0.2f;
        attack2Sound = soundFactory.createSound(R.raw.attack2);
        moveSound = soundFactory.createSound(R.raw.move);
        clickSound = soundFactory.createSound(R.raw.click);
        clickAddSound = soundFactory.createSound(R.raw.click_add);
        clickRemoveSound = soundFactory.createSound(R.raw.click_remove);
        warningSound = soundFactory.createSound(R.raw.warning);
        messageSound = soundFactory.createSound(R.raw.message);
        missileFireSound = soundFactory.createSound(R.raw.missile_fire);
        missileHitSound = soundFactory.createSound(R.raw.missile_hit);
        unitExplodeSound = soundFactory.createSound(R.raw.unit_explode);
        buildingExplodeSound = soundFactory.createSound(R.raw.buiding_explode);
        tankFiringSound = soundFactory.createSound(R.raw.tank_firing);
        cannonFiringSound = soundFactory.createSound(R.raw.cannon_firing);
        gunFireSound = soundFactory.createSound(R.raw.gun_fire);
        lightingBurstSound = soundFactory.createSound(R.raw.lighting_burst);
        plasmaFireSound = soundFactory.createSound(R.raw.plasma_fire);
        plasmaFire2Sound = soundFactory.createSound(R.raw.plasma_fire2);
        gunFire3Sound = soundFactory.createSound(R.raw.firing3);
        gunFire4Sound = soundFactory.createSound(R.raw.firing4);
        largeGunFire1Sound = soundFactory.createSound(R.raw.large_gun_fire1);
        largeGunFire2Sound = soundFactory.createSound(R.raw.large_gun_fire2);
        bugDieSound = soundFactory.createSound(R.raw.bug_die);
        bugAttackSound = soundFactory.createSound(R.raw.bug_attack);
        interfaceErrorSound = soundFactory.createSound(R.raw.interface_error);
        nukeExplodeSound = soundFactory.createSound(R.raw.nuke_explode);
        nukeLaunchSound = soundFactory.createSound(R.raw.nuke_launch);
        laserDeflectSound = soundFactory.createSound(R.raw.laser_deflect);
        laserDeflect2Sound = soundFactory.createSound(R.raw.laser_deflect2);
        soundFactory.startThread();
    }

    /* renamed from: a */
    public Sound getSound(String str) {
        Sound sound = (Sound) soundFactory.h.get(str);
        if (sound == null) {
            throw new RuntimeException("Could not find sound:" + str);
        }
        return sound;
    }

    /* renamed from: b */
    public void playInterfaceSound(Sound sound, float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        float f2 = f * gameEngine.settingsEngine.masterVolume * gameEngine.settingsEngine.interfaceVolume * sound.d;
        if (!isVolumeEnabled(f2) || f2 < 0.01d || !trackSound(sound, f2)) {
            return;
        }
        if (gameEngine.gameStarted) {
            f2 /= 20.0f;
        }
        sound.play(f2, f2, 1, 0, 1.0f);
    }

    /* renamed from: c */
    public void playGameSound(Sound sound, float f) {
        GameEngine gameEngine = GameEngine.getInstance();
        float f2 = f * gameEngine.settingsEngine.masterVolume * gameEngine.settingsEngine.gameVolume * sound.d;
        if (isVolumeEnabled(f2)) {
            if (gameEngine.gameStarted) {
                f2 /= 20.0f;
            }
            if (!trackSound(sound, f2)) {
                return;
            }
            sound.play(f2, f2, 1, 0, 1.0f);
        }
    }

    /* renamed from: a */
    public void playSound(Sound sound, float f, float f2, float f3) {
        playSoundAt(sound, f, 1.0f, f2, f3);
    }

    /* renamed from: a */
    public void playSoundAt(Sound sound, float f, float f2, float f3, float f4) {
        if (isSoundEnabled()) {
            GameEngine gameEngine = GameEngine.getInstance();
            if (gameEngine.gameStarted) {
                f /= 20.0f;
            }
            if (gameEngine.replayEngine.j() && gameEngine.gameSpeed > 1.5d) {
                f /= gameEngine.gameSpeed;
            }
            float fDistanceSq = Utility.distanceSq((int) (gameEngine.mapHeight + gameEngine.cameraShakeDecay), (int) (gameEngine.worldWidth + gameEngine.cameraShakeTime), f3, f4);
            float f5 = gameEngine.cameraShakeDecay * 1.72f;
            if (gameEngine.cameraDragStartY < 0.5d) {
                f = f * 4.0f * gameEngine.cameraDragStartY * gameEngine.cameraDragStartY;
            }
            if (f <= 1.0f && !sound.f && fDistanceSq > f5 * f5) {
                return;
            }
            float fSqrt = (float) Math.sqrt(fDistanceSq);
            float f6 = 1.0f;
            if (fSqrt > gameEngine.cameraShakeDecay) {
                f6 = 1.0f - ((fSqrt - gameEngine.cameraShakeDecay) / gameEngine.cameraShakeDecay);
            }
            float f7 = f6 * f;
            if (f7 <= 0.05d && !sound.f) {
                return;
            }
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            float f8 = f7 * gameEngine.settingsEngine.masterVolume * gameEngine.settingsEngine.gameVolume * sound.d;
            if (!trackSound(sound, f8)) {
                return;
            }
            sound.play(f8, f8, 1, 0, f2);
        }
    }

    /* renamed from: a */
    public Sound loadSound(String str, AssetInputStream assetInputStream, boolean z) {
        try {
            return soundFactory.loadSound(str, assetInputStream, z);
        } catch (OutOfMemoryError e) {
            GameEngine.runOnGameThread(AssetType.gameSound, e);
            return NullSound.b();
        }
    }

    /* renamed from: b */
    public Sound getNullSound(String str) {
        return NullSound.a(str);
    }

    /* renamed from: b */
    public void clearPlayingSounds(float f) {
        this.playingSounds.clear();
    }
}
