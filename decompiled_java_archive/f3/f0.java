package f3;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import com.badlogic.gdx.Net;

/* JADX INFO: loaded from: classes.dex */
public class f0 implements Net {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f65015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l3.a f65016b;

    public f0(b bVar, c cVar) {
        this.f65015a = bVar;
        this.f65016b = new l3.a(cVar.f65003u);
    }

    @Override // com.badlogic.gdx.Net
    public boolean a(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (!(this.f65015a.getContext() instanceof Activity)) {
                intent.addFlags(268435456);
            }
            this.f65015a.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }
}
