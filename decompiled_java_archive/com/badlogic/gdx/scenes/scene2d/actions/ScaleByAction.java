package com.badlogic.gdx.scenes.scene2d.actions;

/* JADX INFO: loaded from: classes3.dex */
public class ScaleByAction extends RelativeTemporalAction {
    private float amountX;
    private float amountY;

    public float getAmountX() {
        return this.amountX;
    }

    public float getAmountY() {
        return this.amountY;
    }

    public void setAmount(float f10, float f11) {
        this.amountX = f10;
        this.amountY = f11;
    }

    public void setAmountX(float f10) {
        this.amountX = f10;
    }

    public void setAmountY(float f10) {
        this.amountY = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.RelativeTemporalAction
    public void updateRelative(float f10) {
        this.target.scaleBy(this.amountX * f10, this.amountY * f10);
    }

    public void setAmount(float f10) {
        this.amountX = f10;
        this.amountY = f10;
    }
}
