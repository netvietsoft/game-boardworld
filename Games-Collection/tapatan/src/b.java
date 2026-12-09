package com.mygdx.screen.tapatan;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class b extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC1495b f62277e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62278a;

        public a(int i10) {
            this.f62278a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.hide();
            b.this.f62277e.a(this.f62278a);
        }
    }

    /* JADX INFO: renamed from: com.mygdx.screen.tapatan.b$b, reason: collision with other inner class name */
    public interface InterfaceC1495b {
        void a(int i10);
    }

    public b(float f10, float f11, InterfaceC1495b interfaceC1495b) {
        super(f10, f11, f10, f11);
        this.f62277e = interfaceC1495b;
        float f12 = f11 / 2.0f;
        J(f10, f12 + 300.0f, "TRIANGLE", "btn_green1", 0);
        J(f10, f12, "SQUARE", "btn_green1", 1);
        J(f10, f12 - 300.0f, "CIRCLE", "btn_oran1", 2);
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
    private void J(float f10, float f11, String str, String str2, int i10) {
        n nVarP = d.i().p("menu/atlas0/ui/btn/" + str2 + ".png");
        o7.a aVar = new o7.a(nVarP, (float) nVarP.c(), (float) nVarP.b(), new a(i10));
        Label label = new Label(str, new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        label.setFontScale(1.2f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        aVar.setPosition(f10 / 2.0f, f11, 1);
        this.f68777a.addActor(aVar);
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
    }
}
