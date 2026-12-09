package com.badlogic.gdx.scenes.scene2d.actions;
/* JADX INFO: loaded from: classes3.dex */
public class SizeToAction extends TemporalAction {
    private float endHeight;
    private float endWidth;
    private float startHeight;
    private float startWidth;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void begin() {
        this.startWidth = this.target.getWidth();
        this.startHeight = this.target.getHeight();
    }

    public float getHeight() {
        return this.endHeight;
    }

    public float getWidth() {
        return this.endWidth;
    }

    public void setHeight(float f10) {
        this.endHeight = f10;
    }

    public void setSize(float f10, float f11) {
        this.endWidth = f10;
        this.endHeight = f11;
    }

    public void setWidth(float f10) {
        this.endWidth = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void update(float f10) {
        float f11;
        float f12;
        if (f10 == 0.0f) {
            f12 = this.startWidth;
            f11 = this.startHeight;
        } else if (f10 == 1.0f) {
            f12 = this.endWidth;
            f11 = this.endHeight;
        } else {
            float f13 = this.startWidth;
            float f14 = f13 + ((this.endWidth - f13) * f10);
            float f15 = this.startHeight;
            f11 = f15 + ((this.endHeight - f15) * f10);
            f12 = f14;
        }
        this.target.setSize(f12, f11);
    }
}
