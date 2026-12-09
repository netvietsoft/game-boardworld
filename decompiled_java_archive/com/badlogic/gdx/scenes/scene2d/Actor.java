package com.badlogic.gdx.scenes.scene2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;
import com.badlogic.gdx.utils.g0;
import com.badlogic.gdx.utils.l;
import com.badlogic.gdx.utils.m;
import com.badlogic.gdx.utils.n0;
import com.badlogic.gdx.utils.reflect.ClassReflection;
/* JADX INFO: loaded from: classes3.dex */
public class Actor {
    public static g0 POOLS = new g0(new l.a() { // from class: com.badlogic.gdx.scenes.scene2d.a
        @Override // com.badlogic.gdx.utils.l.a
        public final Object get() {
            return new Rectangle();
        }
    }, new l.a() { // from class: com.badlogic.gdx.scenes.scene2d.b
        @Override // com.badlogic.gdx.utils.l.a
        public final Object get() {
            return new com.badlogic.gdx.utils.b();
        }
    }, new l.a() { // from class: com.badlogic.gdx.scenes.scene2d.c
        @Override // com.badlogic.gdx.utils.l.a
        public final Object get() {
            return new com.badlogic.gdx.graphics.g2d.d();
        }
    }, new l.a() { // from class: com.badlogic.gdx.scenes.scene2d.d
        @Override // com.badlogic.gdx.utils.l.a
        public final Object get() {
            return new ChangeListener.ChangeEvent();
        }
    });
    private boolean debug;
    float height;
    private String name;
    float originX;
    float originY;
    Group parent;
    float rotation;
    private Stage stage;
    private Object userObject;
    float width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f33540x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f33541y;
    private final m<EventListener> listeners = new m<>(0);
    private final m<EventListener> captureListeners = new m<>(0);
    private final com.badlogic.gdx.utils.b<Action> actions = new com.badlogic.gdx.utils.b<>(0);
    private Touchable touchable = Touchable.enabled;
    private boolean visible = true;
    float scaleX = 1.0f;
    float scaleY = 1.0f;
    final Color color = new Color(1.0f, 1.0f, 1.0f, 1.0f);

    public void act(float f10) {
        com.badlogic.gdx.utils.b<Action> bVar = this.actions;
        if (bVar.f33589b == 0) {
            return;
        }
        Stage stage = this.stage;
        if (stage != null && stage.getActionsRequestRendering()) {
            d3.g.f64388b.g();
        }
        int i10 = 0;
        while (i10 < bVar.f33589b) {
            try {
                Action action = bVar.get(i10);
                if (action.act(f10) && i10 < bVar.f33589b) {
                    int iL = bVar.get(i10) == action ? i10 : bVar.l(action, true);
                    if (iL != -1) {
                        bVar.t(iL);
                        action.setActor(null);
                        i10--;
                    }
                }
                i10++;
            } catch (RuntimeException e10) {
                String string = toString();
                throw new RuntimeException("Actor: " + string.substring(0, Math.min(string.length(), 128)), e10);
            }
        }
    }

    public void addAction(Action action) {
        action.setActor(this);
        this.actions.a(action);
        Stage stage = this.stage;
        if (stage == null || !stage.getActionsRequestRendering()) {
            return;
        }
        d3.g.f64388b.g();
    }

    public boolean addCaptureListener(EventListener eventListener) {
        if (eventListener == null) {
            throw new IllegalArgumentException("listener cannot be null.");
        }
        if (!this.captureListeners.f(eventListener, true)) {
            this.captureListeners.a(eventListener);
        }
        return true;
    }

    public boolean addListener(EventListener eventListener) {
        if (eventListener == null) {
            throw new IllegalArgumentException("listener cannot be null.");
        }
        if (this.listeners.f(eventListener, true)) {
            return false;
        }
        this.listeners.a(eventListener);
        return true;
    }

    @Deprecated
    public boolean ancestorsVisible() {
        return ascendantsVisible();
    }

    public boolean ascendantsVisible() {
        Actor actor = this;
        while (actor.isVisible()) {
            actor = actor.parent;
            if (actor == null) {
                return true;
            }
        }
        return false;
    }

