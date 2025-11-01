package com.corrodinggames.rts.gameFramework.j;

import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.UnitCommand;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.d.CommandCenter;
import com.corrodinggames.rts.gameFramework.GameObject;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.corrodinggames.rts.gameFramework.j.ak */
/* loaded from: game-lib.jar:com/corrodinggames/rts/gameFramework/j/ak.class */
public class GameStateChecksum {
    public long a;
    public ArrayList b = new ArrayList();
    public ChecksumField c = new ChecksumField(this, "Unit Pos");
    public ChecksumField d = new ChecksumField(this, "Unit Dir", false);
    public ChecksumField e = new ChecksumField(this, "Unit Hp");
    public ChecksumField f = new ChecksumField(this, "Unit Id");
    public ChecksumField g = new ChecksumField(this, "Waypoints");
    public ChecksumField h = new ChecksumField(this, "Waypoints Pos");
    public ChecksumField i = new ChecksumField(this, "Team Credits");
    public ChecksumField j = new ChecksumField(this, "UnitPaths");
    public ChecksumField k = new ChecksumField(this, "Unit Count");
    public ChecksumField l = new ChecksumField(this, "Team Info", false);
    public ChecksumField m = new ChecksumField(this, "Team 1 Credits", false);
    public ChecksumField n = new ChecksumField(this, "Team 2 Credits", false);
    public ChecksumField o = new ChecksumField(this, "Team 3 Credits", false);
    public ChecksumField p = new ChecksumField(this, "Command center2", false);
    public ChecksumField q = new ChecksumField(this, "Command center3", false);

    public void a() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((ChecksumField) it.next()).b = 0L;
        }
    }

    public void b() {
        this.a = 0L;
        a();
        Iterator it = GameObject.fastGameObjectList.iterator();
        while (it.hasNext()) {
            GameObject gameObject = (GameObject) it.next();
            if (gameObject instanceof UnitEntity) {
                UnitEntity unitEntity = (UnitEntity) gameObject;
                this.a = (long) (this.a + (unitEntity.posX * 1000.0f));
                this.a = (long) (this.a + (unitEntity.posY * 1000.0f));
                this.a = (long) (this.a + (unitEntity.currentHealth * 1.0f));
                this.a += unitEntity.objectId;
                this.c.b += Float.floatToRawIntBits(unitEntity.posX);
                this.c.b += Float.floatToRawIntBits(unitEntity.posY);
                this.d.b += Float.floatToRawIntBits(unitEntity.rotationSpeed);
                this.e.b = (long) (r0.b + unitEntity.currentHealth);
                this.f.b += unitEntity.objectId;
                if (gameObject instanceof CommandCenter) {
                    CommandCenter commandCenter = (CommandCenter) unitEntity;
                    this.p.b = (long) (r0.b + (commandCenter.animationTimer1 * 2.0f));
                    this.q.b += commandCenter.animationCounter;
                }
                UnitCommand unitCommandAr = unitEntity.ar();
                if (unitCommandAr != null) {
                    this.g.b += unitCommandAr.getCommandTypeOrdinal();
                    this.h.b = (long) (r0.b + (unitCommandAr.getTargetX() * 1000.0f));
                }
                this.j.b += unitEntity.aL();
            }
        }
        for (int i = 0; i < PlayerTeam.TEAM_NEUTRAL; i++) {
            PlayerTeam playerTeamK = PlayerTeam.k(i);
            if (playerTeamK != null) {
                this.i.b += (int) playerTeamK.credits;
                if (i == 0) {
                    this.m.b += (int) playerTeamK.credits;
                }
                if (i == 1) {
                    this.n.b += (int) playerTeamK.credits;
                }
                if (i == 2) {
                    this.o.b += (int) playerTeamK.credits;
                }
                this.k.b += playerTeamK.getTeamUnitCountInt();
                this.l.b += i + (playerTeamK.teamPingTime * 100) + (playerTeamK.teamColorId * 1000) + ((playerTeamK.isTeamSpectator ? i : 0) * 10000);
            }
        }
    }
}
