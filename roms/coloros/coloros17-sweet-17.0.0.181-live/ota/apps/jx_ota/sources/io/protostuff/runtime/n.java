package io.protostuff.runtime;

import java.lang.reflect.Field;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n implements r0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Field f10094j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Field f10095p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f10096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f10097b;
    public final f c;
    public volatile h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile i f10098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f10099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f10100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f10101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f10102i;

    static {
        Field declaredField;
        Field declaredField2;
        boolean z10;
        try {
            declaredField = EnumMap.class.getDeclaredField("keyType");
            z10 = true;
            try {
                declaredField.setAccessible(true);
                declaredField2 = EnumSet.class.getDeclaredField("elementType");
                try {
                    declaredField2.setAccessible(true);
                } catch (Exception unused) {
                    z10 = false;
                }
            } catch (Exception unused2) {
                declaredField2 = null;
            }
        } catch (Exception unused3) {
            declaredField = null;
            declaredField2 = null;
        }
        if (!z10) {
            declaredField = null;
        }
        f10094j = declaredField;
        f10095p = z10 ? declaredField2 : null;
    }

    public n(Class cls, j jVar) {
        this.f10096a = cls;
        this.f10097b = jVar;
        this.c = new f(jVar, (s0) null, this);
        int length = cls.getFields().length;
        this.f10099f = new String[length];
        this.f10100g = new int[length];
        int i9 = length * 2;
        this.f10101h = new HashMap(i9);
        this.f10102i = new HashMap(i9);
        for (Enum r6 : (Enum[]) cls.getEnumConstants()) {
            int iOrdinal = r6.ordinal();
            try {
                Field field = cls.getField(r6.name());
                if (field.isAnnotationPresent(io.protostuff.t.class)) {
                    io.protostuff.t tVar = (io.protostuff.t) field.getAnnotation(io.protostuff.t.class);
                    this.f10100g[iOrdinal] = tVar.value();
                    this.f10099f[iOrdinal] = tVar.alias();
                    this.f10102i.put(Integer.valueOf(tVar.value()), r6);
                    this.f10101h.put(tVar.alias(), r6);
                } else {
                    this.f10100g[iOrdinal] = iOrdinal;
                    this.f10099f[iOrdinal] = field.getName();
                    this.f10102i.put(Integer.valueOf(iOrdinal), r6);
                    this.f10101h.put(field.getName(), r6);
                }
            } catch (NoSuchFieldException e3) {
                throw new IllegalStateException(e3);
            }
        }
    }

    public final io.protostuff.e a() {
        h hVar = this.d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.d;
                if (hVar == null) {
                    hVar = new h(this);
                    this.d = hVar;
                }
            }
        }
        return hVar;
    }

    public abstract Enum b(io.protostuff.b bVar);

    public final void c(io.protostuff.p pVar, int i9, boolean z10, Enum r6) {
        if ((this.f10097b.f10103a & 1) == 0) {
            pVar.g(i9, this.f10100g[r6.ordinal()]);
        } else {
            pVar.j(i9, this.f10099f[r6.ordinal()]);
        }
    }

    @Override // io.protostuff.runtime.r0
    public final t0 newSchema(Class cls, n0 n0Var, s0 s0Var) {
        return new f(n0Var, s0Var, this);
    }
}
