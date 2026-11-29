package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile x f6889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x f6890b;

    static {
        x xVar = new x();
        Collections.emptyMap();
        f6890b = xVar;
    }

    public static x a() {
        x xVar = f6889a;
        if (xVar == null) {
            synchronized (x.class) {
                try {
                    xVar = f6889a;
                    if (xVar == null) {
                        Class cls = w.f6887a;
                        x xVar2 = null;
                        if (cls != null) {
                            try {
                                xVar2 = (x) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (xVar2 == null) {
                            xVar2 = f6890b;
                        }
                        f6889a = xVar2;
                        xVar = xVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return xVar;
    }
}
