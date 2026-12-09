package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.utils.f0;

/* JADX INFO: loaded from: classes.dex */
public class g extends f0<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f33091a;

    public class a extends f {
        public a(f fVar) {
            super(fVar);
        }

        public void X() {
            g.this.free(this);
        }
    }

    public g(f fVar, int i10, int i11) {
        super(i10, i11);
        this.f33091a = fVar;
    }

    @Override // com.badlogic.gdx.utils.f0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void free(a aVar) {
        super.free(aVar);
        aVar.Q(false);
        float f10 = aVar.f33088c;
        f fVar = this.f33091a;
        if (f10 == fVar.f33088c && aVar.f33089d == fVar.f33089d && aVar.f33090e == fVar.f33090e) {
            return;
        }
        com.badlogic.gdx.utils.b<ParticleEmitter> bVarF = aVar.F();
        com.badlogic.gdx.utils.b<ParticleEmitter> bVarF2 = this.f33091a.F();
        for (int i10 = 0; i10 < bVarF.f33589b; i10++) {
            ParticleEmitter particleEmitter = bVarF.get(i10);
            ParticleEmitter particleEmitter2 = bVarF2.get(i10);
            particleEmitter.s(particleEmitter2);
            particleEmitter.r(particleEmitter2);
        }
        f fVar2 = this.f33091a;
        aVar.f33088c = fVar2.f33088c;
        aVar.f33089d = fVar2.f33089d;
        aVar.f33090e = fVar2.f33090e;
    }

    @Override // com.badlogic.gdx.utils.f0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a newObject() {
        a aVar = new a(this.f33091a);
        aVar.V();
        return aVar;
    }
}
