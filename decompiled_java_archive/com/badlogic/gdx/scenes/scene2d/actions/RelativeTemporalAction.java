package com.badlogic.gdx.scenes.scene2d.actions;
/* JADX INFO: loaded from: classes3.dex */
public abstract class RelativeTemporalAction extends TemporalAction {
    private float lastPercent;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void begin() {
        this.lastPercent = 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void update(float f10) {
        updateRelative(f10 - this.lastPercent);
        this.lastPercent = f10;
    }

    public abstract void updateRelative(float f10);
}
