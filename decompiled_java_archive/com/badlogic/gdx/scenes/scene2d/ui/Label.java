package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.b;
import com.badlogic.gdx.graphics.g2d.d;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.g;
/* JADX INFO: loaded from: classes3.dex */
public class Label extends Widget implements Styleable<LabelStyle> {
    private b cache;
    private String ellipsis;
    private boolean fontScaleChanged;
    private float fontScaleX;
    private float fontScaleY;
    private int intValue;
    private int labelAlign;
    private float lastPrefHeight;
    private final d layout;
    private int lineAlign;
    private float prefHeight;
    private boolean prefSizeInvalid;
    private float prefWidth;
    private LabelStyle style;
    private final g text;
    private boolean wrap;
    private static final Color tempColor = new Color();
    private static final d prefSizeLayout = new d();

    public static class LabelStyle {
        public Drawable background;
        public BitmapFont font;
        public Color fontColor;

        public LabelStyle() {
        }

        public LabelStyle(BitmapFont bitmapFont, Color color) {
            this.font = bitmapFont;
            this.fontColor = color;
        }

        public LabelStyle(LabelStyle labelStyle) {
            this.font = labelStyle.font;
            if (labelStyle.fontColor != null) {
                this.fontColor = new Color(labelStyle.fontColor);
            }
            this.background = labelStyle.background;
        }
    }

    public Label(CharSequence charSequence, Skin skin) {
        this(charSequence, (LabelStyle) skin.get(LabelStyle.class));
    }

    private void scaleAndComputePrefSize() {
        BitmapFont bitmapFontK = this.cache.k();
        float scaleX = bitmapFontK.getScaleX();
        float scaleY = bitmapFontK.getScaleY();
        if (this.fontScaleChanged) {
            bitmapFontK.getData().l(this.fontScaleX, this.fontScaleY);
        }
        computePrefSize(prefSizeLayout);
        if (this.fontScaleChanged) {
            bitmapFontK.getData().l(scaleX, scaleY);
        }
    }

    public void computePrefSize(d dVar) {
        d dVar2;
        this.prefSizeInvalid = false;
        if (this.wrap && this.ellipsis == null) {
            float width = getWidth();
            Drawable drawable = this.style.background;
            if (drawable != null) {
                width = (Math.max(width, drawable.getMinWidth()) - this.style.background.getLeftWidth()) - this.style.background.getRightWidth();
            }
            dVar2 = dVar;
            dVar2.i(this.cache.k(), this.text, Color.WHITE, width, 8, true);
        } else {
            dVar2 = dVar;
            dVar2.g(this.cache.k(), this.text);
        }
        this.prefWidth = dVar2.f33055d;
        this.prefHeight = dVar2.f33056e;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        com.badlogic.gdx.graphics.g2d.a aVar2;
        validate();
        Color color = tempColor.set(getColor());
        float f11 = color.f32883a * f10;
        color.f32883a = f11;
        if (this.style.background != null) {
            aVar.setColor(color.f32886r, color.f32885g, color.f32884b, f11);
            aVar2 = aVar;
            this.style.background.draw(aVar2, getX(), getY(), getWidth(), getHeight());
        } else {
            aVar2 = aVar;
        }
        Color color2 = this.style.fontColor;
        if (color2 != null) {
            color.mul(color2);
        }
        this.cache.r(color);
        this.cache.o(getX(), getY());
        this.cache.i(aVar2);
    }

    public b getBitmapFontCache() {
        return this.cache;
    }

    public float getFontScaleX() {
        return this.fontScaleX;
    }

    public float getFontScaleY() {
        return this.fontScaleY;
    }

    public d getGlyphLayout() {
        return this.layout;
    }

    public int getLabelAlign() {
        return this.labelAlign;
    }

