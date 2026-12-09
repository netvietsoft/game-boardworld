package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.utils.f0;
/* JADX INFO: loaded from: classes3.dex */
public abstract class TemporalAction extends Action implements FinishableAction {
    private boolean began;
    private boolean complete;
    private float duration;
    private com.badlogic.gdx.math.d interpolation;
    private boolean reverse;
    private float time;

    public TemporalAction() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public boolean act(float f10) {
        boolean z10 = true;
        if (this.complete) {
            return true;
        }
        f0 pool = getPool();
        setPool(null);
        try {
            if (!this.began) {
                begin();
                this.began = true;
            }
            float f11 = this.time + f10;
            this.time = f11;
            float f12 = this.duration;
            if (f11 < f12) {
                z10 = false;
            }
            this.complete = z10;
            float fA = z10 ? 1.0f : f11 / f12;
            com.badlogic.gdx.math.d dVar = this.interpolation;
            if (dVar != null) {
                fA = dVar.a(fA);
            }
            if (this.reverse) {
                fA = 1.0f - fA;
            }
            update(fA);
            if (this.complete) {
                end();
            }
            return this.complete;
        } finally {
            setPool(pool);
        }
    }

    public void begin() {
    }

    public void end() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.FinishableAction
    public void finish() {
        this.time = this.duration;
    }

    public float getDuration() {
        return this.duration;
    }

    public com.badlogic.gdx.math.d getInterpolation() {
        return this.interpolation;
    }

    public float getTime() {
        return this.time;
    }

    public boolean isComplete() {
        return this.complete;
    }

    public boolean isReverse() {
        return this.reverse;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action, com.badlogic.gdx.utils.f0.a
    public void reset() {
        super.reset();
        this.reverse = false;
        this.interpolation = null;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Action
    public void restart() {
        this.time = 0.0f;
        this.began = false;
        this.complete = false;
    }

    public void setDuration(float f10) {
        this.duration = f10;
    }

    public void setInterpolation(com.badlogic.gdx.math.d dVar) {
        this.interpolation = dVar;
    }

    public void setReverse(boolean z10) {
        this.reverse = z10;
    }

    public void setTime(float f10) {
        this.time = f10;
    }

    public abstract void update(float f10);

    public TemporalAction(float f10) {
        this.duration = f10;
    }

    public TemporalAction(float f10, com.badlogic.gdx.math.d dVar) {
        this.duration = f10;
        this.interpolation = dVar;
    }
}
