package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.graphics.Color;
/* JADX INFO: loaded from: classes3.dex */
public class ColorAction extends TemporalAction {
    private Color color;
    private final Color end = new Color();
    private float startA;
    private float startB;
    private float startG;
    private float startR;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void begin() {
        if (this.color == null) {
            this.color = this.target.getColor();
        }
        Color color = this.color;
        this.startR = color.f32886r;
        this.startG = color.f32885g;
        this.startB = color.f32884b;
        this.startA = color.f32883a;
    }

    public Color getColor() {
        return this.color;
    }

    public Color getEndColor() {
        return this.end;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction, com.badlogic.gdx.scenes.scene2d.Action, com.badlogic.gdx.utils.f0.a
    public void reset() {
        super.reset();
        this.color = null;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setEndColor(Color color) {
        this.end.set(color);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void update(float f10) {
        if (f10 == 0.0f) {
            this.color.set(this.startR, this.startG, this.startB, this.startA);
            return;
        }
        if (f10 == 1.0f) {
            this.color.set(this.end);
            return;
        }
        float f11 = this.startR;
        Color color = this.end;
        float f12 = f11 + ((color.f32886r - f11) * f10);
        float f13 = this.startG;
        float f14 = f13 + ((color.f32885g - f13) * f10);
        float f15 = this.startB;
        float f16 = f15 + ((color.f32884b - f15) * f10);
        float f17 = this.startA;
        this.color.set(f12, f14, f16, f17 + ((color.f32883a - f17) * f10));
    }
}
