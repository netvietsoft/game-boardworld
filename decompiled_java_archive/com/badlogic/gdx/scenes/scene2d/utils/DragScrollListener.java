package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.d;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.utils.t0;

/* JADX INFO: loaded from: classes3.dex */
public class DragScrollListener extends DragListener {
    static final Vector2 tmpCoords = new Vector2();
    float padBottom;
    float padTop;
    private ScrollPane scroll;
    private t0.a scrollDown;
    private t0.a scrollUp;
    long startTime;
    d interpolation = d.E;
    float minSpeed = 15.0f;
    float maxSpeed = 75.0f;
    float tickSecs = 0.05f;
    long rampTime = 1750;

    public class a extends t0.a {
        final /* synthetic */ ScrollPane val$scroll;

        public a(ScrollPane scrollPane) {
            this.val$scroll = scrollPane;
        }

        @Override // com.badlogic.gdx.utils.t0.a, java.lang.Runnable
        public void run() {
            DragScrollListener.this.scroll(this.val$scroll.getScrollY() - DragScrollListener.this.getScrollPixels());
        }
    }

    public class b extends t0.a {
        final /* synthetic */ ScrollPane val$scroll;

        public b(ScrollPane scrollPane) {
            this.val$scroll = scrollPane;
        }

        @Override // com.badlogic.gdx.utils.t0.a, java.lang.Runnable
        public void run() {
            DragScrollListener.this.scroll(this.val$scroll.getScrollY() + DragScrollListener.this.getScrollPixels());
        }
    }

    public DragScrollListener(ScrollPane scrollPane) {
        this.scroll = scrollPane;
        this.scrollUp = new a(scrollPane);
        this.scrollDown = new b(scrollPane);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.DragListener
    public void drag(InputEvent inputEvent, float f10, float f11, int i10) {
        Actor listenerActor = inputEvent.getListenerActor();
        ScrollPane scrollPane = this.scroll;
        Vector2 vector2 = tmpCoords;
        listenerActor.localToActorCoordinates(scrollPane, vector2.set(f10, f11));
        if (isAbove(vector2.f33322y)) {
            this.scrollDown.cancel();
            if (this.scrollUp.isScheduled()) {
                return;
            }
            this.startTime = System.currentTimeMillis();
            t0.a aVar = this.scrollUp;
            float f12 = this.tickSecs;
            t0.d(aVar, f12, f12);
            return;
        }
        if (!isBelow(vector2.f33322y)) {
            this.scrollUp.cancel();
            this.scrollDown.cancel();
            return;
        }
        this.scrollUp.cancel();
        if (this.scrollDown.isScheduled()) {
            return;
        }
        this.startTime = System.currentTimeMillis();
        t0.a aVar2 = this.scrollDown;
        float f13 = this.tickSecs;
        t0.d(aVar2, f13, f13);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.DragListener
    public void dragStop(InputEvent inputEvent, float f10, float f11, int i10) {
        this.scrollUp.cancel();
        this.scrollDown.cancel();
    }

    public float getScrollPixels() {
        return this.interpolation.b(this.minSpeed, this.maxSpeed, Math.min(1.0f, (System.currentTimeMillis() - this.startTime) / this.rampTime));
    }

    public boolean isAbove(float f10) {
        return f10 >= this.scroll.getHeight() - this.padTop;
    }

    public boolean isBelow(float f10) {
        return f10 < this.padBottom;
    }

    public void scroll(float f10) {
        this.scroll.setScrollY(f10);
    }

    public void setPadding(float f10, float f11) {
        this.padTop = f10;
        this.padBottom = f11;
    }

    public void setup(float f10, float f11, float f12, float f13) {
        this.minSpeed = f10;
        this.maxSpeed = f11;
        this.tickSecs = f12;
        this.rampTime = (long) (f13 * 1000.0f);
    }
}
