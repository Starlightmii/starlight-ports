package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f6888a;

    public w1(Unsafe unsafe) {
        this.f6888a = unsafe;
    }

    public final int a(Class cls) {
        return this.f6888a.arrayBaseOffset(cls);
    }

    public final int b(Class cls) {
        return this.f6888a.arrayIndexScale(cls);
    }

    public abstract void c(long j2, byte[] bArr, long j3);

    public abstract boolean d(Object obj, long j2);

    public abstract byte e(long j2);

    public abstract byte f(Object obj, long j2);

    public abstract double g(Object obj, long j2);

    public abstract float h(Object obj, long j2);

    public final int i(Object obj, long j2) {
        return this.f6888a.getInt(obj, j2);
    }

    public abstract long j(long j2);

    public final long k(Object obj, long j2) {
        return this.f6888a.getLong(obj, j2);
    }

    public final Object l(Object obj, long j2) {
        return this.f6888a.getObject(obj, j2);
    }

    public final long m(Field field) {
        return this.f6888a.objectFieldOffset(field);
    }

    public abstract void n(Object obj, long j2, boolean z10);

    public abstract void o(Object obj, long j2, byte b4);

    public abstract void p(Object obj, long j2, double d);

    public abstract void q(Object obj, long j2, float f3);

    public final void r(Object obj, int i9, long j2) {
        this.f6888a.putInt(obj, j2, i9);
    }

    public final void s(Object obj, long j2, long j3) {
        this.f6888a.putLong(obj, j2, j3);
    }

    public final void t(Object obj, long j2, Object obj2) {
        this.f6888a.putObject(obj, j2, obj2);
    }
}
