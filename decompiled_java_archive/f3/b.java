package f3;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import com.badlogic.gdx.Application;

/* JADX INFO: loaded from: classes.dex */
public interface b extends Application {
    y f();

    com.badlogic.gdx.utils.b<Runnable> g();

    Context getContext();

    Handler getHandler();

    WindowManager getWindowManager();

    Window h();

    com.badlogic.gdx.utils.b<Runnable> k();

    void p(boolean z10);

    com.badlogic.gdx.utils.n0<d3.j> r();

    void startActivity(Intent intent);
}
