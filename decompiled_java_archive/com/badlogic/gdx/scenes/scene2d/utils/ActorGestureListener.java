package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.EventListener;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
/* JADX INFO: loaded from: classes3.dex */
public class ActorGestureListener implements EventListener {
    static final Vector2 tmpCoords = new Vector2();
    static final Vector2 tmpCoords2 = new Vector2();
    Actor actor;
    private final k3.a detector;
    InputEvent event;
    Actor touchDownTarget;

    public class a extends k3.a.b {
        private final Vector2 initialPointer1 = new Vector2();
        private final Vector2 initialPointer2 = new Vector2();
        private final Vector2 pointer1 = new Vector2();
        private final Vector2 pointer2 = new Vector2();

        public a() {
        }

        private void stageToLocalAmount(Vector2 vector2) {
            ActorGestureListener.this.actor.stageToLocalCoordinates(vector2);
            vector2.sub(ActorGestureListener.this.actor.stageToLocalCoordinates(ActorGestureListener.tmpCoords2.set(0.0f, 0.0f)));
        }

        @Override // k3.a.b, k3.a.c
        public boolean fling(float f10, float f11, int i10) {
            Vector2 vector2 = ActorGestureListener.tmpCoords;
            stageToLocalAmount(vector2.set(f10, f11));
            ActorGestureListener actorGestureListener = ActorGestureListener.this;
            actorGestureListener.fling(actorGestureListener.event, vector2.f33321x, vector2.f33322y, i10);
            return true;
        }

        @Override // k3.a.b, k3.a.c
        public boolean longPress(float f10, float f11) {
            Actor actor = ActorGestureListener.this.actor;
            Vector2 vector2 = ActorGestureListener.tmpCoords;
            actor.stageToLocalCoordinates(vector2.set(f10, f11));
            ActorGestureListener actorGestureListener = ActorGestureListener.this;
            return actorGestureListener.longPress(actorGestureListener.actor, vector2.f33321x, vector2.f33322y);
        }

        @Override // k3.a.b, k3.a.c
        public boolean pan(float f10, float f11, float f12, float f13) {
            Vector2 vector2 = ActorGestureListener.tmpCoords;
            stageToLocalAmount(vector2.set(f12, f13));
            float f14 = vector2.f33321x;
            float f15 = vector2.f33322y;
            ActorGestureListener.this.actor.stageToLocalCoordinates(vector2.set(f10, f11));
            ActorGestureListener actorGestureListener = ActorGestureListener.this;
            actorGestureListener.pan(actorGestureListener.event, vector2.f33321x, vector2.f33322y, f14, f15);
            return true;
        }

        @Override // k3.a.b, k3.a.c
        public boolean panStop(float f10, float f11, int i10, int i11) {
            Actor actor = ActorGestureListener.this.actor;
            Vector2 vector2 = ActorGestureListener.tmpCoords;
            actor.stageToLocalCoordinates(vector2.set(f10, f11));
            ActorGestureListener actorGestureListener = ActorGestureListener.this;
            actorGestureListener.panStop(actorGestureListener.event, vector2.f33321x, vector2.f33322y, i10, i11);
            return true;
        }

        @Override // k3.a.b, k3.a.c
        public boolean pinch(Vector2 vector2, Vector2 vector3, Vector2 vector4, Vector2 vector5) {
            ActorGestureListener.this.actor.stageToLocalCoordinates(this.initialPointer1.set(vector2));
            ActorGestureListener.this.actor.stageToLocalCoordinates(this.initialPointer2.set(vector3));
            ActorGestureListener.this.actor.stageToLocalCoordinates(this.pointer1.set(vector4));
            ActorGestureListener.this.actor.stageToLocalCoordinates(this.pointer2.set(vector5));
            ActorGestureListener actorGestureListener = ActorGestureListener.this;
            actorGestureListener.pinch(actorGestureListener.event, this.initialPointer1, this.initialPointer2, this.pointer1, this.pointer2);
            return true;
        }

        @Override // k3.a.b, k3.a.c
        public boolean tap(float f10, float f11, int i10, int i11) {
            Actor actor = ActorGestureListener.this.actor;
            Vector2 vector2 = ActorGestureListener.tmpCoords;
            actor.stageToLocalCoordinates(vector2.set(f10, f11));
            ActorGestureListener actorGestureListener = ActorGestureListener.this;
            actorGestureListener.tap(actorGestureListener.event, vector2.f33321x, vector2.f33322y, i10, i11);
            return true;
        }

