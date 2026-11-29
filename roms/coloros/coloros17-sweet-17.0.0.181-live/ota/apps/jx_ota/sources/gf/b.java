package gf;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9234b;
    public final String c;
    public final a d;

    public b(String status, String msg, String traceId, a aVar) {
        j.g(status, "status");
        j.g(msg, "msg");
        j.g(traceId, "traceId");
        this.f9233a = status;
        this.f9234b = msg;
        this.c = traceId;
        this.d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return j.b(this.f9233a, bVar.f9233a) && j.b(this.f9234b, bVar.f9234b) && j.b(this.c, bVar.c) && j.b(this.d, bVar.d);
    }

    public final int hashCode() {
        int iB = dc.a.b(dc.a.b(this.f9233a.hashCode() * 31, 31, this.f9234b), 31, this.c);
        a aVar = this.d;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        return "EncryptResponseModel(status=" + this.f9233a + ", msg=" + this.f9234b + ", traceId=" + this.c + ", data=" + this.d + ')';
    }
}
