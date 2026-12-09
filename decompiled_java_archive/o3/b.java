package o3;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.j0;

/* JADX INFO: loaded from: classes3.dex */
public class b extends c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j0 f68602i;

    public b(j0 j0Var, float f10, float f11, com.badlogic.gdx.graphics.a aVar) {
        this.f68602i = j0Var;
        m(f10, f11);
        k(aVar);
    }

    @Override // o3.c
    public void p(int i10, int i11, boolean z10) {
        Vector2 vector2A = this.f68602i.a(i(), h(), i10, i11);
        int iRound = Math.round(vector2A.f33321x);
        int iRound2 = Math.round(vector2A.f33322y);
        l((i10 - iRound) / 2, (i11 - iRound2) / 2, iRound, iRound2);
        a(z10);
    }
}
