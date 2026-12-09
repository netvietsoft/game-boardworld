package f3;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class d implements d3.d {
    @Override // d3.d
    public void a(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    @Override // d3.d
    public void b(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // d3.d
    public void c(String str, String str2, Throwable th) {
        Log.i(str, str2, th);
    }

    @Override // d3.d
    public void log(String str, String str2) {
        Log.i(str, str2);
    }
}
