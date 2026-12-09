package v8;

import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.mygdx.screen.sittingturkey.SittingTurkeyScreen;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class f extends g {

    public class a extends ClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f71755a;

        public a(c cVar) {
            this.f71755a = cVar;
        }

        @Override // com.badlogic.gdx.scenes.scene2d.utils.ClickListener
        public void clicked(InputEvent inputEvent, float f10, float f11) {
            f.this.y(false);
            f.this.i(this.f71755a);
        }
    }

    public f(SittingTurkeyScreen sittingTurkeyScreen, Group group, String str) {
        super(sittingTurkeyScreen, group, str);
    }

    @Override // v8.g
    public void f(c cVar) {
        if (cVar.f71742l.l()) {
            cVar.f71742l.r();
        } else {
            p(2.0f);
        }
    }

    @Override // v8.g
    public void g(c cVar) {
        f(cVar);
    }

    @Override // v8.g
    public void m(c cVar) {
        int iIndexOf = this.f71760d.indexOf(cVar);
        float width = this.f71758b.getWidth();
        float size = ((iIndexOf * width) - (((this.f71760d.size() - 1) * 223.0f) / 2.0f)) + (width / 2.0f);
        cVar.clearActions();
        com.badlogic.gdx.math.d dVar = com.badlogic.gdx.math.d.f33351e;
        cVar.addAction(Actions.parallel(Actions.moveToAligned(size, 0.0f, 4, 0.4f, dVar), Actions.rotateTo(0.0f, 0.4f, dVar)));
        cVar.V();
    }

    @Override // v8.g
    public void n() {
        super.n();
        y(false);
    }

    @Override // v8.g
    public void u() {
        q();
        for (c cVar : this.f71760d) {
            v8.a.g(this, cVar).j();
            cVar.clearListeners();
            cVar.addListener(new a(cVar));
        }
        Iterator<c> it = v().iterator();
        while (it.hasNext()) {
            x(it.next(), true);
        }
    }

    public final void x(c cVar, boolean z10) {
        cVar.setTouchable(z10 ? Touchable.enabled : Touchable.disabled);
        cVar.Q(z10);
    }

    public final void y(boolean z10) {
        List<c> list = this.f71760d;
        for (int i10 = 0; i10 < list.size(); i10++) {
            x(list.get(i10), z10);
        }
    }
}
