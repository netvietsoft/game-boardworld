package r8;

import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class a extends Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70628a;

    public a(String str, float f10, float f11) {
        super(d.i().p(str + "pop_1.png"));
        this.f70628a = str;
        setPosition(f10, f11);
    }

    private void F(String str) {
        setDrawable(new TextureRegionDrawable(d.i().p(this.f70628a + str + ".png")));
    }

    public void d() {
        F("pop_2");
    }

    public void o() {
        F("pop_3");
        d.i().s("games/popitmemory/sound/bubble.mp3").play();
    }

    public void reset() {
        F("pop_1");
    }
}
