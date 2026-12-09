package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.g2d.f;
import com.badlogic.gdx.graphics.g2d.k;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.n;
/* JADX INFO: loaded from: classes3.dex */
public class ParticleEffectActor extends Actor implements n {
    private boolean autoRemove;
    protected boolean isRunning;
    protected float lastDelta;
    protected boolean ownsEffect;
    private final f particleEffect;
    private boolean resetOnStart;

    public ParticleEffectActor(f fVar, boolean z10) {
        this.particleEffect = fVar;
        this.resetOnStart = z10;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float f10) {
        super.act(f10);
        this.lastDelta += f10;
        if (this.autoRemove && this.particleEffect.G()) {
            remove();
        }
    }

    public void allowCompletion() {
        this.particleEffect.d();
    }

    public void cancel() {
        this.isRunning = true;
    }

    @Override // com.badlogic.gdx.utils.n
    public void dispose() {
        if (this.ownsEffect) {
            this.particleEffect.dispose();
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(com.badlogic.gdx.graphics.g2d.a aVar, float f10) {
        this.particleEffect.U(getX(), getY());
        float f11 = this.lastDelta;
        if (f11 > 0.0f) {
            this.particleEffect.W(f11);
            this.lastDelta = 0.0f;
        }
        if (this.isRunning) {
            this.particleEffect.o(aVar);
            this.isRunning = !this.particleEffect.G();
        }
    }

    public f getEffect() {
        return this.particleEffect;
    }

    public boolean isAutoRemove() {
        return this.autoRemove;
    }

    public boolean isResetOnStart() {
        return this.resetOnStart;
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Actor
    public void scaleChanged() {
        super.scaleChanged();
        this.particleEffect.T(getScaleX(), getScaleY(), getScaleY());
    }

    public ParticleEffectActor setAutoRemove(boolean z10) {
        this.autoRemove = z10;
        return this;
    }

    public ParticleEffectActor setResetOnStart(boolean z10) {
        this.resetOnStart = z10;
        return this;
    }

    public void start() {
        this.isRunning = true;
        if (this.resetOnStart) {
            this.particleEffect.Q(false);
        }
        this.particleEffect.V();
    }

    public ParticleEffectActor(i3.a aVar, k kVar) throws Throwable {
        f fVar = new f();
        this.particleEffect = fVar;
        fVar.H(aVar, kVar);
        this.ownsEffect = true;
    }

    public ParticleEffectActor(i3.a aVar, i3.a aVar2) throws Throwable {
        f fVar = new f();
        this.particleEffect = fVar;
        fVar.J(aVar, aVar2);
        this.ownsEffect = true;
    }
}
