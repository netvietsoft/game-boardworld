package com.badlogic.gdx.scenes.scene2d.actions;
/* JADX INFO: loaded from: classes3.dex */
public class FloatAction extends TemporalAction {
    private float end;
    private float start;
    private float value;

    public FloatAction() {
        this.start = 0.0f;
        this.end = 1.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void begin() {
        this.value = this.start;
    }

    public float getEnd() {
        return this.end;
    }

    public float getStart() {
        return this.start;
    }

    public float getValue() {
        return this.value;
    }

    public void setEnd(float f10) {
        this.end = f10;
    }

    public void setStart(float f10) {
        this.start = f10;
    }

    public void setValue(float f10) {
        this.value = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void update(float f10) {
        if (f10 == 0.0f) {
            this.value = this.start;
        } else if (f10 == 1.0f) {
            this.value = this.end;
        } else {
            float f11 = this.start;
            this.value = f11 + ((this.end - f11) * f10);
        }
    }

    public FloatAction(float f10, float f11) {
        this.start = f10;
        this.end = f11;
    }

    public FloatAction(float f10, float f11, float f12) {
        super(f12);
        this.start = f10;
        this.end = f11;
    }

    public FloatAction(float f10, float f11, float f12, com.badlogic.gdx.math.d dVar) {
        super(f12, dVar);
        this.start = f10;
        this.end = f11;
    }
}
