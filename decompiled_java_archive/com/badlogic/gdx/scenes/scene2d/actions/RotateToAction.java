package com.badlogic.gdx.scenes.scene2d.actions;
/* JADX INFO: loaded from: classes3.dex */
public class RotateToAction extends TemporalAction {
    private float end;
    private float start;
    private boolean useShortestDirection;

    public RotateToAction() {
        this.useShortestDirection = false;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void begin() {
        this.start = this.target.getRotation();
    }

    public float getRotation() {
        return this.end;
    }

    public boolean isUseShortestDirection() {
        return this.useShortestDirection;
    }

    public void setRotation(float f10) {
        this.end = f10;
    }

    public void setUseShortestDirection(boolean z10) {
        this.useShortestDirection = z10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void update(float f10) {
        float fO;
        if (f10 == 0.0f) {
            fO = this.start;
        } else if (f10 == 1.0f) {
            fO = this.end;
        } else if (this.useShortestDirection) {
            fO = com.badlogic.gdx.math.f.o(this.start, this.end, f10);
        } else {
            float f11 = this.start;
            fO = f11 + ((this.end - f11) * f10);
        }
        this.target.setRotation(fO);
    }

    public RotateToAction(boolean z10) {
        this.useShortestDirection = z10;
    }
}
