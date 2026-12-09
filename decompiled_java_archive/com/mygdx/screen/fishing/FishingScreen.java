package com.mygdx.screen.fishing;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.utils.b;
import com.mygdx.screen.BaseGameScreen;
import q7.d;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class FishingScreen extends BaseGameScreen {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final float[][] f61178z = {new float[]{152.0f, 634.0f}, new float[]{159.0f, 520.0f}, new float[]{168.0f, 396.0f}, new float[]{336.0f, 763.0f}, new float[]{341.0f, 639.0f}, new float[]{346.0f, 512.0f}, new float[]{353.0f, 389.0f}, new float[]{353.0f, 270.0f}, new float[]{530.0f, 774.0f}, new float[]{537.0f, 650.0f}, new float[]{544.0f, 516.0f}, new float[]{555.0f, 392.0f}, new float[]{556.0f, 266.0f}, new float[]{725.0f, 687.0f}, new float[]{744.0f, 560.0f}, new float[]{769.0f, 430.0f}};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61179v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final b<a8.b> f61180w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f61181x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f61182y;

    public class a implements Runnable {

        /* JADX INFO: renamed from: com.mygdx.screen.fishing.FishingScreen$a$a, reason: collision with other inner class name */
        public class RunnableC1471a implements Runnable {
            public RunnableC1471a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FishingScreen.this.q0();
                FishingScreen.this.I0();
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FishingScreen.this.B0(new RunnableC1471a());
        }
    }

    public FishingScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61180w = new b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0() {
        this.f61182y = false;
        b<a8.b> bVar = this.f61180w;
        this.f61181x = bVar.f33589b;
        b.C0105b<a8.b> it = bVar.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        this.f61179v.setTouchable(Touchable.childrenOnly);
    }

    public void H0() {
        int i10 = this.f61181x - 1;
        this.f61181x = i10;
        if (i10 > 0 || this.f61182y) {
            return;
        }
        this.f61182y = true;
        this.f61179v.setTouchable(Touchable.disabled);
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new a())));
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        I0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "fishing", 1).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/fishing/texture/bg_fishing.png";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61179v = group;
        group.setSize(1050.0f, 996.0f);
        this.f61179v.setPosition(this.f60783b.i() / 2.0f, 200.0f, 4);
        Group group2 = this.f61179v;
        Touchable touchable = Touchable.disabled;
        group2.setTouchable(touchable);
        this.f60784c.addActor(this.f61179v);
        Image image = new Image(d.i().p("games/fishing/atlas0/ban_cau.png"));
        image.setTouchable(touchable);
        this.f61179v.addActor(image);
        for (float[] fArr : f61178z) {
            a8.b bVar = new a8.b(this, "games/fishing/atlas0/", fArr[0], fArr[1]);
            this.f61179v.addActor(bVar);
            this.f61180w.a(bVar);
        }
    }
}
