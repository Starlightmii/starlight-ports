package va;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13420a;
    public volatile int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f13422e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f13429l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f13430m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f13432o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile ScheduledFuture f13434q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13436s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f13421b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f13423f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f13424g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f13425h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile String f13426i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Map f13427j = Collections.emptyMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f13428k = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile String f13431n = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile String f13433p = "unknown";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f13435r = System.currentTimeMillis();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AtomicInteger f13437t = new AtomicInteger(0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicInteger f13438u = new AtomicInteger(0);

    public c(String str) {
        this.f13420a = str;
    }
}
