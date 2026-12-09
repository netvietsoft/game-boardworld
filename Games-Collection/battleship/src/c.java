package com.mygdx.screen.battleship;

import com.badlogic.gdx.math.GridPoint2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f61021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f61022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f61024d;

    public class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f61025a;

        public a(List list) {
            this.f61025a = list;
        }

        @Override // com.mygdx.screen.battleship.c.b
        public boolean a(int i10, int i11) {
            this.f61025a.add(new GridPoint2(i10, i11));
            return false;
        }
    }

    public interface b {
        boolean a(int i10, int i11);
    }

    public c(int i10) {
        this.f61021a = i10;
    }

    public void a(b bVar) {
        int i10 = this.f61022b;
        boolean z10 = this.f61024d;
        int i11 = z10 ? i10 + this.f61021a : i10 + 1;
        int i12 = this.f61023c;
        int i13 = i12 - 1;
        int i14 = z10 ? i12 + 1 : i12 + this.f61021a;
        for (int i15 = i10 - 1; i15 <= i11; i15++) {
            for (int i16 = i13; i16 <= i14; i16++) {
                bVar.a(i15, i16);
            }
        }
    }

    public boolean b(b bVar) {
        for (int i10 = 0; i10 < this.f61021a; i10++) {
            if (this.f61024d) {
                if (bVar.a(this.f61022b + i10, this.f61023c)) {
                    return false;
                }
            } else if (bVar.a(this.f61022b, this.f61023c + i10)) {
                return false;
            }
        }
        return true;
    }

    public List<GridPoint2> c() {
        ArrayList arrayList = new ArrayList();
        b(new a(arrayList));
        return arrayList;
    }

    public void d(int i10, int i11) {
        this.f61022b = i10;
        this.f61023c = i11;
    }
}
