package com.mygdx.screen.oldmaid;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import o7.g;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f61735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f61736f;

    /* JADX INFO: renamed from: com.mygdx.screen.oldmaid.a$a, reason: collision with other inner class name */
    public class C1486a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61737a;

        public C1486a(Image image) {
            this.f61737a = image;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            a aVar = a.this;
            aVar.f61736f = !aVar.f61736f;
            this.f61737a.setVisible(a.this.f61736f);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f61739a;

        public b(c cVar) {
            this.f61739a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            this.f61739a.a(a.this.f61735e.f68800k, a.this.f61736f);
        }
    }

    public interface c {
        void a(int i10, boolean z10);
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
    public a(float f10, float f11, c cVar) {
        super(f10, f11, f10, f11);
        this.f61736f = true;
        g gVar = new g("player", 2, 4, 4, 0.0f);
        this.f61735e = gVar;
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        gVar.H(f12, 200.0f + f13);
        this.f68777a.addActor(gVar);
        Group group = new Group();
        group.setSize(550.0f, 100.0f);
        group.setPosition(f12, f13, 4);
        Image image = new Image(d.i().p("menu/atlas0/ui_croc_number.png"));
        image.setPosition(0.0f, 50.0f, 8);
        group.addActor(image);
        Image image2 = new Image(d.i().p("menu/atlas0/ui/ui_check.png"));
        image2.setPosition(image.getX() + 7.0f, image.getY() + 25.0f);
        group.addActor(image2);
        Label label = new Label(f9.c.b("same_color"), new Label.LabelStyle(d.i().h("font"), Color.WHITE));
        label.setFontScale(1.2f);
        label.pack();
        if (label.getPrefWidth() > 400.0f) {
            label.setFontScale(480.00003f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(150.0f, 50.0f, 8);
        group.addActor(label);
        group.addListener(new C1486a(image2));
        this.f68777a.addActor(group);
        n nVarP = d.i().p("menu/atlas0/ui/btn/btn_green3.png");
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), new b(cVar));
        Image image3 = new Image(d.i().p("menu/atlas0/ui/ui_start.png"));
        image3.setPosition((nVarP.c() / 2.0f) + 10.0f, nVarP.b() / 2.0f, 1);
        image3.setTouchable(Touchable.disabled);
        aVar.addActor(image3);
        aVar.setPosition(f12, 500.0f, 1);
        this.f68777a.addActor(aVar);
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        this.f68777a.clearActions();
        this.f68777a.setScale(1.0f);
        this.f61735e.J();
    }
}
