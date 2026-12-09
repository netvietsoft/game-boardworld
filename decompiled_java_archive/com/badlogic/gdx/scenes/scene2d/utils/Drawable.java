package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.graphics.g2d.a;

/* JADX INFO: loaded from: classes3.dex */
public interface Drawable {
    void draw(a aVar, float f10, float f11, float f12, float f13);

    float getBottomHeight();

    float getLeftWidth();

    float getMinHeight();

    float getMinWidth();

    float getRightWidth();

    float getTopHeight();

    void setBottomHeight(float f10);

    void setLeftWidth(float f10);

    void setMinHeight(float f10);

    default void setMinSize(float f10, float f11) {
        setMinWidth(f10);
        setMinHeight(f11);
    }

    void setMinWidth(float f10);

    default void setPadding(float f10, float f11, float f12, float f13) {
        setTopHeight(f10);
        setLeftWidth(f11);
        setBottomHeight(f12);
        setRightWidth(f13);
    }

    void setRightWidth(float f10);

    void setTopHeight(float f10);

    default void setPadding(float f10) {
        setPadding(f10, f10, f10, f10);
    }

    default void setPadding(Drawable drawable) {
        setPadding(drawable.getTopHeight(), drawable.getLeftWidth(), drawable.getBottomHeight(), drawable.getRightWidth());
    }
}
