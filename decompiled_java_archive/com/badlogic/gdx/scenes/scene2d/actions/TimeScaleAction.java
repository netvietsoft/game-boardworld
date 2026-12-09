package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;

/* JADX INFO: loaded from: classes3.dex */
public class TimeScaleAction extends DelegateAction {
    private float scale;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.DelegateAction
    public boolean delegate(float f10) {
        Action action = this.action;
        if (action == null) {
            return true;
        }
        return action.act(f10 * this.scale);
    }

    public float getScale() {
        return this.scale;
    }

    public void setScale(float f10) {
        this.scale = f10;
    }
}
