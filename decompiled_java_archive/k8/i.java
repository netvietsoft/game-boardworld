package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.mygdx.screen.monopoly.MonopolyScreen;

/* JADX INFO: loaded from: classes5.dex */
public class i extends o7.b {

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66787a;

        public a(Runnable runnable) {
            this.f66787a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.hide();
            Runnable runnable = this.f66787a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f66789a;

        public b(Runnable runnable) {
            this.f66789a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.hide();
            Runnable runnable = this.f66789a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public i(float f10, float f11, MonopolyScreen monopolyScreen, int i10, int i11, com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar, com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar2, int i12, int i13, Runnable runnable, Runnable runnable2) {
        super(f10, f11, 931.0f, 1256.0f);
        com.mygdx.screen.monopoly.i.a(this.f68777a, "offer");
        com.mygdx.screen.monopoly.i.c(this.f68777a, 354.0f, 75.0f);
        Group groupF = h.f(i10);
        groupF.setPosition(168.0f, 1035.0f);
        this.f68777a.addActor(groupF);
        Group groupF2 = h.f(i11);
        groupF2.setPosition(549.0f, 1037.0f);
        this.f68777a.addActor(groupF2);
        I(90.0f, 520.0f, bVar);
        I(498.0f, 520.0f, bVar2);
        this.f68777a.addActor(J("send", i12, 102.0f, 237.0f));
        this.f68777a.addActor(J("ask", i13, 489.0f, 237.0f));
        o7.a aVarB = h.b("accept", "btn_green1", new a(runnable));
        aVarB.setPosition(124.0f, 75.0f);
        this.f68777a.addActor(aVarB);
        o7.a aVarB2 = h.b("decline", "btn_oran1", new b(runnable2));
        aVarB2.setPosition(589.0f, 75.0f);
        this.f68777a.addActor(aVarB2);
        com.mygdx.screen.monopoly.i.b(this.f68777a, "offer_ask");
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    public final void I(float f10, float f11, com.badlogic.gdx.utils.b<com.mygdx.screen.monopoly.f> bVar) {
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/card/slot_cash.png"));
        image.setSize(350.0f, 500.0f);
        image.setPosition(f10, f11);
        this.f68777a.addActor(image);
        Table table = new Table();
        for (int i10 = 0; i10 < bVar.f33589b; i10++) {
            table.add(new com.mygdx.screen.monopoly.c(bVar.get(i10).f61615a)).size(320.0f, 426.0f).spaceBottom(10.0f).row();
        }
        ScrollPane scrollPane = new ScrollPane(table);
        scrollPane.setSize(350.0f, 500.0f);
        scrollPane.setPosition(f10, f11);
        scrollPane.setScrollingDisabled(true, false);
        this.f68777a.addActor(scrollPane);
    }

    public final Group J(String str, int i10, float f10, float f11) {
        Group group = new Group();
        group.setSize(350.0f, 250.0f);
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/card/slot_cash.png"));
        image.setSize(350.0f, 250.0f);
        group.addActor(image);
        Group groupC = h.c(i10);
        groupC.setPosition(175.0f, 125.0f, 2);
        group.addActor(groupC);
        Label label = new Label(f9.c.b(str), new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("ffff66ff")));
        label.setSize(120.0f, 40.0f);
        label.setPosition(175.0f, 145.0f, 4);
        group.addActor(label);
        group.setPosition(f10, f11);
        group.setTouchable(Touchable.disabled);
        return group;
    }

    @Override // o7.b
    public void o(Group group, float f10, float f11) {
    }
}
