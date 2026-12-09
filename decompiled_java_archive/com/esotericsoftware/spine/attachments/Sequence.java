package com.esotericsoftware.spine.attachments;

import com.badlogic.gdx.graphics.g2d.n;
import com.esotericsoftware.spine.p;
import l4.f;

/* JADX INFO: loaded from: classes3.dex */
public class Sequence {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f34466f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34467a = e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n[] f34468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34471e;

    public enum SequenceMode {
        hold,
        once,
        loop,
        pingpong,
        onceReverse,
        loopReverse,
        pingpongReverse;

        public static final SequenceMode[] values = values();
    }

    public Sequence(int i10) {
        this.f34468b = new n[i10];
    }

    public static synchronized int e() {
        int i10;
        i10 = f34466f;
        f34466f = i10 + 1;
        return i10;
    }

    public void a(p pVar, f fVar) {
        int iF = pVar.f();
        if (iF == -1) {
            iF = this.f34471e;
        }
        n[] nVarArr = this.f34468b;
        if (iF >= nVarArr.length) {
            iF = nVarArr.length - 1;
        }
        n nVar = nVarArr[iF];
        if (fVar.d() != nVar) {
            fVar.c(nVar);
            fVar.b();
        }
    }

    public int b() {
        return this.f34467a;
    }

    public String c(String str, int i10) {
        StringBuilder sb = new StringBuilder(str.length() + this.f34470d);
        sb.append(str);
        String string = Integer.toString(this.f34469c + i10);
        for (int length = this.f34470d - string.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(string);
        return sb.toString();
    }

    public n[] d() {
        return this.f34468b;
    }

    public void f(int i10) {
        this.f34470d = i10;
    }

    public void g(int i10) {
        this.f34471e = i10;
    }

    public void h(int i10) {
        this.f34469c = i10;
    }
}
