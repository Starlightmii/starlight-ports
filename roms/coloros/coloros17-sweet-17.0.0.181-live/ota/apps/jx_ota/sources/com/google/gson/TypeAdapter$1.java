package com.google.gson;

import com.google.gson.stream.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class TypeAdapter$1 extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f6931a;

    public TypeAdapter$1(l lVar) {
        this.f6931a = lVar;
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) {
        if (bVar.x() != JsonToken.NULL) {
            return this.f6931a.b(bVar);
        }
        bVar.t();
        return null;
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.i();
        } else {
            this.f6931a.c(cVar, obj);
        }
    }
}
