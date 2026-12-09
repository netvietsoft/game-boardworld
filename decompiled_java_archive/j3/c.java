package j3;

import com.badlogic.gdx.graphics.glutils.HdpiMode;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HdpiMode f66554a = HdpiMode.Logical;

    public static void a(int i10, int i11, int i12, int i13) {
        if (f66554a != HdpiMode.Logical || (d3.g.f64388b.getWidth() == d3.g.f64388b.a() && d3.g.f64388b.getHeight() == d3.g.f64388b.f())) {
            d3.g.f64393g.j0(i10, i11, i12, i13);
        } else {
            d3.g.f64393g.j0(c(i10), d(i11), c(i12), d(i13));
        }
    }

    public static void b(int i10, int i11, int i12, int i13) {
        if (f66554a != HdpiMode.Logical || (d3.g.f64388b.getWidth() == d3.g.f64388b.a() && d3.g.f64388b.getHeight() == d3.g.f64388b.f())) {
            d3.g.f64393g.A(i10, i11, i12, i13);
        } else {
            d3.g.f64393g.A(c(i10), d(i11), c(i12), d(i13));
        }
    }

    public static int c(int i10) {
        return (int) ((i10 * d3.g.f64388b.a()) / d3.g.f64388b.getWidth());
    }

    public static int d(int i10) {
        return (int) ((i10 * d3.g.f64388b.f()) / d3.g.f64388b.getHeight());
    }
}
