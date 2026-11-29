package h9;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9598b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9605k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9606l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f9598b == dVar.f9598b && this.f9599e == dVar.f9599e && this.f9600f == dVar.f9600f && this.f9601g == dVar.f9601g && this.f9602h == dVar.f9602h && this.f9603i == dVar.f9603i && this.f9604j == dVar.f9604j && this.f9605k == dVar.f9605k && this.f9597a.equals(dVar.f9597a) && this.c.equals(dVar.c)) {
            return this.d.equals(dVar.d);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9597a.hashCode() * 31;
        long j2 = this.f9598b;
        return ((((((((((((dc.a.b(dc.a.b((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31, 31, this.c), 31, this.d) + this.f9599e) * 31) + this.f9600f) * 31) + this.f9601g) * 31) + this.f9602h) * 31) + this.f9603i) * 31) + this.f9604j) * 31) + this.f9605k;
    }

    public final String toString() {
        return "EventRule{appId='" + this.f9597a + "', eventKeyLong=" + this.f9598b + ", eventGroup='" + this.c + "', eventId='" + this.d + "', acceptNetType=" + this.f9599e + ", headSwitch=" + this.f9600f + ", eventLevel=" + this.f9601g + ", uploadType=" + this.f9602h + ", status=" + this.f9603i + ", sampleRate=" + this.f9604j + ", v=" + this.f9605k + ", updatedAt=" + this.f9606l + '}';
    }
}
