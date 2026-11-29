package p3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f12549b;
    public final long c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f12551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f12552g;

    public l(long j2, Integer num, long j3, byte[] bArr, String str, long j4, o oVar) {
        this.f12548a = j2;
        this.f12549b = num;
        this.c = j3;
        this.d = bArr;
        this.f12550e = str;
        this.f12551f = j4;
        this.f12552g = oVar;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        l lVar = (l) rVar;
        if (this.f12548a == lVar.f12548a && ((num = this.f12549b) != null ? num.equals(lVar.f12549b) : lVar.f12549b == null)) {
            if (this.c == lVar.c) {
                if (Arrays.equals(this.d, rVar instanceof l ? ((l) rVar).d : lVar.d)) {
                    String str = lVar.f12550e;
                    String str2 = this.f12550e;
                    if (str2 != null ? str2.equals(str) : str == null) {
                        if (this.f12551f == lVar.f12551f) {
                            o oVar = lVar.f12552g;
                            o oVar2 = this.f12552g;
                            if (oVar2 == null) {
                                if (oVar == null) {
                                    return true;
                                }
                            } else if (oVar2.equals(oVar)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.f12548a;
        int i9 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f12549b;
        int iHashCode = (i9 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j3 = this.c;
        int iHashCode2 = (((iHashCode ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.f12550e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j4 = this.f12551f;
        int i10 = (iHashCode3 ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003;
        o oVar = this.f12552g;
        return i10 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f12548a + ", eventCode=" + this.f12549b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.f12550e + ", timezoneOffsetSeconds=" + this.f12551f + ", networkConnectionInfo=" + this.f12552g + "}";
    }
}
