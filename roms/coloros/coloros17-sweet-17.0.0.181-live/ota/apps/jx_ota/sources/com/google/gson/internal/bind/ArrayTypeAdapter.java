package com.google.gson.internal.bind;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends com.google.gson.l {
    public static final com.google.gson.m c = new com.google.gson.m() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.m
        public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
            Type type = aVar.f12770b;
            boolean z10 = type instanceof GenericArrayType;
            if (!z10 && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type genericComponentType = z10 ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
            return new ArrayTypeAdapter(bVar, bVar.g(new r7.a(genericComponentType)), com.google.gson.internal.a.g(genericComponentType));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f6971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.gson.l f6972b;

    public ArrayTypeAdapter(com.google.gson.b bVar, com.google.gson.l lVar, Class cls) {
        this.f6972b = new TypeAdapterRuntimeTypeWrapper(bVar, lVar, cls);
        this.f6971a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.l
    public final Object b(s7.b bVar) throws IOException {
        if (bVar.x() == JsonToken.NULL) {
            bVar.t();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        bVar.a();
        while (bVar.k()) {
            arrayList.add(((TypeAdapterRuntimeTypeWrapper) this.f6972b).f7003b.b(bVar));
        }
        bVar.e();
        int size = arrayList.size();
        Class cls = this.f6971a;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i9 = 0; i9 < size; i9++) {
            Array.set(objNewInstance, i9, arrayList.get(i9));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.i();
            return;
        }
        cVar.b();
        int length = Array.getLength(obj);
        for (int i9 = 0; i9 < length; i9++) {
            this.f6972b.c(cVar, Array.get(obj, i9));
        }
        cVar.e();
    }
}
