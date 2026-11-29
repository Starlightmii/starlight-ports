package g4;

import com.google.android.gms.common.Feature;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Feature f9123b;

    public /* synthetic */ o(a aVar, Feature feature) {
        this.f9122a = aVar;
        this.f9123b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof o)) {
            o oVar = (o) obj;
            if (i4.l.g(this.f9122a, oVar.f9122a) && i4.l.g(this.f9123b, oVar.f9123b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9122a, this.f9123b});
    }

    public final String toString() {
        aa.g gVar = new aa.g(this);
        gVar.a(this.f9122a, "key");
        gVar.a(this.f9123b, "feature");
        return gVar.toString();
    }
}
