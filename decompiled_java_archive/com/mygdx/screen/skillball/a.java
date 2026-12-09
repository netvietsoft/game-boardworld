package com.mygdx.screen.skillball;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import o7.g;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends o7.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f61998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f61999f;

    /* JADX INFO: renamed from: com.mygdx.screen.skillball.a$a, reason: collision with other inner class name */
    public class RunnableC1488a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f62000a;

        public RunnableC1488a(b bVar) {
            this.f62000a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            this.f62000a.a(a.this.f61998e.f68800k, a.this.f61999f.f68800k);
        }
    }

    public interface b {
        void a(int i10, int i11);
    }

    public a(float f10, float f11, b bVar) {
        super(f10, f11, f10, f11);
        g gVar = new g("player", 1, 5, 5, 0.0f);
        this.f61998e = gVar;
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        gVar.H(f12, 200.0f + f13);
        this.f68777a.addActor(gVar);
        g gVar2 = new g("amount", 1, 3, 3, 0.2f);
        this.f61999f = gVar2;
        gVar2.H(f12, f13);
        this.f68777a.addActor(gVar2);
        n nVarP = d.i().p("menu/atlas0/ui/btn/btn_green3.png");
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), new RunnableC1488a(bVar));
        Image image = new Image(d.i().p("menu/atlas0/ui/ui_start.png"));
        image.setPosition((nVarP.c() / 2.0f) + 10.0f, nVarP.b() / 2.0f, 1);
        image.setTouchable(Touchable.disabled);
        aVar.addActor(image);
        aVar.setPosition(f12, 500.0f, 1);
        this.f68777a.addActor(aVar);
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
    }

    @Override // o7.b
    public void show(Stage stage) {
        super.show(stage);
        this.f68777a.clearActions();
        this.f68777a.setScale(1.0f);
        this.f61998e.J();
        this.f61999f.J();
    }
}
