package okhttp3;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f12083n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12085b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f12088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f12090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f12091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f12092k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f12093l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f12094m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        kotlin.jvm.internal.j.g(timeUnit, "timeUnit");
        timeUnit.toSeconds(CborTagType.MAX_VALUE);
    }

    public d(boolean z10, boolean z11, int i9, int i10, boolean z12, boolean z13, boolean z14, int i11, int i12, boolean z15, boolean z16, boolean z17, String str) {
        this.f12084a = z10;
        this.f12085b = z11;
        this.c = i9;
        this.d = i10;
        this.f12086e = z12;
        this.f12087f = z13;
        this.f12088g = z14;
        this.f12089h = i11;
        this.f12090i = i12;
        this.f12091j = z15;
        this.f12092k = z16;
        this.f12093l = z17;
        this.f12094m = str;
    }

    public final String toString() {
        String str = this.f12094m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f12084a) {
            sb2.append("no-cache, ");
        }
        if (this.f12085b) {
            sb2.append("no-store, ");
        }
        int i9 = this.c;
        if (i9 != -1) {
            sb2.append("max-age=");
            sb2.append(i9);
            sb2.append(", ");
        }
        int i10 = this.d;
        if (i10 != -1) {
            sb2.append("s-maxage=");
            sb2.append(i10);
            sb2.append(", ");
        }
        if (this.f12086e) {
            sb2.append("private, ");
        }
        if (this.f12087f) {
            sb2.append("public, ");
        }
        if (this.f12088g) {
            sb2.append("must-revalidate, ");
        }
        int i11 = this.f12089h;
        if (i11 != -1) {
            sb2.append("max-stale=");
            sb2.append(i11);
            sb2.append(", ");
        }
        int i12 = this.f12090i;
        if (i12 != -1) {
            sb2.append("min-fresh=");
            sb2.append(i12);
            sb2.append(", ");
        }
        if (this.f12091j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f12092k) {
            sb2.append("no-transform, ");
        }
        if (this.f12093l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        kotlin.jvm.internal.j.f(string, "StringBuilder().apply(builderAction).toString()");
        this.f12094m = string;
        return string;
    }
}
