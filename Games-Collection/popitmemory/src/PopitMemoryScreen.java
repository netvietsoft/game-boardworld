package com.mygdx.screen.popitmemory;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.BaseGameScreen;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class PopitMemoryScreen extends BaseGameScreen {
    public static final float[][] B = {new float[]{353.0f, 115.0f}, new float[]{642.0f, 117.0f}, new float[]{936.0f, 119.0f}, new float[]{225.0f, 323.0f}, new float[]{504.0f, 330.0f}, new float[]{765.0f, 324.0f}, new float[]{1027.0f, 341.0f}, new float[]{353.0f, 531.0f}, new float[]{605.0f, 557.0f}, new float[]{865.0f, 543.0f}};
    public boolean A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61848v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final List<r8.a> f61849w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<r8.a> f61850x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f61851y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f61852z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r8.a f61853a;

        public a(r8.a aVar) {
            this.f61853a = aVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            PopitMemoryScreen.this.R0(this.f61853a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopitMemoryScreen.this.Q0();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r8.a f61856a;

        public c(r8.a aVar) {
            this.f61856a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61856a.d();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopitMemoryScreen.this.Q0();
            PopitMemoryScreen.this.f61848v.setTouchable(Touchable.enabled);
        }
    }

    public class e implements Runnable {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                PopitMemoryScreen.this.q0();
                PopitMemoryScreen.this.T0();
            }
        }

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopitMemoryScreen.this.z0();
            new r8.b(PopitMemoryScreen.this.f60783b.i(), PopitMemoryScreen.this.f60783b.h(), PopitMemoryScreen.this.f60782a, new a()).show(PopitMemoryScreen.this.f60784c);
        }
    }

    public PopitMemoryScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61849w = new ArrayList();
        this.f61850x = new ArrayList();
    }

    private void O0() {
        this.A = true;
        this.f61848v.clearActions();
        this.f61848v.setTouchable(Touchable.disabled);
        q7.d.i().s("menu/sound/obj/wrong.mp3").play();
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new e())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0() {
        Iterator<r8.a> it = this.f61849w.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
    }

    private void S0() {
        this.f61848v.setTouchable(Touchable.disabled);
        SequenceAction sequenceActionSequence = Actions.sequence(Actions.delay(0.6f), Actions.run(new b()), Actions.delay(0.6f));
        Iterator<r8.a> it = this.f61850x.iterator();
        while (it.hasNext()) {
            sequenceActionSequence.addAction(Actions.run(new c(it.next())));
            sequenceActionSequence.addAction(Actions.delay(0.4f));
        }
        sequenceActionSequence.addAction(Actions.run(new d()));
        this.f61848v.clearActions();
        this.f61848v.addAction(sequenceActionSequence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() {
        this.A = false;
        this.f61851y = 2;
        q7.d.i().s("menu/sound/obj/ready.mp3").play();
        P0();
    }

    public final void P0() {
        this.f61851y = Math.min(this.f61851y + 1, this.f61849w.size());
        Collections.shuffle(this.f61849w);
        this.f61850x.clear();
        this.f61850x.addAll(this.f61849w.subList(0, this.f61851y));
        this.f61852z = 0;
        S0();
    }

    public final void R0(r8.a aVar) {
        if (this.A) {
            return;
        }
        if (aVar != this.f61850x.get(this.f61852z)) {
            O0();
            return;
        }
        aVar.o();
        int i10 = this.f61852z + 1;
        this.f61852z = i10;
        if (i10 >= this.f61850x.size()) {
            P0();
        }
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        T0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "popitmemory", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "menu/texture/bg_brownwood.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61848v = group;
        group.setSize(1510.0f, 1080.0f);
        this.f61848v.setOrigin(1);
        this.f61848v.setRotation(-90.0f);
        this.f61848v.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
        Group group2 = this.f61848v;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.f60784c.addActor(this.f61848v);
        Image image = new Image(q7.d.i().p("games/popitmemory/atlas0/machine.png"));
        image.setTouchable(touchable);
        this.f61848v.addActor(image);
        for (float[] fArr : B) {
            r8.a aVar = new r8.a("games/popitmemory/atlas0/", fArr[0], fArr[1]);
            aVar.addListener(new a(aVar));
            this.f61848v.addActor(aVar);
            this.f61849w.add(aVar);
        }
    }
}
