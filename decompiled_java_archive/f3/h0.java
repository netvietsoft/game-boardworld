package f3;

import android.media.AudioManager;
import android.media.SoundPool;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements e3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SoundPool f65019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager f65020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.badlogic.gdx.utils.s f65022d = new com.badlogic.gdx.utils.s(8);

    public h0(SoundPool soundPool, AudioManager audioManager, int i10) {
        this.f65019a = soundPool;
        this.f65020b = audioManager;
        this.f65021c = i10;
    }

    public long d(float f10) {
        com.badlogic.gdx.utils.s sVar = this.f65022d;
        if (sVar.f33719b == 8) {
            sVar.h();
        }
        int iPlay = this.f65019a.play(this.f65021c, f10, f10, 1, 0, 1.0f);
        if (iPlay == 0) {
            return -1L;
        }
        this.f65022d.f(0, iPlay);
        return iPlay;
    }

    @Override // e3.b, com.badlogic.gdx.utils.n
    public void dispose() {
        this.f65019a.unload(this.f65021c);
    }

    @Override // e3.b
    public long play() {
        return d(1.0f);
    }

    @Override // e3.b
    public void stop() {
        int i10 = this.f65022d.f33719b;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f65019a.stop(this.f65022d.e(i11));
        }
    }
}
