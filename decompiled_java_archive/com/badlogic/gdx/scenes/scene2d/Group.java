package com.badlogic.gdx.scenes.scene2d;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Affine2;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
import com.badlogic.gdx.utils.n0;
/* JADX INFO: loaded from: classes3.dex */
public class Group extends Actor implements Cullable {
    private static final Vector2 tmp = new Vector2();
    private Rectangle cullingArea;
    final n0<Actor> children = new n0<>(true, 4, new com.badlogic.gdx.utils.e() { // from class: com.badlogic.gdx.scenes.scene2d.e
        @Override // com.badlogic.gdx.utils.e
        public final Object get(int i10) {
            return Group.d(i10);
        }
    });
    private final Affine2 worldTransform = new Affine2();
    private final Matrix4 computedTransform = new Matrix4();
    private final Matrix4 oldTransform = new Matrix4();
    boolean transform = true;

    public static /* synthetic */ Actor[] d(int i10) {
        return new Actor[i10];
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        Actor[] actorArrI = this.children.I();
        int i10 = this.children.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            actorArrI[i11].act(f10);
        }
        this.children.J();
    }

    public void addActor(Actor actor) {
        Group group = actor.parent;
        if (group != null) {
            if (group == this) {
                return;
            } else {
                group.removeActor(actor, false);
            }
        }
        this.children.a(actor);
        actor.setParent(this);
        actor.setStage(getStage());
        childrenChanged();
    }

    public void addActorAfter(Actor actor, Actor actor2) {
        Group group = actor2.parent;
        if (group != null) {
            if (group == this) {
                return;
            } else {
                group.removeActor(actor2, false);
            }
        }
        int iL = this.children.l(actor, true);
        n0<Actor> n0Var = this.children;
        if (iL == n0Var.f33589b || iL == -1) {
            n0Var.a(actor2);
        } else {
            n0Var.n(iL + 1, actor2);
        }
        actor2.setParent(this);
        actor2.setStage(getStage());
        childrenChanged();
    }

    public void addActorAt(int i10, Actor actor) {
        Group group = actor.parent;
        if (group != null) {
            if (group == this) {
                return;
            } else {
                group.removeActor(actor, false);
            }
        }
        n0<Actor> n0Var = this.children;
        if (i10 >= n0Var.f33589b) {
            n0Var.a(actor);
        } else {
            n0Var.n(i10, actor);
        }
        actor.setParent(this);
        actor.setStage(getStage());
        childrenChanged();
    }

    public void addActorBefore(Actor actor, Actor actor2) {
        Group group = actor2.parent;
        if (group != null) {
            if (group == this) {
                return;
            } else {
                group.removeActor(actor2, false);
            }
        }
        this.children.n(this.children.l(actor, true), actor2);
        actor2.setParent(this);
        actor2.setStage(getStage());
        childrenChanged();
    }

    public void applyTransform(com.badlogic.gdx.graphics.g2d.a aVar, Matrix4 matrix4) {
        this.oldTransform.set(aVar.t());
        aVar.A(matrix4);
    }

    public void childrenChanged() {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void clear() {
        super.clear();
        clearChildren(true);
    }

    public void clearChildren() {
        clearChildren(true);
    }

    public Matrix4 computeTransform() {
        Affine2 affine2 = this.worldTransform;
        float f10 = this.originX;
        float f11 = this.originY;
        affine2.setToTrnRotScl(this.f33540x + f10, this.f33541y + f11, this.rotation, this.scaleX, this.scaleY);
        if (f10 != 0.0f || f11 != 0.0f) {
            affine2.translate(-f10, -f11);
        }
        Group group = this.parent;
        while (group != null && !group.transform) {
            group = group.parent;
        }
        if (group != null) {
            affine2.preMul(group.worldTransform);
        }
        this.computedTransform.set(affine2);
        return this.computedTransform;
    }

    public Group debugAll() {
        setDebug(true, true);
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        if (this.transform) {
            applyTransform(aVar, computeTransform());
        }
        drawChildren(aVar, f10);
        if (this.transform) {
            resetTransform(aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    public void drawChildren(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        Actor[] actorArr;
        float f11 = this.color.f32883a * f10;
        n0<Actor> n0Var = this.children;
        Actor[] actorArrI = n0Var.I();
        Rectangle rectangle = this.cullingArea;
        int i10 = 0;
        if (rectangle != null) {
            float f12 = rectangle.f33319x;
            float f13 = rectangle.width + f12;
            float f14 = rectangle.f33320y;
            float f15 = rectangle.height + f14;
            if (this.transform) {
                int i11 = n0Var.f33589b;
                while (i10 < i11) {
                    Actor actor = actorArrI[i10];
                    if (actor.isVisible()) {
                        float f16 = actor.f33540x;
                        float f17 = actor.f33541y;
                        if (f16 <= f13 && f17 <= f15 && f16 + actor.width >= f12 && f17 + actor.height >= f14) {
                            actor.draw(aVar, f11);
                        }
                    }
                    i10++;
                }
            } else {
                float f18 = this.f33540x;
                float f19 = this.f33541y;
                this.f33540x = 0.0f;
                this.f33541y = 0.0f;
                int i12 = n0Var.f33589b;
                while (i10 < i12) {
                    Actor actor2 = actorArrI[i10];
                    if (actor2.isVisible()) {
                        float f20 = actor2.f33540x;
                        float f21 = actor2.f33541y;
                        if (f20 > f13 || f21 > f15) {
                            actorArr = actorArrI;
                        } else {
                            actorArr = actorArrI;
                            if (actor2.width + f20 >= f12 && actor2.height + f21 >= f14) {
                                actor2.f33540x = f20 + f18;
                                actor2.f33541y = f21 + f19;
                                actor2.draw(aVar, f11);
                                actor2.f33540x = f20;
                                actor2.f33541y = f21;
                            }
                        }
                    } else {
                        actorArr = actorArrI;
                    }
                    i10++;
                    actorArrI = actorArr;
                }
                this.f33540x = f18;
                this.f33541y = f19;
            }
        } else if (this.transform) {
            int i13 = n0Var.f33589b;
            while (i10 < i13) {
                Actor actor3 = actorArrI[i10];
                if (actor3.isVisible()) {
                    actor3.draw(aVar, f11);
                }
                i10++;
            }
        } else {
            float f22 = this.f33540x;
            float f23 = this.f33541y;
            this.f33540x = 0.0f;
            this.f33541y = 0.0f;
            int i14 = n0Var.f33589b;
            while (i10 < i14) {
                Actor actor4 = actorArrI[i10];
                if (actor4.isVisible()) {
                    float f24 = actor4.f33540x;
                    float f25 = actor4.f33541y;
                    actor4.f33540x = f24 + f22;
                    actor4.f33541y = f25 + f23;
                    actor4.draw(aVar, f11);
                    actor4.f33540x = f24;
                    actor4.f33541y = f25;
                }
                i10++;
            }
            this.f33540x = f22;
            this.f33541y = f23;
        }
        n0Var.J();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapeRenderer) {
        drawDebugBounds(shapeRenderer);
        if (this.transform) {
            applyTransform(shapeRenderer, computeTransform());
        }
        drawDebugChildren(shapeRenderer);
        if (this.transform) {
            resetTransform(shapeRenderer);
        }
    }

    public void drawDebugChildren(ShapeRenderer shapeRenderer) {
        n0<Actor> n0Var = this.children;
        Actor[] actorArrI = n0Var.I();
        int i10 = 0;
        if (this.transform) {
            int i11 = n0Var.f33589b;
            while (i10 < i11) {
                Actor actor = actorArrI[i10];
                if (actor.isVisible() && (actor.getDebug() || (actor instanceof Group))) {
                    actor.drawDebug(shapeRenderer);
                }
                i10++;
            }
            shapeRenderer.flush();
        } else {
            float f10 = this.f33540x;
            float f11 = this.f33541y;
            this.f33540x = 0.0f;
            this.f33541y = 0.0f;
            int i12 = n0Var.f33589b;
            while (i10 < i12) {
                Actor actor2 = actorArrI[i10];
                if (actor2.isVisible() && (actor2.getDebug() || (actor2 instanceof Group))) {
                    float f12 = actor2.f33540x;
                    float f13 = actor2.f33541y;
                    actor2.f33540x = f12 + f10;
                    actor2.f33541y = f13 + f11;
                    actor2.drawDebug(shapeRenderer);
                    actor2.f33540x = f12;
                    actor2.f33541y = f13;
                }
                i10++;
            }
            this.f33540x = f10;
            this.f33541y = f11;
        }
        n0Var.J();
    }

    public <T extends Actor> T findActor(String str) {
        T t10;
        n0<Actor> n0Var = this.children;
        int i10 = n0Var.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (str.equals(n0Var.get(i11).getName())) {
                return (T) n0Var.get(i11);
            }
        }
        int i12 = n0Var.f33589b;
        for (int i13 = 0; i13 < i12; i13++) {
            Actor actor = n0Var.get(i13);
            if ((actor instanceof Group) && (t10 = (T) ((Group) actor).findActor(str)) != null) {
                return t10;
            }
        }
        return null;
    }

    public Actor getChild(int i10) {
        return this.children.get(i10);
    }

    public n0<Actor> getChildren() {
        return this.children;
    }

    public Rectangle getCullingArea() {
        return this.cullingArea;
    }

    public boolean hasChildren() {
        return this.children.f33589b > 0;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public Actor hit(float f10, float f11, boolean z10) {
        if ((z10 && getTouchable() == Touchable.disabled) || !isVisible()) {
            return null;
        }
        Vector2 vector2 = tmp;
        n0<Actor> n0Var = this.children;
        Actor[] actorArr = n0Var.f33588a;
        for (int i10 = n0Var.f33589b - 1; i10 >= 0; i10--) {
            Actor actor = actorArr[i10];
            actor.parentToLocalCoordinates(vector2.set(f10, f11));
            Actor actorHit = actor.hit(vector2.f33321x, vector2.f33322y, z10);
            if (actorHit != null) {
                return actorHit;
            }
        }
        return super.hit(f10, f11, z10);
    }

    public boolean isTransform() {
        return this.transform;
    }

    public Vector2 localToDescendantCoordinates(Actor actor, Vector2 vector2) {
        Group group = actor.parent;
        if (group != null) {
            if (group != this) {
                localToDescendantCoordinates(group, vector2);
            }
            actor.parentToLocalCoordinates(vector2);
            return vector2;
        }
        throw new IllegalArgumentException("Actor is not a descendant: " + actor);
    }

    public boolean removeActor(Actor actor) {
        return removeActor(actor, true);
    }

    public Actor removeActorAt(int i10, boolean z10) {
        Actor actorT = this.children.t(i10);
        Stage stage = getStage();
        if (stage != null) {
            if (z10) {
                stage.unfocus(actorT);
            }
            stage.actorRemoved(actorT);
        }
        actorT.setParent(null);
        actorT.setStage(null);
        childrenChanged();
        return actorT;
    }

    public void resetTransform(com.badlogic.gdx.graphics.g2d.a aVar) {
        aVar.A(this.oldTransform);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Cullable
    public void setCullingArea(Rectangle rectangle) {
        this.cullingArea = rectangle;
    }

    public void setDebug(boolean z10, boolean z11) {
        setDebug(z10);
        if (z11) {
            com.badlogic.gdx.utils.b.C0105b<Actor> it = this.children.iterator();
            while (it.hasNext()) {
                Actor next = it.next();
                if (next instanceof Group) {
                    ((Group) next).setDebug(z10, z11);
                } else {
                    next.setDebug(z10);
                }
            }
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void setStage(Stage stage) {
        super.setStage(stage);
        n0<Actor> n0Var = this.children;
        Actor[] actorArr = n0Var.f33588a;
        int i10 = n0Var.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            actorArr[i11].setStage(stage);
        }
    }

    public void setTransform(boolean z10) {
        this.transform = z10;
    }

    public boolean swapActor(int i10, int i11) {
        n0<Actor> n0Var = this.children;
        int i12 = n0Var.f33589b;
        if (i10 < 0 || i10 >= i12 || i11 < 0 || i11 >= i12) {
            return false;
        }
        n0Var.D(i10, i11);
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        toString(sb, 1);
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public void clearChildren(boolean z10) {
        Stage stage;
        Actor[] actorArrI = this.children.I();
        int i10 = this.children.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            Actor actor = actorArrI[i11];
            if (z10 && (stage = getStage()) != null) {
                stage.unfocus(actor);
            }
            actor.setStage(null);
            actor.setParent(null);
        }
        this.children.J();
        this.children.clear();
        childrenChanged();
    }

    public boolean removeActor(Actor actor, boolean z10) {
        int iL = this.children.l(actor, true);
        if (iL == -1) {
            return false;
        }
        removeActorAt(iL, z10);
        return true;
    }

    public void resetTransform(ShapeRenderer shapeRenderer) {
        shapeRenderer.A(this.oldTransform);
    }

    public void applyTransform(ShapeRenderer shapeRenderer, Matrix4 matrix4) {
        this.oldTransform.set(shapeRenderer.t());
        shapeRenderer.A(matrix4);
        shapeRenderer.flush();
    }

    public void clear(boolean z10) {
        super.clear();
        clearChildren(z10);
    }

    public boolean swapActor(Actor actor, Actor actor2) {
        int iL = this.children.l(actor, true);
        int iL2 = this.children.l(actor2, true);
        if (iL == -1 || iL2 == -1) {
            return false;
        }
        this.children.D(iL, iL2);
        return true;
    }

    public void toString(StringBuilder sb, int i10) {
        sb.append(super.toString());
        sb.append('\n');
        Actor[] actorArrI = this.children.I();
        int i11 = this.children.f33589b;
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                sb.append("|  ");
            }
            Actor actor = actorArrI[i12];
            if (actor instanceof Group) {
                ((Group) actor).toString(sb, i10 + 1);
            } else {
                sb.append(actor);
                sb.append('\n');
            }
        }
        this.children.J();
    }
}
