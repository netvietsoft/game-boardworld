package f3;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class f implements com.badlogic.gdx.utils.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f65014a;

    public f(Context context) {
        this.f65014a = (ClipboardManager) context.getSystemService("clipboard");
    }

    @Override // com.badlogic.gdx.utils.h
    public void a(String str) {
        this.f65014a.setPrimaryClip(ClipData.newPlainText(str, str));
    }

    @Override // com.badlogic.gdx.utils.h
    public String b() {
        CharSequence text;
        ClipData primaryClip = this.f65014a.getPrimaryClip();
        if (primaryClip == null || (text = primaryClip.getItemAt(0).getText()) == null) {
            return null;
        }
        return text.toString();
    }
}
