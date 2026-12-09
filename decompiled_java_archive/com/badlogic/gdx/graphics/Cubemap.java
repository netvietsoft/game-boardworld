package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Cubemap extends f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Map<Application, com.badlogic.gdx.utils.b<Cubemap>> f32887j = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public c f32888i;

    public enum CubemapSide {
        PositiveX(0, 34069, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f, 0.0f),
        NegativeX(1, 34070, 0.0f, -1.0f, 0.0f, -1.0f, 0.0f, 0.0f),
        PositiveY(2, 34071, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f),
        NegativeY(3, 34072, 0.0f, 0.0f, -1.0f, 0.0f, -1.0f, 0.0f),
        PositiveZ(4, 34073, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f),
        NegativeZ(5, 34074, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, -1.0f);

        public final Vector3 direction;
        public final int glEnum;
        public final int index;
        public final Vector3 up;

        CubemapSide(int i10, int i11, float f10, float f11, float f12, float f13, float f14, float f15) {
            this.index = i10;
            this.glEnum = i11;
            this.up = new Vector3(f10, f11, f12);
            this.direction = new Vector3(f13, f14, f15);
        }

        public Vector3 getDirection(Vector3 vector3) {
            return vector3.set(this.direction);
        }

        public int getGLEnum() {
            return this.glEnum;
        }

        public Vector3 getUp(Vector3 vector3) {
            return vector3.set(this.up);
        }
    }

    public static void O(Application application) {
        f32887j.remove(application);
    }

    public static String P() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed cubemap/app: { ");
        Iterator<Application> it = f32887j.keySet().iterator();
        while (it.hasNext()) {
            sb.append(f32887j.get(it.next()).f33589b);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void Q(Application application) {
        com.badlogic.gdx.utils.b<Cubemap> bVar = f32887j.get(application);
        if (bVar == null) {
            return;
        }
        for (int i10 = 0; i10 < bVar.f33589b; i10++) {
            bVar.get(i10).T();
        }
    }

    public boolean R() {
        return this.f32888i.c();
    }

    public void S(c cVar) {
        if (!cVar.b()) {
            cVar.a();
        }
        u();
        K(this.f32922c, this.f32923d, true);
        L(this.f32924e, this.f32925f, true);
        J(this.f32926g, true);
        cVar.e();
        d3.g.f64393g.V(this.f32920a, 0);
    }

    public void T() {
        if (!R()) {
            throw new GdxRuntimeException("Tried to reload an unmanaged Cubemap");
        }
        this.f32921b = d3.g.f64393g.e();
        S(this.f32888i);
    }

    @Override // com.badlogic.gdx.graphics.f, com.badlogic.gdx.utils.n
    public void dispose() {
        if (this.f32921b == 0) {
            return;
        }
        d();
        if (this.f32888i.c()) {
            Map<Application, com.badlogic.gdx.utils.b<Cubemap>> map = f32887j;
            if (map.get(d3.g.f64387a) != null) {
                map.get(d3.g.f64387a).v(this, true);
            }
        }
    }
}
