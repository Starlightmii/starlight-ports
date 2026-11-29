package com.google.gson.internal.bind;

/* JADX INFO: loaded from: classes.dex */
class TypeAdapters$32 implements com.google.gson.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f7006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f7007b;
    public final /* synthetic */ com.google.gson.l c;

    public TypeAdapters$32(Class cls, Class cls2, com.google.gson.l lVar) {
        this.f7006a = cls;
        this.f7007b = cls2;
        this.c = lVar;
    }

    @Override // com.google.gson.m
    public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
        Class cls = aVar.f12769a;
        if (cls == this.f7006a || cls == this.f7007b) {
            return this.c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f7007b.getName() + "+" + this.f7006a.getName() + ",adapter=" + this.c + "]";
    }
}
