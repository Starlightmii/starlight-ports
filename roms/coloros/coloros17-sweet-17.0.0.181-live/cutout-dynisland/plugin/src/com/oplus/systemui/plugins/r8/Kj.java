package com.oplus.systemui.plugins.r8;

import android.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
public final class Kj {
    public final int a;
    public final long b;
    public final LruCache c = new LruCache(100);

    public Kj(Jj jj) {
        this.a = jj.a;
        this.b = jj.b;
    }
}
