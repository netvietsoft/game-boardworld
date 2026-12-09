package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.a;
import com.badlogic.gdx.graphics.g2d.i;
import com.badlogic.gdx.graphics.g2d.k;
/* JADX INFO: loaded from: classes3.dex */
public class SpriteDrawable extends BaseDrawable implements TransformDrawable {
    private i sprite;

    public SpriteDrawable() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable, com.badlogic.gdx.scenes.scene2d.utils.Drawable
    public void draw(a aVar, float f10, float f11, float f12, float f13) {
        Color colorP = this.sprite.p();
        float fT = this.sprite.t();
        this.sprite.C(colorP.mul(aVar.getColor()));
        this.sprite.F(0.0f);
        this.sprite.H(1.0f, 1.0f);
        this.sprite.A(f10, f11, f12, f13);
        this.sprite.o(aVar);
        this.sprite.E(fT);
    }

    public i getSprite() {
        return this.sprite;
    }

    public void setSprite(i iVar) {
        this.sprite = iVar;
        setMinWidth(iVar.v());
        setMinHeight(iVar.q());
    }

    public SpriteDrawable tint(Color color) {
        i iVar = this.sprite;
        i bVar = iVar instanceof k.b ? new k.b((k.b) iVar) : new i(iVar);
        bVar.C(color);
        bVar.I(getMinWidth(), getMinHeight());
        SpriteDrawable spriteDrawable = new SpriteDrawable(bVar);
        spriteDrawable.setLeftWidth(getLeftWidth());
        spriteDrawable.setRightWidth(getRightWidth());
        spriteDrawable.setTopHeight(getTopHeight());
        spriteDrawable.setBottomHeight(getBottomHeight());
        return spriteDrawable;
    }

    public SpriteDrawable(i iVar) {
        setSprite(iVar);
    }

    public SpriteDrawable(SpriteDrawable spriteDrawable) {
        super(spriteDrawable);
        setSprite(spriteDrawable.sprite);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TransformDrawable
    public void draw(a aVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        Color colorP = this.sprite.p();
        float fT = this.sprite.t();
        this.sprite.C(colorP.mul(aVar.getColor()));
        this.sprite.D(f12, f13);
        this.sprite.F(f18);
        this.sprite.H(f16, f17);
        this.sprite.A(f10, f11, f14, f15);
        this.sprite.o(aVar);
        this.sprite.E(fT);
    }
}
