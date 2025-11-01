package com.corrodinggames.rts.gameFramework;

import com.corrodinggames.rts.gameFramework.e.FileHelper;
import java.util.ArrayList;

/* renamed from: com.corrodinggames.rts.gameFramework.at */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/at.class */
enum MusicCategory {
    starting { // from class: com.corrodinggames.rts.gameFramework.at.1
        @Override // com.corrodinggames.rts.gameFramework.MusicCategory
        /* renamed from: d */
        String getMusicPath() {
            return "music/starting";
        }
    },
    buildup { // from class: com.corrodinggames.rts.gameFramework.at.2
        @Override // com.corrodinggames.rts.gameFramework.MusicCategory
        /* renamed from: d */
        String getMusicPath() {
            return "music/buildup";
        }
    },
    attacked { // from class: com.corrodinggames.rts.gameFramework.at.3
        @Override // com.corrodinggames.rts.gameFramework.MusicCategory
        /* renamed from: d */
        String getMusicPath() {
            return "music/attacked";
        }
    };


    /* renamed from: d */
    String[] trackPaths;

    /* renamed from: d */
    abstract String getMusicPath();

    /* renamed from: a */
    void load() {
        this.trackPaths = FileHelper.listFilesRecursive(getMusicPath(), false);
        if (this.trackPaths == null) {
            this.trackPaths = new String[0];
            GameEngine.n("Failed to open music folder: " + getMusicPath());
            return;
        }
        GameEngine gameEngine = GameEngine.getInstance();
        ArrayList arrayList = new ArrayList();
        for (String str : this.trackPaths) {
            String strMapPath = FileHelper.mapPath(str);
            if (MusicManager.loadMusic(getFullPath(strMapPath), true) != null) {
                GameEngine.logInfo("Loaded track:" + strMapPath);
                arrayList.add(strMapPath);
            } else {
                GameEngine.getScaledValue("Skipping track:" + strMapPath);
            }
            gameEngine.handleNetworkCallback("music", false);
        }
        this.trackPaths = (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: b */
    String[] getTrackPaths() {
        return this.trackPaths;
    }

    /* renamed from: c */
    static void loadAll() {
        starting.load();
        buildup.load();
        attacked.load();
    }

    /* renamed from: a */
    String getFullPath(String str) {
        return getMusicPath() + "/" + str;
    }
}
