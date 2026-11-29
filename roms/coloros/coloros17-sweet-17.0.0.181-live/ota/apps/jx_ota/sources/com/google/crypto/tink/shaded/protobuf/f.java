package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f6820a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f6821b;
    public static final long c;

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    static {
        Class<?> cls;
        long jM;
        try {
            cls = Class.forName("java.io.FileOutputStream");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        f6821b = cls;
        if (cls != null) {
            try {
                if (x1.f6908f) {
                    jM = x1.d.m(cls.getDeclaredField("channel"));
                } else {
                    jM = -1;
                }
            } catch (Throwable unused2) {
            }
        } else {
            jM = -1;
        }
        c = jM;
    }
}
