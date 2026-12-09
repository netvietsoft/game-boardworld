package n3;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.JointDef;
/* JADX INFO: loaded from: classes3.dex */
public class i extends JointDef {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vector2 f68298e = new Vector2(-1.0f, 0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Vector2 f68299f = new Vector2(1.0f, 0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f68300g = 0.0f;

    public i() {
        this.f33471a = JointDef.JointType.RopeJoint;
    }
}
