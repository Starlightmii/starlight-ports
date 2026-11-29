package r3;

import com.google.android.datatransport.runtime.backends.BackendResponse$Status;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BackendResponse$Status f12753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12754b;

    public a(BackendResponse$Status backendResponse$Status, long j2) {
        if (backendResponse$Status == null) {
            throw new NullPointerException("Null status");
        }
        this.f12753a = backendResponse$Status;
        this.f12754b = j2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f12753a.equals(aVar.f12753a) && this.f12754b == aVar.f12754b;
    }

    public final int hashCode() {
        int iHashCode = (this.f12753a.hashCode() ^ 1000003) * 1000003;
        long j2 = this.f12754b;
        return ((int) ((j2 >>> 32) ^ j2)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackendResponse{status=");
        sb2.append(this.f12753a);
        sb2.append(", nextRequestWaitMillis=");
        return androidx.view.e.n(sb2, this.f12754b, "}");
    }
}
