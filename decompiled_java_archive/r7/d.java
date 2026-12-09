package r7;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.ironsource.U3;

/* JADX INFO: loaded from: classes5.dex */
public class d extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f9.a<String> f70582f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f70583a;

        public a(String str) {
            this.f70583a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.hide();
            if (d.this.f70582f != null) {
                d.this.f70582f.accept(this.f70583a);
            }
        }
    }

    public d(float f10, float f11, f9.a<String> aVar) {
        super(f10, f11, "menu/atlas0/popup_small.png");
        this.f70582f = aVar;
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        float f12 = f10 / 2.0f;
        group.addActor(S("menu/atlas0/btn_com.png", f12 - 30.0f, 20, "bot"));
        group.addActor(S("menu/atlas0/btn_multi.png", f12 + 30.0f, 12, "friend"));
    }

    @Override // r7.c
    public String N() {
        return f9.c.b(U3.a.f49184t);
    }

    public final o7.a S(String str, float f10, int i10, String str2) {
        n nVarP = q7.d.i().p(str);
        o7.a aVar = new o7.a(nVarP, nVarP.c(), nVarP.b(), new a(str2));
        aVar.setPosition(f10, 130.0f, i10);
        return aVar;
    }
}