        @Override // k3.a.b, k3.a.c
        public boolean zoom(float f10, float f11) {
            ActorGestureListener actorGestureListener = ActorGestureListener.this;
            actorGestureListener.zoom(actorGestureListener.event, f10, f11);
            return true;
        }
    }

    public static /* synthetic */ class b {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type;

        static {
            int[] iArr = new int[InputEvent.Type.values().length];
            $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type = iArr;
            try {
                iArr[InputEvent.Type.touchDown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.touchUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[InputEvent.Type.touchDragged.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ActorGestureListener() {
        this(20.0f, 0.4f, 1.1f, 2.1474836E9f);
    }

    public void fling(InputEvent inputEvent, float f10, float f11, int i10) {
    }

    public k3.a getGestureDetector() {
        return this.detector;
    }

    public Actor getTouchDownTarget() {
        return this.touchDownTarget;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.EventListener
    public boolean handle(Event event) {
        ActorGestureListener actorGestureListener;
        if (!(event instanceof InputEvent)) {
            return false;
        }
        InputEvent inputEvent = (InputEvent) event;
        int i10 = b.$SwitchMap$com$badlogic$gdx$scenes$scene2d$InputEvent$Type[inputEvent.getType().ordinal()];
        if (i10 == 1) {
            this.actor = inputEvent.getListenerActor();
            this.touchDownTarget = inputEvent.getTarget();
            this.detector.J(inputEvent.getStageX(), inputEvent.getStageY(), inputEvent.getPointer(), inputEvent.getButton());
            Actor actor = this.actor;
            Vector2 vector2 = tmpCoords;
            actor.stageToLocalCoordinates(vector2.set(inputEvent.getStageX(), inputEvent.getStageY()));
            touchDown(inputEvent, vector2.f33321x, vector2.f33322y, inputEvent.getPointer(), inputEvent.getButton());
            if (inputEvent.getTouchFocus()) {
                inputEvent.getStage().addTouchFocus(this, inputEvent.getListenerActor(), inputEvent.getTarget(), inputEvent.getPointer(), inputEvent.getButton());
            }
            return true;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return false;
            }
            this.event = inputEvent;
            this.actor = inputEvent.getListenerActor();
            this.detector.K(inputEvent.getStageX(), inputEvent.getStageY(), inputEvent.getPointer());
            return true;
        }
        boolean zIsTouchFocusCancel = inputEvent.isTouchFocusCancel();
        if (zIsTouchFocusCancel) {
            this.detector.G();
            actorGestureListener = this;
        } else {
            this.event = inputEvent;
            this.actor = inputEvent.getListenerActor();
            this.detector.L(inputEvent.getStageX(), inputEvent.getStageY(), inputEvent.getPointer(), inputEvent.getButton());
            Actor actor2 = this.actor;
            Vector2 vector3 = tmpCoords;
            actor2.stageToLocalCoordinates(vector3.set(inputEvent.getStageX(), inputEvent.getStageY()));
            actorGestureListener = this;
            actorGestureListener.touchUp(inputEvent, vector3.f33321x, vector3.f33322y, inputEvent.getPointer(), inputEvent.getButton());
        }
        actorGestureListener.event = null;
        actorGestureListener.actor = null;
        actorGestureListener.touchDownTarget = null;
        return !zIsTouchFocusCancel;
    }

    public boolean longPress(Actor actor, float f10, float f11) {
        return false;
    }

    public void pan(InputEvent inputEvent, float f10, float f11, float f12, float f13) {
    }

    public void panStop(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
    }

    public void pinch(InputEvent inputEvent, Vector2 vector2, Vector2 vector3, Vector2 vector4, Vector2 vector5) {
    }

    public void tap(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
    }

    public void touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
    }

    public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
    }

    public void zoom(InputEvent inputEvent, float f10, float f11) {
    }

    public ActorGestureListener(float f10, float f11, float f12, float f13) {
        this.detector = new k3.a(f10, f11, f12, f13, new a());
    }
}
