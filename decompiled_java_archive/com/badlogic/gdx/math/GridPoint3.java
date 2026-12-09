package com.badlogic.gdx.math;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class GridPoint3 implements Serializable {
    private static final long serialVersionUID = 5922187982746752830L;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f33311x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33312y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f33313z;

    public GridPoint3() {
    }

    public GridPoint3 add(GridPoint3 gridPoint3) {
        this.f33311x += gridPoint3.f33311x;
        this.f33312y += gridPoint3.f33312y;
        this.f33313z += gridPoint3.f33313z;
        return this;
    }

    public GridPoint3 cpy() {
        return new GridPoint3(this);
    }

    public float dst(GridPoint3 gridPoint3) {
        int i10 = gridPoint3.f33311x - this.f33311x;
        int i11 = gridPoint3.f33312y - this.f33312y;
        int i12 = gridPoint3.f33313z - this.f33313z;
        return (float) Math.sqrt((i10 * i10) + (i11 * i11) + (i12 * i12));
    }

    public float dst2(GridPoint3 gridPoint3) {
        int i10 = gridPoint3.f33311x - this.f33311x;
        int i11 = gridPoint3.f33312y - this.f33312y;
        int i12 = gridPoint3.f33313z - this.f33313z;
        return (i10 * i10) + (i11 * i11) + (i12 * i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            GridPoint3 gridPoint3 = (GridPoint3) obj;
            if (this.f33311x == gridPoint3.f33311x && this.f33312y == gridPoint3.f33312y && this.f33313z == gridPoint3.f33313z) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f33311x + 17) * 17) + this.f33312y) * 17) + this.f33313z;
    }

    public GridPoint3 set(GridPoint3 gridPoint3) {
        this.f33311x = gridPoint3.f33311x;
        this.f33312y = gridPoint3.f33312y;
        this.f33313z = gridPoint3.f33313z;
        return this;
    }

    public GridPoint3 sub(GridPoint3 gridPoint3) {
        this.f33311x -= gridPoint3.f33311x;
        this.f33312y -= gridPoint3.f33312y;
        this.f33313z -= gridPoint3.f33313z;
        return this;
    }

    public String toString() {
        return "(" + this.f33311x + ", " + this.f33312y + ", " + this.f33313z + ")";
    }

    public GridPoint3(int i10, int i11, int i12) {
        this.f33311x = i10;
        this.f33312y = i11;
        this.f33313z = i12;
    }

    public GridPoint3 add(int i10, int i11, int i12) {
        this.f33311x += i10;
        this.f33312y += i11;
        this.f33313z += i12;
        return this;
    }

    public float dst2(int i10, int i11, int i12) {
        int i13 = i10 - this.f33311x;
        int i14 = i11 - this.f33312y;
        int i15 = i12 - this.f33313z;
        return (i13 * i13) + (i14 * i14) + (i15 * i15);
    }

    public GridPoint3 set(int i10, int i11, int i12) {
        this.f33311x = i10;
        this.f33312y = i11;
        this.f33313z = i12;
        return this;
    }

    public GridPoint3 sub(int i10, int i11, int i12) {
        this.f33311x -= i10;
        this.f33312y -= i11;
        this.f33313z -= i12;
        return this;
    }

    public float dst(int i10, int i11, int i12) {
        int i13 = i10 - this.f33311x;
        int i14 = i11 - this.f33312y;
        int i15 = i12 - this.f33313z;
        return (float) Math.sqrt((i13 * i13) + (i14 * i14) + (i15 * i15));
    }

    public GridPoint3(GridPoint3 gridPoint3) {
        this.f33311x = gridPoint3.f33311x;
        this.f33312y = gridPoint3.f33312y;
        this.f33313z = gridPoint3.f33313z;
    }
}
