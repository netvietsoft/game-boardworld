package o7;

import com.badlogic.gdx.graphics.g2d.n;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.actions.RepeatAction;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
/* JADX INFO: loaded from: classes5.dex */
public class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f68768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f68769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f68770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Action f68771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f68773f;

    /* JADX INFO: renamed from: o7.a$a, reason: collision with other inner class name */
    public class C1570a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f68774a;

        /* JADX INFO: renamed from: o7.a$a$a, reason: collision with other inner class name */
        public class RunnableC1571a implements Runnable {
            public RunnableC1571a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.J();
            }
        }

        public C1570a(Runnable runnable) {
            this.f68774a = runnable;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            q7.d.i().s("menu/sound/pop.mp3").play();
            Runnable runnable = this.f68774a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public boolean touchDown(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            a.this.N();
            if (a.this.f68772e) {
                float f12 = a.this.f68773f * 0.8f;
                a.this.addAction(Actions.scaleTo(f12, f12, 0.08f));
            }
            return super.touchDown(inputEvent, f10, f11, i10, i11);
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener, com.badlogic.gdx.scenes.scene2d.InputListener
        public void touchUp(InputEvent inputEvent, float f10, float f11, int i10, int i11) {
            if (a.this.f68772e) {
                a aVar = a.this;
                aVar.addAction(Actions.sequence(Actions.scaleTo(aVar.f68773f, a.this.f68773f, 0.08f), Actions.run(new RunnableC1571a())));
            } else {
                a.this.J();
            }
            super.touchUp(inputEvent, f10, f11, i10, i11);
        }
    }

    public a(n nVar, float f10, float f11, Runnable runnable) {
        this(new Image(nVar), f10, f11, runnable);
    }

    public Image I() {
        return this.f68768a;
    }

    public final void J() {
        if (this.f68769b <= 0.0f || this.f68770c <= 0.0f) {
            return;
        }
        M();
    }

    public void K(float f10) {
        this.f68773f = f10;
        setScale(f10);
    }

    public void L(boolean z10) {
        this.f68772e = z10;
    }

    public final void M() {
        N();
        float f10 = this.f68769b;
        if (f10 > 0.0f) {
            float f11 = this.f68770c;
            if (f11 <= 0.0f) {
                return;
            }
            float f12 = f11 / 2.0f;
            RepeatAction repeatActionForever = Actions.forever(Actions.sequence(Actions.scaleTo(f10 + 1.0f, f10 + 1.0f, f12), Actions.scaleTo(1.0f, 1.0f, f12)));
            this.f68771d = repeatActionForever;
            addAction(repeatActionForever);
        }
    }

    public final void N() {
        Action action = this.f68771d;
        if (action != null) {
            removeAction(action);
            this.f68771d = null;
        }
    }

    public a(Drawable drawable, float f10, float f11, Runnable runnable) {
        this(new Image(drawable), f10, f11, runnable);
    }

    public a(Image image, float f10, float f11, Runnable runnable) {
        this.f68769b = 0.0f;
        this.f68770c = 0.0f;
        this.f68772e = true;
        this.f68773f = 1.0f;
        setSize(f10, f11);
        setOrigin(f10 / 2.0f, f11 / 2.0f);
        this.f68768a = image;
        image.setSize(f10, f11);
        addActor(image);
        addListener(new C1570a(runnable));
    }
}
