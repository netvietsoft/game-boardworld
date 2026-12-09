package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.utils.f0;
import com.badlogic.gdx.utils.l;
import com.badlogic.gdx.utils.n0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class Table extends WidgetGroup {
    private static float[] columnWeightedWidth;
    private static float[] rowWeightedHeight;
    int align;
    Drawable background;
    private final Cell cellDefaults;
    private final com.badlogic.gdx.utils.b<Cell> cells;
    private boolean clip;
    private final com.badlogic.gdx.utils.b<Cell> columnDefaults;
    private float[] columnMinWidth;
    private float[] columnPrefWidth;
    private float[] columnWidth;
    private int columns;
    Debug debug;
    com.badlogic.gdx.utils.b<DebugRect> debugRects;
    private float[] expandHeight;
    private float[] expandWidth;
    private boolean implicitEndRow;
    Value padBottom;
    Value padLeft;
    Value padRight;
    Value padTop;
    boolean round;
    private Cell rowDefaults;
    private float[] rowHeight;
    private float[] rowMinHeight;
    private float[] rowPrefHeight;
    private int rows;
    private boolean sizeInvalid;
    private Skin skin;
    private float tableMinHeight;
    private float tableMinWidth;
    private float tablePrefHeight;
    private float tablePrefWidth;
    public static Color debugTableColor = new Color(0.0f, 0.0f, 1.0f, 1.0f);
    public static Color debugCellColor = new Color(1.0f, 0.0f, 0.0f, 1.0f);
    public static Color debugActorColor = new Color(0.0f, 1.0f, 0.0f, 1.0f);
    static final f0<Cell> cellPool = new a();
    public static Value backgroundTop = new b();
    public static Value backgroundLeft = new c();
    public static Value backgroundBottom = new d();
    public static Value backgroundRight = new e();

    public enum Debug {
        none,
        all,
        table,
        cell,
        actor
    }

    public static class DebugRect extends Rectangle {
        static f0<DebugRect> pool = new l(new l.a() { // from class: com.badlogic.gdx.scenes.scene2d.ui.a
            @Override // com.badlogic.gdx.utils.l.a
            public final Object get() {
                return new Table.DebugRect();
            }
        });
        Color color;
    }

    public class a extends f0<Cell> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.utils.f0
        public Cell newObject() {
            return new Cell();
        }
    }

    public class b extends Value {
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            Drawable drawable = ((Table) actor).background;
            return drawable == null ? 0.0f : drawable.getTopHeight();
        }
    }

    public class c extends Value {
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            Drawable drawable = ((Table) actor).background;
            return drawable == null ? 0.0f : drawable.getLeftWidth();
        }
    }

    public class d extends Value {
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            Drawable drawable = ((Table) actor).background;
            return drawable == null ? 0.0f : drawable.getBottomHeight();
        }
    }

    public class e extends Value {
        @Override // com.badlogic.gdx.scenes.scene2d.ui.Value
        public float get(Actor actor) {
            Drawable drawable = ((Table) actor).background;
            return drawable == null ? 0.0f : drawable.getRightWidth();
        }
    }

    public Table() {
        this(null);
    }

    private void addDebugRect(float f10, float f11, float f12, float f13, Color color) {
        DebugRect debugRectObtain = DebugRect.pool.obtain();
        debugRectObtain.color = color;
        debugRectObtain.set(f10, f11, f12, f13);
        this.debugRects.a(debugRectObtain);
    }

    private void addDebugRects(float f10, float f11, float f12, float f13) {
        clearDebugRects();
        Debug debug = this.debug;
        if (debug == Debug.table || debug == Debug.all) {
            addDebugRect(0.0f, 0.0f, getWidth(), getHeight(), debugTableColor);
            addDebugRect(f10, getHeight() - f11, f12, -f13, debugTableColor);
        }
        int i10 = this.cells.f33589b;
        float f14 = f10;
        float f15 = f11;
        for (int i11 = 0; i11 < i10; i11++) {
            Cell cell = this.cells.get(i11);
            Debug debug2 = this.debug;
            if (debug2 == Debug.actor || debug2 == Debug.all) {
                addDebugRect(cell.actorX, cell.actorY, cell.actorWidth, cell.actorHeight, debugActorColor);
            }
            int i12 = cell.column;
            int iIntValue = cell.colspan.intValue() + i12;
            float f16 = 0.0f;
            while (i12 < iIntValue) {
                f16 += this.columnWidth[i12];
                i12++;
            }
            float f17 = cell.computedPadLeft;
            float f18 = f16 - (cell.computedPadRight + f17);
            float f19 = f17 + f14;
            Debug debug3 = this.debug;
            if (debug3 == Debug.cell || debug3 == Debug.all) {
                float f20 = this.rowHeight[cell.row];
                float f21 = cell.computedPadTop;
                addDebugRect(f19, getHeight() - (f21 + f15), f18, -((f20 - f21) - cell.computedPadBottom), debugCellColor);
            }
            if (cell.endRow) {
                f15 += this.rowHeight[cell.row];
                f14 = f10;
            } else {
                f14 = f19 + f18 + cell.computedPadRight;
            }
        }
    }

    private void clearDebugRects() {
        if (this.debugRects == null) {
            this.debugRects = new com.badlogic.gdx.utils.b<>();
        }
        DebugRect.pool.freeAll(this.debugRects);
        this.debugRects.clear();
    }

    private void computeSize() {
        this.sizeInvalid = false;
        com.badlogic.gdx.utils.b<Cell> bVar = this.cells;
        Cell[] cellArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        if (i10 > 0 && !cellArr[i10 - 1].endRow) {
            endRow();
            this.implicitEndRow = true;
        }
        int i11 = this.columns;
        int i12 = this.rows;
        float[] fArrEnsureSize = ensureSize(this.columnMinWidth, i11);
        this.columnMinWidth = fArrEnsureSize;
        float[] fArrEnsureSize2 = ensureSize(this.rowMinHeight, i12);
        this.rowMinHeight = fArrEnsureSize2;
        float[] fArrEnsureSize3 = ensureSize(this.columnPrefWidth, i11);
        this.columnPrefWidth = fArrEnsureSize3;
        float[] fArrEnsureSize4 = ensureSize(this.rowPrefHeight, i12);
        this.rowPrefHeight = fArrEnsureSize4;
        this.columnWidth = ensureSize(this.columnWidth, i11);
        this.rowHeight = ensureSize(this.rowHeight, i12);
        float[] fArrEnsureSize5 = ensureSize(this.expandWidth, i11);
        this.expandWidth = fArrEnsureSize5;
        float[] fArrEnsureSize6 = ensureSize(this.expandHeight, i12);
        this.expandHeight = fArrEnsureSize6;
        int i13 = 0;
        float f10 = 0.0f;
        while (i13 < i10) {
            Cell cell = cellArr[i13];
            int i14 = cell.column;
            int i15 = cell.row;
            Cell[] cellArr2 = cellArr;
            int iIntValue = cell.colspan.intValue();
            float[] fArr = fArrEnsureSize;
            Actor actor = cell.actor;
            float[] fArr2 = fArrEnsureSize2;
            if (cell.expandY.intValue() != 0 && fArrEnsureSize6[i15] == 0.0f) {
                fArrEnsureSize6[i15] = cell.expandY.intValue();
            }
            if (iIntValue == 1 && cell.expandX.intValue() != 0 && fArrEnsureSize5[i14] == 0.0f) {
                fArrEnsureSize5[i14] = cell.expandX.intValue();
            }
            cell.computedPadLeft = cell.padLeft.get(actor) + (i14 == 0 ? 0.0f : Math.max(0.0f, cell.spaceLeft.get(actor) - f10));
            float f11 = cell.padTop.get(actor);
            cell.computedPadTop = f11;
            int i16 = cell.cellAboveIndex;
            if (i16 != -1) {
                cell.computedPadTop = f11 + Math.max(0.0f, cell.spaceTop.get(actor) - cellArr2[i16].spaceBottom.get(actor));
            }
            f10 = cell.spaceRight.get(actor);
            cell.computedPadRight = cell.padRight.get(actor) + (i14 + iIntValue == i11 ? 0.0f : f10);
            cell.computedPadBottom = cell.padBottom.get(actor) + (i15 == i12 + (-1) ? 0.0f : cell.spaceBottom.get(actor));
            float f12 = cell.prefWidth.get(actor);
            float f13 = cell.prefHeight.get(actor);
            float fCeil = cell.minWidth.get(actor);
            float f14 = f12;
            float fCeil2 = cell.minHeight.get(actor);
            float[] fArr3 = fArrEnsureSize3;
            float f15 = cell.maxWidth.get(actor);
            float fCeil3 = cell.maxHeight.get(actor);
            if (f14 < fCeil) {
                f14 = fCeil;
            }
            if (f13 < fCeil2) {
                f13 = fCeil2;
            }
            float fCeil4 = (f15 <= 0.0f || f14 <= f15) ? f14 : f15;
            if (fCeil3 <= 0.0f || f13 <= fCeil3) {
                fCeil3 = f13;
            }
            float[] fArr4 = fArrEnsureSize4;
            float[] fArr5 = fArrEnsureSize5;
            if (this.round) {
                fCeil = (float) Math.ceil(fCeil);
                fCeil2 = (float) Math.ceil(fCeil2);
                fCeil4 = (float) Math.ceil(fCeil4);
                fCeil3 = (float) Math.ceil(fCeil3);
            }
            if (iIntValue == 1) {
                float f16 = cell.computedPadLeft + cell.computedPadRight;
                fArr3[i14] = Math.max(fArr3[i14], fCeil4 + f16);
                fArr[i14] = Math.max(fArr[i14], fCeil + f16);
            }
            float f17 = cell.computedPadTop + cell.computedPadBottom;
            fArr4[i15] = Math.max(fArr4[i15], fCeil3 + f17);
            fArr2[i15] = Math.max(fArr2[i15], fCeil2 + f17);
            i13++;
            cellArr = cellArr2;
            fArrEnsureSize = fArr;
            fArrEnsureSize2 = fArr2;
            fArrEnsureSize4 = fArr4;
            fArrEnsureSize5 = fArr5;
            fArrEnsureSize3 = fArr3;
        }
        Cell[] cellArr3 = cellArr;
        float[] fArr6 = fArrEnsureSize;
        float[] fArr7 = fArrEnsureSize2;
        float[] fArr8 = fArrEnsureSize3;
        float[] fArr9 = fArrEnsureSize4;
        float[] fArr10 = fArrEnsureSize5;
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        float fMax3 = 0.0f;
        float fMax4 = 0.0f;
        for (int i17 = 0; i17 < i10; i17++) {
            Cell cell2 = cellArr3[i17];
            int i18 = cell2.column;
            int iIntValue2 = cell2.expandX.intValue();
            if (iIntValue2 != 0) {
                int iIntValue3 = cell2.colspan.intValue() + i18;
                int i19 = i18;
                while (true) {
                    if (i19 >= iIntValue3) {
                        for (int i20 = i18; i20 < iIntValue3; i20++) {
                            fArr10[i20] = iIntValue2;
                        }
                        break;
                    }
                    if (fArr10[i19] != 0.0f) {
                        break;
                    } else {
                        i19++;
                    }
                }
            }
            Boolean bool = cell2.uniformX;
            Boolean bool2 = Boolean.TRUE;
            if (bool == bool2 && cell2.colspan.intValue() == 1) {
                float f18 = cell2.computedPadLeft + cell2.computedPadRight;
                fMax3 = Math.max(fMax3, fArr6[i18] - f18);
                fMax = Math.max(fMax, fArr8[i18] - f18);
            }
            if (cell2.uniformY == bool2) {
                float f19 = cell2.computedPadTop + cell2.computedPadBottom;
                fMax4 = Math.max(fMax4, fArr7[cell2.row] - f19);
                fMax2 = Math.max(fMax2, fArr9[cell2.row] - f19);
            }
        }
        if (fMax > 0.0f || fMax2 > 0.0f) {
            for (int i21 = 0; i21 < i10; i21++) {
                Cell cell3 = cellArr3[i21];
                if (fMax > 0.0f && cell3.uniformX == Boolean.TRUE && cell3.colspan.intValue() == 1) {
                    float f20 = cell3.computedPadLeft + cell3.computedPadRight;
                    int i22 = cell3.column;
                    fArr6[i22] = fMax3 + f20;
                    fArr8[i22] = f20 + fMax;
                }
                if (fMax2 > 0.0f && cell3.uniformY == Boolean.TRUE) {
                    float f21 = cell3.computedPadTop + cell3.computedPadBottom;
                    int i23 = cell3.row;
                    fArr7[i23] = fMax4 + f21;
                    fArr9[i23] = f21 + fMax2;
                }
            }
        }
        for (int i24 = 0; i24 < i10; i24++) {
            Cell cell4 = cellArr3[i24];
            int iIntValue4 = cell4.colspan.intValue();
            if (iIntValue4 != 1) {
                int i25 = cell4.column;
                Actor actor2 = cell4.actor;
                float fCeil5 = cell4.minWidth.get(actor2);
                float f22 = cell4.prefWidth.get(actor2);
                float fCeil6 = cell4.maxWidth.get(actor2);
                if (f22 < fCeil5) {
                    f22 = fCeil5;
                }
                if (fCeil6 <= 0.0f || f22 <= fCeil6) {
                    fCeil6 = f22;
                }
                if (this.round) {
                    fCeil5 = (float) Math.ceil(fCeil5);
                    fCeil6 = (float) Math.ceil(fCeil6);
                }
                float f23 = -(cell4.computedPadLeft + cell4.computedPadRight);
                int i26 = i25 + iIntValue4;
                float f24 = f23;
                float f25 = 0.0f;
                for (int i27 = i25; i27 < i26; i27++) {
                    f23 += fArr6[i27];
                    f24 += fArr8[i27];
                    f25 += fArr10[i27];
                }
                float fMax5 = Math.max(0.0f, fCeil5 - f23);
                float fMax6 = Math.max(0.0f, fCeil6 - f24);
                while (i25 < i26) {
                    float f26 = f25 == 0.0f ? 1.0f / iIntValue4 : fArr10[i25] / f25;
                    fArr6[i25] = fArr6[i25] + (fMax5 * f26);
                    fArr8[i25] = fArr8[i25] + (f26 * fMax6);
                    i25++;
                }
            }
        }
        float f27 = this.padLeft.get(this) + this.padRight.get(this);
        float f28 = this.padTop.get(this) + this.padBottom.get(this);
        this.tableMinWidth = f27;
        this.tablePrefWidth = f27;
        for (int i28 = 0; i28 < i11; i28++) {
            this.tableMinWidth += fArr6[i28];
            this.tablePrefWidth += fArr8[i28];
        }
        this.tableMinHeight = f28;
        this.tablePrefHeight = f28;
        for (int i29 = 0; i29 < i12; i29++) {
            float f29 = this.tableMinHeight;
            float f30 = fArr7[i29];
            this.tableMinHeight = f29 + f30;
            this.tablePrefHeight += Math.max(f30, fArr9[i29]);
        }
        this.tablePrefWidth = Math.max(this.tableMinWidth, this.tablePrefWidth);
        this.tablePrefHeight = Math.max(this.tableMinHeight, this.tablePrefHeight);
    }

    private void drawDebugRects(ShapeRenderer shapeRenderer) {
        float x10;
        float y10;
        if (this.debugRects == null || !getDebug()) {
            return;
        }
        shapeRenderer.O(ShapeRenderer.ShapeType.Line);
        if (getStage() != null) {
            shapeRenderer.setColor(getStage().getDebugColor());
        }
        if (isTransform()) {
            x10 = 0.0f;
            y10 = 0.0f;
        } else {
            x10 = getX();
            y10 = getY();
        }
        int i10 = this.debugRects.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            DebugRect debugRect = this.debugRects.get(i11);
            shapeRenderer.setColor(debugRect.color);
            shapeRenderer.K(debugRect.f33319x + x10, debugRect.f33320y + y10, debugRect.width, debugRect.height);
        }
    }

    private void endRow() {
        com.badlogic.gdx.utils.b<Cell> bVar = this.cells;
        Cell[] cellArr = bVar.f33588a;
        int iIntValue = 0;
        for (int i10 = bVar.f33589b - 1; i10 >= 0; i10--) {
            Cell cell = cellArr[i10];
            if (cell.endRow) {
                break;
            }
            iIntValue += cell.colspan.intValue();
        }
        this.columns = Math.max(this.columns, iIntValue);
        this.rows++;
        this.cells.peek().endRow = true;
    }

    private float[] ensureSize(float[] fArr, int i10) {
        if (fArr == null || fArr.length < i10) {
            return new float[i10];
        }
        Arrays.fill(fArr, 0, i10, 0.0f);
        return fArr;
    }

    private Cell obtainCell() {
        Cell cellObtain = cellPool.obtain();
        cellObtain.setTable(this);
        return cellObtain;
    }

    public <T extends Actor> Cell<T> add(T t10) {
        Cell<T> cellObtainCell = obtainCell();
        cellObtainCell.actor = t10;
        if (this.implicitEndRow) {
            this.implicitEndRow = false;
            this.rows--;
            this.cells.peek().endRow = false;
        }
        com.badlogic.gdx.utils.b<Cell> bVar = this.cells;
        int i10 = bVar.f33589b;
        if (i10 > 0) {
            Cell cellPeek = bVar.peek();
            if (cellPeek.endRow) {
                cellObtainCell.column = 0;
                cellObtainCell.row = cellPeek.row + 1;
            } else {
                cellObtainCell.column = cellPeek.column + cellPeek.colspan.intValue();
                cellObtainCell.row = cellPeek.row;
            }
            if (cellObtainCell.row > 0) {
                Cell[] cellArr = this.cells.f33588a;
                loop0: for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    Cell cell = cellArr[i11];
                    int i12 = cell.column;
                    int iIntValue = cell.colspan.intValue() + i12;
                    while (i12 < iIntValue) {
                        if (i12 == cellObtainCell.column) {
                            cellObtainCell.cellAboveIndex = i11;
                            break loop0;
                        }
                        i12++;
                    }
                }
            }
        } else {
            cellObtainCell.column = 0;
            cellObtainCell.row = 0;
        }
        this.cells.a(cellObtainCell);
        cellObtainCell.set(this.cellDefaults);
        int i13 = cellObtainCell.column;
        com.badlogic.gdx.utils.b<Cell> bVar2 = this.columnDefaults;
        if (i13 < bVar2.f33589b) {
            cellObtainCell.merge(bVar2.get(i13));
        }
        cellObtainCell.merge(this.rowDefaults);
        if (t10 != null) {
            addActor(t10);
        }
        return cellObtainCell;
    }

    public Table align(int i10) {
        this.align = i10;
        return this;
    }

    public Table background(Drawable drawable) {
        setBackground(drawable);
        return this;
    }

    public Table bottom() {
        this.align = (this.align | 4) & (-3);
        return this;
    }

    public Table center() {
        this.align = 1;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void clearChildren(boolean z10) {
        com.badlogic.gdx.utils.b<Cell> bVar = this.cells;
        Cell[] cellArr = bVar.f33588a;
        for (int i10 = bVar.f33589b - 1; i10 >= 0; i10--) {
            Actor actor = cellArr[i10].actor;
            if (actor != null) {
                actor.remove();
            }
        }
        f0<Cell> f0Var = cellPool;
        f0Var.freeAll(this.cells);
        this.cells.clear();
        this.rows = 0;
        this.columns = 0;
        Cell cell = this.rowDefaults;
        if (cell != null) {
            f0Var.free(cell);
        }
        this.rowDefaults = null;
        this.implicitEndRow = false;
        super.clearChildren(z10);
    }

    public Table clip() {
        setClip(true);
        return this;
    }

    public Cell columnDefaults(int i10) {
        com.badlogic.gdx.utils.b<Cell> bVar = this.columnDefaults;
        Cell cellObtainCell = bVar.f33589b > i10 ? bVar.get(i10) : null;
        if (cellObtainCell == null) {
            cellObtainCell = obtainCell();
            cellObtainCell.clear();
            com.badlogic.gdx.utils.b<Cell> bVar2 = this.columnDefaults;
            int i11 = bVar2.f33589b;
            if (i10 >= i11) {
                while (i11 < i10) {
                    this.columnDefaults.a(null);
                    i11++;
                }
                this.columnDefaults.a(cellObtainCell);
                return cellObtainCell;
            }
            bVar2.y(i10, cellObtainCell);
        }
        return cellObtainCell;
    }

    public Table debugActor() {
        super.setDebug(true);
        Debug debug = this.debug;
        Debug debug2 = Debug.actor;
        if (debug != debug2) {
            this.debug = debug2;
            invalidate();
        }
        return this;
    }

    public Table debugCell() {
        super.setDebug(true);
        Debug debug = this.debug;
        Debug debug2 = Debug.cell;
        if (debug != debug2) {
            this.debug = debug2;
            invalidate();
        }
        return this;
    }

    public Table debugTable() {
        super.setDebug(true);
        Debug debug = this.debug;
        Debug debug2 = Debug.table;
        if (debug != debug2) {
            this.debug = debug2;
            invalidate();
        }
        return this;
    }

    public Cell defaults() {
        return this.cellDefaults;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        validate();
        if (!isTransform()) {
            drawBackground(aVar, f10, getX(), getY());
            super.draw(aVar, f10);
            return;
        }
        applyTransform(aVar, computeTransform());
        drawBackground(aVar, f10, 0.0f, 0.0f);
        if (this.clip) {
            aVar.flush();
            float f11 = this.padLeft.get(this);
            float f12 = this.padBottom.get(this);
            if (clipBegin(f11, f12, (getWidth() - f11) - this.padRight.get(this), (getHeight() - f12) - this.padTop.get(this))) {
                drawChildren(aVar, f10);
                aVar.flush();
                clipEnd();
            }
        } else {
            drawChildren(aVar, f10);
        }
        resetTransform(aVar);
    }

    public void drawBackground(com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12) {
        if (this.background == null) {
            return;
        }
        Color color = getColor();
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
        this.background.draw(aVar, f11, f12, getWidth(), getHeight());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapeRenderer) {
        float f10;
        float f11;
        if (!isTransform()) {
            drawDebugRects(shapeRenderer);
            super.drawDebug(shapeRenderer);
            return;
        }
        applyTransform(shapeRenderer, computeTransform());
        drawDebugRects(shapeRenderer);
        if (this.clip) {
            shapeRenderer.flush();
            float width = getWidth();
            float height = getHeight();
            if (this.background != null) {
                f10 = this.padLeft.get(this);
                f11 = this.padBottom.get(this);
                width -= this.padRight.get(this) + f10;
                height -= this.padTop.get(this) + f11;
            } else {
                f10 = 0.0f;
                f11 = 0.0f;
            }
            if (clipBegin(f10, f11, width, height)) {
                drawDebugChildren(shapeRenderer);
                clipEnd();
            }
        } else {
            drawDebugChildren(shapeRenderer);
        }
        resetTransform(shapeRenderer);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebugBounds(ShapeRenderer shapeRenderer) {
    }

    public int getAlign() {
        return this.align;
    }

    public Drawable getBackground() {
        return this.background;
    }

    public <T extends Actor> Cell<T> getCell(T t10) {
        if (t10 == null) {
            throw new IllegalArgumentException("actor cannot be null.");
        }
        com.badlogic.gdx.utils.b<Cell> bVar = this.cells;
        Cell<T>[] cellArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            Cell<T> cell = cellArr[i11];
            if (cell.actor == t10) {
                return cell;
            }
        }
        return null;
    }

    public com.badlogic.gdx.utils.b<Cell> getCells() {
        return this.cells;
    }

    public boolean getClip() {
        return this.clip;
    }

    public float getColumnMinWidth(int i10) {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.columnMinWidth[i10];
    }

    public float getColumnPrefWidth(int i10) {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.columnPrefWidth[i10];
    }

    public float getColumnWidth(int i10) {
        float[] fArr = this.columnWidth;
        return fArr == null ? 0.0f : fArr[i10];
    }

    public int getColumns() {
        return this.columns;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.tableMinHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.tableMinWidth;
    }

    public float getPadBottom() {
        return this.padBottom.get(this);
    }

    public Value getPadBottomValue() {
        return this.padBottom;
    }

    public float getPadLeft() {
        return this.padLeft.get(this);
    }

    public Value getPadLeftValue() {
        return this.padLeft;
    }

    public float getPadRight() {
        return this.padRight.get(this);
    }

    public Value getPadRightValue() {
        return this.padRight;
    }

    public float getPadTop() {
        return this.padTop.get(this);
    }

    public Value getPadTopValue() {
        return this.padTop;
    }

    public float getPadX() {
        return this.padLeft.get(this) + this.padRight.get(this);
    }

    public float getPadY() {
        return this.padTop.get(this) + this.padBottom.get(this);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (this.sizeInvalid) {
            computeSize();
        }
        float f10 = this.tablePrefHeight;
        Drawable drawable = this.background;
        return drawable != null ? Math.max(f10, drawable.getMinHeight()) : f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (this.sizeInvalid) {
            computeSize();
        }
        float f10 = this.tablePrefWidth;
        Drawable drawable = this.background;
        return drawable != null ? Math.max(f10, drawable.getMinWidth()) : f10;
    }

    public int getRow(float f10) {
        int i10 = this.cells.f33589b;
        if (i10 == 0) {
            return -1;
        }
        float padTop = f10 + getPadTop();
        Cell[] cellArr = this.cells.f33588a;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            int i13 = i11 + 1;
            Cell cell = cellArr[i11];
            if (cell.actorY + cell.computedPadTop < padTop) {
                return i12;
            }
            if (cell.endRow) {
                i12++;
            }
            i11 = i13;
        }
        return -1;
    }

    public float getRowHeight(int i10) {
        float[] fArr = this.rowHeight;
        return fArr == null ? 0.0f : fArr[i10];
    }

    public float getRowMinHeight(int i10) {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.rowMinHeight[i10];
    }

    public float getRowPrefHeight(int i10) {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.rowPrefHeight[i10];
    }

    public int getRows() {
        return this.rows;
    }

    public Skin getSkin() {
        return this.skin;
    }

    public Debug getTableDebug() {
        return this.debug;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public Actor hit(float f10, float f11, boolean z10) {
        if (!this.clip || (!(z10 && getTouchable() == Touchable.disabled) && f10 >= 0.0f && f10 < getWidth() && f11 >= 0.0f && f11 < getHeight())) {
            return super.hit(f10, f11, z10);
        }
        return null;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void invalidate() {
        this.sizeInvalid = true;
        super.invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0281  */
    /* JADX WARN: Code duplicated, block: B:114:0x0285  */
    /* JADX WARN: Code duplicated, block: B:116:0x0289  */
    /* JADX WARN: Code duplicated, block: B:119:0x0292  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a2 A[LOOP:14: B:120:0x02a0->B:121:0x02a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:132:0x0319  */
    /* JADX WARN: Code duplicated, block: B:133:0x0322  */
    /* JADX WARN: Code duplicated, block: B:136:0x032e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0331  */
    /* JADX WARN: Code duplicated, block: B:139:0x0335  */
    /* JADX WARN: Code duplicated, block: B:140:0x033d  */
    /* JADX WARN: Code duplicated, block: B:143:0x034a  */
    /* JADX WARN: Code duplicated, block: B:144:0x034f  */
    /* JADX WARN: Code duplicated, block: B:146:0x0353  */
    /* JADX WARN: Code duplicated, block: B:147:0x0360  */
    /* JADX WARN: Code duplicated, block: B:150:0x037f  */
    /* JADX WARN: Code duplicated, block: B:151:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:155:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:158:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:159:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:163:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:165:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:169:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:198:0x03f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:? A[RETURN, SYNTHETIC] */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float[] fArr;
        float[] fArr2;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        int i10;
        float f15;
        float f16;
        Actor[] actorArr;
        int i11;
        int i12;
        Object obj;
        Cell cell;
        int i13;
        int iIntValue;
        float f17;
        float f18;
        float f19;
        float fFloatValue;
        float fFloatValue2;
        int i14;
        float f20;
        int iIntValue2;
        Actor actor;
        float f21;
        float f22;
        if (this.sizeInvalid) {
            computeSize();
        }
        float width = getWidth();
        float height = getHeight();
        int i15 = this.columns;
        int i16 = this.rows;
        float[] fArr3 = this.columnWidth;
        float[] fArr4 = this.rowHeight;
        float f23 = this.padLeft.get(this);
        float f24 = this.padRight.get(this) + f23;
        float f25 = this.padTop.get(this);
        float f26 = this.padBottom.get(this) + f25;
        float f27 = this.tablePrefWidth;
        float f28 = this.tableMinWidth;
        float f29 = f27 - f28;
        if (f29 == 0.0f) {
            fArr = this.columnMinWidth;
        } else {
            float fMin = Math.min(f29, Math.max(0.0f, width - f28));
            float[] fArrEnsureSize = ensureSize(columnWeightedWidth, i15);
            columnWeightedWidth = fArrEnsureSize;
            float[] fArr5 = this.columnMinWidth;
            float[] fArr6 = this.columnPrefWidth;
            for (int i17 = 0; i17 < i15; i17++) {
                float f30 = fArr6[i17];
                float f31 = fArr5[i17];
                fArrEnsureSize[i17] = f31 + (((f30 - f31) / f29) * fMin);
            }
            fArr = fArrEnsureSize;
        }
        float f32 = this.tablePrefHeight - this.tableMinHeight;
        if (f32 == r13) {
            fArr2 = this.rowMinHeight;
        } else {
            float[] fArrEnsureSize2 = ensureSize(rowWeightedHeight, i16);
            rowWeightedHeight = fArrEnsureSize2;
            float fMin2 = Math.min(f32, Math.max(0.0f, height - this.tableMinHeight));
            float[] fArr7 = this.rowMinHeight;
            float[] fArr8 = this.rowPrefHeight;
            for (int i18 = 0; i18 < i16; i18++) {
                float f33 = fArr8[i18];
                float f34 = fArr7[i18];
                fArrEnsureSize2[i18] = f34 + (((f33 - f34) / f32) * fMin2);
            }
            fArr2 = fArrEnsureSize2;
        }
        com.badlogic.gdx.utils.b<Cell> bVar = this.cells;
        Cell[] cellArr = bVar.f33588a;
        int i19 = bVar.f33589b;
        int i20 = 0;
        while (i20 < i19) {
            Cell cell2 = cellArr[i20];
            float[] fArr9 = fArr2;
            int i21 = cell2.column;
            int i22 = cell2.row;
            Actor actor2 = cell2.actor;
            float f35 = height;
            int iIntValue3 = cell2.colspan.intValue();
            float[] fArr10 = fArr3;
            int i23 = i21 + iIntValue3;
            float[] fArr11 = fArr4;
            float f36 = f23;
            float f37 = 0.0f;
            for (int i24 = i21; i24 < i23; i24++) {
                f37 += fArr[i24];
            }
            float f38 = fArr9[i22];
            float f39 = cell2.prefWidth.get(actor2);
            float f40 = cell2.prefHeight.get(actor2);
            float f41 = cell2.minWidth.get(actor2);
            float f42 = cell2.minHeight.get(actor2);
            float f43 = cell2.maxWidth.get(actor2);
            float f44 = cell2.maxHeight.get(actor2);
            float f45 = f39 < f41 ? f41 : f39;
            if (f40 < f42) {
                f40 = f42;
            }
            if (f43 > 0.0f && f45 > f43) {
                f45 = f43;
            }
            if (f44 <= 0.0f || f40 <= f44) {
                f44 = f40;
            }
            float f46 = f24;
            cell2.actorWidth = Math.min((f37 - cell2.computedPadLeft) - cell2.computedPadRight, f45);
            cell2.actorHeight = Math.min((f38 - cell2.computedPadTop) - cell2.computedPadBottom, f44);
            if (iIntValue3 == 1) {
                fArr10[i21] = Math.max(fArr10[i21], f37);
            }
            fArr11[i22] = Math.max(fArr11[i22], f38);
            i20++;
            fArr2 = fArr9;
            height = f35;
            fArr3 = fArr10;
            fArr4 = fArr11;
            f23 = f36;
            f24 = f46;
        }
        float f47 = height;
        float[] fArr12 = fArr3;
        float[] fArr13 = fArr4;
        float f48 = f23;
        float f49 = f24;
        float[] fArr14 = this.expandWidth;
        float[] fArr15 = this.expandHeight;
        float f50 = 0.0f;
        for (int i25 = 0; i25 < i15; i25++) {
            f50 += fArr14[i25];
        }
        float f51 = 0.0f;
        if (f50 > 0.0f) {
            float f52 = width - f49;
            for (int i26 = 0; i26 < i15; i26++) {
                f52 -= fArr12[i26];
            }
            if (f52 > 0.0f) {
                float f53 = 0.0f;
                int i27 = 0;
                int i28 = 0;
                while (i27 < i15) {
                    float f54 = fArr14[i27];
                    if (f54 != f51) {
                        float f55 = (f54 * f52) / f50;
                        fArr12[i27] = fArr12[i27] + f55;
                        f53 += f55;
                        i28 = i27;
                    }
                    i27++;
                    f51 = 0.0f;
                }
                fArr12[i28] = fArr12[i28] + (f52 - f53);
            }
        }
        float f56 = 0.0f;
        for (int i29 = 0; i29 < i16; i29++) {
            f56 += fArr15[i29];
        }
        float f57 = 0.0f;
        if (f56 > 0.0f) {
            float f58 = f47 - f26;
            for (int i30 = 0; i30 < i16; i30++) {
                f58 -= fArr13[i30];
            }
            if (f58 > 0.0f) {
                float f59 = 0.0f;
                int i31 = 0;
                int i32 = 0;
                while (i31 < i16) {
                    float f60 = fArr15[i31];
                    if (f60 != f57) {
                        float f61 = (f60 * f58) / f56;
                        fArr13[i31] = fArr13[i31] + f61;
                        f59 += f61;
                        i32 = i31;
                    }
                    i31++;
                    f57 = 0.0f;
                }
                fArr13[i32] = fArr13[i32] + (f58 - f59);
            }
        }
        for (int i33 = 0; i33 < i19; i33++) {
            Cell cell3 = cellArr[i33];
            int iIntValue4 = cell3.colspan.intValue();
            if (iIntValue4 != 1) {
                int i34 = cell3.column;
                int i35 = i34 + iIntValue4;
                float f62 = 0.0f;
                while (i34 < i35) {
                    f62 += fArr[i34] - fArr12[i34];
                    i34++;
                }
                float fMax = (f62 - Math.max(0.0f, cell3.computedPadLeft + cell3.computedPadRight)) / iIntValue4;
                if (fMax > 0.0f) {
                    int i36 = cell3.column;
                    int i37 = iIntValue4 + i36;
                    while (i36 < i37) {
                        fArr12[i36] = fArr12[i36] + fMax;
                        i36++;
                    }
                }
            }
        }
        float f63 = f49;
        for (int i38 = 0; i38 < i15; i38++) {
            f63 += fArr12[i38];
        }
        float f64 = f26;
        for (int i39 = 0; i39 < i16; i39++) {
            f64 += fArr13[i39];
        }
        int i40 = this.align;
        float f65 = 2.0f;
        if ((i40 & 16) == 0) {
            if ((i40 & 8) == 0) {
                f11 = (width - f63) / 2.0f;
            } else {
                f10 = f48;
            }
            if ((i40 & 4) != 0) {
                if ((i40 & 2) == 0) {
                    f12 = (f47 - f64) / 2.0f;
                }
                f13 = f10;
                f14 = f25;
                i10 = 0;
                while (i10 < i19) {
                    cell = cellArr[i10];
                    i13 = cell.column;
                    iIntValue = cell.colspan.intValue() + i13;
                    f17 = 0.0f;
                    while (i13 < iIntValue) {
                        f17 += fArr12[i13];
                        i13++;
                    }
                    float f66 = cell.computedPadLeft;
                    f18 = f17 - (cell.computedPadRight + f66);
                    f19 = f13 + f66;
                    fFloatValue = cell.fillX.floatValue();
                    fFloatValue2 = cell.fillY.floatValue();
                    if (fFloatValue > 0.0f) {
                        f20 = f65;
                        i14 = i10;
                        cell.actorWidth = Math.max(fFloatValue * f18, cell.minWidth.get(cell.actor));
                        f22 = cell.maxWidth.get(cell.actor);
                        if (f22 > 0.0f) {
                            cell.actorWidth = Math.min(cell.actorWidth, f22);
                        }
                    } else {
                        i14 = i10;
                        f20 = f65;
                    }
                    if (fFloatValue2 > 0.0f) {
                        cell.actorHeight = Math.max(((fArr13[cell.row] * fFloatValue2) - cell.computedPadTop) - cell.computedPadBottom, cell.minHeight.get(cell.actor));
                        f21 = cell.maxHeight.get(cell.actor);
                        if (f21 > 0.0f) {
                            cell.actorHeight = Math.min(cell.actorHeight, f21);
                        }
                    }
                    iIntValue2 = cell.align.intValue();
                    if ((iIntValue2 & 8) != 0) {
                        cell.actorX = f19;
                    } else if ((iIntValue2 & 16) != 0) {
                        cell.actorX = (f19 + f18) - cell.actorWidth;
                    } else {
                        cell.actorX = ((f18 - cell.actorWidth) / f20) + f19;
                    }
                    if ((iIntValue2 & 2) != 0) {
                        cell.actorY = cell.computedPadTop;
                    } else if ((iIntValue2 & 4) != 0) {
                        cell.actorY = (fArr13[cell.row] - cell.actorHeight) - cell.computedPadBottom;
                    } else {
                        cell.actorY = (((fArr13[cell.row] - cell.actorHeight) + cell.computedPadTop) - cell.computedPadBottom) / f20;
                    }
                    cell.actorY = ((f47 - f14) - cell.actorY) - cell.actorHeight;
                    if (this.round) {
                        cell.actorWidth = (float) Math.ceil(cell.actorWidth);
                        cell.actorHeight = (float) Math.ceil(cell.actorHeight);
                        cell.actorX = (float) Math.floor(cell.actorX);
                        cell.actorY = (float) Math.floor(cell.actorY);
                    }
                    actor = cell.actor;
                    if (actor != null) {
                        actor.setBounds(cell.actorX, cell.actorY, cell.actorWidth, cell.actorHeight);
                    }
                    if (cell.endRow) {
                        f14 += fArr13[cell.row];
                        f13 = f10;
                    } else {
                        f13 = f19 + f18 + cell.computedPadRight;
                    }
                    i10 = i14 + 1;
                    f63 = f63;
                    f65 = f20;
                    f64 = f64;
                }
                f15 = f63;
                f16 = f64;
                n0<Actor> children = getChildren();
                actorArr = children.f33588a;
                i11 = children.f33589b;
                for (i12 = 0; i12 < i11; i12++) {
                    obj = actorArr[i12];
                    if (obj instanceof Layout) {
                        ((Layout) obj).validate();
                    }
                }
                if (this.debug != Debug.none) {
                    addDebugRects(f10, f25, f15 - f49, f16 - f26);
                }
            }
            f12 = f47 - f64;
            f25 += f12;
            f13 = f10;
            f14 = f25;
            i10 = 0;
            while (i10 < i19) {
                cell = cellArr[i10];
                i13 = cell.column;
                iIntValue = cell.colspan.intValue() + i13;
                f17 = 0.0f;
                while (i13 < iIntValue) {
                    f17 += fArr12[i13];
                    i13++;
                }
                float f67 = cell.computedPadLeft;
                f18 = f17 - (cell.computedPadRight + f67);
                f19 = f13 + f67;
                fFloatValue = cell.fillX.floatValue();
                fFloatValue2 = cell.fillY.floatValue();
                if (fFloatValue > 0.0f) {
                    f20 = f65;
                    i14 = i10;
                    cell.actorWidth = Math.max(fFloatValue * f18, cell.minWidth.get(cell.actor));
                    f22 = cell.maxWidth.get(cell.actor);
                    if (f22 > 0.0f) {
                        cell.actorWidth = Math.min(cell.actorWidth, f22);
                    }
                } else {
                    i14 = i10;
                    f20 = f65;
                }
                if (fFloatValue2 > 0.0f) {
                    cell.actorHeight = Math.max(((fArr13[cell.row] * fFloatValue2) - cell.computedPadTop) - cell.computedPadBottom, cell.minHeight.get(cell.actor));
                    f21 = cell.maxHeight.get(cell.actor);
                    if (f21 > 0.0f) {
                        cell.actorHeight = Math.min(cell.actorHeight, f21);
                    }
                }
                iIntValue2 = cell.align.intValue();
                if ((iIntValue2 & 8) != 0) {
                    cell.actorX = f19;
                } else if ((iIntValue2 & 16) != 0) {
                    cell.actorX = (f19 + f18) - cell.actorWidth;
                } else {
                    cell.actorX = ((f18 - cell.actorWidth) / f20) + f19;
                }
                if ((iIntValue2 & 2) != 0) {
                    cell.actorY = cell.computedPadTop;
                } else if ((iIntValue2 & 4) != 0) {
                    cell.actorY = (fArr13[cell.row] - cell.actorHeight) - cell.computedPadBottom;
                } else {
                    cell.actorY = (((fArr13[cell.row] - cell.actorHeight) + cell.computedPadTop) - cell.computedPadBottom) / f20;
                }
                cell.actorY = ((f47 - f14) - cell.actorY) - cell.actorHeight;
                if (this.round) {
                    cell.actorWidth = (float) Math.ceil(cell.actorWidth);
                    cell.actorHeight = (float) Math.ceil(cell.actorHeight);
                    cell.actorX = (float) Math.floor(cell.actorX);
                    cell.actorY = (float) Math.floor(cell.actorY);
                }
                actor = cell.actor;
                if (actor != null) {
                    actor.setBounds(cell.actorX, cell.actorY, cell.actorWidth, cell.actorHeight);
                }
                if (cell.endRow) {
                    f14 += fArr13[cell.row];
                    f13 = f10;
                } else {
                    f13 = f19 + f18 + cell.computedPadRight;
                }
                i10 = i14 + 1;
                f63 = f63;
                f65 = f20;
                f64 = f64;
            }
            f15 = f63;
            f16 = f64;
            n0<Actor> children2 = getChildren();
            actorArr = children2.f33588a;
            i11 = children2.f33589b;
            while (i12 < i11) {
                obj = actorArr[i12];
                if (obj instanceof Layout) {
                    ((Layout) obj).validate();
                }
            }
            if (this.debug != Debug.none) {
                addDebugRects(f10, f25, f15 - f49, f16 - f26);
            }
        }
        f11 = width - f63;
        f10 = f48 + f11;
        if ((i40 & 4) != 0) {
            if ((i40 & 2) == 0) {
                f12 = (f47 - f64) / 2.0f;
            }
            f13 = f10;
            f14 = f25;
            i10 = 0;
            while (i10 < i19) {
                cell = cellArr[i10];
                i13 = cell.column;
                iIntValue = cell.colspan.intValue() + i13;
                f17 = 0.0f;
                while (i13 < iIntValue) {
                    f17 += fArr12[i13];
                    i13++;
                }
                float f68 = cell.computedPadLeft;
                f18 = f17 - (cell.computedPadRight + f68);
                f19 = f13 + f68;
                fFloatValue = cell.fillX.floatValue();
                fFloatValue2 = cell.fillY.floatValue();
                if (fFloatValue > 0.0f) {
                    f20 = f65;
                    i14 = i10;
                    cell.actorWidth = Math.max(fFloatValue * f18, cell.minWidth.get(cell.actor));
                    f22 = cell.maxWidth.get(cell.actor);
                    if (f22 > 0.0f) {
                        cell.actorWidth = Math.min(cell.actorWidth, f22);
                    }
                } else {
                    i14 = i10;
                    f20 = f65;
                }
                if (fFloatValue2 > 0.0f) {
                    cell.actorHeight = Math.max(((fArr13[cell.row] * fFloatValue2) - cell.computedPadTop) - cell.computedPadBottom, cell.minHeight.get(cell.actor));
                    f21 = cell.maxHeight.get(cell.actor);
                    if (f21 > 0.0f) {
                        cell.actorHeight = Math.min(cell.actorHeight, f21);
                    }
                }
                iIntValue2 = cell.align.intValue();
                if ((iIntValue2 & 8) != 0) {
                    cell.actorX = f19;
                } else if ((iIntValue2 & 16) != 0) {
                    cell.actorX = (f19 + f18) - cell.actorWidth;
                } else {
                    cell.actorX = ((f18 - cell.actorWidth) / f20) + f19;
                }
                if ((iIntValue2 & 2) != 0) {
                    cell.actorY = cell.computedPadTop;
                } else if ((iIntValue2 & 4) != 0) {
                    cell.actorY = (fArr13[cell.row] - cell.actorHeight) - cell.computedPadBottom;
                } else {
                    cell.actorY = (((fArr13[cell.row] - cell.actorHeight) + cell.computedPadTop) - cell.computedPadBottom) / f20;
                }
                cell.actorY = ((f47 - f14) - cell.actorY) - cell.actorHeight;
                if (this.round) {
                    cell.actorWidth = (float) Math.ceil(cell.actorWidth);
                    cell.actorHeight = (float) Math.ceil(cell.actorHeight);
                    cell.actorX = (float) Math.floor(cell.actorX);
                    cell.actorY = (float) Math.floor(cell.actorY);
                }
                actor = cell.actor;
                if (actor != null) {
                    actor.setBounds(cell.actorX, cell.actorY, cell.actorWidth, cell.actorHeight);
                }
                if (cell.endRow) {
                    f14 += fArr13[cell.row];
                    f13 = f10;
                } else {
                    f13 = f19 + f18 + cell.computedPadRight;
                }
                i10 = i14 + 1;
                f63 = f63;
                f65 = f20;
                f64 = f64;
            }
            f15 = f63;
            f16 = f64;
            n0<Actor> children3 = getChildren();
            actorArr = children3.f33588a;
            i11 = children3.f33589b;
            while (i12 < i11) {
                obj = actorArr[i12];
                if (obj instanceof Layout) {
                    ((Layout) obj).validate();
                }
            }
            if (this.debug != Debug.none) {
                addDebugRects(f10, f25, f15 - f49, f16 - f26);
            }
        }
        f12 = f47 - f64;
        f25 += f12;
        f13 = f10;
        f14 = f25;
        i10 = 0;
        while (i10 < i19) {
            cell = cellArr[i10];
            i13 = cell.column;
            iIntValue = cell.colspan.intValue() + i13;
            f17 = 0.0f;
            while (i13 < iIntValue) {
                f17 += fArr12[i13];
                i13++;
            }
            float f69 = cell.computedPadLeft;
            f18 = f17 - (cell.computedPadRight + f69);
            f19 = f13 + f69;
            fFloatValue = cell.fillX.floatValue();
            fFloatValue2 = cell.fillY.floatValue();
            if (fFloatValue > 0.0f) {
                f20 = f65;
                i14 = i10;
                cell.actorWidth = Math.max(fFloatValue * f18, cell.minWidth.get(cell.actor));
                f22 = cell.maxWidth.get(cell.actor);
                if (f22 > 0.0f) {
                    cell.actorWidth = Math.min(cell.actorWidth, f22);
                }
            } else {
                i14 = i10;
                f20 = f65;
            }
            if (fFloatValue2 > 0.0f) {
                cell.actorHeight = Math.max(((fArr13[cell.row] * fFloatValue2) - cell.computedPadTop) - cell.computedPadBottom, cell.minHeight.get(cell.actor));
                f21 = cell.maxHeight.get(cell.actor);
                if (f21 > 0.0f) {
                    cell.actorHeight = Math.min(cell.actorHeight, f21);
                }
            }
            iIntValue2 = cell.align.intValue();
            if ((iIntValue2 & 8) != 0) {
                cell.actorX = f19;
            } else if ((iIntValue2 & 16) != 0) {
                cell.actorX = (f19 + f18) - cell.actorWidth;
            } else {
                cell.actorX = ((f18 - cell.actorWidth) / f20) + f19;
            }
            if ((iIntValue2 & 2) != 0) {
                cell.actorY = cell.computedPadTop;
            } else if ((iIntValue2 & 4) != 0) {
                cell.actorY = (fArr13[cell.row] - cell.actorHeight) - cell.computedPadBottom;
            } else {
                cell.actorY = (((fArr13[cell.row] - cell.actorHeight) + cell.computedPadTop) - cell.computedPadBottom) / f20;
            }
            cell.actorY = ((f47 - f14) - cell.actorY) - cell.actorHeight;
            if (this.round) {
                cell.actorWidth = (float) Math.ceil(cell.actorWidth);
                cell.actorHeight = (float) Math.ceil(cell.actorHeight);
                cell.actorX = (float) Math.floor(cell.actorX);
                cell.actorY = (float) Math.floor(cell.actorY);
            }
            actor = cell.actor;
            if (actor != null) {
                actor.setBounds(cell.actorX, cell.actorY, cell.actorWidth, cell.actorHeight);
            }
            if (cell.endRow) {
                f14 += fArr13[cell.row];
                f13 = f10;
            } else {
                f13 = f19 + f18 + cell.computedPadRight;
            }
            i10 = i14 + 1;
            f63 = f63;
            f65 = f20;
            f64 = f64;
        }
        f15 = f63;
        f16 = f64;
        n0<Actor> children4 = getChildren();
        actorArr = children4.f33588a;
        i11 = children4.f33589b;
        while (i12 < i11) {
            obj = actorArr[i12];
            if (obj instanceof Layout) {
                ((Layout) obj).validate();
            }
        }
        if (this.debug != Debug.none) {
            addDebugRects(f10, f25, f15 - f49, f16 - f26);
        }
    }

    public Table left() {
        this.align = (this.align | 8) & (-17);
        return this;
    }

    public Table pad(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("pad cannot be null.");
        }
        this.padTop = value;
        this.padLeft = value;
        this.padBottom = value;
        this.padRight = value;
        this.sizeInvalid = true;
        return this;
    }

    public Table padBottom(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("padBottom cannot be null.");
        }
        this.padBottom = value;
        this.sizeInvalid = true;
        return this;
    }

    public Table padLeft(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("padLeft cannot be null.");
        }
        this.padLeft = value;
        this.sizeInvalid = true;
        return this;
    }

    public Table padRight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("padRight cannot be null.");
        }
        this.padRight = value;
        this.sizeInvalid = true;
        return this;
    }

    public Table padTop(Value value) {
        if (value == null) {
            throw new IllegalArgumentException("padTop cannot be null.");
        }
        this.padTop = value;
        this.sizeInvalid = true;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor) {
        return removeActor(actor, true);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Actor removeActorAt(int i10, boolean z10) {
        Actor actorRemoveActorAt = super.removeActorAt(i10, z10);
        Cell cell = getCell(actorRemoveActorAt);
        if (cell != null) {
            cell.actor = null;
        }
        return actorRemoveActorAt;
    }

    public void reset() {
        clearChildren();
        this.padTop = backgroundTop;
        this.padLeft = backgroundLeft;
        this.padBottom = backgroundBottom;
        this.padRight = backgroundRight;
        this.align = 1;
        debug(Debug.none);
        this.cellDefaults.reset();
        int i10 = this.columnDefaults.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            Cell cell = this.columnDefaults.get(i11);
            if (cell != null) {
                cellPool.free(cell);
            }
        }
        this.columnDefaults.clear();
    }

    public Table right() {
        this.align = (this.align | 16) & (-9);
        return this;
    }

    public Cell row() {
        com.badlogic.gdx.utils.b<Cell> bVar = this.cells;
        if (bVar.f33589b > 0) {
            if (!this.implicitEndRow) {
                if (bVar.peek().endRow) {
                    return this.rowDefaults;
                }
                endRow();
            }
            invalidate();
        }
        this.implicitEndRow = false;
        Cell cell = this.rowDefaults;
        if (cell != null) {
            cellPool.free(cell);
        }
        Cell cellObtainCell = obtainCell();
        this.rowDefaults = cellObtainCell;
        cellObtainCell.clear();
        return this.rowDefaults;
    }

    public void setBackground(String str) {
        Skin skin = this.skin;
        if (skin == null) {
            throw new IllegalStateException("Table must have a skin set to use this method.");
        }
        setBackground(skin.getDrawable(str));
    }

    public void setClip(boolean z10) {
        this.clip = z10;
        setTransform(z10);
        invalidate();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void setDebug(boolean z10) {
        debug(z10 ? Debug.all : Debug.none);
    }

    public void setRound(boolean z10) {
        this.round = z10;
    }

    public void setSkin(Skin skin) {
        this.skin = skin;
    }

    public Cell<Stack> stack(Actor... actorArr) {
        Stack stack = new Stack();
        if (actorArr != null) {
            for (Actor actor : actorArr) {
                stack.addActor(actor);
            }
        }
        return add(stack);
    }

    public Table top() {
        this.align = (this.align | 2) & (-5);
        return this;
    }

    public Table(Skin skin) {
        this.cells = new com.badlogic.gdx.utils.b<>(4);
        this.columnDefaults = new com.badlogic.gdx.utils.b<>(2);
        this.sizeInvalid = true;
        this.padTop = backgroundTop;
        this.padLeft = backgroundLeft;
        this.padBottom = backgroundBottom;
        this.padRight = backgroundRight;
        this.align = 1;
        this.debug = Debug.none;
        this.round = true;
        this.skin = skin;
        this.cellDefaults = obtainCell();
        setTransform(false);
        setTouchable(Touchable.childrenOnly);
    }

    public Table background(String str) {
        setBackground(str);
        return this;
    }

    public Table clip(boolean z10) {
        setClip(z10);
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public Table debug() {
        super.debug();
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Table debugAll() {
        super.debugAll();
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor, boolean z10) {
        if (!super.removeActor(actor, z10)) {
            return false;
        }
        Cell cell = getCell(actor);
        if (cell == null) {
            return true;
        }
        cell.actor = null;
        return true;
    }

    public Table debug(Debug debug) {
        Debug debug2 = Debug.none;
        super.setDebug(debug != debug2);
        if (this.debug != debug) {
            this.debug = debug;
            if (debug == debug2) {
                clearDebugRects();
                return this;
            }
            invalidate();
        }
        return this;
    }

    public Table padBottom(float f10) {
        this.padBottom = Value.Fixed.valueOf(f10);
        this.sizeInvalid = true;
        return this;
    }

    public Table padLeft(float f10) {
        this.padLeft = Value.Fixed.valueOf(f10);
        this.sizeInvalid = true;
        return this;
    }

    public Table padRight(float f10) {
        this.padRight = Value.Fixed.valueOf(f10);
        this.sizeInvalid = true;
        return this;
    }

    public Table padTop(float f10) {
        this.padTop = Value.Fixed.valueOf(f10);
        this.sizeInvalid = true;
        return this;
    }

    public void setBackground(Drawable drawable) {
        if (this.background == drawable) {
            return;
        }
        float padTop = getPadTop();
        float padLeft = getPadLeft();
        float padBottom = getPadBottom();
        float padRight = getPadRight();
        this.background = drawable;
        float padTop2 = getPadTop();
        float padLeft2 = getPadLeft();
        float padBottom2 = getPadBottom();
        float padRight2 = getPadRight();
        if (padTop + padBottom != padTop2 + padBottom2 || padLeft + padRight != padLeft2 + padRight2) {
            invalidateHierarchy();
        } else {
            if (padTop == padTop2 && padLeft == padLeft2 && padBottom == padBottom2 && padRight == padRight2) {
                return;
            }
            invalidate();
        }
    }

    public Table pad(Value value, Value value2, Value value3, Value value4) {
        if (value == null) {
            throw new IllegalArgumentException("top cannot be null.");
        }
        if (value2 == null) {
            throw new IllegalArgumentException("left cannot be null.");
        }
        if (value3 == null) {
            throw new IllegalArgumentException("bottom cannot be null.");
        }
        if (value4 != null) {
            this.padTop = value;
            this.padLeft = value2;
            this.padBottom = value3;
            this.padRight = value4;
            this.sizeInvalid = true;
            return this;
        }
        throw new IllegalArgumentException("right cannot be null.");
    }

    public Table pad(float f10) {
        pad(Value.Fixed.valueOf(f10));
        return this;
    }

    public Table pad(float f10, float f11, float f12, float f13) {
        this.padTop = Value.Fixed.valueOf(f10);
        this.padLeft = Value.Fixed.valueOf(f11);
        this.padBottom = Value.Fixed.valueOf(f12);
        this.padRight = Value.Fixed.valueOf(f13);
        this.sizeInvalid = true;
        return this;
    }

    public Table add(Actor... actorArr) {
        for (Actor actor : actorArr) {
            add(actor);
        }
        return this;
    }

    public Cell<Label> add(CharSequence charSequence) {
        if (this.skin != null) {
            return add(new Label(charSequence, this.skin));
        }
        throw new IllegalStateException("Table must have a skin set to use this method.");
    }

    public Cell<Label> add(CharSequence charSequence, String str) {
        if (this.skin != null) {
            return add(new Label(charSequence, (Label.LabelStyle) this.skin.get(str, Label.LabelStyle.class)));
        }
        throw new IllegalStateException("Table must have a skin set to use this method.");
    }

    public Cell<Label> add(CharSequence charSequence, String str, Color color) {
        if (this.skin != null) {
            return add(new Label(charSequence, new Label.LabelStyle(this.skin.getFont(str), color)));
        }
        throw new IllegalStateException("Table must have a skin set to use this method.");
    }

    public Cell<Label> add(CharSequence charSequence, String str, String str2) {
        if (this.skin != null) {
            return add(new Label(charSequence, new Label.LabelStyle(this.skin.getFont(str), this.skin.getColor(str2))));
        }
        throw new IllegalStateException("Table must have a skin set to use this method.");
    }

    public Cell add() {
        return add((Actor) null);
    }
}
