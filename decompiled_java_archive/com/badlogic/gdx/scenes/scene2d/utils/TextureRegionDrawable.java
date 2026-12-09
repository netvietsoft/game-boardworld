package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.a;
import com.badlogic.gdx.graphics.g2d.i;
import com.badlogic.gdx.graphics.g2d.k;
import com.badlogic.gdx.graphics.g2d.n;

/* JADX INFO: loaded from: classes3.dex */
public class TextureRegionDrawable extends BaseDrawable implements TransformDrawable {
    private n region;

    public TextureRegionDrawable() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable, com.badlogic.gdx.scenes.scene2d.utils.Drawable
    public void draw(a aVar, float f10, float f11, float f12, float f13) {
        aVar.h(this.region, f10, f11, f12, f13);
    }

    public n getRegion() {
        return this.region;
    }

    public void setRegion(n nVar) {
        this.region = nVar;
        if (nVar != null) {
            setMinWidth(nVar.c());
            setMinHeight(nVar.b());
        }
    }

    public Drawable tint(Color color) {
        n nVar = this.region;
        i bVar = nVar instanceof k.a ? new k.b((k.a) nVar) : new i(nVar);
        bVar.C(color);
        bVar.I(getMinWidth(), getMinHeight());
        SpriteDrawable spriteDrawable = new SpriteDrawable(bVar);
        spriteDrawable.setLeftWidth(getLeftWidth());
        spriteDrawable.setRightWidth(getRightWidth());
        spriteDrawable.setTopHeight(getTopHeight());
        spriteDrawable.setBottomHeight(getBottomHeight());
        return spriteDrawable;
    }

    public TextureRegionDrawable(Texture texture) {
        setRegion(new n(texture));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TransformDrawable
    public void draw(a aVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        aVar.v(this.region, f10, f11, f12, f13, f14, f15, f16, f17, f18);
    }

    public TextureRegionDrawable(n nVar) {
        setRegion(nVar);
    }

    public TextureRegionDrawable(TextureRegionDrawable textureRegionDrawable) {
        super(textureRegionDrawable);
        setRegion(textureRegionDrawable.region);
    }
}
