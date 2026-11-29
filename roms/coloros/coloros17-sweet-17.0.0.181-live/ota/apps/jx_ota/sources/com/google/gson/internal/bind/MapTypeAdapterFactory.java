package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public final class MapTypeAdapterFactory implements com.google.gson.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a5.g f6981a;

    public final class Adapter<K, V> extends com.google.gson.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.gson.l f6982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.gson.l f6983b;
        public final com.google.gson.internal.i c;

        public Adapter(com.google.gson.b bVar, Type type, com.google.gson.l lVar, Type type2, com.google.gson.l lVar2, com.google.gson.internal.i iVar) {
            this.f6982a = new TypeAdapterRuntimeTypeWrapper(bVar, lVar, type);
            this.f6983b = new TypeAdapterRuntimeTypeWrapper(bVar, lVar2, type2);
            this.c = iVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.l
        public final Object b(s7.b bVar) throws IOException {
            JsonToken jsonTokenX = bVar.x();
            if (jsonTokenX == JsonToken.NULL) {
                bVar.t();
                return null;
            }
            Map map = (Map) this.c.l();
            JsonToken jsonToken = JsonToken.BEGIN_ARRAY;
            com.google.gson.l lVar = this.f6983b;
            com.google.gson.l lVar2 = this.f6982a;
            if (jsonTokenX == jsonToken) {
                bVar.a();
                while (bVar.k()) {
                    bVar.a();
                    Object objB = ((TypeAdapterRuntimeTypeWrapper) lVar2).f7003b.b(bVar);
                    if (map.put(objB, ((TypeAdapterRuntimeTypeWrapper) lVar).f7003b.b(bVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + objB);
                    }
                    bVar.e();
                }
                bVar.e();
            } else {
                bVar.b();
                while (bVar.k()) {
                    s7.a.f13011a.getClass();
                    s7.a.a(bVar);
                    Object objB2 = ((TypeAdapterRuntimeTypeWrapper) lVar2).f7003b.b(bVar);
                    if (map.put(objB2, ((TypeAdapterRuntimeTypeWrapper) lVar).f7003b.b(bVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + objB2);
                    }
                }
                bVar.f();
            }
            return map;
        }

        @Override // com.google.gson.l
        public final void c(s7.c cVar, Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                cVar.i();
                return;
            }
            MapTypeAdapterFactory.this.getClass();
            com.google.gson.l lVar = this.f6983b;
            cVar.c();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                cVar.g(String.valueOf(entry.getKey()));
                lVar.c(cVar, entry.getValue());
            }
            cVar.f();
        }
    }

    public MapTypeAdapterFactory(a5.g gVar) {
        this.f6981a = gVar;
    }

    @Override // com.google.gson.m
    public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
        Type[] actualTypeArguments;
        Type type = aVar.f12770b;
        Class cls = aVar.f12769a;
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (type == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
            }
            com.google.gson.internal.a.b(Map.class.isAssignableFrom(cls));
            Type typeK = com.google.gson.internal.a.k(type, cls, com.google.gson.internal.a.f(type, cls, Map.class), new HashMap());
            actualTypeArguments = typeK instanceof ParameterizedType ? ((ParameterizedType) typeK).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = actualTypeArguments[0];
        return new Adapter(bVar, actualTypeArguments[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? m.c : bVar.g(new r7.a(type2)), actualTypeArguments[1], bVar.g(new r7.a(actualTypeArguments[1])), this.f6981a.b(aVar));
    }
}
