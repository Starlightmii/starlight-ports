package com.google.common.util.concurrent;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends AbstractFuture.e {
    public static final c0 c = new c0(e.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Set f6747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f6748b;

    static {
        try {
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        if (th != null) {
            c.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
