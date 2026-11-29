package h5;

import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9401b;
    public final Integer c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f9403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f9404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f9405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f9406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f9407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f9408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f9409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ImmutableList f9410m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f9411n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ImmutableList f9412o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f9413p;

    public k(String str, b bVar, Integer num, b bVar2, String str2, b bVar3, Integer num2, b bVar4, p pVar, b bVar5, String str3, b bVar6, ImmutableList immutableList, b bVar7, ImmutableList immutableList2, b bVar8) {
        this.f9400a = str;
        this.f9401b = bVar;
        this.c = num;
        this.d = bVar2;
        this.f9402e = str2;
        this.f9403f = bVar3;
        this.f9404g = num2;
        this.f9405h = bVar4;
        this.f9406i = pVar;
        this.f9407j = bVar5;
        this.f9408k = str3;
        this.f9409l = bVar6;
        this.f9410m = immutableList;
        this.f9411n = bVar7;
        this.f9412o = immutableList2;
        this.f9413p = bVar8;
    }

    public static j a() {
        j jVar = new j();
        jVar.f9386a = "";
        jVar.c = 0;
        jVar.f9388e = "";
        jVar.f9390g = 0;
        jVar.f9394k = "";
        ImmutableList immutableListOf = ImmutableList.of();
        if (immutableListOf == null) {
            throw new NullPointerException("Null publishedSecurityPatchInfos");
        }
        jVar.f9396m = immutableListOf;
        ImmutableList immutableListOf2 = ImmutableList.of();
        if (immutableListOf2 == null) {
            throw new NullPointerException("Null deviceSecurityPatchInfos");
        }
        jVar.f9398o = immutableListOf2;
        return jVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f9400a.equals(kVar.f9400a)) {
                b bVar = kVar.f9401b;
                b bVar2 = this.f9401b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    if (this.c.equals(kVar.c)) {
                        b bVar3 = kVar.d;
                        b bVar4 = this.d;
                        if (bVar4 != null ? bVar4.equals(bVar3) : bVar3 == null) {
                            if (this.f9402e.equals(kVar.f9402e)) {
                                b bVar5 = kVar.f9403f;
                                b bVar6 = this.f9403f;
                                if (bVar6 != null ? bVar6.equals(bVar5) : bVar5 == null) {
                                    if (this.f9404g.equals(kVar.f9404g)) {
                                        b bVar7 = kVar.f9405h;
                                        b bVar8 = this.f9405h;
                                        if (bVar8 != null ? bVar8.equals(bVar7) : bVar7 == null) {
                                            p pVar = kVar.f9406i;
                                            p pVar2 = this.f9406i;
                                            if (pVar2 != null ? pVar2.equals(pVar) : pVar == null) {
                                                b bVar9 = kVar.f9407j;
                                                b bVar10 = this.f9407j;
                                                if (bVar10 != null ? bVar10.equals(bVar9) : bVar9 == null) {
                                                    if (this.f9408k.equals(kVar.f9408k)) {
                                                        b bVar11 = kVar.f9409l;
                                                        b bVar12 = this.f9409l;
                                                        if (bVar12 != null ? bVar12.equals(bVar11) : bVar11 == null) {
                                                            if (this.f9410m.equals(kVar.f9410m)) {
                                                                b bVar13 = kVar.f9411n;
                                                                b bVar14 = this.f9411n;
                                                                if (bVar14 != null ? bVar14.equals(bVar13) : bVar13 == null) {
                                                                    if (this.f9412o.equals(kVar.f9412o)) {
                                                                        b bVar15 = kVar.f9413p;
                                                                        b bVar16 = this.f9413p;
                                                                        if (bVar16 != null ? bVar16.equals(bVar15) : bVar15 == null) {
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
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f9400a.hashCode() ^ 1000003;
        b bVar = this.f9401b;
        int iHashCode2 = ((((iHashCode * 1000003) ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        b bVar2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ (bVar2 == null ? 0 : bVar2.hashCode())) * 1000003) ^ this.f9402e.hashCode()) * 1000003;
        b bVar3 = this.f9403f;
        int iHashCode4 = (((iHashCode3 ^ (bVar3 == null ? 0 : bVar3.hashCode())) * 1000003) ^ this.f9404g.hashCode()) * 1000003;
        b bVar4 = this.f9405h;
        int iHashCode5 = (iHashCode4 ^ (bVar4 == null ? 0 : bVar4.hashCode())) * 1000003;
        p pVar = this.f9406i;
        int iHashCode6 = (iHashCode5 ^ (pVar == null ? 0 : pVar.hashCode())) * 1000003;
        b bVar5 = this.f9407j;
        int iHashCode7 = (((iHashCode6 ^ (bVar5 == null ? 0 : bVar5.hashCode())) * 1000003) ^ this.f9408k.hashCode()) * 1000003;
        b bVar6 = this.f9409l;
        int iHashCode8 = (((iHashCode7 ^ (bVar6 == null ? 0 : bVar6.hashCode())) * 1000003) ^ this.f9410m.hashCode()) * 1000003;
        b bVar7 = this.f9411n;
        int iHashCode9 = (((iHashCode8 ^ (bVar7 == null ? 0 : bVar7.hashCode())) * 1000003) ^ this.f9412o.hashCode()) * 1000003;
        b bVar8 = this.f9413p;
        return iHashCode9 ^ (bVar8 != null ? bVar8.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9401b);
        String strValueOf2 = String.valueOf(this.d);
        String strValueOf3 = String.valueOf(this.f9403f);
        String strValueOf4 = String.valueOf(this.f9405h);
        String strValueOf5 = String.valueOf(this.f9406i);
        String strValueOf6 = String.valueOf(this.f9407j);
        String strValueOf7 = String.valueOf(this.f9409l);
        String string = this.f9410m.toString();
        String strValueOf8 = String.valueOf(this.f9411n);
        String string2 = this.f9412o.toString();
        String strValueOf9 = String.valueOf(this.f9413p);
        StringBuilder sb2 = new StringBuilder("SoftwareInfo{androidVersion=");
        dc.a.s(sb2, this.f9400a, ", internalAndroidVersionMetadata=", strValueOf, ", androidDevicePolicyVersionCode=");
        sb2.append(this.c);
        sb2.append(", internalAndroidDevicePolicyVersionCodeMetadata=");
        sb2.append(strValueOf2);
        sb2.append(", androidDevicePolicyVersionName=");
        dc.a.s(sb2, this.f9402e, ", internalAndroidDevicePolicyVersionNameMetadata=", strValueOf3, ", androidSdkVersion=");
        sb2.append(this.f9404g);
        sb2.append(", internalAndroidSdkVersionMetadata=");
        sb2.append(strValueOf4);
        sb2.append(", internalSystemUpdateInfo=");
        dc.a.s(sb2, strValueOf5, ", internalSystemUpdateInfoMetadata=", strValueOf6, ", webviewPackage=");
        dc.a.s(sb2, this.f9408k, ", internalWebviewPackageMetadata=", strValueOf7, ", publishedSecurityPatchInfos=");
        dc.a.s(sb2, string, ", internalPublishedSecurityPatchInfosMetadata=", strValueOf8, ", deviceSecurityPatchInfos=");
        return dc.a.i(sb2, string2, ", internalDeviceSecurityPatchInfosMetadata=", strValueOf9, "}");
    }
}
