package a9;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f176b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f179g;

    public b(String str, String str2, int i9, int i10, long j2, long j3, String str3) {
        this.f175a = str;
        this.f176b = str2;
        this.c = i9;
        this.d = i10;
        this.f177e = j2;
        this.f178f = j3;
        this.f179g = str3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DebugModeEntity{appId='");
        sb2.append(this.f175a);
        sb2.append("', area='");
        sb2.append(this.f176b);
        sb2.append("', uploadType=");
        sb2.append(this.c);
        sb2.append(", sample=");
        sb2.append(this.d);
        sb2.append(", startAt=");
        sb2.append(this.f177e);
        sb2.append(", endAt=");
        sb2.append(this.f178f);
        sb2.append(", code='");
        return e.p(sb2, this.f179g, "'}");
    }
}
