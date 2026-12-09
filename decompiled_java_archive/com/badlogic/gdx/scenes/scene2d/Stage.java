package com.badlogic.gdx.scenes.scene2d;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.j;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.FocusListener;
import com.badlogic.gdx.utils.f0;
import com.badlogic.gdx.utils.g0;
import com.badlogic.gdx.utils.j0;
import com.badlogic.gdx.utils.l;
import com.badlogic.gdx.utils.n;
import com.badlogic.gdx.utils.n0;
/* JADX INFO: loaded from: classes3.dex */
public class Stage extends d3.h implements n {
    static boolean debug;
    private boolean actionsRequestRendering;
    private final com.badlogic.gdx.graphics.g2d.a batch;
    private boolean debugAll;
    private final Color debugColor;
    private boolean debugInvisible;
    private boolean debugParentUnderMouse;
    private ShapeRenderer debugShapes;
    private Table.Debug debugTableUnderMouse;
    private boolean debugUnderMouse;
    private Actor keyboardFocus;
    private Actor mouseOverActor;
    private int mouseScreenX;
    private int mouseScreenY;
    private boolean ownsBatch;
    private final Actor[] pointerOverActors;
    private final int[] pointerScreenX;
    private final int[] pointerScreenY;
    private final boolean[] pointerTouched;
    protected g0 pools;
    private Group root;
    private Actor scrollFocus;
    private final Vector2 tempCoords;
    final n0<TouchFocus> touchFocuses;
    private o3.c viewport;

    public static final class TouchFocus implements f0.a {
        int button;
        EventListener listener;
        Actor listenerActor;
        int pointer;
        Actor target;

        @Override // com.badlogic.gdx.utils.f0.a
        public void reset() {
            this.listenerActor = null;
            this.listener = null;
            this.target = null;
        }
    }

    public Stage() {
        this(new o3.b(j0.f33664g, d3.g.f64388b.getWidth(), d3.g.f64388b.getHeight(), new com.badlogic.gdx.graphics.g()), new j());
        this.ownsBatch = true;
    }

    public static /* synthetic */ TouchFocus[] d(int i10) {
        return new TouchFocus[i10];
    }

