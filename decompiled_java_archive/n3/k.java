package n3;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.JointDef;
/* JADX INFO: loaded from: classes3.dex */
public class k extends JointDef {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vector2 f68306e = new Vector2();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Vector2 f68307f = new Vector2();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Vector2 f68308g = new Vector2(1.0f, 0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68309h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f68310i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f68311j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f68312k = 2.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f68313l = 0.7f;

    public k() {
        this.f33471a = JointDef.JointType.WheelJoint;
    }
}
