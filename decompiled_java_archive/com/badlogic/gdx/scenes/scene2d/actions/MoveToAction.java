package com.badlogic.gdx.scenes.scene2d.actions;
/* JADX INFO: loaded from: classes3.dex */
public class MoveToAction extends TemporalAction {
    private int alignment = 12;
    private float endX;
    private float endY;
    private float startX;
    private float startY;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void begin() {
        this.startX = this.target.getX(this.alignment);
        this.startY = this.target.getY(this.alignment);
    }

    public int getAlignment() {
        return this.alignment;
    }

    public float getStartX() {
        return this.startX;
    }

    public float getStartY() {
        return this.startY;
    }

    public float getX() {
        return this.endX;
    }

    public float getY() {
        return this.endY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction, com.badlogic.gdx.scenes.scene2d.Action, com.badlogic.gdx.utils.f0.a
    public void reset() {
        super.reset();
        this.alignment = 12;
    }

    public void setAlignment(int i10) {
        this.alignment = i10;
    }

    public void setPosition(float f10, float f11) {
        this.endX = f10;
        this.endY = f11;
    }

    public void setStartPosition(float f10, float f11) {
        this.startX = f10;
        this.startY = f11;
    }

    public void setX(float f10) {
        this.endX = f10;
    }

    public void setY(float f10) {
        this.endY = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void update(float f10) {
        float f11;
        float f12;
        if (f10 == 0.0f) {
            f12 = this.startX;
            f11 = this.startY;
        } else if (f10 == 1.0f) {
            f12 = this.endX;
            f11 = this.endY;
        } else {
            float f13 = this.startX;
            float f14 = f13 + ((this.endX - f13) * f10);
            float f15 = this.startY;
            f11 = f15 + ((this.endY - f15) * f10);
            f12 = f14;
        }
        this.target.setPosition(f12, f11, this.alignment);
    }

    public void setPosition(float f10, float f11, int i10) {
        this.endX = f10;
        this.endY = f11;
        this.alignment = i10;
    }
}
