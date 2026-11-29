package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final FieldNamingPolicy f6932l = FieldNamingPolicy.IDENTITY;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ToNumberPolicy f6933m = ToNumberPolicy.DOUBLE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ToNumberPolicy f6934n = ToNumberPolicy.LAZILY_PARSED_NUMBER;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal f6935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f6936b;
    public final a5.g c;
    public final JsonAdapterAnnotationTypeAdapterFactory d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f6937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f6940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f6941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f6942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f6943k;

    public b() {
        this(Excluder.c, f6932l, Collections.emptyMap(), false, true, false, true, LongSerializationPolicy.DEFAULT, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), f6933m, f6934n, Collections.emptyList());
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final Object b(f fVar, r7.a aVar) {
        if (fVar == null) {
            return null;
        }
        com.google.gson.internal.bind.e eVar = new com.google.gson.internal.bind.e(com.google.gson.internal.bind.e.f7018z);
        eVar.f7019v = new Object[32];
        eVar.f7020w = 0;
        eVar.x = new String[32];
        eVar.f7021y = new int[32];
        eVar.L(fVar);
        return f(eVar, aVar);
    }

    public final Object c(String str, Class cls) {
        return com.google.gson.internal.a.m(cls).cast(e(str, new r7.a(cls)));
    }

    public final Object d(String str, Type type) {
        return e(str, new r7.a(type));
    }

    public final Object e(String str, r7.a aVar) {
        if (str == null) {
            return null;
        }
        s7.b bVar = new s7.b(new StringReader(str));
        bVar.f13013b = false;
        Object objF = f(bVar, aVar);
        if (objF != null) {
            try {
                if (bVar.x() != JsonToken.END_DOCUMENT) {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e3) {
                throw new JsonSyntaxException(e3);
            } catch (IOException e10) {
                throw new JsonIOException(e10);
            }
        }
        return objF;
    }

    public final Object f(s7.b bVar, r7.a aVar) {
        boolean z10 = bVar.f13013b;
        boolean z11 = true;
        bVar.f13013b = true;
        try {
            try {
                try {
                    try {
                        bVar.x();
                        z11 = false;
                        Object objB = g(aVar).b(bVar);
                        bVar.f13013b = z10;
                        return objB;
                    } catch (EOFException e3) {
                        if (!z11) {
                            throw new JsonSyntaxException(e3);
                        }
                        bVar.f13013b = z10;
                        return null;
                    }
                } catch (IllegalStateException e10) {
                    throw new JsonSyntaxException(e10);
                }
            } catch (IOException e11) {
                throw new JsonSyntaxException(e11);
            } catch (AssertionError e12) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e12.getMessage(), e12);
            }
        } catch (Throwable th) {
            bVar.f13013b = z10;
            throw th;
        }
    }

    public final l g(r7.a aVar) {
        boolean z10;
        ConcurrentHashMap concurrentHashMap = this.f6936b;
        l lVar = (l) concurrentHashMap.get(aVar);
        if (lVar != null) {
            return lVar;
        }
        ThreadLocal threadLocal = this.f6935a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z10 = true;
        } else {
            l lVar2 = (l) map.get(aVar);
            if (lVar2 != null) {
                return lVar2;
            }
            z10 = false;
        }
        try {
            Gson$FutureTypeAdapter gson$FutureTypeAdapter = new Gson$FutureTypeAdapter();
            map.put(aVar, gson$FutureTypeAdapter);
            Iterator it = this.f6937e.iterator();
            l lVarB = null;
            while (it.hasNext()) {
                lVarB = ((m) it.next()).b(this, aVar);
                if (lVarB != null) {
                    if (gson$FutureTypeAdapter.f6927a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    gson$FutureTypeAdapter.f6927a = lVarB;
                    map.put(aVar, lVarB);
                    break;
                }
            }
            if (z10) {
                threadLocal.remove();
            }
            if (lVarB != null) {
                if (z10) {
                    concurrentHashMap.putAll(map);
                }
                return lVarB;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + aVar);
        } catch (Throwable th) {
            if (z10) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public final l h(m mVar, r7.a aVar) {
        List<m> list = this.f6937e;
        if (!list.contains(mVar)) {
            mVar = this.d;
        }
        boolean z10 = false;
        for (m mVar2 : list) {
            if (z10) {
                l lVarB = mVar2.b(this, aVar);
                if (lVarB != null) {
                    return lVarB;
                }
            } else if (mVar2 == mVar) {
                z10 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public final s7.c i(Writer writer) {
        s7.c cVar = new s7.c(writer);
        if (this.f6940h) {
            cVar.d = "  ";
            cVar.f13030e = ": ";
        }
        cVar.f13032g = this.f6939g;
        cVar.f13031f = false;
        cVar.f13034i = this.f6938f;
        return cVar;
    }

    public final String j(Object obj) {
        if (obj == null) {
            StringWriter stringWriter = new StringWriter();
            try {
                l(i(stringWriter));
                return stringWriter.toString();
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            }
        }
        Class cls = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            k(obj, cls, i(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e10) {
            throw new JsonIOException(e10);
        }
    }

    public final void k(Object obj, Class cls, s7.c cVar) {
        l lVarG = g(new r7.a(cls));
        boolean z10 = cVar.f13031f;
        cVar.f13031f = true;
        boolean z11 = cVar.f13032g;
        cVar.f13032g = this.f6939g;
        boolean z12 = cVar.f13034i;
        cVar.f13034i = this.f6938f;
        try {
            try {
                lVarG.c(cVar, obj);
                cVar.f13031f = z10;
                cVar.f13032g = z11;
                cVar.f13034i = z12;
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            } catch (AssertionError e10) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e10.getMessage(), e10);
            }
        } catch (Throwable th) {
            cVar.f13031f = z10;
            cVar.f13032g = z11;
            cVar.f13034i = z12;
            throw th;
        }
    }

    public final void l(s7.c cVar) {
        g gVar = g.f6958a;
        boolean z10 = cVar.f13031f;
        cVar.f13031f = true;
        boolean z11 = cVar.f13032g;
        cVar.f13032g = this.f6939g;
        boolean z12 = cVar.f13034i;
        cVar.f13034i = this.f6938f;
        try {
            try {
                com.google.gson.internal.bind.m.f7064z.c(cVar, gVar);
                cVar.f13031f = z10;
                cVar.f13032g = z11;
                cVar.f13034i = z12;
            } catch (IOException e3) {
                throw new JsonIOException(e3);
            } catch (AssertionError e10) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e10.getMessage(), e10);
            }
        } catch (Throwable th) {
            cVar.f13031f = z10;
            cVar.f13032g = z11;
            cVar.f13034i = z12;
            throw th;
        }
    }

    public final String toString() {
        return "{serializeNulls:" + this.f6938f + ",factories:" + this.f6937e + ",instanceCreators:" + this.c + "}";
    }

    public b(Excluder excluder, FieldNamingPolicy fieldNamingPolicy, Map map, boolean z10, boolean z11, boolean z12, boolean z13, LongSerializationPolicy longSerializationPolicy, List list, List list2, List list3, ToNumberPolicy toNumberPolicy, ToNumberPolicy toNumberPolicy2, List list4) {
        final l lVar;
        m mVarD;
        this.f6935a = new ThreadLocal();
        this.f6936b = new ConcurrentHashMap();
        a5.g gVar = new a5.g(map, z13, list4);
        this.c = gVar;
        this.f6938f = z10;
        this.f6939g = z11;
        this.f6940h = z12;
        this.f6941i = list;
        this.f6942j = list2;
        this.f6943k = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.gson.internal.bind.m.A);
        arrayList.add(ObjectTypeAdapter.d(toNumberPolicy));
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(com.google.gson.internal.bind.m.f7055p);
        arrayList.add(com.google.gson.internal.bind.m.f7046g);
        arrayList.add(com.google.gson.internal.bind.m.d);
        arrayList.add(com.google.gson.internal.bind.m.f7044e);
        arrayList.add(com.google.gson.internal.bind.m.f7045f);
        if (longSerializationPolicy == LongSerializationPolicy.DEFAULT) {
            lVar = com.google.gson.internal.bind.m.f7050k;
        } else {
            lVar = new l() { // from class: com.google.gson.Gson$3
                @Override // com.google.gson.l
                public final Object b(s7.b bVar) {
                    if (bVar.x() != JsonToken.NULL) {
                        return Long.valueOf(bVar.q());
                    }
                    bVar.t();
                    return null;
                }

                @Override // com.google.gson.l
                public final void c(s7.c cVar, Object obj) throws IOException {
                    Number number = (Number) obj;
                    if (number == null) {
                        cVar.i();
                    } else {
                        cVar.p(number.toString());
                    }
                }
            };
        }
        arrayList.add(com.google.gson.internal.bind.m.b(Long.TYPE, Long.class, lVar));
        arrayList.add(com.google.gson.internal.bind.m.b(Double.TYPE, Double.class, new Gson$1()));
        arrayList.add(com.google.gson.internal.bind.m.b(Float.TYPE, Float.class, new Gson$2()));
        m mVar = NumberTypeAdapter.f6984b;
        if (toNumberPolicy2 == ToNumberPolicy.LAZILY_PARSED_NUMBER) {
            mVarD = NumberTypeAdapter.f6984b;
        } else {
            mVarD = NumberTypeAdapter.d(toNumberPolicy2);
        }
        arrayList.add(mVarD);
        arrayList.add(com.google.gson.internal.bind.m.f7047h);
        arrayList.add(com.google.gson.internal.bind.m.f7048i);
        arrayList.add(com.google.gson.internal.bind.m.a(AtomicLong.class, new TypeAdapter$1(new l() { // from class: com.google.gson.Gson$4
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                return new AtomicLong(((Number) lVar.b(bVar)).longValue());
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) {
                lVar.c(cVar, Long.valueOf(((AtomicLong) obj).get()));
            }
        })));
        arrayList.add(com.google.gson.internal.bind.m.a(AtomicLongArray.class, new TypeAdapter$1(new l() { // from class: com.google.gson.Gson$5
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                ArrayList arrayList2 = new ArrayList();
                bVar.a();
                while (bVar.k()) {
                    arrayList2.add(Long.valueOf(((Number) lVar.b(bVar)).longValue()));
                }
                bVar.e();
                int size = arrayList2.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i9 = 0; i9 < size; i9++) {
                    atomicLongArray.set(i9, ((Long) arrayList2.get(i9)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                cVar.b();
                int length = atomicLongArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    lVar.c(cVar, Long.valueOf(atomicLongArray.get(i9)));
                }
                cVar.e();
            }
        })));
        arrayList.add(com.google.gson.internal.bind.m.f7049j);
        arrayList.add(com.google.gson.internal.bind.m.f7051l);
        arrayList.add(com.google.gson.internal.bind.m.f7056q);
        arrayList.add(com.google.gson.internal.bind.m.f7057r);
        arrayList.add(com.google.gson.internal.bind.m.a(BigDecimal.class, com.google.gson.internal.bind.m.f7052m));
        arrayList.add(com.google.gson.internal.bind.m.a(BigInteger.class, com.google.gson.internal.bind.m.f7053n));
        arrayList.add(com.google.gson.internal.bind.m.a(LazilyParsedNumber.class, com.google.gson.internal.bind.m.f7054o));
        arrayList.add(com.google.gson.internal.bind.m.f7058s);
        arrayList.add(com.google.gson.internal.bind.m.f7059t);
        arrayList.add(com.google.gson.internal.bind.m.f7061v);
        arrayList.add(com.google.gson.internal.bind.m.f7062w);
        arrayList.add(com.google.gson.internal.bind.m.f7063y);
        arrayList.add(com.google.gson.internal.bind.m.f7060u);
        arrayList.add(com.google.gson.internal.bind.m.f7043b);
        arrayList.add(DateTypeAdapter.f6976b);
        arrayList.add(com.google.gson.internal.bind.m.x);
        if (com.google.gson.internal.sql.b.f7091a) {
            arrayList.add(com.google.gson.internal.sql.b.f7093e);
            arrayList.add(com.google.gson.internal.sql.b.d);
            arrayList.add(com.google.gson.internal.sql.b.f7094f);
        }
        arrayList.add(ArrayTypeAdapter.c);
        arrayList.add(com.google.gson.internal.bind.m.f7042a);
        arrayList.add(new CollectionTypeAdapterFactory(gVar));
        arrayList.add(new MapTypeAdapterFactory(gVar));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(gVar);
        this.d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList.add(com.google.gson.internal.bind.m.B);
        arrayList.add(new ReflectiveTypeAdapterFactory(gVar, fieldNamingPolicy, excluder, jsonAdapterAnnotationTypeAdapterFactory, list4));
        this.f6937e = Collections.unmodifiableList(arrayList);
    }
}
