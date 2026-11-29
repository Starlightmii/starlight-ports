package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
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
public final class Tb {
    public final ThreadLocal a;
    public final ConcurrentHashMap b;
    public final C0667x1 c;
    public final G6 d;
    public final List e;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public Tb() {
        C0313ka c0313ka = C0313ka.d;
        Map map = Collections.EMPTY_MAP;
        List list = Collections.EMPTY_LIST;
        this(c0313ka, map, list, list);
    }

    public static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final Object b(C0456pd c0456pd, Go go) {
        boolean z = c0456pd.c;
        boolean z2 = true;
        c0456pd.c = true;
        try {
            try {
                try {
                    try {
                        c0456pd.T();
                        z2 = false;
                        Object objA = f(go).a(c0456pd);
                        c0456pd.c = z;
                        return objA;
                    } catch (EOFException e) {
                        if (!z2) {
                            throw new JsonSyntaxException(e);
                        }
                        c0456pd.c = z;
                        return null;
                    }
                } catch (IllegalStateException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (IOException e3) {
                throw new JsonSyntaxException(e3);
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            c0456pd.c = z;
            throw th;
        }
    }

    public final Object c(InputStreamReader inputStreamReader, Class cls) {
        return Hc.C(cls).cast(d(inputStreamReader, new Go(cls)));
    }

    public final Object d(Reader reader, Go go) {
        C0456pd c0456pd = new C0456pd(reader);
        c0456pd.c = false;
        Object objB = b(c0456pd, go);
        if (objB != null) {
            try {
                if (c0456pd.T() != JsonToken.k) {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e) {
                throw new JsonSyntaxException(e);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        }
        return objB;
    }

    public final Object e(Class cls, String str) {
        return Hc.C(cls).cast(str == null ? null : d(new StringReader(str), new Go(cls)));
    }

    public final AbstractC0746zo f(Go go) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.b;
        AbstractC0746zo abstractC0746zo = (AbstractC0746zo) concurrentHashMap.get(go);
        if (abstractC0746zo != null) {
            return abstractC0746zo;
        }
        ThreadLocal threadLocal = this.a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            AbstractC0746zo abstractC0746zo2 = (AbstractC0746zo) map.get(go);
            if (abstractC0746zo2 != null) {
                return abstractC0746zo2;
            }
            z = false;
        }
        try {
            Sb sb = new Sb();
            AbstractC0746zo abstractC0746zoA = null;
            sb.a = null;
            map.put(go, sb);
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                abstractC0746zoA = ((Ao) it.next()).a(this, go);
                if (abstractC0746zoA != null) {
                    if (sb.a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    sb.a = abstractC0746zoA;
                    map.put(go, abstractC0746zoA);
                    break;
                }
            }
            if (z) {
                threadLocal.remove();
            }
            if (abstractC0746zoA != null) {
                if (z) {
                    concurrentHashMap.putAll(map);
                }
                return abstractC0746zoA;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + go);
        } catch (Throwable th) {
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public final AbstractC0746zo g(Ao ao, Go go) {
        List<Ao> list = this.e;
        if (!list.contains(ao)) {
            ao = this.d;
        }
        boolean z = false;
        for (Ao ao2 : list) {
            if (z) {
                AbstractC0746zo abstractC0746zoA = ao2.a(this, go);
                if (abstractC0746zoA != null) {
                    return abstractC0746zoA;
                }
            } else if (ao2 == ao) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + go);
    }

    public final C0595ud h(Writer writer) {
        C0595ud c0595ud = new C0595ud(writer);
        c0595ud.g = this.f;
        c0595ud.f = false;
        c0595ud.i = false;
        return c0595ud;
    }

    public final String i(AbstractC0344ld abstractC0344ld) {
        StringWriter stringWriter = new StringWriter();
        try {
            k(abstractC0344ld, h(stringWriter));
            return stringWriter.toString();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public final String j(Object obj) {
        if (obj == null) {
            return i(C0372md.b);
        }
        Class cls = obj.getClass();
        StringWriter stringWriter = new StringWriter();
        try {
            l(obj, cls, h(stringWriter));
            return stringWriter.toString();
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public final void k(AbstractC0344ld abstractC0344ld, C0595ud c0595ud) {
        boolean z = c0595ud.f;
        c0595ud.f = true;
        boolean z2 = c0595ud.g;
        c0595ud.g = this.f;
        boolean z3 = c0595ud.i;
        c0595ud.i = false;
        try {
            try {
                Co co = Fo.a;
                C0237hh.d(abstractC0344ld, c0595ud);
                c0595ud.f = z;
                c0595ud.g = z2;
                c0595ud.i = z3;
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            c0595ud.f = z;
            c0595ud.g = z2;
            c0595ud.i = z3;
            throw th;
        }
    }

    public final void l(Object obj, Class cls, C0595ud c0595ud) {
        AbstractC0746zo abstractC0746zoF = f(new Go(cls));
        boolean z = c0595ud.f;
        c0595ud.f = true;
        boolean z2 = c0595ud.g;
        c0595ud.g = this.f;
        boolean z3 = c0595ud.i;
        c0595ud.i = false;
        try {
            try {
                try {
                    abstractC0746zoF.b(c0595ud, obj);
                    c0595ud.f = z;
                    c0595ud.g = z2;
                    c0595ud.i = z3;
                } catch (IOException e) {
                    throw new JsonIOException(e);
                }
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            c0595ud.f = z;
            c0595ud.g = z2;
            c0595ud.i = z3;
            throw th;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }

    public Tb(C0313ka c0313ka, Map map, List list, List list2) {
        this.a = new ThreadLocal();
        this.b = new ConcurrentHashMap();
        C0667x1 c0667x1 = new C0667x1(9, map, list2);
        this.c = c0667x1;
        this.f = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Fo.A);
        arrayList.add(C0376mh.b);
        arrayList.add(c0313ka);
        arrayList.addAll(list);
        arrayList.add(Fo.p);
        arrayList.add(Fo.g);
        arrayList.add(Fo.d);
        arrayList.add(Fo.e);
        arrayList.add(Fo.f);
        C0237hh c0237hh = Fo.k;
        arrayList.add(new C0741zj(Long.TYPE, Long.class, c0237hh));
        arrayList.add(new C0741zj(Double.TYPE, Double.class, new C0237hh(1)));
        arrayList.add(new C0741zj(Float.TYPE, Float.class, new C0237hh(2)));
        arrayList.add(C0237hh.b);
        arrayList.add(Fo.h);
        arrayList.add(Fo.i);
        arrayList.add(new Co(AtomicLong.class, new C0688xm(new C0688xm(c0237hh, 1), 3), 0));
        arrayList.add(new Co(AtomicLongArray.class, new C0688xm(new C0688xm(c0237hh, 2), 3), 0));
        arrayList.add(Fo.j);
        arrayList.add(Fo.l);
        arrayList.add(Fo.q);
        arrayList.add(Fo.r);
        arrayList.add(new Co(BigDecimal.class, Fo.m, 0));
        arrayList.add(new Co(BigInteger.class, Fo.n, 0));
        arrayList.add(new Co(LazilyParsedNumber.class, Fo.o, 0));
        arrayList.add(Fo.s);
        arrayList.add(Fo.t);
        arrayList.add(Fo.v);
        arrayList.add(Fo.w);
        arrayList.add(Fo.y);
        arrayList.add(Fo.u);
        arrayList.add(Fo.b);
        arrayList.add(C0660wm.e);
        arrayList.add(Fo.x);
        if (AbstractC0716ym.a) {
            arrayList.add(AbstractC0716ym.c);
            arrayList.add(AbstractC0716ym.b);
            arrayList.add(AbstractC0716ym.d);
        }
        arrayList.add(D2.d);
        arrayList.add(Fo.a);
        arrayList.add(new G6(c0667x1, 0));
        arrayList.add(new G6(c0667x1, 2));
        G6 g6 = new G6(c0667x1, 1);
        this.d = g6;
        arrayList.add(g6);
        arrayList.add(Fo.B);
        arrayList.add(new C0741zj(c0667x1, c0313ka, g6, list2));
        this.e = Collections.unmodifiableList(arrayList);
    }
}
