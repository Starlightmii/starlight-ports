package n8;

import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f7346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f7347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f7348c;
    public String d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.f7346a, cVar.f7346a) && i.a(this.f7347b, cVar.f7347b) && i.a(this.f7348c, cVar.f7348c) && i.a(this.d, cVar.d);
    }

    public final int hashCode() {
        Integer num = this.f7346a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f7347b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        b bVar = this.f7348c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "ResponseBodyBean(code=" + this.f7346a + ", message=" + this.f7347b + ", data=" + this.f7348c + ", traceId=" + this.d + ')';
    }
}
