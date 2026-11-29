package com.google.gson.internal.bind;

import com.google.gson.ToNumberPolicy;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ObjectTypeAdapter extends com.google.gson.l {
    public static final com.google.gson.m c = new AnonymousClass1(ToNumberPolicy.DOUBLE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.gson.b f6987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ToNumberPolicy f6988b;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.ObjectTypeAdapter$1, reason: invalid class name */
    class AnonymousClass1 implements com.google.gson.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ToNumberPolicy f6989a;

        public AnonymousClass1(ToNumberPolicy toNumberPolicy) {
            this.f6989a = toNumberPolicy;
        }

        @Override // com.google.gson.m
        public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
            if (aVar.f12769a == Object.class) {
                return new ObjectTypeAdapter(bVar, this.f6989a);
            }
            return null;
        }
    }

    public ObjectTypeAdapter(com.google.gson.b bVar, ToNumberPolicy toNumberPolicy) {
        this.f6987a = bVar;
        this.f6988b = toNumberPolicy;
    }

    public static com.google.gson.m d(ToNumberPolicy toNumberPolicy) {
        return toNumberPolicy == ToNumberPolicy.DOUBLE ? c : new AnonymousClass1(toNumberPolicy);
    }

    public static Serializable f(s7.b bVar, JsonToken jsonToken) throws IOException {
        int i9 = i.f7028a[jsonToken.ordinal()];
        if (i9 == 1) {
            bVar.a();
            return new ArrayList();
        }
        if (i9 != 2) {
            return null;
        }
        bVar.b();
        return new LinkedTreeMap();
    }

    @Override // com.google.gson.l
    public final Object b(s7.b bVar) throws IOException {
        JsonToken jsonTokenX = bVar.x();
        Object objF = f(bVar, jsonTokenX);
        if (objF == null) {
            return e(bVar, jsonTokenX);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (bVar.k()) {
                String strR = objF instanceof Map ? bVar.r() : null;
                JsonToken jsonTokenX2 = bVar.x();
                Serializable serializableF = f(bVar, jsonTokenX2);
                boolean z10 = serializableF != null;
                if (serializableF == null) {
                    serializableF = e(bVar, jsonTokenX2);
                }
                if (objF instanceof List) {
                    ((List) objF).add(serializableF);
                } else {
                    ((Map) objF).put(strR, serializableF);
                }
                if (z10) {
                    arrayDeque.addLast(objF);
                    objF = serializableF;
                }
            } else {
                if (objF instanceof List) {
                    bVar.e();
                } else {
                    bVar.f();
                }
                if (arrayDeque.isEmpty()) {
                    return objF;
                }
                objF = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.l
    public final void c(s7.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.i();
            return;
        }
        Class<?> cls = obj.getClass();
        com.google.gson.b bVar = this.f6987a;
        bVar.getClass();
        com.google.gson.l lVarG = bVar.g(new r7.a(cls));
        if (!(lVarG instanceof ObjectTypeAdapter)) {
            lVarG.c(cVar, obj);
        } else {
            cVar.c();
            cVar.f();
        }
    }

    public final Serializable e(s7.b bVar, JsonToken jsonToken) {
        int i9 = i.f7028a[jsonToken.ordinal()];
        if (i9 == 3) {
            return bVar.v();
        }
        if (i9 == 4) {
            return this.f6988b.readNumber(bVar);
        }
        if (i9 == 5) {
            return Boolean.valueOf(bVar.n());
        }
        if (i9 == 6) {
            bVar.t();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }
}
