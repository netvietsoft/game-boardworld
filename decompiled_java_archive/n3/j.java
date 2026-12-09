package n3;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.JointDef;
/* JADX INFO: loaded from: classes3.dex */
public class j extends JointDef {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vector2 f68301e = new Vector2();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Vector2 f68302f = new Vector2();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f68303g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f68304h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f68305i = 0.0f;

    public j() {
        this.f33471a = JointDef.JointType.WeldJoint;
    }
}
