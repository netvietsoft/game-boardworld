package s7;

import com.badlogic.gdx.utils.s;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s[] f70744a = new s[12];

    public b(com.mygdx.screen.anquan.a[] aVarArr) {
        for (int i10 = 0; i10 < 12; i10++) {
            this.f70744a[i10] = new s();
            aVarArr[i10].H(this.f70744a[i10]);
        }
    }

    public final int a(int i10, int i11) {
        int iC = c(i10, i11);
        s[] sVarArr = this.f70744a;
        int i12 = 0;
        if (sVarArr[i10].f33719b > 0 || sVarArr[iC].f33719b == 0) {
            return 0;
        }
        int iE = 0;
        while (true) {
            s sVar = this.f70744a[iC];
            if (i12 >= sVar.f33719b) {
                sVar.c();
                return iE + a(c(iC, i11), i11);
            }
            iE += sVar.e(i12);
            i12++;
        }
    }

    public final boolean b(int i10) {
        return i10 == 5 || i10 == 11;
    }

    public final int c(int i10, int i11) {
        return (i11 == 1 ? i10 + 1 : i10 + 11) % 12;
    }

    public int d(int i10, int i11) {
        if (b(i10)) {
            return 0;
        }
        s sVar = this.f70744a[i10];
        if (sVar.f33719b == 0) {
            return a(i10, i11);
        }
        s sVar2 = new s(sVar);
        this.f70744a[i10].c();
        int iC = c(i10, i11);
        for (int i12 = 0; i12 < sVar2.f33719b; i12++) {
            this.f70744a[iC].a(sVar2.e(i12));
            iC = c(iC, i11);
        }
        return this.f70744a[iC].f33719b == 0 ? a(iC, i11) : d(iC, i11);
    }
}
