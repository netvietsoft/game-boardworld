package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class Tooltip<T extends Actor> extends InputListener {
    static Vector2 tmp = new Vector2();
    boolean always;
    final Container<T> container;
    boolean instant;
    private final TooltipManager manager;
    Actor targetActor;
    boolean touchIndependent;

    public class a extends Container {
        public a(Actor actor) {
            super(actor);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
        public void act(float f10) {
            super.act(f10);
            Actor actor = Tooltip.this.targetActor;
            if (actor == null || actor.getStage() != null) {
                return;
            }
            remove();
        }
    }

    public Tooltip(T t10) {
        this(t10, TooltipManager.getInstance());
    }

    private void setContainerPosition(Actor actor, float f10, float f11) {
        this.targetActor = actor;
        Stage stage = actor.getStage();
        if (stage == null) {
            return;
        }
        this.container.setSize(this.manager.maxWidth, 2.1474836E9f);
        this.container.validate();
        Container<T> container = this.container;
        container.width(container.getActor().getWidth());
        this.container.pack();
        TooltipManager tooltipManager = this.manager;
        float f12 = tooltipManager.offsetX;
        float f13 = tooltipManager.offsetY;
        float f14 = tooltipManager.edgeDistance;
        float f15 = f10 + f12;
        Vector2 vector2LocalToStageCoordinates = actor.localToStageCoordinates(tmp.set(f15, (f11 - f13) - this.container.getHeight()));
        if (vector2LocalToStageCoordinates.f33322y < f14) {
            vector2LocalToStageCoordinates = actor.localToStageCoordinates(tmp.set(f15, f11 + f13));
        }
        if (vector2LocalToStageCoordinates.f33321x < f14) {
            vector2LocalToStageCoordinates.f33321x = f14;
        }
        if (vector2LocalToStageCoordinates.f33321x + this.container.getWidth() > stage.getWidth() - f14) {
            vector2LocalToStageCoordinates.f33321x = (stage.getWidth() - f14) - this.container.getWidth();
        }
        if (vector2LocalToStageCoordinates.f33322y + this.container.getHeight() > stage.getHeight() - f14) {
            vector2LocalToStageCoordinates.f33322y = (stage.getHeight() - f14) - this.container.getHeight();
        }
        this.container.setPosition(vector2LocalToStageCoordinates.f33321x, vector2LocalToStageCoordinates.f33322y);
        Vector2 vector2LocalToStageCoordinates2 = actor.localToStageCoordinates(tmp.set(actor.getWidth() / 2.0f, actor.getHeight() / 2.0f));
        vector2LocalToStageCoordinates2.sub(this.container.getX(), this.container.getY());
        this.container.setOrigin(vector2LocalToStageCoordinates2.f33321x, vector2LocalToStageCoordinates2.f33322y);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void enter(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
        if (i10 != -1) {
            return;
        }
        if (this.touchIndependent && g.f64390d.d()) {
            return;
        }
        Actor listenerActor = inputEvent.getListenerActor();
        if (actor == null || !actor.isDescendantOf(listenerActor)) {
            setContainerPosition(listenerActor, f10, f11);
            this.manager.enter(this);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void exit(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
        if (actor == null || !actor.isDescendantOf(inputEvent.getListenerActor())) {
            hide();
        }
    }

    public T getActor() {
        return (T) this.container.getActor();
    }

    public Container<T> getContainer() {
        return this.container;
    }

    public TooltipManager getManager() {
        return this.manager;
    }

    public void hide() {
        this.manager.hide(this);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public boolean mouseMoved(InputEvent inputEvent, float f10, float f11) {
        if (this.container.hasParent()) {
            return false;
        }
        setContainerPosition(inputEvent.getListenerActor(), f10, f11);
        return true;
    }

    public void setActor(T t10) {
        this.container.setActor(t10);
    }

    public void setAlways(boolean z10) {
        this.always = z10;
    }

    public void setInstant(boolean z10) {
        this.instant = z10;
    }

    public void setTouchIndependent(boolean z10) {
        this.touchIndependent = z10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
        if (this.instant) {
            this.container.toFront();
            return false;
        }
        this.manager.touchDown(this);
        return false;
    }

    public Tooltip(T t10, TooltipManager tooltipManager) {
        this.manager = tooltipManager;
        a aVar = new a(t10);
        this.container = aVar;
        aVar.setTouchable(Touchable.disabled);
    }
}
