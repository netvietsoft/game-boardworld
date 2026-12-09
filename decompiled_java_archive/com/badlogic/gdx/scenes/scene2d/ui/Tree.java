package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Tree.Node;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.Layout;
import com.badlogic.gdx.scenes.scene2d.utils.Selection;
import com.badlogic.gdx.scenes.scene2d.utils.UIUtils;
import d3.g;

/* JADX INFO: loaded from: classes3.dex */
public class Tree<N extends Node, V> extends WidgetGroup implements Styleable<TreeStyle> {
    private static final Vector2 tmp = new Vector2();
    private ClickListener clickListener;
    private N foundNode;
    float iconSpacingLeft;
    float iconSpacingRight;
    float indentSpacing;
    private N overNode;
    float paddingLeft;
    float paddingRight;
    private float prefHeight;
    private float prefWidth;
    N rangeStart;
    final com.badlogic.gdx.utils.b<N> rootNodes;
    final Selection<N> selection;
    private boolean sizeInvalid;
    TreeStyle style;
    float ySpacing;

    public static class TreeStyle {
        public Drawable background;
        public Drawable minus;
        public Drawable minusOver;
        public Drawable over;
        public Drawable plus;
        public Drawable plusOver;
        public Drawable selection;

        public TreeStyle() {
        }

        public TreeStyle(Drawable drawable, Drawable drawable2, Drawable drawable3) {
            this.plus = drawable;
            this.minus = drawable2;
            this.selection = drawable3;
        }

        public TreeStyle(TreeStyle treeStyle) {
            this.plus = treeStyle.plus;
            this.minus = treeStyle.minus;
            this.plusOver = treeStyle.plusOver;
            this.minusOver = treeStyle.minusOver;
            this.over = treeStyle.over;
            this.selection = treeStyle.selection;
            this.background = treeStyle.background;
        }
    }

    public class a extends Selection<N> {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.Selection
        public void changed() {
            int size = size();
            if (size == 0) {
                Tree.this.rangeStart = null;
            } else {
                if (size != 1) {
                    return;
                }
                Tree.this.rangeStart = (N) first();
            }
        }
    }

