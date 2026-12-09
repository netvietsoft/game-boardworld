package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;

/* JADX INFO: loaded from: classes3.dex */
public class RepeatAction extends DelegateAction implements FinishableAction {
    public static final int FOREVER = -1;
    private int executedCount;
    private boolean finished;
    private int repeatCount;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction
    public boolean delegate(float f10) {
        if (this.executedCount == this.repeatCount) {
            return true;
        }
        if (!this.action.act(f10)) {
            return false;
        }
        if (this.finished) {
            return true;
        }
        int i10 = this.repeatCount;
        if (i10 > 0) {
            this.executedCount++;
        }
        if (this.executedCount == i10) {
            return true;
        }
        Action action = this.action;
        if (action == null) {
            return false;
        }
        action.restart();
        return false;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.FinishableAction
    public void finish() {
        this.finished = true;
    }

    public int getCount() {
        return this.repeatCount;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction, com.badlogic.gdx.scenes.scene2d.Action
    public void restart() {
        super.restart();
        this.executedCount = 0;
        this.finished = false;
    }

    public void setCount(int i10) {
        this.repeatCount = i10;
    }
}
