package com.oplus.systemui.plugins.r8;

import com.google.gson.JsonIOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.vj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0629vj {
    public final String a;
    public final Field b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final /* synthetic */ Method f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ AbstractC0746zo h;
    public final /* synthetic */ Tb i;
    public final /* synthetic */ Go j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ boolean l;

    public C0629vj(String str, Field field, boolean z, boolean z2, Method method, boolean z3, AbstractC0746zo abstractC0746zo, Tb tb, Go go, boolean z4, boolean z5) {
        this.f = method;
        this.g = z3;
        this.h = abstractC0746zo;
        this.i = tb;
        this.j = go;
        this.k = z4;
        this.l = z5;
        this.a = str;
        this.b = field;
        this.c = field.getName();
        this.d = z;
        this.e = z2;
    }

    public final void a(C0595ud c0595ud, Object obj) throws IllegalAccessException {
        Object objInvoke;
        if (this.d) {
            Field field = this.b;
            Method method = this.f;
            if (method != null) {
                try {
                    objInvoke = method.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    throw new JsonIOException(com.heytap.log.a.C("Accessor ", AbstractC0601uj.d(method, false), " threw exception"), e.getCause());
                }
            } else {
                objInvoke = field.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            c0595ud.C(this.a);
            boolean z = this.g;
            AbstractC0746zo bo = this.h;
            if (!z) {
                bo = new Bo(this.i, bo, this.j.b);
            }
            bo.b(c0595ud, objInvoke);
        }
    }
}
