package com.mygdx.screen.bigcatch;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.f;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.utils.b;
import com.mygdx.screen.BaseGameScreen;
import d3.g;

/* JADX INFO: loaded from: classes5.dex */
public class BigCatchScreen extends BaseGameScreen {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final float[][] f61027z = {new float[]{339.0f, 1292.0f}, new float[]{22.0f, 1184.0f}, new float[]{701.0f, 1179.0f}, new float[]{350.0f, 1006.0f}, new float[]{18.0f, 889.0f}, new float[]{695.0f, 884.0f}, new float[]{360.0f, 690.0f}, new float[]{33.0f, 582.0f}, new float[]{671.0f, 575.0f}, new float[]{357.0f, 371.0f}, new float[]{38.0f, 245.0f}, new float[]{695.0f, 230.0f}};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61028v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ShapeRenderer f61029w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b<v7.a> f61030x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f61031y;

    public class a implements Runnable {

        /* JADX INFO: renamed from: com.mygdx.screen.bigcatch.BigCatchScreen$a$a, reason: collision with other inner class name */
        public class RunnableC1467a implements Runnable {
            public RunnableC1467a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BigCatchScreen.this.q0();
                BigCatchScreen.this.K0();
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BigCatchScreen.this.B0(new RunnableC1467a());
        }
    }

    public BigCatchScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61030x = new b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0() {
        this.f61031y = false;
        b.C0105b<v7.a> it = this.f61030x.iterator();
        while (it.hasNext()) {
            v7.a next = it.next();
            next.reset();
            next.Q(f.u(2, 6));
        }
        b<v7.a> bVar = this.f61030x;
        bVar.get(f.u(0, bVar.f33589b - 1)).Q(7);
        this.f61028v.setTouchable(Touchable.childrenOnly);
    }

    public void H0() {
        if (this.f61031y) {
            return;
        }
        this.f61028v.setTouchable(Touchable.childrenOnly);
    }

    public void I0() {
        this.f61028v.setTouchable(Touchable.disabled);
    }

    public void J0() {
        if (this.f61031y) {
            return;
        }
        this.f61031y = true;
        this.f60784c.addAction(Actions.sequence(Actions.delay(1.0f), Actions.run(new a())));
    }

    @Override // com.mygdx.screen.a
    public void U() {
        this.f61029w.dispose();
    }

    @Override // com.mygdx.screen.a, d3.l
    public void e(float f10) {
        g.f64393g.n(1024);
        super.e(f10);
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        K0();
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new r7.f(this.f60783b.i(), this.f60783b.h(), "bigcatch", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/bigcatch/atlas0/bg.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        this.f61029w = new ShapeRenderer();
        Group group = new Group();
        this.f61028v = group;
        group.setSize(1000.0f, 1920.0f);
        this.f61028v.setPosition(this.f60783b.i() / 2.0f, 0.0f, 4);
        this.f61028v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61028v);
        int i10 = 0;
        while (true) {
            float[][] fArr = f61027z;
            if (i10 >= fArr.length) {
                return;
            }
            float[] fArr2 = fArr[i10];
            v7.a aVar = new v7.a(this, "games/bigcatch/atlas0/", i10, fArr2[0], fArr2[1], this.f61029w);
            this.f61028v.addActor(aVar);
            this.f61030x.a(aVar);
            i10++;
        }
    }
}
