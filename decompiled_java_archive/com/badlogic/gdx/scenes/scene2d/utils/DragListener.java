package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;

/* JADX INFO: loaded from: classes3.dex */
public class DragListener extends InputListener {
    private int button;
    private float dragLastX;
    private float dragLastY;
    private float dragStartX;
    private float dragStartY;
    private float dragX;
    private float dragY;
    private boolean dragging;
    private float tapSquareSize = 14.0f;
    private float touchDownX = -1.0f;
    private float touchDownY = -1.0f;
    private float stageTouchDownX = -1.0f;
    private float stageTouchDownY = -1.0f;
    private int pressedPointer = -1;

    public void cancel() {
        this.dragging = false;
        this.pressedPointer = -1;
    }

    public void drag(InputEvent inputEvent, float f10, float f11, int i10) {
    }

    public void dragStart(InputEvent inputEvent, float f10, float f11, int i10) {
    }

    public void dragStop(InputEvent inputEvent, float f10, float f11, int i10) {
    }

    public int getButton() {
        return this.button;
    }

    public float getDeltaX() {
        return this.dragX - this.dragLastX;
    }

    public float getDeltaY() {
        return this.dragY - this.dragLastY;
    }

    public float getDragDistance() {
        return Vector2.len(this.dragX - this.dragStartX, this.dragY - this.dragStartY);
    }

    public float getDragStartX() {
        return this.dragStartX;
    }

    public float getDragStartY() {
        return this.dragStartY;
    }

    public float getDragX() {
        return this.dragX;
    }

    public float getDragY() {
        return this.dragY;
    }

    public float getStageTouchDownX() {
        return this.stageTouchDownX;
    }

    public float getStageTouchDownY() {
        return this.stageTouchDownY;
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

    public boolean isDragging() {
        return this.dragging;
    }

    public void setButton(int i10) {
        this.button = i10;
    }

    public void setDragStartX(float f10) {
        this.dragStartX = f10;
    }

    public void setDragStartY(float f10) {
        this.dragStartY = f10;
    }

    public void setTapSquareSize(float f10) {
        this.tapSquareSize = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
        int i12;
        if (this.pressedPointer != -1) {
            return false;
        }
        if (i10 == 0 && (i12 = this.button) != -1 && i11 != i12) {
            return false;
        }
        this.pressedPointer = i10;
        this.touchDownX = f10;
        this.touchDownY = f11;
        this.stageTouchDownX = inputEvent.getStageX();
        this.stageTouchDownY = inputEvent.getStageY();
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
        if (i10 != this.pressedPointer) {
            return;
        }
        if (!this.dragging && (Math.abs(this.touchDownX - f10) > this.tapSquareSize || Math.abs(this.touchDownY - f11) > this.tapSquareSize)) {
            this.dragging = true;
            this.dragStartX = f10;
            this.dragStartY = f11;
            dragStart(inputEvent, f10, f11, i10);
            this.dragX = f10;
            this.dragY = f11;
        }
        if (this.dragging) {
            this.dragLastX = this.dragX;
            this.dragLastY = this.dragY;
            this.dragX = f10;
            this.dragY = f11;
            drag(inputEvent, f10, f11, i10);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
        if (i10 == this.pressedPointer) {
            int i12 = this.button;
            if (i12 == -1 || i11 == i12) {
                if (this.dragging) {
                    dragStop(inputEvent, f10, f11, i10);
                }
                cancel();
            }
        }
    }
}
