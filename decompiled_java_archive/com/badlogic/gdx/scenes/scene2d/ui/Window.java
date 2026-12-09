package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/* JADX INFO: loaded from: classes3.dex */
public class Window extends Table implements Styleable<WindowStyle> {
    private static final int MOVE = 32;
    private static final Vector2 tmpPosition = new Vector2();
    private static final Vector2 tmpSize = new Vector2();
    protected boolean dragging;
    boolean drawTitleTable;
    protected int edge;
    boolean isModal;
    boolean isMovable;
    boolean isResizable;
    boolean keepWithinStage;
    int resizeBorder;
    private WindowStyle style;
    Label titleLabel;
    Table titleTable;

    public class a extends Table {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            if (Window.this.drawTitleTable) {
                super.draw(aVar, f10);
            }
        }
    }

    public class b extends InputListener {
        public b() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            Window.this.toFront();
            return false;
        }
    }

    public class c extends InputListener {
        float lastX;
        float lastY;
        float startX;
        float startY;

        public c() {
        }

        private void updateEdge(float f10, float f11) {
            Window window = Window.this;
            float f12 = window.resizeBorder / 2.0f;
            float width = window.getWidth();
            float height = Window.this.getHeight();
            float padTop = Window.this.getPadTop();
            float padLeft = Window.this.getPadLeft();
            float padBottom = Window.this.getPadBottom();
            float padRight = width - Window.this.getPadRight();
            Window window2 = Window.this;
            window2.edge = 0;
            if (window2.isResizable && f10 >= padLeft - f12 && f10 <= padRight + f12 && f11 >= padBottom - f12) {
                if (f10 < padLeft + f12) {
                    window2.edge = 8;
                }
                if (f10 > padRight - f12) {
                    window2.edge |= 16;
                }
                if (f11 < padBottom + f12) {
                    window2.edge |= 4;
                }
                int i10 = window2.edge;
                if (i10 != 0) {
                    f12 += 25.0f;
                }
                if (f10 < padLeft + f12) {
                    window2.edge = i10 | 8;
                }
                if (f10 > padRight - f12) {
                    window2.edge |= 16;
                }
                if (f11 < padBottom + f12) {
                    window2.edge |= 4;
                }
            }
            if (!window2.isMovable || window2.edge != 0 || f11 > height || f11 < height - padTop || f10 < padLeft || f10 > padRight) {
                return;
            }
            window2.edge = 32;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyDown(InputEvent inputEvent, int i10) {
            return Window.this.isModal;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyTyped(InputEvent inputEvent, char c10) {
            return Window.this.isModal;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean keyUp(InputEvent inputEvent, int i10) {
            return Window.this.isModal;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean mouseMoved(InputEvent inputEvent, float f10, float f11) {
            updateEdge(f10, f11);
            return Window.this.isModal;
        }

        public boolean scrolled(InputEvent inputEvent, float f10, float f11, int i10) {
            return Window.this.isModal;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i11 == 0) {
                updateEdge(f10, f11);
                Window window = Window.this;
                window.dragging = window.edge != 0;
                this.startX = f10;
                this.startY = f11;
                this.lastX = f10 - window.getWidth();
                this.lastY = f11 - Window.this.getHeight();
            }
            Window window2 = Window.this;
            return window2.edge != 0 || window2.isModal;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            Window window = Window.this;
            if (window.dragging) {
                float width = window.getWidth();
                float height = Window.this.getHeight();
                float x10 = Window.this.getX();
                float y10 = Window.this.getY();
                float minWidth = Window.this.getMinWidth();
                Window.this.getMaxWidth();
                float minHeight = Window.this.getMinHeight();
                Window.this.getMaxHeight();
                Stage stage = Window.this.getStage();
                Window window2 = Window.this;
                boolean z10 = window2.keepWithinStage && stage != null && window2.getParent() == stage.getRoot();
                int i11 = Window.this.edge;
                if ((i11 & 32) != 0) {
                    x10 += f10 - this.startX;
                    y10 += f11 - this.startY;
                }
                if ((i11 & 8) != 0) {
                    float f12 = f10 - this.startX;
                    if (width - f12 < minWidth) {
                        f12 = -(minWidth - width);
                    }
                    if (z10 && x10 + f12 < 0.0f) {
                        f12 = -x10;
                    }
                    width -= f12;
                    x10 += f12;
                }
                if ((i11 & 4) != 0) {
                    float f13 = f11 - this.startY;
                    if (height - f13 < minHeight) {
                        f13 = -(minHeight - height);
                    }
                    if (z10 && y10 + f13 < 0.0f) {
                        f13 = -y10;
                    }
                    height -= f13;
                    y10 += f13;
                }
                if ((i11 & 16) != 0) {
                    float width2 = (f10 - this.lastX) - width;
                    if (width + width2 < minWidth) {
                        width2 = minWidth - width;
                    }
                    if (z10 && x10 + width + width2 > stage.getWidth()) {
                        width2 = (stage.getWidth() - x10) - width;
                    }
                    width += width2;
                }
                if ((Window.this.edge & 2) != 0) {
                    float height2 = (f11 - this.lastY) - height;
                    if (height + height2 < minHeight) {
                        height2 = minHeight - height;
                    }
                    if (z10 && y10 + height + height2 > stage.getHeight()) {
                        height2 = (stage.getHeight() - y10) - height;
                    }
                    height += height2;
                }
                Window.this.setBounds(Math.round(x10), Math.round(y10), Math.round(width), Math.round(height));
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            Window.this.dragging = false;
        }
    }

    public Window(String str, Skin skin) {
        this(str, (WindowStyle) skin.get(WindowStyle.class));
        setSkin(skin);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x005a  */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        com.badlogic.gdx.graphics.g2d.a aVar2;
        float f11;
        Stage stage = getStage();
        if (stage == null) {
            aVar2 = aVar;
            f11 = f10;
        } else {
            if (stage.getKeyboardFocus() == null) {
                stage.setKeyboardFocus(this);
            }
            keepWithinStage();
            if (this.style.stageBackground != null) {
                Vector2 vector2 = tmpPosition;
                stageToLocalCoordinates(vector2.set(0.0f, 0.0f));
                Vector2 vector3 = tmpSize;
                stageToLocalCoordinates(vector3.set(stage.getWidth(), stage.getHeight()));
                aVar2 = aVar;
                f11 = f10;
                drawStageBackground(aVar2, f11, getX() + vector2.f33321x, getY() + vector2.f33322y, getX() + vector3.f33321x, getY() + vector3.f33322y);
            } else {
                aVar2 = aVar;
                f11 = f10;
            }
        }
        super.draw(aVar2, f11);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table
    public void drawBackground(com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12) {
        super.drawBackground(aVar, f10, f11, f12);
        this.titleTable.getColor().f32883a = getColor().f32883a;
        float padTop = getPadTop();
        float padLeft = getPadLeft();
        this.titleTable.setSize((getWidth() - padLeft) - getPadRight(), padTop);
        this.titleTable.setPosition(padLeft, getHeight() - padTop);
        this.drawTitleTable = true;
        this.titleTable.draw(aVar, f10);
        this.drawTitleTable = false;
    }

    public void drawStageBackground(com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12, float f13, float f14) {
        Color color = getColor();
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
        this.style.stageBackground.draw(aVar, f11, f12, f13, f14);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        return Math.max(super.getPrefWidth(), this.titleTable.getPrefWidth() + getPadLeft() + getPadRight());
    }

    public Label getTitleLabel() {
        return this.titleLabel;
    }

    public Table getTitleTable() {
        return this.titleTable;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Table, com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public Actor hit(float f10, float f11, boolean z10) {
        if (!isVisible()) {
            return null;
        }
        Actor actorHit = super.hit(f10, f11, z10);
        if (actorHit != null || !this.isModal || (z10 && getTouchable() != Touchable.enabled)) {
            float height = getHeight();
            if (actorHit != null && actorHit != this && f11 <= height && f11 >= height - getPadTop() && f10 >= 0.0f && f10 <= getWidth()) {
                Actor parent = actorHit;
                while (parent.getParent() != this) {
                    parent = parent.getParent();
                }
                if (getCell(parent) != null) {
                }
            }
            return actorHit;
        }
        return this;
    }

    public boolean isDragging() {
        return this.dragging;
    }

    public boolean isModal() {
        return this.isModal;
    }

    public boolean isMovable() {
        return this.isMovable;
    }

    public boolean isResizable() {
        return this.isResizable;
    }

    public void keepWithinStage() {
        Stage stage;
        if (this.keepWithinStage && (stage = getStage()) != null) {
            com.badlogic.gdx.graphics.a camera = stage.getCamera();
            if (!(camera instanceof g)) {
                if (getParent() == stage.getRoot()) {
                    float width = stage.getWidth();
                    float height = stage.getHeight();
                    if (getX() < 0.0f) {
                        setX(0.0f);
                    }
                    if (getRight() > width) {
                        setX(width - getWidth());
                    }
                    if (getY() < 0.0f) {
                        setY(0.0f);
                    }
                    if (getTop() > height) {
                        setY(height - getHeight());
                        return;
                    }
                    return;
                }
                return;
            }
            g gVar = (g) camera;
            float width2 = stage.getWidth();
            float height2 = stage.getHeight();
            float x10 = getX(16);
            float f10 = camera.f32904a.f33323x;
            float f11 = x10 - f10;
            float f12 = width2 / 2.0f;
            float f13 = gVar.f32927o;
            if (f11 > f12 / f13) {
                setPosition(f10 + (f12 / f13), getY(16), 16);
            }
            float x11 = getX(8);
            float f14 = camera.f32904a.f33323x;
            float f15 = x11 - f14;
            float f16 = gVar.f32927o;
            if (f15 < ((-width2) / 2.0f) / f16) {
                setPosition(f14 - (f12 / f16), getY(8), 8);
            }
            float f17 = height2 / 2.0f;
            if (getY(2) - camera.f32904a.f33324y > f17 / gVar.f32927o) {
                setPosition(getX(2), camera.f32904a.f33324y + (f17 / gVar.f32927o), 2);
            }
            if (getY(4) - camera.f32904a.f33324y < ((-height2) / 2.0f) / gVar.f32927o) {
                setPosition(getX(4), camera.f32904a.f33324y - (f17 / gVar.f32927o), 4);
            }
        }
    }

    public Label newLabel(String str, Label.LabelStyle labelStyle) {
        return new Label(str, labelStyle);
    }

    public void setKeepWithinStage(boolean z10) {
        this.keepWithinStage = z10;
    }

    public void setModal(boolean z10) {
        this.isModal = z10;
    }

    public void setMovable(boolean z10) {
        this.isMovable = z10;
    }

    public void setResizable(boolean z10) {
        this.isResizable = z10;
    }

    public void setResizeBorder(int i10) {
        this.resizeBorder = i10;
    }

    public static class WindowStyle {
        public Drawable background;
        public Drawable stageBackground;
        public BitmapFont titleFont;
        public Color titleFontColor;

        public WindowStyle() {
            this.titleFontColor = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        }

        public WindowStyle(BitmapFont bitmapFont, Color color, Drawable drawable) {
            Color color2 = new Color(1.0f, 1.0f, 1.0f, 1.0f);
            this.titleFontColor = color2;
            this.titleFont = bitmapFont;
            color2.set(color);
            this.background = drawable;
        }

        public WindowStyle(WindowStyle windowStyle) {
            this.titleFontColor = new Color(1.0f, 1.0f, 1.0f, 1.0f);
            this.titleFont = windowStyle.titleFont;
            if (windowStyle.titleFontColor != null) {
                this.titleFontColor = new Color(windowStyle.titleFontColor);
            }
            this.background = windowStyle.background;
            this.stageBackground = windowStyle.stageBackground;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public WindowStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(WindowStyle windowStyle) {
        if (windowStyle == null) {
            throw new IllegalArgumentException("style cannot be null.");
        }
        this.style = windowStyle;
        setBackground(windowStyle.background);
        this.titleLabel.setStyle(new Label.LabelStyle(windowStyle.titleFont, windowStyle.titleFontColor));
        invalidateHierarchy();
    }

    public Window(String str, Skin skin, String str2) {
        this(str, (WindowStyle) skin.get(str2, WindowStyle.class));
        setSkin(skin);
    }

    public Window(String str, WindowStyle windowStyle) {
        this.isMovable = true;
        this.resizeBorder = 8;
        this.keepWithinStage = true;
        if (str != null) {
            setTouchable(Touchable.enabled);
            setClip(true);
            Label labelNewLabel = newLabel(str, new Label.LabelStyle(windowStyle.titleFont, windowStyle.titleFontColor));
            this.titleLabel = labelNewLabel;
            labelNewLabel.setEllipsis(true);
            a aVar = new a();
            this.titleTable = aVar;
            aVar.add(this.titleLabel).growX().minWidth(0.0f);
            addActor(this.titleTable);
            setStyle(windowStyle);
            setWidth(150.0f);
            setHeight(150.0f);
            addCaptureListener(new b());
            addListener(new c());
            return;
        }
        throw new IllegalArgumentException("title cannot be null.");
    }
}
