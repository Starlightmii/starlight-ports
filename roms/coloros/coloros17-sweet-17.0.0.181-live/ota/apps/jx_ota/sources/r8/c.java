package r8;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12776b;
    public final int c;
    public final long d;

    public c(long j2, int i9, int i10, int i11) {
        this.f12775a = i9;
        this.f12776b = i10;
        this.c = i11;
        this.d = j2;
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "[DB-Write] pool=" + this.f12775a + ", active=" + this.f12776b + ", queue=" + this.c + ", completed=" + this.d;
    }
}
