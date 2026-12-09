package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.d;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.utils.ArraySelection;
import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.UIUtils;
import com.badlogic.gdx.utils.c0;
import com.badlogic.gdx.utils.f0;
/* JADX INFO: loaded from: classes3.dex */
public class List<T> extends Widget implements Cullable, Styleable<ListStyle> {
    private int alignment;
    private Rectangle cullingArea;
    float itemHeight;
    final com.badlogic.gdx.utils.b<T> items;
    private InputListener keyListener;
    int overIndex;
    private float prefHeight;
    private float prefWidth;
    int pressedIndex;
    ArraySelection<T> selection;
    ListStyle style;
    boolean typeToSelect;

    public class a extends InputListener {
        String prefix;
        long typeTimeout;

        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyDown(InputEvent inputEvent, int i10) {
            if (List.this.items.isEmpty()) {
                return false;
            }
            if (i10 == 3) {
                List.this.setSelectedIndex(0);
                return true;
            }
            if (i10 != 29) {
                if (i10 == 111) {
                    if (List.this.getStage() != null) {
                        List.this.getStage().setKeyboardFocus(null);
                    }
                    return true;
                }
                if (i10 == 123) {
                    List list = List.this;
                    list.setSelectedIndex(list.items.f33589b - 1);
                    return true;
                }
                if (i10 == 19) {
                    List list2 = List.this;
                    int iL = list2.items.l((T) list2.getSelected(), false) - 1;
                    if (iL < 0) {
                        iL = List.this.items.f33589b - 1;
                    }
                    List.this.setSelectedIndex(iL);
                    return true;
                }
                if (i10 == 20) {
                    List list3 = List.this;
                    int iL2 = list3.items.l((T) list3.getSelected(), false) + 1;
                    List list4 = List.this;
                    list4.setSelectedIndex(iL2 < list4.items.f33589b ? iL2 : 0);
                    return true;
                }
            } else if (UIUtils.ctrl() && List.this.selection.getMultiple()) {
                List.this.selection.clear();
                List list5 = List.this;
                list5.selection.addAll(list5.items);
                return true;
            }
            return false;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyTyped(InputEvent inputEvent, char c10) {
            if (!List.this.typeToSelect) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > this.typeTimeout) {
                this.prefix = "";
            }
            this.typeTimeout = jCurrentTimeMillis + 300;
            this.prefix += Character.toLowerCase(c10);
            int i10 = List.this.items.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                List list = List.this;
                if (list.toString(list.items.get(i11)).toLowerCase().startsWith(this.prefix)) {
                    List.this.setSelectedIndex(i11);
                    break;
                }
            }
            return false;
        }
    }

    public class b extends InputListener {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void exit(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
            if (i10 == 0) {
                List.this.pressedIndex = -1;
            }
            if (i10 == -1) {
                List.this.overIndex = -1;
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean mouseMoved(InputEvent inputEvent, float f10, float f11) {
            List list = List.this;
            list.overIndex = list.getItemIndexAt(f11);
            return false;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            int itemIndexAt;
            if (i10 != 0 || i11 != 0 || List.this.selection.isDisabled()) {
                return true;
            }
            if (List.this.getStage() != null) {
                List.this.getStage().setKeyboardFocus(List.this);
            }
            List list = List.this;
            if (list.items.f33589b == 0 || (itemIndexAt = list.getItemIndexAt(f11)) == -1) {
                return true;
            }
            List list2 = List.this;
            list2.selection.choose(list2.items.get(itemIndexAt));
            List.this.pressedIndex = itemIndexAt;
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            List list = List.this;
            list.overIndex = list.getItemIndexAt(f11);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                List.this.pressedIndex = -1;
            }
        }
    }

    public List(Skin skin) {
        this((ListStyle) skin.get(ListStyle.class));
    }

    public void clearItems() {
        com.badlogic.gdx.utils.b<T> bVar = this.items;
        if (bVar.f33589b == 0) {
            return;
        }
        bVar.clear();
        this.overIndex = -1;
        this.pressedIndex = -1;
        this.selection.clear();
        invalidateHierarchy();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        float f11;
        float f12;
        float f13;
        int i10;
        BitmapFont bitmapFont;
        T t10;
        Drawable drawable;
        List list = this;
        list.validate();
        drawBackground(aVar, f10);
        ListStyle listStyle = list.style;
        BitmapFont bitmapFont2 = listStyle.font;
        Drawable drawable2 = listStyle.selection;
        Color color = listStyle.fontColorSelected;
        Color color2 = listStyle.fontColorUnselected;
        Color color3 = list.getColor();
        com.badlogic.gdx.graphics.g2d.a aVar2 = aVar;
        aVar2.setColor(color3.f32886r, color3.f32885g, color3.f32884b, color3.f32883a * f10);
        float x10 = list.getX();
        float y10 = list.getY();
        float width = list.getWidth();
        float height = list.getHeight();
        Drawable drawable3 = list.style.background;
        if (drawable3 != null) {
            float leftWidth = drawable3.getLeftWidth();
            x10 += leftWidth;
            height -= drawable3.getTopHeight();
            width -= leftWidth + drawable3.getRightWidth();
        }
        float f14 = height;
        float f15 = x10;
        float leftWidth2 = drawable2.getLeftWidth();
        float rightWidth = (width - leftWidth2) - drawable2.getRightWidth();
        float topHeight = drawable2.getTopHeight() - bitmapFont2.getDescent();
        float f16 = f14;
        bitmapFont2.setColor(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a * f10);
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<T> bVar = list.items;
            if (i11 >= bVar.f33589b) {
                return;
            }
            Rectangle rectangle = list.cullingArea;
            if (rectangle != null) {
                float f17 = f16 - list.itemHeight;
                f11 = width;
                float f18 = rectangle.f33320y;
                if (f17 > rectangle.height + f18 || f16 < f18) {
                    if (f16 < f18) {
                        return;
                    }
                    f12 = f15;
                    bitmapFont = bitmapFont2;
                    f13 = rightWidth;
                    i10 = i11;
                }
                f16 -= list.itemHeight;
                i11 = i10 + 1;
                aVar2 = aVar;
                rightWidth = f13;
                f15 = f12;
                bitmapFont2 = bitmapFont;
                width = f11;
            } else {
                f11 = width;
            }
            T t11 = bVar.get(i11);
            boolean zContains = list.selection.contains(t11);
            if (list.pressedIndex == i11 && (drawable = list.style.down) != null) {
                t10 = t11;
            } else if (zContains) {
                t10 = t11;
                bitmapFont2.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
                drawable = drawable2;
            } else {
                t10 = t11;
                if (list.overIndex != i11 || (drawable = list.style.over) == null) {
                    drawable = null;
                }
            }
            float f19 = y10 + f16;
            float f20 = list.itemHeight;
            list.drawSelection(aVar2, drawable, f15, f19 - f20, f11, f20);
            f12 = f15;
            list = this;
            bitmapFont = bitmapFont2;
            f13 = rightWidth;
            i10 = i11;
            list.drawItem(aVar, bitmapFont, i10, t10, f12 + leftWidth2, f19 - topHeight, f13);
            if (zContains) {
                bitmapFont.setColor(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a * f10);
            }
            f16 -= list.itemHeight;
            i11 = i10 + 1;
            aVar2 = aVar;
            rightWidth = f13;
            f15 = f12;
            bitmapFont2 = bitmapFont;
            width = f11;
        }
    }

    public void drawBackground(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        if (this.style.background != null) {
            Color color = getColor();
            aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
            this.style.background.draw(aVar, getX(), getY(), getWidth(), getHeight());
        }
    }

    public d drawItem(com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, int i10, T t10, float f10, float f11, float f12) {
        String string = toString(t10);
        return bitmapFont.draw(aVar, string, f10, f11, 0, string.length(), f12, this.alignment, false, "...");
    }

    public void drawSelection(com.badlogic.gdx.graphics.g2d.a aVar, Drawable drawable, float f10, float f11, float f12, float f13) {
        if (drawable != null) {
            drawable.draw(aVar, f10, f11, f12, f13);
        }
    }

    public int getAlignment() {
        return this.alignment;
    }

    public Rectangle getCullingArea() {
        return this.cullingArea;
    }

    public T getItemAt(float f10) {
        int itemIndexAt = getItemIndexAt(f10);
        if (itemIndexAt == -1) {
            return null;
        }
        return this.items.get(itemIndexAt);
    }

    public float getItemHeight() {
        return this.itemHeight;
    }

    public int getItemIndexAt(float f10) {
        float height = getHeight();
        Drawable drawable = this.style.background;
        if (drawable != null) {
            height -= drawable.getTopHeight() + drawable.getBottomHeight();
            f10 -= drawable.getBottomHeight();
        }
        int i10 = (int) ((height - f10) / this.itemHeight);
        if (i10 < 0 || i10 >= this.items.f33589b) {
            return -1;
        }
        return i10;
    }

    public com.badlogic.gdx.utils.b<T> getItems() {
        return this.items;
    }

    public InputListener getKeyListener() {
        return this.keyListener;
    }

    public T getOverItem() {
        int i10 = this.overIndex;
        if (i10 == -1) {
            return null;
        }
        return this.items.get(i10);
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

    public T getPressedItem() {
        int i10 = this.pressedIndex;
        if (i10 == -1) {
            return null;
        }
        return this.items.get(i10);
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

    public ArraySelection<T> getSelection() {
        return this.selection;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        ListStyle listStyle = this.style;
        BitmapFont bitmapFont = listStyle.font;
        Drawable drawable = listStyle.selection;
        float capHeight = bitmapFont.getCapHeight() - (bitmapFont.getDescent() * 2.0f);
        this.itemHeight = capHeight;
        this.itemHeight = capHeight + drawable.getTopHeight() + drawable.getBottomHeight();
        this.prefWidth = 0.0f;
        f0 f0VarD = Actor.POOLS.d(d.class);
        d dVar = (d) f0VarD.obtain();
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<T> bVar = this.items;
            if (i10 >= bVar.f33589b) {
                break;
            }
            dVar.g(bitmapFont, toString(bVar.get(i10)));
            this.prefWidth = Math.max(dVar.f33055d, this.prefWidth);
            i10++;
        }
        f0VarD.free(dVar);
        float leftWidth = this.prefWidth + drawable.getLeftWidth() + drawable.getRightWidth();
        this.prefWidth = leftWidth;
        this.prefHeight = this.items.f33589b * this.itemHeight;
        Drawable drawable2 = this.style.background;
        if (drawable2 != null) {
            this.prefWidth = Math.max(leftWidth + drawable2.getLeftWidth() + drawable2.getRightWidth(), drawable2.getMinWidth());
            this.prefHeight = Math.max(this.prefHeight + drawable2.getTopHeight() + drawable2.getBottomHeight(), drawable2.getMinHeight());
        }
    }

    public void setAlignment(int i10) {
        this.alignment = i10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Cullable
    public void setCullingArea(Rectangle rectangle) {
        this.cullingArea = rectangle;
    }

    public void setItems(T... tArr) {
        if (tArr == null) {
            throw new IllegalArgumentException("newItems cannot be null.");
        }
        float prefWidth = getPrefWidth();
        float prefHeight = getPrefHeight();
        this.items.clear();
        this.items.d(tArr);
        this.overIndex = -1;
        this.pressedIndex = -1;
        this.selection.validate();
        invalidate();
        if (prefWidth == getPrefWidth() && prefHeight == getPrefHeight()) {
            return;
        }
        invalidateHierarchy();
    }

    public void setSelected(T t10) {
        if (this.items.f(t10, false)) {
            this.selection.set(t10);
            return;
        }
        if (this.selection.getRequired()) {
            com.badlogic.gdx.utils.b<T> bVar = this.items;
            if (bVar.f33589b > 0) {
                this.selection.set(bVar.first());
                return;
            }
        }
        this.selection.clear();
    }

    public void setSelectedIndex(int i10) {
        if (i10 >= -1) {
            com.badlogic.gdx.utils.b<T> bVar = this.items;
            if (i10 < bVar.f33589b) {
                if (i10 == -1) {
                    this.selection.clear();
                    return;
                } else {
                    this.selection.set(bVar.get(i10));
                    return;
                }
            }
        }
        throw new IllegalArgumentException("index must be >= -1 and < " + this.items.f33589b + ": " + i10);
    }

    public void setSelection(ArraySelection<T> arraySelection) {
        this.selection = arraySelection;
    }

    public void setTypeToSelect(boolean z10) {
        this.typeToSelect = z10;
    }

    public String toString(T t10) {
        return t10.toString();
    }

    public List(Skin skin, String str) {
        this((ListStyle) skin.get(str, ListStyle.class));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public ListStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(ListStyle listStyle) {
        if (listStyle == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = listStyle;
        invalidateHierarchy();
    }

    public static class ListStyle {
        public Drawable background;
        public Drawable down;
        public BitmapFont font;
        public Color fontColorSelected = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        public Color fontColorUnselected = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        public Drawable over;
        public Drawable selection;

        public ListStyle() {
        }

        public ListStyle(BitmapFont bitmapFont, Color color, Color color2, Drawable drawable) {
            this.font = bitmapFont;
            this.fontColorSelected.set(color);
            this.fontColorUnselected.set(color2);
            this.selection = drawable;
        }

        public ListStyle(ListStyle listStyle) {
            this.font = listStyle.font;
            this.fontColorSelected.set(listStyle.fontColorSelected);
            this.fontColorUnselected.set(listStyle.fontColorUnselected);
            this.selection = listStyle.selection;
            this.down = listStyle.down;
            this.over = listStyle.over;
            this.background = listStyle.background;
        }
    }

    public List(ListStyle listStyle) {
        com.badlogic.gdx.utils.b<T> bVar = new com.badlogic.gdx.utils.b<>();
        this.items = bVar;
        ArraySelection<T> arraySelection = new ArraySelection<>(bVar);
        this.selection = arraySelection;
        this.alignment = 8;
        this.pressedIndex = -1;
        this.overIndex = -1;
        arraySelection.setActor(this);
        this.selection.setRequired(true);
        setStyle(listStyle);
        setSize(getPrefWidth(), getPrefHeight());
        a aVar = new a();
        this.keyListener = aVar;
        addListener(aVar);
        addListener(new b());
    }

    public void setItems(com.badlogic.gdx.utils.b bVar) {
        if (bVar != null) {
            float prefWidth = getPrefWidth();
            float prefHeight = getPrefHeight();
            com.badlogic.gdx.utils.b<T> bVar2 = this.items;
            if (bVar != bVar2) {
                bVar2.clear();
                this.items.b(bVar);
            }
            this.overIndex = -1;
            this.pressedIndex = -1;
            this.selection.validate();
            invalidate();
            if (prefWidth == getPrefWidth() && prefHeight == getPrefHeight()) {
                return;
            }
            invalidateHierarchy();
            return;
        }
        throw new IllegalArgumentException("newItems cannot be null.");
    }
}
