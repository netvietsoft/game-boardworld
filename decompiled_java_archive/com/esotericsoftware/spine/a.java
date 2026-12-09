package com.esotericsoftware.spine;

import com.badlogic.gdx.utils.x;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f34460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x<C0218a> f34461b = new x<>(51, 0.8f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0218a f34462c = new C0218a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f34463d;

    /* JADX INFO: renamed from: com.esotericsoftware.spine.a$a, reason: collision with other inner class name */
    public static class C0218a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Animation f34464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Animation f34465b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            C0218a c0218a = (C0218a) obj;
            Animation animation = this.f34464a;
            if (animation == null) {
                if (c0218a.f34464a != null) {
                    return false;
                }
            } else if (!animation.equals(c0218a.f34464a)) {
                return false;
            }
            Animation animation2 = this.f34465b;
            if (animation2 == null) {
                if (c0218a.f34465b != null) {
                    return false;
                }
            } else if (!animation2.equals(c0218a.f34465b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return ((this.f34464a.hashCode() + 31) * 31) + this.f34465b.hashCode();
        }

        public String toString() {
            return this.f34464a.f34329a + "->" + this.f34465b.f34329a;
        }
    }

    public a(l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("skeletonData cannot be null.");
        }
        this.f34460a = lVar;
    }

    public float a(Animation animation, Animation animation2) {
        if (animation == null) {
            throw new IllegalArgumentException("from cannot be null.");
        }
        if (animation2 == null) {
            throw new IllegalArgumentException("to cannot be null.");
        }
        C0218a c0218a = this.f34462c;
        c0218a.f34464a = animation;
        c0218a.f34465b = animation2;
        return this.f34461b.c(c0218a, this.f34463d);
    }
}
