package b8;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.gobblet.GobbletScreen;

/* JADX INFO: loaded from: classes5.dex */
public class b extends Actor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b8.a f27795b;

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GobbletScreen f27796a;

        public a(GobbletScreen gobbletScreen) {
            this.f27796a = gobbletScreen;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            this.f27796a.Z0(b.this);
        }
    }

    public b(GobbletScreen gobbletScreen, int i10) {
        this.f27794a = i10;
        setSize(256.0f, 256.0f);
        addListener(new a(gobbletScreen));
    }
}
