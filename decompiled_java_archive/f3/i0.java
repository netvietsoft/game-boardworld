package f3;

import android.content.Context;
import android.view.MotionEvent;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class i0 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void a(MotionEvent motionEvent, n0 n0Var) throws Throwable {
        n0 n0Var2;
        n0 n0Var3;
        n0 n0Var4 = n0Var;
        int action = motionEvent.getAction() & 255;
        int action2 = (motionEvent.getAction() & 65280) >> 8;
        int pointerId = motionEvent.getPointerId(action2);
        long jNanoTime = System.nanoTime();
        synchronized (n0Var) {
            try {
                try {
                    try {
                        switch (action) {
                            case 0:
                            case 5:
                                n0Var2 = n0Var4;
                                int iA = n0Var2.A();
                                if (iA < 20) {
                                    n0Var2.f65052q[iA] = pointerId;
                                    int x10 = (int) motionEvent.getX(action2);
                                    int y10 = (int) motionEvent.getY(action2);
                                    int iD = d(motionEvent.getButtonState());
                                    if (iD != -1) {
                                        n0Var3 = n0Var;
                                        b(n0Var3, 0, x10, y10, iA, iD, jNanoTime);
                                    } else {
                                        n0Var3 = n0Var2;
                                    }
                                    n0Var3.f65046k[iA] = x10;
                                    n0Var3.f65047l[iA] = y10;
                                    n0Var3.f65048m[iA] = 0;
                                    n0Var3.f65049n[iA] = 0;
                                    n0Var3.f65050o[iA] = iD != -1;
                                    n0Var3.f65051p[iA] = iD;
                                    n0Var3.f65053r[iA] = motionEvent.getPressure(action2);
                                }
                                d3.g.f64387a.o().g();
                                return;
                            case 1:
                            case 3:
                            case 4:
                            case 6:
                                try {
                                    int iE = n0Var4.E(pointerId);
                                    if (iE != -1 && iE < 20) {
                                        n0Var4.f65052q[iE] = -1;
                                        int x11 = (int) motionEvent.getX(action2);
                                        int y11 = (int) motionEvent.getY(action2);
                                        int i10 = n0Var4.f65051p[iE];
                                        if (i10 == -1) {
                                            n0Var2 = n0Var4;
                                        } else if (action == 3) {
                                            b(n0Var4, 5, x11, y11, iE, i10, jNanoTime);
                                            n0Var2 = n0Var;
                                        } else {
                                            n0Var4 = n0Var;
                                            b(n0Var4, 1, x11, y11, iE, i10, jNanoTime);
                                            n0Var2 = n0Var4;
                                        }
                                        n0Var2.f65046k[iE] = x11;
                                        n0Var2.f65047l[iE] = y11;
                                        n0Var2.f65048m[iE] = 0;
                                        n0Var2.f65049n[iE] = 0;
                                        n0Var2.f65050o[iE] = false;
                                        n0Var2.f65051p[iE] = 0;
                                        n0Var2.f65053r[iE] = 0.0f;
                                        if (action == 3) {
                                            Arrays.fill(n0Var2.f65052q, -1);
                                            Arrays.fill(n0Var2.f65050o, false);
                                        }
                                    }
                                    d3.g.f64387a.o().g();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    throw th;
                                }
                            case 2:
                                int pointerCount = motionEvent.getPointerCount();
                                for (int i11 = 0; i11 < pointerCount; i11++) {
                                    int pointerId2 = motionEvent.getPointerId(i11);
                                    int x12 = (int) motionEvent.getX(i11);
                                    int y12 = (int) motionEvent.getY(i11);
                                    int iE2 = n0Var4.E(pointerId2);
                                    if (iE2 != -1) {
                                        if (iE2 >= 20) {
                                            d3.g.f64387a.o().g();
                                            return;
                                        }
                                        int i12 = n0Var4.f65051p[iE2];
                                        if (i12 != -1) {
                                            b(n0Var4, 2, x12, y12, iE2, i12, jNanoTime);
                                            n0Var4 = n0Var;
                                        } else {
                                            n0Var4 = n0Var;
                                            b(n0Var4, 4, x12, y12, iE2, 0, jNanoTime);
                                        }
                                        int[] iArr = n0Var4.f65048m;
                                        int[] iArr2 = n0Var4.f65046k;
                                        iArr[iE2] = x12 - iArr2[iE2];
                                        int[] iArr3 = n0Var4.f65049n;
                                        int[] iArr4 = n0Var4.f65047l;
                                        iArr3[iE2] = y12 - iArr4[iE2];
                                        iArr2[iE2] = x12;
                                        iArr4[iE2] = y12;
                                        n0Var4.f65053r[iE2] = motionEvent.getPressure(i11);
                                    }
                                }
                                d3.g.f64387a.o().g();
                                return;
                            default:
                                d3.g.f64387a.o().g();
                                return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public final void b(n0 n0Var, int i10, int i11, int i12, int i13, int i14, long j10) {
        n0.j jVarObtain = n0Var.f65042g.obtain();
        jVarObtain.f65084a = j10;
        jVarObtain.f65091h = i13;
        jVarObtain.f65086c = i11;
        jVarObtain.f65087d = i12;
        jVarObtain.f65085b = i10;
        jVarObtain.f65090g = i14;
        n0Var.f65045j.add(jVarObtain);
    }

    public boolean c(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch");
    }

    public final int d(int i10) {
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 8) {
            return 3;
        }
        return i10 == 16 ? 4 : -1;
    }
}
