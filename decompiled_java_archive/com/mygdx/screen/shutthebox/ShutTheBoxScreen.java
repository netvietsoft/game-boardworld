package com.mygdx.screen.shutthebox;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class ShutTheBoxScreen extends BaseGameScreen {
    public float A;
    public final h[] B;
    public final List<Integer> C;
    public final Map<Integer, Set<Integer>> D;
    public int E;
    public int F;
    public Group G;
    public Label H;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61921v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Image f61922w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Image f61923x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public o7.a f61924y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f61925z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61926a;

        public a(int i10) {
            this.f61926a = i10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            ShutTheBoxScreen.this.T0(this.f61926a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShutTheBoxScreen.this.V0();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61930b;

        public c(int i10, int i11) {
            this.f61929a = i10;
            this.f61930b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            ShutTheBoxScreen.this.X0(this.f61929a + this.f61930b);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61933b;

        public d(Image image, int i10) {
            this.f61932a = image;
            this.f61933b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ShutTheBoxScreen.this.Z0(this.f61932a, "xdice_ani_" + this.f61933b);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61936b;

        public e(Image image, int i10) {
            this.f61935a = image;
            this.f61936b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ShutTheBoxScreen.this.Z0(this.f61935a, "xdice_" + this.f61936b);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShutTheBoxScreen.this.S0();
        }
    }

    public class g implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ShutTheBoxScreen.this.q0();
                ShutTheBoxScreen.this.S0();
            }
        }

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ShutTheBoxScreen.this.B0(new a());
        }
    }

    public class h extends Group {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Image f61941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Image f61942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f61943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f61944d;

        public h(int i10) {
            setSize(106.0f, 200.0f);
            setTransform(false);
            Image image = new Image(q7.d.i().p("games/shutthebox/atlas0/number_up.png"));
            this.f61941a = image;
            image.setPosition(45.0f, 0.0f, 4);
            Touchable touchable = Touchable.disabled;
            image.setTouchable(touchable);
            addActor(image);
            Image image2 = new Image(q7.d.i().p("games/shutthebox/atlas0/number_" + i10 + ".png"));
            this.f61942b = image2;
            image2.setPosition(51.0f, 100.0f, 1);
            image2.setTouchable(touchable);
            addActor(image2);
        }

        public void F() {
            this.f61943c = getX();
            this.f61944d = getY();
        }

        public void G(boolean z10) {
            Color colorValueOf = z10 ? Color.valueOf("666666ff") : Color.WHITE;
            this.f61941a.addAction(Actions.color(colorValueOf, 0.4f));
            this.f61942b.addAction(Actions.color(colorValueOf, 0.4f));
        }

        public void o() {
            this.f61941a.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/shutthebox/atlas0/number_down.png")));
            addAction(Actions.moveBy(0.0f, -100.0f, 0.4f));
        }

        public void reset() {
            clearActions();
            setPosition(this.f61943c, this.f61944d);
            this.f61941a.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/shutthebox/atlas0/number_up.png")));
            G(false);
        }
    }

    public ShutTheBoxScreen(com.mygdx.b bVar) {
        super(bVar);
        this.B = new h[10];
        this.C = new ArrayList();
        this.D = new HashMap();
    }

    private void M0() {
        Image image = new Image(q7.d.i().p("games/shutthebox/atlas0/xdice_1.png"));
        this.f61922w = image;
        image.setOrigin(1);
        this.f61922w.setPosition(400.0f, 555.0f, 1);
        Image image2 = this.f61922w;
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        this.f61921v.addActor(this.f61922w);
        Image image3 = new Image(q7.d.i().p("games/shutthebox/atlas0/xdice_1.png"));
        this.f61923x = image3;
        image3.setOrigin(1);
        this.f61923x.setPosition(680.0f, 555.0f, 1);
        this.f61923x.setTouchable(touchable);
        this.f61921v.addActor(this.f61923x);
    }

    private void N0(float f10, float f11) {
        Group group = new Group();
        this.G = group;
        group.setSize(f10, 200.0f);
        this.G.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        this.G.setTouchable(Touchable.disabled);
        this.G.setVisible(false);
        float[][] fArr = {new float[]{20.0f, 0.0f}, new float[]{150.0f, 25.0f}, new float[]{20.0f, 180.0f}};
        for (int i10 = 0; i10 < 3; i10++) {
            float[] fArr2 = fArr[i10];
            Image image = new Image(q7.d.i().u());
            image.setSize(f10, fArr2[0]);
            image.setPosition(0.0f, fArr2[1]);
            image.setColor(Color.valueOf("000000b2"));
            this.G.addActor(image);
        }
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.H = label;
        label.setFontScale(2.0f);
        this.H.setAlignment(1);
        this.G.addActor(this.H);
        this.f60784c.addActor(this.G);
    }

    private void R0() {
        for (int i10 = 1; i10 <= 9; i10++) {
            if (!this.C.contains(Integer.valueOf(i10))) {
                this.B[i10].G(true);
            }
            this.B[i10].setTouchable(Touchable.disabled);
        }
        this.f61924y.setVisible(true);
        this.f61924y.setTouchable(Touchable.enabled);
        this.f61924y.clearActions();
        this.f61924y.setPosition(this.f61925z, 1310.0f, 4);
        this.f61924y.addAction(Actions.moveToAligned(this.f61925z, this.A, 4, 0.6f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0() {
        this.C.clear();
        for (int i10 = 1; i10 <= 9; i10++) {
            this.B[i10].reset();
        }
        R0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        this.F = 3;
        this.f61924y.setVisible(false);
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        int iU2 = com.badlogic.gdx.math.f.u(1, 6);
        q7.d.i().s("games/shutthebox/sound/diceshake.mp3").play();
        W0(this.f61922w, iU);
        W0(this.f61923x, iU2);
        this.f61921v.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new c(iU, iU2))));
    }

    private void W0(Image image, int i10) {
        float x10 = image.getX();
        float y10 = image.getY();
        SequenceAction sequenceActionSequence = Actions.sequence();
        for (int i11 = 1; i11 <= 10; i11++) {
            sequenceActionSequence.addAction(Actions.run(new d(image, i11)));
            sequenceActionSequence.addAction(Actions.delay(0.1f));
        }
        sequenceActionSequence.addAction(Actions.run(new e(image, i10)));
        image.clearActions();
        image.setPosition(x10, y10);
        image.addAction(Actions.parallel(sequenceActionSequence, Actions.sequence(Actions.moveTo(x10, 200.0f + y10), Actions.moveTo(x10, y10, 1.0f, com.badlogic.gdx.math.d.R))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(int i10) {
        this.E = i10;
        for (int i11 = 1; i11 <= 9; i11++) {
            this.B[i11].setTouchable(Touchable.disabled);
        }
        b1(this.E);
    }

    private void Y0(int i10) {
        if (this.C.contains(Integer.valueOf(i10))) {
            return;
        }
        this.C.add(Integer.valueOf(i10));
        this.B[i10].o();
        this.B[i10].setTouchable(Touchable.disabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0(Image image, String str) {
        image.setDrawable(new TextureRegionDrawable(q7.d.i().p("games/shutthebox/atlas0/" + str + ".png")));
    }

    private void a1(String str) {
        this.H.setText(f9.c.b(str));
        this.H.pack();
        this.H.setPosition(this.G.getWidth() / 2.0f, 100.0f, 1);
        this.G.toFront();
        this.G.clearActions();
        this.G.getColor().f32883a = 0.0f;
        this.G.setVisible(true);
        this.G.addAction(Actions.sequence(Actions.alpha(1.0f, 0.8f), Actions.delay(1.0f), Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
    }

    public final void L0(int i10) {
        this.B[i10].setTouchable(Touchable.enabled);
        this.B[i10].G(false);
    }

    public final void O0(float f10, float f11) {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_oran3.png");
        this.f61924y = new o7.a(nVarP, nVarP.c(), nVarP.b(), new b());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.f61924y.addActor(label);
        this.f61925z = 540.0f;
        this.A = 0.0f;
        this.f61924y.setPosition(540.0f, 0.0f, 4);
        this.f61921v.addActor(this.f61924y);
    }

    public final void P0() {
        for (int i10 = 1; i10 <= 9; i10++) {
            h hVar = new h(i10);
            hVar.setPosition(63.0f + ((i10 - 1) * 106.0f), 1080.0f, 10);
            hVar.F();
            hVar.addListener(new a(i10));
            this.f61921v.addActor(hVar);
            this.B[i10] = hVar;
        }
    }

    public final List<Integer> Q0(int i10, int i11, List<Integer> list, int i12) {
        int i13 = i11 - i10;
        if (i13 < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(i10));
        if (i13 != 0) {
            if (i12 <= 1) {
                return null;
            }
            List<Integer> arrayList2 = new ArrayList<>(list);
            arrayList2.removeAll(arrayList);
            boolean z10 = false;
            for (int i14 = 0; i14 < arrayList2.size(); i14++) {
                List<Integer> listQ0 = Q0(arrayList2.get(i14).intValue(), i13, arrayList2, i12 - 1);
                if (listQ0 != null) {
                    arrayList.addAll(listQ0);
                    z10 = true;
                }
            }
            if (!z10) {
                return null;
            }
        }
        return arrayList;
    }

    public final void T0(int i10) {
        q7.d.i().s("games/shutthebox/sound/pull.mp3").play();
        Y0(i10);
        Set<Integer> set = this.D.get(Integer.valueOf(i10));
        set.removeAll(this.C);
        this.E -= i10;
        this.F--;
        ArrayList arrayList = new ArrayList(set);
        if (arrayList.size() > 1) {
            b1(this.E);
            return;
        }
        if (arrayList.size() == 1) {
            Y0(((Integer) arrayList.get(0)).intValue());
        }
        if (this.C.size() >= 9) {
            c1();
        } else {
            R0();
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final List<Integer> U0() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 <= 9; i10++) {
            if (!this.C.contains(Integer.valueOf(i10))) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        return arrayList;
    }

    public final void b1(int i10) {
        for (int i11 = 1; i11 <= 9; i11++) {
            if (!this.C.contains(Integer.valueOf(i11))) {
                this.B[i11].G(true);
            }
            this.B[i11].setTouchable(Touchable.disabled);
        }
        List<Integer> listU0 = U0();
        this.D.clear();
        boolean z10 = false;
        for (int i12 = 0; i12 < listU0.size(); i12++) {
            Integer num = listU0.get(i12);
            int iIntValue = num.intValue();
            List<Integer> listQ0 = Q0(iIntValue, i10, listU0, this.F);
            if (listQ0 != null) {
                this.D.put(num, new HashSet(listQ0));
                L0(iIntValue);
                z10 = true;
            }
        }
        if (z10) {
            return;
        }
        q7.d.i().s("games/shutthebox/sound/wrong2.mp3").play();
        a1("game_over");
        this.f61921v.addAction(Actions.sequence(Actions.delay(2.0f), Actions.run(new f())));
    }

    public final void c1() {
        this.f61921v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new g())));
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        S0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "shutthebox", 4).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/shutthebox/texture/bg_shutthebox.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61921v = group;
        group.setSize(1080.0f, 1110.0f);
        this.f61921v.setTransform(false);
        this.f61921v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f61921v);
        Image image = new Image(q7.d.i().p("games/shutthebox/atlas0/box.png"));
        image.setTouchable(Touchable.disabled);
        this.f61921v.addActor(image);
        P0();
        M0();
        O0(fI, fH);
        N0(fI, fH);
    }
}
