package f3;

import android.content.ContextWrapper;
import android.content.res.AssetManager;
import com.badlogic.gdx.Files;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class m0 implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AssetManager f65036c;

    public m0(AssetManager assetManager, ContextWrapper contextWrapper, boolean z10) {
        this.f65036c = assetManager;
        String absolutePath = contextWrapper.getFilesDir().getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath + "/";
        }
        this.f65035b = absolutePath;
        if (z10) {
            this.f65034a = g(contextWrapper);
        } else {
            this.f65034a = null;
        }
    }

    @Override // com.badlogic.gdx.Files
    public i3.a a(String str) {
        return new i(this.f65036c, str, Files.FileType.Internal);
    }

    @Override // com.badlogic.gdx.Files
    public String b() {
        return this.f65034a;
    }

    @Override // com.badlogic.gdx.Files
    public i3.a c(String str) {
        return new i((AssetManager) null, str, Files.FileType.Absolute);
    }

    @Override // com.badlogic.gdx.Files
    public String d() {
        return this.f65035b;
    }

    @Override // com.badlogic.gdx.Files
    public i3.a e(String str) {
        return new i((AssetManager) null, str, Files.FileType.Classpath);
    }

    @Override // com.badlogic.gdx.Files
    public i3.a f(String str, Files.FileType fileType) {
        return new i(fileType == Files.FileType.Internal ? this.f65036c : null, str, fileType);
    }

    public String g(ContextWrapper contextWrapper) {
        File externalFilesDir = contextWrapper.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            return null;
        }
        String absolutePath = externalFilesDir.getAbsolutePath();
        if (absolutePath.endsWith("/")) {
            return absolutePath;
        }
        return absolutePath + "/";
    }
}
