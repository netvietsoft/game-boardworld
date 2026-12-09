package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.e;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TransformDrawable;
import com.badlogic.gdx.utils.j0;
/* JADX INFO: loaded from: classes3.dex */
public class Image extends Widget {
    private int align;
    private Drawable drawable;
    private float imageHeight;
    private float imageWidth;
    private float imageX;
    private float imageY;
    private j0 scaling;

    public Image() {
        this((Drawable) null);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        validate();
        Color color = getColor();
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
        float x10 = getX();
        float y10 = getY();
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        if (this.drawable instanceof TransformDrawable) {
            float rotation = getRotation();
            if (scaleX != 1.0f || scaleY != 1.0f || rotation != 0.0f) {
                ((TransformDrawable) this.drawable).draw(aVar, x10 + this.imageX, y10 + this.imageY, getOriginX() - this.imageX, getOriginY() - this.imageY, this.imageWidth, this.imageHeight, scaleX, scaleY, rotation);
                return;
            }
        }
        Drawable drawable = this.drawable;
        if (drawable != null) {
            drawable.draw(aVar, x10 + this.imageX, y10 + this.imageY, this.imageWidth * scaleX, this.imageHeight * scaleY);
        }
    }

    public int getAlign() {
        return this.align;
    }

    public Drawable getDrawable() {
        return this.drawable;
    }

    public float getImageHeight() {
        return this.imageHeight;
    }

    public float getImageWidth() {
        return this.imageWidth;
    }

    public float getImageX() {
        return this.imageX;
    }

    public float getImageY() {
        return this.imageY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        return 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        return 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        Drawable drawable = this.drawable;
        return drawable != null ? drawable.getMinHeight() : 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        Drawable drawable = this.drawable;
        return drawable != null ? drawable.getMinWidth() : 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        Drawable drawable = this.drawable;
        if (drawable == null) {
            return;
        }
        float minWidth = drawable.getMinWidth();
        float minHeight = this.drawable.getMinHeight();
        float width = getWidth();
        float height = getHeight();
        Vector2 vector2A = this.scaling.a(minWidth, minHeight, width, height);
        float f10 = vector2A.f33321x;
        this.imageWidth = f10;
        float f11 = vector2A.f33322y;
        this.imageHeight = f11;
        int i10 = this.align;
        if ((i10 & 8) != 0) {
            this.imageX = 0.0f;
        } else if ((i10 & 16) != 0) {
            this.imageX = (int) (width - f10);
        } else {
            this.imageX = (int) ((width / 2.0f) - (f10 / 2.0f));
        }
        if ((i10 & 2) != 0) {
            this.imageY = (int) (height - f11);
        } else if ((i10 & 4) != 0) {
            this.imageY = 0.0f;
        } else {
            this.imageY = (int) ((height / 2.0f) - (f11 / 2.0f));
        }
    }

    public void setAlign(int i10) {
        this.align = i10;
        invalidate();
    }

    public void setDrawable(Skin skin, String str) {
        setDrawable(skin.getDrawable(str));
    }

    public void setScaling(j0 j0Var) {
        if (j0Var == null) {
            throw new IllegalArgumentException("scaling cannot be null.");
        }
        this.scaling = j0Var;
        invalidate();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public String toString() {
        String name = getName();
        if (name != null) {
            return name;
        }
        String name2 = getClass().getName();
        int iLastIndexOf = name2.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            name2 = name2.substring(iLastIndexOf + 1);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(name2.indexOf(36) != -1 ? "Image " : "");
        sb.append(name2);
        sb.append(": ");
        sb.append(this.drawable);
        return sb.toString();
    }

    public Image(e eVar) {
        this(new NinePatchDrawable(eVar), j0.f33664g, 1);
    }

    public void setDrawable(Drawable drawable) {
        if (this.drawable == drawable) {
            return;
        }
        if (drawable == null || getPrefWidth() != drawable.getMinWidth() || getPrefHeight() != drawable.getMinHeight()) {
            invalidateHierarchy();
        }
        this.drawable = drawable;
    }

    public Image(n nVar) {
        this(new TextureRegionDrawable(nVar), j0.f33664g, 1);
    }

    public Image(Texture texture) {
        this(new TextureRegionDrawable(new n(texture)));
    }

    public Image(Skin skin, String str) {
        this(skin.getDrawable(str), j0.f33664g, 1);
    }

    public Image(Drawable drawable) {
        this(drawable, j0.f33664g, 1);
    }

    public Image(Drawable drawable, j0 j0Var) {
        this(drawable, j0Var, 1);
    }

    public Image(Drawable drawable, j0 j0Var, int i10) {
        this.align = 1;
        setDrawable(drawable);
        this.scaling = j0Var;
        this.align = i10;
        setSize(getPrefWidth(), getPrefHeight());
    }
}
