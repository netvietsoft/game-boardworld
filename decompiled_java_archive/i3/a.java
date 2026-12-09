package i3;

import androidx.core.app.NotificationCompat;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.p0;
import d3.g;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f66034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Files.FileType f66035b;

    /* JADX INFO: renamed from: i3.a$a, reason: collision with other inner class name */
    public static /* synthetic */ class C1537a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66036a;

        static {
            int[] iArr = new int[Files.FileType.values().length];
            f66036a = iArr;
            try {
                iArr[Files.FileType.Internal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f66036a[Files.FileType.Classpath.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f66036a[Files.FileType.Absolute.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f66036a[Files.FileType.External.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public a() {
    }

    public a a(String str) {
        return this.f66034a.getPath().length() == 0 ? new a(new File(str), this.f66035b) : new a(new File(this.f66034a, str), this.f66035b);
    }

    public final int b() {
        int iF = (int) f();
        return iF != 0 ? iF : NotificationCompat.FLAG_GROUP_SUMMARY;
    }

    public boolean c() {
        int i10 = C1537a.f66036a[this.f66035b.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return e().exists();
            }
        } else if (e().exists()) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("/");
        sb.append(this.f66034a.getPath().replace('\\', '/'));
        return a.class.getResource(sb.toString()) != null;
    }

    public String d() {
        String name = this.f66034a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? "" : name.substring(iLastIndexOf + 1);
    }

    public File e() {
        return this.f66035b == Files.FileType.External ? new File(g.f64391e.b(), this.f66034a.getPath()) : this.f66034a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f66035b == aVar.f66035b && k().equals(aVar.k());
    }

    public long f() {
        Files.FileType fileType = this.f66035b;
        if (fileType != Files.FileType.Classpath && (fileType != Files.FileType.Internal || this.f66034a.exists())) {
            return e().length();
        }
        InputStream inputStreamL = l();
        try {
            return inputStreamL.available();
        } catch (Exception unused) {
            return 0L;
        } finally {
            p0.a(inputStreamL);
        }
    }

    public void g() {
        Files.FileType fileType = this.f66035b;
        if (fileType == Files.FileType.Classpath) {
            throw new GdxRuntimeException("Cannot mkdirs with a classpath file: " + this.f66034a);
        }
        if (fileType != Files.FileType.Internal) {
            e().mkdirs();
            return;
        }
        throw new GdxRuntimeException("Cannot mkdirs with an internal file: " + this.f66034a);
    }

    public String h() {
        return this.f66034a.getName();
    }

    public int hashCode() {
        return ((37 + this.f66035b.hashCode()) * 67) + k().hashCode();
    }

    public String i() {
        String name = this.f66034a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? name : name.substring(0, iLastIndexOf);
    }

    public a j() {
        File parentFile = this.f66034a.getParentFile();
        if (parentFile == null) {
            parentFile = this.f66035b == Files.FileType.Absolute ? new File("/") : new File("");
        }
        return new a(parentFile, this.f66035b);
    }

    public String k() {
        return this.f66034a.getPath().replace('\\', '/');
    }

    public InputStream l() {
        Files.FileType fileType = this.f66035b;
        if (fileType == Files.FileType.Classpath || ((fileType == Files.FileType.Internal && !e().exists()) || (this.f66035b == Files.FileType.Local && !e().exists()))) {
            InputStream resourceAsStream = a.class.getResourceAsStream("/" + this.f66034a.getPath().replace('\\', '/'));
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            throw new GdxRuntimeException("File not found: " + this.f66034a + " (" + this.f66035b + ")");
        }
        try {
            return new FileInputStream(e());
        } catch (Exception e10) {
            if (e().isDirectory()) {
                throw new GdxRuntimeException("Cannot open a stream to a directory: " + this.f66034a + " (" + this.f66035b + ")", e10);
            }
            throw new GdxRuntimeException("Error reading file: " + this.f66034a + " (" + this.f66035b + ")", e10);
        }
    }

    public byte[] m() {
        InputStream inputStreamL = l();
        try {
            try {
                byte[] bArrD = p0.d(inputStreamL, b());
                p0.a(inputStreamL);
                return bArrD;
            } catch (IOException e10) {
                throw new GdxRuntimeException("Error reading file: " + this, e10);
            }
        } catch (Throwable th) {
            p0.a(inputStreamL);
            throw th;
        }
    }

    public String n(String str) {
        StringBuilder sb = new StringBuilder(b());
        InputStreamReader inputStreamReader = null;
        try {
            try {
                inputStreamReader = str == null ? new InputStreamReader(l()) : new InputStreamReader(l(), str);
                char[] cArr = new char[NotificationCompat.FLAG_LOCAL_ONLY];
                while (true) {
                    int i10 = inputStreamReader.read(cArr);
                    if (i10 == -1) {
                        p0.a(inputStreamReader);
                        return sb.toString();
                    }
                    sb.append(cArr, 0, i10);
                }
            } catch (IOException e10) {
                throw new GdxRuntimeException("Error reading layout file: " + this, e10);
            }
        } catch (Throwable th) {
            p0.a(inputStreamReader);
            throw th;
        }
    }

    public BufferedReader o(int i10) {
        return new BufferedReader(new InputStreamReader(l()), i10);
    }

    public Reader p(String str) {
        InputStream inputStreamL = l();
        try {
            return new InputStreamReader(inputStreamL, str);
        } catch (UnsupportedEncodingException e10) {
            p0.a(inputStreamL);
            throw new GdxRuntimeException("Error reading file: " + this, e10);
        }
    }

    public a q(String str) {
        if (this.f66034a.getPath().length() != 0) {
            return new a(new File(this.f66034a.getParent(), str), this.f66035b);
        }
        throw new GdxRuntimeException("Cannot get the sibling of the root.");
    }

    public Files.FileType r() {
        return this.f66035b;
    }

    public void s(String str, boolean z10, String str2) {
        Writer writerT = null;
        try {
            try {
                writerT = t(z10, str2);
                writerT.write(str);
                p0.a(writerT);
            } catch (Exception e10) {
                throw new GdxRuntimeException("Error writing file: " + this.f66034a + " (" + this.f66035b + ")", e10);
            }
        } catch (Throwable th) {
            p0.a(writerT);
            throw th;
        }
    }

    public Writer t(boolean z10, String str) {
        Files.FileType fileType = this.f66035b;
        if (fileType == Files.FileType.Classpath) {
            throw new GdxRuntimeException("Cannot write to a classpath file: " + this.f66034a);
        }
        if (fileType == Files.FileType.Internal) {
            throw new GdxRuntimeException("Cannot write to an internal file: " + this.f66034a);
        }
        j().g();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(e(), z10);
            return str == null ? new OutputStreamWriter(fileOutputStream) : new OutputStreamWriter(fileOutputStream, str);
        } catch (IOException e10) {
            if (e().isDirectory()) {
                throw new GdxRuntimeException("Cannot open a stream to a directory: " + this.f66034a + " (" + this.f66035b + ")", e10);
            }
            throw new GdxRuntimeException("Error writing file: " + this.f66034a + " (" + this.f66035b + ")", e10);
        }
    }

    public String toString() {
        return this.f66034a.getPath().replace('\\', '/');
    }

    public a(String str, Files.FileType fileType) {
        this.f66035b = fileType;
        this.f66034a = new File(str);
    }

    public a(File file, Files.FileType fileType) {
        this.f66034a = file;
        this.f66035b = fileType;
    }
}
