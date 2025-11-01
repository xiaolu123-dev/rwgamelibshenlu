package com.corrodinggames.rts.game.units.d;

import android.graphics.PointF;
import com.corrodinggames.rts.game.PlayerTeam;
import com.corrodinggames.rts.game.units.BaseUnit;
import com.corrodinggames.rts.game.units.UnitEntity;
import com.corrodinggames.rts.game.units.UnitType;
import com.corrodinggames.rts.game.units.a.AbstractUnitAction;
import com.corrodinggames.rts.game.units.a.ActionId;
import com.corrodinggames.rts.game.units.a.PopupQueueAction;
import com.corrodinggames.rts.game.units.custom.AnimationTag;
import com.corrodinggames.rts.gameFramework.GameEngine;
import com.corrodinggames.rts.gameFramework.Serializable;
import com.corrodinggames.rts.gameFramework.Utility;
import com.corrodinggames.rts.gameFramework.j.GameInputStream;
import com.corrodinggames.rts.gameFramework.j.GameOutputStream;
import com.corrodinggames.rts.gameFramework.j.NetworkEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: com.corrodinggames.rts.game.units.d.k */
/* loaded from: game-lib.jar:com/corrodinggames/rts/game/units/d/k.class */
public class FactoryQueueManager {
    UnitEntity a;
    public PointF b = null;
    public final com.corrodinggames.rts.gameFramework.utility.m c = new com.corrodinggames.rts.gameFramework.utility.m();
    final com.corrodinggames.rts.gameFramework.utility.m d = new com.corrodinggames.rts.gameFramework.utility.m();
    public float e;
    Projectile f;

    public FactoryQueueManager(UnitEntity unitEntity) {
        this.a = unitEntity;
    }

