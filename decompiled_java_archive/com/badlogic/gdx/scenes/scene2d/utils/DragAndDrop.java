package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.EventListener;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.b;
import com.badlogic.gdx.utils.z;
/* JADX INFO: loaded from: classes3.dex */
public class DragAndDrop {
    static final Vector2 tmpVector = new Vector2();
    private int button;
    Actor dragActor;
    Source dragSource;
    long dragValidTime;
    boolean isValidTarget;
    Payload payload;
    boolean removeDragActor;
    Target target;
    float touchOffsetX;
    float touchOffsetY;
    final b<Target> targets = new b<>(8);
    final z<Source, DragListener> sourceListeners = new z<>(8);
    private float tapSquareSize = 8.0f;
    float dragActorX = 0.0f;
    float dragActorY = 0.0f;
    int dragTime = 250;
    int activePointer = -1;
    boolean cancelTouchFocus = true;
    boolean keepWithinStage = true;

    public static class Payload {
        Actor dragActor;
        Actor invalidDragActor;
        Object object;
        Actor validDragActor;

        public Actor getDragActor() {
            return this.dragActor;
        }

        public Actor getInvalidDragActor() {
            return this.invalidDragActor;
        }

        public Object getObject() {
            return this.object;
        }

        public Actor getValidDragActor() {
            return this.validDragActor;
        }

        public void setDragActor(Actor actor) {
            this.dragActor = actor;
        }

        public void setInvalidDragActor(Actor actor) {
            this.invalidDragActor = actor;
        }

        public void setObject(Object obj) {
            this.object = obj;
        }

        public void setValidDragActor(Actor actor) {
            this.validDragActor = actor;
        }
    }

    public static abstract class Source {
        final Actor actor;

        public Source(Actor actor) {
            if (actor == null) {
                throw new IllegalArgumentException("actor cannot be null.");
            }
            this.actor = actor;
        }

        public void drag(InputEvent inputEvent, float f10, float f11, int i10) {
        }

        public abstract Payload dragStart(InputEvent inputEvent, float f10, float f11, int i10);

        public void dragStop(InputEvent inputEvent, float f10, float f11, int i10, Payload payload, Target target) {
        }

        public Actor getActor() {
            return this.actor;
        }
    }

    public static abstract class Target {
        final Actor actor;

        public Target(Actor actor) {
            if (actor == null) {
                throw new IllegalArgumentException("actor cannot be null.");
            }
            this.actor = actor;
            Stage stage = actor.getStage();
            if (stage != null && actor == stage.getRoot()) {
                throw new IllegalArgumentException("The stage root cannot be a drag and drop target.");
            }
        }

        public abstract boolean drag(Source source, Payload payload, float f10, float f11, int i10);

        public abstract void drop(Source source, Payload payload, float f10, float f11, int i10);

        public Actor getActor() {
            return this.actor;
        }

        public void reset(Source source, Payload payload) {
        }
    }

    public class a extends DragListener {
        final /* synthetic */ Source val$source;