    public class b extends ClickListener {
        public b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            N n10 = (N) Tree.this.getNodeAt(f11);
            if (n10 != null && n10 == Tree.this.getNodeAt(getTouchDownY())) {
                if (Tree.this.selection.getMultiple() && Tree.this.selection.notEmpty() && UIUtils.shift()) {
                    Tree tree = Tree.this;
                    if (tree.rangeStart == null) {
                        tree.rangeStart = n10;
                    }
                    N n11 = tree.rangeStart;
                    if (!UIUtils.ctrl()) {
                        Tree.this.selection.clear();
                    }
                    float y10 = n11.actor.getY();
                    float y11 = n10.actor.getY();
                    if (y10 > y11) {
                        Tree tree2 = Tree.this;
                        tree2.selectNodes(tree2.rootNodes, y11, y10);
                    } else {
                        Tree tree3 = Tree.this;
                        tree3.selectNodes(tree3.rootNodes, y10, y11);
                        Tree.this.selection.items().u().x();
                    }
                    Tree.this.selection.fireChangeEvent();
                    Tree.this.rangeStart = n11;
                    return;
                }
                if (n10.children.f33589b > 0 && (!Tree.this.selection.getMultiple() || !UIUtils.ctrl())) {
                    float x10 = n10.actor.getX();
                    Drawable drawable = n10.icon;
                    if (drawable != null) {
                        x10 -= Tree.this.iconSpacingRight + drawable.getMinWidth();
                    }
                    if (f10 < x10) {
                        n10.setExpanded(!n10.expanded);
                        return;
                    }
                }
                if (n10.isSelectable()) {
                    Tree.this.selection.choose(n10);
                    if (Tree.this.selection.isEmpty()) {
                        return;
                    }
                    Tree.this.rangeStart = n10;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void enter(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
            super.enter(inputEvent, f10, f11, i10, actor);
            Tree tree = Tree.this;
            tree.setOverNode(tree.getNodeAt(f11));
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void exit(InputEvent inputEvent, float f10, float f11, int i10, Actor actor) {
            super.exit(inputEvent, f10, f11, i10, actor);
            if (actor == null || !actor.isDescendantOf(Tree.this)) {
                Tree.this.setOverNode(null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean mouseMoved(InputEvent inputEvent, float f10, float f11) {
            Tree tree = Tree.this;
            tree.setOverNode(tree.getNodeAt(f11));
            return false;
        }
    }

    public Tree(Skin skin) {
        this((TreeStyle) skin.get(TreeStyle.class));
    }

    private void computeSize() {
        this.sizeInvalid = false;
        float fPlusMinusWidth = plusMinusWidth();
        this.prefWidth = fPlusMinusWidth;
        this.prefHeight = 0.0f;
        computeSize(this.rootNodes, 0.0f, fPlusMinusWidth);
        this.prefWidth += this.paddingLeft + this.paddingRight;
    }

    private void initialize() {
        b bVar = new b();
        this.clickListener = bVar;
        addListener(bVar);
    }

    private float plusMinusWidth() {
        float fMax = Math.max(this.style.plus.getMinWidth(), this.style.minus.getMinWidth());
        Drawable drawable = this.style.plusOver;
        if (drawable != null) {
            fMax = Math.max(fMax, drawable.getMinWidth());
        }
        Drawable drawable2 = this.style.minusOver;
        return drawable2 != null ? Math.max(fMax, drawable2.getMinWidth()) : fMax;
    }

    public void add(N n10) {
        insert(this.rootNodes.f33589b, n10);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public void clearChildren(boolean z10) {
        super.clearChildren(z10);
        setOverNode(null);
        this.rootNodes.clear();
        this.selection.clear();
    }

    public void collapseAll() {
        collapseAll(this.rootNodes);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        drawBackground(aVar, f10);
        Color color = getColor();
        float f11 = color.f32883a * f10;
        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, f11);
        drawIcons(aVar, color.f32886r, color.f32885g, color.f32884b, f11, null, this.rootNodes, this.paddingLeft, plusMinusWidth());
        super.draw(aVar, f10);
    }

    public void drawBackground(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        if (this.style.background != null) {
            Color color = getColor();
            aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
            this.style.background.draw(aVar, getX(), getY(), getWidth(), getHeight());
        }
    }

    public void drawExpandIcon(N n10, Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11) {
        drawable.draw(aVar, f10, f11, drawable.getMinWidth(), drawable.getMinHeight());
    }

    public void drawIcon(N n10, Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11) {
        drawable.draw(aVar, f10, f11, drawable.getMinWidth(), drawable.getMinHeight());
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:40:0x0117  */
    /* JADX WARN: Code duplicated, block: B:46:0x013a  */
    public float drawIcons(com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12, float f13, N n10, com.badlogic.gdx.utils.b<N> bVar, float f14, float f15) {
        float f16;
        float f17;
        int i10;
        int i11;
        Actor actor;
        float f18;
        Drawable drawable;
        float f19;
        Drawable drawable2;
        float f20;
        float f21;
        Tree<N, V> tree = this;
        Rectangle cullingArea = tree.getCullingArea();
        float f22 = 0.0f;
        if (cullingArea != null) {
            float f23 = cullingArea.f33320y;
            f16 = f23;
            f17 = cullingArea.height + f23;
        } else {
            f16 = 0.0f;
            f17 = 0.0f;
        }
        TreeStyle treeStyle = tree.style;
        float x10 = tree.getX();
        float y10 = tree.getY();
        float f24 = x10 + f14;
        float f25 = f24 + f15 + tree.iconSpacingLeft;
        int i12 = bVar.f33589b;
        int i13 = 0;
        while (i13 < i12) {
            N n11 = bVar.get(i13);
            Actor actor2 = n11.actor;
            float y11 = actor2.getY();
            float f26 = n11.height;
            if (cullingArea == null || (y11 + f26 >= f16 && y11 <= f17)) {
                if (tree.selection.contains(n11)) {
                    int i14 = i12;
                    Drawable drawable3 = treeStyle.selection;
                    if (drawable3 != null) {
                        actor = actor2;
                        f18 = f26;
                        i11 = i13;
                        i10 = i14;
                        n11 = n11;
                        tree.drawSelection(n11, drawable3, aVar, x10, (y10 + y11) - (tree.ySpacing / 2.0f), tree.getWidth(), f26 + tree.ySpacing);
                    } else {
                        i10 = i14;
                    }
                    f19 = x10;
                    drawable2 = n11.icon;
                    if (drawable2 != null) {
                        float fRound = y10 + y11 + Math.round((f18 - drawable2.getMinHeight()) / 2.0f);
                        Color color = actor.getColor();
                        aVar.setColor(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f13);
                        tree = this;
                        float f27 = f25;
                        tree.drawIcon(n11, n11.icon, aVar, f27, fRound);
                        f20 = f27;
                        aVar.setColor(f10, f11, f12, f13);
                    } else {
                        tree = this;
                        f20 = f25;
                    }
                    if (n11.children.f33589b > 0) {
                        Drawable expandIcon = tree.getExpandIcon(n11, f20);
                        float f28 = f24;
                        tree.drawExpandIcon(n11, expandIcon, aVar, f28, y10 + y11 + Math.round((f18 - expandIcon.getMinHeight()) / 2.0f));
                        f21 = f28;
                    } else {
                        f21 = f24;
                    }
                } else {
                    i10 = i12;
                }
                i11 = i13;
                actor = actor2;
                f18 = f26;
                if (n11 == tree.overNode && (drawable = treeStyle.over) != null) {
                    tree.drawOver(n11, drawable, aVar, x10, (y10 + y11) - (tree.ySpacing / 2.0f), tree.getWidth(), f18 + tree.ySpacing);
                }
                f19 = x10;
                drawable2 = n11.icon;
                if (drawable2 != null) {
                    float fRound2 = y10 + y11 + Math.round((f18 - drawable2.getMinHeight()) / 2.0f);
                    Color color2 = actor.getColor();
                    aVar.setColor(color2.f32886r, color2.f32885g, color2.f32884b, color2.f32883a * f13);
                    tree = this;
                    float f29 = f25;
                    tree.drawIcon(n11, n11.icon, aVar, f29, fRound2);
                    f20 = f29;
                    aVar.setColor(f10, f11, f12, f13);
                } else {
                    tree = this;
                    f20 = f25;
                }
                if (n11.children.f33589b > 0) {
                    Drawable expandIcon2 = tree.getExpandIcon(n11, f20);
                    float f210 = f24;
                    tree.drawExpandIcon(n11, expandIcon2, aVar, f210, y10 + y11 + Math.round((f18 - expandIcon2.getMinHeight()) / 2.0f));
                    f21 = f210;
                } else {
                    f21 = f24;
                }
            } else {
                if (y11 < f16) {
                    return y11;
                }
                i10 = i12;
                i11 = i13;
                f19 = x10;
                f21 = f24;
                f20 = f25;
            }
            if (n11.expanded) {
                com.badlogic.gdx.utils.b<N> bVar2 = n11.children;
                if (bVar2.f33589b > 0) {
                    tree.drawIcons(aVar, f10, f11, f12, f13, n11, bVar2, f14 + tree.indentSpacing, f15);
                }
            }
            i13 = i11 + 1;
            tree = this;
            f22 = y11;
            f24 = f21;
            i12 = i10;
            f25 = f20;
            x10 = f19;
        }
        return f22;
    }

    public void drawOver(N n10, Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12, float f13) {
        drawable.draw(aVar, f10, f11, f12, f13);
    }

    public void drawSelection(N n10, Drawable drawable, com.badlogic.gdx.graphics.g2d.a aVar, float f10, float f11, float f12, float f13) {
        drawable.draw(aVar, f10, f11, f12, f13);
    }

    public void expandAll() {
        expandAll(this.rootNodes);
    }

    public void findExpandedValues(com.badlogic.gdx.utils.b<V> bVar) {
        findExpandedValues(this.rootNodes, bVar);
    }

    public N findNode(V v10) {
        if (v10 != null) {
            return (N) findNode(this.rootNodes, v10);
        }
        throw new IllegalArgumentException("value cannot be null.");
    }

    public ClickListener getClickListener() {
        return this.clickListener;
    }

    public Drawable getExpandIcon(N n10, float f10) {
        if (n10 == this.overNode && g.f64387a.getType() == Application.ApplicationType.Desktop && (!this.selection.getMultiple() || (!UIUtils.ctrl() && !UIUtils.shift()))) {
            float x10 = screenToLocalCoordinates(tmp.set(g.f64390d.g(), 0.0f)).f33321x + getX();
            if (x10 >= 0.0f && x10 < f10) {
                Drawable drawable = n10.expanded ? this.style.minusOver : this.style.plusOver;
                if (drawable != null) {
                    return drawable;
                }
            }
        }
        return n10.expanded ? this.style.minus : this.style.plus;
    }

    public float getIndentSpacing() {
        return this.indentSpacing;
    }

    public N getNodeAt(float f10) {
        this.foundNode = null;
        getNodeAt(this.rootNodes, f10, getHeight());
        try {
            return this.foundNode;
        } finally {
            this.foundNode = null;
        }
    }

    @Deprecated
    public com.badlogic.gdx.utils.b<N> getNodes() {
        return this.rootNodes;
    }

    public N getOverNode() {
        return this.overNode;
    }

    public V getOverValue() {
        N n10 = this.overNode;
        if (n10 == null) {
            return null;
        }
        return (V) n10.getValue();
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
        if (this.sizeInvalid) {
            computeSize();
        }
        return this.prefWidth;
    }

    public com.badlogic.gdx.utils.b<N> getRootNodes() {
        return this.rootNodes;
    }

    public N getSelectedNode() {
        return this.selection.first();
    }

    public V getSelectedValue() {
        N nFirst = this.selection.first();
        if (nFirst == null) {
            return null;
        }
        return (V) nFirst.getValue();
    }

    public Selection<N> getSelection() {
        return this.selection;
    }

    public float getYSpacing() {
        return this.ySpacing;
    }

    public void insert(int i10, N n10) {
        int iCountActors;
        N n11 = n10.parent;
        if (n11 != null) {
            n11.remove(n10);
            n10.parent = null;
        } else {
            int iL = this.rootNodes.l(n10, true);
            if (iL != -1) {
                if (iL == i10) {
                    return;
                }
                if (iL < i10) {
                    i10--;
                }
                this.rootNodes.t(iL);
                int zIndex = n10.actor.getZIndex();
                if (zIndex != -1) {
                    n10.removeFromTree(this, zIndex);
                }
            }
        }
        this.rootNodes.n(i10, n10);
        if (i10 == 0) {
            iCountActors = 0;
        } else {
            com.badlogic.gdx.utils.b<N> bVar = this.rootNodes;
            if (i10 < bVar.f33589b - 1) {
                iCountActors = bVar.get(i10 + 1).actor.getZIndex();
            } else {
                N n12 = bVar.get(i10 - 1);
                iCountActors = n12.countActors() + n12.actor.getZIndex();
            }
        }
        n10.addToTree(this, iCountActors);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void invalidate() {
        super.invalidate();
        this.sizeInvalid = true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public void layout() {
        if (this.sizeInvalid) {
            computeSize();
        }
        layout(this.rootNodes, this.paddingLeft, getHeight() - (this.ySpacing / 2.0f), plusMinusWidth());
    }

    public void remove(N n10) {
        int zIndex;
        N n11 = n10.parent;
        if (n11 != null) {
            n11.remove(n10);
        } else if (this.rootNodes.v(n10, true) && (zIndex = n10.actor.getZIndex()) != -1) {
            n10.removeFromTree(this, zIndex);
        }
    }

    public void restoreExpandedValues(com.badlogic.gdx.utils.b<V> bVar) {
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            Node nodeFindNode = findNode(bVar.get(i11));
            if (nodeFindNode != null) {
                nodeFindNode.setExpanded(true);
                nodeFindNode.expandTo();
            }
        }
    }

    public void selectNodes(com.badlogic.gdx.utils.b<N> bVar, float f10, float f11) {
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            N n10 = bVar.get(i11);
            if (n10.actor.getY() < f10) {
                return;
            }
            if (n10.isSelectable()) {
                if (n10.actor.getY() <= f11) {
                    this.selection.add(n10);
                }
                if (n10.expanded) {
                    selectNodes(n10.children, f10, f11);
                }
            }
        }
    }

    public void setIconSpacing(float f10, float f11) {
        this.iconSpacingLeft = f10;
        this.iconSpacingRight = f11;
    }

    public void setIndentSpacing(float f10) {
        this.indentSpacing = f10;
    }

    public void setOverNode(N n10) {
        this.overNode = n10;
    }

    public void setPadding(float f10) {
        this.paddingLeft = f10;
        this.paddingRight = f10;
    }

    public void setYSpacing(float f10) {
        this.ySpacing = f10;
    }

    public void updateRootNodes() {
        int i10 = this.rootNodes.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            N n10 = this.rootNodes.get(i11);
            int zIndex = n10.actor.getZIndex();
            if (zIndex != -1) {
                n10.removeFromTree(this, zIndex);
            }
        }
        int i12 = this.rootNodes.f33589b;
        int iAddToTree = 0;
        for (int i13 = 0; i13 < i12; i13++) {
            iAddToTree += this.rootNodes.get(i13).addToTree(this, iAddToTree);
        }
    }

    public Tree(Skin skin, String str) {
        this((TreeStyle) skin.get(str, TreeStyle.class));
    }

    public static void collapseAll(com.badlogic.gdx.utils.b<? extends Node> bVar) {
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            Node node = bVar.get(i11);
            node.setExpanded(false);
            collapseAll(node.children);
        }
    }

    public static void expandAll(com.badlogic.gdx.utils.b<? extends Node> bVar) {
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            bVar.get(i11).expandAll();
        }
    }

    public static boolean findExpandedValues(com.badlogic.gdx.utils.b<? extends Node> bVar, com.badlogic.gdx.utils.b bVar2) {
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            Node node = bVar.get(i11);
            if (node.expanded && !findExpandedValues(node.children, bVar2)) {
                bVar2.a(node.value);
            }
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public TreeStyle getStyle() {
        return this.style;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.Styleable
    public void setStyle(TreeStyle treeStyle) {
        this.style = treeStyle;
        if (this.indentSpacing == 0.0f) {
            this.indentSpacing = plusMinusWidth();
        }
    }

    public Tree(TreeStyle treeStyle) {
        this.rootNodes = new com.badlogic.gdx.utils.b<>();
        this.ySpacing = 4.0f;
        this.iconSpacingLeft = 2.0f;
        this.iconSpacingRight = 2.0f;
        this.sizeInvalid = true;
        a aVar = new a();
        this.selection = aVar;
        aVar.setActor(this);
        aVar.setMultiple(true);
        setStyle(treeStyle);
        initialize();
    }

    public static Node findNode(com.badlogic.gdx.utils.b<? extends Node> bVar, Object obj) {
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            Node node = bVar.get(i11);
            if (obj.equals(node.value)) {
                return node;
            }
        }
        int i12 = bVar.f33589b;
        for (int i13 = 0; i13 < i12; i13++) {
            Node nodeFindNode = findNode(bVar.get(i13).children, obj);
            if (nodeFindNode != null) {
                return nodeFindNode;
            }
        }
        return null;
    }

    private float layout(com.badlogic.gdx.utils.b<N> bVar, float f10, float f11, float f12) {
        float f13 = this.ySpacing;
        float f14 = this.iconSpacingLeft;
        float f15 = this.iconSpacingRight + f14;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            N n10 = bVar.get(i11);
            float f16 = f10 + f12;
            Drawable drawable = n10.icon;
            float minWidth = drawable != null ? f16 + drawable.getMinWidth() + f15 : f16 + f14;
            A a10 = n10.actor;
            if (a10 instanceof Layout) {
                ((Layout) a10).pack();
            }
            float height = f11 - n10.getHeight();
            n10.actor.setPosition(minWidth, height);
            f11 = height - f13;
            if (n10.expanded) {
                f11 = layout(n10.children, this.indentSpacing + f10, f11, f12);
            }
        }
        return f11;
    }

    public void setPadding(float f10, float f11) {
        this.paddingLeft = f10;
        this.paddingRight = f11;
    }

    public static abstract class Node<N extends Node, V, A extends Actor> {
        A actor;
        boolean expanded;
        float height;
        Drawable icon;
        N parent;
        V value;
        final com.badlogic.gdx.utils.b<N> children = new com.badlogic.gdx.utils.b<>(0);
        boolean selectable = true;

        public Node(A a10) {
            if (a10 == null) {
                throw new IllegalArgumentException("actor cannot be null.");
            }
            this.actor = a10;
        }

        public void add(N n10) {
            insert(this.children.f33589b, n10);
        }

        public void addAll(com.badlogic.gdx.utils.b<N> bVar) {
            int i10 = bVar.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                insert(this.children.f33589b, bVar.get(i11));
            }
        }

        public int addToTree(Tree<N, V> tree, int i10) {
            tree.addActorAt(i10, this.actor);
            if (!this.expanded) {
                return 1;
            }
            int iAddToTree = i10 + 1;
            com.badlogic.gdx.utils.b<N> bVar = this.children;
            N[] nArr = bVar.f33588a;
            int i11 = bVar.f33589b;
            for (int i12 = 0; i12 < i11; i12++) {
                iAddToTree += nArr[i12].addToTree(tree, iAddToTree);
            }
            return iAddToTree - i10;
        }

        public void clearChildren() {
            Tree<N, V> tree;
            if (this.expanded && (tree = getTree()) != null) {
                int zIndex = this.actor.getZIndex() + 1;
                com.badlogic.gdx.utils.b<N> bVar = this.children;
                N[] nArr = bVar.f33588a;
                int i10 = bVar.f33589b;
                for (int i11 = 0; i11 < i10; i11++) {
                    nArr[i11].removeFromTree(tree, zIndex);
                }
            }
            this.children.clear();
        }

        public void collapseAll() {
            setExpanded(false);
            Tree.collapseAll(this.children);
        }

        public int countActors() {
            int iCountActors = 1;
            if (!this.expanded) {
                return 1;
            }
            com.badlogic.gdx.utils.b<N> bVar = this.children;
            N[] nArr = bVar.f33588a;
            int i10 = bVar.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                iCountActors += nArr[i11].countActors();
            }
            return iCountActors;
        }

        public void expandAll() {
            setExpanded(true);
            com.badlogic.gdx.utils.b<N> bVar = this.children;
            if (bVar.f33589b > 0) {
                Tree.expandAll(bVar);
            }
        }

        public void expandTo() {
            for (N n10 = this.parent; n10 != null; n10 = n10.parent) {
                n10.setExpanded(true);
            }
        }

        public void findExpandedValues(com.badlogic.gdx.utils.b<V> bVar) {
            if (!this.expanded || Tree.findExpandedValues(this.children, bVar)) {
                return;
            }
            bVar.a(this.value);
        }

        public N findNode(V v10) {
            if (v10 != null) {
                return v10.equals(this.value) ? this : (N) Tree.findNode(this.children, v10);
            }
            throw new IllegalArgumentException("value cannot be null.");
        }

        public A getActor() {
            return this.actor;
        }

        public com.badlogic.gdx.utils.b<N> getChildren() {
            return this.children;
        }

        public float getHeight() {
            return this.height;
        }

        public Drawable getIcon() {
            return this.icon;
        }

        public int getLevel() {
            int i10 = 0;
            Node<N, V, A> parent = this;
            do {
                i10++;
                parent = parent.getParent();
            } while (parent != null);
            return i10;
        }

        public N getParent() {
            return this.parent;
        }

        public Tree<N, V> getTree() {
            Group parent = this.actor.getParent();
            if (parent instanceof Tree) {
                return (Tree) parent;
            }
            return null;
        }

        public V getValue() {
            return this.value;
        }

        public boolean hasChildren() {
            return this.children.f33589b > 0;
        }

        public void insert(int i10, N n10) {
            Tree<N, V> tree;
            int iCountActors;
            n10.parent = this;
            this.children.n(i10, n10);
            if (this.expanded && (tree = getTree()) != null) {
                if (i10 == 0) {
                    iCountActors = this.actor.getZIndex() + 1;
                } else {
                    com.badlogic.gdx.utils.b<N> bVar = this.children;
                    if (i10 < bVar.f33589b - 1) {
                        iCountActors = bVar.get(i10 + 1).actor.getZIndex();
                    } else {
                        N n11 = bVar.get(i10 - 1);
                        iCountActors = n11.countActors() + n11.actor.getZIndex();
                    }
                }
                n10.addToTree(tree, iCountActors);
            }
        }

        public boolean isAscendantOf(N n10) {
            if (n10 == null) {
                throw new IllegalArgumentException("node cannot be null.");
            }
            while (n10 != this) {
                n10 = n10.parent;
                if (n10 == null) {
                    return false;
                }
            }
            return true;
        }

        public boolean isDescendantOf(N n10) {
            if (n10 == null) {
                throw new IllegalArgumentException("node cannot be null.");
            }
            N n11 = this;
            while (n11 != n10) {
                n11 = n11.parent;
                if (n11 == null) {
                    return false;
                }
            }
            return true;
        }

        public boolean isExpanded() {
            return this.expanded;
        }

        public boolean isSelectable() {
            return this.selectable;
        }

        public void remove() {
            Tree<N, V> tree = getTree();
            if (tree != null) {
                tree.remove(this);
                return;
            }
            N n10 = this.parent;
            if (n10 != null) {
                n10.remove(this);
            }
        }

        public void removeFromTree(Tree<N, V> tree, int i10) {
            tree.removeActorAt(i10, true);
            if (this.expanded) {
                com.badlogic.gdx.utils.b<N> bVar = this.children;
                N[] nArr = bVar.f33588a;
                int i11 = bVar.f33589b;
                for (int i12 = 0; i12 < i11; i12++) {
                    nArr[i12].removeFromTree(tree, i10);
                }
            }
        }

        public void restoreExpandedValues(com.badlogic.gdx.utils.b<V> bVar) {
            int i10 = bVar.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                Node nodeFindNode = findNode(bVar.get(i11));
                if (nodeFindNode != null) {
                    nodeFindNode.setExpanded(true);
                    nodeFindNode.expandTo();
                }
            }
        }

        public void setActor(A a10) {
            Tree<N, V> tree;
            if (this.actor != null && (tree = getTree()) != null) {
                int zIndex = this.actor.getZIndex();
                tree.removeActorAt(zIndex, true);
                tree.addActorAt(zIndex, a10);
            }
            this.actor = a10;
        }

        public void setExpanded(boolean z10) {
            Tree<N, V> tree;
            if (z10 == this.expanded) {
                return;
            }
            this.expanded = z10;
            if (this.children.f33589b == 0 || (tree = getTree()) == null) {
                return;
            }
            N[] nArr = this.children.f33588a;
            int zIndex = this.actor.getZIndex() + 1;
            int i10 = 0;
            if (z10) {
                int i11 = this.children.f33589b;
                while (i10 < i11) {
                    zIndex += nArr[i10].addToTree(tree, zIndex);
                    i10++;
                }
                return;
            }
            int i12 = this.children.f33589b;
            while (i10 < i12) {
                nArr[i10].removeFromTree(tree, zIndex);
                i10++;
            }
        }

        public void setIcon(Drawable drawable) {
            this.icon = drawable;
        }

        public void setSelectable(boolean z10) {
            this.selectable = z10;
        }

        public void setValue(V v10) {
            this.value = v10;
        }

        public void updateChildren() {
            Tree<N, V> tree;
            if (this.expanded && (tree = getTree()) != null) {
                com.badlogic.gdx.utils.b<N> bVar = this.children;
                N[] nArr = bVar.f33588a;
                int i10 = bVar.f33589b;
                int zIndex = this.actor.getZIndex() + 1;
                for (int i11 = 0; i11 < i10; i11++) {
                    nArr[i11].removeFromTree(tree, zIndex);
                }
                for (int i12 = 0; i12 < i10; i12++) {
                    zIndex += nArr[i12].addToTree(tree, zIndex);
                }
            }
        }

        public void remove(N n10) {
            Tree<N, V> tree;
            if (this.children.v(n10, true) && this.expanded && (tree = getTree()) != null) {
                n10.removeFromTree(tree, n10.actor.getZIndex());
            }
        }

        public Node() {
        }
    }

