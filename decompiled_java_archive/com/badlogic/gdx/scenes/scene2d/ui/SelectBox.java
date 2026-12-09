package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.d;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.utils.ArraySelection;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Disableable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.c0;
import com.badlogic.gdx.utils.f0;
/* JADX INFO: loaded from: classes3.dex */
public class SelectBox<T> extends Widget implements Disableable, Styleable<SelectBoxStyle> {
    static final Vector2 temp = new Vector2();
    private int alignment;
    private ClickListener clickListener;
    boolean disabled;
    final com.badlogic.gdx.utils.b<T> items;
    private float prefHeight;
    private float prefWidth;
    SelectBoxScrollPane<T> scrollPane;
    boolean selectedPrefWidth;
    final ArraySelection<T> selection;
    SelectBoxStyle style;

    public static class SelectBoxScrollPane<T> extends ScrollPane {
        private InputListener hideListener;
        final List<T> list;
        int maxListCount;
        private Actor previousScrollFocus;
        final SelectBox<T> selectBox;
        private final Vector2 stagePosition;

        public class a extends ClickListener {
            final /* synthetic */ SelectBox val$selectBox;

            public a(SelectBox selectBox) {
                this.val$selectBox = selectBox;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                T selected = SelectBoxScrollPane.this.list.getSelected();
                if (selected != null) {
                    this.val$selectBox.selection.items().d(51);
                }
                this.val$selectBox.selection.choose(selected);
                SelectBoxScrollPane.this.hide();
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean mouseMoved(InputEvent inputEvent, float f10, float f11) {
                int itemIndexAt = SelectBoxScrollPane.this.list.getItemIndexAt(f11);
                if (itemIndexAt == -1) {
                    return true;
                }
                SelectBoxScrollPane.this.list.setSelectedIndex(itemIndexAt);
                return true;
            }
        }

        public class b extends InputListener {
            final /* synthetic */ SelectBox val$selectBox;

            public b(SelectBox selectBox) {
                this.val$selectBox = selectBox;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public void exit(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
                Object selected;
                if ((actor == null || !SelectBoxScrollPane.this.isAscendantOf(actor)) && (selected = this.val$selectBox.getSelected()) != null) {
                    SelectBoxScrollPane.this.list.selection.set((T) selected);
                }
            }
        }

        public class c extends InputListener {
            final /* synthetic */ SelectBox val$selectBox;

            public c(SelectBox selectBox) {
                this.val$selectBox = selectBox;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean keyDown(InputEvent inputEvent, int i10) {
                if (i10 == 66) {
                    this.val$selectBox.selection.choose(SelectBoxScrollPane.this.list.getSelected());
                } else if (i10 != 111) {
                    if (i10 != 160) {
                        return false;
                    }
                    this.val$selectBox.selection.choose(SelectBoxScrollPane.this.list.getSelected());
                }
                SelectBoxScrollPane.this.hide();
                inputEvent.stop();
                return true;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.InputListener
            public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
                if (SelectBoxScrollPane.this.isAscendantOf(inputEvent.getTarget())) {
                    return false;
                }
                SelectBoxScrollPane.this.list.selection.set((T) this.val$selectBox.getSelected());
                SelectBoxScrollPane.this.hide();
                return false;
            }
        }

        public class d extends List<T> {
            public d(List.ListStyle listStyle) {
                super(listStyle);
            }

            @Override // com.badlogic.gdx.scenes.scene2d.ui.List
            public String toString(T t10) {
                return SelectBoxScrollPane.this.selectBox.toString(t10);
            }
        }

