package k8;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
/* JADX INFO: loaded from: classes5.dex */
public class f extends Group {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image f66776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Image f66777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Label f66778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66779e;

    public class a extends TemporalAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f66780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f66781b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f10, int i10, int i11) {
            super(f10);
            this.f66780a = i10;
            this.f66781b = i11;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
        public void update(float f10) {
            Label label = f.this.f66778d;
            StringBuilder sb = new StringBuilder();
            sb.append("$");
            int i10 = this.f66780a;
            sb.append(Math.round(i10 + ((this.f66781b - i10) * f10)));
            label.setText(sb.toString());
        }
    }

    public f(int i10, boolean z10) {
        String strB;
        this.f66775a = i10;
        setSize(336.0f, 132.0f);
        setTouchable(Touchable.disabled);
        Image image = new Image(q7.d.i().p("games/monopoly/atlas0/player/player_tag.png"));
        this.f66776b = image;
        addActor(image);
        Image image2 = new Image(q7.d.i().p("games/monopoly/texture/piece_glow.png"));
        this.f66777c = image2;
        image2.setOrigin(image2.getWidth() / 2.0f, 0.0f);
        image2.setScale(0.8f);
        image2.setPosition(13.0f, 19.0f);
        image2.addAction(Actions.forever(Actions.sequence(Actions.alpha(0.2f, 0.6f), Actions.alpha(1.0f, 0.6f))));
        image2.setVisible(false);
        addActor(image2);
        Actor image3 = new Image(q7.d.i().p("games/monopoly/atlas0/pieces/player" + i10 + ".png"));
        image3.setOrigin(image3.getWidth() / 2.0f, 0.0f);
        image3.setScale(0.8f);
        image3.setPosition(70.0f, 20.0f, 4);
        addActor(image3);
        if (z10) {
            strB = f9.c.b("bot");
        } else {
            strB = f9.c.b("player") + " " + i10;
        }
        Label label = new Label(strB, new Label.LabelStyle(q7.d.i().h("font_line"), Color.WHITE));
        label.setAlignment(1);
        label.pack();
        if (label.getPrefWidth() > 210.0f) {
            label.setFontScale(210.0f / label.getPrefWidth());
            label.pack();
        }
        label.setPosition(228.0f, 66.0f, 4);
        addActor(label);
        Label label2 = new Label("$1500", new Label.LabelStyle(q7.d.i().h("font"), Color.valueOf("000066ff")));
        this.f66778d = label2;
        label2.setFontScale(0.8f);
        label2.setAlignment(1);
        label2.setSize(130.0f, 41.0f);
        label2.setPosition(200.0f, 20.0f);
        addActor(label2);
        this.f66779e = TTAdConstant.STYLE_SIZE_RADIO_3_2;
    }

    public void F() {
        Color colorValueOf = Color.valueOf("333333ff");
        com.badlogic.gdx.utils.b.C0105b<Actor> it = getChildren().iterator();
        while (it.hasNext()) {
            it.next().setColor(colorValueOf);
        }
        this.f66777c.setVisible(false);
    }

    public void G(int i10) {
        int i11 = this.f66779e;
        this.f66779e = i10;
        this.f66778d.clearActions();
        this.f66778d.addAction(new a(0.6f, i11, i10));
        boolean z10 = i10 > i11;
        for (int i12 = 0; i12 < 12; i12++) {
            q7.d dVarI = q7.d.i();
            StringBuilder sb = new StringBuilder();
            sb.append("games/monopoly/atlas0/");
            sb.append(z10 ? "icon_cash.png" : "cash_lost.png");
            Image image = new Image(dVarI.p(sb.toString()));
            image.setOrigin(image.getWidth() / 2.0f, 0.0f);
            image.setScale(0.8f);
            image.setTouchable(Touchable.disabled);
            if (z10) {
                image.setPosition(100.0f, 110.0f);
                image.getColor().f32883a = 0.0f;
                image.addAction(Actions.sequence(Actions.delay(i12 * 0.05f), Actions.parallel(Actions.moveTo(100.0f, 10.0f, 0.4f), Actions.alpha(1.0f, 0.4f)), Actions.removeActor()));
            } else {
                image.setPosition(100.0f, 10.0f);
                image.addAction(Actions.sequence(Actions.delay(i12 * 0.05f), Actions.parallel(Actions.moveTo(100.0f, 110.0f, 0.4f), Actions.alpha(0.0f, 0.4f)), Actions.removeActor()));
            }
            addActor(image);
        }
        q7.d.i().s("games/monopoly/sound/flip_card.ogg").play();
    }

    public void H(boolean z10) {
        Image image = this.f66776b;
        q7.d dVarI = q7.d.i();
        StringBuilder sb = new StringBuilder();
        sb.append("games/monopoly/atlas0/player/");
        sb.append(z10 ? "player_turn" : "player_tag");
        sb.append(".png");
        image.setDrawable(new TextureRegionDrawable(dVarI.p(sb.toString())));
        this.f66777c.setVisible(z10);
    }
}
