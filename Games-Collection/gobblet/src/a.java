package b8;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.gobblet.GobbletScreen;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Group {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f27787e = {0.4f, 0.56f, 0.7f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f27790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Image f27791d;

    /* JADX INFO: renamed from: b8.a$a, reason: collision with other inner class name */
    public class C0067a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GobbletScreen f27792a;

        public C0067a(GobbletScreen gobbletScreen) {
            this.f27792a = gobbletScreen;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            this.f27792a.Y0(a.this);
        }
    }

    public a(GobbletScreen gobbletScreen, int i10, int i11) {
        this.f27788a = i10;
        this.f27789b = i11;
        d dVarI = d.i();
        StringBuilder sb = new StringBuilder();
        sb.append("games/gobblet/atlas0/");
        sb.append(i10 == 1 ? "blue90" : "red90");
        sb.append(".png");
        Actor image = new Image(dVarI.p(sb.toString()));
        setSize(image.getWidth(), image.getHeight());
        setOrigin(getWidth() / 2.0f, 0.0f);
        setScale(f27787e[i11]);
        addActor(image);
        Image image2 = new Image(d.i().p("games/gobblet/texture/glow.png"));
        this.f27791d = image2;
        image2.setPosition(getWidth() / 2.0f, getHeight() / 2.0f, 1);
        image2.setTouchable(Touchable.disabled);
        image2.setVisible(false);
        addActor(image2);
        addListener(new C0067a(gobbletScreen));
    }

    public void o(boolean z10) {
        this.f27791d.setVisible(z10);
    }
}
