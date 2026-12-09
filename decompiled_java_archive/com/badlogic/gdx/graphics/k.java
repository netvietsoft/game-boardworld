package com.badlogic.gdx.graphics;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f33290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f33292h;

    public k(int i10, int i11, String str) {
        this(i10, i11, str, 0);
    }

    public boolean a(k kVar) {
        return kVar != null && this.f33285a == kVar.f33285a && this.f33286b == kVar.f33286b && this.f33288d == kVar.f33288d && this.f33287c == kVar.f33287c && this.f33290f.equals(kVar.f33290f) && this.f33291g == kVar.f33291g;
    }

    public int b() {
        return (this.f33292h << 8) + (this.f33291g & 255);
    }

    public int c() {
        int i10 = this.f33288d;
        if (i10 != 5132) {
            switch (i10) {
                case 5120:
                case 5121:
                    return this.f33286b;
                case 5122:
                case 5123:
                    return this.f33286b * 2;
                case 5124:
                case 5125:
                case 5126:
                    break;
                default:
                    return 0;
            }
        }
        return this.f33286b * 4;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return a((k) obj);
        }
        return false;
    }

    public int hashCode() {
        return (((b() * 541) + this.f33286b) * 541) + this.f33290f.hashCode();
    }

    public k(int i10, int i11, String str, int i12) {
        this(i10, i11, i10 == 4 ? 5121 : 5126, i10 == 4, str, i12);
    }

    public k(int i10, int i11, int i12, boolean z10, String str, int i13) {
        this.f33285a = i10;
        this.f33286b = i11;
        this.f33288d = i12;
        this.f33287c = z10;
        this.f33290f = str;
        this.f33291g = i13;
        this.f33292h = Integer.numberOfTrailingZeros(i10);
    }
}
