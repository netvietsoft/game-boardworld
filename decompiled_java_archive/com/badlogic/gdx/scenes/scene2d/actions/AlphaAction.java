package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.graphics.Color;
/* JADX INFO: loaded from: classes3.dex */
public class AlphaAction extends TemporalAction {
    private Color color;
    private float end;
    private float start;

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void begin() {
        if (this.color == null) {
            this.color = this.target.getColor();
        }
        this.start = this.color.f32883a;
    }

    public float getAlpha() {
        return this.end;
    }

    public Color getColor() {
        return this.color;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction, com.badlogic.gdx.scenes.scene2d.Action, com.badlogic.gdx.utils.f0.a
    public void reset() {
        super.reset();
        this.color = null;
    }

    public void setAlpha(float f10) {
        this.end = f10;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void update(float f10) {
        if (f10 == 0.0f) {
            this.color.f32883a = this.start;
        } else if (f10 == 1.0f) {
            this.color.f32883a = this.end;
        } else {
            Color color = this.color;
            float f11 = this.start;
            color.f32883a = f11 + ((this.end - f11) * f10);
        }
    }
}
