package com.oplus.systemui.plugins.r8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.Volatile;

/* JADX INFO: loaded from: classes.dex */
public final class D5 extends V6 {
    public static final AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(D5.class, "_resumed");

    @Volatile
    private volatile int _resumed;

    public D5(C5 c5, Throwable th, boolean z) {
        super(th, z);
        this._resumed = 0;
    }
}
