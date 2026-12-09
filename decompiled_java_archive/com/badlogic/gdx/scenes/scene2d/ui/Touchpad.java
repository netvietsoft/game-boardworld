package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Circle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/* JADX INFO: loaded from: classes3.dex */
public class Touchpad extends Widget implements Styleable<TouchpadStyle> {
    private final Circle deadzoneBounds;
    private float deadzoneRadius;
    private final Circle knobBounds;
    private final Vector2 knobPercent;
    private final Vector2 knobPosition;
    boolean resetOnTouchUp;
    private TouchpadStyle style;
    private final Circle touchBounds;
    boolean touched;

    public static class TouchpadStyle {
        public Drawable background;
        public Drawable knob;

        public TouchpadStyle() {
        }

        public TouchpadStyle(Drawable drawable, Drawable drawable2) {
            this.background = drawable;
            this.knob = drawable2;
        }

        public TouchpadStyle(TouchpadStyle touchpadStyle) {
            this.background = touchpadStyle.background;
            this.knob = touchpadStyle.knob;
        }
    }

    public class a extends InputListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            Touchpad touchpad = Touchpad.this;
            if (touchpad.touched) {
                return false;
            }
            touchpad.touched = true;
            touchpad.calculatePositionAndValue(f10, f11, false);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            Touchpad.this.calculatePositionAndValue(f10, f11, false);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            Touchpad touchpad = Touchpad.this;
            touchpad.touched = false;
            touchpad.calculatePositionAndValue(f10, f11, touchpad.resetOnTouchUp);
        }
    }

    public Touchpad(float f10, Skin skin) {
        this(f10, (TouchpadStyle) skin.get(TouchpadStyle.class));
    }

    public void calculatePositionAndValue(float f10, float f11, boolean z10) {
        Vector2 vector2 = this.knobPosition;
        float f12 = vector2.f33321x;
        float f13 = vector2.f33322y;
        Vector2 vector3 = this.knobPercent;
        float f14 = vector3.f33321x;
        float f15 = vector3.f33322y;
        Circle circle = this.knobBounds;
        float f16 = circle.f33305x;
        float f17 = circle.f33306y;
        vector2.set(f16, f17);
        this.knobPercent.set(0.0f, 0.0f);
        if (!z10 && !this.deadzoneBounds.contains(f10, f11)) {
            Vector2 vector4 = this.knobPercent;
            float f18 = f10 - f16;
            float f19 = this.knobBounds.radius;
            vector4.set(f18 / f19, (f11 - f17) / f19);
            float fLen = this.knobPercent.len();
            if (fLen > 1.0f) {
                this.knobPercent.m165scl(1.0f / fLen);
            }
            if (this.knobBounds.contains(f10, f11)) {
                this.knobPosition.set(f10, f11);
            } else {
                Vector2 vector2M165scl = this.knobPosition.set(this.knobPercent).m164nor().m165scl(this.knobBounds.radius);
                Circle circle2 = this.knobBounds;
                vector2M165scl.add(circle2.f33305x, circle2.f33306y);
            }
        }
        Vector2 vector5 = this.knobPercent;
        if (f14 == vector5.f33321x && f15 == vector5.f33322y) {
            return;
        }
        ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent) Actor.POOLS.f(ChangeListener.ChangeEvent.class);
        if (fire(changeEvent)) {
            this.knobPercent.set(f14, f15);
            this.knobPosition.set(f12, f13);
        }
        Actor.POOLS.c(changeEvent);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        validate();
        Color color = getColor();
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
        float x10 = getX();
        float y10 = getY();
        float width = getWidth();
        float height = getHeight();
        Drawable drawable = this.style.background;
        if (drawable != null) {
            drawable.draw(aVar, x10, y10, width, height);
        }
        Drawable drawable2 = this.style.knob;
        if (drawable2 != null) {
            drawable2.draw(aVar, x10 + (this.knobPosition.f33321x - (drawable2.getMinWidth() / 2.0f)), y10 + (this.knobPosition.f33322y - (drawable2.getMinHeight() / 2.0f)), drawable2.getMinWidth(), drawable2.getMinHeight());
        }
    }

    public float getKnobPercentX() {
        return this.knobPercent.f33321x;
    }

    public float getKnobPercentY() {
        return this.knobPercent.f33322y;
    }

    public float getKnobX() {
        return this.knobPosition.f33321x;
    }

    public float getKnobY() {
        return this.knobPosition.f33322y;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        Drawable drawable = this.style.background;
        return drawable != null ? drawable.getMinHeight() : 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        Drawable drawable = this.style.background;
        return drawable != null ? drawable.getMinWidth() : 0.0f;
    }

    public boolean getResetOnTouchUp() {
        return this.resetOnTouchUp;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public Actor hit(float f10, float f11, boolean z10) {
        if ((!z10 || getTouchable() == Touchable.enabled) && isVisible() && this.touchBounds.contains(f10, f11)) {
            return this;
        }
        return null;
    }

    public boolean isTouched() {
        return this.touched;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float fMin = Math.min(width, height);
        this.touchBounds.set(width, height, fMin);
        Drawable drawable = this.style.knob;
        if (drawable != null) {
            fMin -= Math.max(drawable.getMinWidth(), this.style.knob.getMinHeight()) / 2.0f;
        }
        this.knobBounds.set(width, height, fMin);
        this.deadzoneBounds.set(width, height, this.deadzoneRadius);
        this.knobPosition.set(width, height);
        this.knobPercent.set(0.0f, 0.0f);
    }

    public void setDeadzone(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("deadzoneRadius must be > 0");
        }
        this.deadzoneRadius = f10;
        invalidate();
    }

    public void setResetOnTouchUp(boolean z10) {
        this.resetOnTouchUp = z10;
    }

    public Touchpad(float f10, Skin skin, String str) {
        this(f10, (TouchpadStyle) skin.get(str, TouchpadStyle.class));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public TouchpadStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(TouchpadStyle touchpadStyle) {
        if (touchpadStyle == null) {
            throw new IllegalArgumentException("style cannot be null");
        }
        this.style = touchpadStyle;
        invalidateHierarchy();
    }

    public Touchpad(float f10, TouchpadStyle touchpadStyle) {
        this.resetOnTouchUp = true;
        this.knobBounds = new Circle(0.0f, 0.0f, 0.0f);
        this.touchBounds = new Circle(0.0f, 0.0f, 0.0f);
        this.deadzoneBounds = new Circle(0.0f, 0.0f, 0.0f);
        Vector2 vector2 = new Vector2();
        this.knobPosition = vector2;
        this.knobPercent = new Vector2();
        if (f10 >= 0.0f) {
            this.deadzoneRadius = f10;
            vector2.set(getWidth() / 2.0f, getHeight() / 2.0f);
            setStyle(touchpadStyle);
            setSize(getPrefWidth(), getPrefHeight());
            addListener(new a());
            return;
        }
        throw new IllegalArgumentException("deadzoneRadius must be > 0");
    }
}
