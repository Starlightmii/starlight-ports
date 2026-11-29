package com.google.gson.internal.bind;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends com.google.gson.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.gson.b f7002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.gson.l f7003b;
    public final Type c;

    public TypeAdapterRuntimeTypeWrapper(com.google.gson.b bVar, com.google.gson.l lVar, Type type) {
        this.f7002a = bVar;
        this.f7003b = lVar;
        this.c = type;
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) {
        return this.f7003b.b(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003c  */
    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) {
        com.google.gson.l lVarD;
        Type type = this.c;
        Type type2 = (obj == null || !((type instanceof Class) || (type instanceof TypeVariable))) ? type : obj.getClass();
        com.google.gson.l lVar = this.f7003b;
        if (type2 != type) {
            com.google.gson.l lVarG = this.f7002a.g(new r7.a(type2));
            if (lVarG instanceof ReflectiveTypeAdapterFactory.Adapter) {
                com.google.gson.l lVar2 = lVar;
                while ((lVar2 instanceof SerializationDelegatingTypeAdapter) && (lVarD = ((SerializationDelegatingTypeAdapter) lVar2).d()) != lVar2) {
                    lVar2 = lVarD;
                }
                if (lVar2 instanceof ReflectiveTypeAdapterFactory.Adapter) {
                    lVar = lVarG;
                }
            } else {
                lVar = lVarG;
            }
        }
        lVar.c(cVar, obj);
    }
}
