package com.esotericsoftware.spine;

/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34611a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f34615e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f34622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34623m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f34624n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f34625o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f34627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f34628r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f34630t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f34631u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<BoneData> f34612b = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<q> f34613c = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<o> f34614d = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<e> f34616f = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<Animation> f34617g = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<g> f34618h = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<s> f34619i = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<PathConstraintData> f34620j = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.badlogic.gdx.utils.b<j> f34621k = new com.badlogic.gdx.utils.b<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f34626p = 100.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f34629s = 30.0f;

    public Animation a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("animationName cannot be null.");
        }
        com.badlogic.gdx.utils.b<Animation> bVar = this.f34617g;
        Animation[] animationArr = bVar.f33588a;
        int i10 = bVar.f33589b;
        for (int i11 = 0; i11 < i10; i11++) {
            Animation animation = animationArr[i11];
            if (animation.f34329a.equals(str)) {
                return animation;
            }
        }
        return null;
    }

    public o b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("skinName cannot be null.");
        }
        com.badlogic.gdx.utils.b.C0105b<o> it = this.f34614d.iterator();
        while (it.hasNext()) {
            o next = it.next();
            if (next.f34639a.equals(str)) {
                return next;
            }
        }
        return null;
    }

    public String toString() {
        String str = this.f34611a;
        return str != null ? str : super.toString();
    }
}
