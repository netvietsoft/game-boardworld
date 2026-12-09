package com.badlogic.gdx.utils;

import com.ironsource.U3;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Random;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
public class l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Os f33670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Architecture.Bitness f33671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Architecture f33672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static boolean f33673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static boolean f33674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static boolean f33675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static boolean f33676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static boolean f33677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static boolean f33678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Deprecated
    public static boolean f33679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashSet<String> f33680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Random f33681m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f33682a;

    static {
        Architecture.Bitness bitness = Architecture.Bitness._32;
        f33671c = bitness;
        Architecture architecture = Architecture.x86;
        f33672d = architecture;
        if (System.getProperty("os.name").contains("Windows")) {
            f33670b = Os.Windows;
        } else if (System.getProperty("os.name").contains("Linux")) {
            f33670b = Os.Linux;
        } else if (System.getProperty("os.name").contains("Mac")) {
            f33670b = Os.MacOsX;
        }
        if (System.getProperty("os.arch").startsWith("arm") || System.getProperty("os.arch").startsWith("aarch64")) {
            f33672d = Architecture.ARM;
        } else if (System.getProperty("os.arch").startsWith("riscv")) {
            f33672d = Architecture.RISCV;
        } else if (System.getProperty("os.arch").startsWith("loongarch")) {
            f33672d = Architecture.LOONGARCH;
        }
        if (System.getProperty("os.arch").contains("64") || System.getProperty("os.arch").startsWith("armv8")) {
            f33671c = Architecture.Bitness._64;
        } else if (System.getProperty("os.arch").contains("128")) {
            f33671c = Architecture.Bitness._128;
        }
        boolean z10 = System.getProperty("moe.platform.name") != null;
        String property = System.getProperty("java.runtime.name");
        if (property != null && property.contains("Android Runtime")) {
            f33670b = Os.Android;
            f33671c = bitness;
            f33672d = architecture;
        }
        if (z10 || (f33670b != Os.Android && f33670b != Os.Windows && f33670b != Os.Linux && f33670b != Os.MacOsX)) {
            f33670b = Os.IOS;
            f33671c = bitness;
            f33672d = architecture;
        }
        f33673e = f33670b == Os.Windows;
        f33674f = f33670b == Os.Linux;
        f33675g = f33670b == Os.MacOsX;
        f33676h = f33670b == Os.IOS;
        f33677i = f33670b == Os.Android;
        f33678j = f33672d == Architecture.ARM;
        f33679k = f33671c == Architecture.Bitness._64;
        f33680l = new HashSet<>();
        f33681m = new Random();
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized boolean d(String str) {
        return f33680l.contains(str);
    }

    public static synchronized void j(String str) {
        f33680l.add(str);
    }

    public String b(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        CRC32 crc32 = new CRC32();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    break;
                }
                crc32.update(bArr, 0, i10);
            } catch (Exception unused) {
            } catch (Throwable th) {
                a(inputStream);
                throw th;
            }
        }
        a(inputStream);
        return Long.toString(crc32.getValue(), 16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean] */
    public final File c(String str, String str2, File file) throws Throwable {
        String strB;
        ?? r10;
        IOException e10;
        ?? r11 = 0;
        if (file.exists()) {
            try {
                strB = b(new FileInputStream(file));
            } catch (FileNotFoundException unused) {
                strB = null;
            }
        } else {
            strB = null;
        }
        if (strB == null || (str2 = strB.equals(str2)) == 0) {
            try {
                try {
                    str2 = i(str);
                    try {
                        file.getParentFile().mkdirs();
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i10 = str2.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i10);
                            }
                            a(str2);
                            a(fileOutputStream);
                        } catch (IOException e11) {
                            e10 = e11;
                            throw new SharedLibraryLoadRuntimeException("Error extracting file: " + str + "\nTo: " + file.getAbsolutePath(), e10);
                        }
                    } catch (IOException e12) {
                        e10 = e12;
                    } catch (Throwable th) {
                        th = th;
                        strB = null;
                        r11 = str2;
                        r10 = strB;
                        a(r11);
                        a(r10);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e13) {
                e10 = e13;
            } catch (Throwable th3) {
                th = th3;
                r10 = 0;
                a(r11);
                a(r10);
                throw th;
            }
        }
        return file;
    }

    public void e(String str) {
        String str2;
        if (f33670b == Os.IOS) {
            return;
        }
        synchronized (l0.class) {
            try {
                if (d(str)) {
                    return;
                }
                String strH = h(str);
                try {
                    if (f33670b == Os.Android) {
                        System.loadLibrary(strH);
                    } else {
                        g(strH);
                    }
                    j(str);
                } catch (Throwable th) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Couldn't load shared library '");
                    sb.append(strH);
                    sb.append("' for target: ");
                    if (f33670b == Os.Android) {
                        str2 = U3.f49143d;
                    } else {
                        str2 = System.getProperty("os.name") + ", " + f33672d.name() + ", " + f33671c.name().substring(1) + "-bit";
                    }
                    sb.append(str2);
                    throw new SharedLibraryLoadRuntimeException(sb.toString(), th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Throwable f(String str, String str2, File file) {
        try {
            System.load(c(str, str2, file).getAbsolutePath());
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    public final void g(String str) {
        String strB = b(i(str));
        String name = new File(str).getName();
        Throwable thF = f(str, strB, new File(System.getProperty("java.io.tmpdir") + "/libgdx" + System.getProperty("user.name") + "/" + strB, name));
        if (thF == null) {
            return;
        }
        try {
            File fileCreateTempFile = File.createTempFile(strB, null);
            if (fileCreateTempFile.delete() && f(str, strB, fileCreateTempFile) == null) {
                return;
            }
        } catch (Throwable unused) {
        }
        if (f(str, strB, new File(System.getProperty("user.home") + "/.libgdx/" + strB, name)) == null) {
            return;
        }
        if (f(str, strB, new File(".temp/" + strB, name)) == null) {
            return;
        }
        File file = new File(System.getProperty("java.library.path"), str);
        if (!file.exists()) {
            throw new SharedLibraryLoadRuntimeException(thF);
        }
        System.load(file.getAbsolutePath());
    }

    public String h(String str) {
        if (f33670b == Os.Android) {
            return str;
        }
        return f33670b.getLibPrefix() + str + f33672d.toSuffix() + f33671c.toSuffix() + "." + f33670b.getLibExtension();
    }

    public final InputStream i(String str) {
        if (this.f33682a == null) {
            InputStream resourceAsStream = l0.class.getResourceAsStream("/" + str);
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            throw new SharedLibraryLoadRuntimeException("Unable to read file for extraction: " + str);
        }
        try {
            ZipFile zipFile = new ZipFile(this.f33682a);
            ZipEntry entry = zipFile.getEntry(str);
            if (entry != null) {
                return zipFile.getInputStream(entry);
            }
            throw new SharedLibraryLoadRuntimeException("Couldn't find '" + str + "' in JAR: " + this.f33682a);
        } catch (IOException e10) {
            throw new SharedLibraryLoadRuntimeException("Error reading '" + str + "' in JAR: " + this.f33682a, e10);
        }
    }
}
