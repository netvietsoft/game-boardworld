package n3;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.JointDef;
/* JADX INFO: loaded from: classes3.dex */
public class d extends JointDef {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vector2 f68263e = new Vector2();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f68264f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f68265g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f68266h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f68267i = 0.3f;

    public d() {
        this.f33471a = JointDef.JointType.MotorJoint;
    }
}
