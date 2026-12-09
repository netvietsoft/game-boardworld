package com.mygdx.screen.memocard;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class MemoCardScreen extends BaseGameScreen {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61384v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<e> f61385w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e f61386x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f61387y;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f61388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e f61389b;

        public a(e eVar, e eVar2) {
            this.f61388a = eVar;
            this.f61389b = eVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61388a.G();
            this.f61389b.G();
            q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MemoCardScreen.this.J0();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f61392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e f61393b;

        public c(e eVar, e eVar2) {
            this.f61392a = eVar;
            this.f61393b = eVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61392a.F(false);
            this.f61393b.F(false);
        }
    }

    public class d implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MemoCardScreen.this.q0();
                MemoCardScreen.this.L0();
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MemoCardScreen.this.B0(new a());
        }
    }

    public class e extends Group {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Image f61397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Image f61398b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Image f61399c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Image f61400d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f61401e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f61402f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f61403g;

        public class a extends ClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MemoCardScreen f61405a;

            public a(MemoCardScreen memoCardScreen) {
                this.f61405a = memoCardScreen;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                e eVar = e.this;
                MemoCardScreen.this.K0(eVar);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f61407a;

            public b(boolean z10) {
                this.f61407a = z10;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f61397a.setVisible(!this.f61407a);
                e.this.f61398b.setVisible(this.f61407a);
                e.this.f61399c.setVisible(this.f61407a);
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f61409a;

            public c(boolean z10) {
                this.f61409a = z10;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f61409a) {
                    return;
                }
                e.this.setTouchable(Touchable.enabled);
            }
        }

        public e() {
            setSize(175.0f, 239.0f);
            setOrigin(1);
            Image image = new Image(q7.d.i().p("games/memocard/atlas0/card_back.png"));
            this.f61397a = image;
            image.setSize(175.0f, 239.0f);
            addActor(image);
            Image image2 = new Image(q7.d.i().p("games/memocard/atlas0/card_blank.png"));
            this.f61398b = image2;
            image2.setSize(175.0f, 239.0f);
            image2.setVisible(false);
            addActor(image2);
            Image image3 = new Image();
            this.f61399c = image3;
            image3.setVisible(false);
            addActor(image3);
            Image image4 = new Image(q7.d.i().p("games/memocard/texture/card_glow.png"));
            this.f61400d = image4;
            image4.setPosition(87.5f, 119.5f, 1);
            image4.setVisible(false);
            addActor(image4);
            addListener(new a(MemoCardScreen.this));
        }

        public void F(boolean z10) {
            q7.d.i().s("games/memocard/sound/flip_card.ogg").play();
            addAction(Actions.sequence(Actions.scaleTo(0.0f, 1.0f, 0.2f), Actions.run(new b(z10)), Actions.scaleTo(1.0f, 1.0f, 0.2f), Actions.run(new c(z10))));
        }

        public void G() {
            this.f61400d.setVisible(true);
            this.f61400d.getColor().f32883a = 1.0f;
            this.f61400d.addAction(Actions.sequence(Actions.repeat(3, Actions.sequence(Actions.alpha(0.6f, 0.4f), Actions.alpha(1.0f, 0.4f))), Actions.visible(false)));
        }

        public void H(String str) {
            this.f61401e = str;
            TextureRegionDrawable textureRegionDrawable = new TextureRegionDrawable(q7.d.i().p("games/memocard/atlas0/" + str + ".png"));
            this.f61399c.setDrawable(textureRegionDrawable);
            this.f61399c.setSize((float) textureRegionDrawable.getRegion().c(), (float) textureRegionDrawable.getRegion().b());
            this.f61399c.setPosition(87.5f, 119.5f, 1);
        }

        public void o() {
            setPosition(500.0f, 0.0f, 2);
            addAction(Actions.moveTo(this.f61402f, this.f61403g, 0.6f));
        }
    }

    public MemoCardScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61385w = new com.badlogic.gdx.utils.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        this.f61384v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0() {
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b();
        for (int i10 = 1; i10 <= 15; i10++) {
            bVar.a("mcard_" + i10);
            bVar.a("mcard_" + i10);
        }
        bVar.B();
        this.f61387y = 0;
        this.f61386x = null;
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<e> bVar2 = this.f61385w;
            if (i11 >= bVar2.f33589b) {
                this.f61384v.setTouchable(Touchable.enabled);
                return;
            }
            e eVar = bVar2.get(i11);
            eVar.clearActions();
            eVar.setScale(1.0f);
            eVar.H((String) bVar.get(i11));
            eVar.f61400d.clearActions();
            eVar.f61400d.setVisible(false);
            eVar.F(false);
            eVar.o();
            i11++;
        }
    }

    public final void K0(e eVar) {
        eVar.setTouchable(Touchable.disabled);
        eVar.F(true);
        e eVar2 = this.f61386x;
        if (eVar2 == null) {
            this.f61386x = eVar;
            return;
        }
        this.f61386x = null;
        if (!eVar2.f61401e.equals(eVar.f61401e)) {
            this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(eVar2, eVar))));
            return;
        }
        this.f61387y += 2;
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new a(eVar2, eVar))));
        if (this.f61387y >= 30) {
            this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new b())));
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "memocard", "memorycard", 1).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61384v = group;
        group.setSize(1000.0f, 1000.0f);
        this.f61384v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f61384v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61384v);
        float f10 = 5 * 239.0f;
        for (int i10 = 0; i10 < 30; i10++) {
            e eVar = new e();
            float f11 = (-25.0f) + ((i10 % 6) * 175.0f);
            eVar.f61402f = f11;
            float f12 = ((f10 + 1000.0f) / 2.0f) - (((i10 / 6) + 1) * 239.0f);
            eVar.f61403g = f12;
            eVar.setPosition(f11, f12);
            this.f61385w.a(eVar);
            this.f61384v.addActor(eVar);
        }
        L0();
    }
}
