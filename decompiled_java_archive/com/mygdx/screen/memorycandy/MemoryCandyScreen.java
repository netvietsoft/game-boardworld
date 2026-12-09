package com.mygdx.screen.memorycandy;

import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.mygdx.screen.BaseGameScreen;
/* JADX INFO: loaded from: classes5.dex */
public class MemoryCandyScreen extends BaseGameScreen {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61411v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<e> f61412w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public e f61413x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f61414y;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f61415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e f61416b;

        public a(e eVar, e eVar2) {
            this.f61415a = eVar;
            this.f61416b = eVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61415a.G();
            this.f61416b.G();
            q7.d.i().s("menu/sound/obj/sgoal.mp3").play();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MemoryCandyScreen.this.J0();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f61419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e f61420b;

        public c(e eVar, e eVar2) {
            this.f61419a = eVar;
            this.f61420b = eVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61419a.F(false);
            this.f61420b.F(false);
        }
    }

    public class d implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MemoryCandyScreen.this.q0();
                MemoryCandyScreen.this.L0();
            }
        }

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MemoryCandyScreen.this.B0(new a());
        }
    }

    public class e extends Group {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Image f61424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Image f61425b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Image f61426c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f61427d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f61428e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f61429f;

        public class a extends ClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MemoryCandyScreen f61431a;

            public a(MemoryCandyScreen memoryCandyScreen) {
                this.f61431a = memoryCandyScreen;
            }

            @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
            public void clicked(InputEvent inputEvent, float f10, float f11) {
                e eVar = e.this;
                MemoryCandyScreen.this.K0(eVar);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f61433a;

            public b(boolean z10) {
                this.f61433a = z10;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.f61424a.setVisible(!this.f61433a);
                e.this.f61425b.setVisible(this.f61433a);
            }
        }

        public class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f61435a;

            public c(boolean z10) {
                this.f61435a = z10;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f61435a) {
                    return;
                }
                e.this.setTouchable(Touchable.enabled);
            }
        }

        public e() {
            setSize(249.0f, 252.0f);
            setOrigin(1);
            Image image = new Image(q7.d.i().p("games/memorycandy/atlas0/candy.png"));
            this.f61424a = image;
            image.setSize(249.0f, 252.0f);
            addActor(image);
            Image image2 = new Image();
            this.f61425b = image2;
            image2.setVisible(false);
            addActor(image2);
            Image image3 = new Image(q7.d.i().p("games/memorycandy/atlas0/effect.png"));
            this.f61426c = image3;
            image3.setPosition(124.5f, 126.0f, 1);
            image3.setVisible(false);
            addActor(image3);
            addListener(new a(MemoryCandyScreen.this));
        }

        public void F(boolean z10) {
            q7.d.i().s("games/memorycandy/sound/flip_card.ogg").play();
            addAction(Actions.sequence(Actions.scaleTo(0.0f, 1.0f, 0.2f), Actions.run(new b(z10)), Actions.scaleTo(1.0f, 1.0f, 0.2f), Actions.run(new c(z10))));
        }

        public void G() {
            this.f61426c.setVisible(true);
            this.f61426c.getColor().f32883a = 1.0f;
            this.f61426c.addAction(Actions.sequence(Actions.repeat(3, Actions.sequence(Actions.alpha(0.6f, 0.4f), Actions.alpha(1.0f, 0.4f))), Actions.visible(false)));
        }

        public void H(String str) {
            this.f61427d = str;
            TextureRegionDrawable textureRegionDrawable = new TextureRegionDrawable(q7.d.i().p("games/memorycandy/atlas0/" + str + ".png"));
            this.f61425b.setDrawable(textureRegionDrawable);
            this.f61425b.setSize((float) textureRegionDrawable.getRegion().c(), (float) textureRegionDrawable.getRegion().b());
            this.f61425b.setPosition(124.5f, 126.0f, 1);
        }

        public void o() {
            setPosition(500.0f, 0.0f, 2);
            addAction(Actions.moveTo(this.f61428e + f.s(-50.0f, 50.0f), this.f61429f + f.s(-50.0f, 50.0f), 0.6f));
        }
    }

    public MemoryCandyScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61412w = new com.badlogic.gdx.utils.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        this.f61411v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new d())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0() {
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b();
        for (int i10 = 1; i10 <= 10; i10++) {
            bVar.a("mcard_" + i10);
            bVar.a("mcard_" + i10);
        }
        bVar.B();
        this.f61414y = 0;
        this.f61413x = null;
        int i11 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<e> bVar2 = this.f61412w;
            if (i11 >= bVar2.f33589b) {
                this.f61411v.setTouchable(Touchable.enabled);
                return;
            }
            e eVar = bVar2.get(i11);
            eVar.clearActions();
            eVar.setScale(1.0f);
            eVar.H((String) bVar.get(i11));
            eVar.f61426c.clearActions();
            eVar.f61426c.setVisible(false);
            eVar.F(false);
            eVar.o();
            i11++;
        }
    }

    public final void K0(e eVar) {
        eVar.setTouchable(Touchable.disabled);
        eVar.F(true);
        e eVar2 = this.f61413x;
        if (eVar2 == null) {
            this.f61413x = eVar;
            return;
        }
        this.f61413x = null;
        if (!eVar2.f61427d.equals(eVar.f61427d)) {
            this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new c(eVar2, eVar))));
            return;
        }
        this.f61414y += 2;
        this.f60784c.addAction(Actions.sequence(Actions.delay(0.4f), Actions.run(new a(eVar2, eVar))));
        if (this.f61414y >= 20) {
            this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new b())));
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "memorycandy", 1).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/memorycandy/texture/bg.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        float fI = this.f60783b.i();
        float fH = this.f60783b.h();
        Group group = new Group();
        this.f61411v = group;
        group.setSize(1000.0f, 1000.0f);
        this.f61411v.setPosition(fI / 2.0f, fH / 2.0f, 1);
        this.f61411v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61411v);
        float f10 = (5 * 252.0f) + (4 * 10.0f);
        for (int i10 = 0; i10 < 20; i10++) {
            int i11 = i10 / 4;
            e eVar = new e();
            float f11 = (-13.0f) + ((i10 % 4) * 259.0f);
            eVar.f61428e = f11;
            float f12 = (((f10 + 1000.0f) / 2.0f) - ((i11 + 1) * 252.0f)) - (i11 * 10.0f);
            eVar.f61429f = f12;
            eVar.setPosition(f11, f12);
            this.f61412w.a(eVar);
            this.f61411v.addActor(eVar);
        }
        L0();
    }
}
