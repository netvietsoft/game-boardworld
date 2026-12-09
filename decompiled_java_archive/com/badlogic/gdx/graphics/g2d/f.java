package com.badlogic.gdx.graphics.g2d;

import androidx.core.app.NotificationCompat;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.p0;
import com.badlogic.gdx.utils.z;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.badlogic.gdx.utils.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<ParticleEmitter> f33086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f33088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33090e;

    public f() {
        this.f33088c = 1.0f;
        this.f33089d = 1.0f;
        this.f33090e = 1.0f;
        this.f33086a = new com.badlogic.gdx.utils.b<>(8);
    }

    public com.badlogic.gdx.utils.b<ParticleEmitter> F() {
        return this.f33086a;
    }

    public boolean G() {
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!this.f33086a.get(i11).p()) {
                return false;
            }
        }
        return true;
    }

    public void H(i3.a aVar, k kVar) throws Throwable {
        I(aVar, kVar, null);
    }

    public void I(i3.a aVar, k kVar, String str) throws Throwable {
        M(aVar);
        K(kVar, str);
    }

    public void J(i3.a aVar, i3.a aVar2) throws Throwable {
        M(aVar);
        L(aVar2);
    }

    public void K(k kVar, String str) {
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            ParticleEmitter particleEmitter = this.f33086a.get(i11);
            if (particleEmitter.h().f33589b != 0) {
                com.badlogic.gdx.utils.b<i> bVar = new com.badlogic.gdx.utils.b<>();
                com.badlogic.gdx.utils.b.C0105b<String> it = particleEmitter.h().iterator();
                while (it.hasNext()) {
                    String name = new File(it.next().replace('\\', '/')).getName();
                    int iLastIndexOf = name.lastIndexOf(46);
                    if (iLastIndexOf != -1) {
                        name = name.substring(0, iLastIndexOf);
                    }
                    if (str != null) {
                        name = str + name;
                    }
                    i iVarD = kVar.d(name);
                    if (iVarD == null) {
                        throw new IllegalArgumentException("Atlas is missing region: " + name);
                    }
                    bVar.a(iVarD);
                }
                particleEmitter.K(bVar);
            }
        }
    }

    public void L(i3.a aVar) {
        this.f33087b = true;
        z zVar = new z(this.f33086a.f33589b);
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            ParticleEmitter particleEmitter = this.f33086a.get(i11);
            if (particleEmitter.h().f33589b != 0) {
                com.badlogic.gdx.utils.b<i> bVar = new com.badlogic.gdx.utils.b<>();
                com.badlogic.gdx.utils.b.C0105b<String> it = particleEmitter.h().iterator();
                while (it.hasNext()) {
                    String name = new File(it.next().replace('\\', '/')).getName();
                    i iVar = (i) zVar.f(name);
                    if (iVar == null) {
                        iVar = new i(N(aVar.a(name)));
                        zVar.r(name, iVar);
                    }
                    bVar.a(iVar);
                }
                particleEmitter.K(bVar);
            }
        }
    }

    public void M(i3.a aVar) throws Throwable {
        InputStream inputStreamL = aVar.l();
        this.f33086a.clear();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamL), NotificationCompat.FLAG_GROUP_SUMMARY);
                do {
                    try {
                        this.f33086a.a(P(bufferedReader2));
                    } catch (IOException e10) {
                        e = e10;
                        bufferedReader = bufferedReader2;
                        throw new GdxRuntimeException("Error loading effect: " + aVar, e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        p0.a(bufferedReader);
                        throw th;
                    }
                } while (bufferedReader2.readLine() != null);
                p0.a(bufferedReader2);
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Texture N(i3.a aVar) {
        return new Texture(aVar, false);
    }

    public ParticleEmitter O(ParticleEmitter particleEmitter) {
        return new ParticleEmitter(particleEmitter);
    }

    public ParticleEmitter P(BufferedReader bufferedReader) throws IOException {
        return new ParticleEmitter(bufferedReader);
    }

    public void Q(boolean z10) {
        R(z10, true);
    }

    public void R(boolean z10, boolean z11) {
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33086a.get(i11).C(z11);
        }
        if (z10) {
            float f10 = this.f33088c;
            if (f10 == 1.0f && this.f33089d == 1.0f && this.f33090e == 1.0f) {
                return;
            }
            T(1.0f / f10, 1.0f / this.f33089d, 1.0f / this.f33090e);
            this.f33090e = 1.0f;
            this.f33089d = 1.0f;
            this.f33088c = 1.0f;
        }
    }

    public void S(float f10) {
        T(f10, f10, f10);
    }

    public void T(float f10, float f11, float f12) {
        this.f33088c *= f10;
        this.f33089d *= f11;
        this.f33090e *= f12;
        com.badlogic.gdx.utils.b.C0105b<ParticleEmitter> it = this.f33086a.iterator();
        while (it.hasNext()) {
            ParticleEmitter next = it.next();
            next.F(f10, f11);
            next.E(f12);
        }
    }

    public void U(float f10, float f11) {
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33086a.get(i11).J(f10, f11);
        }
    }

    public void V() {
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33086a.get(i11).L();
        }
    }

    public void W(float f10) {
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33086a.get(i11).M(f10);
        }
    }

    public void d() {
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33086a.get(i11).d();
        }
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        if (this.f33087b) {
            int i10 = this.f33086a.f33589b;
            for (int i11 = 0; i11 < i10; i11++) {
                com.badlogic.gdx.utils.b.C0105b<i> it = this.f33086a.get(i11).j().iterator();
                while (it.hasNext()) {
                    it.next().f().dispose();
                }
            }
        }
    }

    public void o(a aVar) {
        int i10 = this.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33086a.get(i11).e(aVar);
        }
    }

    public f(f fVar) {
        this.f33088c = 1.0f;
        this.f33089d = 1.0f;
        this.f33090e = 1.0f;
        this.f33086a = new com.badlogic.gdx.utils.b<>(true, fVar.f33086a.f33589b);
        int i10 = fVar.f33086a.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f33086a.a(O(fVar.f33086a.get(i11)));
        }
    }
}
