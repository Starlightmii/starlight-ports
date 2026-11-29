package t;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f13105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f13106b;

    public k(Resources resources, Resources.Theme theme) {
        this.f13105a = resources;
        this.f13106b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || k.class != obj.getClass()) {
            return false;
        }
        k kVar = (k) obj;
        return this.f13105a.equals(kVar.f13105a) && androidx.core.util.b.a(this.f13106b, kVar.f13106b);
    }

    public final int hashCode() {
        return androidx.core.util.b.b(this.f13105a, this.f13106b);
    }
}
