package z;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f10865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f10866b;

    public k(Resources resources, Resources.Theme theme) {
        this.f10865a = resources;
        this.f10866b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f10865a.equals(kVar.f10865a) && Objects.equals(this.f10866b, kVar.f10866b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f10865a, this.f10866b);
    }
}
