package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.d;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.f0;
import com.badlogic.gdx.utils.s;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class TextArea extends TextField {
    int cursorLine;
    int firstLineShowing;
    private String lastText;
    s linesBreak;
    private int linesShowing;
    float moveOffset;
    private float prefRows;

    public class TextAreaListener extends TextField.TextFieldClickListener {
        public TextAreaListener() {
            super();
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField.TextFieldClickListener
        public boolean checkFocusTraversal(char c10) {
            return TextArea.this.focusTraversal && c10 == '\t';
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField.TextFieldClickListener
        public void goEnd(boolean z10) {
            if (!z10) {
                TextArea textArea = TextArea.this;
                if (textArea.cursorLine < textArea.getLines()) {
                    TextArea textArea2 = TextArea.this;
                    int i10 = textArea2.cursorLine;
                    int i11 = (i10 * 2) + 1;
                    s sVar = textArea2.linesBreak;
                    if (i11 < sVar.f33719b) {
                        textArea2.cursor = sVar.e((i10 * 2) + 1);
                        return;
                    }
                    return;
                }
            }
            TextArea textArea3 = TextArea.this;
            textArea3.cursor = textArea3.text.length();
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField.TextFieldClickListener
        public void goHome(boolean z10) {
            if (z10) {
                TextArea.this.cursor = 0;
                return;
            }
            TextArea textArea = TextArea.this;
            int i10 = textArea.cursorLine;
            int i11 = i10 * 2;
            s sVar = textArea.linesBreak;
            if (i11 < sVar.f33719b) {
                textArea.cursor = sVar.e(i10 * 2);
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField.TextFieldClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyDown(InputEvent inputEvent, int i10) {
            boolean zKeyDown = super.keyDown(inputEvent, i10);
            if (!TextArea.this.hasKeyboardFocus()) {
                return zKeyDown;
            }
            boolean z10 = g.f64390d.b(59) || g.f64390d.b(60);
            if (i10 != 20) {
                if (i10 == 19) {
                    if (z10) {
                        TextArea textArea = TextArea.this;
                        if (!textArea.hasSelection) {
                            textArea.selectionStart = textArea.cursor;
                            textArea.hasSelection = true;
                        }
                    } else {
                        TextArea.this.clearSelection();
                    }
                    TextArea textArea2 = TextArea.this;
                    textArea2.moveCursorLine(textArea2.cursorLine - 1);
                } else {
                    TextArea.this.moveOffset = -1.0f;
                }
                TextArea.this.showCursor();
                return true;
            }
            if (z10) {
                TextArea textArea3 = TextArea.this;
                if (!textArea3.hasSelection) {
                    textArea3.selectionStart = textArea3.cursor;
                    textArea3.hasSelection = true;
                }
            } else {
                TextArea.this.clearSelection();
            }
            TextArea textArea4 = TextArea.this;
            textArea4.moveCursorLine(textArea4.cursorLine + 1);
            scheduleKeyRepeatTask(i10);
            TextArea.this.showCursor();
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField.TextFieldClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyTyped(InputEvent inputEvent, char c10) {
            boolean zKeyTyped = super.keyTyped(inputEvent, c10);
            TextArea.this.showCursor();
            return zKeyTyped;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField.TextFieldClickListener
        public void setCursorPosition(float f10, float f11) {
            TextArea textArea = TextArea.this;
            textArea.moveOffset = -1.0f;
            TextField.TextFieldStyle textFieldStyle = textArea.style;
            Drawable drawable = textFieldStyle.background;
            BitmapFont bitmapFont = textFieldStyle.font;
            float height = textArea.getHeight();
            if (drawable != null) {
                height -= drawable.getTopHeight();
                f10 -= drawable.getLeftWidth();
            }
            float fMax = Math.max(0.0f, f10);
            if (drawable != null) {
                f11 -= drawable.getTopHeight();
            }
            TextArea textArea2 = TextArea.this;
            int iFloor = (int) Math.floor((height - f11) / bitmapFont.getLineHeight());
            TextArea textArea3 = TextArea.this;
            textArea2.cursorLine = iFloor + textArea3.firstLineShowing;
            textArea3.cursorLine = Math.max(0, Math.min(textArea3.cursorLine, textArea3.getLines() - 1));
            super.setCursorPosition(fMax, f11);
            TextArea.this.updateCurrentLine();
        }
    }

    public TextArea(String str, Skin skin) {
        super(str, skin);
    }

    private int calculateCurrentLineIndex(int i10) {
        int i11 = 0;
        while (true) {
            s sVar = this.linesBreak;
            if (i11 >= sVar.f33719b || i10 <= sVar.f33718a[i11]) {
                break;
            }
            i11++;
        }
        return i11;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public void calculateOffsets() {
        super.calculateOffsets();
        if (this.text.equals(this.lastText)) {
            return;
        }
        this.lastText = this.text;
        BitmapFont bitmapFont = this.style.font;
        float width = getWidth();
        Drawable drawable = this.style.background;
        float leftWidth = width - (drawable != null ? drawable.getLeftWidth() + this.style.background.getRightWidth() : 0.0f);
        this.linesBreak.c();
        f0 f0VarD = Actor.POOLS.d(d.class);
        d dVar = (d) f0VarD.obtain();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.text.length(); i12++) {
            char cCharAt = this.text.charAt(i12);
            if (cCharAt == '\r' || cCharAt == '\n') {
                this.linesBreak.a(i10);
                this.linesBreak.a(i12);
                i10 = i12 + 1;
            } else {
                if (!continueCursor(i12, 0)) {
                    i11 = i12;
                }
                dVar.g(bitmapFont, this.text.subSequence(i10, i12 + 1));
                if (dVar.f33055d > leftWidth) {
                    if (i10 >= i11) {
                        i11 = i12 - 1;
                    }
                    this.linesBreak.a(i10);
                    i11++;
                    this.linesBreak.a(i11);
                    i10 = i11;
                }
            }
        }
        f0VarD.free(dVar);
        if (i10 < this.text.length()) {
            this.linesBreak.a(i10);
            this.linesBreak.a(this.text.length());
        }
        showCursor();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public boolean continueCursor(int i10, int i11) {
        int[] iArr;
        int i12;
        int iCalculateCurrentLineIndex = calculateCurrentLineIndex(i10 + i11);
        if (!super.continueCursor(i10, i11)) {
            return false;
        }
        if (iCalculateCurrentLineIndex < 0) {
            return true;
        }
        s sVar = this.linesBreak;
        return iCalculateCurrentLineIndex >= sVar.f33719b + (-2) || (i12 = (iArr = sVar.f33718a)[iCalculateCurrentLineIndex + 1]) != i10 || i12 == iArr[iCalculateCurrentLineIndex + 2];
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public InputListener createInputListener() {
        return new TextAreaListener();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public void drawCursor(Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, float f10, float f11) {
        drawable.draw(aVar, f10 + getCursorX(), f11 + getCursorY(), drawable.getMinWidth(), bitmapFont.getLineHeight());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public void drawSelection(Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, float f10, float f11) {
        float f12;
        float f13;
        int i10 = this.firstLineShowing * 2;
        int iMin = Math.min(this.cursor, this.selectionStart);
        int iMax = Math.max(this.cursor, this.selectionStart);
        BitmapFont.a data = bitmapFont.getData();
        float lineHeight = this.style.font.getLineHeight();
        float lineHeight2 = 0.0f;
        while (true) {
            int i11 = i10 + 1;
            s sVar = this.linesBreak;
            if (i11 >= sVar.f33719b || i10 >= (this.firstLineShowing + this.linesShowing) * 2) {
                return;
            }
            int iE = sVar.e(i10);
            int iE2 = this.linesBreak.e(i11);
            if ((iMin >= iE || iMin >= iE2 || iMax >= iE || iMax >= iE2) && (iMin <= iE || iMin <= iE2 || iMax <= iE || iMax <= iE2)) {
                int iMax2 = Math.max(iE, iMin);
                int iMin2 = Math.min(iE2, iMax);
                BitmapFont.b bVarB = data.b(this.displayText.charAt(iE));
                if (bVarB == null) {
                    f12 = 0.0f;
                    f13 = 0.0f;
                } else if (iMax2 == iE) {
                    f13 = bVarB.f32967n ? 0.0f : ((-bVarB.f32963j) * data.f32943o) - data.f32936h;
                    f12 = 0.0f;
                } else {
                    f12 = bVarB.f32967n ? 0.0f : ((-bVarB.f32963j) * data.f32943o) - data.f32936h;
                    f13 = 0.0f;
                }
                drawable.draw(aVar, f10 + (this.glyphPositions.h(iMax2) - this.glyphPositions.h(iE)) + f12, (f11 - lineHeight) - lineHeight2, (this.glyphPositions.h(iMin2) - this.glyphPositions.h(iMax2)) + f13, bitmapFont.getLineHeight());
            }
            lineHeight2 += bitmapFont.getLineHeight();
            i10 += 2;
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public void drawText(com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, float f10, float f11) {
        float lineHeight = (-(this.style.font.getLineHeight() - this.textHeight)) / 2.0f;
        for (int i10 = this.firstLineShowing * 2; i10 < (this.firstLineShowing + this.linesShowing) * 2; i10 += 2) {
            s sVar = this.linesBreak;
            if (i10 >= sVar.f33719b) {
                return;
            }
            int[] iArr = sVar.f33718a;
            bitmapFont.draw(aVar, this.displayText, f10, f11 + lineHeight, iArr[i10], iArr[i10 + 1], 0.0f, 8, false);
            lineHeight -= bitmapFont.getLineHeight();
        }
    }

    public int getCursorLine() {
        return this.cursorLine;
    }

    public float getCursorX() {
        BitmapFont.a data = this.style.font.getData();
        int i10 = this.cursor;
        int i11 = this.glyphPositions.f33693b;
        float fH = 0.0f;
        if (i10 < i11) {
            int i12 = this.cursorLine;
            int i13 = i12 * 2;
            s sVar = this.linesBreak;
            if (i13 < sVar.f33719b) {
                int i14 = sVar.f33718a[i12 * 2];
                BitmapFont.b bVarB = data.b(this.displayText.charAt(i14));
                if (bVarB != null && !bVarB.f32967n) {
                    fH = ((-bVarB.f32963j) * data.f32943o) - data.f32936h;
                }
                fH += this.glyphPositions.h(this.cursor) - this.glyphPositions.h(i14);
            }
        }
        return fH + data.f32946r;
    }

    public float getCursorY() {
        return (-((this.cursorLine - this.firstLineShowing) + 1)) * this.style.font.getLineHeight();
    }

    public int getFirstLineShowing() {
        return this.firstLineShowing;
    }

    public int getLines() {
        return (this.linesBreak.f33719b / 2) + (newLineAtEnd() ? 1 : 0);
    }

    public int getLinesShowing() {
        return this.linesShowing;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField, com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (this.prefRows <= 0.0f) {
            return super.getPrefHeight();
        }
        float fCeil = (float) Math.ceil(this.style.font.getLineHeight() * this.prefRows);
        Drawable drawable = this.style.background;
        return drawable != null ? Math.max(fCeil + drawable.getBottomHeight() + this.style.background.getTopHeight(), this.style.background.getMinHeight()) : fCeil;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public float getTextY(BitmapFont bitmapFont, Drawable drawable) {
        float height = getHeight();
        if (drawable != null) {
            height -= drawable.getTopHeight();
        }
        return bitmapFont.usesIntegerPositions() ? (int) height : height;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public void initialize() {
        super.initialize();
        this.writeEnters = true;
        this.linesBreak = new s();
        this.cursorLine = 0;
        this.firstLineShowing = 0;
        this.moveOffset = -1.0f;
        this.linesShowing = 0;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public int letterUnderCursor(float f10) {
        s sVar = this.linesBreak;
        int i10 = sVar.f33719b;
        if (i10 <= 0) {
            return 0;
        }
        int i11 = this.cursorLine;
        if (i11 * 2 >= i10) {
            return this.text.length();
        }
        float[] fArr = this.glyphPositions.f33692a;
        int[] iArr = sVar.f33718a;
        int i12 = iArr[i11 * 2];
        float f11 = f10 + fArr[i12];
        int i13 = iArr[(i11 * 2) + 1];
        while (i12 < i13 && fArr[i12] <= f11) {
            i12++;
        }
        return (i12 <= 0 || fArr[i12] - f11 > f11 - fArr[i12 + (-1)]) ? Math.max(0, i12 - 1) : i12;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public void moveCursor(boolean z10, boolean z11) {
        int i10 = z10 ? 1 : -1;
        int i11 = this.cursorLine;
        int i12 = (i11 * 2) + i10;
        if (i12 >= 0) {
            int i13 = i12 + 1;
            s sVar = this.linesBreak;
            if (i13 < sVar.f33719b) {
                int[] iArr = sVar.f33718a;
                int i14 = iArr[i12];
                int i15 = this.cursor;
                if (i14 == i15 && iArr[i13] == i15) {
                    this.cursorLine = i11 + i10;
                    if (z11) {
                        super.moveCursor(z10, z11);
                    }
                    showCursor();
                } else {
                    super.moveCursor(z10, z11);
                }
            } else {
                super.moveCursor(z10, z11);
            }
        } else {
            super.moveCursor(z10, z11);
        }
        updateCurrentLine();
    }

    public void moveCursorLine(int i10) {
        if (i10 < 0) {
            this.cursorLine = 0;
            this.cursor = 0;
            this.moveOffset = -1.0f;
            return;
        }
        if (i10 >= getLines()) {
            int lines = getLines() - 1;
            this.cursor = this.text.length();
            if (i10 > getLines() || lines == this.cursorLine) {
                this.moveOffset = -1.0f;
            }
            this.cursorLine = lines;
            return;
        }
        int i11 = this.cursorLine;
        if (i10 != i11) {
            float f10 = this.moveOffset;
            float fH = 0.0f;
            if (f10 < 0.0f) {
                if (this.linesBreak.f33719b > i11 * 2) {
                    fH = this.glyphPositions.h(this.cursor) - this.glyphPositions.h(this.linesBreak.e(this.cursorLine * 2));
                }
                this.moveOffset = fH;
            }
            this.cursorLine = i10;
            int i12 = i10 * 2;
            s sVar = this.linesBreak;
            this.cursor = i12 >= sVar.f33719b ? this.text.length() : sVar.e(i10 * 2);
            while (this.cursor < this.text.length() && this.cursor <= this.linesBreak.e((this.cursorLine * 2) + 1) - 1 && this.glyphPositions.h(this.cursor) - this.glyphPositions.h(this.linesBreak.e(this.cursorLine * 2)) < this.moveOffset) {
                this.cursor++;
            }
            showCursor();
        }
    }

    public boolean newLineAtEnd() {
        if (this.text.length() == 0) {
            return false;
        }
        String str = this.text;
        if (str.charAt(str.length() - 1) != '\n') {
            String str2 = this.text;
            if (str2.charAt(str2.length() - 1) != '\r') {
                return false;
            }
        }
        return true;
    }

    public void setPrefRows(float f10) {
        this.prefRows = f10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField
    public void setSelection(int i10, int i11) {
        super.setSelection(i10, i11);
        updateCurrentLine();
    }

    public void showCursor() {
        updateCurrentLine();
        updateFirstLineShowing();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void sizeChanged() {
        float topHeight;
        this.lastText = null;
        TextField.TextFieldStyle textFieldStyle = this.style;
        BitmapFont bitmapFont = textFieldStyle.font;
        Drawable drawable = textFieldStyle.background;
        float height = getHeight();
        if (drawable == null) {
            topHeight = 0.0f;
        } else {
            topHeight = drawable.getTopHeight() + drawable.getBottomHeight();
        }
        this.linesShowing = (int) Math.floor((height - topHeight) / bitmapFont.getLineHeight());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x0050  */
    public void updateCurrentLine() {
        int iCalculateCurrentLineIndex = calculateCurrentLineIndex(this.cursor);
        int i10 = iCalculateCurrentLineIndex / 2;
        if (iCalculateCurrentLineIndex % 2 != 0) {
            int i11 = iCalculateCurrentLineIndex + 1;
            s sVar = this.linesBreak;
            if (i11 < sVar.f33719b) {
                int i12 = this.cursor;
                int[] iArr = sVar.f33718a;
                int i13 = iArr[iCalculateCurrentLineIndex];
                if (i12 != i13 || iArr[i11] != i13) {
                    if (i10 >= this.linesBreak.f33719b / 2 || this.text.length() == 0) {
                        this.cursorLine = i10;
                    } else {
                        String str = this.text;
                        if (str.charAt(str.length() - 1) != '\n') {
                            String str2 = this.text;
                            if (str2.charAt(str2.length() - 1) == '\r') {
                                this.cursorLine = i10;
                            }
                        } else {
                            this.cursorLine = i10;
                        }
                    }
                }
            } else if (i10 >= this.linesBreak.f33719b / 2) {
                this.cursorLine = i10;
            } else {
                this.cursorLine = i10;
            }
        } else if (i10 >= this.linesBreak.f33719b / 2) {
            this.cursorLine = i10;
        } else {
            this.cursorLine = i10;
        }
        updateFirstLineShowing();
    }

    public void updateFirstLineShowing() {
        int i10 = this.cursorLine;
        int i11 = this.firstLineShowing;
        if (i10 == i11) {
            return;
        }
        int i12 = i10 >= i11 ? 1 : -1;
        while (true) {
            int i13 = this.firstLineShowing;
            int i14 = this.cursorLine;
            if (i13 <= i14 && (this.linesShowing + i13) - 1 >= i14) {
                return;
            } else {
                this.firstLineShowing = i13 + i12;
            }
        }
    }

    public TextArea(String str, Skin skin, String str2) {
        super(str, skin, str2);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField, com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(TextField.TextFieldStyle textFieldStyle) {
        if (textFieldStyle == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = textFieldStyle;
        this.textHeight = textFieldStyle.font.getCapHeight() - textFieldStyle.font.getDescent();
        if (this.text != null) {
            updateDisplayText();
        }
        invalidateHierarchy();
    }

    public TextArea(String str, TextField.TextFieldStyle textFieldStyle) {
        super(str, textFieldStyle);
    }
}
