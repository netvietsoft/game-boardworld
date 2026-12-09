package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Application;
import d3.g;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class GLVersion {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f33248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Type f33249g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f33250h = "GLVersion";

    public enum Type {
        OpenGL,
        GLES,
        WebGL,
        NONE
    }

    public GLVersion(Application.ApplicationType applicationType, String str, String str2, String str3) {
        if (applicationType == Application.ApplicationType.Android || applicationType == Application.ApplicationType.iOS) {
            this.f33249g = Type.GLES;
        } else if (applicationType == Application.ApplicationType.Desktop || applicationType == Application.ApplicationType.Applet) {
            this.f33249g = Type.OpenGL;
        } else if (applicationType == Application.ApplicationType.WebGL) {
            this.f33249g = Type.WebGL;
        } else {
            this.f33249g = Type.NONE;
        }
        Type type = this.f33249g;
        if (type == Type.GLES) {
            a("OpenGL ES (\\d(\\.\\d){0,2})", str);
        } else if (type == Type.WebGL) {
            a("WebGL (\\d(\\.\\d){0,2})", str);
        } else if (type == Type.OpenGL) {
            a("(\\d(\\.\\d){0,2})", str);
        } else {
            this.f33243a = -1;
            this.f33244b = -1;
            this.f33245c = -1;
            str2 = "";
            str3 = "";
        }
        this.f33246d = str;
        this.f33247e = str2;
        this.f33248f = str3;
    }

    public final void a(String str, String str2) {
        Matcher matcher = Pattern.compile(str).matcher(str2);
        if (matcher.find()) {
            String[] strArrSplit = matcher.group(1).split("\\.");
            this.f33243a = c(strArrSplit[0], 2);
            this.f33244b = strArrSplit.length < 2 ? 0 : c(strArrSplit[1], 0);
            this.f33245c = strArrSplit.length >= 3 ? c(strArrSplit[2], 0) : 0;
            return;
        }
        g.f64387a.log("GLVersion", "Invalid version string: " + str2);
        this.f33243a = 2;
        this.f33244b = 0;
        this.f33245c = 0;
    }

    public int b() {
        return this.f33243a;
    }

    public final int c(String str, int i10) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            g.f64387a.b("libGDX GL", "Error parsing number: " + str + ", assuming: " + i10);
            return i10;
        }
    }
}
