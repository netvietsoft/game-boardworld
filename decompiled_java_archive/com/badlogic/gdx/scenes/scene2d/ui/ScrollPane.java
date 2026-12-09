package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.d;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener;
import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class ScrollPane extends WidgetGroup implements Styleable<ScrollPaneStyle> {
    private Actor actor;
    final Rectangle actorArea;
    private final Rectangle actorCullingArea;
    float amountX;
    float amountY;
    boolean cancelTouchFocus;
    private boolean clamp;
    boolean disableX;
    boolean disableY;
    int draggingPointer;
    float fadeAlpha;
    float fadeAlphaSeconds;
    float fadeDelay;
    float fadeDelaySeconds;
    boolean fadeScrollBars;
    boolean flickScroll;
    private ActorGestureListener flickScrollListener;
    float flingTime;
    float flingTimer;
    private boolean forceScrollX;
    private boolean forceScrollY;
    final Rectangle hKnobBounds;
    final Rectangle hScrollBounds;
    boolean hScrollOnBottom;
    final Vector2 lastPoint;
    float maxX;
    float maxY;
    private float overscrollDistance;
    private float overscrollSpeedMax;
    private float overscrollSpeedMin;
    private boolean overscrollX;
    private boolean overscrollY;
    boolean scrollBarTouch;
    boolean scrollX;
    boolean scrollY;
    private boolean scrollbarsOnTop;
    boolean smoothScrolling;
    private ScrollPaneStyle style;
    boolean touchScrollH;
    boolean touchScrollV;
    final Rectangle vKnobBounds;
    final Rectangle vScrollBounds;
    boolean vScrollOnRight;
    private boolean variableSizeKnobs;
    float velocityX;
    float velocityY;
    float visualAmountX;
    float visualAmountY;

    public static class ScrollPaneStyle {
        public Drawable background;
        public Drawable corner;
        public Drawable hScroll;
        public Drawable hScrollKnob;
        public Drawable vScroll;
        public Drawable vScrollKnob;

        public ScrollPaneStyle() {
        }

        public ScrollPaneStyle(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5) {
            this.background = drawable;
            this.hScroll = drawable2;
            this.hScrollKnob = drawable3;
            this.vScroll = drawable4;
            this.vScrollKnob = drawable5;
        }

        public ScrollPaneStyle(ScrollPaneStyle scrollPaneStyle) {
            this.background = scrollPaneStyle.background;
            this.corner = scrollPaneStyle.corner;
            this.hScroll = scrollPaneStyle.hScroll;
            this.hScrollKnob = scrollPaneStyle.hScrollKnob;
            this.vScroll = scrollPaneStyle.vScroll;
            this.vScrollKnob = scrollPaneStyle.vScrollKnob;
        }
    }

    public class a extends InputListener {
        private float handlePosition;

        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean mouseMoved(InputEvent inputEvent, float f10, float f11) {
            ScrollPane scrollPane = ScrollPane.this;
            if (scrollPane.flickScroll) {
                return false;
            }
            scrollPane.setScrollbarsVisible(true);
            return false;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            ScrollPane scrollPane = ScrollPane.this;
            if (scrollPane.draggingPointer != -1) {
                return false;
            }
            if (i10 == 0 && i11 != 0) {
                return false;
            }
            if (scrollPane.getStage() != null) {
                ScrollPane.this.getStage().setScrollFocus(ScrollPane.this);
            }
            ScrollPane scrollPane2 = ScrollPane.this;
            if (!scrollPane2.flickScroll) {
                scrollPane2.setScrollbarsVisible(true);
            }
            ScrollPane scrollPane3 = ScrollPane.this;
            if (scrollPane3.fadeAlpha == 0.0f) {
                return false;
            }
            if (scrollPane3.scrollBarTouch && scrollPane3.scrollX && scrollPane3.hScrollBounds.contains(f10, f11)) {
                inputEvent.stop();
                ScrollPane.this.setScrollbarsVisible(true);
                if (!ScrollPane.this.hKnobBounds.contains(f10, f11)) {
                    ScrollPane scrollPane4 = ScrollPane.this;
                    scrollPane4.setScrollX(scrollPane4.amountX + (scrollPane4.actorArea.width * (f10 >= scrollPane4.hKnobBounds.f33319x ? 1 : -1)));
                    return true;
                }
                ScrollPane.this.lastPoint.set(f10, f11);
                ScrollPane scrollPane5 = ScrollPane.this;
                this.handlePosition = scrollPane5.hKnobBounds.f33319x;
                scrollPane5.touchScrollH = true;
                scrollPane5.draggingPointer = i10;
                return true;
            }
            ScrollPane scrollPane6 = ScrollPane.this;
            if (!scrollPane6.scrollBarTouch || !scrollPane6.scrollY || !scrollPane6.vScrollBounds.contains(f10, f11)) {
                return false;
            }
            inputEvent.stop();
            ScrollPane.this.setScrollbarsVisible(true);
            if (!ScrollPane.this.vKnobBounds.contains(f10, f11)) {
                ScrollPane scrollPane7 = ScrollPane.this;
                scrollPane7.setScrollY(scrollPane7.amountY + (scrollPane7.actorArea.height * (f11 < scrollPane7.vKnobBounds.f33320y ? 1 : -1)));
                return true;
            }
            ScrollPane.this.lastPoint.set(f10, f11);
            ScrollPane scrollPane8 = ScrollPane.this;
            this.handlePosition = scrollPane8.vKnobBounds.f33320y;
            scrollPane8.touchScrollV = true;
            scrollPane8.draggingPointer = i10;
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            ScrollPane scrollPane = ScrollPane.this;
            if (i10 != scrollPane.draggingPointer) {
                return;
            }
            if (scrollPane.touchScrollH) {
                float f12 = this.handlePosition + (f10 - scrollPane.lastPoint.f33321x);
                this.handlePosition = f12;
                float fMax = Math.max(scrollPane.hScrollBounds.f33319x, f12);
                ScrollPane scrollPane2 = ScrollPane.this;
                Rectangle rectangle = scrollPane2.hScrollBounds;
                float fMin = Math.min((rectangle.f33319x + rectangle.width) - scrollPane2.hKnobBounds.width, fMax);
                ScrollPane scrollPane3 = ScrollPane.this;
                Rectangle rectangle2 = scrollPane3.hScrollBounds;
                float f13 = rectangle2.width - scrollPane3.hKnobBounds.width;
                if (f13 != 0.0f) {
                    scrollPane3.setScrollPercentX((fMin - rectangle2.f33319x) / f13);
                }
                ScrollPane.this.lastPoint.set(f10, f11);
                return;
            }
            if (scrollPane.touchScrollV) {
                float f14 = this.handlePosition + (f11 - scrollPane.lastPoint.f33322y);
                this.handlePosition = f14;
                float fMax2 = Math.max(scrollPane.vScrollBounds.f33320y, f14);
                ScrollPane scrollPane4 = ScrollPane.this;
                Rectangle rectangle3 = scrollPane4.vScrollBounds;
                float fMin2 = Math.min((rectangle3.f33320y + rectangle3.height) - scrollPane4.vKnobBounds.height, fMax2);
                ScrollPane scrollPane5 = ScrollPane.this;
                Rectangle rectangle4 = scrollPane5.vScrollBounds;
                float f15 = rectangle4.height - scrollPane5.vKnobBounds.height;
                if (f15 != 0.0f) {
                    scrollPane5.setScrollPercentY(1.0f - ((fMin2 - rectangle4.f33320y) / f15));
                }
                ScrollPane.this.lastPoint.set(f10, f11);
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            ScrollPane scrollPane = ScrollPane.this;
            if (i10 != scrollPane.draggingPointer) {
                return;
            }
            scrollPane.cancel();
        }
    }

    public class b extends ActorGestureListener {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener
        public void fling(InputEvent inputEvent, float f10, float f11, int i10) {
            if (Math.abs(f10) <= 150.0f || !ScrollPane.this.scrollX) {
                f10 = 0.0f;
            }
            float f12 = (Math.abs(f11) <= 150.0f || !ScrollPane.this.scrollY) ? 0.0f : -f11;
            if (f10 == 0.0f && f12 == 0.0f) {
                return;
            }
            ScrollPane scrollPane = ScrollPane.this;
            if (scrollPane.cancelTouchFocus) {
                scrollPane.cancelTouchFocus();
            }
            ScrollPane scrollPane2 = ScrollPane.this;
            scrollPane2.fling(scrollPane2.flingTime, f10, f12);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener, com.badlogic.gdx.scenes.scene2d.EventListener
        public boolean handle(Event event) {
            if (super.handle(event)) {
                if (((InputEvent) event).getType() != InputEvent.Type.touchDown) {
                    return true;
                }
                ScrollPane.this.flingTimer = 0.0f;
                return true;
            }
            if (!(event instanceof InputEvent) || !((InputEvent) event).isTouchFocusCancel()) {
                return false;
            }
            ScrollPane.this.cancel();
            return false;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ActorGestureListener
        public void pan(InputEvent inputEvent, float f10, float f11, float f12, float f13) {
            ScrollPane.this.setScrollbarsVisible(true);
            ScrollPane scrollPane = ScrollPane.this;
            if (!scrollPane.scrollX) {
                f12 = 0.0f;
            }
            if (!scrollPane.scrollY) {
                f13 = 0.0f;
            }
            scrollPane.amountX -= f12;
            scrollPane.amountY += f13;
            scrollPane.clamp();
            ScrollPane scrollPane2 = ScrollPane.this;
            if (scrollPane2.cancelTouchFocus) {
                if (f12 == 0.0f && f13 == 0.0f) {
                    return;
                }
                scrollPane2.cancelTouchFocus();
            }
        }
    }

    public class c extends InputListener {
        public c() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x002d  */
        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean scrolled(InputEvent inputEvent, float f10, float f11, float f12, float f13) {
            inputEvent.cancel();
            ScrollPane.this.setScrollbarsVisible(true);
            ScrollPane scrollPane = ScrollPane.this;
            boolean z10 = scrollPane.scrollY;
            if (!z10 && !scrollPane.scrollX) {
                return false;
            }
            if (z10) {
                if (scrollPane.scrollX || f13 != 0.0f) {
                    f13 = f12;
                    f12 = f13;
                } else {
                    f13 = f12;
                }
            } else if (scrollPane.scrollX && f12 == 0.0f) {
                f12 = f13;
            } else {
                f13 = f12;
                f12 = f13;
            }
            scrollPane.setScrollY(scrollPane.amountY + (scrollPane.getMouseWheelY() * f12));
            ScrollPane scrollPane2 = ScrollPane.this;
            scrollPane2.setScrollX(scrollPane2.amountX + (scrollPane2.getMouseWheelX() * f13));
            return true;
        }
    }

    public ScrollPane(Actor actor) {
        this(actor, new ScrollPaneStyle());
    }

    private void updateActorPosition() {
        Rectangle rectangle = this.actorArea;
        float f10 = rectangle.f33319x - (this.scrollX ? (int) this.visualAmountX : 0);
        float f11 = rectangle.f33320y - ((int) (this.scrollY ? this.maxY - this.visualAmountY : this.maxY));
        this.actor.setPosition(f10, f11);
        Object obj = this.actor;
        if (obj instanceof Cullable) {
            Rectangle rectangle2 = this.actorCullingArea;
            Rectangle rectangle3 = this.actorArea;
            rectangle2.f33319x = rectangle3.f33319x - f10;
            rectangle2.f33320y = rectangle3.f33320y - f11;
            rectangle2.width = rectangle3.width;
            rectangle2.height = rectangle3.height;
            ((Cullable) obj).setCullingArea(rectangle2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f6 A[PHI: r1
  0x01f6: PHI (r1v5 boolean) = (r1v4 boolean), (r1v6 boolean), (r1v6 boolean), (r1v6 boolean) binds: [B:71:0x0153, B:88:0x01a8, B:90:0x01ac, B:97:0x01d4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        boolean z10;
        Stage stage;
        super.act(f10);
        boolean zO = this.flickScrollListener.getGestureDetector().o();
        float f11 = this.fadeAlpha;
        boolean z11 = true;
        if (f11 <= 0.0f || !this.fadeScrollBars || zO || this.touchScrollH || this.touchScrollV) {
            z10 = false;
        } else {
            float f12 = this.fadeDelay - f10;
            this.fadeDelay = f12;
            if (f12 <= 0.0f) {
                this.fadeAlpha = Math.max(0.0f, f11 - f10);
            }
            z10 = true;
        }
        if (this.flingTimer > 0.0f) {
            setScrollbarsVisible(true);
            float f13 = this.flingTimer / this.flingTime;
            this.amountX -= (this.velocityX * f13) * f10;
            this.amountY -= (this.velocityY * f13) * f10;
            clamp();
            float f14 = this.amountX;
            float f15 = this.overscrollDistance;
            if (f14 == (-f15)) {
                this.velocityX = 0.0f;
            }
            if (f14 >= this.maxX + f15) {
                this.velocityX = 0.0f;
            }
            float f16 = this.amountY;
            if (f16 == (-f15)) {
                this.velocityY = 0.0f;
            }
            if (f16 >= this.maxY + f15) {
                this.velocityY = 0.0f;
            }
            float f17 = this.flingTimer - f10;
            this.flingTimer = f17;
            if (f17 <= 0.0f) {
                this.velocityX = 0.0f;
                this.velocityY = 0.0f;
            }
            z10 = true;
        }
        if (!this.smoothScrolling || this.flingTimer > 0.0f || zO || ((this.touchScrollH && (!this.scrollX || this.maxX / (this.hScrollBounds.width - this.hKnobBounds.width) <= this.actorArea.width * 0.1f)) || (this.touchScrollV && (!this.scrollY || this.maxY / (this.vScrollBounds.height - this.vKnobBounds.height) <= this.actorArea.height * 0.1f)))) {
            float f18 = this.visualAmountX;
            float f19 = this.amountX;
            if (f18 != f19) {
                visualScrollX(f19);
            }
            float f20 = this.visualAmountY;
            float f21 = this.amountY;
            if (f20 != f21) {
                visualScrollY(f21);
            }
        } else {
            float f22 = this.visualAmountX;
            float f23 = this.amountX;
            if (f22 != f23) {
                if (f22 < f23) {
                    visualScrollX(Math.min(f23, f22 + Math.max(f10 * 200.0f, (f23 - f22) * 7.0f * f10)));
                } else {
                    visualScrollX(Math.max(f23, f22 - Math.max(f10 * 200.0f, ((f22 - f23) * 7.0f) * f10)));
                }
                z10 = true;
            }
            float f24 = this.visualAmountY;
            float f25 = this.amountY;
            if (f24 != f25) {
                if (f24 < f25) {
                    visualScrollY(Math.min(f25, f24 + Math.max(200.0f * f10, (f25 - f24) * 7.0f * f10)));
                } else {
                    visualScrollY(Math.max(f25, f24 - Math.max(200.0f * f10, ((f24 - f25) * 7.0f) * f10)));
                }
                z10 = true;
            }
        }
        if (zO) {
            z11 = z10;
        } else {
            if (this.overscrollX && this.scrollX) {
                float f26 = this.amountX;
                if (f26 < 0.0f) {
                    setScrollbarsVisible(true);
                    float f27 = this.amountX;
                    float f28 = this.overscrollSpeedMin;
                    float f29 = f27 + ((f28 + (((this.overscrollSpeedMax - f28) * (-f27)) / this.overscrollDistance)) * f10);
                    this.amountX = f29;
                    if (f29 > 0.0f) {
                        scrollX(0.0f);
                    }
                } else if (f26 > this.maxX) {
                    setScrollbarsVisible(true);
                    float f30 = this.amountX;
                    float f31 = this.overscrollSpeedMin;
                    float f32 = this.overscrollSpeedMax - f31;
                    float f33 = this.maxX;
                    float f34 = f30 - ((f31 + ((f32 * (-(f33 - f30))) / this.overscrollDistance)) * f10);
                    this.amountX = f34;
                    if (f34 < f33) {
                        scrollX(f33);
                    }
                }
                z10 = true;
            }
            if (this.overscrollY && this.scrollY) {
                float f35 = this.amountY;
                if (f35 < 0.0f) {
                    setScrollbarsVisible(true);
                    float f36 = this.amountY;
                    float f37 = this.overscrollSpeedMin;
                    float f38 = f36 + ((f37 + (((this.overscrollSpeedMax - f37) * (-f36)) / this.overscrollDistance)) * f10);
                    this.amountY = f38;
                    if (f38 > 0.0f) {
                        scrollY(0.0f);
                    }
                } else if (f35 > this.maxY) {
                    setScrollbarsVisible(true);
                    float f39 = this.amountY;
                    float f40 = this.overscrollSpeedMin;
                    float f41 = this.overscrollSpeedMax - f40;
                    float f42 = this.maxY;
                    float f43 = f39 - ((f40 + ((f41 * (-(f42 - f39))) / this.overscrollDistance)) * f10);
                    this.amountY = f43;
                    if (f43 < f42) {
                        scrollY(f42);
                    }
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
        }
        if (z11 && (stage = getStage()) != null && stage.getActionsRequestRendering()) {
            g.f64388b.g();
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActor(Actor actor) {
        throw new UnsupportedOperationException("Use ScrollPane#setActor.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorAfter(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException("Use ScrollPane#setActor.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorAt(int i10, Actor actor) {
        throw new UnsupportedOperationException("Use ScrollPane#setActor.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorBefore(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException("Use ScrollPane#setActor.");
    }

    public void addCaptureListener() {
        addCaptureListener(new a());
    }

    public void addScrollListener() {
        addListener(new c());
    }

    public void cancel() {
        this.draggingPointer = -1;
        this.touchScrollH = false;
        this.touchScrollV = false;
        this.flickScrollListener.getGestureDetector().d();
    }

    public void cancelTouchFocus() {
        Stage stage = getStage();
        if (stage != null) {
            stage.cancelTouchFocusExcept(this.flickScrollListener, this);
        }
    }

    public void clamp() {
        float fE;
        float fE2;
        if (this.clamp) {
            if (this.overscrollX) {
                float f10 = this.amountX;
                float f11 = this.overscrollDistance;
                fE = f.e(f10, -f11, this.maxX + f11);
            } else {
                fE = f.e(this.amountX, 0.0f, this.maxX);
            }
            scrollX(fE);
            if (this.overscrollY) {
                float f12 = this.amountY;
                float f13 = this.overscrollDistance;
                fE2 = f.e(f12, -f13, this.maxY + f13);
            } else {
                fE2 = f.e(this.amountY, 0.0f, this.maxY);
            }
            scrollY(fE2);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        if (this.actor == null) {
            return;
        }
        validate();
        applyTransform(aVar, computeTransform());
        if (this.scrollX) {
            Rectangle rectangle = this.hKnobBounds;
            Rectangle rectangle2 = this.hScrollBounds;
            rectangle.f33319x = rectangle2.f33319x + ((int) ((rectangle2.width - rectangle.width) * getVisualScrollPercentX()));
        }
        if (this.scrollY) {
            Rectangle rectangle3 = this.vKnobBounds;
            Rectangle rectangle4 = this.vScrollBounds;
            rectangle3.f33320y = rectangle4.f33320y + ((int) ((rectangle4.height - rectangle3.height) * (1.0f - getVisualScrollPercentY())));
        }
        updateActorPosition();
        Color color = getColor();
        float fA = color.f32883a * f10;
        if (this.style.background != null) {
            aVar.setColor(color.f32886r, color.f32885g, color.f32884b, fA);
            this.style.background.draw(aVar, 0.0f, 0.0f, getWidth(), getHeight());
        }
        aVar.flush();
        Rectangle rectangle5 = this.actorArea;
        if (clipBegin(rectangle5.f33319x, rectangle5.f33320y, rectangle5.width, rectangle5.height)) {
            drawChildren(aVar, f10);
            aVar.flush();
            clipEnd();
        }
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, fA);
        if (this.fadeScrollBars) {
            fA *= d.f33351e.a(this.fadeAlpha / this.fadeAlphaSeconds);
        }
        drawScrollBars(aVar, color.f32886r, color.f32885g, color.f32884b, fA);
        resetTransform(aVar);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapeRenderer) {
        drawDebugBounds(shapeRenderer);
        applyTransform(shapeRenderer, computeTransform());
        Rectangle rectangle = this.actorArea;
        if (clipBegin(rectangle.f33319x, rectangle.f33320y, rectangle.width, rectangle.height)) {
            drawDebugChildren(shapeRenderer);
            shapeRenderer.flush();
            clipEnd();
        }
        resetTransform(shapeRenderer);
    }

    public void drawScrollBars(com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12, float f13) {
        Drawable drawable;
        if (f13 <= 0.0f) {
            return;
        }
        aVar.setColor(f10, f11, f12, f13);
        boolean z10 = false;
        boolean z11 = this.scrollX && this.hKnobBounds.width > 0.0f;
        if (this.scrollY && this.vKnobBounds.height > 0.0f) {
            z10 = true;
        }
        if (z11) {
            if (z10 && (drawable = this.style.corner) != null) {
                Rectangle rectangle = this.hScrollBounds;
                float f14 = rectangle.f33319x + rectangle.width;
                float f15 = rectangle.f33320y;
                Rectangle rectangle2 = this.vScrollBounds;
                drawable.draw(aVar, f14, f15, rectangle2.width, rectangle2.f33320y);
            }
            Drawable drawable2 = this.style.hScroll;
            if (drawable2 != null) {
                Rectangle rectangle3 = this.hScrollBounds;
                drawable2.draw(aVar, rectangle3.f33319x, rectangle3.f33320y, rectangle3.width, rectangle3.height);
            }
            Drawable drawable3 = this.style.hScrollKnob;
            if (drawable3 != null) {
                Rectangle rectangle4 = this.hKnobBounds;
                drawable3.draw(aVar, rectangle4.f33319x, rectangle4.f33320y, rectangle4.width, rectangle4.height);
            }
        }
        if (z10) {
            Drawable drawable4 = this.style.vScroll;
            if (drawable4 != null) {
                Rectangle rectangle5 = this.vScrollBounds;
                drawable4.draw(aVar, rectangle5.f33319x, rectangle5.f33320y, rectangle5.width, rectangle5.height);
            }
            Drawable drawable5 = this.style.vScrollKnob;
            if (drawable5 != null) {
                Rectangle rectangle6 = this.vKnobBounds;
                drawable5.draw(aVar, rectangle6.f33319x, rectangle6.f33320y, rectangle6.width, rectangle6.height);
            }
        }
    }

    public void fling(float f10, float f11, float f12) {
        this.flingTimer = f10;
        this.velocityX = f11;
        this.velocityY = f12;
    }

    public Actor getActor() {
        return this.actor;
    }

    public boolean getFadeScrollBars() {
        return this.fadeScrollBars;
    }

    public ActorGestureListener getFlickScrollListener() {
        return new b();
    }

    public float getMaxX() {
        return this.maxX;
    }

    public float getMaxY() {
        return this.maxY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        return 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        return 0.0f;
    }

    public float getMouseWheelX() {
        float f10 = this.actorArea.width;
        return Math.min(f10, Math.max(0.9f * f10, this.maxX * 0.1f) / 4.0f);
    }

    public float getMouseWheelY() {
        float f10 = this.actorArea.height;
        return Math.min(f10, Math.max(0.9f * f10, this.maxY * 0.1f) / 4.0f);
    }

    public float getOverscrollDistance() {
        return this.overscrollDistance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        float height;
        Actor actor = this.actor;
        boolean z10 = actor instanceof Layout;
        float fMax = 0.0f;
        if (z10) {
            height = ((Layout) actor).getPrefHeight();
        } else {
            height = actor != 0 ? actor.getHeight() : 0.0f;
        }
        Drawable drawable = this.style.background;
        if (drawable != null) {
            height = Math.max(height + drawable.getTopHeight() + drawable.getBottomHeight(), drawable.getMinHeight());
        }
        if (!this.scrollX) {
            return height;
        }
        Drawable drawable2 = this.style.hScrollKnob;
        if (drawable2 != null) {
            fMax = drawable2.getMinHeight();
        }
        Drawable drawable3 = this.style.hScroll;
        if (drawable3 != null) {
            fMax = Math.max(fMax, drawable3.getMinHeight());
        }
        return height + fMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        float width;
        Actor actor = this.actor;
        boolean z10 = actor instanceof Layout;
        float fMax = 0.0f;
        if (z10) {
            width = ((Layout) actor).getPrefWidth();
        } else {
            width = actor != 0 ? actor.getWidth() : 0.0f;
        }
        Drawable drawable = this.style.background;
        if (drawable != null) {
            width = Math.max(width + drawable.getLeftWidth() + drawable.getRightWidth(), drawable.getMinWidth());
        }
        if (!this.scrollY) {
            return width;
        }
        Drawable drawable2 = this.style.vScrollKnob;
        if (drawable2 != null) {
            fMax = drawable2.getMinWidth();
        }
        Drawable drawable3 = this.style.vScroll;
        if (drawable3 != null) {
            fMax = Math.max(fMax, drawable3.getMinWidth());
        }
        return width + fMax;
    }

    public float getScrollBarHeight() {
        boolean z10 = this.scrollX;
        float minHeight = 0.0f;
        if (!z10) {
            return 0.0f;
        }
        Drawable drawable = this.style.hScrollKnob;
        if (drawable != null) {
            minHeight = drawable.getMinHeight();
        }
        Drawable drawable2 = this.style.hScroll;
        return drawable2 != null ? Math.max(minHeight, drawable2.getMinHeight()) : minHeight;
    }

    public float getScrollBarWidth() {
        boolean z10 = this.scrollY;
        float minWidth = 0.0f;
        if (!z10) {
            return 0.0f;
        }
        Drawable drawable = this.style.vScrollKnob;
        if (drawable != null) {
            minWidth = drawable.getMinWidth();
        }
        Drawable drawable2 = this.style.vScroll;
        return drawable2 != null ? Math.max(minWidth, drawable2.getMinWidth()) : minWidth;
    }

    public float getScrollHeight() {
        return this.actorArea.height;
    }

    public float getScrollPercentX() {
        float f10 = this.maxX;
        return f10 == 0.0f ? 0.0f : f.e(this.amountX / f10, 0.0f, 1.0f);
    }

    public float getScrollPercentY() {
        float f10 = this.maxY;
        return f10 == 0.0f ? 0.0f : f.e(this.amountY / f10, 0.0f, 1.0f);
    }

    public float getScrollWidth() {
        return this.actorArea.width;
    }

    public float getScrollX() {
        return this.amountX;
    }

    public float getScrollY() {
        return this.amountY;
    }

    public boolean getVariableSizeKnobs() {
        return this.variableSizeKnobs;
    }

    public float getVelocityX() {
        return this.velocityX;
    }

    public float getVelocityY() {
        return this.velocityY;
    }

    public float getVisualScrollPercentX() {
        float f10 = this.maxX;
        return f10 == 0.0f ? 0.0f : f.e(this.visualAmountX / f10, 0.0f, 1.0f);
    }

    public float getVisualScrollPercentY() {
        float f10 = this.maxY;
        return f10 == 0.0f ? 0.0f : f.e(this.visualAmountY / f10, 0.0f, 1.0f);
    }

    public float getVisualScrollX() {
        return !this.scrollX ? 0.0f : this.visualAmountX;
    }

    public float getVisualScrollY() {
        return !this.scrollY ? 0.0f : this.visualAmountY;
    }

    @Deprecated
    public Actor getWidget() {
        return this.actor;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public Actor hit(float f10, float f11, boolean z10) {
        if (f10 < 0.0f || f10 >= getWidth() || f11 < 0.0f || f11 >= getHeight()) {
            return null;
        }
        return (z10 && getTouchable() == Touchable.enabled && isVisible() && ((this.scrollX && this.touchScrollH && this.hScrollBounds.contains(f10, f11)) || (this.scrollY && this.touchScrollV && this.vScrollBounds.contains(f10, f11)))) ? this : super.hit(f10, f11, z10);
    }

    public boolean isBottomEdge() {
        return !this.scrollY || this.amountY >= this.maxY;
    }

    public boolean isDragging() {
        return this.draggingPointer != -1;
    }

    public boolean isFlinging() {
        return this.flingTimer > 0.0f;
    }

    public boolean isForceScrollX() {
        return this.forceScrollX;
    }

    public boolean isForceScrollY() {
        return this.forceScrollY;
    }

    public boolean isLeftEdge() {
        return !this.scrollX || this.amountX <= 0.0f;
    }

    public boolean isPanning() {
        return this.flickScrollListener.getGestureDetector().o();
    }

    public boolean isRightEdge() {
        return !this.scrollX || this.amountX >= this.maxX;
    }

    public boolean isScrollX() {
        return this.scrollX;
    }

    public boolean isScrollY() {
        return this.scrollY;
    }

    public boolean isScrollingDisabledX() {
        return this.disableX;
    }

    public boolean isScrollingDisabledY() {
        return this.disableY;
    }

    public boolean isTopEdge() {
        return !this.scrollY || this.amountY <= 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float bottomHeight;
        float minWidth;
        float rightWidth;
        float topHeight;
        float width;
        float height;
        Drawable drawable;
        ScrollPaneStyle scrollPaneStyle = this.style;
        Drawable drawable2 = scrollPaneStyle.background;
        Drawable drawable3 = scrollPaneStyle.hScrollKnob;
        Drawable drawable4 = scrollPaneStyle.vScrollKnob;
        if (drawable2 != null) {
            minWidth = drawable2.getLeftWidth();
            rightWidth = drawable2.getRightWidth();
            topHeight = drawable2.getTopHeight();
            bottomHeight = drawable2.getBottomHeight();
        } else {
            bottomHeight = 0.0f;
            minWidth = 0.0f;
            rightWidth = 0.0f;
            topHeight = 0.0f;
        }
        float width2 = getWidth();
        float height2 = getHeight() - topHeight;
        this.actorArea.set(minWidth, bottomHeight, (width2 - minWidth) - rightWidth, height2 - bottomHeight);
        if (this.actor == null) {
            return;
        }
        float minHeight = drawable3 != null ? drawable3.getMinHeight() : 0.0f;
        Drawable drawable5 = this.style.hScroll;
        if (drawable5 != null) {
            minHeight = Math.max(minHeight, drawable5.getMinHeight());
        }
        float minWidth2 = drawable4 != null ? drawable4.getMinWidth() : 0.0f;
        Drawable drawable6 = this.style.vScroll;
        if (drawable6 != null) {
            minWidth2 = Math.max(minWidth2, drawable6.getMinWidth());
        }
        Actor actor = this.actor;
        if (actor instanceof Layout) {
            Layout layout = (Layout) actor;
            width = layout.getPrefWidth();
            height = layout.getPrefHeight();
        } else {
            width = actor.getWidth();
            height = this.actor.getHeight();
        }
        boolean z10 = this.forceScrollX || (width > this.actorArea.width && !this.disableX);
        this.scrollX = z10;
        boolean z11 = this.forceScrollY || (height > this.actorArea.height && !this.disableY);
        this.scrollY = z11;
        if (this.scrollbarsOnTop) {
            drawable = drawable4;
        } else {
            if (z11) {
                Rectangle rectangle = this.actorArea;
                float f10 = rectangle.width - minWidth2;
                rectangle.width = f10;
                drawable = drawable4;
                if (!this.vScrollOnRight) {
                    rectangle.f33319x += minWidth2;
                }
                if (!z10 && width > f10 && !this.disableX) {
                    this.scrollX = true;
                }
            } else {
                drawable = drawable4;
            }
            if (this.scrollX) {
                Rectangle rectangle2 = this.actorArea;
                float f11 = rectangle2.height - minHeight;
                rectangle2.height = f11;
                if (this.hScrollOnBottom) {
                    rectangle2.f33320y += minHeight;
                }
                if (!z11 && height > f11 && !this.disableY) {
                    this.scrollY = true;
                    rectangle2.width -= minWidth2;
                    if (!this.vScrollOnRight) {
                        rectangle2.f33319x += minWidth2;
                    }
                }
            }
        }
        float fMax = this.disableX ? this.actorArea.width : Math.max(this.actorArea.width, width);
        float fMax2 = this.disableY ? this.actorArea.height : Math.max(this.actorArea.height, height);
        Rectangle rectangle3 = this.actorArea;
        float f12 = fMax - rectangle3.width;
        this.maxX = f12;
        this.maxY = fMax2 - rectangle3.height;
        scrollX(f.e(this.amountX, 0.0f, f12));
        scrollY(f.e(this.amountY, 0.0f, this.maxY));
        if (this.scrollX) {
            if (drawable3 != null) {
                this.hScrollBounds.set(this.scrollbarsOnTop ? minWidth : this.actorArea.f33319x, this.hScrollOnBottom ? bottomHeight : height2 - minHeight, this.actorArea.width, minHeight);
                if (this.scrollY && this.scrollbarsOnTop) {
                    Rectangle rectangle4 = this.hScrollBounds;
                    rectangle4.width -= minWidth2;
                    if (!this.vScrollOnRight) {
                        rectangle4.f33319x += minWidth2;
                    }
                }
                if (this.variableSizeKnobs) {
                    this.hKnobBounds.width = Math.max(drawable3.getMinWidth(), (int) ((this.hScrollBounds.width * this.actorArea.width) / fMax));
                } else {
                    this.hKnobBounds.width = drawable3.getMinWidth();
                }
                Rectangle rectangle5 = this.hKnobBounds;
                if (rectangle5.width > fMax) {
                    rectangle5.width = 0.0f;
                }
                rectangle5.height = drawable3.getMinHeight();
                Rectangle rectangle6 = this.hKnobBounds;
                Rectangle rectangle7 = this.hScrollBounds;
                rectangle6.f33319x = rectangle7.f33319x + ((int) ((rectangle7.width - rectangle6.width) * getScrollPercentX()));
                this.hKnobBounds.f33320y = this.hScrollBounds.f33320y;
            } else {
                this.hScrollBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.hKnobBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
        if (this.scrollY) {
            if (drawable != null) {
                float f13 = this.vScrollOnRight ? (width2 - rightWidth) - minWidth2 : minWidth;
                if (!this.scrollbarsOnTop) {
                    bottomHeight = this.actorArea.f33320y;
                }
                this.vScrollBounds.set(f13, bottomHeight, minWidth2, this.actorArea.height);
                if (this.scrollX && this.scrollbarsOnTop) {
                    Rectangle rectangle8 = this.vScrollBounds;
                    rectangle8.height -= minHeight;
                    if (this.hScrollOnBottom) {
                        rectangle8.f33320y += minHeight;
                    }
                }
                this.vKnobBounds.width = drawable.getMinWidth();
                if (this.variableSizeKnobs) {
                    this.vKnobBounds.height = Math.max(drawable.getMinHeight(), (int) ((this.vScrollBounds.height * this.actorArea.height) / fMax2));
                } else {
                    this.vKnobBounds.height = drawable.getMinHeight();
                }
                Rectangle rectangle9 = this.vKnobBounds;
                if (rectangle9.height > fMax2) {
                    rectangle9.height = 0.0f;
                }
                if (this.vScrollOnRight) {
                    minWidth = (width2 - rightWidth) - drawable.getMinWidth();
                }
                rectangle9.f33319x = minWidth;
                Rectangle rectangle10 = this.vKnobBounds;
                Rectangle rectangle11 = this.vScrollBounds;
                rectangle10.f33320y = rectangle11.f33320y + ((int) ((rectangle11.height - rectangle10.height) * (1.0f - getScrollPercentY())));
            } else {
                this.vScrollBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.vKnobBounds.set(0.0f, 0.0f, 0.0f, 0.0f);
            }
        }
        updateActorPosition();
        Actor actor2 = this.actor;
        if (actor2 instanceof Layout) {
            actor2.setSize(fMax, fMax2);
            ((Layout) this.actor).validate();
        }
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

    public void scrollTo(float f10, float f11, float f12, float f13) {
        scrollTo(f10, f11, f12, f13, false, false);
    }

    public void scrollX(float f10) {
        this.amountX = f10;
    }

    public void scrollY(float f10) {
        this.amountY = f10;
    }

    public void setActor(Actor actor) {
        Actor actor2 = this.actor;
        if (actor2 == this) {
            throw new IllegalArgumentException("actor cannot be the ScrollPane.");
        }
        if (actor2 != null) {
            super.removeActor(actor2);
        }
        this.actor = actor;
        if (actor != null) {
            super.addActor(actor);
        }
    }

    public void setCancelTouchFocus(boolean z10) {
        this.cancelTouchFocus = z10;
    }

    public void setClamp(boolean z10) {
        this.clamp = z10;
    }

    public void setFadeScrollBars(boolean z10) {
        if (this.fadeScrollBars == z10) {
            return;
        }
        this.fadeScrollBars = z10;
        if (!z10) {
            this.fadeAlpha = this.fadeAlphaSeconds;
        }
        invalidate();
    }

    public void setFlickScroll(boolean z10) {
        if (this.flickScroll == z10) {
            return;
        }
        this.flickScroll = z10;
        if (z10) {
            addListener(this.flickScrollListener);
        } else {
            removeListener(this.flickScrollListener);
        }
        invalidate();
    }

    public void setFlickScrollTapSquareSize(float f10) {
        this.flickScrollListener.getGestureDetector().I(f10);
    }

    public void setFlingTime(float f10) {
        this.flingTime = f10;
    }

    public void setForceScroll(boolean z10, boolean z11) {
        this.forceScrollX = z10;
        this.forceScrollY = z11;
    }

    public void setOverscroll(boolean z10, boolean z11) {
        this.overscrollX = z10;
        this.overscrollY = z11;
    }

    public void setScrollBarPositions(boolean z10, boolean z11) {
        this.hScrollOnBottom = z10;
        this.vScrollOnRight = z11;
    }

    public void setScrollBarTouch(boolean z10) {
        this.scrollBarTouch = z10;
    }

    public void setScrollPercentX(float f10) {
        scrollX(this.maxX * f.e(f10, 0.0f, 1.0f));
    }

    public void setScrollPercentY(float f10) {
        scrollY(this.maxY * f.e(f10, 0.0f, 1.0f));
    }

    public void setScrollX(float f10) {
        scrollX(f.e(f10, 0.0f, this.maxX));
    }

    public void setScrollY(float f10) {
        scrollY(f.e(f10, 0.0f, this.maxY));
    }

    public void setScrollbarsOnTop(boolean z10) {
        this.scrollbarsOnTop = z10;
        invalidate();
    }

    public void setScrollbarsVisible(boolean z10) {
        if (z10) {
            this.fadeAlpha = this.fadeAlphaSeconds;
            this.fadeDelay = this.fadeDelaySeconds;
        } else {
            this.fadeAlpha = 0.0f;
            this.fadeDelay = 0.0f;
        }
    }

    public void setScrollingDisabled(boolean z10, boolean z11) {
        if (z10 == this.disableX && z11 == this.disableY) {
            return;
        }
        this.disableX = z10;
        this.disableY = z11;
        invalidate();
    }

    public void setSmoothScrolling(boolean z10) {
        this.smoothScrolling = z10;
    }

    public void setVariableSizeKnobs(boolean z10) {
        this.variableSizeKnobs = z10;
    }

    public void setVelocityX(float f10) {
        this.velocityX = f10;
    }

    public void setVelocityY(float f10) {
        this.velocityY = f10;
    }

    @Deprecated
    public void setWidget(Actor actor) {
        setActor(actor);
    }

    public void setupFadeScrollBars(float f10, float f11) {
        this.fadeAlphaSeconds = f10;
        this.fadeDelaySeconds = f11;
    }

    public void setupOverscroll(float f10, float f11, float f12) {
        this.overscrollDistance = f10;
        this.overscrollSpeedMin = f11;
        this.overscrollSpeedMax = f12;
    }

    public void updateVisualScroll() {
        this.visualAmountX = this.amountX;
        this.visualAmountY = this.amountY;
    }

    public void visualScrollX(float f10) {
        this.visualAmountX = f10;
    }

    public void visualScrollY(float f10) {
        this.visualAmountY = f10;
    }

    public ScrollPane(Actor actor, Skin skin) {
        this(actor, (ScrollPaneStyle) skin.get(ScrollPaneStyle.class));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public ScrollPaneStyle getStyle() {
        return this.style;
    }

    public void scrollTo(float f10, float f11, float f12, float f13, boolean z10, boolean z11) {
        validate();
        scrollX(f.e(z10 ? f10 + ((f12 - this.actorArea.width) / 2.0f) : f.e(this.amountX, f10, (f12 + f10) - this.actorArea.width), 0.0f, this.maxX));
        float f14 = this.amountY;
        float f15 = this.maxY - f11;
        scrollY(f.e(z11 ? f15 + ((this.actorArea.height + f13) / 2.0f) : f.e(f14, f13 + f15, f15 + this.actorArea.height), 0.0f, this.maxY));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(ScrollPaneStyle scrollPaneStyle) {
        if (scrollPaneStyle == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = scrollPaneStyle;
        invalidateHierarchy();
    }

    public ScrollPane(Actor actor, Skin skin, String str) {
        this(actor, (ScrollPaneStyle) skin.get(str, ScrollPaneStyle.class));
    }

    public ScrollPane(Actor actor, ScrollPaneStyle scrollPaneStyle) {
        this.actorArea = new Rectangle();
        this.hScrollBounds = new Rectangle();
        this.hKnobBounds = new Rectangle();
        this.vScrollBounds = new Rectangle();
        this.vKnobBounds = new Rectangle();
        this.actorCullingArea = new Rectangle();
        this.vScrollOnRight = true;
        this.hScrollOnBottom = true;
        this.lastPoint = new Vector2();
        this.fadeScrollBars = true;
        this.smoothScrolling = true;
        this.scrollBarTouch = true;
        this.fadeAlphaSeconds = 1.0f;
        this.fadeDelaySeconds = 1.0f;
        this.cancelTouchFocus = true;
        this.flickScroll = true;
        this.flingTime = 1.0f;
        this.overscrollX = true;
        this.overscrollY = true;
        this.overscrollDistance = 50.0f;
        this.overscrollSpeedMin = 30.0f;
        this.overscrollSpeedMax = 200.0f;
        this.clamp = true;
        this.variableSizeKnobs = true;
        this.draggingPointer = -1;
        if (scrollPaneStyle != null) {
            this.style = scrollPaneStyle;
            setActor(actor);
            setSize(150.0f, 150.0f);
            addCaptureListener();
            ActorGestureListener flickScrollListener = getFlickScrollListener();
            this.flickScrollListener = flickScrollListener;
            addListener(flickScrollListener);
            addScrollListener();
            return;
        }
        throw new IllegalArgumentException("style cannot be null.");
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
}
