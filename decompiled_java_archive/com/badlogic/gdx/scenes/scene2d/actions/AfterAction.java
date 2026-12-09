package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;

/* JADX INFO: loaded from: classes3.dex */
public class AfterAction extends DelegateAction {
    private com.badlogic.gdx.utils.b<Action> waitForActions = new com.badlogic.gdx.utils.b<>(false, 4);

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction
    public boolean delegate(float f10) {
        com.badlogic.gdx.utils.b<Action> actions = this.target.getActions();
        if (actions.f33589b == 1) {
            this.waitForActions.clear();
        }
        for (int i10 = this.waitForActions.f33589b - 1; i10 >= 0; i10--) {
            if (actions.l(this.waitForActions.get(i10), true) == -1) {
                this.waitForActions.t(i10);
            }
        }
        if (this.waitForActions.f33589b > 0) {
            return false;
        }
        return this.action.act(f10);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction, com.badlogic.gdx.scenes.scene2d.Action
    public void restart() {
        super.restart();
        this.waitForActions.clear();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction, com.badlogic.gdx.scenes.scene2d.Action
    public void setTarget(Actor actor) {
        if (actor != null) {
            this.waitForActions.b(actor.getActions());
        }
        super.setTarget(actor);
    }
}
