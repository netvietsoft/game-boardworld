package com.mygdx.screen.gobblet;

import com.badlogic.gdx.math.f;
import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[][] f61195f = {new int[]{0, 1, 2}, new int[]{3, 4, 5}, new int[]{6, 7, 8}, new int[]{0, 3, 6}, new int[]{1, 4, 7}, new int[]{2, 5, 8}, new int[]{0, 4, 8}, new int[]{2, 4, 6}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b8.b> f61196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b8.a> f61197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<b8.a> f61198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f61199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f61200e;

    /* JADX INFO: renamed from: com.mygdx.screen.gobblet.a$a, reason: collision with other inner class name */
    public class C1472a implements Comparator<b> {
        public C1472a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            float f10 = bVar.f61204c;
            float f11 = bVar2.f61204c;
            if (f10 < f11) {
                return 1;
            }
            if (f10 > f11) {
                return -1;
            }
            return Float.compare(bVar.f61205d, bVar2.f61205d);
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b8.a f61202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b8.b f61203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f61204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f61205d;

        public b(b8.a aVar, b8.b bVar) {
            this.f61202a = aVar;
            this.f61203b = bVar;
        }
    }

    public a(com.badlogic.gdx.utils.b<b8.b> bVar, com.badlogic.gdx.utils.b<b8.a> bVar2, com.badlogic.gdx.utils.b<b8.a> bVar3) {
        this.f61196a = bVar;
        this.f61197b = bVar2;
        this.f61198c = bVar3;
    }

    public final boolean a(int i10, b8.b bVar) {
        com.badlogic.gdx.utils.b<b8.a> bVarG = g(i10);
        for (int i11 = 0; i11 < bVarG.f33589b; i11++) {
            b8.a aVar = bVarG.get(i11);
            if (aVar.f27790c == null && e(aVar, bVar)) {
                return true;
            }
        }
        return false;
    }

    public b b(int i10) {
        int i11 = i10 == 1 ? 2 : 1;
        com.badlogic.gdx.utils.b bVar = new com.badlogic.gdx.utils.b();
        com.badlogic.gdx.utils.b<b8.a> bVarG = g(i10);
        for (int i12 = 0; i12 < bVarG.f33589b; i12++) {
            b8.a aVar = bVarG.get(i12);
            if (aVar.f27790c == null) {
                int i13 = 0;
                while (true) {
                    com.badlogic.gdx.utils.b<b8.b> bVar2 = this.f61196a;
                    if (i13 < bVar2.f33589b) {
                        b8.b bVar3 = bVar2.get(i13);
                        if (e(aVar, bVar3)) {
                            b bVar4 = new b(aVar, bVar3);
                            b8.a aVar2 = bVar3.f27795b;
                            bVar3.f27795b = aVar;
                            aVar.f27790c = bVar3;
                            this.f61199d = false;
                            bVar4.f61204c = h(i10);
                            if (this.f61199d) {
                                bVar4.f61205d = 0.0f;
                            } else {
                                this.f61200e = false;
                                bVar4.f61205d = h(i11);
                                if (this.f61200e) {
                                    bVar4.f61204c = 0.0f;
                                }
                            }
                            bVar3.f27795b = aVar2;
                            aVar.f27790c = null;
                            bVar.a(bVar4);
                        }
                        i13++;
                    }
                }
            }
        }
        if (bVar.f33589b == 0) {
            return null;
        }
        bVar.sort(new C1472a());
        com.badlogic.gdx.utils.b bVar5 = new com.badlogic.gdx.utils.b();
        for (int i14 = 0; i14 < bVar.f33589b; i14++) {
            b bVar6 = (b) bVar.get(i14);
            if (bVar6.f61204c == ((b) bVar.first()).f61204c && bVar6.f61205d == ((b) bVar.first()).f61205d) {
                bVar5.a(bVar6);
            }
        }
        return (b) bVar5.get(f.u(0, bVar5.f33589b - 1));
    }

    public int[] c(int i10) {
        for (int[] iArr : f61195f) {
            for (int i11 : iArr) {
                b8.a aVar = this.f61196a.get(i11).f27795b;
                if (aVar == null || aVar.f27788a != i10) {
                }
            }
            return iArr;
        }
        return null;
    }

    public boolean d(int i10) {
        com.badlogic.gdx.utils.b<b8.a> bVarG = g(i10);
        for (int i11 = 0; i11 < bVarG.f33589b; i11++) {
            b8.a aVar = bVarG.get(i11);
            if (aVar.f27790c == null) {
                int i12 = 0;
                while (true) {
                    com.badlogic.gdx.utils.b<b8.b> bVar = this.f61196a;
                    if (i12 >= bVar.f33589b) {
                        break;
                    }
                    if (e(aVar, bVar.get(i12))) {
                        return false;
                    }
                    i12++;
                }
            }
        }
        return true;
    }

    public boolean e(b8.a aVar, b8.b bVar) {
        if (aVar == null) {
            return false;
        }
        b8.a aVar2 = bVar.f27795b;
        if (aVar2 == null) {
            return true;
        }
        return aVar.f27788a != aVar2.f27788a && aVar.f27789b > aVar2.f27789b;
    }

    public final int f(int i10, int[] iArr) {
        int i11 = 0;
        for (int i12 : iArr) {
            b8.a aVar = this.f61196a.get(i12).f27795b;
            if (aVar == null) {
                i11++;
            } else if (aVar.f27788a == i10) {
                continue;
            } else {
                if (!a(i10, this.f61196a.get(i12))) {
                    return 0;
                }
                i11++;
            }
        }
        if (i11 == 0) {
            this.f61199d = true;
        }
        if (i11 == 1) {
            this.f61200e = true;
        }
        int length = iArr.length - i11;
        if (length <= 1) {
            return 0;
        }
        return (int) Math.pow(10.0d, length - 1);
    }

    public final com.badlogic.gdx.utils.b<b8.a> g(int i10) {
        return i10 == 1 ? this.f61197b : this.f61198c;
    }

    public final float h(int i10) {
        int[][] iArr = f61195f;
        float f10 = 0.0f;
        for (int[] iArr2 : iArr) {
            f10 += f(i10, iArr2);
        }
        return f10;
    }

    public void i(b8.a aVar, b8.b bVar) {
        bVar.f27795b = aVar;
        aVar.f27790c = bVar;
    }
}
