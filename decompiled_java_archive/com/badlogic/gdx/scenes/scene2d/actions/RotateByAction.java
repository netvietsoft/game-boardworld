package com.badlogic.gdx.scenes.scene2d.actions;

/* JADX INFO: loaded from: classes3.dex */
public class RotateByAction extends RelativeTemporalAction {
    private float amount;

    public float getAmount() {
        return this.amount;
    }

    public void setAmount(float f10) {
        this.amount = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.RelativeTemporalAction
    public void updateRelative(float f10) {
        this.target.rotateBy(this.amount * f10);
    }
}
