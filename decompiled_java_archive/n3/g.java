package n3;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.JointDef;
/* JADX INFO: loaded from: classes3.dex */
public class g extends JointDef {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Vector2 f68282e = new Vector2(-1.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Vector2 f68283f = new Vector2(1.0f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Vector2 f68284g = new Vector2(-1.0f, 0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Vector2 f68285h = new Vector2(1.0f, 0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f68286i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f68287j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f68288k = 1.0f;

    public g() {
        this.f33471a = JointDef.JointType.PulleyJoint;
        this.f33474d = true;
    }
}
