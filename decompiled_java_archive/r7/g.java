package r7;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.z;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
/* JADX INFO: loaded from: classes5.dex */
public class g extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z<String, String> f70601i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Runnable f70602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z<String, Image> f70603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f70604h;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f70605a;

        public a(String str) {
            this.f70605a = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            if (g.this.V().equals(this.f70605a)) {
                return;
            }
            q7.d.i().s("menu/sound/pop.mp3").play();
            f9.c.g(this.f70605a);
            g.this.f70604h = true;
            z.a it = g.this.f70603g.d().iterator();
            while (it.hasNext()) {
                z.b next = it.next();
                ((Image) next.f33836b).setVisible(((String) next.f33835a).equals(this.f70605a));
            }
        }
    }

    static {
        z<String, String> zVar = new z<>();
        f70601i = zVar;
        zVar.r("vi", "vie");
        zVar.r("en", "eng");
        zVar.r("fr", "fran");
        zVar.r("pt", "brazil");
        zVar.r("pt_por", "por");
        zVar.r("id", "indo");
        zVar.r("es", "spain");
        zVar.r("th", "thai");
        zVar.r(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "ger");
        zVar.r("hi", "india");
        zVar.r("it", "ita");
        zVar.r("ja", "jap");
        zVar.r("ko", "kor");
        zVar.r("tr", "tur");
    }

    public g(float f10, float f11, Runnable runnable) {
        super(f10, f11, "menu/atlas0/ui/popup_htp.png");
        this.f70603g = new z<>();
        this.f70604h = false;
        this.f70602f = runnable;
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        Table table = new Table();
        int i10 = 0;
        while (true) {
            String[] strArr = f9.c.f65223a;
            if (i10 >= strArr.length) {
                ScrollPane scrollPane = new ScrollPane(table);
                scrollPane.setSize(900.0f, 1000.0f);
                scrollPane.setPosition(f10 / 2.0f, f11 / 2.0f, 1);
                scrollPane.setScrollingDisabled(true, false);
                scrollPane.setFadeScrollBars(true);
                group.addActor(scrollPane);
                scrollPane.layout();
                scrollPane.setScrollPercentY(0.0f);
                scrollPane.updateVisualScroll();
                return;
            }
            Group groupU = U(strArr[i10]);
            table.add(groupU).size(groupU.getWidth(), groupU.getHeight()).spaceRight(50.0f).spaceBottom(50.0f);
            i10++;
            if (i10 % 3 == 0) {
                table.row();
            }
        }
    }

    @Override // r7.c
    public String N() {
        return f9.c.b("language");
    }

    @Override // r7.c
    public boolean P() {
        return true;
    }

    public final Group U(String str) {
        n nVarP = q7.d.i().p("menu/atlas0/menu/flag/lang_" + f70601i.f(str) + ".png");
        float fC = (float) nVarP.c();
        float fB = (float) nVarP.b();
        Group group = new Group();
        group.setSize(fC, fB);
        group.addActor(new Image(nVarP));
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_check.png"));
        image.setPosition(fC / 2.0f, 0.0f, 4);
        image.setVisible(V().equals(str));
        image.setTouchable(Touchable.disabled);
        group.addActor(image);
        this.f70603g.r(str, image);
        group.addListener(new a(str));
        return group;
    }

    public final String V() {
        return f9.c.c();
    }

    @Override // o7.b
    public void hide() {
        Runnable runnable;
        super.hide();
        if (!this.f70604h || (runnable = this.f70602f) == null) {
            return;
        }
        this.f70604h = false;
        d3.g.f64387a.m(runnable);
    }
}
