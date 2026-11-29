package m8;

import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f7161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7163c;

    public a(Integer num, String str, String str2) {
        this.f7161a = num;
        this.f7162b = str;
        this.f7163c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f7161a, aVar.f7161a) && i.a(this.f7162b, aVar.f7162b) && i.a(this.f7163c, aVar.f7163c);
    }

    public final int hashCode() {
        Integer num = this.f7161a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f7162b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f7163c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "ComponentInfo(type=" + this.f7161a + ", sn=" + this.f7162b + ", desc=" + this.f7163c + ')';
    }
}
