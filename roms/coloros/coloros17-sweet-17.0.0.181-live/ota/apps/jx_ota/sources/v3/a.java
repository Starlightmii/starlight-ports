package v3;

import com.allawn.cryptography.entity.ExceptionCode;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f13345f = new a(10485760, 200, ExceptionCode.ACCESS_ID_INCONSISTENT_ERROR, 604800000, 81920);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13347b;
    public final int c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13348e;

    public a(long j2, int i9, int i10, long j3, int i11) {
        this.f13346a = j2;
        this.f13347b = i9;
        this.c = i10;
        this.d = j3;
        this.f13348e = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f13346a == aVar.f13346a && this.f13347b == aVar.f13347b && this.c == aVar.c && this.d == aVar.d && this.f13348e == aVar.f13348e;
    }

    public final int hashCode() {
        long j2 = this.f13346a;
        int i9 = (((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ this.f13347b) * 1000003) ^ this.c) * 1000003;
        long j3 = this.d;
        return this.f13348e ^ ((i9 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f13346a);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f13347b);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.c);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.d);
        sb2.append(", maxBlobByteSizePerRow=");
        return dc.a.h(sb2, this.f13348e, "}");
    }
}
