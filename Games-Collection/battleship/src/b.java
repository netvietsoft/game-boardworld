package u7;

import com.badlogic.gdx.graphics.g2d.f;
import com.badlogic.gdx.graphics.g2d.g;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.mygdx.screen.battleship.c;
import q7.d;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Group {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f71534d = {1, 1, 1, 1, 2, 2, 2, 3, 3, 4};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Group f71535a = new Group();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Image[] f71536b = new Image[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f71537c;

    public class a extends Actor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f71538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.badlogic.gdx.utils.b<g.a> f71539b = new com.badlogic.gdx.utils.b<>();

        public a(f fVar) {
            this.f71538a = new g(fVar, 2, 20);
            setTouchable(Touchable.disabled);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Actor
        public void act(float f10) {
            super.act(f10);
            for (int i10 = this.f71539b.f33589b - 1; i10 >= 0; i10--) {
                g.a aVar = this.f71539b.get(i10);
                aVar.W(f10);
                if (aVar.G()) {
                    aVar.X();
                    this.f71539b.t(i10);
                }
            }
        }

        public void d() {
            for (int i10 = this.f71539b.f33589b - 1; i10 >= 0; i10--) {
                this.f71539b.get(i10).X();
            }
            this.f71539b.clear();
        }

        @Override // com.badlogic.gdx.scenes.scene2d.Actor
        public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
            com.badlogic.gdx.utils.b.C0105b<g.a> it = this.f71539b.iterator();
            while (it.hasNext()) {
                it.next().o(aVar);
            }
        }

        public void o(float f10, float f11) {
            g.a aVarObtain = this.f71538a.obtain();
            aVarObtain.U(b.this.getX() + f10, b.this.getY() + f11);
            aVarObtain.V();
            this.f71539b.a(aVarObtain);
        }
    }

    public b(f fVar) {
        setSize(730.0f, 730.0f);
        setTransform(false);
        int i10 = 0;
        while (true) {
            int[] iArr = f71534d;
            if (i10 >= iArr.length) {
                this.f71535a.setTransform(false);
                this.f71535a.setTouchable(Touchable.disabled);
                addActor(this.f71535a);
                a aVar = new a(fVar);
                this.f71537c = aVar;
                addActor(aVar);
                return;
            }
            Actor image = new Image(d.i().p("games/battleship/atlas0/bl" + (iArr[i10] - 1) + ".png"));
            image.setOrigin(1);
            image.setVisible(false);
            this.f71536b[i10] = image;
            addActor(image);
            i10++;
        }
    }

    public void F(int i10, int i11) {
        o("games/battleship/atlas0/fail.png", i10, i11);
        d.i().s("menu/sound/obj/wrong.mp3").play();
    }

    public void G(int i10, int i11) {
        o("games/battleship/atlas0/hit.png", i10, i11);
        this.f71537c.o(L(i10) + 36.5f, M(i11) + 36.5f);
        d.i().s("games/battleship/sound/explosion.mp3").play();
    }

    public void H(Image image, c cVar) {
        boolean z10 = cVar.f61024d;
        int i10 = cVar.f61022b;
        image.setPosition((L(cVar.f61022b) + ((z10 ? i10 + cVar.f61021a : i10 + 1) * 73.0f)) / 2.0f, (M(cVar.f61023c) + ((z10 ? cVar.f61023c + 1 : cVar.f61023c + cVar.f61021a) * 73.0f)) / 2.0f, 1);
        image.setRotation(cVar.f61024d ? 90.0f : 0.0f);
    }

    public void I() {
        this.f71535a.clearChildren();
        this.f71537c.d();
        for (Image image : this.f71536b) {
            image.setVisible(false);
        }
    }

    public int J(float f10) {
        return (int) Math.floor(f10 / 73.0f);
    }

    public int K(float f10) {
        return (int) Math.floor(f10 / 73.0f);
    }

    public float L(int i10) {
        return i10 * 73.0f;
    }

    public float M(int i10) {
        return i10 * 73.0f;
    }

    public final void o(String str, int i10, int i11) {
        Image image = new Image(d.i().p(str));
        image.setPosition(L(i10) + 36.5f, M(i11) + 36.5f, 1);
        this.f71535a.addActor(image);
    }
}
