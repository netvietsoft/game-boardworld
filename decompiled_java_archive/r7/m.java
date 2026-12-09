package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
/* JADX INFO: loaded from: classes5.dex */
public class m extends e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Color f70624k = new Color(-39169);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f70625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f70627j;

    public m(float f10, float f11, com.mygdx.b bVar, int i10, String str, float f12, Runnable runnable) {
        super(f10, f11, bVar, runnable);
        this.f70625h = i10;
        this.f70626i = str;
        this.f70627j = f12;
    }

    @Override // r7.e, o7.b
    public void o(Group group, float f10, float f11) {
        String str;
        Image image;
        float fC;
        Actor image2 = new Image(q7.d.i().p("menu/atlas0/ui/popup_gameover.png"));
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        image2.setPosition(f12, f13, 1);
        Touchable touchable = Touchable.disabled;
        image2.setTouchable(touchable);
        group.addActor(image2);
        super.o(group, f10, f11);
        if (this.f70625h == 0) {
            Label label = new Label(f9.c.b("draw"), new Label.LabelStyle(q7.d.i().h("font"), f70624k));
            label.setFontScale(2.0f);
            label.setAlignment(1);
            label.setPosition(f12, f13 + 100.0f, 1);
            label.setTouchable(touchable);
            group.addActor(label);
            return;
        }
        Label.LabelStyle labelStyle = new Label.LabelStyle(q7.d.i().h("font"), f70624k);
        StringBuilder sb = new StringBuilder();
        sb.append(f9.c.b("player"));
        if (this.f70626i == null) {
            str = " " + this.f70625h;
        } else {
            str = "";
        }
        sb.append(str);
        Label label2 = new Label(sb.toString(), labelStyle);
        label2.setFontScale(1.3f);
        label2.pack();
        Label label3 = new Label(f9.c.b("win"), labelStyle);
        label3.setFontScale(1.3f);
        label3.pack();
        if (this.f70626i != null) {
            n nVarP = q7.d.i().p(this.f70626i);
            fC = nVarP.c() * this.f70627j;
            image = new Image(nVarP);
            image.setSize(fC, nVarP.b() * this.f70627j);
        } else {
            image = null;
            fC = 0.0f;
        }
        float width = label2.getWidth() + 30.0f + label3.getWidth() + (image != null ? fC + 30.0f : 0.0f);
        Group group2 = new Group();
        group2.setSize(width, 80.0f);
        group2.setPosition(f12, f13 + 100.0f, 1);
        group2.setTouchable(touchable);
        group.addActor(group2);
        label2.setPosition(0.0f, 40.0f, 8);
        group2.addActor(label2);
        float width2 = label2.getWidth() + 30.0f + 0.0f;
        if (image != null) {
            image.setPosition(width2, 40.0f, 8);
            group2.addActor(image);
            width2 += fC + 30.0f;
        }
        label3.setPosition(width2, 40.0f, 8);
        group2.addActor(label3);
    }
}
