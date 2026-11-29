package com.google.gson.internal.bind;

/* JADX INFO: loaded from: classes.dex */
class TypeAdapters$31 implements com.google.gson.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f7004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.l f7005b;

    public TypeAdapters$31(Class cls, com.google.gson.l lVar) {
        this.f7004a = cls;
        this.f7005b = lVar;
    }

    @Override // com.google.gson.m
    public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
        if (aVar.f12769a == this.f7004a) {
            return this.f7005b;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.f7004a.getName() + ",adapter=" + this.f7005b + "]";
    }
}
