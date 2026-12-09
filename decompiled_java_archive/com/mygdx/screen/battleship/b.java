package com.mygdx.screen.battleship;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.tiktok.util.TTConst;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[][] f61005f = {new float[]{1004.0f, 314.0f}, new float[]{1148.0f, 534.0f}, new float[]{1152.0f, 235.0f}, new float[]{1293.0f, 674.0f}, new float[]{1295.0f, 453.0f}, new float[]{1294.0f, 233.0f}, new float[]{1439.0f, 672.0f}, new float[]{1442.0f, 527.0f}, new float[]{1442.0f, 379.0f}, new float[]{1440.0f, 229.0f}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f61006g = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.mygdx.screen.battleship.a f61007a = new com.mygdx.screen.battleship.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<com.mygdx.screen.battleship.c> f61008b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Image> f61009c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Image> f61010d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.mygdx.screen.battleship.c f61011e;

    public class a extends InputListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.mygdx.screen.battleship.c f61012a;

        public a(com.mygdx.screen.battleship.c cVar) {
            this.f61012a = cVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0) {
                return false;
            }
            b.this.f61011e = this.f61012a;
            b.this.f61007a.h(this.f61012a);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.mygdx.screen.battleship.b$b, reason: collision with other inner class name */
    public class RunnableC1466b implements Runnable {
        public RunnableC1466b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.V();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.Q();
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f9.a f61016a;

        public d(f9.a aVar) {
            this.f61016a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f61007a.f60995b.size() < b.this.f61008b.size()) {
                return;
            }
            b.this.remove();
            this.f61016a.accept(b.this.f61007a);
        }
    }

    public class e extends InputListener {
        public e() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            return i10 == 0;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchDragged(InputEvent inputEvent, float f10, float f11, int i10) {
            if (i10 != 0 || b.this.f61011e == null) {
                return;
            }
            Image image = (Image) b.this.f61009c.get(b.this.f61008b.indexOf(b.this.f61011e));
            image.setPosition(f10, f11, 1);
            Vector2 vector2 = new Vector2(f10, f11);
            float height = (image.getHeight() / 2.0f) - 10.0f;
            if (b.this.f61011e.f61024d) {
                vector2.sub(height, 0.0f);
            } else {
                vector2.sub(0.0f, height);
            }
            b.this.f61011e.d((int) Math.floor((vector2.f33321x - 88.0f) / 73.0f), (int) Math.floor((vector2.f33322y - 95.0f) / 73.0f));
            b.this.S();
            if (b.this.f61007a.k(b.this.f61011e)) {
                b bVar = b.this;
                bVar.U(bVar.f61011e);
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (i10 != 0 || b.this.f61011e == null) {
                return;
            }
            b.this.S();
            if (b.this.f61007a.k(b.this.f61011e)) {
                b.this.f61007a.b(b.this.f61011e);
                b bVar = b.this;
                bVar.T(bVar.f61011e);
            } else {
                int iIndexOf = b.this.f61008b.indexOf(b.this.f61011e);
                ((Image) b.this.f61009c.get(iIndexOf)).addAction(Actions.parallel(Actions.moveTo(b.f61005f[iIndexOf][0], b.f61005f[iIndexOf][1], 0.2f), Actions.rotateTo(0.0f, 0.2f)));
                b.this.f61011e.f61024d = false;
                b.this.f61011e = null;
            }
        }
    }

    public class f implements com.mygdx.screen.battleship.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int[] f61019a;

        public f(int[] iArr) {
            this.f61019a = iArr;
        }

        @Override // com.mygdx.screen.battleship.c.b
        public boolean a(int i10, int i11) {
            List list = b.this.f61010d;
            int[] iArr = this.f61019a;
            int i12 = iArr[0];
            iArr[0] = i12 + 1;
            Image image = (Image) list.get(i12);
            image.setPosition((i10 * 73.0f) + 88.0f, (i11 * 73.0f) + 95.0f);
            image.setVisible(true);
            return false;
        }
    }

    public b(float f10, float f11, String str, f9.a<com.mygdx.screen.battleship.a> aVar) {
        setSize(f10, f11);
        n nVarP = q7.d.i().p("menu/texture/bg_brownwood.jpg");
        Actor image = new Image(nVarP);
        float fMax = Math.max(f10 / nVarP.c(), f11 / nVarP.b());
        image.setSize(nVarP.c() * fMax, nVarP.b() * fMax);
        float f12 = f10 / 2.0f;
        image.setPosition(f12, 0.0f, 4);
        addActor(image);
        Group group = new Group();
        group.setSize(1756.0f, 1019.0f);
        group.setOrigin(1);
        group.setRotation(-90.0f);
        group.setPosition(f12, f11 / 2.0f, 1);
        addActor(group);
        Image image2 = new Image(q7.d.i().p("games/battleship/texture/board.png"));
        image2.setPosition(878.0f, 509.5f, 1);
        group.addActor(image2);
        Group group2 = new Group();
        group2.setSize(1756.0f, 1019.0f);
        group2.setTransform(false);
        group.addActor(group2);
        for (int i10 = 0; i10 < 4; i10++) {
            Image image3 = new Image(q7.d.i().u());
            image3.setSize(73.0f, 73.0f);
            image3.setColor(0.0f, 1.0f, 0.0f, 0.5f);
            image3.setVisible(false);
            image3.setTouchable(Touchable.disabled);
            group2.addActor(image3);
            this.f61010d.add(image3);
        }
        int i11 = 0;
        while (true) {
            float[][] fArr = f61005f;
            if (i11 >= fArr.length) {
                R(group2);
                Label label = new Label(str + " " + f9.c.b("prepare"), new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
                label.setFontScale(1.6f);
                label.pack();
                label.setPosition(878.0f, 959.0f, 2);
                Touchable touchable = Touchable.disabled;
                label.setTouchable(touchable);
                group.addActor(label);
                o7.a aVar2 = new o7.a(q7.d.i().p("menu/atlas0/ui/btn/btn_red2.png"), 144.0f, 145.0f, new RunnableC1466b());
                Image image4 = new Image(q7.d.i().p("menu/atlas0/ui/ui_replay.png"));
                image4.setPosition(72.0f, 72.5f, 1);
                image4.setTouchable(touchable);
                aVar2.addActor(image4);
                aVar2.setPosition(878.0f, 40.0f);
                group.addActor(aVar2);
                o7.a aVarW = W("menu/atlas0/ui/btn/btn_oran1.png", TTConst.TRACK_TYPE_AUTO, new c());
                aVarW.setPosition(1028.0f, 40.0f);
                group.addActor(aVarW);
                o7.a aVarW2 = W("menu/atlas0/ui/btn/btn_green1.png", "next", new d(aVar));
                aVarW2.setPosition(1328.0f, 40.0f);
                group.addActor(aVarW2);
                return;
            }
            int[] iArr = f61006g;
            com.mygdx.screen.battleship.c cVar = new com.mygdx.screen.battleship.c(iArr[i11]);
            this.f61008b.add(cVar);
            Image image5 = new Image(q7.d.i().p("games/battleship/atlas0/bl" + (iArr[i11] - 1) + ".png"));
            image5.setOrigin(1);
            float[] fArr2 = fArr[i11];
            image5.setPosition(fArr2[0], fArr2[1]);
            image5.addListener(new a(cVar));
            this.f61009c.add(image5);
            group2.addActor(image5);
            i11++;
        }
    }

    private o7.a W(String str, String str2, Runnable runnable) {
        n nVarP = q7.d.i().p(str);
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), runnable);
        Label label = new Label(f9.c.b(str2), new Label.LabelStyle(q7.d.i().h("font"), Color.WHITE));
        label.setFontScale(1.3f);
        label.pack();
        label.setPosition(nVarP.c() / 2.0f, nVarP.b() / 2.0f, 1);
        label.setTouchable(Touchable.disabled);
        aVar.addActor(label);
        aVar.K(0.8f);
        return aVar;
    }

    public final void Q() {
        this.f61011e = null;
        this.f61007a.e();
        this.f61007a.d(new ArrayList(this.f61008b));
        for (int i10 = 0; i10 < this.f61008b.size(); i10++) {
            T(this.f61008b.get(i10));
        }
    }

    public final void R(Group group) {
        group.addListener(new e());
    }

    public final void S() {
        for (int i10 = 0; i10 < this.f61010d.size(); i10++) {
            this.f61010d.get(i10).setVisible(false);
        }
    }

    public final void T(com.mygdx.screen.battleship.c cVar) {
        Image image = this.f61009c.get(this.f61008b.indexOf(cVar));
        boolean z10 = cVar.f61024d;
        int i10 = cVar.f61022b;
        image.setPosition((((cVar.f61022b * 73.0f) + ((z10 ? i10 + cVar.f61021a : i10 + 1) * 73.0f)) / 2.0f) + 88.0f, (((cVar.f61023c * 73.0f) + ((z10 ? cVar.f61023c + 1 : cVar.f61023c + cVar.f61021a) * 73.0f)) / 2.0f) + 95.0f, 1);
        image.setRotation(cVar.f61024d ? 90.0f : 0.0f);
    }

    public final void U(com.mygdx.screen.battleship.c cVar) {
        cVar.b(new f(new int[]{0}));
    }

    public final void V() {
        com.mygdx.screen.battleship.c cVar = this.f61011e;
        if (cVar == null) {
            return;
        }
        cVar.f61024d = !cVar.f61024d;
        this.f61007a.h(cVar);
        if (!this.f61007a.k(this.f61011e)) {
            com.mygdx.screen.battleship.c cVar2 = this.f61011e;
            cVar2.f61024d = !cVar2.f61024d;
        }
        this.f61007a.b(this.f61011e);
        T(this.f61011e);
    }
}
