package com.corrodinggames.rts.gameFramework.f;

import android.graphics.Paint;
import android.graphics.Rect;
import com.corrodinggames.rts.R;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.custom.logicBooleans.VariableScope;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.StatisticType;
import com.corrodinggames.rts.gameFramework.StatisticsData;
import com.corrodinggames.rts.gameFramework.TeamStatistics;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.m.Texture;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/f/y.class */
public class y {
    private ArrayList e;
    private ArrayList l;
    private ab[] m;
    aa a;
    private long n;
    private Texture o;
    private Texture[] p;
    private Rect q;
    private Rect r;
    Paint c;
    Paint d;
    private ac f = ac.overallStats;
    private z g = z.absolute;
    private ArrayList h = new ArrayList();
    private ab[] i = new ab[StatisticType.values().length];
    private ArrayList j = new ArrayList();
    private ab[] k = new ab[StatisticType.values().length];
    private ArrayList s = new ArrayList();
    private ArrayList t = new ArrayList();
    private int u = -1;
    private int v = -1;
    private int w = -1;
    Rect b = new Rect();

    public static y a() {
        return new y(GameEngine.getInstance().gameStatistics.getActiveTeamStatistics(), GameStatistic.getGameStatistics());
    }

    private y(ArrayList arrayList, ArrayList arrayList2) {
        this.e = arrayList2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StatisticsData statisticsData = (StatisticsData) it.next();
            PlayerTeam playerTeamK = PlayerTeam.k(statisticsData.l.b());
            this.h.add(new aa(statisticsData.l, playerTeamK.teamName, playerTeamK.getTeamUnitCount()));
        }
        Iterator it2 = PlayerTeam.getAllTeams().iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                StatisticsData statisticsData2 = (StatisticsData) it3.next();
                if (PlayerTeam.k(statisticsData2.l.b()).teamColorId == num.intValue()) {
                    arrayList3.add(statisticsData2);
                }
            }
            if (!arrayList3.isEmpty()) {
                this.j.add(new aa(new TeamStatistics(arrayList3).l, "Team " + PlayerTeam.updateFogOfWar(num.intValue()), PlayerTeam.i(num.intValue())));
            }
        }
        for (StatisticType statisticType : StatisticType.values()) {
            this.i[statisticType.ordinal()] = new ab(statisticType, this.h);
            this.k[statisticType.ordinal()] = new ab(statisticType, this.j);
        }
        this.l = this.h;
        this.m = this.i;
        b();
    }

    public void b() {
        this.f = ac.overallStats;
        GameEngine gameEngine = GameEngine.getInstance();
        this.c = new Paint();
        this.c.a(true);
        this.c.a(Paint.Align.LEFT);
        this.c.a(255, 0, 255, 0);
        gameEngine.getScaledValue(this.c, 16.0f);
        this.d = new Paint();
        this.d.a(true);
        this.d.a(Paint.Align.RIGHT);
        this.d.a(255, 0, 255, 0);
        gameEngine.getScaledValue(this.d, 16.0f);
        c();
    }

    private void c() {
        GameEngine gameEngine = GameEngine.getInstance();
        this.p = new Texture[ac.values().length + 2];
        this.p[0] = gameEngine.graphicsEngine2.a(R.drawable.stats_button_info);
        this.p[1] = gameEngine.graphicsEngine2.a(R.drawable.stats_button_income);
        this.p[2] = gameEngine.graphicsEngine2.a(R.drawable.stats_button_armyvalue);
        this.p[3] = gameEngine.graphicsEngine2.a(R.drawable.stats_button_buildingvalue);
        this.p[4] = gameEngine.graphicsEngine2.a(R.drawable.stats_button_totalvalue);
        this.p[5] = gameEngine.graphicsEngine2.a(R.drawable.stats_toggle_relative);
        this.p[6] = gameEngine.graphicsEngine2.a(R.drawable.stats_toggle_teams);
        this.r = new Rect(0, 0, this.p[0].m(), this.p[0].l());
    }

    public void a(Rect rect, Rect rect2, float f, boolean z, boolean z2) {
        GameEngine gameEngine = GameEngine.getInstance();
        GameUI gameUI = gameEngine.gameUI;
        boolean z3 = true;
        if (z2) {
            int length = ac.values().length;
            int iIsKeyPressed = gameEngine.isKeyPressed(30);
            int i = iIsKeyPressed * 2;
            int iIsKeyPressed2 = gameEngine.isKeyPressed(20);
            int i2 = (rect2.d - iIsKeyPressed) - iIsKeyPressed2;
            int i3 = gameUI.c ? length + 2 : length - 1;
            int i4 = (int) ((gameEngine.cameraShakeX / 2.0f) - (((i * i3) + (iIsKeyPressed2 * (i3 - 1))) / 2));
            Paint paint = new Paint();
            Paint paint2 = new Paint();
            paint2.a(100, 255, 255, 255);
            for (int i5 = 0; i5 < length; i5++) {
                ac acVar = ac.values()[i5];
                if (gameUI.c || acVar != ac.overallStats) {
                    if (gameUI.a(i4, i2, i, iIsKeyPressed, IconGroup.none, false)) {
                        if (this.f != acVar) {
                            this.f = acVar;
                            this.n = System.currentTimeMillis();
                            this.u = -1;
                            this.v = -1;
                            this.w = -1;
                        }
                        if (this.f != ac.overallStats) {
                            gameUI.c = true;
                        }
                    }
                    this.b.a(i4, i2, i4 + i, i2 + iIsKeyPressed);
                    gameEngine.graphicsEngine2.a(gameEngine.gameUI.uiTexture1, this.r, this.b, paint);
                    Paint paint3 = paint2;
                    if (!gameUI.c || this.f == acVar) {
                        paint3 = paint;
                    }
                    gameEngine.graphicsEngine2.a(this.p[i5], this.r, this.b, paint3);
                    i4 += iIsKeyPressed2 + i;
                }
            }
            int i6 = i4 + iIsKeyPressed2;
            if (gameUI.c) {
                boolean z4 = this.g != z.absolute;
                if (gameUI.a(i6, i2, i, iIsKeyPressed, IconGroup.none, false)) {
                    this.g = !z4 ? z.relative : z.absolute;
                    this.n = System.currentTimeMillis();
                }
                this.b.a(i6, i2, i6 + i, i2 + iIsKeyPressed);
                Paint paint4 = paint;
                if (this.f == ac.overallStats) {
                    paint4 = paint2;
                }
                gameEngine.graphicsEngine2.a(gameEngine.gameUI.uiTexture1, this.r, this.b, paint4);
                Paint paint5 = paint;
                if (!z4 || this.f == ac.overallStats) {
                    paint5 = paint2;
                }
                gameEngine.graphicsEngine2.a(this.p[5], this.r, this.b, paint5);
                int i7 = i6 + iIsKeyPressed2 + i;
                boolean z5 = this.l == this.j;
                if (gameUI.a(i7, i2, i, iIsKeyPressed, IconGroup.none, false)) {
                    if (!z5) {
                        this.l = this.j;
                        this.m = this.k;
                    } else {
                        this.l = this.h;
                        this.m = this.i;
                    }
                    this.n = System.currentTimeMillis();
                }
                this.b.a(i7, i2, i7 + i, i2 + iIsKeyPressed);
                Paint paint6 = paint;
                if (this.f == ac.overallStats) {
                    paint6 = paint2;
                }
                gameEngine.graphicsEngine2.a(gameEngine.gameUI.uiTexture1, this.r, this.b, paint6);
                Paint paint7 = paint;
                if (!z5 || this.f == ac.overallStats) {
                    paint7 = paint2;
                }
                gameEngine.graphicsEngine2.a(this.p[6], this.r, this.b, paint7);
                int i8 = i7 + iIsKeyPressed2 + i;
            }
            if (this.f == ac.overallStats) {
                z3 = true;
            } else {
                z3 = false;
                rect.d = i2 - gameEngine.isKeyPressed(10);
                if (z) {
                    a(this.f.a(), this.g, rect);
                }
            }
        }
        if (z3) {
            a(rect, f);
        }
    }

    private void a(Rect rect, float f) {
        String str;
        GameEngine gameEngine = GameEngine.getInstance();
        float f2 = 1.5f;
        int iIsKeyPressed = rect.b + gameEngine.isKeyPressed(25);
        int iD = rect.d();
        this.c.a("123|", 0, "123|".length(), this.b);
        float fC = this.b.c() + 6;
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            GameStatistic gameStatistic = (GameStatistic) it.next();
            if (gameStatistic.field_d != 1.0f && f2 > 0.0f) {
                gameStatistic.field_d = Utility.distanceSq(gameStatistic.field_d, 1.0f, 0.01f * f2 * f);
                f2 -= 1.0f - gameStatistic.field_d;
            }
            float fClampTo255 = Utility.clampTo255(gameStatistic.field_d, 0.0f, 1.0f);
            if (gameStatistic.stringValue != null) {
                str = gameStatistic.stringValue;
            } else {
                str = VariableScope.nullOrMissingString + ((int) (gameStatistic.floatValue * fClampTo255));
                if (fClampTo255 <= 0.0f) {
                    str = " ";
                }
            }
            String str2 = gameStatistic.name;
            float fClampTo2552 = Utility.clampTo255(gameStatistic.field_d * 2.2f, 0.0f, 1.0f);
            int length = 0;
            if (fClampTo2552 > 0.0f) {
                length = (int) (str2.length() * fClampTo2552);
            }
            int iDistance = Utility.distance(length, 0, str2.length());
            String str3 = VariableScope.nullOrMissingString;
            if (iDistance > 0 && iDistance < str2.length() - 1) {
                str3 = "_";
            }
            gameEngine.graphicsEngine2.a(str2.substring(0, iDistance) + str3 + Utility.removeEnd(" ", (str2.length() + str3.length()) - iDistance), iD - (8.0f * this.c.k()), iIsKeyPressed, this.c);
            gameEngine.graphicsEngine2.a(str, iD + (8.0f * this.c.k()), iIsKeyPressed, this.d);
            iIsKeyPressed = (int) (iIsKeyPressed + fC);
        }
    }

    private void a(StatisticType statisticType, z zVar, Rect rect) {
        a(GameEngine.getInstance().graphicsEngine2, statisticType, zVar, rect);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x03d7 A[LOOP:3: B:58:0x03cd->B:60:0x03d7, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.corrodinggames.rts.gameFramework.m.GraphicsEngine r8, com.corrodinggames.rts.gameFramework.StatisticType r9, com.corrodinggames.rts.gameFramework.f.z r10, android.graphics.Rect r11) {
        /*
            Method dump skipped, instructions count: 2181
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.corrodinggames.rts.gameFramework.f.y.a(com.corrodinggames.rts.gameFramework.m.y, com.corrodinggames.rts.gameFramework.bj, com.corrodinggames.rts.gameFramework.f.z, android.graphics.Rect):void");
    }
}
