package r7;

import com.badlogic.gdx.scenes.scene2d.Group;

/* JADX INFO: loaded from: classes5.dex */
public class a extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f70563f;

    /* JADX INFO: renamed from: r7.a$a, reason: collision with other inner class name */
    public class RunnableC1616a implements Runnable {
        public RunnableC1616a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.hide();
            if (a.this.f70563f != null) {
                a.this.f70563f.run();
            }
        }
    }

    public a(float f10, float f11, Runnable runnable) {
        super(f10, f11, "menu/atlas0/popup_small.png");
        this.f70563f = runnable;
    }

    @Override // o7.b
    public boolean G() {
        return true;
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        I(group, "back_menu", 700.0f, 300.0f, 300.0f, 1.4f, f10);
        o7.a aVarQ = Q("menu/atlas0/ui/btn/btn_oran1.png", "no", new RunnableC1616a());
        float f12 = f10 / 2.0f;
        aVarQ.setPosition(f12 - 20.0f, 100.0f, 20);
        group.addActor(aVarQ);
        o7.a aVarQ2 = Q("menu/atlas0/ui/btn/btn_green1.png", "yes", new b());
        aVarQ2.setPosition(f12 + 20.0f, 100.0f, 12);
        group.addActor(aVarQ2);
    }

    @Override // r7.c
    public String N() {
        return f9.c.b("dialog");
    }
}
