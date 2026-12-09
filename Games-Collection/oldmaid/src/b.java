package n8;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Image {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f68330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68331c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f68332a;

        public a(boolean z10) {
            this.f68332a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            d dVarI = d.i();
            StringBuilder sb = new StringBuilder();
            sb.append("games/oldmaid/texture/cards/");
            sb.append(this.f68332a ? b.this.f68329a : "backside");
            sb.append(".png");
            bVar.setDrawable(new TextureRegionDrawable(dVarI.p(sb.toString())));
        }
    }

    public b(String str) {
        super(d.i().p("games/oldmaid/texture/cards/backside.png"));
        this.f68329a = str;
        if (str.equals("joker")) {
            this.f68330b = 0;
            this.f68331c = 0;
        } else {
            String[] strArrSplit = str.split("_");
            this.f68330b = Integer.parseInt(strArrSplit[0]);
            this.f68331c = F(strArrSplit[1]);
        }
        setOrigin(getWidth() / 2.0f, getHeight() / 2.0f);
    }

    public static void G(Actor actor, Group group) {
        Vector2 vector2LocalToStageCoordinates = actor.localToStageCoordinates(new Vector2(actor.getOriginX(), actor.getOriginY()));
        float rotation = actor.getRotation() + d(actor);
        group.addActor(actor);
        Vector2 vector2StageToLocalCoordinates = group.stageToLocalCoordinates(vector2LocalToStageCoordinates);
        actor.setRotation(rotation - d(actor));
        actor.setPosition(vector2StageToLocalCoordinates.f33321x - actor.getOriginX(), vector2StageToLocalCoordinates.f33322y - actor.getOriginY());
    }

    public static float d(Actor actor) {
        float rotation = 0.0f;
        for (Group parent = actor.getParent(); parent != null; parent = parent.getParent()) {
            rotation += parent.getRotation();
        }
        return rotation;
    }

    public final int F(String str) {
        if (str.equals("Heart")) {
            return 3;
        }
        if (str.equals("Diamond")) {
            return 2;
        }
        return str.equals("Club") ? 1 : 0;
    }

    public void H() {
        setDrawable(new TextureRegionDrawable(d.i().p("games/oldmaid/texture/cards/backside.png")));
    }

    public void o(boolean z10, float f10) {
        d.i().s("games/oldmaid/sound/flip_card.ogg").play();
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33347a;
        addAction(Actions.sequence(Actions.scaleTo(0.0f, f10, 0.2f, dVar), Actions.run(new a(z10)), Actions.scaleTo(f10, f10, 0.2f, dVar)));
    }
}
