package n9;

import android.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LruCache f7357c = new LruCache(100);

    public d(c cVar) {
        this.f7355a = cVar.f7353a;
        this.f7356b = cVar.f7354b;
    }
}
