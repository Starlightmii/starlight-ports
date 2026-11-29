package com.google.gson.internal.bind;

import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public final class TreeTypeAdapter<T> extends SerializationDelegatingTypeAdapter<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.gson.j f6996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.gson.e f6997b;
    public final com.google.gson.b c;
    public final r7.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.gson.m f6998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0.d f6999f = new a0.d(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile com.google.gson.l f7001h;

    public static final class SingleTypeFactory implements com.google.gson.m {
        @Override // com.google.gson.m
        public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
            Class cls = aVar.f12769a;
            throw null;
        }
    }

    public TreeTypeAdapter(com.google.gson.j jVar, com.google.gson.e eVar, com.google.gson.b bVar, r7.a aVar, com.google.gson.m mVar, boolean z10) {
        this.f6996a = jVar;
        this.f6997b = eVar;
        this.c = bVar;
        this.d = aVar;
        this.f6998e = mVar;
        this.f7000g = z10;
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) {
        com.google.gson.e eVar = this.f6997b;
        if (eVar == null) {
            return e().b(bVar);
        }
        com.google.gson.f fVarJ = com.google.gson.internal.a.j(bVar);
        if (this.f7000g) {
            fVarJ.getClass();
            if (fVarJ instanceof com.google.gson.g) {
                return null;
            }
        }
        return eVar.a(fVarJ, this.d.f12770b, this.f6999f);
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        com.google.gson.j jVar = this.f6996a;
        if (jVar == null) {
            e().c(cVar, obj);
            return;
        }
        if (this.f7000g && obj == null) {
            cVar.i();
            return;
        }
        Type type = this.d.f12770b;
        m.f7064z.c(cVar, jVar.b(this.f6999f, obj));
    }

    @Override // com.google.gson.internal.bind.SerializationDelegatingTypeAdapter
    public final com.google.gson.l d() {
        return this.f6996a != null ? this : e();
    }

    public final com.google.gson.l e() {
        com.google.gson.l lVar = this.f7001h;
        if (lVar != null) {
            return lVar;
        }
        com.google.gson.l lVarH = this.c.h(this.f6998e, this.d);
        this.f7001h = lVarH;
        return lVarH;
    }
}
