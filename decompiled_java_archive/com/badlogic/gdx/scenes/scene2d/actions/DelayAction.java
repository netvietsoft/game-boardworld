package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;
/* JADX INFO: loaded from: classes3.dex */
public class DelayAction extends DelegateAction implements FinishableAction {
    private float duration;
    private float time;

    public DelayAction() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction
    public boolean delegate(float f10) {
        float f11 = this.time;
        float f12 = this.duration;
        if (f11 < f12) {
            float f13 = f11 + f10;
            this.time = f13;
            if (f13 < f12) {
                return false;
            }
            f10 = f13 - f12;
        }
        Action action = this.action;
        if (action == null) {
            return true;
        }
        return action.act(f10);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.FinishableAction
    public void finish() {
        this.time = this.duration;
    }

    public float getDuration() {
        return this.duration;
    }

    public float getTime() {
        return this.time;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction, com.badlogic.gdx.scenes.scene2d.Action
    public void restart() {
        super.restart();
        this.time = 0.0f;
    }

    public void setDuration(float f10) {
        this.duration = f10;
    }

    public void setTime(float f10) {
        this.time = f10;
    }

    public DelayAction(float f10) {
        this.duration = f10;
    }
}
