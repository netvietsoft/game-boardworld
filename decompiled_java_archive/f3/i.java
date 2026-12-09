package f3;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class i extends i3.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AssetManager f65023c;

    public i(AssetManager assetManager, String str, Files.FileType fileType) {
        super(str.replace('\\', '/'), fileType);
        this.f65023c = assetManager;
    }

    @Override // i3.a
    public i3.a a(String str) {
        String strReplace = str.replace('\\', '/');
        return this.f66034a.getPath().length() == 0 ? new i(this.f65023c, new File(strReplace), this.f66035b) : new i(this.f65023c, new File(this.f66034a, strReplace), this.f66035b);
    }

    @Override // i3.a
    public boolean c() {
        if (this.f66035b != Files.FileType.Internal) {
            return super.c();
        }
        String path = this.f66034a.getPath();
        try {
            this.f65023c.open(path).close();
            return true;
        } catch (Exception unused) {
            try {
                return this.f65023c.list(path).length > 0;
            } catch (Exception unused2) {
                return false;
            }
        }
    }

    @Override // i3.a
    public File e() {
        return this.f66035b == Files.FileType.Local ? new File(d3.g.f64391e.d(), this.f66034a.getPath()) : super.e();
    }

    @Override // i3.a
    public long f() {
        if (this.f66035b == Files.FileType.Internal) {
            AssetFileDescriptor assetFileDescriptorOpenFd = null;
            try {
                assetFileDescriptorOpenFd = this.f65023c.openFd(this.f66034a.getPath());
                long length = assetFileDescriptorOpenFd.getLength();
                try {
                    assetFileDescriptorOpenFd.close();
                } catch (IOException unused) {
                }
                return length;
            } catch (IOException unused2) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (IOException unused3) {
                    }
                }
            } catch (Throwable th) {
                if (assetFileDescriptorOpenFd != null) {
                    try {
                        assetFileDescriptorOpenFd.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        }
        return super.f();
    }

    @Override // i3.a
    public i3.a j() {
        File parentFile = this.f66034a.getParentFile();
        if (parentFile == null) {
            parentFile = this.f66035b == Files.FileType.Absolute ? new File("/") : new File("");
        }
        return new i(this.f65023c, parentFile, this.f66035b);
    }

    @Override // i3.a
    public InputStream l() {
        if (this.f66035b != Files.FileType.Internal) {
            return super.l();
        }
        try {
            return this.f65023c.open(this.f66034a.getPath());
        } catch (IOException e10) {
            throw new GdxRuntimeException("Error reading file: " + this.f66034a + " (" + this.f66035b + ")", e10);
        }
    }

    @Override // i3.a
    public i3.a q(String str) {
        String strReplace = str.replace('\\', '/');
        if (this.f66034a.getPath().length() != 0) {
            return d3.g.f64391e.f(new File(this.f66034a.getParent(), strReplace).getPath(), this.f66035b);
        }
        throw new GdxRuntimeException("Cannot get the sibling of the root.");
    }

    public AssetFileDescriptor u() throws IOException {
        AssetManager assetManager = this.f65023c;
        if (assetManager != null) {
            return assetManager.openFd(k());
        }
        return null;
    }

    public i(AssetManager assetManager, File file, Files.FileType fileType) {
        super(file, fileType);
        this.f65023c = assetManager;
    }
}
