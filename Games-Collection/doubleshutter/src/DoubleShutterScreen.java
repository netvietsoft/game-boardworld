package com.mygdx.screen.doubleshutter;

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
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class DoubleShutterScreen extends BaseGameScreen {
    public o7.a A;
    public float B;
    public float C;
    public final z7.a[][] D;
    public int E;
    public boolean F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61158v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Group f61159w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Label f61160x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Image f61161y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Image f61162z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61164b;

        public a(int i10, int i11) {
            this.f61163a = i10;
            this.f61164b = i11;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            DoubleShutterScreen.this.Y0(this.f61163a, this.f61164b);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DoubleShutterScreen.this.V0();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61168b;

        public c(int i10, int i11) {
            this.f61167a = i10;
            this.f61168b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            DoubleShutterScreen.this.X0(this.f61167a + this.f61168b);
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61171b;

        public d(Image image, int i10) {
            this.f61170a = image;
            this.f61171b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            DoubleShutterScreen.this.Z0(this.f61170a, "dice_ani_" + this.f61171b);
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f61173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f61174b;

        public e(Image image, int i10) {
            this.f61173a = image;
            this.f61174b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            DoubleShutterScreen.this.Z0(this.f61173a, "dice_" + this.f61174b);
        }
    }

    public class f implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DoubleShutterScreen.this.q0();
                DoubleShutterScreen.this.b1();
            }
        }

        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DoubleShutterScreen.this.B0(new a());
        }
    }

    public DoubleShutterScreen(com.mygdx.b bVar) {
        super(bVar);
        this.D = (z7.a[][]) Array.newInstance((Class<?>) z7.a.class, 2, 10);
    }

    private void L0() {
        this.f61161y = S0(400.0f);
        this.f61162z = S0(680.0f);
    }

    private void M0(float f10, float f11) {
        Group group = new Group();
        this.f61159w = group;
        group.setSize(f10, 200.0f);
        this.f61159w.setTransform(false);
        this.f61159w.setTouchable(Touchable.disabled);
        this.f61159w.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
        this.f61159w.setVisible(false);
        float[][] fArr = {new float[]{20.0f, 0.0f}, new float[]{150.0f, 25.0f}, new float[]{20.0f, 180.0f}};
        for (int i10 = 0; i10 < 3; i10++) {
            float[] fArr2 = fArr[i10];
            Image image = new Image(q7.d.i().u());
            image.setSize(f10, fArr2[0]);
            image.setPosition(0.0f, fArr2[1]);
            image.setColor(Color.valueOf("000000b2"));
            this.f61159w.addActor(image);
        }
        Label label = new Label("", new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        this.f61160x = label;
        label.setFontScale(2.0f);
        this.f61160x.setAlignment(1);
        this.f61159w.addActor(this.f61160x);
        this.f60784c.addActor(this.f61159w);
    }

    private void N0() {
        n nVarP = q7.d.i().p("menu/atlas0/ui/btn/btn_green3.png");
        this.A = new o7.a(nVarP, nVarP.c(), nVarP.b(), new b());
        Label label = new Label(f9.c.b("roll"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        this.A.addActor(label);
        this.A.setPosition(540.0f, 0.0f, 4);
        this.B = this.A.getX();
        this.C = this.A.getY();
        this.f61158v.addActor(this.A);
    }

    private void R0() {
        this.F = true;
        for (int i10 = 0; i10 < 2; i10++) {
            for (int i11 = 1; i11 <= 9; i11++) {
                this.D[i10][i11].H();
            }
        }
        this.A.setVisible(false);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new f())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0() {
        this.A.setVisible(false);
        int iU = com.badlogic.gdx.math.f.u(1, 6);
        int iU2 = com.badlogic.gdx.math.f.u(1, 6);
        q7.d.i().s("games/doubleshutter/sound/diceshake.mp3").play();
        W0(this.f61161y, iU);
        W0(this.f61162z, iU2);
        this.f61158v.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(iU, iU2))));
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

    private void a1(String str) {
        this.f61160x.setText(f9.c.b(str));
        this.f61160x.pack();
        this.f61160x.setPosition(this.f61159w.getWidth() / 2.0f, 100.0f, 1);
        this.f61159w.clearActions();
        this.f61159w.getColor().f32883a = 0.0f;
        this.f61159w.setVisible(true);
        this.f61159w.addAction(Actions.sequence(Actions.alpha(1.0f, 0.8f), Actions.delay(1.0f), Actions.alpha(0.0f, 0.4f), Actions.visible(false)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1() {
        this.F = false;
        for (int i10 = 0; i10 < 2; i10++) {
            for (int i11 = 1; i11 <= 9; i11++) {
                this.D[i10][i11].reset();
            }
        }
        T0();
    }

    public final void O0(int i10, float f10) {
        float f11 = (f10 - 250.0f) + 25.0f;
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = i10 == 0 ? i11 + 1 : 9 - i11;
            boolean z10 = true;
            if (i10 != 1) {
                z10 = false;
            }
            z7.a aVar = new z7.a("games/doubleshutter/atlas0/", i12, z10);
            aVar.setPosition(63.0f + (i11 * 106.0f), f11);
            aVar.G();
            aVar.setTouchable(Touchable.disabled);
            aVar.addListener(new a(i10, i12));
            this.f61158v.addActor(aVar);
            this.D[i10][i12] = aVar;
        }
    }

    public final int P0() {
        int i10 = 0;
        for (int i11 = 0; i11 < 2; i11++) {
            for (int i12 = 1; i12 <= 9; i12++) {
                this.D[i11][i12].H();
            }
            Set<Integer> setU0 = U0(i11, this.E);
            Iterator<Integer> it = setU0.iterator();
            while (it.hasNext()) {
                this.D[i11][it.next().intValue()].I();
            }
            if (setU0.isEmpty()) {
                i10++;
            }
        }
        return i10;
    }

    public final void Q0(List<Integer> list, int i10, int i11, List<Integer> list2, Set<Integer> set) {
        List<Integer> list3;
        List<Integer> list4;
        Set<Integer> set2;
        if (i10 == 0) {
            set.addAll(list2);
            return;
        }
        while (i11 < list.size()) {
            if (list.get(i11).intValue() > i10) {
                list3 = list;
                list4 = list2;
                set2 = set;
            } else {
                list2.add(list.get(i11));
                list3 = list;
                list4 = list2;
                set2 = set;
                Q0(list3, i10 - list.get(i11).intValue(), i11 + 1, list4, set2);
                list4.remove(list4.size() - 1);
            }
            i11++;
            list = list3;
            list2 = list4;
            set = set2;
        }
    }

    public final Image S0(float f10) {
        Image image = new Image(q7.d.i().p("menu/atlas0/xingau/dice_1.png"));
        image.setOrigin(1);
        image.setPosition(f10, 531.5f, 1);
        image.setTouchable(Touchable.disabled);
        this.f61158v.addActor(image);
        return image;
    }

    public final void T0() {
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                this.A.setVisible(true);
                this.A.setTouchable(Touchable.enabled);
                this.A.clearActions();
                this.A.setPosition(this.B, (-this.f61158v.getY()) - this.A.getHeight());
                this.A.addAction(Actions.moveTo(this.B, this.C, 0.6f));
                return;
            }
            for (int i11 = 1; i11 <= 9; i11++) {
                this.D[i10][i11].H();
            }
            i10++;
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    public final Set<Integer> U0(int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        for (int i12 = 1; i12 <= 9; i12++) {
            if (this.D[i10][i12].F()) {
                arrayList.add(Integer.valueOf(i12));
            }
        }
        HashSet hashSet = new HashSet();
        Q0(arrayList, i11, 0, new ArrayList(), hashSet);
        return hashSet;
    }

    public final void X0(int i10) {
        this.E = i10;
        if (P0() >= 2) {
            q7.d.i().s("menu/sound/obj/wrong.mp3").play();
            a1("game_over");
            R0();
        }
    }

    public final void Y0(int i10, int i11) {
        if (this.F) {
            return;
        }
        this.E -= i11;
        this.D[i10][i11].o();
        if (P0() >= 2) {
            T0();
        }
        if (i10 == 0) {
            this.D[1][10 - i11].K();
        }
    }

    public final void Z0(Image image, String str) {
        image.setDrawable(new TextureRegionDrawable(q7.d.i().p("menu/atlas0/xingau/" + str + ".png")));
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        b1();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "doubleshutter", 4).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/doubleshutter/texture/bg_shutthebox.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61158v = group;
        group.setSize(1080.0f, 1363.0f);
        this.f61158v.setTransform(false);
        this.f61158v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f60784c.addActor(this.f61158v);
        Image image = new Image(q7.d.i().p("games/doubleshutter/atlas0/box_dbl.png"));
        image.setTouchable(Touchable.disabled);
        this.f61158v.addActor(image);
        O0(1, 1333.0f);
        O0(0, 1243.0f);
        L0();
        N0();
        M0(fI, fH);
    }
}
