package com.badlogic.gdx.scenes.scene2d.actions;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.EventListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.f0;
import com.badlogic.gdx.utils.g0;
/* JADX INFO: loaded from: classes3.dex */
public class Actions {
    public static final g0 ACTION_POOLS = new g0();

    static {
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.a
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new AddAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.c
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new AddListenerAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.k
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new AfterAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.m
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new AlphaAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.n
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new ColorAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.o
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new DelayAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.p
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new FloatAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.q
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new IntAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.r
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new LayoutAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.s
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new MoveByAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.l
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new MoveToAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.t
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new ParallelAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.u
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new RemoveAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.v
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new RemoveActorAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.w
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new RemoveListenerAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.x
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new RepeatAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.y
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new RotateByAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.z
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new RotateToAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.a0
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new RunnableAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.b
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new ScaleByAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.d
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new ScaleToAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.e
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new SequenceAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.f
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new SizeByAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.g
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new SizeToAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.h
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new TimeScaleAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.i
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new TouchableAction();
            }
        });
        registerAction(new com.badlogic.gdx.utils.l.a() { // from class: com.badlogic.gdx.scenes.scene2d.actions.j
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new VisibleAction();
            }
        });
    }

    public static <T extends Action> T action(Class<T> cls) {
        f0 f0VarE = ACTION_POOLS.e(cls);
        if (f0VarE != null) {
            T t10 = (T) f0VarE.obtain();
            t10.setPool(f0VarE);
            return t10;
        }
        throw new GdxRuntimeException("No action pool registered for type " + cls + ". Register it with Actions#registerAction.");
    }

    public static AddAction addAction(Action action) {
        AddAction addAction = (AddAction) action(AddAction.class);
        addAction.setAction(action);
        return addAction;
    }

    public static AddListenerAction addListener(EventListener eventListener, boolean z10) {
        AddListenerAction addListenerAction = (AddListenerAction) action(AddListenerAction.class);
        addListenerAction.setListener(eventListener);
        addListenerAction.setCapture(z10);
        return addListenerAction;
    }

    public static AfterAction after(Action action) {
        AfterAction afterAction = (AfterAction) action(AfterAction.class);
        afterAction.setAction(action);
        return afterAction;
    }

    public static AlphaAction alpha(float f10) {
        return alpha(f10, 0.0f, null);
    }

    public static ColorAction color(Color color) {
        return color(color, 0.0f, null);
    }

    public static DelayAction delay(float f10) {
        DelayAction delayAction = (DelayAction) action(DelayAction.class);
        delayAction.setDuration(f10);
        return delayAction;
    }

    public static AlphaAction fadeIn(float f10) {
        return alpha(1.0f, f10, null);
    }

    public static AlphaAction fadeOut(float f10) {
        return alpha(0.0f, f10, null);
    }

    public static RepeatAction forever(Action action) {
        RepeatAction repeatAction = (RepeatAction) action(RepeatAction.class);
        repeatAction.setCount(-1);
        repeatAction.setAction(action);
        return repeatAction;
    }

    public static VisibleAction hide() {
        return visible(false);
    }

    public static LayoutAction layout(boolean z10) {
        LayoutAction layoutAction = (LayoutAction) action(LayoutAction.class);
        layoutAction.setLayoutEnabled(z10);
        return layoutAction;
    }

    public static MoveByAction moveBy(float f10, float f11) {
        return moveBy(f10, f11, 0.0f, null);
    }

    public static MoveToAction moveTo(float f10, float f11) {
        return moveTo(f10, f11, 0.0f, null);
    }

    public static MoveToAction moveToAligned(float f10, float f11, int i10) {
        return moveToAligned(f10, f11, i10, 0.0f, null);
    }

    public static ParallelAction parallel(Action action) {
        ParallelAction parallelAction = (ParallelAction) action(ParallelAction.class);
        parallelAction.addAction(action);
        return parallelAction;
    }

    public static <T extends Action> void registerAction(com.badlogic.gdx.utils.l.a<T> aVar) {
        ACTION_POOLS.a(aVar);
    }

    public static RemoveAction removeAction(Action action) {
        RemoveAction removeAction = (RemoveAction) action(RemoveAction.class);
        removeAction.setAction(action);
        return removeAction;
    }

    public static RemoveActorAction removeActor() {
        return (RemoveActorAction) action(RemoveActorAction.class);
    }

    public static RemoveListenerAction removeListener(EventListener eventListener, boolean z10) {
        RemoveListenerAction removeListenerAction = (RemoveListenerAction) action(RemoveListenerAction.class);
        removeListenerAction.setListener(eventListener);
        removeListenerAction.setCapture(z10);
        return removeListenerAction;
    }

    public static RepeatAction repeat(int i10, Action action) {
        RepeatAction repeatAction = (RepeatAction) action(RepeatAction.class);
        repeatAction.setCount(i10);
        repeatAction.setAction(action);
        return repeatAction;
    }

    public static RotateByAction rotateBy(float f10) {
        return rotateBy(f10, 0.0f, null);
    }

    public static RotateToAction rotateTo(float f10) {
        return rotateTo(f10, 0.0f, null);
    }

    public static RunnableAction run(Runnable runnable) {
        RunnableAction runnableAction = (RunnableAction) action(RunnableAction.class);
        runnableAction.setRunnable(runnable);
        return runnableAction;
    }

    public static ScaleByAction scaleBy(float f10, float f11) {
        return scaleBy(f10, f11, 0.0f, null);
    }

    public static ScaleToAction scaleTo(float f10, float f11) {
        return scaleTo(f10, f11, 0.0f, null);
    }

    public static SequenceAction sequence(Action action) {
        SequenceAction sequenceAction = (SequenceAction) action(SequenceAction.class);
        sequenceAction.addAction(action);
        return sequenceAction;
    }

    public static VisibleAction show() {
        return visible(true);
    }

    public static SizeByAction sizeBy(float f10, float f11) {
        return sizeBy(f10, f11, 0.0f, null);
    }

    public static SizeToAction sizeTo(float f10, float f11) {
        return sizeTo(f10, f11, 0.0f, null);
    }

    public static Action targeting(Actor actor, Action action) {
        action.setTarget(actor);
        return action;
    }

    public static TimeScaleAction timeScale(float f10, Action action) {
        TimeScaleAction timeScaleAction = (TimeScaleAction) action(TimeScaleAction.class);
        timeScaleAction.setScale(f10);
        timeScaleAction.setAction(action);
        return timeScaleAction;
    }

    public static TouchableAction touchable(Touchable touchable) {
        TouchableAction touchableAction = (TouchableAction) action(TouchableAction.class);
        touchableAction.setTouchable(touchable);
        return touchableAction;
    }

    public static VisibleAction visible(boolean z10) {
        VisibleAction visibleAction = (VisibleAction) action(VisibleAction.class);
        visibleAction.setVisible(z10);
        return visibleAction;
    }

    public static AlphaAction alpha(float f10, float f11) {
        return alpha(f10, f11, null);
    }

    public static ColorAction color(Color color, float f10) {
        return color(color, f10, null);
    }

    public static AlphaAction fadeIn(float f10, com.badlogic.gdx.math.d dVar) {
        AlphaAction alphaAction = (AlphaAction) action(AlphaAction.class);
        alphaAction.setAlpha(1.0f);
        alphaAction.setDuration(f10);
        alphaAction.setInterpolation(dVar);
        return alphaAction;
    }

    public static AlphaAction fadeOut(float f10, com.badlogic.gdx.math.d dVar) {
        AlphaAction alphaAction = (AlphaAction) action(AlphaAction.class);
        alphaAction.setAlpha(0.0f);
        alphaAction.setDuration(f10);
        alphaAction.setInterpolation(dVar);
        return alphaAction;
    }

    public static MoveByAction moveBy(float f10, float f11, float f12) {
        return moveBy(f10, f11, f12, null);
    }

    public static MoveToAction moveTo(float f10, float f11, float f12) {
        return moveTo(f10, f11, f12, null);
    }

    public static MoveToAction moveToAligned(float f10, float f11, int i10, float f12) {
        return moveToAligned(f10, f11, i10, f12, null);
    }

    public static RemoveActorAction removeActor(Actor actor) {
        RemoveActorAction removeActorAction = (RemoveActorAction) action(RemoveActorAction.class);
        removeActorAction.setTarget(actor);
        return removeActorAction;
    }

    public static RotateByAction rotateBy(float f10, float f11) {
        return rotateBy(f10, f11, null);
    }

    public static RotateToAction rotateTo(float f10, float f11) {
        return rotateTo(f10, f11, null);
    }

    public static ScaleByAction scaleBy(float f10, float f11, float f12) {
        return scaleBy(f10, f11, f12, null);
    }

    public static ScaleToAction scaleTo(float f10, float f11, float f12) {
        return scaleTo(f10, f11, f12, null);
    }

    public static SizeByAction sizeBy(float f10, float f11, float f12) {
        return sizeBy(f10, f11, f12, null);
    }

    public static SizeToAction sizeTo(float f10, float f11, float f12) {
        return sizeTo(f10, f11, f12, null);
    }

    public static AddAction addAction(Action action, Actor actor) {
        AddAction addAction = (AddAction) action(AddAction.class);
        addAction.setTarget(actor);
        addAction.setAction(action);
        return addAction;
    }

    public static AlphaAction alpha(float f10, float f11, com.badlogic.gdx.math.d dVar) {
        AlphaAction alphaAction = (AlphaAction) action(AlphaAction.class);
        alphaAction.setAlpha(f10);
        alphaAction.setDuration(f11);
        alphaAction.setInterpolation(dVar);
        return alphaAction;
    }

    public static ColorAction color(Color color, float f10, com.badlogic.gdx.math.d dVar) {
        ColorAction colorAction = (ColorAction) action(ColorAction.class);
        colorAction.setEndColor(color);
        colorAction.setDuration(f10);
        colorAction.setInterpolation(dVar);
        return colorAction;
    }

    public static DelayAction delay(float f10, Action action) {
        DelayAction delayAction = (DelayAction) action(DelayAction.class);
        delayAction.setDuration(f10);
        delayAction.setAction(action);
        return delayAction;
    }

    public static MoveByAction moveBy(float f10, float f11, float f12, com.badlogic.gdx.math.d dVar) {
        MoveByAction moveByAction = (MoveByAction) action(MoveByAction.class);
        moveByAction.setAmount(f10, f11);
        moveByAction.setDuration(f12);
        moveByAction.setInterpolation(dVar);
        return moveByAction;
    }

    public static MoveToAction moveTo(float f10, float f11, float f12, com.badlogic.gdx.math.d dVar) {
        MoveToAction moveToAction = (MoveToAction) action(MoveToAction.class);
        moveToAction.setPosition(f10, f11);
        moveToAction.setDuration(f12);
        moveToAction.setInterpolation(dVar);
        return moveToAction;
    }

    public static MoveToAction moveToAligned(float f10, float f11, int i10, float f12, com.badlogic.gdx.math.d dVar) {
        MoveToAction moveToAction = (MoveToAction) action(MoveToAction.class);
        moveToAction.setPosition(f10, f11, i10);
        moveToAction.setDuration(f12);
        moveToAction.setInterpolation(dVar);
        return moveToAction;
    }

    public static ParallelAction parallel(Action action, Action action2) {
        ParallelAction parallelAction = (ParallelAction) action(ParallelAction.class);
        parallelAction.addAction(action);
        parallelAction.addAction(action2);
        return parallelAction;
    }

    public static RemoveAction removeAction(Action action, Actor actor) {
        RemoveAction removeAction = (RemoveAction) action(RemoveAction.class);
        removeAction.setTarget(actor);
        removeAction.setAction(action);
        return removeAction;
    }

    public static RotateByAction rotateBy(float f10, float f11, com.badlogic.gdx.math.d dVar) {
        RotateByAction rotateByAction = (RotateByAction) action(RotateByAction.class);
        rotateByAction.setAmount(f10);
        rotateByAction.setDuration(f11);
        rotateByAction.setInterpolation(dVar);
        return rotateByAction;
    }

    public static RotateToAction rotateTo(float f10, float f11, com.badlogic.gdx.math.d dVar) {
        RotateToAction rotateToAction = (RotateToAction) action(RotateToAction.class);
        rotateToAction.setRotation(f10);
        rotateToAction.setDuration(f11);
        rotateToAction.setInterpolation(dVar);
        return rotateToAction;
    }

    public static ScaleByAction scaleBy(float f10, float f11, float f12, com.badlogic.gdx.math.d dVar) {
        ScaleByAction scaleByAction = (ScaleByAction) action(ScaleByAction.class);
        scaleByAction.setAmount(f10, f11);
        scaleByAction.setDuration(f12);
        scaleByAction.setInterpolation(dVar);
        return scaleByAction;
    }

    public static ScaleToAction scaleTo(float f10, float f11, float f12, com.badlogic.gdx.math.d dVar) {
        ScaleToAction scaleToAction = (ScaleToAction) action(ScaleToAction.class);
        scaleToAction.setScale(f10, f11);
        scaleToAction.setDuration(f12);
        scaleToAction.setInterpolation(dVar);
        return scaleToAction;
    }

    public static SequenceAction sequence(Action action, Action action2) {
        SequenceAction sequenceAction = (SequenceAction) action(SequenceAction.class);
        sequenceAction.addAction(action);
        sequenceAction.addAction(action2);
        return sequenceAction;
    }

    public static SizeByAction sizeBy(float f10, float f11, float f12, com.badlogic.gdx.math.d dVar) {
        SizeByAction sizeByAction = (SizeByAction) action(SizeByAction.class);
        sizeByAction.setAmount(f10, f11);
        sizeByAction.setDuration(f12);
        sizeByAction.setInterpolation(dVar);
        return sizeByAction;
    }

    public static SizeToAction sizeTo(float f10, float f11, float f12, com.badlogic.gdx.math.d dVar) {
        SizeToAction sizeToAction = (SizeToAction) action(SizeToAction.class);
        sizeToAction.setSize(f10, f11);
        sizeToAction.setDuration(f12);
        sizeToAction.setInterpolation(dVar);
        return sizeToAction;
    }

    public static AddListenerAction addListener(EventListener eventListener, boolean z10, Actor actor) {
        AddListenerAction addListenerAction = (AddListenerAction) action(AddListenerAction.class);
        addListenerAction.setTarget(actor);
        addListenerAction.setListener(eventListener);
        addListenerAction.setCapture(z10);
        return addListenerAction;
    }

    public static RemoveListenerAction removeListener(EventListener eventListener, boolean z10, Actor actor) {
        RemoveListenerAction removeListenerAction = (RemoveListenerAction) action(RemoveListenerAction.class);
        removeListenerAction.setTarget(actor);
        removeListenerAction.setListener(eventListener);
        removeListenerAction.setCapture(z10);
        return removeListenerAction;
    }

    public static ParallelAction parallel(Action action, Action action2, Action action3) {
        ParallelAction parallelAction = (ParallelAction) action(ParallelAction.class);
        parallelAction.addAction(action);
        parallelAction.addAction(action2);
        parallelAction.addAction(action3);
        return parallelAction;
    }

    public static SequenceAction sequence(Action action, Action action2, Action action3) {
        SequenceAction sequenceAction = (SequenceAction) action(SequenceAction.class);
        sequenceAction.addAction(action);
        sequenceAction.addAction(action2);
        sequenceAction.addAction(action3);
        return sequenceAction;
    }

    public static ParallelAction parallel(Action action, Action action2, Action action3, Action action4) {
        ParallelAction parallelAction = (ParallelAction) action(ParallelAction.class);
        parallelAction.addAction(action);
        parallelAction.addAction(action2);
        parallelAction.addAction(action3);
        parallelAction.addAction(action4);
        return parallelAction;
    }

    public static SequenceAction sequence(Action action, Action action2, Action action3, Action action4) {
        SequenceAction sequenceAction = (SequenceAction) action(SequenceAction.class);
        sequenceAction.addAction(action);
        sequenceAction.addAction(action2);
        sequenceAction.addAction(action3);
        sequenceAction.addAction(action4);
        return sequenceAction;
    }

    public static ParallelAction parallel(Action action, Action action2, Action action3, Action action4, Action action5) {
        ParallelAction parallelAction = (ParallelAction) action(ParallelAction.class);
        parallelAction.addAction(action);
        parallelAction.addAction(action2);
        parallelAction.addAction(action3);
        parallelAction.addAction(action4);
        parallelAction.addAction(action5);
        return parallelAction;
    }

    public static SequenceAction sequence(Action action, Action action2, Action action3, Action action4, Action action5) {
        SequenceAction sequenceAction = (SequenceAction) action(SequenceAction.class);
        sequenceAction.addAction(action);
        sequenceAction.addAction(action2);
        sequenceAction.addAction(action3);
        sequenceAction.addAction(action4);
        sequenceAction.addAction(action5);
        return sequenceAction;
    }

    public static ParallelAction parallel(Action... actionArr) {
        ParallelAction parallelAction = (ParallelAction) action(ParallelAction.class);
        for (Action action : actionArr) {
            parallelAction.addAction(action);
        }
        return parallelAction;
    }

    public static SequenceAction sequence(Action... actionArr) {
        SequenceAction sequenceAction = (SequenceAction) action(SequenceAction.class);
        for (Action action : actionArr) {
            sequenceAction.addAction(action);
        }
        return sequenceAction;
    }

    public static ParallelAction parallel() {
        return (ParallelAction) action(ParallelAction.class);
    }

    public static SequenceAction sequence() {
        return (SequenceAction) action(SequenceAction.class);
    }
}
