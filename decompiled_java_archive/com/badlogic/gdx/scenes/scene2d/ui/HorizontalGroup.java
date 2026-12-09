package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.utils.n0;
import com.badlogic.gdx.utils.o;
/* JADX INFO: loaded from: classes3.dex */
public class HorizontalGroup extends WidgetGroup {
    private boolean expand;
    private float fill;
    private float lastPrefHeight;
    private float padBottom;
    private float padLeft;
    private float padRight;
    private float padTop;
    private float prefHeight;
    private float prefWidth;
    private boolean reverse;
    private int rowAlign;
    private o rowSizes;
    private float space;
    private boolean wrap;
    private boolean wrapReverse;
    private float wrapSpace;
    private boolean sizeInvalid = true;
    private int align = 8;
    private boolean round = true;

    public HorizontalGroup() {
        setTransform(false);
        setTouchable(Touchable.childrenOnly);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void computeSize() {
        int i10;
        float width;
        float height;
        float f10;
        int i11 = 0;
        this.sizeInvalid = false;
        n0<Actor> children = getChildren();
        int i12 = children.f33589b;
        float f11 = 0.0f;
        this.prefHeight = 0.0f;
        if (this.wrap) {
            this.prefWidth = 0.0f;
            o oVar = this.rowSizes;
            if (oVar == null) {
                this.rowSizes = new o();
            } else {
                oVar.e();
            }
            o oVar2 = this.rowSizes;
            float f12 = this.space;
            float f13 = this.wrapSpace;
            float f14 = this.padLeft + this.padRight;
            float width2 = getWidth() - f14;
            if (this.reverse) {
                i11 = i12 - 1;
                i12 = -1;
                i10 = -1;
            } else {
                i10 = 1;
            }
            float f15 = 0.0f;
            float fMax = 0.0f;
            float f16 = 0.0f;
            while (i11 != i12) {
                Actor actor = children.get(i11);
                if (actor instanceof Layout) {
                    Layout layout = (Layout) actor;
                    width = layout.getPrefWidth();
                    if (width > width2) {
                        width = Math.max(width2, layout.getMinWidth());
                    }
                    height = layout.getPrefHeight();
                } else {
                    width = actor.getWidth();
                    height = actor.getHeight();
                }
                float f17 = width + (f15 > f11 ? f12 : f11);
                if (f15 + f17 <= width2 || f15 <= f11) {
                    f10 = f11;
                    width = f17;
                } else {
                    oVar2.a(f15);
                    oVar2.a(fMax);
                    f10 = f11;
                    this.prefWidth = Math.max(this.prefWidth, f15 + f14);
                    if (f16 > f10) {
                        f16 += f13;
                    }
                    f16 += fMax;
                    f15 = f10;
                    fMax = f15;
                }
                f15 += width;
                fMax = Math.max(fMax, height);
                i11 += i10;
                f11 = f10;
            }
            float f18 = f11;
            oVar2.a(f15);
            oVar2.a(fMax);
            this.prefWidth = Math.max(this.prefWidth, f15 + f14);
            if (f16 > f18) {
                f16 += f13;
            }
            this.prefHeight = Math.max(this.prefHeight, f16 + fMax);
        } else {
            this.prefWidth = this.padLeft + this.padRight + (this.space * (i12 - 1));
            while (i11 < i12) {
                Actor actor2 = children.get(i11);
                if (actor2 instanceof Layout) {
                    Layout layout2 = (Layout) actor2;
                    this.prefWidth += layout2.getPrefWidth();
                    this.prefHeight = Math.max(this.prefHeight, layout2.getPrefHeight());
                } else {
                    this.prefWidth += actor2.getWidth();
                    this.prefHeight = Math.max(this.prefHeight, actor2.getHeight());
                }
                i11++;
            }
        }
        this.prefHeight += this.padTop + this.padBottom;
        if (this.round) {
            this.prefWidth = (float) Math.ceil(this.prefWidth);
            this.prefHeight = (float) Math.ceil(this.prefHeight);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0055  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0145  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    /* JADX WARN: Code duplicated, block: B:78:0x018a  */
    /* JADX WARN: Code duplicated, block: B:83:0x018d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private void layoutWrapped() {
        float height;
        int i10;
        float f10;
        float f11;
        float f12;
        int i11;
        o oVar;
        n0<Actor> children;
        int i12;
        int i13;
        int i14;
        int i15;
        float f13;
        float f14;
        float f15;
        Actor actor;
        int i16;
        float width;
        float height2;
        Layout layout;
        float f16;
        float f17;
        int iMin;
        float f18;
        float fH;
        float fMax;
        float f19;
        float f20;
        float maxHeight;
        Layout layout2;
        float prefHeight = getPrefHeight();
        if (prefHeight != this.lastPrefHeight) {
            this.lastPrefHeight = prefHeight;
            invalidateHierarchy();
        }
        int i17 = this.align;
        boolean z10 = this.round;
        float f21 = this.space;
        float f22 = this.fill;
        float f23 = this.wrapSpace;
        float f24 = (this.prefWidth - this.padLeft) - this.padRight;
        float fH2 = prefHeight - this.padTop;
        float width2 = getWidth();
        float f25 = this.padLeft;
        if ((i17 & 2) == 0) {
            if ((i17 & 4) == 0) {
                height = (getHeight() - prefHeight) / 2.0f;
            }
            i10 = 1;
            if (this.wrapReverse) {
                fH2 -= prefHeight + this.rowSizes.h(1);
                f10 = 1.0f;
            } else {
                f10 = -1.0f;
            }
            if ((i17 & 16) != 0) {
                if ((i17 & 8) == 0) {
                    f11 = (width2 - this.prefWidth) / 2.0f;
                }
                f12 = width2 - this.padRight;
                i11 = this.rowAlign;
                oVar = this.rowSizes;
                children = getChildren();
                i12 = children.f33589b;
                if (this.reverse) {
                    i14 = i12 - 1;
                    i10 = -1;
                    i13 = -1;
                } else {
                    i13 = i12;
                    i14 = 0;
                }
                i15 = 0;
                f13 = 0.0f;
                f14 = 0.0f;
                while (i14 != i13) {
                    f15 = f10;
                    actor = children.get(i14);
                    i16 = i11;
                    if (actor instanceof Layout) {
                        layout2 = (Layout) actor;
                        width = layout2.getPrefWidth();
                        if (width > f12) {
                            layout = layout2;
                            width = Math.max(f12, layout.getMinWidth());
                        } else {
                            layout = layout2;
                        }
                        height2 = layout.getPrefHeight();
                    } else {
                        width = actor.getWidth();
                        height2 = actor.getHeight();
                        layout = null;
                    }
                    f16 = width;
                    f17 = height2;
                    if (f13 + f16 <= f12 || i15 == 0) {
                        iMin = Math.min(i15, oVar.f33693b - 2);
                        if ((i16 & 16) != 0) {
                            fH = f24 - oVar.h(iMin);
                        } else {
                            if ((i16 & 8) == 0) {
                                fH = (f24 - oVar.h(iMin)) / 2.0f;
                            } else {
                                f18 = f25;
                            }
                            float fH3 = oVar.h(iMin + 1);
                            if (iMin > 0) {
                                fH2 += f23 * f15;
                            }
                            fH2 += fH3 * f15;
                            f14 = fH3;
                            i15 = iMin + 2;
                        }
                        f18 = fH + f25;
                        float fH4 = oVar.h(iMin + 1);
                        if (iMin > 0) {
                            fH2 += f23 * f15;
                        }
                        fH2 += fH4 * f15;
                        f14 = fH4;
                        i15 = iMin + 2;
                    } else {
                        f18 = f13;
                    }
                    if (f22 > 0.0f) {
                        f17 = f14 * f22;
                    }
                    int i18 = i15;
                    fMax = f17;
                    float f26 = f21;
                    if (layout != null) {
                        fMax = Math.max(fMax, layout.getMinHeight());
                        maxHeight = layout.getMaxHeight();
                        if (maxHeight > 0.0f && fMax > maxHeight) {
                            fMax = maxHeight;
                        }
                    }
                    if ((i16 & 2) != 0) {
                        f20 = f14 - fMax;
                    } else {
                        if ((i16 & 4) == 0) {
                            f20 = (f14 - fMax) / 2.0f;
                        } else {
                            f19 = fH2;
                        }
                        if (z10 != 0) {
                            actor.setBounds((float) Math.floor(f18), (float) Math.floor(f19), (float) Math.ceil(f16), (float) Math.ceil(fMax));
                        } else {
                            actor.setBounds(f18, f19, f16, fMax);
                        }
                        float f27 = f18 + f16 + f26;
                        if (layout != null) {
                            layout.validate();
                        }
                        i14 += i10;
                        z10 = z10;
                        i11 = i16;
                        f10 = f15;
                        f21 = f26;
                        f22 = f22;
                        f23 = f23;
                        f24 = f24;
                        fH2 = fH2;
                        f13 = f27;
                        i15 = i18;
                    }
                    f19 = f20 + fH2;
                    if (z10 != 0) {
                        actor.setBounds((float) Math.floor(f18), (float) Math.floor(f19), (float) Math.ceil(f16), (float) Math.ceil(fMax));
                    } else {
                        actor.setBounds(f18, f19, f16, fMax);
                    }
                    float f28 = f18 + f16 + f26;
                    if (layout != null) {
                        layout.validate();
                    }
                    i14 += i10;
                    z10 = z10;
                    i11 = i16;
                    f10 = f15;
                    f21 = f26;
                    f22 = f22;
                    f23 = f23;
                    f24 = f24;
                    fH2 = fH2;
                    f13 = f28;
                    i15 = i18;
                }
            }
            f11 = width2 - this.prefWidth;
            f25 += f11;
            f12 = width2 - this.padRight;
            i11 = this.rowAlign;
            oVar = this.rowSizes;
            children = getChildren();
            i12 = children.f33589b;
            if (this.reverse) {
                i14 = i12 - 1;
                i10 = -1;
                i13 = -1;
            } else {
                i13 = i12;
                i14 = 0;
            }
            i15 = 0;
            f13 = 0.0f;
            f14 = 0.0f;
            while (i14 != i13) {
                f15 = f10;
                actor = children.get(i14);
                i16 = i11;
                if (actor instanceof Layout) {
                    layout2 = (Layout) actor;
                    width = layout2.getPrefWidth();
                    if (width > f12) {
                        layout = layout2;
                        width = Math.max(f12, layout.getMinWidth());
                    } else {
                        layout = layout2;
                    }
                    height2 = layout.getPrefHeight();
                } else {
                    width = actor.getWidth();
                    height2 = actor.getHeight();
                    layout = null;
                }
                f16 = width;
                f17 = height2;
                if (f13 + f16 <= f12) {
                    iMin = Math.min(i15, oVar.f33693b - 2);
                    if ((i16 & 16) != 0) {
                        fH = f24 - oVar.h(iMin);
                    } else {
                        if ((i16 & 8) == 0) {
                            fH = (f24 - oVar.h(iMin)) / 2.0f;
                        } else {
                            f18 = f25;
                        }
                        float fH5 = oVar.h(iMin + 1);
                        if (iMin > 0) {
                            fH2 += f23 * f15;
                        }
                        fH2 += fH5 * f15;
                        f14 = fH5;
                        i15 = iMin + 2;
                    }
                    f18 = fH + f25;
                    float fH6 = oVar.h(iMin + 1);
                    if (iMin > 0) {
                        fH2 += f23 * f15;
                    }
                    fH2 += fH6 * f15;
                    f14 = fH6;
                    i15 = iMin + 2;
                } else {
                    iMin = Math.min(i15, oVar.f33693b - 2);
                    if ((i16 & 16) != 0) {
                        fH = f24 - oVar.h(iMin);
                    } else {
                        if ((i16 & 8) == 0) {
                            fH = (f24 - oVar.h(iMin)) / 2.0f;
                        } else {
                            f18 = f25;
                        }
                        float fH7 = oVar.h(iMin + 1);
                        if (iMin > 0) {
                            fH2 += f23 * f15;
                        }
                        fH2 += fH7 * f15;
                        f14 = fH7;
                        i15 = iMin + 2;
                    }
                    f18 = fH + f25;
                    float fH8 = oVar.h(iMin + 1);
                    if (iMin > 0) {
                        fH2 += f23 * f15;
                    }
                    fH2 += fH8 * f15;
                    f14 = fH8;
                    i15 = iMin + 2;
                }
                if (f22 > 0.0f) {
                    f17 = f14 * f22;
                }
                int i19 = i15;
                fMax = f17;
                float f29 = f21;
                if (layout != null) {
                    fMax = Math.max(fMax, layout.getMinHeight());
                    maxHeight = layout.getMaxHeight();
                    if (maxHeight > 0.0f) {
                        fMax = maxHeight;
                    }
                }
                if ((i16 & 2) != 0) {
                    f20 = f14 - fMax;
                } else {
                    if ((i16 & 4) == 0) {
                        f20 = (f14 - fMax) / 2.0f;
                    } else {
                        f19 = fH2;
                    }
                    if (z10 != 0) {
                        actor.setBounds((float) Math.floor(f18), (float) Math.floor(f19), (float) Math.ceil(f16), (float) Math.ceil(fMax));
                    } else {
                        actor.setBounds(f18, f19, f16, fMax);
                    }
                    float f210 = f18 + f16 + f29;
                    if (layout != null) {
                        layout.validate();
                    }
                    i14 += i10;
                    z10 = z10;
                    i11 = i16;
                    f10 = f15;
                    f21 = f29;
                    f22 = f22;
                    f23 = f23;
                    f24 = f24;
                    fH2 = fH2;
                    f13 = f210;
                    i15 = i19;
                }
                f19 = f20 + fH2;
                if (z10 != 0) {
                    actor.setBounds((float) Math.floor(f18), (float) Math.floor(f19), (float) Math.ceil(f16), (float) Math.ceil(fMax));
                } else {
                    actor.setBounds(f18, f19, f16, fMax);
                }
                float f211 = f18 + f16 + f29;
                if (layout != null) {
                    layout.validate();
                }
                i14 += i10;
                z10 = z10;
                i11 = i16;
                f10 = f15;
                f21 = f29;
                f22 = f22;
                f23 = f23;
                f24 = f24;
                fH2 = fH2;
                f13 = f211;
                i15 = i19;
            }
        }
        height = getHeight() - prefHeight;
        fH2 += height;
        i10 = 1;
        if (this.wrapReverse) {
            fH2 -= prefHeight + this.rowSizes.h(1);
            f10 = 1.0f;
        } else {
            f10 = -1.0f;
        }
        if ((i17 & 16) != 0) {
            if ((i17 & 8) == 0) {
                f11 = (width2 - this.prefWidth) / 2.0f;
            }
            f12 = width2 - this.padRight;
            i11 = this.rowAlign;
            oVar = this.rowSizes;
            children = getChildren();
            i12 = children.f33589b;
            if (this.reverse) {
                i14 = i12 - 1;
                i10 = -1;
                i13 = -1;
            } else {
                i13 = i12;
                i14 = 0;
            }
            i15 = 0;
            f13 = 0.0f;
            f14 = 0.0f;
            while (i14 != i13) {
                f15 = f10;
                actor = children.get(i14);
                i16 = i11;
                if (actor instanceof Layout) {
                    layout2 = (Layout) actor;
                    width = layout2.getPrefWidth();
                    if (width > f12) {
                        layout = layout2;
                        width = Math.max(f12, layout.getMinWidth());
                    } else {
                        layout = layout2;
                    }
                    height2 = layout.getPrefHeight();
                } else {
                    width = actor.getWidth();
                    height2 = actor.getHeight();
                    layout = null;
                }
                f16 = width;
                f17 = height2;
                if (f13 + f16 <= f12) {
                    iMin = Math.min(i15, oVar.f33693b - 2);
                    if ((i16 & 16) != 0) {
                        fH = f24 - oVar.h(iMin);
                    } else {
                        if ((i16 & 8) == 0) {
                            fH = (f24 - oVar.h(iMin)) / 2.0f;
                        } else {
                            f18 = f25;
                        }
                        float fH9 = oVar.h(iMin + 1);
                        if (iMin > 0) {
                            fH2 += f23 * f15;
                        }
                        fH2 += fH9 * f15;
                        f14 = fH9;
                        i15 = iMin + 2;
                    }
                    f18 = fH + f25;
                    float fH10 = oVar.h(iMin + 1);
                    if (iMin > 0) {
                        fH2 += f23 * f15;
                    }
                    fH2 += fH10 * f15;
                    f14 = fH10;
                    i15 = iMin + 2;
                } else {
                    iMin = Math.min(i15, oVar.f33693b - 2);
                    if ((i16 & 16) != 0) {
                        fH = f24 - oVar.h(iMin);
                    } else {
                        if ((i16 & 8) == 0) {
                            fH = (f24 - oVar.h(iMin)) / 2.0f;
                        } else {
                            f18 = f25;
                        }
                        float fH11 = oVar.h(iMin + 1);
                        if (iMin > 0) {
                            fH2 += f23 * f15;
                        }
                        fH2 += fH11 * f15;
                        f14 = fH11;
                        i15 = iMin + 2;
                    }
                    f18 = fH + f25;
                    float fH12 = oVar.h(iMin + 1);
                    if (iMin > 0) {
                        fH2 += f23 * f15;
                    }
                    fH2 += fH12 * f15;
                    f14 = fH12;
                    i15 = iMin + 2;
                }
                if (f22 > 0.0f) {
                    f17 = f14 * f22;
                }
                int i110 = i15;
                fMax = f17;
                float f212 = f21;
                if (layout != null) {
                    fMax = Math.max(fMax, layout.getMinHeight());
                    maxHeight = layout.getMaxHeight();
                    if (maxHeight > 0.0f) {
                        fMax = maxHeight;
                    }
                }
                if ((i16 & 2) != 0) {
                    f20 = f14 - fMax;
                } else {
                    if ((i16 & 4) == 0) {
                        f20 = (f14 - fMax) / 2.0f;
                    } else {
                        f19 = fH2;
                    }
                    if (z10 != 0) {
                        actor.setBounds((float) Math.floor(f18), (float) Math.floor(f19), (float) Math.ceil(f16), (float) Math.ceil(fMax));
                    } else {
                        actor.setBounds(f18, f19, f16, fMax);
                    }
                    float f213 = f18 + f16 + f212;
                    if (layout != null) {
                        layout.validate();
                    }
                    i14 += i10;
                    z10 = z10;
                    i11 = i16;
                    f10 = f15;
                    f21 = f212;
                    f22 = f22;
                    f23 = f23;
                    f24 = f24;
                    fH2 = fH2;
                    f13 = f213;
                    i15 = i110;
                }
                f19 = f20 + fH2;
                if (z10 != 0) {
                    actor.setBounds((float) Math.floor(f18), (float) Math.floor(f19), (float) Math.ceil(f16), (float) Math.ceil(fMax));
                } else {
                    actor.setBounds(f18, f19, f16, fMax);
                }
                float f214 = f18 + f16 + f212;
                if (layout != null) {
                    layout.validate();
                }
                i14 += i10;
                z10 = z10;
                i11 = i16;
                f10 = f15;
                f21 = f212;
                f22 = f22;
                f23 = f23;
                f24 = f24;
                fH2 = fH2;
                f13 = f214;
                i15 = i110;
            }
        }
        f11 = width2 - this.prefWidth;
        f25 += f11;
        f12 = width2 - this.padRight;
        i11 = this.rowAlign;
        oVar = this.rowSizes;
        children = getChildren();
        i12 = children.f33589b;
        if (this.reverse) {
            i14 = i12 - 1;
            i10 = -1;
            i13 = -1;
        } else {
            i13 = i12;
            i14 = 0;
        }
        i15 = 0;
        f13 = 0.0f;
        f14 = 0.0f;
        while (i14 != i13) {
            f15 = f10;
            actor = children.get(i14);
            i16 = i11;
            if (actor instanceof Layout) {
                layout2 = (Layout) actor;
                width = layout2.getPrefWidth();
                if (width > f12) {
                    layout = layout2;
                    width = Math.max(f12, layout.getMinWidth());
                } else {
                    layout = layout2;
                }
                height2 = layout.getPrefHeight();
            } else {
                width = actor.getWidth();
                height2 = actor.getHeight();
                layout = null;
            }
            f16 = width;
            f17 = height2;
            if (f13 + f16 <= f12) {
                iMin = Math.min(i15, oVar.f33693b - 2);
                if ((i16 & 16) != 0) {
                    fH = f24 - oVar.h(iMin);
                } else {
                    if ((i16 & 8) == 0) {
                        fH = (f24 - oVar.h(iMin)) / 2.0f;
                    } else {
                        f18 = f25;
                    }
                    float fH13 = oVar.h(iMin + 1);
                    if (iMin > 0) {
                        fH2 += f23 * f15;
                    }
                    fH2 += fH13 * f15;
                    f14 = fH13;
                    i15 = iMin + 2;
                }
                f18 = fH + f25;
                float fH14 = oVar.h(iMin + 1);
                if (iMin > 0) {
                    fH2 += f23 * f15;
                }
                fH2 += fH14 * f15;
                f14 = fH14;
                i15 = iMin + 2;
            } else {
                iMin = Math.min(i15, oVar.f33693b - 2);
                if ((i16 & 16) != 0) {
                    fH = f24 - oVar.h(iMin);
                } else {
                    if ((i16 & 8) == 0) {
                        fH = (f24 - oVar.h(iMin)) / 2.0f;
                    } else {
                        f18 = f25;
                    }
                    float fH15 = oVar.h(iMin + 1);
                    if (iMin > 0) {
                        fH2 += f23 * f15;
                    }
                    fH2 += fH15 * f15;
                    f14 = fH15;
                    i15 = iMin + 2;
                }
                f18 = fH + f25;
                float fH16 = oVar.h(iMin + 1);
                if (iMin > 0) {
                    fH2 += f23 * f15;
                }
                fH2 += fH16 * f15;
                f14 = fH16;
                i15 = iMin + 2;
            }
            if (f22 > 0.0f) {
                f17 = f14 * f22;
            }
            int i111 = i15;
            fMax = f17;
            float f215 = f21;
            if (layout != null) {
                fMax = Math.max(fMax, layout.getMinHeight());
                maxHeight = layout.getMaxHeight();
                if (maxHeight > 0.0f) {
                    fMax = maxHeight;
                }
            }
            if ((i16 & 2) != 0) {
                f20 = f14 - fMax;
            } else {
                if ((i16 & 4) == 0) {
                    f20 = (f14 - fMax) / 2.0f;
                } else {
                    f19 = fH2;
                }
                if (z10 != 0) {
                    actor.setBounds((float) Math.floor(f18), (float) Math.floor(f19), (float) Math.ceil(f16), (float) Math.ceil(fMax));
                } else {
                    actor.setBounds(f18, f19, f16, fMax);
                }
                float f216 = f18 + f16 + f215;
                if (layout != null) {
                    layout.validate();
                }
                i14 += i10;
                z10 = z10;
                i11 = i16;
                f10 = f15;
                f21 = f215;
                f22 = f22;
                f23 = f23;
                f24 = f24;
                fH2 = fH2;
                f13 = f216;
                i15 = i111;
            }
            f19 = f20 + fH2;
            if (z10 != 0) {
                actor.setBounds((float) Math.floor(f18), (float) Math.floor(f19), (float) Math.ceil(f16), (float) Math.ceil(fMax));
            } else {
                actor.setBounds(f18, f19, f16, fMax);
            }
            float f217 = f18 + f16 + f215;
            if (layout != null) {
                layout.validate();
            }
            i14 += i10;
            z10 = z10;
            i11 = i16;
            f10 = f15;
            f21 = f215;
            f22 = f22;
            f23 = f23;
            f24 = f24;
            fH2 = fH2;
            f13 = f217;
            i15 = i111;
        }
    }

    public HorizontalGroup align(int i10) {
        this.align = i10;
        return this;
    }

    public HorizontalGroup bottom() {
        this.align = (this.align | 4) & (-3);
        return this;
    }

    public HorizontalGroup center() {
        this.align = 1;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebugBounds(ShapeRenderer shapeRenderer) {
        super.drawDebugBounds(shapeRenderer);
        if (getDebug()) {
            shapeRenderer.O(ShapeRenderer.ShapeType.Line);
            if (getStage() != null) {
                shapeRenderer.setColor(getStage().getDebugColor());
            }
            shapeRenderer.L(getX() + this.padLeft, getY() + this.padBottom, getOriginX(), getOriginY(), (getWidth() - this.padLeft) - this.padRight, (getHeight() - this.padBottom) - this.padTop, getScaleX(), getScaleY(), getRotation());
        }
    }

    public HorizontalGroup expand() {
        this.expand = true;
        return this;
    }

    public HorizontalGroup fill() {
        this.fill = 1.0f;
        return this;
    }

    public int getAlign() {
        return this.align;
    }

    public boolean getExpand() {
        return this.expand;
    }

    public float getFill() {
        return this.fill;
    }

    public float getPadBottom() {
        return this.padBottom;
    }

    public float getPadLeft() {
        return this.padLeft;
    }

    public float getPadRight() {
        return this.padRight;
    }

    public float getPadTop() {
        return this.padTop;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.prefHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (this.wrap) {
            return 0.0f;
        }
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.prefWidth;
    }

    public boolean getReverse() {
        return this.reverse;
    }

    public int getRows() {
        if (this.wrap) {
            return this.rowSizes.f33693b >> 1;
        }
        return 1;
    }

    public float getSpace() {
        return this.space;
    }

    public boolean getWrap() {
        return this.wrap;
    }

    public boolean getWrapReverse() {
        return this.wrapReverse;
    }

    public float getWrapSpace() {
        return this.wrapSpace;
    }

    public HorizontalGroup grow() {
        this.expand = true;
        this.fill = 1.0f;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void invalidate() {
        super.invalidate();
        this.sizeInvalid = true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float width;
        int i10;
        n0<Actor> children;
        int i11;
        int i12;
        int i13;
        int i14;
        Actor actor;
        float width2;
        float height;
        Layout layout;
        float f10;
        float fMax;
        float f11;
        float f12;
        float maxHeight;
        if (this.sizeInvalid) {
            computeSize();
        }
        if (this.wrap) {
            layoutWrapped();
            return;
        }
        boolean z10 = this.round;
        int i15 = this.align;
        float f13 = this.space;
        float height2 = this.padBottom;
        float f14 = this.fill;
        float height3 = ((this.expand ? getHeight() : this.prefHeight) - this.padTop) - height2;
        float f15 = this.padLeft;
        float f16 = 2.0f;
        if ((i15 & 16) == 0) {
            if ((i15 & 8) == 0) {
                width = (getWidth() - this.prefWidth) / 2.0f;
            }
            if ((i15 & 4) == 0) {
                if ((i15 & 2) != 0) {
                    height2 = (getHeight() - this.padTop) - height3;
                } else {
                    height2 += (((getHeight() - height2) - this.padTop) - height3) / 2.0f;
                }
            }
            i10 = this.rowAlign;
            children = getChildren();
            i11 = children.f33589b;
            if (this.reverse) {
                i13 = i11 - 1;
                i12 = -1;
                i14 = -1;
            } else {
                i12 = i11;
                i13 = 0;
                i14 = 1;
            }
            while (i13 != i12) {
                actor = children.get(i13);
                if (actor instanceof Layout) {
                    layout = (Layout) actor;
                    width2 = layout.getPrefWidth();
                    height = layout.getPrefHeight();
                } else {
                    width2 = actor.getWidth();
                    height = actor.getHeight();
                    layout = null;
                }
                if (f14 > 0.0f) {
                    height = height3 * f14;
                }
                f10 = f16;
                fMax = height;
                if (layout != null) {
                    fMax = Math.max(fMax, layout.getMinHeight());
                    maxHeight = layout.getMaxHeight();
                    if (maxHeight > 0.0f && fMax > maxHeight) {
                        fMax = maxHeight;
                    }
                }
                if ((i10 & 2) != 0) {
                    f12 = height3 - fMax;
                } else {
                    if ((i10 & 4) == 0) {
                        f12 = (height3 - fMax) / f10;
                    } else {
                        f11 = height2;
                    }
                    if (z10) {
                        actor.setBounds((float) Math.floor(f15), (float) Math.floor(f11), (float) Math.ceil(width2), (float) Math.ceil(fMax));
                    } else {
                        actor.setBounds(f15, f11, width2, fMax);
                    }
                    f15 += width2 + f13;
                    if (layout != null) {
                        layout.validate();
                    }
                    i13 += i14;
                    z10 = z10;
                    i10 = i10;
                    f16 = f10;
                    f13 = f13;
                    height2 = height2;
                }
                f11 = f12 + height2;
                if (z10) {
                    actor.setBounds((float) Math.floor(f15), (float) Math.floor(f11), (float) Math.ceil(width2), (float) Math.ceil(fMax));
                } else {
                    actor.setBounds(f15, f11, width2, fMax);
                }
                f15 += width2 + f13;
                if (layout != null) {
                    layout.validate();
                }
                i13 += i14;
                z10 = z10;
                i10 = i10;
                f16 = f10;
                f13 = f13;
                height2 = height2;
            }
        }
        width = getWidth() - this.prefWidth;
        f15 += width;
        if ((i15 & 4) == 0) {
            if ((i15 & 2) != 0) {
                height2 = (getHeight() - this.padTop) - height3;
            } else {
                height2 += (((getHeight() - height2) - this.padTop) - height3) / 2.0f;
            }
        }
        i10 = this.rowAlign;
        children = getChildren();
        i11 = children.f33589b;
        if (this.reverse) {
            i13 = i11 - 1;
            i12 = -1;
            i14 = -1;
        } else {
            i12 = i11;
            i13 = 0;
            i14 = 1;
        }
        while (i13 != i12) {
            actor = children.get(i13);
            if (actor instanceof Layout) {
                layout = (Layout) actor;
                width2 = layout.getPrefWidth();
                height = layout.getPrefHeight();
            } else {
                width2 = actor.getWidth();
                height = actor.getHeight();
                layout = null;
            }
            if (f14 > 0.0f) {
                height = height3 * f14;
            }
            f10 = f16;
            fMax = height;
            if (layout != null) {
                fMax = Math.max(fMax, layout.getMinHeight());
                maxHeight = layout.getMaxHeight();
                if (maxHeight > 0.0f) {
                    fMax = maxHeight;
                }
            }
            if ((i10 & 2) != 0) {
                f12 = height3 - fMax;
            } else {
                if ((i10 & 4) == 0) {
                    f12 = (height3 - fMax) / f10;
                } else {
                    f11 = height2;
                }
                if (z10) {
                    actor.setBounds((float) Math.floor(f15), (float) Math.floor(f11), (float) Math.ceil(width2), (float) Math.ceil(fMax));
                } else {
                    actor.setBounds(f15, f11, width2, fMax);
                }
                f15 += width2 + f13;
                if (layout != null) {
                    layout.validate();
                }
                i13 += i14;
                z10 = z10;
                i10 = i10;
                f16 = f10;
                f13 = f13;
                height2 = height2;
            }
            f11 = f12 + height2;
            if (z10) {
                actor.setBounds((float) Math.floor(f15), (float) Math.floor(f11), (float) Math.ceil(width2), (float) Math.ceil(fMax));
            } else {
                actor.setBounds(f15, f11, width2, fMax);
            }
            f15 += width2 + f13;
            if (layout != null) {
                layout.validate();
            }
            i13 += i14;
            z10 = z10;
            i10 = i10;
            f16 = f10;
            f13 = f13;
            height2 = height2;
        }
    }

    public HorizontalGroup left() {
        this.align = (this.align | 8) & (-17);
        return this;
    }

    public HorizontalGroup pad(float f10) {
        this.padTop = f10;
        this.padLeft = f10;
        this.padBottom = f10;
        this.padRight = f10;
        return this;
    }

    public HorizontalGroup padBottom(float f10) {
        this.padBottom = f10;
        return this;
    }

    public HorizontalGroup padLeft(float f10) {
        this.padLeft = f10;
        return this;
    }

    public HorizontalGroup padRight(float f10) {
        this.padRight = f10;
        return this;
    }

    public HorizontalGroup padTop(float f10) {
        this.padTop = f10;
        return this;
    }

    public HorizontalGroup reverse() {
        this.reverse = true;
        return this;
    }

    public HorizontalGroup right() {
        this.align = (this.align | 16) & (-9);
        return this;
    }

    public HorizontalGroup rowAlign(int i10) {
        this.rowAlign = i10;
        return this;
    }

    public HorizontalGroup rowBottom() {
        this.rowAlign = (this.rowAlign | 4) & (-3);
        return this;
    }

    public HorizontalGroup rowCenter() {
        this.rowAlign = 1;
        return this;
    }

    public HorizontalGroup rowLeft() {
        this.rowAlign = (this.rowAlign | 8) & (-17);
        return this;
    }

    public HorizontalGroup rowRight() {
        this.rowAlign = (this.rowAlign | 16) & (-9);
        return this;
    }

    public HorizontalGroup rowTop() {
        this.rowAlign = (this.rowAlign | 2) & (-5);
        return this;
    }

    public void setRound(boolean z10) {
        this.round = z10;
    }

    public HorizontalGroup space(float f10) {
        this.space = f10;
        return this;
    }

    public HorizontalGroup top() {
        this.align = (this.align | 2) & (-5);
        return this;
    }

    public HorizontalGroup wrap() {
        this.wrap = true;
        return this;
    }

    public HorizontalGroup wrapReverse() {
        this.wrapReverse = true;
        return this;
    }

    public HorizontalGroup wrapSpace(float f10) {
        this.wrapSpace = f10;
        return this;
    }

    public HorizontalGroup expand(boolean z10) {
        this.expand = z10;
        return this;
    }

    public HorizontalGroup fill(float f10) {
        this.fill = f10;
        return this;
    }

    public HorizontalGroup reverse(boolean z10) {
        this.reverse = z10;
        return this;
    }

    public HorizontalGroup wrap(boolean z10) {
        this.wrap = z10;
        return this;
    }

    public HorizontalGroup wrapReverse(boolean z10) {
        this.wrapReverse = z10;
        return this;
    }

    public HorizontalGroup pad(float f10, float f11, float f12, float f13) {
        this.padTop = f10;
        this.padLeft = f11;
        this.padBottom = f12;
        this.padRight = f13;
        return this;
    }
}