    public void a(GameOutputStream gameOutputStream) {
        gameOutputStream.writeFloat(this.e);
        gameOutputStream.writeInt(this.c.size());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((Serializable) it.next()).writeToOutputStream(gameOutputStream);
        }
        gameOutputStream.writeBoolean(this.b != null);
        if (this.b != null) {
            gameOutputStream.writeFloat(this.b.a);
            gameOutputStream.writeFloat(this.b.b);
        }
    }

    public void a(GameInputStream gameInputStream) {
        this.e = gameInputStream.readFloat();
        int i = gameInputStream.readInt();
        this.c.clear();
        for (int i2 = 0; i2 < i; i2++) {
            Projectile projectile = new Projectile();
            projectile.readFromStream(gameInputStream);
            if (AbstractUnitAction.isMove(projectile.j)) {
                if (this.a.validateActionId(projectile.j) == null) {
                    GameEngine.setKeyState("Factory", this.a.r() + " no longer has the action:" + projectile.j);
                } else {
                    this.c.add(projectile);
                }
            } else {
                GameEngine.setKeyState("Factory", "buildQueue has uIndex of -1, skipping");
            }
        }
        if (gameInputStream.getProtocolVersion() >= 5) {
            if (gameInputStream.readBoolean()) {
                if (this.b == null) {
                    this.b = new PointF();
                }
                this.b.a = gameInputStream.readFloat();
                this.b.b = gameInputStream.readFloat();
                return;
            }
            this.b = null;
        }
    }

    public BaseUnit a(Projectile projectile, float f, boolean z, float f2) {
        AbstractUnitAction abstractUnitActionA = this.a.validateActionId(projectile.j);
        if (abstractUnitActionA == null) {
            NetworkEngine.a("specialAction=null on completeQueueItem for item.uIndex:" + projectile.j + " id:" + this.a.objectId, true);
            return null;
        }
        UnitType unitType = abstractUnitActionA.getUnitType();
        if (unitType == null) {
            NetworkEngine.a("unitType=null on completeQueueItem for item.uIndex:" + projectile.j + " id:" + this.a.objectId, false);
            return null;
        }
        return a(unitType, f, z, f2);
    }

    public void a(BaseUnit baseUnit, float f, boolean z) {
        baseUnit.acceleration = 30.0f;
        if (this.a instanceof ExperimentalLandFactory) {
            baseUnit.acceleration += 40.0f;
        }
        if (baseUnit instanceof UnitEntity) {
            UnitEntity unitEntity = (UnitEntity) baseUnit;
            unitEntity.j(90.0f);
            if (unitEntity.getBuildingHealthBarSize() < 0.75d) {
                baseUnit.acceleration += 30.0f;
            }
            if (unitEntity.getBuildingHealthBarSize() < 0.55d) {
                baseUnit.acceleration += 20.0f;
            }
            float f2 = z ? 0.0f : 1.0f;
            float fFastCos = this.a.posX + (Utility.fastCos(baseUnit.rotationSpeed) * f);
            float fFastSin = this.a.posY + (Utility.fastSin(baseUnit.rotationSpeed) * f);
            if (this.b != null) {
                if (f != 0.0f) {
                    unitEntity.d(fFastCos, fFastSin);
                }
                unitEntity.d(this.b.a + f2, this.b.b);
            } else {
                float fFastSin2 = fFastCos - (Utility.fastSin(baseUnit.rotationSpeed) * f2);
                float fFastCos2 = fFastSin + (Utility.fastCos(baseUnit.rotationSpeed) * f2);
                if (f != 0.0f) {
                    unitEntity.d(fFastSin2, fFastCos2);
                }
            }
        }
    }

    public BaseUnit a(UnitType unitType, float f, boolean z, float f2) {
        BaseUnit baseUnitCreateUnitInstance = unitType.createUnitInstance();
        baseUnitCreateUnitInstance.posX = this.a.posX;
        baseUnitCreateUnitInstance.posY = this.a.posY + 5.0f;
        baseUnitCreateUnitInstance.rotationSpeed = 90.0f + f2;
        baseUnitCreateUnitInstance.f(this.a.team);
        baseUnitCreateUnitInstance.getUnitType(this.a);
        a(baseUnitCreateUnitInstance, f, z);
        GameEngine gameEngine = GameEngine.getInstance();
        if (baseUnitCreateUnitInstance.team == gameEngine.playerTeam) {
            gameEngine.gameUI.warLogDisplay.a(baseUnitCreateUnitInstance);
        }
        return baseUnitCreateUnitInstance;
    }

    public final boolean a() {
        return this.c.a == 0;
    }

    public Projectile a(PopupQueueAction popupQueueAction, boolean z) {
        return a(popupQueueAction, z, (PointF) null, (BaseUnit) null);
    }

    public Projectile a(PopupQueueAction popupQueueAction, boolean z, PointF pointF, BaseUnit baseUnit) {
        Projectile projectile = new Projectile();
        projectile.j = popupQueueAction.getActionId();
        projectile.h = pointF;
        projectile.i = baseUnit;
        if (projectile.j == null) {
            throw new RuntimeException("item.uIndex==null??");
        }
        projectile.a = 1;
        projectile.b = popupQueueAction.getUpgradeProgress();
        projectile.c = popupQueueAction.getDisplayText();
        projectile.d = popupQueueAction.getAdditionalCost();
        projectile.e = popupQueueAction.getAnimationSet();
        projectile.f = popupQueueAction.isHighPriority();
        projectile.g = popupQueueAction.getUnitType();
        projectile.l = popupQueueAction.isAttack();
        if (!z) {
            PlayerTeam.b((BaseUnit) this.a);
            if (projectile.l) {
                int i = 0;
                for (int i2 = 0; i2 < this.c.size() && ((Projectile) this.c.get(i2)).l; i2++) {
                    i = i2 + 1;
                }
                if (i != 0 || this.c.size() != 0) {
                }
                this.c.add(i, projectile);
            } else {
                this.c.add(projectile);
            }
            PlayerTeam.c(this.a);
        } else {
            this.d.add(projectile);
        }
        return projectile;
    }

    public Projectile b(PopupQueueAction popupQueueAction, boolean z) {
        if (z) {
            if (a(popupQueueAction.getActionId(), true) > 0) {
                Projectile projectileA = a(popupQueueAction, true);
                projectileA.k = true;
                return projectileA;
            }
            return null;
        }
        com.corrodinggames.rts.gameFramework.utility.m mVar = this.c;
        ListIterator listIterator = mVar.listIterator(mVar.size());
        while (listIterator.hasPrevious()) {
            Projectile projectile = (Projectile) listIterator.previous();
            if (projectile.j.equals(popupQueueAction.getActionId())) {
                PlayerTeam.b((BaseUnit) this.a);
                listIterator.remove();
                PlayerTeam.c(this.a);
                return projectile;
            }
        }
        return null;
    }

    public void a(Projectile projectile) {
        this.f = projectile;
        this.a.updateUnitMovement();
    }

    public Projectile b() {
        return this.f;
    }

    public com.corrodinggames.rts.game.units.custom.d.b c() {
        if (this.f == null || this.f.d == null) {
            return null;
        }
        return com.corrodinggames.rts.game.units.custom.d.b.a(this.f.d, -(this.f.b * this.a.getUnitAIPathfindMemory() * 60.0f));
    }

    public AbstractUnitAction d() {
        if (this.f != null) {
            return this.a.validateActionId(this.f.j);
        }
        return null;
    }

    public void a(float f) {
        if (!a()) {
            Projectile projectile = (Projectile) f().get(0);
            if (this.f != projectile) {
                if (projectile.m < 0.0f) {
                    projectile.m = 0.0f;
                    ((FactoryQueueInterface) this.a).b(projectile);
                }
                if (this.f != null) {
                    this.e = projectile.m;
                }
                a(projectile);
            }
            float fCx = projectile.b * this.a.getUnitAIPathfindMemory() * f;
            boolean z = false;
            if (projectile.d != null) {
                if (this.e + fCx > 1.0f) {
                    fCx = 1.0f - this.e;
                    z = true;
                }
                double d = (this.e + fCx) - projectile.n;
                double d2 = 0.0d;
                if (z) {
                    d2 = 1.0d - projectile.n;
                } else if (d >= 0.009999999776482582d) {
                    d2 = ((int) (d / 0.009999999776482582d)) * 0.009999999776482582d;
                }
                boolean z2 = false;
                if (d2 > 0.0d && this.a.team.teamColorTexture.a(projectile.d)) {
                    z2 = true;
                }
                if (!z2 && (d2 <= 0.0d || projectile.d.c(this.a, d2))) {
                    projectile.n += d2;
                } else {
                    if (!z2) {
                        this.a.team.teamColorTexture.a(projectile.d, this.a, d2);
                    }
                    fCx = 0.0f;
                    z = false;
                }
            }
            this.e += fCx;
            if (z) {
                this.e = 1.0f;
            }
            projectile.m = this.e;
            if (this.e >= 1.0f) {
                if (projectile.f && ((FactoryQueueInterface) this.a).dA()) {
                    this.e = 1.0f;
                    return;
                }
                PlayerTeam.b((BaseUnit) this.a);
                this.e = 0.0f;
                projectile.a--;
                if (projectile.a <= 0) {
                    List listF = f();
                    if (listF.size() == 0) {
                        GameEngine.getScaledValue("-------------buildQueue empty for:" + projectile.j);
                        GameEngine.getScaledValue("-------------");
                    } else {
                        listF.remove(0);
                    }
                }
                PlayerTeam.c(this.a);
                ((FactoryQueueInterface) this.a).onUpgrade(projectile);
                return;
            }
            return;
        }
        a((Projectile) null);
        this.e = 0.0f;
        if (this.d.a > 0) {
            Projectile projectile2 = (Projectile) this.d.get(0);
            if (projectile2.b > 10.0f && projectile2.m <= 0.0f) {
                projectile2.m = 1.0f;
                AbstractUnitAction abstractUnitActionA = this.a.validateActionId(projectile2.j);
                if (abstractUnitActionA != null && abstractUnitActionA.getOptions()) {
                    abstractUnitActionA.a(this.a);
                }
            }
        }
    }

    public void e() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            Projectile projectile = (Projectile) it.next();
            if (this.a.validateActionId(projectile.j) == null) {
                b(projectile);
                c(projectile);
                it.remove();
            }
        }
    }

    public void a(boolean z) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            Projectile projectile = (Projectile) it.next();
            if (z) {
                b(projectile);
            }
            c(projectile);
            it.remove();
        }
    }

    private void b(Projectile projectile) {
        if (((FactoryQueueInterface) this.a).c(projectile)) {
            if (projectile.d != null && projectile.n > 0.0d) {
                projectile.d.a((BaseUnit) this.a, projectile.n, true);
            }
            projectile.c.h(this.a);
        }
    }

    private void c(Projectile projectile) {
    }

    public int a(UnitType unitType) {
        int i = 0;
        int i2 = this.c.a;
        if (i2 != 0) {
            Object[] objArrA = this.c.a();
            for (int i3 = 0; i3 < i2; i3++) {
                Projectile projectile = (Projectile) objArrA[i3];
                if (projectile.f && projectile.g == unitType) {
                    i += projectile.a;
                }
            }
        }
        return i;
    }

    public int a(ActionId actionId, boolean z) {
        return a(actionId, z, false);
    }

    public int a(AnimationTag animationTag) {
        if (animationTag == null) {
            return this.c.a;
        }
        int i = 0;
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            if (AnimationTag.a(animationTag, ((Projectile) it.next()).e)) {
                i++;
            }
        }
        return i;
    }

    public int a(ActionId actionId, boolean z, boolean z2) {
        int i = 0;
        if (this.c.a != 0) {
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                Projectile projectile = (Projectile) it.next();
                if (AbstractUnitAction.NONE_ACTION_ID == actionId || projectile.j.equals(actionId)) {
                    if (!z2 || projectile.f) {
                        i += projectile.a;
                    }
                }
            }
        }
        if (z && this.d.a != 0) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                Projectile projectile2 = (Projectile) it2.next();
                if (AbstractUnitAction.NONE_ACTION_ID == actionId || projectile2.j.equals(actionId)) {
                    if (!z2 || projectile2.f) {
                        if (!projectile2.k) {
                            i += projectile2.a;
                        } else {
                            i -= projectile2.a;
                        }
                    }
                }
            }
        }
        return i;
    }

    public AbstractUnitAction b(UnitType unitType) {
        ArrayList arrayListN = this.a.getAvailableActions();
        int size = arrayListN.size();
        for (int i = 0; i < size; i++) {
            AbstractUnitAction abstractUnitAction = (AbstractUnitAction) arrayListN.get(i);
            if (abstractUnitAction != null && (abstractUnitAction instanceof PopupQueueAction)) {
                PopupQueueAction popupQueueAction = (PopupQueueAction) abstractUnitAction;
                if (popupQueueAction.getUnitType() == unitType) {
                    return popupQueueAction;
                }
            }
        }
        return null;
    }

    public Projectile a(AbstractUnitAction abstractUnitAction, boolean z, PointF pointF, BaseUnit baseUnit) {
        if (abstractUnitAction instanceof PopupQueueAction) {
            PopupQueueAction popupQueueAction = (PopupQueueAction) abstractUnitAction;
            if (!z) {
                if (abstractUnitAction.drawTooltip((BaseUnit) this.a, false) && abstractUnitAction.canUpgrade(this.a)) {
                    if ((!popupQueueAction.isHighPriority() || this.a.team.getTeamUnitCountInt() < this.a.team.getTeamBuildingCountInt()) && popupQueueAction.getDisplayText().c(this.a)) {
                        return a(popupQueueAction, false, pointF, baseUnit);
                    }
                    return null;
                }
                return null;
            }
            Projectile projectileB = b(popupQueueAction, false);
            if (projectileB != null) {
                b(projectileB);
                c(projectileB);
                return projectileB;
            }
            return null;
        }
        return null;
    }

    public void a(AbstractUnitAction abstractUnitAction, boolean z) {
        if (abstractUnitAction instanceof PopupQueueAction) {
            PopupQueueAction popupQueueAction = (PopupQueueAction) abstractUnitAction;
            if (!z) {
                if (abstractUnitAction.drawTooltip((BaseUnit) this.a, true)) {
                    if ((!popupQueueAction.isHighPriority() || this.a.team.getTeamUnitCountInt() < this.a.team.getTeamBuildingCountInt()) && popupQueueAction.getDisplayText().b(this.a, abstractUnitAction.getOptions())) {
                        a(popupQueueAction, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (b(popupQueueAction, true) != null) {
                popupQueueAction.getDisplayText().e(this.a, abstractUnitAction.getOptions());
            }
        }
    }

    public void a(AbstractUnitAction abstractUnitAction) {
        if (this.d.size() != 0) {
            Projectile projectile = null;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                Projectile projectile2 = (Projectile) it.next();
                if (projectile2.j.equals(abstractUnitAction.getActionId())) {
                    projectile = projectile2;
                }
            }
            if (projectile != null) {
                if (!projectile.k) {
                    projectile.c.e(this.a, abstractUnitAction.getOptions());
                } else {
                    projectile.c.d(this.a, abstractUnitAction.getOptions());
                }
                this.d.remove(projectile);
            }
        }
    }

    public List f() {
        return this.c;
    }

    public com.corrodinggames.rts.gameFramework.utility.m g() {
        return this.c;
    }
}
