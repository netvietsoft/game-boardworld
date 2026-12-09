package p7;

import android.os.Handler;
import android.os.Looper;
import com.google.firebase.crashlytics.FirebaseCrashlytics;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Looper.loop();
                    return;
                } catch (RuntimeException e10) {
                    if (!g.c(e10)) {
                        throw e10;
                    }
                    FirebaseCrashlytics.getInstance().recordException(e10);
                }
            }
        }
    }

    public static void b() {
        new Handler(Looper.getMainLooper()).post(new a());
    }

    public static boolean c(RuntimeException runtimeException) {
        String message = runtimeException.getMessage();
        if (message != null && message.contains("recycled twice")) {
            StackTraceElement[] stackTrace = runtimeException.getStackTrace();
            if (stackTrace.length > 0 && "android.view.InputEvent".equals(stackTrace[0].getClassName())) {
                return true;
            }
        }
        return false;
    }
}
