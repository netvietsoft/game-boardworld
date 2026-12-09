package v8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
/* JADX INFO: loaded from: classes5.dex */
public class c extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f71732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f71733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Group f71734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f71735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f71736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f71737g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f71738h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f71739i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f71740j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f71741k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public v8.a f71742l;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f71743a;

        public a(String str) {
            this.f71743a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.R(this.f71743a);
        }
    }

    public c(String str, String str2, String str3, String str4, String str5, Group group, int i10) {
        this.f71731a = str + str2 + str4 + ".png";
        String str6 = str + "card/" + str3 + ".png";
        this.f71732b = str6;
        this.f71735e = str4;
        this.f71736f = str5;
        this.f71734d = group;
        setSize(223.0f, 286.0f);
        setOrigin(i10);
        Touchable touchable = Touchable.disabled;
        setTouchable(touchable);
        setVisible(false);
        Image image = new Image();
        this.f71733c = image;
        image.setSize(223.0f, 286.0f);
        image.setOrigin(1);
        image.setTouchable(touchable);
        addActor(image);
        R(str6);
        group.addActor(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(String str) {
        this.f71733c.setDrawable(new TextureRegionDrawable(q7.d.i().p(str)));
    }

    public void F() {
        clearActions();
        addAction(Actions.moveTo(0.0f, 0.0f, 0.4f));
        this.f71733c.clearActions();
        this.f71733c.setScale(1.0f);
        R(this.f71732b);
        this.f71733c.addAction(Actions.parallel(Actions.moveTo(0.0f, 0.0f, 0.6f, com.badlogic.gdx.math.d.f33347a), Actions.color(Color.WHITE, 0.4f)));
    }

    public String G() {
        return this.f71736f;
    }

    public void H() {
        this.f71733c.clearActions();
        this.f71733c.addAction(Actions.moveTo(0.0f, -50.0f, 0.4f));
    }

    public void I() {
        K(this.f71732b);
    }

    public void J() {
        this.f71733c.clearActions();
        this.f71733c.addAction(Actions.parallel(Actions.moveTo(0.0f, -300.0f, 0.6f, com.badlogic.gdx.math.d.f33347a), Actions.alpha(0.0f, 0.6f)));
    }

    public final void K(String str) {
        this.f71733c.clearActions();
        this.f71733c.addAction(Actions.sequence(Actions.scaleTo(0.0f, 1.0f, 0.1f), Actions.run(new a(str)), Actions.scaleTo(1.0f, 1.0f, 0.1f)));
    }

    public Group L() {
        return this.f71734d;
    }

    public String M() {
        return this.f71735e;
    }

    public void N() {
        clearActions();
        addAction(Actions.parallel(Actions.moveToAligned(getParent().getWidth() / 2.0f, getParent().getHeight() / 2.0f, 1, 0.4f), Actions.scaleTo(1.0f, 1.0f, 0.4f), Actions.rotateTo(0.0f, 0.4f)));
    }

    public void O() {
        this.f71737g = null;
        this.f71738h = null;
        this.f71739i = false;
        this.f71740j = false;
        this.f71741k = null;
        this.f71742l = null;
        clearActions();
        clearListeners();
        Group parent = getParent();
        Group group = this.f71734d;
        if (parent != group) {
            group.addActor(this);
        }
        setPosition(0.0f, 0.0f);
        setScale(1.0f);
        setRotation(0.0f);
        setTouchable(Touchable.disabled);
        setVisible(false);
        this.f71733c.clearActions();
        this.f71733c.setPosition(0.0f, 0.0f);
        this.f71733c.setScale(1.0f);
        this.f71733c.setColor(Color.WHITE);
        R(this.f71732b);
    }

    public void P() {
        this.f71733c.clearActions();
        this.f71733c.addAction(Actions.scaleTo(1.0f, 1.0f, 0.6f));
    }

    public void Q(boolean z10) {
        this.f71733c.setColor(z10 ? Color.WHITE : Color.GRAY);
    }

    public void S() {
        this.f71733c.setColor(Color.WHITE);
    }

    public void T() {
        this.f71733c.addAction(Actions.color(new Color(1717987071), 0.4f));
    }

    public void U() {
        this.f71733c.clearActions();
        this.f71733c.addAction(Actions.moveTo(0.0f, 0.0f, 0.4f));
    }

    public void V() {
        K(this.f71731a);
    }
}
