package g8;

import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6076c;
    public long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6078f;

    public a(String str, String str2, long j, long j3, int i7, String str3) {
        i.e(str, "url");
        i.e(str2, "name");
        i.e(str3, "md5");
        this.f6074a = str;
        this.f6075b = str2;
        this.f6076c = j;
        this.d = j3;
        this.f6077e = i7;
        this.f6078f = str3;
    }

    public final String toString() {
        return "{name=" + this.f6075b + ", index=" + this.f6077e + ", downloadedSize=" + this.d + ", size=" + this.f6076c + ", url=" + this.f6074a + ", md5=" + this.f6078f + '}';
    }
}
