package com.badlogic.gdx.scenes.scene2d.actions;

/* JADX INFO: loaded from: classes3.dex */
public class SizeByAction extends RelativeTemporalAction {
    private float amountHeight;
    private float amountWidth;

    public float getAmountHeight() {
        return this.amountHeight;
    }

    public float getAmountWidth() {
        return this.amountWidth;
    }

    public void setAmount(float f10, float f11) {
        this.amountWidth = f10;
        this.amountHeight = f11;
    }

    public void setAmountHeight(float f10) {
        this.amountHeight = f10;
    }

    public void setAmountWidth(float f10) {
        this.amountWidth = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.RelativeTemporalAction
    public void updateRelative(float f10) {
        this.target.sizeBy(this.amountWidth * f10, this.amountHeight * f10);
    }
}
