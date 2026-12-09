package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.math.d;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class Slider extends ProgressBar {
    int button;
    int draggingPointer;
    boolean mouseOver;
    private float[] snapValues;
    private float threshold;
    private d visualInterpolationInverse;

    public static class SliderStyle extends ProgressBar.ProgressBarStyle {
        public Drawable backgroundDown;
        public Drawable backgroundOver;
        public Drawable knobAfterDown;
        public Drawable knobAfterOver;
        public Drawable knobBeforeDown;
        public Drawable knobBeforeOver;
        public Drawable knobDown;
        public Drawable knobOver;

        public SliderStyle() {
        }

        public SliderStyle(Drawable drawable, Drawable drawable2) {
            super(drawable, drawable2);
        }

        public SliderStyle(SliderStyle sliderStyle) {
            super(sliderStyle);
            this.backgroundOver = sliderStyle.backgroundOver;
            this.backgroundDown = sliderStyle.backgroundDown;
            this.knobOver = sliderStyle.knobOver;
            this.knobDown = sliderStyle.knobDown;
            this.knobBeforeOver = sliderStyle.knobBeforeOver;
            this.knobBeforeDown = sliderStyle.knobBeforeDown;
            this.knobAfterOver = sliderStyle.knobAfterOver;
            this.knobAfterDown = sliderStyle.knobAfterDown;
        }
    }

    public class a extends InputListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void enter(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
            if (i10 == -1) {
                Slider.this.mouseOver = true;
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void exit(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
            if (i10 == -1) {
                Slider.this.mouseOver = false;
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            Slider slider = Slider.this;
            if (slider.disabled) {
                return false;
            }
            int i12 = slider.button;
            if ((i12 != -1 && i12 != i11) || slider.draggingPointer != -1) {
                return false;
            }
            slider.draggingPointer = i10;
            slider.calculatePositionAndValue(f10, f11);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            Slider.this.calculatePositionAndValue(f10, f11);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            Slider slider = Slider.this;
            if (i10 != slider.draggingPointer) {
                return;
            }
            slider.draggingPointer = -1;
            if (inputEvent.isTouchFocusCancel() || !Slider.this.calculatePositionAndValue(f10, f11)) {
                ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent) Actor.POOLS.f(ChangeListener.ChangeEvent.class);
                Slider.this.fire(changeEvent);
                Actor.POOLS.c(changeEvent);
            }
        }
    }

    public Slider(float f10, float f11, float f12, boolean z10, Skin skin) {
        StringBuilder sb = new StringBuilder();
        sb.append("default-");
        sb.append(z10 ? "vertical" : "horizontal");
        this(f10, f11, f12, z10, (SliderStyle) skin.get(sb.toString(), SliderStyle.class));
    }

    public boolean calculatePositionAndValue(float f10, float f11) {
        float fA;
        Drawable drawable = getStyle().knob;
        Drawable backgroundDrawable = getBackgroundDrawable();
        float f12 = this.position;
        float minValue = getMinValue();
        float maxValue = getMaxValue();
        if (this.vertical) {
            float height = (getHeight() - backgroundDrawable.getTopHeight()) - backgroundDrawable.getBottomHeight();
            float minHeight = drawable == null ? 0.0f : drawable.getMinHeight();
            float bottomHeight = (f11 - backgroundDrawable.getBottomHeight()) - (0.5f * minHeight);
            this.position = bottomHeight;
            float f13 = height - minHeight;
            fA = minValue + ((maxValue - minValue) * this.visualInterpolationInverse.a(bottomHeight / f13));
            float fMax = Math.max(Math.min(0.0f, backgroundDrawable.getBottomHeight()), this.position);
            this.position = fMax;
            this.position = Math.min(f13, fMax);
        } else {
            float width = (getWidth() - backgroundDrawable.getLeftWidth()) - backgroundDrawable.getRightWidth();
            float minWidth = drawable == null ? 0.0f : drawable.getMinWidth();
            float leftWidth = (f10 - backgroundDrawable.getLeftWidth()) - (0.5f * minWidth);
            this.position = leftWidth;
            float f14 = width - minWidth;
            fA = minValue + ((maxValue - minValue) * this.visualInterpolationInverse.a(leftWidth / f14));
            float fMax2 = Math.max(Math.min(0.0f, backgroundDrawable.getLeftWidth()), this.position);
            this.position = fMax2;
            this.position = Math.min(f14, fMax2);
        }
        float fSnap = (g.f64390d.b(59) || g.f64390d.b(60)) ? fA : snap(fA);
        boolean value = setValue(fSnap);
        if (fSnap == fA) {
            this.position = f12;
        }
        return value;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.ProgressBar
    public Drawable getBackgroundDrawable() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        SliderStyle sliderStyle = (SliderStyle) super.getStyle();
        if (this.disabled && (drawable3 = sliderStyle.disabledBackground) != null) {
            return drawable3;
        }
        if (!isDragging() || (drawable2 = sliderStyle.backgroundDown) == null) {
            return (!this.mouseOver || (drawable = sliderStyle.backgroundOver) == null) ? sliderStyle.background : drawable;
        }
        return drawable2;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.ProgressBar
    public Drawable getKnobAfterDrawable() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        SliderStyle sliderStyle = (SliderStyle) super.getStyle();
        if (this.disabled && (drawable3 = sliderStyle.disabledKnobAfter) != null) {
            return drawable3;
        }
        if (!isDragging() || (drawable2 = sliderStyle.knobAfterDown) == null) {
            return (!this.mouseOver || (drawable = sliderStyle.knobAfterOver) == null) ? sliderStyle.knobAfter : drawable;
        }
        return drawable2;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.ProgressBar
    public Drawable getKnobBeforeDrawable() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        SliderStyle sliderStyle = (SliderStyle) super.getStyle();
        if (this.disabled && (drawable3 = sliderStyle.disabledKnobBefore) != null) {
            return drawable3;
        }
        if (!isDragging() || (drawable2 = sliderStyle.knobBeforeDown) == null) {
            return (!this.mouseOver || (drawable = sliderStyle.knobBeforeOver) == null) ? sliderStyle.knobBefore : drawable;
        }
        return drawable2;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.ProgressBar
    public Drawable getKnobDrawable() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        SliderStyle sliderStyle = (SliderStyle) super.getStyle();
        if (this.disabled && (drawable3 = sliderStyle.disabledKnob) != null) {
            return drawable3;
        }
        if (!isDragging() || (drawable2 = sliderStyle.knobDown) == null) {
            return (!this.mouseOver || (drawable = sliderStyle.knobOver) == null) ? sliderStyle.knob : drawable;
        }
        return drawable2;
    }

    public float[] getSnapToValues() {
        return this.snapValues;
    }

    public float getSnapToValuesThreshold() {
        return this.threshold;
    }

    public boolean isDragging() {
        return this.draggingPointer != -1;
    }

    public boolean isOver() {
        return this.mouseOver;
    }

    public void setButton(int i10) {
        this.button = i10;
    }

    public void setSnapToValues(float f10, float... fArr) {
        if (fArr != null && fArr.length == 0) {
            throw new IllegalArgumentException("values cannot be empty.");
        }
        this.snapValues = fArr;
        this.threshold = f10;
    }

    public void setVisualInterpolationInverse(d dVar) {
        this.visualInterpolationInverse = dVar;
    }

    public void setVisualPercent(float f10) {
        float f11 = this.min;
        setValue(f11 + ((this.max - f11) * this.visualInterpolationInverse.a(f10)));
    }

    public float snap(float f10) {
        float[] fArr = this.snapValues;
        if (fArr != null && fArr.length != 0) {
            float f11 = 0.0f;
            int i10 = 0;
            float f12 = -1.0f;
            while (true) {
                float[] fArr2 = this.snapValues;
                if (i10 >= fArr2.length) {
                    break;
                }
                float f13 = fArr2[i10];
                float fAbs = Math.abs(f10 - f13);
                if (fAbs <= this.threshold && (f12 == -1.0f || fAbs < f12)) {
                    f11 = f13;
                    f12 = fAbs;
                }
                i10++;
            }
            if (f12 != -1.0f) {
                return f11;
            }
        }
        return f10;
    }

    public Slider(float f10, float f11, float f12, boolean z10, Skin skin, String str) {
        this(f10, f11, f12, z10, (SliderStyle) skin.get(str, SliderStyle.class));
    }

    public Slider(float f10, float f11, float f12, boolean z10, SliderStyle sliderStyle) {
        super(f10, f11, f12, z10, sliderStyle);
        this.button = -1;
        this.draggingPointer = -1;
        this.visualInterpolationInverse = d.f33347a;
        addListener(new a());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.ProgressBar, com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public ProgressBar.ProgressBarStyle getStyle() {
        return (SliderStyle) super.getStyle();
    }

    @Deprecated
    public void setSnapToValues(float[] fArr, float f10) {
        setSnapToValues(f10, fArr);
    }
}
