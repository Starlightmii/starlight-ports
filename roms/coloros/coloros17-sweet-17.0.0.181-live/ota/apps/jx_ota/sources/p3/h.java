package p3;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f12530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12531b;
    public final String c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f12533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f12534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f12536i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f12537j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f12538k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f12539l;

    public h(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f12530a = num;
        this.f12531b = str;
        this.c = str2;
        this.d = str3;
        this.f12532e = str4;
        this.f12533f = str5;
        this.f12534g = str6;
        this.f12535h = str7;
        this.f12536i = str8;
        this.f12537j = str9;
        this.f12538k = str10;
        this.f12539l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        Integer num = this.f12530a;
        if (num != null ? num.equals(((h) aVar).f12530a) : ((h) aVar).f12530a == null) {
            String str = this.f12531b;
            if (str != null ? str.equals(((h) aVar).f12531b) : ((h) aVar).f12531b == null) {
                String str2 = this.c;
                if (str2 != null ? str2.equals(((h) aVar).c) : ((h) aVar).c == null) {
                    String str3 = this.d;
                    if (str3 != null ? str3.equals(((h) aVar).d) : ((h) aVar).d == null) {
                        String str4 = this.f12532e;
                        if (str4 != null ? str4.equals(((h) aVar).f12532e) : ((h) aVar).f12532e == null) {
                            String str5 = this.f12533f;
                            if (str5 != null ? str5.equals(((h) aVar).f12533f) : ((h) aVar).f12533f == null) {
                                String str6 = this.f12534g;
                                if (str6 != null ? str6.equals(((h) aVar).f12534g) : ((h) aVar).f12534g == null) {
                                    String str7 = this.f12535h;
                                    if (str7 != null ? str7.equals(((h) aVar).f12535h) : ((h) aVar).f12535h == null) {
                                        String str8 = this.f12536i;
                                        if (str8 != null ? str8.equals(((h) aVar).f12536i) : ((h) aVar).f12536i == null) {
                                            String str9 = this.f12537j;
                                            if (str9 != null ? str9.equals(((h) aVar).f12537j) : ((h) aVar).f12537j == null) {
                                                String str10 = this.f12538k;
                                                if (str10 != null ? str10.equals(((h) aVar).f12538k) : ((h) aVar).f12538k == null) {
                                                    String str11 = this.f12539l;
                                                    if (str11 == null) {
                                                        if (((h) aVar).f12539l == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(((h) aVar).f12539l)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f12530a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f12531b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f12532e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f12533f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f12534g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f12535h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f12536i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f12537j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f12538k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f12539l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f12530a);
        sb2.append(", model=");
        sb2.append(this.f12531b);
        sb2.append(", hardware=");
        sb2.append(this.c);
        sb2.append(", device=");
        sb2.append(this.d);
        sb2.append(", product=");
        sb2.append(this.f12532e);
        sb2.append(", osBuild=");
        sb2.append(this.f12533f);
        sb2.append(", manufacturer=");
        sb2.append(this.f12534g);
        sb2.append(", fingerprint=");
        sb2.append(this.f12535h);
        sb2.append(", locale=");
        sb2.append(this.f12536i);
        sb2.append(", country=");
        sb2.append(this.f12537j);
        sb2.append(", mccMnc=");
        sb2.append(this.f12538k);
        sb2.append(", applicationBuild=");
        return androidx.view.e.p(sb2, this.f12539l, "}");
    }
}
