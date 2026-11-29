package com.google.gson.internal.bind;

import com.google.gson.JsonIOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Field f7030b;
    public final String c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f7032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Method f7033g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f7034h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.l f7035i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.google.gson.b f7036j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ r7.a f7037k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f7038l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f7039m;

    public j(String str, Field field, boolean z10, boolean z11, boolean z12, Method method, boolean z13, com.google.gson.l lVar, com.google.gson.b bVar, r7.a aVar, boolean z14, boolean z15) {
        this.f7032f = z12;
        this.f7033g = method;
        this.f7034h = z13;
        this.f7035i = lVar;
        this.f7036j = bVar;
        this.f7037k = aVar;
        this.f7038l = z14;
        this.f7039m = z15;
        this.f7029a = str;
        this.f7030b = field;
        this.c = field.getName();
        this.d = z10;
        this.f7031e = z11;
    }

    public final void a(s7.c cVar, Object obj) {
        Object objInvoke;
        if (this.d) {
            Field field = this.f7030b;
            boolean z10 = this.f7032f;
            Method method = this.f7033g;
            if (z10) {
                if (method == null) {
                    ReflectiveTypeAdapterFactory.a(obj, field);
                } else {
                    ReflectiveTypeAdapterFactory.a(obj, method);
                }
            }
            if (method != null) {
                try {
                    objInvoke = method.invoke(obj, null);
                } catch (InvocationTargetException e3) {
                    throw new JsonIOException(dc.a.u("Accessor ", q7.c.d(method, false), " threw exception"), e3.getCause());
                }
            } else {
                objInvoke = field.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            cVar.g(this.f7029a);
            boolean z11 = this.f7034h;
            com.google.gson.l typeAdapterRuntimeTypeWrapper = this.f7035i;
            if (!z11) {
                typeAdapterRuntimeTypeWrapper = new TypeAdapterRuntimeTypeWrapper(this.f7036j, typeAdapterRuntimeTypeWrapper, this.f7037k.f12770b);
            }
            typeAdapterRuntimeTypeWrapper.c(cVar, objInvoke);
        }
    }
}
