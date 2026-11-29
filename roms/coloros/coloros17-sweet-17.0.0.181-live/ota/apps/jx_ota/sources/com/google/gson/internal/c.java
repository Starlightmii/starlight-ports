package com.google.gson.internal;

import com.google.gson.JsonIOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;
import retrofit2.s;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i, retrofit2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f7065a;

    public /* synthetic */ c(Type type) {
        this.f7065a = type;
    }

    @Override // retrofit2.e
    public Object adapt(retrofit2.c cVar) {
        s sVar = (s) cVar;
        retrofit2.g gVar = new retrofit2.g(sVar, 1);
        sVar.k(new j8.c(gVar));
        return gVar;
    }

    @Override // com.google.gson.internal.i
    public Object l() {
        Type type = this.f7065a;
        if (!(type instanceof ParameterizedType)) {
            throw new JsonIOException("Invalid EnumSet type: " + type.toString());
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        throw new JsonIOException("Invalid EnumSet type: " + type.toString());
    }

    @Override // retrofit2.e
    public Type responseType() {
        return this.f7065a;
    }
}
