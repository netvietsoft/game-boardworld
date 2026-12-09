package o7;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;

/* JADX INFO: loaded from: classes5.dex */
public class e extends Actor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.graphics.g2d.g f68786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<com.badlogic.gdx.graphics.g2d.g.a> f68787b = new com.badlogic.gdx.utils.b<>();

    public e(com.badlogic.gdx.graphics.g2d.f fVar) {
        this.f68786a = new com.badlogic.gdx.graphics.g2d.g(fVar, 4, 24);
        setTouchable(Touchable.disabled);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        for (int i10 = this.f68787b.f33589b - 1; i10 >= 0; i10--) {
            com.badlogic.gdx.graphics.g2d.g.a aVar = this.f68787b.get(i10);
            aVar.W(f10);
            if (aVar.G()) {
                aVar.X();
                this.f68787b.t(i10);
            }
        }
    }

    public void d(float f10, float f11) {
        com.badlogic.gdx.graphics.g2d.g.a aVarObtain = this.f68786a.obtain();
        aVarObtain.U(f10, f11);
        aVarObtain.V();
        this.f68787b.a(aVarObtain);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        com.badlogic.gdx.utils.b.C0105b<com.badlogic.gdx.graphics.g2d.g.a> it = this.f68787b.iterator();
        while (it.hasNext()) {
            it.next().o(aVar);
        }
    }
}
