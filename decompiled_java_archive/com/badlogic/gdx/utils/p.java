package com.badlogic.gdx.utils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p<T> extends f0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b<T> f33698a = new b<>();

    public void a() {
        super.freeAll(this.f33698a);
        this.f33698a.clear();
    }

    @Override // com.badlogic.gdx.utils.f0
    public void free(T t10) {
        this.f33698a.v(t10, true);
        super.free(t10);
    }

    @Override // com.badlogic.gdx.utils.f0
    public void freeAll(b<T> bVar) {
        this.f33698a.s(bVar, true);
        super.freeAll(bVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.badlogic.gdx.utils.f0
    public T obtain() {
        T t10 = (T) super.obtain();
        this.f33698a.a(t10);
        return t10;
    }
}