        public a(Source source) {
            this.val$source = source;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.DragListener
        public void drag(InputEvent inputEvent, float f10, float f11, int i10) {
            float x10;
            float y10;
            Target target;
            DragAndDrop dragAndDrop = DragAndDrop.this;
            if (dragAndDrop.payload != null && i10 == dragAndDrop.activePointer) {
                this.val$source.drag(inputEvent, f10, f11, i10);
                Stage stage = inputEvent.getStage();
                Actor actor = DragAndDrop.this.dragActor;
                float f12 = 0.0f;
                if (actor != null) {
                    x10 = actor.getX();
                    y10 = actor.getY();
                    actor.setPosition(2.1474836E9f, 2.1474836E9f);
                } else {
                    x10 = 0.0f;
                    y10 = 0.0f;
                }
                float stageX = inputEvent.getStageX() + DragAndDrop.this.touchOffsetX;
                float stageY = inputEvent.getStageY() + DragAndDrop.this.touchOffsetY;
                Actor actorHit = inputEvent.getStage().hit(stageX, stageY, true);
                if (actorHit == null) {
                    actorHit = inputEvent.getStage().hit(stageX, stageY, false);
                }
                if (actor != null) {
                    actor.setPosition(x10, y10);
                }
                DragAndDrop dragAndDrop2 = DragAndDrop.this;
                dragAndDrop2.isValidTarget = false;
                Actor actor2 = null;
                if (actorHit == null) {
                    target = null;
                    break;
                }
                int i11 = dragAndDrop2.targets.f33589b;
                int i12 = 0;
                while (true) {
                    if (i12 >= i11) {
                        target = null;
                        break;
                    }
                    Target target2 = DragAndDrop.this.targets.get(i12);
                    if (target2.actor.isAscendantOf(actorHit)) {
                        target2.actor.stageToLocalCoordinates(DragAndDrop.tmpVector.set(stageX, stageY));
                        target = target2;
                        break;
                    }
                    i12++;
                }
                DragAndDrop dragAndDrop3 = DragAndDrop.this;
                Target target3 = dragAndDrop3.target;
                if (target != target3) {
                    if (target3 != null) {
                        target3.reset(this.val$source, dragAndDrop3.payload);
                    }
                    DragAndDrop.this.target = target;
                }
                if (target != null) {
                    DragAndDrop dragAndDrop4 = DragAndDrop.this;
                    Source source = this.val$source;
                    Payload payload = dragAndDrop4.payload;
                    Vector2 vector2 = DragAndDrop.tmpVector;
                    dragAndDrop4.isValidTarget = target.drag(source, payload, vector2.f33321x, vector2.f33322y, i10);
                }
                DragAndDrop dragAndDrop5 = DragAndDrop.this;
                if (dragAndDrop5.target != null) {
                    actor2 = dragAndDrop5.isValidTarget ? dragAndDrop5.payload.validDragActor : dragAndDrop5.payload.invalidDragActor;
                }
                if (actor2 == null) {
                    actor2 = dragAndDrop5.payload.dragActor;
                }
                if (actor2 != actor) {
                    if (actor != null && dragAndDrop5.removeDragActor) {
                        actor.remove();
                    }
                    DragAndDrop dragAndDrop6 = DragAndDrop.this;
                    dragAndDrop6.dragActor = actor2;
                    dragAndDrop6.removeDragActor = actor2.getStage() == null;
                    if (DragAndDrop.this.removeDragActor) {
                        stage.addActor(actor2);
                    }
                }
                if (actor2 == null) {
                    return;
                }
                float stageX2 = (inputEvent.getStageX() - actor2.getWidth()) + DragAndDrop.this.dragActorX;
                float stageY2 = inputEvent.getStageY();
                DragAndDrop dragAndDrop7 = DragAndDrop.this;
                float height = stageY2 + dragAndDrop7.dragActorY;
                if (dragAndDrop7.keepWithinStage) {
                    if (stageX2 < 0.0f) {
                        stageX2 = 0.0f;
                    }
                    if (height >= 0.0f) {
                        f12 = height;
                    }
                    if (actor2.getWidth() + stageX2 > stage.getWidth()) {
                        stageX2 = stage.getWidth() - actor2.getWidth();
                    }
                    height = actor2.getHeight() + f12 > stage.getHeight() ? stage.getHeight() - actor2.getHeight() : f12;
                }
                actor2.setPosition(stageX2, height);
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.DragListener
        public void dragStart(InputEvent inputEvent, float f10, float f11, int i10) {
            Stage stage;
            DragAndDrop dragAndDrop = DragAndDrop.this;
            if (dragAndDrop.activePointer != -1) {
                inputEvent.stop();
                return;
            }
            dragAndDrop.activePointer = i10;
            long jCurrentTimeMillis = System.currentTimeMillis();
            DragAndDrop dragAndDrop2 = DragAndDrop.this;
            dragAndDrop.dragValidTime = jCurrentTimeMillis + ((long) dragAndDrop2.dragTime);
            Source source = this.val$source;
            dragAndDrop2.dragSource = source;
            dragAndDrop2.payload = source.dragStart(inputEvent, getTouchDownX(), getTouchDownY(), i10);
            inputEvent.stop();
            DragAndDrop dragAndDrop3 = DragAndDrop.this;
            if (!dragAndDrop3.cancelTouchFocus || dragAndDrop3.payload == null || (stage = this.val$source.getActor().getStage()) == null) {
                return;
            }
            stage.cancelTouchFocusExcept(this, this.val$source.getActor());
        }

        /* JADX WARN: Code duplicated, block: B:24:0x006e  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
        @Override // com.badlogic.gdx.scenes.scene2d.utils.DragListener
        public void dragStop(InputEvent inputEvent, float f10, float f11, int i10) {
            int i11;
            Actor actor;
            DragAndDrop dragAndDrop;
            Target target;
            DragAndDrop dragAndDrop2;
            Target target2;
            DragAndDrop dragAndDrop3 = DragAndDrop.this;
            if (i10 != dragAndDrop3.activePointer) {
                return;
            }
            dragAndDrop3.activePointer = -1;
            if (dragAndDrop3.payload == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            DragAndDrop dragAndDrop4 = DragAndDrop.this;
            if (jCurrentTimeMillis >= dragAndDrop4.dragValidTime) {
                if (!dragAndDrop4.isValidTarget && dragAndDrop4.target != null) {
                    float stageX = inputEvent.getStageX() + DragAndDrop.this.touchOffsetX;
                    float stageY = inputEvent.getStageY();
                    DragAndDrop dragAndDrop5 = DragAndDrop.this;
                    float f12 = stageY + dragAndDrop5.touchOffsetY;
                    Actor actor2 = dragAndDrop5.target.actor;
                    Vector2 vector2 = DragAndDrop.tmpVector;
                    actor2.stageToLocalCoordinates(vector2.set(stageX, f12));
                    DragAndDrop dragAndDrop6 = DragAndDrop.this;
                    i11 = i10;
                    dragAndDrop6.isValidTarget = dragAndDrop6.target.drag(this.val$source, dragAndDrop6.payload, vector2.f33321x, vector2.f33322y, i10);
                }
                DragAndDrop dragAndDrop7 = DragAndDrop.this;
                actor = dragAndDrop7.dragActor;
                if (actor != null && dragAndDrop7.removeDragActor) {
                    actor.remove();
                }
                if (DragAndDrop.this.isValidTarget) {
                    float stageX2 = inputEvent.getStageX() + DragAndDrop.this.touchOffsetX;
                    float stageY2 = inputEvent.getStageY();
                    DragAndDrop dragAndDrop8 = DragAndDrop.this;
                    float f13 = stageY2 + dragAndDrop8.touchOffsetY;
                    Actor actor3 = dragAndDrop8.target.actor;
                    Vector2 vector3 = DragAndDrop.tmpVector;
                    actor3.stageToLocalCoordinates(vector3.set(stageX2, f13));
                    DragAndDrop dragAndDrop9 = DragAndDrop.this;
                    int i12 = i11;
                    dragAndDrop9.target.drop(this.val$source, dragAndDrop9.payload, vector3.f33321x, vector3.f33322y, i12);
                    i11 = i12;
                }
                Source source = this.val$source;
                dragAndDrop = DragAndDrop.this;
                Payload payload = dragAndDrop.payload;
                if (dragAndDrop.isValidTarget) {
                    target = dragAndDrop.target;
                } else {
                    target = null;
                }
                source.dragStop(inputEvent, f10, f11, i11, payload, target);
                dragAndDrop2 = DragAndDrop.this;
                target2 = dragAndDrop2.target;
                if (target2 != null) {
                    target2.reset(this.val$source, dragAndDrop2.payload);
                }
                DragAndDrop dragAndDrop10 = DragAndDrop.this;
                dragAndDrop10.dragSource = null;
                dragAndDrop10.payload = null;
                dragAndDrop10.target = null;
                dragAndDrop10.isValidTarget = false;
                dragAndDrop10.dragActor = null;
            }
            dragAndDrop4.isValidTarget = false;
            i11 = i10;
            DragAndDrop dragAndDrop11 = DragAndDrop.this;
            actor = dragAndDrop11.dragActor;
            if (actor != null) {
                actor.remove();
            }
            if (DragAndDrop.this.isValidTarget) {
                float stageX3 = inputEvent.getStageX() + DragAndDrop.this.touchOffsetX;
                float stageY3 = inputEvent.getStageY();
                DragAndDrop dragAndDrop12 = DragAndDrop.this;
                float f14 = stageY3 + dragAndDrop12.touchOffsetY;
                Actor actor4 = dragAndDrop12.target.actor;
                Vector2 vector4 = DragAndDrop.tmpVector;
                actor4.stageToLocalCoordinates(vector4.set(stageX3, f14));
                DragAndDrop dragAndDrop13 = DragAndDrop.this;
                int i13 = i11;
                dragAndDrop13.target.drop(this.val$source, dragAndDrop13.payload, vector4.f33321x, vector4.f33322y, i13);
                i11 = i13;
            }
            Source source2 = this.val$source;
            dragAndDrop = DragAndDrop.this;
            Payload payload2 = dragAndDrop.payload;
            if (dragAndDrop.isValidTarget) {
                target = dragAndDrop.target;
            } else {
                target = null;
            }
            source2.dragStop(inputEvent, f10, f11, i11, payload2, target);
            dragAndDrop2 = DragAndDrop.this;
            target2 = dragAndDrop2.target;
            if (target2 != null) {
                target2.reset(this.val$source, dragAndDrop2.payload);
            }
            DragAndDrop dragAndDrop14 = DragAndDrop.this;
            dragAndDrop14.dragSource = null;
            dragAndDrop14.payload = null;
            dragAndDrop14.target = null;
            dragAndDrop14.isValidTarget = false;
            dragAndDrop14.dragActor = null;
        }
    }

    public void addSource(Source source) {
        a aVar = new a(source);
        aVar.setTapSquareSize(this.tapSquareSize);
        aVar.setButton(this.button);
        source.actor.addCaptureListener(aVar);
        this.sourceListeners.r(source, aVar);
    }

    public void addTarget(Target target) {
        this.targets.a(target);
    }

    public void cancelTouchFocusExcept(Source source) {
        Stage stage;
        DragListener dragListenerF = this.sourceListeners.f(source);
        if (dragListenerF == null || (stage = source.getActor().getStage()) == null) {
            return;
        }
        stage.cancelTouchFocusExcept(dragListenerF, source.getActor());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void clear() {
        this.targets.clear();
        z.a<Source, DragListener> it = this.sourceListeners.d().iterator();
        while (it.hasNext()) {
            z.b next = it.next();
            ((Source) next.f33835a).actor.removeCaptureListener((EventListener) next.f33836b);
        }
        this.sourceListeners.b(8);
    }

    public Actor getDragActor() {
        return this.dragActor;
    }

    public Payload getDragPayload() {
        return this.payload;
    }

    public Source getDragSource() {
        return this.dragSource;
    }

    public int getDragTime() {
        return this.dragTime;
    }

    public boolean isDragValid() {
        return this.payload != null && System.currentTimeMillis() >= this.dragValidTime;
    }

    public boolean isDragging() {
        return this.payload != null;
    }

    public void removeSource(Source source) {
        source.actor.removeCaptureListener(this.sourceListeners.t(source));
    }

    public void removeTarget(Target target) {
        this.targets.v(target, true);
    }

    public void setButton(int i10) {
        this.button = i10;
    }

    public void setCancelTouchFocus(boolean z10) {
        this.cancelTouchFocus = z10;
    }

    public void setDragActorPosition(float f10, float f11) {
        this.dragActorX = f10;
        this.dragActorY = f11;
    }

    public void setDragTime(int i10) {
        this.dragTime = i10;
    }

    public void setKeepWithinStage(boolean z10) {
        this.keepWithinStage = z10;
    }

    public void setTapSquareSize(float f10) {
        this.tapSquareSize = f10;
    }

    public void setTouchOffset(float f10, float f11) {
        this.touchOffsetX = f10;
        this.touchOffsetY = f11;
    }
}
