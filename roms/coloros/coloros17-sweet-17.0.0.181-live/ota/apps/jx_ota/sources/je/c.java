package je;

import io.protostuff.t;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    @t(27)
    @o7.b("$track_type")
    private Integer A;

    @t(28)
    @o7.b("$cloud_config_product_version")
    private String B;

    @t(29)
    @o7.b("$post_time")
    private long C;

    @t(30)
    @o7.b("$oneid")
    private String D = null;

    @t(31)
    @o7.b("$osid")
    private String E = null;

    @t(32)
    @o7.b("$drs_pkg")
    private String F = null;

    @t(33)
    @o7.b("$drs_version_name")
    private String G = null;

    @t(34)
    @o7.b("$drs_version_code")
    private String H = null;

    @t(35)
    @o7.b("$valid_callin_pkg")
    private Integer I = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @t(1)
    @o7.b("$client_type")
    private String f10514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @t(2)
    @o7.b("$client_id")
    private String f10515b;

    @t(3)
    @o7.b("$ouid")
    private String c;

    @t(4)
    @o7.b("$duid")
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @t(5)
    @o7.b("$user_id")
    private String f10516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @t(6)
    @o7.b("$brand")
    private String f10517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @t(7)
    @o7.b("$model")
    private String f10518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @t(8)
    @o7.b("$platform")
    private String f10519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @t(9)
    @o7.b("$os_version")
    private String f10520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @t(10)
    @o7.b("$rom_version")
    private String f10521j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @t(11)
    @o7.b("$android_version")
    private String f10522k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @t(12)
    @o7.b("$sdk_package_name")
    private String f10523l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @t(13)
    @o7.b("$sdk_version")
    private String f10524m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @t(14)
    @o7.b("$channel")
    private String f10525n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @t(15)
    @o7.b("$carrier")
    private String f10526o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @t(16)
    @o7.b("$access")
    private String f10527p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @t(17)
    @o7.b("$event_access")
    private String f10528q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @t(18)
    @o7.b("$region")
    private String f10529r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @t(19)
    @o7.b("$region_code")
    private String f10530s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @t(20)
    @o7.b("$region_mark")
    private String f10531t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @t(21)
    @o7.b("$multi_user_id")
    private String f10532u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @t(22)
    @o7.b("$app_id")
    private String f10533v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @t(23)
    @o7.b("$app_uuid")
    private String f10534w;

    @t(24)
    @o7.b("$app_package")
    private String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @t(25)
    @o7.b("$app_version")
    private String f10535y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @t(26)
    @o7.b("$app_version_code")
    private Long f10536z;

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, Long l4, Integer num, String str26, long j2) {
        this.f10514a = str;
        this.f10515b = str2;
        this.c = str3;
        this.d = str4;
        this.f10516e = str5;
        this.f10517f = str6;
        this.f10518g = str7;
        this.f10519h = str8;
        this.f10520i = str9;
        this.f10521j = str10;
        this.f10522k = str11;
        this.f10523l = str12;
        this.f10524m = str13;
        this.f10525n = str14;
        this.f10526o = str15;
        this.f10527p = str16;
        this.f10528q = str17;
        this.f10529r = str18;
        this.f10530s = str19;
        this.f10531t = str20;
        this.f10532u = str21;
        this.f10533v = str22;
        this.f10534w = str23;
        this.x = str24;
        this.f10535y = str25;
        this.f10536z = l4;
        this.A = num;
        this.B = str26;
        this.C = j2;
    }

    public final String a() {
        return this.f10533v;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.f10529r;
    }

    public final String d() {
        return this.f10524m;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        cVar.getClass();
        if (this.C != cVar.C) {
            return false;
        }
        Long l4 = this.f10536z;
        Long l10 = cVar.f10536z;
        if (l4 != null ? !l4.equals(l10) : l10 != null) {
            return false;
        }
        Integer num = this.A;
        Integer num2 = cVar.A;
        if (num != null ? !num.equals(num2) : num2 != null) {
            return false;
        }
        Integer num3 = this.I;
        Integer num4 = cVar.I;
        if (num3 != null ? !num3.equals(num4) : num4 != null) {
            return false;
        }
        String str = this.f10514a;
        String str2 = cVar.f10514a;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.f10515b;
        String str4 = cVar.f10515b;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String str5 = this.c;
        String str6 = cVar.c;
        if (str5 != null ? !str5.equals(str6) : str6 != null) {
            return false;
        }
        String str7 = this.d;
        String str8 = cVar.d;
        if (str7 != null ? !str7.equals(str8) : str8 != null) {
            return false;
        }
        String str9 = this.f10516e;
        String str10 = cVar.f10516e;
        if (str9 != null ? !str9.equals(str10) : str10 != null) {
            return false;
        }
        String str11 = this.f10517f;
        String str12 = cVar.f10517f;
        if (str11 != null ? !str11.equals(str12) : str12 != null) {
            return false;
        }
        String str13 = this.f10518g;
        String str14 = cVar.f10518g;
        if (str13 != null ? !str13.equals(str14) : str14 != null) {
            return false;
        }
        String str15 = this.f10519h;
        String str16 = cVar.f10519h;
        if (str15 != null ? !str15.equals(str16) : str16 != null) {
            return false;
        }
        String str17 = this.f10520i;
        String str18 = cVar.f10520i;
        if (str17 != null ? !str17.equals(str18) : str18 != null) {
            return false;
        }
        String str19 = this.f10521j;
        String str20 = cVar.f10521j;
        if (str19 != null ? !str19.equals(str20) : str20 != null) {
            return false;
        }
        String str21 = this.f10522k;
        String str22 = cVar.f10522k;
        if (str21 != null ? !str21.equals(str22) : str22 != null) {
            return false;
        }
        String str23 = this.f10523l;
        String str24 = cVar.f10523l;
        if (str23 != null ? !str23.equals(str24) : str24 != null) {
            return false;
        }
        String str25 = this.f10524m;
        String str26 = cVar.f10524m;
        if (str25 != null ? !str25.equals(str26) : str26 != null) {
            return false;
        }
        String str27 = this.f10525n;
        String str28 = cVar.f10525n;
        if (str27 != null ? !str27.equals(str28) : str28 != null) {
            return false;
        }
        String str29 = this.f10526o;
        String str30 = cVar.f10526o;
        if (str29 != null ? !str29.equals(str30) : str30 != null) {
            return false;
        }
        String str31 = this.f10527p;
        String str32 = cVar.f10527p;
        if (str31 != null ? !str31.equals(str32) : str32 != null) {
            return false;
        }
        String str33 = this.f10528q;
        String str34 = cVar.f10528q;
        if (str33 != null ? !str33.equals(str34) : str34 != null) {
            return false;
        }
        String str35 = this.f10529r;
        String str36 = cVar.f10529r;
        if (str35 != null ? !str35.equals(str36) : str36 != null) {
            return false;
        }
        String str37 = this.f10530s;
        String str38 = cVar.f10530s;
        if (str37 != null ? !str37.equals(str38) : str38 != null) {
            return false;
        }
        String str39 = this.f10531t;
        String str40 = cVar.f10531t;
        if (str39 != null ? !str39.equals(str40) : str40 != null) {
            return false;
        }
        String str41 = this.f10532u;
        String str42 = cVar.f10532u;
        if (str41 != null ? !str41.equals(str42) : str42 != null) {
            return false;
        }
        String str43 = this.f10533v;
        String str44 = cVar.f10533v;
        if (str43 != null ? !str43.equals(str44) : str44 != null) {
            return false;
        }
        String str45 = this.f10534w;
        String str46 = cVar.f10534w;
        if (str45 != null ? !str45.equals(str46) : str46 != null) {
            return false;
        }
        String str47 = this.x;
        String str48 = cVar.x;
        if (str47 != null ? !str47.equals(str48) : str48 != null) {
            return false;
        }
        String str49 = this.f10535y;
        String str50 = cVar.f10535y;
        if (str49 != null ? !str49.equals(str50) : str50 != null) {
            return false;
        }
        String str51 = this.B;
        String str52 = cVar.B;
        if (str51 != null ? !str51.equals(str52) : str52 != null) {
            return false;
        }
        String str53 = this.D;
        String str54 = cVar.D;
        if (str53 != null ? !str53.equals(str54) : str54 != null) {
            return false;
        }
        String str55 = this.E;
        String str56 = cVar.E;
        if (str55 != null ? !str55.equals(str56) : str56 != null) {
            return false;
        }
        String str57 = this.F;
        String str58 = cVar.F;
        if (str57 != null ? !str57.equals(str58) : str58 != null) {
            return false;
        }
        String str59 = this.G;
        String str60 = cVar.G;
        if (str59 != null ? !str59.equals(str60) : str60 != null) {
            return false;
        }
        String str61 = this.H;
        String str62 = cVar.H;
        return str61 != null ? str61.equals(str62) : str62 == null;
    }

    public final int hashCode() {
        long j2 = this.C;
        Long l4 = this.f10536z;
        int iHashCode = ((((int) (j2 ^ (j2 >>> 32))) + 59) * 59) + (l4 == null ? 43 : l4.hashCode());
        Integer num = this.A;
        int iHashCode2 = (iHashCode * 59) + (num == null ? 43 : num.hashCode());
        Integer num2 = this.I;
        int iHashCode3 = (iHashCode2 * 59) + (num2 == null ? 43 : num2.hashCode());
        String str = this.f10514a;
        int iHashCode4 = (iHashCode3 * 59) + (str == null ? 43 : str.hashCode());
        String str2 = this.f10515b;
        int iHashCode5 = (iHashCode4 * 59) + (str2 == null ? 43 : str2.hashCode());
        String str3 = this.c;
        int iHashCode6 = (iHashCode5 * 59) + (str3 == null ? 43 : str3.hashCode());
        String str4 = this.d;
        int iHashCode7 = (iHashCode6 * 59) + (str4 == null ? 43 : str4.hashCode());
        String str5 = this.f10516e;
        int iHashCode8 = (iHashCode7 * 59) + (str5 == null ? 43 : str5.hashCode());
        String str6 = this.f10517f;
        int iHashCode9 = (iHashCode8 * 59) + (str6 == null ? 43 : str6.hashCode());
        String str7 = this.f10518g;
        int iHashCode10 = (iHashCode9 * 59) + (str7 == null ? 43 : str7.hashCode());
        String str8 = this.f10519h;
        int iHashCode11 = (iHashCode10 * 59) + (str8 == null ? 43 : str8.hashCode());
        String str9 = this.f10520i;
        int iHashCode12 = (iHashCode11 * 59) + (str9 == null ? 43 : str9.hashCode());
        String str10 = this.f10521j;
        int iHashCode13 = (iHashCode12 * 59) + (str10 == null ? 43 : str10.hashCode());
        String str11 = this.f10522k;
        int iHashCode14 = (iHashCode13 * 59) + (str11 == null ? 43 : str11.hashCode());
        String str12 = this.f10523l;
        int iHashCode15 = (iHashCode14 * 59) + (str12 == null ? 43 : str12.hashCode());
        String str13 = this.f10524m;
        int iHashCode16 = (iHashCode15 * 59) + (str13 == null ? 43 : str13.hashCode());
        String str14 = this.f10525n;
        int iHashCode17 = (iHashCode16 * 59) + (str14 == null ? 43 : str14.hashCode());
        String str15 = this.f10526o;
        int iHashCode18 = (iHashCode17 * 59) + (str15 == null ? 43 : str15.hashCode());
        String str16 = this.f10527p;
        int iHashCode19 = (iHashCode18 * 59) + (str16 == null ? 43 : str16.hashCode());
        String str17 = this.f10528q;
        int iHashCode20 = (iHashCode19 * 59) + (str17 == null ? 43 : str17.hashCode());
        String str18 = this.f10529r;
        int iHashCode21 = (iHashCode20 * 59) + (str18 == null ? 43 : str18.hashCode());
        String str19 = this.f10530s;
        int iHashCode22 = (iHashCode21 * 59) + (str19 == null ? 43 : str19.hashCode());
        String str20 = this.f10531t;
        int iHashCode23 = (iHashCode22 * 59) + (str20 == null ? 43 : str20.hashCode());
        String str21 = this.f10532u;
        int iHashCode24 = (iHashCode23 * 59) + (str21 == null ? 43 : str21.hashCode());
        String str22 = this.f10533v;
        int iHashCode25 = (iHashCode24 * 59) + (str22 == null ? 43 : str22.hashCode());
        String str23 = this.f10534w;
        int iHashCode26 = (iHashCode25 * 59) + (str23 == null ? 43 : str23.hashCode());
        String str24 = this.x;
        int iHashCode27 = (iHashCode26 * 59) + (str24 == null ? 43 : str24.hashCode());
        String str25 = this.f10535y;
        int iHashCode28 = (iHashCode27 * 59) + (str25 == null ? 43 : str25.hashCode());
        String str26 = this.B;
        int iHashCode29 = (iHashCode28 * 59) + (str26 == null ? 43 : str26.hashCode());
        String str27 = this.D;
        int iHashCode30 = (iHashCode29 * 59) + (str27 == null ? 43 : str27.hashCode());
        String str28 = this.E;
        int iHashCode31 = (iHashCode30 * 59) + (str28 == null ? 43 : str28.hashCode());
        String str29 = this.F;
        int iHashCode32 = (iHashCode31 * 59) + (str29 == null ? 43 : str29.hashCode());
        String str30 = this.G;
        int i9 = iHashCode32 * 59;
        int iHashCode33 = str30 == null ? 43 : str30.hashCode();
        String str31 = this.H;
        return ((i9 + iHashCode33) * 59) + (str31 != null ? str31.hashCode() : 43);
    }

    public final String toString() {
        return "Head(clientType=" + this.f10514a + ", clientId=" + this.f10515b + ", ouid=" + this.c + ", duid=" + this.d + ", userId=" + this.f10516e + ", brand=" + this.f10517f + ", model=" + this.f10518g + ", platform=" + this.f10519h + ", osVersion=" + this.f10520i + ", romVersion=" + this.f10521j + ", androidVersion=" + this.f10522k + ", sdkPackageName=" + this.f10523l + ", sdkVersion=" + this.f10524m + ", channel=" + this.f10525n + ", carrier=" + this.f10526o + ", access=" + this.f10527p + ", eventAccess=" + this.f10528q + ", region=" + this.f10529r + ", regionCode=" + this.f10530s + ", regionMark=" + this.f10531t + ", multiUserId=" + this.f10532u + ", appId=" + this.f10533v + ", appUuid=" + this.f10534w + ", appPackage=" + this.x + ", appVersion=" + this.f10535y + ", appVersionCode=" + this.f10536z + ", trackType=" + this.A + ", cloudConfigProductVersion=" + this.B + ", postTime=" + this.C + ", oneid=" + this.D + ", osid=" + this.E + ", drsPkg=" + this.F + ", drsVersionName=" + this.G + ", drsVersionCode=" + this.H + ", validCallinPkg=" + this.I + ")";
    }
}
