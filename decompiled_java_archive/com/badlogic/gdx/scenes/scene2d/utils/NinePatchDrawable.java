package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.a;
import com.badlogic.gdx.graphics.g2d.e;

/* JADX INFO: loaded from: classes3.dex */
public class NinePatchDrawable extends BaseDrawable implements TransformDrawable {
    private e patch;

    public NinePatchDrawable() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable, com.badlogic.gdx.scenes.scene2d.utils.Drawable
    public void draw(a aVar, float f10, float f11, float f12, float f13) {
        this.patch.b(aVar, f10, f11, f12, f13);
    }

    public e getPatch() {
        return this.patch;
    }

    public void setPatch(e eVar) {
        this.patch = eVar;
        if (eVar != null) {
            setMinWidth(eVar.m());
            setMinHeight(eVar.l());
            setTopHeight(eVar.i());
            setRightWidth(eVar.h());
            setBottomHeight(eVar.f());
            setLeftWidth(eVar.g());
        }
    }

    public NinePatchDrawable tint(Color color) {
        NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(this);
        ninePatchDrawable.patch = new e(ninePatchDrawable.getPatch(), color);
        return ninePatchDrawable;
    }

    public NinePatchDrawable(e eVar) {
        setPatch(eVar);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.TransformDrawable
    public void draw(a aVar, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.patch.c(aVar, f10, f11, f12, f13, f14, f15, f16, f17, f18);
    }

    public NinePatchDrawable(NinePatchDrawable ninePatchDrawable) {
        super(ninePatchDrawable);
        this.patch = ninePatchDrawable.patch;
    }
}
