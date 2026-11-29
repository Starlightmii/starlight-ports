package db;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8559a;
    public volatile int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f8561e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile String f8567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile String f8568l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f8569m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f8570n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f8572p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile ScheduledFuture f8574r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8576t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f8560b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f8562f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f8563g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f8564h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile String f8565i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Map f8566j = Collections.emptyMap();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile String f8571o = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile String f8573q = "unknown";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f8575s = System.currentTimeMillis();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicInteger f8577u = new AtomicInteger(0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AtomicInteger f8578v = new AtomicInteger(0);

    public e(String str) {
        this.f8559a = str;
    }
}
