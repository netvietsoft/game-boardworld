package o3;

import com.badlogic.gdx.graphics.g;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.j0;
/* JADX INFO: loaded from: classes3.dex */
public class a extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f68597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f68598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f68599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f68600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j0 f68601m;

    public a(float f10, float f11) {
        this(f10, f11, 0.0f, 0.0f, new g());
    }

    @Override // o3.c
    public void p(int i10, int i11, boolean z10) {
        float f10 = this.f68597i;
        float f11 = this.f68598j;
        Vector2 vector2A = this.f68601m.a(f10, f11, i10, i11);
        int iRound = Math.round(vector2A.f33321x);
        int iRound2 = Math.round(vector2A.f33322y);
        if (iRound < i10) {
            float f12 = iRound2;
            float f13 = f12 / f11;
            float fMin = (i10 - iRound) * (f11 / f12);
            float f14 = this.f68599k;
            if (f14 > 0.0f) {
                fMin = Math.min(fMin, f14 - this.f68597i);
            }
            f10 += fMin;
            iRound += Math.round(fMin * f13);
        }
        if (iRound2 < i11) {
            float f15 = iRound;
            float f16 = f15 / f10;
            float fMin2 = (i11 - iRound2) * (f10 / f15);
            float f17 = this.f68600l;
            if (f17 > 0.0f) {
                fMin2 = Math.min(fMin2, f17 - this.f68598j);
            }
            f11 += fMin2;
            iRound2 += Math.round(fMin2 * f16);
        }
        m(f10, f11);
        l((i10 - iRound) / 2, (i11 - iRound2) / 2, iRound, iRound2);
        a(z10);
    }

    public a(float f10, float f11, float f12, float f13, com.badlogic.gdx.graphics.a aVar) {
        this.f68601m = j0.f33659b;
        this.f68597i = f10;
        this.f68598j = f11;
        this.f68599k = f12;
        this.f68600l = f13;
        k(aVar);
    }
}
