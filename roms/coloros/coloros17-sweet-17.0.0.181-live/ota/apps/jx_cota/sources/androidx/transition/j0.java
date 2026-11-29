package androidx.transition;

import android.view.ViewGroup;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f2194a;

    public j0(ViewGroup viewGroup) {
        this.f2194a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j0) && ((j0) obj).f2194a.equals(this.f2194a);
    }

    public final int hashCode() {
        return this.f2194a.hashCode();
    }
}
