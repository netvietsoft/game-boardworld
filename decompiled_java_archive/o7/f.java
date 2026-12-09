package o7;

import com.badlogic.gdx.scenes.scene2d.actions.TemporalAction;
/* JADX INFO: loaded from: classes5.dex */
public class f extends TemporalAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f68788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f68789b;

    public f(float f10) {
        super(f10);
    }

    public final void a(float f10, float f11) {
        this.target.moveBy(f10 - this.f68788a, f11 - this.f68789b);
        this.f68788a = f10;
        this.f68789b = f11;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void begin() {
        this.f68788a = 0.0f;
        this.f68789b = 0.0f;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void end() {
        a(0.0f, 0.0f);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.actions.TemporalAction
    public void update(float f10) {
        a(com.badlogic.gdx.math.f.s(-3.0f, 3.0f), com.badlogic.gdx.math.f.s(-3.0f, 3.0f));
    }
}
