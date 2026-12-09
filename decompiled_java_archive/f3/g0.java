package f3;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class g0 implements d3.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f65017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f65018b;

    public g0(SharedPreferences sharedPreferences) {
        this.f65017a = sharedPreferences;
    }

    @Override // d3.k
    public boolean a(String str, boolean z10) {
        return this.f65017a.getBoolean(str, z10);
    }

    @Override // d3.k
    public int b(String str, int i10) {
        return this.f65017a.getInt(str, i10);
    }

    @Override // d3.k
    public d3.k c(String str, int i10) {
        e();
        this.f65018b.putInt(str, i10);
        return this;
    }

    @Override // d3.k
    public boolean contains(String str) {
        return this.f65017a.contains(str);
    }

    @Override // d3.k
    public String d(String str, String str2) {
        return this.f65017a.getString(str, str2);
    }

    public final void e() {
        if (this.f65018b == null) {
            this.f65018b = this.f65017a.edit();
        }
    }

    @Override // d3.k
    public void flush() {
        SharedPreferences.Editor editor = this.f65018b;
        if (editor != null) {
            editor.apply();
            this.f65018b = null;
        }
    }

    @Override // d3.k
    public d3.k putBoolean(String str, boolean z10) {
        e();
        this.f65018b.putBoolean(str, z10);
        return this;
    }

    @Override // d3.k
    public d3.k putString(String str, String str2) {
        e();
        this.f65018b.putString(str, str2);
        return this;
    }
}
