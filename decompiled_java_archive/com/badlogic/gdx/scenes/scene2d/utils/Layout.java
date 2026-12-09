package com.badlogic.gdx.scenes.scene2d.utils;

/* JADX INFO: loaded from: classes3.dex */
public interface Layout {
    float getMaxHeight();

    float getMaxWidth();

    float getMinHeight();

    float getMinWidth();

    float getPrefHeight();

    float getPrefWidth();

    void invalidate();

    void invalidateHierarchy();

    void layout();

    void pack();

    void setFillParent(boolean z10);

    void setLayoutEnabled(boolean z10);

    void validate();
}
