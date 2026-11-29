package h5;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9483b;
    public final String c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f9485f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f9487h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f9488i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f9489j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f9490k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f9491l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f9492m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f9493n;

    public y(String str, b bVar, String str2, b bVar2, String str3, b bVar3, String str4, b bVar4, String str5, b bVar5, String str6, b bVar6, String str7, b bVar7) {
        this.f9482a = str;
        this.f9483b = bVar;
        this.c = str2;
        this.d = bVar2;
        this.f9484e = str3;
        this.f9485f = bVar3;
        this.f9486g = str4;
        this.f9487h = bVar4;
        this.f9488i = str5;
        this.f9489j = bVar5;
        this.f9490k = str6;
        this.f9491l = bVar6;
        this.f9492m = str7;
        this.f9493n = bVar7;
    }

    public static d8.q a() {
        d8.q qVar = new d8.q();
        qVar.f8527a = "";
        qVar.c = "";
        qVar.f8529e = "";
        qVar.f8531g = "";
        qVar.f8533i = "";
        qVar.f8535k = "";
        qVar.f8537m = "";
        return qVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (this.f9482a.equals(yVar.f9482a)) {
                b bVar = yVar.f9483b;
                b bVar2 = this.f9483b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    if (this.c.equals(yVar.c)) {
                        b bVar3 = yVar.d;
                        b bVar4 = this.d;
                        if (bVar4 != null ? bVar4.equals(bVar3) : bVar3 == null) {
                            if (this.f9484e.equals(yVar.f9484e)) {
                                b bVar5 = yVar.f9485f;
                                b bVar6 = this.f9485f;
                                if (bVar6 != null ? bVar6.equals(bVar5) : bVar5 == null) {
                                    if (this.f9486g.equals(yVar.f9486g)) {
                                        b bVar7 = yVar.f9487h;
                                        b bVar8 = this.f9487h;
                                        if (bVar8 != null ? bVar8.equals(bVar7) : bVar7 == null) {
                                            if (this.f9488i.equals(yVar.f9488i)) {
                                                b bVar9 = yVar.f9489j;
                                                b bVar10 = this.f9489j;
                                                if (bVar10 != null ? bVar10.equals(bVar9) : bVar9 == null) {
                                                    if (this.f9490k.equals(yVar.f9490k)) {
                                                        b bVar11 = yVar.f9491l;
                                                        b bVar12 = this.f9491l;
                                                        if (bVar12 != null ? bVar12.equals(bVar11) : bVar11 == null) {
                                                            if (this.f9492m.equals(yVar.f9492m)) {
                                                                b bVar13 = yVar.f9493n;
                                                                b bVar14 = this.f9493n;
                                                                if (bVar14 != null ? bVar14.equals(bVar13) : bVar13 == null) {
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
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9482a.hashCode() ^ 1000003;
        b bVar = this.f9483b;
        int iHashCode2 = ((((iHashCode * 1000003) ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        b bVar2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ (bVar2 == null ? 0 : bVar2.hashCode())) * 1000003) ^ this.f9484e.hashCode()) * 1000003;
        b bVar3 = this.f9485f;
        int iHashCode4 = (((iHashCode3 ^ (bVar3 == null ? 0 : bVar3.hashCode())) * 1000003) ^ this.f9486g.hashCode()) * 1000003;
        b bVar4 = this.f9487h;
        int iHashCode5 = (((iHashCode4 ^ (bVar4 == null ? 0 : bVar4.hashCode())) * 1000003) ^ this.f9488i.hashCode()) * 1000003;
        b bVar5 = this.f9489j;
        int iHashCode6 = (((iHashCode5 ^ (bVar5 == null ? 0 : bVar5.hashCode())) * 1000003) ^ this.f9490k.hashCode()) * 1000003;
        b bVar6 = this.f9491l;
        int iHashCode7 = (((iHashCode6 ^ (bVar6 == null ? 0 : bVar6.hashCode())) * 1000003) ^ this.f9492m.hashCode()) * 1000003;
        b bVar7 = this.f9493n;
        return iHashCode7 ^ (bVar7 != null ? bVar7.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9483b);
        String strValueOf2 = String.valueOf(this.d);
        String strValueOf3 = String.valueOf(this.f9485f);
        String strValueOf4 = String.valueOf(this.f9487h);
        String strValueOf5 = String.valueOf(this.f9489j);
        String strValueOf6 = String.valueOf(this.f9491l);
        String strValueOf7 = String.valueOf(this.f9493n);
        StringBuilder sb2 = new StringBuilder("HardwareInfo{brand=");
        dc.a.s(sb2, this.f9482a, ", internalBrandMetadata=", strValueOf, ", hardware=");
        dc.a.s(sb2, this.c, ", internalHardwareMetadata=", strValueOf2, ", manufacturer=");
        dc.a.s(sb2, this.f9484e, ", internalManufacturerMetadata=", strValueOf3, ", model=");
        dc.a.s(sb2, this.f9486g, ", internalModelMetadata=", strValueOf4, ", device=");
        dc.a.s(sb2, this.f9488i, ", internalDeviceMetadata=", strValueOf5, ", product=");
        dc.a.s(sb2, this.f9490k, ", internalProductMetadata=", strValueOf6, ", enterpriseSpecificId=");
        return dc.a.i(sb2, this.f9492m, ", internalEnterpriseSpecificIdMetadata=", strValueOf7, "}");
    }
}
