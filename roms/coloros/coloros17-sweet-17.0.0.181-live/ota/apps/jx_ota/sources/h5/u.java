package h5;

import com.google.android.managementapi.device.model.ApplicationReport$ApplicationSource;
import com.google.common.collect.ImmutableList;
import java.time.Instant;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9427b;
    public final String c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f9428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f9429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImmutableList f9430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f9431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Instant f9432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f9433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f9434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f9435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ApplicationReport$ApplicationSource f9436m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f9437n;

    public u(String str, b bVar, String str2, b bVar2, Long l4, b bVar3, ImmutableList immutableList, b bVar4, Instant instant, b bVar5, String str3, b bVar6, ApplicationReport$ApplicationSource applicationReport$ApplicationSource, b bVar7) {
        this.f9426a = str;
        this.f9427b = bVar;
        this.c = str2;
        this.d = bVar2;
        this.f9428e = l4;
        this.f9429f = bVar3;
        this.f9430g = immutableList;
        this.f9431h = bVar4;
        this.f9432i = instant;
        this.f9433j = bVar5;
        this.f9434k = str3;
        this.f9435l = bVar6;
        this.f9436m = applicationReport$ApplicationSource;
        this.f9437n = bVar7;
    }

    public static d8.q a() {
        d8.q qVar = new d8.q();
        qVar.f8527a = "";
        qVar.c = "";
        qVar.f8529e = 0L;
        ImmutableList immutableListOf = ImmutableList.of();
        if (immutableListOf == null) {
            throw new NullPointerException("Null signingKeyCertSha256Fingerprints");
        }
        qVar.f8531g = immutableListOf;
        Instant instant = Instant.EPOCH;
        if (instant == null) {
            throw new NullPointerException("Null lastUpdateTime");
        }
        qVar.f8533i = instant;
        qVar.f8535k = "";
        ApplicationReport$ApplicationSource applicationReport$ApplicationSource = ApplicationReport$ApplicationSource.APPLICATION_SOURCE_UNSPECIFIED;
        if (applicationReport$ApplicationSource == null) {
            throw new NullPointerException("Null applicationSource");
        }
        qVar.f8537m = applicationReport$ApplicationSource;
        return qVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f9426a.equals(uVar.f9426a)) {
                b bVar = uVar.f9427b;
                b bVar2 = this.f9427b;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    if (this.c.equals(uVar.c)) {
                        b bVar3 = uVar.d;
                        b bVar4 = this.d;
                        if (bVar4 != null ? bVar4.equals(bVar3) : bVar3 == null) {
                            if (this.f9428e.equals(uVar.f9428e)) {
                                b bVar5 = uVar.f9429f;
                                b bVar6 = this.f9429f;
                                if (bVar6 != null ? bVar6.equals(bVar5) : bVar5 == null) {
                                    if (this.f9430g.equals(uVar.f9430g)) {
                                        b bVar7 = uVar.f9431h;
                                        b bVar8 = this.f9431h;
                                        if (bVar8 != null ? bVar8.equals(bVar7) : bVar7 == null) {
                                            if (this.f9432i.equals(uVar.f9432i)) {
                                                b bVar9 = uVar.f9433j;
                                                b bVar10 = this.f9433j;
                                                if (bVar10 != null ? bVar10.equals(bVar9) : bVar9 == null) {
                                                    if (this.f9434k.equals(uVar.f9434k)) {
                                                        b bVar11 = uVar.f9435l;
                                                        b bVar12 = this.f9435l;
                                                        if (bVar12 != null ? bVar12.equals(bVar11) : bVar11 == null) {
                                                            if (this.f9436m.equals(uVar.f9436m)) {
                                                                b bVar13 = uVar.f9437n;
                                                                b bVar14 = this.f9437n;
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
        int iHashCode = this.f9426a.hashCode() ^ 1000003;
        b bVar = this.f9427b;
        int iHashCode2 = ((((iHashCode * 1000003) ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        b bVar2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ (bVar2 == null ? 0 : bVar2.hashCode())) * 1000003) ^ this.f9428e.hashCode()) * 1000003;
        b bVar3 = this.f9429f;
        int iHashCode4 = (((iHashCode3 ^ (bVar3 == null ? 0 : bVar3.hashCode())) * 1000003) ^ this.f9430g.hashCode()) * 1000003;
        b bVar4 = this.f9431h;
        int iHashCode5 = (((iHashCode4 ^ (bVar4 == null ? 0 : bVar4.hashCode())) * 1000003) ^ this.f9432i.hashCode()) * 1000003;
        b bVar5 = this.f9433j;
        int iHashCode6 = (((iHashCode5 ^ (bVar5 == null ? 0 : bVar5.hashCode())) * 1000003) ^ this.f9434k.hashCode()) * 1000003;
        b bVar6 = this.f9435l;
        int iHashCode7 = (((iHashCode6 ^ (bVar6 == null ? 0 : bVar6.hashCode())) * 1000003) ^ this.f9436m.hashCode()) * 1000003;
        b bVar7 = this.f9437n;
        return iHashCode7 ^ (bVar7 != null ? bVar7.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9427b);
        String strValueOf2 = String.valueOf(this.d);
        String strValueOf3 = String.valueOf(this.f9429f);
        String string = this.f9430g.toString();
        String strValueOf4 = String.valueOf(this.f9431h);
        String string2 = this.f9432i.toString();
        String strValueOf5 = String.valueOf(this.f9433j);
        String strValueOf6 = String.valueOf(this.f9435l);
        String string3 = this.f9436m.toString();
        String strValueOf7 = String.valueOf(this.f9437n);
        StringBuilder sb2 = new StringBuilder("ApplicationReport{packageName=");
        dc.a.s(sb2, this.f9426a, ", internalPackageNameMetadata=", strValueOf, ", versionName=");
        dc.a.s(sb2, this.c, ", internalVersionNameMetadata=", strValueOf2, ", longVersionCode=");
        sb2.append(this.f9428e);
        sb2.append(", internalLongVersionCodeMetadata=");
        sb2.append(strValueOf3);
        sb2.append(", signingKeyCertSha256Fingerprints=");
        dc.a.s(sb2, string, ", internalSigningKeyCertSha256FingerprintsMetadata=", strValueOf4, ", lastUpdateTime=");
        dc.a.s(sb2, string2, ", internalLastUpdateTimeMetadata=", strValueOf5, ", installerPackageName=");
        dc.a.s(sb2, this.f9434k, ", internalInstallerPackageNameMetadata=", strValueOf6, ", applicationSource=");
        return dc.a.i(sb2, string3, ", internalApplicationSourceMetadata=", strValueOf7, "}");
    }
}
