package f3;

import android.media.MediaPlayer;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e0 implements e3.a, MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f65009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MediaPlayer f65010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65011c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f65012d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f65013e = 1.0f;

    public e0(e eVar, MediaPlayer mediaPlayer) {
        this.f65009a = eVar;
        this.f65010b = mediaPlayer;
        mediaPlayer.setOnCompletionListener(this);
    }

    @Override // e3.a, com.badlogic.gdx.utils.n
    public void dispose() {
        MediaPlayer mediaPlayer = this.f65010b;
        if (mediaPlayer == null) {
            return;
        }
        try {
            try {
                mediaPlayer.release();
                this.f65010b = null;
                this.f65009a.x(this);
            } catch (Throwable unused) {
                d3.g.f64387a.log("AndroidMusic", "Error while disposing AndroidMusic instance, non-fatal");
            }
        } finally {
            this.f65010b = null;
            this.f65009a.x(this);
        }
    }

    @Override // e3.a
    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.f65010b;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            return mediaPlayer.isPlaying();
        } catch (IllegalStateException e10) {
            d3.g.f64387a.a("AndroidMusic", "Error while checking isPlaying", e10);
            return false;
        }
    }

    @Override // e3.a
    public void pause() {
        MediaPlayer mediaPlayer = this.f65010b;
        if (mediaPlayer == null) {
            return;
        }
        try {
            if (mediaPlayer.isPlaying()) {
                this.f65010b.pause();
            }
        } catch (IllegalStateException e10) {
            d3.g.f64387a.a("AndroidMusic", "Error trying to pause music", e10);
        }
        this.f65012d = false;
    }

    @Override // e3.a
    public void play() {
        MediaPlayer mediaPlayer = this.f65010b;
        if (mediaPlayer == null) {
            return;
        }
        try {
            if (!this.f65011c) {
                mediaPlayer.prepare();
                this.f65011c = true;
            }
            this.f65010b.start();
        } catch (IOException e10) {
            e = e10;
            d3.g.f64387a.a("AndroidMusic", "Error trying to play music", e);
        } catch (IllegalStateException e11) {
            e = e11;
            d3.g.f64387a.a("AndroidMusic", "Error trying to play music", e);
        }
    }

    @Override // e3.a
    public void s(boolean z10) {
        MediaPlayer mediaPlayer = this.f65010b;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.setLooping(z10);
    }

    @Override // e3.a
    public void stop() {
        MediaPlayer mediaPlayer = this.f65010b;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.stop();
        this.f65011c = false;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
    }
}
