package f3;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65007a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f65008b = 0;

    public boolean a(MotionEvent motionEvent, n0 n0Var) throws Throwable {
        n0 n0Var2;
        if ((motionEvent.getSource() & 2) == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        long jNanoTime = System.nanoTime();
        synchronized (n0Var) {
            try {
                if (action == 7) {
                    n0Var2 = n0Var;
                    int x10 = (int) motionEvent.getX();
                    int y10 = (int) motionEvent.getY();
                    if (x10 != this.f65007a || y10 != this.f65008b) {
                        b(n0Var2, 4, x10, y10, 0, 0, jNanoTime);
                        this.f65007a = x10;
                        this.f65008b = y10;
                    }
                } else if (action != 8) {
                    n0Var2 = n0Var;
                } else {
                    try {
                        n0Var2 = n0Var;
                        b(n0Var2, 3, 0, 0, (int) (-Math.signum(motionEvent.getAxisValue(10))), (int) (-Math.signum(motionEvent.getAxisValue(9))), jNanoTime);
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                d3.g.f64387a.o().g();
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        throw th;
    }

    public final void b(n0 n0Var, int i10, int i11, int i12, int i13, int i14, long j10) {
        n0.j jVarObtain = n0Var.f65042g.obtain();
        jVarObtain.f65084a = j10;
        jVarObtain.f65086c = i11;
        jVarObtain.f65087d = i12;
        jVarObtain.f65085b = i10;
        jVarObtain.f65088e = i13;
        jVarObtain.f65089f = i14;
        n0Var.f65045j.add(jVarObtain);
    }
}
