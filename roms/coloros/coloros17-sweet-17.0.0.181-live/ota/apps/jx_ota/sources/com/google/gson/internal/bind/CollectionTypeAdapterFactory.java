package com.google.gson.internal.bind;

import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements com.google.gson.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a5.g f6973a;

    public static final class Adapter<E> extends com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.gson.l f6974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.gson.internal.i f6975b;

        public Adapter(com.google.gson.b bVar, Type type, com.google.gson.l lVar, com.google.gson.internal.i iVar) {
            this.f6974a = new TypeAdapterRuntimeTypeWrapper(bVar, lVar, type);
            this.f6975b = iVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.l
        public final Object b(s7.b bVar) throws IOException {
            if (bVar.x() == JsonToken.NULL) {
                bVar.t();
                return null;
            }
            Collection collection = (Collection) this.f6975b.l();
            bVar.a();
            while (bVar.k()) {
                collection.add(((TypeAdapterRuntimeTypeWrapper) this.f6974a).f7003b.b(bVar));
            }
            bVar.e();
            return collection;
        }

        @Override // com.google.gson.l
        public final void c(s7.c cVar, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                cVar.i();
                return;
            }
            cVar.b();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f6974a.c(cVar, it.next());
            }
            cVar.e();
        }
    }

    public CollectionTypeAdapterFactory(a5.g gVar) {
        this.f6973a = gVar;
    }

    @Override // com.google.gson.m
    public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
        Type type = aVar.f12770b;
        Class cls = aVar.f12769a;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        com.google.gson.internal.a.b(Collection.class.isAssignableFrom(cls));
        Type typeK = com.google.gson.internal.a.k(type, cls, com.google.gson.internal.a.f(type, cls, Collection.class), new HashMap());
        Type type2 = typeK instanceof ParameterizedType ? ((ParameterizedType) typeK).getActualTypeArguments()[0] : Object.class;
        return new Adapter(bVar, type2, bVar.g(new r7.a(type2)), this.f6973a.b(aVar));
    }
}
