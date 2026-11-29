package x2;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r2.b f10409e = new r2.b(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f10411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10412c;
    public volatile byte[] d;

    public h(String str, Object obj, g gVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f10412c = str;
        this.f10410a = obj;
        this.f10411b = gVar;
    }

    public static h a(Object obj, String str) {
        return new h(str, obj, f10409e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f10412c.equals(((h) obj).f10412c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10412c.hashCode();
    }

    public final String toString() {
        return a0.c.q(new StringBuilder("Option{key='"), this.f10412c, "'}");
    }
}
