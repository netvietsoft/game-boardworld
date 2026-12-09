package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
/* JADX INFO: loaded from: classes3.dex */
public class Container<T extends Actor> extends WidgetGroup {
    private T actor;
    private Rectangle actorCulling;
    private int align;
    private Drawable background;
    private boolean clip;
    private float fillX;
    private float fillY;
    private Value maxHeight;
    private Value maxWidth;
    private Value minHeight;
    private Value minWidth;
    private Value padBottom;
    private Value padLeft;
    private Value padRight;
    private Value padTop;
    private Value prefHeight;
    private Value prefWidth;
    private boolean round;

    public Container() {
        this.minWidth = Value.minWidth;
        this.minHeight = Value.minHeight;
        this.prefWidth = Value.prefWidth;
        this.prefHeight = Value.prefHeight;
        Value.Fixed fixed = Value.zero;
        this.maxWidth = fixed;
        this.maxHeight = fixed;
        this.padTop = fixed;
        this.padLeft = fixed;
        this.padBottom = fixed;
        this.padRight = fixed;
        this.round = true;
        setTouchable(Touchable.childrenOnly);
        setTransform(false);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActor(Actor actor) {
        throw new UnsupportedOperationException("Use Container#setActor.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorAfter(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException("Use Container#setActor.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorAt(int i10, Actor actor) {
        throw new UnsupportedOperationException("Use Container#setActor.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorBefore(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException("Use Container#setActor.");
    }

    public Container<T> align(int i10) {
        this.align = i10;
        return this;
    }

    public Container<T> background(Drawable drawable) {
        setBackground(drawable);
        return this;
    }

    public Container<T> bottom() {
        this.align = (this.align | 4) & (-3);
        return this;
    }

    public Container<T> center() {
        this.align = 1;
        return this;
    }

    public Container<T> clip() {
        setClip(true);
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        validate();
        if (!isTransform()) {
            drawBackground(aVar, f10, getX(), getY());
            super.draw(aVar, f10);
            return;
        }
        applyTransform(aVar, computeTransform());
        drawBackground(aVar, f10, 0.0f, 0.0f);
        if (this.clip) {
            aVar.flush();
            float f11 = this.padLeft.get(this);
            float f12 = this.padBottom.get(this);
            if (clipBegin(f11, f12, (getWidth() - f11) - this.padRight.get(this), (getHeight() - f12) - this.padTop.get(this))) {
                drawChildren(aVar, f10);
                aVar.flush();
                clipEnd();
            }
        } else {
            drawChildren(aVar, f10);
        }
        resetTransform(aVar);
    }

    public void drawBackground(com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12) {
        if (this.background == null) {
            return;
        }
        Color color = getColor();
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
        this.background.draw(aVar, f11, f12, getWidth(), getHeight());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapeRenderer) {
        validate();
        if (!isTransform()) {
            super.drawDebug(shapeRenderer);
            return;
        }
        applyTransform(shapeRenderer, computeTransform());
        if (this.clip) {
            shapeRenderer.flush();
            float f10 = this.padLeft.get(this);
            float f11 = this.padBottom.get(this);
            if (this.background == null ? clipBegin(0.0f, 0.0f, getWidth(), getHeight()) : clipBegin(f10, f11, (getWidth() - f10) - this.padRight.get(this), (getHeight() - f11) - this.padTop.get(this))) {
                drawDebugChildren(shapeRenderer);
                clipEnd();
            }
        } else {
            drawDebugChildren(shapeRenderer);
        }
        resetTransform(shapeRenderer);
    }

    public Container<T> fill() {
        this.fillX = 1.0f;
        this.fillY = 1.0f;
        return this;
    }

    public Container<T> fillX() {
        this.fillX = 1.0f;
        return this;
    }

    public Container<T> fillY() {
        this.fillY = 1.0f;
        return this;
    }

    public T getActor() {
        return this.actor;
    }

    public int getAlign() {
        return this.align;
    }

    public Drawable getBackground() {
        return this.background;
    }

    public boolean getClip() {
        return this.clip;
    }

    public float getFillX() {
        return this.fillX;
    }

    public float getFillY() {
        return this.fillY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMaxHeight() {
        float f10 = this.maxHeight.get(this.actor);
        return f10 > 0.0f ? f10 + this.padTop.get(this) + this.padBottom.get(this) : f10;
    }

    public Value getMaxHeightValue() {
        return this.maxHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMaxWidth() {
        float f10 = this.maxWidth.get(this.actor);
        return f10 > 0.0f ? f10 + this.padLeft.get(this) + this.padRight.get(this) : f10;
    }

    public Value getMaxWidthValue() {
        return this.maxWidth;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        return this.minHeight.get(this.actor) + this.padTop.get(this) + this.padBottom.get(this);
    }

    public Value getMinHeightValue() {
        return this.minHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        return this.minWidth.get(this.actor) + this.padLeft.get(this) + this.padRight.get(this);
    }

    public float getPadBottom() {
        return this.padBottom.get(this);
    }

    public Value getPadBottomValue() {
        return this.padBottom;
    }

    public float getPadLeft() {
        return this.padLeft.get(this);
    }

    public Value getPadLeftValue() {
        return this.padLeft;
    }

    public float getPadRight() {
        return this.padRight.get(this);
    }

    public Value getPadRightValue() {
        return this.padRight;
    }

    public float getPadTop() {
        return this.padTop.get(this);
    }

    public Value getPadTopValue() {
        return this.padTop;
    }

    public float getPadX() {
        return this.padLeft.get(this) + this.padRight.get(this);
    }

    public float getPadY() {
        return this.padTop.get(this) + this.padBottom.get(this);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        float fMax = this.prefHeight.get(this.actor);
        Drawable drawable = this.background;
        if (drawable != null) {
            fMax = Math.max(fMax, drawable.getMinHeight());
        }
        return Math.max(getMinHeight(), fMax + this.padTop.get(this) + this.padBottom.get(this));
    }

    public Value getPrefHeightValue() {
        return this.prefHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        float fMax = this.prefWidth.get(this.actor);
        Drawable drawable = this.background;
        if (drawable != null) {
            fMax = Math.max(fMax, drawable.getMinWidth());
        }
        return Math.max(getMinWidth(), fMax + this.padLeft.get(this) + this.padRight.get(this));
    }

    public Value getPrefWidthValue() {
        return this.prefWidth;
    }

    public Container<T> height(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("height cannot be null.");
        }
        this.minHeight = value;
        this.prefHeight = value;
        this.maxHeight = value;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public Actor hit(float f10, float f11, boolean z10) {
        if (!this.clip || (!(z10 && getTouchable() == Touchable.disabled) && f10 >= 0.0f && f10 < getWidth() && f11 >= 0.0f && f11 < getHeight())) {
            return super.hit(f10, f11, z10);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float f10;
        float f11;
        T t10;
        if (this.actor == null) {
            return;
        }
        float fFloor = this.padLeft.get(this);
        float fFloor2 = this.padBottom.get(this);
        float width = (getWidth() - fFloor) - this.padRight.get(this);
        float height = (getHeight() - fFloor2) - this.padTop.get(this);
        float f12 = this.minWidth.get(this.actor);
        float f13 = this.minHeight.get(this.actor);
        float f14 = this.prefWidth.get(this.actor);
        float f15 = this.prefHeight.get(this.actor);
        float fCeil = this.maxWidth.get(this.actor);
        float fCeil2 = this.maxHeight.get(this.actor);
        float f16 = this.fillX;
        float fMin = f16 > 0.0f ? f16 * width : Math.min(f14, width);
        if (fMin >= f12) {
            f12 = fMin;
        }
        if (fCeil <= 0.0f || f12 <= fCeil) {
            fCeil = f12;
        }
        float f17 = this.fillY;
        float fMin2 = f17 > 0.0f ? f17 * height : Math.min(f15, height);
        if (fMin2 >= f13) {
            f13 = fMin2;
        }
        if (fCeil2 <= 0.0f || f13 <= fCeil2) {
            fCeil2 = f13;
        }
        int i10 = this.align;
        if ((i10 & 16) == 0) {
            if ((i10 & 8) == 0) {
                f10 = (width - fCeil) / 2.0f;
            }
            if ((i10 & 2) != 0) {
                if ((i10 & 4) == 0) {
                    f11 = (height - fCeil2) / 2.0f;
                }
                if (this.round) {
                    fFloor = (float) Math.floor(fFloor);
                    fFloor2 = (float) Math.floor(fFloor2);
                    fCeil = (float) Math.ceil(fCeil);
                    fCeil2 = (float) Math.ceil(fCeil2);
                }
                this.actor.setBounds(fFloor, fFloor2, fCeil, fCeil2);
                t10 = this.actor;
                if (t10 instanceof Layout) {
                    ((Layout) t10).validate();
                }
            }
            f11 = height - fCeil2;
            fFloor2 += f11;
            if (this.round) {
                fFloor = (float) Math.floor(fFloor);
                fFloor2 = (float) Math.floor(fFloor2);
                fCeil = (float) Math.ceil(fCeil);
                fCeil2 = (float) Math.ceil(fCeil2);
            }
            this.actor.setBounds(fFloor, fFloor2, fCeil, fCeil2);
            t10 = this.actor;
            if (t10 instanceof Layout) {
                ((Layout) t10).validate();
            }
        }
        f10 = width - fCeil;
        fFloor += f10;
        if ((i10 & 2) != 0) {
            if ((i10 & 4) == 0) {
                f11 = (height - fCeil2) / 2.0f;
            }
            if (this.round) {
                fFloor = (float) Math.floor(fFloor);
                fFloor2 = (float) Math.floor(fFloor2);
                fCeil = (float) Math.ceil(fCeil);
                fCeil2 = (float) Math.ceil(fCeil2);
            }
            this.actor.setBounds(fFloor, fFloor2, fCeil, fCeil2);
            t10 = this.actor;
            if (t10 instanceof Layout) {
                ((Layout) t10).validate();
            }
        }
        f11 = height - fCeil2;
        fFloor2 += f11;
        if (this.round) {
            fFloor = (float) Math.floor(fFloor);
            fFloor2 = (float) Math.floor(fFloor2);
            fCeil = (float) Math.ceil(fCeil);
            fCeil2 = (float) Math.ceil(fCeil2);
        }
        this.actor.setBounds(fFloor, fFloor2, fCeil, fCeil2);
        t10 = this.actor;
        if (t10 instanceof Layout) {
            ((Layout) t10).validate();
        }
    }

    public Container<T> left() {
        this.align = (this.align | 8) & (-17);
        return this;
    }

    public Container<T> maxHeight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("maxHeight cannot be null.");
        }
        this.maxHeight = value;
        return this;
    }

    public Container<T> maxSize(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("size cannot be null.");
        }
        this.maxWidth = value;
        this.maxHeight = value;
        return this;
    }

    public Container<T> maxWidth(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("maxWidth cannot be null.");
        }
        this.maxWidth = value;
        return this;
    }

    public Container<T> minHeight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("minHeight cannot be null.");
        }
        this.minHeight = value;
        return this;
    }

