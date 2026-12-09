package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.utils.n0;
import com.badlogic.gdx.utils.o;
/* JADX INFO: loaded from: classes3.dex */
public class VerticalGroup extends WidgetGroup {
    private int columnAlign;
    private o columnSizes;
    private boolean expand;
    private float fill;
    private float lastPrefWidth;
    private float padBottom;
    private float padLeft;
    private float padRight;
    private float padTop;
    private float prefHeight;
    private float prefWidth;
    private boolean reverse;
    private float space;
    private boolean wrap;
    private float wrapSpace;
    private boolean sizeInvalid = true;
    private int align = 2;
    private boolean round = true;

    public VerticalGroup() {
        setTransform(false);
        setTouchable(Touchable.childrenOnly);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void computeSize() {
        int i10;
        float width;
        float height;
        int i11 = 0;
        this.sizeInvalid = false;
        n0<Actor> children = getChildren();
        int i12 = children.f33589b;
        this.prefWidth = 0.0f;
        if (this.wrap) {
            this.prefHeight = 0.0f;
            o oVar = this.columnSizes;
            if (oVar == null) {
                this.columnSizes = new o();
            } else {
                oVar.e();
            }
            o oVar2 = this.columnSizes;
            float f10 = this.space;
            float f11 = this.wrapSpace;
            float f12 = this.padTop + this.padBottom;
            float height2 = getHeight() - f12;
            if (this.reverse) {
                i11 = i12 - 1;
                i12 = -1;
                i10 = -1;
            } else {
                i10 = 1;
            }
            float f13 = 0.0f;
            float fMax = 0.0f;
            float f14 = 0.0f;
            while (i11 != i12) {
                Actor actor = children.get(i11);
                if (actor instanceof Layout) {
                    Layout layout = (Layout) actor;
                    width = layout.getPrefWidth();
                    height = layout.getPrefHeight();
                    if (height > height2) {
                        height = Math.max(height2, layout.getMinHeight());
                    }
                } else {
                    width = actor.getWidth();
                    height = actor.getHeight();
                }
                float f15 = height + (f13 > 0.0f ? f10 : 0.0f);
                if (f13 + f15 <= height2 || f13 <= 0.0f) {
                    height = f15;
                } else {
                    oVar2.a(f13);
                    oVar2.a(fMax);
                    this.prefHeight = Math.max(this.prefHeight, f13 + f12);
                    if (f14 > 0.0f) {
                        f14 += f11;
                    }
                    f14 += fMax;
                    f13 = 0.0f;
                    fMax = 0.0f;
                }
                f13 += height;
                fMax = Math.max(fMax, width);
                i11 += i10;
            }
            oVar2.a(f13);
            oVar2.a(fMax);
            this.prefHeight = Math.max(this.prefHeight, f13 + f12);
            if (f14 > 0.0f) {
                f14 += f11;
            }
            this.prefWidth = Math.max(this.prefWidth, f14 + fMax);
        } else {
            this.prefHeight = this.padTop + this.padBottom + (this.space * (i12 - 1));
            while (i11 < i12) {
                Actor actor2 = children.get(i11);
                if (actor2 instanceof Layout) {
                    Layout layout2 = (Layout) actor2;
                    this.prefWidth = Math.max(this.prefWidth, layout2.getPrefWidth());
                    this.prefHeight += layout2.getPrefHeight();
                } else {
                    this.prefWidth = Math.max(this.prefWidth, actor2.getWidth());
                    this.prefHeight += actor2.getHeight();
                }
                i11++;
            }
        }
        float f16 = this.prefWidth + this.padLeft + this.padRight;
        this.prefWidth = f16;
        if (this.round) {
            this.prefWidth = (float) Math.ceil(f16);
            this.prefHeight = (float) Math.ceil(this.prefHeight);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:18:0x0055  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:27:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x012d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0132  */
    /* JADX WARN: Code duplicated, block: B:67:0x013b  */
    /* JADX WARN: Code duplicated, block: B:68:0x015d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:75:0x016b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private void layoutWrapped() {
        float width;
        float f10;
        float f11;
        int i10;
        o oVar;
        n0<Actor> children;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        float fH;
        float f13;
        Actor actor;
        int i16;
        float width2;
        Layout layout;
        float height;
        boolean z10;
        int iMin;
        float fH2;
        float fMax;
        float f14;
        float f15;
        float f16;
        float maxWidth;
        Layout layout2;
        float prefHeight;
        Layout layout3;
        VerticalGroup verticalGroup = this;
        float prefWidth = verticalGroup.getPrefWidth();
        if (prefWidth != verticalGroup.lastPrefWidth) {
            verticalGroup.lastPrefWidth = prefWidth;
            verticalGroup.invalidateHierarchy();
        }
        int i17 = verticalGroup.align;
        boolean z11 = verticalGroup.round;
        float f17 = verticalGroup.space;
        float f18 = verticalGroup.padLeft;
        float f19 = verticalGroup.fill;
        float f20 = verticalGroup.wrapSpace;
        float f21 = (verticalGroup.prefHeight - verticalGroup.padTop) - verticalGroup.padBottom;
        float height2 = verticalGroup.getHeight();
        float f22 = (verticalGroup.prefHeight - verticalGroup.padTop) + f17;
        float f23 = 2.0f;
        if ((i17 & 16) == 0) {
            if ((i17 & 8) == 0) {
                width = (verticalGroup.getWidth() - prefWidth) / 2.0f;
            }
            if ((i17 & 2) != 0) {
                if ((i17 & 4) == 0) {
                    f10 = (height2 - verticalGroup.prefHeight) / 2.0f;
                }
                f11 = height2 - verticalGroup.padTop;
                i10 = verticalGroup.columnAlign;
                oVar = verticalGroup.columnSizes;
                children = verticalGroup.getChildren();
                i11 = children.f33589b;
                i12 = 0;
                if (verticalGroup.reverse) {
                    i15 = i11 - 1;
                    i14 = -1;
                    i13 = -1;
                } else {
                    i13 = 1;
                    i14 = i11;
                    i15 = 0;
                }
                f12 = 0.0f;
                fH = 0.0f;
                while (i15 != i14) {
                    f13 = f23;
                    actor = children.get(i15);
                    i16 = i10;
                    if (actor instanceof Layout) {
                        layout2 = (Layout) actor;
                        width2 = layout2.getPrefWidth();
                        prefHeight = layout2.getPrefHeight();
                        if (prefHeight > f11) {
                            layout3 = layout2;
                            prefHeight = Math.max(f11, layout3.getMinHeight());
                        } else {
                            layout3 = layout2;
                        }
                        height = prefHeight;
                        layout = layout3;
                    } else {
                        width2 = actor.getWidth();
                        layout = null;
                        height = actor.getHeight();
                    }
                    z10 = z11;
                    if ((f12 - height) - f17 >= verticalGroup.padBottom || i12 == 0) {
                        iMin = Math.min(i12, oVar.f33693b - 2);
                        if ((i16 & 4) != 0) {
                            fH2 = f21 - oVar.h(iMin);
                        } else {
                            if ((i16 & 2) == 0) {
                                fH2 = (f21 - oVar.h(iMin)) / f13;
                            } else {
                                f12 = f22;
                            }
                            if (iMin > 0) {
                                f18 = f18 + f20 + fH;
                            }
                            fH = oVar.h(iMin + 1);
                            i12 = iMin + 2;
                        }
                        f12 = f22 - fH2;
                        if (iMin > 0) {
                            f18 = f18 + f20 + fH;
                        }
                        fH = oVar.h(iMin + 1);
                        i12 = iMin + 2;
                    }
                    if (f19 > 0.0f) {
                        width2 = fH * f19;
                    }
                    fMax = width2;
                    if (layout != null) {
                        fMax = Math.max(fMax, layout.getMinWidth());
                        maxWidth = layout.getMaxWidth();
                        if (maxWidth > 0.0f && fMax > maxWidth) {
                            fMax = maxWidth;
                        }
                    }
                    if ((i16 & 16) != 0) {
                        f15 = fH - fMax;
                    } else {
                        if ((i16 & 8) == 0) {
                            f15 = (fH - fMax) / f13;
                        } else {
                            f14 = f18;
                        }
                        o oVar2 = oVar;
                        f16 = f12 - (height + f17);
                        if (z10) {
                            actor.setBounds((float) Math.floor(f14), (float) Math.floor(f16), (float) Math.ceil(fMax), (float) Math.ceil(height));
                        } else {
                            actor.setBounds(f14, f16, fMax, height);
                        }
                        if (layout != null) {
                            layout.validate();
                        }
                        i15 += i13;
                        verticalGroup = this;
                        f17 = f17;
                        i10 = i16;
                        f23 = f13;
                        f18 = f18;
                        z11 = z10;
                        f19 = f19;
                        f12 = f16;
                        oVar = oVar2;
                    }
                    f14 = f15 + f18;
                    o oVar3 = oVar;
                    f16 = f12 - (height + f17);
                    if (z10) {
                        actor.setBounds((float) Math.floor(f14), (float) Math.floor(f16), (float) Math.ceil(fMax), (float) Math.ceil(height));
                    } else {
                        actor.setBounds(f14, f16, fMax, height);
                    }
                    if (layout != null) {
                        layout.validate();
                    }
                    i15 += i13;
                    verticalGroup = this;
                    f17 = f17;
                    i10 = i16;
                    f23 = f13;
                    f18 = f18;
                    z11 = z10;
                    f19 = f19;
                    f12 = f16;
                    oVar = oVar3;
                }
            }
            f10 = height2 - verticalGroup.prefHeight;
            f22 += f10;
            f11 = height2 - verticalGroup.padTop;
            i10 = verticalGroup.columnAlign;
            oVar = verticalGroup.columnSizes;
            children = verticalGroup.getChildren();
            i11 = children.f33589b;
            i12 = 0;
            if (verticalGroup.reverse) {
                i15 = i11 - 1;
                i14 = -1;
                i13 = -1;
            } else {
                i13 = 1;
                i14 = i11;
                i15 = 0;
            }
            f12 = 0.0f;
            fH = 0.0f;
            while (i15 != i14) {
                f13 = f23;
                actor = children.get(i15);
                i16 = i10;
                if (actor instanceof Layout) {
                    layout2 = (Layout) actor;
                    width2 = layout2.getPrefWidth();
                    prefHeight = layout2.getPrefHeight();
                    if (prefHeight > f11) {
                        layout3 = layout2;
                        prefHeight = Math.max(f11, layout3.getMinHeight());
                    } else {
                        layout3 = layout2;
                    }
                    height = prefHeight;
                    layout = layout3;
                } else {
                    width2 = actor.getWidth();
                    layout = null;
                    height = actor.getHeight();
                }
                z10 = z11;
                if ((f12 - height) - f17 >= verticalGroup.padBottom) {
                    iMin = Math.min(i12, oVar.f33693b - 2);
                    if ((i16 & 4) != 0) {
                        fH2 = f21 - oVar.h(iMin);
                    } else {
                        if ((i16 & 2) == 0) {
                            fH2 = (f21 - oVar.h(iMin)) / f13;
                        } else {
                            f12 = f22;
                        }
                        if (iMin > 0) {
                            f18 = f18 + f20 + fH;
                        }
                        fH = oVar.h(iMin + 1);
                        i12 = iMin + 2;
                    }
                    f12 = f22 - fH2;
                    if (iMin > 0) {
                        f18 = f18 + f20 + fH;
                    }
                    fH = oVar.h(iMin + 1);
                    i12 = iMin + 2;
                } else {
                    iMin = Math.min(i12, oVar.f33693b - 2);
                    if ((i16 & 4) != 0) {
                        fH2 = f21 - oVar.h(iMin);
                    } else {
                        if ((i16 & 2) == 0) {
                            fH2 = (f21 - oVar.h(iMin)) / f13;
                        } else {
                            f12 = f22;
                        }
                        if (iMin > 0) {
                            f18 = f18 + f20 + fH;
                        }
                        fH = oVar.h(iMin + 1);
                        i12 = iMin + 2;
                    }
                    f12 = f22 - fH2;
                    if (iMin > 0) {
                        f18 = f18 + f20 + fH;
                    }
                    fH = oVar.h(iMin + 1);
                    i12 = iMin + 2;
                }
                if (f19 > 0.0f) {
                    width2 = fH * f19;
                }
                fMax = width2;
                if (layout != null) {
                    fMax = Math.max(fMax, layout.getMinWidth());
                    maxWidth = layout.getMaxWidth();
                    if (maxWidth > 0.0f) {
                        fMax = maxWidth;
                    }
                }
                if ((i16 & 16) != 0) {
                    f15 = fH - fMax;
                } else {
                    if ((i16 & 8) == 0) {
                        f15 = (fH - fMax) / f13;
                    } else {
                        f14 = f18;
                    }
                    o oVar4 = oVar;
                    f16 = f12 - (height + f17);
                    if (z10) {
                        actor.setBounds((float) Math.floor(f14), (float) Math.floor(f16), (float) Math.ceil(fMax), (float) Math.ceil(height));
                    } else {
                        actor.setBounds(f14, f16, fMax, height);
                    }
                    if (layout != null) {
                        layout.validate();
                    }
                    i15 += i13;
                    verticalGroup = this;
                    f17 = f17;
                    i10 = i16;
                    f23 = f13;
                    f18 = f18;
                    z11 = z10;
                    f19 = f19;
                    f12 = f16;
                    oVar = oVar4;
                }
                f14 = f15 + f18;
                o oVar5 = oVar;
                f16 = f12 - (height + f17);
                if (z10) {
                    actor.setBounds((float) Math.floor(f14), (float) Math.floor(f16), (float) Math.ceil(fMax), (float) Math.ceil(height));
                } else {
                    actor.setBounds(f14, f16, fMax, height);
                }
                if (layout != null) {
                    layout.validate();
                }
                i15 += i13;
                verticalGroup = this;
                f17 = f17;
                i10 = i16;
                f23 = f13;
                f18 = f18;
                z11 = z10;
                f19 = f19;
                f12 = f16;
                oVar = oVar5;
            }
        }
        width = verticalGroup.getWidth() - prefWidth;
        f18 += width;
        if ((i17 & 2) != 0) {
            if ((i17 & 4) == 0) {
                f10 = (height2 - verticalGroup.prefHeight) / 2.0f;
            }
            f11 = height2 - verticalGroup.padTop;
            i10 = verticalGroup.columnAlign;
            oVar = verticalGroup.columnSizes;
            children = verticalGroup.getChildren();
            i11 = children.f33589b;
            i12 = 0;
            if (verticalGroup.reverse) {
                i15 = i11 - 1;
                i14 = -1;
                i13 = -1;
            } else {
                i13 = 1;
                i14 = i11;
                i15 = 0;
            }
            f12 = 0.0f;
            fH = 0.0f;
            while (i15 != i14) {
                f13 = f23;
                actor = children.get(i15);
                i16 = i10;
                if (actor instanceof Layout) {
                    layout2 = (Layout) actor;
                    width2 = layout2.getPrefWidth();
                    prefHeight = layout2.getPrefHeight();
                    if (prefHeight > f11) {
                        layout3 = layout2;
                        prefHeight = Math.max(f11, layout3.getMinHeight());
                    } else {
                        layout3 = layout2;
                    }
                    height = prefHeight;
                    layout = layout3;
                } else {
                    width2 = actor.getWidth();
                    layout = null;
                    height = actor.getHeight();
                }
                z10 = z11;
                if ((f12 - height) - f17 >= verticalGroup.padBottom) {
                    iMin = Math.min(i12, oVar.f33693b - 2);
                    if ((i16 & 4) != 0) {
                        fH2 = f21 - oVar.h(iMin);
                    } else {
                        if ((i16 & 2) == 0) {
                            fH2 = (f21 - oVar.h(iMin)) / f13;
                        } else {
                            f12 = f22;
                        }
                        if (iMin > 0) {
                            f18 = f18 + f20 + fH;
                        }
                        fH = oVar.h(iMin + 1);
                        i12 = iMin + 2;
                    }
                    f12 = f22 - fH2;
                    if (iMin > 0) {
                        f18 = f18 + f20 + fH;
                    }
                    fH = oVar.h(iMin + 1);
                    i12 = iMin + 2;
                } else {
                    iMin = Math.min(i12, oVar.f33693b - 2);
                    if ((i16 & 4) != 0) {
                        fH2 = f21 - oVar.h(iMin);
                    } else {
                        if ((i16 & 2) == 0) {
                            fH2 = (f21 - oVar.h(iMin)) / f13;
                        } else {
                            f12 = f22;
                        }
                        if (iMin > 0) {
                            f18 = f18 + f20 + fH;
                        }
                        fH = oVar.h(iMin + 1);
                        i12 = iMin + 2;
                    }
                    f12 = f22 - fH2;
                    if (iMin > 0) {
                        f18 = f18 + f20 + fH;
                    }
                    fH = oVar.h(iMin + 1);
                    i12 = iMin + 2;
                }
                if (f19 > 0.0f) {
                    width2 = fH * f19;
                }
                fMax = width2;
                if (layout != null) {
                    fMax = Math.max(fMax, layout.getMinWidth());
                    maxWidth = layout.getMaxWidth();
                    if (maxWidth > 0.0f) {
                        fMax = maxWidth;
                    }
                }
                if ((i16 & 16) != 0) {
                    f15 = fH - fMax;
                } else {
                    if ((i16 & 8) == 0) {
                        f15 = (fH - fMax) / f13;
                    } else {
                        f14 = f18;
                    }
                    o oVar6 = oVar;
                    f16 = f12 - (height + f17);
                    if (z10) {
                        actor.setBounds((float) Math.floor(f14), (float) Math.floor(f16), (float) Math.ceil(fMax), (float) Math.ceil(height));
                    } else {
                        actor.setBounds(f14, f16, fMax, height);
                    }
                    if (layout != null) {
                        layout.validate();
                    }
                    i15 += i13;
                    verticalGroup = this;
                    f17 = f17;
                    i10 = i16;
                    f23 = f13;
                    f18 = f18;
                    z11 = z10;
                    f19 = f19;
                    f12 = f16;
                    oVar = oVar6;
                }
                f14 = f15 + f18;
                o oVar7 = oVar;
                f16 = f12 - (height + f17);
                if (z10) {
                    actor.setBounds((float) Math.floor(f14), (float) Math.floor(f16), (float) Math.ceil(fMax), (float) Math.ceil(height));
                } else {
                    actor.setBounds(f14, f16, fMax, height);
                }
                if (layout != null) {
                    layout.validate();
                }
                i15 += i13;
                verticalGroup = this;
                f17 = f17;
                i10 = i16;
                f23 = f13;
                f18 = f18;
                z11 = z10;
                f19 = f19;
                f12 = f16;
                oVar = oVar7;
            }
        }
        f10 = height2 - verticalGroup.prefHeight;
        f22 += f10;
        f11 = height2 - verticalGroup.padTop;
        i10 = verticalGroup.columnAlign;
        oVar = verticalGroup.columnSizes;
        children = verticalGroup.getChildren();
        i11 = children.f33589b;
        i12 = 0;
        if (verticalGroup.reverse) {
            i15 = i11 - 1;
            i14 = -1;
            i13 = -1;
        } else {
            i13 = 1;
            i14 = i11;
            i15 = 0;
        }
        f12 = 0.0f;
        fH = 0.0f;
        while (i15 != i14) {
            f13 = f23;
            actor = children.get(i15);
            i16 = i10;
            if (actor instanceof Layout) {
                layout2 = (Layout) actor;
                width2 = layout2.getPrefWidth();
                prefHeight = layout2.getPrefHeight();
                if (prefHeight > f11) {
                    layout3 = layout2;
                    prefHeight = Math.max(f11, layout3.getMinHeight());
                } else {
                    layout3 = layout2;
                }
                height = prefHeight;
                layout = layout3;
            } else {
                width2 = actor.getWidth();
                layout = null;
                height = actor.getHeight();
            }
            z10 = z11;
            if ((f12 - height) - f17 >= verticalGroup.padBottom) {
                iMin = Math.min(i12, oVar.f33693b - 2);
                if ((i16 & 4) != 0) {
                    fH2 = f21 - oVar.h(iMin);
                } else {
                    if ((i16 & 2) == 0) {
                        fH2 = (f21 - oVar.h(iMin)) / f13;
                    } else {
                        f12 = f22;
                    }
                    if (iMin > 0) {
                        f18 = f18 + f20 + fH;
                    }
                    fH = oVar.h(iMin + 1);
                    i12 = iMin + 2;
                }
                f12 = f22 - fH2;
                if (iMin > 0) {
                    f18 = f18 + f20 + fH;
                }
                fH = oVar.h(iMin + 1);
                i12 = iMin + 2;
            } else {
                iMin = Math.min(i12, oVar.f33693b - 2);
                if ((i16 & 4) != 0) {
                    fH2 = f21 - oVar.h(iMin);
                } else {
                    if ((i16 & 2) == 0) {
                        fH2 = (f21 - oVar.h(iMin)) / f13;
                    } else {
                        f12 = f22;
                    }
                    if (iMin > 0) {
                        f18 = f18 + f20 + fH;
                    }
                    fH = oVar.h(iMin + 1);
                    i12 = iMin + 2;
                }
                f12 = f22 - fH2;
                if (iMin > 0) {
                    f18 = f18 + f20 + fH;
                }
                fH = oVar.h(iMin + 1);
                i12 = iMin + 2;
            }
            if (f19 > 0.0f) {
                width2 = fH * f19;
            }
            fMax = width2;
            if (layout != null) {
                fMax = Math.max(fMax, layout.getMinWidth());
                maxWidth = layout.getMaxWidth();
                if (maxWidth > 0.0f) {
                    fMax = maxWidth;
                }
            }
            if ((i16 & 16) != 0) {
                f15 = fH - fMax;
            } else {
                if ((i16 & 8) == 0) {
                    f15 = (fH - fMax) / f13;
                } else {
                    f14 = f18;
                }
                o oVar8 = oVar;
                f16 = f12 - (height + f17);
                if (z10) {
                    actor.setBounds((float) Math.floor(f14), (float) Math.floor(f16), (float) Math.ceil(fMax), (float) Math.ceil(height));
                } else {
                    actor.setBounds(f14, f16, fMax, height);
                }
                if (layout != null) {
                    layout.validate();
                }
                i15 += i13;
                verticalGroup = this;
                f17 = f17;
                i10 = i16;
                f23 = f13;
                f18 = f18;
                z11 = z10;
                f19 = f19;
                f12 = f16;
                oVar = oVar8;
            }
            f14 = f15 + f18;
            o oVar9 = oVar;
            f16 = f12 - (height + f17);
            if (z10) {
                actor.setBounds((float) Math.floor(f14), (float) Math.floor(f16), (float) Math.ceil(fMax), (float) Math.ceil(height));
            } else {
                actor.setBounds(f14, f16, fMax, height);
            }
            if (layout != null) {
                layout.validate();
            }
            i15 += i13;
            verticalGroup = this;
            f17 = f17;
            i10 = i16;
            f23 = f13;
            f18 = f18;
            z11 = z10;
            f19 = f19;
            f12 = f16;
            oVar = oVar9;
        }
    }

    public VerticalGroup align(int i10) {
        this.align = i10;
        return this;
    }

    public VerticalGroup bottom() {
        this.align = (this.align | 4) & (-3);
        return this;
    }

    public VerticalGroup center() {
        this.align = 1;
        return this;
    }

    public VerticalGroup columnAlign(int i10) {
        this.columnAlign = i10;
        return this;
    }

    public VerticalGroup columnBottom() {
        this.columnAlign = (this.columnAlign | 4) & (-3);
        return this;
    }

    public VerticalGroup columnCenter() {
        this.columnAlign = 1;
        return this;
    }

    public VerticalGroup columnLeft() {
        this.columnAlign = (this.columnAlign | 8) & (-17);
        return this;
    }

    public VerticalGroup columnRight() {
        this.columnAlign = (this.columnAlign | 16) & (-9);
        return this;
    }

    public VerticalGroup columnTop() {
        this.columnAlign = (this.columnAlign | 2) & (-5);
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

    public VerticalGroup expand() {
        this.expand = true;
        return this;
    }

    public VerticalGroup fill() {
        this.fill = 1.0f;
        return this;
    }

    public int getAlign() {
        return this.align;
    }

    public int getColumns() {
        if (this.wrap) {
            return this.columnSizes.f33693b >> 1;
        }
        return 1;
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
        if (this.wrap) {
            return 0.0f;
        }
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.prefHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.prefWidth;
    }

    public boolean getReverse() {
        return this.reverse;
    }

    public float getSpace() {
        return this.space;
    }

    public boolean getWrap() {
        return this.wrap;
    }

    public float getWrapSpace() {
        return this.wrapSpace;
    }

    public VerticalGroup grow() {
        this.expand = true;
        this.fill = 1.0f;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void invalidate() {
        super.invalidate();
        this.sizeInvalid = true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0085  */
    /* JADX WARN: Code duplicated, block: B:34:0x008f  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:64:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        float height;
        int i10;
        n0<Actor> children;
        int i11;
        int i12;
        int i13;
        int i14;
        Actor actor;
        float width;
        float height2;
        Layout layout;
        float f10;
        float f11;
        float f12;
        float f13;
        float maxWidth;
        if (this.sizeInvalid) {
            computeSize();
        }
        if (this.wrap) {
            layoutWrapped();
            return;
        }
        boolean z10 = this.round;
        int i15 = this.align;
        float f14 = this.space;
        float width2 = this.padLeft;
        float f15 = this.fill;
        float width3 = ((this.expand ? getWidth() : this.prefWidth) - width2) - this.padRight;
        float f16 = (this.prefHeight - this.padTop) + f14;
        float f17 = 2.0f;
        if ((i15 & 2) == 0) {
            if ((i15 & 4) == 0) {
                height = (getHeight() - this.prefHeight) / 2.0f;
            }
            if ((i15 & 8) == 0) {
                if ((i15 & 16) != 0) {
                    width2 = (getWidth() - this.padRight) - width3;
                } else {
                    width2 += (((getWidth() - width2) - this.padRight) - width3) / 2.0f;
                }
            }
            i10 = this.columnAlign;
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
                    width = layout.getPrefWidth();
                    height2 = layout.getPrefHeight();
                } else {
                    width = actor.getWidth();
                    height2 = actor.getHeight();
                    layout = null;
                }
                f10 = height2;
                f11 = f17;
                if (f15 > 0.0f) {
                    width = width3 * f15;
                }
                if (layout != null) {
                    width = Math.max(width, layout.getMinWidth());
                    maxWidth = layout.getMaxWidth();
                    if (maxWidth > 0.0f && width > maxWidth) {
                        width = maxWidth;
                    }
                }
                if ((i10 & 16) != 0) {
                    f13 = width3 - width;
                } else {
                    if ((i10 & 8) == 0) {
                        f13 = (width3 - width) / f11;
                    } else {
                        f12 = width2;
                    }
                    f16 -= f10 + f14;
                    if (z10) {
                        actor.setBounds((float) Math.floor(f12), (float) Math.floor(f16), (float) Math.ceil(width), (float) Math.ceil(f10));
                    } else {
                        actor.setBounds(f12, f16, width, f10);
                    }
                    if (layout != null) {
                        layout.validate();
                    }
                    i13 += i14;
                    f17 = f11;
                    z10 = z10;
                    i10 = i10;
                    f14 = f14;
                    width2 = width2;
                }
                f12 = f13 + width2;
                f16 -= f10 + f14;
                if (z10) {
                    actor.setBounds((float) Math.floor(f12), (float) Math.floor(f16), (float) Math.ceil(width), (float) Math.ceil(f10));
                } else {
                    actor.setBounds(f12, f16, width, f10);
                }
                if (layout != null) {
                    layout.validate();
                }
                i13 += i14;
                f17 = f11;
                z10 = z10;
                i10 = i10;
                f14 = f14;
                width2 = width2;
            }
        }
        height = getHeight() - this.prefHeight;
        f16 += height;
        if ((i15 & 8) == 0) {
            if ((i15 & 16) != 0) {
                width2 = (getWidth() - this.padRight) - width3;
            } else {
                width2 += (((getWidth() - width2) - this.padRight) - width3) / 2.0f;
            }
        }
        i10 = this.columnAlign;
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
                width = layout.getPrefWidth();
                height2 = layout.getPrefHeight();
            } else {
                width = actor.getWidth();
                height2 = actor.getHeight();
                layout = null;
            }
            f10 = height2;
            f11 = f17;
            if (f15 > 0.0f) {
                width = width3 * f15;
            }
            if (layout != null) {
                width = Math.max(width, layout.getMinWidth());
                maxWidth = layout.getMaxWidth();
                if (maxWidth > 0.0f) {
                    width = maxWidth;
                }
            }
            if ((i10 & 16) != 0) {
                f13 = width3 - width;
            } else {
                if ((i10 & 8) == 0) {
                    f13 = (width3 - width) / f11;
                } else {
                    f12 = width2;
                }
                f16 -= f10 + f14;
                if (z10) {
                    actor.setBounds((float) Math.floor(f12), (float) Math.floor(f16), (float) Math.ceil(width), (float) Math.ceil(f10));
                } else {
                    actor.setBounds(f12, f16, width, f10);
                }
                if (layout != null) {
                    layout.validate();
                }
                i13 += i14;
                f17 = f11;
                z10 = z10;
                i10 = i10;
                f14 = f14;
                width2 = width2;
            }
            f12 = f13 + width2;
            f16 -= f10 + f14;
            if (z10) {
                actor.setBounds((float) Math.floor(f12), (float) Math.floor(f16), (float) Math.ceil(width), (float) Math.ceil(f10));
            } else {
                actor.setBounds(f12, f16, width, f10);
            }
            if (layout != null) {
                layout.validate();
            }
            i13 += i14;
            f17 = f11;
            z10 = z10;
            i10 = i10;
            f14 = f14;
            width2 = width2;
        }
    }

    public VerticalGroup left() {
        this.align = (this.align | 8) & (-17);
        return this;
    }

    public VerticalGroup pad(float f10) {
        this.padTop = f10;
        this.padLeft = f10;
        this.padBottom = f10;
        this.padRight = f10;
        return this;
    }

    public VerticalGroup padBottom(float f10) {
        this.padBottom = f10;
        return this;
    }

    public VerticalGroup padLeft(float f10) {
        this.padLeft = f10;
        return this;
    }

    public VerticalGroup padRight(float f10) {
        this.padRight = f10;
        return this;
    }

    public VerticalGroup padTop(float f10) {
        this.padTop = f10;
        return this;
    }

    public VerticalGroup reverse() {
        this.reverse = true;
        return this;
    }

    public VerticalGroup right() {
        this.align = (this.align | 16) & (-9);
        return this;
    }

    public void setRound(boolean z10) {
        this.round = z10;
    }

    public VerticalGroup space(float f10) {
        this.space = f10;
        return this;
    }

    public VerticalGroup top() {
        this.align = (this.align | 2) & (-5);
        return this;
    }

    public VerticalGroup wrap() {
        this.wrap = true;
        return this;
    }

    public VerticalGroup wrapSpace(float f10) {
        this.wrapSpace = f10;
        return this;
    }

    public VerticalGroup expand(boolean z10) {
        this.expand = z10;
        return this;
    }

    public VerticalGroup fill(float f10) {
        this.fill = f10;
        return this;
    }

    public VerticalGroup reverse(boolean z10) {
        this.reverse = z10;
        return this;
    }

    public VerticalGroup wrap(boolean z10) {
        this.wrap = z10;
        return this;
    }

    public VerticalGroup pad(float f10, float f11, float f12, float f13) {
        this.padTop = f10;
        this.padLeft = f11;
        this.padBottom = f12;
        this.padRight = f13;
        return this;
    }
}
