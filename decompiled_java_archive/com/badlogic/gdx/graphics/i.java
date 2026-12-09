package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class i extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map<Application, com.badlogic.gdx.utils.b<i>> f33284i = new HashMap();

    public static void O(Application application) {
        f33284i.remove(application);
    }

    public static void P(Application application) {
        com.badlogic.gdx.utils.b<i> bVar = f33284i.get(application);
        if (bVar == null) {
            return;
        }
        for (int i10 = 0; i10 < bVar.f33589b; i10++) {
            bVar.get(i10).S();
        }
    }

    public boolean Q() {
        throw null;
    }

    public final void R(j jVar) {
        u();
        d3.g.f64395i.W(35866, 0, jVar.c(), jVar.getWidth(), jVar.getHeight(), jVar.e(), 0, jVar.c(), jVar.f(), null);
        if (!jVar.b()) {
            jVar.a();
        }
        jVar.d();
        H(this.f32922c, this.f32923d);
        I(this.f32924e, this.f32925f);
        d3.g.f64393g.V(this.f32920a, 0);
    }

    public void S() {
        if (!Q()) {
            throw new GdxRuntimeException("Tried to reload an unmanaged TextureArray");
        }
        this.f32921b = d3.g.f64393g.e();
        R(null);
    }
}
