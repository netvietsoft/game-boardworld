package com.mygdx.screen.six0;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.SequenceAction;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.BaseGameScreen;
import java.util.List;
import q7.d;
import r7.f;

/* JADX INFO: loaded from: classes5.dex */
public class SixScreen extends BaseGameScreen {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Group f61966v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final w8.b[][] f61967w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final w8.a f61968x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f61969y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f61970z;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GridPoint2 f61971a;

        public a(GridPoint2 gridPoint2) {
            this.f61971a = gridPoint2;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            SixScreen.this.K0(this.f61971a);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w8.b f61973a;

        public b(w8.b bVar) {
            this.f61973a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f61973a.o();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f61975a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SixScreen.this.q0();
                SixScreen.this.L0();
            }
        }

        public c(int i10) {
            this.f61975a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SixScreen.this.D0(this.f61975a, "games/six0/atlas0/piece" + Math.max(1, this.f61975a) + ".png", 0.4f, new a());
        }
    }

    public SixScreen(com.mygdx.b bVar) {
        super(bVar);
        this.f61967w = new w8.b[13][];
        this.f61968x = new w8.a();
    }

    private void I0() {
        Group group = this.f61966v;
        if (group == null) {
            return;
        }
        group.setPosition(this.f60783b.i() / 2.0f, this.f60783b.h() / 2.0f, 1);
    }

    private void J0() {
        List<GridPoint2> listD = this.f61968x.d();
        if (listD != null || this.f61968x.h()) {
            this.f61970z = true;
            this.f61966v.setTouchable(Touchable.disabled);
            int iF = listD != null ? this.f61968x.f(listD.get(0)) : 0;
            SequenceAction sequenceActionSequence = Actions.sequence();
            if (listD != null) {
                d.i().s("menu/sound/obj/completed.mp3").play();
                for (GridPoint2 gridPoint2 : listD) {
                    sequenceActionSequence.addAction(Actions.run(new b(this.f61967w[gridPoint2.f33310y][gridPoint2.f33309x])));
                    sequenceActionSequence.addAction(Actions.delay(0.1f));
                }
            }
            sequenceActionSequence.addAction(Actions.delay(0.4f));
            sequenceActionSequence.addAction(Actions.run(new c(iF)));
            this.f60784c.addAction(sequenceActionSequence);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0() {
        this.f61970z = false;
        this.f61969y = 0;
        this.f61968x.m();
        for (w8.b[] bVarArr : this.f61967w) {
            for (w8.b bVar : bVarArr) {
                bVar.reset();
            }
        }
        this.f61966v.setTouchable(Touchable.childrenOnly);
    }

    public final void K0(GridPoint2 gridPoint2) {
        if (this.f61970z || !this.f61968x.a(gridPoint2)) {
            return;
        }
        int i10 = this.f61969y + 1;
        this.f61968x.l(gridPoint2, i10);
        this.f61967w[gridPoint2.f33310y][gridPoint2.f33309x].F(i10);
        this.f61969y = (this.f61969y + 1) % 2;
        J0();
    }

    @Override // com.mygdx.screen.a
    public void U() {
    }

    @Override // com.mygdx.screen.a, d3.l
    public void b(int i10, int i11) {
        super.b(i10, i11);
        I0();
    }

    @Override // com.mygdx.screen.BaseGameScreen, com.mygdx.screen.a
    public void h0() {
        super.h0();
        L0();
    }

    @Override // com.mygdx.screen.a
    public boolean j0() {
        return false;
    }

    @Override // com.mygdx.screen.a
    public void p0() {
        new f(this.f60783b.i(), this.f60783b.h(), "six0", 2).show(this.f60784c);
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public String x0() {
        return "games/six0/texture/bg.jpg";
    }

    @Override // com.mygdx.screen.BaseGameScreen
    public void y0() {
        Group group = new Group();
        this.f61966v = group;
        group.setSize(1000.0f, 1785.0f);
        I0();
        this.f61966v.setTouchable(Touchable.disabled);
        this.f60784c.addActor(this.f61966v);
        for (int i10 = 0; i10 < 13; i10++) {
            int iC = w8.a.c(i10);
            this.f61967w[i10] = new w8.b[iC];
            float f10 = (1000.0f - (iC * 150.3f)) / 2.0f;
            float f11 = (i10 * 133.0f) + 9.450005f;
            for (int i11 = 0; i11 < iC; i11++) {
                GridPoint2 gridPoint2 = new GridPoint2(i11, i10);
                w8.b bVar = new w8.b("games/six0/atlas0/", (i11 * 150.3f) + f10, f11);
                bVar.addListener(new a(gridPoint2));
                this.f61966v.addActor(bVar);
                this.f61967w[i10][i11] = bVar;
            }
        }
    }
}
