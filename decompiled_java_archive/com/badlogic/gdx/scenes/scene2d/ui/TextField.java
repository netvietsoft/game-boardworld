package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.d;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Disableable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.UIUtils;
import com.badlogic.gdx.utils.h;
import com.badlogic.gdx.utils.o;
import com.badlogic.gdx.utils.t0;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class TextField extends Widget implements Disableable, Styleable<TextFieldStyle> {
    protected static final char BACKSPACE = '\b';
    protected static final char BULLET = 149;
    protected static final char CARRIAGE_RETURN = '\r';
    protected static final char DELETE = 127;
    protected static final char NEWLINE = '\n';
    protected static final char TAB = '\t';
    final t0.a blinkTask;
    float blinkTime;
    h clipboard;
    protected int cursor;
    boolean cursorOn;
    boolean disabled;
    protected CharSequence displayText;
    TextFieldFilter filter;
    boolean focusTraversal;
    boolean focused;
    protected float fontOffset;
    protected final o glyphPositions;
    protected boolean hasSelection;
    InputListener inputListener;
    final b keyRepeatTask;
    OnscreenKeyboard keyboard;
    long lastChangeTime;
    protected final d layout;
    TextFieldListener listener;
    private int maxLength;
    private String messageText;
    boolean onlyFontChars;
    private StringBuilder passwordBuffer;
    private char passwordCharacter;
    boolean passwordMode;
    boolean programmaticChangeEvents;
    float renderOffset;
    protected int selectionStart;
    private float selectionWidth;
    private float selectionX;
    TextFieldStyle style;
    protected String text;
    private int textHAlign;
    protected float textHeight;
    protected float textOffset;
    String undoText;
    protected int visibleTextEnd;
    protected int visibleTextStart;
    protected boolean writeEnters;
    private static final Vector2 tmp1 = new Vector2();
    private static final Vector2 tmp2 = new Vector2();
    private static final Vector2 tmp3 = new Vector2();
    public static float keyRepeatInitialTime = 0.4f;
    public static float keyRepeatTime = 0.1f;

    public static class DefaultOnscreenKeyboard implements OnscreenKeyboard {
        @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField.OnscreenKeyboard
        public void show(boolean z10) {
            g.f64390d.q(z10);
        }
    }

    public interface OnscreenKeyboard {
        void show(boolean z10);
    }

    public class TextFieldClickListener extends ClickListener {
        public TextFieldClickListener() {
        }

        public boolean checkFocusTraversal(char c10) {
            if (!TextField.this.focusTraversal) {
                return false;
            }
            if (c10 == '\t') {
                return true;
            }
            if (c10 == '\r' || c10 == '\n') {
                return UIUtils.isAndroid || UIUtils.isIos;
            }
            return false;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            int tapCount = getTapCount() % 4;
            if (tapCount == 0) {
                TextField.this.clearSelection();
            }
            if (tapCount == 2) {
                int[] iArrWordUnderCursor = TextField.this.wordUnderCursor(f10);
                TextField.this.setSelection(iArrWordUnderCursor[0], iArrWordUnderCursor[1]);
            }
            if (tapCount == 3) {
                TextField.this.selectAll();
            }
        }

        public void goEnd(boolean z10) {
            TextField textField = TextField.this;
            textField.cursor = textField.text.length();
        }

        public void goHome(boolean z10) {
            TextField.this.cursor = 0;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyDown(InputEvent inputEvent, int i10) {
            boolean z10;
            boolean z11;
            TextField textField = TextField.this;
            if (textField.disabled) {
                return false;
            }
            textField.cursorOn = textField.focused;
            textField.blinkTask.cancel();
            TextField textField2 = TextField.this;
            if (textField2.focused) {
                t0.a aVar = textField2.blinkTask;
                float f10 = textField2.blinkTime;
                t0.d(aVar, f10, f10);
            }
            if (!TextField.this.hasKeyboardFocus()) {
                return false;
            }
            boolean zCtrl = UIUtils.ctrl();
            boolean z12 = true;
            boolean z13 = zCtrl && !TextField.this.passwordMode;
            if (zCtrl) {
                if (i10 == 29) {
                    TextField.this.selectAll();
                    return true;
                }
                if (i10 != 31) {
                    if (i10 == 50) {
                        TextField textField3 = TextField.this;
                        textField3.paste(textField3.clipboard.b(), true);
                        z11 = true;
                    } else {
                        if (i10 == 52) {
                            TextField.this.cut(true);
                            return true;
                        }
                        if (i10 == 54) {
                            TextField textField4 = TextField.this;
                            String str = textField4.text;
                            textField4.setText(textField4.undoText);
                            TextField textField5 = TextField.this;
                            textField5.undoText = str;
                            textField5.updateDisplayText();
                            return true;
                        }
                        if (i10 != 124) {
                            z11 = false;
                        }
                    }
                    z10 = z11;
                }
                TextField.this.copy();
                return true;
            }
            z10 = true;
            z11 = false;
            if (UIUtils.shift()) {
                if (i10 == 112) {
                    TextField.this.cut(true);
                } else if (i10 == 124) {
                    TextField textField6 = TextField.this;
                    textField6.paste(textField6.clipboard.b(), true);
                }
                TextField textField7 = TextField.this;
                int i11 = textField7.cursor;
                if (i10 == 3) {
                    goHome(z13);
                } else if (i10 != 123) {
                    if (i10 != 21) {
                        if (i10 == 22) {
                            textField7.moveCursor(true, z13);
                        }
                        z12 = z11;
                    } else {
                        textField7.moveCursor(false, z13);
                    }
                    z11 = true;
                } else {
                    goEnd(z13);
                }
                TextField textField8 = TextField.this;
                if (!textField8.hasSelection) {
                    textField8.selectionStart = i11;
                    textField8.hasSelection = true;
                }
                z10 = true;
                z12 = z11;
            } else {
                if (i10 == 3) {
                    goHome(z13);
                    TextField.this.clearSelection();
                } else if (i10 != 123) {
                    if (i10 == 21) {
                        TextField.this.moveCursor(false, z13);
                        TextField.this.clearSelection();
                    } else if (i10 != 22) {
                        z12 = z11;
                    } else {
                        TextField.this.moveCursor(true, z13);
                        TextField.this.clearSelection();
                    }
                    z10 = true;
                } else {
                    goEnd(z13);
                    TextField.this.clearSelection();
                }
                z10 = true;
                z12 = z11;
            }
            TextField textField9 = TextField.this;
            textField9.cursor = f.f(textField9.cursor, 0, textField9.text.length());
            if (z12) {
                scheduleKeyRepeatTask(i10);
            }
            return z10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyTyped(InputEvent inputEvent, char c10) {
            boolean z10;
            TextField textField;
            TextFieldFilter textFieldFilter;
            TextField textField2 = TextField.this;
            if (textField2.disabled) {
                return false;
            }
            if (c10 != '\r') {
                switch (c10) {
                    case '\b':
                    case '\t':
                    case '\n':
                        break;
                    default:
                        if (c10 < ' ') {
                            return false;
                        }
                        break;
                }
            }
            if (!textField2.hasKeyboardFocus()) {
                return false;
            }
            if (UIUtils.isMac && g.f64390d.b(63)) {
                return true;
            }
            if (checkFocusTraversal(c10)) {
                TextField.this.next(UIUtils.shift());
            } else {
                boolean z11 = c10 == '\r' || c10 == '\n';
                boolean z12 = c10 == 127;
                boolean z13 = c10 == '\b';
                TextField textField3 = TextField.this;
                if (z11) {
                    z10 = textField3.writeEnters;
                } else {
                    z10 = !textField3.onlyFontChars || textField3.style.font.getData().e(c10);
                }
                boolean z14 = z13 || z12;
                if (z10 || z14) {
                    TextField textField4 = TextField.this;
                    String str = textField4.text;
                    int i10 = textField4.cursor;
                    if (z14) {
                        if (textField4.hasSelection) {
                            textField4.cursor = textField4.delete(false);
                        } else {
                            if (z13 && i10 > 0) {
                                StringBuilder sb = new StringBuilder();
                                TextField textField5 = TextField.this;
                                sb.append(textField5.text.substring(0, textField5.cursor - 1));
                                TextField textField6 = TextField.this;
                                String str2 = textField6.text;
                                int i11 = textField6.cursor;
                                textField6.cursor = i11 - 1;
                                sb.append(str2.substring(i11));
                                textField4.text = sb.toString();
                                TextField.this.renderOffset = 0.0f;
                            }
                            if (z12) {
                                TextField textField7 = TextField.this;
                                if (textField7.cursor < textField7.text.length()) {
                                    TextField textField8 = TextField.this;
                                    StringBuilder sb2 = new StringBuilder();
                                    TextField textField9 = TextField.this;
                                    sb2.append(textField9.text.substring(0, textField9.cursor));
                                    TextField textField10 = TextField.this;
                                    sb2.append(textField10.text.substring(textField10.cursor + 1));
                                    textField8.text = sb2.toString();
                                }
                            }
                        }
                    }
                    if (z10 && !z14) {
                        if (!z11 && (textFieldFilter = (textField = TextField.this).filter) != null && !textFieldFilter.acceptChar(textField, c10)) {
                            return true;
                        }
                        TextField textField11 = TextField.this;
                        int length = textField11.text.length();
                        TextField textField12 = TextField.this;
                        if (!textField11.withinMaxLength(length - (textField12.hasSelection ? Math.abs(textField12.cursor - textField12.selectionStart) : 0))) {
                            return true;
                        }
                        TextField textField13 = TextField.this;
                        if (textField13.hasSelection) {
                            textField13.cursor = textField13.delete(false);
                        }
                        String strValueOf = z11 ? "\n" : String.valueOf(c10);
                        TextField textField14 = TextField.this;
                        int i12 = textField14.cursor;
                        textField14.cursor = i12 + 1;
                        textField14.text = textField14.insert(i12, strValueOf, textField14.text);
                    }
                    TextField textField15 = TextField.this;
                    String str3 = textField15.undoText;
                    if (textField15.changeText(str, textField15.text)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j10 = jCurrentTimeMillis - 750;
                        TextField textField16 = TextField.this;
                        if (j10 > textField16.lastChangeTime) {
                            textField16.undoText = str;
                        }
                        textField16.lastChangeTime = jCurrentTimeMillis;
                        textField16.updateDisplayText();
                    } else if (!TextField.this.text.equals(str)) {
                        TextField.this.cursor = i10;
                    }
                }
            }
            TextField textField17 = TextField.this;
            TextFieldListener textFieldListener = textField17.listener;
            if (textFieldListener != null) {
                textFieldListener.keyTyped(textField17, c10);
            }
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyUp(InputEvent inputEvent, int i10) {
            TextField textField = TextField.this;
            if (textField.disabled) {
                return false;
            }
            textField.keyRepeatTask.cancel();
            return true;
        }

        public void scheduleKeyRepeatTask(int i10) {
            if (TextField.this.keyRepeatTask.isScheduled() && TextField.this.keyRepeatTask.keycode == i10) {
                return;
            }
            b bVar = TextField.this.keyRepeatTask;
            bVar.keycode = i10;
            bVar.cancel();
            t0.d(TextField.this.keyRepeatTask, TextField.keyRepeatInitialTime, TextField.keyRepeatTime);
        }

        public void setCursorPosition(float f10, float f11) {
            TextField textField = TextField.this;
            textField.cursor = textField.letterUnderCursor(f10);
            TextField textField2 = TextField.this;
            textField2.cursorOn = textField2.focused;
            textField2.blinkTask.cancel();
            TextField textField3 = TextField.this;
            if (textField3.focused) {
                t0.a aVar = textField3.blinkTask;
                float f12 = textField3.blinkTime;
                t0.d(aVar, f12, f12);
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (!super.touchDown(inputEvent, f10, f11, i10, i11)) {
                return false;
            }
            if (i10 == 0 && i11 != 0) {
                return false;
            }
            if (TextField.this.disabled) {
                return true;
            }
            setCursorPosition(f10, f11);
            TextField textField = TextField.this;
            textField.selectionStart = textField.cursor;
            Stage stage = textField.getStage();
            if (stage != null) {
                stage.setKeyboardFocus(TextField.this);
            }
            TextField.this.keyboard.show(true);
            TextField.this.hasSelection = true;
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            super.touchDragged(inputEvent, f10, f11, i10);
            setCursorPosition(f10, f11);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            TextField textField = TextField.this;
            if (textField.selectionStart == textField.cursor) {
                textField.hasSelection = false;
            }
            super.touchUp(inputEvent, f10, f11, i10, i11);
        }
    }

    public interface TextFieldFilter {

        public static class DigitsOnlyFilter implements TextFieldFilter {
            @Override // com.badlogic.gdx.scenes.scene2d.ui.TextField.TextFieldFilter
            public boolean acceptChar(TextField textField, char c10) {
                return Character.isDigit(c10);
            }
        }

        boolean acceptChar(TextField textField, char c10);
    }

    public interface TextFieldListener {
        void keyTyped(TextField textField, char c10);
    }

    public static class TextFieldStyle {
        public Drawable background;
        public Drawable cursor;
        public Drawable disabledBackground;
        public Color disabledFontColor;
        public Drawable focusedBackground;
        public Color focusedFontColor;
        public BitmapFont font;
        public Color fontColor;
        public BitmapFont messageFont;
        public Color messageFontColor;
        public Drawable selection;

        public TextFieldStyle() {
        }

        public TextFieldStyle(BitmapFont bitmapFont, Color color, Drawable drawable, Drawable drawable2, Drawable drawable3) {
            this.font = bitmapFont;
            this.fontColor = color;
            this.cursor = drawable;
            this.selection = drawable2;
            this.background = drawable3;
        }

        public TextFieldStyle(TextFieldStyle textFieldStyle) {
            this.font = textFieldStyle.font;
            if (textFieldStyle.fontColor != null) {
                this.fontColor = new Color(textFieldStyle.fontColor);
            }
            if (textFieldStyle.focusedFontColor != null) {
                this.focusedFontColor = new Color(textFieldStyle.focusedFontColor);
            }
            if (textFieldStyle.disabledFontColor != null) {
                this.disabledFontColor = new Color(textFieldStyle.disabledFontColor);
            }
            this.background = textFieldStyle.background;
            this.focusedBackground = textFieldStyle.focusedBackground;
            this.disabledBackground = textFieldStyle.disabledBackground;
            this.cursor = textFieldStyle.cursor;
            this.selection = textFieldStyle.selection;
            this.messageFont = textFieldStyle.messageFont;
            if (textFieldStyle.messageFontColor != null) {
                this.messageFontColor = new Color(textFieldStyle.messageFontColor);
            }
        }
    }

    public class a extends t0.a {
        public a() {
        }

        @Override // com.badlogic.gdx.utils.t0.a, java.lang.Runnable
        public void run() {
            if (TextField.this.getStage() == null) {
                cancel();
                return;
            }
            TextField textField = TextField.this;
            textField.cursorOn = !textField.cursorOn;
            g.f64388b.g();
        }
    }

    public class b extends t0.a {
        int keycode;

        public b() {
        }

        @Override // com.badlogic.gdx.utils.t0.a, java.lang.Runnable
        public void run() {
            if (TextField.this.getStage() == null) {
                cancel();
            } else {
                TextField.this.inputListener.keyDown(null, this.keycode);
            }
        }
    }

    public TextField(String str, Skin skin) {
        this(str, (TextFieldStyle) skin.get(TextFieldStyle.class));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x006a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    private TextField findNextTextField(com.badlogic.gdx.utils.b<Actor> bVar, TextField textField, Vector2 vector2, Vector2 vector3, boolean z10) {
        Vector2 vector4;
        Vector2 vector5;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i10 = bVar.f33589b;
        TextField textFieldFindNextTextField = textField;
        int i11 = 0;
        while (i11 < i10) {
            Actor actor = bVar.get(i11);
            if (!(actor instanceof TextField)) {
                if (actor instanceof Group) {
                    vector4 = vector2;
                    vector5 = vector3;
                    z11 = z10;
                    textFieldFindNextTextField = findNextTextField(((Group) actor).getChildren(), textFieldFindNextTextField, vector4, vector5, z11);
                }
                i11++;
                vector2 = vector4;
                vector3 = vector5;
                z10 = z11;
            } else if (actor != this) {
                TextField textField2 = (TextField) actor;
                if (!textField2.isDisabled() && textField2.focusTraversal && textField2.ascendantsVisible()) {
                    Vector2 vector2LocalToStageCoordinates = actor.getParent().localToStageCoordinates(tmp3.set(actor.getX(), actor.getY()));
                    float f10 = vector2LocalToStageCoordinates.f33322y;
                    float f11 = vector3.f33322y;
                    if (f10 == f11) {
                        z12 = false;
                    } else {
                        if ((f10 < f11) ^ z10) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                    if (f10 != f11) {
                        z13 = false;
                    } else {
                        if ((vector2LocalToStageCoordinates.f33321x > vector3.f33321x) ^ z10) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    }
                    if (z12 || z13) {
                        if (textFieldFindNextTextField != null) {
                            float f12 = vector2.f33322y;
                            if (f10 != f12) {
                                if ((f10 > f12) ^ z10) {
                                    z14 = true;
                                }
                            }
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        if (!z14) {
                            if (f10 == vector2.f33322y) {
                                z15 = ((vector2LocalToStageCoordinates.f33321x > vector2.f33321x ? 1 : (vector2LocalToStageCoordinates.f33321x == vector2.f33321x ? 0 : -1)) < 0) ^ z10;
                            }
                            z14 = z15;
                        }
                        if (z14) {
                            vector2.set(vector2LocalToStageCoordinates);
                            textFieldFindNextTextField = textField2;
                        }
                    }
                }
            }
            vector4 = vector2;
            vector5 = vector3;
            z11 = z10;
            i11++;
            vector2 = vector4;
            vector3 = vector5;
            z10 = z11;
        }
        return textFieldFindNextTextField;
    }

    public void appendText(String str) {
        if (str == null) {
            str = "";
        }
        clearSelection();
        this.cursor = this.text.length();
        paste(str, this.programmaticChangeEvents);
    }

    public void calculateOffsets() {
        float width = getWidth();
        Drawable backgroundDrawable = getBackgroundDrawable();
        if (backgroundDrawable != null) {
            width -= backgroundDrawable.getLeftWidth() + backgroundDrawable.getRightWidth();
        }
        o oVar = this.glyphPositions;
        int i10 = oVar.f33693b;
        float[] fArr = oVar.f33692a;
        int i11 = i10 - 1;
        int iF = f.f(this.cursor, 0, i11);
        this.cursor = iF;
        float f10 = fArr[Math.max(0, iF - 1)];
        float f11 = this.renderOffset;
        float f12 = f10 + f11;
        float f13 = 0.0f;
        if (f12 <= 0.0f) {
            this.renderOffset = f11 - f12;
        } else {
            float f14 = fArr[Math.min(i11, this.cursor + 1)] - width;
            if ((-this.renderOffset) < f14) {
                this.renderOffset = -f14;
            }
        }
        float f15 = fArr[i11];
        int i12 = i10 - 2;
        float f16 = 0.0f;
        while (i12 >= 0) {
            float f17 = fArr[i12];
            if (f15 - f17 > width) {
                break;
            }
            i12--;
            f16 = f17;
        }
        if ((-this.renderOffset) > f16) {
            this.renderOffset = -f16;
        }
        this.visibleTextStart = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            float f18 = fArr[i13];
            if (f18 >= (-this.renderOffset)) {
                this.visibleTextStart = i13;
                f13 = f18;
                break;
            }
        }
        int i14 = this.visibleTextStart + 1;
        float f19 = width - this.renderOffset;
        int iMin = Math.min(this.displayText.length(), i10);
        while (i14 <= iMin && fArr[i14] <= f19) {
            i14++;
        }
        int iMax = Math.max(0, i14 - 1);
        this.visibleTextEnd = iMax;
        int i15 = this.textHAlign;
        if ((i15 & 8) == 0) {
            float f20 = ((width - fArr[iMax]) - this.fontOffset) + f13;
            this.textOffset = f20;
            if ((i15 & 1) != 0) {
                this.textOffset = Math.round(f20 * 0.5f);
            }
        } else {
            this.textOffset = f13 + this.renderOffset;
        }
        if (this.hasSelection) {
            int iMin2 = Math.min(this.cursor, this.selectionStart);
            int iMax2 = Math.max(this.cursor, this.selectionStart);
            float fMax = Math.max(fArr[iMin2] - fArr[this.visibleTextStart], -this.textOffset);
            float fMin = Math.min(fArr[iMax2] - fArr[this.visibleTextStart], width - this.textOffset);
            this.selectionX = fMax;
            this.selectionWidth = (fMin - fMax) - this.style.font.getData().f32946r;
        }
    }

    public boolean changeText(String str, String str2) {
        if (str2.equals(str)) {
            return false;
        }
        this.text = str2;
        ChangeListener.ChangeEvent changeEvent = (ChangeListener.ChangeEvent) Actor.POOLS.f(ChangeListener.ChangeEvent.class);
        boolean zFire = fire(changeEvent);
        if (zFire) {
            this.text = str;
        }
        Actor.POOLS.c(changeEvent);
        return !zFire;
    }

    public void clearSelection() {
        this.hasSelection = false;
    }

    public boolean continueCursor(int i10, int i11) {
        return isWordCharacter(this.text.charAt(i10 + i11));
    }

    public void copy() {
        if (!this.hasSelection || this.passwordMode) {
            return;
        }
        this.clipboard.a(this.text.substring(Math.min(this.cursor, this.selectionStart), Math.max(this.cursor, this.selectionStart)));
    }

    public InputListener createInputListener() {
        return new TextFieldClickListener();
    }

    public void cut() {
        cut(this.programmaticChangeEvents);
    }

    public int delete(boolean z10) {
        int i10 = this.selectionStart;
        int i11 = this.cursor;
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        StringBuilder sb = new StringBuilder();
        String strSubstring = "";
        sb.append(iMin > 0 ? this.text.substring(0, iMin) : "");
        if (iMax < this.text.length()) {
            String str = this.text;
            strSubstring = str.substring(iMax, str.length());
        }
        sb.append(strSubstring);
        String string = sb.toString();
        if (z10) {
            changeText(this.text, string);
        } else {
            this.text = string;
        }
        clearSelection();
        return iMin;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        Color color;
        float leftWidth;
        float rightWidth;
        com.badlogic.gdx.graphics.g2d.a aVar2;
        boolean zHasKeyboardFocus = hasKeyboardFocus();
        if (zHasKeyboardFocus != this.focused || (zHasKeyboardFocus && !this.blinkTask.isScheduled())) {
            this.focused = zHasKeyboardFocus;
            this.blinkTask.cancel();
            this.cursorOn = zHasKeyboardFocus;
            if (zHasKeyboardFocus) {
                t0.a aVar3 = this.blinkTask;
                float f11 = this.blinkTime;
                t0.d(aVar3, f11, f11);
            } else {
                this.keyRepeatTask.cancel();
            }
        } else if (!zHasKeyboardFocus) {
            this.cursorOn = false;
        }
        TextFieldStyle textFieldStyle = this.style;
        BitmapFont bitmapFont = textFieldStyle.font;
        if ((!this.disabled || (color = textFieldStyle.disabledFontColor) == null) && (!zHasKeyboardFocus || (color = textFieldStyle.focusedFontColor) == null)) {
            color = textFieldStyle.fontColor;
        }
        Color color2 = color;
        Drawable drawable = textFieldStyle.selection;
        Drawable drawable2 = textFieldStyle.cursor;
        Drawable backgroundDrawable = getBackgroundDrawable();
        Color color3 = getColor();
        float x10 = getX();
        float y10 = getY();
        float width = getWidth();
        float height = getHeight();
        aVar.setColor(color3.f32886r, color3.f32885g, color3.f32884b, color3.f32883a * f10);
        float f12 = 0.0f;
        if (backgroundDrawable != null) {
            drawBackground(backgroundDrawable, aVar, x10, y10, width, height);
            leftWidth = backgroundDrawable.getLeftWidth();
            rightWidth = backgroundDrawable.getRightWidth();
        } else {
            leftWidth = 0.0f;
            rightWidth = 0.0f;
        }
        float textY = getTextY(bitmapFont, backgroundDrawable);
        calculateOffsets();
        if (zHasKeyboardFocus && this.hasSelection && drawable != null) {
            drawSelection(drawable, aVar, bitmapFont, x10 + leftWidth, y10 + textY);
        }
        if (bitmapFont.isFlipped()) {
            f12 = -this.textHeight;
        }
        if (this.displayText.length() != 0) {
            aVar2 = aVar;
            BitmapFont.a data = bitmapFont.getData();
            boolean z10 = data.f32945q;
            data.f32945q = false;
            bitmapFont.setColor(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a * color3.f32883a * f10);
            drawText(aVar2, bitmapFont, x10 + leftWidth, y10 + textY + f12);
            data.f32945q = z10;
        } else if ((!zHasKeyboardFocus || this.disabled) && this.messageText != null) {
            TextFieldStyle textFieldStyle2 = this.style;
            BitmapFont bitmapFont2 = textFieldStyle2.messageFont;
            if (bitmapFont2 == null) {
                bitmapFont2 = bitmapFont;
            }
            Color color4 = textFieldStyle2.messageFontColor;
            if (color4 != null) {
                bitmapFont2.setColor(color4.f32886r, color4.f32885g, color4.f32884b, color4.f32883a * color3.f32883a * f10);
            } else {
                bitmapFont2.setColor(0.7f, 0.7f, 0.7f, color3.f32883a * f10);
            }
            drawMessageText(aVar, bitmapFont2, x10 + leftWidth, y10 + textY + f12, (width - leftWidth) - rightWidth);
            aVar2 = aVar;
        } else {
            aVar2 = aVar;
        }
        if (this.disabled || !this.cursorOn || drawable2 == null) {
            return;
        }
        drawCursor(drawable2, aVar2, bitmapFont, x10 + leftWidth, y10 + textY);
    }

    public void drawBackground(Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12, float f13) {
        drawable.draw(aVar, f10, f11, f12, f13);
    }

    public void drawCursor(Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, float f10, float f11) {
        drawable.draw(aVar, (((f10 + this.textOffset) + this.glyphPositions.h(this.cursor)) - this.glyphPositions.h(this.visibleTextStart)) + this.fontOffset + bitmapFont.getData().f32946r, (f11 - this.textHeight) - bitmapFont.getDescent(), drawable.getMinWidth(), this.textHeight);
    }

    public void drawMessageText(com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, float f10, float f11, float f12) {
        String str = this.messageText;
        bitmapFont.draw(aVar, str, f10, f11, 0, str.length(), f12, this.textHAlign, false, "...");
    }

    public void drawSelection(Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, float f10, float f11) {
        drawable.draw(aVar, f10 + this.textOffset + this.selectionX + this.fontOffset, (f11 - this.textHeight) - bitmapFont.getDescent(), this.selectionWidth, this.textHeight);
    }

    public void drawText(com.badlogic.gdx.graphics.g2d.a aVar, BitmapFont bitmapFont, float f10, float f11) {
        bitmapFont.draw(aVar, this.displayText, f10 + this.textOffset, f11, this.visibleTextStart, this.visibleTextEnd, 0.0f, 8, false);
    }

    public int getAlignment() {
        return this.textHAlign;
    }

    public Drawable getBackgroundDrawable() {
        Drawable drawable;
        if (!this.disabled || (drawable = this.style.disabledBackground) == null) {
            return (this.style.focusedBackground == null || !hasKeyboardFocus()) ? this.style.background : this.style.focusedBackground;
        }
        return drawable;
    }

    public int getCursorPosition() {
        return this.cursor;
    }

    public InputListener getDefaultInputListener() {
        return this.inputListener;
    }

    public boolean getFocusTraversal() {
        return this.focusTraversal;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public String getMessageText() {
        return this.messageText;
    }

    public OnscreenKeyboard getOnscreenKeyboard() {
        return this.keyboard;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        float fMax;
        Drawable drawable = this.style.background;
        float fMax2 = 0.0f;
        if (drawable != null) {
            fMax2 = Math.max(0.0f, drawable.getBottomHeight() + this.style.background.getTopHeight());
            fMax = Math.max(0.0f, this.style.background.getMinHeight());
        } else {
            fMax = 0.0f;
        }
        Drawable drawable2 = this.style.focusedBackground;
        if (drawable2 != null) {
            fMax2 = Math.max(fMax2, drawable2.getBottomHeight() + this.style.focusedBackground.getTopHeight());
            fMax = Math.max(fMax, this.style.focusedBackground.getMinHeight());
        }
        Drawable drawable3 = this.style.disabledBackground;
        if (drawable3 != null) {
            fMax2 = Math.max(fMax2, drawable3.getBottomHeight() + this.style.disabledBackground.getTopHeight());
            fMax = Math.max(fMax, this.style.disabledBackground.getMinHeight());
        }
        return Math.max(fMax2 + this.textHeight, fMax);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Widget, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        return 150.0f;
    }

    public boolean getProgrammaticChangeEvents() {
        return this.programmaticChangeEvents;
    }

    public String getSelection() {
        return this.hasSelection ? this.text.substring(Math.min(this.selectionStart, this.cursor), Math.max(this.selectionStart, this.cursor)) : "";
    }

    public int getSelectionStart() {
        return this.selectionStart;
    }

    public String getText() {
        return this.text;
    }

    public TextFieldFilter getTextFieldFilter() {
        return this.filter;
    }

    public float getTextY(BitmapFont bitmapFont, Drawable drawable) {
        float topHeight;
        float height = getHeight();
        float descent = (this.textHeight / 2.0f) + bitmapFont.getDescent();
        if (drawable != null) {
            float bottomHeight = drawable.getBottomHeight();
            topHeight = descent + (((height - drawable.getTopHeight()) - bottomHeight) / 2.0f) + bottomHeight;
        } else {
            topHeight = descent + (height / 2.0f);
        }
        return bitmapFont.usesIntegerPositions() ? (int) topHeight : topHeight;
    }

    public void initialize() {
        InputListener inputListenerCreateInputListener = createInputListener();
        this.inputListener = inputListenerCreateInputListener;
        addListener(inputListenerCreateInputListener);
    }

    public String insert(int i10, CharSequence charSequence, String str) {
        if (str.length() == 0) {
            return charSequence.toString();
        }
        return str.substring(0, i10) + ((Object) charSequence) + str.substring(i10, str.length());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public boolean isDisabled() {
        return this.disabled;
    }

    public boolean isPasswordMode() {
        return this.passwordMode;
    }

    public boolean isWordCharacter(char c10) {
        return Character.isLetterOrDigit(c10);
    }

    public int letterUnderCursor(float f10) {
        float fH = f10 - (((this.textOffset + this.fontOffset) - this.style.font.getData().f32946r) - this.glyphPositions.h(this.visibleTextStart));
        if (getBackgroundDrawable() != null) {
            fH -= this.style.background.getLeftWidth();
        }
        o oVar = this.glyphPositions;
        int i10 = oVar.f33693b;
        float[] fArr = oVar.f33692a;
        for (int i11 = 1; i11 < i10; i11++) {
            float f11 = fArr[i11];
            if (f11 > fH) {
                int i12 = i11 - 1;
                return f11 - fH <= fH - fArr[i12] ? i11 : i12;
            }
        }
        return i10 - 1;
    }

    public void moveCursor(boolean z10, boolean z11) {
        int length = z10 ? this.text.length() : 0;
        int i10 = z10 ? 0 : -1;
        do {
            int i11 = this.cursor;
            if (z10) {
                int i12 = i11 + 1;
                this.cursor = i12;
                if (i12 >= length) {
                    return;
                }
            } else {
                int i13 = i11 - 1;
                this.cursor = i13;
                if (i13 <= length) {
                    return;
                }
            }
            if (!z11) {
                return;
            }
        } while (continueCursor(this.cursor, i10));
    }

    public void next(boolean z10) {
        Stage stage = getStage();
        if (stage == null) {
            return;
        }
        Vector2 vector2LocalToStageCoordinates = getParent().localToStageCoordinates(tmp2.set(getX(), getY()));
        Vector2 vector2 = tmp1;
        TextField textField = this;
        while (true) {
            boolean z11 = z10;
            TextField textFieldFindNextTextField = textField.findNextTextField(stage.getActors(), null, vector2, vector2LocalToStageCoordinates, z11);
            if (textFieldFindNextTextField == null) {
                if (z11) {
                    vector2LocalToStageCoordinates.set(-3.4028235E38f, -3.4028235E38f);
                } else {
                    vector2LocalToStageCoordinates.set(Float.MAX_VALUE, Float.MAX_VALUE);
                }
                textFieldFindNextTextField = textField.findNextTextField(stage.getActors(), null, vector2, vector2LocalToStageCoordinates, z11);
            }
            textField = textFieldFindNextTextField;
            if (textField == null) {
                g.f64390d.q(false);
                return;
            } else if (stage.setKeyboardFocus(textField)) {
                textField.selectAll();
                return;
            } else {
                vector2LocalToStageCoordinates.set(vector2);
                z10 = z11;
            }
        }
    }

    public void paste(String str, boolean z10) {
        TextFieldFilter textFieldFilter;
        if (str == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int length = this.text.length();
        if (this.hasSelection) {
            length -= Math.abs(this.cursor - this.selectionStart);
        }
        BitmapFont.a data = this.style.font.getData();
        int length2 = str.length();
        for (int i10 = 0; i10 < length2 && withinMaxLength(sb.length() + length); i10++) {
            char cCharAt = str.charAt(i10);
            if ((this.writeEnters && (cCharAt == '\n' || cCharAt == '\r')) || (cCharAt != '\r' && cCharAt != '\n' && ((!this.onlyFontChars || data.e(cCharAt)) && ((textFieldFilter = this.filter) == null || textFieldFilter.acceptChar(this, cCharAt))))) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        if (this.hasSelection) {
            this.cursor = delete(z10);
        }
        if (z10) {
            String str2 = this.text;
            changeText(str2, insert(this.cursor, string, str2));
        } else {
            this.text = insert(this.cursor, string, this.text);
        }
        updateDisplayText();
        this.cursor += string.length();
    }

    public void selectAll() {
        setSelection(0, this.text.length());
    }

    public void setAlignment(int i10) {
        this.textHAlign = i10;
    }

    public void setBlinkTime(float f10) {
        this.blinkTime = f10;
    }

    public void setClipboard(h hVar) {
        this.clipboard = hVar;
    }

    public void setCursorPosition(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("cursorPosition must be >= 0");
        }
        clearSelection();
        this.cursor = Math.min(i10, this.text.length());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Disableable
    public void setDisabled(boolean z10) {
        this.disabled = z10;
    }

    public void setFocusTraversal(boolean z10) {
        this.focusTraversal = z10;
    }

    public void setMaxLength(int i10) {
        this.maxLength = i10;
    }

    public void setMessageText(String str) {
        this.messageText = str;
    }

    public void setOnlyFontChars(boolean z10) {
        this.onlyFontChars = z10;
    }

    public void setOnscreenKeyboard(OnscreenKeyboard onscreenKeyboard) {
        this.keyboard = onscreenKeyboard;
    }

    public void setPasswordCharacter(char c10) {
        this.passwordCharacter = c10;
        if (this.passwordMode) {
            updateDisplayText();
        }
    }

    public void setPasswordMode(boolean z10) {
        this.passwordMode = z10;
        updateDisplayText();
    }

    public void setProgrammaticChangeEvents(boolean z10) {
        this.programmaticChangeEvents = z10;
    }

    public void setSelection(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException("selectionStart must be >= 0");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("selectionEnd must be >= 0");
        }
        int iMin = Math.min(this.text.length(), i10);
        int iMin2 = Math.min(this.text.length(), i11);
        if (iMin2 == iMin) {
            clearSelection();
            return;
        }
        if (iMin2 < iMin) {
            iMin2 = iMin;
            iMin = iMin2;
        }
        this.hasSelection = true;
        this.selectionStart = iMin;
        this.cursor = iMin2;
    }

    public void setText(String str) {
        if (str == null) {
            str = "";
        }
        if (str.equals(this.text)) {
            return;
        }
        clearSelection();
        String str2 = this.text;
        this.text = "";
        paste(str, false);
        if (this.programmaticChangeEvents) {
            changeText(str2, this.text);
        }
        this.cursor = 0;
    }

    public void setTextFieldFilter(TextFieldFilter textFieldFilter) {
        this.filter = textFieldFilter;
    }

    public void setTextFieldListener(TextFieldListener textFieldListener) {
        this.listener = textFieldListener;
    }

    public void updateDisplayText() {
        BitmapFont bitmapFont = this.style.font;
        BitmapFont.a data = bitmapFont.getData();
        String str = this.text;
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        int i10 = 0;
        while (true) {
            char c10 = ' ';
            if (i10 >= length) {
                break;
            }
            char cCharAt = str.charAt(i10);
            if (data.e(cCharAt)) {
                c10 = cCharAt;
            }
            sb.append(c10);
            i10++;
        }
        String string = sb.toString();
        if (this.passwordMode && data.e(this.passwordCharacter)) {
            if (this.passwordBuffer == null) {
                this.passwordBuffer = new StringBuilder(string.length());
            }
            if (this.passwordBuffer.length() > length) {
                this.passwordBuffer.setLength(length);
            } else {
                for (int length2 = this.passwordBuffer.length(); length2 < length; length2++) {
                    this.passwordBuffer.append(this.passwordCharacter);
                }
            }
            this.displayText = this.passwordBuffer;
        } else {
            this.displayText = string;
        }
        boolean z10 = data.f32945q;
        data.f32945q = false;
        this.layout.g(bitmapFont, this.displayText.toString().replace(CARRIAGE_RETURN, ' ').replace(NEWLINE, ' '));
        data.f32945q = z10;
        this.glyphPositions.e();
        com.badlogic.gdx.utils.b<d.a> bVar = this.layout.f33052a;
        int i11 = bVar.f33589b;
        float fH = 0.0f;
        if (i11 > 0) {
            o oVar = bVar.first().f33058b;
            this.fontOffset = oVar.g();
            int i12 = oVar.f33693b;
            for (int i13 = 1; i13 < i12; i13++) {
                this.glyphPositions.a(fH);
                fH += oVar.h(i13);
            }
        } else {
            this.fontOffset = 0.0f;
        }
        this.glyphPositions.a(fH);
        int iMin = Math.min(this.visibleTextStart, this.glyphPositions.f33693b - 1);
        this.visibleTextStart = iMin;
        this.visibleTextEnd = f.f(this.visibleTextEnd, iMin, this.glyphPositions.f33693b - 1);
        if (this.selectionStart > string.length()) {
            this.selectionStart = length;
        }
    }

    public boolean withinMaxLength(int i10) {
        int i11 = this.maxLength;
        return i11 <= 0 || i10 < i11;
    }

    public int[] wordUnderCursor(int i10) {
        String str = this.text;
        int length = str.length();
        int length2 = 0;
        if (i10 >= str.length()) {
            length = 0;
            length2 = str.length();
        } else {
            for (int i11 = i10; i11 < length; i11++) {
                if (!isWordCharacter(str.charAt(i11))) {
                    length = i11;
                    break;
                }
            }
            do {
                i10--;
                if (i10 > -1) {
                }
            } while (isWordCharacter(str.charAt(i10)));
            length2 = i10 + 1;
        }
        return new int[]{length2, length};
    }

    public TextField(String str, Skin skin, String str2) {
        this(str, (TextFieldStyle) skin.get(str2, TextFieldStyle.class));
    }

    public void cut(boolean z10) {
        if (!this.hasSelection || this.passwordMode) {
            return;
        }
        copy();
        this.cursor = delete(z10);
        updateDisplayText();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public TextFieldStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(TextFieldStyle textFieldStyle) {
        if (textFieldStyle == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = textFieldStyle;
        this.textHeight = textFieldStyle.font.getCapHeight() - (textFieldStyle.font.getDescent() * 2.0f);
        if (this.text != null) {
            updateDisplayText();
        }
        invalidateHierarchy();
    }

    public TextField(String str, TextFieldStyle textFieldStyle) {
        this.layout = new d();
        this.glyphPositions = new o();
        this.keyboard = new DefaultOnscreenKeyboard();
        this.focusTraversal = true;
        this.onlyFontChars = true;
        this.textHAlign = 8;
        this.undoText = "";
        this.passwordCharacter = BULLET;
        this.blinkTime = 0.32f;
        this.blinkTask = new a();
        this.keyRepeatTask = new b();
        setStyle(textFieldStyle);
        this.clipboard = g.f64387a.n();
        initialize();
        setText(str);
        setSize(getPrefWidth(), getPrefHeight());
    }

    public int[] wordUnderCursor(float f10) {
        return wordUnderCursor(letterUnderCursor(f10));
    }
}
