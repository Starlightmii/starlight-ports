package com.squareup.wire;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WireField$Label f8451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8452b;
    public final int c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Field f8455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Field f8456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f8457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h f8458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f8459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public h f8460l;

    public b(m mVar, Field field, Class cls) {
        this.f8451a = mVar.label();
        String name = field.getName();
        this.f8452b = name;
        this.c = mVar.tag();
        this.d = mVar.keyAdapter();
        this.f8453e = mVar.adapter();
        this.f8454f = mVar.redacted();
        this.f8455g = field;
        try {
            this.f8456h = cls.getField(name);
            Class<?> type = field.getType();
            try {
                this.f8457i = cls.getMethod(name, type);
            } catch (NoSuchMethodException unused) {
                throw new AssertionError("No builder method " + cls.getName() + "." + name + "(" + type.getName() + ")");
            }
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError("No builder field " + cls.getName() + "." + name);
        }
    }

    public final h a() {
        h hVar = this.f8460l;
        if (hVar != null) {
            return hVar;
        }
        String str = this.d;
        if (str.isEmpty()) {
            h hVarWithLabel = d().withLabel(this.f8451a);
            this.f8460l = hVarWithLabel;
            return hVarWithLabel;
        }
        h hVar2 = this.f8459k;
        if (hVar2 == null) {
            hVar2 = h.get(str);
            this.f8459k = hVar2;
        }
        h hVarNewMapAdapter = h.newMapAdapter(hVar2, d());
        this.f8460l = hVarNewMapAdapter;
        return hVarNewMapAdapter;
    }

    public final Object b(d dVar) {
        try {
            return this.f8456h.get(dVar);
        } catch (IllegalAccessException e3) {
            throw new AssertionError(e3);
        }
    }

    public final void c(d dVar, Object obj) {
        try {
            if (this.f8451a.isOneOf()) {
                this.f8457i.invoke(dVar, obj);
            } else {
                this.f8456h.set(dVar, obj);
            }
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new AssertionError(e3);
        }
    }

    public final h d() {
        h hVar = this.f8458j;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = h.get(this.f8453e);
        this.f8458j = hVar2;
        return hVar2;
    }
}
