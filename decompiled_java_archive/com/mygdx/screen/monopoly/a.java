package com.mygdx.screen.monopoly;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.ironsource.B1;
/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MonopolyScreen f61540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.mygdx.screen.monopoly.f f61541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f61542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f61543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f61544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f61545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f61546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f61547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Group[] f61548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Label[] f61549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Group f61550o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Image f61551p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Label f61552q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f61553r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f61554s;

    /* JADX INFO: renamed from: com.mygdx.screen.monopoly.a$a, reason: collision with other inner class name */
    public class C1478a extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61555a;

        public C1478a(Image image) {
            this.f61555a = image;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            a.this.W(f10 - 40.0f, this.f61555a.getWidth());
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            a.this.W(f10 - 40.0f, this.f61555a.getWidth());
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.R();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.X();
        }
    }

    public class d extends InputListener {
        public d() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            a.this.f68777a.addAction(Actions.alpha(0.0f, 0.4f));
            return true;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            a.this.f68777a.addAction(Actions.alpha(1.0f, 0.4f));
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.S();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.Z();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.Z();
        }
    }

    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61564b;

        public h(int i10, int i11) {
            this.f61563a = i10;
            this.f61564b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f61540e.J1(this.f61563a, a.this.f61541f, this.f61564b);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            a.this.f61540e.k1().o();
        }
    }

    public a(float f10, float f11, MonopolyScreen monopolyScreen, com.mygdx.screen.monopoly.f fVar) {
        super(f10, f11, 931.0f, 1256.0f);
        this.f61544i = -1;
        this.f61540e = monopolyScreen;
        this.f61541f = fVar;
        int i10 = monopolyScreen.A1().f33589b;
        int i11 = i10 + 1;
        this.f61546k = new int[i11];
        this.f61547l = new int[i11];
        this.f61548m = new Group[i11];
        this.f61549n = new Label[i11];
        this.f61542g = monopolyScreen.k1().f61583b;
        int i12 = fVar.f61616b.f61576b;
        for (int i13 = 1; i13 <= i10; i13++) {
            com.mygdx.screen.monopoly.e eVarZ1 = monopolyScreen.z1(i13);
            if (eVarZ1.f61596o) {
                int[] iArr = this.f61547l;
                int i14 = eVarZ1.f61589h;
                iArr[i13] = i14 > i12 ? (int) (i12 * 0.9f) : i14;
                for (int i15 = 0; i15 < eVarZ1.L().f33589b; i15++) {
                    String strA = com.mygdx.screen.monopoly.d.a(eVarZ1.L().get(i15).f61616b.f61575a);
                    if (strA != null && strA.equals(com.mygdx.screen.monopoly.d.a(fVar.f61616b.f61575a))) {
                        this.f61547l[i13] = (int) (i12 * 1.1f);
                        break;
                    }
                }
            }
        }
        T();
        this.f61550o = U();
        V(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        int i10 = this.f61543h + 1;
        b0(i10 < this.f61546k.length ? i10 : 1);
    }

    private void c0() {
        setTouchable(Touchable.disabled);
        this.f61548m[this.f61543h].setVisible(true);
        Y();
        a0(this.f61543h, f9.c.b("player_win").replace("1", this.f61543h + ""));
        int i10 = this.f61543h;
        addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new h(i10, this.f61546k[i10]))));
    }

    private void cancel() {
        setTouchable(Touchable.disabled);
        this.f61548m[this.f61543h].setVisible(true);
        Y();
        a0(this.f61543h, f9.c.b("auction_cancel"));
        addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new i())));
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    public final void R() {
        int i10 = this.f61543h;
        this.f61544i = i10;
        int i11 = this.f61553r;
        this.f61545j = i11;
        this.f61546k[i10] = i11;
        a0(i10, f9.c.b("player") + " " + this.f61543h + ":$" + this.f61545j);
        this.f61550o.setVisible(false);
        addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f())));
    }

    public final void S() {
        int i10 = this.f61547l[this.f61543h];
        int i11 = this.f61545j;
        if (i11 >= i10 && this.f61544i != -1) {
            X();
        } else {
            this.f61553r = this.f61544i != -1 ? Math.min(i10, ((i10 - i11) / 2) + 1 + i11) : 1;
            R();
        }
    }

    public final void T() {
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/popup_title2.png"));
        image.setPosition(465.5f, 1286.0f, 1);
        this.f68777a.addActor(image);
        Label label = new Label(f9.c.b(B1.f47443f), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(2.0f);
        label.setAlignment(1);
        label.pack();
        label.setPosition(465.5f, ((image.getHeight() / 2.0f) + 1286.0f) - 20.0f, 2);
        this.f68777a.addActor(label);
        this.f68777a.addActor(new Image(q7.d.i().p("menu/atlas0/ui/popup_htp.png")));
        com.mygdx.screen.monopoly.c cVar = new com.mygdx.screen.monopoly.c(this.f61541f.f61615a);
        cVar.setPosition(132.0f, 650.0f);
        this.f68777a.addActor(cVar);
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
    public final Group U() {
        Group group = new Group();
        group.setVisible(false);
        this.f68777a.addActor(group);
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/auction/slide_track.png"));
        Group group2 = new Group();
        group2.setSize(image.getWidth() + 80.0f, 90.0f);
        group2.setPosition(127.0f, ((image.getHeight() / 2.0f) + 393.0f) - 45.0f);
        image.setPosition(40.0f, 45.0f - (image.getHeight() / 2.0f));
        group2.addActor(image);
        Image image2 = new Image(q7.d.i().p("games/monopoly/atlas0/icon_cash.png"));
        this.f61551p = image2;
        image2.setPosition(40.0f, 45.0f, 1);
        this.f61551p.setTouchable(Touchable.disabled);
        group2.addActor(this.f61551p);
        group2.addListener(new C1478a(image));
        group.addActor(group2);
        Group groupC = k8.h.c(0);
        groupC.setPosition(388.0f, 464.0f);
        group.addActor(groupC);
        this.f61552q = (Label) groupC.getChildren().get(1);
        o7.a aVarB = k8.h.b("bid", "btn_green1", new b());
        aVarB.setPosition(124.0f, 109.0f);
        group.addActor(aVarB);
        o7.a aVarB2 = k8.h.b("fold", "btn_oran1", new c());
        aVarB2.setPosition(589.0f, 116.0f);
        group.addActor(aVarB2);
        o7.a aVarB3 = k8.h.b("see_board", "btn_blue1", null);
        aVarB3.setPosition(354.0f, 114.0f);
        aVarB3.addListener(new d());
        this.f68777a.addActor(aVarB3);
        return group;
    }

    public final void V(int i10) {
        for (int i11 = 1; i11 <= i10; i11++) {
            Group group = new Group();
            Image image = new Image(q7.d.i().p("games/monopoly/atlas0/auction/tag" + i11 + ".png"));
            group.setSize(image.getWidth(), image.getHeight());
            Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
            label.setFontScale(0.6f);
            label.setAlignment(1);
            label.setWrap(true);
            label.setSize(image.getWidth(), image.getHeight());
            group.addActor(image);
            group.addActor(label);
            group.setVisible(false);
            this.f61548m[i11] = group;
            this.f61549n[i11] = label;
            this.f68777a.addActor(group);
        }
        Y();
    }

    public final void W(float f10, float f11) {
        int i10 = this.f61540e.z1(this.f61543h).f61589h;
        float fMax = Math.max(this.f61554s * f11, Math.min(f10, f11));
        this.f61551p.setX(40.0f + fMax, 1);
        this.f61553r = (int) ((i10 * fMax) / f11);
        this.f61552q.setText("$" + this.f61553r);
    }

    public final void X() {
        int[] iArr = this.f61546k;
        int i10 = this.f61543h;
        iArr[i10] = -1;
        this.f61548m[i10].setVisible(true);
        Y();
        a0(this.f61543h, f9.c.b("player_fold").replace("1", this.f61543h + ""));
        this.f61550o.setVisible(false);
        addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new g())));
    }

    public final void Y() {
        float height = 1069.0f;
        int i10 = 1;
        while (true) {
            Group[] groupArr = this.f61548m;
            if (i10 >= groupArr.length) {
                return;
            }
            Group group = groupArr[(((this.f61543h - 1) + i10) % (groupArr.length - 1)) + 1];
            if (group != null && group.isVisible()) {
                height -= group.getHeight() + 4.0f;
                group.setPosition(509.0f, height);
            }
            i10++;
        }
    }

    public final void a0(int i10, String str) {
        this.f61549n[i10].setText(str);
        k8.h.a(this.f61549n[i10], 0.6f);
    }

    public final void b0(int i10) {
        this.f61543h = i10;
        com.mygdx.screen.monopoly.e eVarZ1 = this.f61540e.z1(i10);
        if (eVarZ1.f61595n) {
            Z();
            return;
        }
        if (this.f61546k[i10] < 0) {
            if (i10 != this.f61542g || this.f61544i >= 0) {
                Z();
                return;
            } else {
                cancel();
                return;
            }
        }
        if (i10 == this.f61544i) {
            c0();
            return;
        }
        this.f61548m[i10].setVisible(true);
        Y();
        if (this.f61545j >= eVarZ1.f61589h) {
            X();
            return;
        }
        a0(i10, f9.c.b("player_bid").replace("1", i10 + ""));
        boolean z10 = eVarZ1.f61596o;
        this.f61550o.setVisible(z10 ^ true);
        if (z10) {
            addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new e())));
            return;
        }
        float f10 = ((this.f61545j + 1) * 1.0f) / eVarZ1.f61589h;
        this.f61554s = f10;
        W(f10 * 650.0f, 650.0f);
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        b0(this.f61542g);
    }
}