    private void computeSize(com.badlogic.gdx.utils.b<N> bVar, float f10, float f11) {
        float width;
        float f12 = this.ySpacing;
        float f13 = this.iconSpacingLeft + this.iconSpacingRight;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            N n10 = bVar.get(i11);
            float f14 = f10 + f11;
            A a10 = n10.actor;
            if (a10 instanceof Layout) {
                Layout layout = (Layout) a10;
                width = f14 + layout.getPrefWidth();
                n10.height = layout.getPrefHeight();
            } else {
                width = f14 + a10.getWidth();
                n10.height = a10.getHeight();
            }
            Drawable drawable = n10.icon;
            if (drawable != null) {
                width += drawable.getMinWidth() + f13;
                n10.height = Math.max(n10.height, n10.icon.getMinHeight());
            }
            this.prefWidth = Math.max(this.prefWidth, width);
            this.prefHeight += n10.height + f12;
            if (n10.expanded) {
                computeSize(n10.children, this.indentSpacing + f10, f11);
            }
        }
    }

    private float getNodeAt(com.badlogic.gdx.utils.b<N> bVar, float f10, float f11) {
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            N n10 = bVar.get(i11);
            float f12 = n10.height;
            float height = f11 - (n10.getHeight() - f12);
            float f13 = this.ySpacing;
            if (f10 >= (height - f12) - f13 && f10 < height) {
                this.foundNode = n10;
                return -1.0f;
            }
            f11 = height - (f12 + f13);
            if (n10.expanded) {
                f11 = getNodeAt(n10.children, f10, f11);
                if (f11 == -1.0f) {
                    return -1.0f;
                }
            }
        }
        return f11;
    }
}
