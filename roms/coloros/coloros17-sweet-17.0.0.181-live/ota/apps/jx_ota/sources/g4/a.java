package g4;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.oplus.drs.core.rt.c f9083b;
    public final com.google.android.gms.common.api.b c;
    public final String d;

    public a(com.oplus.drs.core.rt.c cVar, com.google.android.gms.common.api.b bVar, String str) {
        this.f9083b = cVar;
        this.c = bVar;
        this.d = str;
        this.f9082a = Arrays.hashCode(new Object[]{cVar, bVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i4.l.g(this.f9083b, aVar.f9083b) && i4.l.g(this.c, aVar.c) && i4.l.g(this.d, aVar.d);
    }

    public final int hashCode() {
        return this.f9082a;
    }
}
