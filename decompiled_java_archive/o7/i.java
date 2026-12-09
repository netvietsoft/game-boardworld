package o7;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.esotericsoftware.spine.AnimationState;
import com.esotericsoftware.spine.Skeleton;
import com.esotericsoftware.spine.l;
import com.esotericsoftware.spine.n;

/* JADX INFO: loaded from: classes5.dex */
public class i extends Actor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f68805f = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Skeleton f68806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AnimationState f68807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f68808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f68809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f68810e;

    public i(l lVar, String str, String str2) {
        this(lVar, str, str2, true);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        this.f68807b.o(f10);
        this.f68807b.b(this.f68806a);
        this.f68806a.e(getX(), getY());
        this.f68806a.f(getScaleX());
        this.f68806a.g(getScaleY());
        if (this.f68808c) {
            this.f68806a.d().j(this.f68809d, this.f68810e);
        }
        this.f68806a.t(Skeleton.Physics.update);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        Color color = getColor();
        this.f68806a.c().set(color.f32886r, color.f32885g, color.f32884b, color.f32883a * f10);
        f68805f.a(aVar, this.f68806a);
        aVar.setColor(Color.WHITE);
        aVar.g(770, 771);
    }

    public i(l lVar, String str, String str2, boolean z10) {
        Skeleton skeleton = new Skeleton(lVar);
        this.f68806a = skeleton;
        AnimationState animationState = new AnimationState(new com.esotericsoftware.spine.a(lVar));
        this.f68807b = animationState;
        if (str != null && lVar.b(str) != null) {
            skeleton.i(str);
            skeleton.j();
        }
        if (lVar.a(str2) != null) {
            animationState.k(0, str2, z10);
        }
    }
}
