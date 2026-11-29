package x9;

import androidx.view.e;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AreaConfig f13596b;
    public final int c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Exception f13597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13598f;

    public a(int i9, AreaConfig areaConfig, int i10, Exception exc, boolean z10, long j2) {
        this.f13595a = i9;
        this.f13596b = areaConfig;
        this.c = i10;
        this.f13597e = exc;
        this.d = z10;
        this.f13598f = Math.max(0L, j2);
    }

    public static a a(int i9) {
        return new a(i9, null, 0, null, false, 0L);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UploadStateAware{code=");
        sb2.append(this.f13595a);
        sb2.append(", httpCode=");
        sb2.append(this.c);
        sb2.append(", businessResponse=");
        sb2.append(this.d);
        sb2.append(", retryAfterMs=");
        sb2.append(this.f13598f);
        sb2.append(", data=");
        sb2.append(this.f13596b);
        sb2.append(", exception=");
        Exception exc = this.f13597e;
        return e.o(sb2, exc != null ? exc.getClass().getSimpleName() : "null", '}');
    }
}
