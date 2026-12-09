package o7;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

/* JADX INFO: loaded from: classes5.dex */
public class h extends o7.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Image f68803g;

    public class a extends ClickListener {
        public a() {
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            boolean z10 = !f9.b.f65220a;
            f9.b.f65220a = z10;
            f9.b.f65221b = z10;
            f9.b.b();
            f9.d.a();
            h.this.P();
        }
    }

    public h() {
        super(q7.d.i().p("menu/atlas0/ui/btn/btn_red2.png"), 144.0f, 145.0f, (Runnable) null);
        Image image = new Image();
        this.f68803g = image;
        image.setTouchable(Touchable.disabled);
        addActor(image);
        P();
        addListener(new a());
    }

    public final void P() {
        n nVarP = q7.d.i().p(f9.b.f65220a ? "menu/atlas0/ui/ui_sound_on.png" : "menu/atlas0/ui/ui_sound_off.png");
        this.f68803g.setDrawable(new TextureRegionDrawable(nVarP));
        this.f68803g.setSize(nVarP.c(), nVarP.b());
        this.f68803g.setPosition(72.0f, 72.5f, 1);
    }
}
