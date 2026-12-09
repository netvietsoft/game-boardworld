package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.GdxRuntimeException;
/* JADX INFO: loaded from: classes3.dex */
public class SplitPane extends WidgetGroup implements Styleable<SplitPaneStyle> {
    boolean cursorOverHandle;
    private Actor firstWidget;
    private final Rectangle firstWidgetBounds;
    final Rectangle handleBounds;
    Vector2 handlePosition;
    Vector2 lastPoint;
    float maxAmount;
    float minAmount;
    private Actor secondWidget;
    private final Rectangle secondWidgetBounds;
    float splitAmount;
    SplitPaneStyle style;
    private final Rectangle tempScissors;
    boolean vertical;

    public static class SplitPaneStyle {
        public Drawable handle;

        public SplitPaneStyle() {
        }

        public SplitPaneStyle(Drawable drawable) {
            this.handle = drawable;
        }

        public SplitPaneStyle(SplitPaneStyle splitPaneStyle) {
            this.handle = splitPaneStyle.handle;
        }
    }

    public class a extends InputListener {
        int draggingPointer = -1;

        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean mouseMoved(InputEvent inputEvent, float f10, float f11) {
            SplitPane splitPane = SplitPane.this;
            splitPane.cursorOverHandle = splitPane.handleBounds.contains(f10, f11);
            return false;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (this.draggingPointer != -1) {
                return false;
            }
            if ((i10 == 0 && i11 != 0) || !SplitPane.this.handleBounds.contains(f10, f11)) {
                return false;
            }
            this.draggingPointer = i10;
            SplitPane.this.lastPoint.set(f10, f11);
            SplitPane splitPane = SplitPane.this;
            Vector2 vector2 = splitPane.handlePosition;
            Rectangle rectangle = splitPane.handleBounds;
            vector2.set(rectangle.f33319x, rectangle.f33320y);
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (i10 != this.draggingPointer) {
                return;
            }
            SplitPane splitPane = SplitPane.this;
            Drawable drawable = splitPane.style.handle;
            if (splitPane.vertical) {
                float f12 = f11 - splitPane.lastPoint.f33322y;
                float height = splitPane.getHeight() - drawable.getMinHeight();
                Vector2 vector2 = SplitPane.this.handlePosition;
                float f13 = vector2.f33322y + f12;
                vector2.f33322y = f13;
                float fMin = Math.min(height, Math.max(0.0f, f13));
                SplitPane splitPane2 = SplitPane.this;
                splitPane2.splitAmount = 1.0f - (fMin / height);
                splitPane2.lastPoint.set(f10, f11);
            } else {
                float f14 = f10 - splitPane.lastPoint.f33321x;
                float width = splitPane.getWidth() - drawable.getMinWidth();
                Vector2 vector3 = SplitPane.this.handlePosition;
                float f15 = vector3.f33321x + f14;
                vector3.f33321x = f15;
                float fMin2 = Math.min(width, Math.max(0.0f, f15));
                SplitPane splitPane3 = SplitPane.this;
                splitPane3.splitAmount = fMin2 / width;
                splitPane3.lastPoint.set(f10, f11);
            }
            SplitPane.this.invalidate();
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 == this.draggingPointer) {
                this.draggingPointer = -1;
            }
        }
    }

    public SplitPane(Actor actor, Actor actor2, boolean z10, Skin skin) {
        StringBuilder sb = new StringBuilder();
        sb.append("default-");
        sb.append(z10 ? "vertical" : "horizontal");
        this(actor, actor2, z10, skin, sb.toString());
    }

    private void calculateHorizBoundsAndPositions() {
        Drawable drawable = this.style.handle;
        float height = getHeight();
        float width = getWidth() - drawable.getMinWidth();
        float f10 = (int) (this.splitAmount * width);
        float minWidth = drawable.getMinWidth();
        this.firstWidgetBounds.set(0.0f, 0.0f, f10, height);
        this.secondWidgetBounds.set(f10 + minWidth, 0.0f, width - f10, height);
        this.handleBounds.set(f10, 0.0f, minWidth, height);
    }

    private void calculateVertBoundsAndPositions() {
        Drawable drawable = this.style.handle;
        float width = getWidth();
        float height = getHeight();
        float minHeight = height - drawable.getMinHeight();
        float f10 = (int) (this.splitAmount * minHeight);
        float f11 = minHeight - f10;
        float minHeight2 = drawable.getMinHeight();
        this.firstWidgetBounds.set(0.0f, height - f10, width, f10);
        this.secondWidgetBounds.set(0.0f, 0.0f, width, f11);
        this.handleBounds.set(0.0f, f11, width, minHeight2);
    }

    private void initialize() {
        addListener(new a());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActor(Actor actor) {
        throw new UnsupportedOperationException("Use SplitPane#setWidget.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActorAt(int i10, Actor actor) {
        throw new UnsupportedOperationException("Use SplitPane#setWidget.");
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void addActorBefore(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException("Use SplitPane#setWidget.");
    }

    public void clampSplitAmount() {
        float fMax = this.minAmount;
        float fMin = this.maxAmount;
        if (this.vertical) {
            float height = getHeight() - this.style.handle.getMinHeight();
            Object obj = this.firstWidget;
            if (obj instanceof Layout) {
                fMax = Math.max(fMax, Math.min(((Layout) obj).getMinHeight() / height, 1.0f));
            }
            Object obj2 = this.secondWidget;
            if (obj2 instanceof Layout) {
                fMin = Math.min(fMin, 1.0f - Math.min(((Layout) obj2).getMinHeight() / height, 1.0f));
            }
        } else {
            float width = getWidth() - this.style.handle.getMinWidth();
            Object obj3 = this.firstWidget;
            if (obj3 instanceof Layout) {
                fMax = Math.max(fMax, Math.min(((Layout) obj3).getMinWidth() / width, 1.0f));
            }
            Object obj4 = this.secondWidget;
            if (obj4 instanceof Layout) {
                fMin = Math.min(fMin, 1.0f - Math.min(((Layout) obj4).getMinWidth() / width, 1.0f));
            }
        }
        if (fMax > fMin) {
            this.splitAmount = (fMax + fMin) * 0.5f;
        } else {
            this.splitAmount = Math.max(Math.min(this.splitAmount, fMin), fMax);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        Stage stage = getStage();
        if (stage == null) {
            return;
        }
        validate();
        Color color = getColor();
        float f11 = color.f32883a * f10;
        applyTransform(aVar, computeTransform());
        Actor actor = this.firstWidget;
        if (actor != null && actor.isVisible()) {
            aVar.flush();
            stage.calculateScissors(this.firstWidgetBounds, this.tempScissors);
            if (ScissorStack.pushScissors(this.tempScissors)) {
                this.firstWidget.draw(aVar, f11);
                aVar.flush();
                ScissorStack.popScissors();
            }
        }
        Actor actor2 = this.secondWidget;
        if (actor2 != null && actor2.isVisible()) {
            aVar.flush();
            stage.calculateScissors(this.secondWidgetBounds, this.tempScissors);
            if (ScissorStack.pushScissors(this.tempScissors)) {
                this.secondWidget.draw(aVar, f11);
                aVar.flush();
                ScissorStack.popScissors();
            }
        }
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, f11);
        Drawable drawable = this.style.handle;
        Rectangle rectangle = this.handleBounds;
        drawable.draw(aVar, rectangle.f33319x, rectangle.f33320y, rectangle.width, rectangle.height);
        resetTransform(aVar);
    }

    public float getMaxSplitAmount() {
        return this.maxAmount;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        Object obj = this.firstWidget;
        boolean z10 = obj instanceof Layout;
        float minHeight = 0.0f;
        float minHeight2 = z10 ? ((Layout) obj).getMinHeight() : 0.0f;
        Object obj2 = this.secondWidget;
        if (obj2 instanceof Layout) {
            minHeight = ((Layout) obj2).getMinHeight();
        }
        return !this.vertical ? Math.max(minHeight2, minHeight) : minHeight2 + this.style.handle.getMinHeight() + minHeight;
    }

    public float getMinSplitAmount() {
        return this.minAmount;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        Object obj = this.firstWidget;
        boolean z10 = obj instanceof Layout;
        float minWidth = 0.0f;
        float minWidth2 = z10 ? ((Layout) obj).getMinWidth() : 0.0f;
        Object obj2 = this.secondWidget;
        if (obj2 instanceof Layout) {
            minWidth = ((Layout) obj2).getMinWidth();
        }
        return this.vertical ? Math.max(minWidth2, minWidth) : minWidth2 + this.style.handle.getMinWidth() + minWidth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        float prefHeight;
        Actor actor = this.firstWidget;
        float prefHeight2 = 0.0f;
        if (actor == 0) {
            prefHeight = 0.0f;
        } else {
            prefHeight = actor instanceof Layout ? ((Layout) actor).getPrefHeight() : actor.getHeight();
        }
        Actor actor2 = this.secondWidget;
        if (actor2 != 0) {
            prefHeight2 = actor2 instanceof Layout ? ((Layout) actor2).getPrefHeight() : actor2.getHeight();
        }
        return !this.vertical ? Math.max(prefHeight, prefHeight2) : prefHeight + this.style.handle.getMinHeight() + prefHeight2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        float prefWidth;
        Actor actor = this.firstWidget;
        float prefWidth2 = 0.0f;
        if (actor == 0) {
            prefWidth = 0.0f;
        } else {
            prefWidth = actor instanceof Layout ? ((Layout) actor).getPrefWidth() : actor.getWidth();
        }
        Actor actor2 = this.secondWidget;
        if (actor2 != 0) {
            prefWidth2 = actor2 instanceof Layout ? ((Layout) actor2).getPrefWidth() : actor2.getWidth();
        }
        return this.vertical ? Math.max(prefWidth, prefWidth2) : prefWidth + this.style.handle.getMinWidth() + prefWidth2;
    }

    public float getSplitAmount() {
        return this.splitAmount;
    }

    public boolean isCursorOverHandle() {
        return this.cursorOverHandle;
    }

    public boolean isVertical() {
        return this.vertical;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        clampSplitAmount();
        if (this.vertical) {
            calculateVertBoundsAndPositions();
        } else {
            calculateHorizBoundsAndPositions();
        }
        Actor actor = this.firstWidget;
        if (actor != 0) {
            Rectangle rectangle = this.firstWidgetBounds;
            actor.setBounds(rectangle.f33319x, rectangle.f33320y, rectangle.width, rectangle.height);
            if (actor instanceof Layout) {
                ((Layout) actor).validate();
            }
        }
        Actor actor2 = this.secondWidget;
        if (actor2 != 0) {
            Rectangle rectangle2 = this.secondWidgetBounds;
            actor2.setBounds(rectangle2.f33319x, rectangle2.f33320y, rectangle2.width, rectangle2.height);
            if (actor2 instanceof Layout) {
                ((Layout) actor2).validate();
            }
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException("actor cannot be null.");
        }
        if (actor == this.firstWidget) {
            setFirstWidget(null);
            return true;
        }
        if (actor == this.secondWidget) {
            setSecondWidget(null);
        }
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Actor removeActorAt(int i10, boolean z10) {
        Actor actorRemoveActorAt = super.removeActorAt(i10, z10);
        if (actorRemoveActorAt == this.firstWidget) {
            super.removeActor(actorRemoveActorAt, z10);
            this.firstWidget = null;
            invalidate();
            return actorRemoveActorAt;
        }
        if (actorRemoveActorAt == this.secondWidget) {
            super.removeActor(actorRemoveActorAt, z10);
            this.secondWidget = null;
            invalidate();
        }
        return actorRemoveActorAt;
    }

    public void setFirstWidget(Actor actor) {
        Actor actor2 = this.firstWidget;
        if (actor2 != null) {
            super.removeActor(actor2);
        }
        this.firstWidget = actor;
        if (actor != null) {
            super.addActor(actor);
        }
        invalidate();
    }

    public void setMaxSplitAmount(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new GdxRuntimeException("maxAmount has to be >= 0 and <= 1");
        }
        this.maxAmount = f10;
    }

    public void setMinSplitAmount(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new GdxRuntimeException("minAmount has to be >= 0 and <= 1");
        }
        this.minAmount = f10;
    }

    public void setSecondWidget(Actor actor) {
        Actor actor2 = this.secondWidget;
        if (actor2 != null) {
            super.removeActor(actor2);
        }
        this.secondWidget = actor;
        if (actor != null) {
            super.addActor(actor);
        }
        invalidate();
    }

    public void setSplitAmount(float f10) {
        this.splitAmount = f10;
        invalidate();
    }

    public void setVertical(boolean z10) {
        if (this.vertical == z10) {
            return;
        }
        this.vertical = z10;
        invalidateHierarchy();
    }

    public SplitPane(Actor actor, Actor actor2, boolean z10, Skin skin, String str) {
        this(actor, actor2, z10, (SplitPaneStyle) skin.get(str, SplitPaneStyle.class));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public SplitPaneStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(SplitPaneStyle splitPaneStyle) {
        this.style = splitPaneStyle;
        invalidateHierarchy();
    }

    public SplitPane(Actor actor, Actor actor2, boolean z10, SplitPaneStyle splitPaneStyle) {
        this.splitAmount = 0.5f;
        this.maxAmount = 1.0f;
        this.firstWidgetBounds = new Rectangle();
        this.secondWidgetBounds = new Rectangle();
        this.handleBounds = new Rectangle();
        this.tempScissors = new Rectangle();
        this.lastPoint = new Vector2();
        this.handlePosition = new Vector2();
        this.vertical = z10;
        setStyle(splitPaneStyle);
        setFirstWidget(actor);
        setSecondWidget(actor2);
        setSize(getPrefWidth(), getPrefHeight());
        initialize();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor, boolean z10) {
        if (actor != null) {
            if (actor == this.firstWidget) {
                super.removeActor(actor, z10);
                this.firstWidget = null;
                invalidate();
                return true;
            }
            if (actor != this.secondWidget) {
                return false;
            }
            super.removeActor(actor, z10);
            this.secondWidget = null;
            invalidate();
            return true;
        }
        throw new IllegalArgumentException("actor cannot be null.");
    }
}
