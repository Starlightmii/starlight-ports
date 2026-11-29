package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final com.google.gson.m A;
    public static final com.google.gson.m B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.gson.m f7042a = new TypeAdapters$31(Class.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$1
        @Override // com.google.gson.l
        public final Object b(s7.b bVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.l
        public final void c(s7.c cVar, Object obj) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
        }
    }.a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.m f7043b = new TypeAdapters$31(BitSet.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$2
        @Override // com.google.gson.l
        public final Object b(s7.b bVar) throws IOException {
            BitSet bitSet = new BitSet();
            bVar.a();
            JsonToken jsonTokenX = bVar.x();
            int i9 = 0;
            while (jsonTokenX != JsonToken.END_ARRAY) {
                int i10 = k.f7040a[jsonTokenX.ordinal()];
                boolean zN = true;
                if (i10 == 1 || i10 == 2) {
                    int iP = bVar.p();
                    if (iP == 0) {
                        zN = false;
                    } else if (iP != 1) {
                        StringBuilder sbR = androidx.view.e.r(iP, "Invalid bitset value ", ", expected 0 or 1; at path ");
                        sbR.append(bVar.j());
                        throw new JsonSyntaxException(sbR.toString());
                    }
                } else {
                    if (i10 != 3) {
                        throw new JsonSyntaxException("Invalid bitset value type: " + jsonTokenX + "; at path " + bVar.h());
                    }
                    zN = bVar.n();
                }
                if (zN) {
                    bitSet.set(i9);
                }
                i9++;
                jsonTokenX = bVar.x();
            }
            bVar.e();
            return bitSet;
        }

        @Override // com.google.gson.l
        public final void c(s7.c cVar, Object obj) throws IOException {
            BitSet bitSet = (BitSet) obj;
            cVar.b();
            int length = bitSet.length();
            for (int i9 = 0; i9 < length; i9++) {
                cVar.m(bitSet.get(i9) ? 1L : 0L);
            }
            cVar.e();
        }
    }.a());
    public static final com.google.gson.l c;
    public static final com.google.gson.m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.gson.m f7044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.gson.m f7045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.gson.m f7046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.gson.m f7047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final com.google.gson.m f7048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.gson.m f7049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final com.google.gson.l f7050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final com.google.gson.m f7051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final com.google.gson.l f7052m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final com.google.gson.l f7053n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final com.google.gson.l f7054o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.gson.m f7055p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final com.google.gson.m f7056q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final com.google.gson.m f7057r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.google.gson.m f7058s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final com.google.gson.m f7059t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final com.google.gson.m f7060u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final com.google.gson.m f7061v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final com.google.gson.m f7062w;
    public static final com.google.gson.m x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.gson.m f7063y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final com.google.gson.l f7064z;

    static {
        com.google.gson.l lVar = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$3
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                JsonToken jsonTokenX = bVar.x();
                if (jsonTokenX != JsonToken.NULL) {
                    return jsonTokenX == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(bVar.v())) : Boolean.valueOf(bVar.n());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                cVar.n((Boolean) obj);
            }
        };
        c = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$4
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() != JsonToken.NULL) {
                    return Boolean.valueOf(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Boolean bool = (Boolean) obj;
                cVar.p(bool == null ? "null" : bool.toString());
            }
        };
        d = new TypeAdapters$32(Boolean.TYPE, Boolean.class, lVar);
        f7044e = new TypeAdapters$32(Byte.TYPE, Byte.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$5
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                try {
                    int iP = bVar.p();
                    if (iP <= 255 && iP >= -128) {
                        return Byte.valueOf((byte) iP);
                    }
                    StringBuilder sbR = androidx.view.e.r(iP, "Lossy conversion from ", " to byte; at path ");
                    sbR.append(bVar.j());
                    throw new JsonSyntaxException(sbR.toString());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.i();
                } else {
                    cVar.m(number.byteValue());
                }
            }
        });
        f7045f = new TypeAdapters$32(Short.TYPE, Short.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$6
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                try {
                    int iP = bVar.p();
                    if (iP <= 65535 && iP >= -32768) {
                        return Short.valueOf((short) iP);
                    }
                    StringBuilder sbR = androidx.view.e.r(iP, "Lossy conversion from ", " to short; at path ");
                    sbR.append(bVar.j());
                    throw new JsonSyntaxException(sbR.toString());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.i();
                } else {
                    cVar.m(number.shortValue());
                }
            }
        });
        f7046g = new TypeAdapters$32(Integer.TYPE, Integer.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$7
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                try {
                    return Integer.valueOf(bVar.p());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.i();
                } else {
                    cVar.m(number.intValue());
                }
            }
        });
        f7047h = new TypeAdapters$31(AtomicInteger.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$8
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                try {
                    return new AtomicInteger(bVar.p());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                cVar.m(((AtomicInteger) obj).get());
            }
        }.a());
        f7048i = new TypeAdapters$31(AtomicBoolean.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$9
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                return new AtomicBoolean(bVar.n());
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                cVar.q(((AtomicBoolean) obj).get());
            }
        }.a());
        f7049j = new TypeAdapters$31(AtomicIntegerArray.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$10
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                bVar.a();
                while (bVar.k()) {
                    try {
                        arrayList.add(Integer.valueOf(bVar.p()));
                    } catch (NumberFormatException e3) {
                        throw new JsonSyntaxException(e3);
                    }
                }
                bVar.e();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i9 = 0; i9 < size; i9++) {
                    atomicIntegerArray.set(i9, ((Integer) arrayList.get(i9)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                cVar.b();
                int length = atomicIntegerArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    cVar.m(atomicIntegerArray.get(i9));
                }
                cVar.e();
            }
        }.a());
        f7050k = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$11
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                try {
                    return Long.valueOf(bVar.q());
                } catch (NumberFormatException e3) {
                    throw new JsonSyntaxException(e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.i();
                } else {
                    cVar.m(number.longValue());
                }
            }
        };
        new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$12
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() != JsonToken.NULL) {
                    return Float.valueOf((float) bVar.o());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Number numberValueOf = (Number) obj;
                if (numberValueOf == null) {
                    cVar.i();
                    return;
                }
                if (!(numberValueOf instanceof Float)) {
                    numberValueOf = Float.valueOf(numberValueOf.floatValue());
                }
                cVar.o(numberValueOf);
            }
        };
        new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$13
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() != JsonToken.NULL) {
                    return Double.valueOf(bVar.o());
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
                    cVar.l(number.doubleValue());
                }
            }
        };
        f7051l = new TypeAdapters$32(Character.TYPE, Character.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$14
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                String strV = bVar.v();
                if (strV.length() == 1) {
                    return Character.valueOf(strV.charAt(0));
                }
                StringBuilder sbV = androidx.view.e.v("Expecting character, got: ", strV, "; at ");
                sbV.append(bVar.j());
                throw new JsonSyntaxException(sbV.toString());
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Character ch2 = (Character) obj;
                cVar.p(ch2 == null ? null : String.valueOf(ch2));
            }
        });
        com.google.gson.l lVar2 = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$15
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                JsonToken jsonTokenX = bVar.x();
                if (jsonTokenX != JsonToken.NULL) {
                    return jsonTokenX == JsonToken.BOOLEAN ? Boolean.toString(bVar.n()) : bVar.v();
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                cVar.p((String) obj);
            }
        };
        f7052m = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$16
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                String strV = bVar.v();
                try {
                    return new BigDecimal(strV);
                } catch (NumberFormatException e3) {
                    StringBuilder sbV = androidx.view.e.v("Failed parsing '", strV, "' as BigDecimal; at path ");
                    sbV.append(bVar.j());
                    throw new JsonSyntaxException(sbV.toString(), e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                cVar.o((BigDecimal) obj);
            }
        };
        f7053n = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$17
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                String strV = bVar.v();
                try {
                    return new BigInteger(strV);
                } catch (NumberFormatException e3) {
                    StringBuilder sbV = androidx.view.e.v("Failed parsing '", strV, "' as BigInteger; at path ");
                    sbV.append(bVar.j());
                    throw new JsonSyntaxException(sbV.toString(), e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                cVar.o((BigInteger) obj);
            }
        };
        f7054o = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$18
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() != JsonToken.NULL) {
                    return new LazilyParsedNumber(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                cVar.o((LazilyParsedNumber) obj);
            }
        };
        f7055p = new TypeAdapters$31(String.class, lVar2);
        f7056q = new TypeAdapters$31(StringBuilder.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$19
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() != JsonToken.NULL) {
                    return new StringBuilder(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                StringBuilder sb2 = (StringBuilder) obj;
                cVar.p(sb2 == null ? null : sb2.toString());
            }
        });
        f7057r = new TypeAdapters$31(StringBuffer.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$20
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() != JsonToken.NULL) {
                    return new StringBuffer(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                StringBuffer stringBuffer = (StringBuffer) obj;
                cVar.p(stringBuffer == null ? null : stringBuffer.toString());
            }
        });
        f7058s = new TypeAdapters$31(URL.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$21
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                String strV = bVar.v();
                if ("null".equals(strV)) {
                    return null;
                }
                return new URL(strV);
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                URL url = (URL) obj;
                cVar.p(url == null ? null : url.toExternalForm());
            }
        });
        f7059t = new TypeAdapters$31(URI.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$22
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                try {
                    String strV = bVar.v();
                    if ("null".equals(strV)) {
                        return null;
                    }
                    return new URI(strV);
                } catch (URISyntaxException e3) {
                    throw new JsonIOException(e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                URI uri = (URI) obj;
                cVar.p(uri == null ? null : uri.toASCIIString());
            }
        });
        final com.google.gson.l lVar3 = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$23
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() != JsonToken.NULL) {
                    return InetAddress.getByName(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                InetAddress inetAddress = (InetAddress) obj;
                cVar.p(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        final Class<InetAddress> cls = InetAddress.class;
        f7060u = new com.google.gson.m() { // from class: com.google.gson.internal.bind.TypeAdapters$34
            @Override // com.google.gson.m
            public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
                final Class<?> cls2 = aVar.f12769a;
                if (cls.isAssignableFrom(cls2)) {
                    return new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$34.1
                        @Override // com.google.gson.l
                        public final Object b(s7.b bVar2) {
                            Object objB = lVar3.b(bVar2);
                            if (objB != null) {
                                Class cls3 = cls2;
                                if (!cls3.isInstance(objB)) {
                                    throw new JsonSyntaxException("Expected a " + cls3.getName() + " but was " + objB.getClass().getName() + "; at path " + bVar2.j());
                                }
                            }
                            return objB;
                        }

                        @Override // com.google.gson.l
                        public final void c(s7.c cVar, Object obj) {
                            lVar3.c(cVar, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + lVar3 + "]";
            }
        };
        f7061v = new TypeAdapters$31(UUID.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$24
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                String strV = bVar.v();
                try {
                    return UUID.fromString(strV);
                } catch (IllegalArgumentException e3) {
                    StringBuilder sbV = androidx.view.e.v("Failed parsing '", strV, "' as UUID; at path ");
                    sbV.append(bVar.j());
                    throw new JsonSyntaxException(sbV.toString(), e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                UUID uuid = (UUID) obj;
                cVar.p(uuid == null ? null : uuid.toString());
            }
        });
        f7062w = new TypeAdapters$31(Currency.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$25
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                String strV = bVar.v();
                try {
                    return Currency.getInstance(strV);
                } catch (IllegalArgumentException e3) {
                    StringBuilder sbV = androidx.view.e.v("Failed parsing '", strV, "' as Currency; at path ");
                    sbV.append(bVar.j());
                    throw new JsonSyntaxException(sbV.toString(), e3);
                }
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                cVar.p(((Currency) obj).getCurrencyCode());
            }
        }.a());
        final com.google.gson.l lVar4 = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$26
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                bVar.b();
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (bVar.x() != JsonToken.END_OBJECT) {
                    String strR = bVar.r();
                    int iP = bVar.p();
                    if ("year".equals(strR)) {
                        i9 = iP;
                    } else if ("month".equals(strR)) {
                        i10 = iP;
                    } else if ("dayOfMonth".equals(strR)) {
                        i11 = iP;
                    } else if ("hourOfDay".equals(strR)) {
                        i12 = iP;
                    } else if ("minute".equals(strR)) {
                        i13 = iP;
                    } else if ("second".equals(strR)) {
                        i14 = iP;
                    }
                }
                bVar.f();
                return new GregorianCalendar(i9, i10, i11, i12, i13, i14);
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    cVar.i();
                    return;
                }
                cVar.c();
                cVar.g("year");
                cVar.m(calendar.get(1));
                cVar.g("month");
                cVar.m(calendar.get(2));
                cVar.g("dayOfMonth");
                cVar.m(calendar.get(5));
                cVar.g("hourOfDay");
                cVar.m(calendar.get(11));
                cVar.g("minute");
                cVar.m(calendar.get(12));
                cVar.g("second");
                cVar.m(calendar.get(13));
                cVar.f();
            }
        };
        x = new com.google.gson.m() { // from class: com.google.gson.internal.bind.TypeAdapters$33
            @Override // com.google.gson.m
            public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
                Class cls2 = aVar.f12769a;
                if (cls2 == Calendar.class || cls2 == GregorianCalendar.class) {
                    return lVar4;
                }
                return null;
            }

            public final String toString() {
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + lVar4 + "]";
            }
        };
        f7063y = new TypeAdapters$31(Locale.class, new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$27
            @Override // com.google.gson.l
            public final Object b(s7.b bVar) {
                if (bVar.x() == JsonToken.NULL) {
                    bVar.t();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(bVar.v(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            }

            @Override // com.google.gson.l
            public final void c(s7.c cVar, Object obj) throws IOException {
                Locale locale = (Locale) obj;
                cVar.p(locale == null ? null : locale.toString());
            }
        });
        final com.google.gson.l lVar5 = new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$28
            public static com.google.gson.f d(s7.b bVar, JsonToken jsonToken) {
                int i9 = k.f7040a[jsonToken.ordinal()];
                if (i9 == 1) {
                    return new com.google.gson.i(new LazilyParsedNumber(bVar.v()));
                }
                if (i9 == 2) {
                    return new com.google.gson.i(bVar.v());
                }
                if (i9 == 3) {
                    return new com.google.gson.i(Boolean.valueOf(bVar.n()));
                }
                if (i9 == 6) {
                    bVar.t();
                    return com.google.gson.g.f6958a;
                }
                throw new IllegalStateException("Unexpected token: " + jsonToken);
            }

            public static com.google.gson.f e(s7.b bVar, JsonToken jsonToken) throws IOException {
                int i9 = k.f7040a[jsonToken.ordinal()];
                if (i9 == 4) {
                    bVar.a();
                    return new com.google.gson.d();
                }
                if (i9 != 5) {
                    return null;
                }
                bVar.b();
                return new com.google.gson.h();
            }

            public static void f(s7.c cVar, com.google.gson.f fVar) throws IOException {
                if (fVar == null || (fVar instanceof com.google.gson.g)) {
                    cVar.i();
                    return;
                }
                boolean z10 = fVar instanceof com.google.gson.i;
                if (z10) {
                    if (!z10) {
                        throw new IllegalStateException("Not a JSON Primitive: " + fVar);
                    }
                    com.google.gson.i iVar = (com.google.gson.i) fVar;
                    Serializable serializable = iVar.f6960a;
                    if (serializable instanceof Number) {
                        cVar.o(iVar.i());
                        return;
                    } else if (serializable instanceof Boolean) {
                        cVar.q(iVar.h());
                        return;
                    } else {
                        cVar.p(iVar.b());
                        return;
                    }
                }
                boolean z11 = fVar instanceof com.google.gson.d;
                if (z11) {
                    cVar.b();
                    if (!z11) {
                        throw new IllegalStateException("Not a JSON Array: " + fVar);
                    }
                    Iterator it = ((com.google.gson.d) fVar).f6957a.iterator();
                    while (it.hasNext()) {
                        f(cVar, (com.google.gson.f) it.next());
                    }
                    cVar.e();
                    return;
                }
                if (!(fVar instanceof com.google.gson.h)) {
                    throw new IllegalArgumentException("Couldn't write " + fVar.getClass());
                }
                cVar.c();
                for (Map.Entry entry : fVar.a().f6959a.entrySet()) {
                    cVar.g((String) entry.getKey());
                    f(cVar, (com.google.gson.f) entry.getValue());
                }
                cVar.f();
            }

            @Override // com.google.gson.l
            public final Object b(s7.b bVar) throws IOException {
                if (bVar instanceof e) {
                    e eVar = (e) bVar;
                    JsonToken jsonTokenX = eVar.x();
                    if (jsonTokenX != JsonToken.NAME && jsonTokenX != JsonToken.END_ARRAY && jsonTokenX != JsonToken.END_OBJECT && jsonTokenX != JsonToken.END_DOCUMENT) {
                        com.google.gson.f fVar = (com.google.gson.f) eVar.J();
                        eVar.D();
                        return fVar;
                    }
                    throw new IllegalStateException("Unexpected " + jsonTokenX + " when reading a JsonElement.");
                }
                JsonToken jsonTokenX2 = bVar.x();
                com.google.gson.f fVarE = e(bVar, jsonTokenX2);
                if (fVarE == null) {
                    return d(bVar, jsonTokenX2);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (bVar.k()) {
                        String strR = fVarE instanceof com.google.gson.h ? bVar.r() : null;
                        JsonToken jsonTokenX3 = bVar.x();
                        com.google.gson.f fVarE2 = e(bVar, jsonTokenX3);
                        boolean z10 = fVarE2 != null;
                        if (fVarE2 == null) {
                            fVarE2 = d(bVar, jsonTokenX3);
                        }
                        if (fVarE instanceof com.google.gson.d) {
                            ((com.google.gson.d) fVarE).f6957a.add(fVarE2);
                        } else {
                            ((com.google.gson.h) fVarE).h(strR, fVarE2);
                        }
                        if (z10) {
                            arrayDeque.addLast(fVarE);
                            fVarE = fVarE2;
                        }
                    } else {
                        if (fVarE instanceof com.google.gson.d) {
                            bVar.e();
                        } else {
                            bVar.f();
                        }
                        if (arrayDeque.isEmpty()) {
                            return fVarE;
                        }
                        fVarE = (com.google.gson.f) arrayDeque.removeLast();
                    }
                }
            }

            @Override // com.google.gson.l
            public final /* bridge */ /* synthetic */ void c(s7.c cVar, Object obj) throws IOException {
                f(cVar, (com.google.gson.f) obj);
            }
        };
        f7064z = lVar5;
        final Class<com.google.gson.f> cls2 = com.google.gson.f.class;
        A = new com.google.gson.m() { // from class: com.google.gson.internal.bind.TypeAdapters$34
            @Override // com.google.gson.m
            public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
                final Class cls3 = aVar.f12769a;
                if (cls2.isAssignableFrom(cls3)) {
                    return new com.google.gson.l() { // from class: com.google.gson.internal.bind.TypeAdapters$34.1
                        @Override // com.google.gson.l
                        public final Object b(s7.b bVar2) {
                            Object objB = lVar5.b(bVar2);
                            if (objB != null) {
                                Class cls4 = cls3;
                                if (!cls4.isInstance(objB)) {
                                    throw new JsonSyntaxException("Expected a " + cls4.getName() + " but was " + objB.getClass().getName() + "; at path " + bVar2.j());
                                }
                            }
                            return objB;
                        }

                        @Override // com.google.gson.l
                        public final void c(s7.c cVar, Object obj) {
                            lVar5.c(cVar, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls2.getName() + ",adapter=" + lVar5 + "]";
            }
        };
        B = new com.google.gson.m() { // from class: com.google.gson.internal.bind.TypeAdapters$29
            @Override // com.google.gson.m
            public final com.google.gson.l b(com.google.gson.b bVar, r7.a aVar) {
                final Class superclass = aVar.f12769a;
                if (!Enum.class.isAssignableFrom(superclass) || superclass == Enum.class) {
                    return null;
                }
                if (!superclass.isEnum()) {
                    superclass = superclass.getSuperclass();
                }
                return new com.google.gson.l(superclass) { // from class: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final HashMap f7013a = new HashMap();

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final HashMap f7014b = new HashMap();
                    public final HashMap c = new HashMap();

                    {
                        try {
                            for (Field field : (Field[]) AccessController.doPrivileged(new l(superclass))) {
                                Enum r6 = (Enum) field.get(null);
                                String strName = r6.name();
                                String string = r6.toString();
                                o7.b bVar2 = (o7.b) field.getAnnotation(o7.b.class);
                                if (bVar2 != null) {
                                    strName = bVar2.value();
                                    for (String str : bVar2.alternate()) {
                                        this.f7013a.put(str, r6);
                                    }
                                }
                                this.f7013a.put(strName, r6);
                                this.f7014b.put(string, r6);
                                this.c.put(r6, strName);
                            }
                        } catch (IllegalAccessException e3) {
                            throw new AssertionError(e3);
                        }
                    }

                    @Override // com.google.gson.l
                    public final Object b(s7.b bVar2) throws IOException {
                        if (bVar2.x() == JsonToken.NULL) {
                            bVar2.t();
                            return null;
                        }
                        String strV = bVar2.v();
                        Enum r0 = (Enum) this.f7013a.get(strV);
                        return r0 == null ? (Enum) this.f7014b.get(strV) : r0;
                    }

                    @Override // com.google.gson.l
                    public final void c(s7.c cVar, Object obj) throws IOException {
                        Enum r6 = (Enum) obj;
                        cVar.p(r6 == null ? null : (String) this.c.get(r6));
                    }
                };
            }
        };
    }

    public static com.google.gson.m a(Class cls, com.google.gson.l lVar) {
        return new TypeAdapters$31(cls, lVar);
    }

    public static com.google.gson.m b(Class cls, Class cls2, com.google.gson.l lVar) {
        return new TypeAdapters$32(cls, cls2, lVar);
    }
}
