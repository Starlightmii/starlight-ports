package okhttp3;

import androidx.appcompat.widget.l3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f12203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f12204f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12206b;
    public final String[] c;
    public final String[] d;

    static {
        i iVar = i.f12126r;
        i iVar2 = i.f12127s;
        i iVar3 = i.f12128t;
        i iVar4 = i.f12120l;
        i iVar5 = i.f12122n;
        i iVar6 = i.f12121m;
        i iVar7 = i.f12123o;
        i iVar8 = i.f12125q;
        i iVar9 = i.f12124p;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, i.f12118j, i.f12119k, i.f12116h, i.f12117i, i.f12114f, i.f12115g, i.f12113e};
        l3 l3Var = new l3();
        l3Var.c((i[]) Arrays.copyOf(new i[]{iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9}, 9));
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        l3Var.e(tlsVersion, tlsVersion2);
        if (!l3Var.f807a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        l3Var.f808b = true;
        l3Var.a();
        l3 l3Var2 = new l3();
        l3Var2.c((i[]) Arrays.copyOf(iVarArr, 16));
        l3Var2.e(tlsVersion, tlsVersion2);
        if (!l3Var2.f807a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        l3Var2.f808b = true;
        f12203e = l3Var2.a();
        l3 l3Var3 = new l3();
        l3Var3.c((i[]) Arrays.copyOf(iVarArr, 16));
        l3Var3.e(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        if (!l3Var3.f807a) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections");
        }
        l3Var3.f808b = true;
        l3Var3.a();
        f12204f = new k(false, false, null, null);
    }

    public k(boolean z10, boolean z11, String[] strArr, String[] strArr2) {
        this.f12205a = z10;
        this.f12206b = z11;
        this.c = strArr;
        this.d = strArr2;
    }

    public final List a() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(i.f12112b.i(str));
        }
        return kotlin.collections.n.K0(arrayList);
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (!this.f12205a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !cg.b.k(strArr, sSLSocket.getEnabledProtocols(), mf.a.f11631b)) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || cg.b.k(strArr2, sSLSocket.getEnabledCipherSuites(), i.c);
    }

    public final List c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            TlsVersion.Companion.getClass();
            arrayList.add(o0.a(str));
        }
        return kotlin.collections.n.K0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        k kVar = (k) obj;
        boolean z10 = kVar.f12205a;
        boolean z11 = this.f12205a;
        if (z11 != z10) {
            return false;
        }
        return !z11 || (Arrays.equals(this.c, kVar.c) && Arrays.equals(this.d, kVar.d) && this.f12206b == kVar.f12206b);
    }

    public final int hashCode() {
        if (!this.f12205a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f12206b ? 1 : 0);
    }

    public final String toString() {
        if (!this.f12205a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f12206b + ')';
    }
}