    private void disableDebug(Actor actor, Actor actor2) {
        if (actor == actor2) {
            return;
        }
        actor.setDebug(false);
        if (actor instanceof Group) {
            n0<Actor> n0Var = ((Group) actor).children;
            int i10 = n0Var.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                disableDebug(n0Var.get(i11), actor2);
            }
        }
    }

    private void drawDebug() {
        Group group;
        if (this.debugShapes == null) {
            ShapeRenderer shapeRenderer = new ShapeRenderer();
            this.debugShapes = shapeRenderer;
            shapeRenderer.P(true);
        }
        if (this.debugUnderMouse || this.debugParentUnderMouse || this.debugTableUnderMouse != Table.Debug.none) {
            screenToStageCoordinates(this.tempCoords.set(d3.g.f64390d.g(), d3.g.f64390d.i()));
            Vector2 vector2 = this.tempCoords;
            Actor actorHit = hit(vector2.f33321x, vector2.f33322y, true);
            if (actorHit == null) {
                return;
            }
            if (this.debugParentUnderMouse && (group = actorHit.parent) != null) {
                actorHit = group;
            }
            if (this.debugTableUnderMouse == Table.Debug.none) {
                actorHit.setDebug(true);
            } else {
                while (actorHit != null && !(actorHit instanceof Table)) {
                    actorHit = actorHit.parent;
                }
                if (actorHit == null) {
                    return;
                } else {
                    ((Table) actorHit).debug(this.debugTableUnderMouse);
                }
            }
            if (this.debugAll && (actorHit instanceof Group)) {
                ((Group) actorHit).debugAll();
            }
            disableDebug(this.root, actorHit);
        } else if (this.debugAll) {
            this.root.debugAll();
        }
        d3.g.f64393g.b(3042);
        this.debugShapes.E(this.viewport.c().f32909f);
        this.debugShapes.C();
        this.root.drawDebug(this.debugShapes);
        this.debugShapes.a();
        d3.g.f64393g.R(3042);
    }

    private Actor fireEnterAndExit(Actor actor, int i10, int i11, int i12) {
        screenToStageCoordinates(this.tempCoords.set(i10, i11));
        Vector2 vector2 = this.tempCoords;
        Actor actorHit = hit(vector2.f33321x, vector2.f33322y, true);
        if (actorHit == actor) {
            return actor;
        }
        if (actor != null) {
            InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
            inputEvent.setType(InputEvent.Type.exit);
            inputEvent.setStage(this);
            inputEvent.setStageX(this.tempCoords.f33321x);
            inputEvent.setStageY(this.tempCoords.f33322y);
            inputEvent.setPointer(i12);
            inputEvent.setRelatedActor(actorHit);
            actor.fire(inputEvent);
            this.pools.c(inputEvent);
        }
        if (actorHit != null) {
            InputEvent inputEvent2 = (InputEvent) this.pools.f(InputEvent.class);
            inputEvent2.setType(InputEvent.Type.enter);
            inputEvent2.setStage(this);
            inputEvent2.setStageX(this.tempCoords.f33321x);
            inputEvent2.setStageY(this.tempCoords.f33322y);
            inputEvent2.setPointer(i12);
            inputEvent2.setRelatedActor(actor);
            actorHit.fire(inputEvent2);
            this.pools.c(inputEvent2);
        }
        return actorHit;
    }

    private void fireExit(Actor actor, int i10, int i11, int i12) {
        screenToStageCoordinates(this.tempCoords.set(i10, i11));
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.exit);
        inputEvent.setStage(this);
        inputEvent.setStageX(this.tempCoords.f33321x);
        inputEvent.setStageY(this.tempCoords.f33322y);
        inputEvent.setPointer(i12);
        inputEvent.setRelatedActor(actor);
        actor.fire(inputEvent);
        this.pools.c(inputEvent);
    }

    public void act() {
        act(Math.min(d3.g.f64388b.e(), 0.033333335f));
    }

    public void actorRemoved(Actor actor) {
        int length = this.pointerOverActors.length;
        for (int i10 = 0; i10 < length; i10++) {
            Actor[] actorArr = this.pointerOverActors;
            if (actor == actorArr[i10]) {
                actorArr[i10] = null;
                fireExit(actor, this.pointerScreenX[i10], this.pointerScreenY[i10], i10);
            }
        }
        if (actor == this.mouseOverActor) {
            this.mouseOverActor = null;
            fireExit(actor, this.mouseScreenX, this.mouseScreenY, -1);
        }
    }

    public void addAction(Action action) {
        this.root.addAction(action);
    }

    public void addActor(Actor actor) {
        this.root.addActor(actor);
    }

    public boolean addCaptureListener(EventListener eventListener) {
        return this.root.addCaptureListener(eventListener);
    }

    public boolean addListener(EventListener eventListener) {
        return this.root.addListener(eventListener);
    }

    public void addTouchFocus(EventListener eventListener, Actor actor, Actor actor2, int i10, int i11) {
        TouchFocus touchFocus = (TouchFocus) this.pools.f(TouchFocus.class);
        touchFocus.listenerActor = actor;
        touchFocus.target = actor2;
        touchFocus.listener = eventListener;
        touchFocus.pointer = i10;
        touchFocus.button = i11;
        this.touchFocuses.a(touchFocus);
    }

    public void calculateScissors(Rectangle rectangle, Rectangle rectangle2) {
        ShapeRenderer shapeRenderer = this.debugShapes;
        this.viewport.b((shapeRenderer == null || !shapeRenderer.H()) ? this.batch.t() : this.debugShapes.t(), rectangle, rectangle2);
    }

    public void cancelTouchFocus(Actor actor) {
        n0<TouchFocus> n0Var = this.touchFocuses;
        TouchFocus[] touchFocusArrI = n0Var.I();
        int i10 = n0Var.f33589b;
        InputEvent inputEvent = null;
        for (int i11 = 0; i11 < i10; i11++) {
            TouchFocus touchFocus = touchFocusArrI[i11];
            if (touchFocus.listenerActor == actor && n0Var.v(touchFocus, true)) {
                if (inputEvent == null) {
                    inputEvent = (InputEvent) this.pools.f(InputEvent.class);
                    inputEvent.setType(InputEvent.Type.touchUp);
                    inputEvent.setStage(this);
                    inputEvent.setStageX(-2.1474836E9f);
                    inputEvent.setStageY(-2.1474836E9f);
                }
                inputEvent.setTarget(touchFocus.target);
                inputEvent.setListenerActor(touchFocus.listenerActor);
                inputEvent.setPointer(touchFocus.pointer);
                inputEvent.setButton(touchFocus.button);
                touchFocus.listener.handle(inputEvent);
            }
        }
        n0Var.J();
        if (inputEvent != null) {
            this.pools.c(inputEvent);
        }
    }

    public void cancelTouchFocusExcept(EventListener eventListener, Actor actor) {
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.touchUp);
        inputEvent.setStage(this);
        inputEvent.setStageX(-2.1474836E9f);
        inputEvent.setStageY(-2.1474836E9f);
        n0<TouchFocus> n0Var = this.touchFocuses;
        TouchFocus[] touchFocusArrI = n0Var.I();
        int i10 = n0Var.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            TouchFocus touchFocus = touchFocusArrI[i11];
            if ((touchFocus.listener != eventListener || touchFocus.listenerActor != actor) && n0Var.v(touchFocus, true)) {
                inputEvent.setTarget(touchFocus.target);
                inputEvent.setListenerActor(touchFocus.listenerActor);
                inputEvent.setPointer(touchFocus.pointer);
                inputEvent.setButton(touchFocus.button);
                touchFocus.listener.handle(inputEvent);
            }
        }
        n0Var.J();
        this.pools.c(inputEvent);
    }

    public void clear() {
        unfocusAll();
        this.root.clear();
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        clear();
        if (this.ownsBatch) {
            this.batch.dispose();
        }
        ShapeRenderer shapeRenderer = this.debugShapes;
        if (shapeRenderer != null) {
            shapeRenderer.dispose();
        }
    }

    public void draw() {
        com.badlogic.gdx.graphics.a aVarC = this.viewport.c();
        aVarC.c();
        if (this.root.isVisible()) {
            com.badlogic.gdx.graphics.g2d.a aVar = this.batch;
            aVar.E(aVarC.f32909f);
            aVar.C();
            this.root.draw(aVar, 1.0f);
            aVar.a();
            if (debug) {
                drawDebug();
            }
        }
    }

    public boolean getActionsRequestRendering() {
        return this.actionsRequestRendering;
    }

    public com.badlogic.gdx.utils.b<Actor> getActors() {
        return this.root.children;
    }

    public com.badlogic.gdx.graphics.g2d.a getBatch() {
        return this.batch;
    }

    public com.badlogic.gdx.graphics.a getCamera() {
        return this.viewport.c();
    }

    public Color getDebugColor() {
        return this.debugColor;
    }

    public float getHeight() {
        return this.viewport.h();
    }

    public Actor getKeyboardFocus() {
        return this.keyboardFocus;
    }

    public Group getRoot() {
        return this.root;
    }

    public Actor getScrollFocus() {
        return this.scrollFocus;
    }

    public o3.c getViewport() {
        return this.viewport;
    }

    public float getWidth() {
        return this.viewport.i();
    }

    public Actor hit(float f10, float f11, boolean z10) {
        this.root.parentToLocalCoordinates(this.tempCoords.set(f10, f11));
        Group group = this.root;
        Vector2 vector2 = this.tempCoords;
        return group.hit(vector2.f33321x, vector2.f33322y, z10);
    }

    public boolean isDebugAll() {
        return this.debugAll;
    }

    public boolean isInsideViewport(int i10, int i11) {
        int iF = this.viewport.f();
        int iE = this.viewport.e() + iF;
        int iG = this.viewport.g();
        int iD = this.viewport.d() + iG;
        int height = (d3.g.f64388b.getHeight() - 1) - i11;
        return i10 >= iF && i10 < iE && height >= iG && height < iD;
    }

    @Override // d3.h, d3.i
    public boolean keyDown(int i10) {
        Actor actor = this.keyboardFocus;
        if (actor == null) {
            actor = this.root;
        }
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.keyDown);
        inputEvent.setStage(this);
        inputEvent.setKeyCode(i10);
        actor.fire(inputEvent);
        boolean zIsHandled = inputEvent.isHandled();
        this.pools.c(inputEvent);
        return zIsHandled;
    }

    @Override // d3.h, d3.i
    public boolean keyTyped(char c10) {
        Actor actor = this.keyboardFocus;
        if (actor == null) {
            actor = this.root;
        }
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.keyTyped);
        inputEvent.setStage(this);
        inputEvent.setCharacter(c10);
        actor.fire(inputEvent);
        boolean zIsHandled = inputEvent.isHandled();
        this.pools.c(inputEvent);
        return zIsHandled;
    }

    @Override // d3.h, d3.i
    public boolean keyUp(int i10) {
        Actor actor = this.keyboardFocus;
        if (actor == null) {
            actor = this.root;
        }
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.keyUp);
        inputEvent.setStage(this);
        inputEvent.setKeyCode(i10);
        actor.fire(inputEvent);
        boolean zIsHandled = inputEvent.isHandled();
        this.pools.c(inputEvent);
        return zIsHandled;
    }

    @Override // d3.h, d3.i
    public boolean mouseMoved(int i10, int i11) {
        this.mouseScreenX = i10;
        this.mouseScreenY = i11;
        if (!isInsideViewport(i10, i11)) {
            return false;
        }
        screenToStageCoordinates(this.tempCoords.set(i10, i11));
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.mouseMoved);
        inputEvent.setStage(this);
        inputEvent.setStageX(this.tempCoords.f33321x);
        inputEvent.setStageY(this.tempCoords.f33322y);
        Vector2 vector2 = this.tempCoords;
        Actor actorHit = hit(vector2.f33321x, vector2.f33322y, true);
        if (actorHit == null) {
            actorHit = this.root;
        }
        actorHit.fire(inputEvent);
        boolean zIsHandled = inputEvent.isHandled();
        this.pools.c(inputEvent);
        return zIsHandled;
    }

    public boolean removeCaptureListener(EventListener eventListener) {
        return this.root.removeCaptureListener(eventListener);
    }

    public boolean removeListener(EventListener eventListener) {
        return this.root.removeListener(eventListener);
    }

    public void removeTouchFocus(EventListener eventListener, Actor actor, Actor actor2, int i10, int i11) {
        n0<TouchFocus> n0Var = this.touchFocuses;
        for (int i12 = n0Var.f33589b - 1; i12 >= 0; i12--) {
            TouchFocus touchFocus = n0Var.get(i12);
            if (touchFocus.listener == eventListener && touchFocus.listenerActor == actor && touchFocus.target == actor2 && touchFocus.pointer == i10 && touchFocus.button == i11) {
                n0Var.t(i12);
                this.pools.c(touchFocus);
            }
        }
    }

    public Vector2 screenToStageCoordinates(Vector2 vector2) {
        this.viewport.o(vector2);
        return vector2;
    }

    @Override // d3.h, d3.i
    public boolean scrolled(float f10, float f11) {
        Actor actor = this.scrollFocus;
        if (actor == null) {
            actor = this.root;
        }
        screenToStageCoordinates(this.tempCoords.set(this.mouseScreenX, this.mouseScreenY));
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.scrolled);
        inputEvent.setStage(this);
        inputEvent.setStageX(this.tempCoords.f33321x);
        inputEvent.setStageY(this.tempCoords.f33322y);
        inputEvent.setScrollAmountX(f10);
        inputEvent.setScrollAmountY(f11);
        actor.fire(inputEvent);
        boolean zIsHandled = inputEvent.isHandled();
        this.pools.c(inputEvent);
        return zIsHandled;
    }

    public void setActionsRequestRendering(boolean z10) {
        this.actionsRequestRendering = z10;
    }

    public void setDebugAll(boolean z10) {
        if (this.debugAll == z10) {
            return;
        }
        this.debugAll = z10;
        if (z10) {
            debug = true;
        } else {
            this.root.setDebug(false, true);
        }
    }

    public void setDebugInvisible(boolean z10) {
        this.debugInvisible = z10;
    }

    public void setDebugParentUnderMouse(boolean z10) {
        if (this.debugParentUnderMouse == z10) {
            return;
        }
        this.debugParentUnderMouse = z10;
        if (z10) {
            debug = true;
        } else {
            this.root.setDebug(false, true);
        }
    }

    public void setDebugTableUnderMouse(Table.Debug debug2) {
        if (debug2 == null) {
            debug2 = Table.Debug.none;
        }
        if (this.debugTableUnderMouse == debug2) {
            return;
        }
        this.debugTableUnderMouse = debug2;
        if (debug2 != Table.Debug.none) {
            debug = true;
        } else {
            this.root.setDebug(false, true);
        }
    }

    public void setDebugUnderMouse(boolean z10) {
        if (this.debugUnderMouse == z10) {
            return;
        }
        this.debugUnderMouse = z10;
        if (z10) {
            debug = true;
        } else {
            this.root.setDebug(false, true);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean setKeyboardFocus(Actor actor) {
        if (this.keyboardFocus == actor) {
            return true;
        }
        FocusListener.FocusEvent focusEvent = (FocusListener.FocusEvent) this.pools.f(FocusListener.FocusEvent.class);
        focusEvent.setStage(this);
        focusEvent.setType(FocusListener.FocusEvent.Type.keyboard);
        Actor actor2 = this.keyboardFocus;
        if (actor2 != null) {
            focusEvent.setFocused(false);
            focusEvent.setRelatedActor(actor);
            actor2.fire(focusEvent);
        }
        boolean zIsCancelled = focusEvent.isCancelled();
        boolean z10 = !zIsCancelled;
        if (!zIsCancelled) {
            this.keyboardFocus = actor;
            if (actor != null) {
                focusEvent.setFocused(true);
                focusEvent.setRelatedActor(actor2);
                actor.fire(focusEvent);
                boolean zIsCancelled2 = focusEvent.isCancelled();
                z10 = !zIsCancelled2;
                if (zIsCancelled2) {
                    this.keyboardFocus = actor2;
                }
            }
        }
        this.pools.c(focusEvent);
        return z10;
    }

    public void setRoot(Group group) {
        Group group2 = group.parent;
        if (group2 != null) {
            group2.removeActor(group, false);
        }
        this.root = group;
        group.setParent(null);
        group.setStage(this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean setScrollFocus(Actor actor) {
        if (this.scrollFocus == actor) {
            return true;
        }
        FocusListener.FocusEvent focusEvent = (FocusListener.FocusEvent) this.pools.f(FocusListener.FocusEvent.class);
        focusEvent.setStage(this);
        focusEvent.setType(FocusListener.FocusEvent.Type.scroll);
        Actor actor2 = this.scrollFocus;
        if (actor2 != null) {
            focusEvent.setFocused(false);
            focusEvent.setRelatedActor(actor);
            actor2.fire(focusEvent);
        }
        boolean zIsCancelled = focusEvent.isCancelled();
        boolean z10 = !zIsCancelled;
        if (!zIsCancelled) {
            this.scrollFocus = actor;
            if (actor != null) {
                focusEvent.setFocused(true);
                focusEvent.setRelatedActor(actor2);
                actor.fire(focusEvent);
                boolean zIsCancelled2 = focusEvent.isCancelled();
                z10 = !zIsCancelled2;
                if (zIsCancelled2) {
                    this.scrollFocus = actor2;
                }
            }
        }
        this.pools.c(focusEvent);
        return z10;
    }

    public void setViewport(o3.c cVar) {
        this.viewport = cVar;
    }

    public Vector2 stageToScreenCoordinates(Vector2 vector2) {
        this.viewport.j(vector2);
        vector2.f33322y = d3.g.f64388b.getHeight() - vector2.f33322y;
        return vector2;
    }

    public Vector2 toScreenCoordinates(Vector2 vector2, Matrix4 matrix4) {
        return this.viewport.n(vector2, matrix4);
    }

    @Override // d3.h, d3.i
    public boolean touchCancelled(int i10, int i11, int i12, int i13) {
        cancelTouchFocus();
        return false;
    }

    @Override // d3.h, d3.i
    public boolean touchDown(int i10, int i11, int i12, int i13) {
        if (!isInsideViewport(i10, i11)) {
            return false;
        }
        this.pointerTouched[i12] = true;
        this.pointerScreenX[i12] = i10;
        this.pointerScreenY[i12] = i11;
        screenToStageCoordinates(this.tempCoords.set(i10, i11));
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.touchDown);
        inputEvent.setStage(this);
        inputEvent.setStageX(this.tempCoords.f33321x);
        inputEvent.setStageY(this.tempCoords.f33322y);
        inputEvent.setPointer(i12);
        inputEvent.setButton(i13);
        Vector2 vector2 = this.tempCoords;
        Actor actorHit = hit(vector2.f33321x, vector2.f33322y, true);
        if (actorHit != null) {
            actorHit.fire(inputEvent);
        } else if (this.root.getTouchable() == Touchable.enabled) {
            this.root.fire(inputEvent);
        }
        boolean zIsHandled = inputEvent.isHandled();
        this.pools.c(inputEvent);
        return zIsHandled;
    }

    @Override // d3.h, d3.i
    public boolean touchDragged(int i10, int i11, int i12) {
        this.pointerScreenX[i12] = i10;
        this.pointerScreenY[i12] = i11;
        this.mouseScreenX = i10;
        this.mouseScreenY = i11;
        if (this.touchFocuses.f33589b == 0) {
            return false;
        }
        screenToStageCoordinates(this.tempCoords.set(i10, i11));
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.touchDragged);
        inputEvent.setStage(this);
        inputEvent.setStageX(this.tempCoords.f33321x);
        inputEvent.setStageY(this.tempCoords.f33322y);
        inputEvent.setPointer(i12);
        n0<TouchFocus> n0Var = this.touchFocuses;
        TouchFocus[] touchFocusArrI = n0Var.I();
        int i13 = n0Var.f33589b;
        for (int i14 = 0; i14 < i13; i14++) {
            TouchFocus touchFocus = touchFocusArrI[i14];
            if (touchFocus.pointer == i12 && n0Var.f(touchFocus, true)) {
                inputEvent.setTarget(touchFocus.target);
                inputEvent.setListenerActor(touchFocus.listenerActor);
                if (touchFocus.listener.handle(inputEvent)) {
                    inputEvent.handle();
                }
            }
        }
        n0Var.J();
        boolean zIsHandled = inputEvent.isHandled();
        this.pools.c(inputEvent);
        return zIsHandled;
    }

    @Override // d3.h, d3.i
    public boolean touchUp(int i10, int i11, int i12, int i13) {
        this.pointerTouched[i12] = false;
        this.pointerScreenX[i12] = i10;
        this.pointerScreenY[i12] = i11;
        if (this.touchFocuses.f33589b == 0) {
            return false;
        }
        screenToStageCoordinates(this.tempCoords.set(i10, i11));
        InputEvent inputEvent = (InputEvent) this.pools.f(InputEvent.class);
        inputEvent.setType(InputEvent.Type.touchUp);
        inputEvent.setStage(this);
        inputEvent.setStageX(this.tempCoords.f33321x);
        inputEvent.setStageY(this.tempCoords.f33322y);
        inputEvent.setPointer(i12);
        inputEvent.setButton(i13);
        n0<TouchFocus> n0Var = this.touchFocuses;
        TouchFocus[] touchFocusArrI = n0Var.I();
        int i14 = n0Var.f33589b;
        for (int i15 = 0; i15 < i14; i15++) {
            TouchFocus touchFocus = touchFocusArrI[i15];
            if (touchFocus.pointer == i12 && touchFocus.button == i13 && n0Var.v(touchFocus, true)) {
                inputEvent.setTarget(touchFocus.target);
                inputEvent.setListenerActor(touchFocus.listenerActor);
                if (touchFocus.listener.handle(inputEvent)) {
                    inputEvent.handle();
                }
                this.pools.c(touchFocus);
            }
        }
        n0Var.J();
        boolean zIsHandled = inputEvent.isHandled();
        this.pools.c(inputEvent);
        return zIsHandled;
    }

    public void unfocus(Actor actor) {
        cancelTouchFocus(actor);
        Actor actor2 = this.scrollFocus;
        if (actor2 != null && actor2.isDescendantOf(actor)) {
            setScrollFocus(null);
        }
        Actor actor3 = this.keyboardFocus;
        if (actor3 == null || !actor3.isDescendantOf(actor)) {
            return;
        }
        setKeyboardFocus(null);
    }

    public void unfocusAll() {
        setScrollFocus(null);
        setKeyboardFocus(null);
        cancelTouchFocus();
    }

    public void act(float f10) {
        int length = this.pointerOverActors.length;
        for (int i10 = 0; i10 < length; i10++) {
            Actor[] actorArr = this.pointerOverActors;
            Actor actor = actorArr[i10];
            if (this.pointerTouched[i10]) {
                actorArr[i10] = fireEnterAndExit(actor, this.pointerScreenX[i10], this.pointerScreenY[i10], i10);
            } else if (actor != null) {
                actorArr[i10] = null;
                fireExit(actor, this.pointerScreenX[i10], this.pointerScreenY[i10], i10);
            }
        }
        Application.ApplicationType type = d3.g.f64387a.getType();
        if (type == Application.ApplicationType.Desktop || type == Application.ApplicationType.Applet || type == Application.ApplicationType.WebGL) {
            this.mouseOverActor = fireEnterAndExit(this.mouseOverActor, this.mouseScreenX, this.mouseScreenY, -1);
        }
        this.root.act(f10);
    }

    public Stage(o3.c cVar) {
        this(cVar, new j());
        this.ownsBatch = true;
    }

    public Stage(o3.c cVar, com.badlogic.gdx.graphics.g2d.a aVar) {
        this.pools = new g0(new l.a() { // from class: com.badlogic.gdx.scenes.scene2d.f
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new InputEvent();
            }
        }, new l.a() { // from class: com.badlogic.gdx.scenes.scene2d.g
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new FocusListener.FocusEvent();
            }
        }, new l.a() { // from class: com.badlogic.gdx.scenes.scene2d.h
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new Stage.TouchFocus();
            }
        });
        this.tempCoords = new Vector2();
        this.pointerOverActors = new Actor[20];
        this.pointerTouched = new boolean[20];
        this.pointerScreenX = new int[20];
        this.pointerScreenY = new int[20];
        this.touchFocuses = new n0<>(true, 4, new com.badlogic.gdx.utils.e() { // from class: com.badlogic.gdx.scenes.scene2d.i
            @Override // com.badlogic.gdx.utils.e
            public final Object get(int i10) {
                return Stage.d(i10);
            }
        });
        this.actionsRequestRendering = true;
        this.debugTableUnderMouse = Table.Debug.none;
        this.debugColor = new Color(0.0f, 1.0f, 0.0f, 0.85f);
        if (cVar == null) {
            throw new IllegalArgumentException("viewport cannot be null.");
        }
        if (aVar != null) {
            this.viewport = cVar;
            this.batch = aVar;
            Group group = new Group();
            this.root = group;
            group.setStage(this);
            cVar.p(d3.g.f64388b.getWidth(), d3.g.f64388b.getHeight(), true);
            return;
        }
        throw new IllegalArgumentException("batch cannot be null.");
    }

    public void setDebugTableUnderMouse(boolean z10) {
        setDebugTableUnderMouse(z10 ? Table.Debug.all : Table.Debug.none);
    }

    public void cancelTouchFocus() {
        cancelTouchFocusExcept(null, null);
    }
}
