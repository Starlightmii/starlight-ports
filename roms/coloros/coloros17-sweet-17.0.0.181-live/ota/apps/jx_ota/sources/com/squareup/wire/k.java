package com.squareup.wire;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f8474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f8475b;

    public k(Class cls) {
        super(FieldEncoding.VARINT, cls);
        this.f8474a = cls;
    }

    public final Method a() {
        Method method = this.f8475b;
        if (method != null) {
            return method;
        }
        try {
            Method method2 = this.f8474a.getMethod("fromValue", Integer.TYPE);
            this.f8475b = method2;
            return method2;
        } catch (NoSuchMethodException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // com.squareup.wire.h
    public final Object decode(i iVar) throws IOException {
        int i9 = iVar.i();
        try {
            androidx.view.e.y(a().invoke(null, Integer.valueOf(i9)));
            throw new ProtoAdapter$EnumConstantNotFoundException(i9, this.f8474a);
        } catch (IllegalAccessException | InvocationTargetException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // com.squareup.wire.h
    public final void encode(j jVar, Object obj) {
        androidx.view.e.y(obj);
        throw null;
    }

    @Override // com.squareup.wire.h
    public final int encodedSize(Object obj) {
        androidx.view.e.y(obj);
        throw null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof k) && ((k) obj).f8474a == this.f8474a;
    }

    public final int hashCode() {
        return this.f8474a.hashCode();
    }
}
