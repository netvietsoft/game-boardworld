package com.badlogic.gdx.math;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class GridPoint2 implements Serializable {
    private static final long serialVersionUID = -4019969926331717380L;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f33309x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f33310y;

    public GridPoint2() {
    }

    public GridPoint2 add(GridPoint2 gridPoint2) {
        this.f33309x += gridPoint2.f33309x;
        this.f33310y += gridPoint2.f33310y;
        return this;
    }

    public GridPoint2 cpy() {
        return new GridPoint2(this);
    }

    public float dst(GridPoint2 gridPoint2) {
        int i10 = gridPoint2.f33309x - this.f33309x;
        int i11 = gridPoint2.f33310y - this.f33310y;
        return (float) Math.sqrt((i10 * i10) + (i11 * i11));
    }

    public float dst2(GridPoint2 gridPoint2) {
        int i10 = gridPoint2.f33309x - this.f33309x;
        int i11 = gridPoint2.f33310y - this.f33310y;
        return (i10 * i10) + (i11 * i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == getClass()) {
            GridPoint2 gridPoint2 = (GridPoint2) obj;
            if (this.f33309x == gridPoint2.f33309x && this.f33310y == gridPoint2.f33310y) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f33309x + 53) * 53) + this.f33310y;
    }

    public GridPoint2 set(GridPoint2 gridPoint2) {
        this.f33309x = gridPoint2.f33309x;
        this.f33310y = gridPoint2.f33310y;
        return this;
    }

    public GridPoint2 sub(GridPoint2 gridPoint2) {
        this.f33309x -= gridPoint2.f33309x;
        this.f33310y -= gridPoint2.f33310y;
        return this;
    }

    public String toString() {
        return "(" + this.f33309x + ", " + this.f33310y + ")";
    }

    public GridPoint2(int i10, int i11) {
        this.f33309x = i10;
        this.f33310y = i11;
    }

    public GridPoint2 add(int i10, int i11) {
        this.f33309x += i10;
        this.f33310y += i11;
        return this;
    }

    public float dst2(int i10, int i11) {
        int i12 = i10 - this.f33309x;
        int i13 = i11 - this.f33310y;
        return (i12 * i12) + (i13 * i13);
    }

    public GridPoint2 set(int i10, int i11) {
        this.f33309x = i10;
        this.f33310y = i11;
        return this;
    }

    public GridPoint2 sub(int i10, int i11) {
        this.f33309x -= i10;
        this.f33310y -= i11;
        return this;
    }

    public float dst(int i10, int i11) {
        int i12 = i10 - this.f33309x;
        int i13 = i11 - this.f33310y;
        return (float) Math.sqrt((i12 * i12) + (i13 * i13));
    }

    public GridPoint2(GridPoint2 gridPoint2) {
        this.f33309x = gridPoint2.f33309x;
        this.f33310y = gridPoint2.f33310y;
    }
}
