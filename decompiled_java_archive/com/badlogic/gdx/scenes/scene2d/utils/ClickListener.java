package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.utils.s0;

/* JADX INFO: loaded from: classes3.dex */
public class ClickListener extends InputListener {
    public static float visualPressedDuration = 0.1f;
    private int button;
    private boolean cancelled;
    private long lastTapTime;
    private boolean over;
    private boolean pressed;
    private int tapCount;
    private long visualPressedTime;
    private float tapSquareSize = 14.0f;
    private float touchDownX = -1.0f;
    private float touchDownY = -1.0f;
    private int pressedPointer = -1;
    private int pressedButton = -1;
    private long tapCountInterval = 400000000;

    public ClickListener() {
    }

    public void cancel() {
        if (this.pressedPointer == -1) {
            return;
        }
        this.cancelled = true;
        this.pressed = false;
    }

    public void clicked(InputEvent inputEvent, float f10, float f11) {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void enter(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
        if (i10 != -1 || this.cancelled) {
            return;
        }
        this.over = true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void exit(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
        if (i10 != -1 || this.cancelled) {
            return;
        }
        this.over = false;
    }

    public int getButton() {
        return this.button;
    }

    public int getPressedButton() {
        return this.pressedButton;
    }

    public int getPressedPointer() {
        return this.pressedPointer;
    }

    public int getTapCount() {
        return this.tapCount;
    }

    public float getTapSquareSize() {
        return this.tapSquareSize;
    }

    public float getTouchDownX() {
        return this.touchDownX;
    }

    public float getTouchDownY() {
        return this.touchDownY;
    }

    public boolean inTapSquare(float f10, float f11) {
        float f12 = this.touchDownX;
        return !(f12 == -1.0f && this.touchDownY == -1.0f) && Math.abs(f10 - f12) < this.tapSquareSize && Math.abs(f11 - this.touchDownY) < this.tapSquareSize;
    }

    public void invalidateTapSquare() {
        this.touchDownX = -1.0f;
        this.touchDownY = -1.0f;
    }

    public boolean isOver(Actor actor, float f10, float f11) {
        Actor actorHit = actor.hit(f10, f11, true);
        if (actorHit == null || !actorHit.isDescendantOf(actor)) {
            return inTapSquare(f10, f11);
        }
        return true;
    }

    public boolean isPressed() {
        return this.pressed;
    }

    public boolean isVisualPressed() {
        if (this.pressed) {
            return true;
        }
        long j10 = this.visualPressedTime;
        if (j10 <= 0) {
            return false;
        }
        if (j10 > s0.a()) {
            return true;
        }
        this.visualPressedTime = 0L;
        return false;
    }

    public void setButton(int i10) {
        this.button = i10;
    }

    public void setTapCount(int i10) {
        this.tapCount = i10;
    }

    public void setTapCountInterval(float f10) {
        this.tapCountInterval = (long) (f10 * 1.0E9f);
    }

    public void setTapSquareSize(float f10) {
        this.tapSquareSize = f10;
    }

    public void setVisualPressed(boolean z10) {
        if (z10) {
            this.visualPressedTime = s0.a() + ((long) (visualPressedDuration * 1000.0f));
        } else {
            this.visualPressedTime = 0L;
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
        int i12;
        if (this.pressed) {
            return false;
        }
        if (i10 == 0 && (i12 = this.button) != -1 && i11 != i12) {
            return false;
        }
        this.pressed = true;
        this.pressedPointer = i10;
        this.pressedButton = i11;
        this.touchDownX = f10;
        this.touchDownY = f11;
        setVisualPressed(true);
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
        if (i10 != this.pressedPointer || this.cancelled) {
            return;
        }
        boolean zIsOver = isOver(inputEvent.getListenerActor(), f10, f11);
        this.pressed = zIsOver;
        if (zIsOver) {
            return;
        }
        invalidateTapSquare();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
        int i12;
        if (i10 == this.pressedPointer) {
            if (!this.cancelled) {
                boolean zIsOver = isOver(inputEvent.getListenerActor(), f10, f11);
                if (zIsOver && i10 == 0 && (i12 = this.button) != -1 && i11 != i12) {
                    zIsOver = false;
                }
                if (zIsOver) {
                    long jB = s0.b();
                    if (jB - this.lastTapTime > this.tapCountInterval) {
                        this.tapCount = 0;
                    }
                    this.tapCount++;
                    this.lastTapTime = jB;
                    clicked(inputEvent, f10, f11);
                }
            }
            this.pressed = false;
            this.pressedPointer = -1;
            this.pressedButton = -1;
            this.cancelled = false;
        }
    }

    public boolean inTapSquare() {
        return this.touchDownX != -1.0f;
    }

    public boolean isOver() {
        return this.over || this.pressed;
    }

    public ClickListener(int i10) {
        this.button = i10;
    }
}
