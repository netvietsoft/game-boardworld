package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.f0;

/* JADX INFO: loaded from: classes3.dex */
public class ParallelAction extends Action {
    com.badlogic.gdx.utils.b<Action> actions = new com.badlogic.gdx.utils.b<>(4);
    private boolean complete;

    public ParallelAction() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public boolean act(float f10) {
        if (this.complete) {
            return true;
        }
        this.complete = true;
        f0 pool = getPool();
        setPool(null);
        try {
            com.badlogic.gdx.utils.b<Action> bVar = this.actions;
            int i10 = bVar.f33589b;
            for (int i11 = 0; i11 < i10 && this.actor != null; i11++) {
                Action action = bVar.get(i11);
                if (action.getActor() != null && !action.act(f10)) {
                    this.complete = false;
                }
                if (this.actor == null) {
                    return true;
                }
            }
            return this.complete;
        } finally {
            setPool(pool);
        }
    }

    public void addAction(Action action) {
        this.actions.a(action);
        Actor actor = this.actor;
        if (actor != null) {
            action.setActor(actor);
        }
    }

    public com.badlogic.gdx.utils.b<Action> getActions() {
        return this.actions;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action, com.badlogic.gdx.utils.f0.a
    public void reset() {
        super.reset();
        this.actions.clear();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public void restart() {
        this.complete = false;
        com.badlogic.gdx.utils.b<Action> bVar = this.actions;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            bVar.get(i11).restart();
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public void setActor(Actor actor) {
        com.badlogic.gdx.utils.b<Action> bVar = this.actions;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            bVar.get(i11).setActor(actor);
        }
        super.setActor(actor);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append(super.toString());
        sb.append('(');
        com.badlogic.gdx.utils.b<Action> bVar = this.actions;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb.append(", ");
            }
            sb.append(bVar.get(i11));
        }
        sb.append(')');
        return sb.toString();
    }

    public ParallelAction(Action action) {
        addAction(action);
    }

    public ParallelAction(Action action, Action action2) {
        addAction(action);
        addAction(action2);
    }

    public ParallelAction(Action action, Action action2, Action action3) {
        addAction(action);
        addAction(action2);
        addAction(action3);
    }

    public ParallelAction(Action action, Action action2, Action action3, Action action4) {
        addAction(action);
        addAction(action2);
        addAction(action3);
        addAction(action4);
    }

    public ParallelAction(Action action, Action action2, Action action3, Action action4, Action action5) {
        addAction(action);
        addAction(action2);
        addAction(action3);
        addAction(action4);
        addAction(action5);
    }
}