    public int getLineAlign() {
        return this.lineAlign;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (this.prefSizeInvalid) {
            scaleAndComputePrefSize();
        }
        float descent = this.prefHeight - ((this.style.font.getDescent() * (this.fontScaleChanged ? this.fontScaleY / this.style.font.getScaleY() : 1.0f)) * 2.0f);
        Drawable drawable = this.style.background;
        return drawable != null ? Math.max(descent + drawable.getTopHeight() + drawable.getBottomHeight(), drawable.getMinHeight()) : descent;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (this.wrap) {
            return 0.0f;
        }
        if (this.prefSizeInvalid) {
            scaleAndComputePrefSize();
        }
        float f10 = this.prefWidth;
        Drawable drawable = this.style.background;
        return drawable != null ? Math.max(f10 + drawable.getLeftWidth() + drawable.getRightWidth(), drawable.getMinWidth()) : f10;
    }

    public g getText() {
        return this.text;
    }

    public boolean getWrap() {
        return this.wrap;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void invalidate() {
        super.invalidate();
        this.prefSizeInvalid = true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float f10;
        float f11;
        float f12;
        float descent;
        BitmapFont bitmapFontK = this.cache.k();
        float scaleX = bitmapFontK.getScaleX();
        float scaleY = bitmapFontK.getScaleY();
        if (this.fontScaleChanged) {
            bitmapFontK.getData().l(this.fontScaleX, this.fontScaleY);
        }
        boolean z10 = this.wrap && this.ellipsis == null;
        if (z10) {
            float prefHeight = getPrefHeight();
            if (prefHeight != this.lastPrefHeight) {
                this.lastPrefHeight = prefHeight;
                invalidateHierarchy();
            }
        }
        float width = getWidth();
        float height = getHeight();
        Drawable drawable = this.style.background;
        float f13 = 0.0f;
        if (drawable != null) {
            float leftWidth = drawable.getLeftWidth();
            float bottomHeight = drawable.getBottomHeight();
            width -= drawable.getLeftWidth() + drawable.getRightWidth();
            height -= drawable.getBottomHeight() + drawable.getTopHeight();
            f10 = leftWidth;
            f11 = bottomHeight;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        float f14 = width;
        float f15 = height;
        d dVar = this.layout;
        if (z10 || this.text.v("\n") != -1) {
            g gVar = this.text;
            dVar.h(bitmapFontK, gVar, 0, gVar.f33634b, Color.WHITE, f14, this.lineAlign, z10, this.ellipsis);
            float f16 = dVar.f33055d;
            float f17 = dVar.f33056e;
            int i10 = this.labelAlign;
            if ((i10 & 8) == 0) {
                f10 += (i10 & 16) != 0 ? f14 - f16 : (f14 - f16) / 2.0f;
            }
            f14 = f16;
            f12 = f17;
        } else {
            f12 = bitmapFontK.getData().f32938j;
        }
        int i11 = this.labelAlign;
        if ((i11 & 2) != 0) {
            if (!this.cache.k().isFlipped()) {
                f13 = f15 - f12;
            }
            descent = f11 + f13 + this.style.font.getDescent();
        } else if ((i11 & 4) != 0) {
            if (this.cache.k().isFlipped()) {
                f13 = f15 - f12;
            }
            descent = (f11 + f13) - this.style.font.getDescent();
        } else {
            descent = f11 + ((f15 - f12) / 2.0f);
        }
        if (!this.cache.k().isFlipped()) {
            descent += f12;
        }
        g gVar2 = this.text;
        dVar.h(bitmapFontK, gVar2, 0, gVar2.f33634b, Color.WHITE, f14, this.lineAlign, z10, this.ellipsis);
        this.cache.p(dVar, f10, descent);
        if (this.fontScaleChanged) {
            bitmapFontK.getData().l(scaleX, scaleY);
        }
    }

    public void setAlignment(int i10) {
        setAlignment(i10, i10);
    }

    public void setEllipsis(String str) {
        this.ellipsis = str;
    }

    public void setFontScale(float f10) {
        setFontScale(f10, f10);
    }

    public void setFontScaleX(float f10) {
        setFontScale(f10, this.fontScaleY);
    }

    public void setFontScaleY(float f10) {
        setFontScale(this.fontScaleX, f10);
    }

    public boolean setText(int i10) {
        if (this.intValue == i10) {
            return false;
        }
        this.text.r();
        this.text.b(i10);
        this.intValue = i10;
        invalidateHierarchy();
        return true;
    }

    public void setWrap(boolean z10) {
        this.wrap = z10;
        invalidateHierarchy();
    }

    public boolean textEquals(CharSequence charSequence) {
        g gVar = this.text;
        int i10 = gVar.f33634b;
        char[] cArr = gVar.f33633a;
        if (i10 != charSequence.length()) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (cArr[i11] != charSequence.charAt(i11)) {
                return false;
            }
        }
        return true;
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
        sb.append(name2.indexOf(36) != -1 ? "Label " : "");
        sb.append(name2);
        sb.append(": ");
        sb.append((Object) this.text);
        return sb.toString();
    }

    public Label(CharSequence charSequence, Skin skin, String str) {
        this(charSequence, (LabelStyle) skin.get(str, LabelStyle.class));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public LabelStyle getStyle() {
        return this.style;
    }

    public void setAlignment(int i10, int i11) {
        this.labelAlign = i10;
        if ((i11 & 8) != 0) {
            this.lineAlign = 8;
        } else if ((i11 & 16) != 0) {
            this.lineAlign = 16;
        } else {
            this.lineAlign = 1;
        }
        invalidate();
    }

    public void setEllipsis(boolean z10) {
        if (z10) {
            this.ellipsis = "...";
        } else {
            this.ellipsis = null;
        }
    }

    public void setFontScale(float f10, float f11) {
        this.fontScaleChanged = true;
        this.fontScaleX = f10;
        this.fontScaleY = f11;
        invalidateHierarchy();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(LabelStyle labelStyle) {
        if (labelStyle == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        BitmapFont bitmapFont = labelStyle.font;
        if (bitmapFont == null) {
            throw new IllegalArgumentException("Missing LabelStyle font.");
        }
        this.style = labelStyle;
        this.cache = bitmapFont.newFontCache();
        invalidateHierarchy();
    }

    public Label(CharSequence charSequence, Skin skin, String str, Color color) {
        this(charSequence, new LabelStyle(skin.getFont(str), color));
    }

    public Label(CharSequence charSequence, Skin skin, String str, String str2) {
        this(charSequence, new LabelStyle(skin.getFont(str), skin.getColor(str2)));
    }

    public Label(CharSequence charSequence, LabelStyle labelStyle) {
        this.layout = new d();
        g gVar = new g();
        this.text = gVar;
        this.intValue = Integer.MIN_VALUE;
        this.labelAlign = 8;
        this.lineAlign = 8;
        this.prefSizeInvalid = true;
        this.fontScaleX = 1.0f;
        this.fontScaleY = 1.0f;
        this.fontScaleChanged = false;
        if (charSequence != null) {
            gVar.append(charSequence);
        }
        setStyle(labelStyle);
        if (charSequence == null || charSequence.length() <= 0) {
            return;
        }
        setSize(getPrefWidth(), getPrefHeight());
    }

    public void setText(CharSequence charSequence) {
        if (charSequence == null) {
            g gVar = this.text;
            if (gVar.f33634b == 0) {
                return;
            } else {
                gVar.r();
            }
        } else if (charSequence instanceof g) {
            if (this.text.equals(charSequence)) {
                return;
            }
            this.text.r();
            this.text.d((g) charSequence);
        } else {
            if (textEquals(charSequence)) {
                return;
            }
            this.text.r();
            this.text.append(charSequence);
        }
        this.intValue = Integer.MIN_VALUE;
        invalidateHierarchy();
    }
}
