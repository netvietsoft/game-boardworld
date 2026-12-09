package com.mygdx.screen.snakeladder;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
import com.tiktok.util.TTConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SnakeLadderScreen extends BaseGameScreen {
    public static final String[] G = {"red", "green", "ppl", "blue"};
    public static final float[] H = {-430.0f, -200.0f, 200.0f, 430.0f};
    public static final Color I = new Color(1717987071);
    public final List<Integer> A;
    public final List<a9.b> B;
    public final Map<Integer, a9.b> C;
    public Group D;
    public Image E;
    public Image F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f62031v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f62032w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<t> f62033x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final List<t> f62034y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f62035z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnakeLadderScreen.this.j1();
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f62037a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnakeLadderScreen.this.q0();
                SnakeLadderScreen.this.N1();
            }
        }

        public b(List list) {
            this.f62037a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            new a9.a(SnakeLadderScreen.this.f60783b.i(), SnakeLadderScreen.this.f60783b.h(), SnakeLadderScreen.this.f60782a, this.f62037a, new a()).show(SnakeLadderScreen.this.f60784c);
        }
    }

    public class c extends ClickListener {
        public c() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            SnakeLadderScreen.this.H1();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62041a;

        public d(int i10) {
            this.f62041a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnakeLadderScreen.this.J1("dice_ani_" + this.f62041a);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62043a;

        public e(int i10) {
            this.f62043a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnakeLadderScreen.this.J1("dice_" + this.f62043a);
            SnakeLadderScreen.this.I1(this.f62043a);
        }
    }

    public class f implements s {
        public f() {
        }

        @Override // com.mygdx.screen.snakeladder.SnakeLadderScreen.s
        public boolean d(int i10) {
            return SnakeLadderScreen.this.o1(i10);
        }
    }

    public class g implements s {
        public g() {
        }

        @Override // com.mygdx.screen.snakeladder.SnakeLadderScreen.s
        public boolean d(int i10) {
            return SnakeLadderScreen.this.p1(i10);
        }
    }

    public class h implements s {
        public h() {
        }

        @Override // com.mygdx.screen.snakeladder.SnakeLadderScreen.s
        public boolean d(int i10) {
            return SnakeLadderScreen.this.q1(i10);
        }
    }

    public class i implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f62048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f62049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f62050c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f62051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f62052e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f62053f;

        public i(int i10, float f10, float f11, int i11, int i12, int i13) {
            this.f62048a = i10;
            this.f62049b = f10;
            this.f62050c = f11;
            this.f62051d = i11;
            this.f62052e = i12;
            this.f62053f = i13;
        }

        @Override // com.mygdx.screen.snakeladder.SnakeLadderScreen.s
        public boolean d(int i10) {
            return SnakeLadderScreen.this.w1(this.f62048a, i10, this.f62049b, this.f62050c, this.f62051d, this.f62052e, this.f62053f);
        }
    }

    public class j implements f9.a<Integer> {
        public j() {
        }

        @Override // f9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Integer num) {
            SnakeLadderScreen.this.E1(num.intValue());
            SnakeLadderScreen.this.N1();
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnakeLadderScreen.this.O1();
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnakeLadderScreen.this.H1();
        }
    }

    public class m implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t f62058a;

        public m(t tVar) {
            this.f62058a = tVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            t tVar = this.f62058a;
            if (tVar.f62071b) {
                SnakeLadderScreen.this.H1();
            } else {
                SnakeLadderScreen.this.C1(tVar);
            }
        }
    }

    public class n implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f62060a;

        public n(Runnable runnable) {
            this.f62060a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            q7.d.i().s("menu/sound/obj/hit_ball.mp3").play();
            this.f62060a.run();
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q7.d.i().s("menu/sound/obj/hit_ball.mp3").play();
        }
    }

    public class p implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t f62063a;

        public p(t tVar) {
            this.f62063a = tVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnakeLadderScreen.this.y1(this.f62063a);
        }
    }

    public class q implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t f62065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a9.b f62066b;

        public q(t tVar, a9.b bVar) {
            this.f62065a = tVar;
            this.f62066b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            t tVar = this.f62065a;
            tVar.f62076g = this.f62066b.f4026d;
            SnakeLadderScreen.this.d1(tVar);
        }
    }

    public class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t f62068a;

        public r(t tVar) {
            this.f62068a = tVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f62068a.f62074e.setVisible(false);
            SnakeLadderScreen.this.D1(this.f62068a);
        }
    }

    public interface s {
        boolean d(int i10);
    }

    public class t {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f62070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f62071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Group f62072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Image f62073d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Image f62074e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Group f62075f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f62076g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f62077h;

        public class a extends ClickListener {
            public a() {
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                t tVar = t.this;
                tVar.c(!tVar.f62077h);
            }
        }

        public t(int i10, String str, boolean z10) {
            String str2 = SnakeLadderScreen.G[i10];
            this.f62070a = str2;
            this.f62071b = z10;
            Group group = new Group();
            this.f62072c = group;
            group.setSize(100.0f, 130.0f);
            group.setPosition(SnakeLadderScreen.H[i10] + 539.0f, -30.0f, 2);
            SnakeLadderScreen.this.f62031v.addActor(group);
            Image image = new Image(q7.d.i().p("games/snakeladder/atlas0/piece_" + str2 + ".png"));
            this.f62073d = image;
            image.setOrigin(4);
            image.setScale(0.9f);
            image.setPosition(50.0f, 0.0f, 4);
            group.addActor(image);
            group.addActor(new Image(q7.d.i().p("games/snakeladder/atlas0/piece_" + str2 + ".png")));
            Image image2 = new Image(q7.d.i().p("games/snakeladder/atlas0/piece_glow.png"));
            this.f62074e = image2;
            image2.setOrigin(4);
            image2.setPosition(50.0f, 0.0f, 4);
            image2.setVisible(false);
            image2.setTouchable(Touchable.disabled);
            com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
            image2.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.5f, 0.4f, dVar), Actions.alpha(1.0f, 0.4f, dVar))));
            group.addActor(image2);
            Image image3 = new Image(q7.d.i().p("games/snakeladder/atlas0/bar_c4.png"));
            image3.setSize(200.0f, 80.0f);
            image3.setPosition(50.0f, -10.0f, 2);
            group.addActor(image3);
            Label label = new Label(str, new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
            label.setFontScale(0.8f);
            label.pack();
            if (label.getPrefWidth() > 180.0f) {
                label.setFontScale(144.0f / label.getPrefWidth());
                label.pack();
            }
            label.setPosition(50.0f, -50.0f, 1);
            group.addActor(label);
            Group groupA = a();
            this.f62075f = groupA;
            group.addActor(groupA);
        }

        public final Group a() {
            Group group = new Group();
            group.setSize(332.0f, 167.0f);
            group.setOrigin(2);
            group.setScale(0.6f);
            group.setPosition(50.0f, -100.0f, 2);
            group.addActor(new Image(q7.d.i().p("menu/atlas0/ui/btn/btn_oran1.png")));
            Label label = new Label(f9.c.b(TTConst.TRACK_TYPE_AUTO), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
            label.setFontScale(1.4f);
            label.pack();
            label.setPosition(166.0f, 83.5f, 1);
            label.setTouchable(Touchable.disabled);
            group.addActor(label);
            group.addListener(new a());
            return group;
        }

        public void b() {
            this.f62076g = 0;
            this.f62073d.clearActions();
            this.f62073d.remove();
            this.f62072c.addActorAt(0, this.f62073d);
            this.f62073d.setPosition(50.0f, 0.0f, 4);
            this.f62073d.setScale(0.9f);
            this.f62074e.setVisible(false);
            c(this.f62077h);
            this.f62075f.setVisible(!this.f62071b);
        }

        public void c(boolean z10) {
            this.f62077h = z10;
            com.badlogic.gdx.utils.b.C0105b<Actor> it = this.f62075f.getChildren().iterator();
            while (it.hasNext()) {
                it.next().setColor(z10 ? Color.WHITE : SnakeLadderScreen.I);
            }
            if (z10 && SnakeLadderScreen.this.D.isTouchable() && this.f62074e.isVisible()) {
                SnakeLadderScreen.this.H1();
            }
        }
    }

    public SnakeLadderScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f62033x = new ArrayList();
        this.f62034y = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new HashMap();
    }

    private void A1() {
        this.f62035z = (this.f62035z + 1) % this.f62033x.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E1(int i10) {
        if ("bot".equals(Y())) {
            this.f62033x.add(new t(0, f9.c.b("you"), false));
            for (int i11 = 1; i11 < i10; i11++) {
                this.f62033x.add(new t(i11, f9.c.b("bot") + i11, true));
            }
        } else {
            int i12 = 0;
            while (i12 < i10) {
                List<t> list = this.f62033x;
                StringBuilder sb = new StringBuilder();
                sb.append(f9.c.b("player"));
                sb.append(" ");
                int i13 = i12 + 1;
                sb.append(i13);
                list.add(new t(i12, sb.toString(), false));
                i12 = i13;
            }
        }
        this.D.toFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1() {
        u1();
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        q7.d.i().s("menu/sound/obj/diceshake.mp3").play();
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i10 = 1; i10 <= 10; i10++) {
            sequenceActionSequence.addAction(Actions.run(new d(i10)));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new e(iU)));
        this.E.addAction(sequenceActionSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I1(int i10) {
        t tVar = this.f62033x.get(this.f62035z);
        x1(tVar, i10);
        int i11 = tVar.f62076g;
        int i12 = i10 + i11;
        tVar.f62076g = i12;
        if (i12 > 100) {
            tVar.f62076g = 100;
        }
        f1(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N1() {
        this.f62034y.clear();
        this.f62035z = 0;
        u1();
        G1();
        Iterator<t> it = this.f62033x.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.f62031v.setTouchable(Touchable.enabled);
        this.f62031v.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new k())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O1() {
        t tVar = this.f62033x.get(this.f62035z);
        if (this.f62034y.contains(tVar)) {
            A1();
            O1();
            return;
        }
        tVar.f62074e.setVisible(true);
        if (tVar.f62076g <= 0) {
            n1(tVar, new m(tVar));
        } else if (tVar.f62071b) {
            this.f62031v.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new l())));
        } else {
            C1(tVar);
        }
    }

    private void g1() {
        Group group = new Group();
        this.D = group;
        group.setSize(200.0f, 200.0f);
        this.D.setPosition(539.0f, -10.0f, 2);
        this.f62031v.addActor(this.D);
        Image image = new Image(q7.d.i().p("games/snakeladder/atlas0/slot_dice.png"));
        image.setSize(200.0f, 200.0f);
        this.D.addActor(image);
        Image image2 = new Image(q7.d.i().p("menu/atlas0/xingau/dice_1.png"));
        this.E = image2;
        image2.setOrigin(1);
        this.E.setScale(0.9f);
        this.E.setPosition(100.0f, 100.0f, 1);
        Image image3 = this.E;
        Touchable touchable = Touchable.disabled;
        image3.setTouchable(touchable);
        this.D.addActor(this.E);
        Image image4 = new Image(q7.d.i().p("menu/atlas0/hand.png"));
        this.F = image4;
        image4.setOrigin(10);
        this.F.setScale(0.6f);
        this.F.setPosition(100.0f, 100.0f, 10);
        this.F.setTouchable(touchable);
        float x10 = this.F.getX();
        float y10 = this.F.getY();
        Image image5 = this.F;
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image5.addAction(Actions.forever(Actions.sequence(Actions.moveTo(100.0f + x10, y10, 0.4f, dVar), Actions.moveTo(x10, y10, 0.4f, dVar))));
        this.D.addActor(this.F);
        this.D.addListener(new c());
        u1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1() {
        if (this.f62034y.size() < this.f62033x.size() - 1) {
            A1();
            O1();
            return;
        }
        for (t tVar : this.f62033x) {
            if (!this.f62034y.contains(tVar)) {
                this.f62034y.add(tVar);
            }
        }
        L1();
    }

    public final Vector2 B1(int i10) {
        int i11 = i10 - 1;
        int i12 = i11 % 10;
        int i13 = i11 / 10;
        if (i13 % 2 != 0) {
            i12 = 9 - i12;
        }
        return new Vector2(i12, i13);
    }

    public final void C1(t tVar) {
        if (tVar.f62077h) {
            H1();
        } else {
            K1();
        }
    }

    public final void D1(t tVar) {
        if (tVar.f62076g < 100) {
            A1();
            O1();
        } else {
            this.f62034y.add(tVar);
            q7.d.i().s("menu/sound/obj/key_taken.ogg").play();
            this.f62031v.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new a())));
        }
    }

    public final List<Integer> F1(int i10, int i11, int i12, int i13) {
        ArrayList arrayList = new ArrayList();
        while (i10 <= i12) {
            for (int i14 = i11; i14 <= i13; i14++) {
                arrayList.add(Integer.valueOf(t1(i10, i14)));
            }
            i10++;
        }
        Collections.shuffle(arrayList);
        return arrayList;
    }

    public final void G1() {
        this.f62032w.clearChildren();
        this.A.clear();
        this.B.clear();
        this.C.clear();
        this.A.add(100);
        r1();
        s1();
    }

    public final void J1(String str) {
        ((TextureRegionDrawable) this.E.getDrawable()).setRegion(q7.d.i().p("menu/atlas0/xingau/" + str + ".png"));
    }

    public final void K1() {
        this.F.setVisible(true);
        this.D.setTouchable(Touchable.enabled);
    }

    public final void L1() {
        this.f62031v.setTouchable(Touchable.disabled);
        z0();
        ArrayList arrayList = new ArrayList();
        Iterator<t> it = this.f62034y.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f62070a);
        }
        this.f62031v.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new b(arrayList))));
    }

    public final void M1(t tVar, a9.b bVar, Runnable runnable) {
        q7.d.i().s("games/snakeladder/sound/snake_roll.mp3").play();
        float[] fArr = bVar.f4025c;
        float x10 = tVar.f62073d.getX() + (tVar.f62073d.getWidth() / 2.0f);
        float y10 = tVar.f62073d.getY() + (tVar.f62073d.getHeight() / 2.0f);
        float[] fArr2 = new float[fArr.length / 2];
        float f10 = 0.0f;
        for (int i10 = 0; i10 < fArr.length; i10 += 2) {
            int i11 = i10 + 1;
            float fDst = Vector2.dst(x10, y10, fArr[i10], fArr[i11]);
            fArr2[i10 / 2] = fDst;
            f10 += fDst;
            x10 = fArr[i10];
            y10 = fArr[i11];
        }
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i12 = 0; i12 < fArr.length; i12 += 2) {
            sequenceActionSequence.addAction(Actions.moveToAligned(fArr[i12], fArr[i12 + 1], 1, f10 > 0.0f ? fArr2[i12 / 2] / f10 : 0.0f, com.badlogic.gdx.math.d.f33347a));
        }
        sequenceActionSequence.addAction(Actions.run(runnable));
        tVar.f62073d.addAction(sequenceActionSequence);
    }

    public final boolean P1(int i10) {
        return i10 > 0 && i10 < 100 && !this.A.contains(Integer.valueOf(i10));
    }

    public final boolean Q1(a9.b bVar) {
        Iterator<a9.b> it = this.B.iterator();
        while (it.hasNext()) {
            if (it.next().a(bVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final void d1(t tVar) {
        f1(tVar.f62076g);
        this.f62031v.addAction(Actions.sequence(Actions.delay(0.2f), Actions.run(new r(tVar))));
    }

    public final List<Integer> e1() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 2; i10 <= 99; i10++) {
            arrayList.add(Integer.valueOf(i10));
        }
        Collections.shuffle(arrayList);
        return arrayList;
    }

    public final void f1(int i10) {
        if (i10 < 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (t tVar : this.f62033x) {
            if (tVar.f62076g == i10) {
                arrayList.add(tVar);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Vector2 vector2H1 = h1(i10);
        float fMin = (((3 - Math.min(arrayList.size(), 3)) * 0.25f) + 0.5f) * 0.9f;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Image image = ((t) arrayList.get(i11)).f62073d;
            image.setScale(fMin);
            image.setPosition((vector2H1.f33321x - 15.0f) + ((i11 % 2) * 30.0f), (vector2H1.f33322y - 50.0f) + ((i11 / 2) * 30.0f), 4);
        }
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        new a9.c(this.f60783b.i(), this.f60783b.h(), new j()).show(this.f60784c);
    }

    public final Vector2 h1(int i10) {
        Vector2 vector2B1 = B1(i10);
        return new Vector2((vector2B1.f33321x * 100.0f) + 39.0f + 50.0f, (vector2B1.f33322y * 100.0f) + 39.5f + 50.0f);
    }

    public final boolean i1(a9.b bVar, int i10, int i11, int i12) {
        Vector2 vector2Add = B1(i10).add(i11, i12);
        int iT1 = t1((int) vector2Add.f33321x, (int) vector2Add.f33322y);
        if (!Q1(bVar) || !P1(iT1)) {
            bVar.f4023a.remove();
            return false;
        }
        this.B.add(bVar);
        this.A.add(Integer.valueOf(i10));
        this.A.add(Integer.valueOf(iT1));
        bVar.f4026d = iT1;
        this.C.put(Integer.valueOf(i10), bVar);
        return true;
    }

    public final void k1(t tVar, a9.b bVar, Runnable runnable) {
        q7.d.i().s("games/snakeladder/sound/ghost_fly.mp3").play();
        Image image = bVar.f4023a;
        Vector2 vector2 = new Vector2(image.getWidth() / 2.0f, 0.0f);
        image.localToParentCoordinates(vector2);
        Vector2 vector3 = new Vector2(image.getWidth() / 2.0f, image.getHeight());
        image.localToParentCoordinates(vector3);
        Image image2 = tVar.f62073d;
        float f10 = vector2.f33321x;
        float f11 = vector2.f33322y;
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        image2.addAction(Actions.sequence(Actions.moveToAligned(f10, f11, 1, 0.2f, dVar), Actions.moveToAligned(vector3.f33321x, vector3.f33322y, 1, 0.6f, dVar), Actions.run(runnable)));
    }

    public final void l1(int i10, List<Integer> list, s sVar) {
        while (i10 > 0) {
            int iZ1 = z1(list);
            if (iZ1 < 0) {
                return;
            }
            if (sVar.d(iZ1)) {
                i10--;
            }
        }
    }

    public final void m1(int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11, int i16, int i17, int i18) {
        l1(i10, F1(i11, i12, i13, i14), new i(i15, f10, f11, i16, i17, i18));
    }

    public final void n1(t tVar, Runnable runnable) {
        tVar.f62076g = 1;
        float x10 = tVar.f62072c.getX() + tVar.f62073d.getX();
        float y10 = tVar.f62072c.getY() + tVar.f62073d.getY();
        tVar.f62073d.remove();
        this.f62031v.addActor(tVar.f62073d);
        tVar.f62073d.setPosition(x10, y10);
        tVar.f62073d.setScale(1.0f);
        Vector2 vector2Add = h1(1).add(0.0f, 20.0f);
        tVar.f62073d.addAction(Actions.sequence(Actions.parallel(Actions.moveToAligned(vector2Add.f33321x, vector2Add.f33322y, 1, 1.0f, com.badlogic.gdx.math.d.f33351e), Actions.scaleTo(0.9f, 0.9f, 1.0f)), Actions.run(new n(runnable))));
    }

    public final boolean o1(int i10) {
        int iU = com.badlogic.gdx.math.f.u(1, 4);
        if (iU == 1) {
            return v1(1, i10, -45.0f, 1, 1, 0.0f, 0.0f);
        }
        return iU == 2 ? v1(1, i10, 45.0f, -1, 1, 0.0f, 0.0f) : v1(1, i10, 0.0f, 0, 2, 0.0f, 30.0f);
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "snakeladder", 2).show(this.f60784c);
    }

    public final boolean p1(int i10) {
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        if (iU == 1) {
            return v1(2, i10, -20.0f, 1, 3, 0.0f, 20.0f);
        }
        if (iU == 2) {
            return v1(2, i10, 20.0f, -1, 3, 0.0f, 20.0f);
        }
        if (iU == 3) {
            return v1(2, i10, -45.0f, 2, 2, 0.0f, 0.0f);
        }
        return iU == 4 ? v1(2, i10, 45.0f, -2, 2, 0.0f, 0.0f) : v1(2, i10, 0.0f, 0, 3, 0.0f, 0.0f);
    }

    public final boolean q1(int i10) {
        int iU = com.badlogic.gdx.math.f.u(1, 20);
        boolean z10 = com.badlogic.gdx.math.f.u(0, 1) == 0;
        if (iU <= 1) {
            return z10 ? v1(3, i10, 80.0f, -5, 1, -20.0f, 0.0f) : v1(3, i10, -80.0f, 5, 1, 20.0f, 0.0f);
        }
        if (iU <= 4) {
            return z10 ? v1(3, i10, 67.0f, -4, 2, 0.0f, 20.0f) : v1(3, i10, -67.0f, 4, 2, 0.0f, 20.0f);
        }
        if (iU <= 8) {
            return z10 ? v1(3, i10, 55.0f, -4, 3, 0.0f, 20.0f) : v1(3, i10, -55.0f, 4, 3, 0.0f, 20.0f);
        }
        if (iU <= 10) {
            return z10 ? v1(3, i10, 40.0f, -3, 4, 0.0f, 20.0f) : v1(3, i10, -40.0f, 3, 4, 0.0f, 20.0f);
        }
        if (iU <= 14) {
            return z10 ? v1(3, i10, 26.0f, -2, 4, 0.0f, 0.0f) : v1(3, i10, -26.0f, 2, 4, 0.0f, 0.0f);
        }
        if (iU <= 16) {
            return z10 ? v1(3, i10, 12.0f, -1, 5, 0.0f, 20.0f) : v1(3, i10, -12.0f, 1, 5, 0.0f, 20.0f);
        }
        return v1(3, i10, 0.0f, 0, 5, 0.0f, 20.0f);
    }

    public final void r1() {
        l1(6, e1(), new f());
        l1(4, e1(), new g());
        l1(2, e1(), new h());
    }

    public final void s1() {
        m1(1, 2, 3, 9, 9, 1, -70.0f, 0.0f, 2, 0, -3);
        m1(1, 0, 5, 6, 9, 2, 0.0f, 0.0f, 10, 3, -5);
        m1(2, 1, 2, 9, 9, 4, 0.0f, 0.0f, 18, -1, -2);
        m1(2, 0, 2, 8, 9, 5, 0.0f, 0.0f, 10, 1, -2);
        m1(1, 1, 9, 8, 9, 3, 70.0f, 0.0f, 2, 0, -9);
        m1(3, 1, 2, 9, 9, 6, 0.0f, 0.0f, 18, -1, -2);
        m1(3, 1, 1, 9, 9, 7, 0.0f, 0.0f, 18, -1, -1);
    }

    public final int t1(int i10, int i11) {
        if (i10 < 0 || i10 > 9 || i11 < 0 || i11 > 9) {
            return -1;
        }
        if (i11 % 2 != 0) {
            i10 = 9 - i10;
        }
        return i10 + (i11 * 10) + 1;
    }

    public final void u1() {
        this.F.setVisible(false);
        this.D.setTouchable(Touchable.disabled);
    }

    public final boolean v1(int i10, int i11, float f10, int i12, int i13, float f11, float f12) {
        Image image = new Image(q7.d.i().p("games/snakeladder/atlas0/ladder_" + i10 + ".png"));
        Vector2 vector2Add = h1(i11).add(f11, f12);
        image.setOrigin(4);
        image.setPosition(vector2Add.f33321x, vector2Add.f33322y, 4);
        image.setRotation(f10);
        this.f62032w.addActor(image);
        return i1(new a9.b(image, a9.b.c(image.getWidth(), image.getHeight()), null), i11, i12, i13);
    }

    public final boolean w1(int i10, int i11, float f10, float f11, int i12, int i13, int i14) {
        Image image = new Image(q7.d.i().p("games/snakeladder/atlas0/snake_" + i10 + ".png"));
        Vector2 vector2Add = h1(i11).add(f10, f11);
        image.setPosition(vector2Add.f33321x, vector2Add.f33322y, i12);
        this.f62032w.addActor(image);
        return i1(new a9.b(image, a9.b.f4021e[i10], a9.b.f4022f[i10]), i11, i13, i14);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    public final void x1(t tVar, int i10) {
        tVar.f62073d.toFront();
        tVar.f62073d.setScale(0.9f);
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i11 = 1; i11 <= i10; i11++) {
            int i12 = tVar.f62076g;
            if (i12 + i11 > 100) {
                break;
            }
            Vector2 vector2Add = h1(i12 + i11).add(0.0f, 20.0f);
            sequenceActionSequence.addAction(Actions.moveToAligned(vector2Add.f33321x, vector2Add.f33322y, 1, 0.2f, com.badlogic.gdx.math.d.f33351e));
            sequenceActionSequence.addAction(Actions.run(new o()));
        }
        sequenceActionSequence.addAction(Actions.run(new p(tVar)));
        tVar.f62073d.addAction(sequenceActionSequence);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f62031v = group;
        group.setSize(1078.0f, 1079.0f);
        this.f62031v.setPosition(fI / 2.0f, (fH / 2.0f) + 200.0f, 1);
        Group group2 = this.f62031v;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.f60784c.addActor(this.f62031v);
        Image image = new Image(q7.d.i().p("games/snakeladder/atlas0/board_snakelad.png"));
        image.setPosition(539.0f, 539.5f, 1);
        this.f62031v.addActor(image);
        Group group3 = new Group();
        this.f62032w = group3;
        group3.setTransform(false);
        this.f62032w.setTouchable(touchable);
        this.f62031v.addActor(this.f62032w);
        g1();
    }

    public final void y1(t tVar) {
        a9.b bVar = this.C.get(Integer.valueOf(tVar.f62076g));
        if (bVar == null) {
            d1(tVar);
            return;
        }
        q qVar = new q(tVar, bVar);
        if (bVar.f4025c == null) {
            k1(tVar, bVar, qVar);
        } else {
            M1(tVar, bVar, qVar);
        }
    }

    public final int z1(List<Integer> list) {
        while (!list.isEmpty()) {
            Integer numRemove = list.remove(0);
            int iIntValue = numRemove.intValue();
            if (!this.A.contains(numRemove)) {
                return iIntValue;
            }
        }
        return -1;
    }
}
