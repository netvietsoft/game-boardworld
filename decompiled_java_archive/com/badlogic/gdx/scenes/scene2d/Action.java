package com.badlogic.gdx.scenes.scene2d;

import com.badlogic.gdx.utils.f0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Action implements f0.a {
    protected Actor actor;
    private f0 pool;
    protected Actor target;

    public abstract boolean act(float f10);

    public Actor getActor() {
        return this.actor;
    }

    public f0 getPool() {
        return this.pool;
    }

    public Actor getTarget() {
        return this.target;
    }

    @Override // com.badlogic.gdx.utils.f0.a
    public void reset() {
        this.actor = null;
        this.target = null;
        this.pool = null;
        restart();
    }

    public void restart() {
    }

    public void setActor(Actor actor) {
        f0 f0Var;
        this.actor = actor;
        if (this.target == null) {
            setTarget(actor);
        }
        if (actor != null || (f0Var = this.pool) == null) {
            return;
        }
        f0Var.free(this);
        this.pool = null;
    }

    public void setPool(f0 f0Var) {
        this.pool = f0Var;
    }

    public void setTarget(Actor actor) {
        this.target = actor;
    }

    public String toString() {
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            name = name.substring(iLastIndexOf + 1);
        }
        return name.endsWith("Action") ? name.substring(0, name.length() - 6) : name;
    }
}
