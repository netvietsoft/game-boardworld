package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.monopoly.MonopolyScreen;
/* JADX INFO: loaded from: classes5.dex */
public class l extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MonopolyScreen f66795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f66796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f66797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> f66798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> f66799i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public k8.c f66800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k8.c f66801k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Group f66802l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Label f66803m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Image f66804n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Integer> f66805o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f66806p;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.T();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.hide();
        }
    }

    public class c extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f66809a;

        public c(boolean z10) {
            this.f66809a = z10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            q7.d.i().s("menu/sound/pop.mp3").play();
            l.L(l.this, this.f66809a ? -1 : 1);
            if (l.this.f66806p < 0) {
                l lVar = l.this;
                lVar.f66806p = lVar.f66805o.f33589b - 1;
            }
            if (l.this.f66806p >= l.this.f66805o.f33589b) {
                l.this.f66806p = 0;
            }
            l lVar2 = l.this;
            lVar2.U(lVar2.f66806p);
        }
    }

    public class d extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.badlogic.gdx.utils.b f66811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.f f66812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.monopoly.c f66813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Label f66814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.badlogic.gdx.utils.b f66815e;

        public d(com.badlogic.gdx.utils.b bVar, com.mygdx.screen.monopoly.f fVar, com.mygdx.screen.monopoly.c cVar, Label label, com.badlogic.gdx.utils.b bVar2) {
            this.f66811a = bVar;
            this.f66812b = fVar;
            this.f66813c = cVar;
            this.f66814d = label;
            this.f66815e = bVar2;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            if (l.this.P()) {
                if (this.f66811a.f(this.f66812b, true)) {
                    this.f66811a.v(this.f66812b, true);
                    this.f66813c.I(false);
                } else {
                    this.f66811a.a(this.f66812b);
                    this.f66813c.I(true);
                }
                this.f66814d.setText(this.f66811a.f33589b + "/" + this.f66815e.f33589b);
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Stage f66817a;

        public e(Stage stage) {
            this.f66817a = stage;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.S();
            k8.e.g(this.f66817a, true, null);
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Stage f66819a;

        public f(Stage stage) {
            this.f66819a = stage;
        }

        @Override // java.lang.Runnable
        public void run() {
            k8.e.g(this.f66819a, false, null);
        }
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
    public l(float f10, float f11, MonopolyScreen monopolyScreen) {
        int i10;
        super(f10, f11, 931.0f, 1256.0f);
        this.f66798h = new com.badlogic.gdx.utils.b<>();
        this.f66799i = new com.badlogic.gdx.utils.b<>();
        this.f66805o = new com.badlogic.gdx.utils.b<>();
        this.f66795e = monopolyScreen;
        this.f66796f = monopolyScreen.k1().f61583b;
        com.mygdx.screen.monopoly.i.a(this.f68777a, "trade");
        com.mygdx.screen.monopoly.i.c(this.f68777a, 354.0f, 75.0f);
        Group group = new Group();
        group.setSize(214.0f, 74.0f);
        group.setPosition(375.0f, 1050.0f);
        this.f68777a.addActor(group);
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/auction/tag2.png"));
        this.f66804n = image;
        group.addActor(image);
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.f66803m = label;
        label.setFontScale(0.8f);
        this.f66803m.setAlignment(1);
        this.f66803m.setSize(214.0f, 74.0f);
        group.addActor(this.f66803m);
        group.addActor(Q(true, group));
        group.addActor(Q(false, group));
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.e> bVarA1 = monopolyScreen.A1();
        for (int i11 = 0; i11 < bVarA1.f33589b; i11++) {
            com.mygdx.screen.monopoly.e eVar = bVarA1.get(i11);
            if (!eVar.f61595n && (i10 = eVar.f61583b) != this.f66796f) {
                this.f66805o.a(Integer.valueOf(i10));
            }
        }
        R(this.f68777a, 90.0f, 520.0f, monopolyScreen.z1(this.f66796f).L(), this.f66798h);
        Group group2 = new Group();
        this.f66802l = group2;
        group2.setPosition(498.0f, 520.0f);
        this.f68777a.addActor(this.f66802l);
        k8.c cVar = new k8.c("send");
        this.f66800j = cVar;
        cVar.setPosition(102.0f, 237.0f);
        this.f66800j.G(monopolyScreen.z1(this.f66796f).f61589h);
        this.f68777a.addActor(this.f66800j);
        k8.c cVar2 = new k8.c("ask");
        this.f66801k = cVar2;
        cVar2.setPosition(489.0f, 237.0f);
        this.f68777a.addActor(this.f66801k);
        o7.a aVarB = h.b("offer", "btn_green1", new a());
        aVarB.setPosition(124.0f, 75.0f);
        this.f68777a.addActor(aVarB);
        o7.a aVarB2 = h.b("cancel", "btn_oran1", new b());
        aVarB2.setPosition(589.0f, 75.0f);
        this.f68777a.addActor(aVarB2);
        com.mygdx.screen.monopoly.i.b(this.f68777a, "select_player");
        U(0);
    }

    public static /* synthetic */ int L(l lVar, int i10) {
        int i11 = lVar.f66806p + i10;
        lVar.f66806p = i11;
        return i11;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    public boolean P() {
        return true;
    }

    public final Image Q(boolean z10, Group group) {
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_sidescroll.png"));
        image.setOrigin(1);
        if (z10) {
            image.setScaleX(-1.0f);
        }
        image.setPosition(z10 ? -50.0f : 264.0f, 37.0f, 1);
        image.addListener(new c(z10));
        return image;
    }

    public final void R(Group group, float f10, float f11, com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar, com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar2) {
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar3 = bVar;
        Actor image = new Image(q7.d.i().p("games/monopoly/atlas0/card/slot_cash.png"));
        image.setSize(350.0f, 500.0f);
        image.setPosition(f10, f11);
        group.addActor(image);
        StringBuilder sb = new StringBuilder();
        com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar4 = bVar2;
        sb.append(bVar4.f33589b);
        sb.append("/");
        sb.append(bVar3.f33589b);
        Label label = new Label(sb.toString(), new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("ffff33ff")));
        label.setFontScale(0.6f);
        label.setPosition(f10 + 10.0f, f11 + 500.0f);
        group.addActor(label);
        Table table = new Table();
        int i10 = 0;
        while (i10 < bVar3.f33589b) {
            com.mygdx.screen.monopoly.f fVar = bVar3.get(i10);
            com.mygdx.screen.monopoly.c cVar = new com.mygdx.screen.monopoly.c(fVar.f61615a);
            cVar.addListener(new d(bVar4, fVar, cVar, label, bVar3));
            table.add(cVar).size(320.0f, 426.0f).spaceBottom(10.0f).row();
            i10++;
            bVar3 = bVar;
            bVar4 = bVar2;
        }
        ScrollPane scrollPane = new ScrollPane(table);
        scrollPane.setSize(350.0f, 500.0f);
        scrollPane.setPosition(f10, f11);
        scrollPane.setScrollingDisabled(true, false);
        group.addActor(scrollPane);
    }

    public final void S() {
        com.mygdx.screen.monopoly.i.e(this.f66795e, this.f66796f, this.f66797g, this.f66798h, this.f66799i, this.f66800j.f66766a, this.f66801k.f66766a);
    }

    public final void T() {
        if (this.f66798h.f33589b == 0 && this.f66799i.f33589b == 0) {
            hide();
            new m(getWidth(), getHeight()).show(getStage());
            return;
        }
        Stage stage = getStage();
        hide();
        if (!this.f66795e.z1(this.f66797g).f61596o) {
            new i(getWidth(), getHeight(), this.f66795e, this.f66796f, this.f66797g, this.f66798h, this.f66799i, this.f66800j.f66766a, this.f66801k.f66766a, new e(stage), new f(stage)).show(stage);
            return;
        }
        if (com.mygdx.screen.monopoly.i.d(this.f66795e, this.f66799i, this.f66797g) + this.f66801k.f66766a > com.mygdx.screen.monopoly.i.d(this.f66795e, this.f66798h, this.f66796f) + this.f66800j.f66766a) {
            k8.e.g(stage, false, null);
        } else {
            S();
            k8.e.g(stage, true, null);
        }
    }

    public final void U(int i10) {
        this.f66806p = i10;
        this.f66797g = this.f66805o.get(i10).intValue();
        this.f66804n.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/monopoly/atlas0/auction/tag" + this.f66797g + ".png")));
        this.f66803m.setText(f9.c.b("player") + " " + this.f66797g);
        h.a(this.f66803m, 0.8f);
        this.f66799i.clear();
        this.f66802l.clearChildren();
        R(this.f66802l, 0.0f, 0.0f, this.f66795e.z1(this.f66797g).L(), this.f66799i);
        this.f66801k.G(this.f66795e.z1(this.f66797g).f61589h);
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
    }
}
