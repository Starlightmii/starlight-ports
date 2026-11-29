package com.oplus.systemui.plugins.r8;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class Ck {
    public final String a;
    public volatile int d;
    public volatile int e;
    public volatile String k;
    public volatile String l;
    public volatile boolean m;
    public volatile boolean n;
    public volatile boolean p;
    public volatile ScheduledFuture r;
    public int t;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public volatile boolean f = true;
    public volatile boolean g = false;
    public volatile String h = "";
    public volatile String i = "";
    public volatile Map j = Collections.EMPTY_MAP;
    public volatile String o = "";
    public volatile String q = "unknown";
    public long s = System.currentTimeMillis();
    public final AtomicInteger u = new AtomicInteger(0);
    public final AtomicInteger v = new AtomicInteger(0);

    public Ck(String str) {
        this.a = str;
    }
}
