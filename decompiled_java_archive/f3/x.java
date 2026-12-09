package f3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vibrator f65120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AudioAttributes f65121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VibrationAttributes f65122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f65123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f65124e;

    public x(Context context) {
        this.f65123d = false;
        this.f65124e = false;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            this.f65120a = r.a(context.getSystemService("vibrator_manager")).getDefaultVibrator();
        } else {
            this.f65120a = (Vibrator) context.getSystemService("vibrator");
        }
        Vibrator vibrator = this.f65120a;
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        this.f65123d = true;
        if (i10 >= 29) {
            if (this.f65120a.hasAmplitudeControl()) {
                this.f65124e = true;
            }
            if (i10 >= 33) {
                this.f65122c = w.a().setUsage(19).build();
            } else {
                this.f65121b = new AudioAttributes.Builder().setContentType(4).setUsage(14).build();
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public void a(int i10) {
        if (this.f65123d) {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f65120a.vibrate(VibrationEffect.createOneShot(i10, -1));
            } else {
                this.f65120a.vibrate(i10);
            }
        }
    }
}