    public Container<T> minSize(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("size cannot be null.");
        }
        this.minWidth = value;
        this.minHeight = value;
        return this;
    }

    public Container<T> minWidth(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("minWidth cannot be null.");
        }
        this.minWidth = value;
        return this;
    }

    public Container<T> pad(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("pad cannot be null.");
        }
        this.padTop = value;
        this.padLeft = value;
        this.padBottom = value;
        this.padRight = value;
        return this;
    }

    public Container<T> padBottom(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("padBottom cannot be null.");
        }
        this.padBottom = value;
        return this;
    }

    public Container<T> padLeft(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("padLeft cannot be null.");
        }
        this.padLeft = value;
        return this;
    }

    public Container<T> padRight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("padRight cannot be null.");
        }
        this.padRight = value;
        return this;
    }

    public Container<T> padTop(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("padTop cannot be null.");
        }
        this.padTop = value;
        return this;
    }

    public Container<T> prefHeight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("prefHeight cannot be null.");
        }
        this.prefHeight = value;
        return this;
    }

    public Container<T> prefSize(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("size cannot be null.");
        }
        this.prefWidth = value;
        this.prefHeight = value;
        return this;
    }

    public Container<T> prefWidth(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("prefWidth cannot be null.");
        }
        this.prefWidth = value;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException("actor cannot be null.");
        }
        if (actor != this.actor) {
            return false;
        }
        setActor(null);
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Actor removeActorAt(int i10, boolean z10) {
        Actor actorRemoveActorAt = super.removeActorAt(i10, z10);
        if (actorRemoveActorAt == this.actor) {
            this.actor = null;
        }
        return actorRemoveActorAt;
    }

    public Container<T> right() {
        this.align = (this.align | 16) & (-9);
        return this;
    }

    public void setActor(T t10) {
        if (t10 == this) {
            throw new IllegalArgumentException("actor cannot be the Container.");
        }
        T t11 = this.actor;
        if (t10 == t11) {
            return;
        }
        if (t11 != null) {
            super.removeActor(t11);
        }
        this.actor = t10;
        if (t10 != null) {
            super.addActor(t10);
        }
    }

    public void setBackground(Drawable drawable) {
        setBackground(drawable, true);
    }

    public void setClip(boolean z10) {
        this.clip = z10;
        setTransform(z10);
        invalidate();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.utils.Cullable
    public void setCullingArea(Rectangle rectangle) {
        super.setCullingArea(rectangle);
        if (this.actor instanceof Cullable) {
            if (rectangle != null) {
                if (this.actorCulling == null) {
                    this.actorCulling = new Rectangle();
                }
                this.actorCulling.f33319x = rectangle.f33319x - this.actor.getX();
                this.actorCulling.f33320y = rectangle.f33320y - this.actor.getY();
                Rectangle rectangle2 = this.actorCulling;
                rectangle2.width = rectangle.width;
                rectangle2.height = rectangle.height;
                rectangle = rectangle2;
            }
            ((Cullable) this.actor).setCullingArea(rectangle);
        }
    }

    public void setRound(boolean z10) {
        this.round = z10;
    }

    public Container<T> size(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("size cannot be null.");
        }
        this.minWidth = value;
        this.minHeight = value;
        this.prefWidth = value;
        this.prefHeight = value;
        this.maxWidth = value;
        this.maxHeight = value;
        return this;
    }

    public Container<T> top() {
        this.align = (this.align | 2) & (-5);
        return this;
    }

    public Container<T> width(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("width cannot be null.");
        }
        this.minWidth = value;
        this.prefWidth = value;
        this.maxWidth = value;
        return this;
    }

    public Container<T> clip(boolean z10) {
        setClip(z10);
        return this;
    }

    public void setBackground(Drawable drawable, boolean z10) {
        if (this.background == drawable) {
            return;
        }
        this.background = drawable;
        if (z10) {
            if (drawable == null) {
                pad(Value.zero);
            } else {
                pad(drawable.getTopHeight(), drawable.getLeftWidth(), drawable.getBottomHeight(), drawable.getRightWidth());
            }
            invalidate();
        }
    }

    public Container<T> fill(float f10, float f11) {
        this.fillX = f10;
        this.fillY = f11;
        return this;
    }

    public Container<T> maxHeight(float f10) {
        this.maxHeight = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> maxWidth(float f10) {
        this.maxWidth = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> minHeight(float f10) {
        this.minHeight = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> minWidth(float f10) {
        this.minWidth = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> padBottom(float f10) {
        this.padBottom = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> padLeft(float f10) {
        this.padLeft = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> padRight(float f10) {
        this.padRight = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> padTop(float f10) {
        this.padTop = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> prefHeight(float f10) {
        this.prefHeight = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> prefWidth(float f10) {
        this.prefWidth = Value.Fixed.valueOf(f10);
        return this;
    }

    public Container<T> maxSize(Value value, Value value2) {
        if (value == null) {
            throw new IllegalArgumentException("width cannot be null.");
        }
        if (value2 != null) {
            this.maxWidth = value;
            this.maxHeight = value2;
            return this;
        }
        throw new IllegalArgumentException("height cannot be null.");
    }

    public Container<T> minSize(Value value, Value value2) {
        if (value == null) {
            throw new IllegalArgumentException("width cannot be null.");
        }
        if (value2 != null) {
            this.minWidth = value;
            this.minHeight = value2;
            return this;
        }
        throw new IllegalArgumentException("height cannot be null.");
    }

    public Container<T> prefSize(Value value, Value value2) {
        if (value == null) {
            throw new IllegalArgumentException("width cannot be null.");
        }
        if (value2 != null) {
            this.prefWidth = value;
            this.prefHeight = value2;
            return this;
        }
        throw new IllegalArgumentException("height cannot be null.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor, boolean z10) {
        if (actor != null) {
            if (actor != this.actor) {
                return false;
            }
            this.actor = null;
            return super.removeActor(actor, z10);
        }
        throw new IllegalArgumentException("actor cannot be null.");
    }

    public Container<T> fill(boolean z10, boolean z11) {
        float f10 = 0.0f;
        this.fillX = z10 ? 1.0f : 0.0f;
        if (z11) {
            f10 = 1.0f;
        }
        this.fillY = f10;
        return this;
    }

    public Container<T> height(float f10) {
        height(Value.Fixed.valueOf(f10));
        return this;
    }

    public Container<T> width(float f10) {
        width(Value.Fixed.valueOf(f10));
        return this;
    }

    public Container<T> pad(Value value, Value value2, Value value3, Value value4) {
        if (value == null) {
            throw new IllegalArgumentException("top cannot be null.");
        }
        if (value2 == null) {
            throw new IllegalArgumentException("left cannot be null.");
        }
        if (value3 == null) {
            throw new IllegalArgumentException("bottom cannot be null.");
        }
        if (value4 != null) {
            this.padTop = value;
            this.padLeft = value2;
            this.padBottom = value3;
            this.padRight = value4;
            return this;
        }
        throw new IllegalArgumentException("right cannot be null.");
    }

    public Container<T> fill(boolean z10) {
        float f10 = 0.0f;
        this.fillX = z10 ? 1.0f : 0.0f;
        if (z10) {
            f10 = 1.0f;
        }
        this.fillY = f10;
        return this;
    }

    public Container<T> maxSize(float f10) {
        maxSize(Value.Fixed.valueOf(f10));
        return this;
    }

    public Container<T> minSize(float f10) {
        minSize(Value.Fixed.valueOf(f10));
        return this;
    }

    public Container<T> prefSize(float f10, float f11) {
        prefSize(Value.Fixed.valueOf(f10), Value.Fixed.valueOf(f11));
        return this;
    }

    public Container<T> size(Value value, Value value2) {
        if (value == null) {
            throw new IllegalArgumentException("width cannot be null.");
        }
        if (value2 != null) {
            this.minWidth = value;
            this.minHeight = value2;
            this.prefWidth = value;
            this.prefHeight = value2;
            this.maxWidth = value;
            this.maxHeight = value2;
            return this;
        }
        throw new IllegalArgumentException("height cannot be null.");
    }

    public Container(T t10) {
        this();
        setActor(t10);
    }

    public Container<T> maxSize(float f10, float f11) {
        maxSize(Value.Fixed.valueOf(f10), Value.Fixed.valueOf(f11));
        return this;
    }

    public Container<T> minSize(float f10, float f11) {
        minSize(Value.Fixed.valueOf(f10), Value.Fixed.valueOf(f11));
        return this;
    }

    public Container<T> prefSize(float f10) {
        prefSize(Value.Fixed.valueOf(f10));
        return this;
    }

    public Container<T> pad(float f10) {
        Value.Fixed fixedValueOf = Value.Fixed.valueOf(f10);
        this.padTop = fixedValueOf;
        this.padLeft = fixedValueOf;
        this.padBottom = fixedValueOf;
        this.padRight = fixedValueOf;
        return this;
    }

    public Container<T> size(float f10) {
        size(Value.Fixed.valueOf(f10));
        return this;
    }

    public Container<T> size(float f10, float f11) {
        size(Value.Fixed.valueOf(f10), Value.Fixed.valueOf(f11));
        return this;
    }

    public Container<T> pad(float f10, float f11, float f12, float f13) {
        this.padTop = Value.Fixed.valueOf(f10);
        this.padLeft = Value.Fixed.valueOf(f11);
        this.padBottom = Value.Fixed.valueOf(f12);
        this.padRight = Value.Fixed.valueOf(f13);
        return this;
    }
}
