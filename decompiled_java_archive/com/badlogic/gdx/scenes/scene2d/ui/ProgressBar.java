package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.d;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Disableable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressBar extends Widget implements Disableable, Styleable<ProgressBarStyle> {
    private float animateDuration;
    private float animateFromValue;
    private d animateInterpolation;
    private float animateTime;
    boolean disabled;
    float max;
    float min;
    float position;
    private boolean programmaticChangeEvents;
    private boolean round;
    float stepSize;
    private ProgressBarStyle style;
    private float value;
    final boolean vertical;
    private d visualInterpolation;

    public static class ProgressBarStyle {
        public Drawable background;
        public Drawable disabledBackground;
        public Drawable disabledKnob;
        public Drawable disabledKnobAfter;
        public Drawable disabledKnobBefore;
        public Drawable knob;
        public Drawable knobAfter;
        public Drawable knobBefore;

        public ProgressBarStyle() {
        }

        public ProgressBarStyle(Drawable drawable, Drawable drawable2) {
            this.background = drawable;
            this.knob = drawable2;
        }

        public ProgressBarStyle(ProgressBarStyle progressBarStyle) {
            this.background = progressBarStyle.background;
            this.disabledBackground = progressBarStyle.disabledBackground;
            this.knob = progressBarStyle.knob;
            this.disabledKnob = progressBarStyle.disabledKnob;
            this.knobBefore = progressBarStyle.knobBefore;
            this.disabledKnobBefore = progressBarStyle.disabledKnobBefore;
            this.knobAfter = progressBarStyle.knobAfter;
            this.disabledKnobAfter = progressBarStyle.disabledKnobAfter;
        }
    }

    public ProgressBar(float f10, float f11, float f12, boolean z10, Skin skin) {
        StringBuilder sb = new StringBuilder();
        sb.append("default-");
        sb.append(z10 ? "vertical" : "horizontal");
        this(f10, f11, f12, z10, (ProgressBarStyle) skin.get(sb.toString(), ProgressBarStyle.class));
    }

    private void drawRound(com.badlogic.gdx.graphics.g2d.a aVar, Drawable drawable, float f10, float f11, float f12, float f13) {
        if (this.round) {
            f10 = (float) Math.floor(f10);
            f11 = (float) Math.floor(f11);
            f12 = (float) Math.ceil(f12);
            f13 = (float) Math.ceil(f13);
        }
        drawable.draw(aVar, f10, f11, f12, f13);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        float f11 = this.animateTime;
        if (f11 > 0.0f) {
            this.animateTime = f11 - f10;
            Stage stage = getStage();
            if (stage == null || !stage.getActionsRequestRendering()) {
                return;
            }
            g.f64388b.g();
        }
    }

    public float clamp(float f10) {
        return f.e(f10, this.min, this.max);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        ProgressBar progressBar;
        float leftWidth;
        float bottomHeight;
        Drawable drawable = this.style.knob;
        Drawable knobDrawable = getKnobDrawable();
        Drawable backgroundDrawable = getBackgroundDrawable();
        Drawable knobBeforeDrawable = getKnobBeforeDrawable();
        Drawable knobAfterDrawable = getKnobAfterDrawable();
        Color color = getColor();
        float x10 = getX();
        float y10 = getY();
        float width = getWidth();
        float height = getHeight();
        float minHeight = drawable == null ? 0.0f : drawable.getMinHeight();
        float minWidth = drawable == null ? 0.0f : drawable.getMinWidth();
        float visualPercent = getVisualPercent();
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
        if (this.vertical) {
            if (backgroundDrawable != null) {
                drawRound(aVar, backgroundDrawable, x10 + ((width - backgroundDrawable.getMinWidth()) * 0.5f), y10, backgroundDrawable.getMinWidth(), height);
                float topHeight = backgroundDrawable.getTopHeight();
                bottomHeight = backgroundDrawable.getBottomHeight();
                height -= topHeight + bottomHeight;
            } else {
                bottomHeight = 0.0f;
            }
            float f11 = height - minHeight;
            float fE = f.e(visualPercent * f11, 0.0f, f11);
            this.position = bottomHeight + fE;
            float f12 = minHeight * 0.5f;
            if (knobBeforeDrawable != null) {
                drawRound(aVar, knobBeforeDrawable, x10 + ((width - knobBeforeDrawable.getMinWidth()) * 0.5f), y10 + bottomHeight, knobBeforeDrawable.getMinWidth(), fE + f12);
            }
            if (knobAfterDrawable != null) {
                drawRound(aVar, knobAfterDrawable, x10 + ((width - knobAfterDrawable.getMinWidth()) * 0.5f), y10 + this.position + f12, knobAfterDrawable.getMinWidth(), f11 - (this.round ? (float) Math.ceil(fE - f12) : fE - f12));
            }
            if (knobDrawable != null) {
                float minWidth2 = knobDrawable.getMinWidth();
                float minHeight2 = knobDrawable.getMinHeight();
                drawRound(aVar, knobDrawable, x10 + ((width - minWidth2) * 0.5f), y10 + this.position + ((minHeight - minHeight2) * 0.5f), minWidth2, minHeight2);
                return;
            }
            return;
        }
        if (backgroundDrawable != null) {
            progressBar = this;
            progressBar.drawRound(aVar, backgroundDrawable, x10, Math.round(y10 + ((height - backgroundDrawable.getMinHeight()) * 0.5f)), width, Math.round(backgroundDrawable.getMinHeight()));
            leftWidth = backgroundDrawable.getLeftWidth();
            width -= backgroundDrawable.getRightWidth() + leftWidth;
        } else {
            progressBar = this;
            leftWidth = 0.0f;
        }
        float f13 = width - minWidth;
        float fE2 = f.e(visualPercent * f13, 0.0f, f13);
        progressBar.position = leftWidth + fE2;
        float f14 = minWidth * 0.5f;
        if (knobBeforeDrawable != null) {
            progressBar.drawRound(aVar, knobBeforeDrawable, x10 + leftWidth, y10 + ((height - knobBeforeDrawable.getMinHeight()) * 0.5f), fE2 + f14, knobBeforeDrawable.getMinHeight());
        }
        if (knobAfterDrawable != null) {
            progressBar.drawRound(aVar, knobAfterDrawable, progressBar.position + x10 + f14, y10 + ((height - knobAfterDrawable.getMinHeight()) * 0.5f), f13 - (progressBar.round ? (float) Math.ceil(fE2 - f14) : fE2 - f14), knobAfterDrawable.getMinHeight());
        }
        if (knobDrawable != null) {
            float minWidth3 = knobDrawable.getMinWidth();
            float minHeight3 = knobDrawable.getMinHeight();
            progressBar.drawRound(aVar, knobDrawable, x10 + progressBar.position + ((minWidth - minWidth3) * 0.5f), y10 + ((height - minHeight3) * 0.5f), minWidth3, minHeight3);
        }
    }

    public Drawable getBackgroundDrawable() {
        Drawable drawable;
        return (!this.disabled || (drawable = this.style.disabledBackground) == null) ? this.style.background : drawable;
    }

    public Drawable getKnobAfterDrawable() {
        Drawable drawable;
        return (!this.disabled || (drawable = this.style.disabledKnobAfter) == null) ? this.style.knobAfter : drawable;
    }

    public Drawable getKnobBeforeDrawable() {
        Drawable drawable;
        return (!this.disabled || (drawable = this.style.disabledKnobBefore) == null) ? this.style.knobBefore : drawable;
    }

    public Drawable getKnobDrawable() {
        Drawable drawable;
        return (!this.disabled || (drawable = this.style.disabledKnob) == null) ? this.style.knob : drawable;
    }

    public float getKnobPosition() {
        return this.position;
    }

    public float getMaxValue() {
        return this.max;
    }

    public float getMinValue() {
        return this.min;
    }

    public float getPercent() {
        float f10 = this.min;
        float f11 = this.max;
        return f10 == f11 ? 0.0f : (this.value - f10) / (f11 - f10);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (this.vertical) {
            return 140.0f;
        }
        Drawable drawable = this.style.knob;
        Drawable backgroundDrawable = getBackgroundDrawable();
        float minHeight = 0.0f;
        float minHeight2 = drawable == null ? 0.0f : drawable.getMinHeight();
        if (backgroundDrawable != null) {
            minHeight = backgroundDrawable.getMinHeight();
        }
        return Math.max(minHeight2, minHeight);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (!this.vertical) {
            return 140.0f;
        }
        Drawable drawable = this.style.knob;
        Drawable backgroundDrawable = getBackgroundDrawable();
        float minWidth = 0.0f;
        float minWidth2 = drawable == null ? 0.0f : drawable.getMinWidth();
        if (backgroundDrawable != null) {
            minWidth = backgroundDrawable.getMinWidth();
        }
        return Math.max(minWidth2, minWidth);
    }

    public boolean getProgrammaticChangeEvents() {
        return this.programmaticChangeEvents;
    }

    public float getStepSize() {
        return this.stepSize;
    }

    public float getValue() {
        return this.value;
    }

    public float getVisualPercent() {
        if (this.min == this.max) {
            return 0.0f;
        }
        d dVar = this.visualInterpolation;
        float visualValue = getVisualValue();
        float f10 = this.min;
        return dVar.a((visualValue - f10) / (this.max - f10));
    }

    public float getVisualValue() {
        float f10 = this.animateTime;
        return f10 > 0.0f ? this.animateInterpolation.b(this.animateFromValue, this.value, 1.0f - (f10 / this.animateDuration)) : this.value;
    }

    public boolean isAnimating() {
        return this.animateTime > 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public boolean isDisabled() {
        return this.disabled;
    }

    public boolean isVertical() {
        return this.vertical;
    }

    public float round(float f10) {
        return Math.round(f10 / this.stepSize) * this.stepSize;
    }

    public void setAnimateDuration(float f10) {
        this.animateDuration = f10;
    }

    public void setAnimateInterpolation(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("animateInterpolation cannot be null.");
        }
        this.animateInterpolation = dVar;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public void setDisabled(boolean z10) {
        this.disabled = z10;
    }

    public void setProgrammaticChangeEvents(boolean z10) {
        this.programmaticChangeEvents = z10;
    }

    public void setRange(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException("min must be <= max: " + f10 + " <= " + f11);
        }
        this.min = f10;
        this.max = f11;
        float f12 = this.value;
        if (f12 < f10) {
            setValue(f10);
        } else if (f12 > f11) {
            setValue(f11);
        }
    }

    public void setRound(boolean z10) {
        this.round = z10;
    }

    public void setStepSize(float f10) {
        if (f10 > 0.0f) {
            this.stepSize = f10;
            return;
        }
        throw new IllegalArgumentException("steps must be > 0: " + f10);
    }

    public boolean setValue(float f10) {
        float fClamp = clamp(round(f10));
        float f11 = this.value;
        if (fClamp == f11) {
            return false;
        }
        float visualValue = getVisualValue();
        this.value = fClamp;
        if (this.programmaticChangeEvents) {
            ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent) Actor.POOLS.f(ChangeListener.ChangeEvent.class);
            boolean zFire = fire(changeEvent);
            Actor.POOLS.c(changeEvent);
            if (zFire) {
                this.value = f11;
                return false;
            }
        }
        float f12 = this.animateDuration;
        if (f12 <= 0.0f) {
            return true;
        }
        this.animateFromValue = visualValue;
        this.animateTime = f12;
        return true;
    }

    public void setVisualInterpolation(d dVar) {
        this.visualInterpolation = dVar;
    }

    public void updateVisualValue() {
        this.animateTime = 0.0f;
    }

    public ProgressBar(float f10, float f11, float f12, boolean z10, Skin skin, String str) {
        this(f10, f11, f12, z10, (ProgressBarStyle) skin.get(str, ProgressBarStyle.class));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public ProgressBarStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(ProgressBarStyle progressBarStyle) {
        if (progressBarStyle == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = progressBarStyle;
        invalidateHierarchy();
    }

    public ProgressBar(float f10, float f11, float f12, boolean z10, ProgressBarStyle progressBarStyle) {
        d dVar = d.f33347a;
        this.animateInterpolation = dVar;
        this.visualInterpolation = dVar;
        this.round = true;
        this.programmaticChangeEvents = true;
        if (f10 > f11) {
            throw new IllegalArgumentException("max must be > min. min,max: " + f10 + ", " + f11);
        }
        if (f12 > 0.0f) {
            setStyle(progressBarStyle);
            this.min = f10;
            this.max = f11;
            this.stepSize = f12;
            this.vertical = z10;
            this.value = f10;
            setSize(getPrefWidth(), getPrefHeight());
            return;
        }
        throw new IllegalArgumentException("stepSize must be > 0: " + f12);
    }
}
