package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
/* JADX INFO: loaded from: classes5.dex */
public class f extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f70592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Image> f70593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Image f70594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Image f70595k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f70596l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ScrollPane f70597m;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Image f70598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f70599b;

        public a(Image image, boolean z10) {
            this.f70598a = image;
            this.f70599b = z10;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            q7.d.i().s("menu/sound/pop.mp3").play();
            f fVar = f.this;
            fVar.W(fVar.f70596l + (this.f70599b ? -1 : 1));
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            this.f70598a.setColor(Color.valueOf("666666ff"));
            return super.touchDown(inputEvent, f10, f11, i10, i11);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            this.f70598a.setColor(Color.WHITE);
            super.touchUp(inputEvent, f10, f11, i10, i11);
        }
    }

    public f(float f10, float f11, String str, int i10) {
        this(f10, f11, str, str, i10);
    }

    @Override // o7.b
    public boolean F() {
        return false;
    }

    @Override // o7.b
    public boolean G() {
        return true;
    }

    @Override // r7.c
    public void J(Group group, float f10, float f11) {
        Table table = new Table();
        for (int i10 = 1; i10 <= this.f70592h; i10++) {
            table.add(V(i10)).size(800.0f, 1100.0f);
        }
        ScrollPane scrollPane = new ScrollPane(table);
        this.f70597m = scrollPane;
        scrollPane.setSize(800.0f, 1100.0f);
        float f12 = f11 / 2.0f;
        this.f70597m.setPosition(f10 / 2.0f, f12, 1);
        this.f70597m.setScrollingDisabled(false, true);
        this.f70597m.setOverscroll(false, false);
        this.f70597m.setFlingTime(0.1f);
        this.f70597m.setScrollbarsVisible(false);
        group.addActor(this.f70597m);
        U(group, f10, f11);
        if (this.f70592h > 1) {
            this.f70594j = T(true, 0.0f, f12, 8);
            this.f70595k = T(false, f10, f12, 16);
            group.addActor(this.f70594j);
            group.addActor(this.f70595k);
            X();
        }
    }

    @Override // r7.c
    public String N() {
        return f9.c.b("how_to_play");
    }

    @Override // r7.c
    public float O() {
        return 1.6f;
    }

    @Override // r7.c
    public boolean P() {
        return true;
    }

    public final Image T(boolean z10, float f10, float f11, int i10) {
        Image image = new Image(q7.d.i().p("menu/atlas0/ui/ui_sidescroll.png"));
        image.setOrigin(1);
        if (z10) {
            image.setScaleX(-1.0f);
        }
        image.setPosition(f10, f11, i10);
        image.addListener(new a(image, z10));
        return image;
    }

    public final void U(Group group, float f10, float f11) {
        int i10 = this.f70592h;
        if (i10 <= 1 || i10 > 8) {
            return;
        }
        float f12 = (f10 / 2.0f) - (((i10 - 1) * 50.0f) / 2.0f);
        float f13 = ((f11 / 2.0f) - 550.0f) + 20.0f;
        for (int i11 = 0; i11 < this.f70592h; i11++) {
            Image image = new Image(q7.d.i().p("shared/atlas0/circle32.png"));
            image.setSize(24.0f, 24.0f);
            image.setPosition((i11 * 50.0f) + f12, f13, 1);
            image.setTouchable(Touchable.disabled);
            this.f70593i.a(image);
            group.addActor(image);
        }
        Y();
    }

    public final Group V(int i10) {
        Group group = new Group();
        group.setSize(800.0f, 1100.0f);
        Image image = new Image(q7.d.i().p("games/" + this.f70590f + "/atlas0/tut_" + i10 + ".png"));
        image.setPosition(400.0f, 1070.0f, 2);
        group.addActor(image);
        Label label = new Label(f9.c.b(this.f70591g + "_tut" + i10), new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("663300ff")));
        label.setAlignment(10);
        label.setWrap(true);
        label.setSize(790.0f, 450.0f);
        label.validate();
        float f10 = 1.0f;
        while (f10 > 0.5f && label.getGlyphLayout().f33056e > 440.0f) {
            f10 -= 0.1f;
            label.setFontScale(f10);
            label.validate();
        }
        label.setPosition(10.0f, 30.0f);
        group.addActor(label);
        return group;
    }

    public final void W(int i10) {
        if (i10 < 0 || i10 >= this.f70592h || i10 == this.f70596l) {
            return;
        }
        this.f70596l = i10;
        this.f70597m.setScrollX(i10 * 800.0f);
        Y();
        X();
    }

    public final void X() {
        Image image = this.f70594j;
        if (image == null) {
            return;
        }
        image.setVisible(this.f70596l > 0);
        this.f70595k.setVisible(this.f70596l < this.f70592h - 1);
    }

    public final void Y() {
        int i10 = 0;
        while (true) {
            com.badlogic.gdx.utils.b<Image> bVar = this.f70593i;
            if (i10 >= bVar.f33589b) {
                return;
            }
            bVar.get(i10).setColor(1.0f, 1.0f, 1.0f, i10 == this.f70596l ? 1.0f : 0.35f);
            i10++;
        }
    }

    @Override // o7.b, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        ScrollPane scrollPane = this.f70597m;
        if (scrollPane == null) {
            return;
        }
        if (scrollPane.isPanning() || this.f70597m.isDragging() || this.f70597m.isFlinging()) {
            int iMax = Math.max(0, Math.min(this.f70592h - 1, Math.round(this.f70597m.getVisualScrollX() / 800.0f)));
            if (iMax != this.f70596l) {
                this.f70596l = iMax;
                Y();
                X();
                return;
            }
            return;
        }
        int iMax2 = Math.max(0, Math.min(this.f70592h - 1, Math.round(this.f70597m.getScrollX() / 800.0f)));
        this.f70597m.setScrollX(iMax2 * 800.0f);
        if (iMax2 != this.f70596l) {
            this.f70596l = iMax2;
            Y();
            X();
        }
    }

    public f(float f10, float f11, String str, String str2, int i10) {
        super(f10, f11, "menu/atlas0/ui/popup_htp.png");
        this.f70593i = new com.badlogic.gdx.utils.b<>();
        this.f70596l = 0;
        this.f70590f = str;
        this.f70591g = str2;
        this.f70592h = i10;
        this.f68777a.moveBy(0.0f, 50.0f);
    }
}