    public void clear() {
        clearActions();
        clearListeners();
    }

    public void clearActions() {
        for (int i10 = this.actions.f33589b - 1; i10 >= 0; i10--) {
            this.actions.get(i10).setActor(null);
        }
        this.actions.clear();
    }

    public void clearListeners() {
        this.listeners.clear();
        this.captureListeners.clear();
    }

    public boolean clipBegin() {
        return clipBegin(this.f33540x, this.f33541y, this.width, this.height);
    }

    public void clipEnd() {
        POOLS.c(ScissorStack.popScissors());
    }

    public Actor debug() {
        setDebug(true);
        return this;
    }

    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
    }

    public void drawDebug(ShapeRenderer shapeRenderer) {
        drawDebugBounds(shapeRenderer);
    }

    public void drawDebugBounds(ShapeRenderer shapeRenderer) {
        if (this.debug) {
            shapeRenderer.O(ShapeRenderer.ShapeType.Line);
            Stage stage = this.stage;
            if (stage != null) {
                shapeRenderer.setColor(stage.getDebugColor());
            }
            shapeRenderer.L(this.f33540x, this.f33541y, this.originX, this.originY, this.width, this.height, this.scaleX, this.scaleY, this.rotation);
        }
    }

    public boolean fire(Event event) {
        boolean zIsCancelled;
        if (event.getStage() == null) {
            event.setStage(getStage());
        }
        event.setTarget(this);
        com.badlogic.gdx.utils.b bVar = (com.badlogic.gdx.utils.b) POOLS.f(com.badlogic.gdx.utils.b.class);
        for (Group group = this.parent; group != null; group = group.parent) {
            bVar.a(group);
        }
        try {
            Object[] objArr = bVar.f33588a;
            for (int i10 = bVar.f33589b - 1; i10 >= 0; i10--) {
                ((Group) objArr[i10]).notify(event, true);
                if (event.isStopped()) {
                    zIsCancelled = event.isCancelled();
                    return zIsCancelled;
                }
            }
            notify(event, true);
            if (event.isStopped()) {
                zIsCancelled = event.isCancelled();
            } else {
                notify(event, false);
                if (event.getBubbles() && !event.isStopped()) {
                    int i11 = bVar.f33589b;
                    for (int i12 = 0; i12 < i11; i12++) {
                        ((Group) objArr[i12]).notify(event, false);
                        if (event.isStopped()) {
                            zIsCancelled = event.isCancelled();
                        }
                    }
                    zIsCancelled = event.isCancelled();
                } else {
                    zIsCancelled = event.isCancelled();
                }
            }
            return zIsCancelled;
        } finally {
            bVar.clear();
            POOLS.c(bVar);
        }
    }

    public <T extends Actor> T firstAscendant(Class<T> cls) {
        if (cls == null) {
            throw new IllegalArgumentException("actor cannot be null.");
        }
        Group group = (T) this;
        while (!ClassReflection.isInstance(cls, group)) {
            group = group.parent;
            if (group == null) {
                return null;
            }
        }
        return group;
    }

    public com.badlogic.gdx.utils.b<Action> getActions() {
        return this.actions;
    }

    public m<EventListener> getCaptureListeners() {
        return this.captureListeners;
    }

    public Color getColor() {
        return this.color;
    }

    public boolean getDebug() {
        return this.debug;
    }

    public float getHeight() {
        return this.height;
    }

    public m<EventListener> getListeners() {
        return this.listeners;
    }

    public String getName() {
        return this.name;
    }

    public float getOriginX() {
        return this.originX;
    }

    public float getOriginY() {
        return this.originY;
    }

    public Group getParent() {
        return this.parent;
    }

    public float getRight() {
        return this.f33540x + this.width;
    }

    public float getRotation() {
        return this.rotation;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    public Stage getStage() {
        return this.stage;
    }

    public float getTop() {
        return this.f33541y + this.height;
    }

    public Touchable getTouchable() {
        return this.touchable;
    }

    public Object getUserObject() {
        return this.userObject;
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.f33540x;
    }

    public float getY() {
        return this.f33541y;
    }

    public int getZIndex() {
        Group group = this.parent;
        if (group == null) {
            return -1;
        }
        return group.children.l(this, true);
    }

    public boolean hasActions() {
        return this.actions.f33589b > 0;
    }

    public boolean hasKeyboardFocus() {
        Stage stage = getStage();
        return stage != null && stage.getKeyboardFocus() == this;
    }

    public boolean hasParent() {
        return this.parent != null;
    }

    public boolean hasScrollFocus() {
        Stage stage = getStage();
        return stage != null && stage.getScrollFocus() == this;
    }

    public Actor hit(float f10, float f11, boolean z10) {
        if ((!z10 || this.touchable == Touchable.enabled) && isVisible() && f10 >= 0.0f && f10 < this.width && f11 >= 0.0f && f11 < this.height) {
            return this;
        }
        return null;
    }

    public boolean isAscendantOf(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException("actor cannot be null.");
        }
        while (actor != this) {
            actor = actor.parent;
            if (actor == null) {
                return false;
            }
        }
        return true;
    }

    public boolean isDescendantOf(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException("actor cannot be null.");
        }
        Actor actor2 = this;
        while (actor2 != actor) {
            actor2 = actor2.parent;
            if (actor2 == null) {
                return false;
            }
        }
        return true;
    }

    public boolean isTouchFocusListener() {
        Stage stage = getStage();
        if (stage == null) {
            return false;
        }
        int i10 = stage.touchFocuses.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (stage.touchFocuses.get(i11).listenerActor == this) {
                return true;
            }
        }
        return false;
    }

    public boolean isTouchFocusTarget() {
        Stage stage = getStage();
        if (stage == null) {
            return false;
        }
        int i10 = stage.touchFocuses.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (stage.touchFocuses.get(i11).target == this) {
                return true;
            }
        }
        return false;
    }

    public boolean isTouchable() {
        return this.touchable == Touchable.enabled;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public Vector2 localToActorCoordinates(Actor actor, Vector2 vector2) {
        localToStageCoordinates(vector2);
        return actor.stageToLocalCoordinates(vector2);
    }

    public Vector2 localToAscendantCoordinates(Actor actor, Vector2 vector2) {
        Actor actor2 = this;
        do {
            actor2.localToParentCoordinates(vector2);
            actor2 = actor2.parent;
            if (actor2 == actor) {
                return vector2;
            }
        } while (actor2 != null);
        throw new IllegalArgumentException("Actor is not an ascendant: " + actor);
    }

    public Vector2 localToParentCoordinates(Vector2 vector2) {
        float f10 = -this.rotation;
        float f11 = this.scaleX;
        float f12 = this.scaleY;
        float f13 = this.f33540x;
        float f14 = this.f33541y;
        if (f10 == 0.0f) {
            if (f11 == 1.0f && f12 == 1.0f) {
                vector2.f33321x += f13;
                vector2.f33322y += f14;
                return vector2;
            }
            float f15 = this.originX;
            float f16 = this.originY;
            vector2.f33321x = ((vector2.f33321x - f15) * f11) + f15 + f13;
            vector2.f33322y = ((vector2.f33322y - f16) * f12) + f16 + f14;
            return vector2;
        }
        double d10 = f10 * 0.017453292f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f17 = this.originX;
        float f18 = this.originY;
        float f19 = (vector2.f33321x - f17) * f11;
        float f20 = (vector2.f33322y - f18) * f12;
        vector2.f33321x = (f19 * fCos) + (f20 * fSin) + f17 + f13;
        vector2.f33322y = (f19 * (-fSin)) + (f20 * fCos) + f18 + f14;
        return vector2;
    }

    public Vector2 localToScreenCoordinates(Vector2 vector2) {
        Stage stage = this.stage;
        return stage == null ? vector2 : stage.stageToScreenCoordinates(localToAscendantCoordinates(null, vector2));
    }

    public Vector2 localToStageCoordinates(Vector2 vector2) {
        return localToAscendantCoordinates(null, vector2);
    }

    public void moveBy(float f10, float f11) {
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        this.f33540x += f10;
        this.f33541y += f11;
        positionChanged();
    }

    public boolean notify(Event event, boolean z10) {
        if (event.getTarget() == null) {
            throw new IllegalArgumentException("The event target cannot be null.");
        }
        m<EventListener> mVar = z10 ? this.captureListeners : this.listeners;
        if (mVar.f33589b == 0) {
            return event.isCancelled();
        }
        event.setListenerActor(this);
        event.setCapture(z10);
        if (event.getStage() == null) {
            event.setStage(this.stage);
        }
        try {
            mVar.I();
            int i10 = mVar.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (mVar.get(i11).handle(event)) {
                    event.handle();
                }
            }
            mVar.J();
            return event.isCancelled();
        } catch (RuntimeException e10) {
            String string = toString();
            throw new RuntimeException("Actor: " + string.substring(0, Math.min(string.length(), 128)), e10);
        }
    }

    public Vector2 parentToLocalCoordinates(Vector2 vector2) {
        float f10 = this.rotation;
        float f11 = this.scaleX;
        float f12 = this.scaleY;
        float f13 = this.f33540x;
        float f14 = this.f33541y;
        if (f10 == 0.0f) {
            if (f11 == 1.0f && f12 == 1.0f) {
                vector2.f33321x -= f13;
                vector2.f33322y -= f14;
                return vector2;
            }
            float f15 = this.originX;
            float f16 = this.originY;
            vector2.f33321x = (((vector2.f33321x - f13) - f15) / f11) + f15;
            vector2.f33322y = (((vector2.f33322y - f14) - f16) / f12) + f16;
            return vector2;
        }
        double d10 = f10 * 0.017453292f;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f17 = this.originX;
        float f18 = this.originY;
        float f19 = (vector2.f33321x - f13) - f17;
        float f20 = (vector2.f33322y - f14) - f18;
        vector2.f33321x = (((f19 * fCos) + (f20 * fSin)) / f11) + f17;
        vector2.f33322y = (((f19 * (-fSin)) + (f20 * fCos)) / f12) + f18;
        return vector2;
    }

    public void positionChanged() {
    }

    public boolean remove() {
        Group group = this.parent;
        if (group != null) {
            return group.removeActor(this, true);
        }
        return false;
    }

    public void removeAction(Action action) {
        if (action == null || !this.actions.v(action, true)) {
            return;
        }
        action.setActor(null);
    }

    public boolean removeCaptureListener(EventListener eventListener) {
        if (eventListener != null) {
            return this.captureListeners.v(eventListener, true);
        }
        throw new IllegalArgumentException("listener cannot be null.");
    }

    public boolean removeListener(EventListener eventListener) {
        if (eventListener != null) {
            return this.listeners.v(eventListener, true);
        }
        throw new IllegalArgumentException("listener cannot be null.");
    }

    public void rotateBy(float f10) {
        if (f10 != 0.0f) {
            this.rotation = (this.rotation + f10) % 360.0f;
            rotationChanged();
        }
    }

    public void rotationChanged() {
    }

    public void scaleBy(float f10) {
        if (f10 != 0.0f) {
            this.scaleX += f10;
            this.scaleY += f10;
            scaleChanged();
        }
    }

    public void scaleChanged() {
    }

    public Vector2 screenToLocalCoordinates(Vector2 vector2) {
        Stage stage = this.stage;
        return stage == null ? vector2 : stageToLocalCoordinates(stage.screenToStageCoordinates(vector2));
    }

    public void setBounds(float f10, float f11, float f12, float f13) {
        if (this.f33540x != f10 || this.f33541y != f11) {
            this.f33540x = f10;
            this.f33541y = f11;
            positionChanged();
        }
        if (this.width == f12 && this.height == f13) {
            return;
        }
        this.width = f12;
        this.height = f13;
        sizeChanged();
    }

    public void setColor(Color color) {
        this.color.set(color);
    }

    public void setDebug(boolean z10) {
        this.debug = z10;
        if (z10) {
            Stage.debug = true;
        }
    }

    public void setHeight(float f10) {
        if (this.height != f10) {
            this.height = f10;
            sizeChanged();
        }
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrigin(float f10, float f11) {
        this.originX = f10;
        this.originY = f11;
    }

    public void setOriginX(float f10) {
        this.originX = f10;
    }

    public void setOriginY(float f10) {
        this.originY = f10;
    }

    public void setParent(Group group) {
        this.parent = group;
    }

    public void setPosition(float f10, float f11) {
        if (this.f33540x == f10 && this.f33541y == f11) {
            return;
        }
        this.f33540x = f10;
        this.f33541y = f11;
        positionChanged();
    }

    public void setRotation(float f10) {
        if (this.rotation != f10) {
            this.rotation = f10;
            rotationChanged();
        }
    }

    public void setScale(float f10) {
        if (this.scaleX == f10 && this.scaleY == f10) {
            return;
        }
        this.scaleX = f10;
        this.scaleY = f10;
        scaleChanged();
    }

    public void setScaleX(float f10) {
        if (this.scaleX != f10) {
            this.scaleX = f10;
            scaleChanged();
        }
    }

    public void setScaleY(float f10) {
        if (this.scaleY != f10) {
            this.scaleY = f10;
            scaleChanged();
        }
    }

    public void setSize(float f10, float f11) {
        if (this.width == f10 && this.height == f11) {
            return;
        }
        this.width = f10;
        this.height = f11;
        sizeChanged();
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void setTouchable(Touchable touchable) {
        this.touchable = touchable;
    }

    public void setUserObject(Object obj) {
        this.userObject = obj;
    }

    public void setVisible(boolean z10) {
        this.visible = z10;
    }

    public void setWidth(float f10) {
        if (this.width != f10) {
            this.width = f10;
            sizeChanged();
        }
    }

    public void setX(float f10) {
        if (this.f33540x != f10) {
            this.f33540x = f10;
            positionChanged();
        }
    }

    public void setY(float f10) {
        if (this.f33541y != f10) {
            this.f33541y = f10;
            positionChanged();
        }
    }

    public boolean setZIndex(int i10) {
        n0<Actor> n0Var;
        int i11;
        if (i10 < 0) {
            throw new IllegalArgumentException("ZIndex cannot be < 0.");
        }
        Group group = this.parent;
        if (group == null || (i11 = (n0Var = group.children).f33589b) <= 1) {
            return false;
        }
        int iMin = Math.min(i10, i11 - 1);
        if (n0Var.get(iMin) == this || !n0Var.v(this, true)) {
            return false;
        }
        n0Var.n(iMin, this);
        return true;
    }

    public void sizeBy(float f10) {
        if (f10 != 0.0f) {
            this.width += f10;
            this.height += f10;
            sizeChanged();
        }
    }

    public void sizeChanged() {
    }

    public Vector2 stageToLocalCoordinates(Vector2 vector2) {
        Group group = this.parent;
        if (group != null) {
            group.stageToLocalCoordinates(vector2);
        }
        parentToLocalCoordinates(vector2);
        return vector2;
    }

    public void toBack() {
        setZIndex(0);
    }

    public void toFront() {
        setZIndex(Integer.MAX_VALUE);
    }

    public String toString() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf != -1 ? name.substring(iLastIndexOf + 1) : name;
    }

    public boolean clipBegin(float f10, float f11, float f12, float f13) {
        Stage stage;
        if (f12 <= 0.0f || f13 <= 0.0f || (stage = this.stage) == null) {
            return false;
        }
        Rectangle rectangle = Rectangle.tmp;
        rectangle.f33319x = f10;
        rectangle.f33320y = f11;
        rectangle.width = f12;
        rectangle.height = f13;
        Rectangle rectangle2 = (Rectangle) POOLS.f(Rectangle.class);
        stage.calculateScissors(rectangle, rectangle2);
        if (ScissorStack.pushScissors(rectangle2)) {
            return true;
        }
        POOLS.c(rectangle2);
        return false;
    }

    public float getX(int i10) {
        float f10;
        float f11 = this.f33540x;
        if ((i10 & 16) != 0) {
            f10 = this.width;
        } else {
            if ((i10 & 8) != 0) {
                return f11;
            }
            f10 = this.width / 2.0f;
        }
        return f11 + f10;
    }

    public float getY(int i10) {
        float f10;
        float f11 = this.f33541y;
        if ((i10 & 2) != 0) {
            f10 = this.height;
        } else {
            if ((i10 & 4) != 0) {
                return f11;
            }
            f10 = this.height / 2.0f;
        }
        return f11 + f10;
    }

    public void setColor(float f10, float f11, float f12, float f13) {
        this.color.set(f10, f11, f12, f13);
    }

    public void setOrigin(int i10) {
        if ((i10 & 8) != 0) {
            this.originX = 0.0f;
        } else if ((i10 & 16) != 0) {
            this.originX = this.width;
        } else {
            this.originX = this.width / 2.0f;
        }
        if ((i10 & 4) != 0) {
            this.originY = 0.0f;
        } else if ((i10 & 2) != 0) {
            this.originY = this.height;
        } else {
            this.originY = this.height / 2.0f;
        }
    }

    public void scaleBy(float f10, float f11) {
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        this.scaleX += f10;
        this.scaleY += f11;
        scaleChanged();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:13:? A[RETURN, SYNTHETIC] */
    public void setX(float f10, int i10) {
        float f11;
        if ((i10 & 16) == 0) {
            if ((i10 & 8) == 0) {
                f11 = this.width / 2.0f;
            }
            if (this.f33540x != f10) {
                this.f33540x = f10;
                positionChanged();
            }
        }
        f11 = this.width;
        f10 -= f11;
        if (this.f33540x != f10) {
            this.f33540x = f10;
            positionChanged();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    /* JADX WARN: Code duplicated, block: B:13:? A[RETURN, SYNTHETIC] */
    public void setY(float f10, int i10) {
        float f11;
        if ((i10 & 2) == 0) {
            if ((i10 & 4) == 0) {
                f11 = this.height / 2.0f;
            }
            if (this.f33541y != f10) {
                this.f33541y = f10;
                positionChanged();
            }
        }
        f11 = this.height;
        f10 -= f11;
        if (this.f33541y != f10) {
            this.f33541y = f10;
            positionChanged();
        }
    }

    public void sizeBy(float f10, float f11) {
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        this.width += f10;
        this.height += f11;
        sizeChanged();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    /* JADX WARN: Code duplicated, block: B:18:0x0028  */
    public void setPosition(float f10, float f11, int i10) {
        float f12;
        float f13;
        if ((i10 & 16) != 0) {
            f12 = this.width;
        } else {
            if ((i10 & 8) == 0) {
                f12 = this.width / 2.0f;
            }
            if ((i10 & 2) == 0) {
                if ((i10 & 4) == 0) {
                    f13 = this.height / 2.0f;
                }
                if (this.f33540x == f10 || this.f33541y != f11) {
                    this.f33540x = f10;
                    this.f33541y = f11;
                    positionChanged();
                }
                return;
            }
            f13 = this.height;
            f11 -= f13;
            if (this.f33540x == f10) {
            }
            this.f33540x = f10;
            this.f33541y = f11;
            positionChanged();
        }
        f10 -= f12;
        if ((i10 & 2) == 0) {
            f13 = this.height;
        } else {
            if ((i10 & 4) == 0) {
                f13 = this.height / 2.0f;
            }
            if (this.f33540x == f10) {
            }
            this.f33540x = f10;
            this.f33541y = f11;
            positionChanged();
        }
        f11 -= f13;
        if (this.f33540x == f10) {
        }
        this.f33540x = f10;
        this.f33541y = f11;
        positionChanged();
    }

    public void setScale(float f10, float f11) {
        if (this.scaleX == f10 && this.scaleY == f11) {
            return;
        }
        this.scaleX = f10;
        this.scaleY = f11;
        scaleChanged();
    }
}
