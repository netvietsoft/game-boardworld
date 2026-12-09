package r7;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

/* JADX INFO: loaded from: classes5.dex */
public class h extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f70607g = {"com.goh.chickenshooter", "game.capybara.adventure", "com.noithu", "game.relax.capybara", "com.geda.matino", "com.sort.perfect.satisplay", "com.matteo", "com.dinosaur.eggshoot", "game.barry.world.adventure"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n7.a f70608f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f70609a;

        public a(String str) {
            this.f70609a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.f70608f != null) {
                h.this.f70608f.c();
            }
            d3.g.f64392f.a("https://play.google.com/store/apps/details?id=" + this.f70609a);
        }
    }

    public h(float f10, float f11, n7.a aVar) {
        super(f10, f11, "menu/atlas0/popup_small.png", 900.0f, 800.0f);
        this.f70608f = aVar;
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        Table table = new Table();
        int i10 = 0;
        while (true) {
            String[] strArr = f70607g;
            if (i10 >= strArr.length) {
                table.pack();
                table.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
                group.addActor(table);
                return;
            }
            String str = strArr[i10];
            i10++;
            n nVarS = S(i10);
            float fC = nVarS.c();
            float fB = nVarS.b();
            table.add(new o7.a(nVarS, fC, fB, new a(str))).size(fC, fB).spaceRight(30.0f).spaceBottom(50.0f);
            if (i10 % 5 == 0) {
                table.row();
            }
        }
    }

    @Override // r7.c
    public String N() {
        return "more app";
    }

    @Override // r7.c
    public boolean P() {
        return true;
    }

    public final n S(int i10) {
        String str = "menu/atlas0/iconGame/icon" + i10;
        if (q7.d.i().g(str + ".png")) {
            return q7.d.i().p(str + ".png");
        }
        return q7.d.i().p(str + ".jpg");
    }
}
