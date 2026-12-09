package r7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes5.dex */
public class l extends e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Color f70620i = new Color(-39169);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f70621h;

    public class a extends TemporalAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Label f70622a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10, Label label) {
            super(f10);
            this.f70622a = label;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
        public void update(float f10) {
            this.f70622a.setText(f9.c.b(FirebaseAnalytics.Param.SCORE) + ": " + Math.round(f10 * l.this.f70621h));
        }
    }

    public l(float f10, float f11, com.mygdx.b bVar, int i10, Runnable runnable) {
        super(f10, f11, bVar, runnable);
        this.f70621h = i10;
    }

    @Override // r7.e, o7.b
    public void o(Group group, float f10, float f11) {
        Actor image = new Image(q7.d.i().p("menu/atlas0/ui/popup_gameover.png"));
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        image.setPosition(f12, f13, 1);
        Touchable touchable = Touchable.disabled;
        image.setTouchable(touchable);
        group.addActor(image);
        super.o(group, f10, f11);
        Label label = new Label(f9.c.b(FirebaseAnalytics.Param.SCORE) + ": 0", new Label.LabelStyle(q7.d.i().h("font"), f70620i));
        label.setFontScale(1.7f);
        label.setAlignment(1);
        label.setSize(600.0f, 80.0f);
        label.setPosition(f12, f13 + 100.0f, 1);
        label.setTouchable(touchable);
        group.addActor(label);
        label.addAction(new a(0.6f, label));
    }
}
