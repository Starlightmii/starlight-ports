package h5;

import com.google.android.managementapi.device.model.Device$ManagementMode;
import com.google.android.managementapi.device.model.Device$Ownership;
import com.google.android.managementapi.device.model.Device$WorkProfileState;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f9458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9459b;
    public final y c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImmutableList f9460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f9461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f9462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f9463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f9464i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f9465j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Device$Ownership f9466k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f9467l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Device$ManagementMode f9468m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b f9469n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f9470o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f9471p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Device$WorkProfileState f9472q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final b f9473r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f9474s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final b f9475t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f9476u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b f9477v;

    public w(k kVar, b bVar, y yVar, b bVar2, ImmutableList immutableList, b bVar3, h hVar, b bVar4, x xVar, b bVar5, Device$Ownership device$Ownership, b bVar6, Device$ManagementMode device$ManagementMode, b bVar7, String str, b bVar8, Device$WorkProfileState device$WorkProfileState, b bVar9, d dVar, b bVar10, String str2, b bVar11) {
        this.f9458a = kVar;
        this.f9459b = bVar;
        this.c = yVar;
        this.d = bVar2;
        this.f9460e = immutableList;
        this.f9461f = bVar3;
        this.f9462g = hVar;
        this.f9463h = bVar4;
        this.f9464i = xVar;
        this.f9465j = bVar5;
        this.f9466k = device$Ownership;
        this.f9467l = bVar6;
        this.f9468m = device$ManagementMode;
        this.f9469n = bVar7;
        this.f9470o = str;
        this.f9471p = bVar8;
        this.f9472q = device$WorkProfileState;
        this.f9473r = bVar9;
        this.f9474s = dVar;
        this.f9475t = bVar10;
        this.f9476u = str2;
        this.f9477v = bVar11;
    }

    public static v a() {
        v vVar = new v();
        ImmutableList immutableListOf = ImmutableList.of();
        if (immutableListOf == null) {
            throw new NullPointerException("Null applicationReports");
        }
        vVar.f9440e = immutableListOf;
        Device$Ownership device$Ownership = Device$Ownership.OWNERSHIP_UNSPECIFIED;
        if (device$Ownership == null) {
            throw new NullPointerException("Null ownership");
        }
        vVar.f9446k = device$Ownership;
        Device$ManagementMode device$ManagementMode = Device$ManagementMode.MANAGEMENT_MODE_UNSPECIFIED;
        if (device$ManagementMode == null) {
            throw new NullPointerException("Null managementMode");
        }
        vVar.f9448m = device$ManagementMode;
        vVar.f9450o = "";
        Device$WorkProfileState device$WorkProfileState = Device$WorkProfileState.WORK_PROFILE_STATE_UNSPECIFIED;
        if (device$WorkProfileState == null) {
            throw new NullPointerException("Null workProfileState");
        }
        vVar.f9452q = device$WorkProfileState;
        vVar.f9456u = "";
        return vVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            k kVar = this.f9458a;
            if (kVar != null ? kVar.equals(wVar.f9458a) : wVar.f9458a == null) {
                b bVar = this.f9459b;
                if (bVar != null ? bVar.equals(wVar.f9459b) : wVar.f9459b == null) {
                    y yVar = this.c;
                    if (yVar != null ? yVar.equals(wVar.c) : wVar.c == null) {
                        b bVar2 = this.d;
                        if (bVar2 != null ? bVar2.equals(wVar.d) : wVar.d == null) {
                            if (this.f9460e.equals(wVar.f9460e)) {
                                b bVar3 = wVar.f9461f;
                                b bVar4 = this.f9461f;
                                if (bVar4 != null ? bVar4.equals(bVar3) : bVar3 == null) {
                                    h hVar = wVar.f9462g;
                                    h hVar2 = this.f9462g;
                                    if (hVar2 != null ? hVar2.equals(hVar) : hVar == null) {
                                        b bVar5 = wVar.f9463h;
                                        b bVar6 = this.f9463h;
                                        if (bVar6 != null ? bVar6.equals(bVar5) : bVar5 == null) {
                                            x xVar = wVar.f9464i;
                                            x xVar2 = this.f9464i;
                                            if (xVar2 != null ? xVar2.equals(xVar) : xVar == null) {
                                                b bVar7 = wVar.f9465j;
                                                b bVar8 = this.f9465j;
                                                if (bVar8 != null ? bVar8.equals(bVar7) : bVar7 == null) {
                                                    if (this.f9466k.equals(wVar.f9466k)) {
                                                        b bVar9 = wVar.f9467l;
                                                        b bVar10 = this.f9467l;
                                                        if (bVar10 != null ? bVar10.equals(bVar9) : bVar9 == null) {
                                                            if (this.f9468m.equals(wVar.f9468m)) {
                                                                b bVar11 = wVar.f9469n;
                                                                b bVar12 = this.f9469n;
                                                                if (bVar12 != null ? bVar12.equals(bVar11) : bVar11 == null) {
                                                                    if (this.f9470o.equals(wVar.f9470o)) {
                                                                        b bVar13 = wVar.f9471p;
                                                                        b bVar14 = this.f9471p;
                                                                        if (bVar14 != null ? bVar14.equals(bVar13) : bVar13 == null) {
                                                                            if (this.f9472q.equals(wVar.f9472q)) {
                                                                                b bVar15 = wVar.f9473r;
                                                                                b bVar16 = this.f9473r;
                                                                                if (bVar16 != null ? bVar16.equals(bVar15) : bVar15 == null) {
                                                                                    d dVar = wVar.f9474s;
                                                                                    d dVar2 = this.f9474s;
                                                                                    if (dVar2 != null ? dVar2.equals(dVar) : dVar == null) {
                                                                                        b bVar17 = wVar.f9475t;
                                                                                        b bVar18 = this.f9475t;
                                                                                        if (bVar18 != null ? bVar18.equals(bVar17) : bVar17 == null) {
                                                                                            if (this.f9476u.equals(wVar.f9476u)) {
                                                                                                b bVar19 = wVar.f9477v;
                                                                                                b bVar20 = this.f9477v;
                                                                                                if (bVar20 != null ? bVar20.equals(bVar19) : bVar19 == null) {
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
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        k kVar = this.f9458a;
        int iHashCode = kVar == null ? 0 : kVar.hashCode();
        b bVar = this.f9459b;
        int iHashCode2 = bVar == null ? 0 : bVar.hashCode();
        int i9 = iHashCode ^ 1000003;
        y yVar = this.c;
        int iHashCode3 = ((((i9 * 1000003) ^ iHashCode2) * 1000003) ^ (yVar == null ? 0 : yVar.hashCode())) * 1000003;
        b bVar2 = this.d;
        int iHashCode4 = (((iHashCode3 ^ (bVar2 == null ? 0 : bVar2.hashCode())) * 1000003) ^ this.f9460e.hashCode()) * 1000003;
        b bVar3 = this.f9461f;
        int iHashCode5 = (iHashCode4 ^ (bVar3 == null ? 0 : bVar3.hashCode())) * 1000003;
        h hVar = this.f9462g;
        int iHashCode6 = (iHashCode5 ^ (hVar == null ? 0 : hVar.hashCode())) * 1000003;
        b bVar4 = this.f9463h;
        int iHashCode7 = (iHashCode6 ^ (bVar4 == null ? 0 : bVar4.hashCode())) * 1000003;
        x xVar = this.f9464i;
        int iHashCode8 = (iHashCode7 ^ (xVar == null ? 0 : xVar.hashCode())) * 1000003;
        b bVar5 = this.f9465j;
        int iHashCode9 = (((iHashCode8 ^ (bVar5 == null ? 0 : bVar5.hashCode())) * 1000003) ^ this.f9466k.hashCode()) * 1000003;
        b bVar6 = this.f9467l;
        int iHashCode10 = (((iHashCode9 ^ (bVar6 == null ? 0 : bVar6.hashCode())) * 1000003) ^ this.f9468m.hashCode()) * 1000003;
        b bVar7 = this.f9469n;
        int iHashCode11 = (((iHashCode10 ^ (bVar7 == null ? 0 : bVar7.hashCode())) * 1000003) ^ this.f9470o.hashCode()) * 1000003;
        b bVar8 = this.f9471p;
        int iHashCode12 = (((iHashCode11 ^ (bVar8 == null ? 0 : bVar8.hashCode())) * 1000003) ^ this.f9472q.hashCode()) * 1000003;
        b bVar9 = this.f9473r;
        int iHashCode13 = (iHashCode12 ^ (bVar9 == null ? 0 : bVar9.hashCode())) * 1000003;
        d dVar = this.f9474s;
        int iHashCode14 = (iHashCode13 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        b bVar10 = this.f9475t;
        int iHashCode15 = (((iHashCode14 ^ (bVar10 == null ? 0 : bVar10.hashCode())) * 1000003) ^ this.f9476u.hashCode()) * 1000003;
        b bVar11 = this.f9477v;
        return iHashCode15 ^ (bVar11 != null ? bVar11.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9458a);
        String strValueOf2 = String.valueOf(this.f9459b);
        String strValueOf3 = String.valueOf(this.c);
        String strValueOf4 = String.valueOf(this.d);
        String string = this.f9460e.toString();
        String strValueOf5 = String.valueOf(this.f9461f);
        String strValueOf6 = String.valueOf(this.f9462g);
        String strValueOf7 = String.valueOf(this.f9463h);
        String strValueOf8 = String.valueOf(this.f9464i);
        String strValueOf9 = String.valueOf(this.f9465j);
        String string2 = this.f9466k.toString();
        String strValueOf10 = String.valueOf(this.f9467l);
        String string3 = this.f9468m.toString();
        String strValueOf11 = String.valueOf(this.f9469n);
        String strValueOf12 = String.valueOf(this.f9471p);
        String string4 = this.f9472q.toString();
        String strValueOf13 = String.valueOf(this.f9473r);
        String strValueOf14 = String.valueOf(this.f9474s);
        String strValueOf15 = String.valueOf(this.f9475t);
        String strValueOf16 = String.valueOf(this.f9477v);
        StringBuilder sbL = dc.a.l("Device{internalSoftwareInfo=", strValueOf, ", internalSoftwareInfoMetadata=", strValueOf2, ", internalHardwareInfo=");
        dc.a.s(sbL, strValueOf3, ", internalHardwareInfoMetadata=", strValueOf4, ", applicationReports=");
        dc.a.s(sbL, string, ", internalApplicationReportsMetadata=", strValueOf5, ", internalNetworkInfo=");
        dc.a.s(sbL, strValueOf6, ", internalNetworkInfoMetadata=", strValueOf7, ", internalDeviceSettings=");
        dc.a.s(sbL, strValueOf8, ", internalDeviceSettingsMetadata=", strValueOf9, ", ownership=");
        dc.a.s(sbL, string2, ", internalOwnershipMetadata=", strValueOf10, ", managementMode=");
        dc.a.s(sbL, string3, ", internalManagementModeMetadata=", strValueOf11, ", managementAppPackageName=");
        dc.a.s(sbL, this.f9470o, ", internalManagementAppPackageNameMetadata=", strValueOf12, ", workProfileState=");
        dc.a.s(sbL, string4, ", internalWorkProfileStateMetadata=", strValueOf13, ", internalManagementProviderInfo=");
        dc.a.s(sbL, strValueOf14, ", internalManagementProviderInfoMetadata=", strValueOf15, ", volatileDeviceId=");
        return dc.a.i(sbL, this.f9476u, ", internalVolatileDeviceIdMetadata=", strValueOf16, "}");
    }
}