        public SelectBoxScrollPane(SelectBox<T> selectBox) {
            super((Actor) null, selectBox.style.scrollStyle);
            this.stagePosition = new Vector2();
            this.selectBox = selectBox;
            setOverscroll(false, false);
            setFadeScrollBars(false);
            setScrollingDisabled(true, false);
            List<T> listNewList = newList();
            this.list = listNewList;
            listNewList.setTouchable(Touchable.disabled);
            listNewList.setTypeToSelect(true);
            setActor(listNewList);
            listNewList.addListener(new a(selectBox));
            addListener(new b(selectBox));
            this.hideListener = new c(selectBox);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.ScrollPane, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
        public void act(float f10) {
            super.act(f10);
            toFront();
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.ScrollPane, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            SelectBox<T> selectBox = this.selectBox;
            Vector2 vector2 = SelectBox.temp;
            selectBox.localToStageCoordinates(vector2.set(0.0f, 0.0f));
            if (!vector2.equals(this.stagePosition)) {
                hide();
            }
            super.draw(aVar, f10);
        }

        public List<T> getList() {
            return this.list;
        }

        public SelectBox<T> getSelectBox() {
            return this.selectBox;
        }

        public void hide() {
            if (this.list.isTouchable() && hasParent()) {
                this.list.setTouchable(Touchable.disabled);
                Stage stage = getStage();
                if (stage != null) {
                    stage.removeCaptureListener(this.hideListener);
                    stage.removeListener(this.list.getKeyListener());
                    Actor actor = this.previousScrollFocus;
                    if (actor != null && actor.getStage() == null) {
                        this.previousScrollFocus = null;
                    }
                    Actor scrollFocus = stage.getScrollFocus();
                    if (scrollFocus == null || isAscendantOf(scrollFocus)) {
                        stage.setScrollFocus(this.previousScrollFocus);
                    }
                }
                clearActions();
                this.selectBox.onHide(this);
            }
        }

        public List<T> newList() {
            return new d(this.selectBox.style.listStyle);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
        public void setStage(Stage stage) {
            Stage stage2 = getStage();
            if (stage2 != null) {
                stage2.removeCaptureListener(this.hideListener);
                stage2.removeListener(this.list.getKeyListener());
            }
            super.setStage(stage);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00da A[PHI: r3
  0x00da: PHI (r3v17 float) = (r3v16 float), (r3v18 float) binds: [B:25:0x00c4, B:27:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
        public void show(Stage stage) {
            if (this.list.isTouchable()) {
                return;
            }
            stage.addActor(this);
            stage.addCaptureListener(this.hideListener);
            stage.addListener(this.list.getKeyListener());
            SelectBox<T> selectBox = this.selectBox;
            Vector2 vector2 = this.stagePosition;
            float f10 = 0.0f;
            selectBox.localToStageCoordinates(vector2.set(0.0f, 0.0f));
            float itemHeight = this.list.getItemHeight();
            int i10 = this.maxListCount;
            float fMin = (i10 <= 0 ? this.selectBox.items.f33589b : Math.min(i10, this.selectBox.items.f33589b)) * itemHeight;
            Drawable drawable = getStyle().background;
            if (drawable != null) {
                fMin += drawable.getTopHeight() + drawable.getBottomHeight();
            }
            Drawable drawable2 = this.list.getStyle().background;
            if (drawable2 != null) {
                fMin += drawable2.getTopHeight() + drawable2.getBottomHeight();
            }
            float f11 = this.stagePosition.f33322y;
            float height = (stage.getHeight() - f11) - this.selectBox.getHeight();
            boolean z10 = true;
            if (fMin > f11) {
                if (height > f11) {
                    fMin = Math.min(fMin, height);
                    z10 = false;
                } else {
                    fMin = f11;
                }
            }
            if (z10) {
                setY(this.stagePosition.f33322y - fMin);
            } else {
                setY(this.stagePosition.f33322y + this.selectBox.getHeight());
            }
            setHeight(fMin);
            validate();
            float fMax = Math.max(getPrefWidth(), this.selectBox.getWidth());
            setWidth(fMax);
            float width = this.stagePosition.f33321x;
            if (fMax + width > stage.getWidth()) {
                width -= (getWidth() - this.selectBox.getWidth()) - 1.0f;
                if (width >= 0.0f) {
                    f10 = width;
                }
            } else {
                f10 = width;
            }
            setX(f10);
            validate();
            scrollTo(0.0f, (this.list.getHeight() - (this.selectBox.getSelectedIndex() * itemHeight)) - (itemHeight / 2.0f), 0.0f, 0.0f, true, true);
            updateVisualScroll();
            this.previousScrollFocus = null;
            Actor scrollFocus = stage.getScrollFocus();
            if (scrollFocus != null && !scrollFocus.isDescendantOf(this)) {
                this.previousScrollFocus = scrollFocus;
            }
            stage.setScrollFocus(this);
            this.list.selection.set(this.selectBox.getSelected());
            this.list.setTouchable(Touchable.enabled);
            clearActions();
            this.selectBox.onShow(this, z10);
        }
    }

    public class a extends ArraySelection {
        public a(com.badlogic.gdx.utils.b bVar) {
            super(bVar);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.Selection
        public boolean fireChangeEvent() {
            SelectBox selectBox = SelectBox.this;
            if (selectBox.selectedPrefWidth) {
                selectBox.invalidateHierarchy();
            }
            return super.fireChangeEvent();
        }
    }

    public class b extends ClickListener {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if ((i10 == 0 && i11 != 0) || SelectBox.this.isDisabled()) {
                return false;
            }
            if (SelectBox.this.scrollPane.hasParent()) {
                SelectBox.this.hideScrollPane();
                return true;
            }
            SelectBox.this.showScrollPane();
            return true;
        }
    }

    public SelectBox(Skin skin) {
        this((SelectBoxStyle) skin.get(SelectBoxStyle.class));
    }

    public void clearItems() {
        com.badlogic.gdx.utils.b<T> bVar = this.items;
        if (bVar.f33589b == 0) {
            return;
        }
        bVar.clear();
        this.selection.clear();
        this.scrollPane.list.clearItems();
        invalidateHierarchy();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        float bottomHeight;
        float f11;
        validate();
        Drawable backgroundDrawable = getBackgroundDrawable();
        Color fontColor = getFontColor();
        BitmapFont bitmapFont = this.style.font;
        Color color = getColor();
        float x10 = getX();
        float y10 = getY();
        float width = getWidth();
        float height = getHeight();
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
        if (backgroundDrawable != null) {
            backgroundDrawable.draw(aVar, x10, y10, width, height);
        }
        T tFirst = this.selection.first();
        if (tFirst != null) {
            if (backgroundDrawable != null) {
                width -= backgroundDrawable.getLeftWidth() + backgroundDrawable.getRightWidth();
                float bottomHeight2 = height - (backgroundDrawable.getBottomHeight() + backgroundDrawable.getTopHeight());
                x10 += backgroundDrawable.getLeftWidth();
                bottomHeight = (bottomHeight2 / 2.0f) + backgroundDrawable.getBottomHeight();
                f11 = bitmapFont.getData().f32938j;
            } else {
                bottomHeight = height / 2.0f;
                f11 = bitmapFont.getData().f32938j;
            }
            float f12 = y10 + ((int) (bottomHeight + (f11 / 2.0f)));
            float f13 = width;
            float f14 = x10;
            bitmapFont.setColor(fontColor.f32886r, fontColor.f32885g, fontColor.f32884b, fontColor.f32883a * f10);
            drawItem(aVar, bitmapFont, tFirst, f14, f12, f13);
        }
    }

    public d drawItem(com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, T t10, float f10, float f11, float f12) {
        String string = toString(t10);
        return bitmapFont.draw(aVar, string, f10, f11, 0, string.length(), f12, this.alignment, false, "...");
    }

    public Drawable getBackgroundDrawable() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        if (isDisabled() && (drawable3 = this.style.backgroundDisabled) != null) {
            return drawable3;
        }
        if (!this.scrollPane.hasParent() || (drawable2 = this.style.backgroundOpen) == null) {
            return (!isOver() || (drawable = this.style.backgroundOver) == null) ? this.style.background : drawable;
        }
        return drawable2;
    }

    public ClickListener getClickListener() {
        return this.clickListener;
    }

    public Color getFontColor() {
        Color color;
        if (!isDisabled() || (color = this.style.disabledFontColor) == null) {
            return (this.style.overFontColor == null || !(isOver() || this.scrollPane.hasParent())) ? this.style.fontColor : this.style.overFontColor;
        }
        return color;
    }

    public com.badlogic.gdx.utils.b<T> getItems() {
        return this.items;
    }

    public List<T> getList() {
        return this.scrollPane.list;
    }

    public int getMaxListCount() {
        return this.scrollPane.maxListCount;
    }

    public float getMaxSelectedPrefWidth() {
        f0 f0VarD = Actor.POOLS.d(d.class);
        d dVar = (d) f0VarD.obtain();
        float fMax = 0.0f;
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<T> bVar = this.items;
            if (i10 >= bVar.f33589b) {
                break;
            }
            dVar.g(this.style.font, toString(bVar.get(i10)));
            fMax = Math.max(dVar.f33055d, fMax);
            i10++;
        }
        f0VarD.free(dVar);
        Drawable drawable = this.style.background;
        return drawable != null ? Math.max(fMax + drawable.getLeftWidth() + drawable.getRightWidth(), drawable.getMinWidth()) : fMax;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        validate();
        return this.prefHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        validate();
        return this.prefWidth;
    }

    public SelectBoxScrollPane getScrollPane() {
        return this.scrollPane;
    }

    public T getSelected() {
        return this.selection.first();
    }

    public int getSelectedIndex() {
        c0<T> c0VarItems = this.selection.items();
        if (c0VarItems.f33575a == 0) {
            return -1;
        }
        return this.items.l(c0VarItems.first(), false);
    }

    public boolean getSelectedPrefWidth() {
        return this.selectedPrefWidth;
    }

    public ArraySelection<T> getSelection() {
        return this.selection;
    }

    @Deprecated
    public void hideList() {
        hideScrollPane();
    }

    public void hideScrollPane() {
        this.scrollPane.hide();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public boolean isDisabled() {
        return this.disabled;
    }

    public boolean isOver() {
        return this.clickListener.isOver();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        SelectBoxStyle selectBoxStyle = this.style;
        Drawable drawable = selectBoxStyle.background;
        BitmapFont bitmapFont = selectBoxStyle.font;
        if (drawable != null) {
            this.prefHeight = Math.max(((drawable.getTopHeight() + drawable.getBottomHeight()) + bitmapFont.getCapHeight()) - (bitmapFont.getDescent() * 2.0f), drawable.getMinHeight());
        } else {
            this.prefHeight = bitmapFont.getCapHeight() - (bitmapFont.getDescent() * 2.0f);
        }
        f0 f0VarD = Actor.POOLS.d(d.class);
        d dVar = (d) f0VarD.obtain();
        boolean z10 = this.selectedPrefWidth;
        float minWidth = 0.0f;
        if (z10) {
            this.prefWidth = 0.0f;
            if (drawable != null) {
                this.prefWidth = drawable.getLeftWidth() + drawable.getRightWidth();
            }
            T selected = getSelected();
            if (selected != null) {
                dVar.g(bitmapFont, toString(selected));
                this.prefWidth += dVar.f33055d;
            }
        } else {
            int i10 = 0;
            float fMax = 0.0f;
            while (true) {
                com.badlogic.gdx.utils.b<T> bVar = this.items;
                if (i10 >= bVar.f33589b) {
                    break;
                }
                dVar.g(bitmapFont, toString(bVar.get(i10)));
                fMax = Math.max(dVar.f33055d, fMax);
                i10++;
            }
            this.prefWidth = fMax;
            if (drawable != null) {
                this.prefWidth = Math.max(drawable.getLeftWidth() + fMax + drawable.getRightWidth(), drawable.getMinWidth());
            }
            SelectBoxStyle selectBoxStyle2 = this.style;
            List.ListStyle listStyle = selectBoxStyle2.listStyle;
            ScrollPane.ScrollPaneStyle scrollPaneStyle = selectBoxStyle2.scrollStyle;
            float leftWidth = fMax + listStyle.selection.getLeftWidth() + listStyle.selection.getRightWidth();
            Drawable drawable2 = scrollPaneStyle.background;
            if (drawable2 != null) {
                leftWidth = Math.max(leftWidth + drawable2.getLeftWidth() + drawable2.getRightWidth(), drawable2.getMinWidth());
            }
            SelectBoxScrollPane<T> selectBoxScrollPane = this.scrollPane;
            if (selectBoxScrollPane == null || !selectBoxScrollPane.disableY) {
                Drawable drawable3 = this.style.scrollStyle.vScroll;
                float minWidth2 = drawable3 != null ? drawable3.getMinWidth() : 0.0f;
                Drawable drawable4 = this.style.scrollStyle.vScrollKnob;
                if (drawable4 != null) {
                    minWidth = drawable4.getMinWidth();
                }
                leftWidth += Math.max(minWidth2, minWidth);
            }
            this.prefWidth = Math.max(this.prefWidth, leftWidth);
        }
        f0VarD.free(dVar);
    }

    public SelectBoxScrollPane<T> newScrollPane() {
        return new SelectBoxScrollPane<>(this);
    }

    public void onHide(Actor actor) {
        actor.getColor().f32883a = 1.0f;
        actor.addAction(Actions.sequence(Actions.fadeOut(0.15f, com.badlogic.gdx.math.d.f33351e), Actions.removeActor()));
    }

    public void onShow(Actor actor, boolean z10) {
        actor.getColor().f32883a = 0.0f;
        actor.addAction(Actions.fadeIn(0.3f, com.badlogic.gdx.math.d.f33351e));
    }

    public void setAlignment(int i10) {
        this.alignment = i10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public void setDisabled(boolean z10) {
        if (z10 && !this.disabled) {
            hideScrollPane();
        }
        this.disabled = z10;
    }

    public void setItems(T... tArr) {
        if (tArr == null) {
            throw new IllegalArgumentException("newItems cannot be null.");
        }
        float prefWidth = getPrefWidth();
        this.items.clear();
        this.items.d(tArr);
        this.selection.validate();
        this.scrollPane.list.setItems(this.items);
        invalidate();
        if (prefWidth != getPrefWidth()) {
            invalidateHierarchy();
        }
    }

    public void setMaxListCount(int i10) {
        this.scrollPane.maxListCount = i10;
    }

    public void setScrollingDisabled(boolean z10) {
        this.scrollPane.setScrollingDisabled(true, z10);
        invalidateHierarchy();
    }

    public void setSelected(T t10) {
        if (this.items.f(t10, false)) {
            this.selection.set(t10);
            return;
        }
        com.badlogic.gdx.utils.b<T> bVar = this.items;
        if (bVar.f33589b > 0) {
            this.selection.set(bVar.first());
        } else {
            this.selection.clear();
        }
    }

    public void setSelectedIndex(int i10) {
        this.selection.set(this.items.get(i10));
    }

    public void setSelectedPrefWidth(boolean z10) {
        this.selectedPrefWidth = z10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void setStage(Stage stage) {
        if (stage == null) {
            this.scrollPane.hide();
        }
        super.setStage(stage);
    }

    @Deprecated
    public void showList() {
        showScrollPane();
    }

    public void showScrollPane() {
        if (this.items.f33589b == 0 || getStage() == null) {
            return;
        }
        this.scrollPane.show(getStage());
    }

    public String toString(T t10) {
        return t10.toString();
    }

    public static class SelectBoxStyle {
        public Drawable background;
        public Drawable backgroundDisabled;
        public Drawable backgroundOpen;
        public Drawable backgroundOver;
        public Color disabledFontColor;
        public BitmapFont font;
        public Color fontColor;
        public List.ListStyle listStyle;
        public Color overFontColor;
        public ScrollPane.ScrollPaneStyle scrollStyle;

        public SelectBoxStyle() {
            this.fontColor = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        }

        public SelectBoxStyle(BitmapFont bitmapFont, Color color, Drawable drawable, ScrollPane.ScrollPaneStyle scrollPaneStyle, List.ListStyle listStyle) {
            Color color2 = new Color(1.0f, 1.0f, 1.0f, 1.0f);
            this.fontColor = color2;
            this.font = bitmapFont;
            color2.set(color);
            this.background = drawable;
            this.scrollStyle = scrollPaneStyle;
            this.listStyle = listStyle;
        }

        public SelectBoxStyle(SelectBoxStyle selectBoxStyle) {
            Color color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
            this.fontColor = color;
            this.font = selectBoxStyle.font;
            color.set(selectBoxStyle.fontColor);
            if (selectBoxStyle.overFontColor != null) {
                this.overFontColor = new Color(selectBoxStyle.overFontColor);
            }
            if (selectBoxStyle.disabledFontColor != null) {
                this.disabledFontColor = new Color(selectBoxStyle.disabledFontColor);
            }
            this.background = selectBoxStyle.background;
            this.scrollStyle = new ScrollPane.ScrollPaneStyle(selectBoxStyle.scrollStyle);
            this.listStyle = new List.ListStyle(selectBoxStyle.listStyle);
            this.backgroundOver = selectBoxStyle.backgroundOver;
            this.backgroundOpen = selectBoxStyle.backgroundOpen;
            this.backgroundDisabled = selectBoxStyle.backgroundDisabled;
        }
    }

    public SelectBox(Skin skin, String str) {
        this((SelectBoxStyle) skin.get(str, SelectBoxStyle.class));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public SelectBoxStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(SelectBoxStyle selectBoxStyle) {
        if (selectBoxStyle == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = selectBoxStyle;
        SelectBoxScrollPane<T> selectBoxScrollPane = this.scrollPane;
        if (selectBoxScrollPane != null) {
            selectBoxScrollPane.setStyle(selectBoxStyle.scrollStyle);
            this.scrollPane.list.setStyle(selectBoxStyle.listStyle);
        }
        invalidateHierarchy();
    }

    public SelectBox(SelectBoxStyle selectBoxStyle) {
        com.badlogic.gdx.utils.b<T> bVar = new com.badlogic.gdx.utils.b<>();
        this.items = bVar;
        this.alignment = 8;
        a aVar = new a(bVar);
        this.selection = aVar;
        setStyle(selectBoxStyle);
        setSize(getPrefWidth(), getPrefHeight());
        aVar.setActor(this);
        aVar.setRequired(true);
        this.scrollPane = newScrollPane();
        b bVar2 = new b();
        this.clickListener = bVar2;
        addListener(bVar2);
    }

    public void setItems(com.badlogic.gdx.utils.b<T> bVar) {
        if (bVar != null) {
            float prefWidth = getPrefWidth();
            com.badlogic.gdx.utils.b<T> bVar2 = this.items;
            if (bVar != bVar2) {
                bVar2.clear();
                this.items.b(bVar);
            }
            this.selection.validate();
            this.scrollPane.list.setItems(this.items);
            invalidate();
            if (prefWidth != getPrefWidth()) {
                invalidateHierarchy();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("newItems cannot be null.");
    }
}
