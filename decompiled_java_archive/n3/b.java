package n3;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.JointDef;
/* JADX INFO: loaded from: classes3.dex */
public class b extends JointDef {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vector2 f68256e = new Vector2();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Vector2 f68257f = new Vector2();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f68258g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f68259h = 0.0f;

    public b() {
        this.f33471a = JointDef.JointType.FrictionJoint;
    }
}
