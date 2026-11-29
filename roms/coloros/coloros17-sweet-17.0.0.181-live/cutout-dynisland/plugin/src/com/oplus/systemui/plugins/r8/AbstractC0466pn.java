package com.oplus.systemui.plugins.r8;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0466pn {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final P3 f;
    public static final Gb g;
    public static final Gb h;

    static {
        String property;
        int i = AbstractC0215gn.a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        a = property;
        b = AbstractC0510rc.B(100000L, 1L, "kotlinx.coroutines.scheduler.resolution.ns", LongCompanionObject.MAX_VALUE);
        int i2 = AbstractC0215gn.a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = AbstractC0510rc.C(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = AbstractC0510rc.C(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(AbstractC0510rc.B(60L, 1L, "kotlinx.coroutines.scheduler.keep.alive.sec", LongCompanionObject.MAX_VALUE));
        f = P3.m;
        g = new Gb(0, 2);
        h = new Gb(1, 2);
    }
}
